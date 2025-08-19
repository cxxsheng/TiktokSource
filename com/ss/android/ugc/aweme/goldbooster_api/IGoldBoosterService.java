package com.ss.android.ugc.aweme.goldbooster_api;

import X.C1133120fU3;
import X.C1133650fUu;
import X.C1137910fbm;
import X.C1138000fbv;
import X.C1139710feg;
import X.C1142560fjH;
import X.C1143210fkK;
import X.C19AW;
import X.C835760Wjj;
import X.InterfaceC1126030fIc;
import X.InterfaceC1131910fS6;
import X.InterfaceC1132140fST;
import X.InterfaceC1142890fjo;
import X.InterfaceC1142920fjr;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.hardware.SensorManager;
import android.net.Uri;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.model.context.XContextProviderFactory;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.bytedance.ug.sdk.luckydog.api.depend.container.callback.IDoActionRequestCallback;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.goldbooster_api.ability.IGoldAbility;
import com.ss.android.ugc.aweme.goldbooster_api.innerpush.model.LongLinkStationLetterModel;
import com.ss.android.ugc.aweme.goldbooster_api.taskpage.ITaskPage;
import com.ss.android.ugc.aweme.innerpush.api.handler.AbsBaseInnerPushHandler;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.BaseComponentGroup;
import com.ss.android.ugc.quota.IBDNetworkTagContextProvider;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.BehaviorSubject;
import io.reactivex.subjects.PublishSubject;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public interface IGoldBoosterService {
    void actionAfterAgreePrivacyPolicy();

    boolean addNormalPendantDelayTask(Function0<Unit> function0);

    boolean addPendantDelayTask(Function0<Unit> function0);

    String appendBulletParams(String str);

    BehaviorSubject<HashSet<String>> blockedRoomIdChange();

    boolean canStartAlienationTask(C1137910fbm c1137910fbm);

    boolean checkAndTryInit();

    boolean checkTaskPageNotNull();

    String clearBigRedPacketSP();

    void clearPendantClientAiKeva();

    boolean dealTaskPageLinkSchema(Context context, String str);

    void deleteCalendarEvent(Activity activity, String str, Function1<? super Boolean, Unit> function1);

    void doActionWithToken(String str, String str2, String str3, JSONObject jSONObject, IDoActionRequestCallback iDoActionRequestCallback);

    void doPreloadTask();

    boolean enableColdStartGoldBoosterOpt();

    boolean enableColdStartLuckyBagEntranceOpt();

    boolean enablePendantThreadOpt();

    boolean enableTaskPageViewFrameOpt();

    void eraseLuckyBagBottomStyle();

    String getActivityPopupWatchVideoRegistryId();

    C1133650fUu getBarResponse();

    View getBottomLuckyEntranceView();

    ICoinAwardExitService getCoinAwardExitService();

    String getCurrentLuckyCatUrl(Activity activity);

    boolean getDiggTaskRequestStatus();

    boolean getDiggTaskToastStatus();

    String getEntranceFrameManagerEnterFrom();

    Interceptor getFeedProbeInterceptor();

    String getFloatPendantUrl();

    String getGeckoOfflinePath(String str);

    List<IBridgeMethod> getGoldBoosterBridges(ContextProviderFactory contextProviderFactory);

    List<Class<? extends XBridgeMethod>> getGoldBoosterXBridges(ContextProviderFactory contextProviderFactory, XContextProviderFactory xContextProviderFactory);

    String getGoldContainerTaskUrl();

    View getIconFrameView();

    boolean getIsFromMultipleContent();

    String getLaunchMethod();

    int[] getLuckyBagLocation();

    Gson getLuckyCatGson();

    Pair<Integer, String> getLuckyCatVersionInfo();

    ILuckyHostDependApi getLuckyHostDepend();

    BaseComponent<ViewModel> getMFTaskPageComponent();

    BaseComponentGroup<? extends ViewModel> getMPFGoldBoosterGroup();

    BaseComponentGroup<? extends ViewModel> getMPFPendantGroup();

    C19AW getMainPageChangeProxy();

    List<String> getOpenRedPacketStoreKeys();

    InterfaceC1132140fST getPendantBubbleTipsManager();

    String getPendantClientAiInfo();

    InterfaceC1131910fS6 getPlayerStatusProxy();

    Interceptor getPopupInterceptor();

    Bundle getProgressBarClickEventClientAiParams();

    int getRightTopLuckyBagResource();

    QUIModule getTakeMusicButton();

    ITaskPage getTaskPage();

    LegoTask getTaskPagePreloadTask();

    InterfaceC1126030fIc getToastService();

    InterfaceC1142890fjo getWatchVideoService();

    void handleLuckyDogSchema(String str);

    Boolean handleLuckySchema(Context context, String str);

    boolean hasMotionListener();

    void inactivationContainer();

    void initPolarisSDK(String str, String str2);

    void initPraiseSDK(Application application);

    boolean innerPushEnable();

    boolean isAvoidLiveRoom(Aweme aweme);

    boolean isCanUploadInviteCode();

    boolean isCoinTipsShowing();

    boolean isDyliteInspireFeedCard(Aweme aweme);

    boolean isGoldContainerOpen();

    boolean isHomePageOhrPredict();

    boolean isInterceptClickEvent();

    boolean isLuckyBagBubbleShowing();

    boolean isLuckyBagVisible();

    boolean isLuckyCatEnable();

    boolean isLuckyDogSchema(String str);

    boolean isMatchPendantDelayStrategy();

    boolean isPendantDelayCreating();

    boolean isPlusEntrance();

    boolean isPolarisUrl(String str);

    boolean isRetainDialogFinishActivity();

    boolean isRetainDialogShouldShow();

    boolean isShoppingPendantPerformanceOptExp();

    boolean isShowAlienationPendant();

    boolean isTaskPageRewardAdPreloadEnable();

    boolean isTaskTabPageVisible();

    boolean isUnLoginActive();

    void jumpToTaskPage(String str, Map<String, String> map, C1133120fU3 c1133120fU3);

    boolean luckyBagEnable();

    BehaviorSubject<Boolean> luckyCatFragmentChange();

    BehaviorSubject<Boolean> luckyCatTaskPagePreShowChange();

    BehaviorSubject<Boolean> luckyCatVisibleChange();

    void mobLuckycatWidgetLaunchShowEvent();

    boolean mockPoorDevice();

    void mockToPoorDevice(boolean z);

    boolean needDelayStartCount();

    void notifyIsDragUp(float f, float f2, boolean z);

    void notifyScanResult(boolean z, String str);

    void onBindMobileSuccess();

    void onDeviceRegister();

    boolean onKeyDown(int i, KeyEvent keyEvent);

    void onModifyMobileSuccess();

    void onMoneyEntranceClick(View view);

    void onRequestPermissionsResult(FragmentActivity fragmentActivity, int i, String[] strArr, int[] iArr);

    void openLoginPage();

    void openLynxSchema(Context context, String str, JSONObject jSONObject);

    boolean pendantViewHasPreCreated();

    void playLuckyBagAni();

    void preloadInstance();

    PublishSubject<C1139710feg<C1133650fUu>> processBarResponse();

    List<String> provideContainerGeckoChannels();

    AbsBaseInnerPushHandler provideStationLetterPushHandler();

    boolean putPendantTask(Function0<Unit> function0);

    <T extends IGoldAbility> T query(Class<T> cls);

    float queryInitialPositionX();

    float queryInitialPositionY();

    void registerInviteCodeIDLXBridge();

    void registerLuckyCatSDKApplication();

    boolean registerMotionListener(C1138000fbv c1138000fbv, String str);

    void reportFeedCardNovelClickEvent(String str, String str2);

    Observable<C1143210fkK> requestActivityPopup(String str, IBDNetworkTagContextProvider iBDNetworkTagContextProvider);

    Disposable requestDiggTask(Aweme aweme, String str, Context context, Function1<? super Boolean, Unit> function1);

    void requestProcessBar(boolean z, String str);

    void runPendantInitTask(String str);

    void sendEventToLuckyCatWebView(String str, JSONObject jSONObject);

    void sendEventToLynxView(String str, JSONObject jSONObject);

    void sendPraiseDialogCallbackEvent(int i, String str);

    void sendPushGuidePopupCallbackEvent(int i, String str);

    void setIsFromMultipleContent(boolean z);

    void setLaunchMethod(String str);

    void setLuckyCatScanCallback(InterfaceC1142920fjr interfaceC1142920fjr);

    void setRetainDialogInfo(C835760Wjj c835760Wjj);

    void setRetainDialogShouldShow(boolean z);

    void setTaskPageEntranceAlpha(float f);

    void setTaskPageEntranceVisibility(int i);

    void setTaskPageOptIsNewUser();

    PublishSubject<String> settingSubject();

    void showClosingAlienationPendantDialog(Context context);

    void showCustomizeGoldToast(Context context, CharSequence charSequence, CharSequence charSequence2);

    void showGoldToast(Context context, String str);

    void showIconToast(Context context, String str, int i, int i2);

    void showLongLinkStationLetter(LongLinkStationLetterModel longLinkStationLetterModel);

    void showLongToast(Context context, String str);

    void showLynxPopup(Context context, String str);

    void showLynxPopupWithShowOnSuccess(Context context, String str, boolean z, Function1<? super Boolean, Unit> function1);

    void showMoneyGrowthFragment(String str, Map<String, String> map);

    void showRewardToast(Context context, String str);

    void showStationLetterNotification(C1142560fjH c1142560fjH);

    void showTaskPage(String str, Map<String, String> map);

    void startAlienationTask();

    boolean startPolaris(Activity activity, String str);

    boolean startPolaris(String str);

    boolean startPolarisIgnoreTeenMode(String str);

    void startRedPacketResult(Context context, Uri uri);

    void startRunningNormalTask();

    void startShakeSensor(SensorManager sensorManager);

    void startTimer();

    void stopShakeSensor();

    void stopTimer();

    void storeLuckyBagLocation();

    void taskPageAnchorOnClickView(String str);

    void tryAddCalendarReminder(Activity activity, String str, String str2, String str3, long j, int i, int i2, int i3, Function1<? super Boolean, Unit> function1);

    boolean tryHideMoneyGrowthFragment();

    void tryInit();

    void tryLoadCatPlugin(Function1<? super Boolean, Unit> function1);

    void tryShowPolarisDialog();

    boolean tryShowRetainDialog(Activity activity);

    boolean unRegisterMotionListener(String str);

    void updateAppSettings(JSONObject jSONObject);

    void updateDiggTaskRequestStatus(boolean z);

    void updateDiggTaskToastStatus(boolean z);

    void updatePendantCreateStatus(boolean z);

    void updatePendantPosition(float f, float f2, boolean z);

    boolean widgetEnable();
}
