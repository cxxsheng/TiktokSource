package com.bytedance.android.livesdk.livecommerce.promotion.card.module;

import X.C0OLI;
import X.C0ONM;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.common.api.jump.model.PromotionParams;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.livesdk.livecommerce.promotion.card.PromotionCardModuleName;
import com.bytedance.android.livesdk.livecommerce.promotion.card.model.LivePromotionCardArgs;
import com.bytedance.android.shopping.api.ligo.api.ILigoContainerAbility;
import com.bytedance.android.shopping.api.ligo.api.ILigoContext;
import com.bytedance.android.shopping.api.ligo.api.ILigoService;
import com.bytedance.android.shopping.api.ligo.api.ILigoViewManager;
import com.bytedance.android.shopping.api.ligo.api.p011default.DefaultLigoContext;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ListItemRootModule extends QUIModule {
    public final View a;
    public final LivePromotionCardArgs b;
    public final Map<PromotionCardModuleName, Integer> c;
    public final Function0<PromotionParams> d;
    public final C0OLI e;
    public final ILigoContext<? extends ILigoContainerAbility> f;
    public final Lazy<ILigoViewManager> g;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "ListItemRootModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new C0ONM(this.b);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.l8t);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.oq_);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.ox7);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        return CollectionsKt__CollectionsKt.listOf((Object[]) new QUIModule[]{new ListItemGroupModule(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, this.b, this.c, this.g), new ListItemBottomBlockModule(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, this.b, this.f, this.g), new ListItemBottomCarryModule(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, this.b, this.f, this.g)});
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ListItemRootModule(View rootView, LivePromotionCardArgs argument, Map<PromotionCardModuleName, Integer> moduleIdMap, Function0<PromotionParams> getPromotionParams) {
        ILigoContext iLigoContextCreateLigoContext;
        super(-1, null);
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(argument, "argument");
        Intrinsics.checkNotNullParameter(moduleIdMap, "moduleIdMap");
        Intrinsics.checkNotNullParameter(getPromotionParams, "getPromotionParams");
        this.a = rootView;
        this.b = argument;
        this.c = moduleIdMap;
        this.d = getPromotionParams;
        C0OLI c0oli = new C0OLI(argument.getHistoryMap(), argument.LJI, getPromotionParams, argument.getContainerHandler());
        this.e = c0oli;
        ILigoService iLigoService = (ILigoService) ECSdk.INSTANCE.getService(ILigoService.class);
        this.f = (iLigoService == null || (iLigoContextCreateLigoContext = iLigoService.createLigoContext(c0oli)) == null) ? new DefaultLigoContext(new ILigoContainerAbility() { // from class: X.0OO0
        }) : iLigoContextCreateLigoContext;
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, BalanceExecutionNormalLow.ID));
    }
}
