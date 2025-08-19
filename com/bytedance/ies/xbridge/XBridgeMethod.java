package com.bytedance.ies.xbridge;

import X.C1504740p9R;
import com.bytedance.ies.xbridge.model.context.XContextProviderFactory;
import com.bytedance.ies.xbridge.model.params.XBaseParamModel;
import com.bytedance.ies.xbridge.model.results.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod;
import java.util.Map;

/* loaded from: classes26.dex */
public interface XBridgeMethod extends StatefulMethod {
    public static final C1504740p9R Companion = new Object() { // from class: X.0p9R
    };

    /* loaded from: classes5.dex */
    public interface Callback {
        void invoke(Map<String, Object> map);
    }

    public interface JsEventDelegate {
        void sendJsEvent(String str, XReadableMap xReadableMap);
    }

    Access getAccess();

    String getName();

    void handle(XReadableMap xReadableMap, Callback callback, XBridgePlatformType xBridgePlatformType);

    Class<? extends XBaseParamModel> provideParamModel();

    Class<? extends XBaseResultModel> provideResultModel();

    @Override // com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
    void release();

    void setProviderFactory(XContextProviderFactory xContextProviderFactory);

    public enum Access {
        PUBLIC("public"),
        PRIVATE("private"),
        PROTECT("protected"),
        SECURE("secure");

        public final String value;

        public final String getValue() {
            return this.value;
        }

        Access(String str) {
            this.value = str;
        }
    }

    /* loaded from: classes5.dex */
    public static final class DefaultImpls {
        public static Class<? extends XBaseParamModel> provideParamModel(XBridgeMethod xBridgeMethod) {
            return null;
        }

        public static Class<? extends XBaseResultModel> provideResultModel(XBridgeMethod xBridgeMethod) {
            return null;
        }

        public static void release(XBridgeMethod xBridgeMethod) {
        }

        public static Access getAccess(XBridgeMethod xBridgeMethod) {
            return Access.PRIVATE;
        }
    }
}
