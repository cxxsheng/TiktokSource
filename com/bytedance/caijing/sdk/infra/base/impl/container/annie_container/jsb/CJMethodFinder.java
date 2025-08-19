package com.bytedance.caijing.sdk.infra.base.impl.container.annie_container.jsb;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.protocol.MethodFinder;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class CJMethodFinder extends MethodFinder {
    public static final HashMap<String, IDLXBridgeMethod> LIZIZ;
    public final Map<String, IDLXBridgeMethod> LIZ = null;

    @Override // com.bytedance.sdk.xbridge.cn.protocol.MethodFinder
    public final String getPrefix() {
        return "xbridge3";
    }

    public static final class Companion {
        public /* synthetic */ Companion(int i) {
            this();
        }

        public Companion() {
        }
    }

    static {
        new Companion(0);
        LIZIZ = new HashMap<>();
    }

    public CJMethodFinder(int i) {
    }

    @Override // com.bytedance.sdk.xbridge.cn.protocol.MethodFinder
    public final IDLXBridgeMethod loadMethod(String methodName) {
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        try {
            HashMap<String, IDLXBridgeMethod> map = LIZIZ;
            if (map.containsKey(methodName)) {
                return map.get(methodName);
            }
            Map<String, IDLXBridgeMethod> map2 = this.LIZ;
            if (map2 != null && map2.containsKey(methodName)) {
                return this.LIZ.get(methodName);
            }
            return null;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.cai.sd.inf1.ba.im.con.ann10.js.cjm", "lomet", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }
}
