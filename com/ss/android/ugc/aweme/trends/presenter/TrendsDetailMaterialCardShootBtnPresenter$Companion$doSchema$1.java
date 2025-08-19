package com.ss.android.ugc.aweme.trends.presenter;

import com.ss.android.ugc.aweme.trends.presenter.TrendsDetailMaterialCardShootBtnPresenter;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.trends.presenter.TrendsDetailMaterialCardShootBtnPresenter$Companion", f = "TrendsDetailMaterialCardShootBtnPresenter.kt", i = {0, 0, 1, 1}, l = {161, 132}, m = "doSchema", n = {"context", "schema", "context", "schema"}, s = {"L$0", "L$1", "L$0", "L$1"})
/* loaded from: classes5.dex */
public final class TrendsDetailMaterialCardShootBtnPresenter$Companion$doSchema$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ TrendsDetailMaterialCardShootBtnPresenter.Companion this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TrendsDetailMaterialCardShootBtnPresenter$Companion$doSchema$1(TrendsDetailMaterialCardShootBtnPresenter.Companion companion, Continuation<? super TrendsDetailMaterialCardShootBtnPresenter$Companion$doSchema$1> continuation) {
        super(continuation);
        this.this$0 = companion;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZ(null, null, this);
    }
}
