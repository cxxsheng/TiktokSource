package com.bytedance.xbridge.cn.gen;

import X.AbstractC1120810fAC;
import com.bytedance.android.ug.expore.widget.TaskPageWidgetServiceImpl;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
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
public class xbridge2_Creator_luckycatQueryWidgetIsInstalled {
    public static IDLXBridgeMethod create() {
        return new AbstractC1120810fAC() { // from class: X.0fAB
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
                InterfaceC1120830fAE params = (InterfaceC1120830fAE) xBaseParamModel;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                String widgetName = params.getWidgetName();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("LuckycatQueryWidgetIsInstalledMethod is called, widgetName = ");
                sb.append(widgetName);
                ALog.i("LuckycatQueryWidgetIsInstalledMethod", StringBuilderCache.release(sb));
                boolean zLIZ = TaskPageWidgetServiceImpl.LJFF().LIZ(AppContextManager.INSTANCE.getApplicationContext());
                String taskKey = TaskPageWidgetServiceImpl.LJFF().getTaskKey();
                InterfaceC1120820fAD interfaceC1120820fAD = (InterfaceC1120820fAD) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(InterfaceC1120820fAD.class));
                interfaceC1120820fAD.setWidgetInstalled(Boolean.valueOf(zLIZ));
                interfaceC1120820fAD.setTaskKey(taskKey);
                CompletionBlock.DefaultImpls.onSuccess$default(callback, interfaceC1120820fAD, null, 2, null);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("LuckycatQueryWidgetIsInstalledMethod is called, hasWidgetInstalled = ");
                sb2.append(zLIZ);
                sb2.append(", taskKey = ");
                sb2.append(taskKey);
                sb2.append(", the result is success.");
                ALog.i("LuckycatQueryWidgetIsInstalledMethod", StringBuilderCache.release(sb2));
            }
        };
    }
}
