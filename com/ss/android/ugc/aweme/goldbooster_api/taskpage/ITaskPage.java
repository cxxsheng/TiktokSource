package com.ss.android.ugc.aweme.goldbooster_api.taskpage;

import java.util.Map;

/* loaded from: classes19.dex */
public interface ITaskPage {
    String getEntranceFrameManagerEnterFrom();

    long getHideMoneyGrowthTimeoutDuration();

    void inactivationContainer();

    boolean isExistTaskPageInstance();

    boolean isTaskTabVisible();

    void preCreateMoneyGrowthFragment(boolean z);

    void reloadPage(String str);

    void showMoneyGrowthFragment(String str, Map<String, String> map);

    boolean tryHideMoneyGrowthFragment();

    boolean tryRemoveMoneyGrowthFragment();
}
