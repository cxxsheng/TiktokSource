package com.bytedance.xbridge.cn.gen;

import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod;
import com.bytedance.router.SmartRouter;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes19.dex */
public class xbridge_Creator_backToF2FCampaignVenue {
    public static XBridgeMethod create() {
        return new XCoreBridgeMethod() { // from class: X.0fu0
            public final String a = "backToF2FCampaignVenue";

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
                int length;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                C1149240fu3.LIZIZ(params, this.a);
                ActivityStack.getActivityStack();
                if (ActivityStack.getActivityStack() != null && r0.length - 1 >= 0) {
                    do {
                        length--;
                    } while (length >= 0);
                }
                Activity topActivity = ActivityStack.getTopActivity();
                if ((topActivity instanceof FragmentActivity) && topActivity != null) {
                    String string = params.getString("schema");
                    if (!StringsKt__StringsKt.isBlank(string)) {
                        ALog.i("f2f_logger", "backToF2FCampaignVenue， open new page");
                        SmartRouter.buildRoute(topActivity, string).open();
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        C1149240fu3.LIZLLL(this.a, null, linkedHashMap);
                        onSuccess(callback, linkedHashMap, "");
                        return;
                    }
                    C1149240fu3.LJ(this.a, "schema empty");
                    XCoreBridgeMethod.onFailure$default(this, callback, 0, "schema empty", null, 8, null);
                    return;
                }
                C1149240fu3.LJ(this.a, "no valid activity");
                XCoreBridgeMethod.onFailure$default(this, callback, 0, "no valid activity", null, 8, null);
            }
        };
    }
}
