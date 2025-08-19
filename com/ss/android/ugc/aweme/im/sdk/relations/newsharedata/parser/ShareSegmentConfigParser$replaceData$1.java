package com.ss.android.ugc.aweme.im.sdk.relations.newsharedata.parser;

import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.sdk.relations.newsharedata.parser.ShareSegmentConfigParser", f = "ShareSegmentConfigParser.kt", i = {0, 0, 0}, l = {ReportExperiment.MASK_REPORT}, m = "replaceData", n = {"replaceConfig", "target", "dataSource"}, s = {"L$0", "L$1", "L$2"})
/* loaded from: classes31.dex */
public final class ShareSegmentConfigParser$replaceData$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ ShareSegmentConfigParser this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShareSegmentConfigParser$replaceData$1(ShareSegmentConfigParser shareSegmentConfigParser, Continuation<? super ShareSegmentConfigParser$replaceData$1> continuation) {
        super(continuation);
        this.this$0 = shareSegmentConfigParser;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJIIIZ(null, null, this);
    }
}
