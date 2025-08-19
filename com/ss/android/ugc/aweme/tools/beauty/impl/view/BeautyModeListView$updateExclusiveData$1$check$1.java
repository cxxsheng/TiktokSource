package com.ss.android.ugc.aweme.tools.beauty.impl.view;

import X.C0LYB;
import com.ss.android.ugc.aweme.beauty.ComposerBeauty;
import com.ss.android.ugc.aweme.tools.beauty.BeautyCategory;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.beauty.impl.view.BeautyModeListView$updateExclusiveData$1$check$1", f = "BeautyModeListView.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class BeautyModeListView$updateExclusiveData$1$check$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ BeautyModeListView this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BeautyModeListView$updateExclusiveData$1$check$1(BeautyModeListView beautyModeListView, Continuation<? super BeautyModeListView$updateExclusiveData$1$check$1> continuation) {
        super(2, continuation);
        this.this$0 = beautyModeListView;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BeautyModeListView$updateExclusiveData$1$check$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            BeautyModeListView beautyModeListView = this.this$0;
            for (Map.Entry entry : ((LinkedHashMap) beautyModeListView.LJIILL).entrySet()) {
                if (C0LYB.LIZ((BeautyCategory) entry.getKey())) {
                    Iterator<T> it = ((BeautyCategory) entry.getKey()).getBeautyList().iterator();
                    while (it.hasNext()) {
                        BeautyModeListView.LJJIII(((ComposerBeauty) it.next()).getChildList(), beautyModeListView);
                    }
                } else {
                    BeautyModeListView.LJJIII((List) entry.getValue(), beautyModeListView);
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
