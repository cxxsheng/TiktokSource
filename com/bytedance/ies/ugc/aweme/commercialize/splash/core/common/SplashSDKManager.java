package com.bytedance.ies.ugc.aweme.commercialize.splash.core.common;

import X.C0VVW;
import X.C1279030jHO;
import X.C18ON;
import X.C18T0;
import X.C18TL;
import X.C18TO;
import X.C18UD;
import X.C18VN;
import X.C18WB;
import X.C18WQ;
import X.C18WZ;
import X.C18X5;
import X.C18X8;
import X.C1CIH;
import X.C21332718Tq;
import X.C21333918Uc;
import X.C21338918Wa;
import X.C21339318We;
import X.C21339818Wj;
import X.C2405641Izf;
import X.C997103oM;
import X.InterfaceC21332318Tm;
import X.InterfaceC21348718Zu;
import X.InterfaceC21357518bK;
import X.InterfaceC21363218cF;
import Y.AContinuationS688S0100000_44;
import Y.AObjectS135S0000000_44;
import Y.ARunnableS166S0000000_44;
import Y.ARunnableS380S0100000_44;
import android.content.Context;
import android.graphics.Typeface;
import android.hardware.Sensor;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.Pair;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.entry.api.device.info.SensorEntry;
import com.bytedance.bpea.entry.api.device.info.TelephonyManagerEntry;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.font.DuxFontHelper;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.ies.android.base.runtime.thread.ThreadUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.commercialize.splash.api.SplashAdApi;
import com.bytedance.ies.ugc.aweme.commercialize.splash.core.InnerService;
import com.bytedance.ies.ugc.aweme.commercialize.splash.init.SplashAdInitParamsDependManager;
import com.bytedance.ies.ugc.aweme.commercialize.splash.init.interceptor.SplashAdInterceptorManager;
import com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashAdServices;
import com.bytedance.ies.ugc.aweme.commercialize.splash.util.SplashAdLogger;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.downloadlib.TTDownloader;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.ad.base.log.AdALogHelper;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.miniapp_api.MicroConstants;
import com.ss.android.ugc.aweme.miniapp_api.services.MiniAppServiceProxy;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.android.ugc.quota.BDNetworkTagManager;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes40.dex */
public final class SplashSDKManager {
    public static final C1279030jHO LIZJ = InnerService.LIZIZ.LIZ();
    public static boolean LIZLLL = false;
    public C18WQ LIZ;
    public boolean LIZIZ;

    public static class SplashNetWorkDependImpl extends C18WB {
        @Override // X.C18WB
        public final String LIZ() {
            return SplashAdApi.LIZ;
        }

        @Override // X.C18WB
        public final Map<String, String> LIZIZ() {
            HashMap map = new HashMap();
            Pair<String, String> pairBuildBDNetworkTag = BDNetworkTagManager.getInstance().buildBDNetworkTag(new BDNetworkTagContextProviderAdapter() { // from class: com.bytedance.ies.ugc.aweme.commercialize.splash.core.common.SplashSDKManager.SplashNetWorkDependImpl.1
                @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
                public final int triggerType() {
                    return 0;
                }
            });
            map.put(pairBuildBDNetworkTag.first, pairBuildBDNetworkTag.second);
            return map;
        }

        @Override // X.C18WB
        public final Map<String, String> LJ() {
            String str;
            Map<String, C18T0> map = SplashAdInterceptorManager.LIZ;
            kotlin.Pair pairLJII = SplashAdInterceptorManager.LJII(ActivityStack.getMainActivity());
            HashMap map2 = new HashMap();
            if (((Boolean) pairLJII.getFirst()).booleanValue()) {
                str = "0";
            } else {
                str = ProfileManager.VERSION;
            }
            map2.put("can_show_topview", str);
            map2.put("topview_fail_reason", String.valueOf(pairLJII.getSecond()));
            return map2;
        }

        @Override // X.C18WB
        public final Map<String, String> LIZJ() {
            HashMap map = new HashMap();
            C0VVW fastLocalUser = AccountProxyService.userService().getFastLocalUser();
            if (fastLocalUser != null) {
                map.put("user_period", Integer.toString(fastLocalUser.LJFF()));
            }
            if (LargeFontModeService.LIZ().isElderModeEnable()) {
                map.put("is_old_mode", ProfileManager.VERSION);
            }
            String curUserId = AccountProxyService.userService().getCurUserId();
            if (!TextUtils.isEmpty(curUserId)) {
                map.put("user_id", curUserId);
            }
            return map;
        }

        @Override // X.C18WB
        public final Map<String, String> LIZLLL() {
            HashMap map = new HashMap();
            JSONObject downloadModelInfoWithoutSettings = TTDownloader.inst(ApplicationHolder.getApplication()).getDownloadModelInfoWithoutSettings();
            if (downloadModelInfoWithoutSettings != null) {
                Iterator<String> itKeys = downloadModelInfoWithoutSettings.keys();
                while (itKeys.hasNext()) {
                    try {
                        String next = itKeys.next();
                        map.put(next, String.valueOf(downloadModelInfoWithoutSettings.get(next)));
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.com1.spl.co.com.spl64", "apdowitma", "java/lang/Exception", ProfileManager.VERSION);
                        AdALogHelper.LJ("SplashSDKManager", e);
                    }
                }
            }
            return map;
        }

        public SplashNetWorkDependImpl(int i) {
        }

        @Override // X.C18WB
        public final void LJFF(final String str) {
            Lego.TaskTransaction taskTransaction = Lego.INSTANCE.taskTransaction();
            taskTransaction.addTask(new LegoTask() { // from class: com.bytedance.ies.ugc.aweme.commercialize.splash.core.common.SplashSDKManager.8
                @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Worker
                public final /* synthetic */ Worker.Result doWork() {
                    return LegoTask.CC.$default$doWork(this);
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
                public final /* synthetic */ Condition getCondition() {
                    return LegoTask.CC.$default$getCondition(this);
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
                public final /* synthetic */ int getPriority() {
                    return LegoTask.CC.$default$getPriority(this);
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
                public final /* synthetic */ ResourceType getResourceType() {
                    return LegoTask.CC.$default$getResourceType(this);
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
                public final /* synthetic */ ScheduleType getScheduleType() {
                    return LegoTask.CC.$default$getScheduleType(this);
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoTask
                public final /* synthetic */ int getState() {
                    return LegoTask.CC.$default$getState(this);
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
                public final /* synthetic */ Worker getWorker() {
                    LegoComponent.CC.$default$getWorker(this);
                    return this;
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
                public final /* synthetic */ String key() {
                    return getClass().getSimpleName();
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoTask
                public final /* synthetic */ ProcessType process() {
                    return ProcessType.MAIN;
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoTask
                public final /* synthetic */ boolean serialExecute() {
                    return LegoTask.CC.$default$serialExecute(this);
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoComponent
                public final /* synthetic */ int targetProcess() {
                    return LegoComponent.CC.$default$targetProcess(this);
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoComponent
                public final /* synthetic */ TriggerType triggerType() {
                    return TriggerType.TASK_BOOT_FINISH;
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoTask
                public final WorkType type() {
                    return WorkType.BOOT_FINISH;
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
                public final void run(Context context) {
                    SchemaInfo.Builder builder = new SchemaInfo.Builder(str);
                    builder.scene(MicroConstants.Scene.AD);
                    builder.bdpLogLocation("ad_40002");
                    builder.bdpLogLaunchFrom("ad");
                    MiniAppServiceProxy.inst().getService().preloadMiniApp(builder.build().toSchema());
                }
            });
            taskTransaction.commit();
        }
    }

    public SplashSDKManager() {
        SplashAdServices.LJI().getPreloadManager();
        C21332718Tq.LIZ.LJIIZILJ();
        LIZ(AppContextManager.INSTANCE.getApplicationContext());
        LIZLLL = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v69, types: [X.18gz] */
    public final void LIZ(Context context) {
        long jLongValue;
        SplashAdLogger.COMMON.i("SplashSDKManager", "ensureInit");
        SplashAdInitParamsDependManager.LIZ.LIZ("Init");
        final Context applicationContext = context.getApplicationContext();
        C18TL c18tl = new C18TL(applicationContext);
        C2405641Izf.LIZ(applicationContext);
        boolean zBooleanValue = ((Boolean) SplashAdInitParamsDependManager.LJI.getValue()).booleanValue();
        JSONObject jSONObject = (JSONObject) SplashAdInitParamsDependManager.LJ.getValue();
        C21339818Wj c21339818Wj = new C21339818Wj();
        c21339818Wj.LIZLLL = zBooleanValue;
        Object value = ThreadUtils.LIZJ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-ioExecutorService>(...)");
        c21339818Wj.LIZ = (ExecutorService) value;
        c21339818Wj.LIZJ = c18tl;
        c21339818Wj.LJ = ((Boolean) SplashAdInitParamsDependManager.LJFF.getValue()).booleanValue();
        c21339818Wj.LJFF = jSONObject;
        c21339818Wj.LIZIZ = (ExecutorService) ((LinkedHashMap) SplashAdInitParamsDependManager.LIZLLL).get("SplashScheduleDispatcher");
        C21339318We c21339318We = new C21339318We(c21339818Wj);
        C18WQ c18wq = C18VN.LIZ;
        C21338918Wa.LIZIZ(applicationContext, c21339318We);
        C21338918Wa.LIZIZ(context, null);
        final C18WQ c18wq2 = C18VN.LIZ;
        this.LIZ = c18wq2;
        long jLongValue2 = ((Number) SplashAdInitParamsDependManager.LJIIIIZZ.getValue()).longValue();
        boolean zBooleanValue2 = ((Boolean) SplashAdInitParamsDependManager.LJIIIZ.getValue()).booleanValue();
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        int appId = appContextManager.getAppId();
        InterfaceC21357518bK interfaceC21357518bK = new InterfaceC21357518bK() { // from class: X.18cc
            /* JADX WARN: Code restructure failed: missing block: B:11:0x002c, code lost:
            
                r2 = new X.C21358118bQ(r20, r22);
                r2.e = r4;
                r2.i = r4.LJIIJ;
                r11 = r2.i;
             */
            /* JADX WARN: Code restructure failed: missing block: B:12:0x0039, code lost:
            
                if (r11 == null) goto L25;
             */
            /* JADX WARN: Code restructure failed: missing block: B:13:0x003b, code lost:
            
                r5 = r2.getContext();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, "context");
                r7 = new X.C21369918dK(r5, new X.C21358318bS(), r11, new X.C21358418bT());
             */
            /* JADX WARN: Code restructure failed: missing block: B:14:0x0051, code lost:
            
                r2.h = r7;
                r0 = r2.getContext();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, "context");
                r7 = new com.ss.android.ad.splash.button.ripple.SplashRippleButton(r0);
                r7.LIZ(r4);
                r1 = r7.getContext();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, "context");
                r5 = new android.widget.FrameLayout.LayoutParams(-1, X.C0X7D.LJ(r1, 220));
                r5.gravity = 80;
                com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r7, r5);
                r2.d = r7;
                r2.addView(r7);
                r5 = r4.LJI;
             */
            /* JADX WARN: Code restructure failed: missing block: B:15:0x0080, code lost:
            
                if (r5 == null) goto L23;
             */
            /* JADX WARN: Code restructure failed: missing block: B:17:0x0086, code lost:
            
                if (X.C21346118Yu.LIZIZ(r5) == false) goto L23;
             */
            /* JADX WARN: Code restructure failed: missing block: B:18:0x0088, code lost:
            
                r0 = r2.getMStyleConfig();
             */
            /* JADX WARN: Code restructure failed: missing block: B:19:0x008c, code lost:
            
                if (r0 == null) goto L23;
             */
            /* JADX WARN: Code restructure failed: missing block: B:20:0x008e, code lost:
            
                r4 = new android.widget.FrameLayout.LayoutParams(-1, (int) (r0.LIZIZ / 2));
                r4.gravity = 80;
                r1 = r2.getContext();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, "context");
                r0 = X.C21367018cr.LIZ(r1, r4, r5, null, new X.C21358218bR());
             */
            /* JADX WARN: Code restructure failed: missing block: B:21:0x00aa, code lost:
            
                if (r0 == null) goto L23;
             */
            /* JADX WARN: Code restructure failed: missing block: B:22:0x00ac, code lost:
            
                r2.f = r0;
                X.C2198208cb.LIZ(r0, r2);
             */
            /* JADX WARN: Code restructure failed: missing block: B:23:0x00b1, code lost:
            
                com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r2, new android.widget.RelativeLayout.LayoutParams(-1, -1));
             */
            /* JADX WARN: Code restructure failed: missing block: B:24:0x00b9, code lost:
            
                return r2;
             */
            /* JADX WARN: Code restructure failed: missing block: B:25:0x00ba, code lost:
            
                r7 = null;
             */
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v21, types: [X.18by] */
            /* JADX WARN: Type inference failed for: r12v1, types: [X.18cj, X.18cw, android.view.View, android.view.ViewGroup, android.widget.LinearLayout, java.lang.Object] */
            /* JADX WARN: Type inference failed for: r2v25, types: [X.18Za, X.18cl, android.view.View, android.view.ViewGroup, android.widget.RelativeLayout, com.ss.android.ad.splash.gesture.SplashGestureInteractView, java.lang.Object] */
            /* JADX WARN: Type inference failed for: r2v6, types: [X.18Za, X.18ce, X.18dh, android.view.View, android.view.ViewGroup] */
            /* JADX WARN: Type inference failed for: r5v1, types: [X.0X6i, android.view.View, com.ss.android.ad.splash.core.ui.button.normal.NormalAdButton] */
            /* JADX WARN: Type inference failed for: r8v25 */
            /* JADX WARN: Type inference failed for: r8v26 */
            /* JADX WARN: Type inference failed for: r8v5, types: [X.18cG] */
            @Override // X.InterfaceC21357518bK
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final X.InterfaceC21346718Za LIZ(android.content.Context r20, X.InterfaceC21372518dk r21, X.C21359518be r22) {
                /*
                    Method dump skipped, instructions count: 2986
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C21365518cc.LIZ(android.content.Context, X.18dk, X.18be):X.18Za");
            }

            public final void LIZLLL(C21359518be c21359518be) {
                AbstractC21360818br abstractC21360818br = c21359518be.LIZLLL;
                if (abstractC21360818br == null) {
                    return;
                }
                HashMap<String, Object> map = new HashMap<>();
                map.put("fail_reason", 2);
                abstractC21360818br.LJ("show_failed", null, map);
            }

            public final C21358518bU LIZIZ(Context context2, C21368118d2 c21368118d2, C21359518be c21359518be) {
                C21342218Xh c21342218Xh = c21368118d2.LIZJ;
                if (c21342218Xh != null && C21342318Xi.LJJ(c21342218Xh)) {
                    C21358518bU c21358518bU = new C21358518bU(context2, c21359518be);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c21358518bU, new RelativeLayout.LayoutParams(-1, -1));
                    View view = new View(c21358518bU.getContext());
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, C0X7D.LIZLLL(300, view));
                    layoutParams.gravity = 81;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
                    view.setBackground(view.getContext().getResources().getDrawable(R.drawable.__res_0x7f085c7e));
                    c21358518bU.addView(view);
                    Context context3 = c21358518bU.getContext();
                    Intrinsics.checkNotNullExpressionValue(context3, "context");
                    C847540X6n c847540X6n = new C847540X6n(context3);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c847540X6n, new FrameLayout.LayoutParams(-1, -1));
                    c847540X6n.e = c21368118d2.LIZJ;
                    TextView textView = new TextView(c847540X6n.getContext());
                    textView.setText(c21368118d2.LIZ);
                    textView.setTextSize(1, 17.0f);
                    textView.setTypeface(Typeface.DEFAULT_BOLD);
                    textView.setTextColor(-1);
                    FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
                    layoutParams2.gravity = 81;
                    layoutParams2.setMargins(0, 0, 0, -C0X7D.LIZLLL(9, textView));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, layoutParams2);
                    textView.setVisibility(4);
                    c847540X6n.a = textView;
                    c847540X6n.addView(textView);
                    TextView textView2 = new TextView(c847540X6n.getContext());
                    textView2.setText(c21368118d2.LIZIZ);
                    textView2.setTextSize(1, 12.0f);
                    textView2.setTextColor(-1);
                    textView2.setAlpha(0.7f);
                    FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-2, -2);
                    layoutParams3.gravity = 81;
                    layoutParams3.setMargins(0, 0, 0, -C0X7D.LIZLLL(33, textView2));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView2, layoutParams3);
                    textView2.setVisibility(4);
                    c847540X6n.b = textView2;
                    c847540X6n.addView(textView2);
                    ImageView imageView = new ImageView(c847540X6n.getContext());
                    FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(C0X7D.LIZLLL(45, imageView), C0X7D.LIZLLL(17, imageView));
                    layoutParams4.gravity = 81;
                    layoutParams4.setMargins(0, 0, 0, -C0X7D.LIZLLL(12, imageView));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, layoutParams4);
                    imageView.setImageResource(R.drawable.__res_0x7f085c85);
                    imageView.setVisibility(4);
                    c847540X6n.c = imageView;
                    c847540X6n.addView(imageView);
                    long j = c21368118d2.LIZLLL;
                    if (j > 0) {
                        TimonTransmit.android_view_View_postDelayed(c847540X6n, new ARunnableS380S0100000_44(c847540X6n, 87), j);
                    } else {
                        c847540X6n.LIZIZ();
                    }
                    c21358518bU.addView(c847540X6n);
                    Context context4 = c21358518bU.getContext();
                    Intrinsics.checkNotNullExpressionValue(context4, "context");
                    InterfaceC21363318cG interfaceC21363318cGLIZ = C21369618dH.LIZ(context4, new C21369718dI(0, false, c21368118d2.LJ, c21368118d2.LJFF, c21368118d2.LJI, CollectionsKt__CollectionsKt.emptyList()));
                    c21358518bU.d = interfaceC21363318cGLIZ;
                    if (interfaceC21363318cGLIZ != null) {
                        interfaceC21363318cGLIZ.LJ(c21358518bU);
                    }
                    return c21358518bU;
                }
                LIZLLL(c21359518be);
                return null;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:54:0x0309  */
            /* JADX WARN: Type inference failed for: r10v0, types: [X.18ck, X.18cw, android.view.View, android.view.ViewGroup, android.widget.LinearLayout, java.lang.Object] */
            /* JADX WARN: Type inference failed for: r2v9, types: [X.03yF, android.view.View, android.view.ViewGroup] */
            /* JADX WARN: Type inference failed for: r3v2, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout] */
            /* JADX WARN: Type inference failed for: r4v3, types: [X.03vm, android.view.View, android.view.ViewGroup, android.widget.LinearLayout] */
            /* JADX WARN: Type inference failed for: r4v5, types: [android.view.View] */
            /* JADX WARN: Type inference failed for: r4v6, types: [X.03yE, android.view.View, android.view.ViewGroup] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final X.C21366518cm LIZJ(android.content.Context r17, X.C21364218cP r18, X.C21359518be r19) {
                /*
                    Method dump skipped, instructions count: 1099
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C21365518cc.LIZJ(android.content.Context, X.18cP, X.18be):X.18cm");
            }
        };
        c18wq2.getClass();
        List<InterfaceC21357518bK> list = C18WZ.LJJIJLIJ;
        ((CopyOnWriteArrayList) list).add(interfaceC21357518bK);
        ((CopyOnWriteArrayList) list).add(new InterfaceC21357518bK() { // from class: X.18c3
            public final void LIZJ(C21359518be c21359518be) {
                AbstractC21360818br abstractC21360818br = c21359518be.LIZLLL;
                if (abstractC21360818br == null) {
                    return;
                }
                HashMap<String, Object> map = new HashMap<>();
                map.put("fail_reason", 2);
                abstractC21360818br.LJ("show_failed", null, map);
            }

            public static void LIZIZ(String str, AbstractC21360818br abstractC21360818br) {
                HashMap<String, Object> map = new HashMap<>();
                map.put("refer", str);
                abstractC21360818br.LJ("othershow", map, null);
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:100:0x024f  */
            /* JADX WARN: Removed duplicated region for block: B:106:0x0260  */
            /* JADX WARN: Removed duplicated region for block: B:112:0x0271  */
            /* JADX WARN: Removed duplicated region for block: B:118:0x0285  */
            /* JADX WARN: Removed duplicated region for block: B:124:0x0299  */
            /* JADX WARN: Removed duplicated region for block: B:130:0x02ad  */
            /* JADX WARN: Removed duplicated region for block: B:135:0x02b8  */
            /* JADX WARN: Removed duplicated region for block: B:138:0x02c6  */
            /* JADX WARN: Removed duplicated region for block: B:141:0x02d3  */
            /* JADX WARN: Removed duplicated region for block: B:149:0x02e5  */
            /* JADX WARN: Removed duplicated region for block: B:157:0x0341  */
            /* JADX WARN: Removed duplicated region for block: B:166:0x037b  */
            /* JADX WARN: Removed duplicated region for block: B:19:0x0054 A[RETURN] */
            /* JADX WARN: Removed duplicated region for block: B:79:0x01f0  */
            /* JADX WARN: Removed duplicated region for block: B:91:0x0230  */
            /* JADX WARN: Removed duplicated region for block: B:94:0x023e  */
            /* JADX WARN: Type inference failed for: r1v12, types: [X.18Za, X.18Zl, android.view.View, android.view.ViewGroup, java.lang.Object] */
            /* JADX WARN: Type inference failed for: r1v18, types: [X.18Za, X.18Zl, android.view.View, android.view.ViewGroup, java.lang.Object] */
            /* JADX WARN: Type inference failed for: r1v53, types: [X.0W7i, X.18Za, android.view.View, android.view.ViewGroup] */
            /* JADX WARN: Type inference failed for: r3v70, types: [X.04Ai, android.view.View] */
            @Override // X.InterfaceC21357518bK
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final X.InterfaceC21346718Za LIZ(android.content.Context r16, X.InterfaceC21372518dk r17, X.C21359518be r18) throws java.lang.Throwable {
                /*
                    Method dump skipped, instructions count: 1848
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C21362018c3.LIZ(android.content.Context, X.18dk, X.18be):X.18Za");
            }
        });
        ((CopyOnWriteArrayList) list).add(new InterfaceC21357518bK() { // from class: X.18bG
            @Override // X.InterfaceC21357518bK
            public final InterfaceC21346718Za LIZ(Context context2, InterfaceC21372518dk interfaceC21372518dk, C21359518be styleProviderWrapper) {
                C21356718bC c21356718bC;
                C21356918bE c21356918bE;
                AbstractC21357618bL c21358718bW;
                Intrinsics.checkNotNullParameter(context2, "context");
                Intrinsics.checkNotNullParameter(styleProviderWrapper, "styleProviderWrapper");
                if ((interfaceC21372518dk instanceof C21356718bC) && ((c21356918bE = (c21356718bC = (C21356718bC) interfaceC21372518dk).LJI) == null || c21356918bE.LIZ != 3 || !C18XG.LIZ())) {
                    int i = c21356718bC.LIZIZ;
                    if (i != 0) {
                        if (i == 2) {
                            c21358718bW = new C21358618bV(context2, styleProviderWrapper);
                        }
                    } else {
                        c21358718bW = new C21358718bW(context2, styleProviderWrapper);
                    }
                    if (c21358718bW.LJIIJ(c21356718bC)) {
                        return c21358718bW;
                    }
                }
                return null;
            }
        });
        c18wq2.LJIILLIIL(new SplashNetWorkDependImpl(0));
        C18WZ.LJ = ((Boolean) SplashAdInitParamsDependManager.LJIIJJI.getValue()).booleanValue();
        c18wq2.LJIJ(TimeUnit.DAYS.toMillis(10L));
        C18WZ.LJIJJLI = jLongValue2;
        C18WZ.LJIIZILJ = true;
        if (zBooleanValue2) {
            jLongValue = 15000;
        } else {
            jLongValue = ((Number) SplashAdInitParamsDependManager.LJIIJ.getValue()).longValue();
        }
        C18WZ.LJIJJ = jLongValue;
        C18WZ.LJJIII = C997103oM.LIZ.LJIIIIZZ;
        C18WZ.LJJIIJZLJL = new C21333918Uc(this, c18wq2, applicationContext);
        C18WZ.LJJIIJ = new C18TO(this);
        List list2 = (List) SplashAdInitParamsDependManager.LJIILL.getValue();
        Task.delay(5000L).continueWith(new AContinuationS688S0100000_44(list2, 0));
        if (((Boolean) SplashAdInitParamsDependManager.LJIILLIIL.getValue()).booleanValue()) {
            c18wq2.LJIJJ(new JSONArray((Collection) list2), appId);
        }
        if (zBooleanValue2) {
            Lego.INSTANCE.taskTransaction().addTask(new LegoTask() { // from class: com.bytedance.ies.ugc.aweme.commercialize.splash.core.common.SplashSDKManager.7
                @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Worker
                public final /* synthetic */ Worker.Result doWork() {
                    return LegoTask.CC.$default$doWork(this);
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
                public final /* synthetic */ Condition getCondition() {
                    return LegoTask.CC.$default$getCondition(this);
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
                public final /* synthetic */ int getPriority() {
                    return LegoTask.CC.$default$getPriority(this);
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
                public final /* synthetic */ ResourceType getResourceType() {
                    return LegoTask.CC.$default$getResourceType(this);
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
                public final /* synthetic */ ScheduleType getScheduleType() {
                    return LegoTask.CC.$default$getScheduleType(this);
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoTask
                public final /* synthetic */ int getState() {
                    return LegoTask.CC.$default$getState(this);
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
                public final /* synthetic */ Worker getWorker() {
                    LegoComponent.CC.$default$getWorker(this);
                    return this;
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
                public final /* synthetic */ String key() {
                    return getClass().getSimpleName();
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoTask
                public final /* synthetic */ ProcessType process() {
                    return ProcessType.MAIN;
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoTask
                public final /* synthetic */ boolean serialExecute() {
                    return LegoTask.CC.$default$serialExecute(this);
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoComponent
                public final /* synthetic */ int targetProcess() {
                    return LegoComponent.CC.$default$targetProcess(this);
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoComponent
                public final /* synthetic */ TriggerType triggerType() {
                    return TriggerType.TASK_BOOT_FINISH;
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoTask
                public final WorkType type() {
                    return WorkType.BOOT_FINISH;
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
                public final void run(Context context2) {
                    C18UD c18ud = c18wq2;
                    SplashSDKManager.this.getClass();
                    c18ud.LIZJ(((Number) SplashAdInitParamsDependManager.LJIIJ.getValue()).longValue());
                }
            });
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoFromSp(appContextManager.getApplicationContext(), "file_splash_ad_preload", 0).storeBoolean("key_splash_ad_preload_delay", false);
        }
        c18wq2.LJIIZILJ();
        C18WZ.LJIJI = ((Boolean) SplashAdInitParamsDependManager.LJIIL.getValue()).booleanValue();
        C18WZ.LJJIL = new C18X8() { // from class: X.18X1
        };
        try {
            Object value2 = SplashAdInitParamsDependManager.LJIILJJIL.getValue();
            Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
            c18wq2.LJIJI((String) value2);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.com1.spl.co.com.spl49", "inspadman", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.logException(e);
        }
        C18X5 c18x5 = new C18X5() { // from class: X.18Wz
        };
        C18WQ c18wq3 = C18VN.LIZ;
        C21338918Wa.LIZIZ(applicationContext, null);
        C18VN.LIZJ.getClass();
        C18WZ.LJIIIIZZ = c18x5;
        C18WZ.LJIIIZ = ((Integer) AwemePaasTargetUtilsKt.call(new AObjectS135S0000000_44(1))).intValue();
        if ((C18WZ.LIZLLL().LIZIZ & 1) != 0) {
            C18WZ.LIZIZ.execute(new ARunnableS166S0000000_44(5));
        }
        C18WZ.LJJIJIIJIL = new InterfaceC21348718Zu() { // from class: X.0Hjx
            @Override // X.InterfaceC21348718Zu
            public final String LIZ(TelephonyManager telephonyManager) {
                if (telephonyManager != null) {
                    return TelephonyManagerEntry.Companion.getNetworkOperatorName(telephonyManager, TokenCert.Companion.with("bpea-splash_request_common_params_optname"));
                }
                return null;
            }

            @Override // X.InterfaceC21348718Zu
            public final String LIZJ(TelephonyManager telephonyManager) {
                if (telephonyManager != null) {
                    return TelephonyManagerEntry.Companion.getNetworkOperator(telephonyManager, TokenCert.Companion.with("bpea-splash_request_common_params"));
                }
                return null;
            }

            @Override // X.InterfaceC21348718Zu
            public final int getNetworkType(TelephonyManager telephonyManager) {
                Integer networkType;
                if (telephonyManager != null && (networkType = TelephonyManagerEntry.Companion.getNetworkType(telephonyManager, TokenCert.Companion.with("bpea-splash_current_network_type"))) != null) {
                    return networkType.intValue();
                }
                return 0;
            }

            @Override // X.InterfaceC21348718Zu
            public final boolean LIZIZ(SensorEventListener listener, SensorManager sensorManager, int i, int i2) {
                Intrinsics.checkNotNullParameter(listener, "listener");
                Sensor defaultSensor = SensorEntry.Companion.getDefaultSensor(sensorManager, i, TokenCert.Companion.with("bpea-splash_shake_get_sensor"));
                if (!HeliosOptimize.shouldSkip(100700, sensorManager)) {
                    Object[] objArr = {listener, defaultSensor, Integer.valueOf(i2)};
                    if (!HeliosOptimize.shouldSkip(100700, sensorManager, objArr)) {
                        HeliosApiHook heliosApiHook = new HeliosApiHook();
                        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/hardware/SensorEventListener;Landroid/hardware/Sensor;I)Z");
                        extraInfo.setHashTokenValue(476444657);
                        extraInfo.psm = 0;
                        Result resultPreInvoke = heliosApiHook.preInvoke(100700, "android/hardware/SensorManager", "registerListener", sensorManager, objArr, "boolean", extraInfo);
                        if (resultPreInvoke.isIntercept()) {
                            return ((Boolean) resultPreInvoke.getReturnValue()).booleanValue();
                        }
                    }
                }
                return sensorManager.registerListener(listener, defaultSensor, i2);
            }
        };
        C18WZ.LJJIJIL = new C18ON();
        c18wq2.LJIILL(new InterfaceC21363218cF() { // from class: X.18gz
            @Override // X.InterfaceC21363218cF
            public final Typeface LIZ() {
                return DuxFontHelper.INSTANCE.getFontSync(applicationContext, "DouyinSansBold.otf", "dux_typeface");
            }
        });
        C18WZ.LJJIJL = new InterfaceC21332318Tm() { // from class: X.18X0
        };
        C18WZ.LJJIZ = new C1CIH();
    }
}
