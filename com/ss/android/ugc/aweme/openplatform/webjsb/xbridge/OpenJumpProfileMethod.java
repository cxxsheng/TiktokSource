package com.ss.android.ugc.aweme.openplatform.webjsb.xbridge;

import X.AbstractC544730LHw;
import X.C544600LHj;
import X.C544610LHk;
import X.C544620LHl;
import X.C544720LHv;
import X.InterfaceC544550LHe;
import X.InterfaceC544750LHy;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.openplatform.commonability.FromType;
import com.ss.android.ugc.aweme.openplatform.webjsb.xbridge.OpenJumpProfileMethod;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS843S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public final class OpenJumpProfileMethod extends AbstractC544730LHw implements StatefulMethod {
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS843S0100000_12(this, 270));
    public CompletionBlock<Object> e;

    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) throws JSONException {
        InterfaceC544750LHy params = (InterfaceC544750LHy) xBaseParamModel;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(type, "type");
        if (this.d.getValue() != null) {
            this.e = callback;
            C544600LHj c544600LHj = new C544600LHj();
            c544600LHj.LIZIZ = 1;
            c544600LHj.LIZLLL = params.getClientKey();
            c544600LHj.callerPackage = params.getAndroidIdentity();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("target_open_id", params.getOpenid());
            c544600LHj.LIZJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            C544720LHv c544720LHv = new C544720LHv();
            FromType fromType = FromType.JSB;
            Intrinsics.checkNotNullParameter(fromType, "fromType");
            c544720LHv.LIZ = fromType;
            c544720LHv.LIZIZ = params.getOpenid();
            c544720LHv.LJIIIZ = true;
            c544720LHv.LIZLLL = new InterfaceC544550LHe() { // from class: X.0LHz
                @Override // X.InterfaceC544550LHe
                public final void LIZ(int i, String str, JSONObject jSONObject2) {
                    boolean z;
                    String string;
                    OpenJumpProfileMethod openJumpProfileMethod = this.LIZ;
                    if (i == 20000) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (!z) {
                        Context context = (Context) openJumpProfileMethod.d.getValue();
                        Context context2 = (Context) openJumpProfileMethod.d.getValue();
                        if (context2 != null) {
                            string = context2.getString(R.string.__res_0x7f11651d);
                        } else {
                            string = null;
                        }
                        DmtToast.makeNeutralToast(context, string).show();
                    }
                    CompletionBlock<Object> completionBlock = openJumpProfileMethod.e;
                    if (completionBlock != null) {
                        completionBlock.onRawSuccess(null);
                    }
                }
            };
            C544620LHl c544620LHlLIZ = c544720LHv.LIZ();
            Context context = (Context) this.d.getValue();
            Intrinsics.checkNotNull(context);
            C544610LHk.LIZ(context, c544620LHlLIZ, c544600LHj);
        }
    }
}
