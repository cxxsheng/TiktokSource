package com.ss.android.ugc.aweme.emoji.emoticonpanel.panel;

import X.C1741150vIk;
import android.content.res.Resources;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

@DebugMetadata(c = "com.ss.android.ugc.aweme.emoji.emoticonpanel.panel.PanelPager$observeEvent$2", f = "PanelPager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes29.dex */
public final class PanelPager$observeEvent$2 extends SuspendLambda implements Function2<C1741150vIk, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ PanelPager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PanelPager$observeEvent$2(PanelPager panelPager, Continuation<? super PanelPager$observeEvent$2> continuation) {
        super(2, continuation);
        this.this$0 = panelPager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        PanelPager$observeEvent$2 panelPager$observeEvent$2 = new PanelPager$observeEvent$2(this.this$0, continuation);
        panelPager$observeEvent$2.L$0 = obj;
        return panelPager$observeEvent$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(C1741150vIk c1741150vIk, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(c1741150vIk, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Resources.NotFoundException {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            C1741150vIk c1741150vIk = (C1741150vIk) this.L$0;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("changeTabFlow-onEach: ");
            sb.append(c1741150vIk);
            sb.append(", currentPage=");
            sb.append(this.this$0.LJ);
            IMLog.LIZIZ("PanelPager", StringBuilderCache.release(sb));
            if (Intrinsics.areEqual(this.this$0.LJ, c1741150vIk.LIZ) && this.this$0.LIZLLL.getCurrentItem() == c1741150vIk.LIZ.LJIJJ) {
                IMLog.LIZIZ("PanelPager", "changePageEvent-onEach page not change");
                return Unit.INSTANCE;
            }
            int iLJJI = this.this$0.LIZ().LJJI(c1741150vIk.LIZ);
            if (iLJJI != -1) {
                PanelPager panelPager = this.this$0;
                panelPager.LJII = c1741150vIk.LIZIZ;
                if (iLJJI == panelPager.LIZLLL.getCurrentItem()) {
                    this.this$0.LIZJ(c1741150vIk.LIZ, iLJJI);
                } else {
                    this.this$0.LIZLLL.setCurrentItem(iLJJI, false);
                }
                this.this$0.LJII = null;
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("changeTabFlow onEach error, position =-1 ,event=");
                sb2.append(c1741150vIk);
                IMLog.e("PanelPager", StringBuilderCache.release(sb2));
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
