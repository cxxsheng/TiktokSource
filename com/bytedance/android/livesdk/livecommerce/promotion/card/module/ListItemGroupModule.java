package com.bytedance.android.livesdk.livecommerce.promotion.card.module;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.livecommerce.promotion.card.PromotionCardModuleName;
import com.bytedance.android.livesdk.livecommerce.promotion.card.model.LivePromotionCardArgs;
import com.bytedance.android.livesdk.livecommerce.promotion.card.presenter.ListItemGroupPresenter;
import com.bytedance.android.shopping.api.ligo.api.ILigoViewManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ListItemGroupModule extends QUIModule {
    public final View a;
    public final LivePromotionCardArgs b;
    public final Map<PromotionCardModuleName, Integer> c;
    public final Lazy<ILigoViewManager> d;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "ListItemGroupModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new ListItemGroupPresenter(this.b, this.c);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.i8s);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        return CollectionsKt__CollectionsJVMKt.listOf(new ListItemTopAreaModule(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, this.d));
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ListItemGroupModule(View rootView, LivePromotionCardArgs argument, Map<PromotionCardModuleName, Integer> moduleIdMap, Lazy<? extends ILigoViewManager> ligoViewManager) {
        super(-1, null);
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(argument, "argument");
        Intrinsics.checkNotNullParameter(moduleIdMap, "moduleIdMap");
        Intrinsics.checkNotNullParameter(ligoViewManager, "ligoViewManager");
        this.a = rootView;
        this.b = argument;
        this.c = moduleIdMap;
        this.d = ligoViewManager;
    }
}
