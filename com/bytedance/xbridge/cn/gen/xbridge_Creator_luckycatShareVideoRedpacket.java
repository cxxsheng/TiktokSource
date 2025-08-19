package com.bytedance.xbridge.cn.gen;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XCollectionsKt;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod;
import com.bytedance.ies.xbridge.model.context.XContextProviderFactory;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.incentive_publish.shortvideo.videoredpack.VideoRedPacketShareDialog;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public class xbridge_Creator_luckycatShareVideoRedpacket {
    public static XBridgeMethod create() {
        return new XCoreBridgeMethod() { // from class: X.0foD
            public Context a;

            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final String getName() {
                return "luckycatShareVideoRedpacket";
            }

            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod, com.bytedance.ies.xbridge.XBridgeMethod
            public final void setProviderFactory(XContextProviderFactory xContextProviderFactory) {
                Context context;
                setContextProviderFactory(xContextProviderFactory);
                if (xContextProviderFactory != null) {
                    context = (Context) xContextProviderFactory.provideInstance(Context.class);
                } else {
                    context = null;
                }
                this.a = context;
            }

            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final void handle(XReadableMap params, XBridgeMethod.Callback callback, XBridgePlatformType type) throws JSONException, NumberFormatException {
                int i;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                String strOptString = XCollectionsKt.optString(params, "redpacket_num", "0");
                String strOptString2 = XCollectionsKt.optString(params, "item_id", "");
                String strOptString3 = XCollectionsKt.optString(params, "schema", "");
                String strOptString4 = XCollectionsKt.optString(params, "schema_type", ProfileManager.VERSION);
                String strOptString5 = XCollectionsKt.optString(params, "object_id", "");
                String strOptString6 = XCollectionsKt.optString(params, "extra_params", "");
                Context context = this.a;
                int i2 = 0;
                if (context != null && (context instanceof FragmentActivity)) {
                    try {
                        i = Integer.parseInt(strOptString4);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.js.xb.vid75", "h", "java/lang/Exception", ProfileManager.VERSION);
                        i = 1;
                    }
                    C1147410fr6 c1147410fr6 = new C1147410fr6(strOptString3, Integer.valueOf(i), strOptString5, strOptString6);
                    C1145640foF c1145640foF = VideoRedPacketShareDialog.Companion;
                    FragmentActivity fragmentActivity = (FragmentActivity) context;
                    try {
                        i2 = Integer.parseInt(strOptString);
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.js.xb.vid75", "h", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    Integer numValueOf = Integer.valueOf(i2);
                    c1145640foF.getClass();
                    C1145640foF.LIZ(fragmentActivity, numValueOf, strOptString2, c1147410fr6, null);
                    C639802Uv.LIZ(callback, 1, "success", new JSONObject());
                    return;
                }
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("err_msg", "context is null or not FragmentActivity");
                C639802Uv.LIZ(callback, 0, "fail", jSONObject);
            }
        };
    }
}
