package com.ss.android.ugc.aweme.profile.tab.tabimpl;

import X.AbstractC19287710Rc;
import X.C0EZV;
import X.C19512111Fk;
import android.os.Bundle;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.tab.SubTabRegister;
import com.ss.android.ugc.aweme.profile.tab3.FireFoxFavoriteTabForAwemes;
import com.ss.android.ugc.aweme.profile.tab3.core.FireFoxAwemeListFragment;
import com.ss.android.ugc.aweme.profile.ui.tab.FireFoxTabRegister;
import com.ss.android.ugc.aweme.profile.ui.tab.IFireFoxTab;
import com.ss.android.ugc.aweme.profile.ui.tab.IProfileTabManager;
import java.util.ArrayList;
import java.util.HashSet;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class FireFoxFavTab implements IFireFoxTab {
    public static volatile FireFoxFavTab LIZ;

    public static FireFoxFavTab LIZ() {
        if (LIZ == null) {
            synchronized (FireFoxFavTab.class) {
                if (LIZ == null) {
                    LIZ = new FireFoxFavTab();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.tab.IFireFoxTab, com.ss.android.ugc.aweme.profile.ui.tab.IProfileTab
    public final boolean isProfileTabV3() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.tab.IFireFoxTab
    public final FireFoxTabRegister getFireFoxTabRegister() {
        return FireFoxTabRegister.FIRE_FOX_FAV_TAB;
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.tab.IFireFoxTab
    public final C0EZV getFireFoxTabConfig() {
        return new C0EZV() { // from class: X.10Ou
            @Override // X.C0EZV
            public final Object LIZ() {
                return CollectionsKt__CollectionsKt.emptyList();
            }

            @Override // X.C0EZV
            public final C0CZI getFireFoxTabConfig() {
                HashSet hashSet = new HashSet();
                ArrayList arrayList = new ArrayList();
                Bundle bundle = new Bundle();
                bundle.putBoolean("should_refresh_on_init_data", true);
                SubTabRegister subTabRegister = SubTabRegister.FAVORITE_PUBLIC_SUB_TAB;
                hashSet.add(new C19281610Ot(subTabRegister, FireFoxAwemeListFragment.class, bundle, new FireFoxFavoriteTabForAwemes(), new C10P1()));
                arrayList.add(Integer.valueOf(subTabRegister.getTabType()));
                return new C0CZI(arrayList, hashSet);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.tab.IFireFoxTab, com.ss.android.ugc.aweme.profile.ui.tab.IProfileTab
    public final int tabType() {
        return getFireFoxTabRegister().getTabType();
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.tab.IFireFoxTab, com.ss.android.ugc.aweme.profile.ui.tab.IProfileTab
    public final AbstractC19287710Rc createFragment(IProfileTabManager profileTabManager) {
        Intrinsics.checkNotNullParameter(profileTabManager, "profileTabManager");
        return C19512111Fk.LIZIZ.getFireFoxFragment();
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.tab.IFireFoxTab, com.ss.android.ugc.aweme.profile.ui.tab.IProfileTab
    public final String tabName(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
        return getFireFoxTabRegister().getTabName();
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.tab.IFireFoxTab, com.ss.android.ugc.aweme.profile.ui.tab.IProfileTab
    public final boolean shouldAddWhenInit(User user, IProfileTabManager profileTabManager) {
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(profileTabManager, "profileTabManager");
        return getFireFoxTabRegister().getShouldAddWhenInit().invoke(user).booleanValue();
    }
}
