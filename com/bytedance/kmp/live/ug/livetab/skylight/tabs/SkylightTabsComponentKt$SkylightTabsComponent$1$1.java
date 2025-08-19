package com.bytedance.kmp.live.ug.livetab.skylight.tabs;

import X.C0EV9;
import X.C370440EXn;
import X.C388910F6o;
import X.InterfaceC384440EvX;
import X.InterfaceC384620Evp;
import androidx.compose.foundation.lazy.LazyListState;
import com.bytedance.kmp.live.ug.livetab.skylight.LiveTabSkylightEnvironment;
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

@DebugMetadata(c = "com.bytedance.kmp.live.ug.livetab.skylight.tabs.SkylightTabsComponentKt$SkylightTabsComponent$1$1", f = "SkylightTabsComponent.kt", i = {}, l = {61}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class SkylightTabsComponentKt$SkylightTabsComponent$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ LazyListState $listState;
    public final /* synthetic */ C0EV9<ArrayList<KMPTabUIInfo>> $tabList$delegate;
    public final /* synthetic */ SkylightTabsViewModel $viewModel;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public SkylightTabsComponentKt$SkylightTabsComponent$1$1(LazyListState lazyListState, SkylightTabsViewModel skylightTabsViewModel, C0EV9<? extends ArrayList<KMPTabUIInfo>> c0ev9, Continuation<? super SkylightTabsComponentKt$SkylightTabsComponent$1$1> continuation) {
        super(2, continuation);
        this.$listState = lazyListState;
        this.$viewModel = skylightTabsViewModel;
        this.$tabList$delegate = c0ev9;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SkylightTabsComponentKt$SkylightTabsComponent$1$1(this.$listState, this.$viewModel, this.$tabList$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* renamed from: com.bytedance.kmp.live.ug.livetab.skylight.tabs.SkylightTabsComponentKt$SkylightTabsComponent$1$1$2, reason: invalid class name */
    public static final class AnonymousClass2<T> implements FlowCollector {
        public final /* synthetic */ Ref.BooleanRef a;
        public final /* synthetic */ SkylightTabsViewModel b;
        public final /* synthetic */ LazyListState c;
        public final /* synthetic */ C0EV9<ArrayList<KMPTabUIInfo>> d;

        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass2(Ref.BooleanRef booleanRef, SkylightTabsViewModel skylightTabsViewModel, LazyListState lazyListState, C0EV9<? extends ArrayList<KMPTabUIInfo>> c0ev9) {
            this.a = booleanRef;
            this.b = skylightTabsViewModel;
            this.c = lazyListState;
            this.d = c0ev9;
        }

        @DebugMetadata(c = "com.bytedance.kmp.live.ug.livetab.skylight.tabs.SkylightTabsComponentKt$SkylightTabsComponent$1$1$2$1", f = "SkylightTabsComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.bytedance.kmp.live.ug.livetab.skylight.tabs.SkylightTabsComponentKt$SkylightTabsComponent$1$1$2$1, reason: invalid class name */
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
                    if (Intrinsics.areEqual(this.$viewModel.LJFF.LJ.getValue(), Boxing.boxBoolean(false))) {
                        KMPLiveTabMobHelper.LJIIIZ(((InterfaceC384620Evp) CollectionsKt___CollectionsKt.last((List) this.$listState.LJIIIIZZ().LIZ())).getIndex(), this.$tabList$delegate.getValue().size());
                        C370440EXn.LIZ("SkylightTabsComponent", "log slide success");
                    }
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:20:0x0088  */
        @Override // kotlinx.coroutines.flow.FlowCollector
        /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object emit(kotlin.Pair<java.lang.Integer, java.lang.Boolean> r13, kotlin.coroutines.Continuation<? super kotlin.Unit> r14) {
            /*
                r12 = this;
                boolean r0 = r14 instanceof com.bytedance.kmp.live.ug.livetab.skylight.tabs.SkylightTabsComponentKt$SkylightTabsComponent$1$1$2$emit$1
                if (r0 == 0) goto L88
                r4 = r14
                com.bytedance.kmp.live.ug.livetab.skylight.tabs.SkylightTabsComponentKt$SkylightTabsComponent$1$1$2$emit$1 r4 = (com.bytedance.kmp.live.ug.livetab.skylight.tabs.SkylightTabsComponentKt$SkylightTabsComponent$1$1$2$emit$1) r4
                int r2 = r4.label
                r1 = -2147483648(0xffffffff80000000, float:-0.0)
                r0 = r2 & r1
                if (r0 == 0) goto L88
                int r2 = r2 - r1
                r4.label = r2
            L12:
                java.lang.Object r1 = r4.result
                java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r0 = r4.label
                r5 = 1
                if (r0 == 0) goto L2e
                if (r0 != r5) goto L8e
                java.lang.Object r0 = r4.L$0
                com.bytedance.kmp.live.ug.livetab.skylight.tabs.SkylightTabsComponentKt$SkylightTabsComponent$1$1$2 r0 = (com.bytedance.kmp.live.ug.livetab.skylight.tabs.SkylightTabsComponentKt$SkylightTabsComponent$1$1.AnonymousClass2) r0
                kotlin.ResultKt.throwOnFailure(r1)
            L26:
                kotlin.jvm.internal.Ref$BooleanRef r1 = r0.a
                r0 = 0
                r1.element = r0
                kotlin.Unit r0 = kotlin.Unit.INSTANCE
                return r0
            L2e:
                kotlin.ResultKt.throwOnFailure(r1)
                java.lang.Object r0 = r13.getFirst()
                java.lang.Number r0 = (java.lang.Number) r0
                r0.intValue()
                java.lang.Object r0 = r13.getSecond()
                java.lang.Boolean r0 = (java.lang.Boolean) r0
                boolean r1 = r0.booleanValue()
                kotlin.jvm.internal.Ref$BooleanRef r0 = r12.a
                boolean r0 = r0.element
                if (r0 != 0) goto L86
                if (r1 != 0) goto L86
                kotlinx.coroutines.CoroutineScope r6 = kotlinx.coroutines.CoroutineScopeKt.MainScope()
                r7 = 0
                com.bytedance.kmp.live.ug.livetab.skylight.tabs.SkylightTabsComponentKt$SkylightTabsComponent$1$1$2$1 r9 = new com.bytedance.kmp.live.ug.livetab.skylight.tabs.SkylightTabsComponentKt$SkylightTabsComponent$1$1$2$1
                com.bytedance.kmp.live.ug.livetab.skylight.tabs.SkylightTabsViewModel r2 = r12.b
                androidx.compose.foundation.lazy.LazyListState r1 = r12.c
                X.0EV9<java.util.ArrayList<com.bytedance.kmp.live.ug.livetab.skylight.tabs.model.KMPTabUIInfo>> r0 = r12.d
                r9.<init>(r2, r1, r0, r7)
                r10 = 3
                r8 = r7
                r11 = r7
                kotlinx.coroutines.BuildersKt.launch$default(r6, r7, r8, r9, r10, r11)
                com.bytedance.kmp.live.ug.livetab.skylight.tabs.SkylightTabsViewModel r1 = r12.b
                com.bytedance.kmp.live.ug.livetab.skylight.tabs.MultiTabScene r0 = com.bytedance.kmp.live.ug.livetab.skylight.tabs.MultiTabScene.REVISIT_MULTI_TAB
                r1.LJIIIIZZ(r0)
                com.bytedance.kmp.live.ug.livetab.skylight.tabs.SkylightTabsViewModel r0 = r12.b
                X.0Evn r0 = r0.LJI
                androidx.compose.foundation.lazy.LazyListState r2 = r0.LIZLLL
                androidx.compose.foundation.lazy.LazyListState r0 = r12.c
                int r1 = r0.LJI()
                androidx.compose.foundation.lazy.LazyListState r0 = r12.c
                int r0 = r0.LJII()
                r4.L$0 = r12
                r4.label = r5
                java.lang.Object r0 = r2.LJIIJ(r1, r0, r4)
                if (r0 != r3) goto L86
                return r3
            L86:
                r0 = r12
                goto L26
            L88:
                com.bytedance.kmp.live.ug.livetab.skylight.tabs.SkylightTabsComponentKt$SkylightTabsComponent$1$1$2$emit$1 r4 = new com.bytedance.kmp.live.ug.livetab.skylight.tabs.SkylightTabsComponentKt$SkylightTabsComponent$1$1$2$emit$1
                r4.<init>(r12, r14)
                goto L12
            L8e:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r1.<init>(r0)
                throw r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.kmp.live.ug.livetab.skylight.tabs.SkylightTabsComponentKt$SkylightTabsComponent$1$1.AnonymousClass2.emit(kotlin.Pair, kotlin.coroutines.Continuation):java.lang.Object");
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
            Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(C388910F6o.LJIIL(new ALambdaS839S0100000_8(this.$listState, 117)));
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(booleanRef, this.$viewModel, this.$listState, this.$tabList$delegate);
            this.label = 1;
            if (flowDistinctUntilChanged.collect(anonymousClass2, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
