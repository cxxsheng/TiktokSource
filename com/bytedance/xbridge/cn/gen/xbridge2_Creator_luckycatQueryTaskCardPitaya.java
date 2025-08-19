package com.bytedance.xbridge.cn.gen;

import X.AbstractC1144690fmi;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.downgradeimpl.DowngradeFeedTaskGuideService;
import com.ss.android.ugc.aweme.goldbooster.commontaskcard.FeedTaskCardModel;
import com.ss.android.ugc.aweme.goldbooster.taskguidecard.FeedTaskGuideCardManager;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes19.dex */
public class xbridge2_Creator_luckycatQueryTaskCardPitaya {
    public static IDLXBridgeMethod create() {
        return new AbstractC1144690fmi() { // from class: X.0fmh
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel params, CompletionBlock callback, XBridgePlatformType type) {
                String str;
                boolean z;
                String str2;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                if (DowngradeFeedTaskGuideService.LIZ().isUseNewFeedCardFrame()) {
                    str = FeedTaskCardModel.LJI;
                } else {
                    str = FeedTaskGuideCardManager.LIZLLL;
                }
                if (DowngradeFeedTaskGuideService.LIZ().isUseNewFeedCardFrame()) {
                    z = FeedTaskCardModel.LJFF;
                } else {
                    z = FeedTaskGuideCardManager.LIZJ;
                }
                if (z) {
                    str2 = ProfileManager.VERSION;
                } else {
                    str2 = "0";
                }
                String strLIZIZ = C1146630fpq.LIZIZ();
                InterfaceC1144700fmj interfaceC1144700fmj = (InterfaceC1144700fmj) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(InterfaceC1144700fmj.class));
                interfaceC1144700fmj.setPitayaTraceId(str);
                interfaceC1144700fmj.setPitayaPull(str2);
                interfaceC1144700fmj.setLogId(strLIZIZ);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("pitayaTraceId = ");
                sb.append(str);
                sb.append(", isPitayaPull = ");
                sb.append(str2);
                sb.append(", xTTLogId = ");
                sb.append(strLIZIZ);
                ALog.i("LuckycatQueryTaskCardPitayaMethod", StringBuilderCache.release(sb));
                CompletionBlock.DefaultImpls.onSuccess$default(callback, interfaceC1144700fmj, null, 2, null);
            }
        };
    }
}
