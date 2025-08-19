package com.bytedance.live.zdanmaku.render.canvas;

import X.C0XNL;
import X.C1636190sZS;
import X.C1636210sZU;
import X.ChoreographerFrameCallbackC1636170sZQ;
import X.InterfaceC1636200sZT;
import X.RunnableC1636220sZV;
import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.Choreographer;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.live.artist.render.RenderRequest;
import com.bytedance.live.zdanmaku.render.canvas.RenderEngineView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineDispatcher;

/* loaded from: classes27.dex */
public abstract class RenderEngineView extends View implements InterfaceC1636200sZT {
    public RunnableC1636220sZV a;
    public RenderRequest b;
    public final C1636190sZS c;
    public long d;
    public float e;
    public final ChoreographerFrameCallbackC1636170sZQ f;
    public final C1636210sZU g;

    @Override // X.InterfaceC1636200sZT
    public final void LIZIZ() {
    }

    @Override // X.InterfaceC1636200sZT
    public final Object LIZJ(RenderRequest renderRequest, Continuation<? super Unit> continuation) {
        return LJI(this, renderRequest, continuation);
    }

    public void LIZLLL(Canvas canvas) {
    }

    public void LJ(Canvas canvas) {
    }

    public abstract void LJFF(Canvas canvas, RenderRequest renderRequest);

    public boolean LJII() {
        return true;
    }

    public final RenderRequest getRenderRequest() {
        return this.b;
    }

    @Override // X.InterfaceC1636200sZT
    public final void LIZ() {
        setCoroutineBlock(null);
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (LJII()) {
            C1636190sZS c1636190sZS = this.c;
            c1636190sZS.getClass();
            Choreographer.getInstance().postFrameCallback(c1636190sZS.LIZJ);
            return;
        }
        Choreographer.getInstance().postFrameCallback(this.f);
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (LJII()) {
            C1636190sZS c1636190sZS = this.c;
            c1636190sZS.getClass();
            Choreographer.getInstance().removeFrameCallback(c1636190sZS.LIZJ);
            return;
        }
        Choreographer.getInstance().removeFrameCallback(this.f);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        super.draw(canvas);
    }

    public void setRenderRequest(RenderRequest renderRequest) {
        this.b = renderRequest;
    }

    public final void setCoroutineBlock(Runnable runnable) {
        RunnableC1636220sZV runnableC1636220sZV;
        if (runnable != null) {
            runnableC1636220sZV = new RunnableC1636220sZV(runnable);
        } else {
            runnableC1636220sZV = null;
        }
        this.a = runnableC1636220sZV;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.l.zd.ren.can1.RenderEngineView", "com_bytedance_live_zdanmaku_render_canvas_RenderEngineView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        try {
            super.onDraw(canvas);
            LJ(canvas);
            RenderRequest renderRequest = this.b;
            if (renderRequest != null) {
                LJFF(canvas, renderRequest);
            }
            if (LJII()) {
                RenderRequest renderRequest2 = this.b;
                if (renderRequest2 != null) {
                    renderRequest2.LIZIZ = this.c.LIZIZ;
                }
            } else {
                RenderRequest renderRequest3 = this.b;
                if (renderRequest3 != null) {
                    renderRequest3.LIZIZ = this.e;
                }
            }
            LIZLLL(canvas);
            RunnableC1636220sZV runnableC1636220sZV = this.a;
            if (runnableC1636220sZV != null) {
                runnableC1636220sZV.run();
            }
            System.currentTimeMillis();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.l.zd.ren.can1.RenderEngineView", "odra", "java/lang/Throwable", ProfileManager.VERSION);
            th.getMessage();
        }
    }

    public RenderEngineView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0sZQ] */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0sZU] */
    public RenderEngineView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.c = new C1636190sZS();
        this.f = new Choreographer.FrameCallback() { // from class: X.0sZQ
            @Override // android.view.Choreographer.FrameCallback
            public final void doFrame(long j) {
                RenderEngineView renderEngineView = this.a;
                if (renderEngineView.d > 0) {
                    renderEngineView.e = (j - r3) / 1000000;
                }
                renderEngineView.d = j;
                Choreographer.getInstance().postFrameCallback(this);
            }
        };
        this.g = new CoroutineDispatcher() { // from class: X.0sZU
            @Override // kotlinx.coroutines.CoroutineDispatcher
            /* renamed from: dispatch */
            public final void mo3551dispatch(CoroutineContext coroutineContext, Runnable runnable) {
                this.a.setCoroutineBlock(runnable);
                this.a.postInvalidateOnAnimation();
            }
        };
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* synthetic */ java.lang.Object LJI(com.bytedance.live.zdanmaku.render.canvas.RenderEngineView r6, com.bytedance.live.artist.render.RenderRequest r7, kotlin.coroutines.Continuation r8) {
        /*
            boolean r0 = r8 instanceof com.bytedance.live.zdanmaku.render.canvas.RenderEngineView$render$1
            if (r0 == 0) goto L47
            r5 = r8
            com.bytedance.live.zdanmaku.render.canvas.RenderEngineView$render$1 r5 = (com.bytedance.live.zdanmaku.render.canvas.RenderEngineView$render$1) r5
            int r2 = r5.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L47
            int r2 = r2 - r1
            r5.label = r2
        L12:
            java.lang.Object r1 = r5.result
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r5.label
            r3 = 0
            r2 = 1
            if (r0 == 0) goto L2d
            if (r0 != r2) goto L4d
            java.lang.Object r6 = r5.L$0
            com.bytedance.live.zdanmaku.render.canvas.RenderEngineView r6 = (com.bytedance.live.zdanmaku.render.canvas.RenderEngineView) r6
            kotlin.ResultKt.throwOnFailure(r1)
        L27:
            r6.setCoroutineBlock(r3)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L2d:
            kotlin.ResultKt.throwOnFailure(r1)
            r6.setRenderRequest(r7)
            X.0sZU r1 = r6.g
            com.bytedance.live.zdanmaku.render.canvas.RenderEngineView$render$2 r0 = new com.bytedance.live.zdanmaku.render.canvas.RenderEngineView$render$2
            r0.<init>(r3)
            r5.L$0 = r6
            r5.L$1 = r7
            r5.label = r2
            java.lang.Object r0 = kotlinx.coroutines.BuildersKt.withContext(r1, r0, r5)
            if (r0 != r4) goto L27
            return r4
        L47:
            com.bytedance.live.zdanmaku.render.canvas.RenderEngineView$render$1 r5 = new com.bytedance.live.zdanmaku.render.canvas.RenderEngineView$render$1
            r5.<init>(r6, r8)
            goto L12
        L4d:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.live.zdanmaku.render.canvas.RenderEngineView.LJI(com.bytedance.live.zdanmaku.render.canvas.RenderEngineView, com.bytedance.live.artist.render.RenderRequest, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
