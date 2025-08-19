package com.ss.android.ugc.aweme.lancet.refact;

import X.C19818512Zg;
import X.C21686319nG;
import X.C686502fM;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.ab.ScrollBgTaskOptAB;
import com.ss.android.ugc.aweme.common.IMobClickInvoker;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import me.ele.lancet.base.Origin;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public class MobClickInvoker implements IMobClickInvoker {
    public static final Set<String> REAL_TIME_EVENT_SET;
    public static Boolean muteV1LogExperimentValue;
    public static volatile MobClickInvoker singletonServiceImplInstanceOfSPI;

    public static MobClickInvoker createNewServiceImplInstanceForSPI() {
        if (singletonServiceImplInstanceOfSPI == null) {
            synchronized (MobClickInvoker.class) {
                if (singletonServiceImplInstanceOfSPI == null) {
                    singletonServiceImplInstanceOfSPI = new MobClickInvoker();
                }
            }
        }
        return singletonServiceImplInstanceOfSPI;
    }

    /* loaded from: classes.dex */
    public static class OnEventV3BundleRunnable implements Runnable {
        public CallbackRunnable _d_p;
        public final Bundle data;
        public final String eventName;

        @Override // java.lang.Runnable
        public void run() {
            try {
                TrackerAttributionWrapper.LIZ(this.eventName, this.data, "com.ss.android.ugc.aweme.lancet.refact.MobClickInvoker", "com.ss.android.ugc.aweme.lancet.refact.MobClickInvoker$OnEventV3BundleRunnable", "run", "()V");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.la.ref5.mob13", "ru", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }

        public OnEventV3BundleRunnable(String str, Bundle bundle) {
            this.eventName = str;
            this.data = bundle;
        }
    }

    /* loaded from: classes.dex */
    public static class OnEventV3JsonRunnable implements Runnable {
        public CallbackRunnable _d_p;
        public final String eventName;
        public final JSONObject jsonObject;

        @Override // java.lang.Runnable
        public void run() {
            try {
                TrackerAttributionWrapper.appLogNewUtilsOnEventV3(this.eventName, this.jsonObject, "com.ss.android.ugc.aweme.lancet.refact.MobClickInvoker", "com.ss.android.ugc.aweme.lancet.refact.MobClickInvoker$OnEventV3JsonRunnable", "run", "()V", "0");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.la.ref5.mob15", "ru", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }

        public OnEventV3JsonRunnable(String str, JSONObject jSONObject) {
            this.eventName = str;
            this.jsonObject = jSONObject;
        }
    }

    /* loaded from: classes.dex */
    public static class OnEventV3MapRunnable implements Runnable {
        public CallbackRunnable _d_p;
        public final String eventName;
        public final Map<String, String> map;

        @Override // java.lang.Runnable
        public void run() {
            try {
                TrackerAttributionWrapper.LIZJ(this.eventName, "com.ss.android.ugc.aweme.lancet.refact.MobClickInvoker", "com.ss.android.ugc.aweme.lancet.refact.MobClickInvoker$OnEventV3MapRunnable", "run", "()V", "0", this.map);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.la.ref5.mob22", "ru", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }

        public OnEventV3MapRunnable(String str, Map<String, String> map) {
            this.eventName = str;
            this.map = map;
        }
    }

    /* loaded from: classes.dex */
    public static class WrappedEventRunnable implements Runnable {
        public CallbackRunnable _d_p;
        public String category;
        public String eventName;
        public JSONObject extJson;
        public long extValue;
        public String labelName;
        public String value;

        @Override // java.lang.Runnable
        public void run() {
            try {
                C19818512Zg.onEvent(AppContextManager.INSTANCE.getApplicationContext(), this.category, this.eventName, this.labelName, Long.parseLong(this.value), this.extValue, this.extJson);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.la.ref5.mob23", "ru", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }

        public WrappedEventRunnable(String str, String str2, String str3, String str4, long j, JSONObject jSONObject) {
            this.category = str;
            this.eventName = str2;
            this.labelName = str3;
            this.value = str4;
            this.extValue = j;
            this.extJson = jSONObject;
        }
    }

    public static boolean getMuteV1LogExperimentValue() {
        if (muteV1LogExperimentValue == null || C686502fM.LIZIZ) {
            muteV1LogExperimentValue = Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "mute_v1_log", 31744, false));
            C686502fM.LIZIZ = false;
        }
        return muteV1LogExperimentValue.booleanValue();
    }

    static {
        HashSet hashSet = new HashSet();
        REAL_TIME_EVENT_SET = hashSet;
        hashSet.add("realtime_click");
        hashSet.add("realtime_report");
        hashSet.add("product_entrance_click");
        hashSet.add("livesdk_click_product");
        hashSet.add("order_submit_success");
        hashSet.add("click_wish_button");
        hashSet.add("click_add_to_cart");
        hashSet.add("livesdk_click_add_to_cart");
        hashSet.add("click_product");
        hashSet.add("page_view");
        hashSet.add("special_page_view");
        hashSet.add("click_goods");
        hashSet.add("click_ecom_dislike");
        hashSet.add("commodity_duration");
        hashSet.add("enter_order_detail");
        hashSet.add("click_coupon_entry");
        hashSet.add("click_address_entry");
        hashSet.add("click_product_service");
        hashSet.add("convert");
        hashSet.add("pitaya_realtime_feature");
        muteV1LogExperimentValue = null;
    }

    public static IMobClickInvoker createIMobClickInvokerbyMonsterPlugin(boolean z) {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IMobClickInvoker.class, z);
        if (serviceFromMap != null) {
            return (IMobClickInvoker) serviceFromMap;
        }
        return createNewServiceImplInstanceForSPI();
    }

    @Override // com.ss.android.ugc.aweme.common.IMobClickInvoker
    public boolean invokeAndInterceptOnEventV3(String str) {
        FindMob.check(str);
        if (REAL_TIME_EVENT_SET.contains(str) || !ScrollBgTaskOptAB.LIZ() || !C21686319nG.LIZJ().LIZJ) {
            return false;
        }
        C21686319nG.LIZJ().LIZIZ(new OnEventV3JsonRunnable(str, new JSONObject()));
        return true;
    }

    @Override // com.ss.android.ugc.aweme.common.IMobClickInvoker
    public boolean invokeAndInterceptOnEventV3(String str, Map<String, String> map) {
        FindMob.check(str);
        if (REAL_TIME_EVENT_SET.contains(str) || !ScrollBgTaskOptAB.LIZ() || !C21686319nG.LIZJ().LIZJ) {
            return false;
        }
        C21686319nG.LIZJ().LIZIZ(new OnEventV3MapRunnable(str, map));
        return true;
    }

    @Override // com.ss.android.ugc.aweme.common.IMobClickInvoker
    public boolean invokeAndInterceptOnEventV3(String str, JSONObject jSONObject) {
        FindMob.check(str);
        if (REAL_TIME_EVENT_SET.contains(str) || !ScrollBgTaskOptAB.LIZ() || !C21686319nG.LIZJ().LIZJ) {
            return false;
        }
        C21686319nG.LIZJ().LIZIZ(new OnEventV3JsonRunnable(str, jSONObject));
        return true;
    }

    @Override // com.ss.android.ugc.aweme.common.IMobClickInvoker
    public boolean invokeAndInterceptOnEventV3(String str, Bundle bundle) {
        FindMob.check(str);
        if (REAL_TIME_EVENT_SET.contains(str)) {
            Origin.callVoid();
            return false;
        }
        if (!ScrollBgTaskOptAB.LIZ() || !C21686319nG.LIZJ().LIZJ) {
            return false;
        }
        C21686319nG.LIZJ().LIZIZ(new OnEventV3BundleRunnable(str, bundle));
        return true;
    }

    @Override // com.ss.android.ugc.aweme.common.IMobClickInvoker
    public boolean invokeAndInterceptOnEvent(String str, String str2, String str3, String str4, long j, JSONObject jSONObject) {
        Set<String> set;
        FindMob.check(str2);
        if (getMuteV1LogExperimentValue() && (set = MobClickFilter.FILTER.get(str2)) != null && set.contains(str3)) {
            return true;
        }
        if (REAL_TIME_EVENT_SET.contains(str2) || !ScrollBgTaskOptAB.LIZ() || !C21686319nG.LIZJ().LIZJ) {
            return false;
        }
        C21686319nG.LIZJ().LIZIZ(new WrappedEventRunnable(str, str2, str3, str4, j, jSONObject));
        return true;
    }
}
