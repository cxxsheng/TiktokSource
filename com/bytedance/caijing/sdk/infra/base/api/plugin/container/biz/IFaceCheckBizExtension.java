package com.bytedance.caijing.sdk.infra.base.api.plugin.container.biz;

import com.bytedance.caijing.sdk.infra.base.api.plugin.container.biz.base.ContainerContext;
import com.bytedance.caijing.sdk.infra.base.api.plugin.container.biz.base.IBizExtension;
import com.bytedance.caijing.sdk.infra.base.api.plugin.container.biz.extension.IPageLifecycle;
import com.bytedance.caijing.sdk.infra.base.api.plugin.container.biz.extension.IWebGlobalConfigService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public interface IFaceCheckBizExtension extends IBizExtension {

    public static final class DefaultImpls {
        public static IPageLifecycle getLifecycle(IFaceCheckBizExtension iFaceCheckBizExtension, ContainerContext containerContext) {
            Intrinsics.checkNotNullParameter(containerContext, "containerContext");
            return IBizExtension.DefaultImpls.getLifecycle(iFaceCheckBizExtension, containerContext);
        }

        public static IWebGlobalConfigService getWebGlobalConfigService(IFaceCheckBizExtension iFaceCheckBizExtension, ContainerContext containerContext) {
            Intrinsics.checkNotNullParameter(containerContext, "containerContext");
            return IBizExtension.DefaultImpls.getWebGlobalConfigService(iFaceCheckBizExtension, containerContext);
        }
    }
}
