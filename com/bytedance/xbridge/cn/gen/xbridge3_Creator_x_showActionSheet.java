package com.bytedance.xbridge.cn.gen;

import X.AbstractC1501410p44;
import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.bytedance.sdk.xbridge.cn.runtime.depend.ActionSheetBuilder;
import com.bytedance.sdk.xbridge.cn.runtime.depend.ActionSheetBuilderAction;
import com.bytedance.sdk.xbridge.cn.runtime.depend.IHostStyleUIDepend;
import com.bytedance.sdk.xbridge.cn.runtime.depend.ShowActionSheetListener;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* loaded from: classes26.dex */
public class xbridge3_Creator_x_showActionSheet {
    public static IDLXBridgeMethod create() {
        return new AbstractC1501410p44() { // from class: X.0p4A
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod, com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
            public final boolean canRunInBackground() {
                return false;
            }

            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, final CompletionBlock callback) {
                Boolean boolShowActionSheet;
                InterfaceC1501460p49 params = (InterfaceC1501460p49) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Activity ownerActivity = bridgeContext.getOwnerActivity();
                if (ownerActivity != null && (ownerActivity instanceof FragmentActivity)) {
                    String title = params.getTitle();
                    String subtitle = params.getSubtitle();
                    ArrayList arrayList = new ArrayList();
                    for (InterfaceC1501480p4B interfaceC1501480p4B : params.getActions()) {
                        arrayList.add(new ActionSheetBuilderAction(interfaceC1501480p4B.getTitle(), interfaceC1501480p4B.getSubtitle(), interfaceC1501480p4B.getType()));
                    }
                    ShowActionSheetListener showActionSheetListener = new ShowActionSheetListener() { // from class: X.0p46
                        @Override // com.bytedance.sdk.xbridge.cn.runtime.depend.ShowActionSheetListener
                        public final void onDismiss() {
                            CompletionBlock<InterfaceC1501420p45> completionBlock = callback;
                            XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(InterfaceC1501420p45.class));
                            ((InterfaceC1501420p45) xBaseModelCreateXModel).setAction("dismiss");
                            CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
                        }

                        @Override // com.bytedance.sdk.xbridge.cn.runtime.depend.ShowActionSheetListener
                        public final void onSelect(int i) {
                            CompletionBlock<InterfaceC1501420p45> completionBlock = callback;
                            XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(InterfaceC1501420p45.class));
                            InterfaceC1501420p45 interfaceC1501420p45 = (InterfaceC1501420p45) xBaseModelCreateXModel;
                            interfaceC1501420p45.setAction("select");
                            InterfaceC1501440p47 interfaceC1501440p47 = (InterfaceC1501440p47) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(InterfaceC1501440p47.class));
                            interfaceC1501440p47.setIndex(Integer.valueOf(i));
                            interfaceC1501420p45.setDetail(interfaceC1501440p47);
                            CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
                        }
                    };
                    IHostStyleUIDepend iHostStyleUIDependLJII = C0KVJ.LJII(bridgeContext);
                    if (iHostStyleUIDependLJII != null) {
                        boolShowActionSheet = iHostStyleUIDependLJII.showActionSheet(new ActionSheetBuilder(ownerActivity, title, subtitle, arrayList), showActionSheetListener);
                    } else {
                        boolShowActionSheet = null;
                    }
                    if (!Intrinsics.areEqual(boolShowActionSheet, Boolean.TRUE)) {
                        CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "Failed to show actionSheet in host", null, 4, null);
                        return;
                    }
                    return;
                }
                CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "Context not provided in host", null, 4, null);
            }
        };
    }
}
