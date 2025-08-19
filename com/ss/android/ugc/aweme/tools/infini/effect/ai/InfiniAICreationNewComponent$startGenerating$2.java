package com.ss.android.ugc.aweme.tools.infini.effect.ai;

import X.C0GK4;
import X.C0GKB;
import X.C0GKO;
import X.C2274291DtI;
import X.C419290GPk;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCUGCLORAData;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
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
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAICreationNewComponent$startGenerating$2", f = "InfiniAICreationNewComponent.kt", i = {0, 2, 2, 3, 4, 5, 6}, l = {507, 533, 595, 596, 608, 622, 623, 624, 658}, m = "invokeSuspend", n = {"$this$launch", "$this$launch", "shouldUpdatePacksAfterRequest", "$this$launch", "$this$invokeSuspend_u24lambda_u243", "requestBlock", "postProcessEffect"}, s = {"L$0", "L$0", "I$0", "L$0", "L$1", "L$0", "L$0"})
/* loaded from: classes2.dex */
public final class InfiniAICreationNewComponent$startGenerating$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ boolean $clickRetry;
    public int I$0;
    public /* synthetic */ Object L$0;
    public Object L$1;
    public int label;
    public final /* synthetic */ InfiniAICreationNewComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniAICreationNewComponent$startGenerating$2(InfiniAICreationNewComponent infiniAICreationNewComponent, boolean z, Continuation<? super InfiniAICreationNewComponent$startGenerating$2> continuation) {
        super(2, continuation);
        this.this$0 = infiniAICreationNewComponent;
        this.$clickRetry = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        InfiniAICreationNewComponent$startGenerating$2 infiniAICreationNewComponent$startGenerating$2 = new InfiniAICreationNewComponent$startGenerating$2(this.this$0, this.$clickRetry, continuation);
        infiniAICreationNewComponent$startGenerating$2.L$0 = obj;
        return infiniAICreationNewComponent$startGenerating$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAICreationNewComponent$startGenerating$2$4", f = "InfiniAICreationNewComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAICreationNewComponent$startGenerating$2$4, reason: invalid class name */
    public static final class AnonymousClass4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ C0GK4 $geneData;
        public final /* synthetic */ Effect $postProcessEffect;
        public int label;
        public final /* synthetic */ InfiniAICreationNewComponent this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass4(Effect effect, C0GK4 c0gk4, InfiniAICreationNewComponent infiniAICreationNewComponent, Continuation<? super AnonymousClass4> continuation) {
            super(2, continuation);
            this.$postProcessEffect = effect;
            this.$geneData = c0gk4;
            this.this$0 = infiniAICreationNewComponent;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass4(this.$postProcessEffect, this.$geneData, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C0GK4 c0gk4;
            String originalImagePath;
            int modelUserType;
            AIGCUGCLORAData ugcLoraData;
            AIGCUGCLORAData ugcLoraData2;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                if (this.$postProcessEffect != null && (c0gk4 = this.$geneData) != null) {
                    List<String> listLJFF = c0gk4.LJFF();
                    if (listLJFF != null && !listLJFF.isEmpty()) {
                        C0GKB c0gkbX0 = this.this$0.x0();
                        if (c0gkbX0 != null) {
                            AICreationEditModel aiCreationEditModel = this.this$0.b.LIZ.getAiCreationEditModel();
                            String str = "";
                            if (aiCreationEditModel == null || (ugcLoraData2 = aiCreationEditModel.getUgcLoraData()) == null || (originalImagePath = ugcLoraData2.getOriginalImagePath()) == null) {
                                originalImagePath = "";
                            }
                            String str2 = listLJFF.get(0);
                            String strLJI = this.$geneData.LJI();
                            if (strLJI != null) {
                                str = strLJI;
                            }
                            AICreationEditModel aiCreationEditModel2 = this.this$0.b.LIZ.getAiCreationEditModel();
                            if (aiCreationEditModel2 != null && (ugcLoraData = aiCreationEditModel2.getUgcLoraData()) != null) {
                                modelUserType = ugcLoraData.getModelUserType();
                            } else {
                                modelUserType = -1;
                            }
                            c0gkbX0.BA0(new C0GKO(originalImagePath, str2, str, modelUserType));
                        }
                        C0GKB c0gkbX02 = this.this$0.x0();
                        if (c0gkbX02 != null) {
                            c0gkbX02.Uo0(this.$postProcessEffect);
                        }
                        InfiniAICreationNewComponent infiniAICreationNewComponent = this.this$0;
                        SynRequestStatus synRequestStatus = SynRequestStatus.SUCCESS;
                        synRequestStatus.setLoraData(this.$geneData);
                        InfiniAICreationNewComponent.n1(infiniAICreationNewComponent, synRequestStatus);
                    } else {
                        InfiniAICreationNewComponent infiniAICreationNewComponent2 = this.this$0;
                        SynRequestStatus synRequestStatus2 = SynRequestStatus.FAILURE;
                        C0GK4 c0gk42 = this.$geneData;
                        synRequestStatus2.setErrorMsg(C419290GPk.LIZ(C2274291DtI.LJ(infiniAICreationNewComponent2), String.valueOf(c0gk42.LIZJ()), c0gk42.LIZ()));
                        synRequestStatus2.setErrorCode(Boxing.boxInt(c0gk42.LIZJ()));
                        synRequestStatus2.setLoraData(c0gk42);
                        InfiniAICreationNewComponent.n1(infiniAICreationNewComponent2, synRequestStatus2);
                    }
                } else {
                    C0GK4 c0gk43 = this.$geneData;
                    if (c0gk43 != null) {
                        List<String> listLJFF2 = c0gk43.LJFF();
                        List<String> listLJ = this.$geneData.LJ();
                        if (listLJFF2 != null && !listLJFF2.isEmpty() && listLJ != null && !listLJ.isEmpty()) {
                            InfiniAICreationNewComponent infiniAICreationNewComponent3 = this.this$0;
                            SynRequestStatus synRequestStatus3 = SynRequestStatus.SUCCESS;
                            synRequestStatus3.setLoraData(this.$geneData);
                            InfiniAICreationNewComponent.n1(infiniAICreationNewComponent3, synRequestStatus3);
                            this.this$0.g1(null, listLJFF2, listLJ);
                        } else {
                            InfiniAICreationNewComponent infiniAICreationNewComponent4 = this.this$0;
                            SynRequestStatus synRequestStatus4 = SynRequestStatus.FAILURE;
                            C0GK4 c0gk44 = this.$geneData;
                            synRequestStatus4.setErrorMsg(C419290GPk.LIZ(C2274291DtI.LJ(infiniAICreationNewComponent4), String.valueOf(c0gk44.LIZJ()), c0gk44.LIZ()));
                            synRequestStatus4.setErrorCode(Boxing.boxInt(c0gk44.LIZJ()));
                            synRequestStatus4.setLoraData(c0gk44);
                            InfiniAICreationNewComponent.n1(infiniAICreationNewComponent4, synRequestStatus4);
                        }
                    } else {
                        InfiniAICreationNewComponent infiniAICreationNewComponent5 = this.this$0;
                        SynRequestStatus synRequestStatus5 = SynRequestStatus.FAILURE;
                        synRequestStatus5.setErrorMsg(C419290GPk.LIZ(C2274291DtI.LJ(infiniAICreationNewComponent5), null, null));
                        synRequestStatus5.setErrorCode(null);
                        synRequestStatus5.setLoraData(c0gk43);
                        InfiniAICreationNewComponent.n1(infiniAICreationNewComponent5, synRequestStatus5);
                    }
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAICreationNewComponent$startGenerating$2$1", f = "InfiniAICreationNewComponent.kt", i = {0, 0, 0}, l = {560}, m = "invokeSuspend", n = {"taskInfo", "effectExtra", "resultPath"}, s = {"L$0", "L$1", "L$2"})
    /* renamed from: com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAICreationNewComponent$startGenerating$2$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Deferred<Effect> $postProcessEffectBlock;
        public Object L$0;
        public Object L$1;
        public Object L$2;
        public int label;
        public final /* synthetic */ InfiniAICreationNewComponent this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(InfiniAICreationNewComponent infiniAICreationNewComponent, Deferred<? extends Effect> deferred, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = infiniAICreationNewComponent;
            this.$postProcessEffectBlock = deferred;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$postProcessEffectBlock, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:117:0x0226 A[PHI: r11
          0x0226: PHI (r11v14 java.lang.String) = (r11v5 java.lang.String), (r11v15 java.lang.String) binds: [B:150:0x02d8, B:116:0x0222] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:119:0x0232  */
        /* JADX WARN: Removed duplicated region for block: B:122:0x023c  */
        /* JADX WARN: Removed duplicated region for block: B:127:0x025c  */
        /* JADX WARN: Removed duplicated region for block: B:148:0x02d3  */
        /* JADX WARN: Removed duplicated region for block: B:153:0x02de A[PHI: r11
          0x02de: PHI (r11v6 java.lang.String) = (r11v4 java.lang.String), (r11v14 java.lang.String) binds: [B:147:0x02d1, B:118:0x0230] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:155:0x02e4  */
        /* JADX WARN: Removed duplicated region for block: B:40:0x00ae  */
        /* JADX WARN: Removed duplicated region for block: B:9:0x0028  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r18) {
            /*
                Method dump skipped, instructions count: 751
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAICreationNewComponent$startGenerating$2.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0153 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x019c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01e3 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01ff A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0200  */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r6v5 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            Method dump skipped, instructions count: 582
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAICreationNewComponent$startGenerating$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
