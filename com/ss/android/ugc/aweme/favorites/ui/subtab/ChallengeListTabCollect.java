package com.ss.android.ugc.aweme.favorites.ui.subtab;

import X.C10OS;
import X.C19269310Ka;
import X.C433330GsC;
import android.os.Bundle;
import com.ss.android.ugc.aweme.profile.ui.subtab.IProfileCollectSubTabCreator;

/* loaded from: classes33.dex */
public final class ChallengeListTabCollect implements IProfileCollectSubTabCreator {
    public static volatile ChallengeListTabCollect LIZ;

    public static ChallengeListTabCollect LIZ() {
        if (LIZ == null) {
            synchronized (ChallengeListTabCollect.class) {
                if (LIZ == null) {
                    LIZ = new ChallengeListTabCollect();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.subtab.IProfileSubTabCreator
    public final C19269310Ka getSubTabItemData() {
        Bundle bundle = new Bundle();
        bundle.putString("structure_enter_method", "personal_tag");
        C19269310Ka c19269310Ka = new C19269310Ka(4, "话题");
        c19269310Ka.LIZLLL = bundle;
        return c19269310Ka;
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.subtab.IProfileSubTabCreator
    public final C10OS createFragment(boolean z) {
        C433330GsC c433330GsC = new C433330GsC();
        c433330GsC.c = true;
        return c433330GsC;
    }
}
