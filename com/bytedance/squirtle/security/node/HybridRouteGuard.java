package com.bytedance.squirtle.security.node;

import X.C02G4;
import X.C0IQT;
import X.C0IQU;
import X.C1233800i6R;
import X.C1235250i8m;
import X.C1235360i8x;
import X.C1235380i8z;
import X.C1235390i90;
import X.C1235440i95;
import X.C1235460i97;
import X.C1235470i98;
import X.C1235590i9K;
import X.C1235610i9M;
import X.C1235720i9X;
import X.C1235730i9Y;
import X.C1235740i9Z;
import X.C1235750i9a;
import X.C1235780i9d;
import X.C1235800i9f;
import X.C1235810i9g;
import X.C5633021k;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.webkit.WebView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.squirtle.security.config.SecDomainHelper;
import com.bytedance.squirtle.security.route.api.LaunchFrom;
import com.bytedance.squirtle.security.route.api.RouteLogType;
import com.bytedance.squirtle.security.sfw.SFWManager;
import com.ss.android.ugc.aweme.R;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.TypeCastException;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS178S1100000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class HybridRouteGuard {
    public String LIZ;
    public Integer LIZIZ;
    public C0IQT LIZJ;
    public final C1235610i9M LIZLLL;
    public final RouteSceneDetector LJ;

    public HybridRouteGuard(C1235610i9M c1235610i9M, RouteSceneDetector routeSceneDetector) {
        this.LIZLLL = c1235610i9M;
        this.LJ = routeSceneDetector;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Pair<Boolean, C0IQT> LIZ(WebView webView, C1235720i9X c1235720i9X) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        Activity activity;
        Object objCreateFailure;
        C1235360i8x c1235360i8x;
        boolean zLIZIZ;
        boolean zBooleanValue;
        C1235470i98 c1235470i98;
        C1235380i8z c1235380i8z;
        boolean z;
        int i;
        Map<String, Object> mapLIZ;
        Object obj;
        Integer numValueOf;
        C02G4 c02g4;
        String string;
        String strLIZ;
        C02G4 c02g4LIZ;
        Integer num;
        String str = c1235720i9X.LIZ;
        int iIdentityHashCode = System.identityHashCode(webView);
        C0IQT c0iqt = this.LIZJ;
        if (Intrinsics.areEqual(this.LIZ, str) && (num = this.LIZIZ) != null && num.intValue() == iIdentityHashCode && c0iqt != null) {
            return new Pair<>(Boolean.valueOf(c0iqt.LIZ), c0iqt);
        }
        this.LIZIZ = Integer.valueOf(iIdentityHashCode);
        this.LIZ = str;
        C1235250i8m.LIZJ("HybridRouteGuard", new ALambdaS178S1100000_1(str, webView, 4));
        long jNanoTime = System.nanoTime();
        Context context = webView.getContext();
        Intrinsics.checkExpressionValueIsNotNull(context, "webView.context");
        C1235750i9a c1235750i9a = null;
        ArrayList arrayList = new ArrayList();
        while (context instanceof ContextWrapper) {
            if (context instanceof Activity) {
                activity = (Activity) context;
                break;
            }
            if (Intrinsics.areEqual(context.getClass().getName(), "com.android.internal.policy.DecorContext")) {
                try {
                    Field mActivityContextField = context.getClass().getDeclaredField("mActivityContext");
                    Intrinsics.checkExpressionValueIsNotNull(mActivityContextField, "mActivityContextField");
                    mActivityContextField.setAccessible(true);
                    Object obj2 = mActivityContextField.get(context);
                    if (obj2 != null) {
                        Activity activity2 = (Activity) ((WeakReference) obj2).get();
                        if (activity2 != null) {
                            activity = activity2;
                            break;
                        }
                    } else {
                        throw new TypeCastException("null cannot be cast to non-null type java.lang.ref.WeakReference<android.app.Activity?>");
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.squirtle.sec.ut.LaunchUtils", "getActivityFromDecorContext", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
            arrayList.add(context);
            context = ((ContextWrapper) context).getBaseContext();
            if (context == null || arrayList.contains(context)) {
                break;
            }
        }
        activity = null;
        if (activity == null || activity.isFinishing() || activity.isDestroyed()) {
            activity = null;
        }
        try {
            objCreateFailure = C5633021k.LIZ(str);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.squirtle.sec.nod.HybridRouteGuard", "onUrlChanged", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        C02G4 c02g4LIZ2 = (C02G4) objCreateFailure;
        if (activity != null) {
            C1235730i9Y c1235730i9Y = C1235780i9d.LIZ.get(C1235390i90.LIZ(activity));
            if (c1235730i9Y == null || (c1235360i8x = c1235730i9Y.LIZIZ) == null) {
                this.LIZLLL.LIZ();
                c1235360i8x = c1235360i8x;
                C1235360i8x c1235360i8x2 = new C1235360i8x(c02g4LIZ2, null, 0L, false, null, "internal", C1235740i9Z.LIZ(activity), new C1235470i98("fake", 6), new C1235460i97("", -100, 0L, "", 24), null, 247262);
                RouteSceneDetector routeSceneDetector = this.LJ;
                if (c02g4LIZ2 != null) {
                    c02g4LIZ = c02g4LIZ2;
                } else {
                    c02g4LIZ = C5633021k.LIZ("");
                }
                routeSceneDetector.getClass();
                RouteSceneDetector.LIZ(null, c1235360i8x, c02g4LIZ);
                this.LIZLLL.LIZIZ(c1235360i8x);
                C1235610i9M c1235610i9M = this.LIZLLL;
                c1235610i9M.LIZ = c1235360i8x;
                c1235610i9M.LJII(c1235360i8x);
            }
        } else {
            c1235360i8x = null;
        }
        Object tag = webView.getTag(R.id.yv4);
        if (!(tag instanceof Boolean)) {
            tag = null;
        }
        Boolean bool = (Boolean) tag;
        if (c02g4LIZ2 != null && (strLIZ = c02g4LIZ2.LIZ()) != null) {
            zLIZIZ = SecDomainHelper.LIZIZ(strLIZ, false);
        } else {
            zLIZIZ = false;
        }
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        String name = webView.getClass().getName();
        String str2 = c1235720i9X.LIZIZ;
        if (c1235360i8x != null) {
            c1235750i9a = c1235360i8x.LJFF;
            c1235470i98 = c1235360i8x.LJII;
            c1235380i8z = c1235360i8x.LJIJJ;
        } else {
            c1235470i98 = null;
            c1235380i8z = null;
        }
        C1235380i8z c1235380i8z2 = new C1235380i8z(zBooleanValue, zLIZIZ, name, str2, c1235720i9X.LIZJ, c1235720i9X.LJ, c1235380i8z, c1235750i9a, c1235470i98, c02g4LIZ2);
        if (c1235360i8x == null) {
            C1235360i8x c1235360i8xLJ = this.LIZLLL.LJ();
            if (c1235360i8xLJ != null) {
                C02G4 c02g42 = c1235360i8xLJ.LJIILJJIL;
                if (c02g42 == null || (string = c02g42.toString()) == null) {
                    string = "";
                }
                if (Intrinsics.areEqual(string, c1235720i9X.LIZLLL)) {
                    ((ArrayList) this.LIZLLL.LJFF).add(c1235380i8z2);
                    LinkedHashMap linkedHashMap = (LinkedHashMap) this.LIZLLL.LJ;
                    Object arrayList2 = linkedHashMap.get(str);
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList();
                        linkedHashMap.put(str, arrayList2);
                    }
                    ((List) arrayList2).add(c1235380i8z2);
                    return new Pair<>(Boolean.TRUE, C0IQU.LIZ);
                }
            }
            C1235610i9M c1235610i9M2 = this.LIZLLL;
            if (!c1235610i9M2.LJI) {
                c1235610i9M2.LIZ();
                this.LIZLLL.LJI = true;
                c1235360i8x = new C1235360i8x(c02g4LIZ2, null, 0L, false, null, "internal", C1235800i9f.LIZ, new C1235470i98("bad_case_fake", 6), new C1235460i97("", -100, 0L, "", 24), null, 247262);
                RouteSceneDetector routeSceneDetector2 = this.LJ;
                if (c02g4LIZ2 == null) {
                    c02g4LIZ2 = C5633021k.LIZ("");
                }
                routeSceneDetector2.getClass();
                RouteSceneDetector.LIZ(null, c1235360i8x, c02g4LIZ2);
                this.LIZLLL.LIZIZ(c1235360i8x);
                C1235610i9M c1235610i9M3 = this.LIZLLL;
                c1235610i9M3.LIZ = c1235360i8x;
                c1235610i9M3.LJII(c1235360i8x);
                c1235380i8z2.LJFF = c1235360i8x.LJFF;
                c1235380i8z2.LJII = c1235360i8x.LJII;
                c1235380i8z2.LIZIZ = c1235360i8x.LJIJJ;
            } else {
                c1235360i8x = c1235610i9M2.LIZ;
            }
        }
        if (c1235360i8x != null) {
            c1235360i8x.LJIJJ = c1235380i8z2;
        }
        if (Intrinsics.areEqual(c1235720i9X.LJFF, Boolean.TRUE) && c1235360i8x != null) {
            c1235360i8x.LJIL = 1;
        }
        C1235810i9g c1235810i9g = C1235590i9K.LIZ;
        C1235440i95 c1235440i95LJ = C1235590i9K.LJ(c1235380i8z2, c1235360i8x);
        c1235380i8z2.LJIILLIIL = c1235440i95LJ;
        boolean zAreEqual = Intrinsics.areEqual(c1235440i95LJ.LIZ, "pass");
        if (!zAreEqual && (bool == null || !bool.booleanValue())) {
            z = true;
        } else {
            z = false;
        }
        c1235380i8z2.LJIJ = z;
        this.LIZLLL.LIZIZ(c1235380i8z2);
        LinkedHashMap linkedHashMap2 = (LinkedHashMap) this.LIZLLL.LJ;
        Object arrayList3 = linkedHashMap2.get(str);
        if (arrayList3 == null) {
            arrayList3 = new ArrayList();
            linkedHashMap2.put(str, arrayList3);
        }
        ((List) arrayList3).add(c1235380i8z2);
        c1235380i8z2.LIZLLL += (System.nanoTime() - jNanoTime) / 1000;
        C1235250i8m.LIZIZ("HybridRouteGuard", "finish once route:" + c1235380i8z2.LJ);
        if (Intrinsics.areEqual(c1235720i9X.LJ.getValue(), LaunchFrom.LOAD_URL.getValue())) {
            C1233800i6R c1233800i6R = SFWManager.LIZ;
            i = 0;
            SFWManager.LIZ("container", "h5_load", "h5_load", MapsKt__MapsKt.mapOf(TuplesKt.to("url", str), TuplesKt.to("from_3rd", Boolean.valueOf(zLIZIZ)), TuplesKt.to("seclink_risk", c1235380i8z2.LJIIZILJ), TuplesKt.to("hybrid_method", c1235720i9X.LJ.getValue()), TuplesKt.to("schema", c1235720i9X.LIZLLL), TuplesKt.to("bid", c1235720i9X.LIZJ)));
            mapLIZ = null;
        } else {
            C1233800i6R c1233800i6R2 = SFWManager.LIZ;
            i = 0;
            mapLIZ = null;
            SFWManager.LIZ("container", "h5_load", null, MapsKt__MapsKt.mapOf(TuplesKt.to("url", str), TuplesKt.to("from_3rd", Boolean.valueOf(zLIZIZ)), TuplesKt.to("seclink_risk", c1235380i8z2.LJIIZILJ), TuplesKt.to("hybrid_method", c1235720i9X.LJ.getValue()), TuplesKt.to("schema", c1235720i9X.LIZLLL), TuplesKt.to("bid", c1235720i9X.LIZJ)));
        }
        C02G4 c02g43 = c1235380i8z2.LIZ;
        if (c02g43 != null) {
            this.LIZLLL.LJFF(c02g43.LIZJ, mapLIZ, str, c1235380i8z2.LJIIIIZZ, RouteLogType.Hybrid, mapLIZ);
        }
        if (c1235360i8x != null && (c02g4 = c1235360i8x.LJIILJJIL) != null) {
            obj = c02g4.LIZJ;
        } else {
            obj = mapLIZ;
        }
        String str3 = c1235440i95LJ.LIZIZ;
        if (c1235360i8x != null) {
            mapLIZ = c1235360i8x.LIZ();
            numValueOf = Integer.valueOf(c1235360i8x.LJIL);
        } else {
            numValueOf = Integer.valueOf(i);
        }
        C0IQT c0iqt2 = new C0IQT(zAreEqual, obj, str3, mapLIZ, numValueOf);
        this.LIZJ = c0iqt2;
        return new Pair<>(Boolean.valueOf(zAreEqual), c0iqt2);
    }
}
