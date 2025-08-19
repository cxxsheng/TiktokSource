package com.ss.android.ugc.aweme.feed.danmaku.ui;

import X.C383960Eul;
import com.bytedance.ies.ezlist.paging.EzPagingLoadType;
import com.ss.android.ugc.aweme.feed.danmaku.model.DanmakuStruct;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@DebugMetadata(c = "com.ss.android.ugc.aweme.feed.danmaku.ui.DanmakuListDelegatePanel$observeListViewModel$3", f = "DanmakuListDelegatePanel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class DanmakuListDelegatePanel$observeListViewModel$3 extends SuspendLambda implements Function2<C383960Eul<DanmakuStruct>, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ DanmakuListDelegatePanel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DanmakuListDelegatePanel$observeListViewModel$3(DanmakuListDelegatePanel danmakuListDelegatePanel, Continuation<? super DanmakuListDelegatePanel$observeListViewModel$3> continuation) {
        super(2, continuation);
        this.this$0 = danmakuListDelegatePanel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        DanmakuListDelegatePanel$observeListViewModel$3 danmakuListDelegatePanel$observeListViewModel$3 = new DanmakuListDelegatePanel$observeListViewModel$3(this.this$0, continuation);
        danmakuListDelegatePanel$observeListViewModel$3.L$0 = obj;
        return danmakuListDelegatePanel$observeListViewModel$3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(C383960Eul<DanmakuStruct> c383960Eul, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(c383960Eul, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            if (((C383960Eul) this.L$0).LIZJ == EzPagingLoadType.REFRESH) {
                this.this$0.LJIIIIZZ(false);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
