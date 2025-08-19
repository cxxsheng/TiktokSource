package com.bytedance.bdp.serviceapi.hostimpl.cpu;

import com.bytedance.bdp.bdpbase.service.IBdpService;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes48.dex */
public interface BdpCpuSetService extends IBdpService {
    void bindBigCore();

    void disableClassVerify();

    void initJatoXL(BdpJatoConfig bdpJatoConfig);

    void initJitBlock(boolean z);

    boolean isInited();

    void lightJitBlockStart();

    void lightJitBlockStop();

    void logCutStart();

    void resetCoreBind();

    void setCompilerOptionsExplicit(int i, boolean z);

    void setJitCompileInterval(int i);

    void startBlockGc(String str);

    void stopBlockGc(String str);

    public static class BdpJatoConfig {
        public boolean bigCoreEnable;
        public boolean disableJitInlineAndDebugInfo;
        public boolean enable;
        public int jitBlock;
        public boolean launchSceneBlockGc;
        public boolean nonClassVerifyAlways;
        public boolean useLogCut;

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("BdpJatoConfig{enable=");
            sb.append(this.enable);
            sb.append(", nonClassVerifyAlways=");
            sb.append(this.nonClassVerifyAlways);
            sb.append(", launchSceneBlockGc=");
            sb.append(this.launchSceneBlockGc);
            sb.append(", useLogCut=");
            sb.append(this.useLogCut);
            sb.append(", disableJitInlineAndDebugInfo=");
            sb.append(this.disableJitInlineAndDebugInfo);
            sb.append('}');
            return StringBuilderCache.release(sb);
        }
    }
}
