package kotlin.jvm.internal;

import X.C1007370cDE;
import X.C976470bPO;
import X.C977450bQy;
import com.bytedance.locallife.aweme.groupon.guesslike.contain.GuessLikeContainer;
import com.bytedance.locallife.aweme.groupon.guesslike.perf.render_priority.Scene;
import com.bytedance.locallife.aweme.groupon.guesslike.view.viewmodel.GuessLikePageViewModel;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.disposables.Disposable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import t.TimonTransmit;

/* loaded from: classes17.dex */
public class ALambdaS16S0410000_23 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public boolean z4;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS16S0410000_23 aLambdaS16S0410000_23, Object obj) {
        C977450bQy c977450bQy;
        final GuessLikePageViewModel guessLikePageViewModel = (GuessLikePageViewModel) obj;
        if (aLambdaS16S0410000_23.z4 && (c977450bQy = (C977450bQy) aLambdaS16S0410000_23.l1) != null) {
            c977450bQy.LJFF((Scene) aLambdaS16S0410000_23.l0, new ALambdaS297S0300000_23((GuessLikeContainer) aLambdaS16S0410000_23.l3, guessLikePageViewModel, (C976470bPO) aLambdaS16S0410000_23.l2, 9));
        } else if (C1007370cDE.LIZIZ()) {
            ((GuessLikeContainer) aLambdaS16S0410000_23.l3).LJIIZILJ(guessLikePageViewModel, (C976470bPO) aLambdaS16S0410000_23.l2);
        } else {
            final GuessLikeContainer guessLikeContainer = (GuessLikeContainer) aLambdaS16S0410000_23.l3;
            final C976470bPO c976470bPO = (C976470bPO) aLambdaS16S0410000_23.l2;
            TimonTransmit.android_view_View_post(guessLikeContainer, new Runnable() { // from class: X.0bnF
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    guessLikeContainer.LJIIZILJ(guessLikePageViewModel, c976470bPO);
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS16S0410000_23 aLambdaS16S0410000_23, Object obj) {
        C977450bQy c977450bQy;
        final GuessLikePageViewModel guessLikePageViewModel = (GuessLikePageViewModel) obj;
        Disposable disposable = ((GuessLikeContainer) aLambdaS16S0410000_23.l3).o;
        if (disposable != null) {
            disposable.dispose();
        }
        if (aLambdaS16S0410000_23.z4 && (c977450bQy = (C977450bQy) aLambdaS16S0410000_23.l1) != null) {
            c977450bQy.LJFF((Scene) aLambdaS16S0410000_23.l0, new ALambdaS297S0300000_23((GuessLikeContainer) aLambdaS16S0410000_23.l3, guessLikePageViewModel, (C976470bPO) aLambdaS16S0410000_23.l2, 10));
        } else if (C1007370cDE.LIZIZ()) {
            ((GuessLikeContainer) aLambdaS16S0410000_23.l3).LJIJ(guessLikePageViewModel, (C976470bPO) aLambdaS16S0410000_23.l2, false);
        } else {
            final GuessLikeContainer guessLikeContainer = (GuessLikeContainer) aLambdaS16S0410000_23.l3;
            final C976470bPO c976470bPO = (C976470bPO) aLambdaS16S0410000_23.l2;
            TimonTransmit.android_view_View_post(guessLikeContainer, new Runnable() { // from class: X.0bnG
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    guessLikeContainer.LJIJ(guessLikePageViewModel, c976470bPO, false);
                }
            });
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS16S0410000_23(GuessLikeContainer guessLikeContainer, boolean z, C977450bQy c977450bQy, Scene scene, C976470bPO c976470bPO, int i) {
        super(1);
        this.$t = i;
        this.l3 = guessLikeContainer;
        this.z4 = z;
        this.l1 = c977450bQy;
        this.l0 = scene;
        this.l2 = c976470bPO;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS16S0410000_23(boolean z, C977450bQy c977450bQy, Scene scene, GuessLikeContainer guessLikeContainer, C976470bPO c976470bPO, int i) {
        super(1);
        this.$t = i;
        this.z4 = z;
        this.l1 = c977450bQy;
        this.l0 = scene;
        this.l3 = guessLikeContainer;
        this.l2 = c976470bPO;
    }
}
