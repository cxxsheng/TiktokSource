package com.ss.android.ugc.aweme.collect;

import X.C10OS;
import X.C163Q;
import X.C19269310Ka;
import android.os.Bundle;
import com.ss.android.ugc.aweme.profile.ui.subtab.IProfileCollectSubTabCreator;

/* loaded from: classes33.dex */
public final class GroupbuyListTabCollect implements IProfileCollectSubTabCreator {
    public static volatile GroupbuyListTabCollect LIZ;

    public static GroupbuyListTabCollect LIZ() {
        if (LIZ == null) {
            synchronized (GroupbuyListTabCollect.class) {
                if (LIZ == null) {
                    LIZ = new GroupbuyListTabCollect();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.subtab.IProfileSubTabCreator
    public final C19269310Ka getSubTabItemData() {
        Bundle bundle = new Bundle();
        bundle.putString("enter_from", "personal_homepage");
        bundle.putString("page_key", "groupon_collection_tab");
        C163Q.LIZ.getClass();
        bundle.putString("ditom_extra_biz_params", C163Q.LIZ(null));
        C19269310Ka c19269310Ka = new C19269310Ka(18, "团购");
        c19269310Ka.LIZLLL = bundle;
        return c19269310Ka;
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.subtab.IProfileSubTabCreator
    public final C10OS createFragment(boolean z) {
        return new DitoCollectFragment();
    }
}
