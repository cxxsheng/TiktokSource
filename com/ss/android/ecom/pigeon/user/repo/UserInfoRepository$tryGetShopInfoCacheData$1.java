package com.ss.android.ecom.pigeon.user.repo;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ecom.pigeon.base.PigeonLogger;
import com.ss.android.ecom.pigeon.base.api.IOperationCallback;
import com.ss.android.ecom.pigeon.base.api.PigeonError;
import com.ss.android.ecom.pigeon.base.thread.PigeonDispatchers;
import com.ss.android.ecom.pigeon.user.dto.ShopInfo;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ecom.pigeon.user.repo.UserInfoRepository$tryGetShopInfoCacheData$1", f = "UserInfoRepository.kt", i = {}, l = {72, 77}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes19.dex */
public final class UserInfoRepository$tryGetShopInfoCacheData$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ IOperationCallback<Map<String, ShopInfo>> $callback;
    public final /* synthetic */ Map<String, List<String>> $extendMapArg;
    public final /* synthetic */ String $pigeonBizTypeArg;
    public int label;
    public final /* synthetic */ UserInfoRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public UserInfoRepository$tryGetShopInfoCacheData$1(Map<String, ? extends List<String>> map, UserInfoRepository userInfoRepository, String str, IOperationCallback<? super Map<String, ShopInfo>> iOperationCallback, Continuation<? super UserInfoRepository$tryGetShopInfoCacheData$1> continuation) {
        super(2, continuation);
        this.$extendMapArg = map;
        this.this$0 = userInfoRepository;
        this.$pigeonBizTypeArg = str;
        this.$callback = iOperationCallback;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new UserInfoRepository$tryGetShopInfoCacheData$1(this.$extendMapArg, this.this$0, this.$pigeonBizTypeArg, this.$callback, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ecom.pigeon.user.repo.UserInfoRepository$tryGetShopInfoCacheData$1$2", f = "UserInfoRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ecom.pigeon.user.repo.UserInfoRepository$tryGetShopInfoCacheData$1$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ IOperationCallback<Map<String, ShopInfo>> $callback;
        public final /* synthetic */ Map<String, ShopInfo> $returnValue;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass2(IOperationCallback<? super Map<String, ShopInfo>> iOperationCallback, Map<String, ShopInfo> map, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$callback = iOperationCallback;
            this.$returnValue = map;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$callback, this.$returnValue, continuation);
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
                PigeonLogger.LIZ("call success");
                this.$callback.onSuccess(this.$returnValue);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @DebugMetadata(c = "com.ss.android.ecom.pigeon.user.repo.UserInfoRepository$tryGetShopInfoCacheData$1$3", f = "UserInfoRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ecom.pigeon.user.repo.UserInfoRepository$tryGetShopInfoCacheData$1$3, reason: invalid class name */
    public static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ IOperationCallback<Map<String, ShopInfo>> $callback;
        public final /* synthetic */ Exception $e;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass3(IOperationCallback<? super Map<String, ShopInfo>> iOperationCallback, Exception exc, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$callback = iOperationCallback;
            this.$e = exc;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass3(this.$callback, this.$e, continuation);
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
                PigeonLogger.LIZ("call fail");
                IOperationCallback<Map<String, ShopInfo>> iOperationCallback = this.$callback;
                PigeonError.Companion companion = PigeonError.Companion;
                Exception exc = this.$e;
                companion.getClass();
                iOperationCallback.onFail(PigeonError.Companion.LIZIZ(exc));
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i != 0) {
                if (i == 1 || i == 2) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                Map<String, List<String>> map = this.$extendMapArg;
                UserInfoRepository userInfoRepository = this.this$0;
                String str = this.$pigeonBizTypeArg;
                for (Map.Entry<String, List<String>> entry : map.entrySet()) {
                    String key = entry.getKey();
                    for (String str2 : entry.getValue()) {
                        userInfoRepository.getClass();
                        String strLIZJ = UserInfoRepository.LIZJ(str, key, str2);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("try get cache key ");
                        sb.append(strLIZJ);
                        PigeonLogger.LIZ(StringBuilderCache.release(sb));
                        ShopInfo shopInfoLIZ = userInfoRepository.getShopInfoCache().LIZ(strLIZJ);
                        if (shopInfoLIZ != null) {
                            linkedHashMap.put(str2, shopInfoLIZ);
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(strLIZJ);
                            sb2.append(" data=");
                            sb2.append(shopInfoLIZ);
                            PigeonLogger.LIZ(StringBuilderCache.release(sb2));
                        }
                    }
                }
                CoroutineDispatcher main = PigeonDispatchers.INSTANCE.getMain();
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$callback, linkedHashMap, null);
                this.label = 1;
                if (BuildersKt.withContext(main, anonymousClass2, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.us.rep3.UserInfoRepository$tryGetShopInfoCacheData$1", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
            CoroutineDispatcher main2 = PigeonDispatchers.INSTANCE.getMain();
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.$callback, e, null);
            this.label = 2;
            if (BuildersKt.withContext(main2, anonymousClass3, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
