package com.ss.android.ugc.aweme.tools.infini.selectframe.download;

import com.ss.android.ugc.aweme.download.component_api.AbsDownloadTask;
import com.ss.android.ugc.aweme.download.component_api.DownloadServiceManager;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes11.dex */
public /* synthetic */ class SelectFrameVideoDownloadComponent$sceneActions$1$1 extends FunctionReferenceImpl implements Function0<Unit> {
    public SelectFrameVideoDownloadComponent$sceneActions$1$1(Object obj) {
        super(0, obj, SelectFrameVideoDownloadComponent.class, "cancel", "cancel()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        SelectFrameVideoDownloadComponent selectFrameVideoDownloadComponent = (SelectFrameVideoDownloadComponent) this.receiver;
        AbsDownloadTask absDownloadTask = selectFrameVideoDownloadComponent.g.LIZ;
        if (absDownloadTask != null) {
            DownloadServiceManager.INSTANCE.getDownloadService().cancel(absDownloadTask.LIZIZ);
        }
        selectFrameVideoDownloadComponent.hide();
    }
}
