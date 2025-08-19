package com.bytedance.locallife.aweme.groupon.container.impl.preload.activity_resource;

import X.C09I5;
import X.C976880bQ3;
import com.GlobalProxyLancet;
import java.util.concurrent.TimeUnit;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

@DebugMetadata(c = "com.bytedance.locallife.aweme.groupon.container.impl.preload.activity_resource.GrouponResourcePreloader$tryPreload$1$1", f = "GrouponResourcePreloader.kt", i = {}, l = {108, 111}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes17.dex */
public final class GrouponResourcePreloader$tryPreload$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ GrouponResourcePreloader $this_runCatching;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GrouponResourcePreloader$tryPreload$1$1(GrouponResourcePreloader grouponResourcePreloader, Continuation<? super GrouponResourcePreloader$tryPreload$1$1> continuation) {
        super(2, continuation);
        this.$this_runCatching = grouponResourcePreloader;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new GrouponResourcePreloader$tryPreload$1$1(this.$this_runCatching, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.bytedance.locallife.aweme.groupon.container.impl.preload.activity_resource.GrouponResourcePreloader$tryPreload$1$1$1", f = "GrouponResourcePreloader.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.bytedance.locallife.aweme.groupon.container.impl.preload.activity_resource.GrouponResourcePreloader$tryPreload$1$1$1, reason: invalid class name */
    /* loaded from: classes54.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ C976880bQ3 $res;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(C976880bQ3 c976880bQ3, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$res = c976880bQ3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$res, continuation);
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
                GrouponResourcePreloader.LJIIIZ(this.$res);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        C976880bQ3 c976880bQ3LJJLIIIJLJLI;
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
            GrouponResourcePreloader grouponResourcePreloader = this.$this_runCatching;
            this.label = 1;
            GrouponResourcePreloader grouponResourcePreloader2 = GrouponResourcePreloader.LIZ;
            long seconds = TimeUnit.MILLISECONDS.toSeconds(System.currentTimeMillis());
            grouponResourcePreloader.getClass();
            obj = BuildersKt.withContext(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), new GrouponResourcePreloader$fetchResource$2(seconds, null), this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        PreloadDataResponse preloadDataResponse = (PreloadDataResponse) com.bytedance.ies.ugc.aha.util.coroutines.ResultKt.LIZJ((C09I5) obj);
        if (preloadDataResponse != null && (c976880bQ3LJJLIIIJLJLI = preloadDataResponse.LJJLIIIJLJLI()) != null) {
            GrouponResourcePreloader grouponResourcePreloader3 = this.$this_runCatching;
            GrouponResourcePreloader grouponResourcePreloader4 = GrouponResourcePreloader.LIZ;
            grouponResourcePreloader3.getClass();
            GrouponResourcePreloader.LJI(c976880bQ3LJJLIIIJLJLI, false);
        } else {
            c976880bQ3LJJLIIIJLJLI = null;
        }
        MainCoroutineDispatcher main = Dispatchers.getMain();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(c976880bQ3LJJLIIIJLJLI, null);
        this.label = 2;
        if (BuildersKt.withContext(main, anonymousClass1, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }
}
