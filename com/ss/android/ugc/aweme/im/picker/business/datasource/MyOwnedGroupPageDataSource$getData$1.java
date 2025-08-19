package com.ss.android.ugc.aweme.im.picker.business.datasource;

import androidx.core.view.MotionEventCompat;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.picker.business.datasource.MyOwnedGroupPageDataSource", f = "MyOwnedGroupPageDataSource.kt", i = {0, 0, 0}, l = {MotionEventCompat.AXIS_TILT}, m = "getData", n = {"this", "loaded", "count"}, s = {"L$0", "L$1", "I$0"})
/* loaded from: classes31.dex */
public final class MyOwnedGroupPageDataSource$getData$1 extends ContinuationImpl {
    public int I$0;
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ MyOwnedGroupPageDataSource this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MyOwnedGroupPageDataSource$getData$1(MyOwnedGroupPageDataSource myOwnedGroupPageDataSource, Continuation<? super MyOwnedGroupPageDataSource$getData$1> continuation) {
        super(continuation);
        this.this$0 = myOwnedGroupPageDataSource;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZLLL(0, this);
    }
}
