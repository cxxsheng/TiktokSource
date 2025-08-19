package com.bytedance.xbridge.cn.gen;

import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.location.LocationResult;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class xbridge_Creator_campaign_getLocation {
    public static XBridgeMethod create() {
        return new XCoreBridgeMethod() { // from class: X.0KRd
            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final String getName() {
                return "campaign.getLocation";
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.Double] */
            public static HashMap LIZ() {
                Object objValueOf;
                SimpleLocationHelper.Companion companion = SimpleLocationHelper.Companion;
                LocationResult locationFromCache = companion.getINSTANCE().getLocationFromCache(TokenCert.Companion.with("bpea-bpea_ug_campaign_jsb_getLocation_cache_first"));
                boolean zIsLocationEnabled = companion.isLocationEnabled();
                HashMap map = new HashMap();
                map.put("enable", Boolean.valueOf(zIsLocationEnabled));
                if (locationFromCache != null) {
                    objValueOf = Double.valueOf(locationFromCache.getLatitude());
                } else {
                    objValueOf = 0;
                }
                map.put("latitude", objValueOf);
                Integer numValueOf = 0;
                if (locationFromCache != null) {
                    numValueOf = Double.valueOf(locationFromCache.getLongitude());
                }
                map.put("longitude", numValueOf);
                return map;
            }

            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final void handle(XReadableMap params, XBridgeMethod.Callback callback, XBridgePlatformType type) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                try {
                    HashMap mapLIZ = LIZ();
                    CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("GetLocationMethod handle: ");
                    sb.append(mapLIZ);
                    campaignLogger.d("GetLocation", StringBuilderCache.release(sb));
                    onSuccess(callback, mapLIZ, "success");
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.cam2.bri.get35", "h", "java/lang/Exception", ProfileManager.VERSION);
                    XCoreBridgeMethod.onFailure$default(this, callback, 0, e.toString(), null, 8, null);
                    CampaignLogger.INSTANCE.e("GetLocation", e.toString());
                }
            }
        };
    }
}
