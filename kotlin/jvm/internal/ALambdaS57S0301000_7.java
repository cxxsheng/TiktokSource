package kotlin.jvm.internal;

import X.C325330CiO;
import X.C332180CtR;
import X.C332210CtU;
import X.C334710CxW;
import X.C342200DMx;
import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.Window;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.bytedance.android.ec.core.utils.ECUIExtensionsKt;
import com.bytedance.android.ec.core.utils.UIUtils;
import com.bytedance.android.ec.model.event.ICartAnimationListener;
import com.bytedance.android.shopping.anchorv4.bottom.BottomButtonComponent;
import com.bytedance.android.shopping.anchorv4.bottomnav.CartAnimationManager;
import com.bytedance.android.shopping.inflow.common.params.InFeedParams;
import com.bytedance.android.shopping.inflow.common.viewmodel.InFeedCardViewModel;
import com.bytedance.android.shopping.inflow.product.model.FeedCard;
import com.bytedance.android.shopping.inflow.product.viewmodel.ProductFeedViewModel;
import com.bytedance.android.shopping.inflow.theme.viewmodel.ThemeFeedViewModel;
import java.io.File;
import java.io.FileInputStream;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes53.dex */
public class ALambdaS57S0301000_7 extends Lambda implements Function0 {
    public final int $t;
    public int i3;
    public Object l0;
    public Object l1;
    public Object l2;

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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS57S0301000_7 aLambdaS57S0301000_7) {
        ((C332180CtR) aLambdaS57S0301000_7.l2).LLLLJI(new FileInputStream((File) aLambdaS57S0301000_7.l0), (C332210CtU) aLambdaS57S0301000_7.l1, aLambdaS57S0301000_7.i3);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS57S0301000_7 aLambdaS57S0301000_7) {
        InFeedCardViewModel inFeedCardViewModel = (InFeedCardViewModel) aLambdaS57S0301000_7.l2;
        C342200DMx c342200DMx = inFeedCardViewModel.d;
        if (c342200DMx != null) {
            c342200DMx.LJIJJ((FeedCard) aLambdaS57S0301000_7.l1, inFeedCardViewModel.b, aLambdaS57S0301000_7.i3, (BtmItemBuilder) aLambdaS57S0301000_7.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS57S0301000_7 aLambdaS57S0301000_7) {
        C342200DMx c342200DMx = ((ProductFeedViewModel) aLambdaS57S0301000_7.l2).c;
        if (c342200DMx != null) {
            c342200DMx.LJIJJ((FeedCard) aLambdaS57S0301000_7.l0, (InFeedParams) aLambdaS57S0301000_7.l1, aLambdaS57S0301000_7.i3, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS57S0301000_7 aLambdaS57S0301000_7) {
        C342200DMx c342200DMx = ((ThemeFeedViewModel) aLambdaS57S0301000_7.l2).c;
        if (c342200DMx != null) {
            c342200DMx.LJIJJ((FeedCard) aLambdaS57S0301000_7.l0, (InFeedParams) aLambdaS57S0301000_7.l1, aLambdaS57S0301000_7.i3, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS57S0301000_7 aLambdaS57S0301000_7) throws Resources.NotFoundException {
        C325330CiO c325330CiO;
        BottomButtonComponent bottomButtonComponent = (BottomButtonComponent) aLambdaS57S0301000_7.l2;
        int i = aLambdaS57S0301000_7.i3;
        Context context = (Context) aLambdaS57S0301000_7.l1;
        ICartAnimationListener iCartAnimationListener = (ICartAnimationListener) aLambdaS57S0301000_7.l0;
        bottomButtonComponent.getClass();
        if ((iCartAnimationListener == null || !iCartAnimationListener.onAnimationEnd()) && (c325330CiO = bottomButtonComponent.c) != null) {
            c325330CiO.LJ(i, new ALambdaS532S0200000_7(bottomButtonComponent, context, 36));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS57S0301000_7 aLambdaS57S0301000_7) {
        ICartAnimationListener iCartAnimationListener = (ICartAnimationListener) aLambdaS57S0301000_7.l0;
        if (iCartAnimationListener == null || !iCartAnimationListener.onAnimationEnd()) {
            CartAnimationManager cartAnimationManager = (CartAnimationManager) aLambdaS57S0301000_7.l2;
            int i = aLambdaS57S0301000_7.i3;
            Context context = (Context) aLambdaS57S0301000_7.l1;
            Intrinsics.checkNotNull(context);
            cartAnimationManager.LIZLLL(i, context);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS57S0301000_7 aLambdaS57S0301000_7) {
        Activity activityFindActivity;
        Window window;
        if (((Dialog) aLambdaS57S0301000_7.l0).findViewById(R.id.navigationBarBackground) == null && (activityFindActivity = ECUIExtensionsKt.findActivity(((Dialog) aLambdaS57S0301000_7.l0).getContext())) != null && (window = activityFindActivity.getWindow()) != null) {
            int navigationBarColor = window.getNavigationBarColor();
            Map<String, String> map = C334710CxW.LIZJ;
            int i = aLambdaS57S0301000_7.i3;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setNavigationBarColor(window, i);
            UIUtils.LIZ(window, i);
            ((Function1) aLambdaS57S0301000_7.l1).invoke(new ALambdaS153S0101000_7(window, navigationBarColor, 0));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS57S0301000_7(ThemeFeedViewModel themeFeedViewModel, FeedCard feedCard, InFeedParams inFeedParams, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l2 = themeFeedViewModel;
        this.l0 = feedCard;
        this.l1 = inFeedParams;
        this.i3 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS57S0301000_7(C332180CtR c332180CtR, File file, C332210CtU c332210CtU, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l2 = c332180CtR;
        this.l0 = file;
        this.l1 = c332210CtU;
        this.i3 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS57S0301000_7(InFeedCardViewModel inFeedCardViewModel, FeedCard feedCard, int i, BtmItemBuilder btmItemBuilder, int i2) {
        super(0);
        this.$t = i2;
        this.l2 = inFeedCardViewModel;
        this.l1 = feedCard;
        this.i3 = i;
        this.l0 = btmItemBuilder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS57S0301000_7(BottomButtonComponent bottomButtonComponent, int i, Context context, ICartAnimationListener iCartAnimationListener, int i2) {
        super(0);
        this.$t = i2;
        this.l2 = bottomButtonComponent;
        this.i3 = i;
        this.l1 = context;
        this.l0 = iCartAnimationListener;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS57S0301000_7(View view, Dialog dialog, int i, Function1 function1, int i2) {
        super(0);
        this.$t = i2;
        this.l2 = view;
        this.l0 = dialog;
        this.i3 = i;
        this.l1 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS57S0301000_7(ProductFeedViewModel productFeedViewModel, FeedCard feedCard, InFeedParams inFeedParams, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l2 = productFeedViewModel;
        this.l0 = feedCard;
        this.l1 = inFeedParams;
        this.i3 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS57S0301000_7(ICartAnimationListener iCartAnimationListener, CartAnimationManager cartAnimationManager, int i, Context context, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = iCartAnimationListener;
        this.l2 = cartAnimationManager;
        this.i3 = i;
        this.l1 = context;
    }
}
