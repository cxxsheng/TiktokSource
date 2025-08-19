package com.bytedance.xbridge.cn.gen;

import X.C16VE;
import android.view.View;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.context.XContextProviderFactory;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public class xbridge2_Creator_wakeUpDitoView {
    public static IDLXBridgeMethod create() {
        return new C16VE() { // from class: X.16VC
            public final BaseDitoView<?> LIZJ(View view) {
                View view2 = null;
                if (view == null) {
                    return null;
                }
                if (view instanceof BaseDitoView) {
                    return (BaseDitoView) view;
                }
                Object parent = view.getParent();
                if (parent instanceof View) {
                    view2 = (View) parent;
                }
                return LIZJ(view2);
            }

            /* JADX WARN: Type inference failed for: r1v6, types: [X.16VD, com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod] */
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
                ContextProviderFactory contextProviderFactory;
                IBulletContainer iBulletContainer;
                IKitViewService kitView;
                C16VF params = (C16VF) xBaseParamModel;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                if (C1491220ond.LIZ()) {
                    ?? r1 = new C16VE() { // from class: X.16VD
                        public final com.bytedance.locallife.dito.core.BaseDitoView<?> LIZJ(View view) {
                            View view2 = null;
                            if (view == null) {
                                return null;
                            }
                            if (view instanceof com.bytedance.locallife.dito.core.BaseDitoView) {
                                return (com.bytedance.locallife.dito.core.BaseDitoView) view;
                            }
                            Object parent = view.getParent();
                            if (parent instanceof View) {
                                view2 = (View) parent;
                            }
                            return LIZJ(view2);
                        }

                        @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
                        /* renamed from: LIZLLL, reason: merged with bridge method [inline-methods] */
                        public final void handle(C16VF params2, CompletionBlock<C16VG> callback2, XBridgePlatformType type2) {
                            ContextProviderFactory contextProviderFactory2;
                            IBulletContainer iBulletContainer2;
                            IKitViewService kitView2;
                            Intrinsics.checkNotNullParameter(params2, "params");
                            Intrinsics.checkNotNullParameter(callback2, "callback");
                            Intrinsics.checkNotNullParameter(type2, "type");
                            XContextProviderFactory contextProviderFactory3 = getContextProviderFactory();
                            View viewRealView = null;
                            if (contextProviderFactory3 != null && (contextProviderFactory2 = (ContextProviderFactory) contextProviderFactory3.provideInstance(ContextProviderFactory.class)) != null && (iBulletContainer2 = (IBulletContainer) contextProviderFactory2.provideInstance(IBulletContainer.class)) != null && (kitView2 = iBulletContainer2.getKitView()) != null) {
                                viewRealView = kitView2.realView();
                            }
                            com.bytedance.locallife.dito.core.BaseDitoView<?> baseDitoViewLIZJ = LIZJ(viewRealView);
                            if (baseDitoViewLIZJ == null) {
                                CompletionBlock.DefaultImpls.onFailure$default(callback2, 0, "", null, 4, null);
                                return;
                            }
                            C1906020zaf c1906020zafLJJII = baseDitoViewLIZJ.getDitoViewModel().LJJII(params2.getExtraData(), params2.getNodeTag());
                            if (c1906020zafLJJII.LIZ) {
                                callback2.onSuccess((XBaseResultModel) XBridgeKTXKt.createXModel(C16VG.class), c1906020zafLJJII.LIZIZ);
                            } else {
                                CompletionBlock.DefaultImpls.onFailure$default(callback2, 0, c1906020zafLJJII.LIZIZ, null, 4, null);
                            }
                        }
                    };
                    r1.setProviderFactory(getContextProviderFactory());
                    r1.handle(params, callback, type);
                    return;
                }
                XContextProviderFactory contextProviderFactory2 = getContextProviderFactory();
                View viewRealView = null;
                if (contextProviderFactory2 != null && (contextProviderFactory = (ContextProviderFactory) contextProviderFactory2.provideInstance(ContextProviderFactory.class)) != null && (iBulletContainer = (IBulletContainer) contextProviderFactory.provideInstance(IBulletContainer.class)) != null && (kitView = iBulletContainer.getKitView()) != null) {
                    viewRealView = kitView.realView();
                }
                BaseDitoView<?> baseDitoViewLIZJ = LIZJ(viewRealView);
                if (baseDitoViewLIZJ == null) {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "", null, 4, null);
                    return;
                }
                C1905900zaT c1905900zaTLJJ = baseDitoViewLIZJ.getDitoViewModel().LJJ(params.getExtraData(), params.getNodeTag());
                if (c1905900zaTLJJ.LIZ) {
                    callback.onSuccess((XBaseResultModel) XBridgeKTXKt.createXModel(C16VG.class), c1905900zaTLJJ.LIZIZ);
                } else {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, c1905900zaTLJJ.LIZIZ, null, 4, null);
                }
            }
        };
    }
}
