package com.ss.android.ugc.aweme.school.detail.data.api;

import androidx.core.view.MotionEventCompat;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.school.detail.data.api.SchoolDetailFlowSource", f = "SchoolDetailFlowSource.kt", i = {0, 0, 0}, l = {MotionEventCompat.AXIS_GENERIC_14}, m = "requestSchoolDetailFeed", n = {"this", "param", "requestObserver"}, s = {"L$0", "L$1", "L$2"})
/* loaded from: classes14.dex */
public final class SchoolDetailFlowSource$requestSchoolDetailFeed$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ SchoolDetailFlowSource this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SchoolDetailFlowSource$requestSchoolDetailFeed$1(SchoolDetailFlowSource schoolDetailFlowSource, Continuation<? super SchoolDetailFlowSource$requestSchoolDetailFeed$1> continuation) {
        super(continuation);
        this.this$0 = schoolDetailFlowSource;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZ(null, null, this);
    }
}
