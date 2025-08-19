package com.bytedance.sdk.xbridge.cn.ui;

import X.AbstractC1499040p0F;
import X.C1499110p0M;

/* loaded from: classes26.dex */
public final class XConfigureStatusBarMethod extends AbstractC1499040p0F {
    @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod, com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
    public final boolean canRunInBackground() {
        return false;
    }

    public enum StatusBarStyle {
        DARK("dark"),
        LIGHT("light"),
        UNKNOWN(null);

        public static final C1499110p0M Companion = new C1499110p0M();
        public final String style;

        public final String getStyle() {
            return this.style;
        }

        StatusBarStyle(String str) {
            this.style = str;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:116:0x0230 A[Catch: Exception -> 0x024e, TryCatch #0 {Exception -> 0x024e, blocks: (B:101:0x01f2, B:103:0x01ff, B:105:0x020a, B:109:0x0220, B:110:0x0224, B:114:0x022b, B:116:0x0230, B:121:0x023d, B:123:0x0243, B:120:0x0239, B:124:0x0246), top: B:129:0x01f2 }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00bf A[Catch: Exception -> 0x010a, TryCatch #1 {Exception -> 0x010a, blocks: (B:9:0x004d, B:11:0x005a, B:13:0x0065, B:15:0x007c, B:16:0x0080, B:29:0x00b3, B:31:0x00bf, B:33:0x00c5, B:35:0x00cb, B:37:0x00d1, B:43:0x00e8, B:45:0x00ee, B:47:0x00f4, B:38:0x00d4, B:40:0x00de, B:42:0x00e4, B:23:0x008d, B:25:0x009c, B:26:0x00a1, B:27:0x00ac), top: B:130:0x004d, inners: #2 }] */
    @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handle(com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext r18, com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel r19, com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock r20) {
        /*
            Method dump skipped, instructions count: 632
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.xbridge.cn.ui.XConfigureStatusBarMethod.handle(com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext, com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel, com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock):void");
    }
}
