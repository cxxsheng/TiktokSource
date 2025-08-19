package com.bytedance.locallife.tempo2.resourceloader;

import com.googlecode.mp4parser.boxes.apple.TrackLoadSettingsAtom;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.bytedance.locallife.tempo2.resourceloader.Tempo2DefaultResourceLoader", f = "Tempo2DefaultResourceLoader.kt", i = {1, 2}, l = {74, 90, 97}, m = TrackLoadSettingsAtom.TYPE, n = {"geckoUrl", "uri"}, s = {"L$0", "L$0"})
/* loaded from: classes26.dex */
public final class Tempo2DefaultResourceLoader$load$1 extends ContinuationImpl {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ Tempo2DefaultResourceLoader this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Tempo2DefaultResourceLoader$load$1(Tempo2DefaultResourceLoader tempo2DefaultResourceLoader, Continuation<? super Tempo2DefaultResourceLoader$load$1> continuation) {
        super(continuation);
        this.this$0 = tempo2DefaultResourceLoader;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZIZ(null, null, null, this);
    }
}
