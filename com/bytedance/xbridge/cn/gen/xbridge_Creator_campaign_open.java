package com.bytedance.xbridge.cn.gen;

import X.C1148300fsX;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.ui.common.BulletCardView;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XCollectionsKt;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.ug.FlowerMemoryService;
import com.ss.android.ugc.aweme.ug.IFlowerMemoryService;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public class xbridge_Creator_campaign_open {
    public static XBridgeMethod create() {
        return new C1148300fsX() { // from class: X.0fsa
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod, com.bytedance.ies.xbridge.XBridgeMethod, com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
            public final void release() {
            }

            @Override // X.C1148300fsX, com.bytedance.ies.xbridge.XBridgeMethod
            public final void handle(XReadableMap params, XBridgeMethod.Callback callback, XBridgePlatformType type) {
                IFlowerMemoryService iFlowerMemoryServiceLIZJ;
                IFlowerMemoryService iFlowerMemoryServiceLIZJ2;
                BulletCardView bulletCardView;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                Object objProvideContext = provideContext(Context.class);
                String strOptString = XCollectionsKt.optString(params, "schema", "");
                if (objProvideContext != null && !TextUtils.isEmpty(strOptString)) {
                    String strOptString2 = XCollectionsKt.optString(params, "memoryLevel", "");
                    Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IFlowerMemoryService.class, false);
                    if (serviceFromMap != null) {
                        iFlowerMemoryServiceLIZJ = (IFlowerMemoryService) serviceFromMap;
                    } else {
                        iFlowerMemoryServiceLIZJ = FlowerMemoryService.LIZJ();
                    }
                    boolean zLIZIZ = iFlowerMemoryServiceLIZJ.LIZIZ(strOptString2);
                    CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("js_call: memoryLevel=");
                    sb.append(strOptString2);
                    sb.append(", isLowMemory=");
                    sb.append(zLIZIZ);
                    campaignLogger.d("CampaignOpenMemMethod", StringBuilderCache.release(sb));
                    if (zLIZIZ) {
                        ContextProviderFactory contextProviderFactory = (ContextProviderFactory) provideContext(ContextProviderFactory.class);
                        if (contextProviderFactory != null && (bulletCardView = (BulletCardView) contextProviderFactory.provideInstance(BulletContainerView.class)) != null) {
                            bulletCardView.removeKitView();
                        }
                        String strOptString3 = XCollectionsKt.optString(params, "enterFrom", "");
                        if ((strOptString3 == null || strOptString3.length() == 0) && strOptString != null && strOptString.length() != 0 && (strOptString3 = Uri.parse(strOptString).getQueryParameter("enter_from")) == null) {
                            strOptString3 = "";
                        }
                        Object serviceFromMap2 = MonsterSingleTon.getServiceFromMap(IFlowerMemoryService.class, false);
                        if (serviceFromMap2 != null) {
                            iFlowerMemoryServiceLIZJ2 = (IFlowerMemoryService) serviceFromMap2;
                        } else {
                            iFlowerMemoryServiceLIZJ2 = FlowerMemoryService.LIZJ();
                        }
                        iFlowerMemoryServiceLIZJ2.LIZ(strOptString2, strOptString3);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("success monitor event, memoryLeval: ");
                        sb2.append(strOptString2);
                        sb2.append(" enterFrom: ");
                        sb2.append(strOptString3);
                        campaignLogger.d("CampaignOpenMemMethod", StringBuilderCache.release(sb2));
                    }
                    super.handle(params, callback, type);
                    return;
                }
                XCoreBridgeMethod.onFailure$default(this, callback, -3, "Context not provided in host or schema is empty", null, 8, null);
            }
        };
    }
}
