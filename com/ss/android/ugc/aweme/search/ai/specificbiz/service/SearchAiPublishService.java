package com.ss.android.ugc.aweme.search.ai.specificbiz.service;

import X.C01YI;
import X.C384010Euq;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.search.ai.specificbiz.api.SearchAiApi;
import com.ss.android.ugc.aweme.services.composer.AiPublishCoverInfo;
import com.ss.android.ugc.aweme.services.composer.GetCoverInfoCallBack;
import com.ss.android.ugc.aweme.services.composer.ISearchAiPublishService;
import java.util.concurrent.CancellationException;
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
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* loaded from: classes54.dex */
public final class SearchAiPublishService implements ISearchAiPublishService {
    public static volatile SearchAiPublishService LIZIZ;
    public Job LIZ;

    public static SearchAiPublishService LIZ() {
        if (LIZIZ == null) {
            synchronized (SearchAiPublishService.class) {
                if (LIZIZ == null) {
                    LIZIZ = new SearchAiPublishService();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.ISearchAiPublishService
    public final void cancelFetchCoverInfo() {
        Job job = this.LIZ;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.LIZ = null;
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.search.ai.specificbiz.service.SearchAiPublishService$fetchCoverInfo$1", f = "SearchAiPublishService.kt", i = {}, l = {MotionEventCompat.AXIS_TILT, 26, MotionEventCompat.AXIS_GENERIC_7}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.search.ai.specificbiz.service.SearchAiPublishService$fetchCoverInfo$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ GetCoverInfoCallBack $callBack;
        public final /* synthetic */ String $preId;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str, GetCoverInfoCallBack getCoverInfoCallBack, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$preId = str;
            this.$callBack = getCoverInfoCallBack;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$preId, this.$callBack, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @DebugMetadata(c = "com.ss.android.ugc.aweme.search.ai.specificbiz.service.SearchAiPublishService$fetchCoverInfo$1$2", f = "SearchAiPublishService.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.ss.android.ugc.aweme.search.ai.specificbiz.service.SearchAiPublishService$fetchCoverInfo$1$2, reason: invalid class name */
        public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            public final /* synthetic */ GetCoverInfoCallBack $callBack;
            public final /* synthetic */ Exception $e;
            public int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(GetCoverInfoCallBack getCoverInfoCallBack, Exception exc, Continuation<? super AnonymousClass2> continuation) {
                super(2, continuation);
                this.$callBack = getCoverInfoCallBack;
                this.$e = exc;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass2(this.$callBack, this.$e, continuation);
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
                    this.$callBack.onError(this.$e);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        @DebugMetadata(c = "com.ss.android.ugc.aweme.search.ai.specificbiz.service.SearchAiPublishService$fetchCoverInfo$1$1", f = "SearchAiPublishService.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.ss.android.ugc.aweme.search.ai.specificbiz.service.SearchAiPublishService$fetchCoverInfo$1$1, reason: invalid class name and collision with other inner class name */
        public static final class C03531 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            public final /* synthetic */ GetCoverInfoCallBack $callBack;
            public final /* synthetic */ C01YI $response;
            public int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C03531(C01YI c01yi, GetCoverInfoCallBack getCoverInfoCallBack, Continuation<? super C03531> continuation) {
                super(2, continuation);
                this.$response = c01yi;
                this.$callBack = getCoverInfoCallBack;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C03531(this.$response, this.$callBack, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                String strLIZIZ;
                Float fLIZJ;
                String strLJI;
                String strLIZLLL;
                String strLIZ;
                String strLJFF;
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    C384010Euq c384010EuqLIZ = this.$response.LIZ();
                    String strLJ = null;
                    if (c384010EuqLIZ != null) {
                        strLIZIZ = c384010EuqLIZ.LIZIZ();
                    } else {
                        strLIZIZ = null;
                    }
                    C384010Euq c384010EuqLIZ2 = this.$response.LIZ();
                    if (c384010EuqLIZ2 != null) {
                        fLIZJ = c384010EuqLIZ2.LIZJ();
                    } else {
                        fLIZJ = null;
                    }
                    C384010Euq c384010EuqLIZ3 = this.$response.LIZ();
                    if (c384010EuqLIZ3 != null) {
                        strLJI = c384010EuqLIZ3.LJI();
                    } else {
                        strLJI = null;
                    }
                    C384010Euq c384010EuqLIZ4 = this.$response.LIZ();
                    if (c384010EuqLIZ4 != null) {
                        strLIZLLL = c384010EuqLIZ4.LIZLLL();
                    } else {
                        strLIZLLL = null;
                    }
                    C384010Euq c384010EuqLIZ5 = this.$response.LIZ();
                    if (c384010EuqLIZ5 != null) {
                        strLIZ = c384010EuqLIZ5.LIZ();
                    } else {
                        strLIZ = null;
                    }
                    C384010Euq c384010EuqLIZ6 = this.$response.LIZ();
                    if (c384010EuqLIZ6 != null) {
                        strLJFF = c384010EuqLIZ6.LJFF();
                    } else {
                        strLJFF = null;
                    }
                    C384010Euq c384010EuqLIZ7 = this.$response.LIZ();
                    if (c384010EuqLIZ7 != null) {
                        strLJ = c384010EuqLIZ7.LJ();
                    }
                    this.$callBack.onSuccess(new AiPublishCoverInfo(strLIZIZ, fLIZJ, strLJI, strLIZLLL, strLIZ, strLJFF, strLJ));
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.specificbiz.se.SearchAiPublishService$fetchCoverInfo$1", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
                MainCoroutineDispatcher main = Dispatchers.getMain();
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$callBack, e, null);
                this.label = 3;
                if (BuildersKt.withContext(main, anonymousClass2, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            if (i != 0) {
                if (i != 1) {
                    if (i == 2 || i == 3) {
                        ResultKt.throwOnFailure(obj);
                        return Unit.INSTANCE;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                SearchAiApi.RealApi realApiLIZ = SearchAiApi.LIZ();
                String str = this.$preId;
                this.label = 1;
                obj = realApiLIZ.geAyncShareInfo(str, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            MainCoroutineDispatcher main2 = Dispatchers.getMain();
            C03531 c03531 = new C03531((C01YI) obj, this.$callBack, null);
            this.label = 2;
            if (BuildersKt.withContext(main2, c03531, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }
    }

    @Override // com.ss.android.ugc.aweme.services.composer.ISearchAiPublishService
    public final void fetchCoverInfo(String preId, GetCoverInfoCallBack callBack) {
        Intrinsics.checkNotNullParameter(preId, "preId");
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        this.LIZ = BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new AnonymousClass1(preId, callBack, null), 3, null);
    }
}
