package com.ss.android.ugc.aweme.ad.feed.localpromote;

import X.C0EYD;
import X.C0EYE;
import X.C0EYF;
import X.C372500EcH;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;

@DebugMetadata(c = "com.ss.android.ugc.aweme.ad.feed.localpromote.LocalPromoteApiHelper$getLocalAdsUrlFlow$2", f = "LocalPromoteApiHelper.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_16, 58}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class LocalPromoteApiHelper$getLocalAdsUrlFlow$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Function1<String, Object> $callback;
    public final /* synthetic */ String $createUserId;
    public final /* synthetic */ String $itemId;
    public final /* synthetic */ String $roomId;
    public final /* synthetic */ String $type;
    public int label;
    public final /* synthetic */ C372500EcH this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public LocalPromoteApiHelper$getLocalAdsUrlFlow$2(C372500EcH c372500EcH, String str, String str2, String str3, String str4, Function1<? super String, ? extends Object> function1, Continuation<? super LocalPromoteApiHelper$getLocalAdsUrlFlow$2> continuation) {
        super(2, continuation);
        this.this$0 = c372500EcH;
        this.$itemId = str;
        this.$createUserId = str2;
        this.$roomId = str3;
        this.$type = str4;
        this.$callback = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LocalPromoteApiHelper$getLocalAdsUrlFlow$2(this.this$0, this.$itemId, this.$createUserId, this.$roomId, this.$type, this.$callback, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.ad.feed.localpromote.LocalPromoteApiHelper$getLocalAdsUrlFlow$2$2", f = "LocalPromoteApiHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.ad.feed.localpromote.LocalPromoteApiHelper$getLocalAdsUrlFlow$2$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<C0EYE, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Function1<String, Object> $callback;
        public /* synthetic */ Object L$0;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass2(Function1<? super String, ? extends Object> function1, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$callback = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$callback, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(C0EYE c0eye, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(c0eye, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                C0EYE c0eye = (C0EYE) this.L$0;
                if (c0eye instanceof C0EYD) {
                    this.$callback.invoke(((C0EYD) c0eye).LIZ);
                } else if (c0eye instanceof C0EYF) {
                    this.$callback.invoke("");
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            CoroutineDispatcher coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$itemId, this.$createUserId, this.$roomId, this.$type, this.this$0, null);
            this.label = 1;
            if (BuildersKt.withContext(coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO, anonymousClass1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        MutableStateFlow<C0EYE> mutableStateFlow = this.this$0.LIZIZ;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$callback, null);
        this.label = 2;
        if (FlowKt.collectLatest(mutableStateFlow, anonymousClass2, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.ad.feed.localpromote.LocalPromoteApiHelper$getLocalAdsUrlFlow$2$1", f = "LocalPromoteApiHelper.kt", i = {}, l = {50}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.ad.feed.localpromote.LocalPromoteApiHelper$getLocalAdsUrlFlow$2$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ String $createUserId;
        public final /* synthetic */ String $itemId;
        public final /* synthetic */ String $roomId;
        public final /* synthetic */ String $type;
        public int label;
        public final /* synthetic */ C372500EcH this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str, String str2, String str3, String str4, C372500EcH c372500EcH, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$itemId = str;
            this.$createUserId = str2;
            this.$roomId = str3;
            this.$type = str4;
            this.this$0 = c372500EcH;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$itemId, this.$createUserId, this.$roomId, this.$type, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:35:0x00bd  */
        /* JADX WARN: Removed duplicated region for block: B:44:0x00dc  */
        /* JADX WARN: Removed duplicated region for block: B:45:0x00df  */
        /* JADX WARN: Type inference failed for: r8v0, types: [X.01fU] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r16) {
            /*
                Method dump skipped, instructions count: 242
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.ad.feed.localpromote.LocalPromoteApiHelper$getLocalAdsUrlFlow$2.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }
}
