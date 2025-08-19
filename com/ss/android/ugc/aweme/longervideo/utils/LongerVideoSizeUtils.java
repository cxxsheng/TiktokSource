package com.ss.android.ugc.aweme.longervideo.utils;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import kotlin.jvm.JvmStatic;

/* loaded from: classes45.dex */
public final class LongerVideoSizeUtils {
    public static final /* synthetic */ int LIZ = 0;

    static {
        new LongerVideoSizeUtils();
    }

    @JvmStatic
    public static final boolean LIZ(Aweme aweme) {
        if (aweme != null && aweme.fakeHorizontalInfo != null) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean LIZIZ(Aweme aweme) {
        Integer num;
        if (aweme == null || (num = aweme.horizontalType) == null || num.intValue() != 2 || !LIZ(aweme)) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final boolean LIZJ(Aweme aweme) {
        if (aweme == null || LIZ(aweme)) {
            return false;
        }
        Integer num = aweme.horizontalType;
        if (num == null) {
            Video video = aweme.getVideo();
            if (video == null) {
                return false;
            }
            int width = video.getWidth();
            Video video2 = aweme.getVideo();
            if (video2 == null || width > video2.getHeight()) {
                return false;
            }
            return true;
        }
        if (num.intValue() != 0) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final boolean isHorizontal(Aweme aweme) {
        if (aweme == null || LIZ(aweme)) {
            return false;
        }
        Integer num = aweme.horizontalType;
        if (num == null) {
            Video video = aweme.getVideo();
            if (video == null) {
                return false;
            }
            int width = video.getWidth();
            Video video2 = aweme.getVideo();
            if (video2 == null || width <= video2.getHeight()) {
                return false;
            }
            return true;
        }
        if (num.intValue() != 1) {
            return false;
        }
        return true;
    }
}
