package com.ss.android.ugc.aweme.dislike;

import androidx.collection.RenamedLruCache;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes45.dex */
public final class DislikeHelper {
    public static final Keva LIZ = Keva.getRepo("feed_dislike");
    public static RenamedLruCache<String, Long> LIZIZ;

    static {
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.MainScope(), null, null, new AnonymousClass1(null), 3, null);
    }

    @JvmStatic
    public static final void LIZ(String uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        RenamedLruCache<String, Long> renamedLruCache = LIZIZ;
        if (renamedLruCache != null) {
            renamedLruCache.put(uid, Long.valueOf(System.currentTimeMillis()));
            LIZ.storeString("dislike_author", FormatExtensionKtKt.toJSONString(renamedLruCache));
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.dislike.DislikeHelper$1", f = "DislikeHelper.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_3}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.dislike.DislikeHelper$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(continuation);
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
                CoroutineDispatcher coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO();
                DislikeHelper$1$cache$1 dislikeHelper$1$cache$1 = new DislikeHelper$1$cache$1(null);
                this.label = 1;
                obj = BuildersKt.withContext(coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO, dislikeHelper$1$cache$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            RenamedLruCache<String, Long> renamedLruCache = (RenamedLruCache) obj;
            renamedLruCache.resize(50);
            Keva keva = DislikeHelper.LIZ;
            DislikeHelper.LIZIZ = renamedLruCache;
            return Unit.INSTANCE;
        }
    }
}
