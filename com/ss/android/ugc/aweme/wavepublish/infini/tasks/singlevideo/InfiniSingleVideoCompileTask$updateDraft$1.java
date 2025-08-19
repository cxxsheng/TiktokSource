package com.ss.android.ugc.aweme.wavepublish.infini.tasks.singlevideo;

import X.C0GGK;
import X.C2268221DjV;
import X.C416000GCt;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.model.DraftSaveFrom;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.draft.model.SaveRequest;
import com.ss.android.ugc.aweme.services.external.draft.model.SaveRequestKt;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.tools.draft.service.DraftServiceOld;
import com.ss.android.ugc.aweme.tools.draft.service2.DraftSaveService;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS5S1010000_9;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes2.dex */
public final class InfiniSingleVideoCompileTask$updateDraft$1 extends Lambda implements Function0<Unit> {
    public final /* synthetic */ CreationData $creationData;
    public final /* synthetic */ boolean $publishPhaseIsAfterSynthesis;
    public final /* synthetic */ String $synthesisProductHash;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniSingleVideoCompileTask$updateDraft$1(CreationData creationData, boolean z, String str) {
        super(0);
        this.$creationData = creationData;
        this.$publishPhaseIsAfterSynthesis = z;
        this.$synthesisProductHash = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        String draftPrimaryKey = this.$creationData.getDraftPrimaryKey();
        if (draftPrimaryKey == null && (draftPrimaryKey = this.$creationData.getEditContextModel().getCreationId()) == null) {
            draftPrimaryKey = "";
        }
        if (!TextUtils.isEmpty(draftPrimaryKey)) {
            if (!C416000GCt.LIZ()) {
                AwemeDraft awemeDraftQueryDraft = ((IExternalService) ServiceManagerExt.asyncService(Reflection.getOrCreateKotlinClass(IExternalService.class)).ensureReady()).draftService().queryDraft(1, draftPrimaryKey);
                if (awemeDraftQueryDraft != null) {
                    awemeDraftQueryDraft.LJLJLJ().setPublishPhaseIsAfterSynthesis(this.$publishPhaseIsAfterSynthesis);
                    awemeDraftQueryDraft.LJLJLJ().setSynthesisProductHash(this.$synthesisProductHash);
                    C2268221DjV.LIZ().LJJIIZ();
                    DraftServiceOld.LIZ.LJ(DraftSaveFrom.UPDATE_SYS.getUniqueCode(), null, awemeDraftQueryDraft);
                }
            } else {
                BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), null, new AnonymousClass1(draftPrimaryKey, this.$publishPhaseIsAfterSynthesis, this.$synthesisProductHash, null), 2, null);
            }
        }
        return Unit.INSTANCE;
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.wavepublish.infini.tasks.singlevideo.InfiniSingleVideoCompileTask$updateDraft$1$1", f = "InfiniSingleVideoCompileTask.kt", i = {}, l = {974}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.wavepublish.infini.tasks.singlevideo.InfiniSingleVideoCompileTask$updateDraft$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ boolean $publishPhaseIsAfterSynthesis;
        public final /* synthetic */ String $queryKey;
        public final /* synthetic */ String $synthesisProductHash;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str, boolean z, String str2, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$queryKey = str;
            this.$publishPhaseIsAfterSynthesis = z;
            this.$synthesisProductHash = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$queryKey, this.$publishPhaseIsAfterSynthesis, this.$synthesisProductHash, continuation);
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
                    ((Result) obj).m1875unboximpl();
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                C2268221DjV.LIZ().LJJLIIIJL();
                DraftSaveService draftSaveService = C0GGK.LIZIZ;
                String str = this.$queryKey;
                SaveRequest saveRequestSave = SaveRequestKt.save(DraftSaveFrom.UPDATE_SYS, new ALambdaS5S1010000_9(this.$publishPhaseIsAfterSynthesis, this.$synthesisProductHash, 3));
                this.label = 1;
                if (draftSaveService.mo962updateDraft0E7RQCE(str, saveRequestSave, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }
}
