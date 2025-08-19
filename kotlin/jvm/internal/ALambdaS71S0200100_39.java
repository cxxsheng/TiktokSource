package kotlin.jvm.internal;

import X.C19630611kT;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.widget.TextView;
import com.bytedance.android.gamecp.business.gamedetail.component.downloadbutton.DownloadButtonAnimation;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref;

/* loaded from: classes35.dex */
public class ALambdaS71S0200100_39 extends Lambda implements Function0 {
    public final int $t;
    public long j2;
    public Object l0;
    public Object l1;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS71S0200100_39 aLambdaS71S0200100_39) {
        DownloadButtonAnimation downloadButtonAnimation = (DownloadButtonAnimation) aLambdaS71S0200100_39.l1;
        if (downloadButtonAnimation.LJII != null && downloadButtonAnimation.LJIIIIZZ != null) {
            TransmitHandler transmitHandler = downloadButtonAnimation.LJIILIIL;
            final AnimatorSet animatorSet = (AnimatorSet) aLambdaS71S0200100_39.l0;
            transmitHandler.postDelayed(new Runnable() { // from class: X.0lAv
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    animatorSet.start();
                }
            }, aLambdaS71S0200100_39.j2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS71S0200100_39 aLambdaS71S0200100_39) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        Ref.LongRef longRef = (Ref.LongRef) aLambdaS71S0200100_39.l1;
        if (jCurrentTimeMillis - longRef.element >= aLambdaS71S0200100_39.j2) {
            longRef.element = jCurrentTimeMillis;
            ((Function0) aLambdaS71S0200100_39.l0).invoke();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS71S0200100_39 aLambdaS71S0200100_39) {
        String strLIZLLL;
        DownloadButtonAnimation downloadButtonAnimation = (DownloadButtonAnimation) aLambdaS71S0200100_39.l1;
        if (downloadButtonAnimation.LIZJ != null && downloadButtonAnimation.LIZLLL != null && downloadButtonAnimation.LJ != null && downloadButtonAnimation.LJFF != null) {
            TextView textView = downloadButtonAnimation.LJIIIZ;
            if (textView != null) {
                C19630611kT c19630611kT = downloadButtonAnimation.LJIIJJI;
                if (c19630611kT != null) {
                    strLIZLLL = c19630611kT.LIZLLL();
                } else {
                    strLIZLLL = null;
                }
                textView.setText(strLIZLLL);
            }
            TransmitHandler transmitHandler = ((DownloadButtonAnimation) aLambdaS71S0200100_39.l1).LJIILIIL;
            final ValueAnimator valueAnimator = (ValueAnimator) aLambdaS71S0200100_39.l0;
            transmitHandler.postDelayed(new Runnable() { // from class: X.0lJF
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    valueAnimator.start();
                }
            }, aLambdaS71S0200100_39.j2);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS71S0200100_39(DownloadButtonAnimation downloadButtonAnimation, long j, ValueAnimator valueAnimator, int i) {
        super(0);
        this.$t = i;
        this.l1 = downloadButtonAnimation;
        this.j2 = j;
        this.l0 = valueAnimator;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 6, insn: 0x0007: IPUT (r6 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS71S0200100_39) (LINE:67305479) kotlin.jvm.internal.ALambdaS71S0200100_39.l0 java.lang.Object, block:B:2:0x0000 */
    public ALambdaS71S0200100_39(Ref.LongRef longRef, Ref.LongRef longRef2, long j, Function0<Unit> function0) {
        Object obj;
        super(0);
        this.$t = function0;
        this.l1 = longRef;
        this.j2 = longRef2;
        this.l0 = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS71S0200100_39(DownloadButtonAnimation downloadButtonAnimation, long j, AnimatorSet animatorSet, int i) {
        super(0);
        this.$t = i;
        this.l1 = downloadButtonAnimation;
        this.j2 = j;
        this.l0 = animatorSet;
    }
}
