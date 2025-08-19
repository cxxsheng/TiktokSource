package com.bytedance.ies.xbridge.ui.base;

import X.C1322770kPw;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod;
import com.bytedance.ies.xbridge.model.params.XDefaultParamModel;
import com.bytedance.ies.xbridge.model.results.XDefaultResultModel;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public abstract class AbsXShowLoadingMethod extends XCoreBridgeMethod {
    public final String name = "x.showLoading";

    public abstract void handle(XDefaultParamModel xDefaultParamModel, XShowLoadingCallback xShowLoadingCallback, XBridgePlatformType xBridgePlatformType);

    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod, com.bytedance.ies.xbridge.XBridgeMethod
    public XBridgeMethod.Access getAccess() {
        return XBridgeMethod.Access.PRIVATE;
    }

    @Override // com.bytedance.ies.xbridge.XBridgeMethod
    public String getName() {
        return this.name;
    }

    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod, com.bytedance.ies.xbridge.XBridgeMethod
    public Class<XDefaultParamModel> provideParamModel() {
        return XDefaultParamModel.class;
    }

    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod, com.bytedance.ies.xbridge.XBridgeMethod
    public Class<XDefaultResultModel> provideResultModel() {
        return XDefaultResultModel.class;
    }

    @Override // com.bytedance.ies.xbridge.XBridgeMethod
    public void handle(XReadableMap params, final XBridgeMethod.Callback callback, XBridgePlatformType type) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(type, "type");
        XDefaultParamModel.Companion.getClass();
        handle(C1322770kPw.LIZ(params), new XShowLoadingCallback() { // from class: X.0p6B
            @Override // com.bytedance.ies.xbridge.ui.base.AbsXShowLoadingMethod.XShowLoadingCallback
            public final void onFailure(int i, String msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                XCoreBridgeMethod.onFailure$default(this.LIZ, callback, i, msg, null, 8, null);
            }

            @Override // com.bytedance.ies.xbridge.ui.base.AbsXShowLoadingMethod.XShowLoadingCallback
            public final void onSuccess(XDefaultResultModel result, String msg) {
                Intrinsics.checkNotNullParameter(result, "result");
                Intrinsics.checkNotNullParameter(msg, "msg");
                XDefaultResultModel.Companion.getClass();
                this.LIZ.onSuccess(callback, C0KZH.LIZ(result), msg);
            }
        }, type);
    }

    public interface XShowLoadingCallback {
        void onFailure(int i, String str);

        void onSuccess(XDefaultResultModel xDefaultResultModel, String str);

        public static final class DefaultImpls {
            public static /* synthetic */ void onFailure$default(XShowLoadingCallback xShowLoadingCallback, int i, String str, int i2, Object obj) {
                if (obj == null) {
                    if ((i2 & 2) != 0) {
                        str = "";
                    }
                    xShowLoadingCallback.onFailure(i, str);
                    return;
                }
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onFailure");
            }

            public static /* synthetic */ void onSuccess$default(XShowLoadingCallback xShowLoadingCallback, XDefaultResultModel xDefaultResultModel, String str, int i, Object obj) {
                if (obj == null) {
                    if ((i & 2) != 0) {
                        str = "";
                    }
                    xShowLoadingCallback.onSuccess(xDefaultResultModel, str);
                    return;
                }
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onSuccess");
            }
        }
    }
}
