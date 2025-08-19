package com.bytedance.xbridge.cn.gen;

import android.view.View;
import com.bytedance.android.monitorV2.lynx.LynxViewMonitor;
import com.bytedance.android.monitorV2.lynx.impl.LynxViewDataManager;
import com.bytedance.android.monitorV2.lynx.impl.LynxViewNavigationDataManager;
import com.bytedance.android.monitorV2.util.ExceptionUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.lynx.tasm.LynxView;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public class xbridge3_Creator_hunterCheckLynxBlank {
    public static IDLXBridgeMethod create() {
        return new w() { // from class: X.1GVI
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel params, CompletionBlock callback) {
                LynxView lynxView;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                View engineView = bridgeContext.getEngineView();
                if ((engineView instanceof LynxView) && (lynxView = (LynxView) engineView) != null) {
                    LynxViewMonitor instance = LynxViewMonitor.Companion.getINSTANCE();
                    C20321614Wt c20321614Wt = new C20321614Wt(callback);
                    instance.getClass();
                    try {
                        LynxViewDataManager lynxViewDataManagerLIZ = LynxViewDataManager.j.LIZ(lynxView, null);
                        lynxViewDataManagerLIZ.getClass();
                        LynxViewNavigationDataManager lynxViewNavigationDataManager = lynxViewDataManagerLIZ.d;
                        if (lynxViewNavigationDataManager == null) {
                            LynxView lynxViewLIZJ = lynxViewDataManagerLIZ.LIZJ();
                            if (lynxViewLIZJ != null) {
                                c20321614Wt.onDetectCost(lynxViewLIZJ, "0", 0L, 0L);
                                c20321614Wt.onDetectResult(lynxViewLIZJ, "0", 0.0f);
                                return;
                            }
                            return;
                        }
                        Intrinsics.checkNotNull(lynxViewNavigationDataManager);
                        lynxViewNavigationDataManager.LJFF(c20321614Wt, "hunter");
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.mon1.ly.lyn37", "hbla1det1", "java/lang/Throwable", ProfileManager.VERSION);
                        ExceptionUtil.handleException(th);
                    }
                }
            }
        };
    }
}
