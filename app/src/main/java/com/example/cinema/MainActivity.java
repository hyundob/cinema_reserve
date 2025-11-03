package com.example.cinema;

import android.graphics.Color;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    // 2차원 배열로 좌석 관리 (5행 5열)
    private Button[][] seatButtons = new Button[5][5];
    
    // 좌석 예약 상태를 저장하는 2차원 배열 (true: 예약됨, false: 빈 좌석)
    private boolean[][] seatReserved = new boolean[5][5];
    
    // 좌석 ID를 저장하는 2차원 배열
    private int[][] seatIds = {
        {R.id.seat_1_1, R.id.seat_1_2, R.id.seat_1_3, R.id.seat_1_4, R.id.seat_1_5},
        {R.id.seat_2_1, R.id.seat_2_2, R.id.seat_2_3, R.id.seat_2_4, R.id.seat_2_5},
        {R.id.seat_3_1, R.id.seat_3_2, R.id.seat_3_3, R.id.seat_3_4, R.id.seat_3_5},
        {R.id.seat_4_1, R.id.seat_4_2, R.id.seat_4_3, R.id.seat_4_4, R.id.seat_4_5},
        {R.id.seat_5_1, R.id.seat_5_2, R.id.seat_5_3, R.id.seat_5_4, R.id.seat_5_5}
    };

    private EditText etRow;
    private EditText etCol;
    private Button btnClick;
    private TextView tvResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // UI 요소 초기화
        etRow = findViewById(R.id.etRow);
        etCol = findViewById(R.id.etCol);
        btnClick = findViewById(R.id.btnClick);
        tvResult = findViewById(R.id.tvResult);

        // 2차원 배열에 좌석 버튼 할당
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                seatButtons[i][j] = findViewById(seatIds[i][j]);
                // 초기 좌석 배경색 설정
                seatButtons[i][j].setBackgroundColor(Color.parseColor("#E0E0E0"));
            }
        }

        // Click 버튼 이벤트 처리
        btnClick.setOnClickListener(v -> handleSeatClick());
    }

    private void handleSeatClick() {
        // 입력값 가져오기
        String rowInput = etRow.getText().toString().trim();
        String colInput = etCol.getText().toString().trim();

        // 입력값 검증
        if (rowInput.isEmpty() || colInput.isEmpty()) {
            tvResult.setText("행과 열을 모두 입력하세요");
            tvResult.setBackgroundColor(Color.parseColor("#FFCDD2"));
            return;
        }

        int row;
        int col;
        
        try {
            row = Integer.parseInt(rowInput);
            col = Integer.parseInt(colInput);
        } catch (NumberFormatException e) {
            tvResult.setText("행과 열은 1부터 5 사이의 숫자여야 합니다");
            tvResult.setBackgroundColor(Color.parseColor("#FFCDD2"));
            return;
        }

        // 유효한 범위 검증 (1-5)
        if (row < 1 || row > 5 || col < 1 || col > 5) {
            tvResult.setText("행과 열은 1부터 5 사이의 숫자여야 합니다");
            tvResult.setBackgroundColor(Color.parseColor("#FFCDD2"));
            return;
        }

        // 배열 인덱스로 변환 (입력값은 1-5, 배열 인덱스는 0-4)
        int rowIndex = row - 1;
        int colIndex = col - 1;

        // 같은 좌석을 다시 선택한 경우 (예약 좌석 확인)
        if (seatReserved[rowIndex][colIndex]) {
            tvResult.setText("예약좌석");
            tvResult.setBackgroundColor(Color.parseColor("#F44336"));
            Toast.makeText(this, row + "행 " + col + "열 좌석은 이미 예약된 좌석입니다", Toast.LENGTH_SHORT).show();
            return;
        }

        // 좌석 예약 처리
        seatReserved[rowIndex][colIndex] = true;
        
        // 좌석 배경색 변경 (초록색으로 선택됨 표시)
        seatButtons[rowIndex][colIndex].setBackgroundColor(Color.parseColor("#4CAF50"));
        
        // 결과 메시지 표시
        tvResult.setText(row + "행 " + col + "열 좌석이 예약되었습니다");
        tvResult.setBackgroundColor(Color.parseColor("#E8F5E9"));
        
        // 입력 필드 초기화
        etRow.setText("");
        etCol.setText("");
    }
}

