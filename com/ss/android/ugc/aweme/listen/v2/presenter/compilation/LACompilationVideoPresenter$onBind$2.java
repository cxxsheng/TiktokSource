package com.ss.android.ugc.aweme.listen.v2.presenter.compilation;

import com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolder;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes15.dex */
public /* synthetic */ class LACompilationVideoPresenter$onBind$2 extends FunctionReferenceImpl implements Function0<VideoSurfaceHolder> {
    public LACompilationVideoPresenter$onBind$2(Object obj) {
        super(0, obj, LACompilationVideoPresenter.class, "getSurfaceHolder", "getSurfaceHolder()Lcom/ss/android/ugc/playerkit/videoview/VideoSurfaceHolder;", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final VideoSurfaceHolder invoke() {
        return ((LACompilationVideoPresenter) this.receiver).e0();
    }
}
