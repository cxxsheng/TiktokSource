package com.ss.android.ugc.aweme.feed.component;

import X.C1301560jrj;
import X.C1BHU;
import X.C1BIP;
import X.C1BIY;
import X.C1BN0;
import X.C625102Pe;
import X.C853703Fc;
import X.InterfaceC1234520i7b;
import X.InterfaceC1659530tB6;
import Y.AObjectS182S0100000_46;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.c2feed.helper.C2OtherEntranceViewModel;
import com.ss.android.ugc.aweme.c2feed.viewmodel.C2PreviewViewModel;
import com.ss.android.ugc.aweme.c2feed.viewmodel.PreviewState;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2FeedSwitchPreviewEntry;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2RecommendFeedNewEntryExp;
import com.ss.android.ugc.aweme.exp.C2RecSyncFrameStateOptExp;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import kotlin.KotlinNothingValueException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.ALambdaS518S0200000_46;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableStateFlow;

/* loaded from: classes42.dex */
public final class FeedSyncFrameOptComponent extends AbsFeedComponent {
    public Field j;
    public Method k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f9818m;
    public final Lazy n;
    public View o;
    public int p;
    public int q;
    public final Lazy r;
    public final Lazy s;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "FeedSyncFrameOptComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroyView() {
        C1301560jrj c1301560jrj;
        NextLiveData<Boolean> nextLiveData;
        super.onDestroyView();
        if (((Boolean) this.n.getValue()).booleanValue() && (c1301560jrj = (C1301560jrj) this.r.getValue()) != null && (nextLiveData = c1301560jrj.b) != null) {
            nextLiveData.removeObserver((AObjectS182S0100000_46) this.s.getValue());
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.feed.component.FeedSyncFrameOptComponent$onViewCreated$4", f = "FeedSyncFrameOptComponent.kt", i = {}, l = {155}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.feed.component.FeedSyncFrameOptComponent$onViewCreated$4, reason: invalid class name */
    /* loaded from: classes54.dex */
    public static final class AnonymousClass4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ View $view;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass4(View view, Continuation<? super AnonymousClass4> continuation) {
            super(2, continuation);
            this.$view = view;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FeedSyncFrameOptComponent.this.new AnonymousClass4(this.$view, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            MutableStateFlow<PreviewState> mutableStateFlow;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                C2PreviewViewModel c2PreviewViewModel = (C2PreviewViewModel) FeedSyncFrameOptComponent.this.l.getValue();
                if (c2PreviewViewModel != null && (mutableStateFlow = c2PreviewViewModel.e) != null) {
                    final FeedSyncFrameOptComponent feedSyncFrameOptComponent = FeedSyncFrameOptComponent.this;
                    final View view = this.$view;
                    FlowCollector<? super PreviewState> flowCollector = new FlowCollector() { // from class: X.1BIM
                        @Override // kotlinx.coroutines.flow.FlowCollector
                        public final Object emit(Object obj2, Continuation continuation) {
                            if (Intrinsics.areEqual(obj2, PreviewState.NORMAL_TO_DOUBLE_PREVIEW.INSTANCE)) {
                                feedSyncFrameOptComponent.LJJZ(view, 0);
                                feedSyncFrameOptComponent.getClass();
                                Boxing.boxInt(0);
                            } else if (Intrinsics.areEqual(obj2, PreviewState.DOUBLE_PREVIEW_TO_DOUBLE_NORMAL_END.INSTANCE) || Intrinsics.areEqual(obj2, PreviewState.SINGLE_PREVIEW_TO_DOUBLE_NORMAL_END.INSTANCE)) {
                                feedSyncFrameOptComponent.LJJZ(view, 4);
                                feedSyncFrameOptComponent.getClass();
                                Boxing.boxInt(0);
                            }
                            return Unit.INSTANCE;
                        }
                    };
                    this.label = 1;
                    if (mutableStateFlow.collect(flowCollector, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    return Unit.INSTANCE;
                }
            }
            throw new KotlinNothingValueException();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedSyncFrameOptComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 192));
        this.f9818m = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 403));
        this.n = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(270));
        this.r = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(feedContext, 231));
        this.s = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 402));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJJZ(View view, int i) {
        ViewGroup viewGroup;
        Method method;
        Integer num;
        C1301560jrj c1301560jrj;
        NextLiveData<Boolean> nextLiveData;
        if (view == 0) {
            return;
        }
        if (((Boolean) this.n.getValue()).booleanValue() && ((c1301560jrj = (C1301560jrj) this.r.getValue()) == null || (nextLiveData = c1301560jrj.b) == null || !Intrinsics.areEqual(nextLiveData.getValue(), Boolean.TRUE))) {
            this.q = i;
            return;
        }
        if (this.p == i) {
            return;
        }
        Lazy lazy = C2RecSyncFrameStateOptExp.LIZIZ;
        Object obj = null;
        if (((C1BHU) lazy.getValue()).LIZIZ()) {
            if (i == 0) {
                if (view instanceof C1BIP) {
                    C1BIP c1bip = (C1BIP) view;
                    if (c1bip != null) {
                        c1bip.setEnableDrawChild(true);
                    }
                    view.invalidate();
                }
            } else if (view instanceof C1BIP) {
                C1BIP c1bip2 = (C1BIP) view;
                if (c1bip2 != null) {
                    c1bip2.setEnableDrawChild(false);
                }
                view.invalidate();
            }
            this.p = i;
            return;
        }
        if (((C1BHU) lazy.getValue()).LJ()) {
            try {
                Field field = this.j;
                if (field != null) {
                    obj = field.get(view);
                }
                if ((obj instanceof Integer) && (num = (Integer) obj) != null) {
                    num.intValue();
                    int iIntValue = (num.intValue() & (-13)) | i;
                    Field field2 = this.j;
                    if (field2 != null) {
                        field2.set(view, Integer.valueOf(iIntValue));
                    }
                }
                if (i == 0 && (view instanceof ViewGroup) && (viewGroup = (ViewGroup) view) != null && (method = this.k) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, viewGroup, new Object[]{Boolean.TRUE});
                }
                this.p = i;
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.com3.fee92", "sevis1", "java/lang/Exception", ProfileManager.VERSION);
                return;
            }
        }
        view.setVisibility(i);
        this.p = i;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(final View view, Bundle bundle) throws SecurityException {
        int visibility;
        Fragment fragment;
        LifecycleCoroutineScope lifecycleScope;
        Fragment fragment2;
        LifecycleOwner viewLifecycleOwner;
        C2OtherEntranceViewModel c2OtherEntranceViewModel;
        MutableLiveData<C1BIY> mutableLiveData;
        Fragment fragment3;
        C1301560jrj c1301560jrj;
        NextLiveData<Boolean> nextLiveData;
        this.o = view;
        if (view != null) {
            visibility = view.getVisibility();
        } else {
            visibility = 0;
        }
        this.p = visibility;
        this.q = visibility;
        if (((Boolean) this.n.getValue()).booleanValue() && (fragment3 = getFragment()) != null && (c1301560jrj = (C1301560jrj) this.r.getValue()) != null && (nextLiveData = c1301560jrj.b) != null) {
            nextLiveData.observe(fragment3, (AObjectS182S0100000_46) this.s.getValue());
        }
        if (((C1BHU) C2RecSyncFrameStateOptExp.LIZIZ.getValue()).LJ()) {
            if (this.j == null) {
                Field fieldLIZ = C625102Pe.LIZ(View.class, "mViewFlags");
                this.j = fieldLIZ;
                if (fieldLIZ != null) {
                    try {
                        fieldLIZ.setAccessible(true);
                    } catch (SecurityException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.com3.fee92", "ovcr", "java/lang/SecurityException", ProfileManager.VERSION);
                    }
                }
            }
            if (this.k == null) {
                try {
                    this.k = C625102Pe.LIZJ(ViewGroup.class, "dispatchVisibilityAggregated", Boolean.TYPE);
                } catch (NoSuchMethodException e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.f.com3.fee92", "ovcr", "java/lang/NoSuchMethodException", ProfileManager.VERSION);
                }
            }
        }
        C1BN0 mPFTabChangeAbility = EzHomePage.getMPFTabChangeAbility(null);
        if (mPFTabChangeAbility != null) {
            mPFTabChangeAbility.yV(new InterfaceC1234520i7b() { // from class: X.1BIN
                @Override // X.InterfaceC1234520i7b
                public final void LJLLLLLL(String tabId, C14ED otherTabChangeInfo) {
                    Intrinsics.checkNotNullParameter(tabId, "tabId");
                    Intrinsics.checkNotNullParameter(otherTabChangeInfo, "otherTabChangeInfo");
                    if (Intrinsics.areEqual(tabId, "homepage_hot") && Intrinsics.areEqual(otherTabChangeInfo.LIZJ, "homepage_square")) {
                        this.a.LJJZ(view, 0);
                    } else {
                        if (!Intrinsics.areEqual(tabId, "homepage_square") || !Intrinsics.areEqual(otherTabChangeInfo.LIZJ, "homepage_hot")) {
                            return;
                        }
                        this.a.LJJZ(view, 4);
                    }
                }
            }, "homepage_hot_container");
        }
        if (C2RecommendFeedNewEntryExp.LJII() && (fragment2 = getFragment()) != null && (viewLifecycleOwner = fragment2.getViewLifecycleOwner()) != null && (c2OtherEntranceViewModel = (C2OtherEntranceViewModel) this.f9818m.getValue()) != null && (mutableLiveData = c2OtherEntranceViewModel.a) != null) {
            mutableLiveData.observe(viewLifecycleOwner, new C853703Fc(new ALambdaS518S0200000_46(this, view, 100)));
        }
        if (C2FeedSwitchPreviewEntry.LIZIZ() && (fragment = getFragment()) != null && (lifecycleScope = LifecycleOwnerKt.getLifecycleScope(fragment)) != null) {
            lifecycleScope.launchWhenCreated(new AnonymousClass4(view, null));
        }
    }
}
