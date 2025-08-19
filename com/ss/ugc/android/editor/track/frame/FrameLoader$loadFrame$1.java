package com.ss.ugc.android.editor.track.frame;

import X.C548350LVu;
import com.tt.miniapphost.AppbrandHostConstants;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.ugc.android.editor.track.frame.FrameLoader", f = "FrameLoader.kt", i = {0, 0, 0, 0}, l = {49, 65}, m = "loadFrame", n = {AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, "frameCacheSize", "callback", "first"}, s = {"L$0", "L$1", "L$2", "L$3"})
/* loaded from: classes6.dex */
public final class FrameLoader$loadFrame$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ C548350LVu this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FrameLoader$loadFrame$1(C548350LVu c548350LVu, Continuation<? super FrameLoader$loadFrame$1> continuation) {
        super(continuation);
        this.this$0 = c548350LVu;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZLLL(null, null, null, null, null, this);
    }
}
