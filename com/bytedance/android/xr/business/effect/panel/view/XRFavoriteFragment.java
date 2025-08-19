package com.bytedance.android.xr.business.effect.panel.view;

import X.C1818740xJt;
import X.C1825260xUP;
import X.C1825290xUS;
import X.InterfaceC1825220xUL;
import X.InterfaceC700110RRm;
import X.InterfaceC700130RRo;
import X.InterfaceC708930Rke;
import com.ss.android.ugc.aweme.sticker.view.internal.pager.adapter.CategoryStickerAdapter;
import com.ss.android.ugc.aweme.sticker.view.internal.pager.adapter.StickerAdapterManager;
import com.ss.android.ugc.aweme.sticker.view.internal.pager.pages.FavoriteFragment;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryModel;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.AFLambdaS394S0000000_36;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class XRFavoriteFragment extends FavoriteFragment {
    public static final /* synthetic */ int C = 0;
    public Function0<String> A;
    public C1818740xJt B;

    @Override // com.ss.android.ugc.aweme.sticker.view.internal.pager.pages.FavoriteFragment, com.ss.android.ugc.aweme.sticker.view.internal.pager.pages.StickerCategoryFragment, com.ss.android.ugc.aweme.sticker.view.internal.pager.pages.AbstractStickerFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/xr/business/effect/panel/view/XRFavoriteFragment";
    }

    @Override // com.ss.android.ugc.aweme.sticker.view.internal.pager.pages.FavoriteFragment, com.ss.android.ugc.aweme.sticker.view.internal.pager.pages.StickerCategoryFragment, com.ss.android.ugc.aweme.sticker.view.internal.pager.pages.AbstractStickerFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "XRFavoriteFragment";
    }

    public XRFavoriteFragment() {
        AFLambdaS334S0000000_36.get$arr$(71);
    }

    @Override // com.ss.android.ugc.aweme.sticker.view.internal.pager.pages.FavoriteFragment, com.ss.android.ugc.aweme.sticker.view.internal.pager.pages.StickerCategoryFragment
    public final InterfaceC1825220xUL<Effect> HV() {
        XRFavoriteStickerViewModel xRFavoriteStickerViewModel = new XRFavoriteStickerViewModel(this, getStickerDataManager(), getClickController(), getTagHandler());
        C1818740xJt c1818740xJt = this.B;
        if (c1818740xJt != null) {
            String mCategoryName = getMCategoryName();
            xRFavoriteStickerViewModel.p = c1818740xJt.LIZJ;
            xRFavoriteStickerViewModel.q = c1818740xJt.LIZ;
            xRFavoriteStickerViewModel.r = c1818740xJt.LIZLLL;
            xRFavoriteStickerViewModel.s = c1818740xJt;
            xRFavoriteStickerViewModel.f7360t = mCategoryName;
        }
        return xRFavoriteStickerViewModel;
    }

    @Override // com.ss.android.ugc.aweme.sticker.view.internal.pager.pages.StickerCategoryFragment
    public final CategoryStickerAdapter IV() {
        final InterfaceC700130RRo stickerDataManager = getStickerDataManager();
        final InterfaceC708930Rke tagHandler = getTagHandler();
        final InterfaceC1825220xUL<Effect> listViewModel = getListViewModel();
        final C1825290xUS c1825290xUS = getRequiredDependency().LJFF;
        final InterfaceC700110RRm interfaceC700110RRm = getOptionalDependency().LIZJ;
        getOptionalDependency().getClass();
        final C1825260xUP optionalDependency = getOptionalDependency();
        final EffectCategoryModel curEffectCategory = getCurEffectCategory();
        final int position = getPosition();
        return new CategoryStickerAdapter(stickerDataManager, tagHandler, listViewModel, c1825290xUS, interfaceC700110RRm, optionalDependency, curEffectCategory, position) { // from class: X.0xTs
            @Override // com.ss.android.ugc.aweme.sticker.view.internal.pager.adapter.CategoryStickerAdapter
            public final C1827240xXb LLLLLLLLL() {
                C1827240xXb c1827240xXb = this.i.LJII;
                c1827240xXb.LJIIZILJ = true;
                c1827240xXb.LJIJ = true;
                return c1827240xXb;
            }

            @Override // com.ss.android.ugc.aweme.sticker.view.internal.pager.adapter.CategoryStickerAdapter
            public final void LLLLLLLZIL(StickerAdapterManager registry) {
                Intrinsics.checkNotNullParameter(registry, "registry");
                registry.LIZ(AFLambdaS394S0000000_36.get$arr$(150), new ALambdaS920S0100000_36(this, 8));
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(stickerDataManager, tagHandler, listViewModel, c1825290xUS, interfaceC700110RRm, optionalDependency, curEffectCategory, position);
                Intrinsics.checkNotNullParameter(stickerDataManager, "stickerDataManager");
                Intrinsics.checkNotNullParameter(tagHandler, "tagHandler");
                Intrinsics.checkNotNullParameter(listViewModel, "listViewModel");
                Intrinsics.checkNotNullParameter(c1825290xUS, "listViewConfigure");
                Intrinsics.checkNotNullParameter(optionalDependency, "optionalDependency");
            }
        };
    }
}
