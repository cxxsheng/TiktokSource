package com.ss.android.ugc.aweme.tools.infini.generictemplatecut.helper;

import X.C1098190eZi;
import X.C974180bLh;
import android.content.Context;
import android.graphics.Point;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.tools.utils.FileUtils;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes17.dex */
public final class VideoFrameHelper implements CoroutineScope {
    public final String a;
    public final int b;
    public final int c;
    public final int d;
    public final Point e;
    public final Point f;
    public final C974180bLh g;
    public final Function1<Boolean, Unit> h;
    public final CoroutineDispatcher i;
    public final FrameLoadStrategy j;

    @Override // kotlinx.coroutines.CoroutineScope
    public final CoroutineContext getCoroutineContext() {
        return this.i;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class FrameLoadStrategy {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ FrameLoadStrategy[] $VALUES;
        public static final FrameLoadStrategy LOAD_MIDDLE;
        public static final FrameLoadStrategy LOAD_RIGHT;

        public static EnumEntries<FrameLoadStrategy> getEntries() {
            return $ENTRIES;
        }

        public static FrameLoadStrategy[] values() {
            return (FrameLoadStrategy[]) $VALUES.clone();
        }

        static {
            FrameLoadStrategy frameLoadStrategy = new FrameLoadStrategy("LOAD_MIDDLE", 0);
            LOAD_MIDDLE = frameLoadStrategy;
            FrameLoadStrategy frameLoadStrategy2 = new FrameLoadStrategy("LOAD_RIGHT", 1);
            LOAD_RIGHT = frameLoadStrategy2;
            FrameLoadStrategy[] frameLoadStrategyArr = {frameLoadStrategy, frameLoadStrategy2};
            $VALUES = frameLoadStrategyArr;
            $ENTRIES = EnumEntriesKt.enumEntries(frameLoadStrategyArr);
        }

        public static FrameLoadStrategy valueOf(String str) {
            return (FrameLoadStrategy) Enum.valueOf(FrameLoadStrategy.class, str);
        }

        public FrameLoadStrategy(String str, int i) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public VideoFrameHelper(Context context, String mediaPath, int i, int i2, int i3, Point frameSize, Point videoSize, C974180bLh frameCache, Function1<? super Boolean, Unit> needRefresh) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mediaPath, "mediaPath");
        Intrinsics.checkNotNullParameter(frameSize, "frameSize");
        Intrinsics.checkNotNullParameter(videoSize, "videoSize");
        Intrinsics.checkNotNullParameter(frameCache, "frameCache");
        Intrinsics.checkNotNullParameter(needRefresh, "needRefresh");
        this.a = mediaPath;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = frameSize;
        this.f = videoSize;
        this.g = frameCache;
        this.h = needRefresh;
        this.i = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO();
        this.j = FrameLoadStrategy.LOAD_RIGHT;
        C1098190eZi c1098190eZi = C1098190eZi.LIZIZ;
        ToolsLogUtil.d(c1098190eZi, "VideoFrameHelper", "init");
        if (FileUtils.LIZJ(mediaPath)) {
            BuildersKt__Builders_commonKt.launch$default(this, null, null, new VideoFrameHelper$loadVideoCache$1(this, null), 3, null);
        } else {
            ToolsLogUtil.i(c1098190eZi, "VideoFrameHelper", "loadVideoCache: file not exist");
        }
    }
}
