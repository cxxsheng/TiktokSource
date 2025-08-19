package com.ss.android.ugc.aweme.shortvideo.creation_jumper;

import X.C0GL0;
import X.C0GL1;
import X.C0GL8;
import X.C0GLA;
import X.C0GM7;
import X.C2075607xv;
import X.C2268221DjV;
import X.C418370GLw;
import X.C418540GMn;
import X.C676260QXt;
import X.C677850Qbc;
import X.InterfaceC679930Qey;
import X.InterfaceC683340QkT;
import android.content.Context;
import com.mp4parser.iso14496.part15.SyncSampleEntry;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aicreation.lora.AiPortraitTaskStatusEnum;
import com.ss.android.ugc.aweme.aicreation.utils.AICreationLoraJumpUtils;
import com.ss.android.ugc.aweme.aigc.model.AiProfileModelResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelListResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitUserModelStruct;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcPromptStruct;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.LoraUgcPrompt;
import com.ss.android.ugc.aweme.share.command.UrlStruct;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCUGCLORAData;
import com.ss.android.ugc.aweme.shortvideo.model.AICreationModel;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;

@DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.creation_jumper.AIGCLoraUnifyJumper$startWithMultiPortrait$1", f = "AIGCLoraUnifyJumper.kt", i = {0, 0, 0, 2, 2, 2, 2, 2}, l = {144, 159, 169, 207, 271, 289}, m = "invokeSuspend", n = {"loadingDialog", "job", "startTime", "loadingDialog", "modelResponse", "modelList", "portraitModel", "startTime"}, s = {"L$0", "L$1", "J$0", "L$0", "L$1", "L$2", "L$3", "J$0"})
/* loaded from: classes2.dex */
public final class AIGCLoraUnifyJumper$startWithMultiPortrait$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $uid;
    public long J$0;
    public /* synthetic */ Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public int label;
    public final /* synthetic */ C0GL1 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AIGCLoraUnifyJumper$startWithMultiPortrait$1(C0GL1 c0gl1, String str, Continuation<? super AIGCLoraUnifyJumper$startWithMultiPortrait$1> continuation) {
        super(2, continuation);
        this.this$0 = c0gl1;
        this.$uid = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        AIGCLoraUnifyJumper$startWithMultiPortrait$1 aIGCLoraUnifyJumper$startWithMultiPortrait$1 = new AIGCLoraUnifyJumper$startWithMultiPortrait$1(this.this$0, this.$uid, continuation);
        aIGCLoraUnifyJumper$startWithMultiPortrait$1.L$0 = obj;
        return aIGCLoraUnifyJumper$startWithMultiPortrait$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.creation_jumper.AIGCLoraUnifyJumper$startWithMultiPortrait$1$1", f = "AIGCLoraUnifyJumper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.shortvideo.creation_jumper.AIGCLoraUnifyJumper$startWithMultiPortrait$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super InterfaceC683340QkT>, Object> {
        public final /* synthetic */ Ref.ObjectRef<InterfaceC679930Qey> $loadingDialog;
        public int label;
        public final /* synthetic */ C0GL1 this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Ref.ObjectRef<InterfaceC679930Qey> objectRef, C0GL1 c0gl1, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$loadingDialog = objectRef;
            this.this$0 = c0gl1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$loadingDialog, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super InterfaceC683340QkT> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                InterfaceC679930Qey interfaceC679930Qey = this.$loadingDialog.element;
                if (interfaceC679930Qey != null) {
                    interfaceC679930Qey.dismiss();
                }
                return CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f11b489, this.this$0.LIZJ);
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.creation_jumper.AIGCLoraUnifyJumper$startWithMultiPortrait$1$5", f = "AIGCLoraUnifyJumper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.shortvideo.creation_jumper.AIGCLoraUnifyJumper$startWithMultiPortrait$1$5, reason: invalid class name */
    public static final class AnonymousClass5 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Ref.ObjectRef<InterfaceC679930Qey> $loadingDialog;
        public int label;
        public final /* synthetic */ C0GL1 this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass5(Ref.ObjectRef<InterfaceC679930Qey> objectRef, C0GL1 c0gl1, Continuation<? super AnonymousClass5> continuation) {
            super(2, continuation);
            this.$loadingDialog = objectRef;
            this.this$0 = c0gl1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass5(this.$loadingDialog, this.this$0, continuation);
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
                InterfaceC679930Qey interfaceC679930Qey = this.$loadingDialog.element;
                if (interfaceC679930Qey != null) {
                    interfaceC679930Qey.dismiss();
                }
                new C0GLA(this.this$0.LIZ).LIZ();
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.creation_jumper.AIGCLoraUnifyJumper$startWithMultiPortrait$1$4", f = "AIGCLoraUnifyJumper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.shortvideo.creation_jumper.AIGCLoraUnifyJumper$startWithMultiPortrait$1$4, reason: invalid class name */
    public static final class AnonymousClass4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Ref.ObjectRef<InterfaceC679930Qey> $loadingDialog;
        public int label;
        public final /* synthetic */ C0GL1 this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass4(Ref.ObjectRef<InterfaceC679930Qey> objectRef, C0GL1 c0gl1, Continuation<? super AnonymousClass4> continuation) {
            super(2, continuation);
            this.$loadingDialog = objectRef;
            this.this$0 = c0gl1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass4(this.$loadingDialog, this.this$0, continuation);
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
                InterfaceC679930Qey interfaceC679930Qey = this.$loadingDialog.element;
                if (interfaceC679930Qey != null) {
                    interfaceC679930Qey.dismiss();
                }
                Context context = this.this$0.LIZJ;
                C677850Qbc c677850Qbc = new C677850Qbc();
                c677850Qbc.LIZ.LIZ = this.this$0.LIZJ.getString(R.string.__res_0x7f111fc1);
                c677850Qbc.LIZ.LIZJ = new C676260QXt(17, 0.0d, 6);
                CreativeStyleToastFactory.LIZ(context, c677850Qbc).show();
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.creation_jumper.AIGCLoraUnifyJumper$startWithMultiPortrait$1$3", f = "AIGCLoraUnifyJumper.kt", i = {}, l = {232}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.shortvideo.creation_jumper.AIGCLoraUnifyJumper$startWithMultiPortrait$1$3, reason: invalid class name */
    public static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Ref.BooleanRef $hasRole;
        public final /* synthetic */ Ref.ObjectRef<InterfaceC679930Qey> $loadingDialog;
        public final /* synthetic */ Ref.ObjectRef<String> $modelId;
        public final /* synthetic */ AiPortraitUserModelStruct $modelList;
        public final /* synthetic */ AiPortraitModelListResponse $modelResponse;
        public final /* synthetic */ Ref.ObjectRef<AiPortraitModelStruct> $portraitModel;
        public /* synthetic */ Object L$0;
        public int label;
        public final /* synthetic */ C0GL1 this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(Ref.ObjectRef<InterfaceC679930Qey> objectRef, C0GL1 c0gl1, AiPortraitModelListResponse aiPortraitModelListResponse, Ref.ObjectRef<AiPortraitModelStruct> objectRef2, AiPortraitUserModelStruct aiPortraitUserModelStruct, Ref.ObjectRef<String> objectRef3, Ref.BooleanRef booleanRef, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$loadingDialog = objectRef;
            this.this$0 = c0gl1;
            this.$modelResponse = aiPortraitModelListResponse;
            this.$portraitModel = objectRef2;
            this.$modelList = aiPortraitUserModelStruct;
            this.$modelId = objectRef3;
            this.$hasRole = booleanRef;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.$loadingDialog, this.this$0, this.$modelResponse, this.$portraitModel, this.$modelList, this.$modelId, this.$hasRole, continuation);
            anonymousClass3.L$0 = obj;
            return anonymousClass3;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z;
            boolean z2;
            Integer numBoxInt;
            Integer numBoxInt2;
            int modelUserTypeImpl;
            List<String> listEmptyList;
            UrlStruct coverImpl;
            List<AigcPromptStruct> ugcTextImpl;
            int i;
            List<AigcPromptStruct> ugcTextImpl2;
            int i2;
            Object objAwait = obj;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i3 = this.label;
            Integer dailyRemainingCreateTimesImpl = null;
            String strLJJ = null;
            if (i3 != 0) {
                if (i3 == 1) {
                    ResultKt.throwOnFailure(objAwait);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(objAwait);
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                InterfaceC679930Qey interfaceC679930Qey = this.$loadingDialog.element;
                if (interfaceC679930Qey != null) {
                    interfaceC679930Qey.dismiss();
                }
                C0GL0 c0gl0 = this.this$0.LIZ;
                if (c0gl0.LJFF) {
                    String statusMsgImpl = this.$modelResponse.getStatusMsgImpl();
                    AiPortraitModelStruct aiPortraitModelStruct = this.$portraitModel.element;
                    AiPortraitUserModelStruct aiPortraitUserModelStruct = this.$modelList;
                    if (aiPortraitUserModelStruct != null) {
                        dailyRemainingCreateTimesImpl = aiPortraitUserModelStruct.getDailyRemainingCreateTimesImpl();
                    }
                    new C0GL8(C0GL0.LIZJ(this.this$0.LIZ, null, null, null, null, null, null, null, null, new AiProfileModelResponse(0, statusMsgImpl, aiPortraitModelStruct, dailyRemainingCreateTimesImpl), null, null, false, null, -1073741825, 31), new C2075607xv(this.this$0.LIZIZ.LIZ)).LIZ();
                    return Unit.INSTANCE;
                }
                String str = c0gl0.LIZLLL;
                String str2 = this.$modelId.element;
                AiPortraitModelStruct aiPortraitModelStruct2 = this.$portraitModel.element;
                if (aiPortraitModelStruct2 != null && aiPortraitModelStruct2.getTaskStatusImpl() == AiPortraitTaskStatusEnum.AiPortraitFinished.getValue()) {
                    z = true;
                } else {
                    z = false;
                }
                Deferred deferredLIZ = AICreationLoraJumpUtils.LIZ(str, str2, z, this.this$0.LJ, coroutineScope.getCoroutineContext());
                this.label = 1;
                objAwait = deferredLIZ.await(this);
                if (objAwait == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            C418370GLw c418370GLw = (C418370GLw) objAwait;
            C2268221DjV.LIZ().LJJLIIIJJIZ().LIZ(c418370GLw.LIZIZ, c418370GLw.LIZJ, StringExtKt.isNotNullOrEmpty(c418370GLw.LIZ));
            String str3 = c418370GLw.LIZ;
            C0GL1 c0gl1 = this.this$0;
            C0GL0 c0gl02 = c0gl1.LIZ;
            AICreationModel aICreationModel = c0gl1.LIZLLL;
            AIGCUGCLORAData ugcLoraData = aICreationModel.getUgcLoraData();
            if (ugcLoraData == null) {
                ugcLoraData = new AIGCUGCLORAData(null, null, null, null, null, null, null, null, null, null, null, null, null, null, -1, null, null, null, null, null, null, null, null, null, null, null, null, null);
            }
            C0GL1 c0gl12 = this.this$0;
            LoraUgcPrompt loraUgcPrompt = c0gl12.LJII;
            if (loraUgcPrompt != null) {
                z2 = true;
            } else {
                z2 = false;
            }
            boolean z3 = c0gl12.LJI;
            if (loraUgcPrompt != null && (ugcTextImpl2 = loraUgcPrompt.getUgcTextImpl()) != null) {
                if ((ugcTextImpl2 instanceof Collection) && ugcTextImpl2.isEmpty()) {
                    i2 = 0;
                } else {
                    Iterator<T> it = ugcTextImpl2.iterator();
                    i2 = 0;
                    while (it.hasNext()) {
                        if (((AigcPromptStruct) it.next()).getContentImpl() == 2 && (i2 = i2 + 1) < 0) {
                            CollectionsKt__CollectionsKt.throwCountOverflow();
                        }
                    }
                }
                numBoxInt = Boxing.boxInt(i2);
            } else {
                numBoxInt = null;
            }
            LoraUgcPrompt loraUgcPrompt2 = this.this$0.LJII;
            if (loraUgcPrompt2 != null && (ugcTextImpl = loraUgcPrompt2.getUgcTextImpl()) != null) {
                if ((ugcTextImpl instanceof Collection) && ugcTextImpl.isEmpty()) {
                    i = 0;
                } else {
                    Iterator<T> it2 = ugcTextImpl.iterator();
                    i = 0;
                    while (it2.hasNext()) {
                        if (((AigcPromptStruct) it2.next()).getContentImpl() == 1 && (i = i + 1) < 0) {
                            CollectionsKt__CollectionsKt.throwCountOverflow();
                        }
                    }
                }
                numBoxInt2 = Boxing.boxInt(i);
            } else {
                numBoxInt2 = null;
            }
            C0GL1 c0gl13 = this.this$0;
            String str4 = c0gl13.LJIIIIZZ;
            Effect effect = c0gl13.LIZLLL.getEffect();
            if (effect != null) {
                strLJJ = C418540GMn.LJJ(effect);
            }
            AiPortraitModelStruct aiPortraitModelStruct3 = this.$portraitModel.element;
            if (aiPortraitModelStruct3 != null) {
                modelUserTypeImpl = aiPortraitModelStruct3.getModelUserTypeImpl();
            } else {
                modelUserTypeImpl = -1;
            }
            AICreationModel aICreationModelCopy = aICreationModel.copy(aICreationModel.isAICreationProp, aICreationModel.effect, aICreationModel.effectList, aICreationModel.keyword, aICreationModel.effectString, aICreationModel.aigcCreateWay, aICreationModel.fromPropId, aICreationModel.aiCreationEnterFrom, aICreationModel.presetMusic, aICreationModel.suiteEffectId, aICreationModel.aigcMobData, aICreationModel.aiType, aICreationModel.rawMediaList, aICreationModel.coverPath, aICreationModel.extra, aICreationModel.aigcFromGroupId, aICreationModel.fromScenario, ugcLoraData.copy(Boxing.boxBoolean(z2), Boxing.boxBoolean(z3), loraUgcPrompt, ugcLoraData.queueBackground, ugcLoraData.draftCover, ugcLoraData.hasTriggeredAutoMusic, Boxing.boxInt(0), numBoxInt, numBoxInt2, SyncSampleEntry.TYPE, str4, strLJJ, ugcLoraData.lokiParamStr, str3, modelUserTypeImpl, ugcLoraData.postProcessEffect, ugcLoraData.hasAppliedPostProcessEffect, ugcLoraData.fromCustomKeywords, ugcLoraData.originalUgcPrompts, Boxing.boxBoolean(this.$hasRole.element), ugcLoraData.postResultPath, ugcLoraData.postWatermarkResultPath, ugcLoraData.refImageResources, ugcLoraData.originalParams, ugcLoraData.postFirstFramePath, ugcLoraData.postProcessEffectUuid, ugcLoraData.postProcessEffectRenderCacheString, ugcLoraData.isPostProcessEffectExtraValid), aICreationModel.aiEntrance, aICreationModel.loraModel, aICreationModel.multiPortraitModel, aICreationModel.aigcRecordParams, aICreationModel.loraPortraitPic, aICreationModel.aiCreationQueueInfo, aICreationModel.newPipelineData, aICreationModel.aigcInputResource, aICreationModel.forceDurationMS, aICreationModel.referenceImageInfoString, aICreationModel.initInsertTopMusic, aICreationModel.modelIdList, aICreationModel.backupEffect, aICreationModel.aigcGeneratedMode, aICreationModel.publishModelId, aICreationModel.publishModelPicPath, aICreationModel.infiniAvatarList, aICreationModel.aigcGenerateResourceType, aICreationModel.retryScene, aICreationModel.loraRetryContext, aICreationModel.aigcGenerateLivePhotoList, aICreationModel.unifyLoadingCover, aICreationModel.fusionToolsData);
            Context context = c0gl02.LIZ;
            ShortVideoContext shortVideoContext = c0gl02.LIZIZ;
            String str5 = c0gl02.LIZLLL;
            String str6 = c0gl02.LJ;
            boolean z4 = c0gl02.LJFF;
            String str7 = c0gl02.LJI;
            c0gl02.getClass();
            C0GL0 c0gl0LIZ = C0GL0.LIZ(context, shortVideoContext, aICreationModelCopy, str5, str6, z4, str7);
            String str8 = this.$modelId.element;
            AiPortraitModelStruct aiPortraitModelStruct4 = this.$portraitModel.element;
            if (aiPortraitModelStruct4 == null || (coverImpl = aiPortraitModelStruct4.getCoverImpl()) == null || (listEmptyList = coverImpl.getUrlListImpl()) == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            new AIGCLoraUnifyToEditPageJumper(c0gl0LIZ, new C0GM7(str8, listEmptyList, str3, 8)).LIZIZ();
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0247  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0292  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0298  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x029e  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x02a8  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x02d3 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:129:0x02d4  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x02d7  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0224 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0210  */
    /* JADX WARN: Type inference failed for: r14v11, types: [T, com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct] */
    /* JADX WARN: Type inference failed for: r15v4, types: [T, java.lang.String] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r21) {
        /*
            Method dump skipped, instructions count: 894
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.creation_jumper.AIGCLoraUnifyJumper$startWithMultiPortrait$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
