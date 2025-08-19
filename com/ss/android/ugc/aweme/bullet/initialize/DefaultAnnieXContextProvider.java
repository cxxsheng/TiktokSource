package com.ss.android.ugc.aweme.bullet.initialize;

import X.C790200UsR;
import X.C917670ZsY;
import android.content.Context;
import android.view.View;
import com.bytedance.android.annie.api.card.IHybridComponent;
import com.bytedance.android.annie.bridge.JSBridgeManager;
import com.bytedance.android.annie.param.AnnieXLiveContext;
import com.bytedance.android.anniex.ability.service.IAnnieXContextProvider;
import com.bytedance.android.anniex.monitor.MonitorManager;
import com.bytedance.android.bcm.api.model.BcmRawChain;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.live.browser.IBaseBrowserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.jsb.IExternalBrowserService;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.impl.BaseBulletService;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import com.bytedance.sdk.xbridge.cn.service.IContainerInstance;
import com.ss.android.common.applog.AppLog;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class DefaultAnnieXContextProvider extends BaseBulletService implements IAnnieXContextProvider {
    @Override // com.bytedance.android.anniex.ability.service.IAnnieXContextProvider
    public final C790200UsR LJJL() {
        ILiveOuterService iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL();
        if (iLiveOuterServiceLLLLLLIL != null && iLiveOuterServiceLLLLLLIL.inLivingRoom()) {
            return new C790200UsR();
        }
        return null;
    }

    @Override // com.bytedance.android.anniex.ability.service.IAnnieXContextProvider
    public final void LJJIII(StringBuilder sb) {
        Intrinsics.checkNotNullParameter(sb, "sb");
        AppLog.appendCommonParams(sb, false);
    }

    @Override // com.bytedance.android.anniex.ability.service.IAnnieXContextProvider
    public final HashSet<String> LJIIJJI(String bid) {
        Intrinsics.checkNotNullParameter(bid, "bid");
        if (Intrinsics.areEqual(bid, "webcast")) {
            HashSet<String> hashSet = new HashSet<>();
            hashSet.add("webviewControl");
            return hashSet;
        }
        return null;
    }

    @Override // com.bytedance.android.anniex.ability.service.IAnnieXContextProvider
    public final boolean LJIIJ(String bid) {
        Intrinsics.checkNotNullParameter(bid, "bid");
        if (Intrinsics.areEqual(bid, "webcast")) {
            ILiveOuterService iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL();
            if (iLiveOuterServiceLLLLLLIL != null && !iLiveOuterServiceLLLLLLIL.LIZIZ() && !iLiveOuterServiceLLLLLLIL.LJLLLL()) {
                iLiveOuterServiceLLLLLLIL.LLJJL(new C917670ZsY("anniex"));
            }
            if (ServiceManager.getService(IExternalBrowserService.class) == null) {
                ServiceManager.getService(IBaseBrowserService.class);
            }
            IExternalBrowserService iExternalBrowserService = (IExternalBrowserService) ServiceManager.getService(IExternalBrowserService.class);
            if (iExternalBrowserService != null) {
                return iExternalBrowserService.initAnnieXCardLiveEnv();
            }
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.anniex.ability.service.IAnnieXContextProvider
    public final JSONObject LJII(int i, boolean z) {
        BcmRawChain bcmChainByFinder = BtmSDK.INSTANCE.getBcmChainByFinder((PageFinder) null, i, z);
        if (bcmChainByFinder == null) {
            return null;
        }
        return bcmChainByFinder.toJSON();
    }

    @Override // com.bytedance.android.anniex.ability.service.IAnnieXContextProvider
    public final void LJIIIIZZ(ContextProviderFactory contextProviderFactory, String bid) {
        JSBridgeManager jSBridgeManager;
        Intrinsics.checkNotNullParameter(bid, "bid");
        if (Intrinsics.areEqual(bid, "webcast") && contextProviderFactory != null && (jSBridgeManager = (JSBridgeManager) contextProviderFactory.provideInstance(JSBridgeManager.class)) != null) {
            jSBridgeManager.LJFF();
            jSBridgeManager.release();
        }
    }

    @Override // com.bytedance.android.anniex.ability.service.IAnnieXContextProvider
    public final void LJJIL(final IContainerInstance containerInstance, Context context, final ContextProviderFactory contextProviderFactory) {
        Intrinsics.checkNotNullParameter(containerInstance, "containerInstance");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        if (Intrinsics.areEqual(containerInstance.bid(), "webcast") && Intrinsics.areEqual(containerInstance.bid(), "webcast")) {
            IHybridComponent iHybridComponent = new IHybridComponent() { // from class: X.0pyw
                @Override // com.bytedance.android.annie.api.card.IHybridComponent
                public final /* synthetic */ void addOnPreDrawListener() {
                }

                @Override // com.bytedance.android.annie.api.card.IHybridComponent
                public final /* synthetic */ boolean canGoBack() {
                    return false;
                }

                @Override // com.bytedance.android.annie.api.card.IHybridComponent
                public final void close() {
                }

                @Override // com.bytedance.android.annie.api.card.IHybridComponent
                public final /* synthetic */ void goBack() {
                }

                @Override // com.bytedance.android.annie.api.card.IHybridComponent
                public final void hide() {
                }

                @Override // com.bytedance.android.annie.api.card.IHybridComponent
                public final /* synthetic */ boolean isPopup() {
                    return false;
                }

                @Override // com.bytedance.android.annie.api.card.IHybridComponent
                public final void load(String str, Map<String, ? extends Object> map) {
                }

                @Override // com.bytedance.android.annie.api.card.IHybridComponent
                public final void release() {
                }

                @Override // com.bytedance.android.annie.api.card.IHybridComponent
                public final void reloadTemplate(Map<String, ? extends Object> map) {
                }

                @Override // com.bytedance.android.annie.api.card.IHybridComponent
                public final void setJSBridgeListener(InterfaceC1418980mv7 listener) {
                    Intrinsics.checkNotNullParameter(listener, "listener");
                }

                @Override // com.bytedance.android.annie.api.card.IHybridComponent
                public final void setOnScrollChangeListener(IHybridComponent.IOnScrollChangeListener l) {
                    Intrinsics.checkNotNullParameter(l, "l");
                }

                @Override // X.InterfaceC1486820ogX
                public final /* synthetic */ void setRadius(float f) {
                }

                @Override // X.InterfaceC1486820ogX
                public final /* synthetic */ void setRadius(float f, float f2, float f3, float f4) {
                }

                @Override // com.bytedance.android.annie.api.card.IHybridComponent
                public final void show() {
                }

                @Override // com.bytedance.android.annie.api.card.IHybridComponent
                public final void updateData(Map<String, ? extends Object> data) {
                    Intrinsics.checkNotNullParameter(data, "data");
                }

                @Override // com.bytedance.android.annie.api.card.IHybridComponent
                public final void updateGlobalProps(Map<String, ? extends Object> map) {
                }

                @Override // com.bytedance.android.annie.api.card.IHybridComponent
                public final IHybridComponent.HybridType hybridType() {
                    return IHybridComponent.HybridType.H5;
                }

                @Override // com.bytedance.android.annie.api.card.IHybridComponent
                public final String containerId() {
                    return containerInstance.sessionId();
                }

                @Override // com.bytedance.android.annie.api.card.IHybridComponent
                public final String getBizKey() {
                    return containerInstance.bid();
                }

                @Override // com.bytedance.android.annie.api.card.IHybridComponent
                public final View getHybridView() {
                    return containerInstance.view();
                }

                @Override // com.bytedance.android.annie.api.card.IHybridComponent
                public final Map<String, Long> getExtraPerfInfo() {
                    String strSessionId = containerInstance.sessionId();
                    MonitorManager.LIZ.getClass();
                    Long lLIZLLL = MonitorManager.LIZLLL(strSessionId, "prepare_template_start");
                    Long lLIZLLL2 = MonitorManager.LIZLLL(strSessionId, "prepare_template_end");
                    Long lLIZLLL3 = MonitorManager.LIZLLL(strSessionId, "prepare_component_end");
                    Long lLIZLLL4 = MonitorManager.LIZLLL(strSessionId, "page_load");
                    Long lLIZLLL5 = MonitorManager.LIZLLL(strSessionId, "page_load");
                    Long lLIZLLL6 = MonitorManager.LIZLLL(strSessionId, "page_finish");
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    if (lLIZLLL != null) {
                        lLIZLLL.longValue();
                        if (lLIZLLL.longValue() > 0) {
                            linkedHashMap.put("prepare_template_start", lLIZLLL);
                        }
                    }
                    if (lLIZLLL2 != null) {
                        lLIZLLL2.longValue();
                        if (lLIZLLL2.longValue() > 0) {
                            linkedHashMap.put("prepare_template_end", lLIZLLL2);
                            linkedHashMap.put("res_from", 0L);
                        } else {
                            linkedHashMap.put("res_from", 1L);
                        }
                    }
                    if (lLIZLLL5 != null) {
                        linkedHashMap.put("prepare_engine_load_start", Long.valueOf(lLIZLLL5.longValue()));
                    }
                    if (lLIZLLL6 != null) {
                        linkedHashMap.put("prepare_engine_load_end", Long.valueOf(lLIZLLL6.longValue()));
                    }
                    if (lLIZLLL3 != null) {
                        linkedHashMap.put("prepare_render_data_start", Long.valueOf(lLIZLLL3.longValue()));
                    }
                    if (lLIZLLL4 != null) {
                        linkedHashMap.put("prepare_render_data_end", Long.valueOf(lLIZLLL4.longValue()));
                    }
                    return linkedHashMap;
                }

                @Override // com.bytedance.android.annie.api.card.IHybridComponent
                public final <T> void sendJsEvent(String name, T data) {
                    Intrinsics.checkNotNullParameter(name, "name");
                    Intrinsics.checkNotNullParameter(data, "data");
                    containerInstance.sendEvent(name, data);
                }

                @Override // com.bytedance.android.annie.api.card.IHybridComponent
                public final void registerMethod(String name, BaseStatefulMethod.Provider method) {
                    Intrinsics.checkNotNullParameter(name, "name");
                    Intrinsics.checkNotNullParameter(method, "method");
                    JSBridgeManager jSBridgeManager = (JSBridgeManager) contextProviderFactory.provideInstance(JSBridgeManager.class);
                    if (jSBridgeManager != null) {
                        jSBridgeManager.registerMethod(name, method);
                    }
                }

                @Override // com.bytedance.android.annie.api.card.IHybridComponent
                public final <P, R> void registerMethod(String name, BaseStatelessMethod<P, R> method) {
                    Intrinsics.checkNotNullParameter(name, "name");
                    Intrinsics.checkNotNullParameter(method, "method");
                    JSBridgeManager jSBridgeManager = (JSBridgeManager) contextProviderFactory.provideInstance(JSBridgeManager.class);
                    if (jSBridgeManager != null) {
                        jSBridgeManager.registerMethod(name, method);
                    }
                }
            };
            JSBridgeManager jSBridgeManager = new JSBridgeManager(new AnnieXLiveContext(containerInstance.uri(), null, null, null, null), iHybridComponent, context);
            jSBridgeManager.LIZ();
            contextProviderFactory.registerHolder(JSBridgeManager.class, jSBridgeManager);
            contextProviderFactory.registerHolder(IHybridComponent.class, iHybridComponent);
        }
    }
}
