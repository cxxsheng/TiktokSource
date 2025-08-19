package com.bytedance.android.livesdkapi.depend.model.broadcast;

import X.C638320Ou3;
import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.View;
import com.bytedance.android.live.broadcast.preview.PreviewTouchEventDelegate;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public interface ILiveCoreExtraCameraListener {

    /* loaded from: classes48.dex */
    public interface ExtraCameraListener {
        void LIZ(int[] iArr);

        PreviewTouchEventDelegate LIZIZ();

        void LIZJ();

        void LIZLLL(View view);

        void LJ();

        float getPreviewFps();

        View getSurfaceView();

        SurfaceInfo onCreateSurface(int i);

        void onStop(String str, boolean z);

        void sendCameraPipelineLog(String str, String str2);
    }

    void LIZ(C638320Ou3 c638320Ou3);

    void LIZIZ();

    void LIZJ(ExtraCameraListener extraCameraListener);

    int LIZLLL(int i, float[] fArr);

    void LJJLIIJ(int i);

    int getCameraType();

    int getFrameRotation();

    void onLiveCoreSurfaceDestroy(String str, boolean z);

    void setNeedAddSurfaceWhenResume(boolean z);

    public static final class SurfaceInfo {
        public final int LIZ;
        public final Surface LIZIZ;
        public final SurfaceTexture LIZJ;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof SurfaceInfo)) {
                return false;
            }
            SurfaceInfo surfaceInfo = (SurfaceInfo) obj;
            return this.LIZ == surfaceInfo.LIZ && Intrinsics.areEqual(this.LIZIZ, surfaceInfo.LIZIZ) && Intrinsics.areEqual(this.LIZJ, surfaceInfo.LIZJ);
        }

        public final int hashCode() {
            int iHashCode = ((this.LIZ * 31) + this.LIZIZ.hashCode()) * 31;
            SurfaceTexture surfaceTexture = this.LIZJ;
            return iHashCode + (surfaceTexture == null ? 0 : surfaceTexture.hashCode());
        }

        public final String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("SurfaceInfo(oesTex=");
            sb.append(this.LIZ);
            sb.append(", surface=");
            sb.append(this.LIZIZ);
            sb.append(", surfaceTexture=");
            sb.append(this.LIZJ);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public SurfaceInfo(int i, Surface surface, SurfaceTexture surfaceTexture) {
            Intrinsics.checkNotNullParameter(surface, "surface");
            this.LIZ = i;
            this.LIZIZ = surface;
            this.LIZJ = surfaceTexture;
        }
    }
}
