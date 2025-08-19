package com.tt.miniapp.component.nativeview.canvas;

import android.content.Context;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.TextureView;
import android.view.View;
import com.tt.miniapp.business.ui.CanvasRenderEngineType;
import com.tt.miniapp.component.nativeview.canvas.Canvas;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public abstract class AbsCanvasRenderer {
    public final ArrayList<AbsCameraInPage> mAllCamera = new ArrayList<>();

    public interface FirstFrameListener {
        void firstPaintCallback();
    }

    public interface OnInitListener {
        void onFail(Exception exc);

        void onSuccess();
    }

    public interface RemoveResultListener {
        void onFailed();

        void onSuccess();
    }

    public abstract void addExtraSurfaceToBlit(View view, Surface surface, int i, int i2, int i3);

    public abstract void addView(TextureView textureView, Canvas.AddViewResultListener addViewResultListener);

    public abstract View addViewWithSurfaceHolder(SurfaceHolder surfaceHolder, int i, int i2, float f, Canvas.AddViewResultListener addViewResultListener);

    public abstract TextureView createEmbedModeView(Context context);

    public abstract TextureView createView(Context context);

    public abstract void destroy();

    public abstract void dispatchTouch(View view, MotionEvent motionEvent);

    public abstract CanvasRenderEngineType engineType();

    public abstract void init(OnInitListener onInitListener);

    public abstract boolean isEngineReady();

    public abstract void notifyLayoutUpdate(View view, int i, int i2, int i3, int i4);

    public void onSurfaceChanged(View view, int i, int i2) {
        Intrinsics.checkNotNullParameter(view, "view");
    }

    public void onSurfaceCreated(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
    }

    public void onSurfaceDestroyed(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
    }

    public abstract void pause();

    public abstract void registerDefaultService();

    public abstract void registerExtraService();

    public abstract void removeExtraSurface(View view);

    public abstract void removeView(View view, RemoveResultListener removeResultListener);

    public abstract void resume();

    public abstract void setCastScreenPreferredFPS(View view, int i);

    public abstract void setFirstFrameListener(View view, FirstFrameListener firstFrameListener);

    public final ArrayList<AbsCameraInPage> getAllCamera() {
        return this.mAllCamera;
    }

    public final ArrayList<AbsCameraInPage> getMAllCamera() {
        return this.mAllCamera;
    }

    public final void addCamera(AbsCameraInPage cameraImpl) {
        Intrinsics.checkNotNullParameter(cameraImpl, "cameraImpl");
        this.mAllCamera.add(cameraImpl);
    }

    public final void removeCamera(AbsCameraInPage cameraImpl) {
        Intrinsics.checkNotNullParameter(cameraImpl, "cameraImpl");
        this.mAllCamera.remove(cameraImpl);
    }
}
