package com.ss.android.ugc.aweme.account.business.popview.forcelogin;

import X.AnonymousClass0891;
import X.C0VW0;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.account.log.AccountLog;
import com.ss.android.ugc.aweme.experiment.NewUserFirstLaunchOptAB;
import com.ss.android.ugc.aweme.utils.DateUtils;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public final class LoginGuidingStrategyData {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS317S0000000_19.get$arr$(242));
    public static HashMap<String, AnonymousClass0891> LIZIZ;
    public static boolean LIZJ;

    public static Keva LIZIZ() {
        return (Keva) LIZ.getValue();
    }

    public static String LIZ() {
        String str;
        AnonymousClass0891 anonymousClass0891;
        String str2;
        AnonymousClass0891 anonymousClass08912;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("scene is ");
        sb.append("force_login_guide");
        sb.append(",style is ");
        HashMap<String, AnonymousClass0891> map = LIZIZ;
        if (map != null && (anonymousClass08912 = map.get("force_login_guide")) != null) {
            str = anonymousClass08912.LIZ;
        } else {
            str = null;
        }
        sb.append(str);
        AccountLog.LIZJ("LoginGuidingStrategyData", StringBuilderCache.release(sb));
        HashMap<String, AnonymousClass0891> map2 = LIZIZ;
        if (map2 == null || (anonymousClass0891 = map2.get("force_login_guide")) == null || (str2 = anonymousClass0891.LIZ) == null) {
            return "";
        }
        return str2;
    }

    public static boolean LIZJ(boolean z) {
        AnonymousClass0891 anonymousClass0891;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        if (NewUserFirstLaunchOptAB.LIZIZ()) {
            AccountLog.LIZJ("LoginGuidingStrategyData", "NewUserFirstLaunchOptAB.isNewUserFirstLaunchOpt() is true");
            LIZJ = false;
            return false;
        }
        AccountLog.LIZJ("LoginGuidingStrategyData", "hasLoadDataFromCache isLogin is " + z);
        if (!z && DateUtils.LIZIZ(System.currentTimeMillis()) - LIZIZ().getInt("key_fetch_login_guide_data_day", -1) >= 1) {
            LIZIZ = null;
            LIZIZ().clear();
            LIZJ = false;
            AccountLog.LIZJ("LoginGuidingStrategyData", "hasLoadDataFromCache fail");
            return false;
        }
        String string = LIZIZ().getString("key_data_cache", "");
        if (string != null && string.length() != 0) {
            LIZIZ = new HashMap<>();
            JSONObject jSONObject = new JSONObject(string);
            Iterator<String> itKeys = jSONObject.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                try {
                    Gson gson = new Gson();
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(next);
                    if (jSONObjectOptJSONObject == null || (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject)) == null) {
                        strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "{}";
                    }
                    anonymousClass0891 = (AnonymousClass0891) gson.fromJson(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, AnonymousClass0891.class);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ac.bu.pop1.for7.log37", "halodfca", "java/lang/Throwable", ProfileManager.VERSION);
                    anonymousClass0891 = null;
                }
                HashMap<String, AnonymousClass0891> map = LIZIZ;
                if (map != null) {
                    map.put(next, anonymousClass0891);
                }
            }
            HashMap<String, AnonymousClass0891> map2 = LIZIZ;
            if (map2 != null && !map2.isEmpty()) {
                LIZJ = true;
                EventBusWrapper.post(new C0VW0());
                AccountLog.LIZJ("LoginGuidingStrategyData", "hasLoadDataFromCache success");
                return true;
            }
            LIZJ = false;
            EventBusWrapper.post(new C0VW0());
            AccountLog.LIZJ("LoginGuidingStrategyData", "hasLoadDataFromCache fail");
            return false;
        }
        LIZJ = false;
        EventBusWrapper.post(new C0VW0());
        AccountLog.LIZJ("LoginGuidingStrategyData", "login_guiding cache is null or empty");
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0160  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZLLL(org.json.JSONObject r32, boolean r33) {
        /*
            Method dump skipped, instructions count: 475
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.account.business.popview.forcelogin.LoginGuidingStrategyData.LIZLLL(org.json.JSONObject, boolean):void");
    }
}
