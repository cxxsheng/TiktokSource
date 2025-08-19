package com.bytedance.sdk.bdlynx.report;

import X.C19836312cY;
import android.content.Context;
import com.bytedance.ies.security.lancet.lynx.LynxBridgeHook;
import com.bytedance.sdk.bdlynx.base.ability.BDLynxEvent;
import com.lynx.jsbridge.LynxMethod;
import com.lynx.jsbridge.LynxModule;
import com.lynx.react.bridge.ReadableMap;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class BDLynxReportModule extends LynxModule {
    public static final C19836312cY Companion = new Object() { // from class: X.12cY
    };
    public final Context context;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BDLynxReportModule(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    @LynxMethod
    public final void systemLog(ReadableMap params) throws JSONException {
        if (LynxBridgeHook.INSTANCE.hookParams(this.mContext, new String[]{"com/bytedance/sdk/bdlynx/report/BDLynxReportModule", "systemLog", "(Lcom/lynx/react/bridge/ReadableMap;)V"}, params)) {
            return;
        }
        Intrinsics.checkNotNullParameter(params, "params");
        String eventName = params.getString("tag");
        ReadableMap data = params.getMap("data");
        Intrinsics.checkNotNullExpressionValue(eventName, "eventName");
        BDLynxEvent bDLynxEvent = new BDLynxEvent(eventName);
        Intrinsics.checkNotNullExpressionValue(data, "data");
        JSONObject jSONObject = new JSONObject(data.asHashMap());
        Iterator<String> itKeys = jSONObject.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "json.keys()");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            bDLynxEvent.LIZ.put(next, jSONObject.get(next));
        }
        bDLynxEvent.LIZ();
        LynxBridgeHook.INSTANCE.hookReturn(null);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00b7  */
    @com.lynx.jsbridge.LynxMethod
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void sentryReport(java.lang.String r15) {
        /*
            Method dump skipped, instructions count: 269
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.bdlynx.report.BDLynxReportModule.sentryReport(java.lang.String):void");
    }
}
