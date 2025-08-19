package com.ss.android.ugc.aweme.xtab.newtab.component;

import X.C0APH;
import X.C932900aH7;
import X.C933440aHz;
import com.ss.android.ugc.aweme.xtab.newtab.view.LiveChannelMultiTabView;
import java.util.ArrayList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@DebugMetadata(c = "com.ss.android.ugc.aweme.xtab.newtab.component.LiveMultiTabComponent$observeData$2", f = "LiveMultiTabComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes16.dex */
public final class LiveMultiTabComponent$observeData$2 extends SuspendLambda implements Function2<C932900aH7, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ LiveMultiTabComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveMultiTabComponent$observeData$2(LiveMultiTabComponent liveMultiTabComponent, Continuation<? super LiveMultiTabComponent$observeData$2> continuation) {
        super(2, continuation);
        this.this$0 = liveMultiTabComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        LiveMultiTabComponent$observeData$2 liveMultiTabComponent$observeData$2 = new LiveMultiTabComponent$observeData$2(this.this$0, continuation);
        liveMultiTabComponent$observeData$2.L$0 = obj;
        return liveMultiTabComponent$observeData$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(C932900aH7 c932900aH7, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(c932900aH7, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        List<C0APH> list;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            C932900aH7 c932900aH7 = (C932900aH7) this.L$0;
            boolean z = false;
            if (c932900aH7 != null) {
                if (c932900aH7.LIZIZ) {
                    return Unit.INSTANCE;
                }
                if (c932900aH7.LIZJ) {
                    z = true;
                }
            }
            if (z) {
                LiveMultiTabComponent liveMultiTabComponent = this.this$0;
                List<C0APH> list2 = liveMultiTabComponent.i;
                C0APH c0aph = new C0APH();
                c0aph.LIZJ = "";
                c0aph.LJIIL = true;
                ((ArrayList) list2).add(c0aph);
                LiveChannelMultiTabView liveChannelMultiTabView = liveMultiTabComponent.h;
                if (liveChannelMultiTabView != null) {
                    liveChannelMultiTabView.LIZ("", liveMultiTabComponent.i);
                }
                C933440aHz c933440aHzLIZJ = this.this$0.LIZJ();
                if (c933440aHzLIZJ != null) {
                    c933440aHzLIZJ.bl1(3);
                }
                return Unit.INSTANCE;
            }
            ArrayList arrayList = new ArrayList();
            if (c932900aH7 != null && (list = c932900aH7.LIZ) != null) {
                arrayList.addAll(list);
            }
            ((ArrayList) this.this$0.i).clear();
            ((ArrayList) this.this$0.i).addAll(arrayList);
            LiveMultiTabComponent liveMultiTabComponent2 = this.this$0;
            LiveChannelMultiTabView liveChannelMultiTabView2 = liveMultiTabComponent2.h;
            if (liveChannelMultiTabView2 != null) {
                liveChannelMultiTabView2.LIZ(String.valueOf(liveMultiTabComponent2.d), arrayList);
            }
            C933440aHz c933440aHzLIZJ2 = this.this$0.LIZJ();
            if (c933440aHzLIZJ2 != null) {
                c933440aHzLIZJ2.bl1(3);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
