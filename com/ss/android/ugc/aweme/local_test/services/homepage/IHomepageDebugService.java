package com.ss.android.ugc.aweme.local_test.services.homepage;

import X.C1790350wa6;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.tetris.BaseComponent;

/* loaded from: classes14.dex */
public interface IHomepageDebugService {
    BaseComponent<ViewModel> getHomepageDebugToolComponent();

    C1790350wa6 getPizzaMockConfigData(String str);

    boolean hasMockedPizzaConfigData(String str);

    boolean isBubbleTabStatusToastSwitch();

    boolean isMockHomepageTabUnRecovery();

    boolean isMockMockSquareTabGuideSwitch();

    boolean isPizzaMigrateDataToastSwitch();

    boolean isPizzaStrategiesDisable();

    boolean isShowDarkWaterMaskToast();

    boolean isTabVisibilityToastSwitch();

    void setMockHomepageTabUnRecovery(boolean z);

    void setMockSquareTabGuideSwitch(boolean z);

    void setTabVisibilityToastSwitch(boolean z);

    void updatePizzaConfigData(String str, C1790350wa6 c1790350wa6);
}
