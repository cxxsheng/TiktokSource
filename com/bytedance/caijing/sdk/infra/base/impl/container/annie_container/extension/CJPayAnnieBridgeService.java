package com.bytedance.caijing.sdk.infra.base.impl.container.annie_container.extension;

import X.C1430090nD2;
import X.C1430110nD4;
import X.C1430120nD5;
import android.app.Activity;
import com.bytedance.caijing.sdk.infra.base.api.container.annie_container.IPageConfig;
import com.bytedance.caijing.sdk.infra.base.api.plugin.container.IEventCallback;
import com.bytedance.caijing.sdk.infra.base.api.plugin.container.PlugInContainerService;
import com.bytedance.caijing.sdk.infra.base.core.di.CJServiceManager;
import com.bytedance.caijing.sdk.infra.base.impl.container.annie_container.jsb.CJMethodFinder;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.core.container.IBulletActivityWrapper;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.core.kit.service.BaseBridgeService;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.core.model.context.IContextProvider;
import com.bytedance.ies.bullet.service.schema.ISchemaData;
import com.bytedance.ies.bullet.service.sdk.param.BooleanParam;
import com.bytedance.ies.bullet.service.sdk.param.StringParam;
import com.bytedance.sdk.xbridge.cn.protocol.MethodFinder;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class CJPayAnnieBridgeService extends BaseBridgeService {
    static {
        new Companion(0);
    }

    @Override // com.bytedance.ies.bullet.core.kit.service.BaseBridgeService
    public final boolean useWebXBridge3() {
        return true;
    }

    @Override // com.bytedance.ies.bullet.core.kit.service.BaseBridgeService
    public final boolean useXBridge3() {
        return true;
    }

    public static final class Companion {
        public /* synthetic */ Companion(int i) {
            this();
        }

        public Companion() {
        }
    }

    @Override // com.bytedance.ies.bullet.core.kit.service.BaseBridgeService
    public final List<IDLXBridgeMethod> createStatefulBridges(final ContextProviderFactory providerFactory) {
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        providerFactory.registerProvider(IPageConfig.class, new IContextProvider<IPageConfig>() { // from class: com.bytedance.caijing.sdk.infra.base.impl.container.annie_container.extension.CJPayAnnieBridgeService.createStatefulBridges.1
            public final CJPayAnniePageConfig a = new CJPayAnniePageConfig();

            @Override // com.bytedance.ies.bullet.core.model.context.IContextProvider
            public final IPageConfig provideInstance() {
                return this.a;
            }

            @Override // com.bytedance.ies.bullet.service.base.IReleasable, com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
            public final void release() {
                this.a.getClass();
            }
        });
        PlugInContainerService plugInContainerService = (PlugInContainerService) CJServiceManager.INSTANCE.getService(PlugInContainerService.class);
        if (plugInContainerService != null) {
            plugInContainerService.registerCJPayFinishAllH5Event(new IEventCallback() { // from class: com.bytedance.caijing.sdk.infra.base.impl.container.annie_container.extension.CJPayAnnieBridgeService.createStatefulBridges.2
                @Override // com.bytedance.caijing.sdk.infra.base.api.plugin.container.IEventCallback
                public void onEvent() {
                    IBulletActivityWrapper activityWrapper;
                    Activity activity;
                    ISchemaData schemaData;
                    IBulletContainer iBulletContainer = (IBulletContainer) providerFactory.provideInstance(IBulletContainer.class);
                    String value = null;
                    if (iBulletContainer != null && (activityWrapper = iBulletContainer.getActivityWrapper()) != null && (activity = activityWrapper.getActivity()) != null) {
                        BulletContext bulletContext = (BulletContext) providerFactory.provideInstance(BulletContext.class);
                        if (bulletContext != null && (schemaData = bulletContext.getSchemaData()) != null) {
                            value = new StringParam(schemaData, "is_cj_web_scan", null).getValue();
                        }
                        if (!Intrinsics.areEqual(value, ProfileManager.VERSION) && !activity.isFinishing()) {
                            activity.finish();
                            activity.overridePendingTransition(0, 0);
                        }
                    }
                }
            });
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // com.bytedance.ies.bullet.core.kit.service.BaseBridgeService, com.bytedance.ies.bullet.core.kit.service.IBridgeService
    public final List<MethodFinder> createMethodFinder(ContextProviderFactory providerFactory) {
        ISchemaData schemaData;
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        BulletContext bulletContext = (BulletContext) providerFactory.provideInstance(BulletContext.class);
        Boolean value = null;
        if (bulletContext != null && (schemaData = bulletContext.getSchemaData()) != null) {
            value = new BooleanParam(schemaData, "cj_use_default_bridge", null).getValue();
        }
        if (value != null && value.booleanValue()) {
            return CollectionsKt__CollectionsKt.mutableListOf(new C1430110nD4(providerFactory), new C1430090nD2(providerFactory), new C1430120nD5(providerFactory));
        }
        return CollectionsKt__CollectionsJVMKt.listOf(new CJMethodFinder(0));
    }
}
