package kotlin.jvm.internal;

import X.C1142260fin;
import X.C1156800g6F;
import X.TextureViewSurfaceTextureListenerC2349141Gqj;
import android.view.View;
import android.view.ViewGroup;
import cn.everphohto.template_base.widget.DmtCancelableProgressDialog;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ug.sdk.luckycat.impl.lynx.LuckyCatLynxFragment;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.lottie.AnimationDelegate;
import com.ss.android.ugc.aweme.lottie.NewAnimationDelegate;
import com.ss.android.ugc.aweme.property.CusameLoopFillingSlotTemplate;
import com.ss.android.ugc.aweme.tools.mvtemplate.cutsame.CutSameController;
import com.ss.android.ugc.pendant_base.upload_stroke.UploadStrokeTaskComponent;
import com.ss.android.ugc.pendant_base.view.gift.ShoppingCoinCenterBlock;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import t.TimonTransmit;

/* loaded from: classes19.dex */
public class ALambdaS169S0101000_25 extends Lambda implements Function0 {
    public final int $t;
    public int i1;
    public Object l0;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            case 8:
                return invoke$8(this);
            case 9:
                return invoke$9(this);
            case 10:
                return invoke$10(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS169S0101000_25 aLambdaS169S0101000_25) {
        UIUtils.setViewVisibility(((AnimationDelegate) aLambdaS169S0101000_25.l0).LIZIZ, aLambdaS169S0101000_25.i1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS169S0101000_25 aLambdaS169S0101000_25) {
        UIUtils.setViewVisibility(((AnimationDelegate) aLambdaS169S0101000_25.l0).LIZJ, aLambdaS169S0101000_25.i1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS169S0101000_25 aLambdaS169S0101000_25) {
        UIUtils.setViewVisibility(((NewAnimationDelegate) aLambdaS169S0101000_25.l0).LIZJ, aLambdaS169S0101000_25.i1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS169S0101000_25 aLambdaS169S0101000_25) {
        UIUtils.setViewVisibility(((NewAnimationDelegate) aLambdaS169S0101000_25.l0).LIZLLL, aLambdaS169S0101000_25.i1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS169S0101000_25 aLambdaS169S0101000_25) {
        C1156800g6F c1156800g6F = ((LuckyCatLynxFragment) ((ALambdaS909S0100000_25) aLambdaS169S0101000_25.l0).l0).f;
        if (c1156800g6F != null) {
            c1156800g6F.T1(aLambdaS169S0101000_25.i1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS169S0101000_25 aLambdaS169S0101000_25) {
        ShoppingCoinCenterBlock shoppingCoinCenterBlock = (ShoppingCoinCenterBlock) aLambdaS169S0101000_25.l0;
        TimonTransmit.android_view_View_postDelayed(shoppingCoinCenterBlock.b, shoppingCoinCenterBlock.p, aLambdaS169S0101000_25.i1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS169S0101000_25 aLambdaS169S0101000_25) {
        LottieAnimationView lottieAnimationView = ((NewAnimationDelegate) aLambdaS169S0101000_25.l0).LIZJ;
        Intrinsics.checkNotNull(lottieAnimationView);
        lottieAnimationView.setFrame(aLambdaS169S0101000_25.i1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS169S0101000_25 aLambdaS169S0101000_25) {
        TextureViewSurfaceTextureListenerC2349141Gqj textureViewSurfaceTextureListenerC2349141Gqj = ((NewAnimationDelegate) aLambdaS169S0101000_25.l0).LIZLLL;
        Intrinsics.checkNotNull(textureViewSurfaceTextureListenerC2349141Gqj);
        textureViewSurfaceTextureListenerC2349141Gqj.f4926m.LJIIZILJ(aLambdaS169S0101000_25.i1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS169S0101000_25 aLambdaS169S0101000_25) {
        ViewGroup.LayoutParams layoutParams;
        UIUtils.setViewVisibility(((C1142260fin) aLambdaS169S0101000_25.l0).LJII, 0);
        View view = ((C1142260fin) aLambdaS169S0101000_25.l0).LJII;
        if (view != null && (layoutParams = view.getLayoutParams()) != null) {
            layoutParams.height = aLambdaS169S0101000_25.i1;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS169S0101000_25 aLambdaS169S0101000_25) {
        DmtCancelableProgressDialog dmtCancelableProgressDialog;
        DmtCancelableProgressDialog dmtCancelableProgressDialog2;
        if (!CusameLoopFillingSlotTemplate.LIZ(((CutSameController) aLambdaS169S0101000_25.l0).LJ) && (dmtCancelableProgressDialog = ((CutSameController) aLambdaS169S0101000_25.l0).LJIIIIZZ) != null && dmtCancelableProgressDialog.isShowing() && (dmtCancelableProgressDialog2 = ((CutSameController) aLambdaS169S0101000_25.l0).LJIIIIZZ) != null) {
            dmtCancelableProgressDialog2.setProgress(aLambdaS169S0101000_25.i1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS169S0101000_25 aLambdaS169S0101000_25) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onScrollStateChanged, newScrollState:");
        sb.append(aLambdaS169S0101000_25.i1);
        ALog.i("UploadStrokeTask", StringBuilderCache.release(sb));
        int i = aLambdaS169S0101000_25.i1;
        if (((UploadStrokeTaskComponent) aLambdaS169S0101000_25.l0).g != i) {
            ((UploadStrokeTaskComponent) aLambdaS169S0101000_25.l0).g = i;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onScrollStateChanged, curScrollState:");
            sb2.append(((UploadStrokeTaskComponent) aLambdaS169S0101000_25.l0).g);
            ALog.i("UploadStrokeTask", StringBuilderCache.release(sb2));
            if (((UploadStrokeTaskComponent) aLambdaS169S0101000_25.l0).g == 1) {
                ((UploadStrokeTaskComponent) aLambdaS169S0101000_25.l0).LLLILZJ("multi_column");
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS169S0101000_25(int i, UploadStrokeTaskComponent uploadStrokeTaskComponent, int i2) {
        super(0);
        this.$t = i2;
        this.i1 = i;
        this.l0 = uploadStrokeTaskComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS169S0101000_25(C1142260fin c1142260fin, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = c1142260fin;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS169S0101000_25(AnimationDelegate animationDelegate, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = animationDelegate;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS169S0101000_25(ShoppingCoinCenterBlock shoppingCoinCenterBlock, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = shoppingCoinCenterBlock;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS169S0101000_25(ALambdaS909S0100000_25 aLambdaS909S0100000_25, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = aLambdaS909S0100000_25;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS169S0101000_25(CutSameController cutSameController, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = cutSameController;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS169S0101000_25(NewAnimationDelegate newAnimationDelegate, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = newAnimationDelegate;
        this.i1 = i;
    }
}
