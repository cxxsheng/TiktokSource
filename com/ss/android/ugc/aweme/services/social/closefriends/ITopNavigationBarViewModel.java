package com.ss.android.ugc.aweme.services.social.closefriends;

import android.view.View;
import androidx.lifecycle.LiveData;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes24.dex */
public interface ITopNavigationBarViewModel {
    Integer getBtnBeautyViewId();

    Integer getBtnFlashViewId();

    Integer getBtnPublishRatioViewId();

    Integer getBtnRightViewId();

    Integer getBtnSwitchViewId();

    Integer getBtnTextViewId();

    Triple<Integer, Integer, Integer> getBtnUpperLeftTriple();

    Function1<View, Unit> getOnCameraTopRightBtnClick();

    Function0<Unit> getOnClickSettingsInPublishPage();

    LiveData<Boolean> getTopNavigationBarViewVisible();

    Integer getTopRightIcon();

    void setBtnBeautyViewId(Integer num);

    void setBtnFlashViewId(Integer num);

    void setBtnPublishRatioViewId(Integer num);

    void setBtnRightViewId(Integer num);

    void setBtnSwitchViewId(Integer num);

    void setBtnTextViewId(Integer num);

    void setBtnUpperLeftTriple(Triple<Integer, Integer, Integer> triple);

    void setOnCameraTopRightBtnClick(Function1<? super View, Unit> function1);

    void setOnClickSettingsInPublishPage(Function0<Unit> function0);

    void setTopBarNavigationBarViewVisible(boolean z);

    void setTopRightIcon(Integer num);
}
