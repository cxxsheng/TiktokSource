package com.ss.android.ugc.aweme.im.group.impl.business.setting.remove.datasource;

import X.C0FE6;
import androidx.core.view.MotionEventCompat;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.group.impl.business.setting.remove.datasource.NoFollowOwnerDataSource", f = "NoFollowOwnerDataSource.kt", i = {0, 1, 1}, l = {MotionEventCompat.AXIS_TILT, GsonReflectExperiment.GSON_REDEX_CACHE_NEED}, m = "onLoad", n = {"this", "this", "it"}, s = {"L$0", "L$0", "L$1"})
/* loaded from: classes54.dex */
public final class NoFollowOwnerDataSource$onLoad$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ C0FE6 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NoFollowOwnerDataSource$onLoad$1(C0FE6 c0fe6, Continuation<? super NoFollowOwnerDataSource$onLoad$1> continuation) {
        super(continuation);
        this.this$0 = c0fe6;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJFF(0, 0L, this);
    }
}
