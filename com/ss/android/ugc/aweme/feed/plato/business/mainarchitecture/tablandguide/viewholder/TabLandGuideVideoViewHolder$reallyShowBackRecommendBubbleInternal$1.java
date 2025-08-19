package com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.viewholder;

import X.C13IC;
import X.C13IG;
import X.C20035813Kv;
import android.view.View;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.MobEventParamsKey;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.TabLandGuideMobEvent;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.viewholder.TabLandGuideVideoViewHolder$reallyShowBackRecommendBubbleInternal$1", f = "TabLandGuideVideoViewHolder.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes36.dex */
public final class TabLandGuideVideoViewHolder$reallyShowBackRecommendBubbleInternal$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ TabLandGuideVideoViewHolder this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TabLandGuideVideoViewHolder$reallyShowBackRecommendBubbleInternal$1(TabLandGuideVideoViewHolder tabLandGuideVideoViewHolder, Continuation<? super TabLandGuideVideoViewHolder$reallyShowBackRecommendBubbleInternal$1> continuation) {
        super(2, continuation);
        this.this$0 = tabLandGuideVideoViewHolder;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TabLandGuideVideoViewHolder$reallyShowBackRecommendBubbleInternal$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String strLJFF;
        String aid;
        String authorUid;
        Aweme aweme;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            TabLandGuideVideoViewHolder tabLandGuideVideoViewHolder = this.this$0;
            View view = tabLandGuideVideoViewHolder.p4;
            Aweme aweme2 = tabLandGuideVideoViewHolder.mAweme;
            String value = TabLandGuideMobEvent.Show.getValue();
            C20035813Kv c20035813Kv = this.this$0.m4;
            String aid2 = null;
            if (c20035813Kv != null) {
                strLJFF = c20035813Kv.LJFF();
            } else {
                strLJFF = null;
            }
            Aweme aweme3 = this.this$0.mAweme;
            if (aweme3 != null) {
                aid = aweme3.getAid();
            } else {
                aid = null;
            }
            Aweme aweme4 = this.this$0.mAweme;
            if (aweme4 != null) {
                authorUid = aweme4.getAuthorUid();
            } else {
                authorUid = null;
            }
            C13IG.LIZ(view, aweme2, null, value, strLJFF, aid, authorUid, this.this$0.w4, MobEventParamsKey.TransTypeBubble.getValue());
            VideoItemParams videoItemParams = this.this$0.getVideoItemParams();
            if (videoItemParams != null && (aweme = videoItemParams.getAweme()) != null) {
                aid2 = aweme.getAid();
            }
            EventBusWrapper.post(new C13IC(aid2, this.this$0.w4));
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
