package com.ss.android.ugc.aweme.setting.services;

import X.C0G80;
import X.C0W50;
import X.C0W5K;
import X.C0W5M;
import X.C0W68;
import X.C0W6B;
import X.C0W6E;
import X.C0W6I;
import X.C0W6M;
import X.C0W6N;
import X.C0XSN;
import X.C1465105he;
import X.C2244551CmQ;
import X.C236200ov;
import X.InterfaceC411460Fy1;
import X.InterfaceC820910W2c;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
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
import com.ss.android.ugc.aweme.exifpermission.ExifPermissionSettingManager;
import com.ss.android.ugc.aweme.lab.IDouLabService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.setting.IPushFollowerCommentUtils;
import com.ss.android.ugc.aweme.setting.ISettingControlItemDialog;
import com.ss.android.ugc.aweme.setting.ItemData;
import com.ss.android.ugc.aweme.setting.param.DiggControlParam;
import com.ss.android.ugc.aweme.setting.serverpush.model.ChatPermission;
import com.ss.android.ugc.aweme.setting.serverpush.model.PushSettings;
import com.ss.android.ugc.aweme.setting.theme.guide.LightThemeGuideDialogFragment;
import com.ss.android.ugc.playerkit.model.EffectInfo;
import io.reactivex.Observable;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public abstract class BaseSettingServiceImpl implements ISettingService {
    @Override // com.ss.android.ugc.aweme.setting.services.ISettingService
    public abstract /* synthetic */ void cachePushSettings(PushSettings pushSettings);

    @Override // com.ss.android.ugc.aweme.setting.services.ISettingService
    public abstract /* synthetic */ boolean canReadClipBoard();

    @Override // com.ss.android.ugc.aweme.setting.services.ISettingService
    public abstract /* synthetic */ void changeAlbumScanPermissionSettingTo(boolean z);

    @Override // com.ss.android.ugc.aweme.setting.services.ISettingService
    public abstract /* synthetic */ Observable<BaseResponse> changeExifPermissionSettingTo(boolean z);

    @Override // com.ss.android.ugc.aweme.setting.services.ISettingService
    public abstract /* synthetic */ boolean clipboardCloseDisplay();

    @Override // com.ss.android.ugc.aweme.setting.services.ISettingService
    public abstract /* synthetic */ boolean clipboardNoDisplay();

    @Override // com.ss.android.ugc.aweme.setting.services.ISettingService
    public abstract /* synthetic */ boolean clipboardOpenDisplay();

    @Override // com.ss.android.ugc.aweme.setting.services.ISettingService
    public abstract /* synthetic */ ISettingControlItemDialog createSettingControlItemDialog(Activity activity, int i, List<ItemData> list, Integer num, DiggControlParam diggControlParam, String str);

    @Override // com.ss.android.ugc.aweme.setting.services.ISettingService
    public abstract /* synthetic */ PushSettings fetchUserSettings();

    @Override // com.ss.android.ugc.aweme.setting.services.ISettingService
    public abstract /* synthetic */ C0XSN getActivityRouterUtils();

    @Override // com.ss.android.ugc.aweme.setting.services.ISettingService
    public abstract /* synthetic */ boolean getAlbumScanPermissionEnable();

    @Override // com.ss.android.ugc.aweme.setting.services.ISettingService
    public abstract /* synthetic */ int getCollectPushEnable();

    @Override // com.ss.android.ugc.aweme.setting.services.ISettingService
    public abstract /* synthetic */ EffectInfo getColorEffectSettings();

    @Override // com.ss.android.ugc.aweme.setting.services.ISettingService
    public abstract /* synthetic */ int getCommentFollowThemeType();

    @Override // com.ss.android.ugc.aweme.setting.services.ISettingService
    public abstract /* synthetic */ String getCommunityGuidelinesSchema();

    @Override // com.ss.android.ugc.aweme.setting.services.ISettingService
    public abstract /* synthetic */ Class<? extends Activity> getDiskManagerClass();

    public abstract /* synthetic */ IDouLabHelper getDouLabHelper();

    @Override // com.ss.android.ugc.aweme.setting.services.ISettingService
    public abstract /* synthetic */ IDouLabService getDouLabService();

    @Override // com.ss.android.ugc.aweme.setting.services.ISettingService
    public abstract /* synthetic */ Intent getDouYinSettingNewVersionActivityIntent(FragmentActivity fragmentActivity);

    @Override // com.ss.android.ugc.aweme.setting.services.ISettingService
    public abstract /* synthetic */ BottomSheetDialogFragment getEnableImGuideBottomSheet(ChatPermission chatPermission);

    @Override // com.ss.android.ugc.aweme.setting.services.ISettingService
    public abstract /* synthetic */ String getFavoriteSettingText(Context context);

    @Override // com.ss.android.ugc.aweme.setting.services.ISettingService
    public abstract /* synthetic */ String getFavoriteSettingTitle(Context context);

    @Override // com.ss.android.ugc.aweme.setting.services.ISettingService
    public abstract /* synthetic */ String getHasHelpDeskEntranceSettingsUrl();

    public abstract /* synthetic */ C0W6E getHighlightItemManager();

    @Override // com.ss.android.ugc.aweme.setting.services.ISettingService
    public abstract /* synthetic */ boolean getIMOfflinePushCheckStatus();

    public abstract /* synthetic */ String getListenAwemeTitle();

    @Override // com.ss.android.ugc.aweme.setting.services.ISettingService
    public abstract /* synthetic */ InterfaceC820910W2c getLoadingController();

    @Override // com.ss.android.ugc.aweme.setting.services.ISettingService
    public abstract /* synthetic */ Dialog getLoadingStatusDialog(Context context);

    @Override // com.ss.android.ugc.aweme.setting.services.ISettingService
    public abstract /* synthetic */ IPushFollowerCommentUtils getPushFollowerCommentUtils();

    @Override // com.ss.android.ugc.aweme.setting.services.ISettingService
    public abstract /* synthetic */ PushSettings getPushSettingsCache();

    @Override // com.ss.android.ugc.aweme.setting.services.ISettingService
    public abstract /* synthetic */ IPushSettingManager getPushSettingsManager();

    @Override // com.ss.android.ugc.aweme.setting.services.ISettingService
    public abstract /* synthetic */ void getQuickTeenSettingValue();

    public abstract /* synthetic */ int getReplaceSeriesCover();

    @Override // com.ss.android.ugc.aweme.setting.services.ISettingService
    public abstract /* synthetic */ List<IInterceptor> getRouterInterceptors();

    @Override // com.ss.android.ugc.aweme.setting.services.ISettingService
    public abstract /* synthetic */ int getSearchSimilarSwitchStatus();

    public abstract /* synthetic */ int getSeriesCoverUserDetected();

    @Override // com.ss.android.ugc.aweme.setting.services.ISettingService
    public abstract /* synthetic */ BottomSheetDialog getSettingControlItemDialog(Activity activity, int i, Integer num, DiggControlParam diggControlParam, String str);

    @Override // com.ss.android.ugc.aweme.setting.services.ISettingService
    public abstract /* synthetic */ void getSettingValue(Function1<? super C1465105he, Void> function1);

    public abstract /* synthetic */ int getSimilarCommoditySwitchValue();

    @Override // com.ss.android.ugc.aweme.setting.services.ISettingService
    public abstract /* synthetic */ int getThemeSwitchShowValue();

    public abstract /* synthetic */ boolean getUseCreatorCenterExperimentValue();

    @Override // com.ss.android.ugc.aweme.setting.services.ISettingService
    public abstract /* synthetic */ String getUserInfoStr();

    @Override // com.ss.android.ugc.aweme.setting.services.ISettingService
    public abstract /* synthetic */ IVerifyActionManager getVerifyActionManager();

    @Override // com.ss.android.ugc.aweme.setting.services.ISettingService
    public abstract /* synthetic */ boolean handleOuterTestScheme(Context context, Uri uri);

    @Override // com.ss.android.ugc.aweme.setting.services.ISettingService
    public abstract /* synthetic */ boolean hasFrequentlyVisitedPermission();

    @Override // com.ss.android.ugc.aweme.setting.services.ISettingService
    public abstract /* synthetic */ boolean hasImageCommentSavedPermission();

    @Override // com.ss.android.ugc.aweme.setting.services.ISettingService
    public abstract /* synthetic */ boolean hasViewHistoryPermission();

    @Override // com.ss.android.ugc.aweme.setting.services.ISettingService
    public abstract /* synthetic */ boolean hasViewLiveHistoryPermission();

    public abstract /* synthetic */ boolean isAdvertisingCenterOpen();

    public abstract /* synthetic */ boolean isEnableShowHotSoonLogo();

    @Override // com.ss.android.ugc.aweme.setting.services.ISettingService
    public abstract /* synthetic */ boolean isIMOfflinePushOpen();

    public abstract /* synthetic */ boolean isListenAwemeInProfileSettingsAbEnable();

    @Override // com.ss.android.ugc.aweme.setting.services.ISettingService
    public abstract /* synthetic */ boolean isLoginAuthLoadingDialog(Dialog dialog);

    @Override // com.ss.android.ugc.aweme.setting.services.ISettingService
    public abstract /* synthetic */ boolean isNotificationEnabled(Context context);

    @Override // com.ss.android.ugc.aweme.setting.services.ISettingService
    public abstract /* synthetic */ boolean isQuickTeenDialogOpen();

    @Override // com.ss.android.ugc.aweme.setting.services.ISettingService
    public abstract /* synthetic */ boolean isUserWithPlayHistory();

    @Override // com.ss.android.ugc.aweme.setting.services.ISettingService
    public abstract /* synthetic */ void landingFromSearch(IComponent iComponent, FrameLayout frameLayout, Intent intent);

    @Override // com.ss.android.ugc.aweme.setting.services.ISettingService
    public abstract /* synthetic */ void mobImPushDetailEvent(String str, boolean z);

    @Override // com.ss.android.ugc.aweme.setting.services.ISettingService
    public abstract /* synthetic */ void openDouPlus(Context context);

    @Override // com.ss.android.ugc.aweme.setting.services.ISettingService
    public abstract /* synthetic */ void openShareBackFlowSettingDialog(String str);

    public abstract /* synthetic */ void openVideoHistoryNew(Context context);

    @Override // com.ss.android.ugc.aweme.setting.services.ISettingService
    public abstract /* synthetic */ boolean openVideoHistoryNewPopWindow(Context context);

    @Override // com.ss.android.ugc.aweme.setting.services.ISettingService
    public abstract /* synthetic */ void sendLikeVideoControlMobEvent(int i, int i2, String str);

    @Override // com.ss.android.ugc.aweme.setting.services.ISettingService
    public abstract /* synthetic */ void setCollectPushEnable(int i);

    @Override // com.ss.android.ugc.aweme.setting.services.ISettingService
    public abstract /* synthetic */ void setIMOfflinePushValue(boolean z);

    @Override // com.ss.android.ugc.aweme.setting.services.ISettingService
    public abstract /* synthetic */ BaseResponse setPushSettingItem(String str, int i);

    @Override // com.ss.android.ugc.aweme.setting.services.ISettingService
    public abstract /* synthetic */ void setReplaceSeriesCover(int i);

    @Override // com.ss.android.ugc.aweme.setting.services.ISettingService
    public abstract /* synthetic */ void setSearchSimilarSwitchValue(Context context, boolean z);

    @Override // com.ss.android.ugc.aweme.setting.services.ISettingService
    public abstract /* synthetic */ void setSeriesCoverUserDetected(int i);

    @Override // com.ss.android.ugc.aweme.setting.services.ISettingService
    public abstract /* synthetic */ InterfaceC411460Fy1 setSettingChecker();

    @Override // com.ss.android.ugc.aweme.setting.services.ISettingService
    public abstract /* synthetic */ BaseResponse setSettings(String str, int i);

    @Override // com.ss.android.ugc.aweme.setting.services.ISettingService
    public abstract /* synthetic */ void setSimilarCommoditySwitchValue(Context context, boolean z);

    @Override // com.ss.android.ugc.aweme.setting.services.ISettingService
    public abstract /* synthetic */ void setState(boolean z);

    @Override // com.ss.android.ugc.aweme.setting.services.ISettingService
    public abstract /* synthetic */ boolean shouldShowDouPlusEntry(User user);

    @Override // com.ss.android.ugc.aweme.setting.services.ISettingService
    public abstract /* synthetic */ boolean shouldShowDouPlusHelper(User user);

    @Override // com.ss.android.ugc.aweme.setting.services.ISettingService
    public abstract /* synthetic */ boolean shouldShowDouShopEntry(User user);

    @Override // com.ss.android.ugc.aweme.setting.services.ISettingService
    public boolean shouldShowThemeSettingGuide() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.setting.services.ISettingService
    public abstract /* synthetic */ Dialog showNoticeSettingWhenChangeDialog(Context context);

    @Override // com.ss.android.ugc.aweme.setting.services.ISettingService
    public abstract /* synthetic */ Dialog showNoticeSettingWhenChangeDialog(Context context, String str);

    @Override // com.ss.android.ugc.aweme.setting.services.ISettingService
    public abstract /* synthetic */ boolean showOrNot();

    @Override // com.ss.android.ugc.aweme.setting.services.ISettingService
    public DialogFragment showThemeSettingGuideByPopViewManager(FragmentManager fragmentManager, String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.setting.services.ISettingService
    public abstract /* synthetic */ void startScrollAnimation(IComponent iComponent, ViewGroup viewGroup, RelativeLayout relativeLayout, boolean z, String str, boolean z2);

    @Override // com.ss.android.ugc.aweme.setting.services.ISettingService
    public abstract /* synthetic */ BaseResponse syncSearchMobileSwitchStatus(int i, String str);

    @Override // com.ss.android.ugc.aweme.setting.services.ISettingService
    public abstract /* synthetic */ void updateImPushShowDetail(boolean z, View view);

    @Override // com.ss.android.ugc.aweme.setting.services.ISettingService
    public abstract /* synthetic */ void updatePushSettingsCache(PushSettings pushSettings);

    public boolean needShowOuterTestPointOnProfilePage() {
        boolean z = C236200ov.LIZ;
        return C236200ov.LIZ;
    }

    public C2244551CmQ<C0G80<BaseResponse>, C0W6B> providePrivateSettingChangePresenter() {
        return new C0W68();
    }

    @Override // com.ss.android.ugc.aweme.setting.services.ISettingService
    public C2244551CmQ<C0G80<BaseResponse>, C0W6B> providePushSettingChangePresenter() {
        return new C0W6I();
    }

    @Override // com.ss.android.ugc.aweme.setting.services.ISettingService
    public C2244551CmQ<C0G80<PushSettings>, C0W5M> providePushSettingFetchPresenter() {
        return new C0W5K();
    }

    @Override // com.ss.android.ugc.aweme.setting.services.ISettingService
    public C2244551CmQ<C0G80<BaseResponse>, C0W6N> provideShieldPresenter() {
        return new C0W6M();
    }

    @Override // com.ss.android.ugc.aweme.setting.services.ISettingService
    public boolean isExifPermissionSwitchOn() {
        if (ExifPermissionSettingManager.LIZIZ().getInt("disable_post_item_location", 0) != 0) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.setting.services.ISettingService
    public void showThemeSettingGuide(FragmentManager fragmentManager, String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        if (fragmentManager != null) {
            LightThemeGuideDialogFragment lightThemeGuideDialogFragment = new LightThemeGuideDialogFragment();
            lightThemeGuideDialogFragment.setArguments(new Bundle());
            Bundle arguments = lightThemeGuideDialogFragment.getArguments();
            if (arguments != null) {
                arguments.putString("enter_from", enterFrom);
            }
            lightThemeGuideDialogFragment.show(fragmentManager, "theme_setting");
        }
    }

    @Override // com.ss.android.ugc.aweme.setting.services.ISettingService
    public void mobPushEvent(String tag, boolean z, String enterFrom) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        C0W50.LIZLLL(tag, z, enterFrom);
    }
}
