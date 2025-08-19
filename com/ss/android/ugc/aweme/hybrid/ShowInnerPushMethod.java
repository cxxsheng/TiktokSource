package com.ss.android.ugc.aweme.hybrid;

import X.C1149190fty;
import X.C1149240fu3;
import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XCollectionsKt;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod;
import com.bytedance.router.SmartRouter;
import com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod;
import com.ss.android.ugc.aweme.innerpush.api.IInnerPushService;
import com.ss.android.ugc.aweme.innerpush.api.handler.IInnerPushHandler;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushConfig;
import com.ss.android.ugc.aweme.innerpush.api.request.InnerPushPriority;
import com.ss.android.ugc.aweme.innerpush.api.request.KickInnerPushPolicy;
import com.ss.android.ugc.aweme.innerpush.services.InnerPushService;
import com.ss.android.ugc.aweme.pineapple.RelationInnerPushWidget;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.RelationLog;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.ALambdaS150S1100000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class ShowInnerPushMethod extends XCoreBridgeMethod implements StatefulMethod, IInnerPushHandler {
    public static final C1149190fty Companion = new Object() { // from class: X.0fty
    };
    public final String name = "showInnerPush";

    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod, com.bytedance.ies.xbridge.XBridgeMethod
    public XBridgeMethod.Access getAccess() {
        return XBridgeMethod.Access.PRIVATE;
    }

    @Override // com.bytedance.ies.xbridge.XBridgeMethod
    public String getName() {
        return this.name;
    }

    private final void callSuccess(XBridgeMethod.Callback callback) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C1149240fu3.LIZLLL(getName(), null, linkedHashMap);
        onSuccess(callback, linkedHashMap, "");
    }

    private final Map<String, String> parseTrackParam(XReadableMap xReadableMap) {
        Map<String, Object> map;
        Set<Map.Entry<String, Object>> setEntrySet;
        String string;
        XReadableMap map2 = xReadableMap.getMap("trackParams");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (map2 != null && (map = map2.toMap()) != null && (setEntrySet = map.entrySet()) != null) {
            Iterator<T> it = setEntrySet.iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                Object key = entry.getKey();
                Object value = entry.getValue();
                if (value == null || (string = value.toString()) == null) {
                    string = "";
                }
                linkedHashMap.put(key, string);
            }
        }
        return linkedHashMap;
    }

    public final void openSchema(Context context, String str) {
        RelationLog.i("showInnerPush_jsb", "open with router");
        SmartRouter.buildRoute(context, str).open();
    }

    private final void callFailed(XBridgeMethod.Callback callback, String str) {
        C1149240fu3.LJ(getName(), str);
        XCoreBridgeMethod.onFailure$default(this, callback, 0, str, null, 8, null);
    }

    @Override // com.bytedance.ies.xbridge.XBridgeMethod
    public void handle(XReadableMap params, XBridgeMethod.Callback callback, XBridgePlatformType type) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(type, "type");
        C1149240fu3.LIZIZ(params, getName());
        Activity topActivity = ActivityStack.getTopActivity();
        if ((topActivity instanceof FragmentActivity) && topActivity != null) {
            String strOptString = XCollectionsKt.optString(params, "imageURL", "");
            String strOptString2 = XCollectionsKt.optString(params, "titlePrefix", "");
            String strOptString3 = XCollectionsKt.optString(params, MiPushMessage.KEY_TITLE, "");
            String strOptString4 = XCollectionsKt.optString(params, "titleSuffix", "");
            String strOptString5 = XCollectionsKt.optString(params, "subtitle", "");
            String strOptString6 = XCollectionsKt.optString(params, "buttonText", "");
            String strOptString7 = XCollectionsKt.optString(params, "schema", "");
            if (strOptString3.length() == 0) {
                callFailed(callback, "param valid");
                return;
            }
            IInnerPushService iInnerPushServiceCreateIInnerPushServicebyMonsterPlugin = InnerPushService.createIInnerPushServicebyMonsterPlugin(false);
            InnerPushConfig innerPushConfig = new InnerPushConfig(new RelationInnerPushWidget.InnerPushContent(strOptString, strOptString2, strOptString3, strOptString4, strOptString5, strOptString6), new RelationInnerPushWidget(parseTrackParam(params), new ALambdaS150S1100000_25(strOptString7, this, 4)), "jsb", InnerPushPriority.Priority60, 5000, true, KickInnerPushPolicy.None, false, true, false, 180000, 30, 0, AFLambdaS346S0000000_48.get$arr$(359));
            innerPushConfig.setEvadeGlobalDialog(false);
            innerPushConfig.setForceUseDialogWindow(true);
            iInnerPushServiceCreateIInnerPushServicebyMonsterPlugin.showLocalInnerPush(innerPushConfig, this);
            callSuccess(callback);
            return;
        }
        callFailed(callback, "no valid activity");
    }
}
