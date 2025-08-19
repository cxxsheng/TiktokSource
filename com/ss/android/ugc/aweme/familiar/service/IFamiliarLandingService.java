package com.ss.android.ugc.aweme.familiar.service;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.gateway.TabRouteConfig;
import com.ss.android.ugc.aweme.tetris.BaseComponent;

/* loaded from: classes12.dex */
public interface IFamiliarLandingService {
    void backToFamiliarFromDetail();

    void changeToFamiliar(FragmentActivity fragmentActivity, TabRouteConfig tabRouteConfig);

    boolean checkActivityShown(String str);

    boolean enableFeedNonVideoCard();

    String getFamiliarTabLandingTitleDes(FragmentActivity fragmentActivity, String str);

    String getLandingFamiliarTypeForPitaya();

    BaseComponent<ViewModel> getMPFFamiliarEnterComponent();

    BaseComponent<ViewModel> getMPFFamiliarTabAbilityComponent();

    BaseComponent<ViewModel> getMPFFamiliarTabClickComponent();

    BaseComponent<ViewModel> getMPFFamiliarTabLandingComponent();

    BaseComponent<ViewModel> getMPFFeedFamiliarAbilityComponent();

    BaseComponent<ViewModel> getMPFHotLaunchEnterFamiliarComponent();

    boolean isLandingFamiliarTab();

    void landToFamiliar(String str, String str2, TabRouteConfig tabRouteConfig, FragmentActivity fragmentActivity);

    void registerFamiliarPitayaCenter();

    void setProfileActivityAsShown(String str);

    void updateLastFamiliarDotCount(long j);
}
