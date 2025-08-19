package com.bytedance.caijing.sdk.infra.base.impl.container.annie_container;

import X.AbstractC1510410pIa;
import X.C1525980phh;
import android.app.Application;
import android.content.Context;
import com.bytedance.caijing.sdk.infra.base.api.container.ICJPayAnnieService;
import com.bytedance.caijing.sdk.infra.base.impl.container.annie_container.extension.CJPayAnnieBridgeService;
import com.bytedance.caijing.sdk.infra.base.impl.container.annie_container.extension.CJPayAnniePageLifecycleService;
import com.bytedance.caijing.sdk.infra.base.impl.container.annie_container.extension.CJPayAnniePopUpService;
import com.bytedance.caijing.sdk.infra.base.impl.container.annie_container.extension.CJPayAnnieViewService;
import com.bytedance.caijing.sdk.infra.base.impl.container.annie_container.extension.CJPayAnnieWebGlobalConfigService;
import com.bytedance.caijing.sdk.infra.base.impl.container.annie_container.extension.CJPayAnnieWebKitService;
import com.bytedance.caijing.sdk.infra.base.impl.container.annie_container.util.CJPayChannelBundleParser;
import com.bytedance.caijing.sdk.infra.base.impl.container.xelement.XElementHelper;
import com.bytedance.caijing.sdk.infra.base.impl.container.xelement.keyboard.CJKeyboardBehavior;
import com.bytedance.ies.bullet.base.BulletSdk;
import com.bytedance.ies.bullet.base.InitializeConfig;
import com.bytedance.ies.bullet.core.common.DebugInfo;
import com.bytedance.ies.bullet.core.kit.service.IBridgeService;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.kit.web.service.IWebGlobalConfigService;
import com.bytedance.ies.bullet.service.base.IPopUpService;
import com.bytedance.ies.bullet.service.base.MonitorConfig;
import com.bytedance.ies.bullet.service.base.resourceloader.config.ResourceLoaderConfig;
import com.bytedance.ies.bullet.service.base.web.IWebKitService;
import com.bytedance.ies.bullet.service.schema.BulletSchemaMonitor;
import com.bytedance.ies.bullet.service.schema.interceptor.BulletInterceptor;
import com.bytedance.ies.bullet.service.sdk.GlobalSchemaConfig;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class CJPayAnnieServiceImpl implements ICJPayAnnieService {
    static {
        new Companion(0);
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.container.ICJPayAnnieService
    public final String getBid() {
        return "cjpay";
    }

    public static final class Companion {
        public /* synthetic */ Companion(int i) {
            this();
        }

        public Companion() {
        }
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.container.ICJPayAnnieService
    public final List<Object> getXElement(Object obj) {
        ContextProviderFactory contextProviderFactory;
        if (obj instanceof ContextProviderFactory) {
            contextProviderFactory = (ContextProviderFactory) obj;
        } else {
            contextProviderFactory = null;
        }
        XElementHelper.LIZ.getClass();
        return CollectionsKt__CollectionsJVMKt.listOf(new CJKeyboardBehavior(contextProviderFactory));
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.container.ICJPayAnnieService
    public final void init(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (context instanceof Application) {
            InitializeConfig initializeConfig = new InitializeConfig((Application) context, "cjpay");
            DebugInfo debugInfo = new DebugInfo();
            debugInfo.setShowDebugTagView(true);
            debugInfo.setDebugTagPrefix("cjpay");
            initializeConfig.setDebugInfo(debugInfo);
            GlobalSchemaConfig globalSchemaConfig = new GlobalSchemaConfig(new BulletSchemaMonitor("cjpay"));
            globalSchemaConfig.addInterceptor(new CJPayAnnieSchemaInterceptor());
            globalSchemaConfig.addInterceptor(new BulletInterceptor("cjpay"));
            initializeConfig.setSchemaConfig(globalSchemaConfig);
            MonitorConfig monitorConfig = new MonitorConfig("Annie");
            monitorConfig.setVirtualAID("88888");
            monitorConfig.setInjectBrowser(false);
            initializeConfig.setMonitorReportConfig(monitorConfig);
            CJPayChannelBundleParser.LIZ.getClass();
            ResourceLoaderConfig resourceLoaderConfigLIZ = CJPayChannelBundleParser.LIZ();
            if (resourceLoaderConfigLIZ != null) {
                initializeConfig.setResourceLoaderConfig(resourceLoaderConfigLIZ);
            }
            initializeConfig.addService(IWebGlobalConfigService.class, new CJPayAnnieWebGlobalConfigService());
            initializeConfig.addService(IBridgeService.class, new CJPayAnnieBridgeService());
            initializeConfig.addService(IWebKitService.class, new CJPayAnnieWebKitService(0));
            initializeConfig.addService(C1525980phh.class, new CJPayAnnieViewService());
            initializeConfig.addService(IPopUpService.class, new CJPayAnniePopUpService());
            initializeConfig.addService(AbstractC1510410pIa.class, new CJPayAnniePageLifecycleService());
            BulletSdk.INSTANCE.init(initializeConfig);
        }
    }
}
