package com.bytedance.xbridge.cn.gen;

import X.AbstractC520001tb;
import androidx.fragment.app.Fragment;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.ss.android.ugc.aweme.search.dynamic.core.DynamicCardContext;
import com.ss.android.ugc.aweme.search.dynamic.core.DynamicDocument;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public class xbridge3_Creator_search_openDiscussCommentInputPanel {
    public static IDLXBridgeMethod create() {
        return new AbstractC520001tb() { // from class: X.01v1
            public static Map LIZ(Map map) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                if (map != null) {
                    for (Map.Entry entry : map.entrySet()) {
                        Object key = entry.getKey();
                        Object value = entry.getValue();
                        if (value != null) {
                            if (!(value instanceof String)) {
                                if (!(value instanceof Boolean) && !(value instanceof Byte) && !(value instanceof Short) && !(value instanceof Integer) && !(value instanceof Long) && !(value instanceof Float) && !(value instanceof Double) && !(value instanceof Character)) {
                                    value = GsonUtil.toJson(value);
                                } else {
                                    value = value.toString();
                                }
                            }
                        } else {
                            value = null;
                        }
                        linkedHashMap.put(key, value);
                    }
                }
                return linkedHashMap;
            }

            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                Fragment fragment;
                Integer numValueOf;
                DynamicCardContext dynamicCardContext;
                DynamicDocument dynamicDocument;
                C893390YuU c893390YuU;
                InterfaceC520101tc params = (InterfaceC520101tc) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                String inputHint = params.getInputHint();
                Map<String, Object> logExtra = params.getLogExtra();
                try {
                    ContextProviderFactory contextProviderFactory = (ContextProviderFactory) bridgeContext.getService(ContextProviderFactory.class);
                    if (contextProviderFactory != null && (dynamicCardContext = (DynamicCardContext) contextProviderFactory.provideInstance(DynamicCardContext.class)) != null && (dynamicDocument = dynamicCardContext.c) != null && (c893390YuU = dynamicDocument.c) != null) {
                        fragment = c893390YuU.LJIIIZ;
                    } else {
                        fragment = null;
                    }
                    Map mapLIZ = LIZ(logExtra);
                    if (fragment != null) {
                        numValueOf = Integer.valueOf(fragment.hashCode());
                    } else {
                        numValueOf = null;
                    }
                    EventBusWrapper.post(new C528901v2(numValueOf, inputHint, mapLIZ));
                    CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(InterfaceC519901ta.class), null, 2, null);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.ui.sea.j.xb.id.SearchOpenDiscussCommentInputPanelMethod", "h", "java/lang/Throwable", ProfileManager.VERSION);
                    String message = th.getMessage();
                    if (message == null) {
                        message = "error";
                    }
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, message, null, 4, null);
                }
            }
        };
    }
}
