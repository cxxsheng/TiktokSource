package com.bytedance.xbridge.cn.gen;

import X.AbstractC1144620fmb;
import android.text.TextUtils;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes19.dex */
public class xbridge2_Creator_luckycatGetCurrentCityName {
    public static IDLXBridgeMethod create() {
        return new AbstractC1144620fmb() { // from class: X.0fma
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel params, CompletionBlock callback, XBridgePlatformType type) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                String str = C1001400c3b.LIZ;
                if (TextUtils.isEmpty(str) || str.length() >= 3) {
                    str = "同城";
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("cityName=");
                sb.append(str);
                sb.append(", length=");
                sb.append(str.length());
                ALog.d("luckycatGetCurrentCityName", StringBuilderCache.release(sb));
                InterfaceC1144630fmc interfaceC1144630fmc = (InterfaceC1144630fmc) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(InterfaceC1144630fmc.class));
                interfaceC1144630fmc.setCurrentCityName(str);
                CompletionBlock.DefaultImpls.onSuccess$default(callback, interfaceC1144630fmc, null, 2, null);
            }
        };
    }
}
