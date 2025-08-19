package com.ss.android.ugc.aweme.commercialize.service;

import X.AbstractC673860QOn;
import X.C0QLV;
import X.C673850QOm;
import X.CallableC443101hC;
import X.InterfaceC1017790cU2;
import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStub;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.nita.Nita;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commercialize.ab.AdViewPreloadMonitorSample;
import com.ss.android.ugc.aweme.commercialize.service.AdViewPreloadServiceImpl;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.KeepPreloadViewOnUnbindAB;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS55S0301000_1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public final class AdViewPreloadServiceImpl implements IAdViewPreloadService {
    public static volatile AdViewPreloadServiceImpl LIZIZ;
    public final Map<Integer, String> LIZ = new LinkedHashMap();

    public static AdViewPreloadServiceImpl LJFF() {
        if (LIZIZ == null) {
            synchronized (AdViewPreloadServiceImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new AdViewPreloadServiceImpl();
                }
            }
        }
        return LIZIZ;
    }

    public static IAdViewPreloadService LJ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IAdViewPreloadService.class, false);
        if (serviceFromMap != null) {
            return (IAdViewPreloadService) serviceFromMap;
        }
        return LJFF();
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IAdViewPreloadService
    public final void release(Context context) {
        Map<Integer, String> map;
        Collection<String> collectionValues;
        try {
            if (!((Boolean) KeepPreloadViewOnUnbindAB.LIZ.getValue()).booleanValue() && (map = this.LIZ) != null && (collectionValues = ((LinkedHashMap) map).values()) != null) {
                for (String str : collectionValues) {
                    if (!TextUtils.isEmpty(str)) {
                        Nita.INSTANCE.getClass();
                        Nita.LJ(context, str);
                        Nita.LJIIZILJ(str);
                    }
                }
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.se.adv2", "rel", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.commercialize.service.IAdViewPreloadService
    public final void LIZ(Activity activity, List<Integer> list) {
        AbstractC673860QOn abstractC673860QOn;
        C0QLV c0qlv;
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (list.isEmpty()) {
            return;
        }
        InterfaceC1017790cU2 inflater = null;
        if ((activity instanceof C0QLV) && (c0qlv = (C0QLV) activity) != null) {
            inflater = c0qlv.getInflater();
        }
        if ((inflater instanceof AbstractC673860QOn) && (abstractC673860QOn = (AbstractC673860QOn) inflater) != null) {
            C673850QOm c673850QOmLJ = abstractC673860QOn.LJ();
            Iterator<Integer> it = list.iterator();
            while (it.hasNext()) {
                c673850QOmLJ.LIZ(it.next().intValue(), 1);
            }
            c673850QOmLJ.LIZIZ.LIZLLL(c673850QOmLJ, 0L);
        }
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IAdViewPreloadService
    public final View LIZJ(Activity activity, ViewStub viewStub) {
        Object obj;
        Object objInflate;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(viewStub, "viewStub");
        Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = 1;
        try {
            ViewParent parent = viewStub.getParent();
            Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
            ViewGroup viewGroup = (ViewGroup) parent;
            Nita nita = Nita.INSTANCE;
            ALambdaS55S0301000_1 aLambdaS55S0301000_1 = new ALambdaS55S0301000_1(intRef, activity, R.layout.__res_0x7f0d1e00, viewGroup, 0);
            nita.getClass();
            View viewLJIIIIZZ = Nita.LJIIIIZZ(R.layout.__res_0x7f0d1e00, activity, "FeedAd_AdMaskManager", aLambdaS55S0301000_1);
            int iIndexOfChild = viewGroup.indexOfChild(viewStub);
            ViewGroup.LayoutParams layoutParams = viewStub.getLayoutParams();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeViewInLayout(viewGroup, viewStub);
            viewGroup.addView(viewLJIIIIZZ, iIndexOfChild, layoutParams);
            Result.m1866constructorimpl(viewLJIIIIZZ);
            obj = viewLJIIIIZZ;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.se.adv2", "infvstu", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            obj = objCreateFailure;
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(obj);
        if (thM1869exceptionOrNullimpl == null) {
            thM1869exceptionOrNullimpl = null;
            objInflate = obj;
        } else {
            intRef.element = -1;
            objInflate = viewStub.inflate();
        }
        View view = (View) objInflate;
        int i = intRef.element;
        if (AdViewPreloadMonitorSample.LIZ()) {
            Task.callInBackground(new CallableC443101hC("FeedAd_AdMaskManager", i, thM1869exceptionOrNullimpl));
        }
        Intrinsics.checkNotNullExpressionValue(objInflate, "apply(...)");
        return view;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IAdViewPreloadService
    public final void LIZIZ(final Activity activity, final int[] resIds, final String tag, final int i) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(resIds, "resIds");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Task.call(new Callable() { // from class: X.0hrz
            @Override // java.util.concurrent.Callable
            public final Object call() {
                ArrayList arrayList = new ArrayList();
                int[] iArr = resIds;
                if (iArr != null) {
                    String str = tag;
                    Activity activity2 = activity;
                    int i2 = i;
                    for (int i3 : iArr) {
                        Nita.INSTANCE.getClass();
                        if (Nita.LIZIZ(str, i3, activity2) < i2) {
                            arrayList.add(Integer.valueOf(i3));
                        }
                    }
                }
                if (!arrayList.isEmpty()) {
                    C1672450tVw c1672450tVwLIZ = Nita.LIZ(Nita.INSTANCE, tag, null, null, 6);
                    c1672450tVwLIZ.b = activity;
                    c1672450tVwLIZ.c = i;
                    AdViewPreloadServiceImpl adViewPreloadServiceImpl = this;
                    String str2 = tag;
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        int iIntValue = ((Number) it.next()).intValue();
                        c1672450tVwLIZ.LIZIZ(iIntValue);
                        adViewPreloadServiceImpl.LIZ.put(Integer.valueOf(iIntValue), str2);
                    }
                    c1672450tVwLIZ.LIZ();
                    AdViewPreloadServiceImpl adViewPreloadServiceImpl2 = this;
                    final String str3 = tag;
                    adViewPreloadServiceImpl2.getClass();
                    if (AdViewPreloadMonitorSample.LIZ()) {
                        Task.callInBackground(new Callable() { // from class: X.01hB
                            @Override // java.util.concurrent.Callable
                            public final Object call() {
                                Object objCreateFailure;
                                String str4 = str3;
                                try {
                                    JSONObject jSONObject = new JSONObject();
                                    jSONObject.put(Scene.SCENE_SERVICE, "preload_view");
                                    jSONObject.put("action", "create");
                                    jSONObject.put("tag", str4);
                                    TrackerAttributionWrapper.mobClickHelperOnEventV3("rd_monitor_ad_pref", jSONObject, "com.ss.android.ugc.aweme.commercialize.service.AdViewPreloadServiceImpl", "com.ss.android.ugc.aweme.commercialize.service.AdViewPreloadServiceImpl$monitorCreate$1", "call-xLWZpok", "()Lkotlin/Result;", "0");
                                    objCreateFailure = Unit.INSTANCE;
                                    Result.m1866constructorimpl(objCreateFailure);
                                } catch (Throwable th) {
                                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.se.AdViewPreloadServiceImpl$monitorCreate$1", "call-xLWZpok", "java/lang/Throwable", ProfileManager.VERSION);
                                    objCreateFailure = ResultKt.createFailure(th);
                                    Result.m1866constructorimpl(objCreateFailure);
                                }
                                return Result.m1865boximpl(objCreateFailure);
                            }
                        });
                    }
                    return Unit.INSTANCE;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("View ");
                sb.append(tag);
                sb.append(" has already preload but haven't consumed");
                StringBuilderCache.release(sb);
                return 0;
            }
        }, Task.BACKGROUND_EXECUTOR);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x007b  */
    @Override // com.ss.android.ugc.aweme.commercialize.service.IAdViewPreloadService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.View LIZLLL(final android.app.Activity r12, final int r13, java.lang.String r14, final android.view.ViewGroup r15, final boolean r16, int r17) throws java.lang.Throwable {
        /*
            r11 = this;
            java.lang.String r0 = "activity"
            r7 = r12
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "tag"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r14, r0)
            kotlin.jvm.internal.Ref$IntRef r6 = new kotlin.jvm.internal.Ref$IntRef
            r6.<init>()
            r0 = 1
            r6.element = r0
            r10 = r16
            r9 = r15
            r8 = r13
            kotlin.jvm.internal.Ref$BooleanRef r5 = new kotlin.jvm.internal.Ref$BooleanRef     // Catch: java.lang.Throwable -> L48
            r5.<init>()     // Catch: java.lang.Throwable -> L48
            com.bytedance.nita.Nita r0 = com.bytedance.nita.Nita.INSTANCE     // Catch: java.lang.Throwable -> L48
            com.ss.android.ugc.aweme.commercialize.service.AdViewPreloadServiceImpl$getView$1$1 r4 = new com.ss.android.ugc.aweme.commercialize.service.AdViewPreloadServiceImpl$getView$1$1     // Catch: java.lang.Throwable -> L48
            r4.<init>()     // Catch: java.lang.Throwable -> L48
            r0.getClass()     // Catch: java.lang.Throwable -> L48
            android.view.View r4 = com.bytedance.nita.Nita.LJIIIIZZ(r8, r7, r14, r4)     // Catch: java.lang.Throwable -> L48
            if (r10 == 0) goto L35
            boolean r0 = r5.element     // Catch: java.lang.Throwable -> L48
            if (r0 != 0) goto L35
            if (r9 == 0) goto L35
            r9.addView(r4)     // Catch: java.lang.Throwable -> L48
        L35:
            r2 = r17
            if (r2 <= 0) goto L42
            r0 = 1
            int[] r1 = new int[r0]     // Catch: java.lang.Throwable -> L48
            r0 = 0
            r1[r0] = r8     // Catch: java.lang.Throwable -> L48
            r11.LIZIZ(r7, r1, r14, r2)     // Catch: java.lang.Throwable -> L46
        L42:
            kotlin.Result.m1866constructorimpl(r4)     // Catch: java.lang.Throwable -> L46
            goto L5b
        L46:
            r4 = move-exception
            goto L49
        L48:
            r4 = move-exception
        L49:
            java.lang.String r3 = "c.s.a.u.aw.com1.se.adv2"
            java.lang.String r2 = "gv"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r4 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r4)
        L5b:
            java.lang.Throwable r3 = kotlin.Result.m1869exceptionOrNullimpl(r4)
            if (r3 != 0) goto L7b
            r3 = 0
        L62:
            r2 = r4
            android.view.View r2 = (android.view.View) r2
            int r1 = r6.element
            boolean r0 = com.ss.android.ugc.aweme.commercialize.ab.AdViewPreloadMonitorSample.LIZ()
            if (r0 == 0) goto L75
            X.01hC r0 = new X.01hC
            r0.<init>(r14, r1, r3)
            bolts.Task.callInBackground(r0)
        L75:
            java.lang.String r0 = "apply(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r0)
            return r2
        L7b:
            r0 = -1
            r6.element = r0
            android.view.LayoutInflater r0 = android.view.LayoutInflater.from(r7)
            android.view.View r4 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(r0, r8, r9, r10)
            goto L62
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commercialize.service.AdViewPreloadServiceImpl.LIZLLL(android.app.Activity, int, java.lang.String, android.view.ViewGroup, boolean, int):android.view.View");
    }
}
