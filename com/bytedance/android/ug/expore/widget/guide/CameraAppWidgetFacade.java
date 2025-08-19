package com.bytedance.android.ug.expore.widget.guide;

import android.content.Context;
import android.os.BaseBundle;
import android.os.Build;
import android.os.Bundle;
import com.bytedance.android.ug.expore.widget.experiment.CameraAppWidgetSettings;
import com.bytedance.android.ug.expore.widget.experiment.CameraAppWidgetSettingsModel;
import com.bytedance.android.ug.expore.widget.tool.CameraAppWidgetKeva;
import com.bytedance.common.utility.DeviceUtils;
import com.bytedance.ies.abmock.ABManager;
import com.example.ug.explore.api.widget.AppWidgetKey;
import com.example.ug.explore.api.widget.utils.AppWidgetMappingsUtil;
import com.example.ug.explore.api.widget.utils.AppWidgetUtils;
import com.example.ug.explore.api.widget.utils.InstallStatusUtil;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.outside.IAvOutsideAbService;
import com.ss.android.ugc.aweme.services.outside.IAvOutsideSettingService;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class CameraAppWidgetFacade {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(56));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(57));

    public static IAvOutsideAbService LIZIZ() {
        return (IAvOutsideAbService) LIZ.getValue();
    }

    public static boolean LIZ(AppWidgetKey appWidgetKey, Context context, Object obj) {
        boolean z;
        Intrinsics.checkNotNullParameter(context, "context");
        if (appWidgetKey == null) {
            return false;
        }
        AppWidgetUtils.LIZ.getClass();
        AppWidgetUtils.LIZLLL().getClass();
        if (AppWidgetMappingsUtil.LIZIZ(appWidgetKey) == null) {
            return false;
        }
        AppWidgetUtils.LIZIZ().getClass();
        if (InstallStatusUtil.LJIIIIZZ(appWidgetKey) || !(obj instanceof Bundle)) {
            return false;
        }
        BaseBundle baseBundle = (BaseBundle) obj;
        String string = baseBundle.getString("enter_from");
        String string2 = baseBundle.getString("show_from", "default");
        String string3 = baseBundle.getString("enter_method");
        if (!Intrinsics.areEqual(string, "video_shoot_page") || ABManager.getInstance().getIntValue(true, "camera_app_widget_pop_page", 31744, 0) != 1) {
            if (ABManager.getInstance().getIntValue(true, "camera_app_widget_pop_page", 31744, 0) == 2) {
                z = true;
            } else {
                z = false;
            }
            if ((!z || (!Intrinsics.areEqual(string, "video_edit_page") && !Intrinsics.areEqual(string, "homepage_familiar"))) && (!Intrinsics.areEqual(string2, "effect") || ((!LIZIZ().abCameraAppWidgetEffectPathWhereToShowGuide().getAfterSavingToLocalInEditPage() || !Intrinsics.areEqual(string, "video_edit_page") || !Intrinsics.areEqual(string3, "local")) && ((!LIZIZ().abCameraAppWidgetEffectPathWhereToShowGuide().getAfterPublishingInFriendsPage() || !Intrinsics.areEqual(string, "homepage_familiar") || !Intrinsics.areEqual(string3, "publish")) && ((!LIZIZ().abCameraAppWidgetEffectPathWhereToShowGuide().getAfterFollowingEffectCreator() || !Intrinsics.areEqual(string3, "follow") || (!Intrinsics.areEqual(string, "prop_page") && !Intrinsics.areEqual(string, "others_homepage") && !Intrinsics.areEqual(string, "homepage_hot") && !Intrinsics.areEqual(string, "message_fans"))) && ((!LIZIZ().abCameraAppWidgetEffectPathWhereToShowGuide().getAfterAddingEffectToFavorites() || !Intrinsics.areEqual(string3, "collect_effect") || (!Intrinsics.areEqual(string, "video_shoot_page") && !Intrinsics.areEqual(string, "prop_page"))) && (((LIZIZ().abCameraAppWidgetEffectPathWhereToShowGuide().getAfterTryingEffectsSpecifiedCount() == null && LIZIZ().abCameraAppWidgetEffectPathWhereToShowGuide().getAfterTryingEffectsSpecifiedSeconds() == null) || !Intrinsics.areEqual(string, "video_shoot_page") || !Intrinsics.areEqual(string3, "try_effect")) && (LIZIZ().abCameraAppWidgetEffectPathWhereToShowGuide().getAfterEnteringEffectDetailsPageSpecifiedSeconds() == null || !Intrinsics.areEqual(string, "prop_page") || !Intrinsics.areEqual(string3, "enter_effect_details"))))))))) {
                return false;
            }
        }
        if (Intrinsics.areEqual(string, "video_shoot_page") && !IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).abilityService().cameraService().isRecordPermissionAllow(context)) {
            return false;
        }
        if (baseBundle.getBoolean("is_from_self", false)) {
            return true;
        }
        if (Intrinsics.areEqual(string2, "effect")) {
            if (ComplianceServiceProvider.teenModeService().isTeenModeON()) {
                return false;
            }
            if (CameraAppWidgetKeva.LIZJ().getLong("camera_widget_effect_path_show_last_time", 0L) != 0) {
                if (TimeUnit.MILLISECONDS.toDays(System.currentTimeMillis() - CameraAppWidgetKeva.LIZJ().getLong("camera_widget_effect_path_show_last_time", 0L)) < ((IAvOutsideSettingService) LIZIZ.getValue()).cameraAppWidgetEffectPathGuideFrequency().getIntervalDays()) {
                    return false;
                }
            }
            if (CameraAppWidgetKeva.LIZJ().getInt("camera_widget_effect_path_show_count", 0) >= ((IAvOutsideSettingService) LIZIZ.getValue()).cameraAppWidgetEffectPathGuideFrequency().getMaxCount()) {
                return false;
            }
        } else {
            if (CameraAppWidgetKeva.LIZJ().getLong("camera_widget_show_last_time", 0L) != 0) {
                long days = TimeUnit.MILLISECONDS.toDays(System.currentTimeMillis() - CameraAppWidgetKeva.LIZJ().getLong("camera_widget_show_last_time", 0L));
                CameraAppWidgetSettingsModel cameraAppWidgetSettingsModel = (CameraAppWidgetSettingsModel) CameraAppWidgetSettings.LIZIZ.getValue();
                if (cameraAppWidgetSettingsModel == null) {
                    cameraAppWidgetSettingsModel = CameraAppWidgetSettings.LIZ;
                }
                if (days < cameraAppWidgetSettingsModel.getPopupIntervalDays()) {
                    return false;
                }
            }
            int iLIZ = CameraAppWidgetKeva.LIZ();
            CameraAppWidgetSettingsModel cameraAppWidgetSettingsModel2 = (CameraAppWidgetSettingsModel) CameraAppWidgetSettings.LIZIZ.getValue();
            if (cameraAppWidgetSettingsModel2 == null) {
                cameraAppWidgetSettingsModel2 = CameraAppWidgetSettings.LIZ;
            }
            if (iLIZ >= cameraAppWidgetSettingsModel2.getWidgetMaxPopCount()) {
                return false;
            }
        }
        if ((!DeviceUtils.isEmui() || Build.VERSION.SDK_INT < 26) && (!DeviceUtils.isOppo() || Build.VERSION.SDK_INT < 29)) {
            return false;
        }
        return true;
    }
}
