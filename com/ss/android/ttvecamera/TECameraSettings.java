package com.ss.android.ttvecamera;

import X.C632030Oju;
import android.content.Context;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.bpea.basics.Cert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes30.dex */
public class TECameraSettings implements Cloneable {
    public int A;
    public boolean B;
    public long C;
    public boolean C1;
    public float C2;
    public boolean C3;
    public float D;
    public boolean E;
    public boolean F;
    public boolean G;
    public boolean G2;
    public boolean G3;
    public int H;
    public int H0;
    public boolean H1;
    public boolean H2;
    public int H3;
    public int I;

    /* renamed from: J, reason: collision with root package name */
    public Bundle f8346J;
    public String K;
    public String L;
    public boolean L0;
    public boolean L1;
    public final C632030Oju M;
    public boolean N;

    /* renamed from: O, reason: collision with root package name */
    public boolean f8347O;
    public int P;
    public boolean P0;
    public boolean P1;
    public boolean P2;
    public boolean P3;
    public int Q;
    public boolean R;
    public boolean S;
    public boolean T;
    public boolean T1;
    public boolean T2;
    public boolean U;
    public boolean V;
    public int V0;
    public boolean V1;
    public boolean V2;
    public ARConfig V3;
    public int W;

    /* renamed from: X, reason: collision with root package name */
    public boolean f8348X;

    /* renamed from: Y, reason: collision with root package name */
    public int f8349Y;
    public int Z;
    public Context a;
    public int b;
    public int b1;
    public boolean b2;
    public final Set<Long> b4;
    public TEFrameRateRange c;
    public int d;
    public int e;
    public int f;
    public final int g;
    public boolean g1;
    public int g2;
    public int h;
    public int i;
    public boolean j;
    public boolean k;
    public HashMap<TECameraPrivacyCertType, Cert> k4;
    public boolean l;
    public TEPreviewSizeStrategy l4;

    /* renamed from: m, reason: collision with root package name */
    public boolean f8350m;
    public boolean mEnableMonitorRuntimeInfo;
    public long mRuntimeInfoMonitorPeriod;
    public boolean n;
    public boolean o;
    public boolean o3;
    public boolean p;
    public boolean p1;
    public boolean p2;
    public boolean q;
    public boolean r;
    public float s;

    /* renamed from: t, reason: collision with root package name */
    public int f8351t;
    public boolean u;
    public boolean u1;
    public float u2;
    public TEFrameSizei v;
    public boolean v1;
    public float v2;
    public TEFrameSizei w;
    public int x;
    public boolean x1;
    public boolean x2;
    public int y;
    public boolean y1;
    public boolean y2;
    public int z;

    public static final class ARConfig {
        public AugmentedFaceMode LIZ = AugmentedFaceMode.DISABLED;
        public CloudAnchorMode LIZIZ = CloudAnchorMode.DISABLED;
        public DepthMode LIZJ = DepthMode.DISABLED;
        public FocusMode LIZLLL = FocusMode.FIXED;
        public LightEstimationMode LJ = LightEstimationMode.DISABLED;
        public PlaneFindingMode LJFF = PlaneFindingMode.DISABLED;

        public enum AugmentedFaceMode {
            DISABLED,
            MESH3D
        }

        public enum CloudAnchorMode {
            DISABLED,
            ENABLED
        }

        public enum DepthMode {
            DISABLED,
            AUTOMATIC
        }

        public enum FocusMode {
            FIXED,
            AUTO
        }

        public enum LightEstimationMode {
            DISABLED,
            AMBIENT_INTENSITY,
            ENVIRONMENTAL_HDR
        }

        public enum PlaneFindingMode {
            DISABLED,
            HORIZONTAL,
            VERTICAL,
            HORIZONTAL_AND_VERTICAL
        }
    }

    public enum TECameraPrivacyCertType {
        REGISTER_SENSOR,
        UNREGISTER_SENSOR
    }

    public enum TEPreviewSizeStrategy {
        DEFAULT,
        MATCH_BY_PIXELS
    }

    public final Object clone() {
        try {
            return super.clone();
        } catch (CloneNotSupportedException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ttv2.TECameraSettings", "clo1", "java/lang/CloneNotSupportedException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TECameraSettings: [mCameraType = ");
        sb.append(this.b);
        sb.append(", mPreviewSize = ");
        sb.append(this.v);
        sb.append(", mFacing = ");
        sb.append(this.d);
        sb.append(", mHighFPS = ");
        sb.append(this.P);
        sb.append(", mEnableStabilization = ");
        sb.append(this.f8348X);
        sb.append(", mRequiredCameraLevel = ");
        sb.append(this.I);
        sb.append(", mMaxWidth = ");
        sb.append(this.x);
        sb.append(", mUseMaxWidthTakePicture = ");
        sb.append(this.E);
        sb.append(", mMode = ");
        sb.append(this.H);
        sb.append(", mCameraZslStrategy = ");
        sb.append(this.h);
        sb.append(", mCameraZslStrategyFocusTimeout=");
        sb.append(this.i);
        sb.append("]");
        return StringBuilderCache.release(sb);
    }

    public TECameraSettings(Context context) {
        this.b = 1;
        this.c = new TEFrameRateRange(7, 30);
        this.d = 0;
        this.e = 0;
        this.f = -1;
        this.g = 17;
        this.h = 0;
        this.i = 300;
        this.j = false;
        this.k = false;
        this.l = false;
        this.f8350m = true;
        this.n = false;
        this.o = false;
        this.p = false;
        this.q = false;
        this.r = false;
        this.mEnableMonitorRuntimeInfo = false;
        this.mRuntimeInfoMonitorPeriod = 5000L;
        this.s = -1.0f;
        this.f8351t = 0;
        this.u = false;
        this.v = new TEFrameSizei(OpenOptimizeTakePhotoMaxH.OPTION_H, OpenOptimizeTakePhotoMaxW.OPTION_W);
        this.w = new TEFrameSizei(1920, 1080);
        this.x = 0;
        this.y = 0;
        this.z = 0;
        this.A = 1;
        this.B = false;
        this.C = 1L;
        this.D = 0.0f;
        this.E = false;
        this.F = false;
        this.G = false;
        this.H = 0;
        this.I = 1;
        this.f8346J = new Bundle();
        this.K = "0";
        this.L = GeckoXAdapter.INVALID_BUCKET_ID;
        this.M = new C632030Oju();
        this.N = true;
        this.f8347O = false;
        this.P = 0;
        this.Q = 0;
        this.R = false;
        this.S = false;
        this.T = false;
        this.U = false;
        this.V = false;
        this.W = 50;
        this.f8348X = false;
        this.f8349Y = 0;
        this.Z = 0;
        this.H0 = 30;
        this.L0 = false;
        this.P0 = false;
        this.V0 = 0;
        this.b1 = 3;
        this.g1 = false;
        this.p1 = false;
        this.u1 = false;
        this.v1 = false;
        this.y1 = false;
        this.C1 = false;
        this.H1 = false;
        this.L1 = false;
        this.P1 = false;
        this.T1 = false;
        this.V1 = true;
        this.b2 = false;
        this.g2 = 0;
        this.p2 = false;
        this.u2 = -1.0f;
        this.v2 = -1.0f;
        this.x2 = false;
        this.y2 = true;
        this.C2 = 1.0f;
        this.G2 = true;
        this.H2 = false;
        this.P2 = false;
        this.T2 = false;
        this.V2 = false;
        this.o3 = false;
        this.C3 = false;
        this.G3 = false;
        this.H3 = 0;
        this.P3 = false;
        this.V3 = null;
        this.b4 = new HashSet();
        this.k4 = null;
        this.l4 = TEPreviewSizeStrategy.DEFAULT;
        this.a = context;
    }

    public TECameraSettings(Context context, int i) {
        this.b = 1;
        this.c = new TEFrameRateRange(7, 30);
        this.d = 0;
        this.e = 0;
        this.f = -1;
        this.g = 17;
        this.h = 0;
        this.i = 300;
        this.j = false;
        this.k = false;
        this.l = false;
        this.f8350m = true;
        this.n = false;
        this.o = false;
        this.p = false;
        this.q = false;
        this.r = false;
        this.mEnableMonitorRuntimeInfo = false;
        this.mRuntimeInfoMonitorPeriod = 5000L;
        this.s = -1.0f;
        this.f8351t = 0;
        this.u = false;
        this.v = new TEFrameSizei(OpenOptimizeTakePhotoMaxH.OPTION_H, OpenOptimizeTakePhotoMaxW.OPTION_W);
        this.w = new TEFrameSizei(1920, 1080);
        this.x = 0;
        this.y = 0;
        this.z = 0;
        this.A = 1;
        this.B = false;
        this.C = 1L;
        this.D = 0.0f;
        this.E = false;
        this.F = false;
        this.G = false;
        this.H = 0;
        this.I = 1;
        this.f8346J = new Bundle();
        this.K = "0";
        this.L = GeckoXAdapter.INVALID_BUCKET_ID;
        this.M = new C632030Oju();
        this.N = true;
        this.f8347O = false;
        this.P = 0;
        this.Q = 0;
        this.R = false;
        this.S = false;
        this.T = false;
        this.U = false;
        this.V = false;
        this.W = 50;
        this.f8348X = false;
        this.f8349Y = 0;
        this.Z = 0;
        this.H0 = 30;
        this.L0 = false;
        this.P0 = false;
        this.V0 = 0;
        this.b1 = 3;
        this.g1 = false;
        this.p1 = false;
        this.u1 = false;
        this.v1 = false;
        this.y1 = false;
        this.C1 = false;
        this.H1 = false;
        this.L1 = false;
        this.P1 = false;
        this.T1 = false;
        this.V1 = true;
        this.b2 = false;
        this.g2 = 0;
        this.p2 = false;
        this.u2 = -1.0f;
        this.v2 = -1.0f;
        this.x2 = false;
        this.y2 = true;
        this.C2 = 1.0f;
        this.G2 = true;
        this.H2 = false;
        this.P2 = false;
        this.T2 = false;
        this.V2 = false;
        this.o3 = false;
        this.C3 = false;
        this.G3 = false;
        this.H3 = 0;
        this.P3 = false;
        this.V3 = null;
        this.b4 = new HashSet();
        this.k4 = null;
        this.l4 = TEPreviewSizeStrategy.DEFAULT;
        this.a = context;
        this.b = i;
    }

    public TECameraSettings(Context context, int i, int i2, int i3) {
        this.b = 1;
        this.c = new TEFrameRateRange(7, 30);
        this.d = 0;
        this.e = 0;
        this.f = -1;
        this.g = 17;
        this.h = 0;
        this.i = 300;
        this.j = false;
        this.k = false;
        this.l = false;
        this.f8350m = true;
        this.n = false;
        this.o = false;
        this.p = false;
        this.q = false;
        this.r = false;
        this.mEnableMonitorRuntimeInfo = false;
        this.mRuntimeInfoMonitorPeriod = 5000L;
        this.s = -1.0f;
        this.f8351t = 0;
        this.u = false;
        this.v = new TEFrameSizei(OpenOptimizeTakePhotoMaxH.OPTION_H, OpenOptimizeTakePhotoMaxW.OPTION_W);
        this.w = new TEFrameSizei(1920, 1080);
        this.x = 0;
        this.y = 0;
        this.z = 0;
        this.A = 1;
        this.B = false;
        this.C = 1L;
        this.D = 0.0f;
        this.E = false;
        this.F = false;
        this.G = false;
        this.H = 0;
        this.I = 1;
        this.f8346J = new Bundle();
        this.K = "0";
        this.L = GeckoXAdapter.INVALID_BUCKET_ID;
        this.M = new C632030Oju();
        this.N = true;
        this.f8347O = false;
        this.P = 0;
        this.Q = 0;
        this.R = false;
        this.S = false;
        this.T = false;
        this.U = false;
        this.V = false;
        this.W = 50;
        this.f8348X = false;
        this.f8349Y = 0;
        this.Z = 0;
        this.H0 = 30;
        this.L0 = false;
        this.P0 = false;
        this.V0 = 0;
        this.b1 = 3;
        this.g1 = false;
        this.p1 = false;
        this.u1 = false;
        this.v1 = false;
        this.y1 = false;
        this.C1 = false;
        this.H1 = false;
        this.L1 = false;
        this.P1 = false;
        this.T1 = false;
        this.V1 = true;
        this.b2 = false;
        this.g2 = 0;
        this.p2 = false;
        this.u2 = -1.0f;
        this.v2 = -1.0f;
        this.x2 = false;
        this.y2 = true;
        this.C2 = 1.0f;
        this.G2 = true;
        this.H2 = false;
        this.P2 = false;
        this.T2 = false;
        this.V2 = false;
        this.o3 = false;
        this.C3 = false;
        this.G3 = false;
        this.H3 = 0;
        this.P3 = false;
        this.V3 = null;
        this.b4 = new HashSet();
        this.k4 = null;
        this.l4 = TEPreviewSizeStrategy.DEFAULT;
        this.a = context;
        this.b = i;
        TEFrameSizei tEFrameSizei = this.v;
        tEFrameSizei.a = i2;
        tEFrameSizei.b = i3;
    }
}
