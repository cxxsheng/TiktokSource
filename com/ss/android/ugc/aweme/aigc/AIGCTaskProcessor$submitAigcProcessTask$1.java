package com.ss.android.ugc.aweme.aigc;

import X.C0GF6;
import X.C0GFI;
import X.C0GYC;
import X.C1G59;
import X.C2268221DjV;
import X.C416620GFd;
import X.C676260QXt;
import X.C677850Qbc;
import X.C765500Tth;
import android.content.Context;
import com.bytedance.common.utility.NetworkUtils;
import com.ss.android.ugc.aweme.aigc.error.UploadTaskException;
import com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCEffectConfig;
import com.ss.android.ugc.aweme.aigc.net.AIGCPreUploader;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcRequestMeta;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.SceneParam;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.port.in.common.AigcRequestOptions;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcMedia;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import java.util.List;
import kotlin.Lazy;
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
import org.json.JSONObject;

@DebugMetadata(c = "com.ss.android.ugc.aweme.aigc.AIGCTaskProcessor$submitAigcProcessTask$1", f = "AIGCTaskProcessor.kt", i = {}, l = {102}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class AIGCTaskProcessor$submitAigcProcessTask$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ AigcRequestMeta $aigcRequestMeta;
    public final /* synthetic */ AigcRequestOptions $aigcRequestOptions;
    public final /* synthetic */ Long $aigcSyncTimeout;
    public final /* synthetic */ C0GF6 $callback;
    public final /* synthetic */ Context $context;
    public final /* synthetic */ String $creationId;
    public final /* synthetic */ String $downloadDir;
    public final /* synthetic */ C416620GFd $effectInfo;
    public final /* synthetic */ JSONObject $effectParams;
    public final /* synthetic */ boolean $enableFileNamePrefix;
    public final /* synthetic */ boolean $forceDisableUnifyLoading;
    public final /* synthetic */ SceneParam $forceProcessSceneParam;
    public final /* synthetic */ Long $fullProcessTimeOut;
    public final /* synthetic */ boolean $isAsync;
    public final /* synthetic */ List<AigcMedia> $medias;
    public final /* synthetic */ Boolean $needClientReview;
    public final /* synthetic */ Boolean $needGenerateSticker;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AIGCTaskProcessor$submitAigcProcessTask$1(C416620GFd c416620GFd, JSONObject jSONObject, Boolean bool, AigcRequestOptions aigcRequestOptions, String str, List<AigcMedia> list, Boolean bool2, boolean z, String str2, Long l, Long l2, SceneParam sceneParam, boolean z2, AigcRequestMeta aigcRequestMeta, boolean z3, C0GF6 c0gf6, Context context, Continuation<? super AIGCTaskProcessor$submitAigcProcessTask$1> continuation) {
        super(2, continuation);
        this.$effectInfo = c416620GFd;
        this.$effectParams = jSONObject;
        this.$needGenerateSticker = bool;
        this.$aigcRequestOptions = aigcRequestOptions;
        this.$creationId = str;
        this.$medias = list;
        this.$needClientReview = bool2;
        this.$isAsync = z;
        this.$downloadDir = str2;
        this.$aigcSyncTimeout = l;
        this.$fullProcessTimeOut = l2;
        this.$forceProcessSceneParam = sceneParam;
        this.$forceDisableUnifyLoading = z2;
        this.$aigcRequestMeta = aigcRequestMeta;
        this.$enableFileNamePrefix = z3;
        this.$callback = c0gf6;
        this.$context = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AIGCTaskProcessor$submitAigcProcessTask$1(this.$effectInfo, this.$effectParams, this.$needGenerateSticker, this.$aigcRequestOptions, this.$creationId, this.$medias, this.$needClientReview, this.$isAsync, this.$downloadDir, this.$aigcSyncTimeout, this.$fullProcessTimeOut, this.$forceProcessSceneParam, this.$forceDisableUnifyLoading, this.$aigcRequestMeta, this.$enableFileNamePrefix, this.$callback, this.$context, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.aigc.AIGCTaskProcessor$submitAigcProcessTask$1$1", f = "AIGCTaskProcessor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.aigc.AIGCTaskProcessor$submitAigcProcessTask$1$1, reason: invalid class name */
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
        String str;
        boolean zLJIILJJIL;
        String str2;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        boolean z = true;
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
                Lazy lazy = AIGCTaskProcessor.LIZ;
                String strLIZ = AIGCTaskProcessor.LIZ(this.$effectInfo, this.$effectParams, this.$needGenerateSticker);
                AigcRequestOptions aigcRequestOptions = this.$aigcRequestOptions;
                if (aigcRequestOptions == null) {
                    aigcRequestOptions = new AigcRequestOptions();
                }
                if (AIGCPreUploader.LJ() && (str2 = this.$creationId) != null) {
                    aigcRequestOptions.LIZ = new C0GYC(str2);
                }
                C0GFI c0gfiLIZ = C2268221DjV.LIZ().LJJJI().LIZ();
                C416620GFd c416620GFd = this.$effectInfo;
                String str3 = c416620GFd.LIZIZ;
                String str4 = c416620GFd.LIZJ;
                if (str4 == null) {
                    str = "";
                } else {
                    str = str4;
                }
                String str5 = c416620GFd.LJ;
                List<LocalAigcResource> listLIZIZ = AIGCTaskProcessor.LIZIZ(this.$medias);
                Boolean bool = this.$needClientReview;
                if (bool != null) {
                    zLJIILJJIL = bool.booleanValue();
                } else {
                    UnifyAIGCEffectConfig unifyAIGCEffectConfig = UnifyAIGCEffectConfig.LIZ;
                    zLJIILJJIL = UnifyAIGCEffectConfig.LJIILJJIL(this.$effectInfo.LIZIZ);
                }
                if (!zLJIILJJIL || this.$isAsync) {
                    z = false;
                }
                c0gfiLIZ.LIZ(this.$downloadDir, str3, str, str4, str5, Boxing.boxBoolean(this.$isAsync), this.$needGenerateSticker, strLIZ, listLIZIZ, null, Boxing.boxBoolean(z), this.$aigcSyncTimeout, this.$fullProcessTimeOut, this.$forceProcessSceneParam, this.$forceDisableUnifyLoading, this.$aigcRequestMeta, this.$enableFileNamePrefix, null, this.$callback, null, aigcRequestOptions);
                C1G59.LJIILIIL(aigcCore, "aigc_unify: submitAigcProcessTask end");
                return Unit.INSTANCE;
            }
        }
        return Unit.INSTANCE;
    }
}
