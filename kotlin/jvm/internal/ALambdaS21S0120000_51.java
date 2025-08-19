package kotlin.jvm.internal;

import android.view.View;
import android.widget.ImageView;
import com.bytedance.android.livesdk.livecommerce.room.widgets.anim.CartCardLinkedAnimController;
import com.bytedance.android.livesdk.livecommerce.room.widgets.shoppingcart.webp.WebpAnimatedWidget;
import com.bytedance.android.livesdk.livecommerce.utils.UtilityKotlinExtentionsKt;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.facebook.drawee.view.DraweeView;
import com.ss.android.ugc.aweme.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes48.dex */
public class ALambdaS21S0120000_51 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public boolean z1;
    public boolean z2;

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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS21S0120000_51 aLambdaS21S0120000_51) {
        ((ImageView) ((WebpAnimatedWidget) aLambdaS21S0120000_51.l0).LJ(R.id.kd5)).setVisibility(4);
        ((WebpAnimatedWidget) aLambdaS21S0120000_51.l0).LJ(R.id._2_y_res_0x7f0abe06).setVisibility(8);
        CartCardLinkedAnimController cartCardLinkedAnimController = ((WebpAnimatedWidget) aLambdaS21S0120000_51.l0).f;
        if (cartCardLinkedAnimController != null) {
            boolean z = aLambdaS21S0120000_51.z1;
            cartCardLinkedAnimController.LIZJ = true;
            cartCardLinkedAnimController.LIZLLL = z;
            if (z) {
                QmiHandler.removeCallbacks2(UtilityKotlinExtentionsKt.LIZIZ, cartCardLinkedAnimController.LJII);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS21S0120000_51 aLambdaS21S0120000_51) {
        ((ImageView) ((WebpAnimatedWidget) aLambdaS21S0120000_51.l0).LJ(R.id.kd5)).setVisibility(4);
        ((WebpAnimatedWidget) aLambdaS21S0120000_51.l0).LJ(R.id._2_y_res_0x7f0abe06).setVisibility(8);
        CartCardLinkedAnimController cartCardLinkedAnimController = ((WebpAnimatedWidget) aLambdaS21S0120000_51.l0).f;
        if (cartCardLinkedAnimController != null) {
            boolean z = aLambdaS21S0120000_51.z1;
            cartCardLinkedAnimController.LIZJ = true;
            cartCardLinkedAnimController.LIZLLL = z;
            if (z) {
                QmiHandler.removeCallbacks2(UtilityKotlinExtentionsKt.LIZIZ, cartCardLinkedAnimController.LJII);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS21S0120000_51 aLambdaS21S0120000_51) {
        int i = 0;
        ((ImageView) ((WebpAnimatedWidget) aLambdaS21S0120000_51.l0).LJ(R.id.kd5)).setVisibility(0);
        View viewLJ = ((WebpAnimatedWidget) aLambdaS21S0120000_51.l0).LJ(R.id._2_y_res_0x7f0abe06);
        if (!((WebpAnimatedWidget) aLambdaS21S0120000_51.l0).j) {
            i = 8;
        }
        viewLJ.setVisibility(i);
        ((DraweeView) ((WebpAnimatedWidget) aLambdaS21S0120000_51.l0).LJ(R.id.e09)).setController(null);
        CartCardLinkedAnimController cartCardLinkedAnimController = ((WebpAnimatedWidget) aLambdaS21S0120000_51.l0).f;
        if (cartCardLinkedAnimController != null) {
            cartCardLinkedAnimController.LJIIIZ(aLambdaS21S0120000_51.z1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS21S0120000_51 aLambdaS21S0120000_51) {
        int i = 0;
        ((ImageView) ((WebpAnimatedWidget) aLambdaS21S0120000_51.l0).LJ(R.id.kd5)).setVisibility(0);
        View viewLJ = ((WebpAnimatedWidget) aLambdaS21S0120000_51.l0).LJ(R.id._2_y_res_0x7f0abe06);
        if (!((WebpAnimatedWidget) aLambdaS21S0120000_51.l0).j) {
            i = 8;
        }
        viewLJ.setVisibility(i);
        ((DraweeView) ((WebpAnimatedWidget) aLambdaS21S0120000_51.l0).LJ(R.id.e09)).setController(null);
        CartCardLinkedAnimController cartCardLinkedAnimController = ((WebpAnimatedWidget) aLambdaS21S0120000_51.l0).f;
        if (cartCardLinkedAnimController != null) {
            cartCardLinkedAnimController.LJIIIZ(aLambdaS21S0120000_51.z1);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS21S0120000_51(WebpAnimatedWidget webpAnimatedWidget, boolean z, boolean z2, int i) {
        super(0);
        this.$t = i;
        this.l0 = webpAnimatedWidget;
        this.z1 = z;
        this.z2 = z2;
    }
}
