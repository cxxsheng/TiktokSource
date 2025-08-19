package kotlin.jvm.internal;

import android.content.Context;
import android.view.View;
import androidx.constraintlayout.widget.Guideline;
import com.GlobalProxyLancet;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.ss.android.ugc.aweme.utils.FamiliarFeedCommonExtensionsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes45.dex */
public class ALambdaS21S0001000_4 extends Lambda implements Function1 {
    public final int $t;
    public int i0;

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
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS21S0001000_4(int i, int i2) {
        super(1);
        this.$t = i2;
        this.i0 = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS21S0001000_4 aLambdaS21S0001000_4, Object obj) {
        boolean z;
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.getId() == aLambdaS21S0001000_4.i0 && (it instanceof Guideline)) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS21S0001000_4 aLambdaS21S0001000_4, Object obj) {
        boolean z;
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.getId() == aLambdaS21S0001000_4.i0 && (it instanceof Guideline)) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS21S0001000_4 aLambdaS21S0001000_4, Object obj) {
        boolean z;
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.getId() == aLambdaS21S0001000_4.i0 && (it instanceof Guideline)) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS21S0001000_4 aLambdaS21S0001000_4, Object obj) {
        boolean z;
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.getId() == aLambdaS21S0001000_4.i0 && (it instanceof Guideline)) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS21S0001000_4 aLambdaS21S0001000_4, Object obj) {
        Long v = (Long) obj;
        Intrinsics.checkNotNullParameter(v, "v");
        return Long.valueOf(aLambdaS21S0001000_4.i0 - v.longValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS21S0001000_4 aLambdaS21S0001000_4, Object obj) {
        Long v = (Long) obj;
        Intrinsics.checkNotNullParameter(v, "v");
        return Long.valueOf(aLambdaS21S0001000_4.i0 - v.longValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS21S0001000_4 aLambdaS21S0001000_4, Object obj) {
        Context it = (Context) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        DmtToast.makeNeutralToast(it, aLambdaS21S0001000_4.i0).show();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS21S0001000_4 aLambdaS21S0001000_4, Object obj) {
        final Context it = (Context) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (ThreadMethodProxy.currentThread() == ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            DuxToast.showText(it, aLambdaS21S0001000_4.i0);
        } else {
            final int i = aLambdaS21S0001000_4.i0;
            FamiliarFeedCommonExtensionsKt.LIZIZ(new Runnable() { // from class: X.08EQ
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    DuxToast.showText(it, i);
                }
            });
        }
        return Unit.INSTANCE;
    }
}
