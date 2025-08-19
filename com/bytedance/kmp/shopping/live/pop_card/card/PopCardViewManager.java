package com.bytedance.kmp.shopping.live.pop_card.card;

import X.AbstractC384930EwK;
import X.C03WH;
import X.C0FG4;
import X.C0FG9;
import X.C0FGB;
import X.C0FGC;
import X.C384920EwJ;
import X.C384940EwL;
import X.C384980EwP;
import X.C389030F7a;
import androidx.core.view.MotionEventCompat;
import com.bytedance.kmp.shopping.live.api.pop_card.model.CardScene;
import com.bytedance.kmp.shopping.live.room.LiveRoomInfo;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.KotlinNothingValueException;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.StateFlow;

/* loaded from: classes54.dex */
public final class PopCardViewManager {
    public final LiveRoomInfo LIZ;
    public final CoroutineScope LIZIZ;
    public final PopCardViewModel LIZJ;
    public Job LIZLLL;
    public Job LJ;
    public C0FG4 LJFF;

    @DebugMetadata(c = "com.bytedance.kmp.shopping.live.pop_card.card.PopCardViewManager$1", f = "PopCardViewManager.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_4}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.bytedance.kmp.shopping.live.pop_card.card.PopCardViewManager$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PopCardViewManager.this.new AnonymousClass1(continuation);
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
                PopCardViewManager popCardViewManager = PopCardViewManager.this;
                StateFlow<C0FG4> stateFlow = popCardViewManager.LIZJ.LIZLLL;
                C0FG9 c0fg9 = new C0FG9(popCardViewManager);
                this.label = 1;
                if (stateFlow.collect(c0fg9, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            throw new KotlinNothingValueException();
        }

        /* JADX WARN: Removed duplicated region for block: B:40:0x007d  */
        /* JADX WARN: Removed duplicated region for block: B:69:0x012d  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static final java.lang.Object invokeSuspend$handleStateChange(com.bytedance.kmp.shopping.live.pop_card.card.PopCardViewManager r14, X.C0FG4 r15, kotlin.coroutines.Continuation r16) {
            /*
                Method dump skipped, instructions count: 350
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.kmp.shopping.live.pop_card.card.PopCardViewManager.AnonymousClass1.invokeSuspend$handleStateChange(com.bytedance.kmp.shopping.live.pop_card.card.PopCardViewManager, X.0FG4, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    @DebugMetadata(c = "com.bytedance.kmp.shopping.live.pop_card.card.PopCardViewManager$2", f = "PopCardViewManager.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_5}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.bytedance.kmp.shopping.live.pop_card.card.PopCardViewManager$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PopCardViewManager.this.new AnonymousClass2(continuation);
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
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                PopCardViewManager popCardViewManager = PopCardViewManager.this;
                SharedFlow sharedFlow = popCardViewManager.LIZJ.LJFF;
                C384980EwP c384980EwP = new C384980EwP(popCardViewManager);
                this.label = 1;
                if (sharedFlow.collect(c384980EwP, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }

        public static final Object invokeSuspend$handleEffect(PopCardViewManager popCardViewManager, AbstractC384930EwK abstractC384930EwK, Continuation continuation) {
            popCardViewManager.getClass();
            if (!(abstractC384930EwK instanceof C384920EwJ)) {
                if (!(abstractC384930EwK instanceof C384940EwL)) {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                BuildersKt__Builders_commonKt.launch$default(popCardViewManager.LIZIZ, null, null, new PopCardViewManager$handleEffect$1(abstractC384930EwK, null), 3, null);
            }
            return Unit.INSTANCE;
        }
    }

    public final void LIZ(C0FGB c0fgb) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("real show ");
        sb.append(c0fgb.LIZ);
        C389030F7a.LIZ(StringBuilderCache.release(sb), null);
        this.LIZLLL = BuildersKt__Builders_commonKt.launch$default(this.LIZIZ, null, CoroutineStart.UNDISPATCHED, new PopCardViewManager$createAndShowNewCard$1(c0fgb, this, null), 1, null);
    }

    public PopCardViewManager(LiveRoomInfo liveRoomInfo) {
        Intrinsics.checkNotNullParameter(liveRoomInfo, "liveRoomInfo");
        this.LIZ = liveRoomInfo;
        CoroutineScope CoroutineScope = CoroutineScopeKt.CoroutineScope(Dispatchers.getMain());
        this.LIZIZ = CoroutineScope;
        PopCardViewModel popCardViewModel = new PopCardViewModel(CoroutineScope, liveRoomInfo);
        this.LIZJ = popCardViewModel;
        BuildersKt__Builders_commonKt.launch$default(CoroutineScope, Dispatchers.getMain().getImmediate(), null, new AnonymousClass1(null), 2, null);
        BuildersKt__Builders_commonKt.launch$default(CoroutineScope, null, null, new AnonymousClass2(null), 3, null);
        popCardViewModel.LJIIIZ.LIZIZ();
    }

    public final void LIZIZ(String str, boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("real hide ");
        sb.append(str);
        CardScene cardScene = null;
        C389030F7a.LIZ(StringBuilderCache.release(sb), null);
        C0FGC c0fgc = C0FGC.LIZIZ;
        Pair[] pairArr = new Pair[4];
        boolean z2 = false;
        pairArr[0] = TuplesKt.to("room_id", this.LIZ.LIZ);
        pairArr[1] = TuplesKt.to("room_unique_key", this.LIZ.LIZIZ);
        C0FGB c0fgb = this.LIZJ.LIZLLL.getValue().LIZ;
        if (c0fgb != null) {
            cardScene = c0fgb.LJ;
        }
        if (cardScene == CardScene.ENTER_ROOM) {
            z2 = true;
        }
        pairArr[2] = TuplesKt.to("enter_room", String.valueOf(z2));
        pairArr[3] = TuplesKt.to("auto_hide", String.valueOf(z));
        c0fgc.LJJIIZ(str, C03WH.LIZ(MapsKt__MapsKt.mapOf(pairArr)));
    }
}
