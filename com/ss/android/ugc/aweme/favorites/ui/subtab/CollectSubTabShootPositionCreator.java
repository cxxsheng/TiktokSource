package com.ss.android.ugc.aweme.favorites.ui.subtab;

import X.C10OS;
import X.C19269310Ka;
import android.os.Bundle;
import com.ss.android.ugc.aweme.favorites.ui.CollectTabShootPositionFragment;
import com.ss.android.ugc.aweme.profile.ui.subtab.IProfileCollectSubTabCreator;

/* loaded from: classes33.dex */
public final class CollectSubTabShootPositionCreator implements IProfileCollectSubTabCreator {
    public static volatile CollectSubTabShootPositionCreator LIZ;

    public static CollectSubTabShootPositionCreator LIZ() {
        if (LIZ == null) {
            synchronized (CollectSubTabShootPositionCreator.class) {
                if (LIZ == null) {
                    LIZ = new CollectSubTabShootPositionCreator();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.subtab.IProfileSubTabCreator
    public final C19269310Ka getSubTabItemData() {
        Bundle bundle = new Bundle();
        bundle.putBoolean("should_refresh_on_init_data", true);
        C19269310Ka c19269310Ka = new C19269310Ka(23, "机位");
        c19269310Ka.LIZLLL = bundle;
        return c19269310Ka;
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.subtab.IProfileSubTabCreator
    public final C10OS createFragment(boolean z) {
        return new CollectTabShootPositionFragment();
    }
}
