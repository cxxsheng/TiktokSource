package com.ss.android.ugc.aweme.im.sdk.relations.newsharedata.parser;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.sdk.relations.newsharedata.parser.ShareSegmentConfigParser", f = "ShareSegmentConfigParser.kt", i = {0, 0, 0, 0, 0, 0, 1, 1, 1, 2, 2, 2}, l = {55, 68, 71}, m = "getItemData", n = {"this", "loadResult", "pageCount", "startTime", "index", "i", "this", "loadResult", "startTime", "this", "loadResult", "startTime"}, s = {"L$0", "L$1", "I$0", "J$0", "I$1", "I$2", "L$0", "L$1", "J$0", "L$0", "L$1", "J$0"})
/* loaded from: classes31.dex */
public final class ShareSegmentConfigParser$getItemData$1 extends ContinuationImpl {
    public int I$0;
    public int I$1;
    public int I$2;
    public int I$3;
    public long J$0;
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ ShareSegmentConfigParser this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShareSegmentConfigParser$getItemData$1(ShareSegmentConfigParser shareSegmentConfigParser, Continuation<? super ShareSegmentConfigParser$getItemData$1> continuation) {
        super(continuation);
        this.this$0 = shareSegmentConfigParser;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJFF(0, this);
    }
}
