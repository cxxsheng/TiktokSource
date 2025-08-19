package com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.viewholder;

import X.C13IG;
import android.view.View;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.MobEventParamsKey;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.TabLandGuideMobEvent;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.TabLandGuideStrategy;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.TabLandGuideTriggerEventType;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.viewholder.TabLandGuideVideoViewHolder$showTabGuideLanding$3$2", f = "TabLandGuideVideoViewHolder.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes36.dex */
public final class TabLandGuideVideoViewHolder$showTabGuideLanding$3$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ TabLandGuideTriggerEventType $consumerAction;
    public int label;
    public final /* synthetic */ TabLandGuideVideoViewHolder this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TabLandGuideVideoViewHolder$showTabGuideLanding$3$2(TabLandGuideVideoViewHolder tabLandGuideVideoViewHolder, TabLandGuideTriggerEventType tabLandGuideTriggerEventType, Continuation<? super TabLandGuideVideoViewHolder$showTabGuideLanding$3$2> continuation) {
        super(2, continuation);
        this.this$0 = tabLandGuideVideoViewHolder;
        this.$consumerAction = tabLandGuideTriggerEventType;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TabLandGuideVideoViewHolder$showTabGuideLanding$3$2(this.this$0, this.$consumerAction, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String aid;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            Lazy lazy = TabLandGuideStrategy.LIZ;
            String strLJFF = this.this$0.m4.LJFF();
            if (strLJFF != null) {
                ((HashMap) TabLandGuideStrategy.LJ.getValue()).put(strLJFF, Boolean.TRUE);
            }
            TabLandGuideVideoViewHolder tabLandGuideVideoViewHolder = this.this$0;
            tabLandGuideVideoViewHolder.n4 = this.$consumerAction;
            View view = tabLandGuideVideoViewHolder.p4;
            Aweme aweme = tabLandGuideVideoViewHolder.mAweme;
            String value = TabLandGuideMobEvent.Show.getValue();
            String strLJFF2 = this.this$0.m4.LJFF();
            Aweme aweme2 = this.this$0.mAweme;
            String authorUid = null;
            if (aweme2 != null) {
                aid = aweme2.getAid();
            } else {
                aid = null;
            }
            Aweme aweme3 = this.this$0.mAweme;
            if (aweme3 != null) {
                authorUid = aweme3.getAuthorUid();
            }
            C13IG.LIZ(view, aweme, this.$consumerAction, value, strLJFF2, aid, authorUid, this.this$0.w4, MobEventParamsKey.TransTypeBtn.getValue());
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
