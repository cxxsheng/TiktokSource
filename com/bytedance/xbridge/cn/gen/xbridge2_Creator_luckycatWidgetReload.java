package com.bytedance.xbridge.cn.gen;

import X.AbstractC1120630f9u;
import android.os.Bundle;
import com.bytedance.android.ug.expore.widget.TaskPageWidgetServiceImpl;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.example.ug.explore.api.widget.AppWidgetKey;
import com.ss.android.agilelogger.ALog;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes19.dex */
public class xbridge2_Creator_luckycatWidgetReload {
    public static IDLXBridgeMethod create() {
        return new AbstractC1120630f9u() { // from class: X.0f9o
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
                InterfaceC1120590f9q params = (InterfaceC1120590f9q) xBaseParamModel;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                String widgetName = params.getWidgetName();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("LuckycatWidgetReloadMethod is called, widgetName = ");
                sb.append(widgetName);
                ALog.i("LuckycatWidgetReloadMethod", StringBuilderCache.release(sb));
                if (C464520I3j.LIZ) {
                    Bundle bundle = new Bundle();
                    bundle.putString("data_from", "luckycatWidgetReload");
                    AppContextManager appContextManager = AppContextManager.INSTANCE;
                    C464620I3t.LIZJ(appContextManager.getApplicationContext(), bundle, AppWidgetKey.TASK_PAGE_MIUI_WIDGET);
                    C464620I3t.LIZJ(appContextManager.getApplicationContext(), bundle, AppWidgetKey.TASK_PAGE_APP_WIDGET);
                    C464620I3t.LIZJ(appContextManager.getApplicationContext(), bundle, AppWidgetKey.TASK_PAGE_APP_WIDGET_11);
                    C464620I3t.LIZJ(appContextManager.getApplicationContext(), bundle, AppWidgetKey.TASK_PAGE_APP_WIDGET_41);
                } else {
                    TaskPageWidgetServiceImpl.LJFF().LJ(AppContextManager.INSTANCE.getApplicationContext());
                }
                ALog.i("LuckycatWidgetReloadMethod", "LuckycatWidgetReloadMethod is called, the result is success.");
                CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(InterfaceC1120640f9v.class)), null, 2, null);
            }
        };
    }
}
