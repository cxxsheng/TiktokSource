package com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler;

import X.C1382560lyN;
import X.C1382590lyQ;
import X.C1383070lzC;
import X.C755520Tdb;
import X.C765500Tth;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.tools.draftui.drafttrans.core.TransMarkProcessor;
import com.ss.android.ugc.aweme.tools.draftui.drafttrans.nle.NLEDraftReceiver;
import java.io.IOException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.Charsets;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler.DraftReceiverTransDataHandler$handleSendDraftJsonAction$2", f = "DraftTransDataHandler.kt", i = {0}, l = {LivePhotoEditExperiments.DEFAULT}, m = "invokeSuspend", n = {"nleDraftContent"}, s = {"L$0"})
/* loaded from: classes24.dex */
public final class DraftReceiverTransDataHandler$handleSendDraftJsonAction$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C1382590lyQ $header;
    public Object L$0;
    public int label;
    public final /* synthetic */ DraftReceiverTransDataHandler this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DraftReceiverTransDataHandler$handleSendDraftJsonAction$2(C1382590lyQ c1382590lyQ, DraftReceiverTransDataHandler draftReceiverTransDataHandler, Continuation<? super DraftReceiverTransDataHandler$handleSendDraftJsonAction$2> continuation) {
        super(2, continuation);
        this.$header = c1382590lyQ;
        this.this$0 = draftReceiverTransDataHandler;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DraftReceiverTransDataHandler$handleSendDraftJsonAction$2(this.$header, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws IOException {
        boolean z;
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
            int iLIZ = (int) this.$header.LIZ();
            byte[] bArr = new byte[iLIZ];
            C1383070lzC.LIZ(this.this$0.LIZIZ, bArr, 0, iLIZ);
            String str = new String(bArr, Charsets.UTF_8);
            DraftTransQrCodeContent draftTransQrCodeContent = this.this$0.LJFF.E;
            if (draftTransQrCodeContent != null && draftTransQrCodeContent.LIZIZ() == C765500Tth.LJ()) {
                z = true;
            } else {
                z = false;
            }
            NLEDraftReceiver nLEDraftReceiver = NLEDraftReceiver.LIZ;
            boolean z2 = this.this$0.LIZLLL;
            this.L$0 = str;
            this.label = 1;
            nLEDraftReceiver.getClass();
            obj = NLEDraftReceiver.LIZIZ(str, z2, z, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        AwemeDraft awemeDraft = (AwemeDraft) obj;
        new TransMarkProcessor(AwemeDraft.class, false, C755520Tdb.LIZIZ(awemeDraft), true).LIZIZ(awemeDraft);
        DraftReceiverTransDataHandler draftReceiverTransDataHandler = this.this$0;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AwemeDraft : ");
        sb.append(awemeDraft);
        String strRelease = StringBuilderCache.release(sb);
        draftReceiverTransDataHandler.getClass();
        C1382560lyN.LIZIZ("send_draft_json", strRelease);
        DraftTransViewModel draftTransViewModel = this.this$0.LJFF;
        draftTransViewModel.f13107m = awemeDraft;
        draftTransViewModel.Jl1(DraftTransStatus.RUNNING);
        return Unit.INSTANCE;
    }
}
