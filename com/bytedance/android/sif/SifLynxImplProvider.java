package com.bytedance.android.sif;

import X.C1541980q7V;
import X.C1542360q87;
import X.C1542370q88;
import X.C1545910qDq;
import X.C497970JYa;
import X.InterfaceC1541530q6m;
import X.InterfaceC1541850q7I;
import X.InterfaceC1542380q89;
import X.InterfaceC1543830qAU;
import X.InterfaceC1545880qDn;
import android.content.Context;
import android.net.Uri;
import android.view.View;
import com.bytedance.android.ad.bridges.log.SifLog;
import com.bytedance.android.sif.initializer.SifBuilder;
import com.bytedance.android.sif.loader.SifLoaderBuilder;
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
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class SifLynxImplProvider implements InterfaceC1541850q7I {
    public static final C1542370q88 Companion = new Object() { // from class: X.0q88
    };
    public static InterfaceC1542380q89 depend;
    public volatile ILynxConfig config;

    public void setDepend(InterfaceC1542380q89 newDepend) {
        Intrinsics.checkNotNullParameter(newDepend, "newDepend");
    }

    @Override // X.InterfaceC1541850q7I
    public LynxPlatformDataProcessor getPlatformDataProcessor() {
        return new LynxPlatformDataProcessor();
    }

    @Override // X.InterfaceC1541850q7I
    public ILynxGlobalConfigService getLynxGlobalConfigService(InterfaceC1545880qDn interfaceC1545880qDn) {
        return new C1545910qDq(interfaceC1545880qDn);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0q87] */
    @Override // X.InterfaceC1541850q7I
    public C1542360q87 getLynxRootContainerDelegate(final InterfaceC1541530q6m rootContainer) {
        Intrinsics.checkNotNullParameter(rootContainer, "rootContainer");
        return new InterfaceC1543830qAU(rootContainer) { // from class: X.0q87
            public final InterfaceC1541530q6m LIZ;

            @Override // X.InterfaceC1543830qAU
            public final void LIZ(Context context, SifLoaderBuilder sifLoaderBuilder) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(sifLoaderBuilder, "sifLoaderBuilder");
            }

            {
                Intrinsics.checkNotNullParameter(rootContainer, "rootContainer");
                this.LIZ = rootContainer;
            }

            @Override // X.InterfaceC1543830qAU
            public final void onLoadUriSuccess(Uri uri, IKitViewService iKitViewService) {
                IContextProvider provider;
                InterfaceC1543700qAH interfaceC1543700qAH;
                AndroidScrollView androidScrollView;
                Intrinsics.checkNotNullParameter(uri, "uri");
                final View viewRealView = null;
                if (iKitViewService != null) {
                    viewRealView = iKitViewService.realView();
                }
                if (!(viewRealView instanceof LynxView)) {
                    return;
                }
                InterfaceC1541530q6m interfaceC1541530q6m = this.LIZ;
                LynxView lynxView = (LynxView) viewRealView;
                Context context = lynxView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "view.context");
                ContextProviderFactory contextProviderFactoryProvideContextProviderFactory = interfaceC1541530q6m.provideContextProviderFactory(context);
                if (contextProviderFactoryProvideContextProviderFactory != null && (provider = contextProviderFactoryProvideContextProviderFactory.getProvider(InterfaceC1543700qAH.class)) != null && (interfaceC1543700qAH = (InterfaceC1543700qAH) provider.provideInstance()) != null) {
                    interfaceC1543700qAH.LJFF();
                    final AbstractC1553150qPW abstractC1553150qPWLIZLLL = interfaceC1543700qAH.LIZLLL();
                    if (abstractC1553150qPWLIZLLL != null) {
                        View viewFindViewByName = lynxView.findViewByName(abstractC1553150qPWLIZLLL.LIZ());
                        if ((viewFindViewByName instanceof AndroidScrollView) && (androidScrollView = (AndroidScrollView) viewFindViewByName) != null) {
                            androidScrollView.setOnScrollListener(new AndroidScrollView.OnScrollListener() { // from class: X.0qPX
                                @Override // com.lynx.tasm.behavior.ui.scroll.AndroidScrollView.OnScrollListener
                                public final void onFling(int i) {
                                }

                                @Override // com.lynx.tasm.behavior.ui.scroll.AndroidScrollView.OnScrollListener
                                public final void onScrollStart() {
                                    abstractC1553150qPWLIZLLL.LIZJ();
                                }

                                @Override // com.lynx.tasm.behavior.ui.scroll.AndroidScrollView.OnScrollListener
                                public final void onScrollStop() {
                                    abstractC1553150qPWLIZLLL.LJ();
                                }

                                @Override // com.lynx.tasm.behavior.ui.scroll.AndroidScrollView.OnScrollListener
                                public final void onScrollStateChanged(int i) {
                                    abstractC1553150qPWLIZLLL.LIZLLL(i);
                                }

                                @Override // com.lynx.tasm.behavior.ui.scroll.AndroidScrollView.OnScrollListener
                                public final void onScrollChanged(int i, int i2, int i3, int i4) {
                                    abstractC1553150qPWLIZLLL.LIZIZ(i, i2, i3, i4, viewRealView.getScaleX(), viewRealView.getScaleY());
                                }
                            });
                        }
                    }
                }
            }
        };
    }

    @Override // X.InterfaceC1541850q7I
    public void registerLynxDataProvider(ContextProviderFactory contextProviderFactory, SifLoaderBuilder sifLoaderBuilder) {
        Map<String, ? extends Object> map;
        if (sifLoaderBuilder != null && (map = sifLoaderBuilder.LJIIZILJ) != null && contextProviderFactory != null) {
            contextProviderFactory.registerHolder(C497970JYa.class, new C497970JYa(map));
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

    @Override // X.InterfaceC1541850q7I
    public void initLynx(ILynxConfig iLynxConfig, SifBuilder sifBuilder) {
        if (iLynxConfig == null || Intrinsics.areEqual(this.config, iLynxConfig)) {
            return;
        }
        synchronized (this) {
            if (Intrinsics.areEqual(this.config, iLynxConfig)) {
                return;
            }
            ServiceCenter.Companion.instance().bind("sif", ILynxKitService.class, new LynxKitService(iLynxConfig, null));
            JSONObject jSONObject = new JSONObject();
            jSONObject.putOpt("lynx_delegate_type", null);
            jSONObject.putOpt("params_for_special", "unify_ad_sdk");
            Lazy lazy = SifLog.LIZ;
            C1541980q7V c1541980q7V = new C1541980q7V();
            c1541980q7V.LJFF = "bdasif_bullet_lynx_delegate";
            c1541980q7V.LIZJ(jSONObject);
            c1541980q7V.LJFF(false);
            this.config = iLynxConfig;
        }
    }
}
