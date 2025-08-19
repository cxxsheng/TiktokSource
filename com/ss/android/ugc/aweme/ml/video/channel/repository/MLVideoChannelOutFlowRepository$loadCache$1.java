package com.ss.android.ugc.aweme.ml.video.channel.repository;

import X.C09I9;
import X.C1B3W;
import X.C20201113uI;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;

@DebugMetadata(c = "com.ss.android.ugc.aweme.ml.video.channel.repository.MLVideoChannelOutFlowRepository$loadCache$1", f = "MLVideoChannelOutFlowRepository.kt", i = {0}, l = {458, 461}, m = "invokeSuspend", n = {"requestItemList"}, s = {"L$0"})
/* loaded from: classes42.dex */
public final class MLVideoChannelOutFlowRepository$loadCache$1 extends SuspendLambda implements Function2<FlowCollector<? super C09I9<C1B3W>>, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ MLVideoChannelOutFlowRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MLVideoChannelOutFlowRepository$loadCache$1(MLVideoChannelOutFlowRepository mLVideoChannelOutFlowRepository, Continuation<? super MLVideoChannelOutFlowRepository$loadCache$1> continuation) {
        super(2, continuation);
        this.this$0 = mLVideoChannelOutFlowRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        MLVideoChannelOutFlowRepository$loadCache$1 mLVideoChannelOutFlowRepository$loadCache$1 = new MLVideoChannelOutFlowRepository$loadCache$1(this.this$0, continuation);
        mLVideoChannelOutFlowRepository$loadCache$1.L$0 = obj;
        return mLVideoChannelOutFlowRepository$loadCache$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(FlowCollector<? super C09I9<C1B3W>> flowCollector, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.ml.video.channel.repository.MLVideoChannelOutFlowRepository$loadCache$1$4", f = "MLVideoChannelOutFlowRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.ml.video.channel.repository.MLVideoChannelOutFlowRepository$loadCache$1$4, reason: invalid class name */
    /* loaded from: classes45.dex */
    public static final class AnonymousClass4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ ArrayList<C20201113uI> $requestItemList;
        public /* synthetic */ Object L$0;
        public int label;
        public final /* synthetic */ MLVideoChannelOutFlowRepository this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass4(MLVideoChannelOutFlowRepository mLVideoChannelOutFlowRepository, ArrayList<C20201113uI> arrayList, Continuation<? super AnonymousClass4> continuation) {
            super(2, continuation);
            this.this$0 = mLVideoChannelOutFlowRepository;
            this.$requestItemList = arrayList;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass4 anonymousClass4 = new AnonymousClass4(this.this$0, this.$requestItemList, continuation);
            anonymousClass4.L$0 = obj;
            return anonymousClass4;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                try {
                    this.this$0.LJ = BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new MLVideoChannelOutFlowRepository$loadCache$1$4$1$1(this.$requestItemList, null), 3, null);
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ml.vi.cha1.rep.MLVideoChannelOutFlowRepository$loadCache$1$4", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x02d4 A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r24) {
        /*
            Method dump skipped, instructions count: 744
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.ml.video.channel.repository.MLVideoChannelOutFlowRepository$loadCache$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
