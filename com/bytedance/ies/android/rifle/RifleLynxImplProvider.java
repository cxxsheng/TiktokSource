package com.bytedance.ies.android.rifle;

import X.C1533040pt5;
import X.C1542030q7a;
import X.C1542070q7e;
import X.C497980JYb;
import X.InterfaceC1515550pQs;
import X.InterfaceC1526700pir;
import X.InterfaceC1541330q6S;
import X.InterfaceC1543990qAk;
import android.content.Context;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.ies.android.rifle.initializer.depend.business.BaseLynxInnerViewScrollListener;
import com.bytedance.ies.android.rifle.initializer.depend.business.ILynxBehaviorProvider;
import com.bytedance.ies.android.rifle.initializer.depend.business.ILynxInnerViewTouchListener;
import com.bytedance.ies.android.rifle.loader.RifleLoaderBuilder;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.core.model.context.IContextProvider;
import com.bytedance.ies.bullet.kit.lynx.service.ILynxGlobalConfigService;
import com.bytedance.ies.bullet.lynx.LynxKitService;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.base.impl.ServiceCenter;
import com.bytedance.ies.bullet.service.base.lynx.ILynxConfig;
import com.bytedance.ies.bullet.service.base.lynx.ILynxKitService;
import com.bytedance.ies.lynx.lynx_adapter.wrapper.LynxInitDataWrapper;
import com.bytedance.ies.xbridge.platform.lynx.LynxPlatformDataProcessor;
import com.lynx.tasm.LynxView;
import com.lynx.tasm.behavior.ui.scroll.AndroidScrollView;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class RifleLynxImplProvider implements InterfaceC1526700pir {
    public static final C1533040pt5 Companion = new Object() { // from class: X.0pt5
    };
    public static InterfaceC1515550pQs depend;
    public volatile ILynxConfig config;

    @Override // X.InterfaceC1526700pir
    public LynxPlatformDataProcessor getPlatformDataProcessor() {
        return new LynxPlatformDataProcessor();
    }

    @Override // X.InterfaceC1526700pir
    public void setDepend(InterfaceC1515550pQs interfaceC1515550pQs) {
        depend = interfaceC1515550pQs;
    }

    @Override // X.InterfaceC1526700pir
    public ILynxGlobalConfigService getLynxGlobalConfigService(ILynxBehaviorProvider iLynxBehaviorProvider) {
        return new C1542030q7a(iLynxBehaviorProvider);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0q7e] */
    @Override // X.InterfaceC1526700pir
    public C1542070q7e getLynxRootContainerDelegate(final InterfaceC1541330q6S interfaceC1541330q6S) {
        return new InterfaceC1543990qAk(interfaceC1541330q6S) { // from class: X.0q7e
            public final InterfaceC1541330q6S LIZ;

            @Override // X.InterfaceC1543990qAk
            public final void config() {
            }

            {
                this.LIZ = interfaceC1541330q6S;
            }

            @Override // X.InterfaceC1543990qAk
            public final void LIZ(IKitViewService iKitViewService) {
                final View viewRealView;
                IContextProvider provider;
                InterfaceC1542060q7d interfaceC1542060q7d;
                final BaseLynxInnerViewScrollListener baseLynxInnerViewScrollListenerLIZLLL;
                View viewFindViewByName;
                View view = null;
                if (iKitViewService != null) {
                    viewRealView = iKitViewService.realView();
                } else {
                    viewRealView = null;
                }
                if (!(viewRealView instanceof LynxView)) {
                    return;
                }
                InterfaceC1541330q6S interfaceC1541330q6S2 = this.LIZ;
                LynxView lynxView = (LynxView) viewRealView;
                Context context = lynxView.getContext();
                Intrinsics.checkExpressionValueIsNotNull(context, "view.context");
                ContextProviderFactory contextProviderFactoryProvideContextProviderFactory = interfaceC1541330q6S2.provideContextProviderFactory(context);
                if (contextProviderFactoryProvideContextProviderFactory != null && (provider = contextProviderFactoryProvideContextProviderFactory.getProvider(InterfaceC1542060q7d.class)) != null && (interfaceC1542060q7d = (InterfaceC1542060q7d) provider.provideInstance()) != null) {
                    ILynxInnerViewTouchListener iLynxInnerViewTouchListenerLJFF = interfaceC1542060q7d.LJFF();
                    if (iLynxInnerViewTouchListenerLJFF != null && (viewFindViewByName = lynxView.findViewByName(iLynxInnerViewTouchListenerLJFF.getInnerViewName())) != null) {
                        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(viewFindViewByName, iLynxInnerViewTouchListenerLJFF.getTouchListener());
                    }
                    if (interfaceC1542060q7d != null && (baseLynxInnerViewScrollListenerLIZLLL = interfaceC1542060q7d.LIZLLL()) != null) {
                        View viewFindViewByName2 = lynxView.findViewByName(baseLynxInnerViewScrollListenerLIZLLL.getInnerViewName());
                        if (viewFindViewByName2 instanceof AndroidScrollView) {
                            view = viewFindViewByName2;
                        }
                        AndroidScrollView androidScrollView = (AndroidScrollView) view;
                        if (androidScrollView != null) {
                            androidScrollView.setOnScrollListener(new AndroidScrollView.OnScrollListener() { // from class: X.0qRB
                                @Override // com.lynx.tasm.behavior.ui.scroll.AndroidScrollView.OnScrollListener
                                public final void onFling(int i) {
                                }

                                @Override // com.lynx.tasm.behavior.ui.scroll.AndroidScrollView.OnScrollListener
                                public final void onScrollStart() {
                                    baseLynxInnerViewScrollListenerLIZLLL.onScrollStart();
                                }

                                @Override // com.lynx.tasm.behavior.ui.scroll.AndroidScrollView.OnScrollListener
                                public final void onScrollStop() {
                                    baseLynxInnerViewScrollListenerLIZLLL.onScrollStop();
                                }

                                @Override // com.lynx.tasm.behavior.ui.scroll.AndroidScrollView.OnScrollListener
                                public final void onScrollStateChanged(int i) {
                                    baseLynxInnerViewScrollListenerLIZLLL.onScrollStateChanged(i);
                                }

                                @Override // com.lynx.tasm.behavior.ui.scroll.AndroidScrollView.OnScrollListener
                                public final void onScrollChanged(int i, int i2, int i3, int i4) {
                                    baseLynxInnerViewScrollListenerLIZLLL.onScrollChanged(i, i2, i3, i4, viewRealView.getScaleX(), viewRealView.getScaleY());
                                }
                            });
                        }
                    }
                }
            }
        };
    }

    @Override // X.InterfaceC1526700pir
    public void initLynx(ILynxConfig iLynxConfig) {
        if (iLynxConfig == null || Intrinsics.areEqual(this.config, iLynxConfig)) {
            return;
        }
        synchronized (this) {
            if (Intrinsics.areEqual(this.config, iLynxConfig)) {
                return;
            }
            ServiceCenter.Companion.instance().bind("Rifle", ILynxKitService.class, new LynxKitService(iLynxConfig, null));
            this.config = iLynxConfig;
        }
    }

    @Override // X.InterfaceC1526700pir
    public void registerLynxDataProvider(ContextProviderFactory contextProviderFactory, RifleLoaderBuilder rifleLoaderBuilder) {
        Map<String, ? extends Object> map;
        if (rifleLoaderBuilder != null && (map = rifleLoaderBuilder.LJJII) != null && contextProviderFactory != null) {
            contextProviderFactory.registerHolder(C497980JYb.class, new C497980JYb(map));
        }
    }

    private final LynxInitDataWrapper mergeData(LynxInitDataWrapper lynxInitDataWrapper, Map<String, ? extends Object> map) {
        if (map != null) {
            for (Map.Entry<String, ? extends Object> entry : map.entrySet()) {
                lynxInitDataWrapper.put(entry.getKey(), entry.getValue());
            }
        }
        return lynxInitDataWrapper;
    }
}
