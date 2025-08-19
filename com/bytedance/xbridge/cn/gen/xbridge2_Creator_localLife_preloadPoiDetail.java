package com.bytedance.xbridge.cn.gen;

import X.AbstractC1492220opF;
import android.app.Activity;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.ss.android.ugc.aweme.poi.PoiServiceImpl;
import com.ss.android.ugc.aweme.poi.bean.PreloadConfig;
import com.ss.android.ugc.aweme.poi.dcard.DCard;
import com.ss.android.ugc.aweme.poi.dcard.DCardVHDelegate;
import com.ss.android.ugc.aweme.poi.service.IPoiService;
import com.ss.android.ugc.aweme.poi.settings.PoiAnchorPreloadAb;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public class xbridge2_Creator_localLife_preloadPoiDetail {
    public static IDLXBridgeMethod create() {
        return new AbstractC1492220opF() { // from class: X.0opZ
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
                PreloadConfig.Switch r0;
                long jLIZIZ;
                Activity topActivity;
                boolean zBooleanValue;
                DCard dCard;
                InterfaceC1492240opH params = (InterfaceC1492240opH) xBaseParamModel;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                DCardVHDelegate dCardVHDelegate = (DCardVHDelegate) C1012160cKx.LIZJ(this, DCardVHDelegate.class);
                C982180bYb c982180bYb = new C982180bYb();
                int iIntValue = params.getPreloadConfig().getSmartPrefetchType().intValue();
                if (iIntValue != 0) {
                    if (iIntValue != 1) {
                        if (iIntValue != 2) {
                            if (iIntValue != 3) {
                                r0 = PreloadConfig.Switch.OFF;
                            } else {
                                r0 = PreloadConfig.Switch.RRE_REQUEST_AND_RENDER;
                            }
                        } else {
                            r0 = PreloadConfig.Switch.ONLY_PRE_LOAD;
                        }
                    } else {
                        r0 = PreloadConfig.Switch.ONLY_PRE_REQUEST;
                    }
                } else {
                    r0 = PreloadConfig.Switch.OFF;
                }
                c982180bYb.LIZJ(r0);
                Number cacheDuration = params.getPreloadConfig().getCacheDuration();
                if (cacheDuration != null) {
                    jLIZIZ = cacheDuration.longValue();
                } else {
                    jLIZIZ = PoiAnchorPreloadAb.LIZLLL().LIZIZ();
                }
                c982180bYb.LIZLLL = jLIZIZ;
                c982180bYb.LIZIZ(params.getScene(), params.getMethod());
                PreloadConfig preloadConfigLIZ = c982180bYb.LIZ();
                IPoiService iPoiServiceLLJJJJLIIL = PoiServiceImpl.LLJJJJLIIL();
                if (dCardVHDelegate == null || (dCard = dCardVHDelegate.LIZLLL) == null || (topActivity = dCard.LIZ) == null) {
                    topActivity = ActivityStack.getTopActivity();
                }
                String schema = params.getSchema();
                Boolean pageStyleIsHalf = params.getPreloadConfig().getPageStyleIsHalf();
                if (pageStyleIsHalf != null) {
                    zBooleanValue = pageStyleIsHalf.booleanValue();
                } else {
                    zBooleanValue = false;
                }
                iPoiServiceLLJJJJLIIL.LLJJIJI(topActivity, preloadConfigLIZ, schema, "{\n  \"source\" : \"smart\"\n}", zBooleanValue, params.getExtraParams());
                XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) InterfaceC1492210opE.class);
                ((InterfaceC1492210opE) xBaseModelCreateXModel).setCode(1);
                CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
            }
        };
    }
}
