package com.bytedance.xbridge.cn.gen;

import android.app.Activity;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XCollectionsKt;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ug.sdk.tools.lifecycle.LifecycleSDK;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public class xbridge_Creator_luckyBirdADRewardVideoCommentPopup {
    public static XBridgeMethod create() {
        return new XCoreBridgeMethod() { // from class: X.0g4E
            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final String getName() {
                return "luckyBirdADRewardVideoCommentPopup";
            }

            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final void handle(XReadableMap xReadableMap, XBridgeMethod.Callback callback, XBridgePlatformType xBridgePlatformType) {
                String strOptString = XCollectionsKt.optString(xReadableMap, "incomeData", "");
                String strOptString2 = XCollectionsKt.optString(xReadableMap, "schema", "");
                Activity topActivity = LifecycleSDK.getTopActivity();
                if (!TextUtils.isEmpty(strOptString2) && topActivity != null) {
                    Uri.Builder builderBuildUpon = Uri.parse(strOptString2).buildUpon();
                    Intrinsics.checkExpressionValueIsNotNull(builderBuildUpon, "oldUri.buildUpon()");
                    builderBuildUpon.appendQueryParameter("initial_data", strOptString);
                    C1155580g4H.LIZJ(topActivity, builderBuildUpon.build().toString(), null, null, null);
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("rewardPopup = ");
                sb.append(strOptString2);
                sb.append(", topActivity=");
                sb.append(topActivity);
                C1160410gC4.LIZJ("LuckyBirdADRewardVideoCommentPopupXBridge", StringBuilderCache.release(sb));
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("rewardPopup = ");
                sb2.append(strOptString2);
                sb2.append(", topActivity=");
                sb2.append(topActivity);
                XCoreBridgeMethod.onFailure$default(this, callback, 0, StringBuilderCache.release(sb2), null, 8, null);
            }
        };
    }
}
