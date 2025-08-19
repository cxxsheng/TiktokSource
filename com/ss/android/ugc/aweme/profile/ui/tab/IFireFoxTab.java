package com.ss.android.ugc.aweme.profile.ui.tab;

import X.AbstractC19287710Rc;
import X.C0EZV;
import com.ss.android.ugc.aweme.profile.model.User;

/* loaded from: classes33.dex */
public interface IFireFoxTab extends IProfileTab {
    @Override // com.ss.android.ugc.aweme.profile.ui.tab.IProfileTab
    AbstractC19287710Rc createFragment(IProfileTabManager iProfileTabManager);

    C0EZV getFireFoxTabConfig();

    FireFoxTabRegister getFireFoxTabRegister();

    @Override // com.ss.android.ugc.aweme.profile.ui.tab.IProfileTab
    boolean isProfileTabV3();

    @Override // com.ss.android.ugc.aweme.profile.ui.tab.IProfileTab
    boolean shouldAddWhenInit(User user, IProfileTabManager iProfileTabManager);

    @Override // com.ss.android.ugc.aweme.profile.ui.tab.IProfileTab
    String tabName(User user);

    @Override // com.ss.android.ugc.aweme.profile.ui.tab.IProfileTab
    int tabType();
}
