package com.bytedance.xbridge.cn.gen;

import X.AbstractC1152060fyb;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager;
import com.bytedance.ug.sdk.luckycat.impl.model.PageLoadReason;
import java.util.LinkedHashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public class xbridge_Creator_luckycatReloadUrl {
    public static XBridgeMethod create() {
        return new AbstractC1152060fyb() { // from class: X.0fyA
            public final String a = "luckycatReloadUrl";

            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final String getName() {
                return this.a;
            }

            @Override // X.AbstractC1151130fx6
            public final void LIZ(XReadableMap xReadableMap, C1151110fx4 c1151110fx4, XBridgePlatformType xBridgePlatformType) {
                Unit unit;
                try {
                    InterfaceC1152050fya interfaceC1152050fyaLIZIZ = LIZIZ();
                    if (interfaceC1152050fyaLIZIZ != null) {
                        PageLoadReason pageLoadReason = PageLoadReason.PAGE_RELOAD;
                        String currentUrl = interfaceC1152050fyaLIZIZ.getCurrentUrl();
                        C1157710g7i viewPageHook = interfaceC1152050fyaLIZIZ.getViewPageHook();
                        if (viewPageHook != null) {
                            viewPageHook.LJIILLIIL(currentUrl, pageLoadReason);
                            LuckyCatConfigManager luckyCatConfigManager = LuckyCatConfigManager.getInstance();
                            Intrinsics.checkExpressionValueIsNotNull(luckyCatConfigManager, "LuckyCatConfigManager.getInstance()");
                            viewPageHook.LJIJI(luckyCatConfigManager.isLynxInited());
                        }
                        interfaceC1152050fyaLIZIZ.loadUrl(pageLoadReason);
                        unit = Unit.INSTANCE;
                    } else {
                        unit = null;
                    }
                    Result.m1866constructorimpl(unit);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.con.js.xb.luc44", "h", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
                c1151110fx4.invoke(C1151070fx0.LIZJ("", new LinkedHashMap()));
            }
        };
    }
}
