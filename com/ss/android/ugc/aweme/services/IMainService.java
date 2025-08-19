package com.ss.android.ugc.aweme.services;

import X.C11FS;
import X.C16EX;
import X.InterfaceC1555200qSp;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod;
import com.bytedance.ies.uikit.base.AbsActivity;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.router.interceptor.IInterceptor;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.PushType;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.publish.ui.CanShowPopupWindow;
import com.ss.android.ugc.aweme.shortvideo.CreateBaseAwemeResponse;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.zhima.IBulletBusiness;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;

/* loaded from: classes33.dex */
public interface IMainService {

    public interface PoiGrouponPayCallback {
        void onSuccess(int i);
    }

    String AdsConstants_TOAST();

    Intent AdsUriJumper_getWebContainerIntentForDeeplink(Context context, Uri uri, boolean z);

    boolean AwemeAppData_isNotNull();

    void AwemeAppData_setStartWithoutSplash(boolean z);

    void CJOpenSchemaMethod_openH5BySchemeFromZLink(Activity activity, String str);

    void ChangeBanMusicHelper_new_goChangeBanMusicActivity(Aweme aweme, Activity activity);

    String CommerceUrlMegaDataUtils_RIFLE_MEGA_OBJECT();

    String CommerceUrlMegaDataUtils_checkHandleMegaDataWithUrl(String str);

    boolean LivePushHelper_enterFeedLiveShareRoom(Context context, String str, String str2);

    void LivePushHelper_new_startLive(Context context, String str, String str2, long j, String str3, String str4, String str5, String str6, String str7, String str8, boolean z, String str9, Bundle bundle);

    void LoginUtils_restartApp(Bundle bundle);

    String MainActivity_class_getName();

    Intent PreLoginCommandsHandler_handlerPreLoginCommand(Activity activity, Intent intent, String str);

    String PushLoginActivity_DELAY_PAUSE_MAIN();

    String PushLoginActivity_NEXT_STEP();

    String PushLoginActivity_NEXT_STEPS();

    Class<?> PushLoginActivity_class();

    int QRCodeScanPresenter_UCODE_RADIX();

    int R_anim_business_slide_left_to_right_slow();

    int R_anim_business_slide_right_to_left_medium();

    int R_anim_business_slide_right_to_left_slow();

    int R_anim_legacy_slide_left_to_right_medium();

    int R_anim_legacy_slide_right_to_left_quick();

    int R_string_cancel();

    int R_string_confirm();

    int R_string_error_unknown();

    int R_string_forbin_live_when_avcall_float_window();

    int R_string_forbin_live_when_feedshare_float_window();

    int R_string_network_unavailable();

    int R_string_push_multiple_accounts2();

    int R_string_replace_music_request_fail();

    int R_string_target_user_error_tip();

    int R_style_alert_dialog_theme();

    void RankHelper_goToStarRank(Context context);

    String RankingLiveListActivity_PARAMS_RANK_VIEW_TYPE();

    Class<?> RankingLiveListActivity_class();

    String SplashActivity_class_getName();

    void TTCJPayUtils_openH5(Context context, Map<String, String> map, String str, String str2);

    String TileServiceConstants_BUNDLE_FROM_TILE_SERVICE();

    Intent UrlHandleManager_handleUrl(Activity activity, Uri uri, boolean z, boolean z2, PushType pushType);

    Intent UrlHandleManager_handleUrl(Context context, Uri uri, boolean z, boolean z2, PushType pushType);

    void actionAfterAgreePrivacyPolicy(Context context);

    void adLogGrouponPayClick(Aweme aweme, String str, String str2);

    void adLogGrouponPaySuccess(Aweme aweme, String str, String str2, String str3, String str4);

    boolean addNitaView(FragmentActivity fragmentActivity, int i, int i2);

    void addUserAgreePrivacyListener(Function0 function0);

    boolean canShowAvatarPendant(C16EX c16ex);

    void changeBanMusic(Aweme aweme, Activity activity, boolean z, String str);

    boolean checkUMADialogCondition();

    void closeGuestMode();

    Object createFetchMethod(ContextProviderFactory contextProviderFactory);

    C11FS createHomePageCommerceHelper(FragmentActivity fragmentActivity);

    List<IBridgeMethod> createJSDownloadMethods(ContextProviderFactory contextProviderFactory);

    List<IBridgeMethod> createNonIDLBridges(ContextProviderFactory contextProviderFactory);

    Object createOpenSchemaMethod(ContextProviderFactory contextProviderFactory);

    InterfaceC1555200qSp createShareBusiness(IBulletBusiness iBulletBusiness);

    int getAnchorType(Context context, Aweme aweme, String str);

    int getAppThemeBackgroundResID();

    int getAppThemeResID();

    int getFeedAnchorMicroGameLayout();

    int getFeedAnchorRealVisibilityByQModel(Object obj);

    BaseComponent<ViewModel> getMAGrayComponent();

    AbsActivity getMainActivity(AbsActivity absActivity);

    Class getMainActivityClass();

    LegoTask getMainActivityPreloadTask();

    LegoTask getMainGroupPreloadTask();

    IInterceptor getMiniAppInterceptor();

    IInterceptor getRouterOpenServiceInterceptor();

    String getSessionId();

    Map<String, Object> getSettings(List<String> list);

    Class<?> getSplashActivityClass();

    String getStoryEnterFromForMain(Activity activity);

    void initECBullet();

    void initStatisticLogger();

    boolean isAnchorShow(Aweme aweme, String str, int i, Context context);

    boolean isContainsKeyWithLruEntries();

    boolean isCurrentDetailPage(Activity activity);

    boolean isCurrentFeedPage(Activity activity);

    boolean isCurrentRecommendPage(Activity activity);

    boolean isFromBarragePlayer(JSONObject jSONObject);

    boolean isGrootPage(C16EX c16ex);

    boolean isMainPage(Context context);

    boolean isMainPage(String str);

    boolean isPhotoTextNotNeedShowDialog(C16EX c16ex);

    boolean isReplaceAwemeCache();

    boolean isShowPublishDialog(Aweme aweme, CanShowPopupWindow canShowPopupWindow, AbsActivity absActivity, C16EX c16ex);

    boolean isShowSchoolAnchor(Aweme aweme, String str, int i, Context context);

    boolean isSplashAdActivity(Activity activity);

    void jumpStoryPublishJumper(FragmentActivity fragmentActivity, Object obj);

    void kevaCleanFix(Context context);

    boolean liveNoticeStickerCanBeSubscribe();

    void needHandleAfterPrivacy(boolean z);

    void notifyRnAndH5(JSONObject jSONObject);

    void onPrivacyDialogShow();

    void openAdWebUrl(Context context, String str, String str2, boolean z, Map<String, String> map);

    void openGuestMode();

    void openPayLaterLynxDialog(Context context, String str, Function1<Integer, Unit> function1);

    void preloadLiveAwesomeSplashJson();

    boolean preloadView(FragmentActivity fragmentActivity, int i, int i2, Context context);

    List<Class<? extends IDLXBridgeMethod>> provideIDLMethods();

    void removeUserAgreePrivacyCallback(Function0 function0);

    void requestFansToolUserFlowInfo(Function1<Boolean, Unit> function1);

    void requestPermission();

    void requestUserMaterialAuthSetting(Context context);

    void requestUserMaterialAuthSetting(Context context, Aweme aweme);

    void requestUserMaterialAuthSetting(Context context, Function1<Boolean, Unit> function1);

    void setLastPublishRecord(String str, List<User> list);

    void setPublishDialogShowState(FragmentActivity fragmentActivity, boolean z);

    boolean shareToInsIfNeed(CreateBaseAwemeResponse createBaseAwemeResponse, Activity activity);

    boolean shouldShowFansToolsDialog(C16EX c16ex, Aweme aweme);

    boolean shouldShowIMShareDialog(AbsActivity absActivity, C16EX c16ex, Aweme aweme, boolean z);

    Dialog showCouponGotDialogIfAvailable(Activity activity, CreateBaseAwemeResponse createBaseAwemeResponse, Runnable runnable);

    Dialog showPrivacyPolicyDialog(Activity activity, boolean z);

    void showShareDialogAfterPublish(int i, Aweme aweme, Bundle bundle, Function1<Integer, Unit> function1);

    boolean showTipsOnSearchIcon(Activity activity, String str, long j);

    Dialog showUMADialog(Context context);

    void startBulletActivity(Context context, String str, String str2, Bundle bundle);

    void startChat(Context context, User user);

    void startVideoPlayActivity(Context context, String str, String str2, boolean z, String str3, String str4, String str5, String str6, float f);

    void toPayPoiGrouponOrder(Activity activity, String str, PoiGrouponPayCallback poiGrouponPayCallback);

    boolean tryShowShareGuideWindow(C16EX c16ex, FragmentActivity fragmentActivity);
}
