package com.bytedance.caijing.sdk.infra.base.api.plugin.container.biz.base;

import com.bytedance.caijing.sdk.infra.base.api.plugin.container.biz.extension.IPageLifecycle;
import com.bytedance.caijing.sdk.infra.base.api.plugin.container.biz.extension.IWebGlobalConfigService;
import com.bytedance.caijing.sdk.infra.base.core.di.ICJService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public interface IBizExtension extends ICJService {

    public static final class DefaultImpls {
        public static IPageLifecycle getLifecycle(IBizExtension iBizExtension, ContainerContext containerContext) {
            Intrinsics.checkNotNullParameter(containerContext, "containerContext");
            return null;
        }

        public static IWebGlobalConfigService getWebGlobalConfigService(IBizExtension iBizExtension, ContainerContext containerContext) {
            Intrinsics.checkNotNullParameter(containerContext, "containerContext");
            return null;
        }
    }

    String getBizName();

    IPageLifecycle getLifecycle(ContainerContext containerContext);

    IWebGlobalConfigService getWebGlobalConfigService(ContainerContext containerContext);
}
