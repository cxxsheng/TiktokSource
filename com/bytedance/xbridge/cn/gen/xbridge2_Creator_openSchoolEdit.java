package com.bytedance.xbridge.cn.gen;

import X.AbstractC1492800oqB;
import android.app.Activity;
import android.content.Context;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeResultModelArguments;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public class xbridge2_Creator_openSchoolEdit {
    public static IDLXBridgeMethod create() {
        return new AbstractC1492800oqB() { // from class: X.0oqR
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel params, CompletionBlock callback, XBridgePlatformType type) {
                Activity activity;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                Context context = (Context) provideContext(Context.class);
                if (context != null && (context instanceof Activity) && (activity = (Activity) context) != null) {
                    C2249061Cth.LIZLLL();
                    C2249061Cth c2249061Cth = C2249061Cth.LJFF;
                    C1B0H c1b0h = new C1B0H("aweme://profile_edit");
                    c1b0h.LIZ(1, "jump_school_edit");
                    c2249061Cth.LJI(activity, c1b0h.LIZJ());
                    CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeResultModelArguments.INSTANCE.createModel(InterfaceC1492820oqD.class), null, 2, null);
                    return;
                }
                CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "context not valid", null, 4, null);
            }
        };
    }
}
