package com.bytedance.xbridge.cn.gen;

import X.AbstractC890100YpB;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public class xbridge2_Creator_openSearchCommentPanel {
    public static IDLXBridgeMethod create() {
        return new AbstractC890100YpB() { // from class: X.0YpD
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
                int iIntValue;
                boolean zBooleanValue;
                InterfaceC890130YpE params = (InterfaceC890130YpE) xBaseParamModel;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                JSONObject json = params.toJSON();
                String aweme_id = params.getAweme_id();
                String str = "";
                if (aweme_id == null) {
                    aweme_id = "";
                }
                Number aweme_index = params.getAweme_index();
                if (aweme_index != null) {
                    iIntValue = aweme_index.intValue();
                } else {
                    iIntValue = 0;
                }
                String sessionid = params.getSessionid();
                if (sessionid == null) {
                    sessionid = "";
                }
                String comment_id = params.getComment_id();
                if (comment_id != null) {
                    str = comment_id;
                }
                Boolean show_input = params.getShow_input();
                if (show_input != null) {
                    zBooleanValue = show_input.booleanValue();
                } else {
                    zBooleanValue = false;
                }
                EventBusWrapper.post(new C889320Ynv(aweme_id, sessionid, zBooleanValue, iIntValue, str, json.optJSONObject("log_extra")));
            }
        };
    }
}
