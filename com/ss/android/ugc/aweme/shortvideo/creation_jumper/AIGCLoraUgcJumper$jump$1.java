package com.ss.android.ugc.aweme.shortvideo.creation_jumper;

import X.C0GJP;
import X.C0GL0;
import X.C0GL8;
import X.C0GL9;
import X.C0GLA;
import X.C0GM7;
import X.C1289670jYY;
import X.C2075607xv;
import X.C20844016ah;
import X.C2268221DjV;
import X.C418540GMn;
import X.C676260QXt;
import X.C677850Qbc;
import X.InterfaceC679930Qey;
import android.content.Context;
import android.os.Bundle;
import com.mp4parser.iso14496.part15.SyncSampleEntry;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aicreation.AICreationQueueMobParams;
import com.ss.android.ugc.aweme.aicreation.AILoraScene;
import com.ss.android.ugc.aweme.aicreation.IAICreationQueueService;
import com.ss.android.ugc.aweme.aicreation.lora.AiPortraitTaskStatusEnum;
import com.ss.android.ugc.aweme.aicreation.lora.model.AICreationLoraCustomBusinessParams;
import com.ss.android.ugc.aweme.aigc.IAIGCMobService;
import com.ss.android.ugc.aweme.aigc.model.AiProfileModelResponse;
import com.ss.android.ugc.aweme.aigc.model.AigcRefImageResource;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcPromptStruct;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.LoraUgcPrompt;
import com.ss.android.ugc.aweme.property.ToolAIGCLoraSupportSyncEffectWhiteList;
import com.ss.android.ugc.aweme.property.ToolsAIGCUGCLoraSupportSync;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.share.command.UrlStruct;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCUGCLORAData;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.model.AICreationModel;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.ugc.aweme.creative.CreativeRecommendMobModel;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.creation_jumper.AIGCLoraUgcJumper$jump$1", f = "AIGCLoraUgcJumper.kt", i = {0, 0, 0}, l = {140, 174, 234, 252}, m = "invokeSuspend", n = {"loadingDialog", "job", "startTime"}, s = {"L$0", "L$1", "J$0"})
/* loaded from: classes2.dex */
public final class AIGCLoraUgcJumper$jump$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $uid;
    public long J$0;
    public /* synthetic */ Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;
    public final /* synthetic */ AIGCLoraUgcJumper this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AIGCLoraUgcJumper$jump$1(AIGCLoraUgcJumper aIGCLoraUgcJumper, String str, Continuation<? super AIGCLoraUgcJumper$jump$1> continuation) {
        super(2, continuation);
        this.this$0 = aIGCLoraUgcJumper;
        this.$uid = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        AIGCLoraUgcJumper$jump$1 aIGCLoraUgcJumper$jump$1 = new AIGCLoraUgcJumper$jump$1(this.this$0, this.$uid, continuation);
        aIGCLoraUgcJumper$jump$1.L$0 = obj;
        return aIGCLoraUgcJumper$jump$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.creation_jumper.AIGCLoraUgcJumper$jump$1$3", f = "AIGCLoraUgcJumper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.shortvideo.creation_jumper.AIGCLoraUgcJumper$jump$1$3, reason: invalid class name */
    public static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Ref.ObjectRef<InterfaceC679930Qey> $loadingDialog;
        public int label;
        public final /* synthetic */ AIGCLoraUgcJumper this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(Ref.ObjectRef<InterfaceC679930Qey> objectRef, AIGCLoraUgcJumper aIGCLoraUgcJumper, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$loadingDialog = objectRef;
            this.this$0 = aIGCLoraUgcJumper;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass3(this.$loadingDialog, this.this$0, continuation);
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

    @DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.creation_jumper.AIGCLoraUgcJumper$jump$1$2", f = "AIGCLoraUgcJumper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.shortvideo.creation_jumper.AIGCLoraUgcJumper$jump$1$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Ref.ObjectRef<InterfaceC679930Qey> $loadingDialog;
        public int label;
        public final /* synthetic */ AIGCLoraUgcJumper this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Ref.ObjectRef<InterfaceC679930Qey> objectRef, AIGCLoraUgcJumper aIGCLoraUgcJumper, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$loadingDialog = objectRef;
            this.this$0 = aIGCLoraUgcJumper;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$loadingDialog, this.this$0, continuation);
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

    /* JADX WARN: Removed duplicated region for block: B:23:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0111 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0116  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r28) {
        /*
            Method dump skipped, instructions count: 638
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.creation_jumper.AIGCLoraUgcJumper$jump$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.creation_jumper.AIGCLoraUgcJumper$jump$1$1", f = "AIGCLoraUgcJumper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.shortvideo.creation_jumper.AIGCLoraUgcJumper$jump$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Ref.ObjectRef<InterfaceC679930Qey> $loadingDialog;
        public final /* synthetic */ String $modelId;
        public final /* synthetic */ AiProfileModelResponse $modelResponse;
        public int label;
        public final /* synthetic */ AIGCLoraUgcJumper this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Ref.ObjectRef<InterfaceC679930Qey> objectRef, AIGCLoraUgcJumper aIGCLoraUgcJumper, AiProfileModelResponse aiProfileModelResponse, String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$loadingDialog = objectRef;
            this.this$0 = aIGCLoraUgcJumper;
            this.$modelResponse = aiProfileModelResponse;
            this.$modelId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$loadingDialog, this.this$0, this.$modelResponse, this.$modelId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z;
            String strLJIIJ;
            IAICreationQueueService iAICreationQueueServiceAiCreationQueueService;
            String shootWay;
            String strLJJ;
            String strLIZIZ;
            String strLIZIZ2;
            EditReportModel editReportModel;
            EditReportModel editReportModel2;
            EditReportModel editReportModel3;
            EditReportModel editReportModel4;
            String strLJIIJ2;
            EditReportModel editReportModel5;
            EditReportModel editReportModel6;
            String shootWay2;
            String strLJJ2;
            Integer numBoxInt;
            Integer numBoxInt2;
            String strLJJ3;
            int modelUserTypeImpl;
            boolean z2;
            List<String> listEmptyList;
            UrlStruct coverImpl;
            List<AigcPromptStruct> ugcTextImpl;
            int i;
            List<AigcPromptStruct> ugcTextImpl2;
            int i2;
            String strLJIIJ3;
            EditReportModel editReportModel7;
            EditReportModel editReportModel8;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                InterfaceC679930Qey interfaceC679930Qey = this.$loadingDialog.element;
                if (interfaceC679930Qey != null) {
                    interfaceC679930Qey.dismiss();
                }
                if (this.this$0.LJFF) {
                    new C0GL8(C0GL0.LIZJ(this.this$0.LIZ, null, null, null, null, null, null, null, null, this.$modelResponse, null, null, false, null, -1073741825, 31), new C2075607xv(this.this$0.LIZIZ.LIZ)).LIZ();
                } else {
                    AiPortraitModelStruct model = this.$modelResponse.getModel();
                    if (model != null && model.getTaskStatusImpl() == AiPortraitTaskStatusEnum.AiPortraitFinished.getValue()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    String str = "lora_ai_ugc";
                    if (z && (ToolsAIGCUGCLoraSupportSync.LIZ() || ToolAIGCLoraSupportSyncEffectWhiteList.LIZ().contains(this.this$0.LJII))) {
                        IAIGCMobService iAIGCMobServiceLJJLIIIJJIZ = C2268221DjV.LIZ().LJJLIIIJJIZ();
                        ShortVideoContext shortVideoContext = this.this$0.LIZLLL;
                        if (shortVideoContext != null && (editReportModel8 = shortVideoContext.getEditReportModel()) != null) {
                            shootWay2 = editReportModel8.getShootWay();
                        } else {
                            shootWay2 = null;
                        }
                        AIGCLoraUgcJumper aIGCLoraUgcJumper = this.this$0;
                        String enterFrom = aIGCLoraUgcJumper.LJIIJJI;
                        if (enterFrom == null) {
                            ShortVideoContext shortVideoContext2 = aIGCLoraUgcJumper.LIZLLL;
                            if (shortVideoContext2 != null && (editReportModel7 = shortVideoContext2.getEditReportModel()) != null) {
                                enterFrom = editReportModel7.getEnterFrom();
                            } else {
                                enterFrom = null;
                            }
                        }
                        AIGCLoraUgcJumper aIGCLoraUgcJumper2 = this.this$0;
                        String str2 = aIGCLoraUgcJumper2.LJII;
                        String str3 = aIGCLoraUgcJumper2.LJIIJ;
                        Boolean boolBoxBoolean = Boxing.boxBoolean(false);
                        Effect effect = this.this$0.LJIIIIZZ;
                        if (effect != null && (strLJIIJ3 = C418540GMn.LJIIJ(effect)) != null) {
                            str = strLJIIJ3;
                        }
                        Effect effect2 = this.this$0.LJIIIIZZ;
                        if (effect2 != null) {
                            strLJJ2 = C418540GMn.LJJ(effect2);
                        } else {
                            strLJJ2 = null;
                        }
                        String str4 = null;
                        iAIGCMobServiceLJJLIIIJJIZ.LIZLLL(shootWay2, enterFrom, str2, str3, boolBoxBoolean, null, str, strLJJ2, this.this$0.LJIIL, null, null, null, null, null);
                        AIGCLoraUgcJumper aIGCLoraUgcJumper3 = this.this$0;
                        C0GL0 c0gl0 = aIGCLoraUgcJumper3.LIZ;
                        AICreationModel aICreationModel = c0gl0.LIZJ;
                        boolean z3 = aIGCLoraUgcJumper3.LJ;
                        LoraUgcPrompt loraUgcPrompt = aIGCLoraUgcJumper3.LJI;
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
                        LoraUgcPrompt loraUgcPrompt2 = this.this$0.LJI;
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
                        AIGCLoraUgcJumper aIGCLoraUgcJumper4 = this.this$0;
                        String str5 = aIGCLoraUgcJumper4.LJIIJ;
                        Effect effect3 = aIGCLoraUgcJumper4.LJIIIIZZ;
                        if (effect3 != null) {
                            strLJJ3 = C418540GMn.LJJ(effect3);
                        } else {
                            strLJJ3 = null;
                        }
                        AiPortraitModelStruct model2 = this.$modelResponse.getModel();
                        if (model2 != null) {
                            modelUserTypeImpl = model2.getModelUserTypeImpl();
                        } else {
                            modelUserTypeImpl = -1;
                        }
                        List<AigcRefImageResource> list = this.this$0.LJIILIIL;
                        AiPortraitModelStruct model3 = this.$modelResponse.getModel();
                        if (model3 != null && model3.getTaskStatusImpl() == AiPortraitTaskStatusEnum.AiPortraitFinished.getValue()) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        AICreationModel aICreationModelCopy = aICreationModel.copy(aICreationModel.isAICreationProp, aICreationModel.effect, aICreationModel.effectList, aICreationModel.keyword, aICreationModel.effectString, aICreationModel.aigcCreateWay, aICreationModel.fromPropId, aICreationModel.aiCreationEnterFrom, aICreationModel.presetMusic, aICreationModel.suiteEffectId, aICreationModel.aigcMobData, aICreationModel.aiType, aICreationModel.rawMediaList, aICreationModel.coverPath, aICreationModel.extra, aICreationModel.aigcFromGroupId, aICreationModel.fromScenario, new AIGCUGCLORAData(Boxing.boxBoolean(true), Boxing.boxBoolean(z3), loraUgcPrompt, null, null, null, Boxing.boxInt(0), numBoxInt, numBoxInt2, SyncSampleEntry.TYPE, str5, strLJJ3, null, null, modelUserTypeImpl, null, null, null, null, Boxing.boxBoolean(z2), null, null, list, null, null, null, null, null), aICreationModel.aiEntrance, aICreationModel.loraModel, aICreationModel.multiPortraitModel, aICreationModel.aigcRecordParams, aICreationModel.loraPortraitPic, aICreationModel.aiCreationQueueInfo, aICreationModel.newPipelineData, aICreationModel.aigcInputResource, aICreationModel.forceDurationMS, aICreationModel.referenceImageInfoString, aICreationModel.initInsertTopMusic, aICreationModel.modelIdList, aICreationModel.backupEffect, aICreationModel.aigcGeneratedMode, aICreationModel.publishModelId, aICreationModel.publishModelPicPath, aICreationModel.infiniAvatarList, aICreationModel.aigcGenerateResourceType, aICreationModel.retryScene, aICreationModel.loraRetryContext, aICreationModel.aigcGenerateLivePhotoList, aICreationModel.unifyLoadingCover, aICreationModel.fusionToolsData);
                        Context context = c0gl0.LIZ;
                        ShortVideoContext shortVideoContext3 = c0gl0.LIZIZ;
                        String str6 = c0gl0.LIZLLL;
                        String str7 = c0gl0.LJ;
                        boolean z4 = c0gl0.LJFF;
                        String str8 = c0gl0.LJI;
                        c0gl0.getClass();
                        C0GL0 c0gl0LIZ = C0GL0.LIZ(context, shortVideoContext3, aICreationModelCopy, str6, str7, z4, str8);
                        String str9 = this.$modelId;
                        AiPortraitModelStruct model4 = this.$modelResponse.getModel();
                        if (model4 == null || (coverImpl = model4.getCoverImpl()) == null || (listEmptyList = coverImpl.getUrlListImpl()) == null) {
                            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                        }
                        new AIGCLoraSyncJumper(c0gl0LIZ, new C0GM7(str9, listEmptyList, str4, 12)).LIZIZ();
                    } else {
                        String shootWay3 = null;
                        String strLJJ4 = null;
                        String enterFrom2 = null;
                        String shootEnterFrom = null;
                        C0GL9 c0gl9 = new C0GL9(C0GL0.LIZJ(this.this$0.LIZ, null, null, null, null, null, null, null, null, this.$modelResponse, null, null, false, null, -1073741825, 31));
                        IAIGCMobService iAIGCMobServiceLJJLIIIJJIZ2 = C2268221DjV.LIZ().LJJLIIIJJIZ();
                        ShortVideoContext shortVideoContext4 = c0gl9.LIZJ;
                        if (shortVideoContext4 != null && (editReportModel6 = shortVideoContext4.getEditReportModel()) != null) {
                            shootWay3 = editReportModel6.getShootWay();
                        }
                        String str10 = c0gl9.LJI;
                        String str11 = c0gl9.LJIIIZ;
                        Effect effect4 = c0gl9.LJII;
                        if (effect4 == null || (strLJIIJ = C418540GMn.LJIIJ(effect4)) == null) {
                            strLJIIJ = "lora_ai_ugc";
                        }
                        Effect effect5 = c0gl9.LJII;
                        if (effect5 != null) {
                            strLJJ4 = C418540GMn.LJJ(effect5);
                        }
                        CreativeRecommendMobModel creativeRecommendmobModel = null;
                        iAIGCMobServiceLJJLIIIJJIZ2.LIZLLL(shootWay3, c0gl9.LJIIJ, str10, str11, Boolean.FALSE, null, strLJIIJ, strLJJ4, c0gl9.LJIIJJI, null, null, null, null, null);
                        AICreationLoraCustomBusinessParams aICreationLoraCustomBusinessParams = new AICreationLoraCustomBusinessParams(c0gl9.LJIILIIL, c0gl9.LJFF, c0gl9.LJIIL, c0gl9.LIZLLL, c0gl9.LJ, c0gl9.LJII, null, false, null, c0gl9.LJIIIIZZ, null, null, null, 7552);
                        IExternalService orNull = IExternalService.Companion.getOrNull();
                        if (orNull != null && (iAICreationQueueServiceAiCreationQueueService = orNull.aiCreationQueueService()) != null) {
                            Context context2 = c0gl9.LIZIZ;
                            Bundle bundle = new Bundle();
                            bundle.putString("ai_creation_queue_scene", "ai_lora_create_style");
                            bundle.putString("ai_creation_queue_sticker_id", c0gl9.LJI);
                            Effect effect6 = c0gl9.LJII;
                            if (effect6 != null) {
                                bundle.putParcelable("ai_creation_queue_effect", effect6);
                            }
                            ShortVideoContext shortVideoContext5 = c0gl9.LIZJ;
                            if (shortVideoContext5 != null) {
                                bundle.putParcelable("key_short_video_context", shortVideoContext5);
                            }
                            ShortVideoContext shortVideoContext6 = c0gl9.LIZJ;
                            if (shortVideoContext6 != null && (editReportModel5 = shortVideoContext6.getEditReportModel()) != null) {
                                shootWay = editReportModel5.getShootWay();
                            } else {
                                shootWay = null;
                            }
                            String str12 = c0gl9.LJI;
                            Effect effect7 = c0gl9.LJII;
                            if (effect7 != null) {
                                strLJJ = C418540GMn.LJJ(effect7);
                            } else {
                                strLJJ = null;
                            }
                            Effect effect8 = c0gl9.LJII;
                            if (effect8 != null && (strLJIIJ2 = C418540GMn.LJIIJ(effect8)) != null) {
                                str = strLJIIJ2;
                            }
                            ShortVideoContext shortVideoContext7 = c0gl9.LIZJ;
                            if (shortVideoContext7 != null && (editReportModel4 = shortVideoContext7.getEditReportModel()) != null) {
                                enterFrom2 = editReportModel4.getEnterFrom();
                            }
                            String str13 = c0gl9.LJIIIZ;
                            AILoraScene aILoraScene = AILoraScene.AILoraStyle;
                            ShortVideoContext shortVideoContext8 = c0gl9.LIZJ;
                            if (shortVideoContext8 != null && (editReportModel3 = shortVideoContext8.getEditReportModel()) != null) {
                                creativeRecommendmobModel = editReportModel3.getCreativeRecommendmobModel();
                            }
                            ShortVideoContext shortVideoContext9 = c0gl9.LIZJ;
                            if (shortVideoContext9 != null && (editReportModel2 = shortVideoContext9.getEditReportModel()) != null) {
                                shootEnterFrom = editReportModel2.getShootEnterFrom();
                            }
                            ShortVideoContext shortVideoContext10 = c0gl9.LIZJ;
                            if (shortVideoContext10 == null || (strLIZIZ = shortVideoContext10.m6) == null) {
                                strLIZIZ = ((C20844016ah) C2268221DjV.LIZ().LJJJJIZL()).LIZIZ();
                            }
                            ShortVideoContext shortVideoContext11 = c0gl9.LIZJ;
                            if (shortVideoContext11 == null || (editReportModel = shortVideoContext11.getEditReportModel()) == null || (strLIZIZ2 = editReportModel.getFromGroupId()) == null) {
                                strLIZIZ2 = C1289670jYY.LIZIZ();
                            }
                            bundle.putParcelable("ai_creation_queue_mob_params", new AICreationQueueMobParams(shootWay, str12, strLJJ, str, enterFrom2, str13, aILoraScene, creativeRecommendmobModel, shootEnterFrom, strLIZIZ, strLIZIZ2, c0gl9.LJIIJJI, C0GJP.LIZLLL(), null, null, 4124672));
                            bundle.putParcelable("lora_custom_params", aICreationLoraCustomBusinessParams);
                            bundle.putBoolean("is_lora_ugc", true);
                            iAICreationQueueServiceAiCreationQueueService.goToAICreationQueueActivity(context2, bundle);
                        }
                    }
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
