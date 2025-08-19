package com.ss.android.ugc.aweme.im.sdk.relations.newsharedata.parser;

import androidx.core.view.MotionEventCompat;
import com.googlecode.mp4parser.boxes.apple.TrackLoadSettingsAtom;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.sdk.relations.newsharedata.parser.ShareIMContactConfigParser", f = "ShareIMContactConfigParser.kt", i = {0, 0, 0, 0, 0}, l = {MotionEventCompat.AXIS_GENERIC_14}, m = TrackLoadSettingsAtom.TYPE, n = {"this", "pageCount", "count", "index", "i"}, s = {"L$0", "I$0", "I$1", "I$2", "I$3"})
/* loaded from: classes31.dex */
public final class ShareIMContactConfigParser$load$1 extends ContinuationImpl {
    public int I$0;
    public int I$1;
    public int I$2;
    public int I$3;
    public int I$4;
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ ShareIMContactConfigParser this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShareIMContactConfigParser$load$1(ShareIMContactConfigParser shareIMContactConfigParser, Continuation<? super ShareIMContactConfigParser$load$1> continuation) {
        super(continuation);
        this.this$0 = shareIMContactConfigParser;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZIZ(0, this);
    }
}
