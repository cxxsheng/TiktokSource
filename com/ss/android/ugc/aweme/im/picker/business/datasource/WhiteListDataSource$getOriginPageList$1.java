package com.ss.android.ugc.aweme.im.picker.business.datasource;

import androidx.core.view.MotionEventCompat;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.picker.business.datasource.WhiteListDataSource", f = "WhiteListDataSource.kt", i = {0}, l = {MotionEventCompat.AXIS_GENERIC_13}, m = "getOriginPageList", n = {"localUser"}, s = {"L$0"})
/* loaded from: classes31.dex */
public final class WhiteListDataSource$getOriginPageList$1 extends ContinuationImpl {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ WhiteListDataSource this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WhiteListDataSource$getOriginPageList$1(WhiteListDataSource whiteListDataSource, Continuation<? super WhiteListDataSource$getOriginPageList$1> continuation) {
        super(continuation);
        this.this$0 = whiteListDataSource;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJIIJJI(0, 0, this);
    }
}
