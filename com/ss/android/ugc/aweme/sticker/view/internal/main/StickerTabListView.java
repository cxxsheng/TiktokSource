package com.ss.android.ugc.aweme.sticker.view.internal.main;

import X.AbstractC1826380xWD;
import X.C0RSW;
import X.C1369710lde;
import X.C1826370xWC;
import X.InterfaceC1825350xUY;
import X.InterfaceC700250RSa;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.sticker.view.internal.pager.StickerCategoryPagerView;
import com.ss.android.ugc.effectmanager.effect.listener.IIsTagNeedUpdatedListener;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryModel;
import com.ss.android.ugc.tools.view.style.StyleTabLayout;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS100S0201000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class StickerTabListView extends AbstractC1826380xWD<C1369710lde> {
    @Override // X.AbstractC1826380xWD
    public final View LIZIZ(FragmentActivity activity, EffectCategoryModel category, int i, Function2<? super EffectCategoryModel, ? super Integer, Unit> clickTab) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(clickTab, "clickTab");
        final C1369710lde c1369710ldeLIZ = this.h.get(category.getKey()).LIZ(activity, category, this.a, new ALambdaS100S0201000_6((Function2) clickTab, (Function2<? super EffectCategoryModel, ? super Integer, Unit>) category, (EffectCategoryModel) i, 1));
        if (category.getTags().isEmpty()) {
            c1369710ldeLIZ.LIZ(false);
            return c1369710ldeLIZ;
        }
        this.f.LJ.isTagUpdated(category, new IIsTagNeedUpdatedListener() { // from class: X.0xVK
            @Override // com.ss.android.ugc.effectmanager.effect.listener.IIsTagNeedUpdatedListener
            public final void onTagNeedNotUpdate() {
                c1369710ldeLIZ.LIZ(false);
            }

            @Override // com.ss.android.ugc.effectmanager.effect.listener.IIsTagNeedUpdatedListener
            public final void onTagNeedUpdate() {
                c1369710ldeLIZ.LIZ(true);
            }
        });
        return c1369710ldeLIZ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StickerTabListView(StyleTabLayout tabLayout, FragmentActivity activity, LifecycleOwner lifecycleOwner, C1826370xWC stickerViewConfigure, StickerCategoryPagerView categoryListView, C0RSW requiredDependency, InterfaceC700250RSa listViewModel, InterfaceC1825350xUY customCategoryProvider) {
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
