package com.ss.android.ugc.aweme.playlet.commonfeed;

import X.C1697090u9g;
import X.InterfaceC1659530tB6;
import com.GlobalProxyLancet;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel;
import com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.playlet.commonfeed.PlayletFeedInsertAdComponent$tryShowSwipeUpGuide$1", f = "PlayletFeedInsertAdComponent.kt", i = {}, l = {476}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class PlayletFeedInsertAdComponent$tryShowSwipeUpGuide$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ PlayletFeedInsertAdComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayletFeedInsertAdComponent$tryShowSwipeUpGuide$1(PlayletFeedInsertAdComponent playletFeedInsertAdComponent, Continuation<? super PlayletFeedInsertAdComponent$tryShowSwipeUpGuide$1> continuation) {
        super(2, continuation);
        this.this$0 = playletFeedInsertAdComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PlayletFeedInsertAdComponent$tryShowSwipeUpGuide$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        DialogShowingManager dialogShowingManager;
        BaseListFragmentPanel baseListFragmentPanel;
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
            this.label = 1;
            if (DelayKt.delay(1000L, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        if (!PopViewManager.LJFF().isEmpty()) {
            return Unit.INSTANCE;
        }
        DialogShowingManager dialogShowingManager2 = (DialogShowingManager) this.this$0.f11622t.getValue();
        if ((dialogShowingManager2 != null && dialogShowingManager2.isAnyDialogShowing(true)) || ((dialogShowingManager = (DialogShowingManager) this.this$0.f11622t.getValue()) != null && dialogShowingManager.isAnyPanelShowing(true))) {
            return Unit.INSTANCE;
        }
        InterfaceC1659530tB6 interfaceC1659530tB6 = this.this$0.a;
        if ((interfaceC1659530tB6 instanceof BaseListFragmentPanel) && (baseListFragmentPanel = (BaseListFragmentPanel) interfaceC1659530tB6) != null) {
            baseListFragmentPanel.showStrengthenGuideInternal(13);
        }
        C1697090u9g.LJIILJJIL(this.this$0.getEventType(), "gesture_skip_ad_show", null, this.this$0.getCurrentAweme(), null);
        this.this$0.getClass();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("playlet_feed_insert_ad_guide_shown", 1).storeBoolean("has_guide_shown", true);
        this.this$0.s = true;
        return Unit.INSTANCE;
    }
}
