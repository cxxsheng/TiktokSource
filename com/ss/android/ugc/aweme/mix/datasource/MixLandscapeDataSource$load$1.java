package com.ss.android.ugc.aweme.mix.datasource;

import com.googlecode.mp4parser.boxes.apple.TrackLoadSettingsAtom;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.mix.datasource.MixLandscapeDataSource", f = "MixLandscapeDataSource.kt", i = {0, 0, 0, 0, 1}, l = {152, 167}, m = TrackLoadSettingsAtom.TYPE, n = {"this", "cursor", "count", "type", "this"}, s = {"L$0", "J$0", "I$0", "I$1", "L$0"})
/* loaded from: classes28.dex */
public final class MixLandscapeDataSource$load$1 extends ContinuationImpl {
    public int I$0;
    public int I$1;
    public long J$0;
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ MixLandscapeDataSource this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MixLandscapeDataSource$load$1(MixLandscapeDataSource mixLandscapeDataSource, Continuation<? super MixLandscapeDataSource$load$1> continuation) {
        super(continuation);
        this.this$0 = mixLandscapeDataSource;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZLLL(0, 0L, 0, this);
    }
}
