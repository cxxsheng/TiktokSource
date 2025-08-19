package com.ss.android.ugc.aweme.discover.commodity.kiwifruit;

import X.AbstractC1217050hfQ;
import X.AbstractGestureDetectorOnGestureListenerC1217000hfL;
import X.C0EYH;
import X.C0ZJE;
import X.C0ZJF;
import X.C0ZJJ;
import X.C1170870gSw;
import X.C1182750gm6;
import X.C1187770guC;
import X.C1212290hXk;
import X.C1212310hXm;
import X.C1216980hfJ;
import X.C1216990hfK;
import X.C370620EYf;
import X.InterfaceC1212360hXr;
import X.InterfaceC1212370hXs;
import X.InterfaceC1216930hfE;
import X.InterfaceC1217010hfM;
import X.InterfaceC1217030hfO;
import X.InterfaceC1227240hvr;
import X.InterfaceC383790EuU;
import X.InterfaceC885870YiM;
import android.content.Context;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.dmt.ui.utils.ScreenUtils;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.appbar.AppBarLayout;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.commodity.SearchGridCommodityFragment;
import com.ss.android.ugc.aweme.discover.commodity.api.KiwiStruct;
import com.ss.android.ugc.aweme.discover.commodity.kiwifruit.behavior.KiwiFruitBehavior;
import com.ss.android.ugc.aweme.discover.commodity.kiwifruit.bullet.KiwiBulletFragment;
import com.ss.android.ugc.aweme.discover.commodity.kiwifruit.tracker.KiwiScrollMobHelper;
import com.ss.android.ugc.aweme.discover.commodity.kiwifruit.viewmodel.KiwiFruitViewModel;
import com.ss.android.ugc.aweme.discover.commodity.kiwifruit.widget.KiwiCreateViewContext;
import com.ss.android.ugc.aweme.discover.commodity.view.CommodityNestedCoordinatorController;
import com.ss.android.ugc.aweme.discover.commodity.view.NestedCoordinatorLayout;
import com.ss.android.ugc.aweme.discover.commodity.view.SearchGridCoordinatorLayout;
import com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch;
import com.ss.android.ugc.aweme.search.components.filter.FilterViewModel;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.KotlinNothingValueException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.ALambdaS945S0100000_8;
import kotlin.jvm.internal.ALambdaS996S0100000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.StateFlow;
import t.TimonTransmit;

/* loaded from: classes20.dex */
public abstract class BasicFruitHandler extends KiwiFruitViewBinding implements InterfaceC1216930hfE, InterfaceC1212360hXr, ByteXGenericLifecycleObserver {
    public KiwiScrollMobHelper dragMobHelper;
    public final BasicFruitHandler$gestureListener$1 gestureListener;
    public final BasicFruitHandler$jsScrollBottomSubscriber$1 jsScrollBottomSubscriber;
    public boolean kiwiContainerBottom;
    public final KiwiCreateViewContext kiwiInnerUtils;
    public final BasicFruitHandler$lynxGestureListener$1 lynxGestureListener;
    public InterfaceC1217030hfO mFragmentHandler;
    public InterfaceC1212370hXs mKiwiScrollCallback;
    public final Lazy mLynxTouchGesture$delegate;
    public final CoroutineScope mScope;
    public final Lazy mTouchGesture$delegate;
    public Runnable mobShowTask;
    public boolean needInterceptKiwiAppbarUiUpdate;
    public final Function1<MotionEvent, Boolean> onRootViewTouchFunc;
    public final BasicFruitHandler$scrollListener$1 scrollListener;
    public final KiwiFruitViewModel viewModel;
    public final BasicFruitHandler$viewProvider$1 viewProvider;
    public final BasicFruitHandler$wrapLayoutChangeListener$1 wrapLayoutChangeListener;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onViewDestroy();
        }
    }

    public final KiwiCreateViewContext getKiwiInnerUtils() {
        return this.kiwiInnerUtils;
    }

    public final InterfaceC1217030hfO getMFragmentHandler() {
        return this.mFragmentHandler;
    }

    public final CoroutineScope getMScope() {
        return this.mScope;
    }

    public final boolean getNeedInterceptKiwiAppbarUiUpdate() {
        return this.needInterceptKiwiAppbarUiUpdate;
    }

    @Override // X.InterfaceC1212360hXr
    public final KiwiFruitViewModel getViewModel() {
        return this.viewModel;
    }

    private final void initKiwiFruit() {
        initBehavior();
        attachObserver();
    }

    private final void onUnRegisterJsEvent() {
        EventCenter.unregisterJsEventSubscriber("eventKiwiExpandSubscribe", this.jsScrollBottomSubscriber);
    }

    public final C0ZJF getMAutoPlayHandler() {
        return this.viewModel.getKiwiAutoPlayHandler();
    }

    public final InterfaceC383790EuU getMBottomStateHandler() {
        return this.viewModel.getKiwiBehaviorStateHandler();
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.kiwifruit.KiwiFruitHandler
    public boolean needInterceptMobShow() {
        return this.viewModel.needInterceptMobShow();
    }

    private final void onRegisterJsEvent() {
        onUnRegisterJsEvent();
        EventCenter.registerJsEventSubscriber("eventKiwiExpandSubscribe", this.jsScrollBottomSubscriber);
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.kiwifruit.KiwiFruitHandler
    public InterfaceC1217010hfM getKiwiFruitHost() {
        InterfaceC1217030hfO interfaceC1217030hfO = this.mFragmentHandler;
        if (interfaceC1217030hfO != null) {
            return interfaceC1217030hfO.LIZ();
        }
        return null;
    }

    public final C1216990hfK getMLynxTouchGesture() {
        return (C1216990hfK) this.mLynxTouchGesture$delegate.getValue();
    }

    public final C1216990hfK getMTouchGesture() {
        return (C1216990hfK) this.mTouchGesture$delegate.getValue();
    }

    public void interruptTouch() {
        AbstractC1217050hfQ abstractC1217050hfQ = getBottomSheet().d;
        if (abstractC1217050hfQ != null) {
            abstractC1217050hfQ.LIZJ();
        }
    }

    public Context getContext() {
        Context context = getRootView().invoke().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return context;
    }

    public final FilterViewModel getFilterViewModel() {
        InterfaceC1217010hfM interfaceC1217010hfMLIZ;
        SearchGridCommodityFragment searchGridCommodityFragmentLIZJ;
        InterfaceC1217030hfO interfaceC1217030hfO = this.mFragmentHandler;
        if (interfaceC1217030hfO != null && (interfaceC1217010hfMLIZ = interfaceC1217030hfO.LIZ()) != null && (searchGridCommodityFragmentLIZJ = interfaceC1217010hfMLIZ.LIZJ()) != null) {
            return C1187770guC.LIZIZ(searchGridCommodityFragmentLIZJ);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.kiwifruit.KiwiFruitHandler
    public void hideKiwiSheetWindow() {
        if (!this.viewModel.isKiwiFruitMode()) {
            return;
        }
        if (this.viewModel.getCurrentBehaviorStatus() != 3) {
            getMBottomStateHandler().LJII(3, false);
        }
        this.viewModel.closeTipTask();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public void onViewDestroy() {
        CoroutineScopeKt.cancel$default(this.mScope, null, 1, null);
        this.dragMobHelper = null;
        this.mFragmentHandler = null;
        this.viewModel.resetKiwi(true);
        onUnRegisterJsEvent();
    }

    private final void initBehavior() {
        final KiwiFruitBehavior kiwiFruitBehaviorLIZ = C1216980hfJ.LIZ(getBottomSheet());
        InterfaceC1227240hvr interfaceC1227240hvr = new InterfaceC1227240hvr() { // from class: com.ss.android.ugc.aweme.discover.commodity.kiwifruit.BasicFruitHandler.initBehavior.1
            @Override // X.InterfaceC1227240hvr
            public void onStateChanged(View bottomSheet, int i) {
                InterfaceC1217030hfO mFragmentHandler;
                InterfaceC1217010hfM interfaceC1217010hfMLIZ;
                boolean z;
                Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                BasicFruitHandler.this.getMBottomStateHandler().LIZLLL(i);
                BasicFruitHandler.this.getMAutoPlayHandler().LJ(i);
                if (i == 3) {
                    ViewExtensionsKt.LJIIIIZZ(BasicFruitHandler.this.getKiwiMask());
                    ViewExtensionsKt.LJII(BasicFruitHandler.this.getKiwiAppBarLine());
                } else {
                    ViewExtensionsKt.makeGone(BasicFruitHandler.this.getKiwiMask());
                    ViewExtensionsKt.LJIIIIZZ(BasicFruitHandler.this.getKiwiAppBarLine());
                }
                if (BasicFruitHandler.this.getViewModel().canReportMobShow() && kiwiFruitBehaviorLIZ.a != 2 && (mFragmentHandler = BasicFruitHandler.this.getMFragmentHandler()) != null && (interfaceC1217010hfMLIZ = mFragmentHandler.LIZ()) != null) {
                    if (kiwiFruitBehaviorLIZ.a == 3) {
                        z = true;
                    } else {
                        z = false;
                    }
                    interfaceC1217010hfMLIZ.LIZIZ(false, z);
                }
            }

            @Override // X.InterfaceC1227240hvr
            public void onSlide(View bottomSheet, int i, int i2, float f) {
                Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
            }

            @Override // X.InterfaceC1227240hvr
            public void onKiwiSlide(int i, int i2, int i3, float f) {
                InterfaceC1217030hfO mFragmentHandler;
                InterfaceC1217010hfM interfaceC1217010hfMLIZ;
                boolean z;
                if (i <= 0) {
                    ViewExtensionsKt.LJIIIIZZ(BasicFruitHandler.this.getKiwiMask());
                } else {
                    ViewExtensionsKt.makeGone(BasicFruitHandler.this.getKiwiMask());
                }
                if (!BasicFruitHandler.this.getViewModel().isKiwiFruitMode()) {
                    return;
                }
                BasicFruitHandler.this.getMBottomStateHandler().LJFF(i3);
                BasicFruitHandler.this.getMAutoPlayHandler().LIZJ(i2);
                InterfaceC1212370hXs interfaceC1212370hXs = BasicFruitHandler.this.mKiwiScrollCallback;
                if (interfaceC1212370hXs != null) {
                    interfaceC1212370hXs.W8(((i3 * 2) - i) - ((int) InterfaceC885870YiM.LIZ));
                }
                if (BasicFruitHandler.this.getViewModel().canReportMobShow() && kiwiFruitBehaviorLIZ.a != 2 && (mFragmentHandler = BasicFruitHandler.this.getMFragmentHandler()) != null && (interfaceC1217010hfMLIZ = mFragmentHandler.LIZ()) != null) {
                    if (kiwiFruitBehaviorLIZ.a == 3) {
                        z = true;
                    } else {
                        z = false;
                    }
                    interfaceC1217010hfMLIZ.LIZIZ(false, z);
                }
            }
        };
        kiwiFruitBehaviorLIZ.getClass();
        kiwiFruitBehaviorLIZ.D.add(interfaceC1227240hvr);
        kiwiFruitBehaviorLIZ.G = new ALambdaS945S0100000_8(this, 37);
        BuildersKt__Builders_commonKt.launch$default(this.mScope, null, null, new C2430733(kiwiFruitBehaviorLIZ, null), 3, null);
        BuildersKt__Builders_commonKt.launch$default(this.mScope, null, null, new C2430744(null), 3, null);
    }

    public void attachObserver() {
        BuildersKt__Builders_commonKt.launch$default(this.mScope, null, null, new AnonymousClass1(null), 3, null);
        BuildersKt__Builders_commonKt.launch$default(this.mScope, null, null, new AnonymousClass2(null), 3, null);
        BuildersKt__Builders_commonKt.launch$default(this.mScope, null, null, new AnonymousClass3(null), 3, null);
        BuildersKt__Builders_commonKt.launch$default(this.mScope, null, null, new AnonymousClass4(null), 3, null);
        BuildersKt__Builders_commonKt.launch$default(this.mScope, null, null, new AnonymousClass5(null), 3, null);
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.kiwifruit.KiwiFruitHandler
    public void onLoadingStateChange() {
        int visibility = 8;
        if (this.viewModel.isKiwiFruitMode()) {
            View kiwiLoadingView = getKiwiLoadingView();
            View loadingView = getLoadingView();
            if (loadingView != null) {
                visibility = loadingView.getVisibility();
            }
            kiwiLoadingView.setVisibility(visibility);
            View loadingView2 = getLoadingView();
            if (loadingView2 != null && loadingView2.getVisibility() == 0) {
                View loadingView3 = getLoadingView();
                if (loadingView3 != null) {
                    loadingView3.setAlpha(0.0f);
                    return;
                }
                return;
            }
            View loadingView4 = getLoadingView();
            if (loadingView4 == null) {
                return;
            }
            loadingView4.setAlpha(1.0f);
            return;
        }
        View loadingView5 = getLoadingView();
        if (loadingView5 != null) {
            loadingView5.setAlpha(1.0f);
        }
        getKiwiLoadingView().setVisibility(8);
    }

    public final void setMFragmentHandler(InterfaceC1217030hfO interfaceC1217030hfO) {
        this.mFragmentHandler = interfaceC1217030hfO;
    }

    public final void setNeedInterceptKiwiAppbarUiUpdate(boolean z) {
        this.needInterceptKiwiAppbarUiUpdate = z;
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.kiwifruit.KiwiFruitHandler
    public void onChangeTheme(int i) {
        this.viewModel.onChangeTheme(i);
    }

    @Override // X.InterfaceC1216930hfE
    public void setOwnerHandler(InterfaceC1217030hfO handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.mFragmentHandler = handler;
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.kiwifruit.KiwiFruitHandler
    public boolean checkKiwiMode(C1212290hXk data) {
        String str;
        Intrinsics.checkNotNullParameter(data, "data");
        if (!viewIsInitialized() || (str = data.LIZ) == null || StringsKt__StringsKt.isBlank(str) || data.LIZJ == null) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.kiwifruit.KiwiFruitHandler
    public void reportMobPosition(int i) {
        InterfaceC1217030hfO interfaceC1217030hfO;
        InterfaceC1217010hfM interfaceC1217010hfMLIZ;
        if (this.viewModel.isKiwiFruitMode() && (interfaceC1217030hfO = this.mFragmentHandler) != null && (interfaceC1217010hfMLIZ = interfaceC1217030hfO.LIZ()) != null) {
            interfaceC1217010hfMLIZ.reportMobPosition(i);
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.discover.commodity.kiwifruit.BasicFruitHandler$attachObserver$1", f = "KiwiFruitHandler.kt", i = {}, l = {660}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.discover.commodity.kiwifruit.BasicFruitHandler$attachObserver$1, reason: invalid class name */
    /* loaded from: classes54.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return BasicFruitHandler.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                StateFlow<Pair<C1212310hXm, Boolean>> kiwiFlow = BasicFruitHandler.this.getViewModel().getKiwiFlow();
                final BasicFruitHandler basicFruitHandler = BasicFruitHandler.this;
                FlowCollector<? super Pair<C1212310hXm, Boolean>> flowCollector = new FlowCollector() { // from class: com.ss.android.ugc.aweme.discover.commodity.kiwifruit.BasicFruitHandler.attachObserver.1.1
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((Pair<C1212310hXm, Boolean>) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(Pair<C1212310hXm, Boolean> pair, Continuation<? super Unit> continuation) {
                        C1212310hXm first;
                        boolean zBooleanValue;
                        if (pair != null) {
                            first = pair.getFirst();
                        } else {
                            first = null;
                        }
                        if (pair != null) {
                            zBooleanValue = pair.getSecond().booleanValue();
                        } else {
                            zBooleanValue = true;
                        }
                        if (first != null && first.LJ) {
                            basicFruitHandler.interruptTouch();
                            basicFruitHandler.showKiwiView(first.LJFF, zBooleanValue);
                        } else if (Intrinsics.areEqual(C1216980hfJ.LIZ(basicFruitHandler.getBottomSheet()).E, Boxing.boxBoolean(true))) {
                            basicFruitHandler.interruptTouch();
                            basicFruitHandler.closeKiwiView(zBooleanValue);
                        }
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (kiwiFlow.collect(flowCollector, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            throw new KotlinNothingValueException();
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.discover.commodity.kiwifruit.BasicFruitHandler$attachObserver$2", f = "KiwiFruitHandler.kt", i = {}, l = {673}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.discover.commodity.kiwifruit.BasicFruitHandler$attachObserver$2, reason: invalid class name */
    /* loaded from: classes54.dex */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return BasicFruitHandler.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                StateFlow<C370620EYf> viewState = BasicFruitHandler.this.getViewModel().getViewState();
                final BasicFruitHandler basicFruitHandler = BasicFruitHandler.this;
                FlowCollector<? super C370620EYf> flowCollector = new FlowCollector() { // from class: com.ss.android.ugc.aweme.discover.commodity.kiwifruit.BasicFruitHandler.attachObserver.2.1
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((C370620EYf) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(C370620EYf c370620EYf, Continuation<? super Unit> continuation) {
                        if (c370620EYf.LIZ) {
                            ViewExtensionsKt.LJIIIIZZ(basicFruitHandler.getKiwiTip());
                        } else {
                            ViewExtensionsKt.LJII(basicFruitHandler.getKiwiTip());
                        }
                        basicFruitHandler.getKiwiTipText().setText(c370620EYf.LIZIZ);
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (viewState.collect(flowCollector, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            throw new KotlinNothingValueException();
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.discover.commodity.kiwifruit.BasicFruitHandler$attachObserver$3", f = "KiwiFruitHandler.kt", i = {}, l = {683}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.discover.commodity.kiwifruit.BasicFruitHandler$attachObserver$3, reason: invalid class name */
    /* loaded from: classes54.dex */
    public static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return BasicFruitHandler.this.new AnonymousClass3(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            StateFlow<Boolean> stateFlow;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                FilterViewModel filterViewModel = BasicFruitHandler.this.getFilterViewModel();
                if (filterViewModel != null && (stateFlow = filterViewModel.s) != null) {
                    final BasicFruitHandler basicFruitHandler = BasicFruitHandler.this;
                    FlowCollector<? super Boolean> flowCollector = new FlowCollector() { // from class: com.ss.android.ugc.aweme.discover.commodity.kiwifruit.BasicFruitHandler.attachObserver.3.1
                        @Override // kotlinx.coroutines.flow.FlowCollector
                        public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                            return emit(((Boolean) obj2).booleanValue(), (Continuation<? super Unit>) continuation);
                        }

                        public final Object emit(boolean z, Continuation<? super Unit> continuation) {
                            if (z && basicFruitHandler.getViewModel().isKiwiFruitMode()) {
                                basicFruitHandler.getMBottomStateHandler().LJII(3, false);
                            }
                            return Unit.INSTANCE;
                        }
                    };
                    this.label = 1;
                    if (stateFlow.collect(flowCollector, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    return Unit.INSTANCE;
                }
            }
            throw new KotlinNothingValueException();
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.discover.commodity.kiwifruit.BasicFruitHandler$attachObserver$4", f = "KiwiFruitHandler.kt", i = {}, l = {693}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.discover.commodity.kiwifruit.BasicFruitHandler$attachObserver$4, reason: invalid class name */
    /* loaded from: classes54.dex */
    public static final class AnonymousClass4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass4(Continuation<? super AnonymousClass4> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return BasicFruitHandler.this.new AnonymousClass4(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                StateFlow<Integer> theme = BasicFruitHandler.this.getViewModel().getTheme();
                final BasicFruitHandler basicFruitHandler = BasicFruitHandler.this;
                FlowCollector<? super Integer> flowCollector = new FlowCollector() { // from class: com.ss.android.ugc.aweme.discover.commodity.kiwifruit.BasicFruitHandler.attachObserver.4.1
                    public final Object emit(Integer num, Continuation<? super Unit> continuation) {
                        basicFruitHandler.updateViewWithTheme(num);
                        return Unit.INSTANCE;
                    }

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((Integer) obj2, (Continuation<? super Unit>) continuation);
                    }
                };
                this.label = 1;
                if (theme.collect(flowCollector, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            throw new KotlinNothingValueException();
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.discover.commodity.kiwifruit.BasicFruitHandler$attachObserver$5", f = "KiwiFruitHandler.kt", i = {}, l = {698}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.discover.commodity.kiwifruit.BasicFruitHandler$attachObserver$5, reason: invalid class name */
    /* loaded from: classes54.dex */
    public static final class AnonymousClass5 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass5(Continuation<? super AnonymousClass5> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return BasicFruitHandler.this.new AnonymousClass5(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                SharedFlow<Integer> mobScrollEvent = BasicFruitHandler.this.getViewModel().getMobScrollEvent();
                final BasicFruitHandler basicFruitHandler = BasicFruitHandler.this;
                FlowCollector<? super Integer> flowCollector = new FlowCollector() { // from class: com.ss.android.ugc.aweme.discover.commodity.kiwifruit.BasicFruitHandler.attachObserver.5.1
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((Integer) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(Integer num, Continuation<? super Unit> continuation) {
                        KiwiScrollMobHelper kiwiScrollMobHelper;
                        if (num != null && (kiwiScrollMobHelper = basicFruitHandler.dragMobHelper) != null) {
                            KiwiScrollMobHelper.MobAuto mobAuto = KiwiScrollMobHelper.MobAuto.AUTO;
                            KiwiScrollMobHelper.MobDirection mobDirectionLIZ = KiwiScrollMobHelper.LIZ(num.intValue(), 6);
                            if (mobDirectionLIZ == null) {
                                mobDirectionLIZ = KiwiScrollMobHelper.MobDirection.HOLD;
                            }
                            kiwiScrollMobHelper.onMobScrollEvent(mobAuto, mobDirectionLIZ);
                        }
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (mobScrollEvent.collect(flowCollector, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            throw new KotlinNothingValueException();
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.discover.commodity.kiwifruit.BasicFruitHandler$initBehavior$3", f = "KiwiFruitHandler.kt", i = {}, l = {606}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.discover.commodity.kiwifruit.BasicFruitHandler$initBehavior$3, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes54.dex */
    public static final class C2430733 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ KiwiFruitBehavior<NestedCoordinatorLayout> $behavior;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2430733(KiwiFruitBehavior<NestedCoordinatorLayout> kiwiFruitBehavior, Continuation<? super C2430733> continuation) {
            super(2, continuation);
            this.$behavior = kiwiFruitBehavior;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return BasicFruitHandler.this.new C2430733(this.$behavior, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                MutableSharedFlow mutableSharedFlowLJI = BasicFruitHandler.this.getMBottomStateHandler().LJI();
                final BasicFruitHandler basicFruitHandler = BasicFruitHandler.this;
                final KiwiFruitBehavior<NestedCoordinatorLayout> kiwiFruitBehavior = this.$behavior;
                FlowCollector flowCollector = new FlowCollector() { // from class: com.ss.android.ugc.aweme.discover.commodity.kiwifruit.BasicFruitHandler.initBehavior.3.1
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((C0EYH) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(C0EYH c0eyh, Continuation<? super Unit> continuation) {
                        basicFruitHandler.getMBottomStateHandler().LIZLLL(c0eyh.LIZ);
                        if (c0eyh.LIZIZ) {
                            kiwiFruitBehavior.LJII(c0eyh.LIZ, true);
                        } else {
                            kiwiFruitBehavior.LJII(c0eyh.LIZ, false);
                        }
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (mutableSharedFlowLJI.collect(flowCollector, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            throw new KotlinNothingValueException();
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.discover.commodity.kiwifruit.BasicFruitHandler$initBehavior$4", f = "KiwiFruitHandler.kt", i = {}, l = {616}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.discover.commodity.kiwifruit.BasicFruitHandler$initBehavior$4, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes54.dex */
    public static final class C2430744 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public C2430744(Continuation<? super C2430744> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return BasicFruitHandler.this.new C2430744(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                MutableStateFlow<Integer> currentState = BasicFruitHandler.this.getMBottomStateHandler().getCurrentState();
                final BasicFruitHandler basicFruitHandler = BasicFruitHandler.this;
                FlowCollector<? super Integer> flowCollector = new FlowCollector() { // from class: com.ss.android.ugc.aweme.discover.commodity.kiwifruit.BasicFruitHandler.initBehavior.4.1
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit(((Number) obj2).intValue(), (Continuation<? super Unit>) continuation);
                    }

                    /* JADX WARN: Removed duplicated region for block: B:13:0x0017  */
                    /* JADX WARN: Removed duplicated region for block: B:33:0x0051  */
                    /* JADX WARN: Removed duplicated region for block: B:39:0x005f  */
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final java.lang.Object emit(int r6, kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
                        /*
                            r5 = this;
                            com.ss.android.ugc.aweme.discover.commodity.kiwifruit.BasicFruitHandler r0 = r1
                            com.ss.android.ugc.aweme.discover.commodity.kiwifruit.tracker.KiwiScrollMobHelper r4 = r0.dragMobHelper
                            if (r4 == 0) goto L4e
                            r3 = 0
                            r2 = 3
                            if (r6 == r2) goto L17
                            r4.LJFF = r3
                            if (r6 == r2) goto L17
                            int r1 = r4.LIZLLL
                            if (r1 == r2) goto L7d
                            r0 = -1
                            if (r1 == r0) goto L7d
                            if (r6 != r2) goto L1e
                        L17:
                            int r0 = r4.LIZLLL
                            if (r0 == r2) goto L1e
                            r4.onMobHideEvent()
                        L1e:
                            boolean r0 = r4.LJ
                            if (r0 == 0) goto L5f
                            com.ss.android.ugc.aweme.discover.commodity.kiwifruit.tracker.KiwiScrollMobHelper$LastTouch r1 = r4.LIZIZ
                            com.ss.android.ugc.aweme.discover.commodity.kiwifruit.tracker.KiwiScrollMobHelper$LastTouch r0 = com.ss.android.ugc.aweme.discover.commodity.kiwifruit.tracker.KiwiScrollMobHelper.LastTouch.UP_HIT
                            if (r1 != r0) goto L5f
                            boolean r0 = com.ss.android.ugc.aweme.discover.commodity.kiwifruit.tracker.KiwiScrollMobHelper.LIZIZ(r6)
                            if (r0 == 0) goto L5f
                            com.ss.android.ugc.aweme.discover.commodity.kiwifruit.tracker.KiwiScrollMobHelper$LastTouch r0 = com.ss.android.ugc.aweme.discover.commodity.kiwifruit.tracker.KiwiScrollMobHelper.LastTouch.None
                            r4.LIZIZ = r0
                            boolean r0 = r4.LJFF
                            if (r0 != 0) goto L41
                            com.ss.android.ugc.aweme.discover.commodity.kiwifruit.tracker.KiwiScrollMobHelper$MobAuto r1 = com.ss.android.ugc.aweme.discover.commodity.kiwifruit.tracker.KiwiScrollMobHelper.MobAuto.MANUAL
                            int r0 = r4.LIZJ
                            com.ss.android.ugc.aweme.discover.commodity.kiwifruit.tracker.KiwiScrollMobHelper$MobDirection r0 = com.ss.android.ugc.aweme.discover.commodity.kiwifruit.tracker.KiwiScrollMobHelper.LIZ(r0, r6)
                            r4.onMobScrollEvent(r1, r0)
                        L41:
                            com.ss.android.ugc.aweme.discover.commodity.kiwifruit.tracker.KiwiScrollMobHelper$LastTouch r1 = r4.LIZIZ
                            com.ss.android.ugc.aweme.discover.commodity.kiwifruit.tracker.KiwiScrollMobHelper$LastTouch r0 = com.ss.android.ugc.aweme.discover.commodity.kiwifruit.tracker.KiwiScrollMobHelper.LastTouch.DOWN_HIT
                            if (r1 != r0) goto L51
                            r0 = 1
                            if (r6 != r0) goto L51
                            r4.LJ = r0
                        L4c:
                            r4.LIZLLL = r6
                        L4e:
                            kotlin.Unit r0 = kotlin.Unit.INSTANCE
                            return r0
                        L51:
                            com.ss.android.ugc.aweme.discover.commodity.kiwifruit.tracker.KiwiScrollMobHelper$LastTouch r0 = com.ss.android.ugc.aweme.discover.commodity.kiwifruit.tracker.KiwiScrollMobHelper.LastTouch.DOWN_MISS
                            if (r1 != r0) goto L58
                            r4.LJ = r3
                            goto L4c
                        L58:
                            com.ss.android.ugc.aweme.discover.commodity.kiwifruit.tracker.KiwiScrollMobHelper$LastTouch r0 = com.ss.android.ugc.aweme.discover.commodity.kiwifruit.tracker.KiwiScrollMobHelper.LastTouch.None
                            if (r1 != r0) goto L4c
                            r4.LJ = r3
                            goto L4c
                        L5f:
                            com.ss.android.ugc.aweme.discover.commodity.kiwifruit.tracker.KiwiScrollMobHelper$LastTouch r1 = r4.LIZIZ
                            com.ss.android.ugc.aweme.discover.commodity.kiwifruit.tracker.KiwiScrollMobHelper$LastTouch r0 = com.ss.android.ugc.aweme.discover.commodity.kiwifruit.tracker.KiwiScrollMobHelper.LastTouch.UP_MISS
                            if (r1 != r0) goto L41
                            boolean r0 = com.ss.android.ugc.aweme.discover.commodity.kiwifruit.tracker.KiwiScrollMobHelper.LIZIZ(r6)
                            if (r0 == 0) goto L41
                            com.ss.android.ugc.aweme.discover.commodity.kiwifruit.tracker.KiwiScrollMobHelper$LastTouch r0 = com.ss.android.ugc.aweme.discover.commodity.kiwifruit.tracker.KiwiScrollMobHelper.LastTouch.None
                            r4.LIZIZ = r0
                            com.ss.android.ugc.aweme.discover.commodity.kiwifruit.tracker.KiwiScrollMobHelper$MobAuto r2 = com.ss.android.ugc.aweme.discover.commodity.kiwifruit.tracker.KiwiScrollMobHelper.MobAuto.MANUAL
                            int r1 = r4.LIZJ
                            int r0 = r4.LIZLLL
                            com.ss.android.ugc.aweme.discover.commodity.kiwifruit.tracker.KiwiScrollMobHelper$MobDirection r0 = com.ss.android.ugc.aweme.discover.commodity.kiwifruit.tracker.KiwiScrollMobHelper.LIZ(r1, r0)
                            r4.onMobScrollEvent(r2, r0)
                            goto L41
                        L7d:
                            r4.onMobShowEvent()
                            goto L1e
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.commodity.kiwifruit.BasicFruitHandler.C2430744.AnonymousClass1.emit(int, kotlin.coroutines.Continuation):java.lang.Object");
                    }
                };
                this.label = 1;
                if (currentState.collect(flowCollector, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            throw new KotlinNothingValueException();
        }
    }

    public final void updateViewWithTheme(Integer num) {
        int iIntValue;
        if (num == null) {
            return;
        }
        View kiwiMask = getKiwiMask();
        int iIntValue2 = num.intValue();
        Context context = getKiwiAppBarRound().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        Integer numLIZ = C1170870gSw.LIZ(iIntValue2, R.color.BGPrimary, context);
        if (numLIZ != null) {
            iIntValue = numLIZ.intValue();
        } else {
            iIntValue = -1;
        }
        kiwiMask.setBackgroundColor(iIntValue);
        getKiwiAppBar().setBackgroundColor(0);
    }

    /* JADX WARN: Type inference failed for: r0v14, types: [com.ss.android.ugc.aweme.discover.commodity.kiwifruit.BasicFruitHandler$lynxGestureListener$1] */
    /* JADX WARN: Type inference failed for: r0v15, types: [com.ss.android.ugc.aweme.discover.commodity.kiwifruit.BasicFruitHandler$wrapLayoutChangeListener$1] */
    /* JADX WARN: Type inference failed for: r0v16, types: [com.ss.android.ugc.aweme.discover.commodity.kiwifruit.BasicFruitHandler$jsScrollBottomSubscriber$1] */
    /* JADX WARN: Type inference failed for: r0v17, types: [com.ss.android.ugc.aweme.discover.commodity.kiwifruit.BasicFruitHandler$scrollListener$1] */
    /* JADX WARN: Type inference failed for: r0v8, types: [com.ss.android.ugc.aweme.discover.commodity.kiwifruit.BasicFruitHandler$viewProvider$1] */
    public BasicFruitHandler(KiwiFruitViewModel viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.viewModel = viewModel;
        this.mScope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getMain().getImmediate()));
        this.kiwiInnerUtils = new KiwiCreateViewContext();
        this.onRootViewTouchFunc = new ALambdaS910S0100000_26(this, 41);
        this.viewProvider = new C0ZJJ() { // from class: com.ss.android.ugc.aweme.discover.commodity.kiwifruit.BasicFruitHandler$viewProvider$1
            @Override // X.C0ZJJ
            public View getBulletContainer() {
                return this.this$0.getKiwiInnerContainer();
            }
        };
        this.mTouchGesture$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 90));
        this.mLynxTouchGesture$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 89));
        this.gestureListener = new BasicFruitHandler$gestureListener$1(this);
        this.lynxGestureListener = new AbstractGestureDetectorOnGestureListenerC1217000hfL() { // from class: com.ss.android.ugc.aweme.discover.commodity.kiwifruit.BasicFruitHandler$lynxGestureListener$1
            public boolean isHitLynxView;
            public int minScrollDisY = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 80, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            public float totalScrollY;

            @Override // X.AbstractGestureDetectorOnGestureListenerC1217000hfL, android.view.GestureDetector.OnGestureListener
            public boolean onDown(MotionEvent e) {
                Intrinsics.checkNotNullParameter(e, "e");
                this.totalScrollY = 0.0f;
                this.isHitLynxView = this.this$0.isHitLynxView(e);
                return super.onDown(e);
            }

            @Override // X.AbstractGestureDetectorOnGestureListenerC1217000hfL, android.view.GestureDetector.OnGestureListener
            public boolean onScroll(MotionEvent motionEvent, MotionEvent e2, float f, float f2) {
                Intrinsics.checkNotNullParameter(e2, "e2");
                if (this.isHitLynxView) {
                    BasicFruitHandler basicFruitHandler = this.this$0;
                    if (basicFruitHandler.kiwiContainerBottom) {
                        float f3 = this.totalScrollY + f2;
                        this.totalScrollY = f3;
                        if (f3 >= this.minScrollDisY && basicFruitHandler.getViewModel().getCurrentBehaviorStatus() == 4) {
                            this.this$0.getMBottomStateHandler().LJII(3, true);
                        } else if (this.totalScrollY < 0.0f) {
                            this.this$0.kiwiContainerBottom = false;
                            this.totalScrollY = 0.0f;
                        }
                    }
                }
                return super.onScroll(motionEvent, e2, f, f2);
            }
        };
        this.wrapLayoutChangeListener = new View.OnLayoutChangeListener() { // from class: com.ss.android.ugc.aweme.discover.commodity.kiwifruit.BasicFruitHandler$wrapLayoutChangeListener$1
            @Override // android.view.View.OnLayoutChangeListener
            public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                if (view != null) {
                    BasicFruitHandler basicFruitHandler = this.this$0;
                    KiwiFruitBehavior kiwiFruitBehaviorLIZ = C1216980hfJ.LIZ(basicFruitHandler.getBottomSheet());
                    int height = view.getHeight();
                    int i9 = kiwiFruitBehaviorLIZ.F;
                    int iMin = Math.min(Math.max(0, height - KiwiFruitHandlerKt.LIZIZ()), basicFruitHandler.getRootView().invoke().getHeight() - KiwiFruitHandlerKt.LIZIZ());
                    if (i9 != iMin) {
                        kiwiFruitBehaviorLIZ.i = iMin;
                        kiwiFruitBehaviorLIZ.setPeekHeight(-2);
                    }
                }
            }
        };
        this.jsScrollBottomSubscriber = new JsEventSubscriber() { // from class: com.ss.android.ugc.aweme.discover.commodity.kiwifruit.BasicFruitHandler$jsScrollBottomSubscriber$1
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                this.this$0.kiwiContainerBottom = true;
            }
        };
        this.scrollListener = new NestedScrollView.OnScrollChangeListener() { // from class: com.ss.android.ugc.aweme.discover.commodity.kiwifruit.BasicFruitHandler$scrollListener$1
            @Override // androidx.core.widget.NestedScrollView.OnScrollChangeListener
            public void onScrollChange(NestedScrollView v, int i, int i2, int i3, int i4) {
                Intrinsics.checkNotNullParameter(v, "v");
                if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(v, 0) != null && i2 == GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(v, 0).getMeasuredHeight() - v.getMeasuredHeight()) {
                    this.this$0.kiwiContainerBottom = true;
                }
            }
        };
    }

    public final boolean isHitLynxView(MotionEvent motionEvent) {
        if (motionEvent == null || getKiwiInnerContainer().getLeft() > motionEvent.getX() || getKiwiInnerContainer().getRight() < motionEvent.getX() || getKiwiInnerContainer().getTop() > motionEvent.getY() || getBottomSheet().getTop() < motionEvent.getY()) {
            return false;
        }
        return true;
    }

    public final void closeKiwiView(boolean z) {
        AppBarLayout.LayoutParams layoutParams;
        final KiwiFruitBehavior kiwiFruitBehaviorLIZ = C1216980hfJ.LIZ(getBottomSheet());
        kiwiFruitBehaviorLIZ.E = Boolean.FALSE;
        if (!this.needInterceptKiwiAppbarUiUpdate) {
            if (z) {
                kiwiFruitBehaviorLIZ.g = false;
                ViewExtensionsKt.makeGone(getKiwiMask());
                ViewExtensionsKt.makeGone(getKiwiAppBarRound());
                ViewGroup.LayoutParams layoutParams2 = getKiwiAppBarRound().getLayoutParams();
                if ((layoutParams2 instanceof AppBarLayout.LayoutParams) && (layoutParams = (AppBarLayout.LayoutParams) layoutParams2) != null) {
                    layoutParams.setScrollFlags(0);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(getKiwiAppBarRound(), layoutParams);
                }
                getMBottomStateHandler().LJII(3, false);
            }
            getMBottomStateHandler().LIZLLL(kiwiFruitBehaviorLIZ.a);
        } else if (z) {
            getMBottomStateHandler().LJII(3, false);
        } else {
            getMBottomStateHandler().LIZLLL(kiwiFruitBehaviorLIZ.a);
        }
        if (getRootView().invoke().getHeight() != 0) {
            kiwiFruitBehaviorLIZ.setPeekHeight(getRootView().invoke().getHeight());
        } else {
            TimonTransmit.android_view_View_post(getRootView().invoke(), new Runnable() { // from class: com.ss.android.ugc.aweme.discover.commodity.kiwifruit.BasicFruitHandler.closeKiwiView.2
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    kiwiFruitBehaviorLIZ.setPeekHeight(this.getRootView().invoke().getHeight());
                }
            });
        }
        onUnRegisterJsEvent();
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.kiwifruit.KiwiFruitHandler
    public void changeFormat(View view, C1182750gm6 param) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(param, "param");
        TimonTransmit.android_view_View_post(view, new Runnable() { // from class: com.ss.android.ugc.aweme.discover.commodity.kiwifruit.BasicFruitHandler.changeFormat.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                InterfaceC1217030hfO mFragmentHandler;
                InterfaceC1217010hfM interfaceC1217010hfMLIZ;
                if (BasicFruitHandler.this.getViewModel().canReportMobShow() && BasicFruitHandler.this.getViewModel().getCurrentBehaviorStatus() != 3 && (mFragmentHandler = BasicFruitHandler.this.getMFragmentHandler()) != null && (interfaceC1217010hfMLIZ = mFragmentHandler.LIZ()) != null) {
                    interfaceC1217010hfMLIZ.LIZIZ(false, false);
                }
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.kiwifruit.KiwiFruitHandler
    public boolean closeKiwiMode(Function1<? super C1212310hXm, Boolean> function1, Function1<? super C1212310hXm, Boolean> function12) {
        boolean zBooleanValue;
        boolean zBooleanValue2;
        SearchGridCoordinatorLayout searchGridCoordinatorLayout;
        InterfaceC1217010hfM interfaceC1217010hfMLIZ;
        SearchGridCommodityFragment searchGridCommodityFragmentLIZJ;
        if (function12 != null) {
            zBooleanValue = function12.invoke(this.viewModel.getKiwiState()).booleanValue();
        } else {
            zBooleanValue = true;
        }
        if (function1 != null) {
            zBooleanValue2 = function1.invoke(this.viewModel.getKiwiState()).booleanValue();
        } else {
            zBooleanValue2 = true;
        }
        if (!zBooleanValue || !this.viewModel.isKiwiFruitMode()) {
            return false;
        }
        getBottomSheet().setNestedScrollingEnabled(false);
        getKiwiAppBar().setNestedScrollingEnabled(false);
        this.kiwiContainerBottom = false;
        this.mKiwiScrollCallback = null;
        this.dragMobHelper = null;
        InterfaceC1217030hfO interfaceC1217030hfO = this.mFragmentHandler;
        if (interfaceC1217030hfO != null && (interfaceC1217010hfMLIZ = interfaceC1217030hfO.LIZ()) != null && (searchGridCommodityFragmentLIZJ = interfaceC1217010hfMLIZ.LIZJ()) != null) {
            try {
                Fragment fragmentFindFragmentByTag = searchGridCommodityFragmentLIZJ.getChildFragmentManager().findFragmentByTag("CommodityKiwiFruitHandler#KiwiLynxTag");
                if (fragmentFindFragmentByTag != null) {
                    FragmentTransaction fragmentTransactionBeginTransaction = searchGridCommodityFragmentLIZJ.getChildFragmentManager().beginTransaction();
                    fragmentTransactionBeginTransaction.remove(fragmentFindFragmentByTag);
                    fragmentTransactionBeginTransaction.commitAllowingStateLoss();
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.com5.kiw1.bas78", "clokiwmod1", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        View kiwiRootView = getKiwiRootView();
        if ((kiwiRootView instanceof SearchGridCoordinatorLayout) && (searchGridCoordinatorLayout = (SearchGridCoordinatorLayout) kiwiRootView) != null) {
            Function1<MotionEvent, Boolean> func = this.onRootViewTouchFunc;
            Intrinsics.checkNotNullParameter(func, "func");
            searchGridCoordinatorLayout.a.remove(func);
        }
        this.viewModel.resetKiwi(zBooleanValue2);
        onUnRegisterJsEvent();
        onLoadingStateChange();
        return true;
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.kiwifruit.KiwiFruitHandler
    public boolean onBindData(C1212290hXk data, boolean z) {
        InterfaceC1217010hfM interfaceC1217010hfMLIZ;
        boolean z2;
        KiwiBulletFragment kiwiBulletFragment;
        InterfaceC1217010hfM interfaceC1217010hfMLIZ2;
        SearchGridCommodityFragment searchGridCommodityFragmentLIZJ;
        Intrinsics.checkNotNullParameter(data, "data");
        if (!checkKiwiMode(data)) {
            return false;
        }
        this.gestureListener.reset();
        getBottomSheet().setNestedScrollingEnabled(true);
        getKiwiAppBar().setNestedScrollingEnabled(true);
        this.kiwiContainerBottom = false;
        this.dragMobHelper = new KiwiScrollMobHelper(this);
        this.mKiwiScrollCallback = data.LJ;
        initBulletContainer(data, z);
        CommodityNestedCoordinatorController commodityNestedCoordinatorControllerLIZ = KiwiFruitHandlerKt.LIZ(getBottomSheet());
        ALambdaS996S0100000_8 aLambdaS996S0100000_8 = new ALambdaS996S0100000_8(this, 8);
        commodityNestedCoordinatorControllerLIZ.getClass();
        commodityNestedCoordinatorControllerLIZ.LIZJ = aLambdaS996S0100000_8;
        this.viewModel.setKiwiViewProvider(this.viewProvider);
        KiwiFruitViewModel kiwiFruitViewModel = this.viewModel;
        InterfaceC1217030hfO interfaceC1217030hfO = this.mFragmentHandler;
        BasicFruitHandler$scrollListener$1 basicFruitHandler$scrollListener$1 = null;
        if (interfaceC1217030hfO != null) {
            interfaceC1217010hfMLIZ = interfaceC1217030hfO.LIZ();
        } else {
            interfaceC1217010hfMLIZ = null;
        }
        kiwiFruitViewModel.startKiwiMode(data, z, interfaceC1217010hfMLIZ);
        KiwiStruct kiwiStruct = data.LIZJ;
        if (kiwiStruct != null && kiwiStruct.isAladdin()) {
            z2 = true;
        } else {
            z2 = false;
        }
        KiwiStruct kiwiStruct2 = data.LIZJ;
        if (kiwiStruct2 != null && Intrinsics.areEqual(kiwiStruct2.isAutoPlay(), Boolean.TRUE)) {
            if (z2) {
                basicFruitHandler$scrollListener$1 = this.scrollListener;
            }
            kiwiBulletFragment = new C0ZJE();
            kiwiBulletFragment.c = z2;
            kiwiBulletFragment.d = basicFruitHandler$scrollListener$1;
        } else {
            if (z2) {
                basicFruitHandler$scrollListener$1 = this.scrollListener;
            }
            kiwiBulletFragment = new KiwiBulletFragment();
            kiwiBulletFragment.c = z2;
            kiwiBulletFragment.d = basicFruitHandler$scrollListener$1;
        }
        InterfaceC1217030hfO interfaceC1217030hfO2 = this.mFragmentHandler;
        if (interfaceC1217030hfO2 != null && (interfaceC1217010hfMLIZ2 = interfaceC1217030hfO2.LIZ()) != null && (searchGridCommodityFragmentLIZJ = interfaceC1217010hfMLIZ2.LIZJ()) != null) {
            try {
                FragmentTransaction fragmentTransactionBeginTransaction = searchGridCommodityFragmentLIZJ.getChildFragmentManager().beginTransaction();
                fragmentTransactionBeginTransaction.replace(getKiwiInnerContainer().getId(), kiwiBulletFragment, "CommodityKiwiFruitHandler#KiwiLynxTag");
                fragmentTransactionBeginTransaction.commitAllowingStateLoss();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.com5.kiw1.bas78", "obid", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        onRegisterJsEvent();
        onLoadingStateChange();
        return true;
    }

    public void showKiwiView(KiwiStruct kiwiStruct, boolean z) {
        boolean z2;
        boolean z3;
        int i;
        AppBarLayout.LayoutParams layoutParams;
        DynamicPatch dynamicPatch;
        final KiwiFruitBehavior<?> kiwiFruitBehaviorLIZ = C1216980hfJ.LIZ(getBottomSheet());
        if (kiwiStruct != null && kiwiStruct.isAladdin()) {
            z2 = true;
        } else {
            z2 = false;
        }
        kiwiFruitBehaviorLIZ.c = z2;
        if (kiwiStruct != null && (dynamicPatch = kiwiStruct.getDynamicPatch()) != null && dynamicPatch.getCardHeight() >= 700) {
            z3 = false;
        } else {
            z3 = true;
        }
        kiwiFruitBehaviorLIZ.K = z3;
        initBehaviorShow(kiwiFruitBehaviorLIZ, kiwiStruct, z);
        int visibility = getKiwiAppBarRound().getVisibility();
        if (!this.needInterceptKiwiAppbarUiUpdate) {
            kiwiFruitBehaviorLIZ.g = true;
            ViewExtensionsKt.makeGone(getKiwiMask());
            ViewExtensionsKt.LJIIIIZZ(getKiwiAppBarRound());
            ViewGroup.LayoutParams layoutParams2 = getKiwiAppBarRound().getLayoutParams();
            if ((layoutParams2 instanceof AppBarLayout.LayoutParams) && (layoutParams = (AppBarLayout.LayoutParams) layoutParams2) != null) {
                layoutParams.setScrollFlags(17);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(getKiwiAppBarRound(), layoutParams);
            }
        }
        if (z) {
            getKiwiAppBar().setExpanded(true);
            InterfaceC383790EuU mBottomStateHandler = getMBottomStateHandler();
            if (kiwiStruct != null && kiwiStruct.isAladdin()) {
                i = 6;
            } else {
                i = 4;
            }
            mBottomStateHandler.LJII(i, false);
            Runnable runnable = this.mobShowTask;
            if (runnable != null) {
                TimonTransmit.android_view_View_removeCallbacks(getBottomSheet(), runnable);
            }
            Runnable runnable2 = new Runnable() { // from class: com.ss.android.ugc.aweme.discover.commodity.kiwifruit.BasicFruitHandler$showKiwiView$$inlined$Runnable$1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    InterfaceC1217010hfM interfaceC1217010hfMLIZ;
                    boolean z4;
                    this.this$0.getViewModel().setInitReportFinish(true);
                    InterfaceC1217030hfO mFragmentHandler = this.this$0.getMFragmentHandler();
                    if (mFragmentHandler != null && (interfaceC1217010hfMLIZ = mFragmentHandler.LIZ()) != null) {
                        if (kiwiFruitBehaviorLIZ.a == 3) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        interfaceC1217010hfMLIZ.LIZIZ(false, z4);
                    }
                }
            };
            this.viewModel.setInitReportFinish(false);
            TimonTransmit.android_view_View_postDelayed(getBottomSheet(), runnable2, 800L);
            this.mobShowTask = runnable2;
            return;
        }
        getMBottomStateHandler().LIZLLL(kiwiFruitBehaviorLIZ.a);
        if (kiwiFruitBehaviorLIZ.a == 3) {
            ViewExtensionsKt.LJIIIIZZ(getKiwiMask());
        }
        if (visibility != 8) {
            return;
        }
        ViewExtensionsKt.makeGone(getKiwiAppBarRound());
    }

    private final void initBulletContainer(C1212290hXk c1212290hXk, boolean z) {
        boolean zAreEqual;
        int cardHeight;
        final Integer lynxShowHeight;
        getKiwiInnerContainer().removeOnLayoutChangeListener(this.wrapLayoutChangeListener);
        KiwiStruct kiwiStruct = c1212290hXk.LIZJ;
        if (kiwiStruct != null) {
            zAreEqual = Intrinsics.areEqual(kiwiStruct.isWrapHeight(), Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        if (!zAreEqual) {
            KiwiStruct kiwiStruct2 = c1212290hXk.LIZJ;
            if (kiwiStruct2 != null && (lynxShowHeight = kiwiStruct2.getLynxShowHeight()) != null && lynxShowHeight.intValue() > 0) {
                Runnable runnable = new Runnable() { // from class: com.ss.android.ugc.aweme.discover.commodity.kiwifruit.BasicFruitHandler$initBulletContainer$$inlined$Runnable$1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        View kiwiInnerContainer = this.this$0.getKiwiInnerContainer();
                        ViewGroup.LayoutParams layoutParams = this.this$0.getKiwiInnerContainer().getLayoutParams();
                        layoutParams.width = -1;
                        int iMin = Math.min(lynxShowHeight.intValue(), this.this$0.getRootView().invoke().getHeight() - KiwiFruitHandlerKt.LIZ);
                        layoutParams.height = iMin;
                        if (iMin < 0) {
                            layoutParams.height = 0;
                        }
                        layoutParams.height += KiwiFruitHandlerKt.LIZIZ();
                        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                            ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = 0;
                        }
                        this.this$0.getViewModel().setLynxContainerHeight(layoutParams.height);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(kiwiInnerContainer, layoutParams);
                    }
                };
                if (getRootView().invoke().getHeight() > 0) {
                    runnable.run();
                    return;
                } else {
                    TimonTransmit.android_view_View_post(getRootView().invoke(), runnable);
                    return;
                }
            }
            View kiwiInnerContainer = getKiwiInnerContainer();
            ViewGroup.LayoutParams layoutParams = getKiwiInnerContainer().getLayoutParams();
            layoutParams.width = -1;
            layoutParams.height = -1;
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                marginLayoutParams.bottomMargin = KiwiFruitHandlerKt.LIZ - KiwiFruitHandlerKt.LIZIZ();
                int height = getRootView().invoke().getHeight() - marginLayoutParams.bottomMargin;
                KiwiStruct kiwiStruct3 = c1212290hXk.LIZJ;
                if (kiwiStruct3 != null && kiwiStruct3.isAladdin()) {
                    DynamicPatch dynamicPatch = c1212290hXk.LIZJ.getDynamicPatch();
                    if (dynamicPatch != null) {
                        cardHeight = dynamicPatch.getCardHeight();
                    } else {
                        cardHeight = 0;
                    }
                    int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, cardHeight, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    if (1 <= iRoundToInt && iRoundToInt < height) {
                        int iLIZIZ = KiwiFruitHandlerKt.LIZ + (height - iRoundToInt) + (KiwiFruitHandlerKt.LIZIZ() * 2);
                        KiwiFruitHandlerKt.LIZ = iLIZIZ;
                        marginLayoutParams.bottomMargin = iLIZIZ - KiwiFruitHandlerKt.LIZIZ();
                        height = getRootView().invoke().getHeight() - marginLayoutParams.bottomMargin;
                    }
                }
                this.viewModel.setLynxContainerHeight(height);
            } else {
                this.viewModel.setLynxContainerHeight(0);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(kiwiInnerContainer, layoutParams);
            return;
        }
        View kiwiInnerContainer2 = getKiwiInnerContainer();
        ViewGroup.LayoutParams layoutParams2 = getKiwiInnerContainer().getLayoutParams();
        layoutParams2.width = -1;
        layoutParams2.height = -2;
        if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
            ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin = KiwiFruitHandlerKt.LIZ - KiwiFruitHandlerKt.LIZIZ();
            this.viewModel.setLynxContainerHeight(0);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(kiwiInnerContainer2, layoutParams2);
        getKiwiInnerContainer().addOnLayoutChangeListener(this.wrapLayoutChangeListener);
    }

    private final void initBehaviorShow(KiwiFruitBehavior<?> kiwiFruitBehavior, KiwiStruct kiwiStruct, boolean z) {
        boolean zAreEqual;
        int iIntValue;
        SearchGridCoordinatorLayout searchGridCoordinatorLayout;
        Boolean bool = Boolean.TRUE;
        kiwiFruitBehavior.E = bool;
        boolean z2 = false;
        kiwiFruitBehavior.f = false;
        if (kiwiStruct != null) {
            zAreEqual = Intrinsics.areEqual(kiwiStruct.isWrapHeight(), bool);
        } else {
            zAreEqual = false;
        }
        if (!zAreEqual) {
            if (kiwiStruct != null) {
                Integer lynxShowHeight = kiwiStruct.getLynxShowHeight();
                if (lynxShowHeight != null && lynxShowHeight.intValue() > 0) {
                    kiwiFruitBehavior.setFitToContents(true);
                    kiwiFruitBehavior.i = lynxShowHeight.intValue();
                    kiwiFruitBehavior.setPeekHeight(-2);
                    this.viewModel.closeTipTask();
                } else {
                    if (kiwiStruct != null && kiwiStruct.isAladdin()) {
                        z2 = true;
                    }
                    kiwiFruitBehavior.setFitToContents(z2);
                    kiwiFruitBehavior.setPeekHeight(KiwiFruitHandlerKt.LIZ);
                    if (z) {
                        this.viewModel.startTipTask();
                    }
                }
            } else {
                kiwiFruitBehavior.setFitToContents(z2);
                kiwiFruitBehavior.setPeekHeight(KiwiFruitHandlerKt.LIZ);
                if (z && !z2) {
                    this.viewModel.startTipTask();
                }
            }
        } else {
            Integer lynxShowHeight2 = kiwiStruct.getLynxShowHeight();
            if (lynxShowHeight2 != null) {
                iIntValue = lynxShowHeight2.intValue();
            } else {
                iIntValue = 0;
            }
            int iMin = Math.min(Math.max(0, iIntValue), ScreenUtils.getScreenHeight(getContext()) - KiwiFruitHandlerKt.LIZ);
            kiwiFruitBehavior.setFitToContents(true);
            kiwiFruitBehavior.i = iMin;
            kiwiFruitBehavior.setPeekHeight(-2);
            this.viewModel.closeTipTask();
        }
        View kiwiRootView = getKiwiRootView();
        if ((kiwiRootView instanceof SearchGridCoordinatorLayout) && (searchGridCoordinatorLayout = (SearchGridCoordinatorLayout) kiwiRootView) != null) {
            Function1<MotionEvent, Boolean> func = this.onRootViewTouchFunc;
            Intrinsics.checkNotNullParameter(func, "func");
            searchGridCoordinatorLayout.a.add(func);
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.kiwifruit.KiwiFruitHandler
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle, Function2<? super KiwiCreateViewContext, ? super ViewGroup, Unit> onInflateContentView) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(onInflateContentView, "onInflateContentView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2ff7, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        setMKiwiRootView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        KiwiCreateViewContext kiwiCreateViewContext = this.kiwiInnerUtils;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getRootView().invoke(), R.id.w_2_res_0x7f0a986f);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        onInflateContentView.invoke(kiwiCreateViewContext, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        initKiwiFruit();
        closeKiwiView(true);
        return getRootView().invoke();
    }
}
