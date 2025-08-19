package com.bytedance.android.shopping.store.live.event;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ShopLiveState {
    public final PlayState LIZ;
    public final LiveScene LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ShopLiveState) {
            return CheckNpe.checkEqual(((ShopLiveState) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ShopLiveState:%s,%s", LIZ());
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class LiveScene {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ LiveScene[] $VALUES;
        public static final LiveScene FLOAT_WINDOW;
        public static final LiveScene LIVE_TAB;
        public static final LiveScene PREVIEW;

        public static EnumEntries<LiveScene> getEntries() {
            return $ENTRIES;
        }

        public static LiveScene[] values() {
            return (LiveScene[]) $VALUES.clone();
        }

        static {
            LiveScene liveScene = new LiveScene("PREVIEW", 0);
            PREVIEW = liveScene;
            LiveScene liveScene2 = new LiveScene("FLOAT_WINDOW", 1);
            FLOAT_WINDOW = liveScene2;
            LiveScene liveScene3 = new LiveScene("LIVE_TAB", 2);
            LIVE_TAB = liveScene3;
            LiveScene[] liveSceneArr = {liveScene, liveScene2, liveScene3};
            $VALUES = liveSceneArr;
            $ENTRIES = EnumEntriesKt.enumEntries(liveSceneArr);
        }

        public static LiveScene valueOf(String str) {
            return (LiveScene) Enum.valueOf(LiveScene.class, str);
        }

        public LiveScene(String str, int i) {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class PlayState {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ PlayState[] $VALUES;
        public static final PlayState ENTER_LIVE;
        public static final PlayState ERROR;
        public static final PlayState INIT;
        public static final PlayState PLAYING;
        public static final PlayState RELEASE;
        public static final PlayState RESUMABLE_ERROR;
        public static final PlayState START_PLAY;
        public static final PlayState STOP_PLAY;
        public static final PlayState STOP_SUCCESS;

        public static EnumEntries<PlayState> getEntries() {
            return $ENTRIES;
        }

        public static PlayState[] values() {
            return (PlayState[]) $VALUES.clone();
        }

        static {
            PlayState playState = new PlayState("INIT", 0);
            INIT = playState;
            PlayState playState2 = new PlayState("ENTER_LIVE", 1);
            ENTER_LIVE = playState2;
            PlayState playState3 = new PlayState("START_PLAY", 2);
            START_PLAY = playState3;
            PlayState playState4 = new PlayState("PLAYING", 3);
            PLAYING = playState4;
            PlayState playState5 = new PlayState("STOP_PLAY", 4);
            STOP_PLAY = playState5;
            PlayState playState6 = new PlayState("STOP_SUCCESS", 5);
            STOP_SUCCESS = playState6;
            PlayState playState7 = new PlayState("RELEASE", 6);
            RELEASE = playState7;
            PlayState playState8 = new PlayState("RESUMABLE_ERROR", 7);
            RESUMABLE_ERROR = playState8;
            PlayState playState9 = new PlayState("ERROR", 8);
            ERROR = playState9;
            PlayState[] playStateArr = {playState, playState2, playState3, playState4, playState5, playState6, playState7, playState8, playState9};
            $VALUES = playStateArr;
            $ENTRIES = EnumEntriesKt.enumEntries(playStateArr);
        }

        public static PlayState valueOf(String str) {
            return (PlayState) Enum.valueOf(PlayState.class, str);
        }

        public PlayState(String str, int i) {
        }
    }

    public ShopLiveState(PlayState playState, LiveScene liveScene) {
        Intrinsics.checkNotNullParameter(playState, "playState");
        Intrinsics.checkNotNullParameter(liveScene, "liveScene");
        this.LIZ = playState;
        this.LIZIZ = liveScene;
    }
}
