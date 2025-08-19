package com.ss.android.ugc.aweme.familiar.feed.api;

import X.C1658310t98;
import X.InterfaceC1401730mTI;
import X.InterfaceC1657760t8F;
import X.InterfaceC1658360t9D;
import X.InterfaceC1668120tOx;
import X.InterfaceC1668180tP3;
import X.InterfaceC1669460tR7;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.familiar.feed.api.pinch.VideoPinchConfig;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.Map;
import kotlin.Deprecated;

/* loaded from: classes28.dex */
public interface IFeedPinchService {
    QUIModule getFeedPinchRootModule(View view);

    InterfaceC1668180tP3 getMobPinchBgHelper();

    IPIPService getPIPService();

    InterfaceC1668120tOx getPinchBgPlayNotificationController();

    boolean getPinchBgSwitch();

    String getPinchContentType(Aweme aweme);

    InterfaceC1658360t9D getPinchItemViewModel(Fragment fragment);

    Map<String, Object> getPinchModeWhiteListModule();

    QUIModule getPinchPagePausedImageModule(int i);

    InterfaceC1401730mTI getPinchPageViewModel(FragmentActivity fragmentActivity);

    int getPinchPlayStepSettings();

    IPinchService getPinchService();

    IPinchViewModel getPinchViewModel(FragmentActivity fragmentActivity, String str);

    View getPreloadView(Activity activity, int i);

    InterfaceC1669460tR7 getSpeedService();

    QPresenter getStoryProgressCleanModePresenter(View view);

    C1658310t98 getVideoPinchParam(VideoPinchConfig videoPinchConfig);

    QGroupPresenter getVideoPinchPresenter(View view);

    InterfaceC1657760t8F<C1658310t98> getVideoPinchUtil();

    @Deprecated(message = "Use getVideoPinchUtil(VideoPinchConfig)")
    InterfaceC1657760t8F<C1658310t98> getVideoPinchUtil(C1658310t98 c1658310t98);

    InterfaceC1657760t8F<C1658310t98> getVideoPinchUtil(VideoPinchConfig videoPinchConfig);

    int isFromPinchStableView(Context context, String str, Aweme aweme);

    boolean isInLeftSlideArea(Context context, float f, float f2);

    boolean isPinchBgPlayMode(FragmentActivity fragmentActivity, String str);

    boolean isPinchDetailInterceptResumePlay();

    boolean isPinchStablePage(Context context, String str);

    boolean isPinchStableView(Context context, String str);

    boolean isSlidesLoopingBeforePinchPage();

    boolean isUnderPinchDependentActivity(Activity activity, String str);

    boolean isVideoPinchExperimentOn();

    void setPinchInterceptResumePlay(boolean z);

    void setSlidesLoopingBeforePinchPage(boolean z);

    boolean showStoryProgressStyleInPinchView(Aweme aweme);

    boolean supportHighPriorityToProfile(Context context, String str, Aweme aweme, Aweme aweme2);
}
