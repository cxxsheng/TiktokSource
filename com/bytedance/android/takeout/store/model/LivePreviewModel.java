package com.bytedance.android.takeout.store.model;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class LivePreviewModel {
    public final JSONObject LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof LivePreviewModel) {
            return CheckNpe.checkEqual(((LivePreviewModel) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LivePreviewModel:%s,%s,%s", LIZ());
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class LivePreviewLoadState {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ LivePreviewLoadState[] $VALUES;
        public static final LivePreviewLoadState FINISH_BUFFERING;
        public static final LivePreviewLoadState FINISH_PLAY;
        public static final LivePreviewLoadState FIRST_FRAME;
        public static final LivePreviewLoadState PLAY_ERROR;
        public static final LivePreviewLoadState READY_TO_PLAY;
        public static final LivePreviewLoadState START_BUFFERING;
        public static final LivePreviewLoadState UNKNOWN;
        public final int value;

        public static EnumEntries<LivePreviewLoadState> getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }

        public static LivePreviewLoadState[] values() {
            return (LivePreviewLoadState[]) $VALUES.clone();
        }

        static {
            LivePreviewLoadState livePreviewLoadState = new LivePreviewLoadState("UNKNOWN", 0, 0);
            UNKNOWN = livePreviewLoadState;
            LivePreviewLoadState livePreviewLoadState2 = new LivePreviewLoadState("FIRST_FRAME", 1, 1);
            FIRST_FRAME = livePreviewLoadState2;
            LivePreviewLoadState livePreviewLoadState3 = new LivePreviewLoadState("START_BUFFERING", 2, 2);
            START_BUFFERING = livePreviewLoadState3;
            LivePreviewLoadState livePreviewLoadState4 = new LivePreviewLoadState("FINISH_BUFFERING", 3, 3);
            FINISH_BUFFERING = livePreviewLoadState4;
            LivePreviewLoadState livePreviewLoadState5 = new LivePreviewLoadState("FINISH_PLAY", 4, 4);
            FINISH_PLAY = livePreviewLoadState5;
            LivePreviewLoadState livePreviewLoadState6 = new LivePreviewLoadState("PLAY_ERROR", 5, 5);
            PLAY_ERROR = livePreviewLoadState6;
            LivePreviewLoadState livePreviewLoadState7 = new LivePreviewLoadState("READY_TO_PLAY", 6, 6);
            READY_TO_PLAY = livePreviewLoadState7;
            LivePreviewLoadState[] livePreviewLoadStateArr = {livePreviewLoadState, livePreviewLoadState2, livePreviewLoadState3, livePreviewLoadState4, livePreviewLoadState5, livePreviewLoadState6, livePreviewLoadState7};
            $VALUES = livePreviewLoadStateArr;
            $ENTRIES = EnumEntriesKt.enumEntries(livePreviewLoadStateArr);
        }

        public static LivePreviewLoadState valueOf(String str) {
            return (LivePreviewLoadState) Enum.valueOf(LivePreviewLoadState.class, str);
        }

        public LivePreviewLoadState(String str, int i, int i2) {
            this.value = i2;
        }
    }

    public LivePreviewModel(JSONObject liveInfo) {
        Intrinsics.checkNotNullParameter(liveInfo, "liveInfo");
        this.LIZ = liveInfo;
        this.LIZIZ = "";
        this.LIZJ = "";
    }
}
