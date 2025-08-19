package com.bytedance.xbridge.cn.gen;

import X.AbstractC900940ZFx;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* loaded from: classes15.dex */
public class xbridge2_Creator_searchMotionMonitor {
    public static IDLXBridgeMethod create() {
        return new AbstractC900940ZFx() { // from class: X.0ZFy
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel params, CompletionBlock callback, XBridgePlatformType type) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                try {
                    XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(InterfaceC900960ZFz.class));
                    InterfaceC900960ZFz interfaceC900960ZFz = (InterfaceC900960ZFz) xBaseModelCreateXModel;
                    C1162760gFr c1162760gFr = C1162760gFr.LIZ;
                    interfaceC900960ZFz.setAnti_result_click_viewport_x(c1162760gFr.LJI());
                    interfaceC900960ZFz.setAnti_result_click_viewport_y(c1162760gFr.LJII());
                    interfaceC900960ZFz.setAnti_result_click_press_duration(c1162760gFr.LIZLLL());
                    interfaceC900960ZFz.setAnti_result_click_time_diff(c1162760gFr.LIZ());
                    interfaceC900960ZFz.setAnti_result_scroll_duration(c1162760gFr.LJFF());
                    CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.sea.j.xb.id.xse4", "h", "java/lang/Exception", ProfileManager.VERSION);
                    C1166420gLl.LIZ(e, "XSearchMotionMonitorMethod");
                    String message = e.getMessage();
                    if (message == null) {
                        message = "";
                    }
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, message, null, 4, null);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        };
    }
}
