package com.tt.miniapp.webbridge.sync.map;

import X.C0JQ4;
import android.text.TextUtils;
import android.view.View;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.util.JsonUtils;
import com.tt.miniapp.component.nativeview.BaseAppComponent;
import com.tt.miniapp.component.nativeview.NativeComponentService;
import com.tt.miniapp.component.nativeview.map.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class TapCustomCalloutHandler extends C0JQ4 {
    public static final Companion Companion = new Companion();

    public static final class Companion {
    }

    @Override // X.C0JQ4
    public String act() {
        BdpLogger.i("TapCustomCalloutHandler", this.mArgs);
        JSONObject jSONObjectSafeToJsonObj = JsonUtils.Companion.safeToJsonObj(this.mArgs);
        String mapId = jSONObjectSafeToJsonObj.optString("mapId");
        if (TextUtils.isEmpty(mapId)) {
            String strMakeFailMsg = makeFailMsg("params mapId is required");
            Intrinsics.checkNotNullExpressionValue(strMakeFailMsg, "makeFailMsg(\"params mapId is required\")");
            return strMakeFailMsg;
        }
        int iOptInt = jSONObjectSafeToJsonObj.optInt("markerId", -1);
        if (iOptInt == -1) {
            String strMakeFailMsg2 = makeFailMsg("params mapId is required");
            Intrinsics.checkNotNullExpressionValue(strMakeFailMsg2, "makeFailMsg(\"params mapId is required\")");
            return strMakeFailMsg2;
        }
        NativeComponentService nativeComponentService = (NativeComponentService) getAppContext().getService(NativeComponentService.class);
        View view = null;
        if (nativeComponentService.isComponentExperiment(NativeComponentService.NativeComponent.MAP)) {
            Intrinsics.checkNotNullExpressionValue(mapId, "mapId");
            BaseAppComponent componentV1 = nativeComponentService.getComponentV1(mapId);
            if (componentV1 != null) {
                view = componentV1.getView();
            }
        } else {
            Intrinsics.checkNotNullExpressionValue(mapId, "mapId");
            Integer numMapToViewId = nativeComponentService.mapToViewId(mapId);
            if (numMapToViewId != null) {
                BaseAppComponent component = nativeComponentService.getComponent(numMapToViewId.intValue());
                if (component != null) {
                    view = component.getView();
                }
            } else {
                String strMakeFailMsg3 = makeFailMsg("params mapId is invalid");
                Intrinsics.checkNotNullExpressionValue(strMakeFailMsg3, "makeFailMsg(\"params mapId is invalid\")");
                return strMakeFailMsg3;
            }
        }
        if (view instanceof Map) {
            ((Map) view).onCustomCalloutTap(iOptInt);
            String strMakeOkMsg = makeOkMsg();
            Intrinsics.checkNotNullExpressionValue(strMakeOkMsg, "makeOkMsg()");
            return strMakeOkMsg;
        }
        String strMakeFailMsg4 = makeFailMsg("params mapId is invalid");
        Intrinsics.checkNotNullExpressionValue(strMakeFailMsg4, "makeFailMsg(\"params mapId is invalid\")");
        return strMakeFailMsg4;
    }
}
