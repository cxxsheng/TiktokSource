package com.ss.android.ugc.aweme.service;

import X.C0CUC;
import X.C12GR;
import X.C1307640k1X;
import X.C13EV;
import X.C14YO;
import X.C1BKR;
import X.C1BNM;
import X.C1BQ3;
import X.C1BVJ;
import X.C1FFA;
import X.C1FJ4;
import X.C1FK1;
import X.C1FK8;
import X.C2208711BPu;
import X.C2209831BUc;
import X.C2254751D6w;
import X.C2266561Dgp;
import X.InterfaceC1271790j5i;
import X.InterfaceC1340580ksf;
import X.InterfaceC19822512aK;
import X.InterfaceC320650Caq;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.text.TextPaint;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Ensure;
import com.bytedance.dux.badge.DuxBadgeView;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.ies.popviewmanager.IPizzaForcePopViewRegistry;
import com.bytedance.ies.popviewmanager.IPizzaPopViewRegistry;
import com.bytedance.ies.popviewmanager.PopViewState;
import com.bytedance.ies.popviewmanager.Trigger;
import com.bytedance.ies.popviewmanager.force.ForceTrigger;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.aweme.commercialize.splash.SplashPublicLifecycleVM;
import com.bytedance.keva.Keva;
import com.bytedance.lottie.LottieAnimationView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.nita.api.AbsGlobalNitaView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.api.popview.CommonForceTrigger;
import com.ss.android.ugc.aweme.base.ConfigMode;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.experiment.PopViewClosableAbilityConfig;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.utils.ThreadUtilsKt;
import com.ss.android.ugc.aweme.homepage.config.IHomePageUIConfigProcessor;
import com.ss.android.ugc.aweme.homepage.dialog.ForcePopViewMonitorInterceptorKt;
import com.ss.android.ugc.aweme.homepage.dialog.PizzaDialogHelper;
import com.ss.android.ugc.aweme.homepage.dialog.PopViewRejectReason;
import com.ss.android.ugc.aweme.homepage.dialog.ab.ForcePopViewUsePizzaExp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.GlobalDialogMonitorOpt;
import com.ss.android.ugc.aweme.homepage.dialog.ab.PopViewDialogForceMonitorOpt;
import com.ss.android.ugc.aweme.homepage.dialog.ab.PopViewDialogMonitorOpt;
import com.ss.android.ugc.aweme.homepage.dialog.ab.PopViewUsePizzaExp;
import com.ss.android.ugc.aweme.homepage.dialog.manager.PizzaPopViewManager;
import com.ss.android.ugc.aweme.homepage.dialog.source.PopViewTriggerIdentifyKt;
import com.ss.android.ugc.aweme.homepage.dialog_monitor.DialogMonitorSDK;
import com.ss.android.ugc.aweme.homepage.dialog_monitor.manager.DialogMonitorPizzaDataManager;
import com.ss.android.ugc.aweme.homepage.experiment.HomePageTabDotSizeV2Exp;
import com.ss.android.ugc.aweme.homepage.experiment.HomePageUIConfigExp;
import com.ss.android.ugc.aweme.homepage.experiment.HomeSkinConfigMigrateExp;
import com.ss.android.ugc.aweme.homepage.experiment.HomepageBottomSkinSettings;
import com.ss.android.ugc.aweme.homepage.experiment.HomepageTabBarConfigSettings;
import com.ss.android.ugc.aweme.homepage.experiment.HpComplexABLaunchOptimizeExp;
import com.ss.android.ugc.aweme.homepage.skin.HomepageBottomSkinManager;
import com.ss.android.ugc.aweme.homepage.tab.ab.HomePageTabDefaultDataChangeExp;
import com.ss.android.ugc.aweme.homepage.tab.ab.HpBottomBarRefreshGestureExp;
import com.ss.android.ugc.aweme.homepage.tab.data.HomeTabDataConverterForSecBottom;
import com.ss.android.ugc.aweme.homepage.tab.defaultimpl.HomePageDiffAbilityDefaultImpl;
import com.ss.android.ugc.aweme.homepage.tab.ui.lottie.HomeLottieView;
import com.ss.android.ugc.aweme.homepage.tab.util.GsonUtil;
import com.ss.android.ugc.aweme.homepage.ui.view.dot.processer.IDotSizeProcessor;
import com.ss.android.ugc.aweme.im.sdk.providedservices.IMCoreService;
import com.ss.android.ugc.aweme.main.BaseMainPageExperimentHelper;
import com.ss.android.ugc.aweme.pizza_impl.component.PzComponent;
import com.ss.android.ugc.aweme.popview.pizza.PopViewCloseType;
import com.ss.android.ugc.aweme.serviceimpl.CommonFeedServiceImpl;
import com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import java.lang.reflect.Type;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.ALambdaS139S0400000_20;
import kotlin.jvm.internal.ALambdaS545S0200000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes42.dex */
public final class HomeStructCommonServiceImpl implements IHomeStructCommonService {
    public static volatile HomeStructCommonServiceImpl LIZ;

    public static HomeStructCommonServiceImpl LJJIIJZLJL() {
        if (LIZ == null) {
            synchronized (HomeStructCommonServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new HomeStructCommonServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.service.IHomeStructCommonService
    public final C12GR LJFF() {
        return PizzaDialogHelper.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.service.IHomeStructCommonService
    public final boolean LIZJ() {
        return BaseMainPageExperimentHelper.LJ();
    }

    @Override // com.ss.android.ugc.aweme.service.IHomeStructCommonService
    public final boolean LJ() {
        return HomepageTabBarConfigSettings.LIZLLL();
    }

    @Override // com.ss.android.ugc.aweme.service.IHomeStructCommonService
    public final InterfaceC320650Caq LJIIIIZZ() {
        return new InterfaceC320650Caq() { // from class: X.0Cam
            @Override // X.InterfaceC320650Caq
            public final List<InterfaceC856580XcD> LIZ() {
                return C320800Cb5.LIZIZ.LIZ();
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r1v0, types: [X.0XcC] */
            {
                C320800Cb5.LIZIZ.LIZIZ(new InterfaceC856580XcD() { // from class: X.0XcC
                    @Override // X.InterfaceC856580XcD
                    public final void LIZ(C320920CbH param) {
                        InterfaceC19821612aB interfaceC19821612aB;
                        Intrinsics.checkNotNullParameter(param, "param");
                        Object obj = param.LIZIZ;
                        if ((obj instanceof InterfaceC19821612aB) && (interfaceC19821612aB = (InterfaceC19821612aB) obj) != null) {
                            C856560XcB c856560XcB = C856560XcB.LIZIZ;
                            String id = interfaceC19821612aB.getId();
                            PopViewCloseType popViewCloseType = PopViewCloseType.BE_CLOSED;
                            if (!c856560XcB.LIZ(id, popViewCloseType)) {
                                String id2 = interfaceC19821612aB.getId();
                                String tag = interfaceC19821612aB.getTrigger().getTag();
                                String type = popViewCloseType.getType();
                                Map mapEmptyMap = Collections.emptyMap();
                                Intrinsics.checkNotNullExpressionValue(mapEmptyMap, "emptyMap(...)");
                                C855950XbC.LIZJ(id2, tag, "", "", "", "", 0L, 0L, type, mapEmptyMap, "", null);
                            }
                        }
                    }
                });
            }

            @Override // X.InterfaceC320650Caq
            public final boolean LIZIZ(InterfaceC19822612aL closerRegistry, InterfaceC19821612aB beClosedRegistry) {
                boolean zLIZIZ;
                List<String> listEmptyList;
                Map<String, List<String>> mapEmptyMap;
                List<String> listEmptyList2;
                Map<String, List<String>> mapEmptyMap2;
                Intrinsics.checkNotNullParameter(closerRegistry, "closerRegistry");
                Intrinsics.checkNotNullParameter(beClosedRegistry, "beClosedRegistry");
                C319180CWj c319180CWj = (C319180CWj) PopViewClosableAbilityConfig.LIZIZ.getValue();
                if (c319180CWj == null) {
                    c319180CWj = PopViewClosableAbilityConfig.LIZ;
                }
                C319170CWi c319170CWiLIZIZ = c319180CWj.LIZIZ();
                if (c319170CWiLIZIZ != null) {
                    zLIZIZ = c319170CWiLIZIZ.LIZIZ();
                } else {
                    zLIZIZ = false;
                }
                C319170CWi c319170CWiLIZIZ2 = c319180CWj.LIZIZ();
                if (c319170CWiLIZIZ2 == null || (listEmptyList = c319170CWiLIZIZ2.LIZ()) == null) {
                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                C319170CWi c319170CWiLIZIZ3 = c319180CWj.LIZIZ();
                if (c319170CWiLIZIZ3 == null || (mapEmptyMap = c319170CWiLIZIZ3.LIZJ()) == null) {
                    mapEmptyMap = Collections.emptyMap();
                }
                C319160CWh c319160CWhLIZ = c319180CWj.LIZ();
                if (c319160CWhLIZ == null || (listEmptyList2 = c319160CWhLIZ.LIZ()) == null) {
                    listEmptyList2 = CollectionsKt__CollectionsKt.emptyList();
                }
                C319160CWh c319160CWhLIZ2 = c319180CWj.LIZ();
                if (c319160CWhLIZ2 == null || (mapEmptyMap2 = c319160CWhLIZ2.LIZIZ()) == null) {
                    mapEmptyMap2 = Collections.emptyMap();
                }
                if (!(closerRegistry instanceof InterfaceC19822612aL)) {
                    ALog.i("PopViewClosableAbility", "canClosePopView = false, closerRegistry is not IForcePopViewRegistry");
                    return false;
                }
                String id = closerRegistry.getId();
                if (listEmptyList.contains(id)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("canClosePopView = false, closerId = ");
                    sb.append(id);
                    sb.append(" in disableCloseAbilityIdList");
                    ALog.i("PopViewClosableAbility", StringBuilderCache.release(sb));
                    return false;
                }
                if (!zLIZIZ && !mapEmptyMap.containsKey(id)) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("canClosePopView = false, forcePopviewDefaultEnable = ");
                    sb2.append(zLIZIZ);
                    sb2.append(",overrideConfig not containsKey(");
                    sb2.append(id);
                    sb2.append(')');
                    ALog.i("PopViewClosableAbility", StringBuilderCache.release(sb2));
                    return false;
                }
                String id2 = beClosedRegistry.getId();
                if (!listEmptyList2.contains(id2)) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("canClosePopView = false, beClosedId = ");
                    sb3.append(id2);
                    sb3.append(" not in canBeClosedIdList");
                    ALog.i("PopViewClosableAbility", StringBuilderCache.release(sb3));
                    return false;
                }
                List<String> list = mapEmptyMap2.get(id2);
                if (list != null && !list.contains(id)) {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("canClosePopView = false, beClosedId = ");
                    sb4.append(id2);
                    sb4.append(", overrideConfig not contains(");
                    sb4.append(id);
                    sb4.append(')');
                    ALog.i("PopViewClosableAbility", StringBuilderCache.release(sb4));
                    return false;
                }
                List<String> list2 = mapEmptyMap.get(id);
                if (list2 != null && !list2.contains(id2)) {
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("canClosePopView = false, closerId = ");
                    sb5.append(id);
                    sb5.append(", overrideConfig not contains(");
                    sb5.append(id2);
                    sb5.append(')');
                    ALog.i("PopViewClosableAbility", StringBuilderCache.release(sb5));
                    return false;
                }
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("canClosePopView = true, closerId = ");
                sb6.append(id);
                sb6.append(", beClosedId = ");
                sb6.append(id2);
                ALog.i("PopViewClosableAbility", StringBuilderCache.release(sb6));
                return true;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.service.IHomeStructCommonService
    public final boolean LJIIJ() {
        return HomepageTabBarConfigSettings.LJFF();
    }

    @Override // com.ss.android.ugc.aweme.service.IHomeStructCommonService
    public final boolean LJIIZILJ() {
        return C2209831BUc.LJIIJJI("USER");
    }

    @Override // com.ss.android.ugc.aweme.service.IHomeStructCommonService
    public final boolean LJIJ() {
        return HomepageTabBarConfigSettings.LJ();
    }

    @Override // com.ss.android.ugc.aweme.service.IHomeStructCommonService
    public final boolean LJJII() {
        return HomePageTabDefaultDataChangeExp.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.service.IHomeStructCommonService
    public final boolean LIZ() {
        if (HomeSkinConfigMigrateExp.LIZ()) {
            return HomepageBottomSkinManager.LIZ.LIZ();
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.service.IHomeStructCommonService
    public final int LIZIZ() {
        View viewLJII = C2209831BUc.LJII();
        if (viewLJII != null) {
            return viewLJII.getHeight();
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.service.IHomeStructCommonService
    public final InterfaceC1271790j5i LJI() {
        if (GlobalDialogMonitorOpt.LIZ()) {
            return new InterfaceC1271790j5i() { // from class: X.0Xc0
                @Override // X.InterfaceC1271790j5i
                public final boolean LIZLLL(C112J context, String id, Trigger trigger, AbstractC19823412aT condition) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(id, "id");
                    Intrinsics.checkNotNullParameter(trigger, "trigger");
                    Intrinsics.checkNotNullParameter(condition, "condition");
                    return false;
                }

                @Override // X.InterfaceC1271790j5i
                public final String getId() {
                    return "popview_monitor_interceptor";
                }

                @Override // X.InterfaceC1271790j5i
                public final void LIZJ(C112J context, Trigger trigger) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(trigger, "trigger");
                }

                @Override // X.InterfaceC1271790j5i
                public final Map<String, String> LIZIZ(C112J context, String id, int i, Trigger trigger, AbstractC19823412aT condition) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(id, "id");
                    Intrinsics.checkNotNullParameter(trigger, "trigger");
                    Intrinsics.checkNotNullParameter(condition, "condition");
                    return null;
                }

                /* JADX WARN: Removed duplicated region for block: B:17:0x006b  */
                @Override // X.InterfaceC1271790j5i
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final boolean LIZ(X.C112J r6, java.lang.String r7, int r8, com.bytedance.ies.popviewmanager.Trigger r9, X.AbstractC19823412aT r10, X.C856490Xc4 r11) {
                    /*
                        r5 = this;
                        java.lang.String r0 = "context"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
                        java.lang.String r0 = "id"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
                        java.lang.String r0 = "trigger"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
                        java.lang.String r0 = "condition"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
                        java.lang.String r0 = "interceptorHandler"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
                        X.12a4 r0 = r11.LIZ
                        X.12aB r2 = r0.LIZ
                        boolean r0 = r2 instanceof com.ss.android.ugc.aweme.guide.edgeleftslideguide.EdgeLeftSlidePizzaRegistry
                        r4 = 1
                        if (r0 == 0) goto L27
                        r0 = 1
                    L23:
                        r3 = 0
                        if (r0 == 0) goto L38
                        return r3
                    L27:
                        java.lang.String r1 = r2.getId()
                        kotlin.Lazy r0 = com.ss.android.ugc.aweme.homepage.dialog.PopViewMonitorInterceptorKt.LIZ
                        java.lang.Object r0 = r0.getValue()
                        java.util.Set r0 = (java.util.Set) r0
                        boolean r0 = r0.contains(r1)
                        goto L23
                    L38:
                        kotlin.Lazy r0 = com.ss.android.ugc.aweme.homepage.dialog.ab.PopViewUsePizzaExp.LIZ
                        java.lang.Object r0 = r0.getValue()
                        java.lang.Boolean r0 = (java.lang.Boolean) r0
                        boolean r0 = r0.booleanValue()
                        if (r0 == 0) goto L6b
                        boolean r0 = r2 instanceof com.bytedance.ies.popviewmanager.IPizzaPopViewRegistry
                        if (r0 == 0) goto L6b
                        com.bytedance.ies.popviewmanager.IPizzaPopViewRegistry r2 = (com.bytedance.ies.popviewmanager.IPizzaPopViewRegistry) r2
                        java.lang.String r0 = "<this>"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
                        boolean r0 = X.C781100Udl.LIZ(r2)
                        r0 = r0 ^ 1
                        if (r0 == 0) goto L6b
                    L59:
                        X.0Xbc r2 = new X.0Xbc
                        r2.<init>(r7, r4, r6)
                        kotlin.jvm.internal.ALambdaS545S0200000_20 r1 = new kotlin.jvm.internal.ALambdaS545S0200000_20
                        r0 = 67
                        r1.<init>(r11, r2, r0)
                        r2.d = r1
                        r11.LIZIZ(r2)
                        return r3
                    L6b:
                        r4 = 0
                        goto L59
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C856450Xc0.LIZ(X.112J, java.lang.String, int, com.bytedance.ies.popviewmanager.Trigger, X.12aT, X.0Xc4):boolean");
                }
            };
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.service.IHomeStructCommonService
    public final int LJIL() {
        return ((Number) C14YO.LIZ.LIZIZ(HomeTabDataConverterForSecBottom.class)).intValue();
    }

    @Override // com.ss.android.ugc.aweme.service.IHomeStructCommonService
    public final boolean LJJIFFI() {
        if (HpBottomBarRefreshGestureExp.LIZ() != null) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.service.IHomeStructCommonService
    public final void LJJIII() {
        C2266561Dgp.LIZ.getClass();
        C2266561Dgp.LJFF();
    }

    @Override // com.ss.android.ugc.aweme.service.IHomeStructCommonService
    public final InterfaceC19822512aK LIZLLL() {
        Lazy lazy = ForcePopViewUsePizzaExp.LIZ;
        if (((Boolean) ForcePopViewUsePizzaExp.LIZ.getValue()).booleanValue() && C2254751D6w.LIZIZ.LIZIZ()) {
            return new InterfaceC19822512aK() { // from class: X.0Xbx
                @Override // X.InterfaceC19822512aK
                public final String getId() {
                    return "ForcePopViewUsePizzaInterceptor";
                }

                @Override // X.InterfaceC19822512aK
                public final boolean LIZ(C112J context, String id, ForceTrigger trigger, C856480Xc3 interceptorHandler) {
                    List<String> listEmptyList;
                    PopViewRejectReason popViewRejectReason;
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(id, "id");
                    Intrinsics.checkNotNullParameter(trigger, "trigger");
                    Intrinsics.checkNotNullParameter(interceptorHandler, "interceptorHandler");
                    InterfaceC19822612aL interfaceC19822612aL = interceptorHandler.LIZ;
                    if (!(interfaceC19822612aL instanceof IPizzaForcePopViewRegistry)) {
                        return false;
                    }
                    IPizzaForcePopViewRegistry iPizzaForcePopViewRegistry = (IPizzaForcePopViewRegistry) interfaceC19822612aL;
                    String id2 = iPizzaForcePopViewRegistry.getId();
                    String componentId = iPizzaForcePopViewRegistry.getComponentId();
                    String strLIZ = PopViewTriggerIdentifyKt.LIZ(trigger);
                    if (strLIZ == null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(trigger.getTag());
                        sb.append(" getIdentifySafely null. 拦截 ");
                        sb.append(id);
                        sb.append(" 任务执行. . ");
                        C856410Xbw.LIZJ(StringBuilderCache.release(sb));
                        C856410Xbw.LIZ(componentId, "未获取到弹窗触发时机标识", CollectionsKt__CollectionsKt.emptyList());
                        C856330Xbo c856330Xbo = C856330Xbo.LIZ;
                        String tag = trigger.getTag();
                        PopViewRejectReason popViewRejectReason2 = PopViewRejectReason.TRIGGER_IDENTIFY_NULL;
                        c856330Xbo.getClass();
                        C856330Xbo.LIZIZ(componentId, tag, popViewRejectReason2, "");
                        return true;
                    }
                    PizzaPopViewManager.LIZ.getClass();
                    C1790490waK c1790490waKLIZ = PizzaPopViewManager.LIZ(componentId);
                    if (c1790490waKLIZ == null || (listEmptyList = c1790490waKLIZ.LIZJ()) == null) {
                        listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                    }
                    C02TP.LIZ.getClass();
                    String strLIZIZ = C02TP.LIZIZ(listEmptyList);
                    if (strLIZIZ == null) {
                        if (listEmptyList.isEmpty()) {
                            popViewRejectReason = PopViewRejectReason.POPVIEW_PIZZA_CONFIG_NULL;
                        } else {
                            popViewRejectReason = PopViewRejectReason.POPVIEW_LOC_CHECK_FAILED;
                        }
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("dialog component loc verify failed. taskId: ");
                        sb2.append(id2);
                        sb2.append(". componentId: ");
                        sb2.append(componentId);
                        sb2.append(' ');
                        sb2.append(listEmptyList);
                        sb2.append(" failedReason ");
                        sb2.append(popViewRejectReason);
                        C856410Xbw.LIZJ(StringBuilderCache.release(sb2));
                        C856410Xbw.LIZ(componentId, "未获取到弹窗触发页面标识", listEmptyList);
                        C856330Xbo c856330Xbo2 = C856330Xbo.LIZ;
                        String tag2 = trigger.getTag();
                        String strLIZIZ2 = C856410Xbw.LIZIZ();
                        c856330Xbo2.getClass();
                        C856330Xbo.LIZIZ(componentId, tag2, popViewRejectReason, strLIZIZ2);
                        return true;
                    }
                    try {
                        String id3 = iPizzaForcePopViewRegistry.getId();
                        String componentId2 = iPizzaForcePopViewRegistry.getComponentId();
                        InterfaceC1791130wbM interfaceC1791130wbMLIZJ = PizzaPopViewManager.LIZJ();
                        if (interfaceC1791130wbMLIZJ == null) {
                            C856410Xbw.LIZJ("dialog component create failed. taskId: " + id3 + " componentId: " + componentId2);
                        } else {
                            C1791160wbP c1791160wbP = new C1791160wbP();
                            Intrinsics.checkNotNullParameter(componentId2, "componentId");
                            c1791160wbP.LIZ = componentId2;
                            c1791160wbP.LIZJ = true;
                            List<String> showLocs = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{strLIZIZ, strLIZ});
                            Intrinsics.checkNotNullParameter(showLocs, "showLocs");
                            c1791160wbP.LIZIZ = showLocs;
                            c1791160wbP.LJFF = false;
                            c1791160wbP.LIZLLL = true;
                            PzComponent pzComponentHd = interfaceC1791130wbMLIZJ.hd(c1791160wbP.LIZ());
                            C1791600wc7 c1791600wc7LJI = interfaceC1791130wbMLIZJ.LJI(pzComponentHd);
                            boolean zLJ = c1791600wc7LJI.LJ();
                            if (zLJ) {
                                if (PizzaPopViewManager.LIZIZ().containsKey(id3)) {
                                    PizzaPopViewManager.LIZLLL(id3);
                                }
                                PizzaPopViewManager.LIZIZ().put(id3, pzComponentHd);
                            }
                            C856410Xbw.LIZJ("dialog verify isSuccess:" + zLJ + " code:" + c1791600wc7LJI.LIZ + " msg:" + c1791600wc7LJI.LIZIZ + ". taskId: " + id3 + " componentId: " + componentId2 + ". source: " + strLIZ);
                            if (zLJ) {
                                return false;
                            }
                        }
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ho.di.man.piz10", "verifyForcePopViewSync", "java/lang/Throwable", ProfileManager.VERSION);
                        Object objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                        if (thM1869exceptionOrNullimpl != null) {
                            C856410Xbw.LIZJ("dialog verify error:" + thM1869exceptionOrNullimpl.getMessage() + ". taskId: " + iPizzaForcePopViewRegistry.getId() + " componentId: " + iPizzaForcePopViewRegistry.getComponentId());
                        }
                    }
                    C856330Xbo c856330Xbo3 = C856330Xbo.LIZ;
                    String tag3 = trigger.getTag();
                    PopViewRejectReason popViewRejectReason3 = PopViewRejectReason.POPVIEW_PIZZA_VERIFY_FAILED;
                    c856330Xbo3.getClass();
                    C856330Xbo.LIZIZ(componentId, tag3, popViewRejectReason3, "");
                    return true;
                }
            };
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.service.IHomeStructCommonService
    public final InterfaceC19822512aK LJIIL() {
        Lazy lazy = PopViewDialogForceMonitorOpt.LIZ;
        if (((Boolean) PopViewDialogForceMonitorOpt.LIZ.getValue()).booleanValue()) {
            return new InterfaceC19822512aK() { // from class: X.0Xbz
                @Override // X.InterfaceC19822512aK
                public final String getId() {
                    return "ForcePopViewMonitorInterceptor";
                }

                /* JADX WARN: Type inference failed for: r5v1, types: [X.0Xc1] */
                @Override // X.InterfaceC19822512aK
                public final boolean LIZ(C112J c112j, String id, ForceTrigger trigger, final C856480Xc3 interceptorHandler) {
                    String strLIZ;
                    Map<String, String> mapEmptyMap;
                    Map<String, String> mapEmptyMap2;
                    C112J context = c112j;
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(id, "id");
                    Intrinsics.checkNotNullParameter(trigger, "trigger");
                    Intrinsics.checkNotNullParameter(interceptorHandler, "interceptorHandler");
                    InterfaceC19822612aL interfaceC19822612aL = interceptorHandler.LIZ;
                    String strLIZ2 = PopViewTriggerIdentifyKt.LIZ(trigger);
                    if (strLIZ2 == null) {
                        strLIZ2 = trigger.getTag();
                    }
                    final String id2 = interfaceC19822612aL.getId();
                    if (interfaceC19822612aL instanceof IPizzaForcePopViewRegistry) {
                        strLIZ = ((IPizzaForcePopViewRegistry) interfaceC19822612aL).getComponentId();
                    } else if (trigger instanceof CommonForceTrigger) {
                        strLIZ = ((CommonForceTrigger) trigger).LIZ();
                    } else {
                        strLIZ = id2;
                    }
                    if (PopViewDialogMonitorOpt.LIZ()) {
                        final C856350Xbq c856350Xbq = new C856350Xbq(strLIZ2, id2, strLIZ, context, interceptorHandler.LIZJ);
                        c856350Xbq.h = new Runnable() { // from class: X.0Xc5
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                interceptorHandler.LIZ(c856350Xbq);
                            }
                        };
                        interceptorHandler.LIZIZ(c856350Xbq);
                    } else {
                        DialogMonitorSDK.INSTANCE.getClass();
                        String strLIZLLL = DialogMonitorSDK.LIZLLL();
                        Object obj = interceptorHandler.LIZJ;
                        boolean z = obj instanceof InterfaceC856400Xbv;
                        if (z) {
                            mapEmptyMap = ((InterfaceC856400Xbv) obj).LLIIZ();
                        } else {
                            mapEmptyMap = MapsKt__MapsKt.emptyMap();
                        }
                        if (z) {
                            mapEmptyMap2 = ((InterfaceC856400Xbv) obj).getExtraMobParams();
                        } else {
                            mapEmptyMap2 = MapsKt__MapsKt.emptyMap();
                        }
                        DialogMonitorPizzaDataManager.LIZJ(context, strLIZ2, id2, strLIZ, strLIZLLL, mapEmptyMap, mapEmptyMap2);
                        final C856370Xbs c856370Xbs = new C856370Xbs(context, strLIZ2, id2, strLIZ, strLIZLLL, mapEmptyMap, mapEmptyMap2);
                        interceptorHandler.LIZIZ(c856370Xbs);
                        ?? r5 = new ByteXGenericLifecycleObserver(interceptorHandler, id2, c856370Xbs) { // from class: X.0Xc1
                            public final InterfaceC856520Xc7 a;
                            public final String b;
                            public final Function4<String, PopViewState, PopViewState, Boolean, Unit> c;

                            @Override // androidx.lifecycle.LifecycleEventObserver
                            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                                if (event == Lifecycle.Event.ON_DESTROY) {
                                    onDestroy();
                                }
                            }

                            @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
                            public final void onDestroy() {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("id:");
                                sb.append(this.b);
                                sb.append(" ForcePopViewLifeCycleObserver onDestroy");
                                String msg = StringBuilderCache.release(sb);
                                Intrinsics.checkNotNullParameter(msg, "msg");
                                this.a.LIZ(this.c);
                                PizzaPopViewManager pizzaPopViewManager = PizzaPopViewManager.LIZ;
                                String str = this.b;
                                pizzaPopViewManager.getClass();
                                PizzaPopViewManager.LJ(str);
                            }

                            {
                                Intrinsics.checkNotNullParameter(interceptorHandler, "interceptorHandler");
                                Intrinsics.checkNotNullParameter(id2, "taskId");
                                Intrinsics.checkNotNullParameter(c856370Xbs, "callBack");
                                this.a = interceptorHandler;
                                this.b = id2;
                                this.c = c856370Xbs;
                            }
                        };
                        ThreadUtilsKt.runOnMainThread(new ALambdaS545S0200000_20(context, (C856460Xc1) r5, 65));
                        context = context;
                        c856370Xbs.h = new ALambdaS139S0400000_20(interceptorHandler, c856370Xbs, context, (C856460Xc1) r5, 3);
                    }
                    if (GlobalDialogMonitorOpt.LIZ()) {
                        if (!((Set) ForcePopViewMonitorInterceptorKt.LIZ.getValue()).contains(interfaceC19822612aL.getId())) {
                            C856210Xbc c856210Xbc = new C856210Xbc(id, true, context);
                            c856210Xbc.d = new ALambdaS545S0200000_20(interceptorHandler, c856210Xbc, 64);
                            interceptorHandler.LIZIZ(c856210Xbc);
                            return false;
                        }
                        return false;
                    }
                    return false;
                }
            };
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.service.IHomeStructCommonService
    public final boolean LJIILIIL() {
        InterfaceC1340580ksf interfaceC1340580ksf = C2209831BUc.LIZ;
        C13EV c13evLJI = C2209831BUc.LJI();
        if (c13evLJI != null) {
            return c13evLJI.bT("USER");
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.service.IHomeStructCommonService
    public final InterfaceC1271790j5i LJIILLIIL() {
        if (((Boolean) PopViewUsePizzaExp.LIZ.getValue()).booleanValue() && C2254751D6w.LIZIZ.LIZIZ()) {
            return new InterfaceC1271790j5i() { // from class: X.0Xby
                @Override // X.InterfaceC1271790j5i
                public final boolean LIZLLL(C112J context, String id, Trigger trigger, AbstractC19823412aT condition) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(id, "id");
                    Intrinsics.checkNotNullParameter(trigger, "trigger");
                    Intrinsics.checkNotNullParameter(condition, "condition");
                    return false;
                }

                @Override // X.InterfaceC1271790j5i
                public final String getId() {
                    return "PopViewUsePizzaInterceptor";
                }

                @Override // X.InterfaceC1271790j5i
                public final void LIZJ(C112J context, Trigger trigger) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(trigger, "trigger");
                }

                @Override // X.InterfaceC1271790j5i
                public final Map<String, String> LIZIZ(C112J context, String id, int i, Trigger trigger, AbstractC19823412aT condition) {
                    Object objCreateFailure;
                    String currentShowingDialog;
                    boolean z;
                    boolean zIsCommentPanelShowing;
                    FragmentActivity fragmentActivity;
                    boolean z2;
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(id, "id");
                    Intrinsics.checkNotNullParameter(trigger, "trigger");
                    Intrinsics.checkNotNullParameter(condition, "condition");
                    Pair[] pairArr = new Pair[2];
                    DialogMonitorSDK.INSTANCE.getClass();
                    boolean z3 = false;
                    pairArr[0] = TuplesKt.to("enter_from", DialogMonitorSDK.LIZLLL());
                    try {
                        Lazy<SplashPublicLifecycleVM> lazy = SplashPublicLifecycleVM.LJFF;
                        C21337218Vj value = C03HC.LIZ().LIZ.getValue();
                        if (value != null && value.LIZ()) {
                            z = true;
                        } else {
                            z = false;
                        }
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ho.di.PopViewUsePizzaInterceptor", "gsce", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    if (z) {
                        currentShowingDialog = "splash_ad";
                    } else {
                        AppMonitor appMonitor = AppMonitor.INSTANCE;
                        Activity currentActivity = appMonitor.getCurrentActivity();
                        if (currentActivity != null) {
                            zIsCommentPanelShowing = DialogShowingManager.Companion.getInstance(currentActivity).isCommentPanelShowing(false);
                        } else {
                            zIsCommentPanelShowing = false;
                        }
                        if (zIsCommentPanelShowing) {
                            currentShowingDialog = "comment_panel";
                        } else {
                            Activity currentActivity2 = appMonitor.getCurrentActivity();
                            VideoItemParams videoItemParams = null;
                            if (currentActivity2 != null) {
                                currentShowingDialog = DialogShowingManager.Companion.getInstance(currentActivity2).getCurrentShowingDialog(false);
                            } else {
                                currentShowingDialog = null;
                            }
                            if (currentShowingDialog == null) {
                                Activity currentActivity3 = appMonitor.getCurrentActivity();
                                if (currentActivity3 instanceof FragmentActivity) {
                                    fragmentActivity = (FragmentActivity) currentActivity3;
                                } else {
                                    fragmentActivity = null;
                                }
                                if (fragmentActivity != null) {
                                    Object objTryGetCurVideoItemParams = CommonFeedServiceImpl.LJJJ().tryGetCurVideoItemParams(fragmentActivity);
                                    if (objTryGetCurVideoItemParams instanceof VideoItemParams) {
                                        videoItemParams = (VideoItemParams) objTryGetCurVideoItemParams;
                                    }
                                    if (videoItemParams != null && videoItemParams.getPageType() == 0) {
                                        Aweme aweme = videoItemParams.getAweme();
                                        if (aweme != null && aweme.isAd()) {
                                            z2 = true;
                                        } else {
                                            z2 = false;
                                        }
                                        if (z2) {
                                            z3 = true;
                                        }
                                    }
                                }
                                if (z3) {
                                    currentShowingDialog = "normal_ad";
                                } else {
                                    objCreateFailure = Unit.INSTANCE;
                                    Result.m1866constructorimpl(objCreateFailure);
                                    Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                                    if (thM1869exceptionOrNullimpl != null) {
                                        Ensure.ensureNotReachHere(thM1869exceptionOrNullimpl);
                                    }
                                    currentShowingDialog = "others";
                                }
                            }
                        }
                    }
                    pairArr[1] = TuplesKt.to(Scene.SCENE_SERVICE, currentShowingDialog);
                    return MapsKt__MapsKt.mapOf(pairArr);
                }

                /* JADX WARN: Type inference failed for: r3v4, types: [X.0Xc2] */
                @Override // X.InterfaceC1271790j5i
                public final boolean LIZ(C112J context, String id, int i, Trigger trigger, AbstractC19823412aT condition, final C856490Xc4 interceptorHandler) {
                    List<String> listEmptyList;
                    Map<String, String> mapEmptyMap;
                    Map<String, String> mapEmptyMap2;
                    String id2;
                    PopViewRejectReason popViewRejectReason;
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(id, "id");
                    Intrinsics.checkNotNullParameter(trigger, "trigger");
                    Intrinsics.checkNotNullParameter(condition, "condition");
                    Intrinsics.checkNotNullParameter(interceptorHandler, "interceptorHandler");
                    InterfaceC19821612aB interfaceC19821612aB = interceptorHandler.LIZ.LIZ;
                    if (!(interfaceC19821612aB instanceof IPizzaPopViewRegistry)) {
                        return false;
                    }
                    IPizzaPopViewRegistry iPizzaPopViewRegistry = (IPizzaPopViewRegistry) interfaceC19821612aB;
                    final String id3 = iPizzaPopViewRegistry.getId();
                    String componentId = iPizzaPopViewRegistry.getComponentId();
                    if (C781100Udl.LIZ(iPizzaPopViewRegistry)) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("taskId: ");
                        sb.append(id3);
                        sb.append(" componentId: ");
                        sb.append(componentId);
                        sb.append(" disablePizzaIntercept");
                        C856410Xbw.LIZJ(StringBuilderCache.release(sb));
                        return false;
                    }
                    String strLIZ = PopViewTriggerIdentifyKt.LIZ(trigger);
                    String str = "";
                    if (strLIZ == null) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(trigger.getTag());
                        sb2.append(" getIdentifySafely null. 拦截 ");
                        sb2.append(id);
                        sb2.append(" 任务执行. . ");
                        C856410Xbw.LIZJ(StringBuilderCache.release(sb2));
                        C856410Xbw.LIZ(componentId, "未获取到弹窗触发时机标识", CollectionsKt__CollectionsKt.emptyList());
                        C856330Xbo c856330Xbo = C856330Xbo.LIZ;
                        String tag = trigger.getTag();
                        PopViewRejectReason popViewRejectReason2 = PopViewRejectReason.TRIGGER_IDENTIFY_NULL;
                        c856330Xbo.getClass();
                        C856330Xbo.LIZIZ(componentId, tag, popViewRejectReason2, "");
                        return true;
                    }
                    PizzaPopViewManager.LIZ.getClass();
                    C1790490waK c1790490waKLIZ = PizzaPopViewManager.LIZ(componentId);
                    if (c1790490waKLIZ == null || (listEmptyList = c1790490waKLIZ.LIZJ()) == null) {
                        listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                    }
                    C02TP.LIZ.getClass();
                    String strLIZIZ = C02TP.LIZIZ(listEmptyList);
                    if (strLIZIZ == null) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("dialog component loc verify failed. taskId: ");
                        sb3.append(id3);
                        sb3.append(". componentId: ");
                        sb3.append(componentId);
                        sb3.append(' ');
                        sb3.append(listEmptyList);
                        C856410Xbw.LIZJ(StringBuilderCache.release(sb3));
                        C856410Xbw.LIZ(componentId, "未获取到弹窗触发页面标识", listEmptyList);
                        if (listEmptyList.isEmpty()) {
                            popViewRejectReason = PopViewRejectReason.POPVIEW_PIZZA_CONFIG_NULL;
                        } else {
                            popViewRejectReason = PopViewRejectReason.POPVIEW_LOC_CHECK_FAILED;
                        }
                        C856330Xbo c856330Xbo2 = C856330Xbo.LIZ;
                        String tag2 = trigger.getTag();
                        String strLIZIZ2 = C856410Xbw.LIZIZ();
                        c856330Xbo2.getClass();
                        C856330Xbo.LIZIZ(componentId, tag2, popViewRejectReason, strLIZIZ2);
                        return true;
                    }
                    try {
                        String id4 = iPizzaPopViewRegistry.getId();
                        String componentId2 = iPizzaPopViewRegistry.getComponentId();
                        InterfaceC1791130wbM interfaceC1791130wbMLIZJ = PizzaPopViewManager.LIZJ();
                        if (interfaceC1791130wbMLIZJ == null) {
                            C856410Xbw.LIZJ("dialog component create failed. taskId: " + id4 + " componentId: " + componentId2);
                        } else {
                            C1791160wbP c1791160wbP = new C1791160wbP();
                            Intrinsics.checkNotNullParameter(componentId2, "componentId");
                            c1791160wbP.LIZ = componentId2;
                            c1791160wbP.LIZJ = true;
                            List<String> showLocs = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{strLIZIZ, strLIZ});
                            try {
                                Intrinsics.checkNotNullParameter(showLocs, "showLocs");
                                c1791160wbP.LIZIZ = showLocs;
                                c1791160wbP.LJFF = false;
                                c1791160wbP.LIZLLL = true;
                                PzComponent pzComponentHd = interfaceC1791130wbMLIZJ.hd(c1791160wbP.LIZ());
                                C1791600wc7 c1791600wc7LJI = interfaceC1791130wbMLIZJ.LJI(pzComponentHd);
                                boolean zLJ = c1791600wc7LJI.LJ();
                                if (zLJ) {
                                    if (PizzaPopViewManager.LIZIZ().containsKey(id4)) {
                                        PizzaPopViewManager.LIZLLL(id4);
                                    }
                                    PizzaPopViewManager.LIZIZ().put(id4, pzComponentHd);
                                }
                                C856410Xbw.LIZJ("dialog verify isSuccess:" + zLJ + " code:" + c1791600wc7LJI.LIZ + " msg:" + c1791600wc7LJI.LIZIZ + ". taskId: " + id4 + " componentId: " + componentId2 + ". source: " + strLIZ);
                                if (zLJ) {
                                    if (PopViewDialogMonitorOpt.LIZ()) {
                                        String strLIZ2 = PopViewTriggerIdentifyKt.LIZ(trigger);
                                        if (strLIZ2 != null) {
                                            str = strLIZ2;
                                        }
                                        String id5 = interfaceC19821612aB.getId();
                                        if (interfaceC19821612aB instanceof IPizzaPopViewRegistry) {
                                            id2 = ((IPizzaPopViewRegistry) interfaceC19821612aB).getComponentId();
                                        } else {
                                            id2 = interfaceC19821612aB.getId();
                                        }
                                        final C856350Xbq c856350Xbq = new C856350Xbq(str, id5, id2, context, interceptorHandler.LIZIZ);
                                        c856350Xbq.h = new Runnable() { // from class: X.0Xc6
                                            public CallbackRunnable _d_p;

                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                interceptorHandler.LIZ(c856350Xbq);
                                            }
                                        };
                                        interceptorHandler.LIZIZ(c856350Xbq);
                                        return false;
                                    }
                                    Object obj = interceptorHandler.LIZIZ;
                                    boolean z = obj instanceof InterfaceC856400Xbv;
                                    if (z) {
                                        mapEmptyMap = ((InterfaceC856400Xbv) obj).LLIIZ();
                                    } else {
                                        mapEmptyMap = MapsKt__MapsKt.emptyMap();
                                    }
                                    if (z) {
                                        mapEmptyMap2 = ((InterfaceC856400Xbv) obj).getExtraMobParams();
                                    } else {
                                        mapEmptyMap2 = MapsKt__MapsKt.emptyMap();
                                    }
                                    DialogMonitorPizzaDataManager.LIZJ(context, strLIZ, id3, componentId, strLIZIZ, mapEmptyMap, mapEmptyMap2);
                                    final C856360Xbr c856360Xbr = new C856360Xbr(strLIZ, id3, iPizzaPopViewRegistry, context, mapEmptyMap, mapEmptyMap2);
                                    interceptorHandler.LIZIZ(c856360Xbr);
                                    ?? r3 = new ByteXGenericLifecycleObserver(interceptorHandler, id3, c856360Xbr) { // from class: X.0Xc2
                                        public final InterfaceC856530Xc8 a;
                                        public final String b;
                                        public final Function4<String, PopViewState, PopViewState, Boolean, Unit> c;

                                        @Override // androidx.lifecycle.LifecycleEventObserver
                                        public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                                            if (event == Lifecycle.Event.ON_DESTROY) {
                                                onDestroy();
                                            }
                                        }

                                        @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
                                        public final void onDestroy() {
                                            StringBuilder sb4 = StringBuilderCache.get();
                                            sb4.append("id:");
                                            sb4.append(this.b);
                                            sb4.append(" PopViewLifeCycleObserver onDestroy");
                                            String msg = StringBuilderCache.release(sb4);
                                            Intrinsics.checkNotNullParameter(msg, "msg");
                                            this.a.LIZ(this.c);
                                            PizzaPopViewManager pizzaPopViewManager = PizzaPopViewManager.LIZ;
                                            String str2 = this.b;
                                            pizzaPopViewManager.getClass();
                                            PizzaPopViewManager.LJ(str2);
                                        }

                                        {
                                            Intrinsics.checkNotNullParameter(interceptorHandler, "interceptorHandler");
                                            Intrinsics.checkNotNullParameter(id3, "taskId");
                                            Intrinsics.checkNotNullParameter(c856360Xbr, "callBack");
                                            this.a = interceptorHandler;
                                            this.b = id3;
                                            this.c = c856360Xbr;
                                        }
                                    };
                                    ThreadUtilsKt.runOnMainThread(new ALambdaS545S0200000_20(context, (C856470Xc2) r3, 68));
                                    c856360Xbr.g = new ALambdaS139S0400000_20(interceptorHandler, c856360Xbr, context, (C856470Xc2) r3, 4);
                                    return false;
                                }
                            } catch (Throwable th) {
                                th = th;
                                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ho.di.man.piz10", "verpop1vsy", "java/lang/Throwable", ProfileManager.VERSION);
                                Object objCreateFailure = ResultKt.createFailure(th);
                                Result.m1866constructorimpl(objCreateFailure);
                                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                                if (thM1869exceptionOrNullimpl != null) {
                                    C856410Xbw.LIZJ("dialog verify error:" + thM1869exceptionOrNullimpl.getMessage() + ". taskId: " + iPizzaPopViewRegistry.getId() + " componentId: " + iPizzaPopViewRegistry.getComponentId());
                                }
                                C856330Xbo c856330Xbo3 = C856330Xbo.LIZ;
                                String tag3 = trigger.getTag();
                                PopViewRejectReason popViewRejectReason3 = PopViewRejectReason.POPVIEW_PIZZA_VERIFY_FAILED;
                                c856330Xbo3.getClass();
                                C856330Xbo.LIZIZ(componentId, tag3, popViewRejectReason3, "");
                                return true;
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                    C856330Xbo c856330Xbo32 = C856330Xbo.LIZ;
                    String tag32 = trigger.getTag();
                    PopViewRejectReason popViewRejectReason32 = PopViewRejectReason.POPVIEW_PIZZA_VERIFY_FAILED;
                    c856330Xbo32.getClass();
                    C856330Xbo.LIZIZ(componentId, tag32, popViewRejectReason32, "");
                    return true;
                }
            };
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.service.IHomeStructCommonService
    public final IDotSizeProcessor LJIJJLI() {
        final C1FK1 c1fk1 = (C1FK1) HomePageTabDotSizeV2Exp.LIZJ.getValue();
        if (c1fk1 != null) {
            return new IDotSizeProcessor(c1fk1) { // from class: X.1FK2
                public C1FK1 LIZIZ;
                public float LIZJ;

                @Override // com.ss.android.ugc.aweme.homepage.ui.view.dot.processer.IDotSizeProcessor
                public final int t3() {
                    int iIntValue;
                    LIZJ();
                    Integer numLJIILIIL = this.LIZIZ.LJIILIIL();
                    if (numLJIILIIL == null || (iIntValue = numLJIILIIL.intValue()) <= 0) {
                        return 0;
                    }
                    return iIntValue;
                }

                public final void LIZJ() {
                    float currentFontScale = LargeFontModeService.LIZ().getCurrentFontScale();
                    if (currentFontScale != this.LIZJ) {
                        C1FK1 c1fk1LIZ = ((C1FK6) HomePageTabDotSizeV2Exp.LIZ.getValue()).LIZ(currentFontScale);
                        if (c1fk1LIZ != null) {
                            this.LIZIZ = c1fk1LIZ;
                        }
                        this.LIZJ = currentFontScale;
                    }
                }

                {
                    Intrinsics.checkNotNullParameter(c1fk1, "config");
                    this.LIZIZ = c1fk1;
                    this.LIZJ = LargeFontModeService.LIZ().getCurrentFontScale();
                }

                @Override // com.ss.android.ugc.aweme.homepage.ui.view.dot.processer.IDotSizeProcessor
                public final void v3(DuxTextView duxTextView) {
                    LIZJ();
                    Float fLJIIJ = this.LIZIZ.LJIIJ();
                    if (fLJIIJ != null) {
                        float fFloatValue = fLJIIJ.floatValue();
                        if (fFloatValue > 0.0f && duxTextView != null) {
                            duxTextView.setTextSize(1, fFloatValue);
                        }
                    }
                }

                public final int LIZIZ(Integer num) {
                    int iFloatValue;
                    int iIntValue;
                    LIZJ();
                    Float fLIZIZ = this.LIZIZ.LIZIZ();
                    if (fLIZIZ != null) {
                        iFloatValue = (int) fLIZIZ.floatValue();
                    } else {
                        iFloatValue = 0;
                    }
                    if (num != null) {
                        iIntValue = num.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    return RangesKt___RangesKt.coerceAtLeast(iFloatValue - iIntValue, 0);
                }

                @Override // com.ss.android.ugc.aweme.homepage.ui.view.dot.processer.IDotSizeProcessor
                public final void u3(DuxTextView duxTextView) {
                    float fApplyDimension;
                    LIZJ();
                    if (duxTextView != null) {
                        Float fLJIIIZ = this.LIZIZ.LJIIIZ();
                        if (fLJIIIZ != null) {
                            fApplyDimension = TypedValue.applyDimension(1, fLJIIIZ.floatValue(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
                        } else {
                            fApplyDimension = 0.0f;
                        }
                        ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(new float[]{fApplyDimension, fApplyDimension, fApplyDimension, fApplyDimension, fApplyDimension, fApplyDimension, fApplyDimension, fApplyDimension}, null, null));
                        DrawableCompat.wrap(shapeDrawable);
                        DrawableCompat.setTint(shapeDrawable, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(duxTextView.getContext().getResources(), R.color.__res_0x7f060156));
                        duxTextView.setBackground(shapeDrawable);
                    }
                }

                @Override // com.ss.android.ugc.aweme.homepage.ui.view.dot.processer.IDotSizeProcessor
                public final int w3(DuxBadgeView badgeView) {
                    int iIntValue;
                    int iIntValue2;
                    int iIntValue3;
                    Intrinsics.checkNotNullParameter(badgeView, "badgeView");
                    LIZJ();
                    Integer numLJFF = this.LIZIZ.LJFF();
                    if (numLJFF != null) {
                        iIntValue = numLJFF.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, iIntValue, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    Integer numLJIILJJIL = this.LIZIZ.LJIILJJIL();
                    if (numLJIILJJIL != null) {
                        iIntValue2 = numLJIILJJIL.intValue();
                    } else {
                        iIntValue2 = 0;
                    }
                    int iRoundToInt2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, iIntValue2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    int i = iRoundToInt + iRoundToInt2;
                    int measuredWidth = badgeView.getMeasuredWidth() - i;
                    if (measuredWidth > 0 && i > 0) {
                        Integer numLJIILIIL = this.LIZIZ.LJIILIIL();
                        if (numLJIILIIL != null) {
                            iIntValue3 = numLJIILIIL.intValue();
                        } else {
                            iIntValue3 = 0;
                        }
                        return Math.min(iRoundToInt + measuredWidth, RangesKt___RangesKt.coerceAtLeast(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, iIntValue3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) - iRoundToInt2, 0));
                    }
                    return iRoundToInt;
                }

                @Override // com.ss.android.ugc.aweme.homepage.ui.view.dot.processer.IDotSizeProcessor
                public final boolean LIZ(Context context, String str, View view, DuxImageView duxImageView, DuxBadgeView duxBadgeView, DuxBadgeView duxBadgeView2, DuxBadgeView duxBadgeView3, DuxTextView duxTextView, LottieAnimationView lottieAnimationView, HomeLottieView homeLottieView) {
                    ViewGroup.LayoutParams layoutParams;
                    ViewGroup.MarginLayoutParams marginLayoutParams;
                    ViewGroup.LayoutParams layoutParams2;
                    ViewGroup.MarginLayoutParams marginLayoutParams2;
                    ViewGroup.LayoutParams layoutParams3;
                    ViewGroup.MarginLayoutParams marginLayoutParams3;
                    ViewGroup.LayoutParams layoutParams4;
                    ViewGroup.MarginLayoutParams marginLayoutParams4;
                    ViewGroup.LayoutParams layoutParams5;
                    ViewGroup.MarginLayoutParams marginLayoutParams5;
                    ViewGroup.LayoutParams layoutParams6;
                    ViewGroup.MarginLayoutParams marginLayoutParams6;
                    ViewGroup.LayoutParams layoutParams7;
                    ViewGroup.MarginLayoutParams marginLayoutParams7;
                    int rightPadding;
                    int iIntValue;
                    int iIntValue2;
                    if (context != null) {
                        LIZJ();
                        if (view != null) {
                            layoutParams = view.getLayoutParams();
                        } else {
                            layoutParams = null;
                        }
                        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                            marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                        } else {
                            marginLayoutParams = null;
                        }
                        if (duxImageView != null) {
                            layoutParams2 = duxImageView.getLayoutParams();
                        } else {
                            layoutParams2 = null;
                        }
                        if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
                            marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
                        } else {
                            marginLayoutParams2 = null;
                        }
                        if (duxBadgeView3 != null) {
                            layoutParams3 = duxBadgeView3.getLayoutParams();
                        } else {
                            layoutParams3 = null;
                        }
                        if (layoutParams3 instanceof ViewGroup.MarginLayoutParams) {
                            marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams3;
                        } else {
                            marginLayoutParams3 = null;
                        }
                        if (duxBadgeView != null) {
                            layoutParams4 = duxBadgeView.getLayoutParams();
                        } else {
                            layoutParams4 = null;
                        }
                        if (layoutParams4 instanceof ViewGroup.MarginLayoutParams) {
                            marginLayoutParams4 = (ViewGroup.MarginLayoutParams) layoutParams4;
                        } else {
                            marginLayoutParams4 = null;
                        }
                        if (duxBadgeView2 != null) {
                            layoutParams5 = duxBadgeView2.getLayoutParams();
                        } else {
                            layoutParams5 = null;
                        }
                        if (layoutParams5 instanceof ViewGroup.MarginLayoutParams) {
                            marginLayoutParams5 = (ViewGroup.MarginLayoutParams) layoutParams5;
                        } else {
                            marginLayoutParams5 = null;
                        }
                        if (duxTextView != null) {
                            layoutParams6 = duxTextView.getLayoutParams();
                        } else {
                            layoutParams6 = null;
                        }
                        if (layoutParams6 instanceof ViewGroup.MarginLayoutParams) {
                            marginLayoutParams6 = (ViewGroup.MarginLayoutParams) layoutParams6;
                        } else {
                            marginLayoutParams6 = null;
                        }
                        if (lottieAnimationView != null) {
                            layoutParams7 = lottieAnimationView.getLayoutParams();
                        } else {
                            layoutParams7 = null;
                        }
                        if (layoutParams7 instanceof ViewGroup.MarginLayoutParams) {
                            marginLayoutParams7 = (ViewGroup.MarginLayoutParams) layoutParams7;
                        } else {
                            marginLayoutParams7 = null;
                        }
                        if (homeLottieView != null && homeLottieView.getVisibility() == 0) {
                            rightPadding = homeLottieView.getRightPadding();
                        } else {
                            rightPadding = 0;
                        }
                        if (marginLayoutParams != null) {
                            int i = -rightPadding;
                            marginLayoutParams.leftMargin = i;
                            marginLayoutParams.setMarginStart(i);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, marginLayoutParams);
                        }
                        int iDp2px = UnitUtils.dp2px(context, LIZIZ(this.LIZIZ.LIZLLL()));
                        Integer numLIZJ = this.LIZIZ.LIZJ();
                        if (numLIZJ != null) {
                            iIntValue = numLIZJ.intValue();
                        } else {
                            iIntValue = 0;
                        }
                        int iDp2px2 = UnitUtils.dp2px(context, -iIntValue);
                        if (marginLayoutParams2 != null) {
                            marginLayoutParams2.topMargin = iDp2px;
                            marginLayoutParams2.leftMargin = iDp2px2;
                            marginLayoutParams2.setMarginStart(iDp2px2);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxImageView, marginLayoutParams2);
                        }
                        if (marginLayoutParams3 != null) {
                            marginLayoutParams3.topMargin = iDp2px;
                            marginLayoutParams3.leftMargin = iDp2px2;
                            marginLayoutParams3.setMarginStart(iDp2px2);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxBadgeView3, marginLayoutParams3);
                        }
                        int iDp2px3 = UnitUtils.dp2px(context, LIZIZ(this.LIZIZ.LJI()));
                        Integer numLJFF = this.LIZIZ.LJFF();
                        if (numLJFF != null) {
                            iIntValue2 = numLJFF.intValue();
                        } else {
                            iIntValue2 = 0;
                        }
                        int iDp2px4 = UnitUtils.dp2px(context, -iIntValue2);
                        if (marginLayoutParams4 != null) {
                            marginLayoutParams4.topMargin = iDp2px3;
                            marginLayoutParams4.leftMargin = iDp2px4;
                            marginLayoutParams4.setMarginStart(iDp2px4);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxBadgeView, marginLayoutParams4);
                        }
                        if (marginLayoutParams6 != null) {
                            marginLayoutParams6.topMargin = iDp2px3;
                            marginLayoutParams6.leftMargin = iDp2px4;
                            marginLayoutParams6.setMarginStart(iDp2px4);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxTextView, marginLayoutParams6);
                        }
                        if (marginLayoutParams5 != null) {
                            marginLayoutParams5.topMargin = iDp2px3;
                            marginLayoutParams5.leftMargin = iDp2px4;
                            marginLayoutParams5.setMarginStart(iDp2px4);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxBadgeView2, marginLayoutParams5);
                        }
                        int iDp2px5 = UnitUtils.dp2px(context, 5.0d);
                        int i2 = -UnitUtils.dp2px(context, 6.0d);
                        if (marginLayoutParams7 != null) {
                            marginLayoutParams7.topMargin = iDp2px5;
                            marginLayoutParams7.leftMargin = i2;
                            marginLayoutParams7.setMarginStart(i2);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(lottieAnimationView, marginLayoutParams7);
                            return true;
                        }
                        return true;
                    }
                    return true;
                }
            };
        }
        return new IDotSizeProcessor() { // from class: X.1BXQ
            @Override // com.ss.android.ugc.aweme.homepage.ui.view.dot.processer.IDotSizeProcessor
            public final int t3() {
                return 44;
            }

            @Override // com.ss.android.ugc.aweme.homepage.ui.view.dot.processer.IDotSizeProcessor
            public final void u3(DuxTextView duxTextView) {
            }

            @Override // com.ss.android.ugc.aweme.homepage.ui.view.dot.processer.IDotSizeProcessor
            public final void v3(DuxTextView duxTextView) {
                if (C1FK0.LJI()) {
                    Float fLJIIJ = C1FK0.LJ().LJIIJ();
                    float fFloatValue = 0.0f;
                    if (fLJIIJ != null && fLJIIJ.floatValue() > 0.0f && duxTextView != null) {
                        Float fLJIIJ2 = C1FK0.LJ().LJIIJ();
                        if (fLJIIJ2 != null) {
                            fFloatValue = fLJIIJ2.floatValue();
                        }
                        duxTextView.setTextSize(2, fFloatValue);
                    }
                }
            }

            @Override // com.ss.android.ugc.aweme.homepage.ui.view.dot.processer.IDotSizeProcessor
            public final int w3(DuxBadgeView badgeView) {
                Intrinsics.checkNotNullParameter(badgeView, "badgeView");
                int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 6, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                int measuredWidth = badgeView.getMeasuredWidth() - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 30, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                if (measuredWidth > 0) {
                    return Math.min(iRoundToInt + measuredWidth, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                }
                return iRoundToInt;
            }

            @Override // com.ss.android.ugc.aweme.homepage.ui.view.dot.processer.IDotSizeProcessor
            public final boolean LIZ(Context context, String str, View view, DuxImageView duxImageView, DuxBadgeView duxBadgeView, DuxBadgeView duxBadgeView2, DuxBadgeView duxBadgeView3, DuxTextView duxTextView, LottieAnimationView lottieAnimationView, HomeLottieView homeLottieView) {
                ViewGroup.LayoutParams layoutParams;
                ViewGroup.MarginLayoutParams marginLayoutParams;
                ViewGroup.LayoutParams layoutParams2;
                ViewGroup.MarginLayoutParams marginLayoutParams2;
                ViewGroup.LayoutParams layoutParams3;
                ViewGroup.MarginLayoutParams marginLayoutParams3;
                ViewGroup.LayoutParams layoutParams4;
                ViewGroup.MarginLayoutParams marginLayoutParams4;
                ViewGroup.LayoutParams layoutParams5;
                ViewGroup.MarginLayoutParams marginLayoutParams5;
                ViewGroup.LayoutParams layoutParams6;
                ViewGroup.MarginLayoutParams marginLayoutParams6;
                ViewGroup.LayoutParams layoutParams7;
                ViewGroup.MarginLayoutParams marginLayoutParams7;
                Context context2 = context;
                HomePageDiffAbilityDefaultImpl.LJJIJIIJIL().LJI();
                int rightPadding = 0;
                if (!C1FK0.LJFF()) {
                    return false;
                }
                if (C1FK0.LJFF() && context2 != null) {
                    if (view != null) {
                        layoutParams = view.getLayoutParams();
                    } else {
                        layoutParams = null;
                    }
                    if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                        marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    } else {
                        marginLayoutParams = null;
                    }
                    if (duxImageView != null) {
                        layoutParams2 = duxImageView.getLayoutParams();
                    } else {
                        layoutParams2 = null;
                    }
                    if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
                        marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
                    } else {
                        marginLayoutParams2 = null;
                    }
                    if (duxBadgeView != null) {
                        layoutParams3 = duxBadgeView.getLayoutParams();
                    } else {
                        layoutParams3 = null;
                    }
                    if (layoutParams3 instanceof ViewGroup.MarginLayoutParams) {
                        marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams3;
                    } else {
                        marginLayoutParams3 = null;
                    }
                    if (duxBadgeView2 != null) {
                        layoutParams4 = duxBadgeView2.getLayoutParams();
                    } else {
                        layoutParams4 = null;
                    }
                    if (layoutParams4 instanceof ViewGroup.MarginLayoutParams) {
                        marginLayoutParams4 = (ViewGroup.MarginLayoutParams) layoutParams4;
                    } else {
                        marginLayoutParams4 = null;
                    }
                    if (duxTextView != null) {
                        layoutParams5 = duxTextView.getLayoutParams();
                    } else {
                        layoutParams5 = null;
                    }
                    if (layoutParams5 instanceof ViewGroup.MarginLayoutParams) {
                        marginLayoutParams5 = (ViewGroup.MarginLayoutParams) layoutParams5;
                    } else {
                        marginLayoutParams5 = null;
                    }
                    if (duxBadgeView3 != null) {
                        layoutParams6 = duxBadgeView3.getLayoutParams();
                    } else {
                        layoutParams6 = null;
                    }
                    if (layoutParams6 instanceof ViewGroup.MarginLayoutParams) {
                        marginLayoutParams6 = (ViewGroup.MarginLayoutParams) layoutParams6;
                    } else {
                        marginLayoutParams6 = null;
                    }
                    if (lottieAnimationView != null) {
                        layoutParams7 = lottieAnimationView.getLayoutParams();
                    } else {
                        layoutParams7 = null;
                    }
                    if (layoutParams7 instanceof ViewGroup.MarginLayoutParams) {
                        marginLayoutParams7 = (ViewGroup.MarginLayoutParams) layoutParams7;
                    } else {
                        marginLayoutParams7 = null;
                    }
                    if (IMCoreService.createIIMCoreServicebyMonsterPlugin(false).getScale() <= 1.0f) {
                        context2 = null;
                    }
                    if (homeLottieView != null && homeLottieView.getVisibility() == 0) {
                        rightPadding = homeLottieView.getRightPadding();
                    }
                    int iDp2px = UnitUtils.dp2px(context2, 1.0d);
                    int iDp2px2 = UnitUtils.dp2px(context2, 17.0d);
                    int iDp2px3 = UnitUtils.dp2px(context2, 6.0d);
                    int iDp2px4 = UnitUtils.dp2px(context2, 11.5d);
                    int iDp2px5 = UnitUtils.dp2px(context2, 10.0d);
                    int i = -UnitUtils.dp2px(context2, 5.0d);
                    int iDp2px6 = UnitUtils.dp2px(context2, 6.0d);
                    if (marginLayoutParams != null) {
                        marginLayoutParams.setMarginStart(-rightPadding);
                    }
                    if (marginLayoutParams2 != null) {
                        marginLayoutParams2.setMarginStart(-iDp2px);
                    }
                    if (marginLayoutParams6 != null) {
                        marginLayoutParams6.setMarginStart(-iDp2px);
                    }
                    if (marginLayoutParams3 != null) {
                        marginLayoutParams3.setMarginStart(-iDp2px3);
                    }
                    if (marginLayoutParams4 != null) {
                        marginLayoutParams4.setMarginStart(-iDp2px3);
                    }
                    if (marginLayoutParams5 != null) {
                        marginLayoutParams5.setMarginStart(-iDp2px5);
                    }
                    if (marginLayoutParams7 != null) {
                        marginLayoutParams7.setMarginStart(-iDp2px6);
                    }
                    if (marginLayoutParams != null) {
                        marginLayoutParams.leftMargin = -rightPadding;
                    }
                    if (marginLayoutParams2 != null) {
                        marginLayoutParams2.leftMargin = -iDp2px;
                    }
                    if (marginLayoutParams6 != null) {
                        marginLayoutParams6.leftMargin = -iDp2px;
                    }
                    if (marginLayoutParams3 != null) {
                        marginLayoutParams3.leftMargin = -iDp2px3;
                    }
                    if (marginLayoutParams4 != null) {
                        marginLayoutParams4.leftMargin = -iDp2px3;
                    }
                    if (marginLayoutParams5 != null) {
                        marginLayoutParams5.leftMargin = -iDp2px5;
                    }
                    if (marginLayoutParams7 != null) {
                        marginLayoutParams7.leftMargin = -iDp2px6;
                    }
                    if (marginLayoutParams2 != null) {
                        marginLayoutParams2.topMargin = iDp2px2;
                    }
                    if (marginLayoutParams6 != null) {
                        marginLayoutParams6.topMargin = iDp2px2;
                    }
                    if (marginLayoutParams3 != null) {
                        marginLayoutParams3.topMargin = iDp2px4;
                    }
                    if (marginLayoutParams4 != null) {
                        marginLayoutParams4.topMargin = iDp2px4;
                    }
                    if (marginLayoutParams5 != null) {
                        marginLayoutParams5.topMargin = iDp2px4;
                    }
                    if (marginLayoutParams7 != null) {
                        marginLayoutParams7.topMargin = -i;
                    }
                    if (view != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, marginLayoutParams);
                    }
                    if (duxImageView != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxImageView, marginLayoutParams2);
                    }
                    if (duxBadgeView3 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxBadgeView3, marginLayoutParams6);
                    }
                    if (duxBadgeView != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxBadgeView, marginLayoutParams3);
                    }
                    if (duxBadgeView2 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxBadgeView2, marginLayoutParams4);
                    }
                    if (duxTextView != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxTextView, marginLayoutParams5);
                    }
                    if (lottieAnimationView != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(lottieAnimationView, marginLayoutParams7);
                        return true;
                    }
                    return true;
                }
                return true;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.service.IHomeStructCommonService
    public final void LJJI() {
        Lazy lazy = HomePageUIConfigExp.LIZ;
        if (((Boolean) HpComplexABLaunchOptimizeExp.LIZ.getValue()).booleanValue()) {
            ThreadUtils.LIZJ(ImSdkSlowDbOpCostLimitSettings.DEFAULT, new Runnable() { // from class: X.0bJs
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Task.callInBackground(new Callable() { // from class: X.0bJr
                        @Override // java.util.concurrent.Callable
                        public final Object call() {
                            float fCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(LargeFontModeService.LIZ().getCurrentFontScale(), 1.0f);
                            C969530bEC c969530bECLIZIZ = HomePageUIConfigExp.LIZIZ(fCoerceAtLeast);
                            Keva keva = C2208331BOi.LIZ;
                            try {
                                if (c969530bECLIZIZ != null && fCoerceAtLeast >= 0.0f) {
                                    GsonUtil.LIZ.getClass();
                                    String strLIZIZ = GsonUtil.LIZIZ(c969530bECLIZIZ);
                                    Keva keva2 = C2208331BOi.LIZ;
                                    keva2.storeString("key_current_used_hp_ui_config", strLIZIZ);
                                    keva2.storeFloat("key_current_used_font_scale", fCoerceAtLeast);
                                } else {
                                    Keva keva3 = C2208331BOi.LIZ;
                                    keva3.erase("key_current_used_font_scale");
                                    keva3.erase("key_current_used_hp_ui_config");
                                }
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ho.tab.dat.hom15", "saveUsedHpUIConfig", "java/lang/Throwable", ProfileManager.VERSION);
                                C806920VeJ.LIZIZ.LIZIZ("HomeTabDataStore", "saveUsedHpUIConfig error", th);
                            }
                            return Unit.INSTANCE;
                        }
                    });
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.service.IHomeStructCommonService
    public final boolean LJII(Fragment fragment) {
        return C1BKR.LIZIZ.LJII(fragment);
    }

    @Override // com.ss.android.ugc.aweme.service.IHomeStructCommonService
    public final String LJIJI(String str) {
        return C2208711BPu.LIZIZ(str);
    }

    @Override // com.ss.android.ugc.aweme.service.IHomeStructCommonService
    public final boolean LJJ(IHomePageUIConfigProcessor processor) {
        Intrinsics.checkNotNullParameter(processor, "processor");
        return processor instanceof C1FK8;
    }

    @Override // com.ss.android.ugc.aweme.service.IHomeStructCommonService
    public final void LJIILJJIL(C1307640k1X listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        HomepageBottomSkinManager homepageBottomSkinManager = HomepageBottomSkinManager.LIZ;
        ConfigMode configMode = ConfigMode.TEEN;
        homepageBottomSkinManager.getClass();
        if (!HomepageBottomSkinManager.LJIIJJI(configMode)) {
            return;
        }
        if (HomeSkinConfigMigrateExp.LIZ()) {
            homepageBottomSkinManager.LJIIIZ(configMode);
            homepageBottomSkinManager.LJ(listener);
        } else if (!HomepageTabBarConfigSettings.LIZJ()) {
            HomepageBottomSkinSettings.LIZ.getClass();
            HomepageBottomSkinSettings.LIZJ(listener);
        } else {
            if (!HomepageTabBarConfigSettings.LIZLLL()) {
                return;
            }
            homepageBottomSkinManager.LJIIIZ(configMode);
            homepageBottomSkinManager.LJ(listener);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.service.IHomeStructCommonService
    public final Object LJIJJ(C1BNM tabContext) {
        Object objFromJson;
        Intrinsics.checkNotNullParameter(tabContext, "tabContext");
        HashMap<String, C1FFA> map = C0CUC.LIZ;
        Object obj = map.get(tabContext.LJ);
        if (obj == null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            GsonUtil gsonUtil = GsonUtil.LIZ;
            JsonElement jsonElement = tabContext.LJIIIIZZ;
            gsonUtil.getClass();
            if (jsonElement != null && (objFromJson = GsonProtectorUtils.fromJson((Gson) GsonUtil.LIZIZ.getValue(), jsonElement, (Type) C1FFA.class)) != null) {
                String str = tabContext.LJ;
                Intrinsics.checkNotNull(str);
                map.put(str, objFromJson);
                return objFromJson;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getPadExtraInfo time=");
            sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
            ALog.i("getPadExtraInfo", StringBuilderCache.release(sb));
            return null;
        }
        return obj;
    }

    @Override // com.ss.android.ugc.aweme.service.IHomeStructCommonService
    public final Drawable LJIILL(int i, HashMap<String, Bitmap> map) {
        return HomepageBottomSkinManager.LIZ.LJFF(i, map);
    }

    @Override // com.ss.android.ugc.aweme.service.IHomeStructCommonService
    public final AbsGlobalNitaView LJJIIJ(int i, String tabId) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        return new C1BQ3(tabId, i);
    }

    @Override // com.ss.android.ugc.aweme.service.IHomeStructCommonService
    public final void e0(DuxBadgeView tabCountDot, String str) {
        Intrinsics.checkNotNullParameter(tabCountDot, "tabCountDot");
        int i = C1BVJ.LIZ;
        ViewGroup.LayoutParams layoutParams = tabCountDot.getLayoutParams();
        TextPaint textPaint = new TextPaint();
        textPaint.setTextSize(tabCountDot.getTextSize());
        C1FJ4 c1fj4 = C1FJ4.LIZ;
        if (c1fj4.y4() && c1fj4.P3(tabCountDot, str)) {
            return;
        }
        if (str != null && str.length() <= 1) {
            layoutParams.width = tabCountDot.getMinWidth();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(tabCountDot, layoutParams);
        } else {
            layoutParams.width = Math.max(((int) (textPaint.measureText(str) + tabCountDot.getPaddingLeft() + tabCountDot.getPaddingRight())) + ((int) Math.ceil(UnitUtils.dp2px(1.0d))), tabCountDot.getMinWidth());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(tabCountDot, layoutParams);
        }
    }

    @Override // com.ss.android.ugc.aweme.service.IHomeStructCommonService
    public final void LJIIIZ(String componentId, boolean z, Function1 function1) {
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        C2209831BUc.LIZLLL("USER", componentId, z, function1);
    }

    @Override // com.ss.android.ugc.aweme.service.IHomeStructCommonService
    public final void LJIIJJI(int i, String componentId, Function1 function1) {
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        InterfaceC1340580ksf interfaceC1340580ksf = C2209831BUc.LIZ;
        C13EV c13evLJI = C2209831BUc.LJI();
        if (c13evLJI != null) {
            c13evLJI.iv(i, "USER", componentId, function1);
        }
    }
}
