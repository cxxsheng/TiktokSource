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
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.familiar.feed.api.pinch.VideoPinchConfig;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.pinch.common.FeedPinchServiceImpl;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class FeedPinchService implements IFeedPinchService {
    public static final FeedPinchService INSTANCE = new FeedPinchService();
    public final /* synthetic */ IFeedPinchService $$delegate_0;

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFeedPinchService
    public QUIModule getFeedPinchRootModule(View view) {
        return this.$$delegate_0.getFeedPinchRootModule(view);
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFeedPinchService
    public InterfaceC1668180tP3 getMobPinchBgHelper() {
        return this.$$delegate_0.getMobPinchBgHelper();
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFeedPinchService
    public IPIPService getPIPService() {
        return this.$$delegate_0.getPIPService();
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFeedPinchService
    public InterfaceC1668120tOx getPinchBgPlayNotificationController() {
        return this.$$delegate_0.getPinchBgPlayNotificationController();
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFeedPinchService
    public boolean getPinchBgSwitch() {
        return this.$$delegate_0.getPinchBgSwitch();
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFeedPinchService
    public String getPinchContentType(Aweme aweme) {
        return this.$$delegate_0.getPinchContentType(aweme);
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFeedPinchService
    public InterfaceC1658360t9D getPinchItemViewModel(Fragment fragment) {
        return this.$$delegate_0.getPinchItemViewModel(fragment);
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFeedPinchService
    public Map<String, Object> getPinchModeWhiteListModule() {
        return this.$$delegate_0.getPinchModeWhiteListModule();
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFeedPinchService
    public QUIModule getPinchPagePausedImageModule(int i) {
        return this.$$delegate_0.getPinchPagePausedImageModule(i);
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFeedPinchService
    public InterfaceC1401730mTI getPinchPageViewModel(FragmentActivity fragmentActivity) {
        return this.$$delegate_0.getPinchPageViewModel(fragmentActivity);
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFeedPinchService
    public int getPinchPlayStepSettings() {
        return this.$$delegate_0.getPinchPlayStepSettings();
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFeedPinchService
    public IPinchService getPinchService() {
        return this.$$delegate_0.getPinchService();
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFeedPinchService
    public IPinchViewModel getPinchViewModel(FragmentActivity fragmentActivity, String str) {
        return this.$$delegate_0.getPinchViewModel(fragmentActivity, str);
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFeedPinchService
    public View getPreloadView(Activity activity, int i) {
        return this.$$delegate_0.getPreloadView(activity, i);
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFeedPinchService
    public InterfaceC1669460tR7 getSpeedService() {
        return this.$$delegate_0.getSpeedService();
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFeedPinchService
    public QPresenter getStoryProgressCleanModePresenter(View view) {
        return this.$$delegate_0.getStoryProgressCleanModePresenter(view);
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFeedPinchService
    public C1658310t98 getVideoPinchParam(VideoPinchConfig videoPinchConfig) {
        Intrinsics.checkNotNullParameter(videoPinchConfig, "videoPinchConfig");
        return this.$$delegate_0.getVideoPinchParam(videoPinchConfig);
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFeedPinchService
    public QGroupPresenter getVideoPinchPresenter(View view) {
        return this.$$delegate_0.getVideoPinchPresenter(view);
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFeedPinchService
    public InterfaceC1657760t8F<C1658310t98> getVideoPinchUtil() {
        return this.$$delegate_0.getVideoPinchUtil();
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFeedPinchService
    @Deprecated(message = "Use getVideoPinchUtil(VideoPinchConfig)")
    public InterfaceC1657760t8F<C1658310t98> getVideoPinchUtil(C1658310t98 pinchModel) {
        Intrinsics.checkNotNullParameter(pinchModel, "pinchModel");
        return this.$$delegate_0.getVideoPinchUtil(pinchModel);
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFeedPinchService
    public InterfaceC1657760t8F<C1658310t98> getVideoPinchUtil(VideoPinchConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        return this.$$delegate_0.getVideoPinchUtil(config);
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFeedPinchService
    public int isFromPinchStableView(Context context, String str, Aweme aweme) {
        return this.$$delegate_0.isFromPinchStableView(context, str, aweme);
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFeedPinchService
    public boolean isInLeftSlideArea(Context context, float f, float f2) {
        return this.$$delegate_0.isInLeftSlideArea(context, f, f2);
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFeedPinchService
    public boolean isPinchBgPlayMode(FragmentActivity fragmentActivity, String str) {
        return this.$$delegate_0.isPinchBgPlayMode(fragmentActivity, str);
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFeedPinchService
    public boolean isPinchDetailInterceptResumePlay() {
        return this.$$delegate_0.isPinchDetailInterceptResumePlay();
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFeedPinchService
    public boolean isPinchStablePage(Context context, String str) {
        return this.$$delegate_0.isPinchStablePage(context, str);
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFeedPinchService
    public boolean isPinchStableView(Context context, String str) {
        return this.$$delegate_0.isPinchStableView(context, str);
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFeedPinchService
    public boolean isSlidesLoopingBeforePinchPage() {
        return this.$$delegate_0.isSlidesLoopingBeforePinchPage();
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFeedPinchService
    public boolean isUnderPinchDependentActivity(Activity activity, String str) {
        return this.$$delegate_0.isUnderPinchDependentActivity(activity, str);
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFeedPinchService
    public boolean isVideoPinchExperimentOn() {
        return this.$$delegate_0.isVideoPinchExperimentOn();
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFeedPinchService
    public void setPinchInterceptResumePlay(boolean z) {
        this.$$delegate_0.setPinchInterceptResumePlay(z);
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFeedPinchService
    public void setSlidesLoopingBeforePinchPage(boolean z) {
        this.$$delegate_0.setSlidesLoopingBeforePinchPage(z);
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFeedPinchService
    public boolean showStoryProgressStyleInPinchView(Aweme aweme) {
        return this.$$delegate_0.showStoryProgressStyleInPinchView(aweme);
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFeedPinchService
    public boolean supportHighPriorityToProfile(Context context, String str, Aweme aweme, Aweme aweme2) {
        return this.$$delegate_0.supportHighPriorityToProfile(context, str, aweme, aweme2);
    }

    public FeedPinchService() {
        IFeedPinchService iFeedPinchServiceLIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IFeedPinchService.class, false);
        if (serviceFromMap != null) {
            iFeedPinchServiceLIZ = (IFeedPinchService) serviceFromMap;
        } else {
            iFeedPinchServiceLIZ = FeedPinchServiceImpl.LIZ();
        }
        this.$$delegate_0 = iFeedPinchServiceLIZ;
    }
}
