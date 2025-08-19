package com.bytedance.locallife.poi.newdetail;

import X.C02A8;
import X.C1290520jZv;
import X.C1903320zWJ;
import X.C1908180ze9;
import X.C1908380zeT;
import X.C1908440zeZ;
import X.C1909210zfo;
import X.C1913900znN;
import X.DialogInterfaceOnCancelListenerC1334380kif;
import X.InterfaceC1908420zeX;
import X.InterfaceC824710WGs;
import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.cube.api.config.ApplicableScene;
import com.bytedance.locallife.dito.core.DitoCommonDialogFragment;
import com.bytedance.locallife.poi.dito.container.api.DitoPoiApi;
import com.bytedance.locallife.poi.fragment.PoiDetailBizContainerFragment;
import com.bytedance.locallife.poi.fragment.PoiFragmentDelegate;
import com.bytedance.locallife.poi.preload.PoiCardPreloadManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.prefetch.newsdk.PrefetchType;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes32.dex */
public final class PoiDetailNewPageManager {
    public static final PoiDetailNewPageManager LIZ = new PoiDetailNewPageManager();
    public static boolean LIZIZ;
    public static boolean LIZJ;
    public static String LIZLLL;
    public static WeakReference<Activity> LJ;
    public static long LJFF;
    public static WeakReference<DitoCommonDialogFragment> LJI;

    @JvmStatic
    public static final void LIZ(DialogInterfaceOnCancelListenerC1334380kif dialogInterfaceOnCancelListenerC1334380kif) {
        LJI = null;
        if (dialogInterfaceOnCancelListenerC1334380kif != null && dialogInterfaceOnCancelListenerC1334380kif.getFragmentManager() != null) {
            dialogInterfaceOnCancelListenerC1334380kif.dismissAllowingStateLoss();
        }
        LIZLLL = null;
        LJ = null;
    }

    public static void LIZIZ(PoiBundle poiBundle, final FragmentActivity fragmentActivity, Fragment fragment) {
        String str;
        String str2;
        if (HostServiceUtilsKt.LJIJJ().LIZ("poi_check_in_anchor_remove_preload", 0) == 1 && poiBundle != null && Intrinsics.areEqual(poiBundle.isCheckInAnchor, Boolean.TRUE)) {
            return;
        }
        if (!HostServiceUtilsKt.LJJIJIIJI().LIZ(poiBundle)) {
            ApplicableScene applicableScene = ApplicableScene.INPAGE_PRELOAD;
            String str3 = null;
            if (poiBundle != null) {
                str = poiBundle.sessionId;
            } else {
                str = null;
            }
            final PoiCardPreloadManager poiCardPreloadManager = new PoiCardPreloadManager(applicableScene, str);
            if (poiBundle != null) {
                str2 = poiBundle.bizCode;
                str3 = poiBundle.backendType;
            } else {
                str2 = null;
            }
            poiCardPreloadManager.LJ(fragmentActivity, str2, str3);
            fragment.getLifecycle().addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0zWx
                @Override // androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                    if (event == Lifecycle.Event.ON_DESTROY) {
                        onDestroy();
                    }
                }

                @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
                public final void onDestroy() {
                    poiCardPreloadManager.LJI();
                }
            });
        }
        if (!HostServiceUtilsKt.LJJJLIIL().LIZLLL(fragmentActivity)) {
            HostServiceUtilsKt.LJJJLIIL().LIZJ(poiBundle);
            fragment.getLifecycle().addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0zVV
                @Override // androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                    if (event == Lifecycle.Event.ON_DESTROY) {
                        onDestroy();
                    }
                }

                @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
                public final void onDestroy() {
                    HostServiceUtilsKt.LJJJLIIL().LJ(fragmentActivity);
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01e8  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean LJII(androidx.fragment.app.FragmentActivity r17, com.ss.android.ugc.aweme.poi.model.PoiBundle r18, X.C1913900znN r19, java.lang.String r20) {
        /*
            Method dump skipped, instructions count: 494
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.poi.newdetail.PoiDetailNewPageManager.LJII(androidx.fragment.app.FragmentActivity, com.ss.android.ugc.aweme.poi.model.PoiBundle, X.0znN, java.lang.String):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0072  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean LJI(androidx.fragment.app.FragmentActivity r13, final com.ss.android.ugc.aweme.poi.model.PoiBundle r14, java.lang.String r15, final android.content.Intent r16, final java.lang.String r17) {
        /*
            java.lang.String r0 = "activity"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
            java.lang.String r0 = "uuid"
            r2 = r17
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            r1 = 0
            r7 = r15
            if (r7 != 0) goto L11
            return r1
        L11:
            X.0zmQ r0 = com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt.LJIIZILJ()
            r0.LIZLLL()
            long r8 = android.os.SystemClock.elapsedRealtime()
            X.C1903320zWJ.LIZLLL(r2)
            X.0znO r0 = new X.0znO
            r0.<init>()
            r0.LIZ = r1
            r3 = 1
            r0.LIZIZ = r3
            X.0znN r6 = r0.LIZ()
            r4 = r16
            if (r4 == 0) goto L85
            java.lang.String r0 = "track_enter_detail"
            int r1 = r4.getIntExtra(r0, r3)
            if (r1 != r3) goto L86
            if (r4 == 0) goto L86
            java.lang.String r0 = "track_enter_detail_extra_param"
            java.lang.String r11 = r4.getStringExtra(r0)
        L41:
            java.lang.Integer r10 = java.lang.Integer.valueOf(r1)
            com.bytedance.locallife.poi.newdetail.PoiDetailNewPageManager$startPoiLightFullPage$dialogFragment$1 r12 = new com.bytedance.locallife.poi.newdetail.PoiDetailNewPageManager$startPoiLightFullPage$dialogFragment$1
            r5 = r14
            r12.<init>()
            com.bytedance.locallife.dito.core.DitoCommonDialogFragment r4 = LJFF(r5, r6, r7, r8, r10, r11, r12)
            java.lang.String r0 = "#F3F3F4"
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(r0)
            r4.setContentBackground(r0)
            androidx.fragment.app.FragmentManager r1 = r13.getSupportFragmentManager()
            java.lang.String r0 = "activity.supportFragmentManager"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.lang.String r0 = "poi"
            r4.show(r1, r0)
            java.lang.ref.WeakReference r0 = new java.lang.ref.WeakReference
            r0.<init>(r4)
            com.bytedance.locallife.poi.newdetail.PoiDetailNewPageManager.LJI = r0
            int r1 = X.C1908210zeC.LIZ
            r0 = 2
            if (r1 != r0) goto L81
            X.0zds r2 = com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt.LJJIII()
            r0 = 3000(0xbb8, double:1.482E-320)
            r2.LIZJ(r0)
            r2.LIZ()
            r2.LIZIZ()
        L81:
            LIZIZ(r5, r13, r4)
            return r3
        L85:
            r1 = 1
        L86:
            r11 = 0
            goto L41
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.poi.newdetail.PoiDetailNewPageManager.LJI(androidx.fragment.app.FragmentActivity, com.ss.android.ugc.aweme.poi.model.PoiBundle, java.lang.String, android.content.Intent, java.lang.String):boolean");
    }

    public static DitoCommonDialogFragment LJFF(PoiBundle poiBundle, C1913900znN c1913900znN, String str, long j, Integer num, String str2, Function2 function2) {
        DitoCommonDialogFragment ditoCommonDialogFragment = new DitoCommonDialogFragment();
        final PoiDetailBizContainerFragment poiDetailBizContainerFragmentLIZLLL = LIZ.LIZLLL(poiBundle, c1913900znN, str, j, num, str2, function2);
        ditoCommonDialogFragment.setStyle(0, R.style.__res_0x7f120a05);
        ditoCommonDialogFragment.setChildFragment(poiDetailBizContainerFragmentLIZLLL);
        ditoCommonDialogFragment.setMListener(new InterfaceC824710WGs() { // from class: X.0zf1
            @Override // X.InterfaceC824710WGs
            public final void LIZ(boolean z) {
                poiDetailBizContainerFragmentLIZLLL.PV().LJJJJZI(1, "onWindowFocusChanged").setValue(new JSONObject().put("focus", z));
            }
        });
        poiDetailBizContainerFragmentLIZLLL.M = ditoCommonDialogFragment;
        return ditoCommonDialogFragment;
    }

    public static void LIZJ(PoiDetailNewPageManager poiDetailNewPageManager, PoiBundle poiBundle, String uuid, C1913900znN params, Bundle bundle, PrefetchType prefetchType, int i) {
        String str;
        String str2;
        Map<String, ? extends Object> linkedHashMap;
        Map<String, String> map = null;
        if ((i & 8) != 0) {
            bundle = null;
        }
        if ((i & 16) != 0) {
            prefetchType = PrefetchType.INTERCEPTOR_PREFETCH;
        }
        poiDetailNewPageManager.getClass();
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(prefetchType, "prefetchType");
        if (poiBundle != null) {
            str = poiBundle.bizCode;
        } else {
            str = null;
        }
        C1908440zeZ c1908440zeZLJFF = C1908180ze9.LIZ(str).LJFF();
        InterfaceC1908420zeX interfaceC1908420zeXLJJIJLIJ = HostServiceUtilsKt.LJJIJLIJ();
        if (poiBundle != null) {
            str2 = poiBundle.bizCode;
            map = poiBundle.requestHeaderParamsMap;
        } else {
            str2 = null;
        }
        DitoPoiApi ditoPoiApiLIZ = c1908440zeZLJFF.LIZ(uuid, interfaceC1908420zeXLJJIJLIJ.LJIIL(str2, map));
        InterfaceC1908420zeX interfaceC1908420zeXLJJIJLIJ2 = HostServiceUtilsKt.LJJIJLIJ();
        String strValueOf = String.valueOf(params.LIZ);
        String strValueOf2 = String.valueOf(params.LJI);
        if (poiBundle == null || (linkedHashMap = poiBundle.moreRequestParamsMap) == null) {
            linkedHashMap = new LinkedHashMap<>();
        }
        ditoPoiApiLIZ.LIZ((C1908380zeT) interfaceC1908420zeXLJJIJLIJ2.LJIIJ(c1908440zeZLJFF.LIZIZ(poiBundle, strValueOf, strValueOf2, linkedHashMap), bundle), prefetchType);
    }

    public final PoiDetailBizContainerFragment LIZLLL(PoiBundle poiBundle, C1913900znN params, String str, long j, Integer num, String str2, Function2<? super String, ? super Bundle, Unit> function2) {
        String strLIZ;
        String str3;
        Map<String, Object> linkedHashMap;
        Unit unit;
        Map<? extends String, ? extends Object> map;
        String queryParameter;
        Intrinsics.checkNotNullParameter(params, "params");
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "randomUUID().toString()");
        C1903320zWJ.LIZLLL(string);
        String queryParameter2 = null;
        if (poiBundle == null || (strLIZ = poiBundle.sessionId) == null) {
            strLIZ = HostServiceUtilsKt.LJJJJL().LIZ();
        }
        String str4 = "";
        if (str == null) {
            str3 = "";
        } else {
            str3 = str;
        }
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str3));
        if (poiBundle == null || (linkedHashMap = poiBundle.moreRequestParamsMap) == null) {
            linkedHashMap = new LinkedHashMap<>();
        }
        Uri data = intent.getData();
        if (data != null && (queryParameter = data.getQueryParameter("request_params")) != null) {
            str4 = queryParameter;
        }
        try {
            Object objLIZ = C02A8.LIZ(str4, Map.class);
            if ((objLIZ instanceof Map) && (map = (Map) objLIZ) != null) {
                linkedHashMap.putAll(map);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.m1866constructorimpl(unit);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.p.new1.poi67", "pre3reqandbupoiquifr", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        if (poiBundle != null) {
            poiBundle.moreRequestParamsMap = linkedHashMap;
        }
        Bundle bundle = new Bundle();
        Uri data2 = intent.getData();
        if (data2 != null) {
            queryParameter2 = data2.getQueryParameter("request_params");
        }
        C1290520jZv.LIZ(bundle, "request_params", queryParameter2);
        if (function2 != null) {
            function2.invoke(strLIZ, bundle);
        } else {
            LIZJ(this, poiBundle, string, params, bundle, null, 16);
        }
        C1909210zfo<PoiDetailBizContainerFragment> c1909210zfo = PoiFragmentDelegate.LIZ;
        boolean z = true;
        if (num != null && num.intValue() != 1) {
            z = false;
        }
        return PoiFragmentDelegate.LIZ(poiBundle, params, j, z, str2, bundle, str);
    }
}
