package com.bytedance.android.shopping.collect.container;

import X.AbstractC362200E1v;
import X.C0E64;
import X.C1830000xc3;
import X.C352090DkS;
import X.C352130DkW;
import X.C353160DmB;
import X.C357020DsP;
import X.C357030DsQ;
import X.C357050DsS;
import X.C357100DsX;
import X.C357190Dsg;
import X.C357230Dsk;
import X.C357280Dsp;
import X.C357330Dsu;
import X.C358600Dux;
import X.C363330E6e;
import X.HandlerC361110Dz0;
import X.InterfaceC1056103xs;
import X.InterfaceC1074770dxw;
import X.InterfaceC20318814Vr;
import X.InterfaceC352200Dkd;
import X.InterfaceC357490DtA;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.core.async.DisposableScope;
import com.bytedance.android.ec.core.async.DisposableScopeKt;
import com.bytedance.android.ec.core.async.IDisposableScope;
import com.bytedance.android.ec.core.hybrid.utils.ECLiveHybridUtil;
import com.bytedance.android.ec.core.jedi.ReflectViewModelFactory;
import com.bytedance.android.ec.core.legacy.AbsFragment;
import com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.ec.yata.YaTaInstance;
import com.bytedance.android.ec.yata.common.protocol.data.NodeData;
import com.bytedance.android.ec.yata.event.common.AbsASyncHandleFunction;
import com.bytedance.android.ec.yata.view.render.delegate.YataSliceRenderInfo;
import com.bytedance.android.ecom.arch.slice.render.context.SlcRenderContext;
import com.bytedance.android.shopping.collect.common.controller.CollectHandleEventOpportunity;
import com.bytedance.android.shopping.collect.common.function.CollectCommonHandleEventWhenAppearFunction;
import com.bytedance.android.shopping.collect.container.CollectYataFragment;
import com.bytedance.android.shopping.collect.container.CollectYataViewModel;
import com.bytedance.android.shopping.collect.controller.CollectYataStatusController;
import com.bytedance.android.shopping.collect.custom_view.CollectGoodsLinkedScrollView;
import com.bytedance.android.shopping.collect.custom_view.CollectRootContainerConstraintLayout;
import com.bytedance.android.shopping.collect.custom_view.MaxHeightRecyclerView;
import com.bytedance.android.shopping.collect.function.base.CollectYataToastFunction;
import com.bytedance.android.shopping.collect.monitor.fps.CollectYataFpsMonitor;
import com.bytedance.android.shopping.collect.repo.CollectYataQueryFetcher;
import com.bytedance.android.shopping.collect.repo.model.CollectParams;
import com.bytedance.android.shopping.collect.slice.CollectYataTemplateManager;
import com.bytedance.android.shopping.collect.util.CollectCommonLog;
import com.bytedance.android.shopping.collect.yata.ability.CollectYataAbilityProvider;
import com.bytedance.android.shopping.yata.init.YataBuilderManager;
import com.bytedance.android.ui.ec.widget.tools.UnitExtensionKt;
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
import com.ss.android.ugc.aweme.R;
import io.reactivex.Completable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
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
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.ALambdaS944S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.reflect.KProperty1;

/* loaded from: classes53.dex */
public final class CollectYataFragment extends AbsFragment implements JediView, ViewModelFactoryOwner<ReflectViewModelFactory>, IDisposableScope, InterfaceC1074770dxw {
    public static final /* synthetic */ int s = 0;
    public final /* synthetic */ DisposableScope c = new DisposableScope();
    public final ReflectViewModelFactory d = new ReflectViewModelFactory();
    public final lifecycleAwareLazy e;
    public final Lazy f;
    public final Lazy g;
    public RecyclerView h;
    public YaTaInstance j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final C357020DsP f7086m;
    public CollectParams n;
    public boolean o;
    public long p;
    public int q;
    public final C357280Dsp r;

    @Override // com.bytedance.android.ec.core.async.IDisposableScope, X.InterfaceC325100Ci1
    public final Disposable add(Disposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "disposable");
        this.c.add(disposable);
        return disposable;
    }

    @Override // com.bytedance.android.ec.core.async.IDisposableScope
    public final void clearDisposable() {
        this.c.clearDisposable();
    }

    @Override // com.bytedance.android.ec.core.async.IDisposableScope
    public final CompositeDisposable compositeDisposable() {
        return this.c.compositeDisposable();
    }

    @Override // com.bytedance.android.ec.core.legacy.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/shopping/collect/container/CollectYataFragment";
    }

    @Override // com.bytedance.android.ec.core.legacy.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "CollectYataFragment";
    }

    @Override // com.bytedance.android.ec.core.async.IDisposableScope
    public final void remove(Disposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "disposable");
        this.c.remove(disposable);
    }

    @Override // com.bytedance.jedi.arch.ViewModelFactoryOwner
    public final ViewModelProvider.Factory getViewModelFactory() {
        return this.d;
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.LifecycleOwnerHolder
    public final LifecycleOwner getLifecycleOwner() {
        JediView.DefaultImpls.getLifecycleOwner(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ISubscriber
    public final LifecycleOwnerHolder getLifecycleOwnerHolder() {
        JediView.DefaultImpls.getLifecycleOwnerHolder(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.ReceiverHolder
    public final IReceiver getReceiver() {
        JediView.DefaultImpls.getReceiver(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ISubscriber
    public final ReceiverHolder<IdentitySubscriber> getReceiverHolder() {
        JediView.DefaultImpls.getReceiverHolder(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final boolean getUniqueOnlyGlobal() {
        return JediView.DefaultImpls.getUniqueOnlyGlobal(this);
    }

    @Override // X.InterfaceC1074770dxw
    public final void IT() {
        C357100DsX.LIZIZ(this.n, this.q, xV(), null);
    }

    @Override // X.InterfaceC1074770dxw
    public final RecyclerView Wp() {
        CollectGoodsLinkedScrollView collectGoodsLinkedScrollViewUV = uV();
        if (collectGoodsLinkedScrollViewUV != null) {
            return collectGoodsLinkedScrollViewUV.getRv();
        }
        return null;
    }

    public final PageFinder getBtmPageFinder() {
        Object value = this.l.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (PageFinder) value;
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ReceiverHolder
    public final IdentitySubscriber getReceiver() {
        JediView.DefaultImpls.getReceiver(this);
        return this;
    }

    public final CollectYataStatusController wV() {
        return (CollectYataStatusController) this.f.getValue();
    }

    public final CollectYataViewModel xV() {
        return (CollectYataViewModel) this.e.getValue();
    }

    @Override // X.InterfaceC1074770dxw
    public final boolean DT() {
        MaxHeightRecyclerView maxHeightRecyclerView;
        RecyclerView recyclerViewWp = Wp();
        if (recyclerViewWp instanceof MaxHeightRecyclerView) {
            maxHeightRecyclerView = (MaxHeightRecyclerView) recyclerViewWp;
        } else {
            maxHeightRecyclerView = null;
        }
        if (maxHeightRecyclerView == null || (maxHeightRecyclerView.b <= 0 && maxHeightRecyclerView.c)) {
            return true;
        }
        return false;
    }

    public final CollectGoodsLinkedScrollView uV() {
        View view = getView();
        if (view != null) {
            return (CollectGoodsLinkedScrollView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.d6i);
        }
        return null;
    }

    public final LinearLayout vV() {
        LinearLayout linearLayout;
        View view = getView();
        if (view == null || (linearLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.d6z)) == null) {
            return new LinearLayout(getContext());
        }
        return linearLayout;
    }

    /* JADX WARN: Type inference failed for: r0v17, types: [X.0Dsp] */
    public CollectYataFragment() {
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(CollectYataViewModel.class);
        ALambdaS838S0100000_7 aLambdaS838S0100000_7 = new ALambdaS838S0100000_7(orCreateKotlinClass, 527);
        this.e = new lifecycleAwareLazy(this, aLambdaS838S0100000_7, new ALambdaS128S0400000_7(this, aLambdaS838S0100000_7, orCreateKotlinClass, AFLambdaS420S0000000_7.get$arr$(9), 8));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 528));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 522));
        this.k = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(349));
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 521));
        this.f7086m = new C357020DsP();
        this.r = new InterfaceC1056103xs() { // from class: X.0Dsp
            @Override // X.InterfaceC1056103xs
            public void onTouchEvent(MotionEvent motionEvent) {
                C357350Dsw c357350DswInvoke;
                if (motionEvent != null) {
                    if ((motionEvent.getAction() == 1 || motionEvent.getAction() == 3) && (c357350DswInvoke = CollectYataTemplateManager.LIZJ.LIZ.invoke()) != null) {
                        c357350DswInvoke.LJII();
                    }
                }
            }
        };
    }

    @Override // com.bytedance.android.ec.core.legacy.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        Map params = MapsKt__MapsKt.mapOf(TuplesKt.to("is_page_show", Boolean.valueOf(this.o)), TuplesKt.to("page_duartion", Long.valueOf((System.currentTimeMillis() - this.p) / 1000)));
        CollectYataViewModel viewModel = xV();
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(params);
        linkedHashMap.put("status", "exit");
        viewModel.Yk1("collect_list_page_monitor", "collect_list_page_monitor_exit", linkedHashMap);
        super.onDestroy();
        YaTaInstance yaTaInstance = this.j;
        if (yaTaInstance != null) {
            yaTaInstance.destroy();
        }
        C357230Dsk c357230Dsk = this.f7086m.LJ;
        if (c357230Dsk != null) {
            Iterator<T> it = c357230Dsk.LIZ.iterator();
            while (it.hasNext()) {
                Pair pair = (Pair) it.next();
                ECLiveHybridUtil.unregisterJsEventSubscriber((String) pair.getFirst(), (IECJsEventSubscriber) pair.getSecond());
            }
        }
        C357020DsP c357020DsP = this.f7086m;
        getContext();
        c357020DsP.getClass();
        CollectYataQueryFetcher collectYataQueryFetcher = xV().c;
        String monitorId = null;
        if (collectYataQueryFetcher != null) {
            collectYataQueryFetcher.LIZLLL = null;
            Disposable disposable = collectYataQueryFetcher.LJ;
            if (disposable != null) {
                disposable.dispose();
            }
        }
        CollectYataTemplateManager.LIZ = null;
        CollectYataTemplateManager.LIZIZ = null;
        CollectParams collectParams = this.n;
        if (collectParams != null) {
            monitorId = collectParams.getMonitorId();
        }
        C357050DsS c357050DsSRemove = C357050DsS.LJII.remove(monitorId);
        if (c357050DsSRemove != null) {
            String monitorId2 = c357050DsSRemove.LIZ.getMonitorId();
            if (monitorId2 == null) {
                monitorId2 = "";
            }
            C352090DkS.LIZIZ.remove(monitorId2);
        }
    }

    public final void onUplinkStart(C358600Dux model) {
        Intrinsics.checkNotNullParameter(model, "model");
        C357020DsP c357020DsP = this.f7086m;
        c357020DsP.getClass();
        C357030DsQ c357030DsQ = c357020DsP.LIZJ;
        if (c357030DsQ != null) {
            c357030DsQ.LIZLLL = true;
        }
        HandlerC361110Dz0 handlerC361110Dz0 = C352130DkW.LIZ;
        C352130DkW.LIZ(new ALambdaS838S0100000_7(this, 526));
    }

    public final void zV(C358600Dux model) {
        Intrinsics.checkNotNullParameter(model, "model");
        C357020DsP c357020DsP = this.f7086m;
        c357020DsP.getClass();
        C357030DsQ c357030DsQ = c357020DsP.LIZJ;
        HandlerC361110Dz0 handlerC361110Dz0 = C352130DkW.LIZ;
        C352130DkW.LIZ(new ALambdaS838S0100000_7(this, 525));
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [X.0Dlw] */
    @Override // androidx.fragment.app.Fragment
    public final void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        CollectCommonLog.LIZJ("CollectYataFragmentPage", "onAttach");
        CollectYataTemplateManager.LIZ();
        CollectYataTemplateManager.LIZIZ(context);
        final C353160DmB c353160DmB = (C353160DmB) this.g.getValue();
        C357020DsP c357020DsP = c353160DmB.LIZ.f7086m;
        ?? r1 = new InterfaceC357490DtA() { // from class: X.0Dlw
            @Override // X.InterfaceC357490DtA
            public final void LIZ() {
                YaTaInstance yaTaInstanceInvoke;
                C357020DsP c357020DsP2 = c353160DmB.LIZ.f7086m;
                CollectHandleEventOpportunity opportunity = CollectHandleEventOpportunity.RECEIVE_PRODUCTS_CLEAN_UP;
                c357020DsP2.getClass();
                Intrinsics.checkNotNullParameter(opportunity, "opportunity");
                Function0<YaTaInstance> function0 = c357020DsP2.LIZ;
                if (function0 != null && (yaTaInstanceInvoke = function0.invoke()) != null) {
                    C353080Dm3 c353080Dm3 = c357020DsP2.LJFF;
                    c353080Dm3.getClass();
                    C353000Dlv c353000Dlv = c353080Dm3.LIZ.get(opportunity.getValue());
                    Lazy lazy = CollectCommonLog.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("handleEvent  opportunity:");
                    sb.append(opportunity);
                    sb.append("    info:");
                    sb.append(c353000Dlv);
                    CollectCommonLog.LIZJ("CollectHandleEventController", StringBuilderCache.release(sb));
                    if (c353000Dlv != null) {
                        yaTaInstanceInvoke.LJIIJJI().LJII(C0E62.LIZIZ.LIZ(yaTaInstanceInvoke, null, c353000Dlv.LIZLLL, c353000Dlv.LIZ, null, "CollectHandleEventController"));
                        if (!c353000Dlv.LIZJ) {
                            c353080Dm3.LIZ.remove(opportunity.getValue());
                        }
                    }
                }
            }
        };
        c357020DsP.getClass();
        if (c357020DsP.LJ == null) {
            c357020DsP.LJ = new C357230Dsk(r1);
        }
        C357230Dsk c357230Dsk = c357020DsP.LJ;
        if (c357230Dsk != null) {
            Iterator<T> it = c357230Dsk.LIZ.iterator();
            while (it.hasNext()) {
                Pair pair = (Pair) it.next();
                ECLiveHybridUtil.registerJsEventSubscriber((String) pair.getFirst(), (IECJsEventSubscriber) pair.getSecond());
            }
        }
    }

    @Override // com.bytedance.android.ec.core.legacy.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        Serializable serializable;
        CollectParams collectParams;
        C357190Dsg c357190Dsg;
        this.p = System.currentTimeMillis();
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        CollectYataQueryFetcher collectYataQueryFetcher = null;
        if (arguments != null) {
            serializable = arguments.getSerializable("collect_params");
        } else {
            serializable = null;
        }
        if ((serializable instanceof CollectParams) && (collectParams = (CollectParams) serializable) != null) {
            this.n = collectParams;
            CollectYataViewModel collectYataViewModelXV = xV();
            CollectParams collectParams2 = this.n;
            PageFinder pageFinder = getBtmPageFinder();
            Context context = getContext();
            if (context != null) {
                c357190Dsg = new C357190Dsg(context);
            } else {
                c357190Dsg = null;
            }
            ALambdaS838S0100000_7 aLambdaS838S0100000_7 = new ALambdaS838S0100000_7(this, 523);
            collectYataViewModelXV.getClass();
            Intrinsics.checkNotNullParameter(pageFinder, "pageFinder");
            collectYataViewModelXV.b = c357190Dsg;
            collectYataViewModelXV.a = collectParams2;
            collectYataViewModelXV.e = pageFinder;
            if (collectParams2 != null) {
                collectYataQueryFetcher = new CollectYataQueryFetcher(collectParams2);
            }
            collectYataViewModelXV.c = collectYataQueryFetcher;
            if (collectYataQueryFetcher != null) {
                collectYataQueryFetcher.LIZLLL = new ALambdaS891S0100000_7(collectYataViewModelXV, 292);
            }
            CollectYataQueryFetcher collectYataQueryFetcher2 = collectYataViewModelXV.c;
            if (collectYataQueryFetcher2 != null) {
                collectYataQueryFetcher2.LJFF = aLambdaS838S0100000_7;
            }
            C357020DsP c357020DsP = this.f7086m;
            ALambdaS838S0100000_7 aLambdaS838S0100000_72 = new ALambdaS838S0100000_7(this, 524);
            CollectParams collectParams3 = this.n;
            CollectYataViewModel collectYataViewModel = xV();
            JediView.DefaultImpls.getLifecycleOwner(this);
            c357020DsP.getClass();
            Intrinsics.checkNotNullParameter(collectYataViewModel, "collectYataViewModel");
            c357020DsP.LIZ = aLambdaS838S0100000_72;
            c357020DsP.LIZIZ = collectParams3;
            c357020DsP.LIZLLL = this;
            c357020DsP.LIZJ = new C357030DsQ(collectYataViewModel, aLambdaS838S0100000_72);
        }
        xV().Zk1(CollectYataQueryFrom.FIRST_ENTER);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, R> R withState(VM1 vm1, Function1<? super S1, ? extends R> function1) {
        return (R) JediView.DefaultImpls.withState(this, vm1, function1);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Function1<? super PROP1, ? extends R> function1) {
        return (R) JediView.DefaultImpls.withSubstate(this, middleware, function1);
    }

    @Override // com.bytedance.android.ec.core.legacy.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        RecyclerView recyclerView;
        boolean z;
        boolean z2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        LinearLayout linearLayout;
        RecyclerView recyclerView2;
        LinearLayout linearLayout2;
        CollectGoodsLinkedScrollView collectGoodsLinkedScrollViewUV;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        C357050DsS c357050DsSLIZ;
        CollectYataFpsMonitor collectYataFpsMonitor;
        Drawable drawable;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        CollectCommonLog.LIZJ("CollectYataFragmentPage", "onViewCreated");
        getBtmPageFinder().view = view;
        wV().LIZLLL(CollectYataStatusController.StatusType.SKELETON);
        CollectGoodsLinkedScrollView collectGoodsLinkedScrollViewUV2 = uV();
        if (collectGoodsLinkedScrollViewUV2 == null || (recyclerView = collectGoodsLinkedScrollViewUV2.getRv()) == null) {
            recyclerView = new RecyclerView(requireContext());
        }
        this.h = recyclerView;
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 1, false));
        CollectParams collectParams = this.n;
        if (collectParams != null && collectParams.isFromPersonal()) {
            z = true;
        } else {
            z = false;
        }
        if (z && ECAppInfoService.INSTANCE.isNightMode()) {
            Context context = recyclerView.getContext();
            if (context != null) {
                drawable = context.getDrawable(R.color.__res_0x7f060a70);
            } else {
                drawable = null;
            }
            recyclerView.setBackground(drawable);
        }
        CollectYataQueryFetcher collectYataQueryFetcher = xV().c;
        if (collectYataQueryFetcher != null && (c357050DsSLIZ = collectYataQueryFetcher.LIZ()) != null && (collectYataFpsMonitor = c357050DsSLIZ.LJ) != null) {
            collectYataFpsMonitor.LIZ(this.h);
        }
        CollectParams collectParams2 = this.n;
        if (collectParams2 != null && collectParams2.isFromPersonal()) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            View view2 = getView();
            if (view2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.j7__res_0x7f0a4530)) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(0);
            }
            RecyclerView recyclerView3 = this.h;
            if (recyclerView3 != null) {
                recyclerView3.setPadding(0, 0, 0, UnitExtensionKt.dp2px(8));
            }
        } else {
            View view3 = getView();
            if (view3 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.j7__res_0x7f0a4530)) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
            }
        }
        YataSliceRenderInfo.Companion.getClass();
        Context contextRequireContext = requireContext();
        Intrinsics.checkExpressionValueIsNotNull(contextRequireContext, "fragment.requireContext()");
        YataSliceRenderInfo yataSliceRenderInfoLIZ = YataSliceRenderInfo.Companion.LIZ(contextRequireContext, this, "yata_collects");
        SlcRenderContext slcRenderContext = yataSliceRenderInfoLIZ.getSlcRenderContext();
        Context contextRequireContext2 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
        CollectYataAbilityProvider collectYataAbilityProvider = new CollectYataAbilityProvider(contextRequireContext2, this, yataSliceRenderInfoLIZ);
        SlcRenderContext slcRenderContext2 = collectYataAbilityProvider.LIZJ.getSlcRenderContext();
        slcRenderContext2.setCustomGlobalProps(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("app_theme", collectYataAbilityProvider.LJ)));
        slcRenderContext2.setClickDebounceDefaultValue(false);
        int i = C357330Dsu.LIZ;
        slcRenderContext2.setClickInterval(ECSettingKeys.getEC_COLLECT_PAGE_CONFIG().LIZ());
        slcRenderContext2.setEnableLynxTypeface(true);
        C363330E6e c363330E6eLIZ = YataBuilderManager.LIZ("yata_collects", collectYataAbilityProvider, collectYataAbilityProvider.LIZJ, null, AFLambdaS359S0000000_7.get$arr$(157));
        View view4 = getView();
        if (view4 == null || (linearLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.d5_)) == null) {
            linearLayout = new LinearLayout(getContext());
        }
        C363330E6e.LIZLLL(c363330E6eLIZ, linearLayout);
        CollectGoodsLinkedScrollView collectGoodsLinkedScrollViewUV3 = uV();
        if (collectGoodsLinkedScrollViewUV3 == null || (recyclerView2 = collectGoodsLinkedScrollViewUV3.getRv()) == null) {
            recyclerView2 = new RecyclerView(requireContext());
        }
        C363330E6e.LIZIZ(c363330E6eLIZ, recyclerView2);
        View view5 = getView();
        if (view5 == null || (linearLayout2 = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id.d56)) == null) {
            linearLayout2 = new LinearLayout(getContext());
        }
        C363330E6e.LIZJ(c363330E6eLIZ, linearLayout2);
        c363330E6eLIZ.LJ("sort_panel", vV(), null, new C1830000xc3(0));
        YaTaInstance yaTaInstanceLIZ = c363330E6eLIZ.LIZ();
        this.j = yaTaInstanceLIZ;
        if (yaTaInstanceLIZ != null) {
            final CollectYataViewModel collectYataViewModelXV = xV();
            yaTaInstanceLIZ.LIZIZ(new AbstractC362200E1v(collectYataViewModelXV) { // from class: X.0Dsc
                public final CollectYataViewModel LIZ;

                @Override // X.AbstractC362200E1v
                public final void LIZIZ(C357680DtT modifier) {
                    Intrinsics.checkNotNullParameter(modifier, "modifier");
                }

                @Override // X.AbstractC362200E1v
                public final void LIZLLL() {
                }

                @Override // X.AbstractC362200E1v
                public final void LJ() {
                }

                {
                    Intrinsics.checkNotNullParameter(collectYataViewModelXV, "collectYataViewModel");
                    this.LIZ = collectYataViewModelXV;
                }

                @Override // X.AbstractC362200E1v
                public final void LIZJ(C357680DtT modifier) {
                    Map<String, Object> mapLJI;
                    C357190Dsg c357190Dsg;
                    InterfaceC363410E6m nodeInfo;
                    NodeData nodeData;
                    Intrinsics.checkNotNullParameter(modifier, "modifier");
                    String strLIZ = modifier.LIZ();
                    C0E6Y c0e6y = modifier.LIZ;
                    if (c0e6y != null && (nodeInfo = c0e6y.getNodeInfo()) != null && (nodeData = nodeInfo.getNodeData()) != null) {
                        mapLJI = nodeData.LJI();
                    } else {
                        mapLJI = null;
                    }
                    if (strLIZ != null && mapLJI != null && (c357190Dsg = this.LIZ.b) != null) {
                        c357190Dsg.LIZ.put(strLIZ, MapsKt__MapsKt.toMutableMap(mapLJI));
                    }
                }
            });
        }
        YaTaInstance yaTaInstance = this.j;
        if (yaTaInstance != null) {
            slcRenderContext.registerService("yataInstance", yaTaInstance);
        }
        this.k.getValue().getClass();
        for (Pair pair : CollectionsKt__CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to("selfToast", new CollectYataToastFunction(this)), TuplesKt.to("selfHandleEventWhenAppear", new AbsASyncHandleFunction(this) { // from class: X.0Dlx
            public final CollectYataFragment LIZ;

            {
                Intrinsics.checkNotNullParameter(this, "fragment");
                this.LIZ = this;
            }

            @Override // com.bytedance.android.ec.yata.event.common.AbsASyncHandleFunction
            public final void LIZJ(C0E62 input, Function1<? super C0E66, Unit> chainNextCallback) {
                String monitorId;
                Intrinsics.checkNotNullParameter(input, "input");
                Intrinsics.checkNotNullParameter(chainNextCallback, "chainNextCallback");
                CollectCommonLog.LIZJ("CollectSelfFun-selfHandleEventWhenAppear", "selfHandleEventWhenAppear");
                C357020DsP c357020DsP = this.LIZ.f7086m;
                c357020DsP.getClass();
                C353080Dm3 c353080Dm3 = c357020DsP.LJFF;
                CollectParams collectParams3 = c357020DsP.LIZIZ;
                if (collectParams3 != null) {
                    monitorId = collectParams3.getMonitorId();
                } else {
                    monitorId = null;
                }
                new CollectCommonHandleEventWhenAppearFunction(c353080Dm3, input, (C357050DsS) ((LinkedHashMap) C357050DsS.LJII).get(monitorId)).LIZ();
                chainNextCallback.invoke(C0E67.LIZJ(false, null, null, 7));
            }
        }), TuplesKt.to("selfQuitCollect", new C0E64(this) { // from class: X.0Dsf
            public final CollectYataFragment LIZ;

            {
                Intrinsics.checkNotNullParameter(this, "fragment");
                this.LIZ = this;
            }

            @Override // X.C0E64
            public final C0E66 LIZJ(C0E62 input) {
                Intrinsics.checkNotNullParameter(input, "input");
                CollectCommonLog.LIZJ("CollectSelfFun-selfQuitCollect", "selfQuitCollect");
                FragmentActivity activity = this.LIZ.getActivity();
                if (activity != null) {
                    activity.finish();
                }
                return C0E67.LIZJ(false, null, null, 7);
            }
        }), TuplesKt.to("selfOpenOrCloseSortPanel", new C0E64(this) { // from class: X.0DsY
            public final CollectYataFragment LIZ;

            {
                Intrinsics.checkNotNullParameter(this, "fragment");
                this.LIZ = this;
            }

            @Override // X.C0E64
            public final C0E66 LIZJ(C0E62 input) {
                Object obj;
                Intrinsics.checkNotNullParameter(input, "input");
                CollectCommonLog.LIZJ("CollectSelfFun-selfOpenOrCloseSortPanel", "selfOpenOrCloseSortPanel");
                Map<String, Object> mapLJJII = input.LJJII();
                if (mapLJJII != null) {
                    obj = mapLJJII.get("state");
                } else {
                    obj = null;
                }
                if (Intrinsics.areEqual(obj, "open")) {
                    this.LIZ.vV().setVisibility(0);
                } else {
                    this.LIZ.vV().setVisibility(8);
                }
                return C0E67.LIZJ(false, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("state", obj)), null, 5);
            }
        }), TuplesKt.to("selfDelay", new AbsASyncHandleFunction(this) { // from class: X.0DsU
            public final CollectYataFragment LIZ;

            {
                Intrinsics.checkNotNullParameter(this, "fragment");
                this.LIZ = this;
            }

            @Override // com.bytedance.android.ec.yata.event.common.AbsASyncHandleFunction
            public final void LIZJ(C0E62 input, final Function1<? super C0E66, Unit> chainNextCallback) throws Throwable {
                Object obj;
                Long l;
                final long jLongValue;
                Intrinsics.checkNotNullParameter(input, "input");
                Intrinsics.checkNotNullParameter(chainNextCallback, "chainNextCallback");
                CollectCommonLog.LIZJ("CollectSelfFun-selfDelay", "selfDelay");
                Map<String, Object> mapLJJII = input.LJJII();
                if (mapLJJII != null) {
                    obj = mapLJJII.get("duration");
                } else {
                    obj = null;
                }
                if (obj instanceof Long) {
                    l = (Long) obj;
                } else {
                    l = null;
                }
                if (l != null) {
                    jLongValue = l.longValue();
                    if (jLongValue <= 0) {
                    }
                    Disposable disposableSubscribe = Completable.timer(jLongValue, TimeUnit.MILLISECONDS, AndroidSchedulers.mainThread()).subscribe(new Action() { // from class: X.0Dsb
                        @Override // io.reactivex.functions.Action
                        public final void run() {
                            Lazy lazy = CollectCommonLog.LIZ;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("delay ");
                            sb.append(jLongValue);
                            sb.append(" success");
                            CollectCommonLog.LIZJ("CollectSelfFun-selfDelay", StringBuilderCache.release(sb));
                            chainNextCallback.invoke(C0E67.LIZJ(false, null, null, 7));
                        }
                    });
                    Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
                    DisposableScopeKt.addTo(disposableSubscribe, this.LIZ);
                }
                jLongValue = 0;
                chainNextCallback.invoke(C0E67.LIZJ(false, null, null, 7));
                Disposable disposableSubscribe2 = Completable.timer(jLongValue, TimeUnit.MILLISECONDS, AndroidSchedulers.mainThread()).subscribe(new Action() { // from class: X.0Dsb
                    @Override // io.reactivex.functions.Action
                    public final void run() {
                        Lazy lazy = CollectCommonLog.LIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("delay ");
                        sb.append(jLongValue);
                        sb.append(" success");
                        CollectCommonLog.LIZJ("CollectSelfFun-selfDelay", StringBuilderCache.release(sb));
                        chainNextCallback.invoke(C0E67.LIZJ(false, null, null, 7));
                    }
                });
                Intrinsics.checkNotNullExpressionValue(disposableSubscribe2, "subscribe(...)");
                DisposableScopeKt.addTo(disposableSubscribe2, this.LIZ);
            }
        }), TuplesKt.to("selfScrollToTop", new C0E64(this) { // from class: X.0Dsa
            public final CollectYataFragment LIZ;

            {
                Intrinsics.checkNotNullParameter(this, "fragment");
                this.LIZ = this;
            }

            @Override // X.C0E64
            public final C0E66 LIZJ(C0E62 input) {
                Intrinsics.checkNotNullParameter(input, "input");
                CollectCommonLog.LIZJ("CollectSelfFun-selfScrollToTop", "selfScrollToTop");
                CollectGoodsLinkedScrollView collectGoodsLinkedScrollViewUV4 = this.LIZ.uV();
                if (collectGoodsLinkedScrollViewUV4 != null) {
                    collectGoodsLinkedScrollViewUV4.f7087m.stopScroll();
                    RecyclerView feedView = collectGoodsLinkedScrollViewUV4.n.getFeedView();
                    if (feedView != null) {
                        feedView.stopScroll();
                    }
                    collectGoodsLinkedScrollViewUV4.scrollTo(0, 0);
                    collectGoodsLinkedScrollViewUV4.f7087m.scrollToPosition(0);
                    RecyclerView feedView2 = collectGoodsLinkedScrollViewUV4.n.getFeedView();
                    if (feedView2 != null) {
                        feedView2.scrollToPosition(0);
                    }
                }
                return C0E67.LIZJ(false, null, null, 7);
            }
        }), TuplesKt.to("selfPreCheck", new AbsASyncHandleFunction(this) { // from class: X.0DsV
            public final CollectYataFragment LIZ;

            {
                Intrinsics.checkNotNullParameter(this, "fragment");
                this.LIZ = this;
            }

            @Override // com.bytedance.android.ec.yata.event.common.AbsASyncHandleFunction
            public final void LIZJ(C0E62 input, Function1<? super C0E66, Unit> chainNextCallback) {
                C0E6Y c0e6yLJIIZILJ;
                NodeData nodeData;
                Intrinsics.checkNotNullParameter(input, "input");
                Intrinsics.checkNotNullParameter(chainNextCallback, "chainNextCallback");
                CollectCommonLog.LIZJ("CollectSelfFun-selfPreCheck", "selfPreCheck");
                YaTaInstance yaTaInstance2 = this.LIZ.j;
                if (yaTaInstance2 != null && (c0e6yLJIIZILJ = yaTaInstance2.LJIIZILJ("submit_1")) != null && (nodeData = c0e6yLJIIZILJ.getNodeInfo().getNodeData()) != null) {
                    Object objLJIIIZ = nodeData.LJIIIZ("select_num", Reflection.getOrCreateKotlinClass(Integer.class));
                    if (!(objLJIIIZ instanceof Integer)) {
                        objLJIIIZ = null;
                    }
                    Integer num = (Integer) objLJIIIZ;
                    if (num != null) {
                        int iIntValue = num.intValue();
                        if (iIntValue == 0) {
                            chainNextCallback.invoke(C0E67.LIZ(false, true, "未选择需要删除的商品", null, null, 57));
                        } else {
                            if (iIntValue <= 0) {
                                return;
                            }
                            chainNextCallback.invoke(C0E67.LIZJ(false, null, null, 7));
                        }
                    }
                }
            }
        })})) {
            YaTaInstance yaTaInstance2 = this.j;
            if (yaTaInstance2 != null) {
                yaTaInstance2.LJJ((String) pair.getFirst(), (InterfaceC20318814Vr) pair.getSecond());
            }
        }
        YaTaInstance yaTaInstance3 = this.j;
        if (yaTaInstance3 != null) {
            yaTaInstance3.LJIIJJI().LIZJ.put("selfCheckFooter", new InterfaceC352200Dkd() { // from class: X.0Dkg
                @Override // X.InterfaceC352200Dkd
                public final Map<String, Object> LIZ(List<? extends C0E6Y> nodeList, Map<String, ? extends Object> params) {
                    Object objLJIIIZ;
                    Object objLJIIIZ2;
                    Object objLJIIIZ3;
                    Intrinsics.checkNotNullParameter(nodeList, "nodeList");
                    Intrinsics.checkNotNullParameter(params, "params");
                    int i2 = 0;
                    boolean z3 = true;
                    for (C0E6Y c0e6y : nodeList) {
                        NodeData nodeData = c0e6y.getNodeInfo().getNodeData();
                        Object obj = null;
                        if (nodeData != null) {
                            objLJIIIZ = nodeData.LJIIIZ("is_collection_card", Reflection.getOrCreateKotlinClass(Boolean.class));
                            if (!(objLJIIIZ instanceof Boolean)) {
                                objLJIIIZ = null;
                            }
                        } else {
                            objLJIIIZ = null;
                        }
                        Boolean bool = Boolean.TRUE;
                        if (Intrinsics.areEqual(objLJIIIZ, bool)) {
                            NodeData nodeData2 = c0e6y.getNodeInfo().getNodeData();
                            if (nodeData2 != null) {
                                objLJIIIZ3 = nodeData2.LJIIIZ("is_selected", Reflection.getOrCreateKotlinClass(Boolean.class));
                                if (!(objLJIIIZ3 instanceof Boolean)) {
                                    objLJIIIZ3 = null;
                                }
                            } else {
                                objLJIIIZ3 = null;
                            }
                            if (Intrinsics.areEqual(objLJIIIZ3, bool)) {
                                i2++;
                            }
                        }
                        NodeData nodeData3 = c0e6y.getNodeInfo().getNodeData();
                        if (nodeData3 != null) {
                            objLJIIIZ2 = nodeData3.LJIIIZ("is_collection_card", Reflection.getOrCreateKotlinClass(Boolean.class));
                            if (!(objLJIIIZ2 instanceof Boolean)) {
                                objLJIIIZ2 = null;
                            }
                        } else {
                            objLJIIIZ2 = null;
                        }
                        if (Intrinsics.areEqual(objLJIIIZ2, bool)) {
                            NodeData nodeData4 = c0e6y.getNodeInfo().getNodeData();
                            if (nodeData4 != null) {
                                Object objLJIIIZ4 = nodeData4.LJIIIZ("is_selected", Reflection.getOrCreateKotlinClass(Boolean.class));
                                if (objLJIIIZ4 instanceof Boolean) {
                                    obj = objLJIIIZ4;
                                }
                            }
                            if (Intrinsics.areEqual(obj, Boolean.FALSE)) {
                                z3 = false;
                            }
                        }
                    }
                    return MapsKt__MapsKt.mapOf(TuplesKt.to("isFooterSelected", Boolean.valueOf(z3)), TuplesKt.to("footerSelectNum", Integer.valueOf(i2)));
                }
            });
        }
        CollectGoodsLinkedScrollView collectGoodsLinkedScrollViewUV4 = uV();
        if (collectGoodsLinkedScrollViewUV4 != null) {
            collectGoodsLinkedScrollViewUV4.setCommentAbility(this.f7086m);
        }
        ISubscriber.DefaultImpls.selectSubscribe$default(this, xV(), new PropertyReference1Impl() { // from class: com.bytedance.android.shopping.collect.container.CollectYataFragment$initSubscribe$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((CollectYataState) obj).getRefreshProtocolAction();
            }
        }, null, new ALambdaS944S0100000_7(this, 100), 2, null);
        ISubscriber.DefaultImpls.selectSubscribe$default(this, xV(), new PropertyReference1Impl() { // from class: com.bytedance.android.shopping.collect.container.CollectYataFragment$initSubscribe$3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((CollectYataState) obj).getCollectLoadingStatus();
            }
        }, null, new ALambdaS944S0100000_7(this, 101), 2, null);
        CollectRootContainerConstraintLayout collectRootContainerConstraintLayout = (CollectRootContainerConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.d5w);
        if (collectRootContainerConstraintLayout != null) {
            C357280Dsp listener = this.r;
            Intrinsics.checkNotNullParameter(listener, "listener");
            ((ArrayList) collectRootContainerConstraintLayout.a).add(listener);
        }
        CollectParams collectParams3 = this.n;
        if (collectParams3 != null && collectParams3.isFromPersonal() && ECSettingKeys.getEC_COLLECT_LONG_PRESS_OPT() && (collectGoodsLinkedScrollViewUV = uV()) != null) {
            collectGoodsLinkedScrollViewUV.setNeedBlockLongClick(true);
        }
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State> Disposable subscribe(JediViewModel<S> jediViewModel, SubscriptionConfig<S> subscriptionConfig, Function2<? super IdentitySubscriber, ? super S, Unit> function2) {
        return JediView.DefaultImpls.subscribe(this, jediViewModel, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, R> R withState(VM1 vm1, VM2 vm2, Function2<? super S1, ? super S2, ? extends R> function2) {
        return (R) JediView.DefaultImpls.withState(this, vm1, vm2, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Function2<? super PROP1, ? super PROP2, ? extends R> function2) {
        return (R) JediView.DefaultImpls.withSubstate(this, middleware, middleware2, function2);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d06fe, viewGroup, false);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, SubscriptionConfig<Tuple1<A>> subscriptionConfig, Function2<? super IdentitySubscriber, ? super A, Unit> function2) {
        return JediView.DefaultImpls.selectSubscribe(this, jediViewModel, kProperty1, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, Function3<? super S1, ? super S2, ? super S3, ? extends R> function3) {
        return (R) JediView.DefaultImpls.withState(this, vm1, vm2, vm3, function3);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Function3<? super PROP1, ? super PROP2, ? super PROP3, ? extends R> function3) {
        return (R) JediView.DefaultImpls.withSubstate(this, middleware, middleware2, middleware3, function3);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, SubscriptionConfig<Tuple2<A, B>> subscriptionConfig, Function3<? super IdentitySubscriber, ? super A, ? super B, Unit> function3) {
        return JediView.DefaultImpls.selectSubscribe(this, jediViewModel, kProperty1, kProperty12, subscriptionConfig, function3);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, VM4 extends JediViewModel<S4>, S4 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, VM4 vm4, Function4<? super S1, ? super S2, ? super S3, ? super S4, ? extends R> function4) {
        return (R) JediView.DefaultImpls.withState(this, vm1, vm2, vm3, vm4, function4);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, M4 extends Middleware<S4, PROP4>, PROP4 extends State, S4 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Middleware<S4, PROP4> middleware4, Function4<? super PROP1, ? super PROP2, ? super PROP3, ? super PROP4, ? extends R> function4) {
        return (R) JediView.DefaultImpls.withSubstate(this, middleware, middleware2, middleware3, middleware4, function4);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, T> Disposable asyncSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends Async<? extends T>> kProperty1, SubscriptionConfig<Tuple1<Async<T>>> subscriptionConfig, Function2<? super IdentitySubscriber, ? super Throwable, Unit> function2, Function1<? super IdentitySubscriber, Unit> function1, Function2<? super IdentitySubscriber, ? super T, Unit> function22) {
        return JediView.DefaultImpls.asyncSubscribe(this, jediViewModel, kProperty1, subscriptionConfig, function2, function1, function22);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B, C> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, SubscriptionConfig<Tuple3<A, B, C>> subscriptionConfig, Function4<? super IdentitySubscriber, ? super A, ? super B, ? super C, Unit> function4) {
        return JediView.DefaultImpls.selectSubscribe(this, jediViewModel, kProperty1, kProperty12, kProperty13, subscriptionConfig, function4);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, VM4 extends JediViewModel<S4>, S4 extends State, VM5 extends JediViewModel<S5>, S5 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, VM4 vm4, VM5 vm5, Function5<? super S1, ? super S2, ? super S3, ? super S4, ? super S5, ? extends R> function5) {
        return (R) JediView.DefaultImpls.withState(this, vm1, vm2, vm3, vm4, vm5, function5);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, M4 extends Middleware<S4, PROP4>, PROP4 extends State, S4 extends State, M5 extends Middleware<S5, PROP5>, PROP5 extends State, S5 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Middleware<S4, PROP4> middleware4, Middleware<S5, PROP5> middleware5, Function5<? super PROP1, ? super PROP2, ? super PROP3, ? super PROP4, ? super PROP5, ? extends R> function5) {
        return (R) JediView.DefaultImpls.withSubstate(this, middleware, middleware2, middleware3, middleware4, middleware5, function5);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B, C, D> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, KProperty1<S, ? extends D> kProperty14, SubscriptionConfig<Tuple4<A, B, C, D>> subscriptionConfig, Function5<? super IdentitySubscriber, ? super A, ? super B, ? super C, ? super D, Unit> function5) {
        return JediView.DefaultImpls.selectSubscribe(this, jediViewModel, kProperty1, kProperty12, kProperty13, kProperty14, subscriptionConfig, function5);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B, C, D, E> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, KProperty1<S, ? extends D> kProperty14, KProperty1<S, ? extends E> kProperty15, SubscriptionConfig<Tuple5<A, B, C, D, E>> subscriptionConfig, Function6<? super IdentitySubscriber, ? super A, ? super B, ? super C, ? super D, ? super E, Unit> function6) {
        return JediView.DefaultImpls.selectSubscribe(this, jediViewModel, kProperty1, kProperty12, kProperty13, kProperty14, kProperty15, subscriptionConfig, function6);
    }
}
