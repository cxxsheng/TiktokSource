package com.bytedance.ies.ugc.aweme.cube.impl;

import X.AbstractC1559250qZM;
import X.C1225040hsJ;
import X.C1509930pHo;
import X.C1516630pSc;
import X.C1520830pZO;
import X.C1526580pif;
import X.C1527070pjS;
import X.C1527310pjq;
import X.C1527340pjt;
import X.C1533780puH;
import X.C1533900puT;
import X.C1540280q4l;
import X.C1559240qZL;
import X.C1GEU;
import X.C1GF0;
import X.C1GF2;
import X.C1GFB;
import X.C20854016cJ;
import X.C2227041BzH;
import X.C2287981EaH;
import X.C2287991EaI;
import X.C2333081GEd;
import X.C2333091GEe;
import X.C2333101GEf;
import X.C2333131GEi;
import X.C2333221GEr;
import X.C2333241GEt;
import X.C2333291GEy;
import X.C617210O2q;
import X.ViewOnAttachStateChangeListenerC2333171GEm;
import X.ViewTreeObserverOnGlobalLayoutListenerC2333201GEp;
import android.app.Activity;
import android.content.res.Configuration;
import android.net.Uri;
import android.util.LruCache;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.monitorV2.lynx.LynxViewMonitor;
import com.bytedance.android.monitorV2.lynx.config.LynxViewMonitorConfig;
import com.bytedance.android.monitorV2.lynx_helper.LynxViewMonitorHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.bullet.core.BulletContextManager;
import com.bytedance.ies.bullet.core.kit.bridge.IEvent;
import com.bytedance.ies.bullet.core.kit.service.IBridgeService;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.lynx.LynxKitView;
import com.bytedance.ies.bullet.lynx.impl.DefaultLynxDelegate;
import com.bytedance.ies.bullet.prefetchv2.PrefetchV2;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.base.ResourceInfo;
import com.bytedance.ies.bullet.service.base.api.IServiceContext;
import com.bytedance.ies.bullet.service.schema.SchemaModelUnion;
import com.bytedance.ies.bullet.service.sdk.SchemaService;
import com.bytedance.ies.bullet.service.sdk.param.BooleanParam;
import com.bytedance.ies.bullet.ui.common.Orientation;
import com.bytedance.ies.bullet.ui.common.utils.ScreenInfo;
import com.bytedance.ies.bullet.ui.common.utils.ViewUtil;
import com.bytedance.ies.ugc.aweme.cube.api.config.CubeConfig;
import com.bytedance.ies.ugc.aweme.cube.api.config.CubeContext;
import com.bytedance.ies.ugc.aweme.cube.api.config.LoadType;
import com.bytedance.ies.ugc.aweme.cube.api.config.LynxLoadConfig;
import com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener;
import com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate;
import com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxViewClient;
import com.bytedance.ies.ugc.aweme.cube.api.i.IPoiResourceLoaderCallback;
import com.bytedance.ies.ugc.aweme.cube.api.model.CubeInternalSchemaModel;
import com.bytedance.ies.ugc.aweme.cube.api.model.CubeLynxError;
import com.bytedance.ies.ugc.aweme.cube.api.model.DecodeInfo;
import com.bytedance.ies.ugc.aweme.cube.api.model.DecodeRecord;
import com.bytedance.ies.ugc.aweme.cube.api.model.DelegateStatus;
import com.bytedance.ies.ugc.aweme.cube.api.model.GeckoInfo;
import com.bytedance.ies.ugc.aweme.cube.api.model.LoadMode;
import com.bytedance.ies.ugc.aweme.cube.debug.CubeLynxTagView;
import com.bytedance.ies.ugc.aweme.cube.delegate.PoiLynxViewClientDelegate;
import com.bytedance.ies.ugc.aweme.cube.delegate.PoiResourceLoaderCallbackDelegate;
import com.bytedance.ies.ugc.aweme.cube.experiments.CubeSettings;
import com.bytedance.ies.ugc.aweme.cube.mob.PoiLynxKitReportInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.platform.lynx.LynxBDXBridge;
import com.bytedance.sdk.xbridge.cn.protocol.MethodFinder;
import com.lynx.jsbridge.LynxModule;
import com.lynx.react.bridge.WritableMap;
import com.lynx.tasm.LynxEnv;
import com.lynx.tasm.LynxLoadMeta;
import com.lynx.tasm.LynxLoadMode;
import com.lynx.tasm.LynxView;
import com.lynx.tasm.LynxViewBuilder;
import com.lynx.tasm.TemplateBundle;
import com.lynx.tasm.TemplateData;
import com.lynx.tasm.ThreadStrategyForRendering;
import com.lynx.tasm.TimingHandler;
import com.lynx.tasm.behavior.Behavior;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.shadow.ShadowNode;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.behavior.ui.LynxFlattenUI;
import com.lynx.tasm.behavior.ui.LynxUI;
import com.lynx.tasm.image.AutoSizeImage;
import com.lynx.tasm.ui.image.FlattenUIImage;
import com.lynx.tasm.ui.image.UIImage;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.bullet.impl.BulletService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.ReplaceWith;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS109S0400000_31;
import kotlin.jvm.internal.ALambdaS915S0100000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes47.dex */
public final class CubeInstance extends DefaultLynxDelegate implements IPoiLynxKitDelegate {
    public static final CopyOnWriteArrayList<C1533900puT> LJJIII = new CopyOnWriteArrayList<>();
    public final CubeConfig LIZ;
    public final IServiceContext LIZIZ;
    public final C2333131GEi LIZJ;
    public final CubeContext LIZLLL;
    public final Lazy LJ;
    public final C2333081GEd LJFF;
    public final Map<String, Object> LJI;
    public final PoiLynxViewClientDelegate LJII;
    public final PoiResourceLoaderCallbackDelegate LJIIIIZZ;
    public final CopyOnWriteArrayList<ICubeListener> LJIIIZ;
    public final C1526580pif LJIIJ;
    public final LynxKitView LJIIJJI;
    public LynxBDXBridge LJIIL;
    public Function0<Unit> LJIILIIL;
    public int LJIILJJIL;
    public int LJIILL;
    public final ViewOnAttachStateChangeListenerC2333171GEm LJIILLIIL;
    public final ViewTreeObserverOnGlobalLayoutListenerC2333201GEp LJIIZILJ;
    public boolean LJIJ;
    public final Lazy LJIJI;
    public final CubeInstance$defaultListener$1 LJIJJ;
    public C2333291GEy LJIJJLI;
    public Orientation LJIL;
    public LoadMode LJJ;
    public volatile boolean LJJI;
    public boolean LJJIFFI;
    public final C2333091GEe LJJII;

    private final String redirectIfNeed(String str) {
        return str;
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate
    @Deprecated(message = "use addCubeListener or updateGlobalProps instead")
    public final IPoiLynxKitDelegate config(Function1<? super C1GF2, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        return this;
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate
    @Deprecated(message = "use load(url: String, initData: Map<String, Any>?, dynamicInitConfig: LynxDynamicInitConfig?) instead")
    public final void load() {
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate
    public final C2333291GEy getConfig() {
        return this.LJIJJLI;
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate
    public final CubeConfig getCubeConfig() {
        return this.LIZ;
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate
    public final CubeContext getCubeContext() {
        return this.LIZLLL;
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate
    public final C2333131GEi getCubeTiming() {
        return this.LIZJ;
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate
    public final boolean isJsRuntimeReady() {
        return this.LJIJ;
    }

    @Override // com.bytedance.ies.bullet.lynx.impl.DefaultLynxDelegate, X.AbstractC1526910pjC
    public final C1526580pif provideLynxInitParams() {
        return this.LJIIJ;
    }

    @Override // com.bytedance.ies.bullet.lynx.impl.DefaultLynxDelegate, X.AbstractC1526910pjC
    public final C1527310pjq provideRenderCallback() {
        return this.LJIIIIZZ;
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate
    @Deprecated(message = "use CubeContext to get container id instead", replaceWith = @ReplaceWith(expression = "cubeContext.containerId", imports = {}))
    public final String getContainerID() {
        return this.LIZLLL.LJIILL;
    }

    @Override // com.bytedance.ies.bullet.lynx.impl.DefaultLynxDelegate, X.AbstractC1526910pjC
    public final String getDebugUrl() {
        String debugUrl = super.getDebugUrl();
        if (debugUrl == null) {
            return null;
        }
        return debugUrl;
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate
    @Deprecated(message = "use CubeContext to get delegate status instead", replaceWith = @ReplaceWith(expression = "cubeContext.currentStatus()", imports = {}))
    public final DelegateStatus getDelegateStatus() {
        return this.LIZLLL.LIZ();
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate
    @Deprecated(message = "use CubeContext to get ResourceInfo instead", replaceWith = @ReplaceWith(expression = "cubeContext.resourceInfo", imports = {}))
    public final ResourceInfo getResourceInfo() {
        return this.LIZLLL.LJIILLIIL;
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate
    @Deprecated(message = "no longer needed, to be deleted")
    public final boolean isSyncFlushEnabled() {
        return this.LJIIJ.LJIILL;
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate
    public final void onHide() {
        LynxKitView lynxKitView = this.LJIIJJI;
        if (lynxKitView != null) {
            lynxKitView.onHide();
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate
    public final void onShow() throws JSONException {
        LynxKitView lynxKitView = this.LJIIJJI;
        if (lynxKitView != null) {
            lynxKitView.onShow();
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate
    @Deprecated(message = "no longer need")
    public final void reload() {
        LynxKitView lynxKitView = this.LJIIJJI;
        if (lynxKitView != null) {
            lynxKitView.reload();
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate
    public final ContextProviderFactory contextProviderFactory() {
        return (ContextProviderFactory) this.LJ.getValue();
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate
    public final View realView() {
        LynxKitView lynxKitView = this.LJIIJJI;
        if (lynxKitView != null) {
            return lynxKitView.realView();
        }
        return null;
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate
    @Deprecated(message = "temp function for GoodsDetail, to be deleted")
    public final int getAsyncLayoutThreadStrategy() {
        Integer num;
        C1527070pjS c1527070pjS = this.LJIIJ.LIZ;
        if (c1527070pjS != null && (num = c1527070pjS.LIZIZ) != null) {
            return num.intValue();
        }
        return ThreadStrategyForRendering.ALL_ON_UI.id();
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate
    public final void syncFlush() {
        LynxView lynxView;
        View viewRealView = realView();
        if ((viewRealView instanceof LynxView) && (lynxView = (LynxView) viewRealView) != null) {
            lynxView.syncFlush();
            lynxView.requestLayout();
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate
    public final void addTagView() {
        LynxView lynxView;
        int i = CubeLynxTagView.a;
        View viewRealView = realView();
        if (viewRealView instanceof LynxView) {
            lynxView = (LynxView) viewRealView;
        } else {
            lynxView = null;
        }
        C1GF0 c1gf0 = new C1GF0();
        LynxEnv.inst().getLynxVersion();
        String str = "unknown";
        String strLIZIZ = this.LIZLLL.LIZIZ(false);
        if (strLIZIZ != null) {
            str = strLIZIZ;
        }
        c1gf0.LIZ = str;
        C20854016cJ.LIZ(lynxView, c1gf0);
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate
    public final boolean isPreloadSuccess() {
        CubeContext cubeContext = this.LIZLLL;
        if (cubeContext.LJIIIZ) {
            if (cubeContext.LIZ() != DelegateStatus.SUCCESS) {
                if (this.LJJ == LoadMode.PRELOAD && this.LIZLLL.LIZ() == DelegateStatus.LOADING && this.LJJI) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    public final void LJIIJ() {
        LynxKitView lynxKitView;
        LynxView lynxViewRealView;
        long jLongValue;
        long jLongValue2;
        C2333081GEd c2333081GEd = this.LJFF;
        if (c2333081GEd.LIZ.LIZJ == c2333081GEd.LIZIZ && (lynxKitView = this.LJIIJJI) != null && (lynxViewRealView = lynxKitView.realView()) != null) {
            TimingHandler.ExtraTimingInfo extraTimingInfo = new TimingHandler.ExtraTimingInfo();
            Long l = C2333101GEf.LIZLLL.get(this.LIZLLL.LJIILL);
            long jLongValue3 = 0;
            if (l != null) {
                jLongValue = l.longValue();
            } else {
                jLongValue = 0;
            }
            extraTimingInfo.mOpenTime = jLongValue;
            C2333081GEd c2333081GEd2 = this.LJFF;
            extraTimingInfo.mPrepareTemplateStart = c2333081GEd2.LJIIIIZZ;
            extraTimingInfo.mPrepareTemplateEnd = c2333081GEd2.LJIIIZ;
            Long l2 = C2333101GEf.LIZIZ.get(this.LIZLLL.LJIILL);
            if (l2 != null) {
                jLongValue2 = l2.longValue();
            } else {
                jLongValue2 = 0;
            }
            extraTimingInfo.mContainerInitStart = jLongValue2;
            Long l3 = C2333101GEf.LIZJ.get(this.LIZLLL.LJIILL);
            if (l3 != null) {
                jLongValue3 = l3.longValue();
            }
            extraTimingInfo.mContainerInitEnd = jLongValue3;
            lynxViewRealView.setExtraTiming(extraTimingInfo);
        }
    }

    public final void LJIIJJI() {
        LynxView lynxViewRealView;
        LynxContext lynxContext;
        LynxKitView lynxKitView = this.LJIIJJI;
        if (lynxKitView != null && (lynxViewRealView = lynxKitView.realView()) != null && (lynxContext = lynxViewRealView.getLynxContext()) != null) {
            lynxContext.setPrefetchImageOnCreate(this.LIZ.getLynxLoadConfig().getEnablePreFetchImage());
            lynxContext.setForceImageAsyncRequest(this.LIZ.getLynxLoadConfig().getEnableAsyncRequestImage());
            if (ABManager.getInstance().getIntValue(true, "cube_enable_image_async_load", 31744, 0) == 1) {
                lynxContext.setEnableAsyncImageCallback(this.LIZ.getLynxLoadConfig().getEnablePreFetchImage());
            }
        }
    }

    @Override // com.bytedance.ies.bullet.lynx.impl.DefaultLynxDelegate, X.AbstractC1526910pjC
    public final Map<String, C1527340pjt> createLynxModule() {
        Map<String, Pair<Class<? extends LynxModule>, Object>> lynxModuleMap = this.LIZ.getLynxInitConfig().getLynxModuleMap();
        ArrayList arrayList = new ArrayList(lynxModuleMap.size());
        for (Map.Entry<String, Pair<Class<? extends LynxModule>, Object>> entry : lynxModuleMap.entrySet()) {
            arrayList.add(new Pair(entry.getKey(), new C1527340pjt(entry.getValue().getFirst(), entry.getValue().getSecond())));
        }
        return MapsKt__MapsKt.toMutableMap(MapsKt__MapsKt.toMap(arrayList));
    }

    @Override // com.bytedance.ies.bullet.lynx.impl.DefaultLynxDelegate, X.AbstractC1526910pjC
    public final Map<String, Object> generateGlobalProps() {
        String statisticFrom;
        Activity activity;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(super.generateGlobalProps());
        if (!CubeSettings.LIZIZ().getDisableGlobalPropsSafeArea()) {
            Map<String, Object> map = this.LJI;
            CubeConfig cubeConfig = this.LIZLLL.LJIJI;
            if (cubeConfig != null) {
                activity = cubeConfig.getActivity();
            } else {
                activity = null;
            }
            LIZIZ(activity, map);
        }
        linkedHashMap.putAll(this.LJI);
        CubeContext cubeContext = this.LIZLLL;
        ResourceInfo resourceInfo = cubeContext.LJIILLIIL;
        if (resourceInfo != null) {
            linkedHashMap.put("geckoId", Long.valueOf(resourceInfo.getVersion()));
            ResourceInfo resourceInfo2 = this.LIZLLL.LJIILLIIL;
            if (resourceInfo2 != null && (statisticFrom = resourceInfo2.getStatisticFrom()) != null) {
                linkedHashMap.put("res_from", statisticFrom);
            }
        } else if (cubeContext.LIZLLL) {
            String str = cubeContext.LJIIZILJ;
            if (str != null) {
                linkedHashMap.put("geckoId", str);
            }
            linkedHashMap.put("res_from", "templateBundle");
            return linkedHashMap;
        }
        return linkedHashMap;
    }

    @Override // com.bytedance.ies.bullet.lynx.impl.DefaultLynxDelegate, X.AbstractC1526910pjC
    public final List<Behavior> provideBehavior() {
        if (!CubeSettings.LIZIZ().getEnableBizExpandNaComponent()) {
            return super.provideBehavior();
        }
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(super.provideBehavior());
        for (AbstractC1559250qZM abstractC1559250qZM : BulletService.createIBulletServicebyMonsterPlugin(false).getDefaultBehaviorWrapper((ContextProviderFactory) this.LJ.getValue())) {
            C1559240qZL.LIZ.getClass();
            arrayList.add(C1559240qZL.LIZ(abstractC1559250qZM));
        }
        if (ABManager.getInstance().getIntValue(true, "cube_enable_image_component_async_create", 31744, 0) == 1) {
            arrayList.add(new Behavior() { // from class: X.0qsH
                @Override // com.lynx.tasm.behavior.Behavior
                public final ShadowNode createShadowNode() {
                    return new AutoSizeImage();
                }

                @Override // com.lynx.tasm.behavior.Behavior
                public final LynxFlattenUI createFlattenUI(LynxContext lynxContext) {
                    return new FlattenUIImage(lynxContext);
                }

                @Override // com.lynx.tasm.behavior.Behavior
                public final LynxUI<?> createUI(LynxContext lynxContext) {
                    return new UIImage(lynxContext);
                }
            });
        }
        return arrayList;
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate
    public final void destroy() {
        String schema;
        LynxView lynxViewRealView;
        Iterator<ICubeListener> it = this.LJII.getListeners().iterator();
        while (it.hasNext()) {
            it.next().beforeDestroy();
        }
        CubeContext cubeContext = this.LIZLLL;
        DelegateStatus newStatus = DelegateStatus.DESTROYED;
        cubeContext.getClass();
        Intrinsics.checkNotNullParameter(newStatus, "newStatus");
        DelegateStatus andSet = cubeContext.LJI.getAndSet(newStatus);
        Intrinsics.checkNotNullExpressionValue(andSet, "getAndSet(...)");
        DelegateStatus delegateStatus = andSet;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("destroy -> current url = ");
        CubeInternalSchemaModel cubeInternalSchemaModelLIZJ = this.LIZLLL.LIZJ();
        if (cubeInternalSchemaModelLIZJ != null) {
            schema = cubeInternalSchemaModelLIZJ.getSchema();
        } else {
            schema = null;
        }
        sb.append(schema);
        sb.append(", current status = ");
        sb.append(delegateStatus);
        sb.append(", lynxView = ");
        sb.append(this.LJIIJJI);
        sb.append(", cube instance = ");
        sb.append(this);
        ALog.i("Cube", StringBuilderCache.release(sb));
        if (delegateStatus == newStatus) {
            C2333081GEd c2333081GEd = this.LJFF;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Wrong status ");
            sb2.append(delegateStatus);
            c2333081GEd.LIZIZ(false, delegateStatus, StringBuilderCache.release(sb2));
            return;
        }
        EventBusWrapper.unregister(this);
        LynxKitView lynxKitView = this.LJIIJJI;
        if (lynxKitView != null && (lynxViewRealView = lynxKitView.realView()) != null) {
            ViewTreeObserver viewTreeObserver = lynxViewRealView.getViewTreeObserver();
            if (viewTreeObserver != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserver, this.LJIIZILJ);
            }
            lynxViewRealView.removeOnAttachStateChangeListener(this.LJIILLIIL);
        }
        String sessionId = this.LIZLLL.LJIILL;
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        C2333101GEf.LIZ.remove(sessionId);
        ConcurrentHashMap<String, Long> concurrentHashMap = C2333101GEf.LIZIZ;
        concurrentHashMap.remove(sessionId);
        concurrentHashMap.remove(sessionId);
        C2333101GEf.LIZLLL.remove(sessionId);
        LynxKitView lynxKitView2 = this.LJIIJJI;
        if (lynxKitView2 != null) {
            IKitViewService.DefaultImpls.destroy$default(lynxKitView2, false, 1, null);
        }
        this.LJFF.LIZIZ(true, delegateStatus, null);
        if (!CubeSettings.LIZ()) {
            this.LJIIIIZZ.release();
            this.LJII.release();
            this.LJIIIZ.clear();
            C1509930pHo.LIZ(this.LIZLLL.LJIILL).removeAll();
            C1509930pHo.LIZJ(this.LIZLLL.LJIILL);
            CubeContext cubeContext2 = this.LIZLLL;
            cubeContext2.getClass();
            BulletContextManager.Companion.getInstance().removeContext(cubeContext2.LIZ);
            cubeContext2.LJIILLIIL = null;
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate
    public final void setConfig(C2333291GEy c2333291GEy) {
        this.LJIJJLI = c2333291GEy;
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate
    public final void setOnSizeChangedListener(Function0<Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LJIILIIL = listener;
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate
    @Deprecated(message = "use addCubeListener instead")
    public final void addLynxViewClient(IPoiLynxViewClient client) {
        Intrinsics.checkNotNullParameter(client, "client");
        this.LJII.getDelegates().addIfAbsent(client);
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate
    public final void addResourceLoaderCallback(IPoiResourceLoaderCallback cb) {
        Intrinsics.checkNotNullParameter(cb, "cb");
        this.LJIIIIZZ.getDelegates().add(cb);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onBulletBroadCastEvent(C1225040hsJ broadCastEvent) throws JSONException {
        Intrinsics.checkNotNullParameter(broadCastEvent, "broadCastEvent");
        sendEvent(broadCastEvent.LIZ, broadCastEvent.LIZIZ);
    }

    @Override // com.bytedance.ies.bullet.lynx.impl.DefaultLynxDelegate, X.AbstractC1526910pjC
    public final void setDebugInitialData(String data) {
        Intrinsics.checkNotNullParameter(data, "data");
        super.setDebugInitialData(data);
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate
    public final void addCubeListener(ICubeListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LJII.getListeners().addIfAbsent(listener);
        this.LJIIIIZZ.getListeners().addIfAbsent(listener);
        this.LJIIIZ.addIfAbsent(listener);
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate
    public final LynxBaseUI findLynxUIById(String id) {
        LynxView lynxView;
        Intrinsics.checkNotNullParameter(id, "id");
        View viewRealView = realView();
        if (!(viewRealView instanceof LynxView) || (lynxView = (LynxView) viewRealView) == null) {
            return null;
        }
        return lynxView.findUIByIdSelector(id);
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate
    public final View findViewByIdSelector(String id) {
        LynxView lynxView;
        Intrinsics.checkNotNullParameter(id, "id");
        View viewRealView = realView();
        if (!(viewRealView instanceof LynxView) || (lynxView = (LynxView) viewRealView) == null) {
            return null;
        }
        return lynxView.findViewByIdSelector(id);
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate
    public final void layoutLynxUI(String id) {
        LynxView lynxView;
        LynxBaseUI lynxBaseUIFindUIByIdSelector;
        Intrinsics.checkNotNullParameter(id, "id");
        View viewRealView = realView();
        if ((viewRealView instanceof LynxView) && (lynxView = (LynxView) viewRealView) != null && (lynxBaseUIFindUIByIdSelector = lynxView.findUIByIdSelector(id)) != null) {
            lynxBaseUIFindUIByIdSelector.layout();
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate
    public final void measureLynxUI(String id) {
        LynxView lynxView;
        LynxBaseUI lynxBaseUIFindUIByIdSelector;
        Intrinsics.checkNotNullParameter(id, "id");
        View viewRealView = realView();
        if ((viewRealView instanceof LynxView) && (lynxView = (LynxView) viewRealView) != null && (lynxBaseUIFindUIByIdSelector = lynxView.findUIByIdSelector(id)) != null) {
            lynxBaseUIFindUIByIdSelector.measure();
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate
    @Deprecated(message = "no longer need")
    public final void reloadTemplate(Map<String, ? extends Object> data) {
        LynxView lynxViewRealView;
        Intrinsics.checkNotNullParameter(data, "data");
        LynxKitView lynxKitView = this.LJIIJJI;
        if (lynxKitView != null && (lynxViewRealView = lynxKitView.realView()) != null) {
            lynxViewRealView.reloadTemplate(TemplateData.fromMap(data));
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate
    public final void removeCubeListener(ICubeListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LJII.getListeners().remove(listener);
        this.LJIIIIZZ.getListeners().remove(listener);
        this.LJIIIZ.remove(listener);
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate
    public final void resetData(Map<String, ? extends Object> data) {
        LynxView lynxViewRealView;
        Intrinsics.checkNotNullParameter(data, "data");
        LynxKitView lynxKitView = this.LJIIJJI;
        if (lynxKitView != null && (lynxViewRealView = lynxKitView.realView()) != null) {
            lynxViewRealView.resetData(TemplateData.fromMap(data));
        }
    }

    public final void LJ(CubeInternalSchemaModel cubeInternalSchemaModel) {
        Unit unit;
        LynxView lynxViewRealView;
        try {
            C1GFB c1gfb = C1GFB.LIZ;
            String schema = cubeInternalSchemaModel.getSchema();
            c1gfb.getClass();
            String strLIZJ = C1GFB.LIZJ(schema);
            if (strLIZJ != null) {
                LynxKitView lynxKitView = this.LJIIJJI;
                if (lynxKitView != null && (lynxViewRealView = lynxKitView.realView()) != null) {
                    lynxViewRealView.setEnableUserCodeCache(true, strLIZJ);
                }
                this.LIZLLL.LJFF = true;
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.m1866constructorimpl(unit);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.cu.im.cub1", "enacodca", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    @Override // com.bytedance.ies.bullet.lynx.impl.DefaultLynxDelegate, X.AbstractC1526910pjC
    public final void release(IKitViewService kitViewService) {
        LynxView lynxViewRealView;
        LynxBDXBridge lynxBDXBridge;
        Intrinsics.checkNotNullParameter(kitViewService, "kitViewService");
        super.release(kitViewService);
        if (!CubeSettings.LIZ() && (lynxBDXBridge = this.LJIIL) != null) {
            lynxBDXBridge.release();
        }
        LynxKitView lynxKitView = this.LJIIJJI;
        if (lynxKitView != null && (lynxViewRealView = lynxKitView.realView()) != null) {
            LynxViewMonitorHelper.unregisterLynxMonitor(lynxViewRealView);
        }
    }

    public final void LJIIIIZZ(int i) {
        String schema;
        C2333081GEd c2333081GEd = this.LJFF;
        c2333081GEd.getClass();
        try {
            CubeInternalSchemaModel cubeInternalSchemaModelLIZJ = c2333081GEd.LIZ.LIZJ();
            if (cubeInternalSchemaModelLIZJ != null) {
                schema = cubeInternalSchemaModelLIZJ.getSchema();
            } else {
                schema = null;
            }
            String str = c2333081GEd.LIZ.LJIIJJI;
            JSONObject jSONObjectLIZ = c2333081GEd.LIZ();
            jSONObjectLIZ.put("status", i);
            PoiLynxKitReportInfo poiLynxKitReportInfo = new PoiLynxKitReportInfo(null, schema, null, jSONObjectLIZ, str);
            poiLynxKitReportInfo.setEventName("cube_predecode_hit_result");
            C1GEU.LIZIZ(poiLynxKitReportInfo);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.cu.cub3", "rhitdec", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate
    public final void onConfigurationChanged(Configuration configuration) {
        if (configuration != null && !LJI(this.LIZLLL.LIZJ(), configuration)) {
            try {
                CubeInternalSchemaModel cubeInternalSchemaModelLIZJ = this.LIZLLL.LIZJ();
                if (cubeInternalSchemaModelLIZJ != null && Intrinsics.areEqual(cubeInternalSchemaModelLIZJ.queryBooleanParam("enable_screen_config_adapter", null), Boolean.TRUE)) {
                    LJIIIZ(this.LJIIJJI, configuration, null, null);
                    LJIILJJIL(this.LJIIJJI, null, null);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.cu.im.cub1", "ocon22cha1", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onConfigurationChanged adapter error ");
                sb.append(e);
                ALog.e("Cube", StringBuilderCache.release(sb));
            }
        }
    }

    @Override // com.bytedance.ies.bullet.lynx.impl.DefaultLynxDelegate, X.AbstractC1526910pjC
    public final void injectLynxBuilder(LynxViewBuilder viewBuilder) {
        HashSet hashSet;
        HashSet hashSet2;
        HashSet hashSet3;
        HashSet hashSet4;
        Intrinsics.checkNotNullParameter(viewBuilder, "viewBuilder");
        String str = this.LJIIJ.LJIJJ;
        if (str == null) {
            str = "";
        }
        LynxBDXBridge lynxBDXBridge = new LynxBDXBridge(this.LIZ.getActivity(), str);
        this.LJIIL = lynxBDXBridge;
        lynxBDXBridge.LJI(viewBuilder);
        C2333221GEr c2333221GEr = (C2333221GEr) ABManager.getInstance().getValueSafely(true, "cube_optimize_jsb_thread", 31744, C2333221GEr.class, null);
        if (c2333221GEr != null) {
            ArrayList arrayList = new ArrayList();
            Map<String, C2333241GEt> mapLIZ = c2333221GEr.LIZ();
            if (mapLIZ != null) {
                for (Map.Entry<String, C2333241GEt> entry : mapLIZ.entrySet()) {
                    String[] strArrLJ = entry.getValue().LJ();
                    HashSet hashSet5 = null;
                    if (strArrLJ != null) {
                        hashSet = ArraysKt___ArraysKt.toHashSet(strArrLJ);
                    } else {
                        hashSet = null;
                    }
                    String[] strArrLIZLLL = entry.getValue().LIZLLL();
                    if (strArrLIZLLL != null) {
                        hashSet2 = ArraysKt___ArraysKt.toHashSet(strArrLIZLLL);
                    } else {
                        hashSet2 = null;
                    }
                    String[] strArrLIZ = entry.getValue().LIZ();
                    if (strArrLIZ != null) {
                        hashSet3 = ArraysKt___ArraysKt.toHashSet(strArrLIZ);
                    } else {
                        hashSet3 = null;
                    }
                    String[] strArrLIZIZ = entry.getValue().LIZIZ();
                    if (strArrLIZIZ != null) {
                        hashSet4 = ArraysKt___ArraysKt.toHashSet(strArrLIZIZ);
                    } else {
                        hashSet4 = null;
                    }
                    String[] strArrLIZJ = entry.getValue().LIZJ();
                    if (strArrLIZJ != null) {
                        hashSet5 = ArraysKt___ArraysKt.toHashSet(strArrLIZJ);
                    }
                    arrayList.add(new C1520830pZO(hashSet, hashSet2, hashSet3, hashSet4, hashSet5));
                }
            }
            LynxBDXBridge lynxBDXBridge2 = this.LJIIL;
            if (lynxBDXBridge2 != null) {
                lynxBDXBridge2.LJFF(arrayList, c2333221GEr.LIZIZ());
            }
        }
    }

    @Override // com.bytedance.ies.bullet.lynx.impl.DefaultLynxDelegate, X.AbstractC1526910pjC
    public final void onLynxViewCreated(View view) {
        List<MethodFinder> listCreateMethodFinder;
        Intrinsics.checkNotNullParameter(view, "view");
        if (view instanceof LynxView) {
            LynxView lynxView = (LynxView) view;
            LynxViewMonitorConfig lynxViewMonitorConfig = new LynxViewMonitorConfig("life_service_bid");
            lynxViewMonitorConfig.LJ = "bullet";
            Map<String, String> monitorContext = this.LIZ.getLynxLoadConfig().getMonitorContext();
            if (monitorContext != null) {
                for (Map.Entry<String, String> entry : monitorContext.entrySet()) {
                    LynxViewMonitor.Companion.getINSTANCE().LIZ(lynxView, entry.getKey(), entry.getValue());
                }
            }
            LynxViewMonitorHelper.unregisterLynxMonitor(lynxView);
            LynxViewMonitorHelper.registerLynxMonitor(lynxView, lynxViewMonitorConfig);
            String str = this.LJIIJ.LJIJJ;
            if (str == null) {
                str = "";
            }
            ContextProviderFactory contextProviderFactoryLIZ = C1509930pHo.LIZ(str);
            IBridgeService iBridgeService = (IBridgeService) getService().getService(IBridgeService.class);
            if (iBridgeService != null && (listCreateMethodFinder = iBridgeService.createMethodFinder(contextProviderFactoryLIZ)) != null) {
                for (MethodFinder methodFinder : listCreateMethodFinder) {
                    LynxBDXBridge lynxBDXBridge = this.LJIIL;
                    if (lynxBDXBridge != null) {
                        lynxBDXBridge.addCustomMethodFinder(methodFinder);
                    }
                }
            }
            LynxBDXBridge lynxBDXBridge2 = this.LJIIL;
            if (lynxBDXBridge2 != null) {
                lynxBDXBridge2.LIZLLL(lynxView);
            }
            LynxBDXBridge lynxBDXBridge3 = this.LJIIL;
            if (lynxBDXBridge3 != null) {
                lynxBDXBridge3.registerService(ContextProviderFactory.class, contextProviderFactoryLIZ);
            }
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate
    public final void updateScreenMetrics(int i, int i2) {
        LynxKitView lynxKitView = this.LJIIJJI;
        if (lynxKitView != null) {
            lynxKitView.updateScreenMetrics(i, i2);
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate
    public final void sendEvent(String eventName, JSONObject jSONObject) throws JSONException {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        WritableMap writableMapLIZIZ = C1516630pSc.LIZIZ(jSONObject);
        LynxKitView lynxKitView = this.LJIIJJI;
        if (lynxKitView != null) {
            lynxKitView.sendEvent(eventName, writableMapLIZIZ);
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate
    public final void hitTestV2(String id, MotionEvent ev) {
        LynxView lynxView;
        LynxBaseUI lynxBaseUIFindUIByIdSelector;
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(ev, "ev");
        View viewRealView = realView();
        if ((viewRealView instanceof LynxView) && (lynxView = (LynxView) viewRealView) != null && (lynxBaseUIFindUIByIdSelector = lynxView.findUIByIdSelector(id)) != null) {
            ((C2287991EaI) this.LJIJI.getValue()).LIZ(ev, lynxBaseUIFindUIByIdSelector);
        }
    }

    public final void LIZJ(Map<String, Object> map, CubeInternalSchemaModel cubeInternalSchemaModel) {
        Uri uri;
        Iterator<ICubeListener> it = this.LJII.getListeners().iterator();
        while (it.hasNext()) {
            it.next().beforeUpdateProps(map);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("==beforeUpdateGlobalProps globalProps:");
        sb.append(map);
        sb.append(",loadSchemaModel.schemaUri:");
        if (cubeInternalSchemaModel != null) {
            uri = cubeInternalSchemaModel.schemaUri;
        } else {
            uri = null;
        }
        sb.append(uri);
        ALog.d("Cube", StringBuilderCache.release(sb));
        Map<? extends String, ? extends Object> mapLJFF = LJFF(this, null, null, cubeInternalSchemaModel, 3);
        if (mapLJFF != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("getPadGlobalProps : ");
            sb2.append(mapLJFF);
            ALog.d("Cube", StringBuilderCache.release(sb2));
            map.putAll(mapLJFF);
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate
    public final void hitTest(String id, MotionEvent ev) {
        LynxView lynxView;
        LynxBaseUI lynxBaseUIFindUIByIdSelector;
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(ev, "ev");
        if (ev.getAction() != 1) {
            return;
        }
        View viewRealView = realView();
        if (!(viewRealView instanceof LynxView) || (lynxView = (LynxView) viewRealView) == null || (lynxBaseUIFindUIByIdSelector = lynxView.findUIByIdSelector(id)) == null || !lynxBaseUIFindUIByIdSelector.containsPoint(ev.getX(), ev.getY())) {
            return;
        }
        C2287981EaH.LIZ(lynxBaseUIFindUIByIdSelector.hitTest(ev.getX(), ev.getY()));
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate
    public final void load(CubeInternalSchemaModel cubeInternalSchemaModel, Function1<? super LynxLoadConfig, Unit> function1) throws Throwable {
        if (cubeInternalSchemaModel == null) {
            return;
        }
        String schema = cubeInternalSchemaModel.getSchema();
        redirectIfNeed(schema);
        if (!Intrinsics.areEqual(schema, cubeInternalSchemaModel.getSchema())) {
            Uri uri = Uri.parse(schema);
            Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
            cubeInternalSchemaModel = new CubeInternalSchemaModel(uri, schema, cubeInternalSchemaModel.schemaCost);
        }
        String schema2 = cubeInternalSchemaModel.getSchema();
        if (LJII(cubeInternalSchemaModel, function1) && !StringsKt__StringsKt.isBlank(schema2)) {
            removeCubeListener(this.LJJII);
            LynxLoadMeta.Builder builder = this.LJIIJ.LJJIII;
            if (builder != null) {
                builder.setLoadMode(LynxLoadMode.NORMAL);
            }
            this.LJJ = LoadMode.LOAD;
            LJIIJJI();
            LynxKitView lynxKitView = this.LJIIJJI;
            if (lynxKitView != null) {
                lynxKitView.load(schema2, this.LJII);
            }
            this.LIZLLL.LJIILIIL.compareAndSet(true, false);
        }
    }

    @Override // com.bytedance.ies.bullet.lynx.impl.DefaultLynxDelegate, X.AbstractC1526910pjC
    public final SchemaModelUnion parseSchema(String url, String sessionId) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        if (!CubeSettings.LIZIZ().getDisableCubeParseSchemaData()) {
            CubeContext cubeContext = this.LIZLLL;
            if (cubeContext.LJII == null) {
                SchemaService companion = SchemaService.Companion.getInstance();
                String bid = getService().getBid();
                Uri uri = Uri.parse(url);
                Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                cubeContext.LJII = new SchemaModelUnion(companion.generateSchemaData(bid, uri));
            }
            SchemaModelUnion schemaModelUnion = this.LIZLLL.LJII;
            if (schemaModelUnion != null) {
                C2227041BzH c2227041BzH = new C2227041BzH();
                c2227041BzH.initWithData(schemaModelUnion.LIZ);
                BooleanParam booleanParam = c2227041BzH.LIZ;
                if (booleanParam == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("enablePrefetch");
                    booleanParam = null;
                }
                if (Intrinsics.areEqual(booleanParam.getValue(), Boolean.TRUE)) {
                    PrefetchV2.INSTANCE.prefetchBySchemaUri(schemaModelUnion.LIZ.getUrl(), null, "default_bid");
                }
                schemaModelUnion.LIZLLL = c2227041BzH;
            }
        }
        if (CubeSettings.LIZIZ().getDisableParseSchemaData()) {
            return this.LIZLLL.LIZ.getSchemaModelUnion();
        }
        return super.parseSchema(url, sessionId);
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate
    public final void updateGlobalProps(Map<String, ? extends Object> data, CubeInternalSchemaModel cubeInternalSchemaModel) {
        String schema;
        Object objCreateFailure;
        LynxKitView lynxKitView;
        LynxView lynxViewRealView;
        Intrinsics.checkNotNullParameter(data, "data");
        CubeInternalSchemaModel cubeInternalSchemaModelLIZJ = this.LIZLLL.LIZJ();
        if (cubeInternalSchemaModelLIZJ != null) {
            schema = cubeInternalSchemaModelLIZJ.getSchema();
        } else {
            schema = null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            lynxKitView = this.LJIIJJI;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.cu.im.cub1", "uglpro7", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (lynxKitView != null && (lynxViewRealView = lynxKitView.realView()) != null) {
            LIZLLL(data, cubeInternalSchemaModel);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("==>updateGlobalProps: ");
            sb.append(this.LJI);
            ALog.i("Cube", StringBuilderCache.release(sb));
            lynxViewRealView.updateGlobalProps(this.LJI);
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("cube instance updateGlobalProps error ");
                sb2.append(this.LIZLLL.LJIILJJIL);
                sb2.append(", ");
                sb2.append(schema);
                ALog.e("Cube", StringBuilderCache.release(sb2), thM1869exceptionOrNullimpl);
                this.LJFF.LJFF(System.currentTimeMillis() - jCurrentTimeMillis, thM1869exceptionOrNullimpl.getMessage(), data, false);
            }
            if (Result.m1873isSuccessimpl(objCreateFailure)) {
                this.LJFF.LJFF(System.currentTimeMillis() - jCurrentTimeMillis, null, data, true);
                return;
            }
            return;
        }
        throw new IllegalStateException("lynx kit view is null");
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0039 A[Catch: all -> 0x0075, TryCatch #3 {all -> 0x0075, blocks: (B:15:0x0035, B:17:0x0039, B:20:0x005d, B:21:0x005e), top: B:50:0x0035 }] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x014b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(android.content.Context r17, java.util.Map r18) {
        /*
            Method dump skipped, instructions count: 334
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.cube.impl.CubeInstance.LIZIZ(android.content.Context, java.util.Map):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00d8 A[Catch: all -> 0x00fc, TryCatch #0 {all -> 0x00fc, blocks: (B:36:0x00d1, B:38:0x00d8, B:39:0x00de), top: B:46:0x00d1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(java.util.Map<java.lang.String, ? extends java.lang.Object> r10, com.bytedance.ies.ugc.aweme.cube.api.model.CubeInternalSchemaModel r11) {
        /*
            Method dump skipped, instructions count: 303
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.cube.impl.CubeInstance.LIZLLL(java.util.Map, com.bytedance.ies.ugc.aweme.cube.api.model.CubeInternalSchemaModel):void");
    }

    public final boolean LJI(CubeInternalSchemaModel cubeInternalSchemaModel, Configuration configuration) {
        Object objCreateFailure;
        Integer numValueOf;
        Integer numValueOf2;
        LynxKitView lynxKitView;
        LynxView lynxViewRealView;
        Integer numQueryUIColorParam;
        ViewParent parent;
        ViewGroup viewGroup;
        if (C1540280q4l.LIZ(cubeInternalSchemaModel)) {
            try {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("========执行pad适配逻辑,sessionId:");
                sb.append(this.LIZLLL.LJIILL);
                ALog.i("Cube", StringBuilderCache.release(sb));
                Pair pairLIZIZ = C1540280q4l.LIZIZ(this.LIZ.getActivity(), cubeInternalSchemaModel);
                Integer num = (Integer) pairLIZIZ.getFirst();
                Integer num2 = (Integer) pairLIZIZ.getSecond();
                if (cubeInternalSchemaModel != null && (numQueryUIColorParam = cubeInternalSchemaModel.queryUIColorParam("container_bg_color", null)) != null) {
                    final int iIntValue = numQueryUIColorParam.intValue();
                    View viewRealView = realView();
                    if (viewRealView != null) {
                        if (viewRealView.isAttachedToWindow()) {
                            ViewParent parent2 = viewRealView.getParent();
                            if ((parent2 instanceof ViewGroup) && (viewGroup = (ViewGroup) parent2) != null) {
                                viewGroup.setBackgroundColor(iIntValue);
                            }
                        } else {
                            final LynxView lynxView = (LynxView) viewRealView;
                            TimonTransmit.android_view_View_post(viewRealView, new Runnable() { // from class: X.0jnC
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    View view;
                                    Object parent3 = lynxView.getParent();
                                    if ((parent3 instanceof ViewGroup) && (view = (View) parent3) != null) {
                                        view.setBackgroundColor(iIntValue);
                                    }
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("========container_bg_color,lynxView?.parent:");
                                    sb2.append(lynxView.getParent());
                                    ALog.w("Cube", StringBuilderCache.release(sb2));
                                }
                            });
                        }
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("========container_bg_color:");
                    sb2.append(iIntValue);
                    sb2.append(",lynxView?.parent:");
                    if (viewRealView == null) {
                        parent = null;
                    } else {
                        parent = viewRealView.getParent();
                    }
                    sb2.append(parent);
                    ALog.i("Cube", StringBuilderCache.release(sb2));
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("========padWidth:");
                sb3.append(num);
                sb3.append(",padHeight:");
                sb3.append(num2);
                ALog.i("Cube", StringBuilderCache.release(sb3));
                if (num != null) {
                    numValueOf = Integer.valueOf(UIUtils.px2dip(this.LIZ.getActivity(), num.intValue()));
                } else {
                    numValueOf = null;
                }
                if (num2 == null) {
                    numValueOf2 = null;
                } else {
                    numValueOf2 = Integer.valueOf(UIUtils.px2dip(this.LIZ.getActivity(), num2.intValue()));
                }
                Map<String, ? extends Object> mapLJFF = LJFF(this, numValueOf, numValueOf2, null, 4);
                if (mapLJFF != null) {
                    LynxKitView lynxKitView2 = this.LJIIJJI;
                    if (lynxKitView2 != null) {
                        lynxKitView2.updateGlobalProps(mapLJFF);
                    }
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("updateGlobalProps:");
                    sb4.append(mapLJFF);
                    ALog.i("Cube", StringBuilderCache.release(sb4));
                }
                if (num != null && num2 != null && (lynxKitView = this.LJIIJJI) != null && (lynxViewRealView = lynxKitView.realView()) != null) {
                    lynxViewRealView.updateViewport(View.MeasureSpec.makeMeasureSpec(num.intValue(), 1073741824), View.MeasureSpec.makeMeasureSpec(num2.intValue(), 1073741824));
                }
                LJIILIIL(this.LJIIJJI, num, num2);
                LJIILJJIL(this.LJIIJJI, num, num2);
                if (configuration != null) {
                    LJIIIZ(this.LJIIJJI, configuration, numValueOf, numValueOf2);
                }
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("updateLynxScreenMetrics :  padWidthDp ");
                sb5.append(numValueOf);
                sb5.append(" , padHeightDp ");
                sb5.append(numValueOf2);
                ALog.i("Cube", StringBuilderCache.release(sb5));
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.cu.im.cub1", "padadaifnee", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("========padAdapterIfNeed:");
                sb6.append(thM1869exceptionOrNullimpl.getMessage());
                sb6.append(',');
                sb6.append(thM1869exceptionOrNullimpl.getCause());
                ALog.e("Cube", StringBuilderCache.release(sb6));
            }
            return true;
        }
        ALog.i("Cube", "========不满足pad适配条件");
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v89, types: [T, java.util.HashMap, java.util.LinkedHashMap] */
    public final boolean LJII(CubeInternalSchemaModel cubeInternalSchemaModel, Function1<? super LynxLoadConfig, Unit> function1) {
        String schema;
        String schema2;
        boolean z;
        LynxView lynxView;
        String scene;
        TemplateBundle bundle;
        DecodeRecord decodeRecord;
        CubeInternalSchemaModel cubeInternalSchemaModelLIZJ = this.LIZLLL.LIZJ();
        if (cubeInternalSchemaModelLIZJ != null) {
            schema = cubeInternalSchemaModelLIZJ.getSchema();
        } else {
            schema = null;
        }
        if (cubeInternalSchemaModel != null) {
            schema2 = cubeInternalSchemaModel.getSchema();
        } else {
            schema2 = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("load -> current url = ");
        sb.append(schema);
        sb.append(", current status = ");
        sb.append(this.LIZLLL.LIZ());
        sb.append(" new url = ");
        sb.append(schema2);
        sb.append(", lynxView = ");
        sb.append(this.LJIIJJI);
        sb.append(", cube instance = ");
        sb.append(this);
        ALog.i("Cube", StringBuilderCache.release(sb));
        this.LJFF.LIZJ = System.currentTimeMillis();
        if (schema2 != null && !StringsKt__StringsKt.isBlank(schema2)) {
            Iterator<ICubeListener> it = this.LJII.getListeners().iterator();
            while (it.hasNext()) {
                it.next().onLoadStart(schema2);
            }
            LJI(cubeInternalSchemaModel, null);
            LJJIII.addIfAbsent(new C1533900puT(cubeInternalSchemaModel));
            CubeContext cubeContext = this.LIZLLL;
            DelegateStatus newStatus = DelegateStatus.LOADING;
            cubeContext.getClass();
            Intrinsics.checkNotNullParameter(newStatus, "newStatus");
            DelegateStatus andSet = cubeContext.LJI.getAndSet(newStatus);
            Intrinsics.checkNotNullExpressionValue(andSet, "getAndSet(...)");
            DelegateStatus delegateStatus = andSet;
            if (delegateStatus != DelegateStatus.INIT) {
                this.LIZLLL.LIZLLL(delegateStatus);
                this.LJFF.LJ = System.currentTimeMillis();
                C2333081GEd c2333081GEd = this.LJFF;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Wrong status ");
                sb2.append(delegateStatus);
                c2333081GEd.LIZJ(false, new CubeLynxError(-1, StringBuilderCache.release(sb2), null));
                return false;
            }
            if (function1 != null) {
                function1.invoke(this.LIZ.getLynxLoadConfig());
                Map<String, Object> customGlobalProps = this.LIZ.getLynxLoadConfig().getCustomGlobalProps();
                if (Intrinsics.areEqual(schema, schema2)) {
                    if (customGlobalProps != null && !customGlobalProps.isEmpty()) {
                    }
                } else if (customGlobalProps == null) {
                    customGlobalProps = new LinkedHashMap<>();
                }
                updateGlobalProps(customGlobalProps, cubeInternalSchemaModel);
            }
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            synchronized (this.LIZ) {
                Iterator<ICubeListener> it2 = this.LJIIIZ.iterator();
                while (it2.hasNext()) {
                    it2.next().onBeforeLoadTransformLynxKitParams(this.LIZ.getLynxLoadConfig());
                }
                Map<String, Object> initData = this.LIZ.getLynxLoadConfig().getInitData();
                if (initData != null) {
                    ?? linkedHashMap = new LinkedHashMap();
                    linkedHashMap.putAll(initData);
                    objectRef.element = linkedHashMap;
                }
            }
            LynxLoadConfig lynxLoadConfig = this.LIZ.getLynxLoadConfig();
            C1526580pif initParams = this.LJIIJ;
            Map map = (Map) objectRef.element;
            Intrinsics.checkNotNullParameter(lynxLoadConfig, "<this>");
            Intrinsics.checkNotNullParameter(initParams, "initParams");
            Intrinsics.checkNotNullParameter(cubeInternalSchemaModel, "cubeInternalSchemaModel");
            initParams.LJIILLIIL = lynxLoadConfig.getReadResOnMainThread();
            initParams.LJIIZILJ = lynxLoadConfig.getRenderTemplateOnMainThread();
            if (map != null && !map.isEmpty()) {
                if (cubeInternalSchemaModel.isDataDirectPassEnable()) {
                    initParams.LJIILIIL = TemplateData.fromMap(map);
                } else {
                    initParams.LJIL = C617210O2q.LIZ(map);
                }
            }
            if (cubeInternalSchemaModel.isEnableMemoryCache() && !cubeInternalSchemaModel.disableGecko()) {
                z = false;
            } else {
                z = true;
            }
            if (!z && ABManager.getInstance().getIntValue(true, "cube_code_cache_default_enable", 31744, 0) == 1) {
                LJ(cubeInternalSchemaModel);
            }
            C1526580pif c1526580pif = this.LJIIJ;
            try {
                Objects.toString(cubeInternalSchemaModel.schemaUri);
                cubeInternalSchemaModel.isEnableMemoryCache();
                cubeInternalSchemaModel.disableGecko();
                if (cubeInternalSchemaModel.isEnableMemoryCache() && !cubeInternalSchemaModel.disableGecko()) {
                    String lynxChannel = cubeInternalSchemaModel.getLynxChannel();
                    String lynxBundle = cubeInternalSchemaModel.getLynxBundle();
                    DecodeInfo decodeInfoLIZ = C1533780puH.LIZ(lynxChannel, lynxBundle);
                    if (decodeInfoLIZ != null) {
                        c1526580pif.LJJII = decodeInfoLIZ.getBundle();
                        this.LIZLLL.LJIIZILJ = String.valueOf(decodeInfoLIZ.getVersion());
                        if (lynxChannel != null && lynxChannel.length() != 0 && lynxBundle != null && lynxBundle.length() != 0 && (decodeRecord = C1533780puH.LIZJ.get(new GeckoInfo(lynxChannel, lynxBundle))) != null && decodeRecord.getCodeCached() && ABManager.getInstance().getIntValue(true, "cube_code_cache_default_enable", 31744, 0) != 1) {
                            LJ(cubeInternalSchemaModel);
                        }
                        this.LIZLLL.LIZLLL = true;
                        LJIIIIZZ(1);
                    } else {
                        this.LIZLLL.LIZLLL = false;
                        LJIIIIZZ(0);
                    }
                    Result.m1866constructorimpl(Unit.INSTANCE);
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.cu.im.cub1", "usetembunifhit", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
            View viewRealView = realView();
            if ((viewRealView instanceof LynxView) && (lynxView = (LynxView) viewRealView) != null) {
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                CubeConfig cubeConfig = this.LIZ;
                if (cubeConfig != null && (scene = cubeConfig.getScene()) != null) {
                    LruCache<GeckoInfo, DecodeInfo> lruCache = C1533780puH.LIZ;
                    List<String> list = C1533780puH.LJ.get(scene);
                    if (list != null) {
                        ArrayList arrayList3 = new ArrayList();
                        for (Object obj : list) {
                            DecodeInfo decodeInfo = (DecodeInfo) C1533780puH.LIZIZ.get(obj);
                            if (decodeInfo != null && (bundle = decodeInfo.getBundle()) != null) {
                                arrayList3.add(new Pair(obj, bundle));
                            }
                        }
                        Iterator it3 = arrayList3.iterator();
                        while (it3.hasNext()) {
                            Pair pair = (Pair) it3.next();
                            String str = (String) pair.getFirst();
                            TemplateBundle templateBundle = (TemplateBundle) pair.getSecond();
                            arrayList.add(str);
                            arrayList2.add(templateBundle);
                            lynxView.registerDynamicComponent(str, templateBundle);
                        }
                    }
                }
                if (!arrayList.isEmpty()) {
                    this.LIZLLL.LJ = arrayList;
                }
            }
            this.LJFF.LIZLLL = System.currentTimeMillis();
            Iterator<ICubeListener> it4 = this.LJII.getListeners().iterator();
            while (it4.hasNext()) {
                it4.next().onInitDataEnd();
            }
            return true;
        }
        this.LJFF.LJ = System.currentTimeMillis();
        this.LJFF.LIZJ(false, new CubeLynxError(-1, "Url is null or empty", null));
        return false;
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate
    public final void updateData(CubeInternalSchemaModel cubeInternalSchemaModel, Map<String, Object> data, String str) {
        Intrinsics.checkNotNullParameter(data, "data");
        LJIIL(cubeInternalSchemaModel, data, str, new ALambdaS915S0100000_31(data, (Map<String, Object>) 99));
    }

    public final void LJIILIIL(LynxKitView lynxKitView, Integer num, Integer num2) {
        LynxView lynxViewRealView;
        FrameLayout.LayoutParams layoutParams;
        if (lynxKitView != null && (lynxViewRealView = lynxKitView.realView()) != null) {
            ViewGroup.LayoutParams layoutParams2 = lynxViewRealView.getLayoutParams();
            if (!(layoutParams2 instanceof FrameLayout.LayoutParams) || (layoutParams = (FrameLayout.LayoutParams) layoutParams2) == null) {
                layoutParams = new FrameLayout.LayoutParams(-1, -1);
            }
            if (num != null) {
                layoutParams.width = num.intValue();
            }
            if (num2 != null) {
                layoutParams.height = num2.intValue();
            }
            layoutParams.gravity = 17;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(lynxViewRealView, layoutParams);
            ALog.i("Cube", "kitView set size : width=" + num + ",height=" + num2);
        }
    }

    public final void LJIILJJIL(LynxKitView lynxKitView, Integer num, Integer num2) {
        if (lynxKitView != null) {
            if (num != null && num2 != null) {
                lynxKitView.updateScreenMetrics(num.intValue(), num2.intValue());
                return;
            }
            ScreenInfo screenInfo = ViewUtil.INSTANCE.getScreenInfo(this.LIZ.getActivity());
            if (screenInfo == null) {
                return;
            }
            lynxKitView.updateScreenMetrics(screenInfo.LIZ, screenInfo.getHeight());
            StringBuilder sb = StringBuilderCache.get();
            sb.append("CubeInstance updateLynxScreenMetrics :  width ");
            sb.append(screenInfo.LIZ);
            sb.append(" , height ");
            sb.append(screenInfo.getHeight());
            ALog.i("Cube", StringBuilderCache.release(sb));
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate
    public final void preload(CubeInternalSchemaModel cubeInternalSchemaModel, LoadType loadType, Function1<? super LynxLoadConfig, Unit> function1) throws Throwable {
        String schema;
        Intrinsics.checkNotNullParameter(loadType, "loadType");
        if (cubeInternalSchemaModel != null) {
            schema = cubeInternalSchemaModel.getSchema();
        } else {
            schema = null;
        }
        if (LJII(cubeInternalSchemaModel, function1) && schema != null && !StringsKt__StringsKt.isBlank(schema)) {
            if (loadType == LoadType.NEW_PRELOAD_WITH_DATA || loadType == LoadType.NEW_PRELOAD_WITHOUT_DATA) {
                C1526580pif c1526580pif = this.LJIIJ;
                LynxLoadMeta.Builder builder = new LynxLoadMeta.Builder();
                builder.setUrl(schema);
                builder.setLoadMode(LynxLoadMode.PRE_PAINTING);
                c1526580pif.LJJIII = builder;
            }
            CubeContext cubeContext = this.LIZLLL;
            cubeContext.getClass();
            cubeContext.LJIJ = loadType;
            this.LJJ = LoadMode.PRELOAD;
            this.LJJI = false;
            addCubeListener(this.LJJII);
            LynxKitView lynxKitView = this.LJIIJJI;
            if (lynxKitView != null) {
                lynxKitView.load(schema, this.LJII);
            }
            this.LIZLLL.LJIILIIL.compareAndSet(true, false);
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate
    public final void updateDataWithGlobalProps(CubeInternalSchemaModel cubeInternalSchemaModel, Map<String, Object> data, String str, Map<String, Object> globalProps) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(globalProps, "globalProps");
        LJIIL(cubeInternalSchemaModel, data, str, new ALambdaS109S0400000_31(this, (CubeInstance) globalProps, (Map<String, Object>) cubeInternalSchemaModel, (CubeInternalSchemaModel) data, (Map<String, Object>) 10));
    }

    public final void LJIIIZ(LynxKitView lynxKitView, Configuration configuration, final Integer num, final Integer num2) {
        final Orientation orientation;
        final LynxView lynxViewRealView;
        Orientation[] orientationArrValues = Orientation.values();
        int length = orientationArrValues.length;
        int i = 0;
        while (true) {
            if (i < length) {
                orientation = orientationArrValues[i];
                if (orientation.ordinal() == configuration.orientation) {
                    break;
                } else {
                    i++;
                }
            } else {
                orientation = Orientation.UNKNOWN;
                break;
            }
        }
        if (orientation != this.LJIL) {
            if (lynxKitView != null && (lynxViewRealView = lynxKitView.realView()) != null) {
                onEvent(lynxViewRealView, new IEvent(orientation, this, lynxViewRealView, num, num2) { // from class: X.0pkn
                    public final Object LIZ;

                    @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                    public final String getName() {
                        return "screenOrientationChange";
                    }

                    @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                    public final Object getParams() {
                        return this.LIZ;
                    }

                    {
                        int iMax;
                        int iMin;
                        JSONObject jSONObject = new JSONObject();
                        String strName = orientation.name();
                        Locale ROOT = Locale.ROOT;
                        Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
                        String lowerCase = strName.toLowerCase(ROOT);
                        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                        jSONObject.put("screenOrientation", lowerCase);
                        if (ViewUtil.INSTANCE.getScreenInfo(this.LIZ.getActivity()) != null) {
                            int iPx2dip = UIUtils.px2dip(lynxViewRealView.getContext(), r3.getHeight());
                            int iPx2dip2 = UIUtils.px2dip(lynxViewRealView.getContext(), r3.LIZ);
                            if (orientation == Orientation.LANDSCAPE) {
                                iMax = Math.min(iPx2dip2, iPx2dip);
                                iMin = Math.max(iPx2dip2, iPx2dip);
                            } else {
                                iMax = Math.max(iPx2dip2, iPx2dip);
                                iMin = Math.min(iPx2dip2, iPx2dip);
                            }
                            try {
                                jSONObject.put("screenHeight", iMax);
                                jSONObject.put("screenWidth", iMin);
                                if (num != null) {
                                    num.intValue();
                                    jSONObject.put("kitViewWidth", num.intValue());
                                }
                                if (num2 != null) {
                                    num2.intValue();
                                    jSONObject.put("kitViewHeight", num2.intValue());
                                }
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("========sendOrientationEvent padWidthDp:");
                                sb.append(num);
                                sb.append(",padHeightDp:");
                                sb.append(num2);
                                sb.append(",sh:");
                                sb.append(iMax);
                                sb.append(",sw:");
                                sb.append(iMin);
                                ALog.i("Cube", StringBuilderCache.release(sb));
                                Result.m1866constructorimpl(Unit.INSTANCE);
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.cu.im.CubeInstance$sendOrientationEvent$1$1", "<i", "java/lang/Throwable", ProfileManager.VERSION);
                                Result.m1866constructorimpl(ResultKt.createFailure(th));
                            }
                        }
                        this.LIZ = jSONObject;
                    }
                });
            }
            this.LJIL = orientation;
        }
    }

    public final void LJIIL(CubeInternalSchemaModel cubeInternalSchemaModel, Map<String, Object> map, String str, Function1<? super LynxKitView, Unit> function1) {
        String schema;
        Object objCreateFailure;
        LynxKitView lynxKitView;
        long j;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateData -> current url = ");
        CubeInternalSchemaModel cubeInternalSchemaModelLIZJ = this.LIZLLL.LIZJ();
        String schema2 = null;
        if (cubeInternalSchemaModelLIZJ != null) {
            schema = cubeInternalSchemaModelLIZJ.getSchema();
        } else {
            schema = null;
        }
        sb.append(schema);
        sb.append(", current status = ");
        sb.append(this.LIZLLL.LIZ());
        sb.append(", lynxView = ");
        sb.append(this.LJIIJJI);
        sb.append(", cube instance = ");
        sb.append(this);
        ALog.i("Cube", StringBuilderCache.release(sb));
        if (this.LIZLLL.LIZ() != DelegateStatus.DESTROYED && this.LIZLLL.LIZ() != DelegateStatus.FAIL) {
            Ref.LongRef longRef = new Ref.LongRef();
            try {
                lynxKitView = this.LJIIJJI;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.cu.im.cub1", "ud", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (lynxKitView != null) {
                if (this.LJJIFFI) {
                    this.LJJIFFI = false;
                    if (isPreloadSuccess()) {
                        map.put("__lynx_timing_flag", "__lynx_timing_actual_fmp");
                        C2333131GEi c2333131GEi = this.LIZJ;
                        if (cubeInternalSchemaModel != null) {
                            j = cubeInternalSchemaModel.schemaCost;
                        } else {
                            j = 0;
                        }
                        c2333131GEi.c = j;
                    }
                }
                Iterator<ICubeListener> it = this.LJIIIZ.iterator();
                while (it.hasNext()) {
                    it.next().onBeforeUpdateData(map);
                }
                if (str != null && str.length() != 0) {
                    map.put("__lynx_timing_flag", str);
                }
                LJIIJJI();
                long jCurrentTimeMillis = System.currentTimeMillis();
                function1.invoke(lynxKitView);
                longRef.element = System.currentTimeMillis() - jCurrentTimeMillis;
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                if (thM1869exceptionOrNullimpl != null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("cube instance updateData error ");
                    sb2.append(this.LIZLLL.LJIILJJIL);
                    sb2.append(", ");
                    CubeInternalSchemaModel cubeInternalSchemaModelLIZJ2 = this.LIZLLL.LIZJ();
                    if (cubeInternalSchemaModelLIZJ2 != null) {
                        schema2 = cubeInternalSchemaModelLIZJ2.getSchema();
                    }
                    sb2.append(schema2);
                    ALog.e("Cube", StringBuilderCache.release(sb2), thM1869exceptionOrNullimpl);
                    this.LJFF.LJ(longRef.element, thM1869exceptionOrNullimpl.getMessage(), map, false);
                }
                if (Result.m1873isSuccessimpl(objCreateFailure)) {
                    this.LJFF.LJ(longRef.element, null, map, true);
                    return;
                }
                return;
            }
            throw new IllegalStateException("lynx kit view is null");
        }
        C2333081GEd c2333081GEd = this.LJFF;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("Wrong status ");
        sb3.append(this.LIZLLL.LIZ());
        c2333081GEd.LJ(0L, StringBuilderCache.release(sb3), map, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0089  */
    /* JADX WARN: Type inference failed for: r0v27, types: [X.1GEm] */
    /* JADX WARN: Type inference failed for: r0v28, types: [X.1GEp] */
    /* JADX WARN: Type inference failed for: r0v31, types: [com.bytedance.ies.ugc.aweme.cube.impl.CubeInstance$defaultListener$1] */
    /* JADX WARN: Type inference failed for: r0v58, types: [X.1GEe] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public CubeInstance(com.bytedance.ies.ugc.aweme.cube.api.config.CubeConfig r10, com.bytedance.ies.bullet.service.base.api.BaseServiceContext r11, com.bytedance.ies.bullet.lynx.LynxKitService r12, X.C1521720pap r13) {
        /*
            Method dump skipped, instructions count: 627
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.cube.impl.CubeInstance.<init>(com.bytedance.ies.ugc.aweme.cube.api.config.CubeConfig, com.bytedance.ies.bullet.service.base.api.BaseServiceContext, com.bytedance.ies.bullet.lynx.LynxKitService, X.0pap):void");
    }

    public static Map LJFF(CubeInstance cubeInstance, Integer num, Integer num2, CubeInternalSchemaModel cubeInternalSchemaModel, int i) {
        LinkedHashMap linkedHashMap = null;
        if ((i & 1) != 0) {
            num = null;
        }
        if ((i & 2) != 0) {
            num2 = null;
        }
        if ((i & 4) != 0) {
            cubeInternalSchemaModel = null;
        }
        cubeInstance.getClass();
        if (cubeInternalSchemaModel != null && C1540280q4l.LIZ(cubeInternalSchemaModel)) {
            Pair pairLIZIZ = C1540280q4l.LIZIZ(cubeInstance.LIZ.getActivity(), cubeInternalSchemaModel);
            Integer num3 = (Integer) pairLIZIZ.getFirst();
            Integer num4 = (Integer) pairLIZIZ.getSecond();
            if (num3 != null) {
                num = Integer.valueOf(UIUtils.px2dip(cubeInstance.LIZ.getActivity(), num3.intValue()));
            } else {
                num = null;
            }
            if (num4 != null) {
                num2 = Integer.valueOf(UIUtils.px2dip(cubeInstance.LIZ.getActivity(), num4.intValue()));
            } else {
                num2 = null;
            }
        }
        if (num != null || num2 != null) {
            linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("adaptPad", Boolean.TRUE);
            if (num != null) {
                linkedHashMap.put("contentWidth", Integer.valueOf(num.intValue()));
            }
            if (num2 != null) {
                linkedHashMap.put("contentHeight", Integer.valueOf(num2.intValue()));
            }
        }
        return linkedHashMap;
    }
}
