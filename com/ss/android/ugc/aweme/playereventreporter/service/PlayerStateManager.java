package com.ss.android.ugc.aweme.playereventreporter.service;

import X.C20112513g0;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.playereventreporter.VideoInfo;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class PlayerStateManager {
    public String LIZ;
    public VideoInfo LIZIZ;

    public PlayerStateManager() {
        PlayerState playerState = PlayerState.PREPARING;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes13.dex */
    public static final class PlayerState {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ PlayerState[] $VALUES;
        public static final PlayerState BUFFERING;
        public static final PlayerState COMPLETED;
        public static final PlayerState PAUSED;
        public static final PlayerState PLAYING;
        public static final PlayerState PREPARED;
        public static final PlayerState PREPARING;
        public static final PlayerState STOPPED;
        public static final PlayerState UNKNOWN;

        public static EnumEntries<PlayerState> getEntries() {
            return $ENTRIES;
        }

        public static PlayerState[] values() {
            return (PlayerState[]) $VALUES.clone();
        }

        static {
            PlayerState playerState = new PlayerState("PREPARING", 0);
            PREPARING = playerState;
            PlayerState playerState2 = new PlayerState("PREPARED", 1);
            PREPARED = playerState2;
            PlayerState playerState3 = new PlayerState("STOPPED", 2);
            STOPPED = playerState3;
            PlayerState playerState4 = new PlayerState("PLAYING", 3);
            PLAYING = playerState4;
            PlayerState playerState5 = new PlayerState("BUFFERING", 4);
            BUFFERING = playerState5;
            PlayerState playerState6 = new PlayerState("PAUSED", 5);
            PAUSED = playerState6;
            PlayerState playerState7 = new PlayerState("COMPLETED", 6);
            COMPLETED = playerState7;
            PlayerState playerState8 = new PlayerState("UNKNOWN", 7);
            UNKNOWN = playerState8;
            PlayerState[] playerStateArr = {playerState, playerState2, playerState3, playerState4, playerState5, playerState6, playerState7, playerState8};
            $VALUES = playerStateArr;
            $ENTRIES = EnumEntriesKt.enumEntries(playerStateArr);
        }

        public static PlayerState valueOf(String str) {
            return (PlayerState) Enum.valueOf(PlayerState.class, str);
        }

        public PlayerState(String str, int i) {
        }
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PlayerStateManager key ");
        sb.append(this.LIZ);
        sb.append(", ssid ");
        sb.append((String) null);
        sb.append(", currentVideoInfo ");
        sb.append(this.LIZIZ);
        return StringBuilderCache.release(sb);
    }

    public final void LIZ(C20112513g0 vff) {
        Intrinsics.checkNotNullParameter(vff, "vff");
        VideoInfo videoInfo = this.LIZIZ;
        if (videoInfo != null) {
            videoInfo.setVideoBitrate(vff.LIZJ);
            videoInfo.setVideoQuality(vff.LJFF);
            videoInfo.setAudioBitrate(vff.LIZLLL);
            videoInfo.setAudioQuality(vff.LJI);
            videoInfo.setBitRateSet(null);
            videoInfo.setPlayOrder(vff.LJIL);
            videoInfo.setDuration(vff.LJII);
            videoInfo.setNewUser(vff.LJJ);
            videoInfo.setBytevc1(vff.LJJII);
            videoInfo.setInternetSpeed(vff.LJ);
            videoInfo.setAid(vff.LIZ);
            videoInfo.setVideoSize(0L);
            videoInfo.setBatterySaver(vff.LJJIFFI);
            videoInfo.setPlayBitrate(vff.LJIIIIZZ);
            videoInfo.setCodecName(String.valueOf(vff.LJIIL));
            videoInfo.setPreloaded(vff.LJIJI);
            videoInfo.setAccess2(vff.LJIIZILJ);
            videoInfo.setCodecId(vff.LJJI);
            videoInfo.setPtPredictL(null);
        } else {
            videoInfo = null;
        }
        this.LIZIZ = videoInfo;
        PlayerState playerState = PlayerState.PREPARING;
    }
}
