package kotlin.jvm.internal;

import X.C1252490iaa;
import X.C1272670j78;
import X.C1273190j7y;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes21.dex */
public class ALambdaS41S0001000_27 extends Lambda implements Function1 {
    public final int $t;
    public int i0;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS41S0001000_27(int i, int i2) {
        super(1);
        this.$t = i2;
        this.i0 = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS41S0001000_27 aLambdaS41S0001000_27, Object obj) {
        boolean z;
        C1252490iaa it = (C1252490iaa) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.LIZ == aLambdaS41S0001000_27.i0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS41S0001000_27 aLambdaS41S0001000_27, Object obj) {
        int i;
        try {
            C1273190j7y c1273190j7y = C1272670j78.LIZ;
            i = aLambdaS41S0001000_27.i0;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sca8.ScalpelVideoFeedbackService$videoFeedbackAction$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
        }
        if (!Intrinsics.areEqual(ThreadMethodProxy.currentThread(), ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()))) {
            if (C1272670j78.LIZJ) {
                C1272670j78.LIZJ(i, CollectionsKt__CollectionsKt.emptyList());
            }
            return Unit.INSTANCE;
        }
        throw new Exception("feedback can't in main thread");
    }
}
