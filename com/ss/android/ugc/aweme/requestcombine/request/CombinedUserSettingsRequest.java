package com.ss.android.ugc.aweme.requestcombine.request;

import X.AbstractC1294860jgv;
import X.C0W60;
import X.C2397141Ilx;
import X.C2397761Imx;
import X.C461700Hwr;
import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.familiar.service.FamiliarTabService;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.NotificationManager;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.service.INotificationManager;
import com.ss.android.ugc.aweme.im.service.service.IExternalInnerPushService;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.LegoRequest;
import com.ss.android.ugc.aweme.requestcombine.model.BaseCombineMode;
import com.ss.android.ugc.aweme.requestcombine.model.SettingCombineDataModel;
import com.ss.android.ugc.aweme.requestcombine.model.SettingCombineModel;
import com.ss.android.ugc.aweme.requestcombine.model.UserSettingCombineModel;
import com.ss.android.ugc.aweme.requesttask.normal.FetchUserSettingRequest;
import com.ss.android.ugc.aweme.setting.UserSettingsDowngradeException;
import com.ss.android.ugc.aweme.setting.serverpush.model.PushSettings;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class CombinedUserSettingsRequest extends AbstractC1294860jgv {
    public BaseCombineMode LIZ;

    @Override // X.AbstractC1294860jgv
    public final BaseCombineMode LIZLLL() {
        return this.LIZ;
    }

    @Override // X.AbstractC1294860jgv
    public final String LIZIZ() {
        if (AccountProxyService.userService().isLogin()) {
            return "/aweme/v1/user/settings/";
        }
        return null;
    }

    @Override // X.AbstractC1294860jgv
    public final void LJ(Lego.RequestTransaction transaction) {
        Intrinsics.checkNotNullParameter(transaction, "transaction");
        transaction.addRequest((LegoRequest) new FetchUserSettingRequest());
    }

    @Override // X.AbstractC1294860jgv
    public final Map<String, String> LIZJ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        HashMap map = new HashMap();
        map.put("is_fetch_frequency_control", ProfileManager.VERSION);
        map.put("use_new_push_settings", ProfileManager.VERSION);
        return map;
    }

    @Override // X.AbstractC1294860jgv
    public final SettingCombineModel LJI(SettingCombineModel settingModel) {
        UserSettingCombineModel userSettingCombineModel;
        Intrinsics.checkNotNullParameter(settingModel, "settingModel");
        if (!C461700Hwr.LIZJ()) {
            return settingModel;
        }
        SettingCombineDataModel data = settingModel.getData();
        if (data != null) {
            userSettingCombineModel = data.getUserSettingCombineModel();
        } else {
            userSettingCombineModel = null;
        }
        return new SettingCombineModel(new SettingCombineDataModel(null, null, userSettingCombineModel, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null));
    }

    @Override // X.AbstractC1294860jgv
    public final boolean LJFF(SettingCombineModel settingCombineModel) {
        UserSettingCombineModel userSettingCombineModel;
        boolean z;
        int iLLJJL;
        SettingCombineDataModel data;
        if (settingCombineModel != null && (data = settingCombineModel.getData()) != null) {
            userSettingCombineModel = data.getUserSettingCombineModel();
        } else {
            userSettingCombineModel = null;
        }
        if (userSettingCombineModel != null) {
            PushSettings userSetting = userSettingCombineModel.getUserSetting();
            if (userSetting != null && userSetting.status_code == 0) {
                this.LIZ = userSettingCombineModel;
                if (userSettingCombineModel != null) {
                    if (userSettingCombineModel.getHttpCode() == 200) {
                        PushSettings pushSettings = userSettingCombineModel.getUserSetting();
                        Intrinsics.checkNotNullParameter(pushSettings, "pushSettings");
                        if (AccountProxyService.userService().isLogin()) {
                            C2397761Imx c2397761Imx = C2397761Imx.LIZIZ;
                            c2397761Imx.getPushSettingsManager().onSuccess(pushSettings);
                            c2397761Imx.cachePushSettings(pushSettings);
                            IMProxy.get().getMessageService().LIZLLL();
                            INotificationManager iNotificationManagerLIZ = NotificationManager.LIZ();
                            iNotificationManagerLIZ.LJIJ(Integer.valueOf(pushSettings.LLJL()));
                            iNotificationManagerLIZ.LJJI(pushSettings.LLJLLL());
                            IExternalInnerPushService innerPushService = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getInnerPushService();
                            if (pushSettings.LLJL() == 1) {
                                z = true;
                            } else {
                                z = false;
                            }
                            innerPushService.LJIJJLI(z);
                            PlatformAbility.LIZIZ.getSettings().LJIILIIL(pushSettings, "coldLaunch");
                            ((C0W60) ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getTickleService()).LIZ(pushSettings, "UserSettingRequest");
                            ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getMiscService().setFrequencyControlSettings(pushSettings.w6);
                            INotificationManager iNotificationManagerLIZ2 = NotificationManager.LIZ();
                            if (pushSettings.q() > 1) {
                                iLLJJL = 0;
                            } else {
                                iLLJJL = pushSettings.LLJJL();
                            }
                            iNotificationManagerLIZ2.LJJIJIIJI(Integer.valueOf(iLLJJL));
                            NotificationManager.LIZ().LJIIJJI(Integer.valueOf(pushSettings.LLLLLZ()));
                            NotificationManager.LIZ().LJJJJIZL(Integer.valueOf(pushSettings.LLJJ()));
                            C2397141Ilx.LIZIZ.LJJIII().LJII(pushSettings.LLJILJIL());
                            FamiliarTabService.INSTANCE.dotService().LJIL(Integer.valueOf(pushSettings.LLILZIL()));
                        }
                    }
                    if (userSettingCombineModel.getHttpCode() == 200) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
            PushSettings userSetting2 = userSettingCombineModel.getUserSetting();
            if (userSetting2 != null && userSetting2.status_code == 3002255) {
                C2397761Imx.LIZIZ.getPushSettingsManager().onFailed(new UserSettingsDowngradeException("the user/settings interface has been downgraded"));
                return true;
            }
        }
        return false;
    }
}
