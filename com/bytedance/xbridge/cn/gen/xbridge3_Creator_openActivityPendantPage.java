package com.bytedance.xbridge.cn.gen;

import X.AbstractC1504220p8b;
import android.app.Activity;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.commerce.model.CommerceActivityStruct;
import com.ss.android.ugc.aweme.commercialize.service.AdRouterTaskFactoryServiceImpl;
import com.ss.android.ugc.aweme.commercialize.service.IAdRouterTaskFactoryService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public class xbridge3_Creator_openActivityPendantPage {
    public static IDLXBridgeMethod create() {
        return new AbstractC1504220p8b() { // from class: X.0qQ1
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                CommerceActivityStruct activityPendant;
                String jumpWebUrl;
                InterfaceC1504230p8c params = (InterfaceC1504230p8c) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Aweme awemeLJI = AwemeService.LJIJI().LJI(params.getSourceAid());
                IAdRouterTaskFactoryService iAdRouterTaskFactoryServiceLIZLLL = C21400218iD.LIZLLL();
                Activity ownerActivity = bridgeContext.getOwnerActivity();
                if (ownerActivity == null) {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, -1, "context is null", null, 4, null);
                    return;
                }
                if (C1975207hj.LIZ(awemeLJI)) {
                    AdRouterTaskFactoryServiceImpl adRouterTaskFactoryServiceImpl = (AdRouterTaskFactoryServiceImpl) iAdRouterTaskFactoryServiceLIZLLL;
                    adRouterTaskFactoryServiceImpl.LJ(adRouterTaskFactoryServiceImpl.LJIIIIZZ(awemeLJI, "draw_ad"), ownerActivity).execute();
                    callback.onSuccess((XBaseResultModel) XBridgeKTXKt.createXModel(InterfaceC1504240p8d.class), "success");
                } else {
                    if (awemeLJI != null && (activityPendant = awemeLJI.getActivityPendant()) != null && (jumpWebUrl = activityPendant.getJumpWebUrl()) != null && jumpWebUrl.length() != 0) {
                        C1554270qRK c1554270qRK = new C1554270qRK();
                        c1554270qRK.LJJIFFI(jumpWebUrl);
                        ((AdRouterTaskFactoryServiceImpl) iAdRouterTaskFactoryServiceLIZLLL).LIZIZ(c1554270qRK.LIZ, ownerActivity).execute();
                        callback.onSuccess((XBaseResultModel) XBridgeKTXKt.createXModel(InterfaceC1504240p8d.class), "success");
                        return;
                    }
                    CompletionBlock.DefaultImpls.onFailure$default(callback, -1, "jump_web_url invalid", null, 4, null);
                }
            }
        };
    }
}
