package com.ss.android.ugc.aweme.album.importpipeline.tasks.video;

import com.ss.android.ugc.aweme.album.importpipeline.core.TaskCallback;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes32.dex */
public final /* synthetic */ class VideoExtractFeatureTask$handleResult$1 extends FunctionReferenceImpl implements Function1<Float, Unit> {
    public VideoExtractFeatureTask$handleResult$1(Object obj) {
        super(1, obj, TaskCallback.class, "onProgressUpdate", "onProgressUpdate(F)V", 0);
    }

    public final void invoke(float f) {
        ((TaskCallback) this.receiver).onProgressUpdate(f);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Float f) {
        invoke(f.floatValue());
        return Unit.INSTANCE;
    }
}
