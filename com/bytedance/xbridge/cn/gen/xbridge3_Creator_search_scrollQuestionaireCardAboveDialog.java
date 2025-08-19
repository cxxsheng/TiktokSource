package com.bytedance.xbridge.cn.gen;

import X.AbstractC892420Ysv;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.container.util.ResUtil;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.ss.android.ugc.aweme.discover.ui.search.jsbridge.xbridge.idl_bridges.XSearchScrollQuestionaireCardAboveDialogMethod$handleInner$lynxStruct$1;
import com.ss.android.ugc.aweme.search.dynamic.core.DynamicCardContext;
import com.ss.android.ugc.aweme.search.dynamic.core.DynamicContext;
import com.ss.ugc.android.cachalot.api.ICachalotCard;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public class xbridge3_Creator_search_scrollQuestionaireCardAboveDialog {
    public static IDLXBridgeMethod create() {
        return new AbstractC892420Ysv() { // from class: X.0Ysu
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                InterfaceC891850Ys0 interfaceC891850Ys0;
                int iIntValue;
                ICachalotCard iCachalotCardLLZLLIL;
                CachalotCard cachalotCard;
                View view;
                DynamicContext dynamicContext;
                CachalotContext cachalotContext;
                C0ZHL c0zhl;
                C874120YAt c874120YAt;
                Object next;
                InterfaceC892430Ysw params = (InterfaceC892430Ysw) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                ContextProviderFactory contextProviderFactory = (ContextProviderFactory) bridgeContext.getService(ContextProviderFactory.class);
                FeedStructModel feedStructModelLLZLLLL = null;
                if (contextProviderFactory != null && (dynamicContext = (DynamicContext) contextProviderFactory.provideInstance(DynamicCardContext.class)) != null && (cachalotContext = (CachalotContext) dynamicContext.LIZ("extra_cachalot_context")) != null && (c0zhl = (C0ZHL) cachalotContext.LIZLLL(C0ZHL.class)) != null && (c874120YAt = c0zhl.LIZLLL) != null) {
                    Iterator<T> it = c874120YAt.LIZIZ().iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (next instanceof InterfaceC891850Ys0) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    if (!(next instanceof InterfaceC891850Ys0)) {
                        next = null;
                    }
                    interfaceC891850Ys0 = (InterfaceC891850Ys0) next;
                } else {
                    interfaceC891850Ys0 = null;
                }
                Number providerDocId = params.getProviderDocId();
                if (interfaceC891850Ys0 != null) {
                    feedStructModelLLZLLLL = interfaceC891850Ys0.LLZLLLL(new XSearchScrollQuestionaireCardAboveDialogMethod$handleInner$lynxStruct$1(this), providerDocId.longValue());
                }
                Number heightRatio = params.getHeightRatio();
                int screenHeight = ResUtil.INSTANCE.getScreenHeight();
                if (heightRatio != null) {
                    iIntValue = heightRatio.intValue() * screenHeight;
                } else {
                    iIntValue = 0;
                }
                int i = iIntValue / 100;
                if (feedStructModelLLZLLLL != null && (iCachalotCardLLZLLIL = interfaceC891850Ys0.LLZLLIL(feedStructModelLLZLLLL)) != null && (iCachalotCardLLZLLIL instanceof CachalotCard) && (cachalotCard = (CachalotCard) iCachalotCardLLZLLIL) != null && (view = cachalotCard.getView()) != null) {
                    int[] iArr = new int[2];
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(view, iArr);
                    int height = ((iArr[1] + view.getHeight()) - screenHeight) + i;
                    InterfaceC884120YfX interfaceC884120YfXLJJLIIIJJIZ = interfaceC891850Ys0.LJJLIIIJJIZ();
                    if (interfaceC884120YfXLJJLIIIJJIZ != null) {
                        interfaceC884120YfXLJJLIIIJJIZ.LJ(height);
                    }
                }
            }
        };
    }
}
