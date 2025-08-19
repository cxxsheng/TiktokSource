package com.ss.android.ugc.aweme.simreporterdt;

import X.C13Z5;
import X.C20074313Zq;
import X.C20075513a2;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.playereventreporter.VideoInfo;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class PlayerStateManager {
    public String LIZ;
    public VideoInfo LIZIZ;
    public C20074313Zq LIZJ;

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

    public final void LIZ(C13Z5 vff) {
        Intrinsics.checkNotNullParameter(vff, "vff");
        if (this.LIZIZ == null) {
            this.LIZIZ = new VideoInfo();
        }
        VideoInfo videoInfo = this.LIZIZ;
        if (videoInfo != null) {
            videoInfo.setAid(vff.LIZ);
            videoInfo.setFormat(vff.LJJJ);
            videoInfo.setPlayBitrate(vff.LJIJ);
            videoInfo.setVideoBitrate(vff.LJFF);
            videoInfo.setAudioBitrate(vff.LJI);
            videoInfo.setMvmafSrV1080(vff.LJJJJZ);
            videoInfo.setMvmafSrV960(vff.LJJJJZI);
            videoInfo.setMvmafSrV864(vff.LJJJLIIL);
            videoInfo.setMvmafSrV720(vff.LJJJLL);
            videoInfo.setMvmafOriV1080(vff.LJJJLZIJ);
            videoInfo.setMvmafOriV960(vff.LJJJZ);
            videoInfo.setMvmafOriV864(vff.LJJL);
            videoInfo.setMvmafOriV720(vff.LJJLI);
            videoInfo.setViewHeight(vff.LJJLIIIIJ);
            videoInfo.setViewWidth(vff.LJJLIIIJ);
            videoInfo.setVqsOrigin(vff.LJJLIIIJILLIZJL);
            videoInfo.setBitRateSet(vff.LJIILIIL);
            videoInfo.setVideoQuality(vff.LJIIJ);
            videoInfo.setAudioQuality(vff.LJIIJJI);
            videoInfo.setLowBitrateSrOriginQuality(vff.LJIIL);
            videoInfo.setDuration(vff.LJIIZILJ);
            videoInfo.setBytevc1(vff.LJJIJIL);
            videoInfo.setVideoSize(vff.LIZJ);
            videoInfo.setCodecName(String.valueOf(vff.LJJI));
            videoInfo.setCodecNameStr(vff.LJJIFFI);
            videoInfo.setCodecId(vff.LJJIJIIJI);
            videoInfo.setPreCacheSize(vff.LJJIIJZLJL);
            videoInfo.setPreloaded(vff.LJJIIJZLJL);
            videoInfo.setInternetSpeed(vff.LJIIIZ);
            videoInfo.setAccess2(vff.LJJIIJ);
            videoInfo.setBatterySaver(vff.LJJIJIIJIL);
            videoInfo.setPtPredictL(vff.LJJIJ);
        } else {
            videoInfo = null;
        }
        this.LIZIZ = videoInfo;
        PlayerState playerState = PlayerState.PREPARING;
    }

    public final void LIZIZ(String str, C20075513a2 vi) {
        Intrinsics.checkNotNullParameter(vi, "vi");
        this.LIZ = str;
        VideoInfo videoInfo = new VideoInfo();
        videoInfo.setAppId(vi.LIZ);
        videoInfo.setAppVersion(vi.LIZJ);
        videoInfo.setAid(vi.LIZIZ);
        videoInfo.setDuration(vi.LIZLLL);
        videoInfo.setHitCache(vi.LJII);
        videoInfo.setPreCacheSize(vi.LJIIIZ);
        videoInfo.setPlayBitrate(vi.LJIIL);
        videoInfo.setVideoBitrate(vi.LJIILIIL);
        videoInfo.setVideoQuality(vi.LJIILJJIL);
        videoInfo.setAudioBitrate(vi.LJIILL);
        videoInfo.setAudioQuality(vi.LJIILLIIL);
        videoInfo.setCodecName(vi.LJIIJJI);
        videoInfo.setCodecId(vi.LJIIJ);
        videoInfo.setInternetSpeed(vi.LJIIZILJ);
        videoInfo.setAccess2(vi.LJI);
        videoInfo.setEnableHdr(vi.LJIJ);
        this.LIZIZ = videoInfo;
        PlayerState playerState = PlayerState.PREPARING;
    }

    public final void LIZJ(String str, C20075513a2 vi) {
        Intrinsics.checkNotNullParameter(vi, "vi");
        this.LIZ = str;
        VideoInfo videoInfo = this.LIZIZ;
        if (videoInfo != null) {
            videoInfo.setAppId(vi.LIZ);
            videoInfo.setAppVersion(vi.LIZJ);
            videoInfo.setAid(vi.LIZIZ);
            videoInfo.setDuration(vi.LIZLLL);
            videoInfo.setHitCache(vi.LJII);
            videoInfo.setPreCacheSize(vi.LJIIIZ);
            videoInfo.setPlayBitrate(vi.LJIIL);
            videoInfo.setVideoBitrate(vi.LJIILIIL);
            videoInfo.setVideoQuality(vi.LJIILJJIL);
            videoInfo.setAudioBitrate(vi.LJIILL);
            videoInfo.setAudioQuality(vi.LJIILLIIL);
            videoInfo.setCodecName(vi.LJIIJJI);
            videoInfo.setCodecId(vi.LJIIJ);
            videoInfo.setInternetSpeed(vi.LJIIZILJ);
            videoInfo.setAccess2(vi.LJI);
            videoInfo.setEnableHdr(vi.LJIJ);
        } else {
            videoInfo = null;
        }
        this.LIZIZ = videoInfo;
        PlayerState playerState = PlayerState.PREPARING;
    }
}
