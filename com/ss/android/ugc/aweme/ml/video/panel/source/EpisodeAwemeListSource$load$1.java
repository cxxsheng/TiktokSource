package com.ss.android.ugc.aweme.ml.video.panel.source;

import com.googlecode.mp4parser.boxes.apple.TrackLoadSettingsAtom;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.ml.video.panel.source.EpisodeAwemeListSource", f = "EpisodeAwemeListSource.kt", i = {0}, l = {28}, m = TrackLoadSettingsAtom.TYPE, n = {"this"}, s = {"L$0"})
/* loaded from: classes14.dex */
public final class EpisodeAwemeListSource$load$1 extends ContinuationImpl {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ EpisodeAwemeListSource this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EpisodeAwemeListSource$load$1(EpisodeAwemeListSource episodeAwemeListSource, Continuation<? super EpisodeAwemeListSource$load$1> continuation) {
        super(continuation);
        this.this$0 = episodeAwemeListSource;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZIZ(null, this);
    }
}
