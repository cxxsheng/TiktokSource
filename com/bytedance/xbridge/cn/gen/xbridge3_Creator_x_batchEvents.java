package com.bytedance.xbridge.cn.gen;

import X.AbstractC1496410ow0;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public class xbridge3_Creator_x_batchEvents {
    public static IDLXBridgeMethod create() {
        return new AbstractC1496410ow0() { // from class: X.0ow3
            public final String d = "invalid Parameter";

            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                IBulletContainer iBulletContainer;
                InterfaceC1496450ow4 params = (InterfaceC1496450ow4) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                try {
                    if (params.getActionList().isEmpty()) {
                        CompletionBlock.DefaultImpls.onFailure$default(callback, -3, null, null, 6, null);
                        return;
                    }
                    String actionType = params.getActionType();
                    List<InterfaceC1496460ow5> actionList = params.getActionList();
                    if (actionList != null && !actionList.isEmpty()) {
                        Iterator<T> it = actionList.iterator();
                        while (it.hasNext()) {
                            if (((InterfaceC1496460ow5) it.next()).getMethodName().length() == 0) {
                                CompletionBlock.DefaultImpls.onFailure$default(callback, -3, this.d, null, 4, null);
                                return;
                            }
                        }
                        ContextProviderFactory contextProviderFactory = (ContextProviderFactory) bridgeContext.getService(ContextProviderFactory.class);
                        if (contextProviderFactory != null && (iBulletContainer = (IBulletContainer) contextProviderFactory.provideInstance(IBulletContainer.class)) != null) {
                            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(actionList, 10));
                            Iterator<T> it2 = actionList.iterator();
                            while (it2.hasNext()) {
                                arrayList.add(((InterfaceC1496460ow5) it2.next()).getMethodName());
                            }
                            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(actionList, 10));
                            Iterator<T> it3 = actionList.iterator();
                            while (it3.hasNext()) {
                                arrayList2.add(new JSONObject(((InterfaceC1496460ow5) it3.next()).getParams()));
                            }
                            iBulletContainer.addEventObserver(actionType, arrayList, arrayList2);
                        }
                        CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(InterfaceC1496420ow1.class)), null, 2, null);
                        return;
                    }
                    CompletionBlock.DefaultImpls.onFailure$default(callback, -3, this.d, null, 4, null);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.sd.xb.cn.fra1.xba", "h", "java/lang/Exception", ProfileManager.VERSION);
                    CompletionBlock.DefaultImpls.onFailure$default(callback, -3, null, null, 6, null);
                }
            }
        };
    }
}
