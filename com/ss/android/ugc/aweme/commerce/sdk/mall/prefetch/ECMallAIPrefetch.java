package com.ss.android.ugc.aweme.commerce.sdk.mall.prefetch;

import O.O;
import X.C0NA8;
import X.C589050Mwm;
import X.C589710Mxq;
import X.C592460N5l;
import X.C593600N9v;
import X.C997103oM;
import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil;
import com.bytedance.android.ec.hybrid.monitor.HybridAppInfoService;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.pitaya.api.PitayaCoreFactory;
import com.bytedance.pitaya.api.mutilinstance.HostSetupListener;
import com.bytedance.pitaya.api.mutilinstance.HostSetupWatcher;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class ECMallAIPrefetch {
    public static long LIZ;
    public static boolean LIZIZ;
    public static volatile long LIZJ;
    public static long LIZLLL;
    public static long LJ;
    public static JSONObject LJFF;
    public static int LJI;
    public static int LJII;
    public static Integer LJIIIIZZ;
    public static final Map<String, Object> LJIIIZ = new LinkedHashMap();
    public static final Lazy LJIIJ = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(559));
    public static final Lazy LJIIJJI = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(557));
    public static final Lazy LJIIL = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(558));
    public static final ECMallAIPrefetch$hostSetupListener$1 LJIILIIL = new HostSetupListener() { // from class: com.ss.android.ugc.aweme.commerce.sdk.mall.prefetch.ECMallAIPrefetch$hostSetupListener$1
        @Override // com.bytedance.pitaya.api.mutilinstance.HostSetupListener
        public void onHostSetup(boolean z) {
            if (z) {
                boolean z2 = ECMallAIPrefetch.LIZIZ;
                ECMallAIPrefetch.LIZLLL = System.currentTimeMillis();
            }
            HostSetupWatcher.INSTANCE.unregisterHostSetupListener(this);
        }
    };
    public static String LJIILJJIL;

    public static int LIZJ() {
        return ((Number) LJIIJJI.getValue()).intValue();
    }

    public static C589710Mxq LIZLLL() {
        return (C589710Mxq) ((ConcurrentHashMap) LJIIL.getValue()).get("homepage");
    }

    public static void LJII() {
        if (LIZJ == 0) {
            return;
        }
        ThreadPoolHelper.getIOExecutor().submit(new Runnable() { // from class: X.0Mxn
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Lazy lazy = ECMallLogUtil.LIZ;
                ECMallLogUtil.LIZLLL(C584270Mp4.LIZIZ, "unRegisterPitaya");
                PitayaCoreFactory.getCore("1128").removeMessageHandler("commerce_predict_load_bottom_tab_mall");
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00cb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.Map LIZIZ() {
        /*
            com.bytedance.android.shopping.api.mall.IECNativeHomeService r0 = com.bytedance.android.shopping.mall.impl.IECNativeMallHomePageServiceImpl.LJIILJJIL()
            if (r0 == 0) goto L10
            r0.LJIIIZ()
            X.0N9t r1 = X.C593580N9t.LIZ
            java.lang.String r0 = "a1.b250658.c0.d0"
            r1.LIZ(r0)
        L10:
            java.util.Map<java.lang.String, java.lang.Object> r2 = com.ss.android.ugc.aweme.commerce.sdk.mall.prefetch.ECMallAIPrefetch.LJIIIZ
            r0 = r2
            java.util.LinkedHashMap r0 = (java.util.LinkedHashMap) r0
            r0.clear()
            java.lang.String r1 = X.C0NFX.LIZ()
            java.lang.String r0 = "enter_from"
            r2.put(r0, r1)
            com.ss.android.ugc.aweme.commerce.sdk.mall.prefetch.ECMallAIPrefetch.LJIILJJIL = r1
            java.lang.String r1 = "page_name"
            java.lang.String r0 = "xtab_homepage"
            r2.put(r1, r0)
            r5 = 1
            java.lang.Integer r1 = java.lang.Integer.valueOf(r5)
            java.lang.String r0 = "is_ai_prefetch"
            r2.put(r0, r1)
            java.lang.Float r0 = X.C555301zI.LIZ()
            if (r0 == 0) goto L47
            float r0 = r0.floatValue()
            java.lang.String r1 = "ec_device_score"
            java.lang.String r0 = java.lang.String.valueOf(r0)
            r2.put(r1, r0)
        L47:
            android.app.Activity r4 = com.ss.android.ugc.aweme.utils.ActivityStack.getMainActivity()
            boolean r0 = r4 instanceof androidx.fragment.app.FragmentActivity
            if (r0 == 0) goto Lca
            r0 = r4
            androidx.fragment.app.FragmentActivity r0 = (androidx.fragment.app.FragmentActivity) r0
            com.ss.android.ugc.aweme.feed.model.Aweme r1 = X.C2002107m4.al1(r0)
            boolean r0 = r1.isLive()
            r3 = 0
            if (r0 == 0) goto Lcd
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r0 = r1.getLiveRoom()
            if (r0 == 0) goto L71
            long r0 = r0.getId()
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            java.lang.String r1 = r0.toString()
        L6f:
            if (r1 != 0) goto L73
        L71:
            java.lang.String r1 = ""
        L73:
            java.lang.String r0 = "group_id"
            r2.put(r0, r1)
            com.ss.android.ugc.aweme.commerce.sdk.mall.entrance.helper.MallRecommendInfoHelper r1 = new com.ss.android.ugc.aweme.commerce.sdk.mall.entrance.helper.MallRecommendInfoHelper
            r1.<init>(r2)
            com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility r0 = com.ss.android.ugc.aweme.ability.EzHomePage.getTopTabAbility()
            if (r0 == 0) goto Lcb
            java.lang.String r0 = r0.currentShowTab()
        L87:
            java.util.Map r1 = r1.LIZ(r0, r3, r5)
            if (r1 == 0) goto L98
            boolean r0 = r1.isEmpty()
            r0 = r0 ^ 1
            if (r0 != r5) goto L98
            r2.putAll(r1)
        L98:
            boolean r0 = X.C0NA8.LJFF()
            if (r0 == 0) goto Lc1
            com.ss.android.ugc.aweme.commerce.sdk.mall.multitab.model.TabListBffData r0 = X.C592530N5s.LIZLLL(r4)
            if (r0 == 0) goto Lc1
            com.ss.android.ugc.aweme.commerce.sdk.mall.multitab.model.TabList r0 = r0.getLynxData()
            if (r0 == 0) goto Lc1
            com.ss.android.ugc.aweme.commerce.sdk.mall.multitab.model.NextShowTabConfig r0 = r0.getNextShowTabConfig()
            if (r0 == 0) goto Lc1
            java.lang.String r1 = com.ss.android.ugc.aweme.utils.FormatExtensionKtKt.toJSONString(r0)
            if (r1 == 0) goto Lc1
            int r0 = r1.length()
            if (r0 == 0) goto Lc1
            java.lang.String r0 = "top_multi_tab_config"
            r2.put(r0, r1)
        Lc1:
            X.C0NA8.LIZLLL(r2)
            X.C593480N9j.LIZ(r2)
            X.C593550N9q.LIZ(r2)
        Lca:
            return r2
        Lcb:
            r0 = r3
            goto L87
        Lcd:
            java.lang.String r1 = r1.getAid()
            goto L6f
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commerce.sdk.mall.prefetch.ECMallAIPrefetch.LIZIZ():java.util.Map");
    }

    public static void LJI(JSONObject jSONObject) {
        int iIntValue;
        int iNextInt = Random.Default.nextInt(100);
        int i = 10;
        if (C593600N9v.LIZ == null) {
            C593600N9v.LIZ = Integer.valueOf(SettingsManager.getInstance().getIntValue("ecom_mall_prefetch_sample", 10));
        }
        Integer num = C593600N9v.LIZ;
        if (num != null && (iIntValue = num.intValue()) > 0) {
            i = iIntValue;
        }
        int i2 = iNextInt % i;
        if (HybridAppInfoService.INSTANCE.isLocalTest() || i2 == 0) {
            C589050Mwm c589050Mwm = C589050Mwm.LIZ;
            C592460N5l.LIZ.getClass();
            C589050Mwm.LIZIZ(c589050Mwm, jSONObject, C592460N5l.LIZ().LJIILLIIL(), false, 12);
        }
    }

    public static Integer LIZ(boolean z) {
        String str;
        long jCurrentTimeMillis = System.currentTimeMillis();
        C589710Mxq c589710MxqLIZLLL = LIZLLL();
        Object value = LJIIJ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        String curUserId = ((IAccountUserService) value).getCurUserId();
        if (curUserId == null) {
            curUserId = "";
        }
        if (c589710MxqLIZLLL != null && !Intrinsics.areEqual(curUserId, c589710MxqLIZLLL.LJ)) {
            LJIIIIZZ = 7;
            return 7;
        }
        if (z) {
            if (c589710MxqLIZLLL != null) {
                if (jCurrentTimeMillis - c589710MxqLIZLLL.LIZJ < LIZ * 1000) {
                    LJIIIIZZ = 5;
                    return 5;
                }
                if (jCurrentTimeMillis - c589710MxqLIZLLL.LIZJ >= LIZ * 1000) {
                    LJIIIIZZ = 6;
                    return 6;
                }
            }
        } else if (c589710MxqLIZLLL == null) {
            if (LIZIZ) {
                LJIIIIZZ = 2;
                return 2;
            }
        } else {
            if (jCurrentTimeMillis - c589710MxqLIZLLL.LIZJ >= LIZ * 1000) {
                LJIIIIZZ = 3;
                return 3;
            }
            if (c589710MxqLIZLLL.LJII != null) {
                LJIIIIZZ = 4;
                return 4;
            }
            if (c589710MxqLIZLLL != null && (str = c589710MxqLIZLLL.LIZLLL) != null && str.length() != 0) {
                LJIIIIZZ = 1;
                return 1;
            }
        }
        return null;
    }

    public static void LJ(int i) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.putOpt("EVENT_ORIGIN_FEATURE", "TEMAI");
        jSONObject.putOpt("type", "CLIENT_AI_LOG");
        jSONObject.putOpt("t_app_launch_time", Long.valueOf(C997103oM.LIZ.LJIIIIZZ));
        jSONObject.putOpt("t_register_pitaya_ready", Long.valueOf(System.currentTimeMillis()));
        jSONObject.putOpt("status", Integer.valueOf(i));
        if (i == 102) {
            LJI(jSONObject);
            return;
        }
        if (i == 103) {
            jSONObject.putOpt("is_mall_multi_tab", Integer.valueOf(C0NA8.LJFF() ? 1 : 0));
            LJI(jSONObject);
            return;
        }
        jSONObject.putOpt("t_register_pitaya_ready", Long.valueOf(LIZJ));
        jSONObject.putOpt("t_pitaya_message_completion", Long.valueOf(LJ));
        jSONObject.putOpt("t_pitaya_ready_completion", Long.valueOf(LIZLLL));
        jSONObject.putOpt("prefetch_current_count", Integer.valueOf(LJI));
        jSONObject.putOpt("prefetch_max_count", Integer.valueOf(LIZJ()));
        LJI(jSONObject);
    }

    public static void LJFF(int i, String str, JSONObject jSONObject) {
        Thread looperThread;
        boolean z;
        Iterator<String> itKeys;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (jSONObject != null && (itKeys = jSONObject.keys()) != null) {
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                eventMapBuilderNewBuilder.appendParam(O.C("ai_prefetch_", next), jSONObject.opt(next));
            }
        }
        eventMapBuilderNewBuilder.appendParam("status", i);
        eventMapBuilderNewBuilder.appendParam("prefetch_current_count", LJI);
        eventMapBuilderNewBuilder.appendParam("prefetch_max_count", LIZJ());
        Thread threadCurrentThread = ThreadMethodProxy.currentThread();
        Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        if (looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper != null) {
            looperThread = ThreadMethodProxy.getLooperThread(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper);
        } else {
            looperThread = null;
        }
        if (threadCurrentThread == looperThread) {
            z = true;
        } else {
            z = false;
        }
        eventMapBuilderNewBuilder.appendParam("is_main_thread", Boolean.valueOf(z));
        eventMapBuilderNewBuilder.appendParam("EVENT_ORIGIN_FEATURE", "TEMAI");
        if (str != null && str.length() != 0) {
            eventMapBuilderNewBuilder.appendParam("error_info", str);
        }
        LJ(i);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("commerce_preload_mall_prefetch_event", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.commerce.sdk.mall.prefetch.ECMallAIPrefetch", "com.ss.android.ugc.aweme.commerce.sdk.mall.prefetch.ECMallAIPrefetch", "reportPrefetchEvent", "(ILorg/json/JSONObject;Ljava/lang/String;)V", "0");
    }
}
