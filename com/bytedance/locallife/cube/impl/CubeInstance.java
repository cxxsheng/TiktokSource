package com.bytedance.locallife.cube.impl;

import X.AbstractC1559250qZM;
import X.C1509930pHo;
import X.C1516410pSG;
import X.C1516570pSW;
import X.C1520830pZO;
import X.C1526580pif;
import X.C1527070pjS;
import X.C1527310pjq;
import X.C1527340pjt;
import X.C1533880puR;
import X.C1533950puY;
import X.C1533960puZ;
import X.C1533980pub;
import X.C1534030pug;
import X.C1540270q4k;
import X.C1559240qZL;
import X.C1898730zOu;
import X.C1GF3;
import X.C1GFA;
import X.C2227051BzI;
import X.C2287971EaG;
import X.C2329281Fzn;
import X.C2329291Fzo;
import X.C2333051GEa;
import X.C2333061GEb;
import X.C2333071GEc;
import X.C2333141GEj;
import X.C2333231GEs;
import X.C2333251GEu;
import X.C2333261GEv;
import X.C2333271GEw;
import X.C714150Rt4;
import X.InterfaceC1533850puO;
import X.InterfaceC1898750zOw;
import X.ViewOnAttachStateChangeListenerC2333181GEn;
import X.ViewTreeObserverOnGlobalLayoutListenerC2333211GEq;
import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.PointF;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.core.view.ScrollingView;
import com.GlobalProxyLancet;
import com.bytedance.android.monitorV2.lynx.LynxViewMonitor;
import com.bytedance.android.monitorV2.lynx.config.LynxViewMonitorConfig;
import com.bytedance.android.monitorV2.lynx_helper.LynxViewMonitorHelper;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.BulletContextManager;
import com.bytedance.ies.bullet.core.kit.bridge.IEvent;
import com.bytedance.ies.bullet.core.kit.service.BaseBridgeService;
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
import com.bytedance.ies.stark.framework.HybridDevTool;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.locallife.cube.api.config.CubeConfig;
import com.bytedance.locallife.cube.api.config.CubeContext;
import com.bytedance.locallife.cube.api.config.LoadType;
import com.bytedance.locallife.cube.api.config.LynxLoadConfig;
import com.bytedance.locallife.cube.api.i.ICubeListener;
import com.bytedance.locallife.cube.api.i.IPoiLynxKitDelegate;
import com.bytedance.locallife.cube.api.model.CubeInternalSchemaModel;
import com.bytedance.locallife.cube.api.model.DelegateStatus;
import com.bytedance.locallife.cube.api.model.LoadMode;
import com.bytedance.locallife.cube.delegate.PoiLynxViewClientDelegate;
import com.bytedance.locallife.cube.delegate.PoiResourceLoaderCallbackDelegate;
import com.bytedance.locallife.cube.experiments.CubeSettings;
import com.bytedance.locallife.cube.mob.PoiLynxKitMonitor;
import com.bytedance.locallife.cube.mob.PoiLynxKitReportInfo;
import com.bytedance.locallife.cube.view.CubeLynxTagView;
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
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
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
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes47.dex */
public final class CubeInstance extends DefaultLynxDelegate implements IPoiLynxKitDelegate, InterfaceC1898750zOw {
    public static final CopyOnWriteArrayList<C1533880puR> LJJII;
    public final CubeConfig LIZ;
    public final IServiceContext LIZIZ;
    public final C2333141GEj LIZJ;
    public final CubeContext LIZLLL;
    public final Lazy LJ;
    public final C2333071GEc LJFF;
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
    public final ViewOnAttachStateChangeListenerC2333181GEn LJIILLIIL;
    public final ViewTreeObserverOnGlobalLayoutListenerC2333211GEq LJIIZILJ;
    public boolean LJIJ;
    public final Lazy LJIJI;
    public final CubeInstance$defaultListener$1 LJIJJ;
    public Orientation LJIJJLI;
    public LoadMode LJIL;
    public volatile boolean LJJ;
    public boolean LJJI;
    public final C2333061GEb LJJIFFI;

    private final String redirectIfNeed(String str) {
        return str;
    }

    @Override // com.bytedance.locallife.cube.api.i.IPoiLynxKitDelegate
    @Deprecated(message = "use load(url: String, initData: Map<String, Any>?, dynamicInitConfig: LynxDynamicInitConfig?) instead")
    public final void load() {
    }

    @Override // com.bytedance.locallife.cube.api.i.IPoiLynxKitDelegate
    public final CubeConfig getCubeConfig() {
        return this.LIZ;
    }

    @Override // com.bytedance.locallife.cube.api.i.IPoiLynxKitDelegate
    public final CubeContext getCubeContext() {
        return this.LIZLLL;
    }

    @Override // com.bytedance.locallife.cube.api.i.IPoiLynxKitDelegate
    public final C2333141GEj getCubeTiming() {
        return this.LIZJ;
    }

    @Override // com.bytedance.locallife.cube.api.i.IPoiLynxKitDelegate
    public final boolean isJsRuntimeReady() {
        return this.LJIJ;
    }

    @Override // com.bytedance.ies.bullet.lynx.impl.DefaultLynxDelegate, X.AbstractC1526910pjC
    public final C1527310pjq provideRenderCallback() {
        return this.LJIIIIZZ;
    }

    @Override // com.bytedance.locallife.cube.api.i.IPoiLynxKitDelegate
    @Deprecated(message = "use CubeContext to get container id instead", replaceWith = @ReplaceWith(expression = "cubeContext.containerId", imports = {}))
    public final String getContainerID() {
        return this.LIZLLL.LJIILL;
    }

    @Override // com.bytedance.locallife.cube.api.i.IPoiLynxKitDelegate
    @Deprecated(message = "use CubeContext to get delegate status instead", replaceWith = @ReplaceWith(expression = "cubeContext.currentStatus()", imports = {}))
    public final DelegateStatus getDelegateStatus() {
        return this.LIZLLL.LIZ();
    }

    @Override // com.bytedance.locallife.cube.api.i.IPoiLynxKitDelegate
    @Deprecated(message = "use CubeContext to get ResourceInfo instead", replaceWith = @ReplaceWith(expression = "cubeContext.resourceInfo", imports = {}))
    public final ResourceInfo getResourceInfo() {
        return this.LIZLLL.LJIILLIIL;
    }

    @Override // com.bytedance.locallife.cube.api.i.IPoiLynxKitDelegate
    @Deprecated(message = "no longer needed, to be deleted")
    public final boolean isSyncFlushEnabled() {
        return this.LJIIJ.LJIILL;
    }

    @Override // com.bytedance.locallife.cube.api.i.IPoiLynxKitDelegate
    public final void onHide() {
        LynxKitView lynxKitView = this.LJIIJJI;
        if (lynxKitView != null) {
            lynxKitView.onHide();
        }
    }

    @Override // com.bytedance.locallife.cube.api.i.IPoiLynxKitDelegate
    public final void onShow() throws JSONException {
        LynxKitView lynxKitView = this.LJIIJJI;
        if (lynxKitView != null) {
            lynxKitView.onShow();
        }
    }

    @Override // com.bytedance.locallife.cube.api.i.IPoiLynxKitDelegate
    @Deprecated(message = "no longer need")
    public final void reload() {
        LynxKitView lynxKitView = this.LJIIJJI;
        if (lynxKitView != null) {
            lynxKitView.reload();
        }
    }

    static {
        new C1533950puY();
        LJJII = new CopyOnWriteArrayList<>();
    }

    @Override // com.bytedance.locallife.cube.api.i.IPoiLynxKitDelegate
    public final ContextProviderFactory contextProviderFactory() {
        return (ContextProviderFactory) this.LJ.getValue();
    }

    @Override // com.bytedance.ies.bullet.lynx.impl.DefaultLynxDelegate, X.AbstractC1526910pjC
    public final String getDebugUrl() {
        String debugUrl = super.getDebugUrl();
        if (debugUrl == null) {
            C1533980pub.LJFF();
            C1533960puZ.LIZ.LIZLLL();
            return null;
        }
        return debugUrl;
    }

    @Override // com.bytedance.ies.bullet.lynx.impl.DefaultLynxDelegate, X.AbstractC1526910pjC
    public final C1526580pif provideLynxInitParams() {
        C1526580pif c1526580pif = this.LJIIJ;
        C1533980pub.LJFF();
        C1533960puZ.LIZ.LIZLLL();
        return c1526580pif;
    }

    @Override // com.bytedance.locallife.cube.api.i.IPoiLynxKitDelegate
    public final View realView() {
        LynxKitView lynxKitView = this.LJIIJJI;
        if (lynxKitView != null) {
            return lynxKitView.realView();
        }
        return null;
    }

    @Override // com.bytedance.locallife.cube.api.i.IPoiLynxKitDelegate
    @Deprecated(message = "temp function for GoodsDetail, to be deleted")
    public final int getAsyncLayoutThreadStrategy() {
        Integer num;
        C1527070pjS c1527070pjS = this.LJIIJ.LIZ;
        if (c1527070pjS != null && (num = c1527070pjS.LIZIZ) != null) {
            return num.intValue();
        }
        return ThreadStrategyForRendering.ALL_ON_UI.id();
    }

    @Override // com.bytedance.locallife.cube.api.i.IPoiLynxKitDelegate
    public final void syncFlush() {
        LynxView lynxView;
        View viewRealView = realView();
        if ((viewRealView instanceof LynxView) && (lynxView = (LynxView) viewRealView) != null) {
            lynxView.syncFlush();
            lynxView.requestLayout();
        }
    }

    @Override // com.bytedance.locallife.cube.api.i.IPoiLynxKitDelegate
    public final boolean isPreloadSuccess() {
        CubeContext cubeContext = this.LIZLLL;
        if (cubeContext.LJIIIIZZ) {
            if (cubeContext.LIZ() != DelegateStatus.SUCCESS) {
                if (this.LJIL == LoadMode.PRELOAD && this.LIZLLL.LIZ() == DelegateStatus.LOADING && this.LJJ) {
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
        C2333071GEc c2333071GEc = this.LJFF;
        if (c2333071GEc.LIZ.LIZJ == c2333071GEc.LIZIZ && (lynxKitView = this.LJIIJJI) != null && (lynxViewRealView = lynxKitView.realView()) != null) {
            TimingHandler.ExtraTimingInfo extraTimingInfo = new TimingHandler.ExtraTimingInfo();
            Long l = C2333051GEa.LIZLLL.get(this.LIZLLL.LJIILL);
            long jLongValue3 = 0;
            if (l == null) {
                jLongValue = 0;
            } else {
                jLongValue = l.longValue();
            }
            extraTimingInfo.mOpenTime = jLongValue;
            C2333071GEc c2333071GEc2 = this.LJFF;
            extraTimingInfo.mPrepareTemplateStart = c2333071GEc2.LJIIIIZZ;
            extraTimingInfo.mPrepareTemplateEnd = c2333071GEc2.LJIIIZ;
            Long l2 = C2333051GEa.LIZIZ.get(this.LIZLLL.LJIILL);
            if (l2 == null) {
                jLongValue2 = 0;
            } else {
                jLongValue2 = l2.longValue();
            }
            extraTimingInfo.mContainerInitStart = jLongValue2;
            Long l3 = C2333051GEa.LIZJ.get(this.LIZLLL.LJIILL);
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
            InterfaceC1533850puO interfaceC1533850puOLIZ = C1533980pub.LIZ();
            if (interfaceC1533850puOLIZ != null && ((C1534030pug) interfaceC1533850puOLIZ).LIZ("cube_enable_image_async_load", 0) == 1) {
                lynxContext.setEnableAsyncImageCallback(this.LIZ.getLynxLoadConfig().getEnablePreFetchImage());
            }
        }
        C1533980pub.LJFF();
        C1533960puZ.LIZ.LIZLLL();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v6, types: [android.view.View] */
    @Override // com.bytedance.locallife.cube.api.i.IPoiLynxKitDelegate
    public final void addTagView() {
        final LynxView lynxView;
        int i = CubeLynxTagView.a;
        View viewRealView = realView();
        final LynxView lynxView2 = null;
        if (viewRealView instanceof LynxView) {
            lynxView = (LynxView) viewRealView;
        } else {
            lynxView = null;
        }
        C1GF3 c1gf3 = new C1GF3();
        LynxEnv.inst().getLynxVersion();
        String str = "unknown";
        String strLIZIZ = this.LIZLLL.LIZIZ(false);
        if (strLIZIZ != null) {
            str = strLIZIZ;
        }
        c1gf3.LIZ = str;
        if (lynxView != null) {
            Context context = lynxView.getContext();
            LynxView lynxView3 = lynxView;
            while (true) {
                if (lynxView3 != null) {
                    if (lynxView3.getParent() instanceof ScrollingView) {
                        if (lynxView3 instanceof ViewGroup) {
                            lynxView2 = lynxView3;
                        }
                    } else {
                        Object parent = lynxView3.getParent();
                        if (!(parent instanceof View)) {
                            break;
                        } else {
                            lynxView3 = (View) parent;
                        }
                    }
                } else {
                    break;
                }
            }
            if (context != null && lynxView2 != null) {
                C1533980pub.LJFF();
                if (C1533960puZ.LIZ.LIZIZ()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Cube(");
                    sb.append(c1gf3);
                    sb.append(')');
                    final String strRelease = StringBuilderCache.release(sb);
                    TimonTransmit.android_view_View_post(lynxView, new Runnable() { // from class: X.05iW
                        public CallbackRunnable _d_p;

                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // java.lang.Runnable
                        public final void run() {
                            RelativeLayout.LayoutParams layoutParams;
                            TextView textView;
                            int i2 = CubeLynxTagView.a;
                            String str2 = strRelease;
                            final LynxView lynxView4 = lynxView;
                            ViewGroup viewGroup = lynxView2;
                            int childCount = viewGroup.getChildCount();
                            for (int i3 = 0; i3 < childCount; i3++) {
                                if (viewGroup.getChildAt(i3) instanceof CubeLynxTagView) {
                                    return;
                                }
                            }
                            if (viewGroup instanceof FrameLayout) {
                                FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
                                layoutParams2.gravity = 8388691;
                                int i4 = CubeLynxTagView.a;
                                layoutParams2.leftMargin = i4;
                                layoutParams2.bottomMargin = i4;
                                layoutParams = layoutParams2;
                            } else if (viewGroup instanceof RelativeLayout) {
                                RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, -2);
                                layoutParams3.addRule(9);
                                layoutParams3.addRule(12);
                                int i5 = CubeLynxTagView.a;
                                layoutParams3.leftMargin = i5;
                                layoutParams3.bottomMargin = i5;
                                layoutParams = layoutParams3;
                            } else {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(lynxView4.getContext(), "LynxView非法父视图，不显示tag", 0));
                                return;
                            }
                            TextView textView2 = null;
                            View viewInflate = LayoutInflater.from(lynxView4.getContext()).inflate(R.layout.__res_0x7f0d0acd, (ViewGroup) null);
                            if ((viewInflate instanceof CubeLynxTagView) && (textView = (TextView) viewInflate) != null) {
                                textView.setText(str2);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new View.OnClickListener() { // from class: X.050H
                                    public final void LIZ() {
                                        Object objValueOf;
                                        LynxView lynxView5 = lynxView4;
                                        try {
                                            if (!HybridDevTool.isEnable()) {
                                                HybridDevTool.switchDevTool(lynxView5.getContext(), true);
                                                objValueOf = Unit.INSTANCE;
                                            } else {
                                                objValueOf = Boolean.valueOf(HybridDevTool.openInstancePanel$default(lynxView5, (String) null, 2, (Object) null));
                                            }
                                            Result.m1866constructorimpl(objValueOf);
                                        } catch (Throwable th) {
                                            CatcherTrace.reportThrowable(th, "c.b.lo.cu.v.CubeLynxTagView$Companion$attachToViewInner$tagView$2$1", "com_bytedance_locallife_cube_view_CubeLynxTagView$Companion$attachToViewInner$tagView$2$1__onClick$___twin___", "java/lang/Throwable", ProfileManager.VERSION);
                                            Result.m1866constructorimpl(ResultKt.createFailure(th));
                                        }
                                    }

                                    @Override // android.view.View.OnClickListener
                                    public final void onClick(View view) {
                                        ViewEventTracker.onViewClick(view);
                                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                            LIZIZ(this, view);
                                        } else {
                                            OperateMonitor.onClick(view, C050H.class.getName());
                                            LIZIZ(this, view);
                                        }
                                    }

                                    public static void LIZIZ(C050H c050h, View view) {
                                        String simpleName;
                                        c050h.LIZ();
                                        try {
                                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                                String strLIZ = v2.LIZ();
                                                StringBuilder sb2 = new StringBuilder();
                                                sb2.append(System.currentTimeMillis());
                                                sb2.append(",2,");
                                                sb2.append(c050h.toString());
                                                sb2.append(',');
                                                if (view == null) {
                                                    simpleName = null;
                                                } else {
                                                    simpleName = view.getClass().getSimpleName();
                                                }
                                                sb2.append(simpleName);
                                                sb2.append(',');
                                                sb2.append(strLIZ);
                                                C0XNL.LIZJ.LIZ(sb2.toString());
                                            }
                                        } catch (Exception e) {
                                            CatcherTrace.reportThrowable(e, "c.b.lo.cu.v.CubeLynxTagView$Companion$attachToViewInner$tagView$2$1", "com_bytedance_locallife_cube_view_CubeLynxTagView$Companion$attachToViewInner$tagView$2$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                                        }
                                    }
                                });
                                textView2 = textView;
                            }
                            viewGroup.addView(textView2, layoutParams);
                        }
                    });
                }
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
        if (!CubeSettings.LIZ().getDisableGlobalPropsSafeArea()) {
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
        }
        C1533980pub.LIZLLL().LJII();
        C2329291Fzo.LIZ.LIZ((ContextProviderFactory) this.LJ.getValue());
        return linkedHashMap;
    }

    @Override // com.bytedance.ies.bullet.lynx.impl.DefaultLynxDelegate, X.AbstractC1526910pjC
    public final List<Behavior> provideBehavior() {
        if (!CubeSettings.LIZ().getEnableBizExpandNaComponent()) {
            return super.provideBehavior();
        }
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(super.provideBehavior());
        C1533980pub.LIZLLL().LJIIIIZZ();
        for (AbstractC1559250qZM abstractC1559250qZM : C2329281Fzn.LIZ.LIZIZ((ContextProviderFactory) this.LJ.getValue())) {
            C1559240qZL.LIZ.getClass();
            arrayList.add(C1559240qZL.LIZ(abstractC1559250qZM));
        }
        C1533980pub.LIZLLL().LJIIIIZZ();
        Iterator<T> it = C2329281Fzn.LIZ.LIZ().iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        InterfaceC1533850puO interfaceC1533850puOLIZ = C1533980pub.LIZ();
        if (interfaceC1533850puOLIZ != null && ((C1534030pug) interfaceC1533850puOLIZ).LIZ("cube_enable_image_component_async_create", 0) == 1) {
            arrayList.add(new Behavior() { // from class: X.0qsI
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

    @Override // com.bytedance.locallife.cube.api.i.IPoiLynxKitDelegate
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
        DelegateStatus andSet = cubeContext.LJFF.getAndSet(newStatus);
        Intrinsics.checkNotNullExpressionValue(andSet, "status.getAndSet(newStatus)");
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
        C2333271GEw.LIZLLL(StringBuilderCache.release(sb));
        if (delegateStatus == newStatus) {
            C2333071GEc c2333071GEc = this.LJFF;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Wrong status ");
            sb2.append(delegateStatus);
            c2333071GEc.LIZIZ(false, delegateStatus, StringBuilderCache.release(sb2));
            return;
        }
        C1533980pub.LIZLLL().LJIIJ();
        C1898730zOu.LIZ.LIZIZ(this);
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
        C2333051GEa.LIZ.remove(sessionId);
        ConcurrentHashMap<String, Long> concurrentHashMap = C2333051GEa.LIZIZ;
        concurrentHashMap.remove(sessionId);
        concurrentHashMap.remove(sessionId);
        C2333051GEa.LIZLLL.remove(sessionId);
        LynxKitView lynxKitView2 = this.LJIIJJI;
        if (lynxKitView2 != null) {
            IKitViewService.DefaultImpls.destroy$default(lynxKitView2, false, 1, null);
        }
        this.LJFF.LIZIZ(true, delegateStatus, null);
        if (!CubeSettings.LIZ().getEnableJsbReleaseOpt()) {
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

    @Override // com.bytedance.locallife.cube.api.i.IPoiLynxKitDelegate
    public final void setOnSizeChangedListener(Function0<Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LJIILIIL = listener;
    }

    @Override // X.InterfaceC1898750zOw
    public final void LIZ(C714150Rt4 cubeBroadCastEvent) {
        Intrinsics.checkNotNullParameter(cubeBroadCastEvent, "cubeBroadCastEvent");
        sendEvent(cubeBroadCastEvent.LIZ, cubeBroadCastEvent.LIZIZ);
    }

    @Override // com.bytedance.ies.bullet.lynx.impl.DefaultLynxDelegate, X.AbstractC1526910pjC
    public final void setDebugInitialData(String data) {
        Intrinsics.checkNotNullParameter(data, "data");
        super.setDebugInitialData(data);
    }

    @Override // com.bytedance.locallife.cube.api.i.IPoiLynxKitDelegate
    public final void addCubeListener(ICubeListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LJII.getListeners().addIfAbsent(listener);
        this.LJIIIIZZ.getListeners().addIfAbsent(listener);
        this.LJIIIZ.addIfAbsent(listener);
    }

    @Override // com.bytedance.locallife.cube.api.i.IPoiLynxKitDelegate
    public final LynxBaseUI findLynxUIById(String id) {
        LynxView lynxView;
        Intrinsics.checkNotNullParameter(id, "id");
        View viewRealView = realView();
        if (!(viewRealView instanceof LynxView) || (lynxView = (LynxView) viewRealView) == null) {
            return null;
        }
        return lynxView.findUIByIdSelector(id);
    }

    @Override // com.bytedance.locallife.cube.api.i.IPoiLynxKitDelegate
    public final View findViewByIdSelector(String id) {
        LynxView lynxView;
        Intrinsics.checkNotNullParameter(id, "id");
        View viewRealView = realView();
        if (!(viewRealView instanceof LynxView) || (lynxView = (LynxView) viewRealView) == null) {
            return null;
        }
        return lynxView.findViewByIdSelector(id);
    }

    @Override // com.bytedance.locallife.cube.api.i.IPoiLynxKitDelegate
    public final void layoutLynxUI(String id) {
        LynxView lynxView;
        LynxBaseUI lynxBaseUIFindUIByIdSelector;
        Intrinsics.checkNotNullParameter(id, "id");
        View viewRealView = realView();
        if ((viewRealView instanceof LynxView) && (lynxView = (LynxView) viewRealView) != null && (lynxBaseUIFindUIByIdSelector = lynxView.findUIByIdSelector(id)) != null) {
            lynxBaseUIFindUIByIdSelector.layout();
        }
    }

    @Override // com.bytedance.locallife.cube.api.i.IPoiLynxKitDelegate
    public final void measureLynxUI(String id) {
        LynxView lynxView;
        LynxBaseUI lynxBaseUIFindUIByIdSelector;
        Intrinsics.checkNotNullParameter(id, "id");
        View viewRealView = realView();
        if ((viewRealView instanceof LynxView) && (lynxView = (LynxView) viewRealView) != null && (lynxBaseUIFindUIByIdSelector = lynxView.findUIByIdSelector(id)) != null) {
            lynxBaseUIFindUIByIdSelector.measure();
        }
    }

    @Override // com.bytedance.locallife.cube.api.i.IPoiLynxKitDelegate
    @Deprecated(message = "no longer need")
    public final void reloadTemplate(Map<String, ? extends Object> data) {
        LynxView lynxViewRealView;
        Intrinsics.checkNotNullParameter(data, "data");
        LynxKitView lynxKitView = this.LJIIJJI;
        if (lynxKitView != null && (lynxViewRealView = lynxKitView.realView()) != null) {
            lynxViewRealView.reloadTemplate(TemplateData.fromMap(data));
        }
    }

    @Override // com.bytedance.locallife.cube.api.i.IPoiLynxKitDelegate
    public final void removeCubeListener(ICubeListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LJII.getListeners().remove(listener);
        this.LJIIIIZZ.getListeners().remove(listener);
        this.LJIIIZ.remove(listener);
    }

    @Override // com.bytedance.locallife.cube.api.i.IPoiLynxKitDelegate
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
            C1GFA c1gfa = C1GFA.LIZ;
            String schema = cubeInternalSchemaModel.getSchema();
            c1gfa.getClass();
            String strLIZJ = C1GFA.LIZJ(schema);
            if (strLIZJ != null) {
                LynxKitView lynxKitView = this.LJIIJJI;
                if (lynxKitView != null && (lynxViewRealView = lynxKitView.realView()) != null) {
                    lynxViewRealView.setEnableUserCodeCache(true, strLIZJ);
                }
                this.LIZLLL.LJ = true;
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.m1866constructorimpl(unit);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.cu.im.cub1", "enacodca", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    @Override // com.bytedance.ies.bullet.lynx.impl.DefaultLynxDelegate, X.AbstractC1526910pjC
    public final void release(IKitViewService kitViewService) {
        LynxView lynxViewRealView;
        LynxBDXBridge lynxBDXBridge;
        Intrinsics.checkNotNullParameter(kitViewService, "kitViewService");
        super.release(kitViewService);
        if (!CubeSettings.LIZ().getEnableJsbReleaseOpt() && (lynxBDXBridge = this.LJIIL) != null) {
            lynxBDXBridge.release();
        }
        LynxKitView lynxKitView = this.LJIIJJI;
        if (lynxKitView != null && (lynxViewRealView = lynxKitView.realView()) != null) {
            LynxViewMonitorHelper.unregisterLynxMonitor(lynxViewRealView);
        }
    }

    public final void LJIIIIZZ(int i) {
        String schema;
        C2333071GEc c2333071GEc = this.LJFF;
        c2333071GEc.getClass();
        try {
            CubeInternalSchemaModel cubeInternalSchemaModelLIZJ = c2333071GEc.LIZ.LIZJ();
            if (cubeInternalSchemaModelLIZJ != null) {
                schema = cubeInternalSchemaModelLIZJ.getSchema();
            } else {
                schema = null;
            }
            String str = c2333071GEc.LIZ.LJIIJJI;
            JSONObject jSONObjectLIZ = c2333071GEc.LIZ();
            jSONObjectLIZ.put("status", i);
            PoiLynxKitReportInfo poiLynxKitReportInfo = new PoiLynxKitReportInfo(null, schema, null, jSONObjectLIZ, str);
            poiLynxKitReportInfo.setEventName("cube_predecode_hit_result");
            PoiLynxKitMonitor.LIZIZ(poiLynxKitReportInfo);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.cu.im.cub3", "rhitdec", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    @Override // com.bytedance.locallife.cube.api.i.IPoiLynxKitDelegate
    public final void onConfigurationChanged(Configuration configuration) {
        if (configuration != null && !LJI(this.LIZLLL.LIZJ(), configuration)) {
            try {
                CubeInternalSchemaModel cubeInternalSchemaModelLIZJ = this.LIZLLL.LIZJ();
                if (cubeInternalSchemaModelLIZJ != null && Intrinsics.areEqual(cubeInternalSchemaModelLIZJ.queryBooleanParam("enable_screen_config_adapter", null), Boolean.TRUE)) {
                    LJIIIZ(this.LJIIJJI, configuration, null, null);
                    LJIILJJIL(this.LJIIJJI, null, null);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.lo.cu.im.cub1", "ocon22cha1", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onConfigurationChanged adapter error ");
                sb.append(e);
                C2333271GEw.LIZIZ(StringBuilderCache.release(sb));
            }
        }
    }

    @Override // com.bytedance.ies.bullet.lynx.impl.DefaultLynxDelegate, X.AbstractC1526910pjC
    public final void injectLynxBuilder(LynxViewBuilder viewBuilder) {
        C2333231GEs c2333231GEs;
        HashSet hashSet;
        HashSet hashSet2;
        HashSet hashSet3;
        HashSet hashSet4;
        HashSet hashSet5;
        Intrinsics.checkNotNullParameter(viewBuilder, "viewBuilder");
        String str = this.LJIIJ.LJIJJ;
        if (str == null) {
            str = "";
        }
        LynxBDXBridge lynxBDXBridge = new LynxBDXBridge(this.LIZ.getActivity(), str);
        this.LJIIL = lynxBDXBridge;
        lynxBDXBridge.LJI(viewBuilder);
        InterfaceC1533850puO interfaceC1533850puOLIZ = C1533980pub.LIZ();
        if (interfaceC1533850puOLIZ != null && (c2333231GEs = (C2333231GEs) ((C1534030pug) interfaceC1533850puOLIZ).LIZIZ(C2333231GEs.class)) != null) {
            ArrayList arrayList = new ArrayList();
            Map<String, C2333251GEu> mapLIZ = c2333231GEs.LIZ();
            if (mapLIZ != null) {
                for (Map.Entry<String, C2333251GEu> entry : mapLIZ.entrySet()) {
                    String[] strArrLJ = entry.getValue().LJ();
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
                    } else {
                        hashSet5 = null;
                    }
                    arrayList.add(new C1520830pZO(hashSet, hashSet2, hashSet3, hashSet4, hashSet5));
                }
            }
            LynxBDXBridge lynxBDXBridge2 = this.LJIIL;
            if (lynxBDXBridge2 != null) {
                lynxBDXBridge2.LJFF(arrayList, c2333231GEs.LIZIZ());
            }
        }
    }

    @Override // com.bytedance.ies.bullet.lynx.impl.DefaultLynxDelegate, X.AbstractC1526910pjC
    public final void onLynxViewCreated(View view) {
        MethodFinder methodFinderCreateFirstFinder;
        LynxBDXBridge lynxBDXBridge;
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
                    LynxBDXBridge lynxBDXBridge2 = this.LJIIL;
                    if (lynxBDXBridge2 != null) {
                        lynxBDXBridge2.addCustomMethodFinder(methodFinder);
                    }
                }
            }
            if ((iBridgeService instanceof BaseBridgeService) && (methodFinderCreateFirstFinder = ((BaseBridgeService) iBridgeService).createFirstFinder(contextProviderFactoryLIZ)) != null && (lynxBDXBridge = this.LJIIL) != null) {
                lynxBDXBridge.addCustomMethodFinder(methodFinderCreateFirstFinder, 0);
            }
            LynxBDXBridge lynxBDXBridge3 = this.LJIIL;
            if (lynxBDXBridge3 != null) {
                lynxBDXBridge3.LIZLLL(lynxView);
            }
            LynxBDXBridge lynxBDXBridge4 = this.LJIIL;
            if (lynxBDXBridge4 != null) {
                lynxBDXBridge4.registerService(ContextProviderFactory.class, contextProviderFactoryLIZ);
            }
        }
    }

    @Override // com.bytedance.locallife.cube.api.i.IPoiLynxKitDelegate
    public final void updateScreenMetrics(int i, int i2) {
        LynxKitView lynxKitView = this.LJIIJJI;
        if (lynxKitView != null) {
            lynxKitView.updateScreenMetrics(i, i2);
        }
    }

    @Override // com.bytedance.locallife.cube.api.i.IPoiLynxKitDelegate
    public final void sendEvent(String eventName, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        WritableMap writableMapLIZIZ = C1516570pSW.LIZIZ(jSONObject);
        LynxKitView lynxKitView = this.LJIIJJI;
        if (lynxKitView != null) {
            lynxKitView.sendEvent(eventName, writableMapLIZIZ);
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
        C2333271GEw.LIZ(StringBuilderCache.release(sb));
        Map<? extends String, ? extends Object> mapLJFF = LJFF(this, null, null, cubeInternalSchemaModel, 3);
        if (mapLJFF != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("getPadGlobalProps : ");
            sb2.append(mapLJFF);
            C2333271GEw.LIZ(StringBuilderCache.release(sb2));
            map.putAll(mapLJFF);
        }
    }

    @Override // com.bytedance.locallife.cube.api.i.IPoiLynxKitDelegate
    public final void hitTest(String id, MotionEvent ev) {
        LynxView lynxView;
        LynxBaseUI lynxBaseUIFindUIByIdSelector;
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(ev, "ev");
        if (ev.getAction() != 1) {
            return;
        }
        View viewRealView = realView();
        if ((viewRealView instanceof LynxView) && (lynxView = (LynxView) viewRealView) != null && (lynxBaseUIFindUIByIdSelector = lynxView.findUIByIdSelector(id)) != null) {
            if (!lynxBaseUIFindUIByIdSelector.containsPoint(ev.getX(), ev.getY())) {
                C2333271GEw.LIZ("click not hit baseUI");
            } else {
                C2287971EaG.LIZ(lynxBaseUIFindUIByIdSelector.hitTest(ev.getX(), ev.getY()));
            }
        }
    }

    @Override // com.bytedance.locallife.cube.api.i.IPoiLynxKitDelegate
    public final void load(CubeInternalSchemaModel cubeInternalSchemaModel, Function1<? super LynxLoadConfig, Unit> function1) throws Throwable {
        if (cubeInternalSchemaModel == null) {
            return;
        }
        String schema = cubeInternalSchemaModel.getSchema();
        redirectIfNeed(schema);
        if (!Intrinsics.areEqual(schema, cubeInternalSchemaModel.getSchema())) {
            Uri uri = Uri.parse(schema);
            Intrinsics.checkNotNullExpressionValue(uri, "parse(redirected)");
            cubeInternalSchemaModel = new CubeInternalSchemaModel(uri, schema, cubeInternalSchemaModel.schemaCost);
        }
        String schema2 = cubeInternalSchemaModel.getSchema();
        if (LJII(cubeInternalSchemaModel, function1) && !StringsKt__StringsKt.isBlank(schema2)) {
            removeCubeListener(this.LJJIFFI);
            LynxLoadMeta.Builder builder = this.LJIIJ.LJJIII;
            if (builder != null) {
                builder.setLoadMode(LynxLoadMode.NORMAL);
            }
            this.LJIL = LoadMode.LOAD;
            LJIIJJI();
            LynxKitView lynxKitView = this.LJIIJJI;
            if (lynxKitView != null) {
                lynxKitView.load(schema2, this.LJII);
            }
            this.LIZLLL.LJIILIIL.compareAndSet(true, false);
        }
    }

    @Override // com.bytedance.locallife.cube.api.i.IPoiLynxKitDelegate
    public final void hitTestV2(String id, MotionEvent ev) {
        LynxView lynxView;
        LynxBaseUI lynxBaseUIFindUIByIdSelector;
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(ev, "ev");
        View viewRealView = realView();
        if ((viewRealView instanceof LynxView) && (lynxView = (LynxView) viewRealView) != null && (lynxBaseUIFindUIByIdSelector = lynxView.findUIByIdSelector(id)) != null) {
            C2333261GEv c2333261GEv = (C2333261GEv) this.LJIJI.getValue();
            c2333261GEv.getClass();
            int action = ev.getAction();
            if (action != 0) {
                if (action != 1) {
                    if (action != 2) {
                        if (action == 3) {
                            c2333261GEv.LIZIZ = false;
                            c2333261GEv.LIZJ = null;
                            return;
                        }
                        return;
                    }
                    PointF pointF = c2333261GEv.LIZJ;
                    if (pointF == null) {
                        return;
                    }
                    if (Math.abs(pointF.x - ev.getX()) <= c2333261GEv.LIZ && Math.abs(pointF.y - ev.getY()) <= c2333261GEv.LIZ) {
                        return;
                    }
                    c2333261GEv.LIZIZ = true;
                    return;
                }
                if (!c2333261GEv.LIZIZ && lynxBaseUIFindUIByIdSelector.containsPoint(ev.getX(), ev.getY())) {
                    C2287971EaG.LIZ(lynxBaseUIFindUIByIdSelector.hitTest(ev.getX(), ev.getY()));
                }
                c2333261GEv.LIZIZ = false;
                c2333261GEv.LIZJ = null;
                return;
            }
            c2333261GEv.LIZIZ = false;
            c2333261GEv.LIZJ = null;
            c2333261GEv.LIZJ = new PointF(ev.getX(), ev.getY());
        }
    }

    @Override // com.bytedance.ies.bullet.lynx.impl.DefaultLynxDelegate, X.AbstractC1526910pjC
    public final SchemaModelUnion parseSchema(String url, String sessionId) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        if (!CubeSettings.LIZ().getDisableCubeParseSchemaData()) {
            CubeContext cubeContext = this.LIZLLL;
            if (cubeContext.LJI == null) {
                SchemaService companion = SchemaService.Companion.getInstance();
                String bid = getService().getBid();
                Uri uri = Uri.parse(url);
                Intrinsics.checkNotNullExpressionValue(uri, "parse(url)");
                cubeContext.LJI = new SchemaModelUnion(companion.generateSchemaData(bid, uri));
            }
            SchemaModelUnion schemaModelUnion = this.LIZLLL.LJI;
            if (schemaModelUnion != null) {
                C2227051BzI c2227051BzI = new C2227051BzI();
                c2227051BzI.initWithData(schemaModelUnion.LIZ);
                BooleanParam booleanParam = c2227051BzI.LIZ;
                if (booleanParam == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("enablePrefetch");
                    booleanParam = null;
                }
                if (Intrinsics.areEqual(booleanParam.getValue(), Boolean.TRUE)) {
                    PrefetchV2.INSTANCE.prefetchBySchemaUri(schemaModelUnion.LIZ.getUrl(), null, "default_bid");
                }
                schemaModelUnion.LIZLLL = c2227051BzI;
            }
        }
        if (CubeSettings.LIZ().getDisableParseSchemaData()) {
            return this.LIZLLL.LIZ.getSchemaModelUnion();
        }
        return super.parseSchema(url, sessionId);
    }

    @Override // com.bytedance.locallife.cube.api.i.IPoiLynxKitDelegate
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
            CatcherTrace.reportThrowable(th, "c.b.lo.cu.im.cub1", "uglpro7", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (lynxKitView != null && (lynxViewRealView = lynxKitView.realView()) != null) {
            LIZLLL(data, cubeInternalSchemaModel);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("==>updateGlobalProps: ");
            sb.append(this.LJI);
            C2333271GEw.LIZLLL(StringBuilderCache.release(sb));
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
                C2333271GEw.LIZJ(StringBuilderCache.release(sb2), thM1869exceptionOrNullimpl);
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
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.cube.impl.CubeInstance.LIZIZ(android.content.Context, java.util.Map):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00e2 A[Catch: all -> 0x0106, TryCatch #0 {all -> 0x0106, blocks: (B:36:0x00db, B:38:0x00e2, B:39:0x00e8), top: B:46:0x00db }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(java.util.Map<java.lang.String, ? extends java.lang.Object> r9, com.bytedance.locallife.cube.api.model.CubeInternalSchemaModel r10) {
        /*
            Method dump skipped, instructions count: 313
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.cube.impl.CubeInstance.LIZLLL(java.util.Map, com.bytedance.locallife.cube.api.model.CubeInternalSchemaModel):void");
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
        if (C1540270q4k.LIZ(cubeInternalSchemaModel)) {
            try {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("========执行pad适配逻辑,sessionId:");
                sb.append(this.LIZLLL.LJIILL);
                C2333271GEw.LIZLLL(StringBuilderCache.release(sb));
                Pair pairLIZIZ = C1540270q4k.LIZIZ(this.LIZ.getActivity(), cubeInternalSchemaModel);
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
                            TimonTransmit.android_view_View_post(viewRealView, new Runnable() { // from class: X.0jnD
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
                                    C2333271GEw.LJ(StringBuilderCache.release(sb2));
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
                    C2333271GEw.LIZLLL(StringBuilderCache.release(sb2));
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("========padWidth:");
                sb3.append(num);
                sb3.append(",padHeight:");
                sb3.append(num2);
                C2333271GEw.LIZLLL(StringBuilderCache.release(sb3));
                if (num != null) {
                    numValueOf = Integer.valueOf(C1516410pSG.LIZJ(this.LIZ.getActivity(), num.intValue()));
                } else {
                    numValueOf = null;
                }
                if (num2 == null) {
                    numValueOf2 = null;
                } else {
                    numValueOf2 = Integer.valueOf(C1516410pSG.LIZJ(this.LIZ.getActivity(), num2.intValue()));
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
                    C2333271GEw.LIZLLL(StringBuilderCache.release(sb4));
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
                C2333271GEw.LIZLLL(StringBuilderCache.release(sb5));
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.lo.cu.im.cub1", "padadaifnee", "java/lang/Throwable", ProfileManager.VERSION);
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
                C2333271GEw.LIZIZ(StringBuilderCache.release(sb6));
            }
            return true;
        }
        C2333271GEw.LIZLLL("========不满足pad适配条件");
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0217 A[Catch: all -> 0x0228, TryCatch #0 {all -> 0x0228, blocks: (B:59:0x01a0, B:61:0x01b1, B:63:0x01b7, B:65:0x01c5, B:67:0x01d9, B:70:0x01e1, B:72:0x01e7, B:74:0x01f6, B:76:0x01fc, B:78:0x0202, B:84:0x0224, B:80:0x020c, B:83:0x021e, B:82:0x0217), top: B:122:0x01a0 }] */
    /* JADX WARN: Type inference failed for: r0v87, types: [T, java.util.HashMap, java.util.LinkedHashMap] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJII(com.bytedance.locallife.cube.api.model.CubeInternalSchemaModel r10, kotlin.jvm.functions.Function1<? super com.bytedance.locallife.cube.api.config.LynxLoadConfig, kotlin.Unit> r11) {
        /*
            Method dump skipped, instructions count: 770
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.cube.impl.CubeInstance.LJII(com.bytedance.locallife.cube.api.model.CubeInternalSchemaModel, kotlin.jvm.functions.Function1):boolean");
    }

    @Override // com.bytedance.locallife.cube.api.i.IPoiLynxKitDelegate
    public final void updateData(CubeInternalSchemaModel cubeInternalSchemaModel, Map<String, Object> data, String str) {
        Intrinsics.checkNotNullParameter(data, "data");
        LJIIL(cubeInternalSchemaModel, data, str, new ALambdaS915S0100000_31(data, (Map<String, Object>) 106));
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
            C2333271GEw.LIZLLL("kitView set size : width=" + num + ",height=" + num2);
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
            C2333271GEw.LIZLLL(StringBuilderCache.release(sb));
        }
    }

    @Override // com.bytedance.locallife.cube.api.i.IPoiLynxKitDelegate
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
            this.LJIL = LoadMode.PRELOAD;
            this.LJJ = false;
            addCubeListener(this.LJJIFFI);
            LynxKitView lynxKitView = this.LJIIJJI;
            if (lynxKitView != null) {
                lynxKitView.load(schema, this.LJII);
            }
            this.LIZLLL.LJIILIIL.compareAndSet(true, false);
        }
    }

    @Override // com.bytedance.locallife.cube.api.i.IPoiLynxKitDelegate
    public final void updateDataWithGlobalProps(CubeInternalSchemaModel cubeInternalSchemaModel, Map<String, Object> data, String str, Map<String, Object> globalProps) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(globalProps, "globalProps");
        LJIIL(cubeInternalSchemaModel, data, str, new ALambdaS109S0400000_31(this, (CubeInstance) globalProps, (Map<String, Object>) cubeInternalSchemaModel, (CubeInternalSchemaModel) data, (Map<String, Object>) 12));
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
        if (orientation != this.LJIJJLI) {
            if (lynxKitView != null && (lynxViewRealView = lynxKitView.realView()) != null) {
                onEvent(lynxViewRealView, new IEvent(orientation, this, lynxViewRealView, num, num2) { // from class: X.0pko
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
                            int iLIZJ = C1516410pSG.LIZJ(lynxViewRealView.getContext(), r3.getHeight());
                            int iLIZJ2 = C1516410pSG.LIZJ(lynxViewRealView.getContext(), r3.LIZ);
                            if (orientation == Orientation.LANDSCAPE) {
                                iMax = Math.min(iLIZJ2, iLIZJ);
                                iMin = Math.max(iLIZJ2, iLIZJ);
                            } else {
                                iMax = Math.max(iLIZJ2, iLIZJ);
                                iMin = Math.min(iLIZJ2, iLIZJ);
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
                                C2333271GEw.LIZLLL(StringBuilderCache.release(sb));
                                Result.m1866constructorimpl(Unit.INSTANCE);
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.lo.cu.im.CubeInstance$sendOrientationEvent$1$1", "<i", "java/lang/Throwable", ProfileManager.VERSION);
                                Result.m1866constructorimpl(ResultKt.createFailure(th));
                            }
                        }
                        this.LIZ = jSONObject;
                    }
                });
            }
            this.LJIJJLI = orientation;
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
        C2333271GEw.LIZLLL(StringBuilderCache.release(sb));
        if (this.LIZLLL.LIZ() != DelegateStatus.DESTROYED && this.LIZLLL.LIZ() != DelegateStatus.FAIL) {
            Ref.LongRef longRef = new Ref.LongRef();
            try {
                lynxKitView = this.LJIIJJI;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.lo.cu.im.cub1", "ud", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (lynxKitView != null) {
                if (this.LJJI) {
                    this.LJJI = false;
                    if (isPreloadSuccess()) {
                        map.put("__lynx_timing_flag", "__lynx_timing_actual_fmp");
                        C2333141GEj c2333141GEj = this.LIZJ;
                        if (cubeInternalSchemaModel != null) {
                            j = cubeInternalSchemaModel.schemaCost;
                        } else {
                            j = 0;
                        }
                        c2333141GEj.c = j;
                        C1533980pub.LJFF();
                        C1533960puZ.LIZ.LIZLLL();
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
                    C2333271GEw.LIZJ(StringBuilderCache.release(sb2), thM1869exceptionOrNullimpl);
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
        C2333071GEc c2333071GEc = this.LJFF;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("Wrong status ");
        sb3.append(this.LIZLLL.LIZ());
        c2333071GEc.LJ(0L, StringBuilderCache.release(sb3), map, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x008b  */
    /* JADX WARN: Type inference failed for: r0v29, types: [X.1GEn] */
    /* JADX WARN: Type inference failed for: r0v30, types: [X.1GEq] */
    /* JADX WARN: Type inference failed for: r0v33, types: [com.bytedance.locallife.cube.impl.CubeInstance$defaultListener$1] */
    /* JADX WARN: Type inference failed for: r0v62, types: [X.1GEb] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public CubeInstance(com.bytedance.locallife.cube.api.config.CubeConfig r11, com.bytedance.ies.bullet.service.base.api.BaseServiceContext r12, com.bytedance.ies.bullet.lynx.LynxKitService r13, X.C1521720pap r14) {
        /*
            Method dump skipped, instructions count: 651
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.cube.impl.CubeInstance.<init>(com.bytedance.locallife.cube.api.config.CubeConfig, com.bytedance.ies.bullet.service.base.api.BaseServiceContext, com.bytedance.ies.bullet.lynx.LynxKitService, X.0pap):void");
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
        if (cubeInternalSchemaModel != null && C1540270q4k.LIZ(cubeInternalSchemaModel)) {
            Pair pairLIZIZ = C1540270q4k.LIZIZ(cubeInstance.LIZ.getActivity(), cubeInternalSchemaModel);
            Integer num3 = (Integer) pairLIZIZ.getFirst();
            Integer num4 = (Integer) pairLIZIZ.getSecond();
            if (num3 != null) {
                num = Integer.valueOf(C1516410pSG.LIZJ(cubeInstance.LIZ.getActivity(), num3.intValue()));
            } else {
                num = null;
            }
            if (num4 != null) {
                num2 = Integer.valueOf(C1516410pSG.LIZJ(cubeInstance.LIZ.getActivity(), num4.intValue()));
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
