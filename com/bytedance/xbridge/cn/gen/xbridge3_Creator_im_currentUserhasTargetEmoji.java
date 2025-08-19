package com.bytedance.xbridge.cn.gen;

import X.C0KDH;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import kotlin.jvm.JvmStatic;

/* loaded from: classes5.dex */
public final class xbridge3_Creator_im_currentUserhasTargetEmoji {
    public static final xbridge3_Creator_im_currentUserhasTargetEmoji INSTANCE = new xbridge3_Creator_im_currentUserhasTargetEmoji();

    @JvmStatic
    public static final IDLXBridgeMethod create() {
        return new C0KDH() { // from class: X.0KDJ
            /* JADX WARN: Removed duplicated region for block: B:8:0x0038  */
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void handle(com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext r5, com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel r6, com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock r7) {
                /*
                    r4 = this;
                    java.lang.String r0 = "bridgeContext"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
                    java.lang.String r0 = "params"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
                    java.lang.String r0 = "callback"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
                    com.im.platform.PlatformAbility r0 = com.im.platform.PlatformAbility.LIZIZ
                    X.0vPb r0 = r0.getAccount()
                    com.ss.android.ugc.aweme.profile.model.User r1 = r0.getCurUser()
                    java.lang.Class<X.0KDI> r0 = X.C0KDI.class
                    com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel r3 = com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt.createXModel(r0)
                    r2 = r3
                    X.0KDI r2 = (X.C0KDI) r2
                    if (r1 == 0) goto L38
                    int r1 = r1.elfEmojiStatus
                    r0 = 1
                    if (r1 != r0) goto L38
                L29:
                    java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
                    r2.setHasAdd(r0)
                    com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel r3 = (com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel) r3
                    r1 = 2
                    r0 = 0
                    com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock.DefaultImpls.onSuccess$default(r7, r3, r0, r1, r0)
                    return
                L38:
                    r0 = 0
                    goto L29
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C0KDJ.handle(com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext, com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel, com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock):void");
            }
        };
    }
}
