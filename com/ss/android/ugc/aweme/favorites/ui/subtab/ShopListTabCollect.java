package com.ss.android.ugc.aweme.favorites.ui.subtab;

import X.AbstractC19287710Rc;
import X.C1027220cjF;
import X.C10OS;
import X.C19269310Ka;
import android.os.Bundle;
import com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment;
import com.ss.android.ugc.aweme.profile.ui.subtab.IProfileCollectSubTabCreator;

/* loaded from: classes33.dex */
public final class ShopListTabCollect implements IProfileCollectSubTabCreator {
    public static volatile ShopListTabCollect LIZ;

    public static ShopListTabCollect LIZ() {
        if (LIZ == null) {
            synchronized (ShopListTabCollect.class) {
                if (LIZ == null) {
                    LIZ = new ShopListTabCollect();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.subtab.IProfileSubTabCreator
    public final C19269310Ka getSubTabItemData() {
        return new C19269310Ka(3, "商品");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v4 */
    @Override // com.ss.android.ugc.aweme.profile.ui.subtab.IProfileSubTabCreator
    public final C10OS createFragment(boolean z) {
        AbstractC19287710Rc abstractC19287710Rc;
        AbstractC19287710Rc abstractC19287710Rc2;
        AmeBaseFragment ameBaseFragmentCreateCollectGoodsFragment = C1027220cjF.LIZIZ().createCollectGoodsFragment();
        if (ameBaseFragmentCreateCollectGoodsFragment != null) {
            Bundle bundle = new Bundle();
            bundle.putString("previous_page", "personal_homepage");
            ameBaseFragmentCreateCollectGoodsFragment.setArguments(bundle);
            abstractC19287710Rc = ameBaseFragmentCreateCollectGoodsFragment;
        } else {
            abstractC19287710Rc = 0;
        }
        if (abstractC19287710Rc instanceof C10OS) {
            if ((abstractC19287710Rc instanceof AbstractC19287710Rc) && (abstractC19287710Rc2 = abstractC19287710Rc) != null) {
                abstractC19287710Rc2.kc1();
            }
            return (C10OS) abstractC19287710Rc;
        }
        throw new RuntimeException("fragment需要继承ICollectionSubTabFragment");
    }
}
