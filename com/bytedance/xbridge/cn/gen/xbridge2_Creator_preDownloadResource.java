package com.bytedance.xbridge.cn.gen;

import X.AbstractC2336641GRv;
import com.bytedance.ies.bullet.service.base.PreloadConfig;
import com.bytedance.ies.bullet.service.base.PreloadFontConfig;
import com.bytedance.ies.bullet.service.base.PreloadGeckoChannelConfig;
import com.bytedance.ies.bullet.service.base.PreloadImageConfig;
import com.bytedance.ies.bullet.service.base.PreloadJsConfig;
import com.bytedance.ies.bullet.service.base.PreloadVideoConfig;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.ss.android.ugc.aweme.search.utils.SearchDynamicTools;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes20.dex */
public class xbridge2_Creator_preDownloadResource {
    public static IDLXBridgeMethod create() {
        return new AbstractC2336641GRv() { // from class: X.1GRx
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
                InterfaceC2336651GRw params = (InterfaceC2336651GRw) xBaseParamModel;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                SearchDynamicTools searchDynamicTools = SearchDynamicTools.LIZ;
                ArrayList arrayList = new ArrayList();
                for (C1GS2 c1gs2 : params.getGecko_channel()) {
                    arrayList.add(new PreloadGeckoChannelConfig(c1gs2.getChannel(), c1gs2.getPriority().intValue(), c1gs2.getSerial()));
                }
                ArrayList arrayList2 = new ArrayList();
                for (C1GS1 c1gs1 : params.getImage()) {
                    arrayList2.add(new PreloadImageConfig(c1gs1.getUrl(), c1gs1.getPriority().intValue(), c1gs1.getSerial(), c1gs1.getEnableMemory()));
                }
                ArrayList arrayList3 = new ArrayList();
                for (C1GS0 c1gs0 : params.getFont()) {
                    arrayList3.add(new PreloadFontConfig(c1gs0.getUrl(), c1gs0.getPriority().intValue(), c1gs0.getSerial(), c1gs0.getEnableMemory(), c1gs0.getExpire().longValue()));
                }
                ArrayList arrayList4 = new ArrayList();
                for (InterfaceC2336671GRy interfaceC2336671GRy : params.getVideo()) {
                    arrayList4.add(new PreloadVideoConfig(interfaceC2336671GRy.getId(), interfaceC2336671GRy.getH265(), interfaceC2336671GRy.getUri(), interfaceC2336671GRy.getUrl(), interfaceC2336671GRy.getPriority().intValue(), interfaceC2336671GRy.getSerial(), interfaceC2336671GRy.getEnableMemory(), interfaceC2336671GRy.getExpire().longValue()));
                }
                ArrayList arrayList5 = new ArrayList();
                for (InterfaceC2336681GRz interfaceC2336681GRz : params.getJs()) {
                    arrayList5.add(new PreloadJsConfig(interfaceC2336681GRz.getUrl(), interfaceC2336681GRz.getPriority().intValue(), interfaceC2336681GRz.getSerial(), interfaceC2336681GRz.getEnableMemory(), interfaceC2336681GRz.getMemoryPriority(), interfaceC2336681GRz.getExpire().longValue()));
                }
                SearchDynamicTools.LJIILL(new PreloadConfig(arrayList, arrayList2, arrayList3, arrayList4, arrayList5));
                CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(InterfaceC2336601GRr.class)), null, 2, null);
            }
        };
    }
}
