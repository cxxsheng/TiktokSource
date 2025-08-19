package com.ss.android.ugc.aweme.marketing.impl.keva;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.marketing.impl.extension.Extensions;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class ShoppingAppWidgetKeva {
    public static final ShoppingAppWidgetKeva LIZ = new ShoppingAppWidgetKeva();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(359));

    public static Keva LIZJ() {
        Object value = LIZIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (Keva) value;
    }

    @JvmStatic
    public static final String LIZLLL() {
        LIZ.getClass();
        String string = LIZJ().getString("last_session", "");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @JvmStatic
    public static final String LJ() {
        LIZ.getClass();
        String string = LIZJ().getString("last_show_from", "install_self");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public static String LIZ() {
        long j = LIZJ().getLong("1x1_widget_coin_task_show_time", 0L);
        boolean z = LIZJ().getBoolean("is_install_from_1x1_coin", false);
        long jCurrentTimeMillis = System.currentTimeMillis() - j;
        Lazy lazy = Extensions.LIZ;
        long j2 = 60;
        if (jCurrentTimeMillis >= 48 * j2 * 1000 * j2 && !z) {
            return "";
        }
        String string = LIZJ().getString("1x1_widget_coin_task_token", "");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @JvmStatic
    public static final HashMap<String, String> LIZIZ() {
        boolean z;
        Object objFromJson;
        Object obj;
        LIZ.getClass();
        String string = LIZJ().getString("coupon_popup_show_times", "");
        Object map = new HashMap();
        Intrinsics.checkNotNull(string);
        if (string.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            try {
                objFromJson = GsonUtil.getGson().fromJson(string, new TypeToken<HashMap<String, String>>() { // from class: X.08An
                }.getType());
                Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
                try {
                    Result.m1866constructorimpl(Unit.INSTANCE);
                    obj = objFromJson;
                } catch (Throwable th) {
                    th = th;
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.mar.im.kev.sho59", "gcou1popstima", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                    obj = objFromJson;
                    map = obj;
                    return (HashMap) map;
                }
            } catch (Throwable th2) {
                th = th2;
                objFromJson = map;
            }
            map = obj;
        }
        return (HashMap) map;
    }

    @JvmStatic
    public static final void LJI(String session) {
        Intrinsics.checkNotNullParameter(session, "session");
        LIZ.getClass();
        LIZJ().storeString("last_session", session);
    }

    @JvmStatic
    public static final void LJFF(long j, String uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        try {
            HashMap<String, String> mapLIZIZ = LIZIZ();
            if (j != 0) {
                mapLIZIZ.put(uid, String.valueOf(j));
            } else if (mapLIZIZ.containsKey(uid)) {
                mapLIZIZ.remove(uid);
            }
            String json = GsonUtil.getGson().toJson(mapLIZIZ);
            LIZ.getClass();
            LIZJ().storeString("coupon_popup_show_times", json);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.mar.im.kev.sho59", "sacou1popsti", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }
}
