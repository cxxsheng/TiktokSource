package com.ss.android.ugc.aweme.commercialize.utils;

import X.AnonymousClass1197;
import X.AnonymousClass1198;
import X.C0HJD;
import X.C119B;
import X.C119E;
import X.C119M;
import X.C119N;
import X.C119P;
import X.C1GV2;
import X.C1GV7;
import X.C1GV9;
import X.C2336131GPw;
import X.InterfaceC1680140tiL;
import Y.ARunnableS374S0100000_38;
import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.HeaderList;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.QueryMap;
import com.bytedance.retrofit2.http.Url;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.commercialize.feed.FeedRawAdLogServiceImpl;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.commercialize.setting.SmartPhoneABSettings;
import com.ss.android.ugc.aweme.commercialize.setting.SmartPhoneSetting;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.aweme.views.DmtLoadingDialog;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes33.dex */
public final class SmartPhoneSDKHelper {
    public static final String LIZ = C119E.LIZ;

    /* loaded from: classes6.dex */
    public interface SmartPhoneNetworkApi {
        @GET
        Call<String> executeGet(@Url String str, @QueryMap Map<String, String> map);

        @POST
        Call<String> executePost(@Url String str, @HeaderList List<Header> list, @Body JsonObject jsonObject);
    }

    public SmartPhoneSDKHelper() {
        String acSmartPhoneKey;
        String seSmartPhoneKey;
        Object value;
        SmartPhoneSetting smartPhoneSetting;
        Object value2;
        SmartPhoneSetting smartPhoneSetting2;
        C119B.LJFF = AppContextManager.INSTANCE.getApplicationContext();
        C119P c119p = C1GV2.LIZLLL().LIZJ;
        C119M c119m = new C119M() { // from class: X.119I
        };
        c119p.getClass();
        C119B.LIZIZ = c119m;
        C119B.LIZ = new InterfaceC1680140tiL() { // from class: X.0tiK
            @Override // X.InterfaceC1680140tiL
            public final void onEvent(String str, String str2, String str3, String str4, JSONObject jSONObject) throws JSONException {
                FeedRawAdLogServiceImpl.LJLLI().LJJI(AppContextManager.INSTANCE.getApplicationContext(), str4, jSONObject);
                C19818112Zc c19818112ZcLIZJ = AdLogService.LJI().LIZJ(str2, str3, str, null, null, null, Boolean.FALSE, null);
                c19818112ZcLIZJ.LJIIJ(jSONObject);
                c19818112ZcLIZJ.LJIIIZ();
            }
        };
        C119B.LJ = new C2336131GPw();
        C119B.LIZLLL = LIZ;
        C119B.LJI = 5000;
        try {
            value2 = SettingsManager.getInstance().getValue("smart_phone_setting", SmartPhoneSetting.class);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.set.sma27", "gacsmaphok", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        if ((value2 instanceof SmartPhoneSetting) && (smartPhoneSetting2 = (SmartPhoneSetting) value2) != null) {
            acSmartPhoneKey = smartPhoneSetting2.getAcSmartPhoneKey();
            acSmartPhoneKey = acSmartPhoneKey == null ? "4b84eca04238efc6c4ffb4b797ad1494" : acSmartPhoneKey;
        }
        C119B.LJIIIIZZ = acSmartPhoneKey;
        try {
            value = SettingsManager.getInstance().getValue("smart_phone_setting", SmartPhoneSetting.class);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.com1.set.sma27", "gsesmaphok", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th2);
        }
        if ((value instanceof SmartPhoneSetting) && (smartPhoneSetting = (SmartPhoneSetting) value) != null) {
            seSmartPhoneKey = smartPhoneSetting.getSeSmartPhoneKey();
            seSmartPhoneKey = seSmartPhoneKey == null ? "d1b0973d6fec41e693c00611e45c19a9" : seSmartPhoneKey;
        }
        C119B.LJII = seSmartPhoneKey;
        C119B.LIZJ = new C119N() { // from class: X.119J
        };
        JsonObject jsonObject = SmartPhoneABSettings.LIZ;
        C119B.LJIIIZ = new C1GV9() { // from class: X.119D
            {
                JsonObject jsonObject2 = SmartPhoneABSettings.LIZ;
            }

            @Override // X.C1GV9
            public final JSONObject getSetting() {
                JsonObject jsonObject2 = SmartPhoneABSettings.LIZ;
                return FormatExtensionKtKt.toJSONObject(SmartPhoneABSettings.LIZIZ.getValue());
            }
        };
    }

    public static void LIZ(Activity activity, Aweme aweme, String str) {
        if (aweme != null && aweme.isAd()) {
            AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
            AnonymousClass1197 anonymousClass1197 = new AnonymousClass1197();
            anonymousClass1197.LIZ = String.valueOf(awemeRawAdLIZIZ.getAdId());
            anonymousClass1197.LIZIZ = String.valueOf(awemeRawAdLIZIZ.getCreativeId());
            anonymousClass1197.LIZLLL = awemeRawAdLIZIZ.getLogExtra();
            anonymousClass1197.LJI = awemeRawAdLIZIZ.getPhoneNumber();
            anonymousClass1197.LJFF = awemeRawAdLIZIZ.getInstancePhoneId();
            anonymousClass1197.LJ = awemeRawAdLIZIZ.getPhoneKey();
            anonymousClass1197.LIZJ = 1;
            anonymousClass1197.LJII = str;
            anonymousClass1197.LJIIIIZZ = 4;
            anonymousClass1197.LJIIIZ = Long.valueOf(System.currentTimeMillis());
            AnonymousClass1198 anonymousClass1198 = new AnonymousClass1198(anonymousClass1197);
            final DmtLoadingDialog dmtLoadingDialog = new DmtLoadingDialog(activity);
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(dmtLoadingDialog);
            C1GV2.LIZLLL().LJII(activity, anonymousClass1198, true, new C1GV7() { // from class: X.119C
                @Override // X.C1GV7
                public final void LIZ(C119K c119k) {
                    TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                    QmiHandler.setName2(transmitHandler, "SmartPhoneSDKHelper$2_onOperationFail");
                    DmtLoadingDialog dmtLoadingDialog2 = dmtLoadingDialog;
                    Objects.requireNonNull(dmtLoadingDialog2);
                    transmitHandler.post(new ARunnableS374S0100000_38(dmtLoadingDialog2, 0));
                }

                @Override // X.C1GV7
                public final void LIZIZ(C119K c119k) {
                    TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                    QmiHandler.setName2(transmitHandler, "SmartPhoneSDKHelper$2_onOperationSuccess");
                    DmtLoadingDialog dmtLoadingDialog2 = dmtLoadingDialog;
                    Objects.requireNonNull(dmtLoadingDialog2);
                    transmitHandler.post(new ARunnableS374S0100000_38(dmtLoadingDialog2, 0));
                }
            });
        }
    }

    public static void LIZJ(String str, String str2, String str3, String str4) {
        C1GV2.LIZLLL().getClass();
        Context context = C119B.LJFF;
        if (!TextUtils.isEmpty(str) && context != null) {
            C0HJD.LIZIZ(context, str);
            C119B.onEvent(str2, str4, "click_phone", str3, C1GV2.LIZJ(false));
        }
    }

    public static void LIZIZ(Activity activity, String str, String str2, String str3, String str4, String str5, HashMap map) {
        long jLongValue;
        try {
            jLongValue = Long.valueOf(str2).longValue();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.ut.sma10", "cal", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            jLongValue = 0;
        }
        if (map == null) {
            map = new HashMap();
        }
        map.put("gscenario", null);
        map.put("m_key", null);
        if (str5 != null) {
            map.put("custom_fields", str5);
        }
        AnonymousClass1197 anonymousClass1197 = new AnonymousClass1197();
        anonymousClass1197.LJI = str;
        anonymousClass1197.LJFF = jLongValue;
        anonymousClass1197.LIZJ = 1;
        anonymousClass1197.LJ = str3;
        anonymousClass1197.LJII = str4;
        anonymousClass1197.LJIIIZ = Long.valueOf(System.currentTimeMillis());
        anonymousClass1197.LJIIJ = map;
        AnonymousClass1198 anonymousClass1198 = new AnonymousClass1198(anonymousClass1197);
        final DmtLoadingDialog dmtLoadingDialog = new DmtLoadingDialog(activity);
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(dmtLoadingDialog);
        C1GV2.LIZLLL().LJII(activity, anonymousClass1198, true, new C1GV7() { // from class: X.119G
            @Override // X.C1GV7
            public final void LIZ(C119K c119k) {
                dmtLoadingDialog.dismiss();
            }

            @Override // X.C1GV7
            public final void LIZIZ(C119K c119k) {
                dmtLoadingDialog.dismiss();
            }
        });
    }
}
