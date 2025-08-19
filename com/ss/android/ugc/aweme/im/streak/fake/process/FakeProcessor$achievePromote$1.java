package com.ss.android.ugc.aweme.im.streak.fake.process;

import com.bytedance.vcloud.vctrace.BuildConfig;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.streak.fake.process.FakeProcessor", f = "FakeProcessor.kt", i = {0, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 3, 4, 4, 4, 4, 4, 4, 4, 5, 6, 6, 6, 6, 6, 6}, l = {155, BalanceExecutionNormalLow.ID, 162, 163, 166, 167, 170, BuildConfig.VERSION_CODE}, m = "achievePromote", n = {"preInfo", "this", "preInfo", "achieve", "needAchieveInfo", "dayId", "this", "preInfo", "achieve", "needAchieveInfo", "dayId", "state", "preInfo", "this", "preInfo", "achieve", "needAchieveInfo", "dayId", "state", "node", "preInfo", "this", "achieve", "needAchieveInfo", "dayId", "state", "node"}, s = {"L$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5"})
/* loaded from: classes38.dex */
public final class FakeProcessor$achievePromote$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public Object L$5;
    public Object L$6;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ FakeProcessor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FakeProcessor$achievePromote$1(FakeProcessor fakeProcessor, Continuation<? super FakeProcessor$achievePromote$1> continuation) {
        super(continuation);
        this.this$0 = fakeProcessor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZIZ(null, null, this);
    }
}
