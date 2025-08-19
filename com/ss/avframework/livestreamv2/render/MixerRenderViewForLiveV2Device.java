package com.ss.avframework.livestreamv2.render;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.View;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.avframework.livestreamv2.RenderView;
import com.ss.avframework.utils.AVLog;

/* loaded from: classes8.dex */
public class MixerRenderViewForLiveV2Device extends MixerRenderView {
    public AsyncContext _async_context;
    public boolean mOriginMode;
    public int mScreenHeight;
    public int mScreenWidth;

    private boolean needUseOriginMode() {
        boolean z;
        String str;
        float fAbs = (Math.abs(this.mScreenWidth - this.mWindWidth) * 1.0f) / this.mScreenWidth;
        float fAbs2 = (Math.abs(this.mScreenHeight - this.mWindHeight) * 1.0f) / this.mScreenHeight;
        float fAbs3 = (Math.abs(this.mWindWidth - ((RenderView) this).mFrameWidth) * 1.0f) / this.mWindWidth;
        float fAbs4 = (Math.abs(this.mWindHeight - ((RenderView) this).mFrameHeight) * 1.0f) / this.mWindHeight;
        if (fAbs <= 0.1f && fAbs2 <= 0.1f && fAbs3 <= 0.15f && fAbs4 <= 0.15f) {
            z = true;
        } else {
            z = false;
        }
        this.mOriginMode = z;
        Object[] objArr = new Object[12];
        objArr[0] = this;
        if (z) {
            str = "origin";
        } else {
            str = "fill";
        }
        objArr[1] = str;
        objArr[2] = Integer.valueOf(this.mScreenWidth);
        objArr[3] = Integer.valueOf(this.mScreenHeight);
        objArr[4] = Integer.valueOf(this.mWindWidth);
        objArr[5] = Integer.valueOf(this.mWindHeight);
        objArr[6] = Integer.valueOf(((RenderView) this).mFrameWidth);
        objArr[7] = Integer.valueOf(((RenderView) this).mFrameHeight);
        objArr[8] = Float.valueOf(fAbs);
        objArr[9] = Float.valueOf(fAbs2);
        objArr[10] = Float.valueOf(fAbs3);
        objArr[11] = Float.valueOf(fAbs4);
        AVLog.ioi("MixerRenderViewForLiveV2Device", String.format("%s %s mode: screen size (%d, %d), views size (%d, %d), frame size (%d, %d), screen view diff (%f, %f), view frame diff (%f, %f).", objArr));
        return this.mOriginMode;
    }

    public void setContext(Context context) {
        try {
            DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
            this.mScreenWidth = Math.min(displayMetrics.widthPixels, displayMetrics.heightPixels);
            this.mScreenHeight = Math.max(displayMetrics.widthPixels, displayMetrics.heightPixels);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.av.liv2.ren.MixerRenderViewForLiveV2Device", "setContext", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (this.mScreenWidth == 0) {
            this.mScreenWidth = 1;
        }
        if (this.mScreenHeight == 0) {
            this.mScreenHeight = 1;
        }
    }

    @Override // com.ss.avframework.livestreamv2.render.MixerRenderView, com.ss.avframework.livestreamv2.RenderView, com.ss.avframework.opengl.GLRenderVideoSink.GLRenderer
    public void onSurfaceChanged(int i, int i2) {
        if (needUseOriginMode()) {
            super.onSurfaceChanged(((RenderView) this).mFrameWidth, ((RenderView) this).mFrameHeight);
        } else {
            super.onSurfaceChanged(i, i2);
        }
    }

    public MixerRenderViewForLiveV2Device(View view, Context context, DirectVideoMixer directVideoMixer) {
        super(view, directVideoMixer, false, false, "MixerRenderViewForLiveV2Device");
        setContext(context);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0010  */
    @Override // com.ss.avframework.livestreamv2.RenderView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void calcWindRatio(boolean r9, boolean r10, boolean r11, int r12, int r13, int r14, int r15, float[] r16) {
        /*
            r8 = this;
            float r6 = (float) r14
            float r7 = (float) r15
            float r5 = r6 / r7
            float r4 = (float) r12
            float r1 = (float) r13
            float r3 = r4 / r1
            r2 = 1065353216(0x3f800000, float:1.0)
            if (r9 == 0) goto L2c
            int r0 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r0 <= 0) goto L3d
        L10:
            float r3 = r3 / r5
            r6 = 1065353216(0x3f800000, float:1.0)
        L13:
            r1 = -1082130432(0xffffffffbf800000, float:-1.0)
            if (r10 == 0) goto L29
            r0 = -1082130432(0xffffffffbf800000, float:-1.0)
        L19:
            float r6 = r6 * r0
            r0 = 0
            r4 = r16
            android.opengl.Matrix.scaleM(r4, r0, r6, r2, r2)
            if (r11 != 0) goto L24
            r1 = 1065353216(0x3f800000, float:1.0)
        L24:
            float r3 = r3 * r1
            android.opengl.Matrix.scaleM(r4, r0, r2, r3, r2)
            return
        L29:
            r0 = 1065353216(0x3f800000, float:1.0)
            goto L19
        L2c:
            boolean r0 = r8.needUseOriginMode()
            if (r0 == 0) goto L38
            float r6 = r6 * r2
            float r6 = r6 / r4
            float r7 = r7 * r2
            float r3 = r7 / r1
            goto L13
        L38:
            int r0 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r0 >= 0) goto L3d
            goto L10
        L3d:
            float r6 = r5 / r3
            r3 = 1065353216(0x3f800000, float:1.0)
            goto L13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.avframework.livestreamv2.render.MixerRenderViewForLiveV2Device.calcWindRatio(boolean, boolean, boolean, int, int, int, int, float[]):void");
    }
}
