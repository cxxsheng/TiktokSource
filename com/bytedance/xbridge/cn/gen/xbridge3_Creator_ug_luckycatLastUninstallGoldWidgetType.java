package com.bytedance.xbridge.cn.gen;

import X.AbstractC1120740fA5;
import com.bytedance.android.ug.expore.widget.TaskPageWidgetServiceImpl;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.example.ug.explore.api.widget.ITaskPageWidgetService;
import com.ss.android.agilelogger.ALog;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* loaded from: classes19.dex */
public class xbridge3_Creator_ug_luckycatLastUninstallGoldWidgetType {
    public static IDLXBridgeMethod create() {
        return new AbstractC1120740fA5() { // from class: X.0fA4
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel params, CompletionBlock callback) {
                String strLIZIZ;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                ITaskPageWidgetService iTaskPageWidgetServiceLJFF = TaskPageWidgetServiceImpl.LJFF();
                if (iTaskPageWidgetServiceLJFF == null || (strLIZIZ = iTaskPageWidgetServiceLJFF.LIZIZ()) == null) {
                    strLIZIZ = "";
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("uninstallType=");
                sb.append(strLIZIZ);
                ALog.i("UgLuckycatLastUninstallGoldWidgetTypeMethod", StringBuilderCache.release(sb));
                XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(InterfaceC1120750fA6.class));
                ((InterfaceC1120750fA6) xBaseModelCreateXModel).setWidgetName(strLIZIZ);
                CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
            }
        };
    }
}
