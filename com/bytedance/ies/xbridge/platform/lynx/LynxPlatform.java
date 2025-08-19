package com.bytedance.ies.xbridge.platform.lynx;

import X.C1516250pS0;
import X.C1516290pS4;
import com.bytedance.ies.xbridge.XBridgePlatform;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XReadableMap;
import java.util.Map;

/* loaded from: classes26.dex */
public class LynxPlatform extends XBridgePlatform {
    public final XBridgePlatformType LIZ = XBridgePlatformType.LYNX;

    @Override // com.bytedance.ies.xbridge.XBridgePlatform
    public final XBridgePlatformType getType() {
        return this.LIZ;
    }

    @Override // com.bytedance.ies.xbridge.XBridgePlatform
    public XReadableMap createXReadableMap(Map<String, ? extends Object> map) {
        if (map == null) {
            return null;
        }
        return new C1516250pS0(C1516290pS4.LIZIZ(map));
    }
}
