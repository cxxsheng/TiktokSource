package com.ss.android.ugc.aweme.aigc;

import X.C0GF6;
import X.C1G59;
import X.C2268221DjV;
import X.C676260QXt;
import X.C677850Qbc;
import X.C765500Tth;
import android.content.Context;
import com.bytedance.common.utility.NetworkUtils;
import com.ss.android.ugc.aweme.aigc.error.UploadTaskException;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcProcessResponse;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

@DebugMetadata(c = "com.ss.android.ugc.aweme.aigc.AIGCTaskProcessor$dealUnifyServerResponse$1", f = "AIGCTaskProcessor.kt", i = {}, l = {162}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class AIGCTaskProcessor$dealUnifyServerResponse$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $aigcType;
    public final /* synthetic */ C0GF6 $callback;
    public final /* synthetic */ Context $context;
    public final /* synthetic */ String $downloadDir;
    public final /* synthetic */ String $effectMd5;
    public final /* synthetic */ boolean $isAsync;
    public final /* synthetic */ Map<String, Object> $mobMap;
    public final /* synthetic */ boolean $needClientReview;
    public final /* synthetic */ boolean $onlyClientReview;
    public final /* synthetic */ AigcProcessResponse $serverResponse;
    public final /* synthetic */ String $taskId;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AIGCTaskProcessor$dealUnifyServerResponse$1(String str, String str2, String str3, boolean z, boolean z2, AigcProcessResponse aigcProcessResponse, String str4, boolean z3, Map<String, ? extends Object> map, C0GF6 c0gf6, Context context, Continuation<? super AIGCTaskProcessor$dealUnifyServerResponse$1> continuation) {
        super(2, continuation);
        this.$taskId = str;
        this.$downloadDir = str2;
        this.$effectMd5 = str3;
        this.$needClientReview = z;
        this.$onlyClientReview = z2;
        this.$serverResponse = aigcProcessResponse;
        this.$aigcType = str4;
        this.$isAsync = z3;
        this.$mobMap = map;
        this.$callback = c0gf6;
        this.$context = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AIGCTaskProcessor$dealUnifyServerResponse$1(this.$taskId, this.$downloadDir, this.$effectMd5, this.$needClientReview, this.$onlyClientReview, this.$serverResponse, this.$aigcType, this.$isAsync, this.$mobMap, this.$callback, this.$context, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.aigc.AIGCTaskProcessor$dealUnifyServerResponse$1$1", f = "AIGCTaskProcessor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.aigc.AIGCTaskProcessor$dealUnifyServerResponse$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ C0GF6 $callback;
        public final /* synthetic */ Context $context;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Context context, C0GF6 c0gf6, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$context = context;
            this.$callback = c0gf6;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$context, this.$callback, continuation);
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
                Context context = this.$context;
                C677850Qbc c677850Qbc = new C677850Qbc();
                c677850Qbc.LIZ.LIZ = "网络异常，请稍后重试";
                c677850Qbc.LIZ.LIZJ = new C676260QXt(17, 0.0d, 6);
                CreativeStyleToastFactory.LIZ(context, c677850Qbc).show();
                this.$callback.LIZLLL(-1, null, UploadTaskException.NetError.INSTANCE);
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
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            if (!NetworkUtils.isNetworkAvailable(C765500Tth.LIZIZ())) {
                MainCoroutineDispatcher main = Dispatchers.getMain();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$context, this.$callback, null);
                this.label = 1;
                if (BuildersKt.withContext(main, anonymousClass1, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                ToolsLogBusiness.AigcCore aigcCore = ToolsLogBusiness.AigcCore.INSTANCE;
                C1G59.LJIILIIL(aigcCore, "aigc_unify: submitAigcProcessTask start");
                C2268221DjV.LIZ().LJJJI().LIZ().LJ(this.$taskId, this.$downloadDir, this.$effectMd5, Boxing.boxBoolean(this.$needClientReview), Boxing.boxBoolean(this.$onlyClientReview), this.$serverResponse, this.$aigcType, Boxing.boxBoolean(this.$isAsync), null, this.$mobMap, this.$callback);
                C1G59.LJIILIIL(aigcCore, "aigc_unify: submitAigcProcessTask end");
                return Unit.INSTANCE;
            }
        }
        return Unit.INSTANCE;
    }
}
