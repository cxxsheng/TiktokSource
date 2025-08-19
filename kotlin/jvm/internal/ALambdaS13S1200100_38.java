package kotlin.jvm.internal;

import O.O;
import X.C19352210gf;
import X.C19381910lS;
import X.C19382010lT;
import X.C19382110lU;
import X.C19382510lY;
import X.C2247401Cr1;
import X.C958780awr;
import X.C959070axK;
import X.C960760b03;
import androidx.core.view.MotionEventCompat;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.common.circle.CircleManager;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.Map;
import kotlin.ExceptionsKt__ExceptionsKt;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;

/* loaded from: classes33.dex */
public class ALambdaS13S1200100_38 extends Lambda implements Function1 {
    public final int $t;
    public long j3;
    public Object l1;
    public Object l2;
    public String s0;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            case 11:
                return invoke$11(this, obj);
            case 12:
                return invoke$12(this, obj);
            case 13:
                return invoke$13(this, obj);
            case 14:
                return invoke$14(this, obj);
            case 15:
                return invoke$15(this, obj);
            case 16:
                return invoke$16(this, obj);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this, obj);
            case 18:
                return invoke$18(this, obj);
            case 19:
                return invoke$19(this, obj);
            case 20:
                return invoke$20(this, obj);
            default:
                return null;
        }
    }

    /* JADX WARN: Type inference failed for: r0v17, types: [T, java.lang.Object] */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS13S1200100_38 aLambdaS13S1200100_38, Object obj) {
        Object objCreateFailure;
        Map it = (Map) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Lazy lazy = CircleManager.LIZ;
        if (!CircleManager.LIZJ(it, (C19382510lY) aLambdaS13S1200100_38.l2) || !it.containsKey("value")) {
            return null;
        }
        String jSONString = "";
        Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS13S1200100_38.l1;
        try {
            jSONString = FormatExtensionKtKt.toJSONString(it.get("value"));
            objectRef.element = GsonUtil.getGson().fromJson(jSONString, Integer.class);
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.big.exp1.BatchOfFeedRecCardInsert$special$$inlined$getExpValue$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        String str = aLambdaS13S1200100_38.s0;
        long j = aLambdaS13S1200100_38.j3;
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            EnsureManager.ensureNotReachHere(thM1869exceptionOrNullimpl);
            Lazy lazy2 = CircleManager.LIZ;
            CircleManager.LIZLLL(0, j, null, str, jSONString, thM1869exceptionOrNullimpl.getMessage(), false);
            ALog.w("CircleManager", O.C("An error occurred in gson parsing. ", ExceptionsKt__ExceptionsKt.stackTraceToString(thM1869exceptionOrNullimpl)));
        }
        T t2 = ((Ref.ObjectRef) aLambdaS13S1200100_38.l1).element;
        if (t2 == 0) {
            return null;
        }
        return new C19382110lU(t2, jSONString);
    }

    /* JADX WARN: Type inference failed for: r0v17, types: [T, java.lang.Object] */
    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS13S1200100_38 aLambdaS13S1200100_38, Object obj) {
        Object objCreateFailure;
        Map it = (Map) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Lazy lazy = CircleManager.LIZ;
        if (!CircleManager.LIZJ(it, (C19382510lY) aLambdaS13S1200100_38.l2) || !it.containsKey("value")) {
            return null;
        }
        String jSONString = "";
        Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS13S1200100_38.l1;
        try {
            jSONString = FormatExtensionKtKt.toJSONString(it.get("value"));
            objectRef.element = GsonUtil.getGson().fromJson(jSONString, Integer.class);
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.big.exp1.IndexOfFeedRecCardInsert$special$$inlined$getExpValue$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        String str = aLambdaS13S1200100_38.s0;
        long j = aLambdaS13S1200100_38.j3;
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            EnsureManager.ensureNotReachHere(thM1869exceptionOrNullimpl);
            Lazy lazy2 = CircleManager.LIZ;
            CircleManager.LIZLLL(0, j, null, str, jSONString, thM1869exceptionOrNullimpl.getMessage(), false);
            ALog.w("CircleManager", O.C("An error occurred in gson parsing. ", ExceptionsKt__ExceptionsKt.stackTraceToString(thM1869exceptionOrNullimpl)));
        }
        T t2 = ((Ref.ObjectRef) aLambdaS13S1200100_38.l1).element;
        if (t2 == 0) {
            return null;
        }
        return new C19382110lU(t2, jSONString);
    }

    /* JADX WARN: Type inference failed for: r0v17, types: [T, java.lang.Object] */
    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS13S1200100_38 aLambdaS13S1200100_38, Object obj) {
        Object objCreateFailure;
        Map it = (Map) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Lazy lazy = CircleManager.LIZ;
        if (!CircleManager.LIZJ(it, (C19382510lY) aLambdaS13S1200100_38.l2) || !it.containsKey("value")) {
            return null;
        }
        String jSONString = "";
        Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS13S1200100_38.l1;
        try {
            jSONString = FormatExtensionKtKt.toJSONString(it.get("value"));
            objectRef.element = GsonUtil.getGson().fromJson(jSONString, C19352210gf.class);
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.con21.ex.FeedContactPermissionCardUIConfigExp$value$2$invoke$$inlined$getExpValue$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        String str = aLambdaS13S1200100_38.s0;
        long j = aLambdaS13S1200100_38.j3;
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            EnsureManager.ensureNotReachHere(thM1869exceptionOrNullimpl);
            Lazy lazy2 = CircleManager.LIZ;
            CircleManager.LIZLLL(0, j, null, str, jSONString, thM1869exceptionOrNullimpl.getMessage(), false);
            ALog.w("CircleManager", O.C("An error occurred in gson parsing. ", ExceptionsKt__ExceptionsKt.stackTraceToString(thM1869exceptionOrNullimpl)));
        }
        T t2 = ((Ref.ObjectRef) aLambdaS13S1200100_38.l1).element;
        if (t2 == 0) {
            return null;
        }
        return new C19382110lU(t2, jSONString);
    }

    /* JADX WARN: Type inference failed for: r0v17, types: [T, java.lang.Object] */
    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS13S1200100_38 aLambdaS13S1200100_38, Object obj) {
        Object objCreateFailure;
        Map it = (Map) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Lazy lazy = CircleManager.LIZ;
        if (!CircleManager.LIZJ(it, (C19382510lY) aLambdaS13S1200100_38.l2) || !it.containsKey("value")) {
            return null;
        }
        String jSONString = "";
        Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS13S1200100_38.l1;
        try {
            jSONString = FormatExtensionKtKt.toJSONString(it.get("value"));
            objectRef.element = GsonUtil.getGson().fromJson(jSONString, Long.class);
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.con21.ex.FeedInsertContactPermissionCardFrequency$value$2$invoke$$inlined$getExpValue$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        String str = aLambdaS13S1200100_38.s0;
        long j = aLambdaS13S1200100_38.j3;
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            EnsureManager.ensureNotReachHere(thM1869exceptionOrNullimpl);
            Lazy lazy2 = CircleManager.LIZ;
            CircleManager.LIZLLL(0, j, null, str, jSONString, thM1869exceptionOrNullimpl.getMessage(), false);
            ALog.w("CircleManager", O.C("An error occurred in gson parsing. ", ExceptionsKt__ExceptionsKt.stackTraceToString(thM1869exceptionOrNullimpl)));
        }
        T t2 = ((Ref.ObjectRef) aLambdaS13S1200100_38.l1).element;
        if (t2 == 0) {
            return null;
        }
        return new C19382110lU(t2, jSONString);
    }

    /* JADX WARN: Type inference failed for: r0v17, types: [T, java.lang.Object] */
    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS13S1200100_38 aLambdaS13S1200100_38, Object obj) {
        Object objCreateFailure;
        Map it = (Map) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Lazy lazy = CircleManager.LIZ;
        if (!CircleManager.LIZJ(it, (C19382510lY) aLambdaS13S1200100_38.l2) || !it.containsKey("value")) {
            return null;
        }
        String jSONString = "";
        Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS13S1200100_38.l1;
        try {
            jSONString = FormatExtensionKtKt.toJSONString(it.get("value"));
            objectRef.element = GsonUtil.getGson().fromJson(jSONString, C959070axK.class);
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.con21.ex.HotFeedContactCardInsertConfigSettings$value$2$invoke$$inlined$getExpValue$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        String str = aLambdaS13S1200100_38.s0;
        long j = aLambdaS13S1200100_38.j3;
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            EnsureManager.ensureNotReachHere(thM1869exceptionOrNullimpl);
            Lazy lazy2 = CircleManager.LIZ;
            CircleManager.LIZLLL(0, j, null, str, jSONString, thM1869exceptionOrNullimpl.getMessage(), false);
            ALog.w("CircleManager", O.C("An error occurred in gson parsing. ", ExceptionsKt__ExceptionsKt.stackTraceToString(thM1869exceptionOrNullimpl)));
        }
        T t2 = ((Ref.ObjectRef) aLambdaS13S1200100_38.l1).element;
        if (t2 == 0) {
            return null;
        }
        return new C19382110lU(t2, jSONString);
    }

    /* JADX WARN: Type inference failed for: r0v17, types: [T, java.lang.Object] */
    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS13S1200100_38 aLambdaS13S1200100_38, Object obj) {
        Object objCreateFailure;
        Map it = (Map) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Lazy lazy = CircleManager.LIZ;
        if (!CircleManager.LIZJ(it, (C19382510lY) aLambdaS13S1200100_38.l2) || !it.containsKey("value")) {
            return null;
        }
        String jSONString = "";
        Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS13S1200100_38.l1;
        try {
            jSONString = FormatExtensionKtKt.toJSONString(it.get("value"));
            objectRef.element = GsonUtil.getGson().fromJson(jSONString, C19381910lS.class);
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.fa.st.car.cre2.CreationFeedCardCommonExperiment$special$$inlined$getExpValue$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        String str = aLambdaS13S1200100_38.s0;
        long j = aLambdaS13S1200100_38.j3;
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            EnsureManager.ensureNotReachHere(thM1869exceptionOrNullimpl);
            Lazy lazy2 = CircleManager.LIZ;
            CircleManager.LIZLLL(0, j, null, str, jSONString, thM1869exceptionOrNullimpl.getMessage(), false);
            ALog.w("CircleManager", O.C("An error occurred in gson parsing. ", ExceptionsKt__ExceptionsKt.stackTraceToString(thM1869exceptionOrNullimpl)));
        }
        T t2 = ((Ref.ObjectRef) aLambdaS13S1200100_38.l1).element;
        if (t2 == 0) {
            return null;
        }
        return new C19382110lU(t2, jSONString);
    }

    /* JADX WARN: Type inference failed for: r0v17, types: [T, java.lang.Object] */
    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS13S1200100_38 aLambdaS13S1200100_38, Object obj) {
        Object objCreateFailure;
        Map it = (Map) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Lazy lazy = CircleManager.LIZ;
        if (!CircleManager.LIZJ(it, (C19382510lY) aLambdaS13S1200100_38.l2) || !it.containsKey("value")) {
            return null;
        }
        String jSONString = "";
        Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS13S1200100_38.l1;
        try {
            jSONString = FormatExtensionKtKt.toJSONString(it.get("value"));
            objectRef.element = GsonUtil.getGson().fromJson(jSONString, C19382010lT.class);
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.fa.st.car.cre2.CreationFriendsFeedCardCommonExperiment$special$$inlined$getExpValue$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        String str = aLambdaS13S1200100_38.s0;
        long j = aLambdaS13S1200100_38.j3;
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            EnsureManager.ensureNotReachHere(thM1869exceptionOrNullimpl);
            Lazy lazy2 = CircleManager.LIZ;
            CircleManager.LIZLLL(0, j, null, str, jSONString, thM1869exceptionOrNullimpl.getMessage(), false);
            ALog.w("CircleManager", O.C("An error occurred in gson parsing. ", ExceptionsKt__ExceptionsKt.stackTraceToString(thM1869exceptionOrNullimpl)));
        }
        T t2 = ((Ref.ObjectRef) aLambdaS13S1200100_38.l1).element;
        if (t2 == 0) {
            return null;
        }
        return new C19382110lU(t2, jSONString);
    }

    /* JADX WARN: Type inference failed for: r0v17, types: [T, java.lang.Object] */
    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS13S1200100_38 aLambdaS13S1200100_38, Object obj) {
        Object objCreateFailure;
        Map it = (Map) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Lazy lazy = CircleManager.LIZ;
        if (!CircleManager.LIZJ(it, (C19382510lY) aLambdaS13S1200100_38.l2) || !it.containsKey("value")) {
            return null;
        }
        String jSONString = "";
        Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS13S1200100_38.l1;
        try {
            jSONString = FormatExtensionKtKt.toJSONString(it.get("value"));
            objectRef.element = GsonUtil.getGson().fromJson(jSONString, Integer.class);
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.ui.com145.ClickFrequencyCount$getValue$$inlined$getExpValue$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        String str = aLambdaS13S1200100_38.s0;
        long j = aLambdaS13S1200100_38.j3;
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            EnsureManager.ensureNotReachHere(thM1869exceptionOrNullimpl);
            Lazy lazy2 = CircleManager.LIZ;
            CircleManager.LIZLLL(0, j, null, str, jSONString, thM1869exceptionOrNullimpl.getMessage(), false);
            ALog.w("CircleManager", O.C("An error occurred in gson parsing. ", ExceptionsKt__ExceptionsKt.stackTraceToString(thM1869exceptionOrNullimpl)));
        }
        T t2 = ((Ref.ObjectRef) aLambdaS13S1200100_38.l1).element;
        if (t2 == 0) {
            return null;
        }
        return new C19382110lU(t2, jSONString);
    }

    /* JADX WARN: Type inference failed for: r0v17, types: [T, java.lang.Object] */
    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS13S1200100_38 aLambdaS13S1200100_38, Object obj) {
        Object objCreateFailure;
        Map it = (Map) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Lazy lazy = CircleManager.LIZ;
        if (!CircleManager.LIZJ(it, (C19382510lY) aLambdaS13S1200100_38.l2) || !it.containsKey("value")) {
            return null;
        }
        String jSONString = "";
        Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS13S1200100_38.l1;
        try {
            jSONString = FormatExtensionKtKt.toJSONString(it.get("value"));
            objectRef.element = GsonUtil.getGson().fromJson(jSONString, Integer.class);
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.ui.com145.ClickFrequencyDays$getValue$$inlined$getExpValue$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        String str = aLambdaS13S1200100_38.s0;
        long j = aLambdaS13S1200100_38.j3;
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            EnsureManager.ensureNotReachHere(thM1869exceptionOrNullimpl);
            Lazy lazy2 = CircleManager.LIZ;
            CircleManager.LIZLLL(0, j, null, str, jSONString, thM1869exceptionOrNullimpl.getMessage(), false);
            ALog.w("CircleManager", O.C("An error occurred in gson parsing. ", ExceptionsKt__ExceptionsKt.stackTraceToString(thM1869exceptionOrNullimpl)));
        }
        T t2 = ((Ref.ObjectRef) aLambdaS13S1200100_38.l1).element;
        if (t2 == 0) {
            return null;
        }
        return new C19382110lU(t2, jSONString);
    }

    /* JADX WARN: Type inference failed for: r0v17, types: [T, java.lang.Object] */
    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS13S1200100_38 aLambdaS13S1200100_38, Object obj) {
        Object objCreateFailure;
        Map it = (Map) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Lazy lazy = CircleManager.LIZ;
        if (!CircleManager.LIZJ(it, (C19382510lY) aLambdaS13S1200100_38.l2) || !it.containsKey("value")) {
            return null;
        }
        String jSONString = "";
        Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS13S1200100_38.l1;
        try {
            jSONString = FormatExtensionKtKt.toJSONString(it.get("value"));
            objectRef.element = GsonUtil.getGson().fromJson(jSONString, C2247401Cr1.class);
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.ab.IMGreetCardInsertExp$getVal$$inlined$getExpValue$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        String str = aLambdaS13S1200100_38.s0;
        long j = aLambdaS13S1200100_38.j3;
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            EnsureManager.ensureNotReachHere(thM1869exceptionOrNullimpl);
            Lazy lazy2 = CircleManager.LIZ;
            CircleManager.LIZLLL(0, j, null, str, jSONString, thM1869exceptionOrNullimpl.getMessage(), false);
            ALog.w("CircleManager", O.C("An error occurred in gson parsing. ", ExceptionsKt__ExceptionsKt.stackTraceToString(thM1869exceptionOrNullimpl)));
        }
        T t2 = ((Ref.ObjectRef) aLambdaS13S1200100_38.l1).element;
        if (t2 == 0) {
            return null;
        }
        return new C19382110lU(t2, jSONString);
    }

    /* JADX WARN: Type inference failed for: r0v17, types: [T, java.lang.Object] */
    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS13S1200100_38 aLambdaS13S1200100_38, Object obj) {
        Object objCreateFailure;
        Map it = (Map) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Lazy lazy = CircleManager.LIZ;
        if (!CircleManager.LIZJ(it, (C19382510lY) aLambdaS13S1200100_38.l2) || !it.containsKey("value")) {
            return null;
        }
        String jSONString = "";
        Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS13S1200100_38.l1;
        try {
            jSONString = FormatExtensionKtKt.toJSONString(it.get("value"));
            objectRef.element = GsonUtil.getGson().fromJson(jSONString, Integer.class);
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pr.ex.AutoShowProfileRecommendCardType$special$$inlined$getExpValue$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        String str = aLambdaS13S1200100_38.s0;
        long j = aLambdaS13S1200100_38.j3;
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            EnsureManager.ensureNotReachHere(thM1869exceptionOrNullimpl);
            Lazy lazy2 = CircleManager.LIZ;
            CircleManager.LIZLLL(0, j, null, str, jSONString, thM1869exceptionOrNullimpl.getMessage(), false);
            ALog.w("CircleManager", O.C("An error occurred in gson parsing. ", ExceptionsKt__ExceptionsKt.stackTraceToString(thM1869exceptionOrNullimpl)));
        }
        T t2 = ((Ref.ObjectRef) aLambdaS13S1200100_38.l1).element;
        if (t2 == 0) {
            return null;
        }
        return new C19382110lU(t2, jSONString);
    }

    /* JADX WARN: Type inference failed for: r0v17, types: [T, java.lang.Object] */
    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS13S1200100_38 aLambdaS13S1200100_38, Object obj) {
        Object objCreateFailure;
        Map it = (Map) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Lazy lazy = CircleManager.LIZ;
        if (!CircleManager.LIZJ(it, (C19382510lY) aLambdaS13S1200100_38.l2) || !it.containsKey("value")) {
            return null;
        }
        String jSONString = "";
        Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS13S1200100_38.l1;
        try {
            jSONString = FormatExtensionKtKt.toJSONString(it.get("value"));
            objectRef.element = GsonUtil.getGson().fromJson(jSONString, Boolean.class);
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ut.RecommendMeToFamiliarPublishExp$getValue$$inlined$getExpValue$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        String str = aLambdaS13S1200100_38.s0;
        long j = aLambdaS13S1200100_38.j3;
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            EnsureManager.ensureNotReachHere(thM1869exceptionOrNullimpl);
            Lazy lazy2 = CircleManager.LIZ;
            CircleManager.LIZLLL(0, j, null, str, jSONString, thM1869exceptionOrNullimpl.getMessage(), false);
            ALog.w("CircleManager", O.C("An error occurred in gson parsing. ", ExceptionsKt__ExceptionsKt.stackTraceToString(thM1869exceptionOrNullimpl)));
        }
        T t2 = ((Ref.ObjectRef) aLambdaS13S1200100_38.l1).element;
        if (t2 == 0) {
            return null;
        }
        return new C19382110lU(t2, jSONString);
    }

    /* JADX WARN: Type inference failed for: r0v17, types: [T, java.lang.Object] */
    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS13S1200100_38 aLambdaS13S1200100_38, Object obj) {
        Object objCreateFailure;
        Map it = (Map) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Lazy lazy = CircleManager.LIZ;
        if (!CircleManager.LIZJ(it, (C19382510lY) aLambdaS13S1200100_38.l2) || !it.containsKey("value")) {
            return null;
        }
        String jSONString = "";
        Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS13S1200100_38.l1;
        try {
            jSONString = FormatExtensionKtKt.toJSONString(it.get("value"));
            objectRef.element = GsonUtil.getGson().fromJson(jSONString, Integer.class);
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.big.ex.MaxTimesClickReduceRecommend$value$$inlined$getExpValue$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        String str = aLambdaS13S1200100_38.s0;
        long j = aLambdaS13S1200100_38.j3;
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            EnsureManager.ensureNotReachHere(thM1869exceptionOrNullimpl);
            Lazy lazy2 = CircleManager.LIZ;
            CircleManager.LIZLLL(0, j, null, str, jSONString, thM1869exceptionOrNullimpl.getMessage(), false);
            ALog.w("CircleManager", O.C("An error occurred in gson parsing. ", ExceptionsKt__ExceptionsKt.stackTraceToString(thM1869exceptionOrNullimpl)));
        }
        T t2 = ((Ref.ObjectRef) aLambdaS13S1200100_38.l1).element;
        if (t2 == 0) {
            return null;
        }
        return new C19382110lU(t2, jSONString);
    }

    /* JADX WARN: Type inference failed for: r0v17, types: [T, java.lang.Object] */
    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS13S1200100_38 aLambdaS13S1200100_38, Object obj) {
        Object objCreateFailure;
        Map it = (Map) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Lazy lazy = CircleManager.LIZ;
        if (!CircleManager.LIZJ(it, (C19382510lY) aLambdaS13S1200100_38.l2) || !it.containsKey("value")) {
            return null;
        }
        String jSONString = "";
        Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS13S1200100_38.l1;
        try {
            jSONString = FormatExtensionKtKt.toJSONString(it.get("value"));
            objectRef.element = GsonUtil.getGson().fromJson(jSONString, Boolean.class);
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ut.RecommendMeToFamiliarSelfDetailExp$getValue$$inlined$getExpValue$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        String str = aLambdaS13S1200100_38.s0;
        long j = aLambdaS13S1200100_38.j3;
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            EnsureManager.ensureNotReachHere(thM1869exceptionOrNullimpl);
            Lazy lazy2 = CircleManager.LIZ;
            CircleManager.LIZLLL(0, j, null, str, jSONString, thM1869exceptionOrNullimpl.getMessage(), false);
            ALog.w("CircleManager", O.C("An error occurred in gson parsing. ", ExceptionsKt__ExceptionsKt.stackTraceToString(thM1869exceptionOrNullimpl)));
        }
        T t2 = ((Ref.ObjectRef) aLambdaS13S1200100_38.l1).element;
        if (t2 == 0) {
            return null;
        }
        return new C19382110lU(t2, jSONString);
    }

    /* JADX WARN: Type inference failed for: r0v17, types: [T, java.lang.Object] */
    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS13S1200100_38 aLambdaS13S1200100_38, Object obj) {
        Object objCreateFailure;
        Map it = (Map) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Lazy lazy = CircleManager.LIZ;
        if (!CircleManager.LIZJ(it, (C19382510lY) aLambdaS13S1200100_38.l2) || !it.containsKey("value")) {
            return null;
        }
        String jSONString = "";
        Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS13S1200100_38.l1;
        try {
            jSONString = FormatExtensionKtKt.toJSONString(it.get("value"));
            objectRef.element = GsonUtil.getGson().fromJson(jSONString, Integer.class);
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.big.man.FeedRecCardImpressionDayInterval$special$$inlined$getExpValue$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        String str = aLambdaS13S1200100_38.s0;
        long j = aLambdaS13S1200100_38.j3;
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            EnsureManager.ensureNotReachHere(thM1869exceptionOrNullimpl);
            Lazy lazy2 = CircleManager.LIZ;
            CircleManager.LIZLLL(0, j, null, str, jSONString, thM1869exceptionOrNullimpl.getMessage(), false);
            ALog.w("CircleManager", O.C("An error occurred in gson parsing. ", ExceptionsKt__ExceptionsKt.stackTraceToString(thM1869exceptionOrNullimpl)));
        }
        T t2 = ((Ref.ObjectRef) aLambdaS13S1200100_38.l1).element;
        if (t2 == 0) {
            return null;
        }
        return new C19382110lU(t2, jSONString);
    }

    /* JADX WARN: Type inference failed for: r0v17, types: [T, java.lang.Object] */
    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS13S1200100_38 aLambdaS13S1200100_38, Object obj) {
        Object objCreateFailure;
        Map it = (Map) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Lazy lazy = CircleManager.LIZ;
        if (!CircleManager.LIZJ(it, (C19382510lY) aLambdaS13S1200100_38.l2) || !it.containsKey("value")) {
            return null;
        }
        String jSONString = "";
        Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS13S1200100_38.l1;
        try {
            jSONString = FormatExtensionKtKt.toJSONString(it.get("value"));
            objectRef.element = GsonUtil.getGson().fromJson(jSONString, Integer.class);
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.big.man.FeedUserRecommendCardStyle$special$$inlined$getExpValue$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        String str = aLambdaS13S1200100_38.s0;
        long j = aLambdaS13S1200100_38.j3;
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            EnsureManager.ensureNotReachHere(thM1869exceptionOrNullimpl);
            Lazy lazy2 = CircleManager.LIZ;
            CircleManager.LIZLLL(0, j, null, str, jSONString, thM1869exceptionOrNullimpl.getMessage(), false);
            ALog.w("CircleManager", O.C("An error occurred in gson parsing. ", ExceptionsKt__ExceptionsKt.stackTraceToString(thM1869exceptionOrNullimpl)));
        }
        T t2 = ((Ref.ObjectRef) aLambdaS13S1200100_38.l1).element;
        if (t2 == 0) {
            return null;
        }
        return new C19382110lU(t2, jSONString);
    }

    /* JADX WARN: Type inference failed for: r0v17, types: [T, java.lang.Object] */
    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS13S1200100_38 aLambdaS13S1200100_38, Object obj) {
        Object objCreateFailure;
        Map it = (Map) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Lazy lazy = CircleManager.LIZ;
        if (!CircleManager.LIZJ(it, (C19382510lY) aLambdaS13S1200100_38.l2) || !it.containsKey("value")) {
            return null;
        }
        String jSONString = "";
        Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS13S1200100_38.l1;
        try {
            jSONString = FormatExtensionKtKt.toJSONString(it.get("value"));
            objectRef.element = GsonUtil.getGson().fromJson(jSONString, int[].class);
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.biz1.dif.sha3.SharePanelAddContactExperiment$special$$inlined$getExpValue$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        String str = aLambdaS13S1200100_38.s0;
        long j = aLambdaS13S1200100_38.j3;
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            EnsureManager.ensureNotReachHere(thM1869exceptionOrNullimpl);
            Lazy lazy2 = CircleManager.LIZ;
            CircleManager.LIZLLL(0, j, null, str, jSONString, thM1869exceptionOrNullimpl.getMessage(), false);
            ALog.w("CircleManager", O.C("An error occurred in gson parsing. ", ExceptionsKt__ExceptionsKt.stackTraceToString(thM1869exceptionOrNullimpl)));
        }
        T t2 = ((Ref.ObjectRef) aLambdaS13S1200100_38.l1).element;
        if (t2 == 0) {
            return null;
        }
        return new C19382110lU(t2, jSONString);
    }

    /* JADX WARN: Type inference failed for: r0v17, types: [T, java.lang.Object] */
    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS13S1200100_38 aLambdaS13S1200100_38, Object obj) {
        Object objCreateFailure;
        Map it = (Map) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Lazy lazy = CircleManager.LIZ;
        if (!CircleManager.LIZJ(it, (C19382510lY) aLambdaS13S1200100_38.l2) || !it.containsKey("value")) {
            return null;
        }
        String jSONString = "";
        Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS13S1200100_38.l1;
        try {
            jSONString = FormatExtensionKtKt.toJSONString(it.get("value"));
            objectRef.element = GsonUtil.getGson().fromJson(jSONString, int[].class);
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.biz1.dif.sha3.SharePanelAddWeChatFriendExperiment$value$2$invoke$$inlined$getExpValue$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        String str = aLambdaS13S1200100_38.s0;
        long j = aLambdaS13S1200100_38.j3;
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            EnsureManager.ensureNotReachHere(thM1869exceptionOrNullimpl);
            Lazy lazy2 = CircleManager.LIZ;
            CircleManager.LIZLLL(0, j, null, str, jSONString, thM1869exceptionOrNullimpl.getMessage(), false);
            ALog.w("CircleManager", O.C("An error occurred in gson parsing. ", ExceptionsKt__ExceptionsKt.stackTraceToString(thM1869exceptionOrNullimpl)));
        }
        T t2 = ((Ref.ObjectRef) aLambdaS13S1200100_38.l1).element;
        if (t2 == 0) {
            return null;
        }
        return new C19382110lU(t2, jSONString);
    }

    /* JADX WARN: Type inference failed for: r0v17, types: [T, java.lang.Object] */
    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS13S1200100_38 aLambdaS13S1200100_38, Object obj) {
        Object objCreateFailure;
        Map it = (Map) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Lazy lazy = CircleManager.LIZ;
        if (!CircleManager.LIZJ(it, (C19382510lY) aLambdaS13S1200100_38.l2) || !it.containsKey("value")) {
            return null;
        }
        String jSONString = "";
        Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS13S1200100_38.l1;
        try {
            jSONString = FormatExtensionKtKt.toJSONString(it.get("value"));
            objectRef.element = GsonUtil.getGson().fromJson(jSONString, Integer.class);
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.biz1.dif.sha3.SharePanelMaxRefuseContactTimeSetting$special$$inlined$getExpValue$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        String str = aLambdaS13S1200100_38.s0;
        long j = aLambdaS13S1200100_38.j3;
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            EnsureManager.ensureNotReachHere(thM1869exceptionOrNullimpl);
            Lazy lazy2 = CircleManager.LIZ;
            CircleManager.LIZLLL(0, j, null, str, jSONString, thM1869exceptionOrNullimpl.getMessage(), false);
            ALog.w("CircleManager", O.C("An error occurred in gson parsing. ", ExceptionsKt__ExceptionsKt.stackTraceToString(thM1869exceptionOrNullimpl)));
        }
        T t2 = ((Ref.ObjectRef) aLambdaS13S1200100_38.l1).element;
        if (t2 == 0) {
            return null;
        }
        return new C19382110lU(t2, jSONString);
    }

    /* JADX WARN: Type inference failed for: r0v17, types: [T, java.lang.Object] */
    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS13S1200100_38 aLambdaS13S1200100_38, Object obj) {
        Object objCreateFailure;
        Map it = (Map) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Lazy lazy = CircleManager.LIZ;
        if (!CircleManager.LIZJ(it, (C19382510lY) aLambdaS13S1200100_38.l2) || !it.containsKey("value")) {
            return null;
        }
        String jSONString = "";
        Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS13S1200100_38.l1;
        try {
            jSONString = FormatExtensionKtKt.toJSONString(it.get("value"));
            objectRef.element = GsonUtil.getGson().fromJson(jSONString, C958780awr.class);
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.biz1.d.new38.ProfileAddFriendsDotConfigSettings$special$$inlined$getExpValue$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        String str = aLambdaS13S1200100_38.s0;
        long j = aLambdaS13S1200100_38.j3;
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            EnsureManager.ensureNotReachHere(thM1869exceptionOrNullimpl);
            Lazy lazy2 = CircleManager.LIZ;
            CircleManager.LIZLLL(0, j, null, str, jSONString, thM1869exceptionOrNullimpl.getMessage(), false);
            ALog.w("CircleManager", O.C("An error occurred in gson parsing. ", ExceptionsKt__ExceptionsKt.stackTraceToString(thM1869exceptionOrNullimpl)));
        }
        T t2 = ((Ref.ObjectRef) aLambdaS13S1200100_38.l1).element;
        if (t2 == 0) {
            return null;
        }
        return new C19382110lU(t2, jSONString);
    }

    /* JADX WARN: Type inference failed for: r0v17, types: [T, java.lang.Object] */
    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS13S1200100_38 aLambdaS13S1200100_38, Object obj) {
        Object objCreateFailure;
        Map it = (Map) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Lazy lazy = CircleManager.LIZ;
        if (!CircleManager.LIZJ(it, (C19382510lY) aLambdaS13S1200100_38.l2) || !it.containsKey("value")) {
            return null;
        }
        String jSONString = "";
        Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS13S1200100_38.l1;
        try {
            jSONString = FormatExtensionKtKt.toJSONString(it.get("value"));
            objectRef.element = GsonUtil.getGson().fromJson(jSONString, C960760b03.class);
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.con21.ex.FeedContactPermissionCardExitFrequencyConfigSettings$value$2$invoke$$inlined$getExpValue$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        String str = aLambdaS13S1200100_38.s0;
        long j = aLambdaS13S1200100_38.j3;
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            EnsureManager.ensureNotReachHere(thM1869exceptionOrNullimpl);
            Lazy lazy2 = CircleManager.LIZ;
            CircleManager.LIZLLL(0, j, null, str, jSONString, thM1869exceptionOrNullimpl.getMessage(), false);
            ALog.w("CircleManager", O.C("An error occurred in gson parsing. ", ExceptionsKt__ExceptionsKt.stackTraceToString(thM1869exceptionOrNullimpl)));
        }
        T t2 = ((Ref.ObjectRef) aLambdaS13S1200100_38.l1).element;
        if (t2 == 0) {
            return null;
        }
        return new C19382110lU(t2, jSONString);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS13S1200100_38(C19382510lY c19382510lY, Ref.ObjectRef objectRef, String str, long j, int i) {
        super(1);
        this.$t = i;
        this.l2 = c19382510lY;
        this.l1 = objectRef;
        this.s0 = str;
        this.j3 = j;
    }
}
