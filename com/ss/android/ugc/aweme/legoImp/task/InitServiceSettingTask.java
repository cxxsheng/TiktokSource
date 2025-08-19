package com.ss.android.ugc.aweme.legoImp.task;

import X.C1027220cjF;
import X.C1259360ilf;
import X.C1IMO;
import X.C2319031FjG;
import X.C803780VYf;
import X.C818910Vxe;
import X.InterfaceC802610VTs;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.concurrent.ThreadPlus;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.ttsetting.FetchTTSettingTask;
import com.bytedance.ies.ugc.aweme.ttsetting.TTSettingDataManager;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.SharePrefCacheItem;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.aweme_luckydog_api.ILuckyDogServiceProvider;
import com.ss.android.ugc.aweme.aweme_luckydog_impl.LuckyDogServiceProviderImpl;
import com.ss.android.ugc.aweme.goldbooster.GoldBoosterDowngradeImpl;
import com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.projectscreen_api.init.CastSettingsManager;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.SettingMainServiceImpl;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public final class InitServiceSettingTask extends BaseInitServiceSettingTask {
    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final WorkType type() {
        return WorkType.BACKGROUND;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final void run(Context context) {
        long longValue;
        Intrinsics.checkNotNullParameter(context, "context");
        Lego.TaskTransaction taskTransaction = Lego.INSTANCE.taskTransaction();
        String API_URL_PREFIX_SI = Api.LIZIZ;
        Intrinsics.checkNotNullExpressionValue(API_URL_PREFIX_SI, "API_URL_PREFIX_SI");
        if (C2319031FjG.LIZLLL()) {
            longValue = ImSdkSlowDbOpCostLimitSettings.DEFAULT;
        } else {
            longValue = ABManager.getInstance().getLongValue(true, "fetch_tt_setting_delay_time", 31744, 0L);
        }
        taskTransaction.addTask((LegoTask) new FetchTTSettingTask(API_URL_PREFIX_SI, longValue));
        taskTransaction.commit();
        TTSettingDataManager.INSTANCE.getClass();
        TTSettingDataManager.LIZ().isEmpty();
    }

    public final void LIZ(final JSONObject jSONObject) {
        if (jSONObject != null) {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("aweme_uniqueid_settings");
            SettingMainServiceImpl.createSettingMainServicebyMonsterPlugin(false).saveVerifyAction(jSONObject.optJSONObject("user_badge_click_settings"));
            IExternalService.Companion.tryInitialize(new ALambdaS896S0100000_12(jSONObject.optJSONObject("aweme_music_ailab"), 505));
            if (jSONObjectOptJSONObject != null) {
                boolean z = true;
                if (jSONObjectOptJSONObject.optInt("enable_push_deduplication", 1) <= 0) {
                    z = false;
                }
                C1259360ilf.LIZ = z;
            }
            C1IMO c1imo = C818910Vxe.LIZ;
            if (c1imo.LJIL == null) {
                c1imo.LJIL = new SharePrefCacheItem<>("teens_mode_alert_count", 0);
            }
            c1imo.LJIL.LIZLLL(Integer.valueOf(jSONObject.optInt("teens_mode_alert_count")), false);
            if (c1imo.LJJ == null) {
                c1imo.LJJ = new SharePrefCacheItem<>("teens_mode_match_alert_switch", Boolean.TRUE);
            }
            c1imo.LJJ.LIZLLL(Boolean.valueOf(jSONObject.optBoolean("teens_mode_match_alert_switch")), false);
            if (c1imo.LJJIIJ == null) {
                c1imo.LJJIIJ = new SharePrefCacheItem<>("minor_protection_third_edition_switch", Boolean.FALSE);
            }
            c1imo.LJJIIJ.LIZLLL(Boolean.valueOf(jSONObject.optBoolean("minor_protection_third_edition_switch")), false);
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("aweme_live_podcast");
            if (jSONObjectOptJSONObject2 != null) {
                jSONObjectOptJSONObject2.optBoolean("can_be_obs_live_podcast");
            }
            C1027220cjF.LIZIZ().parseCommerceSetting(jSONObject);
            SettingMainServiceImpl.createSettingMainServicebyMonsterPlugin(false).ugDataUpdateSettings(jSONObject);
            InterfaceC802610VTs interfaceC802610VTsLJIIIIZZ = C803780VYf.LJIIIIZZ(AppContextManager.INSTANCE.getApplicationContext());
            if (interfaceC802610VTsLJIIIIZZ != null) {
                ((C803780VYf) interfaceC802610VTsLJIIIIZZ).LJIIIZ(jSONObject);
            }
            IGoldBoosterService iGoldBoosterServiceLIZ = GoldBoosterDowngradeImpl.LIZ();
            if (iGoldBoosterServiceLIZ != null) {
                iGoldBoosterServiceLIZ.updateAppSettings(jSONObject);
            }
            ILuckyDogServiceProvider iLuckyDogServiceProviderLJIILJJIL = LuckyDogServiceProviderImpl.LJIILJJIL();
            if (iLuckyDogServiceProviderLJIILJJIL != null) {
                iLuckyDogServiceProviderLJIILJJIL.updateAppSettings(jSONObject);
            }
            JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("sdk_key_novel_channel");
            if (jSONObjectOptJSONObject3 != null) {
                Keva.getRepo("novel_settings").storeString("sdk_key_novel_channel", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject3));
            }
            String str = CastSettingsManager.LIZ;
            ThreadPlus.submitRunnable(new Runnable() { // from class: X.0fw0
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        JSONObject jSONObjectOptJSONObject4 = jSONObject.optJSONObject("sdk_key_ott_cast_sdk");
                        if (jSONObjectOptJSONObject4 != null) {
                            String str2 = CastSettingsManager.LIZ;
                            if (CastSettingsManager.LIZJ.compareAndSet(false, true)) {
                                CastSettingsManager.LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject4);
                                CastSettingsManager.LIZLLL.edit().putString("sdk_key_ott_cast_sdk", CastSettingsManager.LIZ).apply();
                            }
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pro11.ini.CastSettingsManager$updateSettings$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
    }
}
