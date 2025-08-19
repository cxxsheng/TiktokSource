package com.lynx.canvas.camera;

import X.C1765450vvw;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.hardware.Camera;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.canvas.KryptonCamera;
import com.lynx.canvas.KryptonLLog;
import com.xiaomi.mipush.sdk.Constants;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes30.dex */
public class KryptonDefaultCamera implements KryptonCamera {
    public int LIZ = -1;
    public int LIZIZ;
    public int LIZJ;
    public int LIZLLL;
    public Camera LJ;
    public Camera.CameraInfo LJFF;
    public final Context LJI;
    public final Invoker LJII;

    public interface Invoker {
        Camera openCamera(int i);

        void releaseCamera(Camera camera);
    }

    public static Camera LIZ(int i) {
        if (HeliosOptimize.shouldSkip(100100, Camera.class)) {
            return Camera.open(i);
        }
        Object[] objArr = {Integer.valueOf(i)};
        if (HeliosOptimize.shouldSkip(100100, Camera.class, objArr)) {
            return Camera.open(i);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(I)Landroid/hardware/Camera;");
        extraInfo.setHashTokenValue(-1675299792);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100100, "android/hardware/Camera", "open", Camera.class, objArr, "android.hardware.Camera", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(100100, "android/hardware/Camera", "open", Camera.class, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (Camera) resultPreInvoke.getReturnValue();
        }
        Camera cameraOpen = Camera.open(i);
        heliosApiHook.postInvoke(100100, "android/hardware/Camera", "open", Camera.class, objArr, cameraOpen, extraInfo, true);
        return cameraOpen;
    }

    @Override // com.lynx.canvas.KryptonCamera
    public final int getHeight() {
        return this.LIZJ;
    }

    @Override // com.lynx.canvas.KryptonCamera
    public final int getWidth() {
        return this.LIZIZ;
    }

    @Override // com.lynx.canvas.KryptonCamera
    public final void focus() {
        Camera camera = this.LJ;
        if (camera == null) {
            return;
        }
        camera.autoFocus(null);
    }

    @Override // com.lynx.canvas.KryptonCamera
    public final void pause() {
        Camera camera = this.LJ;
        if (camera == null) {
            return;
        }
        camera.stopPreview();
        this.LJ.lock();
    }

    @Override // com.lynx.canvas.KryptonCamera
    public final void play() {
        Camera camera = this.LJ;
        if (camera == null) {
            return;
        }
        camera.startPreview();
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x006a  */
    @Override // com.lynx.canvas.KryptonCamera
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void release() {
        /*
            r11 = this;
            android.hardware.Camera r6 = r11.LJ
            if (r6 != 0) goto L5
            return
        L5:
            com.lynx.canvas.camera.KryptonDefaultCamera$Invoker r0 = r11.LJII
            if (r0 == 0) goto L10
            r0.releaseCamera(r6)
        Lc:
            r0 = 0
            r11.LJ = r0
            return
        L10:
            r2 = 100101(0x18705, float:1.40271E-40)
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r2, r6)
            if (r0 != 0) goto L6a
            r1 = 0
            java.lang.Object[] r7 = new java.lang.Object[r1]
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r2, r6, r7)
            if (r0 != 0) goto L6a
            com.bytedance.helios.statichook.api.HeliosApiHook r2 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r2.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r9 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "()V"
            r9.<init>(r1, r0)
            r0 = 767417194(0x2dbddb6a, float:2.1584252E-11)
            r9.setHashTokenValue(r0)
            r9.psm = r1
            r3 = 100101(0x18705, float:1.40271E-40)
            java.lang.String r4 = "android/hardware/Camera"
            java.lang.String r5 = "release"
            java.lang.String r8 = "void"
            com.bytedance.helios.statichook.api.Result r1 = r2.preInvoke(r3, r4, r5, r6, r7, r8, r9)
            boolean r0 = r1.isIntercept()
            if (r0 == 0) goto L5a
            r3 = 100101(0x18705, float:1.40271E-40)
            java.lang.String r4 = "android/hardware/Camera"
            java.lang.String r5 = "release"
            java.lang.Object r8 = r1.getReturnValue()
            r10 = 0
            r2.postInvoke(r3, r4, r5, r6, r7, r8, r9, r10)
            goto Lc
        L5a:
            r6.release()
            r3 = 100101(0x18705, float:1.40271E-40)
            java.lang.String r4 = "android/hardware/Camera"
            java.lang.String r5 = "release"
            r8 = 0
            r10 = 1
            r2.postInvoke(r3, r4, r5, r6, r7, r8, r9, r10)
            goto Lc
        L6a:
            r6.release()
            goto Lc
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lynx.canvas.camera.KryptonDefaultCamera.release():void");
    }

    @Override // com.lynx.canvas.KryptonCamera
    public final void setupPreviewTexture(SurfaceTexture surfaceTexture) throws IOException {
        Camera camera = this.LJ;
        if (camera == null) {
            return;
        }
        try {
            camera.setPreviewTexture(surfaceTexture);
        } catch (IOException e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setPreviewTexture exception:");
            sb.append(e.toString());
            KryptonLLog.e("Camera default", StringBuilderCache.release(sb));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:71:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0165  */
    @Override // com.lynx.canvas.KryptonCamera
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean requestWithConfig(com.lynx.canvas.KryptonCamera.Config r11) throws java.lang.InterruptedException {
        /*
            Method dump skipped, instructions count: 478
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lynx.canvas.camera.KryptonDefaultCamera.requestWithConfig(com.lynx.canvas.KryptonCamera$Config):boolean");
    }

    public KryptonDefaultCamera(Context context, Invoker invoker) {
        this.LJI = context;
        this.LJII = invoker;
    }

    public static C1765450vvw LIZIZ(List list, float f) {
        Iterator it = list.iterator();
        Camera.Size size = null;
        while (it.hasNext()) {
            Camera.Size size2 = (Camera.Size) it.next();
            int i = size2.height;
            if (i <= f && (size == null || i > size.height)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("update max supported size to (");
                sb.append(size2.width);
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                sb.append(size2.height);
                sb.append(")");
                KryptonLLog.i("Camera default", StringBuilderCache.release(sb));
                size = size2;
            }
        }
        if (size == null) {
            KryptonLLog.e("Camera default", "find max supported preview size error");
            return null;
        }
        return new C1765450vvw(size.height, size.width);
    }
}
