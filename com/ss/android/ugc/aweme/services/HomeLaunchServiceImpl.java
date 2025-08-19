package com.ss.android.ugc.aweme.services;

import X.C0ITO;
import X.C1258750ikg;
import X.C1261570ipE;
import X.C1261760ipX;
import X.C1261790ipa;
import X.C1261800ipb;
import X.C1262510iqk;
import X.C1262610iqu;
import X.C1262850irI;
import X.C1263480isJ;
import X.C1268570j0W;
import X.C1274950jAo;
import X.C1282220jMX;
import X.C664002bj;
import X.InterfaceC1262660iqz;
import android.app.Application;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.libcore.perfcollector.ScalpelMemoryPerfCollector;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.applog.TeaAgent;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.scalpel.VideoUploadAB;
import com.ss.android.ugc.aweme.service.HomeLaunchService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Single;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS27S0000100_27;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public final class HomeLaunchServiceImpl implements HomeLaunchService {
    public static volatile HomeLaunchServiceImpl singletonServiceImplInstanceOfSPI;
    public final long CLICK_INTERVAL = 60000;
    public long lastVideoFeedbackClick = -1;
    public final String FEEDBACK_CHANNEL_OUTER_TEST = "outer_test";
    public final String FEEDBACK_CHANNEL_VIDEO_OLD = "video_old";

    public static HomeLaunchServiceImpl createNewServiceImplInstanceForSPI() {
        if (singletonServiceImplInstanceOfSPI == null) {
            synchronized (HomeLaunchServiceImpl.class) {
                if (singletonServiceImplInstanceOfSPI == null) {
                    singletonServiceImplInstanceOfSPI = new HomeLaunchServiceImpl();
                }
            }
        }
        return singletonServiceImplInstanceOfSPI;
    }

    @Override // com.ss.android.ugc.aweme.service.HomeLaunchService
    public void videoFeedbackAction() {
        if (!AccountProxyService.userService().isLogin()) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.lastVideoFeedbackClick < this.CLICK_INTERVAL) {
            return;
        }
        this.lastVideoFeedbackClick = jCurrentTimeMillis;
        if (VideoUploadAB.LIZ()) {
            Single singleDelay = Single.just(1).observeOn(Schedulers.io()).delay(10L, TimeUnit.SECONDS);
            final ALambdaS27S0000100_27 aLambdaS27S0000100_27 = new ALambdaS27S0000100_27(jCurrentTimeMillis, 1);
            singleDelay.subscribe(new Consumer(aLambdaS27S0000100_27) { // from class: com.ss.android.ugc.aweme.services.HomeLaunchServiceImpl$sam$io_reactivex_functions_Consumer$0
                public final /* synthetic */ Function1 function;

                {
                    Intrinsics.checkNotNullParameter(aLambdaS27S0000100_27, "function");
                    this.function = aLambdaS27S0000100_27;
                }

                @Override // io.reactivex.functions.Consumer
                public final /* synthetic */ void accept(Object obj) {
                    this.function.invoke(obj);
                }
            });
        }
        C0ITO.LIZ.LIZ().post(new Runnable() { // from class: com.ss.android.ugc.aweme.services.HomeLaunchServiceImpl.videoFeedbackAction.2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                C1258750ikg.h.LJIILLIIL();
                C664002bj.LIZIZ("video_action_scene");
                if (C1261570ipE.LIZIZ()) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("feedback_channel", HomeLaunchServiceImpl.this.FEEDBACK_CHANNEL_VIDEO_OLD);
                    C1261570ipE.LIZLLL(C1282220jMX.LJJJJLI, System.currentTimeMillis(), jSONObject, null);
                }
            }
        });
    }

    public static HomeLaunchService createHomeLaunchServicebyMonsterPlugin(boolean z) {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(HomeLaunchService.class, z);
        if (serviceFromMap != null) {
            return (HomeLaunchService) serviceFromMap;
        }
        return createNewServiceImplInstanceForSPI();
    }

    @Override // com.ss.android.ugc.aweme.service.HomeLaunchService
    public void videoFeedbackForOuter(final String str, final String str2) {
        if (!AccountProxyService.userService().isLogin()) {
            return;
        }
        C0ITO.LIZ.LIZ().post(new Runnable() { // from class: com.ss.android.ugc.aweme.services.HomeLaunchServiceImpl.videoFeedbackForOuter.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                if (VideoUploadAB.LIZ()) {
                    try {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        String serverDeviceId = TeaAgent.getServerDeviceId();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("outer_test_feedback_click:");
                        sb.append(serverDeviceId);
                        sb.append('_');
                        sb.append(jCurrentTimeMillis);
                        C1274950jAo.LIZ(StringBuilderCache.release(sb), C1263480isJ.LIZIZ().LIZ(), 0);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ser.HomeLaunchServiceImpl$videoFeedbackForOuter$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                }
                C1258750ikg.h.LJIILLIIL();
                C664002bj.LIZIZ("video_action_out_scene");
                if (C1261570ipE.LIZIZ()) {
                    JSONObject jSONObject = new JSONObject();
                    String str3 = str;
                    String str4 = "";
                    if (str3 == null) {
                        str3 = "";
                    }
                    jSONObject.put("feedback_id", str3);
                    String str5 = str2;
                    if (str5 != null) {
                        str4 = str5;
                    }
                    jSONObject.put("post_id", str4);
                    jSONObject.put("feedback_channel", this.FEEDBACK_CHANNEL_OUTER_TEST);
                    C1261570ipE.LIZLLL(C1282220jMX.LJJJJLI, System.currentTimeMillis(), jSONObject, null);
                }
                HomeLaunchServiceImpl homeLaunchServiceImpl = this;
                homeLaunchServiceImpl.sendFeedbackEvent(str, homeLaunchServiceImpl.FEEDBACK_CHANNEL_OUTER_TEST);
            }
        });
    }

    public final void sendFeedbackEvent(String str, String str2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        if (str == null) {
            str = "";
        }
        jSONObject.put("feedback_id", str);
        if (str2 == null) {
            str2 = "";
        }
        jSONObject.put("feedback_channel", str2);
        ScalpelMemoryPerfCollector.LIZ.getClass();
        jSONObject.put("memory_level", Float.valueOf(ScalpelMemoryPerfCollector.LJ(false).LIZLLL));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("scalpel_feedback_event", jSONObject, "com.ss.android.ugc.aweme.services.HomeLaunchServiceImpl", "com.ss.android.ugc.aweme.services.HomeLaunchServiceImpl", "sendFeedbackEvent", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    @Override // com.ss.android.ugc.aweme.service.HomeLaunchService
    public void dumpAndUploadHprof(String scene, int i, float f) {
        Map<Integer, String> map;
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (C1268570j0W.LIZIZ() > f) {
            C1262610iqu c1262610iqu = C1262610iqu.LIZIZ;
            InterfaceC1262660iqz interfaceC1262660iqzLIZ = c1262610iqu.LIZ(2);
            if (interfaceC1262660iqzLIZ == null || !interfaceC1262660iqzLIZ.isOpen()) {
                Application application = ApplicationHolder.getApplication();
                Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
                C1261790ipa.LIZ(application);
                InterfaceC1262660iqz interfaceC1262660iqzLIZ2 = c1262610iqu.LIZ(2);
                if (interfaceC1262660iqzLIZ2 == null || !interfaceC1262660iqzLIZ2.isOpen()) {
                    C1261800ipb c1261800ipb = c1262610iqu.LIZ;
                    if (c1261800ipb != null && (map = c1261800ipb.LJI) != null) {
                        C1262510iqk c1262510iqk = new C1262510iqk();
                        c1262510iqk.LJI();
                        String json = GsonProtectorUtils.toJson(C1261760ipX.LIZ, c1262510iqk);
                        Intrinsics.checkNotNullExpressionValue(json, "GsonUtil.getGson().toJson(this)");
                        map.put(2, json);
                    }
                    c1262610iqu.LJ();
                }
                interfaceC1262660iqzLIZ = c1262610iqu.LIZ(2);
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("sub_type", scene);
            C1262850irI.LIZJ(i, linkedHashMap);
            if (interfaceC1262660iqzLIZ != null) {
                interfaceC1262660iqzLIZ.LIZJ(AppContextManager.INSTANCE.getApplicationContext(), linkedHashMap, false);
            }
            C0ITO.LIZ.LIZ().postDelayed(new Runnable() { // from class: com.ss.android.ugc.aweme.services.HomeLaunchServiceImpl.dumpAndUploadHprof.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1262610iqu.LIZIZ.LIZLLL();
                }
            }, 60000L);
        }
    }
}
