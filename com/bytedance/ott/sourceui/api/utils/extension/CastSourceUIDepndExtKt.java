package com.bytedance.ott.sourceui.api.utils.extension;

import android.content.Context;
import com.bytedance.ott.sourceui.api.bean.ICastLoadingView;
import com.bytedance.ott.sourceui.api.common.CastSourceUIConfig;
import com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIGlobalDepend;
import com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend;
import com.bytedance.ott.sourceui.api.live.base.view.DoubleColorBallAnimationView;
import com.bytedance.ott.sourceui.api.log.CastSourceUIApiAppLogEvent;
import java.util.Map;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class CastSourceUIDepndExtKt {
    public static final boolean isDYApp() {
        if (getAppId() == 1128) {
            return true;
        }
        return false;
    }

    public static final boolean isDYLiteApp() {
        if (getAppId() == 2329) {
            return true;
        }
        return false;
    }

    public static final boolean isHSApp() {
        if (getAppId() == 8663) {
            return true;
        }
        return false;
    }

    public static final boolean isJXApp() {
        if (getAppId() == 568863) {
            return true;
        }
        return false;
    }

    public static final boolean isTTApp() {
        if (getAppId() == 13) {
            return true;
        }
        return false;
    }

    public static final boolean isTTLiteApp() {
        if (getAppId() == 35) {
            return true;
        }
        return false;
    }

    public static final boolean isTTOrLite() {
        if (!isTTApp() && !isTTLiteApp()) {
            return false;
        }
        return true;
    }

    public static final boolean isXgApp() {
        if (getAppId() == 32) {
            return true;
        }
        return false;
    }

    public static final int getAppId() {
        ICastSourceUIGlobalDepend depend;
        CastSourceUIConfig config = CastSourceUIApiAppLogEvent.INSTANCE.getConfig();
        if (config != null && (depend = config.getDepend()) != null) {
            return depend.getAppId();
        }
        return 1128;
    }

    public static final boolean isDYSeriesApp() {
        return ArraysKt___ArraysKt.contains(new Integer[]{1128, 2329, 8663, 568863, 561124, 615883}, Integer.valueOf(getAppId()));
    }

    public static final boolean isLive(ICastSourceUIDepend iCastSourceUIDepend) {
        if (!isNativeLive(iCastSourceUIDepend) && !isSaasLive(iCastSourceUIDepend)) {
            return false;
        }
        return true;
    }

    public static final boolean isLiveOrReplay(ICastSourceUIDepend iCastSourceUIDepend) {
        if (!isLive(iCastSourceUIDepend) && !isReplay(iCastSourceUIDepend)) {
            return false;
        }
        return true;
    }

    public static final boolean isNativeLive(ICastSourceUIDepend iCastSourceUIDepend) {
        if (iCastSourceUIDepend == null || iCastSourceUIDepend.getSceneId() != 104) {
            return false;
        }
        return true;
    }

    public static final boolean isReplay(ICastSourceUIDepend iCastSourceUIDepend) {
        if (iCastSourceUIDepend != null && iCastSourceUIDepend.getSceneId() == 107) {
            return true;
        }
        return false;
    }

    public static final boolean isSaasLive(ICastSourceUIDepend iCastSourceUIDepend) {
        if (iCastSourceUIDepend == null || iCastSourceUIDepend.getSceneId() != 106) {
            return false;
        }
        return true;
    }

    public static final boolean isDYFeed(ICastSourceUIDepend iCastSourceUIDepend) {
        if (isDYSeriesApp() && iCastSourceUIDepend != null && iCastSourceUIDepend.getSceneId() == 109) {
            return true;
        }
        return false;
    }

    public static final boolean isDYMiddleVideo(ICastSourceUIDepend iCastSourceUIDepend) {
        if (isDYSeriesApp() && iCastSourceUIDepend != null && iCastSourceUIDepend.getSceneId() == 101) {
            return true;
        }
        return false;
    }

    public static final boolean isDYSeriesVideo(Integer num) {
        if (isDYSeriesApp() && num != null && num.intValue() == 108) {
            return true;
        }
        return false;
    }

    public static final boolean isDYTeen(ICastSourceUIDepend iCastSourceUIDepend) {
        if (isDYSeriesApp() && iCastSourceUIDepend != null && iCastSourceUIDepend.getSceneId() == 103) {
            return true;
        }
        return false;
    }

    public static final boolean isHubbleAPPFeed(ICastSourceUIDepend iCastSourceUIDepend) {
        if (getAppId() == 615883 && iCastSourceUIDepend != null) {
            if (iCastSourceUIDepend.getSceneId() == 101 || iCastSourceUIDepend.getSceneId() == 109) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static final boolean isJXAppFeed(ICastSourceUIDepend iCastSourceUIDepend) {
        if (getAppId() == 568863 && iCastSourceUIDepend != null) {
            if (iCastSourceUIDepend.getSceneId() == 101 || iCastSourceUIDepend.getSceneId() == 109) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static final boolean isDYLongVideoNewUI(ICastSourceUIDepend iCastSourceUIDepend) {
        Object obj;
        Map<Integer, Object> options;
        if (isDYMiddleVideo(iCastSourceUIDepend)) {
            Object obj2 = null;
            if (iCastSourceUIDepend != null && (options = iCastSourceUIDepend.getOptions()) != null) {
                obj = options.get(100007);
            } else {
                obj = null;
            }
            if (obj instanceof Boolean) {
                obj2 = obj;
            }
            if (Intrinsics.areEqual(obj2, Boolean.TRUE)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static final boolean isDYMiddleVideoNewUI(ICastSourceUIDepend iCastSourceUIDepend) {
        Object obj;
        Map<Integer, Object> options;
        if (isDYMiddleVideo(iCastSourceUIDepend)) {
            Object obj2 = null;
            if (iCastSourceUIDepend != null && (options = iCastSourceUIDepend.getOptions()) != null) {
                obj = options.get(100005);
            } else {
                obj = null;
            }
            if (obj instanceof Boolean) {
                obj2 = obj;
            }
            if (Intrinsics.areEqual(obj2, Boolean.TRUE)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static final boolean isDYSeriesVideo(ICastSourceUIDepend iCastSourceUIDepend) {
        if (isDYSeriesApp() && iCastSourceUIDepend != null && iCastSourceUIDepend.getSceneId() == 108) {
            return true;
        }
        return false;
    }

    public static final ICastLoadingView getLoadingView(ICastSourceUIDepend iCastSourceUIDepend, Context context, ICastLoadingView iCastLoadingView) {
        ICastSourceUIGlobalDepend depend;
        ICastLoadingView hostLoadingView;
        ICastLoadingView hostLoadingView2;
        if (iCastSourceUIDepend != null && (hostLoadingView2 = iCastSourceUIDepend.getHostLoadingView(context)) != null) {
            return hostLoadingView2;
        }
        CastSourceUIConfig config = CastSourceUIApiAppLogEvent.INSTANCE.getConfig();
        if (config != null && (depend = config.getDepend()) != null && (hostLoadingView = depend.getHostLoadingView(context)) != null) {
            return hostLoadingView;
        }
        if (iCastLoadingView == null) {
            return new DoubleColorBallAnimationView(context);
        }
        return iCastLoadingView;
    }
}
