package com.bytedance.xbridge.cn.gen;

import X.AbstractC516401t1;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* loaded from: classes.dex */
public class xbridge3_Creator_lmt_check_tab_show_status {
    public static IDLXBridgeMethod create() {
        return new AbstractC516401t1() { // from class: X.01t0
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel params, CompletionBlock callback) {
                BulletContainerView bulletContainerView;
                C1334330kia c1334330kia;
                InterfaceC515701su tabActionResponder;
                String str;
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
                    boolean zD2 = tabActionResponder.D2(c1334330kia);
                    XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(InterfaceC516501t2.class));
                    InterfaceC516501t2 interfaceC516501t2 = (InterfaceC516501t2) xBaseModelCreateXModel;
                    interfaceC516501t2.setCode(1);
                    if (zD2) {
                        str = "appear";
                    } else {
                        str = "disappear";
                    }
                    interfaceC516501t2.setStatus(str);
                    CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
                    return;
                }
                CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "noActionResponder", null, 4, null);
            }
        };
    }
}
