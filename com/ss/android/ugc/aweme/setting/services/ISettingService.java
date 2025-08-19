package com.ss.android.ugc.aweme.setting.services;

import X.C0G80;
import X.C0W5M;
import X.C0W6B;
import X.C0W6N;
import X.C0XSN;
import X.C1465105he;
import X.C2244551CmQ;
import X.InterfaceC411460Fy1;
import X.InterfaceC820910W2c;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.ies.uikit.base.IComponent;
import com.bytedance.router.interceptor.IInterceptor;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.lab.IDouLabService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.setting.IPushFollowerCommentUtils;
import com.ss.android.ugc.aweme.setting.ISettingControlItemDialog;
import com.ss.android.ugc.aweme.setting.ItemData;
import com.ss.android.ugc.aweme.setting.param.DiggControlParam;
import com.ss.android.ugc.aweme.setting.serverpush.model.ChatPermission;
import com.ss.android.ugc.aweme.setting.serverpush.model.PushSettings;
import com.ss.android.ugc.playerkit.model.EffectInfo;
import io.reactivex.Observable;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* loaded from: classes50.dex */
public interface ISettingService {
    void cachePushSettings(PushSettings pushSettings);

    boolean canReadClipBoard();

    void changeAlbumScanPermissionSettingTo(boolean z);

    Observable<BaseResponse> changeExifPermissionSettingTo(boolean z);

    boolean clipboardCloseDisplay();

    boolean clipboardNoDisplay();

    boolean clipboardOpenDisplay();

    ISettingControlItemDialog createSettingControlItemDialog(Activity activity, int i, List<ItemData> list, Integer num, DiggControlParam diggControlParam, String str);

    PushSettings fetchUserSettings();

    C0XSN getActivityRouterUtils();

    boolean getAlbumScanPermissionEnable();

    int getCollectPushEnable();

    EffectInfo getColorEffectSettings();

    int getCommentFollowThemeType();

    String getCommunityGuidelinesSchema();

    Class<? extends Activity> getDiskManagerClass();

    IDouLabService getDouLabService();

    Intent getDouYinSettingNewVersionActivityIntent(FragmentActivity fragmentActivity);

    BottomSheetDialogFragment getEnableImGuideBottomSheet(ChatPermission chatPermission);

    String getFavoriteSettingText(Context context);

    String getFavoriteSettingTitle(Context context);

    String getHasHelpDeskEntranceSettingsUrl();

    boolean getIMOfflinePushCheckStatus();

    InterfaceC820910W2c getLoadingController();

    Dialog getLoadingStatusDialog(Context context);

    IPushFollowerCommentUtils getPushFollowerCommentUtils();

    PushSettings getPushSettingsCache();

    IPushSettingManager getPushSettingsManager();

    void getQuickTeenSettingValue();

    List<IInterceptor> getRouterInterceptors();

    int getSearchSimilarSwitchStatus();

    BottomSheetDialog getSettingControlItemDialog(Activity activity, int i, Integer num, DiggControlParam diggControlParam, String str);

    void getSettingValue(Function1<? super C1465105he, Void> function1);

    int getThemeSwitchShowValue();

    String getUserInfoStr();

    IVerifyActionManager getVerifyActionManager();

    boolean handleOuterTestScheme(Context context, Uri uri);

    boolean hasFrequentlyVisitedPermission();

    boolean hasImageCommentSavedPermission();

    boolean hasViewHistoryPermission();

    boolean hasViewLiveHistoryPermission();

    boolean isExifPermissionSwitchOn();

    boolean isIMOfflinePushOpen();

    boolean isLoginAuthLoadingDialog(Dialog dialog);

    boolean isNotificationEnabled(Context context);

    boolean isQuickTeenDialogOpen();

    boolean isUserWithPlayHistory();

    void landingFromSearch(IComponent iComponent, FrameLayout frameLayout, Intent intent);

    void mobImPushDetailEvent(String str, boolean z);

    void mobPushEvent(String str, boolean z, String str2);

    void openDouPlus(Context context);

    void openShareBackFlowSettingDialog(String str);

    boolean openVideoHistoryNewPopWindow(Context context);

    C2244551CmQ<C0G80<BaseResponse>, C0W6B> providePushSettingChangePresenter();

    C2244551CmQ<C0G80<PushSettings>, C0W5M> providePushSettingFetchPresenter();

    C2244551CmQ<C0G80<BaseResponse>, C0W6N> provideShieldPresenter();

    void sendLikeVideoControlMobEvent(int i, int i2, String str);

    void setCollectPushEnable(int i);

    void setIMOfflinePushValue(boolean z);

    BaseResponse setPushSettingItem(String str, int i);

    void setReplaceSeriesCover(int i);

    void setSearchSimilarSwitchValue(Context context, boolean z);

    void setSeriesCoverUserDetected(int i);

    InterfaceC411460Fy1 setSettingChecker();

    BaseResponse setSettings(String str, int i);

    void setSimilarCommoditySwitchValue(Context context, boolean z);

    void setState(boolean z);

    boolean shouldShowDouPlusEntry(User user);

    boolean shouldShowDouPlusHelper(User user);

    boolean shouldShowDouShopEntry(User user);

    boolean shouldShowThemeSettingGuide();

    Dialog showNoticeSettingWhenChangeDialog(Context context);

    Dialog showNoticeSettingWhenChangeDialog(Context context, String str);

    boolean showOrNot();

    void showThemeSettingGuide(FragmentManager fragmentManager, String str);

    DialogFragment showThemeSettingGuideByPopViewManager(FragmentManager fragmentManager, String str);

    void startScrollAnimation(IComponent iComponent, ViewGroup viewGroup, RelativeLayout relativeLayout, boolean z, String str, boolean z2);

    BaseResponse syncSearchMobileSwitchStatus(int i, String str);

    void updateImPushShowDetail(boolean z, View view);

    void updatePushSettingsCache(PushSettings pushSettings);
}
