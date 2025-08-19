package com.bytedance.minigame.merge.cpapi.impl.handler.device;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsEnableAccelerometerApiHandler;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class EnableAccelerometerApiHandler extends AbsEnableAccelerometerApiHandler {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EnableAccelerometerApiHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x005e  */
    @Override // com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsEnableAccelerometerApiHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void handleApi(com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsEnableAccelerometerApiHandler.ParamParser r5, final com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo r6) {
        /*
            r4 = this;
            java.lang.String r0 = "paramParser"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = "apiInvokeInfo"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            com.bytedance.bdp.appbase.context.BdpAppContext r1 = r4.getContext()
            java.lang.Class<com.bytedance.minigame.merge.appbase.service.protocol.device.DeviceServiceCn> r0 = com.bytedance.minigame.merge.appbase.service.protocol.device.DeviceServiceCn.class
            com.bytedance.bdp.appbase.context.service.ContextService r0 = r1.getService(r0)
            com.bytedance.minigame.merge.appbase.service.protocol.device.DeviceServiceCn r0 = (com.bytedance.minigame.merge.appbase.service.protocol.device.DeviceServiceCn) r0
            com.bytedance.minigame.merge.appbase.service.protocol.device.manager.ISensorManager r3 = r0.getSensorManager()
            java.lang.Boolean r1 = r5.enable
            java.lang.String r0 = "paramParser.enable"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            boolean r0 = r1.booleanValue()
            if (r0 == 0) goto L65
            java.lang.String r2 = r5.interval
            int r1 = r2.hashCode()
            r0 = 3732(0xe94, float:5.23E-42)
            if (r1 == r0) goto L52
            r0 = 3165170(0x304bf2, float:4.435348E-39)
            if (r1 != r0) goto L5e
            java.lang.String r0 = "game"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L5e
            r0 = 20
        L40:
            r3.setAccelerometerInterval(r0)
            com.bytedance.minigame.merge.cpapi.impl.handler.device.EnableAccelerometerApiHandler$handleApi$1 r0 = new com.bytedance.minigame.merge.cpapi.impl.handler.device.EnableAccelerometerApiHandler$handleApi$1
            r0.<init>()
            boolean r0 = r3.registerCpApiAccelerometerListener(r0)
            if (r0 == 0) goto L61
            r4.callbackOk()
            return
        L52:
            java.lang.String r0 = "ui"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L5e
            r0 = 60
            goto L40
        L5e:
            r0 = 200(0xc8, float:2.8E-43)
            goto L40
        L61:
            r4.callbackSensorDisable()
            return
        L65:
            r3.unregisterCpApiAccelerometerListener()
            r4.callbackOk()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.minigame.merge.cpapi.impl.handler.device.EnableAccelerometerApiHandler.handleApi(com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsEnableAccelerometerApiHandler$ParamParser, com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo):void");
    }
}
