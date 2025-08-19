package com.ss.android.ugc.aweme.tools.infini.unifyeditor.previewgesture.crop;

import android.view.SurfaceHolder;
import android.view.SurfaceView;
import com.ss.android.ugc.aweme.tools.infini.unifyeditor.previewgesture.crop.UnifyEditorCropPreviewComponent;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public /* synthetic */ class UnifyEditorCropPreviewComponent$sceneActions$1$1 extends FunctionReferenceImpl implements Function1<SurfaceView, Unit> {
    public UnifyEditorCropPreviewComponent$sceneActions$1$1(Object obj) {
        super(1, obj, UnifyEditorCropPreviewComponent.class, "onSurfaceInflate", "onSurfaceInflate(Landroid/view/SurfaceView;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(SurfaceView surfaceView) {
        invoke2(surfaceView);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(final SurfaceView p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        final UnifyEditorCropPreviewComponent unifyEditorCropPreviewComponent = (UnifyEditorCropPreviewComponent) this.receiver;
        unifyEditorCropPreviewComponent.r = p0;
        SurfaceHolder holder = p0.getHolder();
        SurfaceHolder.Callback callback = new SurfaceHolder.Callback() { // from class: X.0llN
            public AsyncContext _async_context;

            @Override // android.view.SurfaceHolder.Callback
            public final void surfaceChanged(SurfaceHolder holder2, int i, int i2, int i3) {
                Intrinsics.checkNotNullParameter(holder2, "holder");
            }

            @Override // android.view.SurfaceHolder.Callback
            public final void surfaceDestroyed(SurfaceHolder holder2) {
                Intrinsics.checkNotNullParameter(holder2, "holder");
            }

            @Override // android.view.SurfaceHolder.Callback
            public final void surfaceCreated(SurfaceHolder holder2) {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    Intrinsics.checkNotNullParameter(holder2, "holder");
                    UnifyEditorCropPreviewComponent unifyEditorCropPreviewComponent2 = unifyEditorCropPreviewComponent;
                    if (unifyEditorCropPreviewComponent2.y) {
                        unifyEditorCropPreviewComponent2.y = false;
                        unifyEditorCropPreviewComponent.B0(unifyEditorCropPreviewComponent2.z0().w61(), p0);
                    }
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }
        };
        CallbackContextCarrier.captureAndSet(callback);
        holder.addCallback(callback);
    }
}
