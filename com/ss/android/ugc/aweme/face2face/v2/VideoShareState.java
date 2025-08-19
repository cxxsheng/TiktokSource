package com.ss.android.ugc.aweme.face2face.v2;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes24.dex */
public class VideoShareState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ VideoShareState[] $VALUES;
    public static final VideoShareState DISABLED;
    public static final VideoShareState EMPTY;
    public static final VideoShareState FAILED;
    public static final VideoShareState IDLE;
    public static final VideoShareState LOADING;
    public static final VideoShareState REJECTED;
    public static final VideoShareState SENDING;
    public static final VideoShareState SEND_FAILED;
    public static final VideoShareState SENT;
    public static final VideoShareState SUCCEEDED;

    public static EnumEntries<VideoShareState> getEntries() {
        return $ENTRIES;
    }

    public boolean delayAppearAnimator() {
        return false;
    }

    public boolean isGuideVisible() {
        return false;
    }

    public boolean isSingleLine() {
        return false;
    }

    public boolean separateByUser() {
        return true;
    }

    public static VideoShareState[] values() {
        return (VideoShareState[]) $VALUES.clone();
    }

    static {
        VideoShareState videoShareState = new VideoShareState("LOADING", 0) { // from class: com.ss.android.ugc.aweme.face2face.v2.VideoShareState.LOADING
            @Override // com.ss.android.ugc.aweme.face2face.v2.VideoShareState
            public boolean isGuideVisible() {
                return true;
            }

            @Override // com.ss.android.ugc.aweme.face2face.v2.VideoShareState
            public boolean isSingleLine() {
                return true;
            }

            @Override // com.ss.android.ugc.aweme.face2face.v2.VideoShareState
            public boolean separateByUser() {
                return false;
            }
        };
        LOADING = videoShareState;
        VideoShareState videoShareState2 = new VideoShareState("EMPTY", 1) { // from class: com.ss.android.ugc.aweme.face2face.v2.VideoShareState.EMPTY
            @Override // com.ss.android.ugc.aweme.face2face.v2.VideoShareState
            public boolean delayAppearAnimator() {
                return true;
            }

            @Override // com.ss.android.ugc.aweme.face2face.v2.VideoShareState
            public boolean isGuideVisible() {
                return true;
            }

            @Override // com.ss.android.ugc.aweme.face2face.v2.VideoShareState
            public boolean isSingleLine() {
                return true;
            }

            @Override // com.ss.android.ugc.aweme.face2face.v2.VideoShareState
            public boolean separateByUser() {
                return false;
            }
        };
        EMPTY = videoShareState2;
        VideoShareState videoShareState3 = new VideoShareState("SUCCEEDED", 2) { // from class: com.ss.android.ugc.aweme.face2face.v2.VideoShareState.SUCCEEDED
            @Override // com.ss.android.ugc.aweme.face2face.v2.VideoShareState
            public boolean delayAppearAnimator() {
                return true;
            }

            @Override // com.ss.android.ugc.aweme.face2face.v2.VideoShareState
            public boolean isGuideVisible() {
                return true;
            }

            @Override // com.ss.android.ugc.aweme.face2face.v2.VideoShareState
            public boolean isSingleLine() {
                return true;
            }

            @Override // com.ss.android.ugc.aweme.face2face.v2.VideoShareState
            public boolean separateByUser() {
                return false;
            }
        };
        SUCCEEDED = videoShareState3;
        VideoShareState videoShareState4 = new VideoShareState("FAILED", 3) { // from class: com.ss.android.ugc.aweme.face2face.v2.VideoShareState.FAILED
            @Override // com.ss.android.ugc.aweme.face2face.v2.VideoShareState
            public boolean delayAppearAnimator() {
                return true;
            }

            @Override // com.ss.android.ugc.aweme.face2face.v2.VideoShareState
            public boolean isSingleLine() {
                return true;
            }

            @Override // com.ss.android.ugc.aweme.face2face.v2.VideoShareState
            public boolean separateByUser() {
                return false;
            }
        };
        FAILED = videoShareState4;
        VideoShareState videoShareState5 = new VideoShareState("IDLE", 4) { // from class: com.ss.android.ugc.aweme.face2face.v2.VideoShareState.IDLE
            @Override // com.ss.android.ugc.aweme.face2face.v2.VideoShareState
            public boolean isSingleLine() {
                return true;
            }
        };
        IDLE = videoShareState5;
        VideoShareState videoShareState6 = new VideoShareState("SENDING", 5);
        SENDING = videoShareState6;
        VideoShareState videoShareState7 = new VideoShareState("SENT", 6);
        SENT = videoShareState7;
        VideoShareState videoShareState8 = new VideoShareState("REJECTED", 7);
        REJECTED = videoShareState8;
        VideoShareState videoShareState9 = new VideoShareState("SEND_FAILED", 8);
        SEND_FAILED = videoShareState9;
        VideoShareState videoShareState10 = new VideoShareState("DISABLED", 9) { // from class: com.ss.android.ugc.aweme.face2face.v2.VideoShareState.DISABLED
            @Override // com.ss.android.ugc.aweme.face2face.v2.VideoShareState
            public boolean isSingleLine() {
                return true;
            }
        };
        DISABLED = videoShareState10;
        VideoShareState[] videoShareStateArr = {videoShareState, videoShareState2, videoShareState3, videoShareState4, videoShareState5, videoShareState6, videoShareState7, videoShareState8, videoShareState9, videoShareState10};
        $VALUES = videoShareStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(videoShareStateArr);
    }

    public static VideoShareState valueOf(String str) {
        return (VideoShareState) Enum.valueOf(VideoShareState.class, str);
    }

    public VideoShareState(String str, int i) {
    }

    public VideoShareState(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
    }
}
