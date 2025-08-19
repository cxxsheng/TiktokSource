package com.bytedance.ies.ugc.aweme.tempo.impl;

import com.googlecode.mp4parser.boxes.apple.TrackLoadSettingsAtom;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.tempo.impl.PoiEvilResLoaderNew", f = "PoiEvilResLoaderNew.kt", i = {1, 2}, l = {83, 102, 108}, m = TrackLoadSettingsAtom.TYPE, n = {"geckoUrl", "originUri"}, s = {"L$0", "L$0"})
/* loaded from: classes26.dex */
public final class PoiEvilResLoaderNew$load$1 extends ContinuationImpl {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ PoiEvilResLoaderNew this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PoiEvilResLoaderNew$load$1(PoiEvilResLoaderNew poiEvilResLoaderNew, Continuation<? super PoiEvilResLoaderNew$load$1> continuation) {
        super(continuation);
        this.this$0 = poiEvilResLoaderNew;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZIZ(null, null, this);
    }
}
