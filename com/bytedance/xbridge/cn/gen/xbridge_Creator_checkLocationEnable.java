package com.bytedance.xbridge.cn.gen;

import androidx.core.app.ActivityCompat;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public class xbridge_Creator_checkLocationEnable {
    public static XBridgeMethod create() {
        return new XCoreBridgeMethod() { // from class: X.0fu7
            public final String a = "checkLocationEnable";

            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod, com.bytedance.ies.xbridge.XBridgeMethod
            public final XBridgeMethod.Access getAccess() {
                return XBridgeMethod.Access.PRIVATE;
            }

            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final String getName() {
                return this.a;
            }

            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final void handle(XReadableMap params, XBridgeMethod.Callback callback, XBridgePlatformType type) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                C1149240fu3.LIZIZ(params, this.a);
                if (ActivityStack.getTopActivity() == null) {
                    XCoreBridgeMethod.onFailure$default(this, callback, 0, "no valid activity", null, 8, null);
                    return;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                boolean zIsLocationPermissionsGranted = SimpleLocationHelper.Companion.isLocationPermissionsGranted();
                boolean z = false;
                if (!zIsLocationPermissionsGranted) {
                    String[] strArr = {"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"};
                    int i = 0;
                    while (true) {
                        if (!ActivityCompat.shouldShowRequestPermissionRationale(r6, strArr[i])) {
                            z = true;
                            break;
                        } else {
                            i++;
                            if (i >= 2) {
                                break;
                            }
                        }
                    }
                }
                linkedHashMap.put("isPermissionGrant", Boolean.valueOf(zIsLocationPermissionsGranted));
                linkedHashMap.put("isLocationServiceOpen", Boolean.valueOf(SimpleLocationHelper.Companion.isLocationServiceEnabled()));
                linkedHashMap.put("needGoSettings", Boolean.valueOf(z));
                C1149240fu3.LIZLLL(this.a, null, linkedHashMap);
                onSuccess(callback, linkedHashMap, "");
            }
        };
    }
}
