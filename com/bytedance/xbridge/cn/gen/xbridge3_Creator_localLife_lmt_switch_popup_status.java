package com.bytedance.xbridge.cn.gen;

import X.AbstractC506601rR;
import X.InterfaceC506001rL;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class xbridge3_Creator_localLife_lmt_switch_popup_status {
    public static IDLXBridgeMethod create() {
        return new AbstractC506601rR() { // from class: X.01sq
            public CompletionBlock<InterfaceC506001rL> d;

            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                C1334330kia c1334330kia;
                InterfaceC515701su tabActionResponder;
                InterfaceC506701rS params = (InterfaceC506701rS) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                ContextProviderFactory contextProviderFactory = (ContextProviderFactory) bridgeContext.getService(ContextProviderFactory.class);
                BulletContainerView bulletContainerView = null;
                if (contextProviderFactory != null) {
                    bulletContainerView = (BulletContainerView) contextProviderFactory.provideInstance(BulletContainerView.class);
                }
                if ((bulletContainerView instanceof C1334330kia) && (c1334330kia = (C1334330kia) bulletContainerView) != null && (tabActionResponder = c1334330kia.getTabActionResponder()) != null) {
                    this.d = callback;
                    final WeakReference weakReference = new WeakReference(callback);
                    tabActionResponder.z2(params.isPopup().intValue(), new Function2<Boolean, String, Unit>() { // from class: com.ss.android.ugc.aweme.multitab.jsb.LmtSwitchPopupStatusMethod$handle$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, String str) {
                            String str2 = str;
                            if (bool.booleanValue()) {
                                CompletionBlock<InterfaceC506001rL> completionBlock = weakReference.get();
                                if (completionBlock != null) {
                                    CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, new InterfaceC506001rL() { // from class: X.01b3
                                        @Override // X.InterfaceC506001rL
                                        public final void setCode(Number number) {
                                        }

                                        @Override // X.InterfaceC506001rL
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
                                }
                            } else {
                                CompletionBlock<InterfaceC506001rL> completionBlock2 = weakReference.get();
                                if (completionBlock2 != null) {
                                    if (str2 == null) {
                                        str2 = "";
                                    }
                                    CompletionBlock.DefaultImpls.onFailure$default(completionBlock2, 0, str2, null, 4, null);
                                }
                            }
                            return Unit.INSTANCE;
                        }
                    });
                    return;
                }
                CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "noActionResponder", null, 4, null);
            }
        };
    }
}
