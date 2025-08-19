package com.bytedance.xbridge.cn.gen;

import X.AbstractC1120930fAO;
import android.graphics.Point;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.pendant.ability.GoldPendantService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public class xbridge2_Creator_luckycatGetCoinPendantPosition {
    public static IDLXBridgeMethod create() {
        return new AbstractC1120930fAO() { // from class: X.0fAQ
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel params, CompletionBlock callback, XBridgePlatformType type) {
                Point point;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                InterfaceC1120970fAS interfaceC1120970fAS = (InterfaceC1120970fAS) GoldPendantService.INSTANCE.query(InterfaceC1120970fAS.class);
                if (interfaceC1120970fAS == null || (point = interfaceC1120970fAS.LJLJJI()) == null) {
                    point = new Point(0, 0);
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("pos_x=");
                sb.append(point.x);
                sb.append(", pos_y=");
                sb.append(point.y);
                C779860Ubl.LIZJ("luckycatGetCoinPendantPosition", StringBuilderCache.release(sb));
                XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) InterfaceC1120940fAP.class);
                InterfaceC1120940fAP interfaceC1120940fAP = (InterfaceC1120940fAP) xBaseModelCreateXModel;
                interfaceC1120940fAP.setPosX(Integer.valueOf(point.x));
                interfaceC1120940fAP.setPosY(Integer.valueOf(point.y));
                CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
            }
        };
    }
}
