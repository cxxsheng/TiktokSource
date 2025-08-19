package com.ss.android.ugc.aweme.profile.ui.tab;

import X.AbstractC19287710Rc;
import com.ss.android.ugc.aweme.profile.model.User;

/* loaded from: classes33.dex */
public interface IProfileTab {
    AbstractC19287710Rc createFragment(IProfileTabManager iProfileTabManager);

    boolean isProfileTabV3();

    boolean shouldAddWhenInit(User user, IProfileTabManager iProfileTabManager);

    String tabName(User user);

    int tabType();
}
