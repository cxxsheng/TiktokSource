package com.ss.android.ugc.aweme.livephoto;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class LivePhotoState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LivePhotoState[] $VALUES;
    public static final LivePhotoState AFTER_RECORDING;
    public static final LivePhotoState END;
    public static final LivePhotoState EXITING_SHOOT_PAGE;
    public static final LivePhotoState FAKE_PRE_RECORDING;
    public static final LivePhotoState GO_NEXT_PAGE;
    public static final LivePhotoState INFINI_JUMP_NEXT;
    public static final LivePhotoState NORMAL_SHOOT;
    public static final LivePhotoState PHOTO_TAKING;
    public static final LivePhotoState PHOTO_TAKING_NO_AFTER;
    public static final LivePhotoState PRE_RECORDING;
    public static final LivePhotoState RETRY_PHOTO_TAKING_FROM_WAITING;
    public static final LivePhotoState START;
    public static final LivePhotoState SWITCHING_TO_LIVE;
    public static final LivePhotoState SWITCHING_TO_NORMAL;
    public static final LivePhotoState WAITING_PHOTO;

    public static EnumEntries<LivePhotoState> getEntries() {
        return $ENTRIES;
    }

    public static LivePhotoState[] values() {
        return (LivePhotoState[]) $VALUES.clone();
    }

    static {
        LivePhotoState livePhotoState = new LivePhotoState("START", 0);
        START = livePhotoState;
        LivePhotoState livePhotoState2 = new LivePhotoState("NORMAL_SHOOT", 1);
        NORMAL_SHOOT = livePhotoState2;
        LivePhotoState livePhotoState3 = new LivePhotoState("SWITCHING_TO_LIVE", 2);
        SWITCHING_TO_LIVE = livePhotoState3;
        LivePhotoState livePhotoState4 = new LivePhotoState("SWITCHING_TO_NORMAL", 3);
        SWITCHING_TO_NORMAL = livePhotoState4;
        LivePhotoState livePhotoState5 = new LivePhotoState("PRE_RECORDING", 4);
        PRE_RECORDING = livePhotoState5;
        LivePhotoState livePhotoState6 = new LivePhotoState("FAKE_PRE_RECORDING", 5);
        FAKE_PRE_RECORDING = livePhotoState6;
        LivePhotoState livePhotoState7 = new LivePhotoState("PHOTO_TAKING", 6);
        PHOTO_TAKING = livePhotoState7;
        LivePhotoState livePhotoState8 = new LivePhotoState("RETRY_PHOTO_TAKING_FROM_WAITING", 7);
        RETRY_PHOTO_TAKING_FROM_WAITING = livePhotoState8;
        LivePhotoState livePhotoState9 = new LivePhotoState("PHOTO_TAKING_NO_AFTER", 8);
        PHOTO_TAKING_NO_AFTER = livePhotoState9;
        LivePhotoState livePhotoState10 = new LivePhotoState("INFINI_JUMP_NEXT", 9);
        INFINI_JUMP_NEXT = livePhotoState10;
        LivePhotoState livePhotoState11 = new LivePhotoState("AFTER_RECORDING", 10);
        AFTER_RECORDING = livePhotoState11;
        LivePhotoState livePhotoState12 = new LivePhotoState("WAITING_PHOTO", 11);
        WAITING_PHOTO = livePhotoState12;
        LivePhotoState livePhotoState13 = new LivePhotoState("GO_NEXT_PAGE", 12);
        GO_NEXT_PAGE = livePhotoState13;
        LivePhotoState livePhotoState14 = new LivePhotoState("EXITING_SHOOT_PAGE", 13);
        EXITING_SHOOT_PAGE = livePhotoState14;
        LivePhotoState livePhotoState15 = new LivePhotoState("END", 14);
        END = livePhotoState15;
        LivePhotoState[] livePhotoStateArr = {livePhotoState, livePhotoState2, livePhotoState3, livePhotoState4, livePhotoState5, livePhotoState6, livePhotoState7, livePhotoState8, livePhotoState9, livePhotoState10, livePhotoState11, livePhotoState12, livePhotoState13, livePhotoState14, livePhotoState15};
        $VALUES = livePhotoStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(livePhotoStateArr);
    }

    public static LivePhotoState valueOf(String str) {
        return (LivePhotoState) Enum.valueOf(LivePhotoState.class, str);
    }

    public LivePhotoState(String str, int i) {
    }
}
