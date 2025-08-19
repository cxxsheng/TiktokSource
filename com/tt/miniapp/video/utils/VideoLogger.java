package com.tt.miniapp.video.utils;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapp.component.nativeview.api.VideoModelWrap;
import java.util.Arrays;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class VideoLogger {
    public static final VideoLogger INSTANCE = new VideoLogger();

    @JvmStatic
    public static final void d(String tag, Object... message) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        INSTANCE.log(3, tag, message);
    }

    @JvmStatic
    public static final void e(String tag, Object... message) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        INSTANCE.log(6, tag, message);
    }

    @JvmStatic
    public static final void i(String tag, Object... message) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        INSTANCE.log(4, tag, message);
    }

    @JvmStatic
    public static final void w(String tag, Object... message) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        INSTANCE.log(5, tag, message);
    }

    @JvmStatic
    public static final void logOrThrow(String tag, String message) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("video_");
        sb.append(tag);
        DebugUtil.logOrThrow(StringBuilderCache.release(sb), message);
    }

    @JvmStatic
    public static final void d(String tag, VideoModelWrap videoModelWrap, Object... message) {
        int i;
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        VideoLogger videoLogger = INSTANCE;
        if (videoModelWrap != null) {
            i = videoModelWrap.videoComponentId;
        } else {
            i = 0;
        }
        videoLogger.log(3, tag, i, message);
    }

    @JvmStatic
    public static final void e(String tag, VideoModelWrap videoModelWrap, Object... message) {
        int i;
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        VideoLogger videoLogger = INSTANCE;
        if (videoModelWrap != null) {
            i = videoModelWrap.videoComponentId;
        } else {
            i = 0;
        }
        videoLogger.log(6, tag, i, message);
    }

    @JvmStatic
    public static final void i(String tag, VideoModelWrap videoModelWrap, Object... message) {
        int i;
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        VideoLogger videoLogger = INSTANCE;
        if (videoModelWrap != null) {
            i = videoModelWrap.videoComponentId;
        } else {
            i = 0;
        }
        videoLogger.log(4, tag, i, message);
    }

    @JvmStatic
    public static final void w(String tag, VideoModelWrap videoModelWrap, Object... message) {
        int i;
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        VideoLogger videoLogger = INSTANCE;
        if (videoModelWrap != null) {
            i = videoModelWrap.videoComponentId;
        } else {
            i = 0;
        }
        videoLogger.log(5, tag, i, message);
    }

    private final void log(int i, String str, Object[] objArr) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("video_");
        sb.append(str);
        String strRelease = StringBuilderCache.release(sb);
        if (i != 3) {
            if (i != 4) {
                if (i != 5) {
                    if (i == 6) {
                        BdpLogger.e(strRelease, Arrays.copyOf(objArr, objArr.length));
                        return;
                    }
                    return;
                }
                BdpLogger.w(strRelease, Arrays.copyOf(objArr, objArr.length));
                return;
            }
            BdpLogger.i(strRelease, Arrays.copyOf(objArr, objArr.length));
            return;
        }
        BdpLogger.d(strRelease, Arrays.copyOf(objArr, objArr.length));
    }

    private final void log(int i, String str, int i2, Object[] objArr) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(i2);
        sb.append('_');
        sb.append(str);
        log(i, StringBuilderCache.release(sb), objArr);
    }
}
