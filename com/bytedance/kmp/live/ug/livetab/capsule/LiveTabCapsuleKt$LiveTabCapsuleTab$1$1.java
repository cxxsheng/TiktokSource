package com.bytedance.kmp.live.ug.livetab.capsule;

import X.AnonymousClass0974;
import X.C0EV9;
import X.C388910F6o;
import X.InterfaceC384440EvX;
import X.InterfaceC384620Evp;
import androidx.compose.foundation.lazy.LazyListState;
import com.bytedance.kmp.live.ug.livetab.skylight.LiveTabSkylightEnvironment;
import com.bytedance.kmp.live.ug.livetab.skylight.tabs.SkylightTabsViewModel;
import com.bytedance.kmp.live.ug.livetab.skylight.tabs.model.KMPTabUIInfo;
import com.bytedance.kmp.live.ug.livetab.skylight.util.KMPLiveTabMobHelper;
import java.util.ArrayList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

@DebugMetadata(c = "com.bytedance.kmp.live.ug.livetab.capsule.LiveTabCapsuleKt$LiveTabCapsuleTab$1$1", f = "LiveTabCapsule.kt", i = {}, l = {132}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class LiveTabCapsuleKt$LiveTabCapsuleTab$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ AnonymousClass0974<Boolean> $isAtEnd$delegate;
    public final /* synthetic */ AnonymousClass0974<Boolean> $isAtStart$delegate;
    public final /* synthetic */ LazyListState $listState;
    public final /* synthetic */ C0EV9<ArrayList<KMPTabUIInfo>> $tabList$delegate;
    public final /* synthetic */ SkylightTabsViewModel $viewModel;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public LiveTabCapsuleKt$LiveTabCapsuleTab$1$1(LazyListState lazyListState, SkylightTabsViewModel skylightTabsViewModel, C0EV9<? extends ArrayList<KMPTabUIInfo>> c0ev9, AnonymousClass0974<Boolean> anonymousClass0974, AnonymousClass0974<Boolean> anonymousClass09742, Continuation<? super LiveTabCapsuleKt$LiveTabCapsuleTab$1$1> continuation) {
        super(2, continuation);
        this.$listState = lazyListState;
        this.$viewModel = skylightTabsViewModel;
        this.$tabList$delegate = c0ev9;
        this.$isAtStart$delegate = anonymousClass0974;
        this.$isAtEnd$delegate = anonymousClass09742;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LiveTabCapsuleKt$LiveTabCapsuleTab$1$1(this.$listState, this.$viewModel, this.$tabList$delegate, this.$isAtStart$delegate, this.$isAtEnd$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* renamed from: com.bytedance.kmp.live.ug.livetab.capsule.LiveTabCapsuleKt$LiveTabCapsuleTab$1$1$2, reason: invalid class name */
    public static final class AnonymousClass2<T> implements FlowCollector {
        public final /* synthetic */ Ref.BooleanRef a;
        public final /* synthetic */ SkylightTabsViewModel b;
        public final /* synthetic */ LazyListState c;
        public final /* synthetic */ C0EV9<ArrayList<KMPTabUIInfo>> d;
        public final /* synthetic */ AnonymousClass0974<Boolean> e;
        public final /* synthetic */ AnonymousClass0974<Boolean> f;

        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass2(Ref.BooleanRef booleanRef, SkylightTabsViewModel skylightTabsViewModel, LazyListState lazyListState, C0EV9<? extends ArrayList<KMPTabUIInfo>> c0ev9, AnonymousClass0974<Boolean> anonymousClass0974, AnonymousClass0974<Boolean> anonymousClass09742) {
            this.a = booleanRef;
            this.b = skylightTabsViewModel;
            this.c = lazyListState;
            this.d = c0ev9;
            this.e = anonymousClass0974;
            this.f = anonymousClass09742;
        }

        @DebugMetadata(c = "com.bytedance.kmp.live.ug.livetab.capsule.LiveTabCapsuleKt$LiveTabCapsuleTab$1$1$2$1", f = "LiveTabCapsule.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.bytedance.kmp.live.ug.livetab.capsule.LiveTabCapsuleKt$LiveTabCapsuleTab$1$1$2$1, reason: invalid class name */
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            public final /* synthetic */ LazyListState $listState;
            public final /* synthetic */ C0EV9<ArrayList<KMPTabUIInfo>> $tabList$delegate;
            public final /* synthetic */ SkylightTabsViewModel $viewModel;
            public int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public AnonymousClass1(SkylightTabsViewModel skylightTabsViewModel, LazyListState lazyListState, C0EV9<? extends ArrayList<KMPTabUIInfo>> c0ev9, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$viewModel = skylightTabsViewModel;
                this.$listState = lazyListState;
                this.$tabList$delegate = c0ev9;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.$viewModel, this.$listState, this.$tabList$delegate, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                InterfaceC384440EvX interfaceC384440EvX;
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    LiveTabSkylightEnvironment liveTabSkylightEnvironment = this.$viewModel.LIZ.LIZIZ;
                    if (liveTabSkylightEnvironment != null && (interfaceC384440EvX = liveTabSkylightEnvironment.LIZJ) != null) {
                        interfaceC384440EvX.LIZ();
                    }
                    if (Intrinsics.areEqual(this.$viewModel.LJFF.LJ.getValue(), Boxing.boxBoolean(true))) {
                        Object key = ((InterfaceC384620Evp) CollectionsKt___CollectionsKt.last((List) this.$listState.LJIIIIZZ().LIZ())).getKey();
                        Intrinsics.checkNotNull(key, "null cannot be cast to non-null type kotlin.Int");
                        KMPLiveTabMobHelper.LJIIIZ(((Integer) key).intValue(), this.$tabList$delegate.getValue().size());
                    }
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:46:0x0172  */
        @Override // kotlinx.coroutines.flow.FlowCollector
        /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object emit(kotlin.Pair<kotlin.Pair<java.lang.Integer, java.lang.Integer>, java.lang.Boolean> r14, kotlin.coroutines.Continuation<? super kotlin.Unit> r15) {
            /*
                Method dump skipped, instructions count: 385
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.kmp.live.ug.livetab.capsule.LiveTabCapsuleKt$LiveTabCapsuleTab$1$1.AnonymousClass2.emit(kotlin.Pair, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            booleanRef.element = true;
            Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(C388910F6o.LJIIL(new ALambdaS839S0100000_8(this.$listState, 103)));
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(booleanRef, this.$viewModel, this.$listState, this.$tabList$delegate, this.$isAtStart$delegate, this.$isAtEnd$delegate);
            this.label = 1;
            if (flowDistinctUntilChanged.collect(anonymousClass2, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
