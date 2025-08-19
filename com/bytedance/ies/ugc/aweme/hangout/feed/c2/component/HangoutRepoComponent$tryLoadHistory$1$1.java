package com.bytedance.ies.ugc.aweme.hangout.feed.c2.component;

import X.C105Y;
import X.C14L6;
import X.C14L9;
import X.C20292414Ln;
import X.C20293114Lu;
import com.bytedance.ies.ugc.aweme.hangout.cache.HangoutFeedHistoryManager;
import com.bytedance.ies.ugc.aweme.hangout.feed.api.HangoutFeedRequestParam;
import com.bytedance.ies.ugc.aweme.hangout.feed.bean.HangoutFeedListResponse;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.ArrayList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.hangout.feed.c2.component.HangoutRepoComponent$tryLoadHistory$1$1", f = "HangoutRepoComponent.kt", i = {}, l = {72, 74}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes36.dex */
public final class HangoutRepoComponent$tryLoadHistory$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ HangoutFeedRequestParam $requestParam;
    public final /* synthetic */ C20292414Ln $this_run;
    public int label;
    public final /* synthetic */ HangoutRepoComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HangoutRepoComponent$tryLoadHistory$1$1(HangoutFeedRequestParam hangoutFeedRequestParam, C20292414Ln c20292414Ln, HangoutRepoComponent hangoutRepoComponent, Continuation<? super HangoutRepoComponent$tryLoadHistory$1$1> continuation) {
        super(2, continuation);
        this.$requestParam = hangoutFeedRequestParam;
        this.$this_run = c20292414Ln;
        this.this$0 = hangoutRepoComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new HangoutRepoComponent$tryLoadHistory$1$1(this.$requestParam, this.$this_run, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objLIZIZ = obj;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    ResultKt.throwOnFailure(objLIZIZ);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objLIZIZ);
        } else {
            ResultKt.throwOnFailure(objLIZIZ);
            this.$requestParam.updateRequestStartTime();
            C14L9 c14l9LIZIZ = C14L6.LIZIZ();
            if (c14l9LIZIZ != null) {
                c14l9LIZIZ.LJI(this.$requestParam);
            }
            HangoutFeedHistoryManager hangoutFeedHistoryManager = HangoutFeedHistoryManager.LIZ;
            HangoutFeedRequestParam hangoutFeedRequestParam = this.$requestParam;
            this.label = 1;
            objLIZIZ = hangoutFeedHistoryManager.LIZIZ(hangoutFeedRequestParam, this);
            if (objLIZIZ == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        this.$requestParam.updateRequestEndTime();
        MainCoroutineDispatcher main = Dispatchers.getMain();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$requestParam, (HangoutFeedListResponse) objLIZIZ, this.$this_run, this.this$0, null);
        this.label = 2;
        if (BuildersKt.withContext(main, anonymousClass1, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }

    @DebugMetadata(c = "com.bytedance.ies.ugc.aweme.hangout.feed.c2.component.HangoutRepoComponent$tryLoadHistory$1$1$1", f = "HangoutRepoComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.bytedance.ies.ugc.aweme.hangout.feed.c2.component.HangoutRepoComponent$tryLoadHistory$1$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ HangoutFeedRequestParam $requestParam;
        public final /* synthetic */ HangoutFeedListResponse $response;
        public final /* synthetic */ C20292414Ln $this_run;
        public /* synthetic */ Object L$0;
        public int label;
        public final /* synthetic */ HangoutRepoComponent this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(HangoutFeedRequestParam hangoutFeedRequestParam, HangoutFeedListResponse hangoutFeedListResponse, C20292414Ln c20292414Ln, HangoutRepoComponent hangoutRepoComponent, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$requestParam = hangoutFeedRequestParam;
            this.$response = hangoutFeedListResponse;
            this.$this_run = c20292414Ln;
            this.this$0 = hangoutRepoComponent;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$requestParam, this.$response, this.$this_run, this.this$0, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            List<Aweme> arrayList;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                Object obj2 = this.L$0;
                C14L9 c14l9LIZIZ = C14L6.LIZIZ();
                if (c14l9LIZIZ != null) {
                    c14l9LIZIZ.LIZJ(this.$requestParam, this.$response);
                }
                if ((!((ArrayList) this.$this_run.nl1()).isEmpty()) && !Intrinsics.areEqual(((ArrayList) this.$this_run.nl1()).get(0), ((C20293114Lu) this.this$0.b.getValue()).h)) {
                    return Unit.INSTANCE;
                }
                HangoutFeedListResponse hangoutFeedListResponse = this.$response;
                if (hangoutFeedListResponse == null || (arrayList = hangoutFeedListResponse.getFeedList()) == null) {
                    arrayList = new ArrayList<>();
                }
                Aweme aweme = ((C20293114Lu) this.this$0.b.getValue()).h;
                if (arrayList.isEmpty()) {
                    if (aweme == null) {
                        return Unit.INSTANCE;
                    }
                } else {
                    if (aweme != null) {
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("initData : ");
                    sb.append(arrayList);
                    C105Y.LIZ(obj2, StringBuilderCache.release(sb));
                    this.$this_run.pl1(arrayList, true, false);
                    return Unit.INSTANCE;
                }
                if (!arrayList.contains(aweme)) {
                    arrayList.add(0, aweme);
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("initData : ");
                sb2.append(arrayList);
                C105Y.LIZ(obj2, StringBuilderCache.release(sb2));
                this.$this_run.pl1(arrayList, true, false);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
