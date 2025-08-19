package com.bytedance.xbridge.cn.gen;

import X.AbstractC1121010fAW;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;

/* loaded from: classes19.dex */
public class xbridge2_Creator_checkWidgetInstallation {
    public static IDLXBridgeMethod create() {
        return new AbstractC1121010fAW() { // from class: X.0fAV
            /* JADX WARN: Removed duplicated region for block: B:14:0x0066  */
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void handle(com.bytedance.ies.xbridge.model.idl.XBaseParamModel r12, com.bytedance.ies.xbridge.model.idl.CompletionBlock r13, com.bytedance.ies.xbridge.XBridgePlatformType r14) {
                /*
                    r11 = this;
                    X.0fAX r12 = (X.InterfaceC1121020fAX) r12
                    java.lang.String r0 = "params"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
                    java.lang.String r0 = "callback"
                    r5 = r13
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
                    java.lang.String r0 = "type"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r14, r0)
                    java.lang.Class<com.example.ug.explore.api.widget.AppWidgetKey> r1 = com.example.ug.explore.api.widget.AppWidgetKey.class
                    java.lang.String r0 = r12.getKey()
                    com.google.common.base.Optional r4 = com.google.common.base.Enums.getIfPresent(r1, r0)
                    if (r4 == 0) goto L85
                    com.bytedance.ies.xbridge.utils.XBridgeResultModelArguments r1 = com.bytedance.ies.xbridge.utils.XBridgeResultModelArguments.INSTANCE
                    java.lang.Class<X.0fAY> r0 = X.InterfaceC1121030fAY.class
                    com.bytedance.ies.xbridge.model.idl.XBaseModel r2 = r1.createModel(r0)
                    r3 = r2
                    X.0fAY r3 = (X.InterfaceC1121030fAY) r3
                    java.lang.Object r1 = r4.orNull()
                    com.example.ug.explore.api.widget.AppWidgetKey r1 = (com.example.ug.explore.api.widget.AppWidgetKey) r1
                    com.example.ug.explore.api.widget.AppWidgetKey r0 = com.example.ug.explore.api.widget.AppWidgetKey.LIVE_WIDGET
                    if (r1 != r0) goto L68
                    com.example.ug.explore.api.widget.utils.AppWidgetUtils r0 = com.example.ug.explore.api.widget.utils.AppWidgetUtils.LIZ
                    r0.getClass()
                    com.example.ug.explore.api.widget.utils.InstallStatusUtil r1 = com.example.ug.explore.api.widget.utils.AppWidgetUtils.LIZIZ()
                    com.example.ug.explore.api.widget.AppWidgetKey r0 = com.example.ug.explore.api.widget.AppWidgetKey.LIVE_SMALL_APP_WIDGET
                    r1.getClass()
                    boolean r0 = com.example.ug.explore.api.widget.utils.InstallStatusUtil.LJIIIIZZ(r0)
                    if (r0 != 0) goto L66
                    com.example.ug.explore.api.widget.utils.InstallStatusUtil r1 = com.example.ug.explore.api.widget.utils.AppWidgetUtils.LIZIZ()
                    com.example.ug.explore.api.widget.AppWidgetKey r0 = com.example.ug.explore.api.widget.AppWidgetKey.LIVE_MEDIUM_APP_WIDGET
                    r1.getClass()
                    boolean r0 = com.example.ug.explore.api.widget.utils.InstallStatusUtil.LJIIIIZZ(r0)
                    if (r0 != 0) goto L66
                    r0 = 0
                L57:
                    java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
                    r3.setInstalled(r0)
                L5e:
                    com.bytedance.ies.xbridge.model.idl.XBaseResultModel r2 = (com.bytedance.ies.xbridge.model.idl.XBaseResultModel) r2
                    r1 = 2
                    r0 = 0
                    com.bytedance.ies.xbridge.model.idl.CompletionBlock.DefaultImpls.onSuccess$default(r5, r2, r0, r1, r0)
                    return
                L66:
                    r0 = 1
                    goto L57
                L68:
                    if (r1 != 0) goto L70
                    java.lang.Boolean r0 = java.lang.Boolean.FALSE
                L6c:
                    r3.setInstalled(r0)
                    goto L5e
                L70:
                    com.example.ug.explore.api.widget.utils.AppWidgetUtils r0 = com.example.ug.explore.api.widget.utils.AppWidgetUtils.LIZ
                    r0.getClass()
                    com.example.ug.explore.api.widget.utils.InstallStatusUtil r0 = com.example.ug.explore.api.widget.utils.AppWidgetUtils.LIZIZ()
                    r0.getClass()
                    boolean r0 = com.example.ug.explore.api.widget.utils.InstallStatusUtil.LJIIIIZZ(r1)
                    java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
                    goto L6c
                L85:
                    r6 = -1
                    java.lang.String r7 = "widget not exist"
                    r8 = 0
                    r9 = 4
                    r10 = r8
                    com.bytedance.ies.xbridge.model.idl.CompletionBlock.DefaultImpls.onFailure$default(r5, r6, r7, r8, r9, r10)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1121000fAV.handle(com.bytedance.ies.xbridge.model.idl.XBaseParamModel, com.bytedance.ies.xbridge.model.idl.CompletionBlock, com.bytedance.ies.xbridge.XBridgePlatformType):void");
            }
        };
    }
}
