package kotlin.jvm.internal;

import X.C325330CiO;
import android.animation.Animator;
import android.content.Context;
import android.view.View;
import android.view.WindowManager;
import com.bytedance.android.ec.model.event.ICartAnimationListener;
import com.bytedance.android.shopping.anchorv4.bottom.BottomButtonComponent;
import com.bytedance.android.shopping.anchorv4.bottomnav.CartAnimationManager;
import com.bytedance.android.ui.ec.widget.ecdraweeview.ECDraweeView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.window.WindowViewHook;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes53.dex */
public class ALambdaS3S0501000_7 extends Lambda implements Function1 {
    public final int $t;
    public int i5;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS3S0501000_7 aLambdaS3S0501000_7, Object obj) {
        C325330CiO c325330CiO;
        Animator it = (Animator) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        try {
            ((ECDraweeView) aLambdaS3S0501000_7.l1).setVisibility(4);
            WindowManager windowManager = (WindowManager) aLambdaS3S0501000_7.l3;
            if (windowManager != null) {
                ECDraweeView eCDraweeView = (ECDraweeView) aLambdaS3S0501000_7.l1;
                WindowViewHook.onWindowViewRemoved(new Object[]{eCDraweeView});
                windowManager.removeView(eCDraweeView);
            }
            BottomButtonComponent bottomButtonComponent = (BottomButtonComponent) aLambdaS3S0501000_7.l4;
            int i = aLambdaS3S0501000_7.i5;
            Context context = ((View) aLambdaS3S0501000_7.l2).getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            ICartAnimationListener iCartAnimationListener = (ICartAnimationListener) aLambdaS3S0501000_7.l0;
            bottomButtonComponent.getClass();
            if ((iCartAnimationListener == null || !iCartAnimationListener.onAnimationEnd()) && (c325330CiO = bottomButtonComponent.c) != null) {
                c325330CiO.LJ(i, new ALambdaS532S0200000_7(bottomButtonComponent, context, 36));
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.anc1.bot.BottomButtonComponent$doScaleAnimationV1$1$animatorSet$1$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            ((ECDraweeView) aLambdaS3S0501000_7.l1).setVisibility(4);
            ICartAnimationListener iCartAnimationListener2 = (ICartAnimationListener) aLambdaS3S0501000_7.l0;
            if (iCartAnimationListener2 != null) {
                iCartAnimationListener2.onAnimationEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS3S0501000_7 aLambdaS3S0501000_7, Object obj) {
        Animator it = (Animator) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        try {
            ((ECDraweeView) aLambdaS3S0501000_7.l1).setVisibility(4);
            WindowManager windowManager = (WindowManager) aLambdaS3S0501000_7.l3;
            if (windowManager != null) {
                ECDraweeView eCDraweeView = (ECDraweeView) aLambdaS3S0501000_7.l1;
                WindowViewHook.onWindowViewRemoved(new Object[]{eCDraweeView});
                windowManager.removeView(eCDraweeView);
            }
            ICartAnimationListener iCartAnimationListener = (ICartAnimationListener) aLambdaS3S0501000_7.l0;
            if (iCartAnimationListener == null || !iCartAnimationListener.onAnimationEnd()) {
                CartAnimationManager cartAnimationManager = (CartAnimationManager) aLambdaS3S0501000_7.l4;
                int i = aLambdaS3S0501000_7.i5;
                Context context = ((View) aLambdaS3S0501000_7.l2).getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                cartAnimationManager.LIZLLL(i, context);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.anc1.bot28.CartAnimationManager$doAddCartThrowAnimationOld$1$animatorSet$1$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            ((ECDraweeView) aLambdaS3S0501000_7.l1).setVisibility(4);
            ICartAnimationListener iCartAnimationListener2 = (ICartAnimationListener) aLambdaS3S0501000_7.l0;
            if (iCartAnimationListener2 != null) {
                iCartAnimationListener2.onAnimationEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS3S0501000_7(ECDraweeView eCDraweeView, WindowManager windowManager, ICartAnimationListener iCartAnimationListener, CartAnimationManager cartAnimationManager, int i, View view, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = eCDraweeView;
        this.l3 = windowManager;
        this.l0 = iCartAnimationListener;
        this.l4 = cartAnimationManager;
        this.i5 = i;
        this.l2 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS3S0501000_7(ECDraweeView eCDraweeView, WindowManager windowManager, BottomButtonComponent bottomButtonComponent, int i, View view, ICartAnimationListener iCartAnimationListener, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = eCDraweeView;
        this.l3 = windowManager;
        this.l4 = bottomButtonComponent;
        this.i5 = i;
        this.l2 = view;
        this.l0 = iCartAnimationListener;
    }
}
