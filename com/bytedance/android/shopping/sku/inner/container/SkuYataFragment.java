package com.bytedance.android.shopping.sku.inner.container;

import X.C017Z;
import X.C0DU9;
import X.C0E64;
import X.C0E6Y;
import X.C1830000xc3;
import X.C1GLU;
import X.C332270Cta;
import X.C337620D5h;
import X.C349540DgL;
import X.C349880Dgt;
import X.C349900Dgv;
import X.C349910Dgw;
import X.C349920Dgx;
import X.C350570Di0;
import X.C351390DjK;
import X.C351410DjM;
import X.C351510DjW;
import X.C351930DkC;
import X.C352000DkJ;
import X.C353200DmF;
import X.C357840Dtj;
import X.C358600Dux;
import X.C363330E6e;
import X.C415730GBs;
import X.HandlerC361120Dz1;
import X.InterfaceC1896300zKz;
import X.InterfaceC20318814Vr;
import X.InterfaceC291580BOf;
import X.InterfaceC350000Dh5;
import X.InterfaceC351540DjZ;
import X.InterfaceC351700Djp;
import X.InterfaceC356450DrU;
import X.InterfaceC357650DtQ;
import X.InterfaceC357660DtR;
import X.InterfaceC363200E5r;
import X.InterfaceC363410E6m;
import X.InterpolatorC352610DlI;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS44S0100000_7;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.animation.TranslateAnimation;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDKWrapper;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.base.service.ECServiceManager;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.core.async.DisposableScope;
import com.bytedance.android.ec.core.async.IDisposableScope;
import com.bytedance.android.ec.core.hybrid.utils.ECLiveHybridUtil;
import com.bytedance.android.ec.core.jedi.ReflectViewModelFactory;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.core.utils.CarModelSelectInfo;
import com.bytedance.android.ec.core.utils.EventBusWrapper;
import com.bytedance.android.ec.core.utils.ScreenUtils;
import com.bytedance.android.ec.core.utils.UIUtils;
import com.bytedance.android.ec.hybrid.list.util.ECHybridGsonUtil;
import com.bytedance.android.ec.hybrid.list.util.ECHybridGsonUtilKt;
import com.bytedance.android.ec.local.api.IECLocalService;
import com.bytedance.android.ec.local.api.buynow.IDebugShoppingService;
import com.bytedance.android.ec.local.api.buynow.OpenDebugPanelSource;
import com.bytedance.android.ec.model.live.LiveClearScreenMode;
import com.bytedance.android.ec.model.live.LiveScreenMoveMode;
import com.bytedance.android.ec.model.response.ProductSelectPoiInfo;
import com.bytedance.android.ec.model.sku.HalfPageFloatContainerManager;
import com.bytedance.android.ec.model.sku.SkuParams;
import com.bytedance.android.ec.model.sku.SkuParamsKt;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.ec.sdk.helper.ECLocalService;
import com.bytedance.android.ec.yata.YaTaInstance;
import com.bytedance.android.ec.yata.common.popup.IPopupConfig;
import com.bytedance.android.ec.yata.common.protocol.data.NodeData;
import com.bytedance.android.ec.yata.event.common.AbsASyncHandleFunction;
import com.bytedance.android.ecom.arch.slice.render.SliceRender;
import com.bytedance.android.ecom.arch.slice.render.cache.BaseSlcPoolCreator;
import com.bytedance.android.ecom.arch.slice.render.context.SlcOnBlurAdapterInfo;
import com.bytedance.android.ecom.arch.slice.render.context.SlcRenderContext;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.api.IEShoppingService;
import com.bytedance.android.shopping.api.anchorv3.IEcTurnaroundService;
import com.bytedance.android.shopping.api.host.IEShoppingHostService;
import com.bytedance.android.shopping.api.preconnect.IPreConnectAbility;
import com.bytedance.android.shopping.api.preconnect.PreConnectAbilityExt;
import com.bytedance.android.shopping.data.api.IECBuyNowService;
import com.bytedance.android.shopping.sku.common.ability.SkuAbilityType;
import com.bytedance.android.shopping.sku.common.ability.SkuCommonAbility;
import com.bytedance.android.shopping.sku.common.controller.SkuHandleEventOpportunity;
import com.bytedance.android.shopping.sku.common.monitor.chain.SkuYataAddCartChain;
import com.bytedance.android.shopping.sku.common.monitor.chain.SkuYataAptChain;
import com.bytedance.android.shopping.sku.common.monitor.chain.SkuYataOpenSkuChain;
import com.bytedance.android.shopping.sku.common.monitor.error.SkuErrorMonitorType;
import com.bytedance.android.shopping.sku.common.monitor.error.SkuRunCatchExtKt;
import com.bytedance.android.shopping.sku.common.monitor.fps.SkuYataFpsMonitor;
import com.bytedance.android.shopping.sku.common.utils.SkuCommonLog;
import com.bytedance.android.shopping.sku.common.utils.SkuCommonThreadUtils;
import com.bytedance.android.shopping.sku.inner.container.SkuYataFragment;
import com.bytedance.android.shopping.sku.inner.controller.SkuYataAssembleDataController;
import com.bytedance.android.shopping.sku.inner.controller.SkuYataEventController;
import com.bytedance.android.shopping.sku.inner.controller.SkuYataPanelSizeController;
import com.bytedance.android.shopping.sku.inner.controller.SkuYataRecyclerBottomSheetController;
import com.bytedance.android.shopping.sku.inner.controller.SkuYataSliceServerTimeController;
import com.bytedance.android.shopping.sku.inner.controller.SkuYataStatusController;
import com.bytedance.android.shopping.sku.inner.function.base.SkuYataAutoApplyCouponFunction;
import com.bytedance.android.shopping.sku.inner.function.base.SkuYataCalCurSkuIdToUpdateFunction;
import com.bytedance.android.shopping.sku.inner.function.base.SkuYataDelayFunction;
import com.bytedance.android.shopping.sku.inner.function.base.SkuYataPollQueueEvents;
import com.bytedance.android.shopping.sku.inner.function.base.SkuYataPreviewImgFunction;
import com.bytedance.android.shopping.sku.inner.function.base.SkuYataSaveSpecShowModeFunction;
import com.bytedance.android.shopping.sku.inner.function.base.SkuYataToastFunction;
import com.bytedance.android.shopping.sku.inner.function.base.SkuYataUpdateCommonEventParams;
import com.bytedance.android.shopping.sku.inner.function.base.SkuYataUpdateLocalCommonEventParams;
import com.bytedance.android.shopping.sku.inner.repo.SkuYataQueryFetcher;
import com.bytedance.android.shopping.sku.inner.repo.SkuYataQueryFetcherHolder;
import com.bytedance.android.shopping.sku.inner.slice.SkuYataTemplateManager;
import com.bytedance.android.shopping.sku.inner.tracker.SkuYataTracker;
import com.bytedance.android.shopping.sku.inner.yata.abilities.SkuYataAbilityProvider;
import com.bytedance.android.shopping.sku.params.schema.SkuSchemaParams;
import com.bytedance.android.shopping.yata.init.YataBuilderManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.fastgjson.FastJSONObject;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.jedi.arch.Async;
import com.bytedance.jedi.arch.IReceiver;
import com.bytedance.jedi.arch.ISubscriber;
import com.bytedance.jedi.arch.IdentitySubscriber;
import com.bytedance.jedi.arch.JediView;
import com.bytedance.jedi.arch.JediViewModel;
import com.bytedance.jedi.arch.LifecycleOwnerHolder;
import com.bytedance.jedi.arch.Middleware;
import com.bytedance.jedi.arch.ReceiverHolder;
import com.bytedance.jedi.arch.State;
import com.bytedance.jedi.arch.SubscriptionConfig;
import com.bytedance.jedi.arch.Tuple1;
import com.bytedance.jedi.arch.Tuple2;
import com.bytedance.jedi.arch.Tuple3;
import com.bytedance.jedi.arch.Tuple4;
import com.bytedance.jedi.arch.Tuple5;
import com.bytedance.jedi.arch.ViewModelFactoryOwner;
import com.bytedance.jedi.arch.lifecycleAwareLazy;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.bytedance.vcloud.vctrace.BuildConfig;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.AFLambdaS359S0000000_7;
import kotlin.jvm.internal.AFLambdaS420S0000000_7;
import kotlin.jvm.internal.ALambdaS128S0400000_7;
import kotlin.jvm.internal.ALambdaS532S0200000_7;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.ALambdaS944S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.reflect.KProperty1;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class SkuYataFragment extends BottomSheetDialogFragment implements JediView, ViewModelFactoryOwner<ReflectViewModelFactory>, IDisposableScope, InterfaceC291580BOf, InterfaceC356450DrU, SceneInterface {
    public static final C349880Dgt Companion = new Object() { // from class: X.0Dgt
    };
    public final Lazy assembleDataController$delegate;
    public final Lazy btmPageFinder$delegate;
    public final Lazy eventController$delegate;
    public final Lazy floatViewController$delegate;
    public final Lazy panelSizeController$delegate;
    public final InterfaceC351700Djp skuCommonAbility;
    public InterfaceC351540DjZ skuPanelAction;
    public SlcRenderContext slcRenderContext;
    public final Lazy sliceServerTimeController$delegate;
    public final Lazy statusController$delegate;
    public Context tempContext;
    public final lifecycleAwareLazy viewModel$delegate;
    public final Lazy yataFunctionCenter$delegate;
    public YaTaInstance yataInstance;
    public final /* synthetic */ DisposableScope $$delegate_0 = new DisposableScope();
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public final ReflectViewModelFactory viewModelFactory = new ReflectViewModelFactory();

    @Override // com.bytedance.android.ec.core.async.IDisposableScope, X.InterfaceC325100Ci1
    public Disposable add(Disposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "disposable");
        this.$$delegate_0.add(disposable);
        return disposable;
    }

    @Override // com.bytedance.android.ec.core.async.IDisposableScope
    public void clearDisposable() {
        this.$$delegate_0.clearDisposable();
    }

    @Override // com.bytedance.android.ec.core.async.IDisposableScope
    public CompositeDisposable compositeDisposable() {
        return this.$$delegate_0.compositeDisposable();
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/shopping/sku/inner/container/SkuYataFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "SkuYataFragment";
    }

    public void onPopupDismiss(C0E6Y root, IPopupConfig config, Map<String, ? extends View> containerMap) {
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(containerMap, "containerMap");
    }

    public void onPopupShow(C0E6Y root, IPopupConfig config, Map<String, ? extends View> containerMap) {
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(containerMap, "containerMap");
    }

    public void onPopupWillDismiss(C0E6Y root, IPopupConfig config, Map<String, ? extends View> containerMap) {
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(containerMap, "containerMap");
    }

    @Override // com.bytedance.android.ec.core.async.IDisposableScope
    public void remove(Disposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "disposable");
        this.$$delegate_0.remove(disposable);
    }

    public final InterfaceC351700Djp getSkuCommonAbility() {
        return this.skuCommonAbility;
    }

    public final InterfaceC351540DjZ getSkuPanelAction() {
        return this.skuPanelAction;
    }

    public final SlcRenderContext getSlcRenderContext() {
        return this.slcRenderContext;
    }

    @Override // com.bytedance.jedi.arch.ViewModelFactoryOwner
    public ReflectViewModelFactory getViewModelFactory() {
        return this.viewModelFactory;
    }

    public final YaTaInstance getYataInstance() {
        return this.yataInstance;
    }

    @Override // X.InterfaceC356450DrU
    public LiveClearScreenMode liveClearScreenModeOnHover() {
        return LiveClearScreenMode.CLEAR_SCREEN_MODE_FULL;
    }

    @Override // X.InterfaceC356450DrU
    public LiveScreenMoveMode liveScreenMoveModeOnHover() {
        return LiveScreenMoveMode.LIVE_SCREEN_MOVE_UP;
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.LifecycleOwnerHolder
    public LifecycleOwner getLifecycleOwner() {
        JediView.DefaultImpls.getLifecycleOwner(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ISubscriber
    public LifecycleOwnerHolder getLifecycleOwnerHolder() {
        JediView.DefaultImpls.getLifecycleOwnerHolder(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ReceiverHolder
    public IdentitySubscriber getReceiver() {
        JediView.DefaultImpls.getReceiver(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ISubscriber
    public ReceiverHolder<IdentitySubscriber> getReceiverHolder() {
        JediView.DefaultImpls.getReceiverHolder(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public boolean getUniqueOnlyGlobal() {
        return JediView.DefaultImpls.getUniqueOnlyGlobal(this);
    }

    private final SkuYataEventController getEventController() {
        return (SkuYataEventController) this.eventController$delegate.getValue();
    }

    private final C352000DkJ getYataFunctionCenter() {
        return (C352000DkJ) this.yataFunctionCenter$delegate.getValue();
    }

    public final SkuYataAssembleDataController getAssembleDataController() {
        return (SkuYataAssembleDataController) this.assembleDataController$delegate.getValue();
    }

    public final PageFinder getBtmPageFinder() {
        Object value = this.btmPageFinder$delegate.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (PageFinder) value;
    }

    public final C351930DkC getFloatViewController() {
        return (C351930DkC) this.floatViewController$delegate.getValue();
    }

    public final SkuYataPanelSizeController getPanelSizeController() {
        return (SkuYataPanelSizeController) this.panelSizeController$delegate.getValue();
    }

    @Override // com.bytedance.jedi.arch.ReceiverHolder
    public /* bridge */ /* synthetic */ IReceiver getReceiver() {
        getReceiver();
        return this;
    }

    public final String getSessionId() {
        SkuYataQueryFetcher skuYataQueryFetcher = getViewModel().d;
        if (skuYataQueryFetcher != null) {
            return skuYataQueryFetcher.LIZ;
        }
        return null;
    }

    public final SkuYataSliceServerTimeController getSliceServerTimeController() {
        return (SkuYataSliceServerTimeController) this.sliceServerTimeController$delegate.getValue();
    }

    public final SkuYataStatusController getStatusController() {
        return (SkuYataStatusController) this.statusController$delegate.getValue();
    }

    public final SkuYataViewModel getViewModel() {
        return (SkuYataViewModel) this.viewModel$delegate.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        SkuCommonLog.LIZJ("SkuYataFragmentPage", "onResume");
        this.skuCommonAbility.onResume();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        this.skuCommonAbility.onStop();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0Dgt] */
    static {
        BtmSDKWrapper.INSTANCE.registerPageClass(SkuYataFragment.class, "a1.b5267", true);
    }

    private final void handleBottomSheetDialog() {
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: X.05az
                @Override // android.content.DialogInterface.OnKeyListener
                public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                    return this.a.handleOnBackKeyPress();
                }
            });
        }
        Dialog dialog2 = getDialog();
        if (dialog2 != null) {
            dialog2.setOnShowListener(new DialogInterface.OnShowListener() { // from class: X.0DjS
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    C349910Dgw c349910Dgw;
                    BottomSheetDialog bottomSheetDialog;
                    ViewGroup viewGroup;
                    int navigationBarBgHeight;
                    try {
                        Intrinsics.checkNotNull(dialogInterface, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
                        BottomSheetDialog bottomSheetDialog2 = (BottomSheetDialog) dialogInterface;
                        ViewGroup viewGroup2 = (ViewGroup) bottomSheetDialog2.findViewById(R.id.d2u);
                        ViewGroup viewGroup3 = (ViewGroup) bottomSheetDialog2.findViewById(R.id.ehu);
                        String maskBackgroundColor = this.a.getViewModel().a.getMaskBackgroundColor();
                        if (C337620D5h.LIZJ(maskBackgroundColor)) {
                            try {
                                if ((dialogInterface instanceof BottomSheetDialog) && (bottomSheetDialog = (BottomSheetDialog) dialogInterface) != null && (viewGroup = (ViewGroup) bottomSheetDialog.findViewById(R.id.container)) != null) {
                                    viewGroup.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(maskBackgroundColor));
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.a.sh.sk.inn1.con.SkuYataFragment$handleBottomSheetDialog$2", "os", "java/lang/Exception", ProfileManager.VERSION);
                            }
                        }
                        if (viewGroup2 != null) {
                            viewGroup2.setClipChildren(false);
                        }
                        if (viewGroup3 != null) {
                            viewGroup3.setClipChildren(false);
                            SkuYataFragment skuYataFragment = this.a;
                            BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from(viewGroup3);
                            int statusBarHeight = ScreenUtils.getStatusBarHeight();
                            if (skuYataFragment.getActivity() != null) {
                                navigationBarBgHeight = ScreenUtils.getNavigationBarBgHeight(skuYataFragment.getActivity());
                            } else {
                                navigationBarBgHeight = 0;
                            }
                            int height = (((C349540DgL) skuYataFragment.getPanelSizeController().LIZIZ.getValue()).LIZIZ - statusBarHeight) - navigationBarBgHeight;
                            if (viewGroup2 != null) {
                                height = viewGroup2.getHeight();
                            }
                            bottomSheetBehaviorFrom.setPeekHeight(height);
                            bottomSheetBehaviorFrom.setSkipCollapsed(true);
                            bottomSheetBehaviorFrom.setHideable(false);
                            bottomSheetBehaviorFrom.setState(3);
                            viewGroup3.setBackgroundColor(0);
                        }
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.a.sh.sk.inn1.con.SkuYataFragment$handleBottomSheetDialog$2", "os", "java/lang/Exception", ProfileManager.VERSION);
                        C349920Dgx c349920DgxLIZIZ = C349900Dgv.LIZIZ(this.a.getViewModel().a.getMonitorId());
                        if (c349920DgxLIZIZ != null && (c349910Dgw = c349920DgxLIZIZ.LIZLLL) != null) {
                            SkuErrorMonitorType skuErrorMonitorType = SkuErrorMonitorType.CRASH;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("SkuYataFragmentPage-fragment.handleBottomSheetDialog: ");
                            sb.append(e2.getMessage());
                            sb.append(' ');
                            c349910Dgw.LIZ(skuErrorMonitorType, StringBuilderCache.release(sb), null);
                        }
                    }
                }
            });
        }
    }

    public final void checkPanelSize() {
        SkuRunCatchExtKt.LIZ(getViewModel().a.getMonitorId(), "SkuYataFragmentPage-checkPanelSize", new ALambdaS838S0100000_7(this, 957));
    }

    @Override // androidx.fragment.app.DialogFragment
    public void dismiss() {
        SkuRunCatchExtKt.LIZ(getViewModel().a.getMonitorId(), "SkuYataFragmentPage-dismiss", new ALambdaS838S0100000_7(this, 958));
    }

    @Override // androidx.fragment.app.DialogFragment
    public void dismissAllowingStateLoss() {
        SkuRunCatchExtKt.LIZ(getViewModel().a.getMonitorId(), "SkuYataFragmentPage-dismissAllowingStateLoss", new ALambdaS838S0100000_7(this, 959));
    }

    public final RecyclerView getBodyRecyclerView() {
        View view = getView();
        if (view != null) {
            return (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.yho);
        }
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public Context getContext() {
        if (this.tempContext == null) {
            Context context = super.getContext();
            Context contextPluginContext = null;
            if (context != null) {
                contextPluginContext = PluginResourcesKt.pluginContext(context, true);
            }
            this.tempContext = contextPluginContext;
        }
        return this.tempContext;
    }

    public final boolean handleOnBackKeyPress() {
        Boolean boolValueOf;
        YaTaInstance yaTaInstance = this.yataInstance;
        if (yaTaInstance != null) {
            boolValueOf = Boolean.valueOf(yaTaInstance.LJJIJIIJI());
        } else {
            boolValueOf = null;
        }
        if (C337620D5h.LJIIIIZZ(boolValueOf)) {
            return true;
        }
        return showBackAlertIfNeeded(this.yataInstance);
    }

    public void onUpScreenFinish() {
        SkuCommonLog.LIZJ("SkuYataFragmentPage", "onUpScreenFinish");
        HandlerC361120Dz1 handlerC361120Dz1 = SkuCommonThreadUtils.LIZ;
        SkuCommonThreadUtils.LIZJ(new ALambdaS838S0100000_7(this, 963));
    }

    private final void enterAnim() {
        if (!ECSettingKeys.INSTANCE.getEC_SKU_BUY_PANEL_ANIM()) {
            return;
        }
        TranslateAnimation translateAnimation = new TranslateAnimation(1, 0.0f, 1, 0.0f, 1, 1.0f, 1, 0.0f);
        translateAnimation.setDuration(390L);
        translateAnimation.setInterpolator(new InterpolatorC352610DlI());
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.yh8);
        if (view_$_findCachedViewById != null) {
            view_$_findCachedViewById.startAnimation(translateAnimation);
        }
    }

    private final void initSubscribe() {
        ISubscriber.DefaultImpls.selectSubscribe$default(this, getViewModel(), new PropertyReference1Impl() { // from class: com.bytedance.android.shopping.sku.inner.container.SkuYataFragment.initSubscribe.1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((SkuYataState) obj).getRefreshProtocolAction();
            }
        }, null, new ALambdaS944S0100000_7(this, 132), 2, null);
        ISubscriber.DefaultImpls.selectSubscribe$default(this, getViewModel(), new PropertyReference1Impl() { // from class: com.bytedance.android.shopping.sku.inner.container.SkuYataFragment.initSubscribe.3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((SkuYataState) obj).getSkuLoadingStatus();
            }
        }, null, new ALambdaS944S0100000_7(this, 133), 2, null);
    }

    private final void registerBtm() {
        String string;
        Bundle arguments = getArguments();
        if (arguments != null) {
            string = arguments.getString("source_btm_token");
        } else {
            string = null;
        }
        BtmSDKWrapper.INSTANCE.registerBtmPageOnCreate(this, "a1.b5267", string);
        Lazy lazy = SkuCommonLog.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sourceBtmToken:");
        sb.append(string);
        SkuCommonLog.LIZJ("SkuYataFragmentPage", StringBuilderCache.release(sb));
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        SkuYataFpsMonitor skuYataFpsMonitor;
        super.onDestroyView();
        SkuCommonLog.LIZJ("SkuYataFragmentPage", "onDestroyView");
        clearDisposable();
        C349920Dgx c349920DgxYk1 = getViewModel().Yk1();
        if (c349920DgxYk1 != null && (skuYataFpsMonitor = c349920DgxYk1.LJ) != null) {
            skuYataFpsMonitor.LIZIZ();
        }
        YaTaInstance yaTaInstance = this.yataInstance;
        if (yaTaInstance != null) {
            yaTaInstance.destroy();
        }
        _$_clearFindViewByIdCache();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
        SkuCommonLog.LIZJ("SkuYataFragmentPage", "onDetach");
        SkuYataEventController eventController = getEventController();
        eventController.getClass();
        EventBusWrapper.unregister(eventController);
        ECLiveHybridUtil.unregisterJsEventSubscriber("closeHalfSku", eventController.LIZIZ);
        eventController.LIZ.getSkuCommonAbility().LIZLLL();
    }

    private final void initDebug() {
        String str;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        boolean zIsDebugOrLocalTest = ECAppInfoService.INSTANCE.isDebugOrLocalTest();
        if (!zIsDebugOrLocalTest) {
            return;
        }
        C0DU9.LJII(_$_findCachedViewById(R.id.fp9), zIsDebugOrLocalTest);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.fp9), new View.OnClickListener() { // from class: X.0D5R
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, C0D5R.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(C0D5R c0d5r, View view) {
                String simpleName;
                IDebugShoppingService iDebugShoppingServiceDebugShopping;
                c0d5r.getClass();
                IECLocalService eCLocalService = ECLocalService.INSTANCE.getInstance();
                if (eCLocalService != null && (iDebugShoppingServiceDebugShopping = eCLocalService.debugShopping()) != null) {
                    iDebugShoppingServiceDebugShopping.openDebugPanel(OpenDebugPanelSource.SKU);
                }
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(c0d5r.toString());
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
                    CatcherTrace.reportThrowable(e, "c.b.a.sh.sk.inn1.con.SkuYataFragment$initDebug$1", "com_bytedance_android_shopping_sku_inner_container_SkuYataFragment$initDebug$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        TextView textView = (TextView) _$_findCachedViewById(R.id.fp9);
        if (getViewModel().b != null) {
            str = "组件化sku\nschema重构";
        } else {
            str = "组件化sku\n非schema重构";
        }
        textView.setText(str);
        View view = getView();
        if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.fp__res_0x7f0a293e)) != null) {
            C0DU9.LJII(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, zIsDebugOrLocalTest);
        }
        View view2 = getView();
        if (view2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.fp__res_0x7f0a293e)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(this, 911));
        }
    }

    private final void initTracker() {
        String str;
        SkuYataTracker skuYataTrackerZk1 = getViewModel().Zk1();
        if (skuYataTrackerZk1.LIZ.getSceneType() == 201) {
            str = "livesdk_ecom_sku_should_open";
        } else {
            str = "ecom_sku_should_open";
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("data_type", "commerce_data");
        linkedHashMap.put("sku_from", skuYataTrackerZk1.LIZ.getMethod());
        linkedHashMap.put("promotion_id", skuYataTrackerZk1.LIZ.getPromotionId());
        linkedHashMap.put("author_id", skuYataTrackerZk1.LIZ.getAuthorId());
        String roomId = skuYataTrackerZk1.LIZ.getRoomId();
        if (roomId != null) {
            linkedHashMap.put("room_id", roomId);
        }
        skuYataTrackerZk1.LIZJ(str, null, null, linkedHashMap);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        Window window;
        Window window2;
        super.onStart();
        SkuCommonLog.LIZJ("SkuYataFragmentPage", "onStart");
        String maskBackgroundColor = getViewModel().a.getMaskBackgroundColor();
        if (maskBackgroundColor == null || maskBackgroundColor.length() == 0) {
            float fAdjustValid = SkuParamsKt.adjustValid(getViewModel().a.getMaskAlpha());
            Dialog dialog = getDialog();
            if (dialog != null && (window2 = dialog.getWindow()) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window2, 2);
            }
            Dialog dialog2 = getDialog();
            if (dialog2 != null && (window = dialog2.getWindow()) != null) {
                window.setDimAmount(fAdjustValid);
            }
        }
        this.skuCommonAbility.onStart();
    }

    public SkuYataFragment() {
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(SkuYataViewModel.class);
        ALambdaS838S0100000_7 aLambdaS838S0100000_7 = new ALambdaS838S0100000_7(orCreateKotlinClass, 966);
        this.viewModel$delegate = new lifecycleAwareLazy(this, aLambdaS838S0100000_7, new ALambdaS128S0400000_7(this, aLambdaS838S0100000_7, orCreateKotlinClass, AFLambdaS420S0000000_7.get$arr$(29), 32));
        this.statusController$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 967));
        this.panelSizeController$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 964));
        this.sliceServerTimeController$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 965));
        this.assembleDataController$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 955));
        this.eventController$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 960));
        this.floatViewController$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(680));
        this.yataFunctionCenter$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(684));
        this.btmPageFinder$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 956));
        SkuAbilityType type = SkuAbilityType.SKU;
        Intrinsics.checkNotNullParameter(type, "type");
        this.skuCommonAbility = new SkuCommonAbility(type);
    }

    private final void initData() {
        Serializable serializable;
        SkuParams skuParams;
        Serializable serializable2;
        String string;
        C351410DjM c351410DjM;
        Bundle arguments = getArguments();
        SkuSchemaParams skuSchemaParams = null;
        if (arguments != null) {
            serializable = arguments.getSerializable("sku_params");
        } else {
            serializable = null;
        }
        if ((serializable instanceof SkuParams) && (skuParams = (SkuParams) serializable) != null) {
            Bundle arguments2 = getArguments();
            if (arguments2 != null) {
                serializable2 = arguments2.getSerializable("sku_schema_params");
            } else {
                serializable2 = null;
            }
            if (serializable2 instanceof SkuSchemaParams) {
                skuSchemaParams = (SkuSchemaParams) serializable2;
            }
            Bundle arguments3 = getArguments();
            if (arguments3 == null || (string = arguments3.getString("session_id")) == null) {
                string = UUID.randomUUID().toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            }
            SkuYataViewModel viewModel = getViewModel();
            PageFinder pageFinder = getBtmPageFinder();
            viewModel.getClass();
            Intrinsics.checkNotNullParameter(pageFinder, "pageFinder");
            viewModel.a = skuParams;
            viewModel.b = skuSchemaParams;
            SkuYataQueryFetcher skuYataQueryFetcher = (SkuYataQueryFetcher) SkuYataQueryFetcherHolder.INSTANCE.get((Object) string);
            if (skuYataQueryFetcher == null) {
                skuYataQueryFetcher = new SkuYataQueryFetcher(string, skuParams, pageFinder, skuSchemaParams);
            }
            viewModel.d = skuYataQueryFetcher;
            skuYataQueryFetcher.LJIIJ = new WeakReference<>(this);
            SkuYataQueryFetcher skuYataQueryFetcher2 = viewModel.d;
            if (skuYataQueryFetcher2 != null && (c351410DjM = skuYataQueryFetcher2.LJIIJJI) != null) {
                viewModel.al1(c351410DjM);
            }
            SkuYataQueryFetcher skuYataQueryFetcher3 = viewModel.d;
            if (skuYataQueryFetcher3 != null) {
                skuYataQueryFetcher3.LJII = new ALambdaS891S0100000_7(viewModel, 463);
            }
            this.skuCommonAbility.LJIILL(new ALambdaS838S0100000_7(this, 961), new ALambdaS838S0100000_7(this, 962));
            if (this.skuPanelAction == null) {
                dismissAllowingStateLoss();
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        SkuCommonLog.LIZJ("SkuYataFragmentPage", "onDestroy");
        C351930DkC floatViewController = getFloatViewController();
        if (floatViewController.LIZJ) {
            HalfPageFloatContainerManager.INSTANCE.removeContainerListener(floatViewController.LIZIZ);
            floatViewController.LIZJ = false;
        }
        InterfaceC351700Djp interfaceC351700Djp = this.skuCommonAbility;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        interfaceC351700Djp.LJIIL(contextRequireContext, getViewModel().c.LJ);
        C349920Dgx c349920DgxRemove = C349920Dgx.LJIIL.remove(getViewModel().a.getMonitorId());
        if (c349920DgxRemove != null) {
            String monitorId = c349920DgxRemove.LIZ.getMonitorId();
            if (monitorId == null) {
                monitorId = "";
            }
            C349910Dgw.LIZIZ.remove(monitorId);
            if (c349920DgxRemove.LJFF != null) {
                SkuYataAddCartChain.LIZ();
            }
            if (c349920DgxRemove.LJIIIIZZ != null) {
                SkuYataOpenSkuChain.LIZ();
            }
            SkuYataAptChain skuYataAptChain = c349920DgxRemove.LJI;
            if (skuYataAptChain != null) {
                skuYataAptChain.LIZ();
            }
        }
        SkuYataQueryFetcher skuYataQueryFetcher = getViewModel().d;
        if (skuYataQueryFetcher != null) {
            skuYataQueryFetcher.LJII = null;
            Disposable disposable = skuYataQueryFetcher.LJIIIIZZ;
            if (disposable != null) {
                disposable.dispose();
            }
            SkuYataQueryFetcherHolder skuYataQueryFetcherHolder = SkuYataQueryFetcherHolder.INSTANCE;
            skuYataQueryFetcherHolder.remove((Object) skuYataQueryFetcher.LIZ);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("fetchers size: ");
            sb.append(skuYataQueryFetcherHolder.size());
            SkuCommonLog.LIZJ("SkuYataQueryFetcher", StringBuilderCache.release(sb));
        }
    }

    private final void initView() {
        Window window;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        SkuYataFpsMonitor skuYataFpsMonitor;
        ViewGroup.LayoutParams layoutParams;
        int iIntValue;
        C349920Dgx c349920DgxYk1;
        C349910Dgw c349910Dgw;
        getStatusController().LIZJ(SkuYataStatusController.StatusType.SKELETON);
        RecyclerView bodyRecyclerView = getBodyRecyclerView();
        if (bodyRecyclerView != null) {
            bodyRecyclerView.setLayoutManager(new LinearLayoutManager(bodyRecyclerView.getContext(), 1, false));
        }
        new SkuYataRecyclerBottomSheetController(getBodyRecyclerView()).LIZ();
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.yhv);
        if (view_$_findCachedViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById, new ACListenerS44S0100000_7(this, 63));
        }
        View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.yh4);
        if (view_$_findCachedViewById2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById2, new ACListenerS44S0100000_7(this, 64));
        }
        View view_$_findCachedViewById3 = _$_findCachedViewById(R.id.rov);
        if (view_$_findCachedViewById3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById3, new ACListenerS44S0100000_7(this, 65));
        }
        View view_$_findCachedViewById4 = _$_findCachedViewById(R.id.yil);
        if (view_$_findCachedViewById4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById4, new ACListenerS44S0100000_7(this, 66));
        }
        View view_$_findCachedViewById5 = _$_findCachedViewById(R.id.yh8);
        Window window2 = null;
        if (view_$_findCachedViewById5 != null) {
            View view_$_findCachedViewById6 = _$_findCachedViewById(R.id.yh8);
            if (view_$_findCachedViewById6 != null && (layoutParams = view_$_findCachedViewById6.getLayoutParams()) != null) {
                SkuYataPanelSizeController panelSizeController = getPanelSizeController();
                Integer heightPercent = getViewModel().a.getHeightPercent();
                int i = 73;
                if (heightPercent != null) {
                    iIntValue = heightPercent.intValue();
                } else {
                    iIntValue = 73;
                }
                panelSizeController.getClass();
                if (iIntValue >= 50 && iIntValue <= 100) {
                    i = iIntValue;
                }
                int i2 = (int) ((i / 100.0f) * ((C349540DgL) panelSizeController.LIZIZ.getValue()).LIZIZ);
                Lazy lazy = SkuCommonLog.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("contentHeight:");
                sb.append(i2);
                SkuCommonLog.LIZJ("SkuYataFragmentPage", StringBuilderCache.release(sb));
                layoutParams.height = i2;
                if (i2 == 0 && (c349920DgxYk1 = getViewModel().Yk1()) != null && (c349910Dgw = c349920DgxYk1.LIZLLL) != null) {
                    SkuErrorMonitorType skuErrorMonitorType = SkuErrorMonitorType.SERIOUS_BUSINESS_ERROR;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("contentHeight is 0;  heightPercent:");
                    sb2.append(getViewModel().a.getHeightPercent());
                    c349910Dgw.LIZ(skuErrorMonitorType, StringBuilderCache.release(sb2), null);
                }
            } else {
                layoutParams = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view_$_findCachedViewById5, layoutParams);
        }
        C351930DkC floatViewController = getFloatViewController();
        View view_$_findCachedViewById7 = _$_findCachedViewById(R.id.yil);
        floatViewController.getClass();
        floatViewController.LIZ = new WeakReference<>(view_$_findCachedViewById7);
        C349920Dgx c349920DgxYk12 = getViewModel().Yk1();
        if (c349920DgxYk12 != null && (skuYataFpsMonitor = c349920DgxYk12.LJ) != null) {
            skuYataFpsMonitor.LIZ(getBodyRecyclerView());
        }
        Lazy lazy2 = UIUtils.LIZ;
        Dialog dialog = getDialog();
        if (dialog != null) {
            window2 = dialog.getWindow();
        }
        UIUtils.LJFF(window2, "#FFFFFFFF");
        Dialog dialog2 = getDialog();
        if (dialog2 != null) {
            dialog2.setCanceledOnTouchOutside(false);
        }
        Dialog dialog3 = getDialog();
        if (dialog3 != null && (window = dialog3.getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, R.id.v9__res_0x7f0a9185)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(this, 912));
        }
    }

    private final void initYataSlice() {
        Window window;
        SlcRenderContext slcRenderContext;
        C349910Dgw c349910Dgw;
        Window window2;
        final View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        Window window3 = null;
        C363330E6e c363330E6eLIZ = YataBuilderManager.LIZ("yata_sku", new SkuYataAbilityProvider(contextRequireContext, this), null, null, AFLambdaS359S0000000_7.get$arr$(277));
        C363330E6e.LIZLLL(c363330E6eLIZ, (LinearLayout) _$_findCachedViewById(R.id.yhz));
        C363330E6e.LIZIZ(c363330E6eLIZ, (RecyclerView) _$_findCachedViewById(R.id.yho));
        C363330E6e.LIZJ(c363330E6eLIZ, (LinearLayout) _$_findCachedViewById(R.id.yhy));
        c363330E6eLIZ.LJ("top", (LinearLayout) _$_findCachedViewById(R.id.yil), null, new C1830000xc3(0));
        c363330E6eLIZ.LJI((FrameLayout) _$_findCachedViewById(R.id.ub_));
        Dialog dialog = getDialog();
        if (dialog != null) {
            window = dialog.getWindow();
        } else {
            window = null;
        }
        c363330E6eLIZ.LIZJ = window;
        YaTaInstance yaTaInstanceLIZ = c363330E6eLIZ.LIZ();
        this.yataInstance = yaTaInstanceLIZ;
        if (yaTaInstanceLIZ != null) {
            yaTaInstanceLIZ.LJJII(new InterfaceC357650DtQ() { // from class: X.0Dk5
                @Override // X.InterfaceC357650DtQ
                public final C353200DmF LIZIZ(C356890DsC info) {
                    Intrinsics.checkNotNullParameter(info, "info");
                    return this.LIZ.getSkuCommonAbility().LIZIZ(info);
                }
            });
        }
        YaTaInstance yaTaInstance = this.yataInstance;
        if (yaTaInstance != null) {
            yaTaInstance.LJJIFFI(new C1GLU() { // from class: X.0Dk7
                @Override // X.C1GLU
                public final C358760DvD LIZ(C0E68 eventTriggerInfo) {
                    Intrinsics.checkNotNullParameter(eventTriggerInfo, "eventTriggerInfo");
                    return this.LIZ.getSkuCommonAbility().LIZ(eventTriggerInfo);
                }
            });
        }
        getYataFunctionCenter().getClass();
        for (Pair pair : CollectionsKt__CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to("selfToast", new SkuYataToastFunction(this)), TuplesKt.to("selfQuitSkuPage", new AbsASyncHandleFunction(this) { // from class: X.0Djd
            public final SkuYataFragment LIZ;

            {
                Intrinsics.checkNotNullParameter(this, "fragment");
                this.LIZ = this;
            }

            @Override // com.bytedance.android.ec.yata.event.common.AbsASyncHandleFunction
            public final void LIZJ(C0E62 input, Function1<? super C0E66, Unit> chainNextCallback) {
                Integer num;
                int iIntValue;
                Intrinsics.checkNotNullParameter(input, "input");
                Intrinsics.checkNotNullParameter(chainNextCallback, "chainNextCallback");
                Map<String, Object> mapLJJII = input.LJJII();
                if (mapLJJII == null) {
                    mapLJJII = MapsKt__MapsKt.emptyMap();
                }
                Object obj = mapLJJII.get("close_type");
                if (obj instanceof Integer) {
                    num = (Integer) obj;
                } else {
                    num = null;
                }
                if (num != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = 0;
                }
                this.LIZ.getViewModel().c.LJ.updateCloseType(iIntValue);
                SkuCommonLog.LIZJ("SkuSelfFun-selfQuitSkuPage", "selfQuitSkuPage");
                this.LIZ.dismissAllowingStateLoss();
                chainNextCallback.invoke(C0E67.LIZJ(false, null, null, 7));
            }
        }), TuplesKt.to("selfCalCurSkuIdToUpdate", new SkuYataCalCurSkuIdToUpdateFunction(this)), TuplesKt.to("selfPreviewImg", new SkuYataPreviewImgFunction(this)), TuplesKt.to("selfScrollToView", new AbsASyncHandleFunction(this) { // from class: X.0Djt
            public final SkuYataFragment LIZ;

            {
                Intrinsics.checkNotNullParameter(this, "fragment");
                this.LIZ = this;
            }

            @Override // com.bytedance.android.ec.yata.event.common.AbsASyncHandleFunction
            public final void LIZJ(C0E62 input, Function1<? super C0E66, Unit> chainNextCallback) {
                Intrinsics.checkNotNullParameter(input, "input");
                Intrinsics.checkNotNullParameter(chainNextCallback, "chainNextCallback");
                SkuCommonLog.LIZJ("SkuSelfFun-selfScrollToView", "selfScrollToView");
                RecyclerView bodyRecyclerView = this.LIZ.getBodyRecyclerView();
                SlcRenderContext slcRenderContext2 = this.LIZ.getSlcRenderContext();
                if (bodyRecyclerView != null && slcRenderContext2 != null) {
                    this.LIZ.getSkuCommonAbility().LJIIJ(input, bodyRecyclerView, slcRenderContext2);
                }
                chainNextCallback.invoke(C0E67.LIZJ(false, null, null, 7));
            }
        }), TuplesKt.to("selfDelay", new SkuYataDelayFunction(this)), TuplesKt.to("selfHandleEventWhenAppear", new AbsASyncHandleFunction(this) { // from class: X.0Djx
            public final SkuYataFragment LIZ;

            {
                Intrinsics.checkNotNullParameter(this, "fragment");
                this.LIZ = this;
            }

            @Override // com.bytedance.android.ec.yata.event.common.AbsASyncHandleFunction
            public final void LIZJ(C0E62 input, Function1<? super C0E66, Unit> chainNextCallback) {
                Intrinsics.checkNotNullParameter(input, "input");
                Intrinsics.checkNotNullParameter(chainNextCallback, "chainNextCallback");
                SkuCommonLog.LIZJ("SkuSelfFun-selfHandleEventWhenAppear", "selfHandleEventWhenAppear");
                this.LIZ.getSkuCommonAbility().LJIL(input);
                chainNextCallback.invoke(C0E67.LIZJ(false, null, null, 7));
            }
        }), TuplesKt.to("selfAutoApplyCoupon", new SkuYataAutoApplyCouponFunction(this)), TuplesKt.to("selfAddCurVersion", new AbsASyncHandleFunction(this) { // from class: X.0Djw
            public final SkuYataFragment LIZ;

            {
                Intrinsics.checkNotNullParameter(this, "fragment");
                this.LIZ = this;
            }

            @Override // com.bytedance.android.ec.yata.event.common.AbsASyncHandleFunction
            public final void LIZJ(C0E62 input, Function1<? super C0E66, Unit> chainNextCallback) {
                Intrinsics.checkNotNullParameter(input, "input");
                Intrinsics.checkNotNullParameter(chainNextCallback, "chainNextCallback");
                SkuCommonLog.LIZJ("SkuSelfFun-selfAddCurVersion", "selfAddCurVersion");
                this.LIZ.getSkuCommonAbility().LJIJJLI(input);
                chainNextCallback.invoke(C0E67.LIZJ(false, null, null, 7));
            }
        }), TuplesKt.to("selfUpdateStatusInfo", new AbsASyncHandleFunction(this) { // from class: X.0Dju
            public final SkuYataFragment LIZ;

            {
                Intrinsics.checkNotNullParameter(this, "fragment");
                this.LIZ = this;
            }

            @Override // com.bytedance.android.ec.yata.event.common.AbsASyncHandleFunction
            public final void LIZJ(C0E62 input, Function1<? super C0E66, Unit> chainNextCallback) {
                Intrinsics.checkNotNullParameter(input, "input");
                Intrinsics.checkNotNullParameter(chainNextCallback, "chainNextCallback");
                SkuCommonLog.LIZJ("SkuUpdateStatusInfoFunction", "selfUpdateStatusInfo");
                InterfaceC351700Djp skuCommonAbility = this.LIZ.getSkuCommonAbility();
                Context contextRequireContext2 = this.LIZ.requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
                skuCommonAbility.LJIIJJI(contextRequireContext2, input);
                chainNextCallback.invoke(C0E67.LIZJ(false, null, null, 7));
            }
        }), TuplesKt.to("selfSaveSpecShowMode", new SkuYataSaveSpecShowModeFunction(this)), TuplesKt.to("selfSaveBizFields", new AbsASyncHandleFunction(this) { // from class: X.0DjY
            public final SkuYataFragment LIZ;

            {
                Intrinsics.checkNotNullParameter(this, "fragment");
                this.LIZ = this;
            }

            /* JADX WARN: Removed duplicated region for block: B:34:0x0072 A[PHI: r1 r7
              0x0072: PHI (r1v11 java.util.Map) = (r1v9 java.util.Map), (r1v4 java.util.Map) binds: [B:33:0x0070, B:19:0x003d] A[DONT_GENERATE, DONT_INLINE]
              0x0072: PHI (r7v10 java.lang.String) = (r7v7 java.lang.String), (r7v3 java.lang.String) binds: [B:33:0x0070, B:19:0x003d] A[DONT_GENERATE, DONT_INLINE]] */
            @Override // com.bytedance.android.ec.yata.event.common.AbsASyncHandleFunction
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZJ(X.C0E62 r13, kotlin.jvm.functions.Function1<? super X.C0E66, kotlin.Unit> r14) {
                /*
                    Method dump skipped, instructions count: 265
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C351530DjY.LIZJ(X.0E62, kotlin.jvm.functions.Function1):void");
            }
        }), TuplesKt.to("selfAppendParamsToSchema", new C0E64(this) { // from class: X.0Djo
            public final SkuYataFragment LIZ;

            {
                Intrinsics.checkNotNullParameter(this, "fragment");
                this.LIZ = this;
            }

            @Override // X.C0E64
            public final C0E66 LIZJ(C0E62 input) {
                Object obj;
                String str;
                String str2;
                String string;
                Intrinsics.checkNotNullParameter(input, "input");
                Map<String, Object> mapLJJII = input.LJJII();
                if (mapLJJII != null) {
                    obj = mapLJJII.get("schema");
                } else {
                    obj = null;
                }
                if (obj instanceof String) {
                    str = (String) obj;
                } else {
                    str = null;
                }
                if (C337620D5h.LIZJ(str)) {
                    Pair[] pairArr = new Pair[2];
                    SkuYataQueryFetcher skuYataQueryFetcher = this.LIZ.getViewModel().d;
                    if (skuYataQueryFetcher != null) {
                        str2 = skuYataQueryFetcher.LIZ;
                    } else {
                        str2 = null;
                    }
                    pairArr[0] = TuplesKt.to("session_id", str2);
                    pairArr[1] = TuplesKt.to("node_id", input.LJIJJ());
                    String params = ECHybridGsonUtilKt.toJSONString(MapsKt__MapsKt.mapOf(pairArr));
                    if (str != null) {
                        Intrinsics.checkNotNullParameter(params, "params");
                        Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
                        builderBuildUpon.appendQueryParameter("session_params", params);
                        Uri uriBuild = builderBuildUpon.build();
                        Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
                        string = uriBuild.toString();
                    } else {
                        string = null;
                    }
                    return C0E67.LIZJ(false, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("final_schema", string)), null, 5);
                }
                return C0E67.LIZ(false, false, "schema is null", null, null, 57);
            }
        }), TuplesKt.to("selfClickLoadingButton", new AbsASyncHandleFunction(this) { // from class: X.0Djr
            public final SkuYataFragment LIZ;

            {
                Intrinsics.checkNotNullParameter(this, "fragment");
                this.LIZ = this;
            }

            @Override // com.bytedance.android.ec.yata.event.common.AbsASyncHandleFunction
            public final void LIZJ(C0E62 input, Function1<? super C0E66, Unit> chainNextCallback) {
                Object obj;
                String str;
                String string;
                String strLJIJJ;
                Object obj2;
                Intrinsics.checkNotNullParameter(input, "input");
                Intrinsics.checkNotNullParameter(chainNextCallback, "chainNextCallback");
                SkuCommonLog.LIZJ("SkuYataClickLoadingButtonFunction", "SkuYataClickLoadingButtonFunction");
                Map<String, Object> mapLJIIIIZZ = input.LJIIIIZZ();
                if (mapLJIIIIZZ != null) {
                    obj = mapLJIIIIZZ.get("tap_action_name");
                } else {
                    obj = null;
                }
                if (obj instanceof String) {
                    str = (String) obj;
                } else {
                    str = null;
                }
                if (mapLJIIIIZZ != null && (obj2 = mapLJIIIIZZ.get("button_type")) != null) {
                    string = obj2.toString();
                } else {
                    string = null;
                }
                C0E6Y c0e6yLJIJI = input.LJIJI();
                if (c0e6yLJIJI != null) {
                    strLJIJJ = c0e6yLJIJI.LJIJJ();
                } else {
                    strLJIJJ = null;
                }
                this.LIZ.getViewModel().c.LIZLLL = new C351940DkD(this.LIZ.getYataInstance(), strLJIJJ, str, string, SystemClock.elapsedRealtime());
                chainNextCallback.invoke(C0E67.LIZJ(false, null, null, 7));
            }
        }), TuplesKt.to("selfCancelStashedClickEvent", new AbsASyncHandleFunction(this) { // from class: X.0Djh
            public final SkuYataFragment LIZ;

            {
                Intrinsics.checkNotNullParameter(this, "fragment");
                this.LIZ = this;
            }

            @Override // com.bytedance.android.ec.yata.event.common.AbsASyncHandleFunction
            public final void LIZJ(C0E62 input, Function1<? super C0E66, Unit> chainNextCallback) {
                Intrinsics.checkNotNullParameter(input, "input");
                Intrinsics.checkNotNullParameter(chainNextCallback, "chainNextCallback");
                if (this.LIZ.getViewModel().c.LIZLLL != null) {
                    this.LIZ.getViewModel().c.LIZLLL = null;
                    SkuCommonLog.LIZJ("SkuYataCancelStashedClickEventFunction", "SkuYataCancelStashedClickEventFunction success");
                    chainNextCallback.invoke(C0E67.LIZJ(false, null, null, 7));
                } else {
                    SkuCommonLog.LIZJ("SkuYataCancelStashedClickEventFunction", "SkuYataCancelStashedClickEventFunction fail");
                    chainNextCallback.invoke(C0E67.LIZ(false, true, "check_error", null, null, 57));
                }
            }
        }), TuplesKt.to("selfOpenSkuSchema", new AbsASyncHandleFunction(this) { // from class: X.0Djc
            public final SkuYataFragment LIZ;

            {
                Intrinsics.checkNotNullParameter(this, "fragment");
                this.LIZ = this;
            }

            @Override // com.bytedance.android.ec.yata.event.common.AbsASyncHandleFunction
            public final void LIZJ(C0E62 input, Function1<? super C0E66, Unit> chainNextCallback) {
                int iIntValue;
                SkuParams skuParamsLIZ;
                Integer heightPercent;
                Intrinsics.checkNotNullParameter(input, "input");
                Intrinsics.checkNotNullParameter(chainNextCallback, "chainNextCallback");
                SkuCommonLog.LIZJ("SkuSelfFun-selfOpenSchema", "selfOpenSkuSchema");
                FragmentActivity activity = this.LIZ.getActivity();
                if (activity == null) {
                    chainNextCallback.invoke(C0E67.LIZ(false, false, "localContext is null", null, null, 57));
                    return;
                }
                InterfaceC351700Djp skuCommonAbility = this.LIZ.getSkuCommonAbility();
                PageFinder btmPageFinder = this.LIZ.getBtmPageFinder();
                InterfaceC351540DjZ skuPanelAction = this.LIZ.getSkuPanelAction();
                if (skuPanelAction != null && (skuParamsLIZ = skuPanelAction.LIZ()) != null && (heightPercent = skuParamsLIZ.getHeightPercent()) != null) {
                    iIntValue = heightPercent.intValue();
                } else {
                    iIntValue = 73;
                }
                skuCommonAbility.LJIJI(activity, input, btmPageFinder, iIntValue);
                chainNextCallback.invoke(C0E67.LIZJ(false, null, null, 7));
            }
        }), TuplesKt.to("selfUpdateCommonEventParams", new SkuYataUpdateCommonEventParams(this)), TuplesKt.to("selfPollQueueEvents", new SkuYataPollQueueEvents(this)), TuplesKt.to("selfUpdateLocalCommonEventParams", new SkuYataUpdateLocalCommonEventParams(this)), TuplesKt.to("selfUpdateSkipTriggers", new C0E64(this) { // from class: X.0Dk0
            public final SkuYataFragment LIZ;

            {
                Intrinsics.checkNotNullParameter(this, "fragment");
                this.LIZ = this;
            }

            @Override // X.C0E64
            public final C0E66 LIZJ(C0E62 input) {
                Intrinsics.checkNotNullParameter(input, "input");
                SkuCommonLog.LIZJ("SkuSelfFun-selfUpdateSkipTriggers", "selfUpdateSkipTriggers");
                this.LIZ.getSkuCommonAbility().LJIILIIL(input);
                return C0E67.LIZJ(false, null, null, 7);
            }
        }), TuplesKt.to("selfDoNothing", new AbsASyncHandleFunction() { // from class: X.0Djy
            @Override // com.bytedance.android.ec.yata.event.common.AbsASyncHandleFunction
            public final void LIZJ(C0E62 input, Function1<? super C0E66, Unit> chainNextCallback) {
                Intrinsics.checkNotNullParameter(input, "input");
                Intrinsics.checkNotNullParameter(chainNextCallback, "chainNextCallback");
                SkuCommonLog.LIZJ("SkuSelfFun-selfDoNothing", "selfDoNothing");
                chainNextCallback.invoke(C0E67.LIZJ(false, null, null, 7));
            }
        }), TuplesKt.to("selfSendJsEvent", new C0E64() { // from class: X.0Djv
            @Override // X.C0E64
            public final C0E66 LIZJ(C0E62 input) {
                JSONObject jSONObject;
                Object obj;
                Intrinsics.checkNotNullParameter(input, "input");
                Object objLJJIFFI = input.LJJIFFI("event_name", Reflection.getOrCreateKotlinClass(String.class));
                if ((objLJJIFFI instanceof String) && objLJJIFFI != null) {
                    Object objLJJIFFI2 = input.LJJIFFI("event_name", Reflection.getOrCreateKotlinClass(String.class));
                    if (!(objLJJIFFI2 instanceof String)) {
                        objLJJIFFI2 = null;
                    }
                    String str = (String) objLJJIFFI2;
                    if (str == null) {
                        str = "";
                    }
                    Map<String, Object> mapLJJII = input.LJJII();
                    if (mapLJJII == null || (obj = mapLJJII.get("params")) == null || (jSONObject = ECHybridGsonUtilKt.toJSONObject(obj)) == null) {
                        jSONObject = new JSONObject();
                    }
                    ECLiveHybridUtil.enqueueEvent(str, jSONObject);
                }
                return C0E67.LIZJ(false, null, null, 7);
            }
        }), TuplesKt.to("selfPublishEvent", new AbsASyncHandleFunction() { // from class: X.0DkO
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x0061 -> B:24:0x006c). Please report as a decompilation issue!!! */
            @Override // com.bytedance.android.ec.yata.event.common.AbsASyncHandleFunction
            public final void LIZJ(C0E62 input, Function1<? super C0E66, Unit> chainNextCallback) {
                JSONObject jSONObject;
                Object obj;
                Intrinsics.checkNotNullParameter(input, "input");
                Intrinsics.checkNotNullParameter(chainNextCallback, "chainNextCallback");
                Object objLJJIFFI = input.LJJIFFI("event_name", Reflection.getOrCreateKotlinClass(String.class));
                if (!(objLJJIFFI instanceof String)) {
                    objLJJIFFI = null;
                }
                String str = (String) objLJJIFFI;
                if (str == null) {
                    str = "";
                }
                if (str.length() == 0) {
                    chainNextCallback.invoke(C0E67.LIZ(false, false, "event_name is null", null, null, 57));
                    return;
                }
                Map<String, Object> mapLJJII = input.LJJII();
                if (mapLJJII != null && (obj = mapLJJII.get("params")) != null) {
                    try {
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.sh.sk.inn1.fun1.ba.SkuYataSelfPublishEventFunction", "oexeas", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    if (obj instanceof String) {
                        jSONObject = new JSONObject((String) obj);
                    } else {
                        jSONObject = FastJSONObject.anyToJSONObject(ECHybridGsonUtil.INSTANCE.getGson(), obj);
                        if (jSONObject == null) {
                            jSONObject = new JSONObject();
                        }
                    }
                } else {
                    jSONObject = new JSONObject();
                }
                ECLiveHybridUtil.enqueueEvent(str, jSONObject);
                chainNextCallback.invoke(C0E67.LIZJ(false, null, null, 7));
            }
        }), TuplesKt.to("selfOpenDetail", new AbsASyncHandleFunction(this) { // from class: X.0Djs
            public final SkuYataFragment LIZ;

            {
                Intrinsics.checkNotNullParameter(this, "fragment");
                this.LIZ = this;
            }

            @Override // com.bytedance.android.ec.yata.event.common.AbsASyncHandleFunction
            public final void LIZJ(C0E62 input, Function1<? super C0E66, Unit> chainNextCallback) {
                Intrinsics.checkNotNullParameter(input, "input");
                Intrinsics.checkNotNullParameter(chainNextCallback, "chainNextCallback");
                SkuCommonLog.LIZJ("SkuSelfFun-selfOpenDetail", "selfOpenDetail");
                FragmentActivity activity = this.LIZ.getActivity();
                if (activity == null) {
                    chainNextCallback.invoke(C0E67.LIZ(false, false, "localContext_is_null", null, null, 57));
                } else {
                    this.LIZ.getSkuCommonAbility().LJII(activity, this.LIZ.getBtmPageFinder(), input);
                    chainNextCallback.invoke(C0E67.LIZJ(false, null, null, 7));
                }
            }
        }), TuplesKt.to("selfOpenCoupon", new AbsASyncHandleFunction(this) { // from class: X.0Djq
            public final SkuYataFragment LIZ;

            {
                Intrinsics.checkNotNullParameter(this, "fragment");
                this.LIZ = this;
            }

            @Override // com.bytedance.android.ec.yata.event.common.AbsASyncHandleFunction
            public final void LIZJ(C0E62 input, Function1<? super C0E66, Unit> chainNextCallback) {
                Intrinsics.checkNotNullParameter(input, "input");
                Intrinsics.checkNotNullParameter(chainNextCallback, "chainNextCallback");
                SkuCommonLog.LIZJ("SkuSelfFun-selfOpenCoupon", "selfOpenCoupon");
                FragmentActivity activity = this.LIZ.getActivity();
                if (activity == null) {
                    chainNextCallback.invoke(C0E67.LIZ(false, false, "localContext_is_null", null, null, 57));
                } else {
                    this.LIZ.getSkuCommonAbility().LJIJ(activity, this.LIZ.getBtmPageFinder(), input, this.LIZ.getViewModel().Zk1().LJI);
                    chainNextCallback.invoke(C0E67.LIZJ(false, null, null, 7));
                }
            }
        }), TuplesKt.to("selfClickBuyNowButton", new AbsASyncHandleFunction(this) { // from class: X.0Dja
            public final SkuYataFragment LIZ;

            {
                Intrinsics.checkNotNullParameter(this, "fragment");
                this.LIZ = this;
            }

            @Override // com.bytedance.android.ec.yata.event.common.AbsASyncHandleFunction
            public final void LIZJ(C0E62 input, Function1<? super C0E66, Unit> chainNextCallback) {
                Intrinsics.checkNotNullParameter(input, "input");
                Intrinsics.checkNotNullParameter(chainNextCallback, "chainNextCallback");
                SkuCommonLog.LIZJ("SkuSelfFun-selfClickBuyNowButton", "selfClickBuyNowButton");
                Context context = this.LIZ.getContext();
                if (context == null) {
                    chainNextCallback.invoke(C0E67.LIZ(false, false, "localContext_is_null", null, null, 57));
                    return;
                }
                Map<String, ? extends Object> mapLJJII = input.LJJII();
                if (mapLJJII == null) {
                    mapLJJII = MapsKt__MapsKt.emptyMap();
                }
                InterfaceC351540DjZ skuPanelAction = this.LIZ.getSkuPanelAction();
                if (skuPanelAction != null) {
                    skuPanelAction.LJ(context, this.LIZ.getBtmPageFinder(), mapLJJII, this.LIZ.getViewModel().c.LIZ);
                }
                chainNextCallback.invoke(C0E67.LIZJ(false, null, null, 7));
            }
        }), TuplesKt.to("selfClickConfirmButton", new AbsASyncHandleFunction(this) { // from class: X.0Djb
            public final SkuYataFragment LIZ;

            {
                Intrinsics.checkNotNullParameter(this, "fragment");
                this.LIZ = this;
            }

            @Override // com.bytedance.android.ec.yata.event.common.AbsASyncHandleFunction
            public final void LIZJ(C0E62 input, Function1<? super C0E66, Unit> chainNextCallback) {
                Intrinsics.checkNotNullParameter(input, "input");
                Intrinsics.checkNotNullParameter(chainNextCallback, "chainNextCallback");
                SkuCommonLog.LIZJ("SkuSelfFun-selfClickConfirmButton", "selfClickConfirmButton");
                Context context = this.LIZ.getContext();
                if (context == null) {
                    chainNextCallback.invoke(C0E67.LIZ(false, false, "localContext_is_null", null, null, 57));
                    return;
                }
                Map<String, ? extends Object> mapLJJII = input.LJJII();
                if (mapLJJII == null) {
                    mapLJJII = MapsKt__MapsKt.emptyMap();
                }
                InterfaceC351540DjZ skuPanelAction = this.LIZ.getSkuPanelAction();
                if (skuPanelAction != null) {
                    skuPanelAction.LIZLLL(context, this.LIZ.getBtmPageFinder(), mapLJJII);
                }
                chainNextCallback.invoke(C0E67.LIZJ(false, null, null, 7));
            }
        }), TuplesKt.to("selfAddToCart", new C351510DjW(this))})) {
            YaTaInstance yataInstance = getYataInstance();
            if (yataInstance != null) {
                yataInstance.LJJ((String) pair.getFirst(), (InterfaceC20318814Vr) pair.getSecond());
            }
        }
        YaTaInstance yaTaInstance2 = this.yataInstance;
        if (yaTaInstance2 != null) {
            slcRenderContext = (SlcRenderContext) yaTaInstance2.LJJIIZI(Reflection.getOrCreateKotlinClass(SlcRenderContext.class));
        } else {
            slcRenderContext = null;
        }
        this.slcRenderContext = slcRenderContext;
        if (slcRenderContext != null) {
            slcRenderContext.setClickDebounceDefaultValue(false);
        }
        SlcRenderContext slcRenderContext2 = this.slcRenderContext;
        if (slcRenderContext2 != null) {
            int i = C017Z.LIZ;
            slcRenderContext2.setClickInterval(ECSettingKeys.getEC_SKU_PAGE_CONFIG().LIZ());
        }
        SlcRenderContext slcRenderContext3 = this.slcRenderContext;
        if (slcRenderContext3 != null) {
            slcRenderContext3.setEnableLynxTypeface(true);
        }
        SkuYataSliceServerTimeController sliceServerTimeController = getSliceServerTimeController();
        SlcRenderContext slcRenderContext4 = this.slcRenderContext;
        sliceServerTimeController.getClass();
        if (slcRenderContext4 != null) {
            slcRenderContext4.setServerTime(System.currentTimeMillis() / 1000);
        }
        C332270Cta c332270Cta = C332270Cta.LIZ;
        Context context = getContext();
        c332270Cta.getClass();
        Activity activityLIZ = C332270Cta.LIZ(context);
        if (activityLIZ != null && (window2 = activityLIZ.getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window2)) != null) {
            SlcRenderContext slcRenderContext5 = this.slcRenderContext;
            if (slcRenderContext5 != null) {
                slcRenderContext5.setOnBlurAdapterInfo(new SlcOnBlurAdapterInfo(ECSettingKeys.getECOM_SKU_SLICE_ON_BLUR(), viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, ECSettingKeys.getECOM_SKU_NEW_KEYBOARD_MONITOR(), new InterfaceC1896300zKz() { // from class: X.0zMC
                    @Override // X.InterfaceC1896300zKz
                    public final void LIZ(OnApplyWindowInsetsListener listener) {
                        Intrinsics.checkNotNullParameter(listener, "listener");
                        ViewCompat.setOnApplyWindowInsetsListener(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, null);
                    }

                    @Override // X.InterfaceC1896300zKz
                    public final void LIZIZ(final C1896530zLM listener) {
                        Intrinsics.checkNotNullParameter(listener, "listener");
                        ViewCompat.setOnApplyWindowInsetsListener(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, new OnApplyWindowInsetsListener() { // from class: X.0zMB
                            @Override // androidx.core.view.OnApplyWindowInsetsListener
                            public final WindowInsetsCompat onApplyWindowInsets(View v, WindowInsetsCompat insets) {
                                Intrinsics.checkNotNullParameter(v, "v");
                                Intrinsics.checkNotNullParameter(insets, "insets");
                                listener.onApplyWindowInsets(v, insets);
                                return ViewCompat.onApplyWindowInsets(v, insets);
                            }
                        });
                    }
                }));
            }
        } else {
            C349920Dgx c349920DgxLIZIZ = C349900Dgv.LIZIZ(getViewModel().a.getMonitorId());
            if (c349920DgxLIZIZ != null && (c349910Dgw = c349920DgxLIZIZ.LIZLLL) != null) {
                c349910Dgw.LIZ(SkuErrorMonitorType.SERIOUS_BUSINESS_ERROR, "SkuYataFragmentPage-fragment.getActivityDecorView failed ", null);
            }
        }
        if (ECSettingKeys.getECOM_SKU_NEW_KEYBOARD_MONITOR()) {
            InterfaceC351700Djp interfaceC351700Djp = this.skuCommonAbility;
            SlcRenderContext slcRenderContext6 = this.slcRenderContext;
            Dialog dialog2 = getDialog();
            if (dialog2 != null) {
                window3 = dialog2.getWindow();
            }
            interfaceC351700Djp.LJIIIZ(slcRenderContext6, window3, getBodyRecyclerView(), (ViewGroup) _$_findCachedViewById(R.id.yhy));
        }
        RecyclerView bodyRecyclerView = getBodyRecyclerView();
        if (bodyRecyclerView != null) {
            bodyRecyclerView.addOnItemTouchListener(new RecyclerView.OnItemTouchListener() { // from class: X.0DXb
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
                    RecyclerView bodyRecyclerView2;
                    Boolean boolLIZIZ;
                    Intrinsics.checkNotNullParameter(rv, "rv");
                    Intrinsics.checkNotNullParameter(e, "e");
                    SlcRenderContext slcRenderContext7 = this.a.getSlcRenderContext();
                    if (slcRenderContext7 != null) {
                        slcRenderContext7.dispatchTouchEvent(e);
                    }
                    if (ECSettingKeys.getECOM_SKU_BUY_SCROLL_CONFLICT_OPT() && (bodyRecyclerView2 = this.a.getBodyRecyclerView()) != null && (boolLIZIZ = new C344830DXa(bodyRecyclerView2).LIZIZ(e)) != null) {
                        return boolLIZIZ.booleanValue();
                    }
                    return false;
                }
            });
        }
    }

    public final void setSkuPanelAction(InterfaceC351540DjZ interfaceC351540DjZ) {
        this.skuPanelAction = interfaceC351540DjZ;
    }

    public final void setSlcRenderContext(SlcRenderContext slcRenderContext) {
        this.slcRenderContext = slcRenderContext;
    }

    public final void setYataInstance(YaTaInstance yaTaInstance) {
        this.yataInstance = yaTaInstance;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        SkuCommonLog.LIZJ("SkuYataFragmentPage", "onActivityCreated");
        handleBottomSheetDialog();
        enterAnim();
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        SkuCommonLog.LIZJ("SkuYataFragmentPage", "onCreateDialog");
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        return new SkuYataFixedDialog(contextRequireContext, getTheme());
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        SkuRunCatchExtKt.LIZ(getViewModel().a.getMonitorId(), "SkuYataFragmentPage-onDismiss", new ALambdaS532S0200000_7(this, dialog, BuildConfig.VERSION_CODE));
    }

    public void onUplinkStart(C358600Dux model) {
        Intrinsics.checkNotNullParameter(model, "model");
        SkuCommonLog.LIZJ("SkuYataFragmentPage", "onUplinkStart");
        HandlerC361120Dz1 handlerC361120Dz1 = SkuCommonThreadUtils.LIZ;
        SkuCommonThreadUtils.LIZJ(new ALambdaS532S0200000_7(this, model, 191));
    }

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this._$_findViewCache.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this._$_findViewCache.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x001c  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0020  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x004f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final boolean showBackAlertIfNeeded(com.bytedance.android.ec.yata.YaTaInstance r11) {
        /*
            r10 = this;
            r7 = 0
            r4 = r11
            if (r4 == 0) goto L54
            java.lang.String r0 = "side_slip"
            java.lang.Object r1 = r4.LJIIIIZZ(r0)
        La:
            boolean r0 = r1 instanceof java.util.Map
            if (r0 == 0) goto L51
            java.util.Map r1 = (java.util.Map) r1
            if (r1 == 0) goto L52
            java.lang.String r0 = "target_component_name"
            java.lang.Object r3 = r1.get(r0)
        L18:
            boolean r0 = r3 instanceof java.lang.String
            if (r0 == 0) goto L4f
            java.lang.String r3 = (java.lang.String) r3
        L1e:
            if (r1 == 0) goto L4d
            java.lang.String r0 = "target_yata_key"
            java.lang.Object r2 = r1.get(r0)
        L26:
            boolean r0 = r2 instanceof java.lang.String
            if (r0 == 0) goto L4b
            java.lang.String r2 = (java.lang.String) r2
        L2c:
            if (r1 == 0) goto L49
            java.lang.String r0 = "quit_event_name"
            java.lang.Object r1 = r1.get(r0)
        L34:
            boolean r0 = r1 instanceof java.lang.String
            if (r0 == 0) goto L3b
            r7 = r1
            java.lang.String r7 = (java.lang.String) r7
        L3b:
            r1 = 0
            if (r3 == 0) goto L6d
            if (r2 == 0) goto L6d
            if (r7 == 0) goto L6d
            X.0E6Y r0 = X.C352880Dlj.LIZ(r4, r3, r2)
            if (r0 != 0) goto L56
            return r1
        L49:
            r1 = r7
            goto L34
        L4b:
            r2 = r7
            goto L2c
        L4d:
            r2 = r7
            goto L26
        L4f:
            r3 = r7
            goto L1e
        L51:
            r1 = r7
        L52:
            r3 = r7
            goto L18
        L54:
            r1 = r7
            goto La
        L56:
            com.bytedance.android.ec.yata.event.common.AbsYataEventCenter r1 = r4.LJIIJJI()
            X.0E63 r3 = X.C0E62.LIZIZ
            r5 = 0
            java.lang.String r6 = r0.getKey()
            java.lang.String r9 = "onBackKeyPressed"
            r8 = r5
            X.0E6k r0 = r3.LIZ(r4, r5, r6, r7, r8, r9)
            r1.LJII(r0)
            r0 = 1
            return r0
        L6d:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.sku.inner.container.SkuYataFragment.showBackAlertIfNeeded(com.bytedance.android.ec.yata.YaTaInstance):boolean");
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        SkuCommonLog.LIZJ("SkuYataFragmentPage", "onAttach");
        if (!SkuYataTemplateManager.LIZ.compareAndSet(false, true)) {
            SkuCommonLog.LIZJ("SkuTemplateManager", "injectCustomWidget  已经注册过，return");
        } else {
            SkuCommonLog.LIZJ("SkuTemplateManager", "injectCustomWidget  注册自定义组件");
            SliceRender sliceRender = SliceRender.INSTANCE;
            List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new BaseSlcPoolCreator[]{new BaseSlcPoolCreator() { // from class: X.0Dk2
                @Override // com.bytedance.android.ecom.arch.slice.render.cache.BaseSlcPoolCreator, com.bytedance.android.ecom.arch.slice.render.cache.ISlcPoolCreator
                public final boolean canPreCreate() {
                    return true;
                }

                @Override // com.bytedance.android.ecom.arch.slice.render.cache.ISlcPoolCreator
                public final String getElementType() {
                    return "View";
                }

                @Override // com.bytedance.android.ecom.arch.slice.render.cache.BaseSlcPoolCreator, com.bytedance.android.ecom.arch.slice.render.cache.ISlcPoolCreator
                public final float threshold() {
                    return 0.2f;
                }

                @Override // com.bytedance.android.ecom.arch.slice.render.cache.BaseSlcPoolCreator, com.bytedance.android.ecom.arch.slice.render.cache.ISlcPoolCreator
                public final int poolSize() {
                    int i = C017Z.LIZ;
                    return ECSettingKeys.getEC_SKU_PAGE_CONFIG().LJ();
                }
            }, new BaseSlcPoolCreator() { // from class: X.0Dk3
                @Override // com.bytedance.android.ecom.arch.slice.render.cache.BaseSlcPoolCreator, com.bytedance.android.ecom.arch.slice.render.cache.ISlcPoolCreator
                public final boolean canPreCreate() {
                    return true;
                }

                @Override // com.bytedance.android.ecom.arch.slice.render.cache.ISlcPoolCreator
                public final String getElementType() {
                    return "Image";
                }

                @Override // com.bytedance.android.ecom.arch.slice.render.cache.BaseSlcPoolCreator, com.bytedance.android.ecom.arch.slice.render.cache.ISlcPoolCreator
                public final float threshold() {
                    return 0.2f;
                }

                @Override // com.bytedance.android.ecom.arch.slice.render.cache.BaseSlcPoolCreator, com.bytedance.android.ecom.arch.slice.render.cache.ISlcPoolCreator
                public final int poolSize() {
                    int i = C017Z.LIZ;
                    return ECSettingKeys.getEC_SKU_PAGE_CONFIG().LIZIZ();
                }
            }, new BaseSlcPoolCreator() { // from class: X.0Dk4
                @Override // com.bytedance.android.ecom.arch.slice.render.cache.BaseSlcPoolCreator, com.bytedance.android.ecom.arch.slice.render.cache.ISlcPoolCreator
                public final boolean canPreCreate() {
                    return true;
                }

                @Override // com.bytedance.android.ecom.arch.slice.render.cache.ISlcPoolCreator
                public final String getElementType() {
                    return "Text";
                }

                @Override // com.bytedance.android.ecom.arch.slice.render.cache.BaseSlcPoolCreator, com.bytedance.android.ecom.arch.slice.render.cache.ISlcPoolCreator
                public final float threshold() {
                    return 0.2f;
                }

                @Override // com.bytedance.android.ecom.arch.slice.render.cache.BaseSlcPoolCreator, com.bytedance.android.ecom.arch.slice.render.cache.ISlcPoolCreator
                public final int poolSize() {
                    int i = C017Z.LIZ;
                    return ECSettingKeys.getEC_SKU_PAGE_CONFIG().LIZLLL();
                }
            }});
            sliceRender.getClass();
            SliceRender.LIZLLL("yata_sku", listListOf);
        }
        this.skuCommonAbility.LJJIFFI();
        SkuYataTemplateManager.LIZ(context);
        final SkuYataEventController eventController = getEventController();
        eventController.getClass();
        EventBusWrapper.register(eventController);
        ECLiveHybridUtil.registerJsEventSubscriber("closeHalfSku", eventController.LIZIZ);
        eventController.LIZ.getSkuCommonAbility().LJIILJJIL(eventController.LIZ, new InterfaceC350000Dh5() { // from class: X.0Dji
            @Override // X.InterfaceC350000Dh5
            public void onChartEvent() {
                eventController.LIZ.getSkuCommonAbility().LJJ(SkuHandleEventOpportunity.CLOTHES_SIZE_ASSISTANT, null);
            }

            @Override // X.InterfaceC350000Dh5
            public void onPoiInfoEvent(ProductSelectPoiInfo productSelectPoiInfo) {
                eventController.LIZ.getViewModel().c.LIZJ = productSelectPoiInfo;
                eventController.LIZ.getSkuCommonAbility().LJJ(SkuHandleEventOpportunity.POI_STORE_ENTRY, null);
            }

            @Override // X.InterfaceC350000Dh5
            public final void LIZ(C352930Dlo nextPageEventData) {
                Intrinsics.checkNotNullParameter(nextPageEventData, "nextPageEventData");
                if (C337620D5h.LIZJ(nextPageEventData.LIZ) && Intrinsics.areEqual(nextPageEventData.LIZ, eventController.LIZ.getSessionId())) {
                    eventController.LIZ.getSkuCommonAbility().LJJ(SkuHandleEventOpportunity.PAY_FOR_FIX_NEXT_PAGE_EVENT, nextPageEventData);
                }
            }

            @Override // X.InterfaceC350000Dh5
            public final void LIZJ(JSONObject params) {
                Intrinsics.checkNotNullParameter(params, "params");
                String strOptString = params.optString("pre_session_id");
                if ((strOptString == null || strOptString.length() == 0 || Intrinsics.areEqual(params.optString("pre_session_id"), eventController.LIZ.getSessionId())) && params.optInt("page_scene") == 0) {
                    eventController.LIZ.getSkuCommonAbility().LJJ(SkuHandleEventOpportunity.QUIT_BUYNOW_PAGE, null);
                }
            }

            @Override // X.InterfaceC350000Dh5
            public void onCarModelEvent(CarModelSelectInfo carInfo) {
                Intrinsics.checkNotNullParameter(carInfo, "carInfo");
                C351660Djl c351660Djl = new C351660Djl(carInfo.getId(), carInfo.getModel());
                eventController.LIZ.getViewModel().a.setSelectCarId(carInfo.getId());
                eventController.LIZ.getViewModel().c.LIZIZ = c351660Djl;
                eventController.LIZ.getSkuCommonAbility().LJJ(SkuHandleEventOpportunity.CAR_ADAPTER, null);
            }

            @Override // X.InterfaceC350000Dh5
            public void onIMClosedEvent(String str) {
                if (C337620D5h.LIZJ(str) && Intrinsics.areEqual(str, eventController.LIZ.getViewModel().a.getProductId())) {
                    eventController.LIZ.getSkuCommonAbility().LJJ(SkuHandleEventOpportunity.RECEIVE_UPDATE_SKU_NOTICE, null);
                }
            }

            @Override // X.InterfaceC350000Dh5
            public final void LIZIZ(JSONObject params) {
                Intrinsics.checkNotNullParameter(params, "params");
                String strOptString = params.optString("pre_session_id");
                if ((strOptString == null || strOptString.length() == 0 || Intrinsics.areEqual(params.optString("pre_session_id"), eventController.LIZ.getSessionId())) && eventController.LIZ.getViewModel().a.getActionType() != 6) {
                    eventController.LIZ.getViewModel().c.LJ.updateCloseType(2);
                    eventController.LIZ.dismissAllowingStateLoss();
                }
            }
        });
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        IECBuyNowService buyNowService;
        InterfaceC351540DjZ interfaceC351540DjZ;
        super.onCreate(bundle);
        Lazy lazy = SkuCommonLog.LIZ;
        SkuCommonLog.LIZ("SkuYataFragmentPage", AFLambdaS303S0000000_7.get$arr$(681));
        if (ECSettingKeys.INSTANCE.getEC_SKU_BUY_PANEL_ANIM()) {
            setStyle(0, R.style.__res_0x7f120b0c);
        } else {
            setStyle(0, R.style.__res_0x7f12069c);
        }
        registerBtm();
        initData();
        initTracker();
        SkuYataViewModel viewModel = getViewModel();
        SkuYataQueryFrom queryFrom = SkuYataQueryFrom.FIRST_SCREEN;
        viewModel.getClass();
        Intrinsics.checkNotNullParameter(queryFrom, "queryFrom");
        SkuYataQueryFetcher skuYataQueryFetcher = viewModel.d;
        if (skuYataQueryFetcher != null) {
            skuYataQueryFetcher.LIZIZ(queryFrom);
        }
        IPreConnectAbility iPreConnectAbilityLIZ = C350570Di0.LIZ();
        if (iPreConnectAbilityLIZ != null) {
            PreConnectAbilityExt.INSTANCE.preConnectHost(iPreConnectAbilityLIZ, this, C415730GBs.LIZ, null);
        }
        Context context = getContext();
        if (context != null && (interfaceC351540DjZ = this.skuPanelAction) != null) {
            interfaceC351540DjZ.LIZJ(context, getViewModel().c.LJ);
        }
        IEShoppingService iEShoppingService = (IEShoppingService) ECSdk.INSTANCE.getService(IEShoppingService.class);
        if (iEShoppingService != null && (buyNowService = iEShoppingService.getBuyNowService()) != null) {
            buyNowService.clearCurrentChainMonitor();
        }
    }

    @Override // X.InterfaceC291580BOf
    public void doEventTrack(String eventName, Map<String, Object> params) {
        InterfaceC363200E5r interfaceC363200E5rLJ;
        InterfaceC357660DtR interfaceC357660DtRLIZLLL;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        YaTaInstance yaTaInstance = this.yataInstance;
        if (yaTaInstance != null && (interfaceC363200E5rLJ = yaTaInstance.LJ()) != null && (interfaceC357660DtRLIZLLL = interfaceC363200E5rLJ.LIZLLL()) != null) {
            interfaceC357660DtRLIZLLL.LIZ(eventName, params);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Window window;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        SkuCommonLog.LIZJ("SkuYataFragmentPage", "onViewCreated");
        getBtmPageFinder().view = view;
        initView();
        initYataSlice();
        initSubscribe();
        IEcTurnaroundService iECTurnaroundService = ((IEShoppingHostService) ECServiceManager.INSTANCE.getService(IEShoppingHostService.class)).getIECTurnaroundService();
        if (iECTurnaroundService != null) {
            Dialog dialog = getDialog();
            if (dialog != null) {
                window = dialog.getWindow();
            } else {
                window = null;
            }
            iECTurnaroundService.tryAddBackThirdPartyAppBtn(window);
        }
        initDebug();
    }

    @Override // androidx.fragment.app.DialogFragment
    public void showNow(FragmentManager manager, String str) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        try {
            List<Fragment> fragments = manager.getFragments();
            Intrinsics.checkNotNullExpressionValue(fragments, "getFragments(...)");
            Fragment fragment = (Fragment) CollectionsKt___CollectionsKt.lastOrNull((List) fragments);
            if ((fragment instanceof SkuYataFragment) && ((SkuYataFragment) fragment).isVisible()) {
                Lazy lazy = SkuCommonLog.LIZ;
                SkuCommonLog.LIZ("SkuYataFragmentPage", AFLambdaS303S0000000_7.get$arr$(682));
                return;
            }
            Activity currentActivity = ECAppInfoService.INSTANCE.getCurrentActivity();
            if (currentActivity != null && !currentActivity.isFinishing()) {
                Lazy lazy2 = SkuCommonLog.LIZ;
                SkuCommonLog.LIZ("SkuYataFragmentPage", AFLambdaS303S0000000_7.get$arr$(683));
                super.showNow(manager, str);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.sk.inn1.con.sku26", "snow", "java/lang/Exception", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(e);
        }
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public <VM1 extends JediViewModel<S1>, S1 extends State, R> R withState(VM1 vm1, Function1<? super S1, ? extends R> function1) {
        return (R) JediView.DefaultImpls.withState(this, vm1, function1);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Function1<? super PROP1, ? extends R> function1) {
        return (R) JediView.DefaultImpls.withSubstate(this, middleware, function1);
    }

    public void onPopupWillShow(C0E6Y c0e6y, IPopupConfig config) {
        int iLIZIZ;
        Integer numValueOf;
        InterfaceC363410E6m nodeInfo;
        NodeData nodeData;
        Map<String, Object> fields;
        Object obj;
        Intrinsics.checkNotNullParameter(config, "config");
        String strLIZJ = config.LIZJ();
        if (strLIZJ != null && strLIZJ.length() != 0) {
            YaTaInstance yaTaInstance = this.yataInstance;
            Object obj2 = "";
            if (yaTaInstance != null) {
                String strLIZJ2 = config.LIZJ();
                if (strLIZJ2 == null) {
                    strLIZJ2 = "";
                }
                C0E6Y c0e6yLJIIZILJ = yaTaInstance.LJIIZILJ(strLIZJ2);
                if (c0e6yLJIIZILJ != null && (nodeInfo = c0e6yLJIIZILJ.getNodeInfo()) != null && (nodeData = nodeInfo.getNodeData()) != null && (fields = nodeData.getFields()) != null && (obj = fields.get("popup_code")) != null) {
                    obj2 = obj;
                }
            }
            if (Intrinsics.areEqual(obj2, "MINI_CART_POPUP")) {
                try {
                    LinearLayout linearLayout = (LinearLayout) _$_findCachedViewById(R.id.yhy);
                    View childAt = linearLayout.getChildAt(linearLayout.getChildCount() - 1);
                    if (childAt != null && (numValueOf = Integer.valueOf(childAt.getMeasuredHeight())) != null) {
                        iLIZIZ = numValueOf.intValue();
                    } else {
                        iLIZIZ = C357840Dtj.LIZIZ(52);
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.sh.sk.inn1.con.sku26", "onPopupWillShow", "java/lang/Throwable", ProfileManager.VERSION);
                    iLIZIZ = C357840Dtj.LIZIZ(52);
                }
                int iIntValue = ((Number) config.getParam("height", -1)).intValue();
                if (iIntValue > 0) {
                    config.putParam("height", Integer.valueOf(iIntValue - iLIZIZ));
                }
                config.putParam("bottom_offset", Integer.valueOf(iLIZIZ));
            }
        }
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public <S extends State> Disposable subscribe(JediViewModel<S> jediViewModel, SubscriptionConfig<S> subscriptionConfig, Function2<? super IdentitySubscriber, ? super S, Unit> function2) {
        return JediView.DefaultImpls.subscribe(this, jediViewModel, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, R> R withState(VM1 vm1, VM2 vm2, Function2<? super S1, ? super S2, ? extends R> function2) {
        return (R) JediView.DefaultImpls.withState(this, vm1, vm2, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Function2<? super PROP1, ? super PROP2, ? extends R> function2) {
        return (R) JediView.DefaultImpls.withSubstate(this, middleware, middleware2, function2);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        SkuCommonLog.LIZJ("SkuYataFragmentPage", "onCreateView");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3520, viewGroup, false);
    }

    public void onUplinkEnd(C351390DjK c351390DjK, C358600Dux model, C353200DmF c353200DmF) {
        Intrinsics.checkNotNullParameter(model, "model");
        SkuCommonLog.LIZJ("SkuYataFragmentPage", "onUplinkEnd");
        HandlerC361120Dz1 handlerC361120Dz1 = SkuCommonThreadUtils.LIZ;
        SkuCommonThreadUtils.LIZJ(new ALambdaS128S0400000_7(c351390DjK, c353200DmF, this, model, 31));
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0033  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onMaskClick(X.C0E6Y r15, com.bytedance.android.ec.yata.common.popup.IPopupConfig r16, java.util.Map<java.lang.String, ? extends android.view.View> r17) {
        /*
            r14 = this;
            java.lang.String r0 = "root"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r15, r0)
            java.lang.String r0 = "config"
            r1 = r16
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            java.lang.String r0 = "containerMap"
            r1 = r17
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            X.0E6m r0 = r15.getNodeInfo()
            com.bytedance.android.ec.yata.common.protocol.data.NodeData r2 = r0.getNodeData()
            r6 = 0
            if (r2 == 0) goto L33
            java.lang.Class<java.lang.String> r0 = java.lang.String.class
            kotlin.reflect.KClass r1 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(r0)
            java.lang.String r0 = "popup_code"
            java.lang.Object r2 = r2.LJIIIZ(r0, r1)
            boolean r0 = r2 instanceof java.lang.String
            if (r0 != 0) goto L2f
            r2 = r6
        L2f:
            java.lang.String r2 = (java.lang.String) r2
            if (r2 != 0) goto L35
        L33:
            java.lang.String r2 = ""
        L35:
            int r0 = r2.length()
            if (r0 != 0) goto L3c
            return
        L3c:
            com.bytedance.android.ec.yata.YaTaInstance r0 = r14.yataInstance
            if (r0 == 0) goto Ld3
            java.util.Map r1 = r0.LJIIIZ()
            if (r1 == 0) goto Ld3
            java.lang.String r0 = "popup_mask_click_events"
            java.lang.Object r1 = r1.get(r0)
        L4c:
            boolean r0 = r1 instanceof java.util.Map
            if (r0 == 0) goto L54
            java.util.Map r1 = (java.util.Map) r1
            if (r1 != 0) goto L58
        L54:
            java.util.Map r1 = kotlin.collections.MapsKt.emptyMap()
        L58:
            java.lang.Object r1 = r1.get(r2)
            boolean r0 = r1 instanceof java.util.Map
            if (r0 == 0) goto L64
            java.util.Map r1 = (java.util.Map) r1
            if (r1 != 0) goto L68
        L64:
            java.util.Map r1 = kotlin.collections.MapsKt.emptyMap()
        L68:
            boolean r0 = r1.isEmpty()
            r0 = r0 ^ 1
            if (r0 == 0) goto Ld6
            java.lang.String r0 = "trigger_type"
            java.lang.Object r5 = r1.get(r0)
            java.lang.String r0 = "match_vo"
            java.lang.Object r4 = r1.get(r0)
            boolean r0 = r4 instanceof java.util.Map
            if (r0 == 0) goto Ld1
            java.util.Map r4 = (java.util.Map) r4
        L82:
            java.lang.String r0 = "extra"
            java.lang.Object r3 = r1.get(r0)
            com.bytedance.android.ec.yata.YaTaInstance r2 = r14.yataInstance
            if (r2 == 0) goto Lcf
            kotlin.jvm.internal.ALambdaS891S0100000_7 r1 = new kotlin.jvm.internal.ALambdaS891S0100000_7
            r0 = 462(0x1ce, float:6.47E-43)
            r1.<init>(r4, r0)
            java.util.List r0 = r2.LJIJI(r1)
        L97:
            com.bytedance.android.ec.yata.YaTaInstance r8 = r14.yataInstance
            if (r8 == 0) goto Ld6
            if (r0 == 0) goto Ld6
            java.util.Iterator r2 = r0.iterator()
        La1:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto Ld6
            java.lang.Object r0 = r2.next()
            X.0E6Y r0 = (X.C0E6Y) r0
            com.bytedance.android.ec.yata.event.common.AbsYataEventCenter r1 = r8.LJIIJJI()
            X.0E63 r7 = X.C0E62.LIZIZ
            r9 = 0
            java.lang.String r10 = r0.LJIJJ()
            java.lang.String r11 = java.lang.String.valueOf(r5)
            boolean r0 = r3 instanceof java.util.Map
            if (r0 == 0) goto Lcd
            r12 = r3
            java.util.Map r12 = (java.util.Map) r12
        Lc3:
            java.lang.String r13 = "SkuYataFragment_onClickMask"
            X.0E6k r0 = r7.LIZ(r8, r9, r10, r11, r12, r13)
            r1.LJII(r0)
            goto La1
        Lcd:
            r12 = r6
            goto Lc3
        Lcf:
            r0 = r6
            goto L97
        Ld1:
            r4 = r6
            goto L82
        Ld3:
            r1 = r6
            goto L4c
        Ld6:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.sku.inner.container.SkuYataFragment.onMaskClick(X.0E6Y, com.bytedance.android.ec.yata.common.popup.IPopupConfig, java.util.Map):void");
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public <S extends State, A> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, SubscriptionConfig<Tuple1<A>> subscriptionConfig, Function2<? super IdentitySubscriber, ? super A, Unit> function2) {
        return JediView.DefaultImpls.selectSubscribe(this, jediViewModel, kProperty1, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, Function3<? super S1, ? super S2, ? super S3, ? extends R> function3) {
        return (R) JediView.DefaultImpls.withState(this, vm1, vm2, vm3, function3);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Function3<? super PROP1, ? super PROP2, ? super PROP3, ? extends R> function3) {
        return (R) JediView.DefaultImpls.withSubstate(this, middleware, middleware2, middleware3, function3);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public <S extends State, A, B> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, SubscriptionConfig<Tuple2<A, B>> subscriptionConfig, Function3<? super IdentitySubscriber, ? super A, ? super B, Unit> function3) {
        return JediView.DefaultImpls.selectSubscribe(this, jediViewModel, kProperty1, kProperty12, subscriptionConfig, function3);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, VM4 extends JediViewModel<S4>, S4 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, VM4 vm4, Function4<? super S1, ? super S2, ? super S3, ? super S4, ? extends R> function4) {
        return (R) JediView.DefaultImpls.withState(this, vm1, vm2, vm3, vm4, function4);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, M4 extends Middleware<S4, PROP4>, PROP4 extends State, S4 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Middleware<S4, PROP4> middleware4, Function4<? super PROP1, ? super PROP2, ? super PROP3, ? super PROP4, ? extends R> function4) {
        return (R) JediView.DefaultImpls.withSubstate(this, middleware, middleware2, middleware3, middleware4, function4);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public <S extends State, T> Disposable asyncSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends Async<? extends T>> kProperty1, SubscriptionConfig<Tuple1<Async<T>>> subscriptionConfig, Function2<? super IdentitySubscriber, ? super Throwable, Unit> function2, Function1<? super IdentitySubscriber, Unit> function1, Function2<? super IdentitySubscriber, ? super T, Unit> function22) {
        return JediView.DefaultImpls.asyncSubscribe(this, jediViewModel, kProperty1, subscriptionConfig, function2, function1, function22);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public <S extends State, A, B, C> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, SubscriptionConfig<Tuple3<A, B, C>> subscriptionConfig, Function4<? super IdentitySubscriber, ? super A, ? super B, ? super C, Unit> function4) {
        return JediView.DefaultImpls.selectSubscribe(this, jediViewModel, kProperty1, kProperty12, kProperty13, subscriptionConfig, function4);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, VM4 extends JediViewModel<S4>, S4 extends State, VM5 extends JediViewModel<S5>, S5 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, VM4 vm4, VM5 vm5, Function5<? super S1, ? super S2, ? super S3, ? super S4, ? super S5, ? extends R> function5) {
        return (R) JediView.DefaultImpls.withState(this, vm1, vm2, vm3, vm4, vm5, function5);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, M4 extends Middleware<S4, PROP4>, PROP4 extends State, S4 extends State, M5 extends Middleware<S5, PROP5>, PROP5 extends State, S5 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Middleware<S4, PROP4> middleware4, Middleware<S5, PROP5> middleware5, Function5<? super PROP1, ? super PROP2, ? super PROP3, ? super PROP4, ? super PROP5, ? extends R> function5) {
        return (R) JediView.DefaultImpls.withSubstate(this, middleware, middleware2, middleware3, middleware4, middleware5, function5);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public <S extends State, A, B, C, D> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, KProperty1<S, ? extends D> kProperty14, SubscriptionConfig<Tuple4<A, B, C, D>> subscriptionConfig, Function5<? super IdentitySubscriber, ? super A, ? super B, ? super C, ? super D, Unit> function5) {
        return JediView.DefaultImpls.selectSubscribe(this, jediViewModel, kProperty1, kProperty12, kProperty13, kProperty14, subscriptionConfig, function5);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public <S extends State, A, B, C, D, E> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, KProperty1<S, ? extends D> kProperty14, KProperty1<S, ? extends E> kProperty15, SubscriptionConfig<Tuple5<A, B, C, D, E>> subscriptionConfig, Function6<? super IdentitySubscriber, ? super A, ? super B, ? super C, ? super D, ? super E, Unit> function6) {
        return JediView.DefaultImpls.selectSubscribe(this, jediViewModel, kProperty1, kProperty12, kProperty13, kProperty14, kProperty15, subscriptionConfig, function6);
    }
}
