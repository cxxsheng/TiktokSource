package com.bytedance.android.shopping.anchorv3.matchpurchase.module;

import X.C0DPZ;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.shopping.anchorv3.matchpurchase.MatchPurchaseHelper;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class MatchPurchaseGroupModule extends QUIModule {
    public final ViewGroup a;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "MatchPurchaseGroupModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        Fragment fragment = getUiManager().getFragment();
        if (fragment != null) {
            return new C0DPZ(fragment);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        int i;
        QUIModule[] qUIModuleArr = new QUIModule[3];
        qUIModuleArr[0] = new HeaderPictureModule(LJIIZILJ(R.layout.__res_0x7f0d347d));
        qUIModuleArr[1] = new CombinationSkusModule(LJIIZILJ(R.layout.__res_0x7f0d3482));
        MatchPurchaseHelper.LIZ.getClass();
        if (MatchPurchaseHelper.LIZ()) {
            i = R.layout.__res_0x7f0d347b;
        } else {
            i = R.layout.__res_0x7f0d347a;
        }
        qUIModuleArr[2] = new PurchaseButtonModule(LJIIZILJ(i));
        return CollectionsKt__CollectionsKt.listOf((Object[]) qUIModuleArr);
    }

    public final View LJIIZILJ(int i) {
        ShoppingAsyncInflater.Companion companion = ShoppingAsyncInflater.Companion;
        Context context = this.a.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return companion.get(context).getView(i, this.a, false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MatchPurchaseGroupModule(ViewGroup rootView, int i) {
        super(i);
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.a = rootView;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        return PluginResourcesKt.inflate(context, R.layout.__res_0x7f0d347c, null, false);
    }
}
