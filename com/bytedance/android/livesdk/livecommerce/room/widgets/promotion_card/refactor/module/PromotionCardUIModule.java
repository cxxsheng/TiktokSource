package com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.refactor.module;

import X.AbstractC623640ORj;
import Y.AObjectS152S0100000_14;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.model.promotion.ECUIPromotion;
import com.bytedance.android.ec.opt.asyncInflate.IAsyncInflater;
import com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.refactor.ExplainCardViewModel;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIAction;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class PromotionCardUIModule extends BaseUIModule {
    public ViewGroup c;
    public ViewGroup d;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String groupId() {
        return "EXPLAIN_CARD";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "PromotionCardUIModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        return 4;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new AbstractC623640ORj() { // from class: X.0OO9
            @Override // X.AbstractC623640ORj
            public final void T(InterfaceC623680ORn model) {
                QLiveData<ECUIPromotion> qLiveData;
                Intrinsics.checkNotNullParameter(model, "model");
                ExplainCardViewModel explainCardViewModel = this.b;
                if (explainCardViewModel != null && (qLiveData = explainCardViewModel.j) != null) {
                    qLiveData.observe(model.getLifecycleOwner(), new AObjectS152S0100000_14(this, 19));
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = null;
        if (this.b == null) {
            return null;
        }
        BaseUIModule[] baseUIModuleArr = new BaseUIModule[6];
        AboveCardUIModule aboveCardUIModule = new AboveCardUIModule();
        aboveCardUIModule.a = LJIIZILJ(R.layout.__res_0x7f0d0da7, this.c);
        baseUIModuleArr[0] = aboveCardUIModule;
        BackgroundUIModule backgroundUIModule = new BackgroundUIModule();
        ViewGroup viewGroup = this.d;
        if (viewGroup != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.gy8);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        backgroundUIModule.a = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        baseUIModuleArr[1] = backgroundUIModule;
        StatusUIModule statusUIModule = new StatusUIModule();
        ViewGroup viewGroup2 = this.d;
        if (viewGroup2 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.gy__res_0x7f0a30f3);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
        }
        statusUIModule.a = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        baseUIModuleArr[2] = statusUIModule;
        InfoUIModule infoUIModule = new InfoUIModule(false);
        ViewGroup viewGroup3 = this.d;
        if (viewGroup3 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup3, R.id.oe__res_0x7f0a60a1);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = null;
        }
        infoUIModule.a = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        baseUIModuleArr[3] = infoUIModule;
        BottomUIModule bottomUIModule = new BottomUIModule();
        ViewGroup viewGroup4 = this.d;
        if (viewGroup4 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup4, R.id.grv);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = null;
        }
        bottomUIModule.a = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        baseUIModuleArr[4] = bottomUIModule;
        ExtendInfoRootModule extendInfoRootModule = new ExtendInfoRootModule();
        ViewGroup viewGroup5 = this.d;
        if (viewGroup5 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup5, R.id.iy6);
        }
        extendInfoRootModule.a = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        baseUIModuleArr[5] = extendInfoRootModule;
        return CollectionsKt__CollectionsKt.listOf((Object[]) baseUIModuleArr);
    }

    @Override // com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.refactor.module.BaseUIModule, com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final void init(Context context) {
        ViewGroup viewGroup;
        Intrinsics.checkNotNullParameter(context, "context");
        super.init(context);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, new ViewGroup.LayoutParams(-1, -2));
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new ViewGroup.LayoutParams(-1, -2));
        linearLayout.addView(frameLayout);
        View viewLJIIZILJ = LJIIZILJ(R.layout.__res_0x7f0d0da5, linearLayout);
        if (viewLJIIZILJ instanceof ViewGroup) {
            viewGroup = (ViewGroup) viewLJIIZILJ;
        } else {
            viewGroup = null;
        }
        this.d = viewGroup;
        this.a = linearLayout;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QUIAction handleConflict(ArrayList<QUIModule> conflictModule, QModel qModel) {
        Intrinsics.checkNotNullParameter(conflictModule, "conflictModule");
        return QUIAction.REPLACE;
    }

    public final View LJIIZILJ(int i, View view) {
        ViewGroup viewGroup;
        boolean z = view instanceof ViewGroup;
        ViewGroup viewGroup2 = null;
        if (!z || (viewGroup = (ViewGroup) view) == null) {
            return null;
        }
        ShoppingAsyncInflater shoppingAsyncInflater = ShoppingAsyncInflater.Companion.get(PluginResourcesKt.pluginContext(getUiManager().context(), true));
        if (z) {
            viewGroup2 = (ViewGroup) view;
        }
        View view$default = IAsyncInflater.DefaultImpls.getView$default(shoppingAsyncInflater, i, viewGroup2, false, 4, null);
        viewGroup.addView(view$default);
        return view$default;
    }
}
