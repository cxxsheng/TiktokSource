package com.bytedance.xbridge.cn.gen;

import android.content.Context;
import android.text.SpannableStringBuilder;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod;
import com.bytedance.ies.xbridge.model.context.XContextProviderFactory;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.goldbooster_api.model.EditAvatarNameConfig;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public class xbridge_Creator_luckycatEditAvatarName {
    public static XBridgeMethod create() {
        return new XCoreBridgeMethod() { // from class: X.0foT
            public Context a;

            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final String getName() {
                return "luckycatEditAvatarName";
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
            public final void handle(XReadableMap params, XBridgeMethod.Callback callback, XBridgePlatformType type) throws JSONException {
                String strLIZ;
                Map<String, C404790FnG> mapLIZIZ;
                String strLIZLLL;
                Map<String, C404790FnG> mapLIZIZ2;
                String strLIZJ;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                JSONObject jSONObject = new JSONObject(params.toMap());
                Context context = this.a;
                if (context != null) {
                    String strLJ = null;
                    if (context instanceof FragmentActivity) {
                        FragmentActivity fragmentActivity = (FragmentActivity) context;
                        C1145830foY c1145830foY = (C1145830foY) GsonProtectorUtils.fromJson(new Gson(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), C1145830foY.class);
                        if (c1145830foY != null) {
                            strLIZ = c1145830foY.LIZ();
                            mapLIZIZ = c1145830foY.LIZIZ();
                        } else {
                            strLIZ = null;
                            mapLIZIZ = null;
                        }
                        SpannableStringBuilder spannableStringBuilderLIZ = C430710Gny.LIZ(strLIZ, mapLIZIZ);
                        if (c1145830foY != null) {
                            strLIZLLL = c1145830foY.LIZLLL();
                            mapLIZIZ2 = c1145830foY.LIZIZ();
                        } else {
                            strLIZLLL = null;
                            mapLIZIZ2 = null;
                        }
                        SpannableStringBuilder spannableStringBuilderLIZ2 = C430710Gny.LIZ(strLIZLLL, mapLIZIZ2);
                        if (c1145830foY != null) {
                            strLIZJ = c1145830foY.LIZJ();
                            strLJ = c1145830foY.LJ();
                        } else {
                            strLIZJ = null;
                        }
                        new EditAvatarNameConfig(spannableStringBuilderLIZ, strLIZJ, spannableStringBuilderLIZ2, strLJ);
                        C19512111Fk.LIZIZ.getEditAvatarNameDialogService().show(fragmentActivity);
                        return;
                    }
                }
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("err_message", "context is null or not FragmentActivity");
                C639802Uv.LIZ(callback, 0, "fail", jSONObject2);
            }
        };
    }
}
