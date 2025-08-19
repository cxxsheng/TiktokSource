package com.bytedance.xbridge.cn.gen;

import X.AbstractC508201rh;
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
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class xbridge3_Creator_lmt_switch_tab {
    public static IDLXBridgeMethod create() {
        return new AbstractC508201rh() { // from class: X.01sr
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                BulletContainerView bulletContainerView;
                C1334330kia c1334330kia;
                InterfaceC515701su tabActionResponder;
                Integer numValueOf;
                InterfaceC508401rj params = (InterfaceC508401rj) xBaseParamModel;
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
                    Number anchorIndex = params.getAnchorIndex();
                    String anchorTag = params.getAnchorTag();
                    if ((anchorIndex == null || anchorIndex.intValue() < 0) && (anchorTag == null || StringsKt__StringsKt.isBlank(anchorTag))) {
                        CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "both anchorIndex & anchorTag invalid or null", null, 4, null);
                        return;
                    }
                    if (anchorIndex != null) {
                        numValueOf = Integer.valueOf(anchorIndex.intValue());
                    } else {
                        numValueOf = null;
                    }
                    if (!tabActionResponder.C2(new C516101sy(anchorTag, numValueOf))) {
                        CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "switchFailed,no Dst Index or Tag found", null, 4, null);
                        return;
                    } else {
                        CompletionBlock.DefaultImpls.onSuccess$default(callback, new InterfaceC505501rG() { // from class: X.01b7
                            @Override // X.InterfaceC505501rG
                            public final void setCode(Number number) {
                            }

                            @Override // X.InterfaceC505501rG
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
                        return;
                    }
                }
                CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "noActionResponder", null, 4, null);
            }
        };
    }
}
