package com.bytedance.xbridge.cn.gen;

import X.C1GS4;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.profile.ProfileOutServiceImpl;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes48.dex */
public class xbridge2_Creator_fansToolFavoriteSnackBar {
    public static IDLXBridgeMethod create() {
        return new C1GS4() { // from class: X.1GS6
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
                C1GS5 params = (C1GS5) xBaseParamModel;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                CrashlyticsWrapper.log("FansToolFavoriteSnackBar", params.getEnterFrom());
                if (Intrinsics.areEqual((Object) params.getAction(), (Object) 1)) {
                    ProfileOutServiceImpl.LIZ().LJIJ(params.getItemID(), params.getAuthorID(), params.getEnterFrom(), params.getHasCollectsFolder());
                }
                CompletionBlock.DefaultImpls.onSuccess$default(callback, new XBaseResultModel() { // from class: X.01Zw
                    @Override // com.bytedance.ies.xbridge.model.idl.XBaseModel
                    public final Map<String, Object> convert() {
                        return null;
                    }

                    @Override // com.bytedance.ies.xbridge.model.idl.XBaseModel
                    public final JSONObject toJSON() {
                        return new JSONObject();
                    }
                }, null, 2, null);
            }
        };
    }
}
