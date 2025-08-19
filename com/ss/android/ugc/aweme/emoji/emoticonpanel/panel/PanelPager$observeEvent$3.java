package com.ss.android.ugc.aweme.emoji.emoticonpanel.panel;

import X.C345001Fl;
import android.content.res.Resources;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.emoji.views.SwipeControlledViewPager;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@DebugMetadata(c = "com.ss.android.ugc.aweme.emoji.emoticonpanel.panel.PanelPager$observeEvent$3", f = "PanelPager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes29.dex */
public final class PanelPager$observeEvent$3 extends SuspendLambda implements Function2<C345001Fl, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ PanelPager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PanelPager$observeEvent$3(PanelPager panelPager, Continuation<? super PanelPager$observeEvent$3> continuation) {
        super(2, continuation);
        this.this$0 = panelPager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        PanelPager$observeEvent$3 panelPager$observeEvent$3 = new PanelPager$observeEvent$3(this.this$0, continuation);
        panelPager$observeEvent$3.L$0 = obj;
        return panelPager$observeEvent$3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(C345001Fl c345001Fl, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(c345001Fl, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Resources.NotFoundException {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            Object obj2 = this.L$0;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("refreshPager-onEach: ");
            sb.append(obj2);
            sb.append(", currentPage=");
            sb.append(this.this$0.LJ);
            IMLog.LIZIZ("PanelPager", StringBuilderCache.release(sb));
            PanelPager panelPager = this.this$0;
            panelPager.LIZ().notifyDataSetChanged();
            SwipeControlledViewPager swipeControlledViewPager = panelPager.LIZLLL;
            swipeControlledViewPager.setCurrentItem(swipeControlledViewPager.getCurrentItem(), false);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
