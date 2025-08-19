package com.ss.android.ugc.aweme.tools.infini.aienhance.panel;

import X.C1G59;
import X.C765390TtW;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public /* synthetic */ class AiEnhancePanelComponent$sceneActions$1$1 extends FunctionReferenceImpl implements Function1<SurfaceView, Unit> {
    public AiEnhancePanelComponent$sceneActions$1$1(Object obj) {
        super(1, obj, AiEnhancePanelComponent.class, "onSurfaceInflate", "onSurfaceInflate(Landroid/view/SurfaceView;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(SurfaceView surfaceView) {
        invoke2(surfaceView);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(SurfaceView p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        final AiEnhancePanelComponent aiEnhancePanelComponent = (AiEnhancePanelComponent) this.receiver;
        aiEnhancePanelComponent.getClass();
        C1G59.LIZJ(C765390TtW.LIZIZ, "[onSurfaceInflate] sceneSurfaceView inflated");
        aiEnhancePanelComponent.k = p0;
        SurfaceHolder holder = p0.getHolder();
        SurfaceHolder.Callback callback = new SurfaceHolder.Callback() { // from class: X.0llM
            public AsyncContext _async_context;

            @Override // android.view.SurfaceHolder.Callback
            public final void surfaceDestroyed(SurfaceHolder holder2) {
                Intrinsics.checkNotNullParameter(holder2, "holder");
                C1G59.LIZJ(C765390TtW.LIZIZ, "[onSurfaceInflate] surfaceDestroyed");
            }

            @Override // android.view.SurfaceHolder.Callback
            public final void surfaceCreated(SurfaceHolder holder2) {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    Intrinsics.checkNotNullParameter(holder2, "holder");
                    C1G59.LIZJ(C765390TtW.LIZIZ, "[onSurfaceInflate] surfaceCreated");
                    Function0<Unit> function0 = aiEnhancePanelComponent.p;
                    if (function0 != null) {
                        function0.invoke();
                    }
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }

            @Override // android.view.SurfaceHolder.Callback
            public final void surfaceChanged(SurfaceHolder holder2, int i, int i2, int i3) {
                Intrinsics.checkNotNullParameter(holder2, "holder");
                C1G59.LIZJ(C765390TtW.LIZIZ, "[onSurfaceInflate] surfaceChanged");
            }
        };
        CallbackContextCarrier.captureAndSet(callback);
        holder.addCallback(callback);
    }
}
