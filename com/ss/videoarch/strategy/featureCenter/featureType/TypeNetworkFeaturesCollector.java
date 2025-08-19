package com.ss.videoarch.strategy.featureCenter.featureType;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.videoarch.strategy.dataCenter.config.model.FeatureConfigInfo;
import com.ss.videoarch.strategy.network.NetworkMonitorLoader;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class TypeNetworkFeaturesCollector extends BaseTypeFeaturesCollector {
    public static volatile TypeNetworkFeaturesCollector sInstance;

    public TypeNetworkFeaturesCollector() {
        this.mTypeKey = "TypeNetworkFeature";
        FeatureConfigInfo featureConfigInfo = this.mFeatureConfigInfo;
        if (featureConfigInfo != null) {
            featureConfigInfo.mFeatureTypeName = "TypeNetworkFeature";
        }
    }

    public static TypeNetworkFeaturesCollector inst() {
        if (sInstance == null) {
            synchronized (TypeNetworkFeaturesCollector.class) {
                if (sInstance == null) {
                    sInstance = new TypeNetworkFeaturesCollector();
                }
            }
        }
        return sInstance;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.ss.videoarch.strategy.featureCenter.featureType.BaseTypeFeaturesCollector
    public JSONObject fillInputFeatures(JSONObject jSONObject, JSONArray jSONArray, String str, String str2, JSONObject jSONObject2) throws JSONException {
        int iOptInt;
        for (int i = 0; i < jSONArray.length(); i++) {
            String strOptString = jSONArray.optString(i);
            try {
                int iOptInt2 = -1;
                switch (strOptString.hashCode()) {
                    case -195699446:
                        if (strOptString.equals("NETWORK-PacketLossRate")) {
                            jSONObject.put(strOptString, -1);
                            break;
                        } else {
                            break;
                        }
                    case 212132371:
                        if (strOptString.equals("NETWORK-RTT")) {
                            if (jSONObject2 != null) {
                                iOptInt2 = jSONObject2.optInt("tcp_rtt", -1);
                            }
                            jSONObject.put(strOptString, iOptInt2);
                            break;
                        } else {
                            break;
                        }
                    case 894047505:
                        if (strOptString.equals("NETWORK-BestMtuLength")) {
                            jSONObject.put(strOptString, -1);
                            break;
                        } else {
                            break;
                        }
                    case 1266276899:
                        if (strOptString.equals("NETWORK-Access")) {
                            jSONObject.put(strOptString, NetworkMonitorLoader.inst().getNetworkType());
                            break;
                        } else {
                            break;
                        }
                    case 1890703221:
                        if (strOptString.equals("NETWORK-NetworkLevel")) {
                            if (jSONObject2 == null) {
                                iOptInt = 0;
                            } else {
                                iOptInt = jSONObject2.optInt("net_effective_connection_type", -1);
                            }
                            jSONObject.put(strOptString, iOptInt);
                            break;
                        } else {
                            break;
                        }
                    case 2087921555:
                        if (strOptString.equals("NETWORK-VodDownloadSpeed")) {
                            if (jSONObject2 != null) {
                                iOptInt2 = jSONObject2.optInt("video_download_speed", -1);
                            }
                            jSONObject.put(strOptString, iOptInt2);
                            break;
                        } else {
                            break;
                        }
                    case 2133555472:
                        if (strOptString.equals("NETWORK-RecommendBitrate")) {
                            if (jSONObject2 != null) {
                                iOptInt2 = jSONObject2.optInt("recommend_bitrate", -1);
                            }
                            jSONObject.put(strOptString, iOptInt2);
                            break;
                        } else {
                            break;
                        }
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.vid8.str.featureCenter.featureType.TypeNetworkFeaturesCollector", "fillInputFeatures", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return jSONObject;
    }
}
