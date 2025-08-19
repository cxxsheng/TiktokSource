package com.bytedance.caijing.sdk.infra.base.impl.container.ttpay_container;

import X.AbstractC1510410pIa;
import X.C1525980phh;
import android.app.Application;
import android.content.Context;
import com.bytedance.caijing.sdk.infra.base.api.container.ttpay_container.ITTPayAnnieContainer;
import com.bytedance.caijing.sdk.infra.base.impl.container.ttpay_container.common.lifecycle.TTPayAnniePageLifecycleService;
import com.bytedance.caijing.sdk.infra.base.impl.container.ttpay_container.common.schema.TTPayAnnieSchemaInterceptor;
import com.bytedance.caijing.sdk.infra.base.impl.container.ttpay_container.common.view.TTPayAnnieViewService;
import com.bytedance.caijing.sdk.infra.base.impl.container.ttpay_container.common.web.TTPayAnnieWebGlobalConfigService;
import com.bytedance.caijing.sdk.infra.base.impl.container.ttpay_container.common.web.TTPayWebKitService;
import com.bytedance.caijing.sdk.infra.base.impl.container.ttpay_container.popup.TTPayAnniePopUpService;
import com.bytedance.ies.bullet.base.BulletSdk;
import com.bytedance.ies.bullet.base.InitializeConfig;
import com.bytedance.ies.bullet.core.common.DebugInfo;
import com.bytedance.ies.bullet.kit.web.service.IWebGlobalConfigService;
import com.bytedance.ies.bullet.service.base.IPopUpService;
import com.bytedance.ies.bullet.service.base.web.IWebKitService;
import com.bytedance.ies.bullet.service.schema.BulletSchemaMonitor;
import com.bytedance.ies.bullet.service.schema.interceptor.BulletInterceptor;
import com.bytedance.ies.bullet.service.sdk.GlobalSchemaConfig;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class TTPayAnnieContainerImpl implements ITTPayAnnieContainer {
    static {
        new Companion(0);
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.container.ttpay_container.ITTPayAnnieContainer
    public final String getBid() {
        return "caijing";
    }

    public static final class Companion {
        public /* synthetic */ Companion(int i) {
            this();
        }

        public Companion() {
        }
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.container.ttpay_container.ITTPayAnnieContainer
    public final void init(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (context instanceof Application) {
            InitializeConfig initializeConfig = new InitializeConfig((Application) context, "caijing");
            DebugInfo debugInfo = new DebugInfo();
            debugInfo.setShowDebugTagView(true);
            debugInfo.setDebugTagPrefix("caijing");
            initializeConfig.setDebugInfo(debugInfo);
            GlobalSchemaConfig globalSchemaConfig = new GlobalSchemaConfig(new BulletSchemaMonitor("caijing"));
            globalSchemaConfig.addInterceptor(new TTPayAnnieSchemaInterceptor());
            globalSchemaConfig.addInterceptor(new BulletInterceptor("caijing"));
            initializeConfig.setSchemaConfig(globalSchemaConfig);
            initializeConfig.addService(IPopUpService.class, new TTPayAnniePopUpService());
            initializeConfig.addService(AbstractC1510410pIa.class, new TTPayAnniePageLifecycleService());
            initializeConfig.addService(IWebKitService.class, new TTPayWebKitService(0));
            initializeConfig.addService(IWebGlobalConfigService.class, new TTPayAnnieWebGlobalConfigService());
            initializeConfig.addService(C1525980phh.class, new TTPayAnnieViewService());
            BulletSdk.INSTANCE.init(initializeConfig);
        }
    }
}
