package com.ss.android.ugc.aweme.tools.draftui.drafttrans.nle;

import androidx.core.view.MotionEventCompat;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.draftui.drafttrans.nle.NLEDraftTransfer$transferDraft$2", f = "NLEDraftTransfer.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_12}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
public final class NLEDraftTransfer$transferDraft$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
    public final /* synthetic */ AwemeDraft $draft;
    public final /* synthetic */ boolean $isSamePlatform;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NLEDraftTransfer$transferDraft$2(AwemeDraft awemeDraft, boolean z, Continuation<? super NLEDraftTransfer$transferDraft$2> continuation) {
        super(2, continuation);
        this.$draft = awemeDraft;
        this.$isSamePlatform = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NLEDraftTransfer$transferDraft$2(this.$draft, this.$isSamePlatform, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:308:0x070e  */
    /* JADX WARN: Removed duplicated region for block: B:311:0x0747  */
    /* JADX WARN: Removed duplicated region for block: B:348:0x02da A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:352:0x025a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:385:0x03fd A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:394:0x04e9 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:401:0x05ab A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:405:0x0341 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:412:0x0341 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:419:0x0341 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:464:0x0690 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:467:0x0627 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x018c  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r27) {
        /*
            Method dump skipped, instructions count: 1896
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.draftui.drafttrans.nle.NLEDraftTransfer$transferDraft$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
