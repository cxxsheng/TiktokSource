package com.bytedance.xbridge.cn.gen;

import X.AbstractC517430KAw;
import android.os.Build;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.example.ug.explore.api.experiment.CantAutoExpandScreenSpaceDevice;
import com.example.ug.explore.api.experiment.TaskPageWidgetCommonConfig;
import com.example.ug.explore.api.experiment.TaskPageWidgetCommonSettings;
import com.ss.android.agilelogger.ALog;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes5.dex */
public class xbridge3_Creator_ug_luckycatIsSupportAutoExpandScreenSpace {
    public static IDLXBridgeMethod create() {
        return new AbstractC517430KAw() { // from class: X.0KDM
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel params, CompletionBlock callback) {
                int i;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                List<CantAutoExpandScreenSpaceDevice> cantAutoExpandScreenSpaceDevices = ((TaskPageWidgetCommonConfig) TaskPageWidgetCommonSettings.LIZIZ.getValue()).getCantAutoExpandScreenSpaceDevices();
                if (cantAutoExpandScreenSpaceDevices != null) {
                    for (CantAutoExpandScreenSpaceDevice cantAutoExpandScreenSpaceDevice : cantAutoExpandScreenSpaceDevices) {
                        String brandName = cantAutoExpandScreenSpaceDevice.getBrandName();
                        int lowVersion = cantAutoExpandScreenSpaceDevice.getLowVersion();
                        int highVersion = cantAutoExpandScreenSpaceDevice.getHighVersion();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("brandName=");
                        sb.append(brandName);
                        sb.append(", lowVersion=");
                        sb.append(lowVersion);
                        sb.append(", highVersion=");
                        sb.append(highVersion);
                        ALog.i("UgLuckycatIsSupportAutoExpandScreenSpaceMethod", StringBuilderCache.release(sb));
                        if (StringsKt__StringsJVMKt.equals(Build.BRAND, brandName, true) && (i = Build.VERSION.SDK_INT) >= lowVersion && (highVersion == -1 || highVersion >= i)) {
                            CompletionBlock.DefaultImpls.onFailure$default(callback, 0, null, null, 6, null);
                            return;
                        }
                    }
                }
                CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(InterfaceC517450KAy.class)), null, 2, null);
            }
        };
    }
}
