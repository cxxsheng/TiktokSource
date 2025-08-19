package com.bytedance.caijing.sdk.infra.base.api.plugin.container.biz;

import com.bytedance.caijing.sdk.infra.base.api.plugin.container.biz.base.ContainerContext;
import com.bytedance.caijing.sdk.infra.base.api.plugin.container.biz.base.IBizExtension;
import com.bytedance.caijing.sdk.infra.base.api.plugin.container.biz.extension.IPageLifecycle;
import com.bytedance.caijing.sdk.infra.base.api.plugin.container.biz.extension.IWebGlobalConfigService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public interface IWxPayBizExtension extends IBizExtension {

    public static final class DefaultImpls {
        public static IPageLifecycle getLifecycle(IWxPayBizExtension iWxPayBizExtension, ContainerContext containerContext) {
            Intrinsics.checkNotNullParameter(containerContext, "containerContext");
            return IBizExtension.DefaultImpls.getLifecycle(iWxPayBizExtension, containerContext);
        }

        public static IWebGlobalConfigService getWebGlobalConfigService(IWxPayBizExtension iWxPayBizExtension, ContainerContext containerContext) {
            Intrinsics.checkNotNullParameter(containerContext, "containerContext");
            return IBizExtension.DefaultImpls.getWebGlobalConfigService(iWxPayBizExtension, containerContext);
        }
    }
}
