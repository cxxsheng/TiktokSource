package com.bytedance.ies.xbridge;

import X.C1504770p9U;
import com.bytedance.ies.xbridge.model.context.XContextProviderFactory;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod;
import java.util.Map;

/* loaded from: classes26.dex */
public interface IDLXBridgeMethod extends StatefulMethod {
    public static final C1504770p9U Companion = new Object() { // from class: X.0p9U
    };

    public interface Callback {
        void invoke(Map<String, ? extends Object> map);
    }

    /* loaded from: classes5.dex */
    public interface JSEventDelegate {
        void sendJSEvent(String str, Map<String, ? extends Object> map);
    }

    double asDouble(Number number);

    Access getAccess();

    String getName();

    Class<? extends XBaseParamModel> provideParamModel();

    Class<? extends XBaseResultModel> provideResultModel();

    void realHandle(Map<String, ? extends Object> map, Callback callback, XBridgePlatformType xBridgePlatformType);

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
}
