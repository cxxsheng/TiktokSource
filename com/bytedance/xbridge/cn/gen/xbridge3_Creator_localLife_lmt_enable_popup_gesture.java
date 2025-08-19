package com.bytedance.xbridge.cn.gen;

import X.AbstractC505701rI;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class xbridge3_Creator_localLife_lmt_enable_popup_gesture {
    public static IDLXBridgeMethod create() {
        return new AbstractC505701rI() { // from class: X.01ss
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                BulletContainerView bulletContainerView;
                C1334330kia c1334330kia;
                InterfaceC515701su tabActionResponder;
                InterfaceC505801rJ params = (InterfaceC505801rJ) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                ContextProviderFactory contextProviderFactory = (ContextProviderFactory) bridgeContext.getService(ContextProviderFactory.class);
                if (contextProviderFactory != null) {
                    bulletContainerView = (BulletContainerView) contextProviderFactory.provideInstance(BulletContainerView.class);
                } else {
                    bulletContainerView = null;
                }
                if ((bulletContainerView instanceof C1334330kia) && (c1334330kia = (C1334330kia) bulletContainerView) != null && (tabActionResponder = c1334330kia.getTabActionResponder()) != null) {
                    tabActionResponder.h(params.getEnable().intValue());
                    CompletionBlock.DefaultImpls.onSuccess$default(callback, new InterfaceC505601rH() { // from class: X.01b6
                        @Override // X.InterfaceC505601rH
                        public final void setCode(Number number) {
                        }

                        @Override // X.InterfaceC505601rH
                        public final Number getCode() {
                            return 1;
                        }

                        @Override // com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel
                        public final Map<String, Object> convert() {
                            return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("code", 1));
                        }

                        @Override // com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel
                        public final JSONObject toJSON() {
                            return new JSONObject(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("code", 1)));
                        }
                    }, null, 2, null);
                } else {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "noActionResponder", null, 4, null);
                }
            }
        };
    }
}
