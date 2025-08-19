package com.bytedance.android.livesdk.model;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.LIVE_LOAD_MORE_INHIBITION;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class LoadMoreConfig {
    public static final LoadMoreConfig INSTANCE = new LoadMoreConfig();

    static {
        new ThreadLocal();
    }

    public final boolean isEnableLoadMoreInhibitionDelay() {
        if (LIVE_LOAD_MORE_INHIBITION.INSTANCE.getValue().intValue() > 0) {
            return true;
        }
        return false;
    }

    public final boolean isLoadMoreInhibitionDelayAllWidget() {
        Integer value = LIVE_LOAD_MORE_INHIBITION.INSTANCE.getValue();
        if (value != null && value.intValue() == 3) {
            return true;
        }
        return false;
    }

    public final boolean isLoadMoreInhibitionDelayNextRoom() {
        Integer value = LIVE_LOAD_MORE_INHIBITION.INSTANCE.getValue();
        if (value != null && value.intValue() == 4) {
            return true;
        }
        return false;
    }

    public final boolean isLoadMoreInhibitionDelayP1Widget() {
        Integer value = LIVE_LOAD_MORE_INHIBITION.INSTANCE.getValue();
        if (value != null && value.intValue() == 1) {
            return true;
        }
        return false;
    }

    public final boolean isLoadMoreInhibitionDelayP2Widget() {
        Integer value = LIVE_LOAD_MORE_INHIBITION.INSTANCE.getValue();
        if (value != null && value.intValue() == 2) {
            return true;
        }
        return false;
    }

    public final void log(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        ALogger.d("LoadMoreInhibition", msg);
    }
}
