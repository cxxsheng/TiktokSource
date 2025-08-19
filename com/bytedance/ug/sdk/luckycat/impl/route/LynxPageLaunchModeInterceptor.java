package com.bytedance.ug.sdk.luckycat.impl.route;

import O.O;
import X.C0WWX;
import X.C1155470g46;
import X.C1155850g4i;
import X.C1160410gC4;
import X.C818870Vxa;
import android.app.Activity;
import android.net.Uri;
import android.os.Looper;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatSettingsManger;
import com.bytedance.ug.sdk.route.LuckyRouteInterceptor;
import com.bytedance.ug.sdk.route.LuckyRouteRequest;
import com.bytedance.ug.sdk.tools.lifecycle.LifecycleSDK;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes14.dex */
public final class LynxPageLaunchModeInterceptor implements LuckyRouteInterceptor {
    public static final C0WWX Companion = new Object() { // from class: X.0WWX
    };

    @Override // com.bytedance.ug.sdk.route.LuckyRouteInterceptor
    public boolean canIntercept(LuckyRouteRequest luckyRouteRequest) {
        return true;
    }

    @Override // com.bytedance.ug.sdk.route.LuckyRouteInterceptor
    public int getInterceptorType() {
        return 0;
    }

    @Override // com.bytedance.ug.sdk.route.LuckyRouteInterceptor
    public boolean isMustBeAwakened() {
        return true;
    }

    public final boolean isActive(Activity activity) {
        if (activity == null || activity.isDestroyed() || activity.isFinishing()) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final LinkedList<Activity> getPendingClosedActivity(Activity activity) {
        if (activity != null) {
            LinkedList<Activity> linkedList = new LinkedList<>();
            Activity[] activityStack = LifecycleSDK.getActivityStack();
            Intrinsics.checkExpressionValueIsNotNull(activityStack, "LifecycleSDK.getActivityStack()");
            LinkedList linkedList2 = new LinkedList(ArraysKt___ArraysKt.reversed(activityStack));
            for (Object objPop = linkedList2.pop(); objPop != null; objPop = linkedList2.pop()) {
                linkedList.add(objPop);
                if (Intrinsics.areEqual(objPop, activity)) {
                    break;
                }
            }
            return linkedList;
        }
        return new LinkedList<>();
    }

    private final Uri getTargetUriByRequest(LuckyRouteRequest luckyRouteRequest) {
        Object obj;
        boolean z;
        try {
            Uri uri = Uri.parse(luckyRouteRequest.getUrl());
            boolean zLJIIIZ = C1155470g46.LJIIIZ(uri.toString());
            Uri uri2 = uri;
            if (!zLJIIIZ) {
                String queryParameter = uri.getQueryParameter("url");
                if (queryParameter == null || StringsKt__StringsKt.isBlank(queryParameter)) {
                    z = true;
                } else {
                    z = false;
                }
                if (z || !C1155470g46.LJIIIZ(queryParameter)) {
                    queryParameter = uri.getQueryParameter("surl");
                }
                Uri uri3 = Uri.parse(queryParameter);
                Intrinsics.checkExpressionValueIsNotNull(uri3, "Uri.parse(url)");
                uri2 = uri3;
            }
            Result.m1866constructorimpl(uri2);
            obj = uri2;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.im.rou.lyn11", "gtaruribre", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            obj = objCreateFailure;
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(obj);
        if (thM1869exceptionOrNullimpl != null) {
            C1160410gC4.LIZIZ("LynxPageLaunchMode", O.C("parse url error. url = ", luckyRouteRequest.getUrl(), Log.getStackTraceString(thM1869exceptionOrNullimpl)));
        }
        boolean zM1872isFailureimpl = Result.m1872isFailureimpl(obj);
        Object obj2 = obj;
        if (zM1872isFailureimpl) {
            obj2 = null;
        }
        return (Uri) obj2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:46:0x0008, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void closeOld(java.util.List<? extends android.net.Uri> r11) {
        /*
            r10 = this;
            java.util.LinkedList r0 = X.C0WWY.LIZIZ()
            java.util.Iterator r9 = r0.iterator()
        L8:
            boolean r0 = r9.hasNext()
            java.lang.String r2 = "LynxPageLaunchMode"
            r3 = 0
            if (r0 == 0) goto L87
            java.lang.Object r8 = r9.next()
            r4 = r8
            X.0WWW r4 = (X.C0WWW) r4
            X.0fya r0 = r4.LIZIZ     // Catch: java.lang.Throwable -> L26
            java.lang.String r0 = r0.getCurrentUrl()     // Catch: java.lang.Throwable -> L26
            android.net.Uri r1 = android.net.Uri.parse(r0)     // Catch: java.lang.Throwable -> L26
            kotlin.Result.m1866constructorimpl(r1)     // Catch: java.lang.Throwable -> L26
            goto L39
        L26:
            r7 = move-exception
            java.lang.String r6 = "c.b.ug.sd.lu.im.rou.lyn11"
            java.lang.String r5 = "clool"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r7, r6, r5, r1, r0)
            java.lang.Object r1 = kotlin.ResultKt.createFailure(r7)
            kotlin.Result.m1866constructorimpl(r1)
        L39:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r1)
            if (r0 == 0) goto L40
            r1 = r3
        L40:
            android.net.Uri r1 = (android.net.Uri) r1
            if (r1 == 0) goto L48
            java.lang.String r3 = r1.getPath()
        L48:
            boolean r0 = r11 instanceof java.util.Collection
            if (r0 == 0) goto L56
            r0 = r11
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L56
            goto L8
        L56:
            java.util.Iterator r1 = r11.iterator()
        L5a:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L8
            java.lang.Object r0 = r1.next()
            android.net.Uri r0 = (android.net.Uri) r0
            java.lang.String r0 = r0.getPath()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r0)
            if (r0 == 0) goto L5a
            X.0fya r0 = r4.LIZIZ
            boolean r0 = r0.isTab()
            if (r0 == 0) goto L7e
            java.lang.String r0 = "current container is tab. so ignore it"
            X.C1160410gC4.LIZJ(r2, r0)
            goto L8
        L7e:
            android.app.Activity r0 = r4.LIZ
            boolean r0 = r10.isActive(r0)
            if (r0 == 0) goto L8
            r3 = r8
        L87:
            X.0WWW r3 = (X.C0WWW) r3
            if (r3 == 0) goto Lae
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "try close "
            r1.append(r0)
            X.0fya r0 = r3.LIZIZ
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C1160410gC4.LIZJ(r2, r0)
            X.0fya r1 = r3.LIZIZ
            kotlin.jvm.internal.ALambdaS851S0100000_20 r2 = new kotlin.jvm.internal.ALambdaS851S0100000_20
            r0 = 232(0xe8, float:3.25E-43)
            r2.<init>(r1, r0)
            r0 = 200(0xc8, double:9.9E-322)
            r10.runOnMainThread(r0, r2)
        Lae:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ug.sdk.luckycat.impl.route.LynxPageLaunchModeInterceptor.closeOld(java.util.List):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:72:0x0008, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void clearTop(java.util.List<android.net.Uri> r18) {
        /*
            Method dump skipped, instructions count: 336
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ug.sdk.luckycat.impl.route.LynxPageLaunchModeInterceptor.clearTop(java.util.List):void");
    }

    @Override // com.bytedance.ug.sdk.route.LuckyRouteInterceptor
    public boolean intercept(LuckyRouteRequest luckyRouteRequest) {
        int iIntValue;
        Object objCreateFailure;
        if (luckyRouteRequest == null || !C1155470g46.LJIIL(luckyRouteRequest.getUrl())) {
            return false;
        }
        LuckyCatSettingsManger luckyCatSettingsManger = C818870Vxa.LIZ;
        Intrinsics.checkExpressionValueIsNotNull(luckyCatSettingsManger, "LuckyCatSettingsManger.getInstance()");
        luckyCatSettingsManger.getClass();
        Object objLJIIJ = luckyCatSettingsManger.LJIIJ("container_config", "router_preprocess_launch_mode_enable");
        if (objLJIIJ instanceof Integer) {
            iIntValue = ((Integer) objLJIIJ).intValue();
        } else {
            try {
                if (objLJIIJ instanceof String) {
                    iIntValue = Integer.parseInt((String) objLJIIJ);
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.im.man.LuckyCatSettingsManger", "getNestingDollsMethod", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
            return false;
        }
        if (iIntValue >= 0) {
            Uri targetUriByRequest = getTargetUriByRequest(luckyRouteRequest);
            C1160410gC4.LIZJ("LynxPageLaunchMode", " >>>>> handle url = " + targetUriByRequest + " <<<<<");
            if (targetUriByRequest != null) {
                int launchMode = getLaunchMode(luckyRouteRequest, iIntValue);
                C1160410gC4.LIZJ("LynxPageLaunchMode", "launch mode = " + launchMode);
                try {
                    objCreateFailure = Uri.parse(C1155850g4i.b.replaceUrl(targetUriByRequest.toString(), false));
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.b.ug.sd.lu.im.rou.lyn11", "int", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th2);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (Result.m1872isFailureimpl(objCreateFailure)) {
                    objCreateFailure = null;
                }
                ArrayList arrayList = new ArrayList();
                arrayList.add(targetUriByRequest);
                if (objCreateFailure != null) {
                    arrayList.add(objCreateFailure);
                    StringBuilder sb = new StringBuilder("replaced -> ");
                    ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        arrayList2.add(((Uri) it.next()).getPath());
                    }
                    sb.append(arrayList2);
                    C1160410gC4.LIZJ("LynxPageLaunchMode", sb.toString());
                }
                if (launchMode != 1) {
                    if (launchMode == 2) {
                        clearTop(arrayList);
                    }
                } else {
                    closeOld(arrayList);
                }
                C1160410gC4.LIZJ("LynxPageLaunchMode", " >>>>> handle url finished. " + targetUriByRequest + " <<<<<");
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.07nh] */
    private final void runOnMainThread(long j, final Function0<Unit> function0) {
        if (Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper()) && j == 0) {
            function0.invoke();
            return;
        }
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "LynxPageLaunchModeInterceptor_runOnMainThread");
        if (function0 != null) {
            function0 = new Runnable() { // from class: X.07nh
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    Intrinsics.checkExpressionValueIsNotNull(function0.invoke(), "invoke(...)");
                }
            };
        }
        transmitHandler.postDelayed((Runnable) function0, j);
    }

    private final int getLaunchMode(LuckyRouteRequest luckyRouteRequest, int i) {
        Object objCreateFailure;
        int i2;
        try {
            String queryParameter = Uri.parse(luckyRouteRequest.getUrl()).getQueryParameter("launch_mode");
            if (queryParameter != null && queryParameter.length() != 0) {
                i2 = Integer.parseInt(queryParameter);
            } else {
                i2 = i;
            }
            objCreateFailure = Integer.valueOf(i2);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.im.rou.lyn11", "glaumod1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Integer numValueOf = Integer.valueOf(i);
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = numValueOf;
        }
        return ((Number) objCreateFailure).intValue();
    }
}
