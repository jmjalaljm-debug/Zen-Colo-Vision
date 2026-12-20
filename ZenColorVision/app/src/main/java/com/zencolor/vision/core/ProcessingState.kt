package com.zencolor.vision.core

enum class ProcessingState {
    IDLE,
    WAITING_FOR_SCREEN_PERMISSION,
    CAPTURING,
    ANALYZING_BOARD,
    DETECTING_ACTIVE_REGIONS,
    TAPPING,
    VERIFYING,
    SELECTING_NEXT_COLOR,
    PAUSED,
    COMPLETED,
    ERROR
}
