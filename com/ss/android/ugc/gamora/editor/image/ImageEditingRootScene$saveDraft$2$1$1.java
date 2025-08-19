package com.ss.android.ugc.gamora.editor.image;

import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.ugc.aweme.AwemeDraftModel;
import com.ss.ugc.aweme.creative.ChallengeModel;
import java.util.ArrayList;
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

@DebugMetadata(c = "com.ss.android.ugc.gamora.editor.image.ImageEditingRootScene$saveDraft$2$1$1", f = "ImageEditingRootScene.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class ImageEditingRootScene$saveDraft$2$1$1 extends SuspendLambda implements Function2<AwemeDraft, Continuation<? super Unit>, Object> {
    public final /* synthetic */ ArrayList<AVChallenge> $challenges;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImageEditingRootScene$saveDraft$2$1$1(ArrayList<AVChallenge> arrayList, Continuation<? super ImageEditingRootScene$saveDraft$2$1$1> continuation) {
        super(2, continuation);
        this.$challenges = arrayList;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ImageEditingRootScene$saveDraft$2$1$1 imageEditingRootScene$saveDraft$2$1$1 = new ImageEditingRootScene$saveDraft$2$1$1(this.$challenges, continuation);
        imageEditingRootScene$saveDraft$2$1$1.L$0 = obj;
        return imageEditingRootScene$saveDraft$2$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(AwemeDraft awemeDraft, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(awemeDraft, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ChallengeModel challenge;
        List<AVChallenge> challengeList;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            AwemeDraft awemeDraft = (AwemeDraft) this.L$0;
            ArrayList<AVChallenge> arrayList = this.$challenges;
            if (awemeDraft.LJJIJ().getChallenge() == null) {
                awemeDraft.LJJIJ().setChallenge(new ChallengeModel(null, null, null, new ArrayList(), new ArrayList()));
            }
            AwemeDraftModel awemeDraftModelLJJIJ = awemeDraft.LJJIJ();
            if (awemeDraftModelLJJIJ != null && (challenge = awemeDraftModelLJJIJ.getChallenge()) != null && (challengeList = challenge.getChallengeList()) != null) {
                Boxing.boxBoolean(challengeList.addAll(arrayList));
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
