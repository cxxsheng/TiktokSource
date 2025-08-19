package com.bytedance.android.shopping.skubuy.platform.container;

import O.O;
import X.AbstractC354900Doz;
import X.AbstractC355830DqU;
import X.AbstractC355910Dqc;
import X.AbstractC356090Dqu;
import X.AbstractC356710Dru;
import X.C048H;
import X.C351350DjG;
import X.C351360DjH;
import X.C351370DjI;
import X.C351380DjJ;
import X.C351960DkF;
import X.C355020DpB;
import X.C355030DpC;
import X.C355130DpM;
import X.C355140DpN;
import X.C355150DpO;
import X.C355160DpP;
import X.C355170DpQ;
import X.C355180DpR;
import X.C355200DpT;
import X.C355230DpW;
import X.C355250DpY;
import X.C355260DpZ;
import X.C355290Dpc;
import X.C355300Dpd;
import X.C355400Dpn;
import X.C355550Dq2;
import X.C355560Dq3;
import X.C355770DqO;
import X.C356000Dql;
import X.C356050Dqq;
import X.C356110Dqw;
import X.C356120Dqx;
import X.C356240Dr9;
import X.C356300DrF;
import X.C356330DrI;
import X.C356390DrO;
import X.C356420DrR;
import X.C356440DrT;
import X.C356660Drp;
import X.InterfaceC355980Dqj;
import X.InterfaceC356450DrU;
import Y.AComparatorS50S1000000_7;
import Y.AComparatorS61S0000000_7;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Color;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.graphics.ColorUtils;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.android.ttcjpaysdk.base.ktextension.KtSafeMethodExtensionKt;
import com.bytedance.android.ec.base.service.ECServiceManager;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.core.buynow.BuyNowPerformanceOpt;
import com.bytedance.android.ec.core.gallery2.opt.GalleryViewerV2;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncCacheInflater;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.core.utils.GsonHelper;
import com.bytedance.android.ec.core.utils.StringUtilsKt;
import com.bytedance.android.ec.local.api.IECLocalService;
import com.bytedance.android.ec.local.api.buynow.IDebugShoppingService;
import com.bytedance.android.ec.local.api.buynow.OpenDebugPanelSource;
import com.bytedance.android.ec.model.GalleryMediaModel;
import com.bytedance.android.ec.model.live.LiveClearScreenMode;
import com.bytedance.android.ec.model.live.LiveScreenMoveMode;
import com.bytedance.android.ec.opt.asyncInflate.CachedInflateTransaction;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.ec.sdk.helper.ECLocalService;
import com.bytedance.android.ec.sdk.helper.ECRouterService;
import com.bytedance.android.ec.yata.YaTaInstance;
import com.bytedance.android.ec.yata.common.protocol.data.DownLinkData;
import com.bytedance.android.ecom.arch.slice.action.utils.ExtensionsKt;
import com.bytedance.android.ecom.arch.slice.render.context.SlcDisplayMetrics;
import com.bytedance.android.ecom.arch.slice.render.elements.text.ISlcTextView;
import com.bytedance.android.ecom.arch.slice.render.util.SlcDimensExtensionsKt;
import com.bytedance.android.ecom.arch.slice.render.util.keyboard.SlcKeyboardMonitor;
import com.bytedance.android.ecom.slice.ext.template.gecko.SlcGeckoChannelPreloadInfo;
import com.bytedance.android.ecom.slice.ext.template.gecko.SlcTemplatePreloadInfo;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.abscontainer.arch.core.starter.PageInfo;
import com.bytedance.android.shopping.abscontainer.arch.platform.container.PlatformPanelContainer;
import com.bytedance.android.shopping.abscontainer.arch.platform.slice.PlatformSliceSDK;
import com.bytedance.android.shopping.abscontainer.commonbiz.constant.ContainerName;
import com.bytedance.android.shopping.abscontainer.commonbiz.constant.WidgetName;
import com.bytedance.android.shopping.abscontainer.commonbiz.constant.track.TradeCheckPoint$Node;
import com.bytedance.android.shopping.abscontainer.commonbiz.customevent.SelfDelayEvent$onExecute$1;
import com.bytedance.android.shopping.abscontainer.commonbiz.customevent.SelfJsBridgeEvent;
import com.bytedance.android.shopping.abscontainer.commonbiz.customevent.common.RegexCheck;
import com.bytedance.android.shopping.abscontainer.commonbiz.module.CoreFlowModule;
import com.bytedance.android.shopping.abscontainer.commonbiz.module.ElevatorGuideModule;
import com.bytedance.android.shopping.abscontainer.commonbiz.module.QuitPageModule;
import com.bytedance.android.shopping.abscontainer.commonbiz.module.hybirde_event.CloseSizeAssistantModule;
import com.bytedance.android.shopping.abscontainer.commonbiz.platform.util.CommonHandleSchemaUtils;
import com.bytedance.android.shopping.abscontainer.commonbiz.utils.TargetViewFinder;
import com.bytedance.android.shopping.anchorv3.utils.ShoppingOpenAppBackLogWatcher;
import com.bytedance.android.shopping.api.host.CertResult;
import com.bytedance.android.shopping.api.host.ICertResultCallback;
import com.bytedance.android.shopping.api.host.IECCertService;
import com.bytedance.android.shopping.api.host.IEShoppingHostService;
import com.bytedance.android.shopping.sku.common.controller.SkuCommonBigPicCacheController;
import com.bytedance.android.shopping.sku.common.data.Sku;
import com.bytedance.android.shopping.sku.common.data.SkuCommonSpecCalcHelper;
import com.bytedance.android.shopping.sku.common.data.SkuYataSpecFieldVO;
import com.bytedance.android.shopping.sku.common.data.SpecState;
import com.bytedance.android.shopping.skubuy.ability.SkuBuyUiAbility;
import com.bytedance.android.shopping.skubuy.constant.ErrorMonitorType;
import com.bytedance.android.shopping.skubuy.constant.PageAvailability;
import com.bytedance.android.shopping.skubuy.constant.PageStartupStatus;
import com.bytedance.android.shopping.skubuy.module.PopupAdjustModule;
import com.bytedance.android.shopping.skubuy.module.TopBannerModule;
import com.bytedance.android.shopping.skubuy.module.monitor.PerformanceModule;
import com.bytedance.android.shopping.skubuy.platform.data.api.PlatformSkuBuyRepository;
import com.bytedance.android.shopping.skubuy.platform.view.PlatformErrorView;
import com.bytedance.android.shopping.skubuy.platform.view.PlatformLoadingView;
import com.bytedance.android.shopping.skubuy.starter.SkuBuyPageInfo;
import com.bytedance.android.ui.ec.widget.photodraweeview.OnDismissListener;
import com.bytedance.commerce.base.view.ViewKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.SimpleDraweeView;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Stack;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.AFLambdaS359S0000000_7;
import kotlin.jvm.internal.ALambdaS32S2100000_7;
import kotlin.jvm.internal.ALambdaS532S0200000_7;
import kotlin.jvm.internal.ALambdaS583S0200000_7;
import kotlin.jvm.internal.ALambdaS58S1000000_7;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.StringsKt__StringNumberConversionsJVMKt;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes53.dex */
public final class PlatformSkuBuyContainer extends PlatformPanelContainer<C355260DpZ, C355230DpW> implements InterfaceC356450DrU {
    public C355560Dq3 layoutStruct;

    @Override // X.InterfaceC356450DrU
    public LiveClearScreenMode liveClearScreenModeOnHover() {
        return LiveClearScreenMode.CLEAR_SCREEN_MODE_FULL;
    }

    @Override // X.InterfaceC356450DrU
    public LiveScreenMoveMode liveScreenMoveModeOnHover() {
        return LiveScreenMoveMode.LIVE_SCREEN_MOVE_UP;
    }

    @Override // com.bytedance.android.shopping.abscontainer.arch.platform.container.PlatformPanelContainer, X.InterfaceC356610Drk
    public C355260DpZ initCustomState() {
        return new C355260DpZ(0);
    }

    @Override // com.bytedance.android.shopping.abscontainer.arch.platform.container.PlatformPanelContainer, X.InterfaceC356610Drk
    public Set<Object> injectSliceCustomElements() {
        C351960DkF.LIZIZ();
        return SetsKt__SetsKt.emptySet();
    }

    @Override // com.bytedance.android.shopping.abscontainer.arch.platform.container.PlatformPanelContainer, X.InterfaceC356610Drk
    public AbstractC355830DqU<C355260DpZ, C355230DpW> injectUplinkApi() {
        return new C355130DpM();
    }

    @Override // com.bytedance.android.shopping.abscontainer.arch.platform.container.PlatformPanelContainer, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle != null) {
            dismissAllowingStateLoss();
        }
    }

    @Override // com.bytedance.android.shopping.abscontainer.arch.platform.container.PlatformPanelContainer, X.InterfaceC356610Drk
    public C356390DrO injectCustomAbilities(YaTaInstance yataInstance) {
        Intrinsics.checkNotNullParameter(yataInstance, "yataInstance");
        return new C356390DrO(new SkuBuyUiAbility(this, this.layoutStruct, yataInstance));
    }

    @Override // com.bytedance.android.shopping.abscontainer.arch.platform.container.PlatformPanelContainer, X.InterfaceC356610Drk
    public void preloadLayout(InterfaceC355980Dqj platformContainerDelegate) {
        Intrinsics.checkNotNullParameter(platformContainerDelegate, "platformContainerDelegate");
        super.preloadLayout(platformContainerDelegate);
        Activity activity = platformContainerDelegate.getContainerContext();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type android.app.Activity");
        Intrinsics.checkNotNullParameter(activity, "activity");
        CachedInflateTransaction cachedInflateTransactionAsyncInflate = ShoppingAsyncCacheInflater.Companion.get(activity).asyncInflate();
        cachedInflateTransactionAsyncInflate.addTarget(R.layout.__res_0x7f0d05f1, 1);
        cachedInflateTransactionAsyncInflate.addTarget(R.layout.__res_0x7f0d05f0, 1);
        cachedInflateTransactionAsyncInflate.addTarget(R.layout.__res_0x7f0d05f2, 2);
        cachedInflateTransactionAsyncInflate.commit();
    }

    @Override // com.bytedance.android.shopping.abscontainer.arch.platform.container.PlatformPanelContainer, X.InterfaceC356610Drk
    public C356660Drp<C355260DpZ, C355230DpW> injectBizModule(final C355550Dq2<C355260DpZ, C355230DpW> containerContext) {
        Intrinsics.checkNotNullParameter(containerContext, "containerContext");
        ArrayList arrayList = new ArrayList();
        arrayList.add(new CoreFlowModule(containerContext));
        arrayList.add(new C355020DpB(containerContext));
        arrayList.add(new AbstractC356710Dru<STATE, C355230DpW>(containerContext) { // from class: X.0DpK
            public final String LIZIZ;

            @Override // X.AbstractC356710Dru
            public final String LJII() {
                return this.LIZIZ;
            }

            @Override // X.AbstractC356710Dru
            public final void LJIJ() {
                float fFloatValue;
                AbstractC356380DrN abstractC356380DrN;
                C355770DqO c355770DqO;
                C356110Dqw c356110Dqw;
                Float f = ((C355230DpW) this.LIZ.LIZJ).LJ.LIZIZ;
                float f2 = 1.0f;
                if (f != null) {
                    fFloatValue = f.floatValue();
                    if (fFloatValue < 0.0f) {
                        fFloatValue = 0.0f;
                    } else if (fFloatValue > 1.0f) {
                        fFloatValue = 1.0f;
                    }
                } else {
                    fFloatValue = 0.5f;
                }
                int alphaComponent = ColorUtils.setAlphaComponent(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#80000000"), (int) (fFloatValue * 255));
                AbstractC356380DrN abstractC356380DrN2 = this.LIZ.LJ.LJI.get(WidgetName.MASK_BACKGROUND.getValue());
                if ((abstractC356380DrN2 instanceof C356110Dqw) && (c356110Dqw = (C356110Dqw) abstractC356380DrN2) != null) {
                    Window window = c356110Dqw.LIZJ;
                    if (window != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, 2);
                    }
                    Window window2 = c356110Dqw.LIZJ;
                    if (window2 != null) {
                        window2.setDimAmount(Color.alpha(alphaComponent) / 255.0f);
                    }
                }
                C355550Dq2<STATE, PROPS> c355550Dq2 = this.LIZ;
                float f3 = ((C355230DpW) c355550Dq2.LIZJ).LJ.LIZ;
                if (f3 < 0.0f) {
                    f2 = 0.0f;
                } else {
                    if (f3 > 1.0f) {
                    }
                    abstractC356380DrN = c355550Dq2.LJ.LJI.get(WidgetName.CONTENT.getValue());
                    if (!(abstractC356380DrN instanceof C356370DrM) && (c355770DqO = (C355770DqO) abstractC356380DrN) != null) {
                        ConstraintLayout rootView = this.LIZ.LJFF.getRootView();
                        Intrinsics.checkNotNullParameter(rootView, "rootView");
                        View view = c355770DqO.LIZIZ;
                        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                        layoutParams.height = (int) (C350200DhP.LIZ(c355770DqO.LIZ).LIZ * f3);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
                        return;
                    }
                }
                f3 = f2;
                abstractC356380DrN = c355550Dq2.LJ.LJI.get(WidgetName.CONTENT.getValue());
                if (!(abstractC356380DrN instanceof C356370DrM)) {
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(containerContext);
                Intrinsics.checkNotNullParameter(containerContext, "containerContext");
                this.LIZIZ = "ContainerAdjustModule";
            }
        });
        arrayList.add(new QuitPageModule(containerContext));
        arrayList.add(new AbstractC356710Dru<STATE, C355230DpW>(containerContext) { // from class: X.0Dpo
            public final String LIZIZ;
            public int LIZJ;
            public C355510Dpy LIZLLL;

            @Override // X.AbstractC356710Dru
            public final String LJII() {
                return this.LIZIZ;
            }

            @Override // X.AbstractC356710Dru
            public final void LJIIZILJ() {
                try {
                    Window containerWindow = this.LIZ.LJFF.getContainerWindow();
                    if (containerWindow != null) {
                        containerWindow.setSoftInputMode(48);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.sh.skubuy.pla.mod.KeyboardControlModule", "pageDidAppear", "java/lang/Exception", ProfileManager.VERSION);
                    ECExceptionMonitor.ensureNotReachHere(e);
                }
            }

            @Override // X.AbstractC356710Dru
            public final void LJIJI() {
                try {
                    Window containerWindow = this.LIZ.LJFF.getContainerWindow();
                    if (containerWindow != null) {
                        containerWindow.setSoftInputMode(this.LIZJ);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.sh.skubuy.pla.mod.KeyboardControlModule", "pageWillDisappear", "java/lang/Exception", ProfileManager.VERSION);
                    ECExceptionMonitor.ensureNotReachHere(e);
                }
            }

            @Override // X.AbstractC356710Dru
            public final void LJIJJ() {
                C355510Dpy c355510Dpy = this.LIZLLL;
                if (c355510Dpy != null) {
                    this.LIZ.LIZLLL.LIZIZ().LIZ(c355510Dpy);
                    this.LIZLLL = null;
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r1v1, types: [X.0Dpy] */
            @Override // X.AbstractC356710Dru
            public final void LJIJ() {
                int i;
                WindowManager.LayoutParams attributes;
                Window containerWindow = this.LIZ.LJFF.getContainerWindow();
                if (containerWindow != null && (attributes = containerWindow.getAttributes()) != null) {
                    i = attributes.softInputMode;
                } else {
                    i = 0;
                }
                this.LIZJ = i;
                if (containerWindow != null) {
                    containerWindow.setSoftInputMode(48);
                }
                ?? r1 = new SlcKeyboardMonitor.IKeyboardBehaviorListener(this) { // from class: X.0Dpy
                    public final /* synthetic */ C355410Dpo<STATE> LIZ;

                    @Override // com.bytedance.android.ecom.arch.slice.render.util.keyboard.SlcKeyboardMonitor.IKeyboardBehaviorListener
                    public final void onKeyboardHide() {
                        View viewLIZ;
                        AbstractC356380DrN abstractC356380DrN = this.LIZ.LIZ.LJ.LJI.get(WidgetName.BODY.getValue());
                        if (abstractC356380DrN != null && (viewLIZ = abstractC356380DrN.LIZ()) != null) {
                            viewLIZ.setPadding(0, 0, 0, 0);
                        }
                    }

                    {
                        this.LIZ = this;
                    }

                    @Override // com.bytedance.android.ecom.arch.slice.render.util.keyboard.SlcKeyboardMonitor.IKeyboardBehaviorListener
                    public final void onKeyboardShow(int i2) {
                        int height;
                        View viewLIZ;
                        View viewLIZ2;
                        AbstractC356380DrN abstractC356380DrN = this.LIZ.LIZ.LJ.LJI.get(WidgetName.FOOTER.getValue());
                        if (abstractC356380DrN != null && (viewLIZ2 = abstractC356380DrN.LIZ()) != null) {
                            height = viewLIZ2.getHeight();
                        } else {
                            height = 0;
                        }
                        AbstractC356380DrN abstractC356380DrN2 = this.LIZ.LIZ.LJ.LJI.get(WidgetName.BODY.getValue());
                        if (abstractC356380DrN2 != null && (viewLIZ = abstractC356380DrN2.LIZ()) != null) {
                            viewLIZ.setPadding(0, 0, 0, i2 - height);
                        }
                    }
                };
                this.LIZLLL = r1;
                this.LIZ.LIZLLL.LIZIZ().LIZJ(r1);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(containerContext);
                Intrinsics.checkNotNullParameter(containerContext, "containerContext");
                this.LIZIZ = "KeyboardControlModule";
            }
        });
        arrayList.add(new AbstractC356710Dru<STATE, PROPS>(containerContext) { // from class: X.0Dp3
            public final String LIZIZ;
            public final String LIZJ;
            public final String LIZLLL;
            public final Stack<String> LJ;
            public boolean LJFF;
            public PageAvailability LJI;

            @Override // X.AbstractC356710Dru
            public final String LJII() {
                return this.LIZIZ;
            }

            @Override // X.AbstractC356710Dru
            public final void LIZ() {
                ((InterfaceC355000Dp9) this.LIZ.LIZ).LJIILJJIL(PageStartupStatus.RENDER_FINISH);
            }

            public final void LJIL() {
                this.LIZ.LIZLLL.LIZ().LIZIZ("page_view", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("availability", Integer.valueOf(this.LJI.getRawValue()))));
            }

            @Override // X.AbstractC356710Dru
            public final void LJIJJ() {
                long jLJIL = ((InterfaceC355000Dp9) this.LIZ.LIZ).LJIL();
                PageStartupStatus pageStartupStatusLJIILIIL = ((InterfaceC355000Dp9) this.LIZ.LIZ).LJIILIIL();
                String closeMethod = ((InterfaceC355000Dp9) this.LIZ.LIZ).getCloseMethod();
                ShoppingOpenAppBackLogWatcher.LIZ.getClass();
                this.LIZ.LIZLLL.LIZ().LIZIZ("order_submit_return", MapsKt__MapsKt.mapOf(TuplesKt.to("page_hidden", Integer.valueOf(ShoppingOpenAppBackLogWatcher.LJ ? 1 : 0)), TuplesKt.to("return_method", closeMethod), TuplesKt.to("startup_status", pageStartupStatusLJIILIIL.getRawValue()), TuplesKt.to("popup_codes", CollectionsKt___CollectionsKt.joinToString$default(this.LJ, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null)), TuplesKt.to("duration", Long.valueOf(System.currentTimeMillis() - jLJIL))));
                C354970Dp6 c354970Dp6 = ((InterfaceC355890Dqa) this.LIZ.LIZ).LJIIL().LIZ;
                if (c354970Dp6 != null && c354970Dp6.LIZ) {
                    C352490Dl6.LIZ(this.LIZ.LIZLLL.LIZ(), ErrorMonitorType.CLOSE_WITH_LOADING, "");
                }
            }

            @Override // X.AbstractC356710Dru
            public final void LJIJ() {
                Object objOpt;
                String str;
                JSONObject jSONObjectLJIJI;
                C355590Dq6 c355590Dq6LIZ = this.LIZ.LIZLLL.LIZ();
                C0D14 schemaModel = this.LIZ.LIZJ.LIZ.getSchemaModel();
                String queryParam = schemaModel.getQueryParam("eztf_sdk_extra");
                Object obj = null;
                if (queryParam != null && (jSONObjectLJIJI = C337620D5h.LJIJI(queryParam)) != null) {
                    objOpt = jSONObjectLJIJI.opt("source_page");
                } else {
                    objOpt = null;
                }
                if (objOpt instanceof String) {
                    obj = objOpt;
                }
                String str2 = "";
                if (obj == null) {
                    obj = "";
                }
                long jLIZ = C599240NVn.LIZ("ecom_buynow_card_template");
                String queryParam2 = this.LIZ.LIZJ.LIZ.getSchemaModel().getQueryParam("scene_type");
                if (queryParam2 == null) {
                    queryParam2 = "";
                }
                String queryParam3 = schemaModel.getQueryParam("combo_id");
                if (queryParam3 == null) {
                    queryParam3 = "";
                }
                String queryParam4 = schemaModel.getQueryParam("shop_id");
                if (queryParam4 == null) {
                    queryParam4 = "";
                }
                String queryParam5 = schemaModel.getQueryParam("id");
                if (queryParam5 != null) {
                    str2 = queryParam5;
                }
                if (Intrinsics.areEqual(schemaModel.getQueryParam("is_cart_order"), ProfileManager.VERSION)) {
                    str = "105";
                } else {
                    str = "169";
                }
                String queryParam6 = schemaModel.getQueryParam("new_source_type");
                if (queryParam6 == null) {
                    queryParam6 = "0";
                }
                c355590Dq6LIZ.LIZJ(MapsKt__MapsKt.mapOf(TuplesKt.to("EVENT_ORIGIN_FEATURE", "TEMAI"), TuplesKt.to("EVENT_PAGE_TECHNOLOGY", "YATA_Android"), TuplesKt.to("btm", this.LIZ.LIZJ.LIZIZ.LIZ), TuplesKt.to("page_name", "submit_orders"), TuplesKt.to("log_id", this.LIZ.LIZJ.LIZ.getSessionID()), TuplesKt.to("page_scene", ProfileManager.VERSION), TuplesKt.to("params_for_special", "tppp"), TuplesKt.to("new_source_type", queryParam6), TuplesKt.to("area_type", str), TuplesKt.to("page_type", "half_screen"), TuplesKt.to("product_id", str2), TuplesKt.to("shop_id", queryParam4), TuplesKt.to("sku_id", queryParam3), TuplesKt.to("eztf_source_page", obj), TuplesKt.to("gecko_channel_version", Long.valueOf(jLIZ)), TuplesKt.to("scene_type", queryParam2), TuplesKt.to("arch_opt", 1)));
                this.LIZ.LIZLLL.LIZ().LIZ("trade_checkpoint", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("type", TradeCheckPoint$Node.ENTER_PAGE.getRawValue())));
                this.LIZ.LIZLLL.LIZ().LIZ("trade_checkpoint", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("type", TradeCheckPoint$Node.RENDER_REQUEST_START.getRawValue()), TuplesKt.to("desc", this.LIZJ)));
                ((InterfaceC355890Dqa) this.LIZ.LIZ).LIZIZ().LIZ(new InterfaceC356900DsD(this) { // from class: X.0Dp4
                    public final /* synthetic */ C354940Dp3<InterfaceC355000Dp9, C355810DqS> LIZ;

                    {
                        this.LIZ = this;
                    }

                    @Override // X.InterfaceC356900DsD
                    public final void onChanged(Object obj2) {
                        C354960Dp5 c354960Dp5 = (C354960Dp5) obj2;
                        if (c354960Dp5 != null) {
                            C354940Dp3<InterfaceC355000Dp9, C355810DqS> c354940Dp3 = this.LIZ;
                            ((InterfaceC355000Dp9) c354940Dp3.LIZ.LIZ).LJIILJJIL(PageStartupStatus.PAGE_ERROR);
                            if (c354960Dp5.LIZ) {
                                C355590Dq6 c355590Dq6LIZ2 = c354940Dp3.LIZ.LIZLLL.LIZ();
                                Pair[] pairArr = new Pair[6];
                                pairArr[0] = TuplesKt.to("type", TradeCheckPoint$Node.ERROR_PAGE_SHOW.getRawValue());
                                String str3 = c354960Dp5.LIZLLL;
                                String str4 = "";
                                if (str3 == null) {
                                    str3 = "";
                                }
                                pairArr[1] = TuplesKt.to(MiPushMessage.KEY_TITLE, str3);
                                String str5 = c354960Dp5.LJ;
                                if (str5 == null) {
                                    str5 = "";
                                }
                                pairArr[2] = TuplesKt.to("desc", str5);
                                String str6 = c354960Dp5.LIZJ;
                                if (str6 == null) {
                                    str6 = "";
                                }
                                pairArr[3] = TuplesKt.to("icon", str6);
                                String str7 = c354960Dp5.LJFF;
                                if (str7 == null) {
                                    str7 = "";
                                }
                                pairArr[4] = TuplesKt.to("button_name", str7);
                                String str8 = c354960Dp5.LJI;
                                if (str8 != null) {
                                    str4 = str8;
                                }
                                pairArr[5] = TuplesKt.to("button_action", str4);
                                c355590Dq6LIZ2.LIZ("trade_checkpoint", MapsKt__MapsKt.mapOf(pairArr));
                            }
                        }
                    }
                });
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(containerContext);
                Intrinsics.checkNotNullParameter(containerContext, "containerContext");
                this.LIZIZ = "PageLifecycleTrackModule";
                this.LIZJ = "/order/component/confirmOrder/";
                this.LIZLLL = "/order/component/confirmOrderEdit/";
                this.LJ = new Stack<>();
                this.LJI = PageAvailability.FAILED;
            }

            @Override // X.AbstractC356710Dru
            public final void LIZJ(C356100Dqv response) {
                Intrinsics.checkNotNullParameter(response, "response");
                this.LJI = PageAvailability.FAILED;
                LJIL();
                this.LIZ.LIZLLL.LIZ().LIZ("trade_checkpoint", MapsKt__MapsKt.mapOf(TuplesKt.to("type", TradeCheckPoint$Node.RENDER_REQUEST_FAILED.getRawValue()), TuplesKt.to("desc", this.LIZJ)));
            }

            @Override // X.AbstractC356710Dru
            public final void LJFF(C358600Dux model) {
                Intrinsics.checkNotNullParameter(model, "model");
                C355590Dq6 c355590Dq6LIZ = this.LIZ.LIZLLL.LIZ();
                Pair[] pairArr = new Pair[3];
                pairArr[0] = TuplesKt.to("type", TradeCheckPoint$Node.EDIT_REQUEST_START.getRawValue());
                pairArr[1] = TuplesKt.to("desc", this.LIZLLL);
                String str = model.LIZJ;
                if (str == null) {
                    str = "";
                }
                pairArr[2] = TuplesKt.to("trigger_origin", str);
                c355590Dq6LIZ.LIZ("trade_checkpoint", MapsKt__MapsKt.mapOf(pairArr));
            }

            @Override // X.AbstractC356710Dru
            public final void LIZLLL(C355940Dqf response) {
                Object obj;
                Map<String, ? extends Object> mapEmptyMap;
                Map<String, ? extends Object> mutableMap;
                PageAvailability pageAvailability;
                SkuBuyPageInfo skuBuyPageInfo;
                String recommendInfo;
                String strTakeIfNotEmpty;
                String str;
                JSONObject jSONObjectLJIJI;
                InterfaceC349760Dgh interfaceC349760Dgh;
                Map<String, Object> global;
                Intrinsics.checkNotNullParameter(response, "response");
                DownLinkData downLinkDataLJ = response.LIZ.LJ();
                Map<String, Object> mapEmptyMap2 = null;
                if (downLinkDataLJ != null && (global = downLinkDataLJ.getGlobal()) != null) {
                    obj = global.get("tracker_common_params");
                } else {
                    obj = null;
                }
                if (!(obj instanceof Map) || (mapEmptyMap = (Map) obj) == null) {
                    mapEmptyMap = MapsKt__MapsKt.emptyMap();
                }
                C0D14 schemaModel = this.LIZ.LIZJ.LIZ.getSchemaModel();
                if ((schemaModel instanceof InterfaceC349760Dgh) && (interfaceC349760Dgh = (InterfaceC349760Dgh) schemaModel) != null) {
                    mapEmptyMap2 = interfaceC349760Dgh.getSkuLogData();
                }
                if ((!TypeIntrinsics.isMutableMap(mapEmptyMap2) || mapEmptyMap2 == null) && (mapEmptyMap2 = MapsKt__MapsKt.emptyMap()) == null) {
                    mutableMap = mapEmptyMap;
                } else {
                    mutableMap = MapsKt__MapsKt.toMutableMap(mapEmptyMap2);
                    if (!TypeIntrinsics.isMutableMap(mutableMap) || mutableMap == null) {
                        mutableMap = new LinkedHashMap<>();
                    }
                    LJIJJLI(mutableMap, mapEmptyMap2, mapEmptyMap);
                    PageInfo pageInfo = this.LIZ.LIZJ.LIZ;
                    if ((pageInfo instanceof SkuBuyPageInfo) && (skuBuyPageInfo = (SkuBuyPageInfo) pageInfo) != null && (recommendInfo = skuBuyPageInfo.getRecommendInfo()) != null && (strTakeIfNotEmpty = StringUtilsKt.takeIfNotEmpty(recommendInfo)) != null) {
                        mutableMap.put("recommend_info", strTakeIfNotEmpty);
                        Object obj2 = mutableMap.get("entrance_info");
                        if ((obj2 instanceof String) && (str = (String) obj2) != null && (jSONObjectLJIJI = C337620D5h.LJIJI(str)) != null) {
                            KtSafeMethodExtensionKt.safePut(jSONObjectLJIJI, "recommend_info", strTakeIfNotEmpty);
                            mutableMap.put("entrance_info", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLJIJI));
                        }
                    }
                }
                this.LIZ.LIZLLL.LIZ().LIZJ(mutableMap);
                if (ExtensionsKt.getBoolean(mapEmptyMap, "all_forbidden", false)) {
                    pageAvailability = PageAvailability.ALL_FOR_FORBIDDEN;
                } else {
                    pageAvailability = PageAvailability.SUCCESS;
                }
                this.LJI = pageAvailability;
                LJIL();
                this.LIZ.LIZLLL.LIZ().LIZ("trade_checkpoint", MapsKt__MapsKt.mapOf(TuplesKt.to("type", TradeCheckPoint$Node.RENDER_REQUEST_SUCCESS.getRawValue()), TuplesKt.to("desc", this.LIZJ)));
                ((InterfaceC355000Dp9) this.LIZ.LIZ).LJIILJJIL(PageStartupStatus.RENDERING);
            }

            @Override // X.AbstractC356710Dru
            public final void LJIILIIL(InterfaceC354600DoV interfaceC354600DoV, Map<String, ? extends View> containerMap) {
                Intrinsics.checkNotNullParameter(containerMap, "containerMap");
                this.LJ.pop();
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.AbstractC356710Dru
            public final void LJIILL(InterfaceC354600DoV interfaceC354600DoV, Map<String, ? extends View> containerMap) {
                Map<String, Object> mapLIZIZ;
                Intrinsics.checkNotNullParameter(containerMap, "containerMap");
                Object obj = null;
                if (interfaceC354600DoV != null && (mapLIZIZ = interfaceC354600DoV.LIZIZ()) != null) {
                    obj = mapLIZIZ.get("popup_code");
                }
                if ((obj instanceof String) && obj != null) {
                    this.LJ.push(obj);
                }
            }

            @Override // X.AbstractC356710Dru
            public final void LJIIL(int i, int i2) {
                if ((i > 0 || i2 > 0) && !this.LJFF) {
                    this.LIZ.LIZLLL.LIZ().LIZ("order_submit_slide", MapsKt__MapsKt.emptyMap());
                    this.LIZ.LIZLLL.LIZ().LIZJ(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("open_status", "slide")));
                    this.LJFF = true;
                }
            }

            @Override // X.AbstractC356710Dru
            public final void LJ(C358600Dux model, C356100Dqv response) {
                Intrinsics.checkNotNullParameter(model, "model");
                Intrinsics.checkNotNullParameter(response, "response");
                C355590Dq6 c355590Dq6LIZ = this.LIZ.LIZLLL.LIZ();
                Pair[] pairArr = new Pair[3];
                pairArr[0] = TuplesKt.to("type", TradeCheckPoint$Node.EDIT_REQUEST_FAILED.getRawValue());
                pairArr[1] = TuplesKt.to("desc", this.LIZJ);
                String str = model.LIZJ;
                if (str == null) {
                    str = "";
                }
                pairArr[2] = TuplesKt.to("trigger_origin", str);
                c355590Dq6LIZ.LIZ("trade_checkpoint", MapsKt__MapsKt.mapOf(pairArr));
            }

            @Override // X.AbstractC356710Dru
            public final void LJI(C358600Dux model, C355940Dqf response) {
                Map<String, ? extends Object> mapEmptyMap;
                Map<String, Object> global;
                Intrinsics.checkNotNullParameter(model, "model");
                Intrinsics.checkNotNullParameter(response, "response");
                DownLinkData downLinkDataLJ = response.LIZ.LJ();
                Object obj = null;
                if (downLinkDataLJ != null && (global = downLinkDataLJ.getGlobal()) != null) {
                    obj = global.get("tracker_common_params");
                }
                if (!(obj instanceof Map) || (mapEmptyMap = (Map) obj) == null) {
                    mapEmptyMap = MapsKt__MapsKt.emptyMap();
                }
                this.LIZ.LIZLLL.LIZ().LIZJ(mapEmptyMap);
                C355590Dq6 c355590Dq6LIZ = this.LIZ.LIZLLL.LIZ();
                Pair[] pairArr = new Pair[3];
                pairArr[0] = TuplesKt.to("type", TradeCheckPoint$Node.EDIT_REQUEST_SUCCESS.getRawValue());
                pairArr[1] = TuplesKt.to("desc", this.LIZJ);
                String str = model.LIZJ;
                if (str == null) {
                    str = "";
                }
                pairArr[2] = TuplesKt.to("trigger_origin", str);
                c355590Dq6LIZ.LIZ("trade_checkpoint", MapsKt__MapsKt.mapOf(pairArr));
            }

            public static void LJIJJLI(Map map, Map map2, Map map3) {
                for (Map.Entry entry : map3.entrySet()) {
                    Object obj = map2.get(entry.getKey());
                    if (obj != null) {
                        if (obj instanceof Map) {
                            Object value = entry.getValue();
                            if ((value instanceof Map) && value != null) {
                                Map map4 = (Map) obj;
                                Map mutableMap = MapsKt__MapsKt.toMutableMap(map4);
                                Object value2 = entry.getValue();
                                Intrinsics.checkNotNull(value2, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any>");
                                LJIJJLI(mutableMap, map4, (Map) value2);
                                map.put(entry.getKey(), mutableMap);
                            } else {
                                map.put(entry.getKey(), entry.getValue());
                            }
                        } else if (obj instanceof List) {
                            List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) obj);
                            Object value3 = entry.getValue();
                            if ((value3 instanceof List) && value3 != null) {
                                Object value4 = entry.getValue();
                                Intrinsics.checkNotNull(value4, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
                                int i = 0;
                                for (Object obj2 : (List) value4) {
                                    int i2 = i + 1;
                                    if (i < 0) {
                                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                                    }
                                    List list = (List) obj;
                                    if (list.size() > i) {
                                        if ((obj2 instanceof Map) && obj2 != null) {
                                            Object orNull = CollectionsKt___CollectionsKt.getOrNull(list, i);
                                            if ((orNull instanceof Map) && orNull != null) {
                                                Map map5 = (Map) orNull;
                                                Map mutableMap2 = MapsKt__MapsKt.toMutableMap(map5);
                                                LJIJJLI(mutableMap2, map5, (Map) obj2);
                                                mutableList.set(i, mutableMap2);
                                            } else {
                                                mutableList.set(i, obj2);
                                            }
                                        } else {
                                            mutableList.set(i, obj2);
                                        }
                                    } else {
                                        mutableList.add(obj2);
                                    }
                                    i = i2;
                                }
                                map.put(entry.getKey(), mutableList);
                            } else {
                                map.put(entry.getKey(), entry.getValue());
                            }
                        } else {
                            map.put(entry.getKey(), entry.getValue());
                        }
                    } else {
                        map.put(entry.getKey(), entry.getValue());
                    }
                }
            }
        });
        arrayList.add(new AbstractC356710Dru<STATE, PROPS>(containerContext) { // from class: X.0DpV
            public final C355550Dq2<STATE, PROPS> LIZIZ;
            public final String LIZJ;

            @Override // X.AbstractC356710Dru
            public final String LJII() {
                return this.LIZJ;
            }

            @Override // X.AbstractC356710Dru
            public final void LJIJ() {
                this.LIZIZ.LIZLLL.LJFF().LIZ("ecom.sku.show", MapsKt__MapsKt.mapOf(TuplesKt.to("stage", "will_show"), TuplesKt.to("sku_session_id", ((InterfaceC356520Drb) this.LIZIZ.LIZJ).LIZ())));
            }

            @Override // X.AbstractC356710Dru
            public final void LJIJJ() {
                this.LIZIZ.LIZLLL.LJFF().LIZ("ecom.sku.dismiss", MapsKt__MapsKt.mapOf(TuplesKt.to("sku_session_id", ((InterfaceC356520Drb) this.LIZIZ.LIZJ).LIZ()), TuplesKt.to("stage", "will_dismiss"), TuplesKt.to("close_type", ((InterfaceC355000Dp9) this.LIZIZ.LIZ).getCloseMethod())));
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(containerContext);
                Intrinsics.checkNotNullParameter(containerContext, "containerContext");
                this.LIZIZ = containerContext;
                this.LIZJ = "PageExposeModule";
            }
        });
        arrayList.add(new ElevatorGuideModule(containerContext));
        arrayList.add(new PopupAdjustModule(containerContext));
        arrayList.add(new TopBannerModule(containerContext));
        arrayList.add(new C355140DpN(containerContext));
        arrayList.add(new C355200DpT(containerContext));
        arrayList.add(new C355300Dpd(containerContext));
        arrayList.add(new C355250DpY(containerContext));
        arrayList.add(new C355150DpO(containerContext));
        arrayList.add(new C355160DpP(containerContext));
        arrayList.add(new AbstractC356710Dru<STATE, PROPS>(containerContext) { // from class: X.0DpU
            public final String LIZIZ;

            @Override // X.AbstractC356710Dru
            public final void LJIJJ() {
                C355360Dpj.LIZJ = null;
            }

            @Override // X.AbstractC356710Dru
            public final String LJII() {
                return this.LIZIZ;
            }

            @Override // X.AbstractC356710Dru
            public final void LJIJ() {
                C355290Dpc c355290Dpc;
                AbstractC356380DrN abstractC356380DrN = this.LIZ.LJ.LJI.get(WidgetName.BODY.getValue());
                if ((abstractC356380DrN instanceof C355290Dpc) && (c355290Dpc = (C355290Dpc) abstractC356380DrN) != null) {
                    final ALambdaS891S0100000_7 aLambdaS891S0100000_7 = new ALambdaS891S0100000_7(this, (C355210DpU<InterfaceC354840Dot, C355810DqS>) 67);
                    c355290Dpc.LIZIZ.addOnItemTouchListener(new RecyclerView.OnItemTouchListener() { // from class: X.0DqJ
                        @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
                        public void onRequestDisallowInterceptTouchEvent(boolean z) {
                        }

                        @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
                        public void onTouchEvent(RecyclerView rv, MotionEvent e) {
                            Intrinsics.checkNotNullParameter(rv, "rv");
                            Intrinsics.checkNotNullParameter(e, "e");
                        }

                        @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
                        public final boolean onInterceptTouchEvent(RecyclerView rv, MotionEvent e) {
                            Intrinsics.checkNotNullParameter(rv, "rv");
                            Intrinsics.checkNotNullParameter(e, "e");
                            return aLambdaS891S0100000_7.invoke(e).booleanValue();
                        }
                    });
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(containerContext);
                Intrinsics.checkNotNullParameter(containerContext, "containerContext");
                this.LIZIZ = "InputFocusModule";
            }

            @Override // X.AbstractC356710Dru
            public final void LJIIL(int i, int i2) {
                Integer numLIZ;
                if (C355360Dpj.LIZIZ && Math.abs(i2) > 0 && (numLIZ = C355360Dpj.LIZ()) != null) {
                    int iIntValue = numLIZ.intValue();
                    Function1<? super Integer, Unit> function1 = C355360Dpj.LIZJ;
                    if (function1 != null) {
                        function1.invoke(Integer.valueOf(iIntValue));
                    }
                }
                C355360Dpj.LIZIZ = false;
                if (Math.abs(i2) > 0) {
                    this.LIZ.LIZLLL.LIZIZ().LIZIZ(true);
                }
            }
        });
        arrayList.add(new AbstractC356710Dru<STATE, PROPS>(containerContext) { // from class: X.0DpE
            public final String LIZIZ;
            public boolean LIZJ;
            public final int LIZLLL;

            @Override // X.AbstractC356710Dru
            public final String LJII() {
                return this.LIZIZ;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(containerContext);
                Intrinsics.checkNotNullParameter(containerContext, "containerContext");
                this.LIZIZ = "HeaderCeilingModule";
                this.LIZLLL = 40;
            }

            public final void LJIJJLI(final boolean z) {
                C355290Dpc c355290Dpc;
                RecyclerView recyclerView;
                Map map;
                String str;
                String str2;
                InterfaceC354600DoV interfaceC354600DoVLIZ;
                String strLIZ;
                String str3;
                Object objLIZIZ = this.LIZ.LIZLLL.LIZJ().LIZIZ("header_ceiling");
                if ((objLIZIZ instanceof Map) && (map = (Map) objLIZIZ) != null) {
                    Object obj = map.get("target_component_name");
                    if ((obj instanceof String) && (str = (String) obj) != null) {
                        Object obj2 = map.get("target_yata_key");
                        if ((obj2 instanceof String) && (str2 = (String) obj2) != null && (interfaceC354600DoVLIZ = TargetViewFinder.LIZ(this.LIZ.LIZLLL.LIZJ(), str, str2)) != null && (strLIZ = interfaceC354600DoVLIZ.LIZ()) != null) {
                            InterfaceC355370Dpk interfaceC355370DpkLIZJ = this.LIZ.LIZLLL.LIZJ();
                            if (z) {
                                str3 = "exchangeToCeiling";
                            } else {
                                str3 = "exchangToNoCeiling";
                            }
                            interfaceC355370DpkLIZJ.LJII(null, strLIZ, str3, null, "calcVisibility");
                            return;
                        }
                        return;
                    }
                    return;
                }
                AbstractC356380DrN abstractC356380DrN = this.LIZ.LJ.LJI.get(WidgetName.BODY.getValue());
                if (!(abstractC356380DrN instanceof C355290Dpc) || (c355290Dpc = (C355290Dpc) abstractC356380DrN) == null || (recyclerView = c355290Dpc.LIZIZ) == null) {
                    return;
                }
                TimonTransmit.android_view_View_post(recyclerView, new Runnable(this) { // from class: X.0Dpw
                    public CallbackRunnable _d_p;
                    public final /* synthetic */ C355050DpE<STATE, PROPS> a;

                    {
                        this.a = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        C355770DqO c355770DqO;
                        C355770DqO c355770DqO2;
                        AbstractC356380DrN abstractC356380DrN2 = this.a.LIZ.LJ.LJI.get(WidgetName.HEADER_CEILING.getValue());
                        if ((abstractC356380DrN2 instanceof C355770DqO) && (c355770DqO2 = (C355770DqO) abstractC356380DrN2) != null) {
                            c355770DqO2.LIZIZ(new C356480DrX(z));
                        }
                        AbstractC356380DrN abstractC356380DrN3 = this.a.LIZ.LJ.LJI.get(WidgetName.HEADER.getValue());
                        if ((abstractC356380DrN3 instanceof C355770DqO) && (c355770DqO = (C355770DqO) abstractC356380DrN3) != null) {
                            c355770DqO.LIZIZ(new C356480DrX(!z));
                        }
                    }
                });
            }

            @Override // X.AbstractC356710Dru
            public final C355820DqT LJIIIZ(String nodeKey, Map<String, ? extends Object> map) {
                Object obj;
                Intrinsics.checkNotNullParameter(nodeKey, "nodeKey");
                Object objLIZIZ = this.LIZ.LIZLLL.LIZJ().LIZIZ("header_ceiling");
                Object obj2 = null;
                if ((objLIZIZ instanceof Map) && objLIZIZ != null) {
                    if (map != null) {
                        obj = map.get("is_ceiling_node");
                    } else {
                        obj = null;
                    }
                    if (obj instanceof Boolean) {
                        obj2 = obj;
                    }
                    Boolean bool = Boolean.TRUE;
                    if (Intrinsics.areEqual(obj2, bool)) {
                        return new C355820DqT(true, MapsKt__MapsKt.mapOf(TuplesKt.to("is_ceiling_opt", bool), TuplesKt.to("is_ceiling", Boolean.valueOf(this.LIZJ))));
                    }
                }
                return new C355820DqT();
            }

            @Override // X.AbstractC356710Dru
            public final void LJIIL(int i, int i2) {
                C355290Dpc c355290Dpc;
                int i3;
                boolean z;
                int top;
                AbstractC356380DrN abstractC356380DrN = this.LIZ.LJ.LJI.get(WidgetName.BODY.getValue());
                if (abstractC356380DrN instanceof C355290Dpc) {
                    c355290Dpc = (C355290Dpc) abstractC356380DrN;
                } else {
                    c355290Dpc = null;
                }
                if (c355290Dpc != null) {
                    if (c355290Dpc.LIZJ.findFirstVisibleItemPosition() == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    View viewFindViewByPosition = c355290Dpc.LIZJ.findViewByPosition(0);
                    if (viewFindViewByPosition != null) {
                        top = viewFindViewByPosition.getTop();
                    } else {
                        top = 0;
                    }
                    if (z) {
                        i3 = -top;
                    } else {
                        i3 = UserPublishActiveness.INVALID_VALUE;
                    }
                } else {
                    i3 = 0;
                }
                int iLIZIZ = C357840Dtj.LIZIZ(8);
                if (!this.LIZJ) {
                    if (i3 > iLIZIZ) {
                        this.LIZJ = true;
                        LJIJJLI(true);
                        if (c355290Dpc != null) {
                            c355290Dpc.LIZLLL.a = this.LIZLLL;
                        }
                        this.LIZ.LIZLLL.LIZ().LIZJ(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("is_ceiling", Boolean.valueOf(this.LIZJ))));
                        return;
                    }
                    return;
                }
                if (i3 >= iLIZIZ) {
                    return;
                }
                this.LIZJ = false;
                LJIJJLI(false);
                if (c355290Dpc != null) {
                    c355290Dpc.LIZLLL.a = 0;
                }
                this.LIZ.LIZLLL.LIZ().LIZJ(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("is_ceiling", Boolean.valueOf(this.LIZJ))));
            }
        });
        arrayList.add(new CloseSizeAssistantModule(containerContext));
        arrayList.add(new C355170DpQ(containerContext));
        arrayList.add(new C355180DpR(containerContext));
        arrayList.add(new AbstractC356710Dru<STATE, PROPS>(containerContext) { // from class: X.0Dpl
            public final String LIZIZ;
            public final Map<String, Boolean> LIZJ;
            public long LIZLLL;

            @Override // X.AbstractC356710Dru
            public final void LIZLLL(C355940Dqf response) {
                Intrinsics.checkNotNullParameter(response, "response");
            }

            @Override // X.AbstractC356710Dru
            public final String LJII() {
                return this.LIZIZ;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(containerContext);
                Intrinsics.checkNotNullParameter(containerContext, "containerContext");
                this.LIZIZ = "UplinkInterceptorModule";
                this.LIZJ = new LinkedHashMap();
            }

            /* JADX WARN: Removed duplicated region for block: B:33:0x00a1  */
            @Override // X.AbstractC356710Dru
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final X.C356950DsI LJIIJJI(X.C356170Dr2 r9) {
                /*
                    r8 = this;
                    java.lang.String r0 = "triggerInfo"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
                    java.util.Map<java.lang.String, java.lang.Object> r0 = r9.LIZIZ
                    r2 = 0
                    if (r0 == 0) goto L1c
                    java.util.Set r1 = r0.keySet()
                    java.lang.String r0 = "slc_exposure_ratio"
                    boolean r0 = r1.contains(r0)
                    if (r0 == 0) goto L1c
                    X.0DsI r0 = new X.0DsI
                    r0.<init>(r2)
                    return r0
                L1c:
                    X.0DsI r6 = new X.0DsI
                    X.0Dq2<STATE extends X.0Dot, PROPS extends X.0DqS> r0 = r8.LIZ
                    STATE extends X.0Dot r0 = r0.LIZ
                    X.0Dqb r0 = (X.InterfaceC355900Dqb) r0
                    X.0Dr0 r2 = r0.LJIIJ()
                    if (r2 == 0) goto La1
                    java.util.List<X.0DrH> r0 = r2.LIZ
                    java.util.Iterator r4 = r0.iterator()
                    r3 = 0
                L31:
                    boolean r0 = r4.hasNext()
                    if (r0 == 0) goto L49
                    java.lang.Object r0 = r4.next()
                    X.0DrH r0 = (X.C356320DrH) r0
                    java.lang.String r1 = r0.LIZIZ
                    java.lang.String r0 = r9.LIZ
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                    if (r0 == 0) goto L31
                    r3 = 1
                    goto L31
                L49:
                    if (r3 != 0) goto La1
                    java.util.Map<java.lang.String, java.lang.Boolean> r0 = r8.LIZJ
                    java.util.LinkedHashMap r0 = (java.util.LinkedHashMap) r0
                    java.util.Set r0 = r0.entrySet()
                    java.util.Iterator r1 = r0.iterator()
                L57:
                    boolean r0 = r1.hasNext()
                    java.lang.String r5 = ""
                    if (r0 == 0) goto L9f
                    java.lang.Object r0 = r1.next()
                    java.util.Map$Entry r0 = (java.util.Map.Entry) r0
                    java.lang.Object r7 = r0.getKey()
                    java.lang.String r7 = (java.lang.String) r7
                    java.lang.Object r0 = r0.getValue()
                    java.lang.Boolean r0 = (java.lang.Boolean) r0
                    boolean r0 = r0.booleanValue()
                    if (r0 == 0) goto L57
                L77:
                    int r0 = r7.length()
                    if (r0 <= 0) goto L9d
                    r4 = 1
                L7e:
                    java.util.List<X.0DrH> r0 = r2.LIZIZ
                    java.util.Iterator r3 = r0.iterator()
                L84:
                    boolean r0 = r3.hasNext()
                    if (r0 == 0) goto La3
                    java.lang.Object r2 = r3.next()
                    X.0DrH r2 = (X.C356320DrH) r2
                    java.lang.String r1 = r2.LIZIZ
                    java.lang.String r0 = r9.LIZ
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                    if (r0 == 0) goto L84
                    java.lang.String r5 = r2.LIZ
                    goto L84
                L9d:
                    r4 = 0
                    goto L7e
                L9f:
                    r7 = r5
                    goto L77
                La1:
                    r2 = 1
                    goto Lac
                La3:
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r7)
                    if (r0 != 0) goto Lb2
                    if (r4 == 0) goto Lb2
                    r2 = 0
                Lac:
                    r0 = r2 ^ 1
                    r6.<init>(r0)
                    return r6
                Lb2:
                    r2 = 1
                    int r0 = r5.length()
                    if (r0 <= 0) goto Lac
                    java.util.Map<java.lang.String, java.lang.Boolean> r1 = r8.LIZJ
                    java.lang.Boolean r0 = java.lang.Boolean.TRUE
                    r1.put(r5, r0)
                    goto Lac
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C355380Dpl.LJIIJJI(X.0Dr2):X.0DsI");
            }

            /* JADX WARN: Code restructure failed: missing block: B:34:0x009d, code lost:
            
                r9 = true;
             */
            /* JADX WARN: Code restructure failed: missing block: B:35:0x009e, code lost:
            
                if (r8 == false) goto L52;
             */
            /* JADX WARN: Code restructure failed: missing block: B:36:0x00a0, code lost:
            
                r0 = ((X.InterfaceC355900Dqb) r10.LIZ.LIZ).LJIIJ();
             */
            /* JADX WARN: Code restructure failed: missing block: B:37:0x00aa, code lost:
            
                if (r0 == null) goto L40;
             */
            /* JADX WARN: Code restructure failed: missing block: B:38:0x00ac, code lost:
            
                r0 = r0.LIZIZ;
             */
            /* JADX WARN: Code restructure failed: missing block: B:39:0x00ae, code lost:
            
                if (r0 != null) goto L41;
             */
            /* JADX WARN: Code restructure failed: missing block: B:40:0x00b0, code lost:
            
                r0 = kotlin.collections.CollectionsKt__CollectionsKt.emptyList();
             */
            /* JADX WARN: Code restructure failed: missing block: B:41:0x00b4, code lost:
            
                r4 = r0.iterator();
                r3 = "";
             */
            /* JADX WARN: Code restructure failed: missing block: B:43:0x00be, code lost:
            
                if (r4.hasNext() == false) goto L66;
             */
            /* JADX WARN: Code restructure failed: missing block: B:44:0x00c0, code lost:
            
                r2 = r4.next();
             */
            /* JADX WARN: Code restructure failed: missing block: B:45:0x00ce, code lost:
            
                if (kotlin.jvm.internal.Intrinsics.areEqual(r2.LIZIZ, r11.LIZ) == false) goto L69;
             */
            /* JADX WARN: Code restructure failed: missing block: B:46:0x00d0, code lost:
            
                r3 = r2.LIZ;
             */
            /* JADX WARN: Code restructure failed: missing block: B:51:0x00de, code lost:
            
                r10.LIZJ.put(r3, java.lang.Boolean.FALSE);
             */
            /* JADX WARN: Code restructure failed: missing block: B:52:0x00e5, code lost:
            
                if (r5 == false) goto L58;
             */
            /* JADX WARN: Code restructure failed: missing block: B:53:0x00e7, code lost:
            
                if (r8 == false) goto L58;
             */
            /* JADX WARN: Code restructure failed: missing block: B:54:0x00e9, code lost:
            
                if (r7 != false) goto L58;
             */
            /* JADX WARN: Code restructure failed: missing block: B:55:0x00eb, code lost:
            
                r1 = ((X.InterfaceC355900Dqb) r10.LIZ.LIZ).LJII();
             */
            /* JADX WARN: Code restructure failed: missing block: B:56:0x00f5, code lost:
            
                if (r1 == null) goto L58;
             */
            /* JADX WARN: Code restructure failed: missing block: B:57:0x00f7, code lost:
            
                r10.LIZ.LIZLLL.LIZJ().LJIIIIZZ(r1.LIZ, com.bytedance.android.shopping.abscontainer.arch.core.data.RefreshProtocolSource.UPDATE, new X.C356430DrS("biz_rollback", r11.LIZLLL));
             */
            @Override // X.AbstractC356710Dru
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final X.C356950DsI LJIIJ(X.C355960Dqh r11) {
                /*
                    Method dump skipped, instructions count: 279
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C355380Dpl.LJIIJ(X.0Dqh):X.0DsI");
            }
        });
        arrayList.add(new PerformanceModule(containerContext));
        return new C356660Drp<>(MapsKt__MapsKt.emptyMap(), arrayList);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r12v5, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r12v6, types: [java.util.ArrayList] */
    @Override // com.bytedance.android.shopping.abscontainer.arch.platform.container.PlatformPanelContainer, X.InterfaceC356610Drk
    public C355230DpW initCustomProps(PageInfo pageInfo) {
        int iIntValue;
        float fFloatValue;
        C351370DjI c351370DjI;
        SlcGeckoChannelPreloadInfo slcGeckoChannelPreloadInfo;
        Map<String, List<C351380DjJ>> mapLIZJ;
        List list;
        List<C351380DjJ> list2;
        Object objCreateFailure;
        Map map;
        ?? EmptyList;
        List<SlcTemplatePreloadInfo> list3;
        Float floatOrNull;
        Integer intOrNull;
        Intrinsics.checkNotNullParameter(pageInfo, "pageInfo");
        C356440DrT c356440DrT = new C356440DrT(pageInfo.getSchemaModel().getQueryParam("source_btm_token"));
        String queryParam = pageInfo.getSchemaModel().getQueryParam("height_percent");
        if (queryParam != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(queryParam)) != null) {
            iIntValue = intOrNull.intValue();
        } else {
            iIntValue = 73;
        }
        float f = iIntValue / 100.0f;
        String queryParam2 = pageInfo.getSchemaModel().getQueryParam("mask_alpha");
        if (queryParam2 != null && (floatOrNull = StringsKt__StringNumberConversionsJVMKt.toFloatOrNull(queryParam2)) != null) {
            fFloatValue = floatOrNull.floatValue();
        } else {
            fFloatValue = 0.5f;
        }
        C356300DrF c356300DrF = new C356300DrF(f, Float.valueOf(fFloatValue));
        C356330DrI c356330DrI = new C356330DrI(ECSettingKeys.getIESEC_BUY_NOW_CONFIG().getExtendFields());
        C356000Dql c356000DqlLIZ = C351960DkF.LIZ();
        if (BuyNowPerformanceOpt.LJIIIZ()) {
            c351370DjI = new C351370DjI("performance_opt_ultimate_buynow", "ultimate_buynow");
        } else {
            c351370DjI = new C351370DjI("ultimate_buynow", "ultimate_buynow");
        }
        C351360DjH buy_now_slice_template_preload = ECSettingKeys.getBUY_NOW_SLICE_TEMPLATE_PRELOAD();
        if (buy_now_slice_template_preload.LIZIZ()) {
            Map<String, List<C351380DjJ>> mapLIZJ2 = buy_now_slice_template_preload.LIZJ();
            if ((mapLIZJ2 != null && (list2 = mapLIZJ2.get(c351370DjI.LIZ)) != null) || ((mapLIZJ = buy_now_slice_template_preload.LIZJ()) != null && (list2 = mapLIZJ.get(c351370DjI.LIZIZ)) != null)) {
                ArrayList arrayList = new ArrayList();
                for (C351380DjJ c351380DjJ : list2) {
                    int iLIZIZ = c351380DjJ.LIZIZ();
                    Map<String, List<SlcTemplatePreloadInfo>> mapLIZ = buy_now_slice_template_preload.LIZ();
                    if (mapLIZ != null && (list3 = mapLIZ.get(c351380DjJ.LIZ())) != null) {
                        EmptyList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list3, 10));
                        for (SlcTemplatePreloadInfo slcTemplatePreloadInfo : list3) {
                            EmptyList.add(new SlcTemplatePreloadInfo(slcTemplatePreloadInfo.getName(), slcTemplatePreloadInfo.getUrl(), slcTemplatePreloadInfo.getNum() * iLIZIZ));
                        }
                    } else {
                        EmptyList = CollectionsKt__CollectionsKt.emptyList();
                    }
                    CollectionsKt__MutableCollectionsKt.addAll(arrayList, (Iterable) EmptyList);
                }
                list = CollectionsKt___CollectionsKt.toList(arrayList);
            } else {
                list = null;
            }
            String buy_now_slice_fields_preload = ECSettingKeys.getBUY_NOW_SLICE_FIELDS_PRELOAD();
            if (buy_now_slice_fields_preload != null) {
                try {
                    new StringBuilder();
                    objCreateFailure = ((C351350DjG) GsonHelper.get().fromJson(O.C("{\"map\":", buy_now_slice_fields_preload, "}"), C351350DjG.class)).LIZ();
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.sh.skubuy.pla.h.PlatformSkuBuySliceHelper", "gprei", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (Result.m1872isFailureimpl(objCreateFailure)) {
                    objCreateFailure = null;
                }
                map = (Map) objCreateFailure;
            } else {
                map = null;
            }
            slcGeckoChannelPreloadInfo = new SlcGeckoChannelPreloadInfo(list, map, BuyNowPerformanceOpt.LJI());
        } else {
            slcGeckoChannelPreloadInfo = new SlcGeckoChannelPreloadInfo(null, null, false);
        }
        C356050Dqq c356050Dqq = new C356050Dqq(c356000DqlLIZ, new C356420DrR(slcGeckoChannelPreloadInfo));
        String queryParam3 = pageInfo.getSchemaModel().getQueryParam("id");
        String str = "";
        if (queryParam3 == null) {
            queryParam3 = "";
        }
        String queryParam4 = pageInfo.getSchemaModel().getQueryParam("sku_session_id");
        if (queryParam4 != null) {
            str = queryParam4;
        }
        return new C355230DpW(c356440DrT, pageInfo, c356300DrF, c356330DrI, c356050Dqq, queryParam3, str);
    }

    @Override // com.bytedance.android.shopping.abscontainer.arch.platform.container.PlatformPanelContainer, X.InterfaceC356610Drk
    public Set<AbstractC354900Doz<C355260DpZ, C355230DpW>> injectCustomEvents(final C355550Dq2<C355260DpZ, C355230DpW> containerContext) {
        Intrinsics.checkNotNullParameter(containerContext, "containerContext");
        PlatformSkuBuyRepository platformSkuBuyRepository = PlatformSkuBuyRepository.LIZ;
        return SetsKt__SetsKt.setOf((Object[]) new AbstractC354900Doz[]{new AbstractC354900Doz<STATE, PROPS>(containerContext) { // from class: X.0Dpf
            public final String LIZIZ;

            @Override // X.AbstractC354900Doz
            public final String LIZLLL() {
                return this.LIZIZ;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(containerContext);
                Intrinsics.checkNotNullParameter(containerContext, "containerContext");
                this.LIZIZ = "selfDelay";
            }

            @Override // X.AbstractC354900Doz
            public final void LJ(C354880Dox eventData) {
                Object obj;
                int iIntValue;
                Integer num;
                Intrinsics.checkNotNullParameter(eventData, "eventData");
                Map<String, Object> mapLIZ = eventData.LIZ();
                if (mapLIZ != null) {
                    obj = mapLIZ.get("duration");
                } else {
                    obj = null;
                }
                if ((obj instanceof Integer) && (num = (Integer) obj) != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = 0;
                }
                this.LIZ.LIZLLL.LJI().LIZIZ(new SelfDelayEvent$onExecute$1(iIntValue, eventData, null));
            }
        }, new C355400Dpn(containerContext), new C355030DpC(containerContext), new AbstractC354900Doz<STATE, PROPS>(containerContext) { // from class: X.0Dpi
            public final String LIZIZ;

            @Override // X.AbstractC354900Doz
            public final String LIZLLL() {
                return this.LIZIZ;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(containerContext);
                Intrinsics.checkNotNullParameter(containerContext, "containerContext");
                this.LIZIZ = "selfQuitPage";
            }

            @Override // X.AbstractC354900Doz
            public final void LJ(C354880Dox eventData) {
                String str;
                Intrinsics.checkNotNullParameter(eventData, "eventData");
                Map<String, Object> mapLIZ = eventData.LIZ();
                Object obj = null;
                if (mapLIZ != null) {
                    obj = mapLIZ.get("close_method");
                }
                if (!(obj instanceof String) || (str = (String) obj) == null) {
                    str = "";
                }
                ((InterfaceC355000Dp9) this.LIZ.LIZ).setCloseMethod(str);
                this.LIZ.LJFF.closeContainer();
                eventData.LIZIZ(new C354910Dp0(30, null, null, true, false));
            }
        }, new AbstractC354900Doz<STATE, PROPS>(containerContext) { // from class: X.0Dpp
            public final String LIZIZ;

            @Override // X.AbstractC354900Doz
            public final String LIZLLL() {
                return this.LIZIZ;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(containerContext);
                Intrinsics.checkNotNullParameter(containerContext, "containerContext");
                this.LIZIZ = "selfSetStatusBar";
            }

            @Override // X.AbstractC354900Doz
            public final void LJ(C354880Dox eventData) {
                String str;
                Intrinsics.checkNotNullParameter(eventData, "eventData");
                Map<String, Object> mapLIZ = eventData.LIZ();
                Object obj = null;
                if (mapLIZ != null) {
                    obj = mapLIZ.get("theme");
                }
                if (!(obj instanceof String) || (str = (String) obj) == null) {
                    str = "";
                }
                if (str.length() != 0) {
                    this.LIZ.LIZLLL.uiAbility().setStatusBar(str);
                }
                eventData.LIZIZ(new C354910Dp0(30, null, null, true, false));
            }
        }, new AbstractC354900Doz<STATE, PROPS>(containerContext) { // from class: X.0Dp7
            public final String LIZIZ;

            @Override // X.AbstractC354900Doz
            public final String LIZLLL() {
                return this.LIZIZ;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(containerContext);
                Intrinsics.checkNotNullParameter(containerContext, "containerContext");
                this.LIZIZ = "selfLoading";
            }

            @Override // X.AbstractC354900Doz
            public final void LJ(C354880Dox eventData) {
                boolean z;
                Boolean bool;
                Intrinsics.checkNotNullParameter(eventData, "eventData");
                Map<String, Object> mapLIZ = eventData.LIZ();
                Object obj = null;
                if (mapLIZ != null) {
                    obj = mapLIZ.get("flag");
                }
                if ((obj instanceof Boolean) && (bool = (Boolean) obj) != null && bool.booleanValue()) {
                    z = false;
                    ((InterfaceC355890Dqa) this.LIZ.LIZ).LJIIL().LIZJ(new C354970Dp6(true, false, true, true, 2));
                } else {
                    z = false;
                    ((InterfaceC355890Dqa) this.LIZ.LIZ).LJIIL().LIZJ(new C354970Dp6(false, false, false, false, 14));
                }
                eventData.LIZIZ(new C354910Dp0(30, null, null, true, z));
            }
        }, new AbstractC354900Doz<STATE, PROPS>(containerContext) { // from class: X.0Dph
            public final String LIZIZ;

            @Override // X.AbstractC354900Doz
            public final String LIZLLL() {
                return this.LIZIZ;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(containerContext);
                Intrinsics.checkNotNullParameter(containerContext, "containerContext");
                this.LIZIZ = "selfOpenDialog";
            }

            @Override // X.AbstractC354900Doz
            public final void LJ(C354880Dox eventData) {
                C355770DqO c355770DqO;
                Intrinsics.checkNotNullParameter(eventData, "eventData");
                AbstractC356380DrN abstractC356380DrN = this.LIZ.LJ.LJI.get(WidgetName.DIALOG.getValue());
                if ((abstractC356380DrN instanceof C355770DqO) && (c355770DqO = (C355770DqO) abstractC356380DrN) != null) {
                    c355770DqO.LIZIZ(new C356480DrX(true));
                }
                eventData.LIZIZ(new C354910Dp0(30, null, null, true, false));
            }
        }, new AbstractC354900Doz<STATE, PROPS>(containerContext) { // from class: X.0Dpg
            public final String LIZIZ;

            @Override // X.AbstractC354900Doz
            public final String LIZLLL() {
                return this.LIZIZ;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(containerContext);
                Intrinsics.checkNotNullParameter(containerContext, "containerContext");
                this.LIZIZ = "selfCloseDialog";
            }

            @Override // X.AbstractC354900Doz
            public final void LJ(C354880Dox eventData) {
                C355770DqO c355770DqO;
                Intrinsics.checkNotNullParameter(eventData, "eventData");
                AbstractC356380DrN abstractC356380DrN = this.LIZ.LJ.LJI.get(WidgetName.DIALOG.getValue());
                if ((abstractC356380DrN instanceof C355770DqO) && (c355770DqO = (C355770DqO) abstractC356380DrN) != null) {
                    c355770DqO.LIZIZ(new C356480DrX(false));
                }
                eventData.LIZIZ(new C354910Dp0(30, null, null, true, false));
            }
        }, new AbstractC354900Doz<STATE, PROPS>(containerContext) { // from class: X.0Doy
            public final String LIZIZ;

            @Override // X.AbstractC354900Doz
            public final String LIZLLL() {
                return this.LIZIZ;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(containerContext);
                Intrinsics.checkNotNullParameter(containerContext, "containerContext");
                this.LIZIZ = "selfTTPay";
            }

            @Override // X.AbstractC354900Doz
            public final void LJ(C354880Dox eventData) {
                Object obj;
                String str;
                Object obj2;
                Intrinsics.checkNotNullParameter(eventData, "eventData");
                Map<String, Object> mapLIZ = eventData.LIZ();
                List list = null;
                if (mapLIZ != null) {
                    obj = mapLIZ.get("tt_pay_params");
                } else {
                    obj = null;
                }
                if (obj instanceof String) {
                    str = (String) obj;
                } else {
                    str = null;
                }
                if (mapLIZ != null) {
                    obj2 = mapLIZ.get("success_code");
                } else {
                    obj2 = null;
                }
                if (obj2 instanceof List) {
                    list = (List) obj2;
                }
                Map<String, Object> mapLIZLLL = C02TR.LIZLLL(str);
                if (mapLIZLLL != null) {
                    C354710Dog.LIZIZ(this.LIZ.LJFF, mapLIZLLL, new ALambdaS583S0200000_7(list, (List<Integer>) eventData, (InterfaceC355780DqP) 5));
                } else {
                    new ALambdaS838S0100000_7((InterfaceC355780DqP) eventData, 154);
                }
            }
        }, new AbstractC354900Doz<STATE, PROPS>(containerContext) { // from class: X.0DoQ
            public final String LIZIZ;

            @Override // X.AbstractC354900Doz
            public final String LIZLLL() {
                return this.LIZIZ;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(containerContext);
                Intrinsics.checkNotNullParameter(containerContext, "containerContext");
                this.LIZIZ = "selfCrossTrigger";
            }

            @Override // X.AbstractC354900Doz
            public final void LJ(C354880Dox eventData) {
                Object obj;
                Map map;
                Object obj2;
                Map<String, ? extends Object> map2;
                String str;
                Intrinsics.checkNotNullParameter(eventData, "eventData");
                Map<String, Object> mapLIZ = eventData.LIZ();
                Object obj3 = null;
                if (mapLIZ != null) {
                    obj = mapLIZ.get("match_vo");
                } else {
                    obj = null;
                }
                if (obj instanceof Map) {
                    map = (Map) obj;
                } else {
                    map = null;
                }
                if (mapLIZ != null) {
                    obj2 = mapLIZ.get("trigger_params");
                } else {
                    obj2 = null;
                }
                if (obj2 instanceof Map) {
                    map2 = (Map) obj2;
                } else {
                    map2 = null;
                }
                if (mapLIZ != null) {
                    obj3 = mapLIZ.get("trigger_type");
                }
                if (!(obj3 instanceof String) || (str = (String) obj3) == null) {
                    str = "";
                }
                List<InterfaceC354600DoV> nodeListFilterFields = this.LIZ.LIZLLL.LIZJ().getNodeListFilterFields(new ALambdaS891S0100000_7(map, (Map<String, ?>) 63));
                if (nodeListFilterFields != null && !nodeListFilterFields.isEmpty()) {
                    Iterator<T> it = nodeListFilterFields.iterator();
                    while (it.hasNext()) {
                        this.LIZ.LIZLLL.LIZJ().LJII(null, ((InterfaceC354600DoV) it.next()).LIZ(), str, map2, this.LIZIZ);
                    }
                    eventData.LIZIZ(new C354910Dp0(30, null, null, true, false));
                    return;
                }
                eventData.LIZIZ(new C354910Dp0(20, "matchVoNodes is null", null, false, false));
            }
        }, new AbstractC354900Doz<STATE, PROPS>(containerContext) { // from class: X.0DpS
            public final String LIZIZ;

            @Override // X.AbstractC354900Doz
            public final String LIZLLL() {
                return this.LIZIZ;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(containerContext);
                Intrinsics.checkNotNullParameter(containerContext, "containerContext");
                this.LIZIZ = "selfTransformLocation";
            }

            @Override // X.AbstractC354900Doz
            public final void LJ(C354880Dox eventData) {
                Object obj;
                Map<String, ?> map;
                Object obj2;
                View viewLJI;
                Intrinsics.checkNotNullParameter(eventData, "eventData");
                Map<String, Object> mapLIZ = eventData.LIZ();
                String str = null;
                if (mapLIZ != null) {
                    obj = mapLIZ.get("match_vo");
                } else {
                    obj = null;
                }
                if (obj instanceof Map) {
                    map = (Map) obj;
                } else {
                    map = null;
                }
                if (mapLIZ != null) {
                    obj2 = mapLIZ.get("slice_key");
                } else {
                    obj2 = null;
                }
                if (obj2 instanceof String) {
                    str = (String) obj2;
                }
                if (map != null && !map.isEmpty()) {
                    viewLJI = this.LIZ.LIZLLL.uiAbility().findSliceView(map);
                } else {
                    viewLJI = eventData.LJI();
                }
                if (viewLJI != null && str != null) {
                    viewLJI = this.LIZ.LIZLLL.LIZIZ().findViewBySliceKey(viewLJI, str);
                }
                Map<String, Integer> boundingRect = this.LIZ.LIZLLL.uiAbility().getBoundingRect(viewLJI);
                if (boundingRect != null && !boundingRect.isEmpty()) {
                    eventData.LIZIZ(new C354910Dp0(20, "boundingRect is empty", null, false, false));
                    return;
                }
                if (boundingRect == null) {
                    boundingRect = MapsKt__MapsKt.emptyMap();
                }
                eventData.LIZIZ(new C354910Dp0(14, null, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("boundingRect", boundingRect)), true, false));
            }
        }, new AbstractC354900Doz<STATE, PROPS>(containerContext) { // from class: X.0Doe
            public final String LIZIZ;

            @Override // X.AbstractC354900Doz
            public final String LIZLLL() {
                return this.LIZIZ;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(containerContext);
                Intrinsics.checkNotNullParameter(containerContext, "containerContext");
                this.LIZIZ = "selfScrollOverKeyboard";
            }

            @Override // X.AbstractC354900Doz
            public final void LJ(C354880Dox eventData) {
                Intrinsics.checkNotNullParameter(eventData, "eventData");
                eventData.LIZIZ(new C354910Dp0(30, null, null, true, false));
            }
        }, new AbstractC354900Doz<STATE, PROPS>(containerContext) { // from class: X.0DpG
            public final String LIZIZ;

            @Override // X.AbstractC354900Doz
            public final String LIZLLL() {
                return this.LIZIZ;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(containerContext);
                Intrinsics.checkNotNullParameter(containerContext, "containerContext");
                this.LIZIZ = "selfScrollComponentToPosition";
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:17:0x0034  */
            /* JADX WARN: Removed duplicated region for block: B:20:0x003a  */
            /* JADX WARN: Removed duplicated region for block: B:23:0x0042  */
            /* JADX WARN: Removed duplicated region for block: B:26:0x0048  */
            /* JADX WARN: Removed duplicated region for block: B:29:0x004d  */
            /* JADX WARN: Removed duplicated region for block: B:32:0x0055  */
            /* JADX WARN: Removed duplicated region for block: B:34:0x0059  */
            /* JADX WARN: Removed duplicated region for block: B:37:0x0063  */
            /* JADX WARN: Removed duplicated region for block: B:39:0x0067  */
            /* JADX WARN: Removed duplicated region for block: B:42:0x0071  */
            /* JADX WARN: Removed duplicated region for block: B:45:0x008a  */
            /* JADX WARN: Removed duplicated region for block: B:48:0x009c  */
            /* JADX WARN: Removed duplicated region for block: B:51:0x00af  */
            /* JADX WARN: Removed duplicated region for block: B:58:0x00db  */
            /* JADX WARN: Removed duplicated region for block: B:60:0x00ea  */
            /* JADX WARN: Removed duplicated region for block: B:61:0x00ec  */
            /* JADX WARN: Removed duplicated region for block: B:62:0x00ee  */
            /* JADX WARN: Removed duplicated region for block: B:63:0x00f1  */
            /* JADX WARN: Removed duplicated region for block: B:64:0x00f4  */
            /* JADX WARN: Removed duplicated region for block: B:65:0x00f7  */
            /* JADX WARN: Removed duplicated region for block: B:66:0x00fa  */
            /* JADX WARN: Removed duplicated region for block: B:67:0x00fd  */
            /* JADX WARN: Removed duplicated region for block: B:68:0x0100  */
            /* JADX WARN: Removed duplicated region for block: B:74:0x0110  */
            /* JADX WARN: Type inference failed for: r4v11, types: [T, android.view.View] */
            /* JADX WARN: Type inference failed for: r4v40, types: [T, android.view.View] */
            /* JADX WARN: Type inference failed for: r4v46, types: [T, android.view.View] */
            /* JADX WARN: Type inference failed for: r4v50, types: [T, android.view.View] */
            /* JADX WARN: Type inference failed for: r4v54, types: [T, androidx.recyclerview.widget.RecyclerView] */
            @Override // X.AbstractC354900Doz
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LJ(X.C354880Dox r21) {
                /*
                    Method dump skipped, instructions count: 548
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C355070DpG.LJ(X.0Dox):void");
            }
        }, new AbstractC354900Doz<STATE, PROPS>(containerContext) { // from class: X.0DoP
            public final String LIZIZ;

            @Override // X.AbstractC354900Doz
            public final String LIZLLL() {
                return this.LIZIZ;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(containerContext);
                Intrinsics.checkNotNullParameter(containerContext, "containerContext");
                this.LIZIZ = "selfMultiRegexCheck";
            }

            @Override // X.AbstractC354900Doz
            public final void LJ(C354880Dox eventData) {
                String str;
                List<InterfaceC354600DoV> listEmptyList;
                Intrinsics.checkNotNullParameter(eventData, "eventData");
                Map<String, Object> mapLIZ = eventData.LIZ();
                Object obj = null;
                if (mapLIZ != null) {
                    obj = mapLIZ.get("filter_key");
                }
                if (!(obj instanceof String) || (str = (String) obj) == null) {
                    str = "__validate_conf__";
                }
                List<InterfaceC354600DoV> nodeListFilterFields = this.LIZ.LIZLLL.LIZJ().getNodeListFilterFields(new ALambdaS58S1000000_7(str, 3));
                if (nodeListFilterFields == null || (listEmptyList = CollectionsKt___CollectionsKt.sortedWith(nodeListFilterFields, new AComparatorS50S1000000_7(str, 0))) == null) {
                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                boolean zLIZ = true;
                for (InterfaceC354600DoV interfaceC354600DoV : listEmptyList) {
                    String strLIZ = interfaceC354600DoV.LIZ();
                    Map<String, Object> mapLIZIZ = interfaceC354600DoV.LIZIZ();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(str);
                    sb.append(".validate_rules");
                    String strRelease = StringBuilderCache.release(sb);
                    CollectionsKt__CollectionsKt.emptyList();
                    List listEmptyList2 = (List) C02TR.LIZIZ(mapLIZIZ, strRelease);
                    if (listEmptyList2 == null) {
                        listEmptyList2 = CollectionsKt__CollectionsKt.emptyList();
                    }
                    zLIZ = RegexCheck.LIZ(this.LIZIZ, this.LIZ.LIZLLL, listEmptyList2, mapLIZIZ, eventData, strLIZ);
                    if (!zLIZ) {
                        break;
                    }
                }
                eventData.LIZIZ(new C354910Dp0(22, null, null, zLIZ, true));
            }
        }, new AbstractC354900Doz<STATE, PROPS>(containerContext) { // from class: X.0DpD
            public final String LIZIZ;

            @Override // X.AbstractC354900Doz
            public final String LIZLLL() {
                return this.LIZIZ;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(containerContext);
                Intrinsics.checkNotNullParameter(containerContext, "containerContext");
                this.LIZIZ = "selfOpenSchema";
            }

            /* JADX WARN: Removed duplicated region for block: B:47:0x009b  */
            @Override // X.AbstractC354900Doz
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LJ(X.C354880Dox r11) {
                /*
                    Method dump skipped, instructions count: 312
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C355040DpD.LJ(X.0Dox):void");
            }
        }, new AbstractC354900Doz<STATE, PROPS>(containerContext) { // from class: X.0DoO
            public final String LIZIZ;

            @Override // X.AbstractC354900Doz
            public final String LIZLLL() {
                return this.LIZIZ;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(containerContext);
                Intrinsics.checkNotNullParameter(containerContext, "containerContext");
                this.LIZIZ = "selfRegexCheck";
            }

            @Override // X.AbstractC354900Doz
            public final void LJ(C354880Dox eventData) {
                List listEmptyList;
                Intrinsics.checkNotNullParameter(eventData, "eventData");
                Map<String, Object> mapLIZ = eventData.LIZ();
                Object obj = null;
                if (mapLIZ != null) {
                    obj = mapLIZ.get("regex_rules");
                }
                if (!(obj instanceof List) || (listEmptyList = (List) obj) == null) {
                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                Map<String, Object> mapLJ = eventData.LJ();
                String strLJFF = eventData.LJFF();
                if (strLJFF == null) {
                    strLJFF = "";
                }
                if (RegexCheck.LIZ(this.LIZIZ, this.LIZ.LIZLLL, listEmptyList, mapLJ, eventData, strLJFF)) {
                    eventData.LIZIZ(new C354910Dp0(30, null, null, true, false));
                } else {
                    eventData.LIZIZ(new C354910Dp0(20, "no match", null, false, true));
                }
            }
        }, new AbstractC354900Doz<STATE, PROPS>(containerContext) { // from class: X.0DoK
            public final String LIZIZ;

            @Override // X.AbstractC354900Doz
            public final String LIZLLL() {
                return this.LIZIZ;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(containerContext);
                Intrinsics.checkNotNullParameter(containerContext, "containerContext");
                this.LIZIZ = "selfReadFieldAndTrigger";
            }

            @Override // X.AbstractC354900Doz
            public final void LJ(C354880Dox eventData) {
                Object obj;
                String str;
                Intrinsics.checkNotNullParameter(eventData, "eventData");
                Map<String, Object> mapLIZ = eventData.LIZ();
                String str2 = null;
                if (mapLIZ != null) {
                    obj = mapLIZ.get("field_path");
                } else {
                    obj = null;
                }
                if ((obj instanceof String) && (str = (String) obj) != null) {
                    Object objLIZIZ = C02TR.LIZIZ(eventData.LJ(), str);
                    if (objLIZIZ instanceof String) {
                        str2 = (String) objLIZIZ;
                    }
                    String str3 = "";
                    if (str2 == null) {
                        str2 = "";
                    }
                    if (str2.length() == 0) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("target ");
                        sb.append(str);
                        sb.append(" is empty");
                        eventData.LIZIZ(new C354910Dp0(20, StringBuilderCache.release(sb), null, false, false));
                        return;
                    }
                    String strLJFF = eventData.LJFF();
                    if (strLJFF != null) {
                        str3 = strLJFF;
                    }
                    this.LIZ.LIZLLL.LIZJ().LJII(null, str3, str2, null, this.LIZIZ);
                    eventData.LIZIZ(new C354910Dp0(30, null, null, true, false));
                    return;
                }
                eventData.LIZIZ(new C354910Dp0(20, "field_path is empty", null, false, false));
            }
        }, new AbstractC354900Doz<STATE, PROPS>(containerContext) { // from class: X.0Dpq
            public final String LIZIZ;

            @Override // X.AbstractC354900Doz
            public final String LIZLLL() {
                return this.LIZIZ;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(containerContext);
                Intrinsics.checkNotNullParameter(containerContext, "containerContext");
                this.LIZIZ = "selfToast";
            }

            @Override // X.AbstractC354900Doz
            public final void LJ(C354880Dox eventData) {
                Object obj;
                String str;
                String str2;
                Intrinsics.checkNotNullParameter(eventData, "eventData");
                Map<String, Object> mapLIZJ = eventData.LIZJ();
                Object obj2 = null;
                if (mapLIZJ != null) {
                    obj = mapLIZJ.get("toast_message");
                } else {
                    obj = null;
                }
                if ((obj instanceof String) && (str2 = (String) obj) != null) {
                    str = str2;
                } else {
                    Map<String, Object> mapLIZ = eventData.LIZ();
                    if (mapLIZ != null) {
                        obj2 = mapLIZ.get("toast_message");
                    }
                    if (!(obj2 instanceof String) || (str = (String) obj2) == null) {
                        AFLambdaS303S0000000_7.get$arr$(258);
                    }
                    eventData.LIZIZ(new C354910Dp0(30, null, null, true, false));
                }
                this.LIZ.LIZLLL.uiAbility().showToast(str);
                eventData.LIZIZ(new C354910Dp0(30, null, null, true, false));
            }
        }, new AbstractC354900Doz<STATE, PROPS>(containerContext) { // from class: X.0DpX
            public final String LIZIZ;

            @Override // X.AbstractC354900Doz
            public final String LIZLLL() {
                return this.LIZIZ;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(containerContext);
                Intrinsics.checkNotNullParameter(containerContext, "containerContext");
                this.LIZIZ = "selfScrollToBottom";
            }

            @Override // X.AbstractC354900Doz
            public final void LJ(C354880Dox eventData) {
                C355290Dpc c355290Dpc;
                String str;
                Intrinsics.checkNotNullParameter(eventData, "eventData");
                Map<String, Object> mapLIZ = eventData.LIZ();
                Object obj = null;
                if (mapLIZ != null) {
                    obj = mapLIZ.get("popup_code");
                }
                if ((obj instanceof String) && (str = (String) obj) != null && str.length() > 0) {
                    RecyclerView recyclerView = ((InterfaceC356060Dqr) this.LIZ.LIZ).getPopup().get(str);
                    if (recyclerView != null) {
                        new C355290Dpc(recyclerView).LIZIZ();
                    }
                } else {
                    AbstractC356380DrN abstractC356380DrN = this.LIZ.LJ.LJI.get(WidgetName.BODY.getValue());
                    if ((abstractC356380DrN instanceof C355290Dpc) && (c355290Dpc = (C355290Dpc) abstractC356380DrN) != null) {
                        c355290Dpc.LIZIZ();
                    }
                }
                eventData.LIZIZ(new C354910Dp0(30, null, null, true, false));
            }
        }, new AbstractC354900Doz<STATE, PROPS>(containerContext) { // from class: X.0DoT
            public final String LIZIZ;

            @Override // X.AbstractC354900Doz
            public final String LIZLLL() {
                return this.LIZIZ;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(containerContext);
                Intrinsics.checkNotNullParameter(containerContext, "containerContext");
                this.LIZIZ = "selfToggleSubmit";
            }

            @Override // X.AbstractC354900Doz
            public final void LJ(C354880Dox eventData) {
                boolean zBooleanValue;
                Boolean bool;
                Intrinsics.checkNotNullParameter(eventData, "eventData");
                Map<String, Object> mapLIZ = eventData.LIZ();
                Object obj = null;
                if (mapLIZ != null) {
                    obj = mapLIZ.get("flag");
                }
                if ((obj instanceof Boolean) && (bool = (Boolean) obj) != null) {
                    zBooleanValue = bool.booleanValue();
                } else {
                    zBooleanValue = true;
                }
                ((InterfaceC355460Dpt) this.LIZ.LIZ).LJFF(zBooleanValue);
                C355590Dq6 c355590Dq6LIZ = this.LIZ.LIZLLL.LIZ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("selfToggleSubmit_");
                sb.append(zBooleanValue);
                c355590Dq6LIZ.LIZ("ies_ecommerce_fe_custom_log", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("type", StringBuilderCache.release(sb))));
                eventData.LIZIZ(new C354910Dp0(30, null, null, true, false));
            }
        }, new AbstractC354900Doz<STATE, PROPS>(containerContext) { // from class: X.0DoN
            public final String LIZIZ;

            @Override // X.AbstractC354900Doz
            public final String LIZLLL() {
                return this.LIZIZ;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(containerContext);
                Intrinsics.checkNotNullParameter(containerContext, "containerContext");
                this.LIZIZ = "selfScrollItemToCenter";
            }

            public final HorizontalScrollView LJFF(View view) {
                View view2;
                Object parent = view.getParent();
                if (!(parent instanceof View) || (view2 = (View) parent) == null) {
                    return null;
                }
                if (view2 instanceof HorizontalScrollView) {
                    return (HorizontalScrollView) view2;
                }
                return LJFF(view2);
            }

            @Override // X.AbstractC354900Doz
            public final void LJ(C354880Dox eventData) {
                Object obj;
                Intrinsics.checkNotNullParameter(eventData, "eventData");
                View viewLJI = eventData.LJI();
                Map<String, Object> mapLIZ = eventData.LIZ();
                Object obj2 = null;
                if (mapLIZ != null) {
                    obj = mapLIZ.get("orientation");
                } else {
                    obj = null;
                }
                if (obj instanceof String) {
                    obj2 = obj;
                }
                if (viewLJI == null) {
                    eventData.LIZIZ(new C354910Dp0(30, null, null, true, false));
                    return;
                }
                HorizontalScrollView horizontalScrollViewLJFF = LJFF(viewLJI);
                if (horizontalScrollViewLJFF == null) {
                    eventData.LIZIZ(new C354910Dp0(30, null, null, true, false));
                    return;
                }
                if (Intrinsics.areEqual(obj2, "horizontal")) {
                    C353950DnS.LIZJ(viewLJI, horizontalScrollViewLJFF);
                }
                eventData.LIZIZ(new C354910Dp0(30, null, null, true, false));
            }
        }, new AbstractC354900Doz<STATE, PROPS>(containerContext) { // from class: X.0DoL
            public final String LIZIZ;

            @Override // X.AbstractC354900Doz
            public final String LIZLLL() {
                return this.LIZIZ;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(containerContext);
                Intrinsics.checkNotNullParameter(containerContext, "containerContext");
                this.LIZIZ = "selfTracker";
            }

            @Override // X.AbstractC354900Doz
            public final void LJ(C354880Dox eventData) {
                Object obj;
                String str;
                Map<String, ? extends Object> mapEmptyMap;
                Intrinsics.checkNotNullParameter(eventData, "eventData");
                Map<String, Object> mapLIZ = eventData.LIZ();
                Object obj2 = null;
                if (mapLIZ != null) {
                    obj = mapLIZ.get("event_name");
                } else {
                    obj = null;
                }
                if (!(obj instanceof String) || (str = (String) obj) == null) {
                    str = "";
                }
                if (mapLIZ != null) {
                    obj2 = mapLIZ.get("params");
                }
                if (!(obj2 instanceof Map) || (mapEmptyMap = (Map) obj2) == null) {
                    mapEmptyMap = MapsKt__MapsKt.emptyMap();
                }
                if (str.length() == 0) {
                    eventData.LIZIZ(new C354910Dp0(20, "event_name is empty", null, false, false));
                } else {
                    this.LIZ.LIZLLL.LIZ().LIZ(str, mapEmptyMap);
                    eventData.LIZIZ(new C354910Dp0(30, null, null, true, false));
                }
            }
        }, new C356240Dr9(containerContext), new AbstractC354900Doz<STATE, PROPS>(containerContext) { // from class: X.0Dr6
            public final String LIZIZ;

            @Override // X.AbstractC354900Doz
            public final String LIZLLL() {
                return this.LIZIZ;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(containerContext);
                Intrinsics.checkNotNullParameter(containerContext, "containerContext");
                this.LIZIZ = "selfFaceAuth";
            }

            @Override // X.AbstractC354900Doz
            public final void LJ(final C354880Dox eventData) {
                Map<String, ? extends Object> mapEmptyMap;
                Intrinsics.checkNotNullParameter(eventData, "eventData");
                Map<String, Object> mapLIZ = eventData.LIZ();
                Object obj = null;
                if (mapLIZ != null) {
                    obj = mapLIZ.get("sdk_params");
                }
                if (!(obj instanceof Map) || (mapEmptyMap = (Map) obj) == null) {
                    mapEmptyMap = MapsKt__MapsKt.emptyMap();
                }
                IECCertService certService = ((IEShoppingHostService) ECServiceManager.INSTANCE.getService(IEShoppingHostService.class)).getCertService();
                if (certService != null) {
                    certService.startFaceAuth(this.LIZ.LJFF.getContainerContext(), mapEmptyMap, new ICertResultCallback() { // from class: X.0DrD
                        @Override // com.bytedance.android.shopping.api.host.ICertResultCallback
                        public final void onCertResult(CertResult certResult) {
                            if (certResult != null && certResult.getErrorCode() == 0) {
                                eventData.LIZIZ(new C354910Dp0(30, null, null, true, false));
                            } else {
                                eventData.LIZIZ(new C354910Dp0(20, "人脸识别失败", null, false, true));
                            }
                        }
                    });
                }
            }
        }, new AbstractC354900Doz<STATE, PROPS>(containerContext) { // from class: X.0Dpb
            public final String LIZIZ;

            @Override // X.AbstractC354900Doz
            public final String LIZLLL() {
                return this.LIZIZ;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(containerContext);
                Intrinsics.checkNotNullParameter(containerContext, "containerContext");
                this.LIZIZ = "selfPublishEvent";
            }

            @Override // X.AbstractC354900Doz
            public final void LJ(C354880Dox eventData) {
                Object obj;
                String str;
                Map<String, ? extends Object> mapEmptyMap;
                Intrinsics.checkNotNullParameter(eventData, "eventData");
                Map<String, Object> mapLIZ = eventData.LIZ();
                Object obj2 = null;
                if (mapLIZ != null) {
                    obj = mapLIZ.get("event_name");
                } else {
                    obj = null;
                }
                if (!(obj instanceof String) || (str = (String) obj) == null) {
                    str = "";
                }
                if (C02TR.LIZJ(str)) {
                    eventData.LIZIZ(new C354910Dp0(20, "event_name is null", null, false, false));
                    return;
                }
                Map<String, Object> mapLIZ2 = eventData.LIZ();
                if (mapLIZ2 != null) {
                    obj2 = mapLIZ2.get("params");
                }
                if (!(obj2 instanceof Map) || (mapEmptyMap = (Map) obj2) == null) {
                    mapEmptyMap = MapsKt__MapsKt.emptyMap();
                }
                this.LIZ.LIZLLL.LJFF().LIZ(str, mapEmptyMap);
                eventData.LIZIZ(new C354910Dp0(30, null, null, true, false));
            }
        }, new AbstractC354900Doz<STATE, PROPS>(containerContext) { // from class: X.0Dps
            public final String LIZIZ;

            @Override // X.AbstractC354900Doz
            public final String LIZLLL() {
                return this.LIZIZ;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(containerContext);
                Intrinsics.checkNotNullParameter(containerContext, "containerContext");
                this.LIZIZ = "selfSaveRenderNode";
            }

            @Override // X.AbstractC354900Doz
            public final void LJ(C354880Dox eventData) {
                String str;
                Intrinsics.checkNotNullParameter(eventData, "eventData");
                Map<String, Object> mapLIZ = eventData.LIZ();
                Object obj = null;
                if (mapLIZ != null) {
                    obj = mapLIZ.get("render_node_key");
                }
                if (!(obj instanceof String) || (str = (String) obj) == null) {
                    str = "";
                }
                ((InterfaceC356410DrQ) this.LIZ.LIZ).LJIJ(str);
                eventData.LIZIZ(new C354910Dp0(30, null, null, true, false));
            }
        }, new SelfJsBridgeEvent(containerContext), new AbstractC354900Doz<STATE, PROPS>(containerContext) { // from class: X.0DoS
            public final String LIZIZ;
            public int LIZJ;

            @Override // X.AbstractC354900Doz
            public final String LIZLLL() {
                return this.LIZIZ;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(containerContext);
                Intrinsics.checkNotNullParameter(containerContext, "containerContext");
                this.LIZIZ = "selfValidate";
            }

            @Override // X.AbstractC354900Doz
            public final void LJ(C354880Dox eventData) {
                List<InterfaceC354600DoV> listEmptyList;
                Intrinsics.checkNotNullParameter(eventData, "eventData");
                if (!((InterfaceC355460Dpt) this.LIZ.LIZ).LJIJJLI()) {
                    int i = this.LIZJ;
                    C355590Dq6 c355590Dq6LIZ = this.LIZ.LIZLLL.LIZ();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("repeat_submit_");
                    sb.append(i);
                    c355590Dq6LIZ.LIZ("ies_ecommerce_fe_custom_log", MapsKt__MapsKt.mapOf(TuplesKt.to("type", "repeat_submit"), TuplesKt.to("desc", StringBuilderCache.release(sb))));
                    eventData.LIZIZ(new C354910Dp0(20, null, null, false, true));
                    return;
                }
                this.LIZJ++;
                ((InterfaceC355460Dpt) this.LIZ.LIZ).LJFF(false);
                List<InterfaceC354600DoV> nodeListFilterFields = this.LIZ.LIZLLL.LIZJ().getNodeListFilterFields(new ALambdaS58S1000000_7("__validate_conf__", 4));
                if (nodeListFilterFields == null || (listEmptyList = CollectionsKt___CollectionsKt.sortedWith(nodeListFilterFields, new AComparatorS61S0000000_7(6))) == null) {
                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                for (InterfaceC354600DoV interfaceC354600DoV : listEmptyList) {
                    String strLIZ = interfaceC354600DoV.LIZ();
                    Map<String, Object> mapLIZIZ = interfaceC354600DoV.LIZIZ();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("__validate_conf__");
                    sb2.append(".validate_rules");
                    String strRelease = StringBuilderCache.release(sb2);
                    CollectionsKt__CollectionsKt.emptyList();
                    List listEmptyList2 = (List) C02TR.LIZIZ(mapLIZIZ, strRelease);
                    if (listEmptyList2 == null) {
                        listEmptyList2 = CollectionsKt__CollectionsKt.emptyList();
                    }
                    if (!RegexCheck.LIZ("selfValidate", this.LIZ.LIZLLL, listEmptyList2, mapLIZIZ, eventData, strLIZ)) {
                        ((InterfaceC355460Dpt) this.LIZ.LIZ).LJFF(true);
                        eventData.LIZIZ(new C354910Dp0(20, "no match", null, false, true));
                        return;
                    }
                }
                eventData.LIZIZ(new C354910Dp0(30, null, null, true, false));
            }
        }, new AbstractC354900Doz<STATE, PROPS>(containerContext) { // from class: X.0Dou
            public final String LIZIZ;

            @Override // X.AbstractC354900Doz
            public final String LIZLLL() {
                return this.LIZIZ;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(containerContext);
                Intrinsics.checkNotNullParameter(containerContext, "containerContext");
                this.LIZIZ = "selfHandleEventWhenAppear";
            }

            @Override // X.AbstractC354900Doz
            public final void LJ(C354880Dox eventData) {
                Object obj;
                String str;
                Object obj2;
                String str2;
                Object obj3;
                boolean zBooleanValue;
                Intrinsics.checkNotNullParameter(eventData, "eventData");
                Map<String, Object> mapLIZ = eventData.LIZ();
                Boolean bool = null;
                if (mapLIZ != null) {
                    obj = mapLIZ.get("event_name");
                } else {
                    obj = null;
                }
                if (obj instanceof String) {
                    str = (String) obj;
                } else {
                    str = null;
                }
                if (mapLIZ != null) {
                    obj2 = mapLIZ.get("opportunity");
                } else {
                    obj2 = null;
                }
                if (obj2 instanceof String) {
                    str2 = (String) obj2;
                } else {
                    str2 = null;
                }
                if (mapLIZ != null) {
                    obj3 = mapLIZ.get("need_hold");
                } else {
                    obj3 = null;
                }
                if (obj3 instanceof Boolean) {
                    bool = (Boolean) obj3;
                }
                if (bool != null) {
                    zBooleanValue = bool.booleanValue();
                } else {
                    zBooleanValue = false;
                }
                String strLJFF = eventData.LJFF();
                if (str != null && !StringsKt__StringsKt.isBlank(str) && str2 != null && !StringsKt__StringsKt.isBlank(str2) && strLJFF != null && !StringsKt__StringsKt.isBlank(strLJFF)) {
                    ((InterfaceC355760DqN) this.LIZ.LIZ).LJIIIIZZ().put(str2, new C354870Dow(str, str2, zBooleanValue, strLJFF));
                }
                eventData.LIZIZ(new C354910Dp0(30, null, null, true, false));
            }
        }, new AbstractC354900Doz<STATE, PROPS>(containerContext) { // from class: X.0DpI
            public final String LIZIZ;

            @Override // X.AbstractC354900Doz
            public final String LIZLLL() {
                return this.LIZIZ;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(containerContext);
                Intrinsics.checkNotNullParameter(containerContext, "containerContext");
                this.LIZIZ = "selfUpdateStatusInfo";
            }

            @Override // X.AbstractC354900Doz
            public final void LJ(C354880Dox eventData) {
                long jLongValue;
                Long longOrNull;
                Intrinsics.checkNotNullParameter(eventData, "eventData");
                Map<String, Object> mapLIZ = eventData.LIZ();
                if (mapLIZ == null) {
                    mapLIZ = MapsKt__MapsKt.emptyMap();
                }
                Object objFromJson = GsonProtectorUtils.fromJson(GsonHelper.get(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(C599702Fk.LIZIZ(mapLIZ)), (Class<Object>) C355730DqK.class);
                Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
                C355730DqK c355730DqK = (C355730DqK) objFromJson;
                ArrayList arrayList = new ArrayList();
                List<String> listLIZIZ = c355730DqK.LIZIZ();
                String str = "";
                if (listLIZIZ != null) {
                    for (Object obj : listLIZIZ) {
                        if (obj == null) {
                            obj = "";
                        }
                        arrayList.add(obj);
                    }
                }
                Map<String, ? extends Object> mutableMap = MapsKt__MapsKt.toMutableMap(mapLIZ);
                String strLIZJ = c355730DqK.LIZJ();
                if (strLIZJ != null) {
                    str = strLIZJ;
                }
                mutableMap.put("sku_session_id", str);
                String strLIZ = c355730DqK.LIZ();
                if (strLIZ != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(strLIZ)) != null) {
                    jLongValue = longOrNull.longValue();
                } else {
                    jLongValue = 0;
                }
                mutableMap.put("combo_num", Long.valueOf(jLongValue));
                mutableMap.put("select_spec_ids", arrayList);
                this.LIZ.LIZLLL.LJFF().LIZ("ecom.sku.spec.change", mutableMap);
                eventData.LIZIZ(new C354910Dp0(30, null, null, true, false));
            }
        }, new AbstractC354900Doz<STATE, PROPS>(containerContext) { // from class: X.0DpH
            public final String LIZIZ;

            @Override // X.AbstractC354900Doz
            public final String LIZLLL() {
                return this.LIZIZ;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(containerContext);
                Intrinsics.checkNotNullParameter(containerContext, "containerContext");
                this.LIZIZ = "selfScrollToView";
            }

            @Override // X.AbstractC354900Doz
            public final void LJ(C354880Dox eventData) {
                Object obj;
                String str;
                Object obj2;
                String str2;
                Object obj3;
                String str3;
                Object obj4;
                Boolean bool;
                boolean zBooleanValue;
                Object obj5;
                Boolean bool2;
                boolean zBooleanValue2;
                int iIntValue;
                C355290Dpc c355290Dpc;
                RecyclerView recyclerView;
                List<View> children;
                View view;
                Intrinsics.checkNotNullParameter(eventData, "eventData");
                Map<String, Object> mapLIZ = eventData.LIZ();
                if (mapLIZ != null) {
                    obj = mapLIZ.get("slice_key");
                } else {
                    obj = null;
                }
                if (!(obj instanceof String) || (str = (String) obj) == null) {
                    str = "";
                }
                if (mapLIZ != null) {
                    obj2 = mapLIZ.get("match_vo_key");
                } else {
                    obj2 = null;
                }
                if (obj2 instanceof String) {
                    str2 = (String) obj2;
                } else {
                    str2 = null;
                }
                if (mapLIZ != null) {
                    obj3 = mapLIZ.get("match_vo_value");
                } else {
                    obj3 = null;
                }
                if (obj3 instanceof String) {
                    str3 = (String) obj3;
                } else {
                    str3 = null;
                }
                if (mapLIZ != null) {
                    obj4 = mapLIZ.get("is_smooth");
                } else {
                    obj4 = null;
                }
                if (obj4 instanceof Boolean) {
                    bool = (Boolean) obj4;
                } else {
                    bool = null;
                }
                if (bool != null) {
                    zBooleanValue = bool.booleanValue();
                } else {
                    zBooleanValue = true;
                }
                if (mapLIZ != null) {
                    obj5 = mapLIZ.get("is_use_position_index");
                } else {
                    obj5 = null;
                }
                if (obj5 instanceof Boolean) {
                    bool2 = (Boolean) obj5;
                } else {
                    bool2 = null;
                }
                if (bool2 != null) {
                    zBooleanValue2 = bool2.booleanValue();
                } else {
                    zBooleanValue2 = false;
                }
                if (str2 != null && !StringsKt__StringsKt.isBlank(str2) && str3 != null && !StringsKt__StringsKt.isBlank(str3)) {
                    Pair<Integer, String> sliceMetaInfo = this.LIZ.LIZLLL.uiAbility().getSliceMetaInfo(MapsKt__MapsJVMKt.mapOf(TuplesKt.to(str2, str3)));
                    if (sliceMetaInfo != null && (iIntValue = sliceMetaInfo.getFirst().intValue()) >= 0) {
                        AbstractC356380DrN abstractC356380DrN = this.LIZ.LJ.LJI.get(WidgetName.BODY.getValue());
                        if (abstractC356380DrN instanceof C355290Dpc) {
                            c355290Dpc = (C355290Dpc) abstractC356380DrN;
                        } else {
                            c355290Dpc = null;
                        }
                        if (zBooleanValue2) {
                            if (zBooleanValue) {
                                if (c355290Dpc != null) {
                                    c355290Dpc.LIZIZ.smoothScrollToPosition(iIntValue);
                                }
                            } else if (c355290Dpc != null) {
                                c355290Dpc.LIZIZ.scrollToPosition(iIntValue);
                            }
                            eventData.LIZIZ(new C354910Dp0(30, null, null, true, false));
                            return;
                        }
                        if (c355290Dpc != null && (recyclerView = c355290Dpc.LIZIZ) != null && (children = ViewKt.getChildren(recyclerView)) != null && (view = (View) CollectionsKt___CollectionsKt.getOrNull(children, iIntValue)) != null) {
                            if (StringsKt__StringsKt.isBlank(str)) {
                                LJFF(view, zBooleanValue);
                            } else {
                                View viewFindViewBySliceKey = this.LIZ.LIZLLL.LIZIZ().findViewBySliceKey(view, str);
                                if (viewFindViewBySliceKey == null) {
                                    eventData.LIZIZ(new C354910Dp0(30, null, null, true, false));
                                    return;
                                }
                                LJFF(viewFindViewBySliceKey, zBooleanValue);
                            }
                            eventData.LIZIZ(new C354910Dp0(30, null, null, true, false));
                            return;
                        }
                        eventData.LIZIZ(new C354910Dp0(30, null, null, true, false));
                        return;
                    }
                    eventData.LIZIZ(new C354910Dp0(30, null, null, true, false));
                    return;
                }
                eventData.LIZIZ(new C354910Dp0(30, null, null, true, false));
            }

            public final void LJFF(View view, boolean z) {
                C355290Dpc c355290Dpc;
                C355290Dpc c355290Dpc2;
                if (z) {
                    AbstractC356380DrN abstractC356380DrN = this.LIZ.LJ.LJI.get(WidgetName.BODY.getValue());
                    if ((abstractC356380DrN instanceof C355290Dpc) && (c355290Dpc2 = (C355290Dpc) abstractC356380DrN) != null) {
                        c355290Dpc2.LIZJ(view, true);
                        return;
                    }
                    return;
                }
                AbstractC356380DrN abstractC356380DrN2 = this.LIZ.LJ.LJI.get(WidgetName.BODY.getValue());
                if (!(abstractC356380DrN2 instanceof C355290Dpc) || (c355290Dpc = (C355290Dpc) abstractC356380DrN2) == null) {
                    return;
                }
                c355290Dpc.LIZJ(view, false);
            }
        }, new AbstractC354900Doz<STATE, PROPS>(containerContext) { // from class: X.0Dpu
            public final String LIZIZ;

            @Override // X.AbstractC354900Doz
            public final String LIZLLL() {
                return this.LIZIZ;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(containerContext);
                Intrinsics.checkNotNullParameter(containerContext, "containerContext");
                this.LIZIZ = "selfAddCurVersion";
            }

            @Override // X.AbstractC354900Doz
            public final void LJ(C354880Dox eventData) {
                Intrinsics.checkNotNullParameter(eventData, "eventData");
                ((InterfaceC355900Dqb) this.LIZ.LIZ).LJ().addAndGet(1L);
                eventData.LIZIZ(new C354910Dp0(30, null, null, true, false));
            }
        }, new AbstractC354900Doz<STATE, PROPS>(containerContext) { // from class: X.0Dpa
            public final String LIZIZ;

            @Override // X.AbstractC354900Doz
            public final String LIZLLL() {
                return this.LIZIZ;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(containerContext);
                Intrinsics.checkNotNullParameter(containerContext, "containerContext");
                this.LIZIZ = "selfUpdateSkipTriggers";
            }

            @Override // X.AbstractC354900Doz
            public final void LJ(C354880Dox eventData) {
                Object obj;
                List list;
                List list2;
                Map map;
                String str;
                List listEmptyList;
                Intrinsics.checkNotNullParameter(eventData, "eventData");
                Map<String, Object> mapLIZ = eventData.LIZ();
                C356150Dr0 c356150Dr0 = new C356150Dr0(0);
                Object obj2 = null;
                if (mapLIZ != null) {
                    obj = mapLIZ.get("global_triggers");
                } else {
                    obj = null;
                }
                if (obj instanceof List) {
                    list = (List) obj;
                } else {
                    list = null;
                }
                if (list != null) {
                    ArrayList arrayList = new ArrayList();
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        arrayList.add(new C356320DrH("global", (String) it.next()));
                    }
                    c356150Dr0.LIZ = arrayList;
                }
                if (mapLIZ != null) {
                    obj2 = mapLIZ.get("module_infos");
                }
                if ((obj2 instanceof List) && (list2 = (List) obj2) != null) {
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj3 : list2) {
                        if ((obj3 instanceof Map) && (map = (Map) obj3) != null) {
                            Object obj4 = map.get("module_key");
                            if (!(obj4 instanceof String) || (str = (String) obj4) == null) {
                                str = "";
                            }
                            if (str.length() != 0) {
                                Object obj5 = map.get("triggers");
                                if (!(obj5 instanceof List) || (listEmptyList = (List) obj5) == null) {
                                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                                }
                                Iterator it2 = listEmptyList.iterator();
                                while (it2.hasNext()) {
                                    arrayList2.add(new C356320DrH(str, (String) it2.next()));
                                }
                            }
                        }
                    }
                    c356150Dr0.LIZIZ = arrayList2;
                }
                ((InterfaceC355900Dqb) this.LIZ.LIZ).LIZ(c356150Dr0);
                eventData.LIZIZ(new C354910Dp0(30, null, null, true, false));
            }
        }, new AbstractC354900Doz<STATE, PROPS>(containerContext) { // from class: X.0Dof
            public final String LIZIZ;

            @Override // X.AbstractC354900Doz
            public final String LIZLLL() {
                return this.LIZIZ;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(containerContext);
                Intrinsics.checkNotNullParameter(containerContext, "containerContext");
                this.LIZIZ = "selfUpdateCommonEventParams";
            }

            @Override // X.AbstractC354900Doz
            public final void LJ(C354880Dox eventData) {
                Map mapEmptyMap;
                Map mapEmptyMap2;
                Intrinsics.checkNotNullParameter(eventData, "eventData");
                Map<String, Object> mapLIZJ = eventData.LIZJ();
                Object obj = null;
                if (mapLIZJ != null) {
                    obj = mapLIZJ.get("common_event_params");
                }
                if (!(obj instanceof Map) || (mapEmptyMap = (Map) obj) == null) {
                    mapEmptyMap = MapsKt__MapsKt.emptyMap();
                }
                Map<String, Object> mapLIZ = eventData.LIZ();
                if (mapLIZ == null) {
                    mapLIZ = MapsKt__MapsKt.emptyMap();
                }
                Object obj2 = mapLIZ.get("common_event_params");
                if (!(obj2 instanceof Map) || (mapEmptyMap2 = (Map) obj2) == null) {
                    mapEmptyMap2 = MapsKt__MapsKt.emptyMap();
                }
                this.LIZ.LIZLLL.LIZ().LIZJ(MapsKt__MapsKt.plus(MapsKt__MapsKt.plus(mapEmptyMap, mapLIZ), mapEmptyMap2));
                eventData.LIZIZ(new C354910Dp0(30, null, null, true, false));
            }
        }, new AbstractC354900Doz<STATE, PROPS>(containerContext) { // from class: X.0Dod
            public final String LIZIZ;

            @Override // X.AbstractC354900Doz
            public final String LIZLLL() {
                return this.LIZIZ;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(containerContext);
                Intrinsics.checkNotNullParameter(containerContext, "containerContext");
                this.LIZIZ = "selfDoNothing";
            }

            @Override // X.AbstractC354900Doz
            public final void LJ(C354880Dox eventData) {
                Intrinsics.checkNotNullParameter(eventData, "eventData");
                eventData.LIZIZ(new C354910Dp0(30, null, null, true, false));
            }
        }, new AbstractC354900Doz<STATE, PROPS>(containerContext) { // from class: X.0Doc
            public final String LIZIZ;

            @Override // X.AbstractC354900Doz
            public final String LIZLLL() {
                return this.LIZIZ;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(containerContext);
                Intrinsics.checkNotNullParameter(containerContext, "containerContext");
                this.LIZIZ = "selfChangeBuyNum";
            }

            @Override // X.AbstractC354900Doz
            public final void LJ(C354880Dox eventData) {
                Intrinsics.checkNotNullParameter(eventData, "eventData");
                eventData.LIZIZ(new C354910Dp0(30, null, null, true, false));
            }
        }, new AbstractC354900Doz<STATE, PROPS>(containerContext) { // from class: X.0DoM
            public final String LIZIZ;

            @Override // X.AbstractC354900Doz
            public final String LIZLLL() {
                return this.LIZIZ;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(containerContext);
                Intrinsics.checkNotNullParameter(containerContext, "containerContext");
                this.LIZIZ = "selfSaveSpecShowMode";
            }

            @Override // X.AbstractC354900Doz
            public final void LJ(C354880Dox eventData) {
                Object obj;
                Object obj2;
                Object obj3;
                Map map;
                Map map2;
                Intrinsics.checkNotNullParameter(eventData, "eventData");
                Map<String, Object> mapLJ = eventData.LJ();
                Object obj4 = null;
                if (mapLJ != null) {
                    obj = mapLJ.get("specs_state");
                } else {
                    obj = null;
                }
                if ((obj instanceof Map) && (map2 = (Map) obj) != null) {
                    obj2 = map2.get("0");
                } else {
                    obj2 = null;
                }
                if ((obj2 instanceof Map) && (map = (Map) obj2) != null) {
                    obj3 = map.get("cur_show_mode");
                } else {
                    obj3 = null;
                }
                if (obj3 instanceof String) {
                    obj4 = obj3;
                }
                String productID = ((InterfaceC354650Doa) this.LIZ.LIZJ).getProductID();
                C349530DgK c349530DgK = SkuCommonBigPicCacheController.LIZ;
                SkuCommonBigPicCacheController.LIZIZ(productID, Intrinsics.areEqual(obj4, "big_pic"));
                eventData.LIZIZ(new C354910Dp0(30, null, null, true, false));
            }
        }, new AbstractC354900Doz<STATE, PROPS>(containerContext) { // from class: X.0DoH
            public final String LIZIZ;

            @Override // X.AbstractC354900Doz
            public final String LIZLLL() {
                return this.LIZIZ;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(containerContext);
                Intrinsics.checkNotNullParameter(containerContext, "containerContext");
                this.LIZIZ = "selfCalCurSkuIdToUpdate";
            }

            @Override // X.AbstractC354900Doz
            public final void LJ(C354880Dox eventData) throws Exception {
                Object obj;
                String str;
                Map map;
                Object objCreateFailure;
                Map map2;
                Object obj2;
                boolean zBooleanValue;
                Object obj3;
                String str2;
                String str3;
                Object obj4;
                Map map3;
                String str4;
                Integer num;
                boolean z;
                String str5;
                Map mutableMap;
                Map map4;
                Boolean bool;
                Intrinsics.checkNotNullParameter(eventData, "eventData");
                Map<String, Object> mapLIZ = eventData.LIZ();
                if (mapLIZ != null) {
                    obj = mapLIZ.get("next_event");
                } else {
                    obj = null;
                }
                if (obj instanceof String) {
                    str = (String) obj;
                } else {
                    str = null;
                }
                String str6 = "";
                if (str == null) {
                    str = "";
                }
                Map<String, Object> mapLJ = eventData.LJ();
                if (mapLJ == null) {
                    mapLJ = MapsKt__MapsKt.emptyMap();
                }
                SkuYataSpecFieldVO skuYataSpecFieldVOLIZ = C352950Dlq.LIZ(mapLJ);
                Object objLIZIZ = this.LIZ.LIZLLL.LIZJ().LIZIZ("sku_info_map");
                if (objLIZIZ instanceof Map) {
                    map = (Map) objLIZIZ;
                } else {
                    map = null;
                }
                try {
                    objCreateFailure = (Map) GsonHelper.get().fromJson(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(C599702Fk.LIZIZ(map)), new TypeToken<Map<String, ? extends Sku>>() { // from class: X.0DoU
                    }.getType());
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.sh.abscontainer.commonbiz.customevent.SelfCalCurSkuIdToUpdateEvent", "gskuima", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (Result.m1872isFailureimpl(objCreateFailure) && ECAppInfoService.INSTANCE.isDebugOrLocalTest()) {
                    Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                    if (thM1869exceptionOrNullimpl == null) {
                        throw new Exception("getSkuInfoMap数据解析失败");
                    }
                    throw thM1869exceptionOrNullimpl;
                }
                if (Result.m1872isFailureimpl(objCreateFailure)) {
                    objCreateFailure = null;
                }
                Map mapEmptyMap = (Map) objCreateFailure;
                if (mapEmptyMap == null) {
                    mapEmptyMap = MapsKt__MapsKt.emptyMap();
                }
                Object objLIZIZ2 = this.LIZ.LIZLLL.LIZJ().LIZIZ("default_spec_item_status");
                if (objLIZIZ2 instanceof Map) {
                    map2 = (Map) objLIZIZ2;
                } else {
                    map2 = null;
                }
                if (map2 != null) {
                    obj2 = map2.get("spec_item_can_select");
                } else {
                    obj2 = null;
                }
                if ((obj2 instanceof Boolean) && (bool = (Boolean) obj2) != null) {
                    zBooleanValue = bool.booleanValue();
                } else {
                    zBooleanValue = false;
                }
                if (map2 != null) {
                    obj3 = map2.get("spec_item_status");
                } else {
                    obj3 = null;
                }
                if (obj3 instanceof String) {
                    str2 = (String) obj3;
                } else {
                    str2 = null;
                }
                if (str2 == null) {
                    str2 = "0";
                }
                C354620DoX c354620DoX = new C354620DoX(zBooleanValue, str2);
                Object objLIZIZ3 = this.LIZ.LIZLLL.LIZJ().LIZIZ("default_cover");
                if (objLIZIZ3 instanceof String) {
                    str3 = (String) objLIZIZ3;
                } else {
                    str3 = null;
                }
                Map<String, C353180DmD> mapLIZ2 = new SkuCommonSpecCalcHelper(mapEmptyMap, skuYataSpecFieldVOLIZ, c354620DoX).LIZ();
                Map<String, Object> mapLJ2 = eventData.LJ();
                if (mapLJ2 != null) {
                    obj4 = mapLJ2.get("spec_items_state");
                } else {
                    obj4 = null;
                }
                if (obj4 instanceof Map) {
                    map3 = (Map) obj4;
                } else {
                    map3 = null;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                if (map3 != null) {
                    for (Map.Entry entry : map3.entrySet()) {
                        LinkedHashMap linkedHashMap2 = (LinkedHashMap) mapLIZ2;
                        C353180DmD c353180DmD = (C353180DmD) linkedHashMap2.get(entry.getKey());
                        if (c353180DmD != null) {
                            z = c353180DmD.LIZ;
                        } else {
                            z = true;
                        }
                        C353180DmD c353180DmD2 = (C353180DmD) linkedHashMap2.get(entry.getKey());
                        if (c353180DmD2 == null || (str5 = c353180DmD2.LIZIZ) == null) {
                            str5 = "0";
                        }
                        Object value = entry.getValue();
                        if ((value instanceof Map) && (map4 = (Map) value) != null && (mutableMap = MapsKt__MapsKt.toMutableMap(map4)) != null) {
                            mutableMap.put("spec_item_can_select", Boolean.valueOf(z));
                            mutableMap.put("spec_item_status", str5);
                        } else {
                            mutableMap = null;
                        }
                        linkedHashMap.put(entry.getKey(), mutableMap);
                    }
                }
                Object objLIZIZ4 = this.LIZ.LIZLLL.LIZJ().LIZIZ("layout_optimize");
                if ((objLIZIZ4 instanceof Integer) && (num = (Integer) objLIZIZ4) != null && num.intValue() > 0) {
                    str4 = (String) skuYataSpecFieldVOLIZ.LJFF.getValue();
                } else {
                    str4 = (String) skuYataSpecFieldVOLIZ.LJ.getValue();
                }
                String str7 = (String) skuYataSpecFieldVOLIZ.LIZLLL.getValue();
                String str8 = (String) skuYataSpecFieldVOLIZ.LJII.getValue();
                if (str8 != null && !StringsKt__StringsKt.isBlank(str8) && str8 != null) {
                    str3 = str8;
                } else if (str3 == null) {
                    str3 = "";
                }
                C352940Dlp c352940Dlp = new C352940Dlp(str7, str4, (String) skuYataSpecFieldVOLIZ.LJI.getValue(), str3, linkedHashMap);
                Map<String, ? extends Object> mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to("next_sku_id", c352940Dlp.LIZ), TuplesKt.to("next_specs_content", c352940Dlp.LIZIZ), TuplesKt.to("next_pic_spec_item_id", c352940Dlp.LIZJ), TuplesKt.to("next_head_img", c352940Dlp.LIZLLL), TuplesKt.to("spec_items_state", c352940Dlp.LJ));
                InterfaceC355370Dpk interfaceC355370DpkLIZJ = this.LIZ.LIZLLL.LIZJ();
                View viewLJI = eventData.LJI();
                String strLJFF = eventData.LJFF();
                if (strLJFF != null) {
                    str6 = strLJFF;
                }
                interfaceC355370DpkLIZJ.LJII(viewLJI, str6, str, mapMapOf, "SkuCommonCalCurSkuIdResultFunction");
                eventData.LIZIZ(new C354910Dp0(30, null, null, true, false));
            }
        }, new AbstractC354900Doz<STATE, PROPS>(containerContext) { // from class: X.0DpJ
            public final String LIZIZ;

            @Override // X.AbstractC354900Doz
            public final String LIZLLL() {
                return this.LIZIZ;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(containerContext);
                Intrinsics.checkNotNullParameter(containerContext, "containerContext");
                this.LIZIZ = "selfOpenDetail";
            }

            @Override // X.AbstractC354900Doz
            public final void LJ(C354880Dox eventData) {
                Object obj;
                String queryParam;
                Object obj2;
                String str;
                Object obj3;
                Map mapEmptyMap;
                Intrinsics.checkNotNullParameter(eventData, "eventData");
                Map<String, Object> mapLIZ = eventData.LIZ();
                if (mapLIZ != null) {
                    obj = mapLIZ.get("schema");
                } else {
                    obj = null;
                }
                if (!(obj instanceof String) || (queryParam = (String) obj) == null) {
                    queryParam = this.LIZ.LIZJ.LIZ.getSchemaModel().getQueryParam("detail_url");
                }
                if (mapLIZ != null) {
                    obj2 = mapLIZ.get("btm");
                } else {
                    obj2 = null;
                }
                if (obj2 instanceof String) {
                    str = (String) obj2;
                    if (str != null) {
                        StringsKt__StringsKt.isBlank(str);
                    }
                } else {
                    str = null;
                }
                if (queryParam != null) {
                    if (mapLIZ != null) {
                        obj3 = mapLIZ.get("update_params");
                    } else {
                        obj3 = null;
                    }
                    if (!(obj3 instanceof Map) || (mapEmptyMap = (Map) obj3) == null) {
                        mapEmptyMap = MapsKt__MapsKt.emptyMap();
                    }
                    queryParam = CommonHandleSchemaUtils.LIZ(C02TR.LIZ(queryParam, mapEmptyMap), str, null, this.LIZ.LJFF);
                }
                String queryParam2 = this.LIZ.LIZJ.LIZ.getSchemaModel().getQueryParam("scene_type");
                if (Intrinsics.areEqual(queryParam2, "201")) {
                    if (queryParam != null) {
                        C332270Cta c332270Cta = C332270Cta.LIZ;
                        Activity containerContext2 = this.LIZ.LJFF.getContainerContext();
                        c332270Cta.getClass();
                        Activity activityLIZ = C332270Cta.LIZ(containerContext2);
                        if (activityLIZ != null) {
                            ECRouterService.INSTANCE.openAllSchema(queryParam, activityLIZ);
                        }
                    }
                } else if (!Intrinsics.areEqual(queryParam2, "202")) {
                    C332270Cta c332270Cta2 = C332270Cta.LIZ;
                    Activity containerContext3 = this.LIZ.LJFF.getContainerContext();
                    c332270Cta2.getClass();
                    Activity activityLIZ2 = C332270Cta.LIZ(containerContext3);
                    if (activityLIZ2 != null && queryParam != null) {
                        C348050Ddw.LIZ(new ALambdaS891S0100000_7(activityLIZ2, 64), queryParam, AFLambdaS303S0000000_7.get$arr$(256));
                    }
                }
                eventData.LIZIZ(new C354910Dp0(30, null, null, true, false));
            }
        }, new AbstractC354900Doz<STATE, C355230DpW>(containerContext) { // from class: X.0DpL
            public final String LIZIZ;

            @Override // X.AbstractC354900Doz
            public final String LIZLLL() {
                return this.LIZIZ;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(containerContext);
                Intrinsics.checkNotNullParameter(containerContext, "containerContext");
                this.LIZIZ = "selfOpenSkuSchema";
            }

            /* JADX WARN: Removed duplicated region for block: B:37:0x007f  */
            /* JADX WARN: Removed duplicated region for block: B:60:0x00f5  */
            @Override // X.AbstractC354900Doz
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LJ(X.C354880Dox r8) throws org.json.JSONException {
                /*
                    Method dump skipped, instructions count: 264
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C355120DpL.LJ(X.0Dox):void");
            }
        }, new AbstractC354900Doz<STATE, PROPS>(containerContext) { // from class: X.0DpF
            public final String LIZIZ;

            @Override // X.AbstractC354900Doz
            public final String LIZLLL() {
                return this.LIZIZ;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(containerContext);
                Intrinsics.checkNotNullParameter(containerContext, "containerContext");
                this.LIZIZ = "selfExposePayCashierBar";
            }

            @Override // X.AbstractC354900Doz
            public final void LJ(C354880Dox eventData) {
                Map linkedHashMap;
                String key;
                Map<String, ? extends Object> linkedHashMap2;
                View viewLIZ;
                List<View> children;
                View view;
                ISlcTextView iSlcTextView;
                Map map;
                Intrinsics.checkNotNullParameter(eventData, "eventData");
                Map<String, Object> mapLIZ = eventData.LIZ();
                if (mapLIZ == null || (linkedHashMap = MapsKt__MapsKt.toMutableMap(mapLIZ)) == null) {
                    linkedHashMap = new LinkedHashMap();
                }
                String strValueOf = String.valueOf(linkedHashMap.get("slice_key"));
                List<C0E6Y> listLJIILLIIL = this.LIZ.LIZLLL.LIZJ().LIZ().LJIILLIIL("footer");
                Integer numValueOf = null;
                if (listLJIILLIIL != null) {
                    Iterator<C0E6Y> it = listLJIILLIIL.iterator();
                    int i = 0;
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        InterfaceC363410E6m nodeInfo = it.next().getNodeInfo();
                        if (nodeInfo != null && (key = nodeInfo.getKey()) != null && StringsKt__StringsKt.contains$default((CharSequence) key, (CharSequence) strValueOf, false, 2, (Object) null)) {
                            if (i >= 0) {
                                String strValueOf2 = String.valueOf(linkedHashMap.get("event_name"));
                                Object obj = linkedHashMap.get("params");
                                if (!(obj instanceof Map) || (map = (Map) obj) == null || (linkedHashMap2 = MapsKt__MapsKt.toMutableMap(map)) == null) {
                                    linkedHashMap2 = new LinkedHashMap<>();
                                }
                                AbstractC356380DrN abstractC356380DrN = this.LIZ.LJ.LJI.get(WidgetName.FOOTER.getValue());
                                if (abstractC356380DrN != null) {
                                    viewLIZ = abstractC356380DrN.LIZ();
                                } else {
                                    viewLIZ = null;
                                }
                                if ((viewLIZ instanceof ViewGroup) && viewLIZ != null && (children = ViewKt.getChildren(viewLIZ)) != null && (view = (View) CollectionsKt___CollectionsKt.getOrNull(children, i)) != null) {
                                    KeyEvent.Callback callbackFindViewBySliceKey = this.LIZ.LIZLLL.LIZIZ().findViewBySliceKey(view, strValueOf);
                                    if ((callbackFindViewBySliceKey instanceof ISlcTextView) && (iSlcTextView = (ISlcTextView) callbackFindViewBySliceKey) != null) {
                                        numValueOf = Integer.valueOf(iSlcTextView.getSlcLineCount());
                                    }
                                    if (C337620D5h.LJI(numValueOf) > 1) {
                                        linkedHashMap2.put("is_new_line", 1);
                                    }
                                    this.LIZ.LIZLLL.LIZ().LIZ(strValueOf2, linkedHashMap2);
                                    eventData.LIZIZ(new C354910Dp0(30, null, null, true, false));
                                    return;
                                }
                                eventData.LIZIZ(new C354910Dp0(20, "targetView is null", null, false, false));
                                return;
                            }
                        } else {
                            i++;
                        }
                    }
                }
                eventData.LIZIZ(new C354910Dp0(20, "targetIndex<0", null, false, false));
            }
        }, new AbstractC354900Doz<STATE, PROPS>(containerContext) { // from class: X.0Dpe
            public final String LIZIZ;

            @Override // X.AbstractC354900Doz
            public final String LIZLLL() {
                return this.LIZIZ;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(containerContext);
                Intrinsics.checkNotNullParameter(containerContext, "containerContext");
                this.LIZIZ = "selfOpenCoupon";
            }

            @Override // X.AbstractC354900Doz
            public final void LJ(C354880Dox eventData) {
                Object obj;
                String str;
                Object obj2;
                Intrinsics.checkNotNullParameter(eventData, "eventData");
                Map<String, Object> mapLIZ = eventData.LIZ();
                String str2 = null;
                if (mapLIZ != null) {
                    obj = mapLIZ.get("schema");
                } else {
                    obj = null;
                }
                if (!(obj instanceof String) || (str = (String) obj) == null) {
                    str = "";
                }
                Map<String, Object> mapLIZ2 = eventData.LIZ();
                if (mapLIZ2 != null) {
                    obj2 = mapLIZ2.get("btm");
                } else {
                    obj2 = null;
                }
                if ((obj2 instanceof String) && (str2 = (String) obj2) != null) {
                    StringsKt__StringsKt.isBlank(str2);
                }
                C348050Ddw.LIZ(new ALambdaS32S2100000_7(str, str2, (String) this, (C355310Dpe<InterfaceC354840Dot, C355810DqS>) 1), str, AFLambdaS303S0000000_7.get$arr$(255));
                eventData.LIZIZ(new C354910Dp0(30, null, null, true, false));
            }
        }, new AbstractC354900Doz<STATE, PROPS>(containerContext) { // from class: X.0DoI
            public final String LIZIZ;

            @Override // X.AbstractC354900Doz
            public final String LIZLLL() {
                return this.LIZIZ;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(containerContext);
                Intrinsics.checkNotNullParameter(containerContext, "containerContext");
                this.LIZIZ = "selfPreviewImg";
            }

            /* JADX WARN: Type inference failed for: r0v58, types: [T, java.lang.String] */
            @Override // X.AbstractC354900Doz
            public final void LJ(C354880Dox eventData) {
                InterfaceC354600DoV interfaceC354600DoV;
                Map<String, Object> mapEmptyMap;
                List list;
                Object obj;
                int iIntValue;
                Object obj2;
                final String str;
                Object obj3;
                Boolean bool;
                String str2;
                Object obj4;
                Object obj5;
                String str3;
                Object obj6;
                String str4;
                Object obj7;
                String str5;
                Map map;
                Map map2;
                Map map3;
                Map map4;
                ?? selectedSpecItemId;
                Intrinsics.checkNotNullParameter(eventData, "eventData");
                List<InterfaceC354600DoV> nodeListFilterFields = this.LIZ.LIZLLL.LIZJ().getNodeListFilterFields(AFLambdaS359S0000000_7.get$arr$(58));
                Object obj8 = null;
                if (nodeListFilterFields != null) {
                    interfaceC354600DoV = (InterfaceC354600DoV) CollectionsKt___CollectionsKt.firstOrNull((List) nodeListFilterFields);
                } else {
                    interfaceC354600DoV = null;
                }
                if (interfaceC354600DoV == null || (mapEmptyMap = interfaceC354600DoV.LIZIZ()) == null) {
                    mapEmptyMap = MapsKt__MapsKt.emptyMap();
                }
                SkuYataSpecFieldVO skuYataSpecFieldVOLIZ = C352950Dlq.LIZ(mapEmptyMap);
                final Map<String, C353150DmA> mapLJFF = skuYataSpecFieldVOLIZ.LJFF();
                Map<String, SpecState> mapLJII = skuYataSpecFieldVOLIZ.LJII();
                final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                SpecState specState = mapLJII.get("0");
                if (specState != null && (selectedSpecItemId = specState.getSelectedSpecItemId()) != 0) {
                    objectRef.element = selectedSpecItemId;
                }
                final ArrayList arrayList = new ArrayList();
                Object objLIZIZ = this.LIZ.LIZLLL.LIZJ().LIZIZ("preview_img_list");
                if (objLIZIZ instanceof List) {
                    list = (List) objLIZIZ;
                } else {
                    list = null;
                }
                final String str6 = "";
                if (list != null) {
                    for (Object obj9 : list) {
                        boolean z = obj9 instanceof Map;
                        if (z && (map4 = (Map) obj9) != null) {
                            obj4 = map4.get("img");
                        } else {
                            obj4 = null;
                        }
                        if ((obj4 instanceof Map) && (map3 = (Map) obj4) != null) {
                            obj5 = map3.get("url");
                        } else {
                            obj5 = null;
                        }
                        if (obj5 instanceof String) {
                            str3 = (String) obj5;
                        } else {
                            str3 = null;
                        }
                        if (z && (map2 = (Map) obj9) != null) {
                            obj6 = map2.get("spec_name");
                        } else {
                            obj6 = null;
                        }
                        if (obj6 instanceof String) {
                            str4 = (String) obj6;
                        } else {
                            str4 = null;
                        }
                        if (z && (map = (Map) obj9) != null) {
                            obj7 = map.get("spec_item_id");
                        } else {
                            obj7 = null;
                        }
                        if (obj7 instanceof String) {
                            str5 = (String) obj7;
                        } else {
                            str5 = null;
                        }
                        if (str3 == null) {
                            str3 = "";
                        }
                        if (str4 == null) {
                            str4 = "";
                        }
                        if (str5 == null) {
                            str5 = "";
                        }
                        arrayList.add(new C353130Dm8(str3, str4, str5));
                    }
                }
                Map<String, Object> mapLIZJ = eventData.LIZJ();
                if (mapLIZJ != null) {
                    obj = mapLIZJ.get("cur_pic_spec_item_id");
                } else {
                    obj = null;
                }
                if (!(obj instanceof String)) {
                    obj = null;
                }
                final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
                objectRef2.element = objectRef.element;
                Iterator it = arrayList.iterator();
                boolean zBooleanValue = false;
                int i = 0;
                while (true) {
                    if (it.hasNext()) {
                        if (Intrinsics.areEqual(((C353130Dm8) it.next()).LIZJ, obj)) {
                            break;
                        } else {
                            i++;
                        }
                    } else {
                        i = -1;
                        break;
                    }
                }
                Integer numValueOf = Integer.valueOf(i);
                if (numValueOf.intValue() >= 0) {
                    iIntValue = numValueOf.intValue();
                } else {
                    iIntValue = 0;
                }
                Map<String, Object> mapLIZ = eventData.LIZ();
                if (mapLIZ != null) {
                    obj2 = mapLIZ.get("next_trigger");
                } else {
                    obj2 = null;
                }
                if (!(obj2 instanceof String) || (str = (String) obj2) == null) {
                    str = "";
                }
                Map<String, Object> mapLIZ2 = eventData.LIZ();
                if (mapLIZ2 != null) {
                    obj3 = mapLIZ2.get("render_node_key");
                } else {
                    obj3 = null;
                }
                if ((obj3 instanceof String) && (str2 = (String) obj3) != null) {
                    str6 = str2;
                }
                InterfaceC291580BOf interfaceC291580BOf = new InterfaceC291580BOf(this) { // from class: X.0DoR
                    public final /* synthetic */ C354470DoI<InterfaceC355760DqN, C355810DqS> a;

                    {
                        this.a = this;
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // X.InterfaceC291580BOf
                    public final void doEventTrack(String str7, Map<String, Object> params) {
                        Intrinsics.checkNotNullParameter(params, "params");
                        C355590Dq6 c355590Dq6LIZ = this.a.LIZ.LIZLLL.LIZ();
                        if (!TypeIntrinsics.isMutableMap(params)) {
                            params = MapsKt__MapsKt.emptyMap();
                        }
                        c355590Dq6LIZ.LIZ("gallery_viewer_module_show", params);
                    }
                };
                Activity containerContext2 = this.LIZ.LJFF.getContainerContext();
                Map<String, Object> mapLIZ3 = eventData.LIZ();
                if (mapLIZ3 != null) {
                    obj8 = mapLIZ3.get("show_detail_entrance");
                }
                if ((obj8 instanceof Boolean) && (bool = (Boolean) obj8) != null) {
                    zBooleanValue = bool.booleanValue();
                }
                GalleryViewerV2 galleryViewerV2 = new GalleryViewerV2(containerContext2, interfaceC291580BOf, zBooleanValue, new C0DS8());
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    C353130Dm8 c353130Dm8 = (C353130Dm8) it2.next();
                    GalleryMediaModel galleryMediaModel = new GalleryMediaModel();
                    galleryMediaModel.setUrl(c353130Dm8.LIZ);
                    arrayList2.add(galleryMediaModel);
                }
                galleryViewerV2.setMedias(arrayList2);
                C291590BOg titleIndicator = galleryViewerV2.getTitleIndicator();
                ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                Iterator it3 = arrayList.iterator();
                while (it3.hasNext()) {
                    arrayList3.add(((C353130Dm8) it3.next()).LIZIZ);
                }
                titleIndicator.setData(arrayList3);
                galleryViewerV2.getIndexIndicator().setOnClickDetailButton(new ALambdaS532S0200000_7(galleryViewerV2, (GalleryViewerV2) this, (C354470DoI<InterfaceC355760DqN, C355810DqS>) 31));
                galleryViewerV2.setOnDismissListener(new OnDismissListener(this) { // from class: X.0DoJ
                    public final /* synthetic */ C354470DoI<InterfaceC355760DqN, C355810DqS> LIZ;

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Removed duplicated region for block: B:12:0x0054  */
                    @Override // com.bytedance.android.ui.ec.widget.photodraweeview.OnDismissListener
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void onDismiss(int r9) {
                        /*
                            r8 = this;
                            X.0DoI<X.0DqN, X.0DqS> r0 = r8.LIZ
                            X.0Dq2<STATE extends X.0Dot, PROPS extends X.0DqS> r0 = r0.LIZ
                            X.0Dq4 r0 = r0.LIZLLL
                            X.0Dq6 r3 = r0.LIZ()
                            r0 = 2
                            kotlin.Pair[] r2 = new kotlin.Pair[r0]
                            java.lang.String r1 = "enter_method_pic"
                            java.lang.String r0 = "product_infolayer"
                            kotlin.Pair r1 = kotlin.TuplesKt.to(r1, r0)
                            r0 = 0
                            r2[r0] = r1
                            int r0 = r9 + 1
                            java.lang.String r1 = java.lang.String.valueOf(r0)
                            java.lang.String r0 = "item_order"
                            kotlin.Pair r1 = kotlin.TuplesKt.to(r0, r1)
                            r0 = 1
                            r2[r0] = r1
                            java.util.Map r1 = kotlin.collections.MapsKt.mapOf(r2)
                            java.lang.String r0 = "slide_product_big_picture"
                            r3.LIZ(r0, r1)
                            java.util.List<X.0Dm8> r0 = r2
                            java.lang.Object r0 = kotlin.collections.CollectionsKt.getOrNull(r0, r9)
                            X.0Dm8 r0 = (X.C353130Dm8) r0
                            if (r0 == 0) goto L54
                            java.lang.String r1 = r0.LIZJ
                            if (r1 == 0) goto L54
                            boolean r0 = kotlin.text.StringsKt.isBlank(r1)
                            if (r0 != 0) goto L54
                            java.util.Map<java.lang.String, X.0DmA> r0 = r3
                            java.lang.Object r0 = r0.get(r1)
                            X.0DmA r0 = (X.C353150DmA) r0
                            if (r0 == 0) goto L58
                            boolean r0 = r0.LIZ()
                            if (r0 != 0) goto L58
                        L54:
                            kotlin.jvm.internal.Ref$ObjectRef<java.lang.String> r0 = r4
                            T r1 = r0.element
                        L58:
                            kotlin.jvm.internal.Ref$ObjectRef<java.lang.String> r0 = r5
                            T r0 = r0.element
                            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                            if (r0 != 0) goto L88
                            kotlin.jvm.internal.Ref$ObjectRef<java.lang.String> r0 = r5
                            r0.element = r1
                            X.0DoI<X.0DqN, X.0DqS> r0 = r8.LIZ
                            X.0Dq2<STATE extends X.0Dot, PROPS extends X.0DqS> r0 = r0.LIZ
                            X.0Dq4 r0 = r0.LIZLLL
                            X.0Dpk r2 = r0.LIZJ()
                            r3 = 0
                            java.lang.String r4 = r6
                            java.lang.String r5 = r7
                            if (r1 != 0) goto L79
                            java.lang.String r1 = ""
                        L79:
                            java.lang.String r0 = "spec_item_id"
                            kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r1)
                            java.util.Map r6 = kotlin.collections.MapsKt.mapOf(r0)
                            java.lang.String r7 = "SkuCommonPreviewImgFunction"
                            r2.LJII(r3, r4, r5, r6, r7)
                        L88:
                            return
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C354480DoJ.onDismiss(int):void");
                    }

                    {
                        this.LIZ = this;
                    }
                });
                galleryViewerV2.show(iIntValue);
                eventData.LIZIZ(new C354910Dp0(30, null, null, true, false));
            }
        }, new AbstractC354900Doz<STATE, PROPS>(containerContext) { // from class: X.0Dp2
            public final String LIZIZ;

            @Override // X.AbstractC354900Doz
            public final String LIZLLL() {
                return this.LIZIZ;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(containerContext);
                Intrinsics.checkNotNullParameter(containerContext, "containerContext");
                this.LIZIZ = "selfSubmitBtnClick";
            }

            @Override // X.AbstractC354900Doz
            public final void LJ(C354880Dox eventData) {
                Intrinsics.checkNotNullParameter(eventData, "eventData");
                ((InterfaceC355460Dpt) this.LIZ.LIZ).LJI().LIZJ(new AbstractC354730Doi() { // from class: X.0Doo
                });
                eventData.LIZIZ(new C354910Dp0(30, null, null, true, false));
            }
        }});
    }

    @Override // com.bytedance.android.shopping.abscontainer.arch.platform.container.PlatformPanelContainer, X.InterfaceC356610Drk
    public C355560Dq3 initView(ConstraintLayout rootView) {
        Window window;
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Dialog dialog = getDialog();
        if (dialog != null) {
            window = dialog.getWindow();
        } else {
            window = null;
        }
        Context context = rootView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        PluginResourcesKt.inflate(context, R.layout.__res_0x7f0d351f, rootView, true);
        RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.a0c);
        Intrinsics.checkNotNull(recyclerView);
        C355290Dpc c355290Dpc = new C355290Dpc(recyclerView);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.sy6);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.hte);
        LinearLayout linearLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.guv);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.c9__res_0x7f0a1940);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.hk8);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.f39);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id._004_res_0x7f0aafbc);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.klg);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.qjx);
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.m9q);
        FrameLayout frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.ub_);
        SlcDisplayMetrics displayMetrics = PlatformSliceSDK.LIZ(C351960DkF.LIZ());
        final PlatformLoadingView platformLoadingView = (PlatformLoadingView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.loading_view);
        platformLoadingView.getClass();
        Intrinsics.checkNotNullParameter(displayMetrics, "displayMetrics");
        C048H c048h = platformLoadingView.c;
        ViewGroup.LayoutParams layoutParams = c048h.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = SlcDimensExtensionsKt.slcDp((Number) 24, displayMetrics);
            layoutParams.height = SlcDimensExtensionsKt.slcDp((Number) 28, displayMetrics);
        } else {
            layoutParams = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c048h, layoutParams);
        SimpleDraweeView simpleDraweeView = platformLoadingView.e;
        ViewGroup.LayoutParams layoutParams2 = simpleDraweeView.getLayoutParams();
        if (layoutParams2 != null) {
            layoutParams2.height = SlcDimensExtensionsKt.slcDp((Number) 64, displayMetrics);
        } else {
            layoutParams2 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(simpleDraweeView, layoutParams2);
        Intrinsics.checkNotNull(platformLoadingView);
        AbstractC356090Dqu abstractC356090Dqu = new AbstractC356090Dqu(platformLoadingView) { // from class: X.0DqZ
            public final PlatformLoadingView LIZIZ;

            @Override // X.AbstractC356380DrN
            public final View LIZ() {
                return this.LIZIZ;
            }

            @Override // X.AbstractC356090Dqu
            public final void LIZIZ(C354970Dp6 viewModel) {
                Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                this.LIZIZ.setState(viewModel);
            }

            /* JADX WARN: Illegal instructions before constructor call */
            {
                Intrinsics.checkNotNullParameter(platformLoadingView, "loadingView");
                Context context2 = platformLoadingView.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                super(context2);
                this.LIZIZ = platformLoadingView;
            }
        };
        final PlatformErrorView platformErrorView = (PlatformErrorView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.hvz);
        platformErrorView.D1(displayMetrics);
        Intrinsics.checkNotNull(platformErrorView);
        AbstractC355910Dqc abstractC355910Dqc = new AbstractC355910Dqc(platformErrorView) { // from class: X.0Dp8
            public final PlatformErrorView LIZIZ;

            @Override // X.AbstractC356380DrN
            public final View LIZ() {
                return this.LIZIZ;
            }

            @Override // X.AbstractC355910Dqc
            public final void LIZIZ(Function0<Unit> callback) {
                Intrinsics.checkNotNullParameter(callback, "callback");
                this.LIZIZ.setOnCloseClickCallback(callback);
            }

            @Override // X.AbstractC355910Dqc
            public final void LIZJ(Function0<Unit> callback) {
                Intrinsics.checkNotNullParameter(callback, "callback");
                this.LIZIZ.setOnRetryClickedCallback(callback);
            }

            @Override // X.AbstractC355910Dqc
            public final void LIZLLL(C354960Dp5 viewModel) {
                Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                this.LIZIZ.setState(viewModel);
            }

            /* JADX WARN: Illegal instructions before constructor call */
            {
                Intrinsics.checkNotNullParameter(platformErrorView, "errorView");
                Context context2 = platformErrorView.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                super(context2);
                this.LIZIZ = platformErrorView;
            }
        };
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.z2p);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10, new View.OnClickListener() { // from class: X.0D5P
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, C0D5P.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(C0D5P c0d5p, View view) {
                String simpleName;
                IDebugShoppingService iDebugShoppingServiceDebugShopping;
                c0d5p.getClass();
                IECLocalService eCLocalService = ECLocalService.INSTANCE.getInstance();
                if (eCLocalService != null && (iDebugShoppingServiceDebugShopping = eCLocalService.debugShopping()) != null) {
                    iDebugShoppingServiceDebugShopping.openDebugPanel(OpenDebugPanelSource.BUYNOW);
                }
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(c0d5p.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.sh.skubuy.pla.con.SkuBuyPageStructLayout$composeLayout$1", "com_bytedance_android_shopping_skubuy_platform_container_SkuBuyPageStructLayout$composeLayout$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10);
        if (ECAppInfoService.INSTANCE.isDebugOrLocalTest()) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10.setVisibility(0);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10.setVisibility(8);
        }
        Map mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to(ContainerName.HEADER.getValue(), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2), TuplesKt.to(ContainerName.FOOTER.getValue(), linearLayout), TuplesKt.to(ContainerName.CEILING.getValue(), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3), TuplesKt.to(ContainerName.GUIDE.getValue(), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4), TuplesKt.to(ContainerName.DIALOG.getValue(), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5), TuplesKt.to(ContainerName.TOP_STRAND.getValue(), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6), TuplesKt.to(ContainerName.HEADER_CEILING.getValue(), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7), TuplesKt.to(ContainerName.MASK.getValue(), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8));
        String value = WidgetName.MASK_BACKGROUND.getValue();
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        String value2 = WidgetName.MASK_LAYER.getValue();
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8);
        String value3 = WidgetName.DIALOG.getValue();
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5);
        String value4 = WidgetName.TOP.getValue();
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6);
        String value5 = WidgetName.HEADER_CEILING.getValue();
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7);
        String value6 = WidgetName.HEADER.getValue();
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
        String value7 = WidgetName.FOOTER.getValue();
        Intrinsics.checkNotNull(linearLayout);
        String value8 = WidgetName.POPUP.getValue();
        Intrinsics.checkNotNull(frameLayout);
        String value9 = WidgetName.CONTENT.getValue();
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9);
        String value10 = WidgetName.GUIDE.getValue();
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4);
        C355560Dq3 c355560Dq3 = new C355560Dq3(recyclerView, mapMapOf, frameLayout, true, abstractC356090Dqu, abstractC355910Dqc, MapsKt__MapsKt.mapOf(TuplesKt.to(value, new C356110Dqw(window, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById)), TuplesKt.to(WidgetName.BODY.getValue(), c355290Dpc), TuplesKt.to(value2, new C355770DqO(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8)), TuplesKt.to(value3, new C355770DqO(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5)), TuplesKt.to(value4, new C355770DqO(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6)), TuplesKt.to(value5, new C355770DqO(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7)), TuplesKt.to(value6, new C355770DqO(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2)), TuplesKt.to(value7, new C356120Dqx(linearLayout)), TuplesKt.to(value8, new C355770DqO(frameLayout)), TuplesKt.to(value9, new C355770DqO(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9) { // from class: X.0DrM
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9);
                Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "platformView");
            }
        }), TuplesKt.to(value10, new C355770DqO(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4))));
        this.layoutStruct = c355560Dq3;
        return c355560Dq3;
    }

    @Override // com.bytedance.android.shopping.abscontainer.arch.platform.container.PlatformPanelContainer, androidx.fragment.app.DialogFragment
    public void show(FragmentManager manager, String str) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        if (!manager.isStateSaved()) {
            super.show(manager, str);
        }
    }
}
