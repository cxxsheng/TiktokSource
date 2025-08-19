package com.ss.android.ugc.aweme.innerpush.api;

import android.content.Context;
import android.view.View;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.innerpush.api.banner.BannerInfo;
import com.ss.android.ugc.aweme.innerpush.api.banner.BannerWindowConfig;
import com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView;
import com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerViewNormative;
import com.ss.android.ugc.aweme.innerpush.api.banner.BaseNormativeBanner;
import com.ss.android.ugc.aweme.innerpush.api.banner.IBannerWindow;
import com.ss.android.ugc.aweme.innerpush.api.callback.InnerPushMessageStateCallback;
import com.ss.android.ugc.aweme.innerpush.api.callback.OnInnerPushStateChangeListener;
import com.ss.android.ugc.aweme.innerpush.api.handler.AbsBaseInnerPushHandler;
import com.ss.android.ugc.aweme.innerpush.api.handler.IInnerPushHandler;
import com.ss.android.ugc.aweme.innerpush.api.model.CheckResult;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushConfig;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushMessage;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushMobParams;
import com.ss.android.ugc.aweme.innerpush.api.request.InnerPushIgnoreCheckSituations;
import com.ss.android.ugc.aweme.innerpush.api.request.InnerPushRequest;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes44.dex */
public interface IInnerPushService {
    long FirstFrameFinishTime();

    @Deprecated(message = "弃用，不要直接调用，否则可能不展示横幅, 存疑@yanbinbin.1025")
    String addInnerPushRequest(InnerPushRequest innerPushRequest, IInnerPushHandler iInnerPushHandler);

    void bindAvatarImage(View view, String str);

    BaseNormativeBanner buildNotmativeBanner(Context context, String str);

    CheckResult checkShowAssembleNotification();

    CheckResult checkShowAssembleNotification(InnerPushIgnoreCheckSituations... innerPushIgnoreCheckSituationsArr);

    CheckResult checkShowNotification();

    CheckResult checkShowNotification(InnerPushIgnoreCheckSituations... innerPushIgnoreCheckSituationsArr);

    IBannerWindow getCallingPushBannerWindow(BannerWindowConfig bannerWindowConfig, BannerInfo bannerInfo);

    BaseBannerView getDefaultInnerPushWidget(IInnerPushHandler iInnerPushHandler);

    BaseBannerViewNormative getGeneralInnerPushWidgetNB(IInnerPushHandler iInnerPushHandler);

    InnerPushMessageStateCallback getMessageStateCallback();

    List<String> getRegisteredInnerPushHandlers();

    boolean hasFirstFrameFinish();

    void hideShowingInnerPush();

    void initInnerPushPitaya(boolean z);

    boolean isGlobalOpen();

    boolean isInnerPushShowing();

    void logInnerPush(InnerPushMobParams innerPushMobParams, InnerPushMessage innerPushMessage);

    void logInnerPush(String str, InnerPushMobParams innerPushMobParams, InnerPushMessage innerPushMessage);

    void mobAccessPopViewMonitor(boolean z, boolean z2, int i);

    void onFirstFrameFinish();

    void preload(Function0<Unit> function0);

    void registerInnerPushHandler(AbsBaseInnerPushHandler absBaseInnerPushHandler);

    void registerOnInnerPushStateChangeListener(OnInnerPushStateChangeListener onInnerPushStateChangeListener);

    void removeAllInnerPushByForce();

    void removeInnerPushByType(String str);

    void reportBannerClickedToCenter(String str);

    void reportImChatPushPerformance(Message message, String str, long j, CheckResult checkResult, InnerPushMessage innerPushMessage);

    void setInnerPushMessageStateChangeCallback(InnerPushMessageStateCallback innerPushMessageStateCallback);

    void setNeedHandlerListener(Function0<Unit> function0);

    CheckResult shouldAddToAssembleList();

    CheckResult shouldAddToAssembleList(InnerPushIgnoreCheckSituations... innerPushIgnoreCheckSituationsArr);

    @Deprecated(message = "弃用，不要直接调用，否则可能不展示横幅, 存疑@yanbinbin.1025")
    void showLocalInnerPush(InnerPushConfig innerPushConfig, IInnerPushHandler iInnerPushHandler);

    void unregisterInnerPushHandler(AbsBaseInnerPushHandler absBaseInnerPushHandler);

    void unregisterOnInnerPushStateChangeListener(OnInnerPushStateChangeListener onInnerPushStateChangeListener);

    boolean useNormativeBanner();

    public static final class DefaultImpls {
        public static /* synthetic */ void reportImChatPushPerformance$default(IInnerPushService iInnerPushService, Message message, String str, long j, CheckResult checkResult, InnerPushMessage innerPushMessage, int i, Object obj) {
            CheckResult checkResult2 = checkResult;
            if (obj == null) {
                InnerPushMessage innerPushMessage2 = null;
                if ((i & 8) != 0) {
                    checkResult2 = null;
                }
                if ((i & 16) == 0) {
                    innerPushMessage2 = innerPushMessage;
                }
                iInnerPushService.reportImChatPushPerformance(message, str, j, checkResult2, innerPushMessage2);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: reportImChatPushPerformance");
        }
    }
}
