package com.ss.android.ugc.aweme.im.sdk.relations.newsharedata.parser;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.sdk.relations.newsharedata.parser.ShareSegmentConfigParser", f = "ShareSegmentConfigParser.kt", i = {0, 0, 0, 0, 0}, l = {290}, m = "insertDataUnified", n = {"this", "insertConfig", "target", "dataSource", "startTime"}, s = {"L$0", "L$1", "L$2", "L$3", "J$0"})
/* loaded from: classes31.dex */
public final class ShareSegmentConfigParser$insertDataUnified$1 extends ContinuationImpl {
    public long J$0;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ ShareSegmentConfigParser this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShareSegmentConfigParser$insertDataUnified$1(ShareSegmentConfigParser shareSegmentConfigParser, Continuation<? super ShareSegmentConfigParser$insertDataUnified$1> continuation) {
        super(continuation);
        this.this$0 = shareSegmentConfigParser;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJII(null, null, this);
    }
}
