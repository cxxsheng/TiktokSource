package com.bytedance.minigame.merge.appbase.service.shortcut;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import com.GlobalProxyLancet;
import com.bytedance.bdp.bdpbase.util.BdpActivityResultRequest;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.appbase.service.protocol.shortcut.entity.ApkRequest;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lego.experiment.LandingPageClientInGroupValue;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public class MicroApkInformUtil {
    public static final AtomicInteger EVENT_ID = new AtomicInteger(0);

    public interface MicroApkPluginCheckListener {
        void callback(boolean z);
    }

    public interface PangolinAdResultListener {
        void callback(int i, String str, boolean z, boolean z2);
    }

    public static int isApkV1Version(Context context, String str) {
        if (context == null) {
            return -1;
        }
        try {
            if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(context.getPackageManager(), str, 0).versionName.compareTo("5.1.0") >= 0) {
                return 0;
            }
            return 1;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.mi.me.app.se.sho2.mic4", "isapkv1ve", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return -1;
        }
    }

    public static boolean isPluginInApk(Context context, String str) {
        if (context == null) {
            return false;
        }
        try {
            if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(context.getPackageManager(), str, 0).versionName.compareTo("5.1.0") > 0) {
                return false;
            }
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.mi.me.app.se.sho2.mic4", "ispluinapk", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return false;
        }
    }

    public static void playPangolinAdV1(Activity activity, String str, String str2, String str3, final PangolinAdResultListener pangolinAdResultListener) {
        Intent intent = new Intent();
        intent.setComponent(new ComponentName(str, "com.bytedance.stark.AdActivity"));
        intent.putExtra("adAppId", str2);
        intent.putExtra("adCodeId", str3);
        if (activity.getPackageManager().resolveActivity(intent, LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP) == null) {
            pangolinAdResultListener.callback(-1, "play pangolin ad error", false, false);
        } else {
            new BdpActivityResultRequest(activity).startForResult(intent, new BdpActivityResultRequest.Callback() { // from class: com.bytedance.minigame.merge.appbase.service.shortcut.MicroApkInformUtil.1
                @Override // com.bytedance.bdp.bdpbase.util.BdpActivityResultRequest.Callback
                public void onActivityResult(int i, int i2, Intent intent2) {
                    String stringExtra;
                    int intExtra;
                    boolean booleanExtra;
                    boolean z = false;
                    if (intent2 != null) {
                        boolean booleanExtra2 = intent2.getBooleanExtra("complete", false);
                        intExtra = intent2.getIntExtra("code", -1);
                        stringExtra = intent2.getStringExtra("message");
                        booleanExtra = intent2.getBooleanExtra("success", false);
                        z = booleanExtra2;
                    } else {
                        stringExtra = "";
                        intExtra = -1;
                        booleanExtra = false;
                    }
                    pangolinAdResultListener.callback(intExtra, stringExtra, z, booleanExtra);
                }
            });
        }
    }

    public static void playPangolinAdV2(Activity activity, String str, String str2, String str3, final PangolinAdResultListener pangolinAdResultListener) throws JSONException {
        Intent intent = new Intent();
        intent.setComponent(new ComponentName(str, "com.bytedance.stark.bridge.BridgeActivity"));
        intent.putExtra("funcName", "Ad.PlayVideoAd");
        intent.putExtra("event_id", EVENT_ID.incrementAndGet());
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("adAppId", str2);
            jSONObject.put("adCodeId", str3);
            intent.putExtra("params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            if (activity.getPackageManager().resolveActivity(intent, LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP) == null) {
                pangolinAdResultListener.callback(-1, "play pangolin ad error", false, false);
                return;
            }
            try {
                new BdpActivityResultRequest(activity).startForResult(intent, new BdpActivityResultRequest.Callback() { // from class: com.bytedance.minigame.merge.appbase.service.shortcut.MicroApkInformUtil.2
                    @Override // com.bytedance.bdp.bdpbase.util.BdpActivityResultRequest.Callback
                    public void onActivityResult(int i, int i2, Intent intent2) {
                        if (intent2.hasExtra("miniapk_result")) {
                            try {
                                JSONObject jSONObject2 = new JSONObject(intent2.getStringExtra("miniapk_result"));
                                pangolinAdResultListener.callback(JSONObjectProtectorUtils.getInt(jSONObject2, "code"), JSONObjectProtectorUtils.getString(jSONObject2, "message"), JSONObjectProtectorUtils.getBoolean(jSONObject2, "complete"), JSONObjectProtectorUtils.getBoolean(jSONObject2, "success"));
                                return;
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.mi.me.app.se.sho2.MicroApkInformUtil$2", "oacres", "java/lang/Exception", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                pangolinAdResultListener.callback(-1, "internal error", false, false);
                                return;
                            }
                        }
                        pangolinAdResultListener.callback(-1, "play pangolin ad error", false, false);
                    }
                });
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.mi.me.app.se.sho2.mic4", "plpan4adv2", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.mi.me.app.se.sho2.mic4", "plpan4adv2", "java/lang/Exception", ProfileManager.VERSION);
            pangolinAdResultListener.callback(-1, "play pangolin ad error", false, false);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
        }
    }

    public static void playPangolinAd(Activity activity, String str, String str2, String str3, String str4, PangolinAdResultListener pangolinAdResultListener) throws JSONException {
        String strGenerateApplicationId = ApkRequest.generateApplicationId(str);
        int iIsApkV1Version = isApkV1Version(activity.getApplicationContext(), strGenerateApplicationId);
        if (iIsApkV1Version == 1) {
            playPangolinAdV1(activity, strGenerateApplicationId, str3, str4, pangolinAdResultListener);
        } else {
            if (iIsApkV1Version != 0) {
                return;
            }
            playPangolinAdV2(activity, strGenerateApplicationId, str3, str4, pangolinAdResultListener);
        }
    }
}
