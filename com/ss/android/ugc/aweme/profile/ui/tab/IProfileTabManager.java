package com.ss.android.ugc.aweme.profile.ui.tab;

import com.ss.android.ugc.aweme.profile.model.User;
import java.util.List;

/* loaded from: classes33.dex */
public interface IProfileTabManager {
    IProfileTab getProfileTab(int i);

    IProfileTab getProfileTab(User user, int i);

    User getTabUser();

    boolean isMyProfile();

    void replaceFragment(int i, int i2);

    boolean shouldAddWhenInit(User user, int i);

    int tabCountExcept(User user, List<Integer> list);

    List<Integer> tabsFromSetting(String str);

    boolean useMergedMusicCardStylePage();

    boolean useMusicCardStylePage();
}
