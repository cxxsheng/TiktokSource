package com.bytedance.sdk.xbridge.cn.platform.lynx;

import com.bytedance.sdk.xbridge.cn.PlatformType;
import com.bytedance.sdk.xbridge.cn.registry.core.BaseBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.service.JSEventDelegate;
import com.lynx.react.bridge.JavaOnlyArray;
import com.lynx.tasm.LynxView;
import com.lynx.tasm.TemplateData;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class LynxBridgeContext extends BaseBDXBridgeContext {
    public final JSEventDelegate jsEventDelegate;
    public final PlatformType platformType;
    public final LynxView view;

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.IBDXContainerContext
    public JSEventDelegate getJsEventDelegate() {
        return this.jsEventDelegate;
    }

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.IBDXContainerContext
    public PlatformType getPlatformType() {
        return this.platformType;
    }

    public final LynxView getLynxView() {
        return (LynxView) getEngineView();
    }

    public final void updateData(TemplateData templateData) {
        Intrinsics.checkNotNullParameter(templateData, "templateData");
        this.view.updateData(templateData);
    }

    public final void sendGlobalEvent(String name, JavaOnlyArray params) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(params, "params");
        this.view.sendGlobalEvent(name, params);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LynxBridgeContext(String containerID, LynxView view, JSEventDelegate jsEventDelegate, String namespace, PlatformType platformType) {
        super(containerID, view, namespace);
        Intrinsics.checkNotNullParameter(containerID, "containerID");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(jsEventDelegate, "jsEventDelegate");
        Intrinsics.checkNotNullParameter(namespace, "namespace");
        Intrinsics.checkNotNullParameter(platformType, "platformType");
        this.view = view;
        this.jsEventDelegate = jsEventDelegate;
        this.platformType = platformType;
    }
}
