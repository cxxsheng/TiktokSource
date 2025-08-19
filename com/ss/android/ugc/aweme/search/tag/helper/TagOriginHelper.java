package com.ss.android.ugc.aweme.search.tag.helper;

import X.C1223340hpZ;
import X.C3271018o;
import android.content.Context;
import android.graphics.PointF;
import android.graphics.RectF;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.search.tag.mob.SearchVisionVideoTagMonitorEvent;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class TagOriginHelper {
    public static final TagOriginHelper INSTANCE = new TagOriginHelper();
    public static boolean LIZ;
    public static float LIZIZ;
    public static float LIZJ;

    public static void LIZJ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (LIZ) {
            return;
        }
        LIZIZ = UIUtils.dip2Px(context, 7.0f);
        LIZJ = UIUtils.dip2Px(context, 22.0f);
        LIZ = true;
    }

    public static boolean LIZIZ(Aweme aweme, String str) {
        String aid = null;
        if (ComplianceServiceProvider.businessService().isGuestMode()) {
            if (C3271018o.LIZ && StringUtilsKt.isNonNullOrEmpty(str)) {
                SearchVisionVideoTagMonitorEvent searchVisionVideoTagMonitorEvent = new SearchVisionVideoTagMonitorEvent();
                if (aweme != null) {
                    aid = aweme.getAid();
                }
                searchVisionVideoTagMonitorEvent.LIZLLL("aweme_id", aid);
                searchVisionVideoTagMonitorEvent.LIZLLL(Scene.SCENE_SERVICE, str);
                searchVisionVideoTagMonitorEvent.LIZLLL("type", "request_intercept_basic");
                searchVisionVideoTagMonitorEvent.post();
            }
            return false;
        }
        if (ComplianceServiceProvider.teenModeService().isTeenModeON()) {
            if (C3271018o.LIZ && StringUtilsKt.isNonNullOrEmpty(str)) {
                SearchVisionVideoTagMonitorEvent searchVisionVideoTagMonitorEvent2 = new SearchVisionVideoTagMonitorEvent();
                if (aweme != null) {
                    aid = aweme.getAid();
                }
                searchVisionVideoTagMonitorEvent2.LIZLLL("aweme_id", aid);
                searchVisionVideoTagMonitorEvent2.LIZLLL(Scene.SCENE_SERVICE, str);
                searchVisionVideoTagMonitorEvent2.LIZLLL("type", "request_intercept_teen");
                searchVisionVideoTagMonitorEvent2.post();
            }
            return false;
        }
        String curUserId = AccountProxyService.userService().getCurUserId();
        Intrinsics.checkNotNullExpressionValue(curUserId, "getCurUserId(...)");
        if (!C1223340hpZ.LIZ(curUserId)) {
            if (C3271018o.LIZ && StringUtilsKt.isNonNullOrEmpty(str)) {
                SearchVisionVideoTagMonitorEvent searchVisionVideoTagMonitorEvent3 = new SearchVisionVideoTagMonitorEvent();
                if (aweme != null) {
                    aid = aweme.getAid();
                }
                searchVisionVideoTagMonitorEvent3.LIZLLL("aweme_id", aid);
                searchVisionVideoTagMonitorEvent3.LIZLLL(Scene.SCENE_SERVICE, str);
                searchVisionVideoTagMonitorEvent3.LIZLLL("type", "request_intercept_user");
                searchVisionVideoTagMonitorEvent3.post();
            }
            return false;
        }
        return true;
    }

    public static RectF LIZ(int i, int i2, int i3, PointF pointF) {
        if (pointF == null) {
            return null;
        }
        if (i3 != 0) {
            if (i3 != 1) {
                return null;
            }
            float f = pointF.x + LIZIZ;
            float f2 = f - i;
            float f3 = pointF.y + LIZJ;
            return new RectF(f2, f3 - i2, f, f3);
        }
        float f4 = pointF.x - LIZIZ;
        float f5 = pointF.y - LIZJ;
        return new RectF(f4, f5, i + f4, i2 + f5);
    }
}
