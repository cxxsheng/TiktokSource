package com.ss.android.ugc.aweme.familiar.service;

import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.tetris.BaseComponent;

/* loaded from: classes21.dex */
public interface ISocialSceneService {
    void enterSearchScene();

    void enterSocialScene(String str, int i);

    void exitCurrentSocialScene(int i);

    void exitSocialScene(String str, int i);

    BaseComponent<ViewModel> getSocialSceneComponent();

    void onAwemeSelected(String str, Aweme aweme);

    void onPanelStop(String str, Aweme aweme);

    void onPanelVisibleChange(String str, Aweme aweme, boolean z);

    void setDisableOnPanelVisibleChangeBySlide(boolean z);
}
