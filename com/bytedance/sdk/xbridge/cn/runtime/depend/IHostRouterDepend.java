package com.bytedance.sdk.xbridge.cn.runtime.depend;

import android.app.Activity;
import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public interface IHostRouterDepend {
    boolean closeView(IBDXBridgeContext iBDXBridgeContext, String str, boolean z);

    boolean openSchema(IBDXBridgeContext iBDXBridgeContext, String str, Map<String, ? extends Object> map, Context context);

    AbsRouteOpenHandler provideRouteOpenExceptionHandler(IBDXBridgeContext iBDXBridgeContext);

    List<AbsRouteOpenHandler> provideRouteOpenHandlerList(IBDXBridgeContext iBDXBridgeContext);

    public static final class DefaultImpls {
        public static AbsRouteOpenHandler provideRouteOpenExceptionHandler(IHostRouterDepend iHostRouterDepend, IBDXBridgeContext iBDXBridgeContext) {
            return null;
        }

        public static boolean openSchema(IHostRouterDepend iHostRouterDepend, IBDXBridgeContext iBDXBridgeContext, String schema, Map<String, ? extends Object> extraParams, Context context) {
            Activity ownerActivity;
            boolean zOpenSchema;
            Intrinsics.checkNotNullParameter(schema, "schema");
            Intrinsics.checkNotNullParameter(extraParams, "extraParams");
            List<AbsRouteOpenHandler> listProvideRouteOpenHandlerList = iHostRouterDepend.provideRouteOpenHandlerList(iBDXBridgeContext);
            AbsRouteOpenHandler absRouteOpenHandlerProvideRouteOpenExceptionHandler = iHostRouterDepend.provideRouteOpenExceptionHandler(iBDXBridgeContext);
            AbsRouteOpenHandler exceptionHandler = null;
            AbsRouteOpenHandler absRouteOpenHandler = null;
            for (AbsRouteOpenHandler absRouteOpenHandler2 : listProvideRouteOpenHandlerList) {
                if (absRouteOpenHandler == null) {
                    exceptionHandler = absRouteOpenHandler2;
                } else {
                    absRouteOpenHandler.setNextHandler(absRouteOpenHandler2);
                }
                absRouteOpenHandler2.setExceptionHandler(absRouteOpenHandlerProvideRouteOpenExceptionHandler);
                absRouteOpenHandler = absRouteOpenHandler2;
            }
            if (exceptionHandler == null) {
                return false;
            }
            do {
                if (iBDXBridgeContext == null) {
                    ownerActivity = null;
                } else {
                    ownerActivity = iBDXBridgeContext.getOwnerActivity();
                }
                zOpenSchema = exceptionHandler.openSchema(schema, extraParams, ownerActivity);
                if (zOpenSchema) {
                    break;
                }
                try {
                    exceptionHandler = exceptionHandler.getNextHandler();
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.sd.xb.cn.ru.dep.ih", "opsc", "java/lang/Throwable", ProfileManager.VERSION);
                    exceptionHandler = exceptionHandler.getExceptionHandler();
                }
            } while (exceptionHandler != null);
            return zOpenSchema;
        }
    }
}
