package com.bytedance.apm.config;

import X.C1285040jR5;
import X.C1285800jSJ;
import X.C629902Ra;
import X.InterfaceC1286650jTg;
import com.bytedance.apm.ApmContext;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes21.dex */
public class ApmInitConfig {
    public final int LIZ;
    public boolean LIZIZ;
    public long LIZJ;
    public final long LIZLLL;
    public boolean LJ;
    public long LJFF;
    public final boolean LJI;
    public final float LJII;
    public final int LJIIIIZZ;
    public final long LJIIIZ;
    public final C1285040jR5 LJIIJ;
    public final C1285800jSJ LJIIJJI;
    public final boolean LJIIL;
    public final boolean LJIILIIL;
    public final boolean LJIILJJIL;
    public final boolean LJIILL;
    public final boolean LJIILLIIL;
    public final boolean LJIIZILJ;
    public final int LJIJ;
    public final boolean LJIJI;
    public final int LJIJJ;
    public final boolean LJIJJLI;
    public final boolean LJIL;
    public final InterfaceC1286650jTg LJJ;

    public static final class Builder {
        public boolean LIZIZ;
        public boolean LJ;
        public boolean LJI;
        public int LJII;
        public C1285040jR5 LJIIIZ;
        public C1285800jSJ LJIIJ;
        public boolean LJIIL;
        public boolean LJIILIIL;
        public boolean LJIILJJIL;
        public boolean LJIILL;
        public boolean LJIILLIIL;
        public int LJIIZILJ;
        public boolean LJIJ;
        public boolean LJIJJ;
        public boolean LJIJJLI;
        public int LIZ = 1000;
        public long LIZJ = 20000;
        public final long LIZLLL = 15000;
        public long LJFF = 1000;
        public long LJIIIIZZ = 30000;
        public boolean LJIIJJI = true;
        public InterfaceC1286650jTg LJIL = new C629902Ra();
        public final float LJJ = -1.0f;
        public int LJIJI = 10;

        public ApmInitConfig build() {
            return new ApmInitConfig(this);
        }

        public Builder cacheBufferCount(int i) {
            this.LIZ = i;
            return this;
        }

        public Builder evilMethodThresholdMs(long j) {
            this.LJFF = j;
            return this;
        }

        public Builder reportEvilMethodSwitch(boolean z) {
            this.LJ = z;
            return this;
        }

        public Builder traceExtraCollectTimeMs(long j) {
            this.LJIIIIZZ = j;
            return this;
        }

        public Builder traceExtraFlag(int i) {
            this.LJII = i;
            return this;
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ApmInitConfig{mCacheBufferCount=");
        sb.append(this.LIZ);
        sb.append(", isReportCacheException=");
        sb.append(false);
        sb.append(", mViewIdmonitorPageSwitch=");
        sb.append(this.LIZIZ);
        sb.append(", mMaxValidPageLoadTimeMs=");
        sb.append(this.LIZJ);
        sb.append(", mMaxValidLaunchTimeMs=");
        sb.append(this.LIZLLL);
        sb.append(", mTraceListener=");
        sb.append((Object) null);
        sb.append(", mReportEvilMethodSwitch=");
        sb.append(this.LJ);
        sb.append(", mEvilMethodThresholdMs=");
        sb.append(this.LJFF);
        sb.append(", mLimitEvilMethodDepth=");
        sb.append(false);
        sb.append(", mFullFpsTracer=");
        sb.append(this.LJI);
        sb.append(", mActivityFps=");
        sb.append(false);
        sb.append(", mFpsTeaSampleRate=");
        sb.append(this.LJII);
        sb.append(", mBinderMonitor=");
        sb.append(false);
        sb.append(", mTraceExtraFlag=");
        sb.append(this.LJIIIIZZ);
        sb.append(", mTraceExtraCollectTimeMs=");
        sb.append(this.LJIIIZ);
        sb.append(", mActivityLeakDetectConfig=");
        sb.append(this.LJIIJ);
        sb.append(", mIgnoreNetMonitorUserAgentLabel='");
        sb.append((String) null);
        sb.append('\'');
        sb.append(", mProcessName='");
        sb.append((String) null);
        sb.append('\'');
        sb.append(", mEnableDeviceInfoOnPerfData=");
        sb.append(false);
        sb.append(", mLaunchConfig=");
        sb.append(this.LJIIJJI);
        sb.append(", mSupportMultiFrameRate=");
        sb.append(false);
        sb.append(", mEnableStorageCollector=");
        sb.append(this.LJIIL);
        sb.append(", mEnableCpuAllocOpt=");
        sb.append(this.LJIILIIL);
        sb.append(", mEnableFrameCostOpt=");
        sb.append(this.LJIILJJIL);
        sb.append(", mEnableLooperOpt=");
        sb.append(this.LJIILL);
        sb.append(", mEnableLooperDeepOpt=");
        sb.append(this.LJIILLIIL);
        sb.append(", mEnableFpsListenerOpt=");
        sb.append(this.LJIIZILJ);
        sb.append(", mEnableObserverDetect=");
        sb.append(this.LJIJ);
        sb.append(", mEnableMonitorInitOpt=");
        sb.append(this.LJIJI);
        sb.append(", mNetMonitorPatternDisable=");
        sb.append(false);
        sb.append(", mSoLoadPriority=");
        sb.append(this.LJIJJ);
        sb.append(", mEnableFrameTracerOpt=");
        sb.append(this.LJIJJLI);
        sb.append(", mAlogUploadStrategy=");
        sb.append(this.LJJ);
        sb.append(", mOptLooperMonitor=");
        sb.append(false);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public ApmInitConfig(Builder builder) {
        this.LIZ = builder.LIZ;
        this.LIZIZ = builder.LIZIZ;
        this.LIZJ = builder.LIZJ;
        this.LIZLLL = builder.LIZLLL;
        this.LJ = builder.LJ;
        this.LJFF = builder.LJFF;
        this.LJI = builder.LJI;
        this.LJIIIZ = builder.LJIIIIZZ;
        this.LJIIIIZZ = builder.LJII;
        this.LJIIJ = builder.LJIIIZ;
        this.LJIIJJI = builder.LJIIJ;
        ApmContext.setDebugMode(false);
        ApmContext.setInternalTest(false);
        this.LJJ = builder.LJIL;
        this.LJIIL = builder.LJIIJJI;
        this.LJII = builder.LJJ;
        this.LJIILIIL = builder.LJIIL;
        this.LJIILL = builder.LJIILIIL;
        this.LJIILLIIL = builder.LJIILJJIL;
        this.LJIJ = builder.LJIIZILJ;
        this.LJIJI = builder.LJIJ;
        this.LJIIZILJ = builder.LJIILL;
        this.LJIILJJIL = builder.LJIILLIIL;
        this.LJIJJ = builder.LJIJI;
        this.LJIJJLI = builder.LJIJJ;
        this.LJIL = builder.LJIJJLI;
    }
}
