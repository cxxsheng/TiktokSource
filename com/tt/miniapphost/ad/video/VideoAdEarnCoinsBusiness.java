package com.tt.miniapphost.ad.video;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import com.tt.miniapp.lynx.BdpBulletService;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class VideoAdEarnCoinsBusiness {
    public static final Companion Companion = new Companion();
    public static final String publishEventName = "ma_on_video_ad_state_changed";
    public static final Lazy<JSONObject> ttTmaAdSwitch$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(649));
    public static final Lazy<ArrayList<String>> earnCoinsLaunchFroms$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(648));
    public static final Lazy<ArrayList<String>> earnCSJLaunchFroms$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(647));
    public static final Lazy<Integer> adUnitIdType$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(644));
    public static final Lazy<String> adUnitIdType1$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(645));
    public static final Lazy<HashMap<String, String>> adUnitIdType2$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(646));

    public static final class Companion {
        private final int getAdUnitIdType() {
            return VideoAdEarnCoinsBusiness.adUnitIdType$delegate.getValue().intValue();
        }

        private final String getAdUnitIdType1() {
            return VideoAdEarnCoinsBusiness.adUnitIdType1$delegate.getValue();
        }

        private final HashMap<String, String> getAdUnitIdType2() {
            return VideoAdEarnCoinsBusiness.adUnitIdType2$delegate.getValue();
        }

        private final ArrayList<String> getEarnCSJLaunchFroms() {
            return VideoAdEarnCoinsBusiness.earnCSJLaunchFroms$delegate.getValue();
        }

        private final ArrayList<String> getEarnCoinsLaunchFroms() {
            return VideoAdEarnCoinsBusiness.earnCoinsLaunchFroms$delegate.getValue();
        }

        public final JSONObject getTtTmaAdSwitch() {
            return VideoAdEarnCoinsBusiness.ttTmaAdSwitch$delegate.getValue();
        }

        private final boolean settingsCSJEnable(String str) {
            if (getEarnCSJLaunchFroms().contains("**")) {
                return true;
            }
            if (str != null) {
                return VideoAdEarnCoinsBusiness.Companion.getEarnCSJLaunchFroms().contains(str);
            }
            return false;
        }

        public final boolean settingsEarnCoinsEnable(String str) {
            if (getEarnCoinsLaunchFroms().contains("**")) {
                return true;
            }
            if (str != null) {
                return VideoAdEarnCoinsBusiness.Companion.getEarnCoinsLaunchFroms().contains(str);
            }
            return false;
        }

        public final String getCSJAdUnitId(String str, String str2) {
            if (!settingsCSJEnable(str)) {
                return null;
            }
            if (getAdUnitIdType() == 1) {
                return getAdUnitIdType1();
            }
            if (TextUtils.isEmpty(str2)) {
                return null;
            }
            return getAdUnitIdType2().get(str2);
        }

        public final void onAdStateChanged(String str, JSONObject jSONObject) {
            JSONObject jSONObject2;
            String strOptString;
            String strOptString2;
            String strOptString3;
            String strOptString4;
            String strOptString5;
            String strOptString6;
            Object objValueOf = null;
            if (Intrinsics.areEqual(str, "error")) {
                jSONObject2 = new JSONObject();
                jSONObject2.put("state", str);
                if (jSONObject != null) {
                    strOptString3 = jSONObject.optString("mpId", null);
                } else {
                    strOptString3 = null;
                }
                jSONObject2.put("mpId", strOptString3);
                if (jSONObject != null) {
                    strOptString4 = jSONObject.optString("adunitId", null);
                } else {
                    strOptString4 = null;
                }
                jSONObject2.put("adunitId", strOptString4);
                JSONObject jSONObject3 = new JSONObject();
                if (jSONObject != null) {
                    strOptString5 = jSONObject.optString("errorCode", null);
                } else {
                    strOptString5 = null;
                }
                jSONObject3.put("errorCode", strOptString5);
                if (jSONObject != null) {
                    strOptString6 = jSONObject.optString("errorType", null);
                } else {
                    strOptString6 = null;
                }
                jSONObject3.put("errorType", strOptString6);
                if (jSONObject != null) {
                    objValueOf = jSONObject.optString(BgAudioManagerClient.API_CALLBACK_ERRMSG, null);
                }
                jSONObject3.put(BgAudioManagerClient.API_CALLBACK_ERRMSG, objValueOf);
                jSONObject2.put("data", jSONObject3);
            } else {
                if (!Intrinsics.areEqual(str, "close")) {
                    return;
                }
                jSONObject2 = new JSONObject();
                jSONObject2.put("state", str);
                if (jSONObject != null) {
                    strOptString = jSONObject.optString("mpId", null);
                } else {
                    strOptString = null;
                }
                jSONObject2.put("mpId", strOptString);
                if (jSONObject != null) {
                    strOptString2 = jSONObject.optString("adunitId", null);
                } else {
                    strOptString2 = null;
                }
                jSONObject2.put("adunitId", strOptString2);
                JSONObject jSONObject4 = new JSONObject();
                if (jSONObject != null) {
                    objValueOf = Integer.valueOf(jSONObject.optInt("count", 0));
                }
                jSONObject4.put("count", objValueOf);
                jSONObject2.put("data", jSONObject4);
            }
            ((BdpBulletService) BdpManager.getInst().getService(BdpBulletService.class)).publishBulletEvent(true, VideoAdEarnCoinsBusiness.publishEventName, jSONObject2);
            BdpLogger.i("VideoAdEarnCoinsBusiness", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
        }
    }
}
