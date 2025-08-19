package com.bytedance.squirtle.security.jump.consumer;

import X.C1235250i8m;
import X.C1236120iAB;
import X.C1236200iAJ;
import X.C1236240iAN;
import X.C1236350iAY;
import X.C1236370iAa;
import X.C1236380iAb;
import X.C1236410iAe;
import X.C1236480iAl;
import X.C1236510iAo;
import X.C1236650iB2;
import X.C1236830iBK;
import X.C1236840iBL;
import X.C1242220iK1;
import X.C1281690jLg;
import X.C5767026o;
import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.squirtle.security.jump.api.JudgeType;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS858S0100000_27;
import kotlin.jvm.internal.Ref;

/* loaded from: classes21.dex */
public final class UnitEventReport extends C1236370iAa {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v13, types: [T, java.lang.String] */
    @Override // X.C1236370iAa, X.C1236840iBL, X.InterfaceC1235320i8t
    public void onJumpEvent(C1236380iAb c1236380iAb) {
        Object objCreateFailure;
        String path;
        String scheme;
        String strLIZIZ;
        String str;
        int i;
        String strLIZ;
        int i2;
        List<C1236410iAe> list;
        String strLIZ2;
        List<String> list2;
        if (C1236840iBL.LIZIZ(c1236380iAb)) {
            return;
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Map<String, ? extends Object> map = null;
        try {
            Future<List<String>> future = c1236380iAb.LJJI;
            if (future != null && (list2 = future.get(100000L, TimeUnit.MILLISECONDS)) != null) {
                objCreateFailure = CollectionsKt___CollectionsKt.joinToString$default(list2, "|", null, null, 0, null, null, 62, null);
            } else {
                objCreateFailure = null;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.squirtle.sec.ju.con37.UnitEventReport", "onJumpEvent", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        String str2 = (String) objCreateFailure;
        String str3 = c1236380iAb.LIZLLL;
        Uri uri = c1236380iAb.LJIILL;
        if (uri != null) {
            path = uri.getPath();
        } else {
            path = null;
        }
        Uri uri2 = c1236380iAb.LJIILL;
        if (uri2 != null) {
            scheme = uri2.getScheme();
        } else {
            scheme = null;
        }
        Uri uri3 = c1236380iAb.LJIILL;
        if (uri3 != null) {
            strLIZIZ = C5767026o.LIZIZ(uri3);
        } else {
            strLIZIZ = null;
        }
        String str4 = c1236380iAb.LJIILLIIL;
        String str5 = c1236380iAb.LJIIZILJ;
        String str6 = c1236380iAb.LJIJ;
        String str7 = c1236380iAb.LJIJI;
        C1236830iBK c1236830iBK = c1236380iAb.LJII;
        if (c1236830iBK == null || (str = c1236830iBK.LIZ) == null) {
            str = "";
        }
        C1236200iAJ c1236200iAJ = c1236380iAb.LJI;
        if (c1236200iAJ != null) {
            i = c1236200iAJ.LIZ;
        } else {
            i = 300;
        }
        long j = c1236380iAb.LIZJ;
        if (c1236200iAJ != null) {
            map = c1236200iAJ.LIZLLL;
        }
        Throwable th2 = c1236380iAb.LJIIIZ;
        if (th2 != null) {
            strLIZ = C1236350iAY.LIZ(th2);
        } else {
            strLIZ = "closed trace";
        }
        C1236120iAB c1236120iAB = new C1236120iAB(i, str, c1236380iAb.LJIIIIZZ, c1236380iAb.LJ, str3, scheme, strLIZIZ, path, str4, str5, str6, str7, j, null, null, null, null, map, strLIZ, c1236380iAb.LJJ, str2, c1236380iAb.LJJII, c1236380iAb.LJJIII);
        c1236120iAB.LIZIZ(c1236380iAb.LJIILL);
        objectRef.element = c1236120iAB.LIZ(c1236380iAb.LIZIZ);
        c1236120iAB.LIZ.put("business_info", C1242220iK1.LIZJ(c1236380iAb.LJIILJJIL));
        C1236200iAJ c1236200iAJ2 = c1236380iAb.LJI;
        if (c1236200iAJ2 != null && (list = c1236200iAJ2.LIZJ) != null) {
            for (C1236410iAe c1236410iAe : list) {
                Map<String, Object> map2 = c1236410iAe.LIZLLL;
                if (map2 != null) {
                    for (Map.Entry<String, Object> entry : map2.entrySet()) {
                        String key = entry.getKey();
                        int iHashCode = key.hashCode();
                        if (iHashCode != -269929473) {
                            if (iHashCode == 1395955359 && key.equals("hit_strategy")) {
                                JudgeType judgeType = c1236410iAe.LIZ;
                                if (C1236650iB2.LIZIZ[judgeType.ordinal()] != 1) {
                                    strLIZ2 = C1236510iAo.LIZ(judgeType);
                                } else {
                                    strLIZ2 = "seclink";
                                }
                                Object value = entry.getValue();
                                Map<String, Object> map3 = c1236120iAB.LIZ;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append(strLIZ2);
                                sb.append("_hit");
                                map3.put(StringBuilderCache.release(sb), value);
                            } else {
                                c1236120iAB.LIZ.put(entry.getKey(), entry.getValue());
                            }
                        } else if (!key.equals("cost_time")) {
                            c1236120iAB.LIZ.put(entry.getKey(), entry.getValue());
                        }
                    }
                }
            }
        }
        C1235250i8m.LIZ("squirtle_sec_event", " UploadEvent = " + c1236120iAB.LIZJ() + "}, bundleInfo=" + ((String) objectRef.element), c1236380iAb.LJIIIZ);
        c1236380iAb.LJIIIIZZ = C1281690jLg.LIZ();
        C1236830iBK c1236830iBK2 = c1236380iAb.LJII;
        if (c1236830iBK2 != null) {
            i2 = c1236830iBK2.LIZJ;
        } else {
            i2 = 0;
        }
        int iLIZ = i2 * C1236480iAl.LIZIZ.LIZ();
        boolean z = C1236240iAN.LIZ;
        C1236240iAN.LIZLLL(iLIZ, "app_jump", c1236120iAB.LIZJ());
        C1236240iAN.LIZJ(C1236480iAl.LIZIZ.LJIIIZ(), "appjump_safety_performance", new ALambdaS858S0100000_27(c1236380iAb, 59));
    }
}
