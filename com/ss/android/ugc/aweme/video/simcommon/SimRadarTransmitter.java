package com.ss.android.ugc.aweme.video.simcommon;

import X.C1272720j7D;
import X.InterfaceC1272730j7E;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ttnet.TTNetInit;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.video.experiment.ALogWriteFuncAddrExp;
import com.ss.android.ugc.aweme.video.experiment.AnalyzerEnabledExp;
import com.ss.android.ugc.aweme.video.experiment.RemoteTransmitEnabledExp;
import com.ss.android.ugc.aweme.video.experiment.SDKALogOptEnabledExp;
import com.ss.android.ugc.aweme.video.experiment.SDKKernelLogLeverExp;
import com.ss.android.ugc.aweme.video.experiment.SDKKernelLogLeverPreciseExp;
import com.ss.android.ugc.aweme.video.experiment.SDKLogNotifyLevelExp;
import com.ss.android.ugc.aweme.video.experiment.SDKTransmitEnabledExp;
import com.ss.android.ugc.aweme.video.experiment.ScalpelLogEnabledExp;
import com.ss.android.ugc.aweme.video.experiment.ScalpelTagEnabledExp;
import com.ss.android.ugc.aweme.video.experiment.SimRadarEnabledExp;
import com.ss.android.ugc.playerkit.radar.IRadarTransmitter;
import kotlin.Lazy;
import org.json.JSONObject;

/* loaded from: classes44.dex */
public class SimRadarTransmitter implements IRadarTransmitter {
    @Override // com.ss.android.ugc.playerkit.radar.IRadarTransmitter
    public final /* synthetic */ void transmitE(String str, Exception exc) {
        IRadarTransmitter.CC.$default$transmitE(this, str, exc);
    }

    @Override // com.ss.android.ugc.playerkit.radar.IRadarTransmitter
    public final /* synthetic */ void transmitI(String str) {
        IRadarTransmitter.CC.$default$transmitI(this, str);
    }

    private boolean inTestEnv() {
        return false;
    }

    @Override // com.ss.android.ugc.playerkit.radar.IRadarTransmitter
    public long getALogSimpleWriteFuncAddr() {
        return ALog.getALogSimpleWriteFuncAddr();
    }

    @Override // com.ss.android.ugc.playerkit.radar.IRadarTransmitter
    public int networkQualityType() {
        return TTNetInit.getEffectiveConnectionType();
    }

    @Override // com.ss.android.ugc.playerkit.radar.IRadarTransmitter
    public boolean aLogWriteFuncAddrEnabled() {
        Lazy lazy = ALogWriteFuncAddrExp.LIZ;
        return ((Boolean) ALogWriteFuncAddrExp.LIZ.getValue()).booleanValue();
    }

    @Override // com.ss.android.ugc.playerkit.radar.IRadarTransmitter
    public int kernelLogLever() {
        Lazy lazy = SDKKernelLogLeverExp.LIZ;
        return ((Number) SDKKernelLogLeverExp.LIZ.getValue()).intValue();
    }

    @Override // com.ss.android.ugc.playerkit.radar.IRadarTransmitter
    public int kernelLogLeverPrecise() {
        Lazy lazy = SDKKernelLogLeverPreciseExp.LIZ;
        return ((Number) SDKKernelLogLeverPreciseExp.LIZ.getValue()).intValue();
    }

    @Override // com.ss.android.ugc.playerkit.radar.IRadarTransmitter
    public int logNotifyLevel() {
        Lazy lazy = SDKLogNotifyLevelExp.LIZ;
        return ((Number) SDKLogNotifyLevelExp.LIZ.getValue()).intValue();
    }

    @Override // com.ss.android.ugc.playerkit.radar.IRadarTransmitter
    public boolean ttSDKALogOptEnabled() {
        Lazy lazy = SDKALogOptEnabledExp.LIZ;
        return ((Boolean) SDKALogOptEnabledExp.LIZ.getValue()).booleanValue();
    }

    @Override // com.ss.android.ugc.playerkit.radar.IRadarTransmitter
    public boolean analyzerEnabled() {
        if (ScalpelLogEnabledExp.LIZ() && ((Boolean) AnalyzerEnabledExp.LIZ.getValue()).booleanValue()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.playerkit.radar.IRadarTransmitter
    public boolean enabled() {
        Lazy lazy = SimRadarEnabledExp.LIZ;
        if (!((Boolean) SimRadarEnabledExp.LIZ.getValue()).booleanValue() && !inTestEnv()) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.playerkit.radar.IRadarTransmitter
    public int networkHttpRttMs() {
        try {
            return TTNetInit.getNetworkQuality().LIZIZ;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vi.sim24.sim54", "nethtrttms", "java/lang/Exception", ProfileManager.VERSION);
            return -1;
        }
    }

    @Override // com.ss.android.ugc.playerkit.radar.IRadarTransmitter
    public boolean remoteTransmitEnabled() {
        Lazy lazy = RemoteTransmitEnabledExp.LIZ;
        if (!((Boolean) RemoteTransmitEnabledExp.LIZ.getValue()).booleanValue() && !inTestEnv()) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.playerkit.radar.IRadarTransmitter
    public boolean sdkTransmitEnabled() {
        Lazy lazy = SDKTransmitEnabledExp.LIZ;
        if (!((Boolean) SDKTransmitEnabledExp.LIZ.getValue()).booleanValue() && !inTestEnv()) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.playerkit.radar.IRadarTransmitter
    public void startVideo(String str) {
        InterfaceC1272730j7E interfaceC1272730j7E;
        if (str != null && (interfaceC1272730j7E = C1272720j7D.LIZ) != null) {
            interfaceC1272730j7E.LIZ(str);
        }
    }

    @Override // com.ss.android.ugc.playerkit.radar.IRadarTransmitter
    public void tag(String str) {
        InterfaceC1272730j7E interfaceC1272730j7E;
        if (((Boolean) ScalpelTagEnabledExp.LIZ.getValue()).booleanValue() && (interfaceC1272730j7E = C1272720j7D.LIZ) != null) {
            interfaceC1272730j7E.tag(str);
        }
    }

    @Override // com.ss.android.ugc.playerkit.radar.IRadarTransmitter
    public void transmitEvent(String str, JSONObject jSONObject) {
        if (ScalpelLogEnabledExp.LIZ()) {
            C1272720j7D.onEvent(str, jSONObject);
        }
    }

    @Override // com.ss.android.ugc.playerkit.radar.IRadarTransmitter
    public void transmitI(String str, String str2) {
        log(4, str, str2);
        if (ScalpelLogEnabledExp.LIZ()) {
            C1272720j7D.LIZ(4, str, str2, null);
        }
    }

    @Override // com.ss.android.ugc.playerkit.radar.IRadarTransmitter
    public void transmitW(String str, String str2) {
        log(5, str, str2);
        if (ScalpelLogEnabledExp.LIZ()) {
            C1272720j7D.LIZ(4, str, str2, null);
        }
    }

    private void log(int i, String str, String str2) {
        CrashlyticsWrapper.log(i, str, str2);
    }

    @Override // com.ss.android.ugc.playerkit.radar.IRadarTransmitter
    public void transmitE(String str, String str2, Exception exc) {
        log(6, str, str2);
        if (exc != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str2);
            sb.append("->");
            sb.append(exc.getMessage());
            str2 = StringBuilderCache.release(sb);
        }
        if (ScalpelLogEnabledExp.LIZ()) {
            C1272720j7D.LIZ(6, str, str2, exc);
        }
    }
}
