package com.ss.android.ugc.aweme.qrcode.scanner;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes36.dex */
public final class VideoScanStrategy {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ VideoScanStrategy[] $VALUES;
    public static final VideoScanStrategy BothCodeScan;
    public static final VideoScanStrategy ExplicitCodeScan;
    public static final VideoScanStrategy ImplicitCodeScan;

    public static EnumEntries<VideoScanStrategy> getEntries() {
        return $ENTRIES;
    }

    public static VideoScanStrategy[] values() {
        return (VideoScanStrategy[]) $VALUES.clone();
    }

    static {
        VideoScanStrategy videoScanStrategy = new VideoScanStrategy("ExplicitCodeScan", 0);
        ExplicitCodeScan = videoScanStrategy;
        VideoScanStrategy videoScanStrategy2 = new VideoScanStrategy("ImplicitCodeScan", 1);
        ImplicitCodeScan = videoScanStrategy2;
        VideoScanStrategy videoScanStrategy3 = new VideoScanStrategy("BothCodeScan", 2);
        BothCodeScan = videoScanStrategy3;
        VideoScanStrategy[] videoScanStrategyArr = {videoScanStrategy, videoScanStrategy2, videoScanStrategy3};
        $VALUES = videoScanStrategyArr;
        $ENTRIES = EnumEntriesKt.enumEntries(videoScanStrategyArr);
    }

    public static VideoScanStrategy valueOf(String str) {
        return (VideoScanStrategy) Enum.valueOf(VideoScanStrategy.class, str);
    }

    public VideoScanStrategy(String str, int i) {
    }
}
