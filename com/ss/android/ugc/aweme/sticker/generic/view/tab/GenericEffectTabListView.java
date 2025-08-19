package com.ss.android.ugc.aweme.sticker.generic.view.tab;

import X.AbstractC1826390xWE;
import X.C1369710lde;
import X.C1826370xWC;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectCategoryModel;
import com.ss.android.ugc.aweme.sticker.generic.view.api.GenericEffectDependency$Required;
import com.ss.android.ugc.aweme.sticker.generic.view.api.IGenericEffectCategoryViewProvider;
import com.ss.android.ugc.aweme.sticker.generic.view.internal.viewmodel.IGenericEffectCategoryListViewModel;
import com.ss.android.ugc.aweme.sticker.generic.view.page.GenericEffectCategoryPagerView;
import com.ss.android.ugc.tools.view.style.StyleTabLayout;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS103S0201000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class GenericEffectTabListView extends AbstractC1826390xWE<C1369710lde> {
    @Override // X.AbstractC1826390xWE
    public final View LIZIZ(FragmentActivity activity, GenericEffectCategoryModel category, int i, Function2<? super GenericEffectCategoryModel, ? super Integer, Unit> clickTab) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(clickTab, "clickTab");
        C1369710lde c1369710ldeLIZ = this.h.get(category.getName()).LIZ(activity, category, this.a, new ALambdaS103S0201000_9((Function2) clickTab, (Function2<? super GenericEffectCategoryModel, ? super Integer, Unit>) category, (GenericEffectCategoryModel) i, 2));
        c1369710ldeLIZ.LIZ(false);
        return c1369710ldeLIZ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GenericEffectTabListView(StyleTabLayout tabLayout, FragmentActivity activity, LifecycleOwner lifecycleOwner, C1826370xWC stickerViewConfigure, GenericEffectCategoryPagerView categoryListView, GenericEffectDependency$Required requiredDependency, IGenericEffectCategoryListViewModel listViewModel, IGenericEffectCategoryViewProvider customCategoryProvider) {
        super(tabLayout, activity, lifecycleOwner, stickerViewConfigure, categoryListView, requiredDependency, listViewModel, customCategoryProvider);
        Intrinsics.checkNotNullParameter(tabLayout, "tabLayout");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(stickerViewConfigure, "stickerViewConfigure");
        Intrinsics.checkNotNullParameter(categoryListView, "categoryListView");
        Intrinsics.checkNotNullParameter(requiredDependency, "requiredDependency");
        Intrinsics.checkNotNullParameter(listViewModel, "listViewModel");
        Intrinsics.checkNotNullParameter(customCategoryProvider, "customCategoryProvider");
    }
}
