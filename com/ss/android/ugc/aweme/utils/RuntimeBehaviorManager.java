package com.ss.android.ugc.aweme.utils;

import O.O;
import X.C1257840ijD;
import X.C1G59;
import X.C2325508x8;
import X.C530450KkS;
import X.InterfaceC21449218q7;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.shortvideo.model.BehaviorType;
import com.ss.android.ugc.aweme.shortvideo.model.PublishBehaviorModel;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference0Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes40.dex */
public final class RuntimeBehaviorManager {
    public static final RuntimeBehaviorManager LIZ;
    public static final /* synthetic */ KProperty<Object>[] LIZIZ;
    public static boolean LIZJ;
    public static boolean LIZLLL;
    public static boolean LJ;
    public static final C1257840ijD LJFF;

    @JvmStatic
    public static final void LIZJ(String code) {
        Intrinsics.checkNotNullParameter(code, "code");
        LJ("camera_error", code, null, 12);
    }

    @JvmStatic
    public static final void LIZLLL(String type, String code, String msg) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(code, "code");
        Intrinsics.checkNotNullParameter(msg, "msg");
        LJ(type, code, msg, 8);
    }

    public static final InterfaceC21449218q7 LJIIIZ() {
        return (InterfaceC21449218q7) LJFF.getValue(LIZ, LIZIZ[0]);
    }

    @JvmStatic
    public static final void LIZIZ() {
        RuntimeBehaviorManager runtimeBehaviorManager = LIZ;
        BehaviorType behaviorType = BehaviorType.EVENT;
        runtimeBehaviorManager.getClass();
        LJIIJJI("-2", behaviorType, "CP", "", "");
    }

    static {
        MutablePropertyReference0Impl mutablePropertyReference0Impl = new MutablePropertyReference0Impl(LIZ, RuntimeBehaviorManager.class, "behaviorReporter", "getBehaviorReporter()Lcom/ss/android/ugc/aweme/utils/BehaviorReporter;", 0);
        Reflection.mutableProperty0(mutablePropertyReference0Impl);
        LIZIZ = new KProperty[]{mutablePropertyReference0Impl};
        LIZ = new RuntimeBehaviorManager();
        LIZJ = true;
        LIZLLL = true;
        LJ = true;
        LJFF = new C1257840ijD(AFLambdaS342S0000000_44.get$arr$(920));
    }

    @JvmStatic
    public static final void LJII(String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        LIZ.getClass();
        LJFF(type);
    }

    @JvmStatic
    public static final void LJIIIIZZ(String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        LIZ.getClass();
        LJFF(type);
    }

    @JvmStatic
    public static final void LIZ(String errorCode) {
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
        RuntimeBehaviorManager runtimeBehaviorManager = LIZ;
        BehaviorType behaviorType = BehaviorType.FAILED;
        runtimeBehaviorManager.getClass();
        LJIIJJI(GeckoXAdapter.INVALID_BUCKET_ID, behaviorType, "CK", errorCode, "");
    }

    @JvmStatic
    public static final void LJIIJ(String publishId) {
        Intrinsics.checkNotNullParameter(publishId, "publishId");
        RuntimeBehaviorManager runtimeBehaviorManager = LIZ;
        BehaviorType behaviorType = BehaviorType.EVENT;
        runtimeBehaviorManager.getClass();
        LJIIJJI(publishId, behaviorType, "CP", "", "");
    }

    public static void LJFF(String str) {
        if (LJIIIZ() != null) {
            try {
                InterfaceC21449218q7 interfaceC21449218q7LJIIIZ = LJIIIZ();
                Intrinsics.checkNotNull(interfaceC21449218q7LJIIIZ);
                interfaceC21449218q7LJIIIZ.event(str);
                C1G59.LIZJ(C530450KkS.LIZIZ, "RuntimeBehaviorManager---> EventType : ".concat(str));
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ut.run2", "dis2e", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return;
            }
        }
        throw new RuntimeException("behavior reporter not init");
    }

    @JvmStatic
    public static final void LJIILIIL(int i, String publishId, String str) {
        Intrinsics.checkNotNullParameter(publishId, "publishId");
        RuntimeBehaviorManager runtimeBehaviorManager = LIZ;
        BehaviorType behaviorType = BehaviorType.FAILED;
        String strValueOf = String.valueOf(i);
        if (str == null) {
            str = "";
        }
        runtimeBehaviorManager.getClass();
        LJIIJJI(publishId, behaviorType, "SN", strValueOf, str);
    }

    public static void LJI(String str, String str2, String str3) {
        try {
            InterfaceC21449218q7 interfaceC21449218q7LJIIIZ = LJIIIZ();
            Intrinsics.checkNotNull(interfaceC21449218q7LJIIIZ);
            interfaceC21449218q7LJIIIZ.event(str, str2);
            C1G59.LIZJ(C530450KkS.LIZIZ, O.C("RuntimeBehaviorManager---> EventType : ", str, " , code : ", str2, " , msg : ", str3));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ut.run2", "dis2ewms", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static void LJ(String type, String code, String msg, int i) {
        if ((i & 2) != 0) {
            code = GeckoXAdapter.INVALID_BUCKET_ID;
        }
        String str = "";
        if ((i & 4) != 0) {
            msg = "";
        }
        if ((i & 8) == 0) {
            str = null;
        }
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(code, "code");
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (str != null && str.length() != 0) {
            RuntimeBehaviorManager runtimeBehaviorManager = LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(code);
            sb.append('-');
            sb.append(str);
            String strRelease = StringBuilderCache.release(sb);
            runtimeBehaviorManager.getClass();
            LJI(type, strRelease, msg);
            return;
        }
        LIZ.getClass();
        LJI(type, code, msg);
    }

    public static void LJIIJJI(String str, BehaviorType behaviorType, String str2, String str3, String str4) {
        try {
            InterfaceC21449218q7 interfaceC21449218q7LJIIIZ = LJIIIZ();
            if (interfaceC21449218q7LJIIIZ != null) {
                String strLIZJ = C2325508x8.LIZJ(new PublishBehaviorModel(System.currentTimeMillis(), str, behaviorType, str2, str3, str4));
                Intrinsics.checkNotNullExpressionValue(strLIZJ, "toJson(...)");
                interfaceC21449218q7LJIIIZ.event("publish", strLIZJ);
            }
            C530450KkS c530450KkS = C530450KkS.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("RuntimeBehaviorManager|id:");
            sb.append(str);
            sb.append(" type:");
            sb.append(behaviorType);
            sb.append(" stage:");
            sb.append(str2);
            sb.append(" code:");
            sb.append(str3);
            sb.append(" info:");
            sb.append(str4);
            C1G59.LIZJ(c530450KkS, StringBuilderCache.release(sb));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ut.run2", "recpub", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
