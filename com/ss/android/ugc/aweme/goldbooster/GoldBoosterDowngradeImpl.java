package com.ss.android.ugc.aweme.goldbooster;

import X.C09E0;
import X.C1126080fIh;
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
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.bytedance.ug.sdk.luckydog.api.depend.container.callback.IDoActionRequestCallback;
import com.google.gson.Gson;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.goldbooster_api.ICoinAwardExitService;
import com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService;
import com.ss.android.ugc.aweme.goldbooster_api.ILuckyHostDependApi;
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
import kotlin.NotImplementedError;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public final class GoldBoosterDowngradeImpl implements IGoldBoosterService {
    public static volatile GoldBoosterDowngradeImpl LIZ;

    public static GoldBoosterDowngradeImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (GoldBoosterDowngradeImpl.class) {
                if (LIZ == null) {
                    LIZ = new GoldBoosterDowngradeImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public final void actionAfterAgreePrivacyPolicy() {
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public final boolean addNormalPendantDelayTask(Function0<Unit> cb) {
        Intrinsics.checkNotNullParameter(cb, "cb");
        return false;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public final boolean addPendantDelayTask(Function0<Unit> cb) {
        Intrinsics.checkNotNullParameter(cb, "cb");
        return false;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public final String appendBulletParams(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        return url;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public final boolean canStartAlienationTask(C1137910fbm c1137910fbm) {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public final boolean checkAndTryInit() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public final boolean checkTaskPageNotNull() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public final String clearBigRedPacketSP() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public final void clearPendantClientAiKeva() {
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public final boolean dealTaskPageLinkSchema(Context context, String url) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        return false;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public final void deleteCalendarEvent(Activity activity, String str, Function1<? super Boolean, Unit> callback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(callback, "callback");
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public final void doActionWithToken(String token, String uniqueId, String str, JSONObject jSONObject, IDoActionRequestCallback callback) {
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
        Intrinsics.checkNotNullParameter(callback, "callback");
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public final void doPreloadTask() {
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public final boolean enableColdStartGoldBoosterOpt() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public final boolean enableColdStartLuckyBagEntranceOpt() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public final boolean enablePendantThreadOpt() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public final boolean enableTaskPageViewFrameOpt() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public final void eraseLuckyBagBottomStyle() {
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public final String getActivityPopupWatchVideoRegistryId() {
        return "";
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public final C1133650fUu getBarResponse() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public final View getBottomLuckyEntranceView() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public final ICoinAwardExitService getCoinAwardExitService() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public final String getCurrentLuckyCatUrl(Activity activity) {
        return "";
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public final boolean getDiggTaskRequestStatus() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public final boolean getDiggTaskToastStatus() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public final String getEntranceFrameManagerEnterFrom() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public final Interceptor getFeedProbeInterceptor() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public final String getFloatPendantUrl() {
        return "";
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public final String getGeckoOfflinePath(String str) {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public final String getGoldContainerTaskUrl() {
        return "";
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public final View getIconFrameView() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public final boolean getIsFromMultipleContent() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public final String getLaunchMethod() {
        return "";
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public final int[] getLuckyBagLocation() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public final ILuckyHostDependApi getLuckyHostDepend() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public final BaseComponent<ViewModel> getMFTaskPageComponent() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public final C19AW getMainPageChangeProxy() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public final List<String> getOpenRedPacketStoreKeys() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public final InterfaceC1132140fST getPendantBubbleTipsManager() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public final String getPendantClientAiInfo() {
        return "";
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public final InterfaceC1131910fS6 getPlayerStatusProxy() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public final Interceptor getPopupInterceptor() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public final Bundle getProgressBarClickEventClientAiParams() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public final int getRightTopLuckyBagResource() {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public final ITaskPage getTaskPage() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public final LegoTask getTaskPagePreloadTask() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public final InterfaceC1142890fjo getWatchVideoService() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public final void handleLuckyDogSchema(String schema) {
        Intrinsics.checkNotNullParameter(schema, "schema");
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public final boolean hasMotionListener() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public final void inactivationContainer() {
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public final void initPolarisSDK(String enterFrom, String extra) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(extra, "extra");
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public final void initPraiseSDK(Application application) {
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public final boolean isAvoidLiveRoom(Aweme aweme) {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public final boolean isCanUploadInviteCode() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public final boolean isCoinTipsShowing() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public final boolean isDyliteInspireFeedCard(Aweme aweme) {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public final boolean isGoldContainerOpen() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public final boolean isHomePageOhrPredict() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public final boolean isInterceptClickEvent() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public final boolean isLuckyBagBubbleShowing() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public final boolean isLuckyBagVisible() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public final boolean isLuckyCatEnable() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public final boolean isLuckyDogSchema(String schema) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        return false;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public final boolean isMatchPendantDelayStrategy() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public final boolean isPendantDelayCreating() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public final boolean isPlusEntrance() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public final boolean isPolarisUrl(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        return false;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public final boolean isRetainDialogFinishActivity() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public final boolean isRetainDialogShouldShow() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public final boolean isShoppingPendantPerformanceOptExp() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public final boolean isShowAlienationPendant() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public final boolean isTaskPageRewardAdPreloadEnable() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public final boolean isTaskTabPageVisible() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public final boolean isUnLoginActive() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public final void jumpToTaskPage(String enterFrom, Map<String, String> map, C1133120fU3 c1133120fU3) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public final void mobLuckycatWidgetLaunchShowEvent() {
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public final boolean mockPoorDevice() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public final void mockToPoorDevice(boolean z) {
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public final boolean needDelayStartCount() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public final void notifyIsDragUp(float f, float f2, boolean z) {
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public final void notifyScanResult(boolean z, String str) {
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public final void onBindMobileSuccess() {
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public final void onDeviceRegister() {
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public final void onModifyMobileSuccess() {
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public final void onMoneyEntranceClick(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public final void onRequestPermissionsResult(FragmentActivity activity, int i, String[] permissions, int[] grantResults) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(grantResults, "grantResults");
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public final void openLoginPage() {
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public final void openLynxSchema(Context context, String lynxSchema, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(lynxSchema, "lynxSchema");
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public final boolean pendantViewHasPreCreated() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public final void playLuckyBagAni() {
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public final void preloadInstance() {
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public final AbsBaseInnerPushHandler provideStationLetterPushHandler() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public final boolean putPendantTask(Function0<Unit> cb) {
        Intrinsics.checkNotNullParameter(cb, "cb");
        return false;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public final <T extends IGoldAbility> T query(Class<T> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public final float queryInitialPositionX() {
        return 0.0f;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public final float queryInitialPositionY() {
        return 0.0f;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public final void registerInviteCodeIDLXBridge() {
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public final void registerLuckyCatSDKApplication() {
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public final boolean registerMotionListener(C1138000fbv config, String key) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(key, "key");
        return false;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public final void reportFeedCardNovelClickEvent(String enterMethod, String enterFrom) {
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public final Disposable requestDiggTask(Aweme aweme, String token, Context context, Function1<? super Boolean, Unit> callback) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public final void requestProcessBar(boolean z, String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public final void runPendantInitTask(String from) {
        Intrinsics.checkNotNullParameter(from, "from");
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public final void sendEventToLuckyCatWebView(String str, JSONObject jSONObject) {
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public final void sendEventToLynxView(String str, JSONObject jSONObject) {
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public final void sendPraiseDialogCallbackEvent(int i, String str) {
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public final void sendPushGuidePopupCallbackEvent(int i, String str) {
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public final void setIsFromMultipleContent(boolean z) {
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public final void setLaunchMethod(String method) {
        Intrinsics.checkNotNullParameter(method, "method");
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public final void setLuckyCatScanCallback(InterfaceC1142920fjr interfaceC1142920fjr) {
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public final void setRetainDialogInfo(C835760Wjj c835760Wjj) {
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public final void setRetainDialogShouldShow(boolean z) {
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public final void setTaskPageEntranceAlpha(float f) {
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public final void setTaskPageEntranceVisibility(int i) {
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public final void setTaskPageOptIsNewUser() {
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public final void showClosingAlienationPendantDialog(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public final void showCustomizeGoldToast(Context context, CharSequence charSequence, CharSequence charSequence2) {
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public final void showGoldToast(Context context, String str) {
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public final void showIconToast(Context context, String str, int i, int i2) {
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public final void showLongLinkStationLetter(LongLinkStationLetterModel longLinkStationLetterModel) {
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public final void showLongToast(Context context, String str) {
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public final void showLynxPopup(Context context, String str) {
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public final void showLynxPopupWithShowOnSuccess(Context context, String str, boolean z, Function1<? super Boolean, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public final void showMoneyGrowthFragment(String str, Map<String, String> map) {
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public final void showRewardToast(Context context, String str) {
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public final void showStationLetterNotification(C1142560fjH c1142560fjH) {
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public final void showTaskPage(String enterFrom, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public final void startAlienationTask() {
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public final boolean startPolaris(Activity activity, String str) {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public final boolean startPolaris(String str) {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public final boolean startPolarisIgnoreTeenMode(String str) {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public final void startRedPacketResult(Context context, Uri uri) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public final void startRunningNormalTask() {
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public final void startShakeSensor(SensorManager sensorManager) {
        Intrinsics.checkNotNullParameter(sensorManager, "sensorManager");
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public final void startTimer() {
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public final void stopShakeSensor() {
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public final void stopTimer() {
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public final void storeLuckyBagLocation() {
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public final void taskPageAnchorOnClickView(String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public final void tryAddCalendarReminder(Activity activity, String str, String str2, String str3, long j, int i, int i2, int i3, Function1<? super Boolean, Unit> callback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(callback, "callback");
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public final boolean tryHideMoneyGrowthFragment() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public final void tryInit() {
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public final void tryLoadCatPlugin(Function1<? super Boolean, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public final void tryShowPolarisDialog() {
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public final boolean tryShowRetainDialog(Activity activity) {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public final boolean unRegisterMotionListener(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return false;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public final void updateAppSettings(JSONObject settings) {
        Intrinsics.checkNotNullParameter(settings, "settings");
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public final void updateDiggTaskRequestStatus(boolean z) {
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public final void updateDiggTaskToastStatus(boolean z) {
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public final void updatePendantCreateStatus(boolean z) {
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public final void updatePendantPosition(float f, float f2, boolean z) {
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public final InterfaceC1126030fIc getToastService() {
        return C1126080fIh.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public final BaseComponentGroup<? extends ViewModel> getMPFGoldBoosterGroup() {
        return new BaseComponentGroup<ViewModel>() { // from class: X.0fbj
        };
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public final BaseComponentGroup<? extends ViewModel> getMPFPendantGroup() {
        return new BaseComponentGroup<ViewModel>() { // from class: X.0fbk
        };
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public final List<String> provideContainerGeckoChannels() {
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public final BehaviorSubject<HashSet<String>> blockedRoomIdChange() {
        BehaviorSubject<HashSet<String>> behaviorSubjectCreateDefault = BehaviorSubject.createDefault(new HashSet());
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreateDefault, "createDefault(...)");
        return behaviorSubjectCreateDefault;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public final Gson getLuckyCatGson() {
        Gson gsonLIZ = C09E0.LIZ();
        Intrinsics.checkNotNullExpressionValue(gsonLIZ, "getGson(...)");
        return gsonLIZ;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public final Pair<Integer, String> getLuckyCatVersionInfo() {
        return new Pair<>(0, "");
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public final BehaviorSubject<Boolean> luckyCatFragmentChange() {
        BehaviorSubject<Boolean> behaviorSubjectCreateDefault = BehaviorSubject.createDefault(Boolean.FALSE);
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreateDefault, "createDefault(...)");
        return behaviorSubjectCreateDefault;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public final BehaviorSubject<Boolean> luckyCatTaskPagePreShowChange() {
        BehaviorSubject<Boolean> behaviorSubjectCreateDefault = BehaviorSubject.createDefault(Boolean.FALSE);
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreateDefault, "createDefault(...)");
        return behaviorSubjectCreateDefault;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public final BehaviorSubject<Boolean> luckyCatVisibleChange() {
        BehaviorSubject<Boolean> behaviorSubjectCreateDefault = BehaviorSubject.createDefault(Boolean.FALSE);
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreateDefault, "createDefault(...)");
        return behaviorSubjectCreateDefault;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public final PublishSubject<C1139710feg<C1133650fUu>> processBarResponse() {
        PublishSubject<C1139710feg<C1133650fUu>> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        return publishSubjectCreate;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public final PublishSubject<String> settingSubject() {
        PublishSubject<String> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        return publishSubjectCreate;
    }

    public static IGoldBoosterService LIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IGoldBoosterService.class, false);
        if (serviceFromMap != null) {
            return (IGoldBoosterService) serviceFromMap;
        }
        return LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public final QUIModule getTakeMusicButton() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("An operation is not implemented: ");
        sb.append("Not yet implemented");
        throw new NotImplementedError(StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public final boolean innerPushEnable() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("An operation is not implemented: ");
        sb.append("Not yet implemented");
        throw new NotImplementedError(StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public final boolean luckyBagEnable() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("An operation is not implemented: ");
        sb.append("Not yet implemented");
        throw new NotImplementedError(StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public final boolean widgetEnable() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("An operation is not implemented: ");
        sb.append("Not yet implemented");
        throw new NotImplementedError(StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public final List<IBridgeMethod> getGoldBoosterBridges(ContextProviderFactory providerFactory) {
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public final Boolean handleLuckySchema(Context context, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        return Boolean.FALSE;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public final List<Class<? extends XBridgeMethod>> getGoldBoosterXBridges(ContextProviderFactory providerFactory, XContextProviderFactory contextProvider) {
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        Intrinsics.checkNotNullParameter(contextProvider, "contextProvider");
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService
    public final Observable<C1143210fkK> requestActivityPopup(String str, IBDNetworkTagContextProvider provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        Observable<C1143210fkK> observableEmpty = Observable.empty();
        Intrinsics.checkNotNullExpressionValue(observableEmpty, "empty(...)");
        return observableEmpty;
    }
}
