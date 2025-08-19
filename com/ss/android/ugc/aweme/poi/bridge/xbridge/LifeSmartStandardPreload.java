package com.ss.android.ugc.aweme.poi.bridge.xbridge;

import X.C1002310c54;
import X.C13IO;
import X.C13IP;
import X.C13IQ;
import X.C1903680zWt;
import android.app.Activity;
import android.net.Uri;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ViewModelProvider;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.pitaya.api.PTYTaskResultCallback;
import com.bytedance.pitaya.api.PitayaCoreFactory;
import com.bytedance.pitaya.api.bean.PTYTaskConfig;
import com.bytedance.pitaya.api.bean.PTYTaskData;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.pitaya.PoiPTYManager;
import com.ss.android.ugc.aweme.poi.bridge.xbridge.PitayaLifeSmartPreloadViewModel;
import defpackage.m0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public final class LifeSmartStandardPreload extends m0 {

    /* renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ int f11672t = 0;
    public String d;
    public String e;
    public List<String> h;
    public FragmentActivity i;
    public String j;
    public String k;
    public Map<String, ? extends Object> l;
    public long p;
    public long f = 60000;
    public int g = 1;

    /* renamed from: m, reason: collision with root package name */
    public String f11673m = "";
    public String n = "";
    public String o = "";
    public String q = "";
    public String r = "";
    public final LifeSmartStandardPreload$ptyResultCallBack$1 s = new PTYTaskResultCallback() { // from class: com.ss.android.ugc.aweme.poi.bridge.xbridge.LifeSmartStandardPreload$ptyResultCallBack$1
        /* JADX WARN: Removed duplicated region for block: B:12:0x0033 A[PHI: r1
          0x0033: PHI (r1v10 java.lang.String) = (r1v7 java.lang.String), (r1v11 java.lang.String) binds: [B:11:0x0031, B:9:0x002e] A[DONT_GENERATE, DONT_INLINE]] */
        @Override // com.bytedance.pitaya.api.PTYTaskResultCallback
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void onResult(boolean r14, com.bytedance.pitaya.api.bean.PTYError r15, com.bytedance.pitaya.api.bean.PTYTaskData r16, com.bytedance.pitaya.api.bean.PTYPackageInfo r17) {
            /*
                r13 = this;
                androidx.lifecycle.ViewModelProvider r1 = new androidx.lifecycle.ViewModelProvider
                r2 = r13
                com.ss.android.ugc.aweme.poi.bridge.xbridge.LifeSmartStandardPreload r0 = r2.this$0
                androidx.fragment.app.FragmentActivity r0 = r0.i
                kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
                r1.<init>(r0)
                java.lang.Class<com.ss.android.ugc.aweme.poi.bridge.xbridge.PitayaLifeSmartPreloadViewModel> r0 = com.ss.android.ugc.aweme.poi.bridge.xbridge.PitayaLifeSmartPreloadViewModel.class
                androidx.lifecycle.ViewModel r6 = r1.get(r0)
                com.ss.android.ugc.aweme.poi.bridge.xbridge.PitayaLifeSmartPreloadViewModel r6 = (com.ss.android.ugc.aweme.poi.bridge.xbridge.PitayaLifeSmartPreloadViewModel) r6
                com.ss.android.ugc.aweme.poi.bridge.xbridge.LifeSmartStandardPreload r3 = r2.this$0
                androidx.fragment.app.FragmentActivity r0 = r3.i
                if (r0 != 0) goto L1c
                return
            L1c:
                if (r14 != 0) goto L45
                java.lang.String r2 = ""
                if (r15 == 0) goto L30
                int r0 = r15.getCode()
                java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                java.lang.String r1 = r0.toString()
                if (r1 != 0) goto L33
            L30:
                r1 = r2
                if (r15 == 0) goto L3a
            L33:
                java.lang.String r0 = r15.getSummary()
                if (r0 == 0) goto L3a
                r2 = r0
            L3a:
                r0 = 0
                java.util.Map r1 = r3.LIZ(r1, r2, r0)
                java.lang.String r0 = "life_smart_preload_action"
                X.C1002310c54.LIZJ(r0, r1)
                return
            L45:
                java.lang.String r1 = r3.q
                java.lang.String r0 = "runtask"
                boolean r0 = android.text.TextUtils.equals(r1, r0)
                if (r0 == 0) goto L60
                com.ss.android.ugc.aweme.poi.bridge.xbridge.LifeSmartStandardPreload r5 = r2.this$0
                long r3 = java.lang.System.currentTimeMillis()
                com.ss.android.ugc.aweme.poi.bridge.xbridge.LifeSmartStandardPreload r0 = r2.this$0
                long r0 = r0.p
                long r3 = r3 - r0
                java.lang.String r0 = java.lang.String.valueOf(r3)
                r5.n = r0
            L60:
                com.ss.android.ugc.aweme.poi.bridge.xbridge.LifeSmartStandardPreload r0 = r2.this$0
                java.lang.String r1 = r0.f11673m
                java.lang.String r0 = "poi_detail"
                boolean r0 = android.text.TextUtils.equals(r1, r0)
                r5 = r16
                if (r0 == 0) goto L90
                com.ss.android.ugc.aweme.poi.bridge.xbridge.LifeSmartStandardPreload r7 = r2.this$0
                java.lang.String r8 = r7.j
                kotlin.jvm.internal.Intrinsics.checkNotNull(r8)
                if (r6 == 0) goto L8f
                kotlin.Lazy r0 = r6.e
                java.lang.Object r1 = r0.getValue()
                kotlinx.coroutines.CoroutineScope r1 = (kotlinx.coroutines.CoroutineScope) r1
                if (r1 == 0) goto L8f
                r9 = 0
                com.ss.android.ugc.aweme.poi.bridge.xbridge.LifeSmartStandardPreload$preloadPoiPage$1 r4 = new com.ss.android.ugc.aweme.poi.bridge.xbridge.LifeSmartStandardPreload$preloadPoiPage$1
                r4.<init>(r5, r6, r7, r8, r9)
                r5 = 3
                r2 = r9
                r3 = r9
                r4 = r4
                r6 = r9
                kotlinx.coroutines.BuildersKt.launch$default(r1, r2, r3, r4, r5, r6)
            L8f:
                return
            L90:
                com.ss.android.ugc.aweme.poi.bridge.xbridge.LifeSmartStandardPreload r0 = r2.this$0
                java.lang.String r1 = r0.f11673m
                java.lang.String r0 = "good_detail"
                boolean r0 = android.text.TextUtils.equals(r1, r0)
                if (r0 == 0) goto L8f
                com.ss.android.ugc.aweme.poi.bridge.xbridge.LifeSmartStandardPreload r9 = r2.this$0
                java.lang.String r11 = r9.r
                if (r6 == 0) goto L8f
                kotlin.Lazy r0 = r6.e
                java.lang.Object r0 = r0.getValue()
                kotlinx.coroutines.CoroutineScope r0 = (kotlinx.coroutines.CoroutineScope) r0
                if (r0 == 0) goto L8f
                r12 = 0
                com.ss.android.ugc.aweme.poi.bridge.xbridge.LifeSmartStandardPreload$preloadGoodDetailPage$1 r7 = new com.ss.android.ugc.aweme.poi.bridge.xbridge.LifeSmartStandardPreload$preloadGoodDetailPage$1
                r8 = r5
                r10 = r6
                r7.<init>(r8, r9, r10, r11, r12)
                r4 = 3
                r0 = r0
                r1 = r12
                r2 = r12
                r3 = r7
                r5 = r12
                kotlinx.coroutines.BuildersKt.launch$default(r0, r1, r2, r3, r4, r5)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poi.bridge.xbridge.LifeSmartStandardPreload$ptyResultCallBack$1.onResult(boolean, com.bytedance.pitaya.api.bean.PTYError, com.bytedance.pitaya.api.bean.PTYTaskData, com.bytedance.pitaya.api.bean.PTYPackageInfo):void");
        }
    };

    public final Map<String, String> LIZIZ(String str) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Uri uri = Uri.parse(str);
        Set<String> queryParameterNames = uri.getQueryParameterNames();
        Intrinsics.checkNotNullExpressionValue(queryParameterNames, "getQueryParameterNames(...)");
        for (String str2 : queryParameterNames) {
            String queryParameter = uri.getQueryParameter(str2);
            if (queryParameter == null) {
                queryParameter = "";
            }
            linkedHashMap.put(str2, queryParameter);
        }
        return linkedHashMap;
    }

    public final void LIZJ(String str, JSONObject jSONObject) {
        try {
            this.p = System.currentTimeMillis();
            PitayaCoreFactory.getCore(String.valueOf(AppContextManager.INSTANCE.getAppId())).runTask(str, new PTYTaskData(jSONObject), new PTYTaskConfig(false, null, -1.0f), this.s);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.br.xb.LifeSmartStandardPreload", "triggerRunTask", "java/lang/Exception", ProfileManager.VERSION);
            LifePitayaPitayaErrorCode lifePitayaPitayaErrorCode = LifePitayaPitayaErrorCode.RUNTASK_PARAMS_ERROR;
            C1002310c54.LIZJ("life_smart_preload_action", LIZ(lifePitayaPitayaErrorCode.getCode(), lifePitayaPitayaErrorCode.getMessage(), ""));
        }
    }

    public final Map<String, String> LIZ(String str, String str2, String str3) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String str4 = this.d;
        String str5 = "";
        if (str4 == null) {
            str4 = "";
        }
        linkedHashMap.put("from_scene", str4);
        String str6 = this.e;
        if (str6 == null) {
            str6 = "";
        }
        linkedHashMap.put("from_sub_scene", str6);
        linkedHashMap.put("target_page", this.f11673m);
        String str7 = this.k;
        if (str7 == null) {
            str7 = "";
        }
        linkedHashMap.put("extra_mob_params", str7);
        linkedHashMap.put("pitaya_callback_duration", this.n);
        linkedHashMap.put("parse_param_start_time", this.o);
        linkedHashMap.put("error_code", str);
        linkedHashMap.put("error_msg", str2);
        if (str3 == null) {
            str3 = "";
        }
        linkedHashMap.put("biz_code", str3);
        String str8 = this.j;
        if (str8 != null) {
            str5 = str8;
        }
        linkedHashMap.put("pitaya_business_name", str5);
        return linkedHashMap;
    }

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
        Object obj;
        int iIntValue;
        Object obj2;
        String str;
        Object obj3;
        String str2;
        Integer num;
        C13IP params = (C13IP) xBaseParamModel;
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.o = String.valueOf(System.currentTimeMillis());
        String targetPage = params.getTargetPage();
        List<String> targetSchemas = params.getTargetSchemas();
        String fromScene = params.getFromScene();
        String fromSubScene = params.getFromSubScene();
        final String pitayaBusinessName = params.getPitayaBusinessName();
        String extraMobParams = params.getExtraMobParams();
        Map<String, ? extends Object> pagePreloadExtraConfig = params.getPagePreloadExtraConfig();
        final String triggerPitayaMode = params.getTriggerPitayaMode();
        if (triggerPitayaMode == null) {
            triggerPitayaMode = "registerMobHandle";
        }
        Number cacheValidTime = params.getCacheValidTime();
        if (cacheValidTime == null) {
            cacheValidTime = 60000L;
        }
        Boolean boolIsReleaseAfterUse = params.isReleaseAfterUse();
        if (boolIsReleaseAfterUse != null) {
            boolIsReleaseAfterUse.booleanValue();
        }
        if (fromScene.length() != 0 && targetSchemas != null && targetSchemas.size() > 0 && pitayaBusinessName != null && pitayaBusinessName.length() != 0) {
            this.d = fromScene;
            this.e = fromSubScene;
            this.h = targetSchemas;
            this.f = cacheValidTime.longValue();
            this.j = pitayaBusinessName;
            this.k = extraMobParams;
            this.l = pagePreloadExtraConfig;
            if (pagePreloadExtraConfig != null) {
                obj = pagePreloadExtraConfig.get("poi_page_preload_switch");
            } else {
                obj = null;
            }
            if ((obj instanceof Integer) && (num = (Integer) obj) != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 1;
            }
            this.g = iIntValue;
            this.f11673m = targetPage;
            this.q = triggerPitayaMode;
            if (pagePreloadExtraConfig != null) {
                obj2 = pagePreloadExtraConfig.get("good_detail_enter_page");
            } else {
                obj2 = null;
            }
            if (!(obj2 instanceof String) || (str = (String) obj2) == null) {
                str = "";
            }
            this.r = str;
            if (pagePreloadExtraConfig != null) {
                obj3 = pagePreloadExtraConfig.get("extra_algorithm_params");
            } else {
                obj3 = null;
            }
            if (obj3 instanceof String) {
                str2 = (String) obj3;
            } else {
                str2 = null;
            }
            Activity ownerActivity = bridgeContext.getOwnerActivity();
            if (ownerActivity != null && (ownerActivity instanceof FragmentActivity)) {
                this.i = (FragmentActivity) ownerActivity;
                FragmentActivity fragmentActivity = this.i;
                Intrinsics.checkNotNull(fragmentActivity);
                PitayaLifeSmartPreloadViewModel pitayaLifeSmartPreloadViewModel = (PitayaLifeSmartPreloadViewModel) new ViewModelProvider(fragmentActivity).get(PitayaLifeSmartPreloadViewModel.class);
                if (TextUtils.equals(targetPage, "poi_detail")) {
                    try {
                        ArrayList arrayList = new ArrayList();
                        for (String str3 : targetSchemas) {
                            String str4 = (String) ((LinkedHashMap) LIZIZ(str3)).get("id");
                            if (str4 != null) {
                                arrayList.add(new C13IO(str4, str3, fromScene));
                            }
                        }
                        ArrayList arrayList2 = new ArrayList();
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            Object next = it.next();
                            if (!pitayaLifeSmartPreloadViewModel.c.contains((C13IO) next)) {
                                arrayList2.add(next);
                            }
                        }
                        pitayaLifeSmartPreloadViewModel.c.addAll(arrayList2);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.br.xb.LifeSmartStandardPreload", "storePoiPreload", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                } else if (TextUtils.equals(targetPage, "good_detail")) {
                    ArrayList arrayList3 = new ArrayList();
                    for (String str5 : targetSchemas) {
                        String str6 = (String) ((LinkedHashMap) LIZIZ(str5)).get("activity_id");
                        if (str6 != null) {
                            arrayList3.add(new C13IQ(str6, str5, fromScene));
                        }
                    }
                    ArrayList arrayList4 = new ArrayList();
                    Iterator it2 = arrayList3.iterator();
                    while (it2.hasNext()) {
                        Object next2 = it2.next();
                        if (!pitayaLifeSmartPreloadViewModel.b.contains(next2)) {
                            arrayList4.add(next2);
                        }
                    }
                    pitayaLifeSmartPreloadViewModel.b.addAll(arrayList4);
                }
                synchronized (Boolean.valueOf(pitayaLifeSmartPreloadViewModel.a)) {
                    if (!pitayaLifeSmartPreloadViewModel.a) {
                        int i = C1903680zWt.LIZ;
                        Lifecycle lifecycle = ((FragmentActivity) ownerActivity).getLifecycle();
                        final FragmentActivity fragmentActivity2 = (FragmentActivity) ownerActivity;
                        final LifeSmartStandardPreload$ptyResultCallBack$1 lifeSmartStandardPreload$ptyResultCallBack$1 = this.s;
                        lifecycle.addObserver(new ByteXGenericLifecycleObserver(fragmentActivity2, lifeSmartStandardPreload$ptyResultCallBack$1, pitayaBusinessName, triggerPitayaMode) { // from class: X.13II
                            public final PTYTaskResultCallback a;
                            public final String b;
                            public final String c;
                            public final PitayaLifeSmartPreloadViewModel d;

                            @Override // androidx.lifecycle.LifecycleEventObserver
                            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                                if (event == Lifecycle.Event.ON_CREATE) {
                                    onCreate();
                                } else if (event == Lifecycle.Event.ON_STOP) {
                                    onStop();
                                } else if (event == Lifecycle.Event.ON_DESTROY) {
                                    onDestroy();
                                }
                            }

                            @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
                            public final void onDestroy() {
                                if (TextUtils.equals(this.c, "registerMobHandle")) {
                                    PoiPTYManager.LIZIZ(this.b);
                                }
                            }

                            @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
                            public final void onCreate() {
                                int i2 = C1903680zWt.LIZ;
                                if (TextUtils.equals(this.c, "registerMobHandle")) {
                                    PoiPTYManager.LIZ(this.b, this.a);
                                }
                            }

                            @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
                            public final void onStop() {
                                List<String> list = this.d.d;
                                Intrinsics.checkNotNullExpressionValue(list, "<get-storePoiPreloadTaskUUIDs>(...)");
                                for (String str7 : list) {
                                    int i2 = C1903680zWt.LIZ;
                                    Intrinsics.checkNotNull(str7);
                                    C1903680zWt.LIZ(str7);
                                }
                            }

                            {
                                Intrinsics.checkNotNullParameter(fragmentActivity2, "activity");
                                Intrinsics.checkNotNullParameter(lifeSmartStandardPreload$ptyResultCallBack$1, "ptayaResultCallback");
                                Intrinsics.checkNotNullParameter(pitayaBusinessName, "businessName");
                                Intrinsics.checkNotNullParameter(triggerPitayaMode, "triggerMode");
                                this.a = lifeSmartStandardPreload$ptyResultCallBack$1;
                                this.b = pitayaBusinessName;
                                this.c = triggerPitayaMode;
                                this.d = (PitayaLifeSmartPreloadViewModel) new ViewModelProvider(fragmentActivity2).get(PitayaLifeSmartPreloadViewModel.class);
                            }
                        });
                        pitayaLifeSmartPreloadViewModel.a = true;
                    }
                }
            }
            if (TextUtils.equals(triggerPitayaMode, "runtask")) {
                try {
                    if (str2 == null) {
                        str2 = "";
                    }
                    LIZJ(pitayaBusinessName, new JSONObject(str2));
                    return;
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.p.br.xb.LifeSmartStandardPreload", "h", "java/lang/Exception", ProfileManager.VERSION);
                    LifePitayaPitayaErrorCode lifePitayaPitayaErrorCode = LifePitayaPitayaErrorCode.RUNTASK_PARAMS_ERROR;
                    C1002310c54.LIZJ("life_smart_preload_action", LIZ(lifePitayaPitayaErrorCode.getCode(), lifePitayaPitayaErrorCode.getMessage(), null));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                    return;
                }
            }
            return;
        }
        LifePitayaPitayaErrorCode lifePitayaPitayaErrorCode2 = LifePitayaPitayaErrorCode.JSB_PARAM_ERROR;
        C1002310c54.LIZJ("life_smart_preload_action", LIZ(lifePitayaPitayaErrorCode2.getCode(), lifePitayaPitayaErrorCode2.getMessage(), null));
    }
}
