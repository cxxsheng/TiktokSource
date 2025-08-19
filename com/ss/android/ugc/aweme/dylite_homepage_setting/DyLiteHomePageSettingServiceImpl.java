package com.ss.android.ugc.aweme.dylite_homepage_setting;

import X.C1144030fle;
import X.C18F3;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import androidx.core.content.ContextCompat;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.dylite_homepage_setting.net.LuckyBagPopupNetHelper;
import com.ss.android.ugc.aweme.dylite_homepage_setting.net.LuckyBagPositionNetHelper;
import com.ss.android.ugc.aweme.homepage_lite.IHomePageDLiteTabService;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import io.reactivex.disposables.Disposable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class DyLiteHomePageSettingServiceImpl implements IDyliteHomePageSettingService {
    @Override // com.ss.android.ugc.aweme.dylite_homepage_setting.IDyliteHomePageSettingService
    public void notifySettingButtonClick() {
        TrackerAttributionWrapper.mobClickHelperOnEventV3("dylite_homepage_setting_button_click", EventMapBuilder.newBuilder().builder(), "com.ss.android.ugc.aweme.dylite_homepage_setting.mob.SettingTechMobHelper", "com.ss.android.ugc.aweme.dylite_homepage_setting.mob.SettingTechMobHelper", "mobDyliteHomepageSettingButtonClick", "()V", "0");
    }

    public void notifySettingDetailBottomClick() {
        TrackerAttributionWrapper.mobClickHelperOnEventV3("dylite_homepage_setting_detail_bottom_click", EventMapBuilder.newBuilder().builder(), "com.ss.android.ugc.aweme.dylite_homepage_setting.mob.SettingTechMobHelper", "com.ss.android.ugc.aweme.dylite_homepage_setting.mob.SettingTechMobHelper", "mobDyliteHomepageSettingDetailBottomClick", "()V", "0");
    }

    public void notifySettingDetailDialogShow() {
        TrackerAttributionWrapper.mobClickHelperOnEventV3("dylite_homepage_setting_detail_dialog_show", EventMapBuilder.newBuilder().builder(), "com.ss.android.ugc.aweme.dylite_homepage_setting.mob.SettingTechMobHelper", "com.ss.android.ugc.aweme.dylite_homepage_setting.mob.SettingTechMobHelper", "mobDyliteHomepageSettingDetailDialogShow", "()V", "0");
    }

    public void notifySettingDetailTopRightClick() {
        TrackerAttributionWrapper.mobClickHelperOnEventV3("dylite_homepage_setting_detail_top_right_click", EventMapBuilder.newBuilder().builder(), "com.ss.android.ugc.aweme.dylite_homepage_setting.mob.SettingTechMobHelper", "com.ss.android.ugc.aweme.dylite_homepage_setting.mob.SettingTechMobHelper", "mobDyliteHomepageSettingDetailTopRightClick", "()V", "0");
    }

    @Override // com.ss.android.ugc.aweme.dylite_homepage_setting.IDyliteHomePageSettingService
    public boolean isOpen() {
        if (ABManager.getInstance().getIntValue(false, "dylite_homepage_setting_switch_exp", 31744, 0) <= 0 || LargeFontModeService.LIZ().isElderModeEnable()) {
            return false;
        }
        IHomePageDLiteTabService iHomePageDLiteTabService = C1144030fle.LIZ;
        boolean zIsLuckyBagBottomEntrance = iHomePageDLiteTabService.isLuckyBagBottomEntrance();
        boolean zIsCameraRightFirstEntrance = iHomePageDLiteTabService.isCameraRightFirstEntrance();
        if (!zIsLuckyBagBottomEntrance || !zIsCameraRightFirstEntrance) {
            boolean zIsLuckyBagRightFirstEntrance = iHomePageDLiteTabService.isLuckyBagRightFirstEntrance();
            if (!iHomePageDLiteTabService.isCameraBottomEntrance() || !zIsLuckyBagRightFirstEntrance) {
                return false;
            }
        }
        if (IPadCommonServiceDelegate.INSTANCE.isPad()) {
            return false;
        }
        return true;
    }

    public Drawable getLuckyBagBottomPreviewDrawable(Context context) {
        if (context == null) {
            return null;
        }
        return ContextCompat.getDrawable(context, R.drawable.__res_0x7f081876);
    }

    public Drawable getLuckyBagTopRightPreviewDrawable(Context context) {
        if (context == null) {
            return null;
        }
        return ContextCompat.getDrawable(context, R.drawable.__res_0x7f081877);
    }

    @Override // com.ss.android.ugc.aweme.dylite_homepage_setting.IDyliteHomePageSettingService
    public void openDyliteHomePageSetting(Context context) {
        if (context == null) {
            return;
        }
        SmartRouter.buildRoute(context, "//dylite/homepage_setting").open();
    }

    public void notifySettingDetailDialogDismiss(String position) {
        Intrinsics.checkNotNullParameter(position, "position");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("position", position);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("dylite_homepage_setting_detail_dialog_dismiss", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.dylite_homepage_setting.mob.SettingTechMobHelper", "com.ss.android.ugc.aweme.dylite_homepage_setting.mob.SettingTechMobHelper", "mobDyliteHomepageSettingDetailDialogDismiss", "(Ljava/lang/String;)V", "0");
    }

    @Override // com.ss.android.ugc.aweme.dylite_homepage_setting.IDyliteHomePageSettingService
    public void notifySettingButtonShow(CommonItemView commonItemView) {
        boolean z;
        if (commonItemView == null) {
            return;
        }
        Rect rect = new Rect();
        commonItemView.getLocalVisibleRect(rect);
        if (rect.top == 0) {
            z = true;
        } else {
            z = false;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("visible_rect", Boolean.valueOf(z));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("dylite_homepage_setting_button_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.dylite_homepage_setting.mob.SettingTechMobHelper", "com.ss.android.ugc.aweme.dylite_homepage_setting.mob.SettingTechMobHelper", "mobDyliteHomepageSettingButtonShow", "(Z)V", "0");
    }

    public void notifySettingDetailShow(String luckyBagPosition) {
        String str;
        Intrinsics.checkNotNullParameter(luckyBagPosition, "luckyBagPosition");
        if (Intrinsics.areEqual(luckyBagPosition, "top_right")) {
            str = "lucky_bag_top_right";
        } else if (Intrinsics.areEqual(luckyBagPosition, "bottom")) {
            str = "lucky_bag_bottom";
        } else {
            str = "";
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("status", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_arrangement_setting", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.dylite_homepage_setting.mob.SettingBizMobHelper", "com.ss.android.ugc.aweme.dylite_homepage_setting.mob.SettingBizMobHelper", "mobEnterArrangementSettingEvent", "(Ljava/lang/String;)V", "0");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("dylite_homepage_setting_detail_show", EventMapBuilder.newBuilder().builder(), "com.ss.android.ugc.aweme.dylite_homepage_setting.mob.SettingTechMobHelper", "com.ss.android.ugc.aweme.dylite_homepage_setting.mob.SettingTechMobHelper", "mobDyliteHomepageSettingDetailShow", "()V", "0");
    }

    @Override // com.ss.android.ugc.aweme.dylite_homepage_setting.IDyliteHomePageSettingService
    public Disposable requestLuckyBagPopup(String luckyBagLoc, Function1<? super C18F3, Unit> onSuccess, Function1<? super String, Unit> onFailed) {
        Intrinsics.checkNotNullParameter(luckyBagLoc, "luckyBagLoc");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFailed, "onFailed");
        return LuckyBagPopupNetHelper.LIZ(luckyBagLoc, onSuccess, onFailed);
    }

    @Override // com.ss.android.ugc.aweme.dylite_homepage_setting.IDyliteHomePageSettingService
    public void notifySettingDialogEditUpload(boolean z, String str, String str2) {
        String str3;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (z) {
            str3 = ProfileManager.VERSION;
        } else {
            str3 = "0";
        }
        eventMapBuilderNewBuilder.appendParam("is_success", str3);
        eventMapBuilderNewBuilder.appendParam("error_code", str);
        eventMapBuilderNewBuilder.appendParam("error_msg", str2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("dylite_homepage_setting_dialog_edit_upload", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.dylite_homepage_setting.mob.SettingTechMobHelper", "com.ss.android.ugc.aweme.dylite_homepage_setting.mob.SettingTechMobHelper", "mobDyliteHomepageSettingDialogEditUpload", "(ZLjava/lang/String;Ljava/lang/String;)V", "0");
    }

    @Override // com.ss.android.ugc.aweme.dylite_homepage_setting.IDyliteHomePageSettingService
    public Disposable uploadLuckyBagPosition(String enterFrom, String luckyBagLoc, Function0<Unit> onSuccess, Function1<? super String, Unit> onFailed) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(luckyBagLoc, "luckyBagLoc");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFailed, "onFailed");
        return LuckyBagPositionNetHelper.LIZ(enterFrom, luckyBagLoc, onSuccess, onFailed);
    }

    public void notifySettingDetailEditUpload(String selectedLuckyBagPosition, boolean z, String str, String str2) {
        String str3;
        String str4;
        Intrinsics.checkNotNullParameter(selectedLuckyBagPosition, "selectedLuckyBagPosition");
        if (Intrinsics.areEqual(selectedLuckyBagPosition, "top_right")) {
            str3 = "lucky_bag_top_right";
        } else if (Intrinsics.areEqual(selectedLuckyBagPosition, "bottom")) {
            str3 = "lucky_bag_bottom";
        } else {
            str3 = "";
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("option", str3);
        eventMapBuilderNewBuilder.appendParam("submit_status", z ? 1 : 0);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("arrangement_setting_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.dylite_homepage_setting.mob.SettingBizMobHelper", "com.ss.android.ugc.aweme.dylite_homepage_setting.mob.SettingBizMobHelper", "mobArrangementSettingClickEvent", "(Ljava/lang/String;Z)V", "0");
        EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
        if (z) {
            str4 = ProfileManager.VERSION;
        } else {
            str4 = "0";
        }
        eventMapBuilderNewBuilder2.appendParam("is_success", str4);
        eventMapBuilderNewBuilder2.appendParam("error_code", str);
        eventMapBuilderNewBuilder2.appendParam("error_msg", str2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("dylite_homepage_setting_detail_edit_upload", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.dylite_homepage_setting.mob.SettingTechMobHelper", "com.ss.android.ugc.aweme.dylite_homepage_setting.mob.SettingTechMobHelper", "mobDyliteHomepageSettingDetailEditUpload", "(ZLjava/lang/String;Ljava/lang/String;)V", "0");
    }
}
