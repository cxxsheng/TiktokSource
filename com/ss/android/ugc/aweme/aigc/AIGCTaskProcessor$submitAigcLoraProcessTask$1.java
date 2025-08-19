package com.ss.android.ugc.aweme.aigc;

import X.C0GF6;
import X.C0GFI;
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
import com.ss.android.ugc.aweme.aicreation.AIType;
import com.ss.android.ugc.aweme.aigc.error.UploadTaskException;
import com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCEffectConfig;
import com.ss.android.ugc.aweme.aigc.model.AIGCUnifyLocalRequestParams;
import com.ss.android.ugc.aweme.aigc.model.AigcLocalRefImageResource;
import com.ss.android.ugc.aweme.aigc.model.AigcRefImageResource;
import com.ss.android.ugc.aweme.aigc.model.AigcRemoteRefImageResource;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcMediaEnum;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcMediaMaterialEnum;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcRequestMeta;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcResource;
import com.ss.android.ugc.aweme.draft.repository.DraftResourceType;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.shortvideo.editmodel.LoraAigcResource;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS422S0000000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;
import org.json.JSONException;

@DebugMetadata(c = "com.ss.android.ugc.aweme.aigc.AIGCTaskProcessor$submitAigcLoraProcessTask$1", f = "AIGCTaskProcessor.kt", i = {}, l = {209}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class AIGCTaskProcessor$submitAigcLoraProcessTask$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ AigcRequestMeta $aigcRequestMeta;
    public final /* synthetic */ C0GF6 $callback;
    public final /* synthetic */ Context $context;
    public final /* synthetic */ String $creationId;
    public final /* synthetic */ String $deviceScore;
    public final /* synthetic */ Boolean $isSyncGenerate;
    public final /* synthetic */ String $loraModelId;
    public final /* synthetic */ List<LoraAigcResource> $loraPortraitList;
    public final /* synthetic */ Boolean $needGenerateSticker;
    public final /* synthetic */ List<AigcRefImageResource> $refImageResources;
    public final /* synthetic */ AIGCUnifyLocalRequestParams $reqParams;
    public final /* synthetic */ String $stickerId;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AIGCTaskProcessor$submitAigcLoraProcessTask$1(AIGCUnifyLocalRequestParams aIGCUnifyLocalRequestParams, Boolean bool, String str, String str2, List<LoraAigcResource> list, List<AigcRefImageResource> list2, String str3, Boolean bool2, String str4, AigcRequestMeta aigcRequestMeta, C0GF6 c0gf6, Context context, Continuation<? super AIGCTaskProcessor$submitAigcLoraProcessTask$1> continuation) {
        super(2, continuation);
        this.$reqParams = aIGCUnifyLocalRequestParams;
        this.$needGenerateSticker = bool;
        this.$deviceScore = str;
        this.$loraModelId = str2;
        this.$loraPortraitList = list;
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
        return new AIGCTaskProcessor$submitAigcLoraProcessTask$1(this.$reqParams, this.$needGenerateSticker, this.$deviceScore, this.$loraModelId, this.$loraPortraitList, this.$refImageResources, this.$creationId, this.$isSyncGenerate, this.$stickerId, this.$aigcRequestMeta, this.$callback, this.$context, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.aigc.AIGCTaskProcessor$submitAigcLoraProcessTask$1$1", f = "AIGCTaskProcessor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.aigc.AIGCTaskProcessor$submitAigcLoraProcessTask$1$1, reason: invalid class name */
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

    /* JADX WARN: Type inference failed for: r1v54, types: [T, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v59, types: [T, java.util.ArrayList] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws JSONException {
        String aigcType;
        String str;
        boolean z;
        ArrayList arrayList;
        AigcResource aigcResourceLJFF;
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
                List<String> modelIdList = this.$reqParams.getModelIdList();
                if (modelIdList != null && !modelIdList.isEmpty()) {
                    str = "aigc_multi_lora";
                } else {
                    str = aigcType;
                }
                String strLIZ = C0GI7.LIZ(this.$reqParams, null, this.$needGenerateSticker, this.$deviceScore, this.$loraModelId);
                Ref.IntRef intRef = new Ref.IntRef();
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                if (this.$loraPortraitList != null) {
                    aigcType = AIType.AICreationModel.getValue();
                    objectRef.element = new ArrayList();
                    for (LoraAigcResource loraAigcResource : this.$loraPortraitList) {
                        List list = (List) objectRef.element;
                        if (list != null) {
                            AigcMediaEnum aigcMediaEnum = AigcMediaEnum.AigcMediaImage;
                            AigcMediaMaterialEnum aigcMediaMaterialEnum = AigcMediaMaterialEnum.AigcMediaMaterialUrl;
                            String path = loraAigcResource.getPath();
                            String extra = loraAigcResource.getExtra();
                            int i2 = intRef.element;
                            intRef.element = i2 + 1;
                            Boxing.boxBoolean(list.add(new LocalAigcResource(aigcMediaEnum, aigcMediaMaterialEnum, path, null, extra, null, null, Boxing.boxInt(i2))));
                        }
                    }
                }
                List<AigcRefImageResource> list2 = this.$refImageResources;
                if (list2 != null && !list2.isEmpty()) {
                    List<AigcRefImageResource> list3 = this.$refImageResources;
                    if (!(list3 instanceof Collection) || !list3.isEmpty()) {
                        Iterator<T> it = list3.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            if (((AigcRefImageResource) it.next()).getType() == AigcRefImageResource.Type.Local) {
                                if (objectRef.element == 0) {
                                    objectRef.element = new ArrayList();
                                }
                                List list4 = (List) objectRef.element;
                                List<AigcRefImageResource> list5 = this.$refImageResources;
                                ArrayList arrayList2 = new ArrayList();
                                for (Object obj2 : list5) {
                                    AigcRefImageResource aigcRefImageResource = (AigcRefImageResource) obj2;
                                    if (aigcRefImageResource.getType() == AigcRefImageResource.Type.Local && aigcRefImageResource.getLocalResource() != null) {
                                        arrayList2.add(obj2);
                                    }
                                }
                                ArrayList arrayList3 = new ArrayList();
                                Iterator it2 = arrayList2.iterator();
                                while (it2.hasNext()) {
                                    AigcLocalRefImageResource localResource = ((AigcRefImageResource) it2.next()).getLocalResource();
                                    if (localResource != null) {
                                        int i3 = intRef.element;
                                        intRef.element = i3 + 1;
                                        LocalAigcResource localAigcResourceLJIIJ = C0GHQ.LJIIJ(localResource, i3);
                                        if (localAigcResourceLJIIJ != null) {
                                            arrayList3.add(localAigcResourceLJIIJ);
                                        }
                                    }
                                }
                                list4.addAll(arrayList3);
                            }
                        }
                    }
                }
                String strLIZIZ = C2268221DjV.LIZ().LJJIJL().LIZIZ(this.$creationId, DraftResourceType.ROOT);
                C0GFI c0gfiLIZ = C2268221DjV.LIZ().LJJJI().LIZ();
                String aigcGenerateResourceType = this.$reqParams.getAigcGenerateResourceType();
                boolean z2 = !Intrinsics.areEqual(this.$isSyncGenerate, Boxing.boxBoolean(true));
                UnifyAIGCEffectConfig unifyAIGCEffectConfig = UnifyAIGCEffectConfig.LIZ;
                if (UnifyAIGCEffectConfig.LJIILJJIL(this.$stickerId) && Intrinsics.areEqual(this.$isSyncGenerate, Boxing.boxBoolean(true))) {
                    z = true;
                } else {
                    z = false;
                }
                List<LocalAigcResource> list6 = (List) objectRef.element;
                List<AigcRefImageResource> list7 = this.$refImageResources;
                if (list7 != null) {
                    ArrayList arrayList4 = new ArrayList();
                    for (Object obj3 : list7) {
                        AigcRefImageResource aigcRefImageResource2 = (AigcRefImageResource) obj3;
                        if (aigcRefImageResource2.getType() == AigcRefImageResource.Type.Remote && aigcRefImageResource2.getRemoteResource() != null) {
                            arrayList4.add(obj3);
                        }
                    }
                    arrayList = new ArrayList();
                    Iterator it3 = arrayList4.iterator();
                    while (it3.hasNext()) {
                        AigcRemoteRefImageResource remoteResource = ((AigcRefImageResource) it3.next()).getRemoteResource();
                        if (remoteResource != null && (aigcResourceLJFF = C0GHQ.LJFF(remoteResource)) != null) {
                            arrayList.add(aigcResourceLJFF);
                        }
                    }
                } else {
                    arrayList = null;
                }
                c0gfiLIZ.LIZ(strLIZIZ, this.$stickerId, aigcType, str, aigcGenerateResourceType, Boxing.boxBoolean(z2), this.$needGenerateSticker, strLIZ, list6, arrayList, Boxing.boxBoolean(z), null, null, null, false, this.$aigcRequestMeta, false, AFLambdaS422S0000000_9.get$arr$(6), this.$callback, this.$reqParams.getModelIdList(), null);
                C1G59.LJIILIIL(ToolsLogBusiness.AigcCore.INSTANCE, "aigc_unify: submit lora aigcProcessTask end");
                return Unit.INSTANCE;
            }
        }
        return Unit.INSTANCE;
    }
}
