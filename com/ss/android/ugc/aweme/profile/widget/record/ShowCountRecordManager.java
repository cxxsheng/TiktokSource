package com.ss.android.ugc.aweme.profile.widget.record;

import O.O;
import X.C0GEO;
import X.C0GER;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.utils.Logger;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes2.dex */
public final class ShowCountRecordManager {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(366));
    public static final ConcurrentHashMap<String, C0GEO> LIZIZ = new ConcurrentHashMap<>();
    public static volatile boolean LIZJ;

    public static Keva LIZIZ() {
        Object value = LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (Keva) value;
    }

    public static void LIZLLL() {
        if (LIZJ) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new ShowCountRecordManager$loadFromDiskAsync$1(null), 3, null);
    }

    public static void LJ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (!LIZJ) {
            return;
        }
        try {
            C0GEO c0geoRemove = LIZIZ.remove(key);
            String strLIZIZ = null;
            if (c0geoRemove != null) {
                LJFF(key, null);
            }
            if (c0geoRemove != null) {
                strLIZIZ = c0geoRemove.LIZIZ();
            }
            Logger.d("ShowCountRecordManager", O.C("remove: ", strLIZIZ));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.w.rec.sho95", "rem", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LJFF(String str, C0GEO c0geo) {
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new ShowCountRecordManager$saveOnDiskAsync$1(str, c0geo, null), 3, null);
    }

    public static int LIZ(Object obj, String key, String transformType) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(transformType, "transformType");
        if (!LIZJ) {
            return -1;
        }
        C0GEO c0geoLIZJ = LIZJ(obj, key, transformType);
        int i = c0geoLIZJ.LIZIZ;
        if (i < 1000) {
            c0geoLIZJ.LIZIZ = i + 1;
        }
        LIZIZ.put(key, c0geoLIZJ);
        LJFF(key, c0geoLIZJ);
        return c0geoLIZJ.LIZIZ;
    }

    public static C0GEO LIZJ(Object obj, String key, String type) {
        C0GEO c0geo = LIZIZ.get(key);
        if (c0geo == null) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(type, "type");
            c0geo = new C0GEO(0, System.currentTimeMillis(), key, "", type);
            if (obj != null) {
                String strLIZ = C0GER.LIZ(obj, type);
                Intrinsics.checkNotNullParameter(strLIZ, "<set-?>");
                c0geo.LIZLLL = strLIZ;
            }
        }
        return c0geo;
    }
}
