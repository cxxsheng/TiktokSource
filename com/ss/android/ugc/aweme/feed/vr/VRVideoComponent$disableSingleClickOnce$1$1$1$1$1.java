package com.ss.android.ugc.aweme.feed.vr;

import X.C0LZ1;
import X.InterfaceC1659530tB6;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel;
import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableStateFlow;

@DebugMetadata(c = "com.ss.android.ugc.aweme.feed.vr.VRVideoComponent$disableSingleClickOnce$1$1$1$1$1", f = "VRVideoComponent.kt", i = {}, l = {131}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class VRVideoComponent$disableSingleClickOnce$1$1$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $aidNonNull;
    public final /* synthetic */ C0LZ1 $vrVideoViewModel;
    public int label;
    public final /* synthetic */ VRVideoComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VRVideoComponent$disableSingleClickOnce$1$1$1$1$1(VRVideoComponent vRVideoComponent, String str, C0LZ1 c0lz1, Continuation<? super VRVideoComponent$disableSingleClickOnce$1$1$1$1$1> continuation) {
        super(2, continuation);
        this.this$0 = vRVideoComponent;
        this.$aidNonNull = str;
        this.$vrVideoViewModel = c0lz1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new VRVideoComponent$disableSingleClickOnce$1$1$1$1$1(this.this$0, this.$aidNonNull, this.$vrVideoViewModel, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.feed.vr.VRVideoComponent$disableSingleClickOnce$1$1$1$1$1$1", f = "VRVideoComponent.kt", i = {}, l = {133}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.feed.vr.VRVideoComponent$disableSingleClickOnce$1$1$1$1$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ String $aidNonNull;
        public final /* synthetic */ C0LZ1 $vrVideoViewModel;
        public int label;
        public final /* synthetic */ VRVideoComponent this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str, VRVideoComponent vRVideoComponent, C0LZ1 c0lz1, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$aidNonNull = str;
            this.this$0 = vRVideoComponent;
            this.$vrVideoViewModel = c0lz1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$aidNonNull, this.this$0, this.$vrVideoViewModel, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String sourceId;
            C0LZ1 c0lz1;
            MutableStateFlow<Boolean> mutableStateFlow;
            FeedPlayerContext feedPlayerContext;
            IPlayerManager iPlayerManagerLJIIJ;
            ISimPlayer iSimPlayerLLIIJLIL;
            ISimPlayer.IVideoInfoProvider videoInfoProvider;
            SimVideoUrlModel simVideoUrlModelLJJIII;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                String str = this.$aidNonNull;
                InterfaceC1659530tB6 interfaceC1659530tB6 = this.this$0.a;
                if (interfaceC1659530tB6 != null && (feedPlayerContext = interfaceC1659530tB6.feedPlayerContext()) != null && (iPlayerManagerLJIIJ = feedPlayerContext.LJIIJ()) != null && (iSimPlayerLLIIJLIL = iPlayerManagerLJIIJ.LLIIJLIL()) != null && (videoInfoProvider = iSimPlayerLLIIJLIL.getVideoInfoProvider()) != null && (simVideoUrlModelLJJIII = videoInfoProvider.LJJIII()) != null) {
                    sourceId = simVideoUrlModelLJJIII.getSourceId();
                } else {
                    sourceId = null;
                }
                if (Intrinsics.areEqual(str, sourceId) && (c0lz1 = this.$vrVideoViewModel) != null && (mutableStateFlow = c0lz1.LIZJ) != null) {
                    final VRVideoComponent vRVideoComponent = this.this$0;
                    FlowCollector<? super Boolean> flowCollector = new FlowCollector() { // from class: X.0LRf
                        @Override // kotlinx.coroutines.flow.FlowCollector
                        public final Object emit(Object obj2, Continuation continuation) {
                            FeedPlayerContext feedPlayerContext2;
                            IPlayerManager iPlayerManagerLJIIJ2;
                            ISimPlayer iSimPlayerLLIIJLIL2;
                            boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                            InterfaceC1659530tB6 interfaceC1659530tB62 = vRVideoComponent.a;
                            if (interfaceC1659530tB62 != null && (feedPlayerContext2 = interfaceC1659530tB62.feedPlayerContext()) != null && (iPlayerManagerLJIIJ2 = feedPlayerContext2.LJIIJ()) != null && (iSimPlayerLLIIJLIL2 = iPlayerManagerLJIIJ2.LLIIJLIL()) != null) {
                                iSimPlayerLLIIJLIL2.execCommand(new C1282350jMk(!zBooleanValue));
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

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Lifecycle lifecycle;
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
            FragmentActivity fragmentActivityLJJLIIJ = this.this$0.LJJLIIJ();
            if (fragmentActivityLJJLIIJ != null && (lifecycle = fragmentActivityLJJLIIJ.getLifecycle()) != null) {
                Lifecycle.State state = Lifecycle.State.RESUMED;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$aidNonNull, this.this$0, this.$vrVideoViewModel, null);
                this.label = 1;
                if (RepeatOnLifecycleKt.LIZ(lifecycle, state, anonymousClass1, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        }
        return Unit.INSTANCE;
    }
}
