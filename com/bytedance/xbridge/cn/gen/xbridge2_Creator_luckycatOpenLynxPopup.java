package com.bytedance.xbridge.cn.gen;

import X.AbstractC1142470fj8;
import android.app.Activity;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.goldbooster_api.dummy.ProxySchemaDummyServiceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public class xbridge2_Creator_luckycatOpenLynxPopup {
    public static IDLXBridgeMethod create() {
        return new AbstractC1142470fj8() { // from class: X.0fj7
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
                InterfaceC1142480fj9 params = (InterfaceC1142480fj9) xBaseParamModel;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                String schema = params.getSchema();
                String str = "";
                if (schema == null) {
                    schema = "";
                }
                String feData = params.getFeData();
                if (feData == null) {
                    feData = "";
                }
                String extra = params.getExtra();
                if (extra != null) {
                    str = extra;
                }
                Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                String strReplaceSchema = ProxySchemaDummyServiceImpl.LIZ().replaceSchema(schema);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("handle, schema=");
                sb.append(schema);
                sb.append(",actualSchema=");
                sb.append(strReplaceSchema);
                sb.append(", feData=");
                sb.append(feData);
                sb.append(", extra=");
                sb.append(str);
                C779860Ubl.LIZJ("luckycatOpenLynxPopup", StringBuilderCache.release(sb));
                InterfaceC5649022a.LIZ.getClass();
                InterfaceC5649022a interfaceC5649022aLIZ = C1140360ffj.LIZ();
                if (interfaceC5649022aLIZ != null) {
                    interfaceC5649022aLIZ.LIZ("luckycatOpenLynxPopup", currentActivity, strReplaceSchema, feData, null, null, null, null);
                }
                CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(InterfaceC1142490fjA.class), null, 2, null);
            }
        };
    }
}
