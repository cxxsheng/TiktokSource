package com.ss.android.ugc.aweme.tools.external.forward;

import android.content.Context;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.share_story.VideoShareToDailyListener;
import com.ss.ugc.aweme.sharetostory.ShareVideoToStoryModel;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.external.forward.AwemeShareVideoComposerKt$startShareVideo$2$1$1", f = "AwemeShareVideoComposer.kt", i = {}, l = {492, 499}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class AwemeShareVideoComposerKt$startShareVideo$2$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Aweme $aweme;
    public final /* synthetic */ VideoShareToDailyListener $callback;
    public final /* synthetic */ Context $context;
    public final /* synthetic */ String $enterFrom;
    public final /* synthetic */ String $enterMethod;
    public final /* synthetic */ boolean $isFromLongClick;
    public final /* synthetic */ ShareVideoToStoryModel $modelForSilentPublish;
    public final /* synthetic */ IExternalService $this_apply;
    public final /* synthetic */ Pair<Float, Float> $videoSize;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AwemeShareVideoComposerKt$startShareVideo$2$1$1(Aweme aweme, ShareVideoToStoryModel shareVideoToStoryModel, IExternalService iExternalService, Context context, Pair<Float, Float> pair, VideoShareToDailyListener videoShareToDailyListener, String str, String str2, boolean z, Continuation<? super AwemeShareVideoComposerKt$startShareVideo$2$1$1> continuation) {
        super(2, continuation);
        this.$aweme = aweme;
        this.$modelForSilentPublish = shareVideoToStoryModel;
        this.$this_apply = iExternalService;
        this.$context = context;
        this.$videoSize = pair;
        this.$callback = videoShareToDailyListener;
        this.$enterFrom = str;
        this.$enterMethod = str2;
        this.$isFromLongClick = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AwemeShareVideoComposerKt$startShareVideo$2$1$1(this.$aweme, this.$modelForSilentPublish, this.$this_apply, this.$context, this.$videoSize, this.$callback, this.$enterFrom, this.$enterMethod, this.$isFromLongClick, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00c8 A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            r14 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r14.label
            r4 = 2
            r3 = 1
            if (r1 == 0) goto L16
            if (r1 == r3) goto Lc9
            if (r1 == r4) goto Lc9
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L16:
            kotlin.ResultKt.throwOnFailure(r15)
            com.ss.android.ugc.aweme.feed.model.Aweme r1 = r14.$aweme
            boolean r1 = X.C21629519e6.LJJJLL(r1)
            if (r1 != 0) goto L97
            com.ss.ugc.aweme.sharetostory.ShareVideoToStoryModel r1 = r14.$modelForSilentPublish
            boolean r1 = X.C0L8Y.LJFF(r1)
            if (r1 != 0) goto L97
            com.ss.android.ugc.aweme.feed.model.Aweme r2 = r14.$aweme
            java.lang.String r1 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r1)
            boolean r1 = X.C21629519e6.LJJJJZI(r2)
            if (r1 != 0) goto L97
            com.ss.ugc.aweme.sharetostory.ShareVideoToStoryModel r1 = r14.$modelForSilentPublish
            com.ss.ugc.aweme.creation.BizData r1 = r1.getBizdata()
            if (r1 == 0) goto L52
            java.lang.String r2 = r1.getShootWay()
            if (r2 == 0) goto L52
            int r1 = r2.length()
            if (r1 == 0) goto L52
            java.lang.String r1 = "others_share"
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r1)
            if (r1 == 0) goto L97
        L52:
            r13 = 1
        L53:
            java.lang.String r6 = ""
            if (r13 == 0) goto L99
            com.ss.android.ugc.aweme.feed.model.Aweme r1 = r14.$aweme
            boolean r1 = X.C0L84.LIZ(r1)
            if (r1 == 0) goto L99
            com.ss.android.ugc.aweme.services.IExternalService r1 = r14.$this_apply
            com.ss.android.ugc.aweme.services.external.IABTestService r1 = r1.abTestService()
            boolean r1 = r1.shareStoryNewArchV2SupportNonCompile()
            if (r1 == 0) goto L99
            com.ss.android.ugc.aweme.services.IExternalService r1 = r14.$this_apply
            com.ss.android.ugc.aweme.services.share_story.IShareStoryService r1 = r1.shareStoryService()
            com.ss.android.ugc.aweme.services.share_story.services.IDynamicLayoutService r5 = r1.dynamicLayoutService()
            android.content.Context r4 = r14.$context
            com.ss.android.ugc.aweme.feed.model.Aweme r2 = r14.$aweme
            kotlin.Pair<java.lang.Float, java.lang.Float> r1 = r14.$videoSize
            kotlinx.coroutines.flow.Flow r1 = r5.getFeedShareLayout(r4, r2, r1, r6)
            X.0L8j r4 = new X.0L8j
            com.ss.ugc.aweme.sharetostory.ShareVideoToStoryModel r5 = r14.$modelForSilentPublish
            com.ss.android.ugc.aweme.feed.model.Aweme r6 = r14.$aweme
            android.content.Context r7 = r14.$context
            com.ss.android.ugc.aweme.services.share_story.VideoShareToDailyListener r8 = r14.$callback
            java.lang.String r9 = r14.$enterFrom
            r4.<init>()
            r14.label = r3
            java.lang.Object r1 = r1.collect(r4, r14)
            if (r1 != r0) goto Lcc
            return r0
        L97:
            r13 = 0
            goto L53
        L99:
            com.ss.android.ugc.aweme.services.IExternalService r1 = r14.$this_apply
            com.ss.android.ugc.aweme.services.share_story.IShareStoryService r1 = r1.shareStoryService()
            com.ss.android.ugc.aweme.services.share_story.services.IDynamicLayoutService r5 = r1.dynamicLayoutService()
            android.content.Context r3 = r14.$context
            com.ss.android.ugc.aweme.feed.model.Aweme r2 = r14.$aweme
            kotlin.Pair<java.lang.Float, java.lang.Float> r1 = r14.$videoSize
            kotlinx.coroutines.flow.Flow r1 = r5.getFeedShareLayout(r3, r2, r1, r6)
            X.0L8l r5 = new X.0L8l
            com.ss.ugc.aweme.sharetostory.ShareVideoToStoryModel r9 = r14.$modelForSilentPublish
            com.ss.android.ugc.aweme.feed.model.Aweme r7 = r14.$aweme
            android.content.Context r6 = r14.$context
            com.ss.android.ugc.aweme.services.share_story.VideoShareToDailyListener r8 = r14.$callback
            java.lang.String r10 = r14.$enterFrom
            java.lang.String r11 = r14.$enterMethod
            boolean r12 = r14.$isFromLongClick
            r5.<init>(r6, r7, r8, r9, r10, r11, r12, r13)
            r14.label = r4
            java.lang.Object r1 = r1.collect(r5, r14)
            if (r1 != r0) goto Lcc
            return r0
        Lc9:
            kotlin.ResultKt.throwOnFailure(r15)
        Lcc:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.external.forward.AwemeShareVideoComposerKt$startShareVideo$2$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
