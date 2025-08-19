package com.ss.android.ugc.aweme.feed.danmaku.ui;

import android.view.View;
import com.bytedance.ies.ezlist.paging.EzPagingEvent;
import com.ss.android.ugc.aweme.feed.danmaku.model.DanmakuStruct;
import com.ss.android.ugc.aweme.o.focusplay.OScrollStateHelper;
import com.ss.android.ugc.aweme.o.focusplay.common.CardContextState;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@DebugMetadata(c = "com.ss.android.ugc.aweme.feed.danmaku.ui.DanmakuListDelegatePanel$onViewCreated$3", f = "DanmakuListDelegatePanel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes14.dex */
public final class DanmakuListDelegatePanel$onViewCreated$3 extends SuspendLambda implements Function2<EzPagingEvent.Success<DanmakuStruct>, Continuation<? super Unit>, Object> {
    public final /* synthetic */ View $view;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ DanmakuListDelegatePanel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DanmakuListDelegatePanel$onViewCreated$3(DanmakuListDelegatePanel danmakuListDelegatePanel, View view, Continuation<? super DanmakuListDelegatePanel$onViewCreated$3> continuation) {
        super(2, continuation);
        this.this$0 = danmakuListDelegatePanel;
        this.$view = view;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        DanmakuListDelegatePanel$onViewCreated$3 danmakuListDelegatePanel$onViewCreated$3 = new DanmakuListDelegatePanel$onViewCreated$3(this.this$0, this.$view, continuation);
        danmakuListDelegatePanel$onViewCreated$3.L$0 = obj;
        return danmakuListDelegatePanel$onViewCreated$3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(EzPagingEvent.Success<DanmakuStruct> success, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(success, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            EzPagingEvent.Success success = (EzPagingEvent.Success) this.L$0;
            if (success instanceof EzPagingEvent.Success.Refresh) {
                EzPagingEvent.Success.Refresh refresh = (EzPagingEvent.Success.Refresh) success;
                if (refresh.getData().size() < 50 && !refresh.LJ) {
                    DanmakuListDelegatePanel danmakuListDelegatePanel = this.this$0;
                    View view = this.$view;
                    String strValueOf = String.valueOf(refresh.getData().size());
                    danmakuListDelegatePanel.getClass();
                    DanmakuListDelegatePanel.LJII(view, strValueOf);
                }
            }
            OScrollStateHelper oScrollStateHelper = this.this$0.l;
            if (oScrollStateHelper != null) {
                oScrollStateHelper.LIZLLL(CardContextState.TriggerReason.DATA_CHANGE);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
