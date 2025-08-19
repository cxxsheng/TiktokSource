package com.ss.android.ugc.aweme.aigc;

import X.AbstractC417120GHb;
import X.C0GF6;
import X.C0GFO;
import X.C0GHQ;
import X.C0GI7;
import X.C1G59;
import X.C2268221DjV;
import X.C418540GMn;
import X.C676260QXt;
import X.C677850Qbc;
import X.C765500Tth;
import android.content.Context;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.aigc.error.UploadTaskException;
import com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCEffectConfig;
import com.ss.android.ugc.aweme.aigc.model.AIGCUnifyLocalRequestParams;
import com.ss.android.ugc.aweme.aigc.model.AigcLocalRefImageResource;
import com.ss.android.ugc.aweme.aigc.model.AigcRefImageResource;
import com.ss.android.ugc.aweme.aigc.model.AigcRemoteRefImageResource;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcRequestMeta;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcResource;
import com.ss.android.ugc.aweme.draft.repository.DraftResourceType;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcMedia;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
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
import kotlin.jvm.internal.ALambdaS946S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;
import org.json.JSONException;

@DebugMetadata(c = "com.ss.android.ugc.aweme.aigc.AIGCTaskProcessor$submitAigcUgcFusionProcessTask$1", f = "AIGCTaskProcessor.kt", i = {}, l = {364}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class AIGCTaskProcessor$submitAigcUgcFusionProcessTask$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ AigcRequestMeta $aigcRequestMeta;
    public final /* synthetic */ C0GF6 $callback;
    public final /* synthetic */ Context $context;
    public final /* synthetic */ String $creationId;
    public final /* synthetic */ String $deviceScore;
    public final /* synthetic */ Boolean $isSyncGenerate;
    public final /* synthetic */ String $loraModelId;
    public final /* synthetic */ List<AigcMedia> $medias;
    public final /* synthetic */ Boolean $needGenerateSticker;
    public final /* synthetic */ List<AigcRefImageResource> $refImageResources;
    public final /* synthetic */ AIGCUnifyLocalRequestParams $reqParams;
    public final /* synthetic */ String $stickerId;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AIGCTaskProcessor$submitAigcUgcFusionProcessTask$1(AIGCUnifyLocalRequestParams aIGCUnifyLocalRequestParams, Boolean bool, String str, String str2, List<AigcMedia> list, List<AigcRefImageResource> list2, String str3, Boolean bool2, String str4, AigcRequestMeta aigcRequestMeta, C0GF6 c0gf6, Context context, Continuation<? super AIGCTaskProcessor$submitAigcUgcFusionProcessTask$1> continuation) {
        super(2, continuation);
        this.$reqParams = aIGCUnifyLocalRequestParams;
        this.$needGenerateSticker = bool;
        this.$deviceScore = str;
        this.$loraModelId = str2;
        this.$medias = list;
        this.$refImageResources = list2;
        this.$creationId = str3;
        this.$isSyncGenerate = bool2;
        this.$stickerId = str4;
        this.$aigcRequestMeta = aigcRequestMeta;
        this.$callback = c0gf6;
        this.$context = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AIGCTaskProcessor$submitAigcUgcFusionProcessTask$1(this.$reqParams, this.$needGenerateSticker, this.$deviceScore, this.$loraModelId, this.$medias, this.$refImageResources, this.$creationId, this.$isSyncGenerate, this.$stickerId, this.$aigcRequestMeta, this.$callback, this.$context, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.aigc.AIGCTaskProcessor$submitAigcUgcFusionProcessTask$1$1", f = "AIGCTaskProcessor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.aigc.AIGCTaskProcessor$submitAigcUgcFusionProcessTask$1$1, reason: invalid class name */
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
    public final Object invokeSuspend(Object obj) throws JSONException {
        String aigcType;
        AigcResource aigcResourceLJFF;
        LocalAigcResource localAigcResourceLJIIJ;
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
                C1G59.LJIILIIL(ToolsLogBusiness.AigcCore.INSTANCE, "aigc_unify: submitAigcProcessTask start");
                Effect effect = this.$reqParams.getEffect();
                if ((effect == null || (aigcType = C418540GMn.LJIIJ(effect)) == null) && (aigcType = this.$reqParams.getAigcType()) == null) {
                    aigcType = "";
                }
                String strLIZ = C0GI7.LIZ(this.$reqParams, null, this.$needGenerateSticker, this.$deviceScore, this.$loraModelId);
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                Lazy lazy = AIGCTaskProcessor.LIZ;
                arrayList.addAll(AIGCTaskProcessor.LIZIZ(this.$medias));
                List<AigcRefImageResource> list = this.$refImageResources;
                if (list != null && !list.isEmpty()) {
                    List<AigcRefImageResource> list2 = this.$refImageResources;
                    if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                        Iterator<T> it = list2.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            if (((AigcRefImageResource) it.next()).getType() == AigcRefImageResource.Type.Local) {
                                List<AigcRefImageResource> list3 = this.$refImageResources;
                                ArrayList arrayList3 = new ArrayList();
                                for (Object obj2 : list3) {
                                    AigcRefImageResource aigcRefImageResource = (AigcRefImageResource) obj2;
                                    if (aigcRefImageResource.getType() == AigcRefImageResource.Type.Local && aigcRefImageResource.getLocalResource() != null) {
                                        arrayList3.add(obj2);
                                    }
                                }
                                ArrayList arrayList4 = new ArrayList();
                                Iterator it2 = arrayList3.iterator();
                                while (it2.hasNext()) {
                                    AigcLocalRefImageResource localResource = ((AigcRefImageResource) it2.next()).getLocalResource();
                                    if (localResource != null && (localAigcResourceLJIIJ = C0GHQ.LJIIJ(localResource, arrayList.size())) != null) {
                                        arrayList4.add(localAigcResourceLJIIJ);
                                    }
                                }
                                arrayList.addAll(arrayList4);
                            }
                        }
                    }
                }
                List<AigcRefImageResource> list4 = this.$refImageResources;
                if (list4 != null) {
                    ArrayList arrayList5 = new ArrayList();
                    for (Object obj3 : list4) {
                        AigcRefImageResource aigcRefImageResource2 = (AigcRefImageResource) obj3;
                        if (aigcRefImageResource2.getType() == AigcRefImageResource.Type.Remote && aigcRefImageResource2.getRemoteResource() != null) {
                            arrayList5.add(obj3);
                        }
                    }
                    ArrayList arrayList6 = new ArrayList();
                    Iterator it3 = arrayList5.iterator();
                    while (it3.hasNext()) {
                        AigcRemoteRefImageResource remoteResource = ((AigcRefImageResource) it3.next()).getRemoteResource();
                        if (remoteResource != null && (aigcResourceLJFF = C0GHQ.LJFF(remoteResource)) != null) {
                            arrayList6.add(aigcResourceLJFF);
                        }
                    }
                    Boxing.boxBoolean(arrayList2.addAll(arrayList6));
                }
                final LinkedHashMap linkedHashMap = new LinkedHashMap();
                String str = this.$stickerId;
                UnifyAIGCEffectConfig unifyAIGCEffectConfig = UnifyAIGCEffectConfig.LIZ;
                linkedHashMap.put("use_old_interaction", Boxing.boxBoolean(UnifyAIGCEffectConfig.LJIILJJIL(str)));
                String strLIZIZ = C2268221DjV.LIZ().LJJIJL().LIZIZ(this.$creationId, DraftResourceType.ROOT);
                C2268221DjV.LIZ().LJJJI().LIZ().LIZ(strLIZIZ, this.$stickerId, aigcType, null, this.$reqParams.getAigcGenerateResourceType(), Boxing.boxBoolean(true ^ Intrinsics.areEqual(this.$isSyncGenerate, Boxing.boxBoolean(true))), this.$needGenerateSticker, strLIZ, arrayList, arrayList2, Boxing.boxBoolean(false), null, null, C0GFO.LIZIZ(new AbstractC417120GHb(linkedHashMap) { // from class: X.0GHZ
                    {
                        super("ai_creation", "generate", C0GFO.LIZ(null, linkedHashMap));
                    }
                }), false, this.$aigcRequestMeta, false, new ALambdaS946S0100000_9(this.$reqParams, 3), this.$callback, this.$reqParams.getModelIdList(), null);
                ToolsLogBusiness.AigcCore aigcCore = ToolsLogBusiness.AigcCore.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("aigc_unify: submit lora aigcProcessTask end, localResource: ");
                sb.append(arrayList.size());
                sb.append(" remoteResource: ");
                sb.append(arrayList2.size());
                C1G59.LJIILIIL(aigcCore, StringBuilderCache.release(sb));
                return Unit.INSTANCE;
            }
        }
        return Unit.INSTANCE;
    }
}
