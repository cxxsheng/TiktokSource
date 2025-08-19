package com.bytedance.jarvis.core.config;

import X.C1261040ioN;
import com.bytedance.jarvis.core.scene.monitor.ANRRiskMonitorConfig;
import com.bytedance.jarvis.core.scene.monitor.ContinuousDropMonitorConfig;
import com.bytedance.jarvis.core.scene.monitor.ScreenRecordMonitorConfig;
import com.bytedance.jarvis.cpu.CpuMonitorConfig;
import com.bytedance.jarvis.experiencemap.UserExpMapMonitorConfig;
import com.bytedance.jarvis.memory.monitor.MemMonitorConfig;
import com.bytedance.jarvis.scene.AnrMonitorConfig;
import com.bytedance.jarvis.scene.AppStartMonitorConfig;
import com.bytedance.jarvis.scene.FeedbackMonitorConfig;
import com.bytedance.jarvis.scene.GeneralMonitorConfig;
import com.bytedance.jarvis.scene.MainThreadSlowGCMonitorConfig;
import com.bytedance.jarvis.scene.SpikeAllocationMonitorConfig;
import com.bytedance.jarvis.scene.SpikeCPUTimeMonitorConfig;
import com.bytedance.jarvis.scene.VideoPlayMonitorConfig;
import com.bytedance.jarvis.trace.binder.BinderMonitorConfig;
import com.bytedance.jarvis.trace.fps.JankFrameMonitorConfig;
import com.bytedance.jarvis.trace.fps.JankMessageMonitorConfig;
import com.bytedance.jarvis.trace.fps.expmap.FpsMonitorConfig;
import com.bytedance.jarvis.trace.lock.LockMonitorConfig;
import com.bytedance.jarvis.trace.message.MessageMonitorConfig;
import com.bytedance.jarvis.trace.metrics.MetricsMonitorConfig;
import com.bytedance.jarvis.trace.stack.SamplingMonitorConfig;

/* loaded from: classes21.dex */
public class PackedMonitorConfig {
    public final AnrMonitorConfig anrMonitorConfig;
    public final ANRRiskMonitorConfig anrRiskMonitorConfig;
    public final AppStartMonitorConfig appStartMonitorConfig;
    public final boolean asyncInit;
    public final BinderMonitorConfig binderMonitorConfig;
    public final ContinuousDropMonitorConfig continuousDropMonitorConfig;
    public final CpuMonitorConfig cpuConfig;
    public final FeedbackMonitorConfig feedbackMonitorConfig;
    public final FpsMonitorConfig fpsMonitorConfig;
    public final GeneralMonitorConfig generalMonitorConfig;
    public final JankFrameMonitorConfig jankFrameMonitorConfig;
    public final JankMessageMonitorConfig jankMessageMonitorConfig;
    public final LockMonitorConfig lockMonitorConfig;
    public final MainThreadSlowGCMonitorConfig mainThreadSlowGCMonitorConfig;
    public final MemMonitorConfig memConfig;
    public final MessageMonitorConfig messageMonitorConfig;
    public final MetricsMonitorConfig metricsMonitorConfig;
    public final boolean preciseClock;
    public final SamplingMonitorConfig samplingMonitorConfig;
    public final ScreenRecordMonitorConfig screenRecordMonitorConfig;
    public final SpikeAllocationMonitorConfig spikeAllocationMonitorConfig;
    public final SpikeCPUTimeMonitorConfig spikeCPUTimeMonitorConfig;
    public final UserExpMapMonitorConfig userExpMapMonitorConfig;
    public final VideoPlayMonitorConfig videoPlayMonitorConfig;

    public AnrMonitorConfig getAnrMonitorConfig() {
        return this.anrMonitorConfig;
    }

    public ANRRiskMonitorConfig getAnrRiskMonitorConfig() {
        return this.anrRiskMonitorConfig;
    }

    public AppStartMonitorConfig getAppStartMonitorConfig() {
        return this.appStartMonitorConfig;
    }

    public BinderMonitorConfig getBinderMonitorConfig() {
        return this.binderMonitorConfig;
    }

    public ContinuousDropMonitorConfig getContinuousDropMonitorConfig() {
        return this.continuousDropMonitorConfig;
    }

    public CpuMonitorConfig getCpuConfig() {
        return this.cpuConfig;
    }

    public FeedbackMonitorConfig getFeedbackMonitorConfig() {
        return this.feedbackMonitorConfig;
    }

    public FpsMonitorConfig getFpsMonitorConfig() {
        return this.fpsMonitorConfig;
    }

    public GeneralMonitorConfig getGeneralMonitorConfig() {
        return this.generalMonitorConfig;
    }

    public JankFrameMonitorConfig getJankFrameMonitorConfig() {
        return this.jankFrameMonitorConfig;
    }

    public JankMessageMonitorConfig getJankMessageMonitorConfig() {
        return this.jankMessageMonitorConfig;
    }

    public LockMonitorConfig getLockMonitorConfig() {
        return this.lockMonitorConfig;
    }

    public MainThreadSlowGCMonitorConfig getMainThreadSlowGCMonitorConfig() {
        return this.mainThreadSlowGCMonitorConfig;
    }

    public MemMonitorConfig getMemConfig() {
        return this.memConfig;
    }

    public MessageMonitorConfig getMessageMonitorConfig() {
        return this.messageMonitorConfig;
    }

    public MetricsMonitorConfig getMetricsMonitorConfig() {
        return this.metricsMonitorConfig;
    }

    public SamplingMonitorConfig getSamplingMonitorConfig() {
        return this.samplingMonitorConfig;
    }

    public ScreenRecordMonitorConfig getScreenRecordMonitorConfig() {
        return this.screenRecordMonitorConfig;
    }

    public SpikeAllocationMonitorConfig getSpikeAllocationMonitorConfig() {
        return this.spikeAllocationMonitorConfig;
    }

    public SpikeCPUTimeMonitorConfig getSpikeCPUTimeMonitorConfig() {
        return this.spikeCPUTimeMonitorConfig;
    }

    public UserExpMapMonitorConfig getUserExpMapMonitorConfig() {
        return this.userExpMapMonitorConfig;
    }

    public VideoPlayMonitorConfig getVideoPlayMonitorConfig() {
        return this.videoPlayMonitorConfig;
    }

    public boolean isAsyncInit() {
        return this.asyncInit;
    }

    public boolean isPreciseClock() {
        return this.preciseClock;
    }

    public static C1261040ioN builder() {
        return new C1261040ioN();
    }

    public static C1261040ioN builder(PackedMonitorConfig packedMonitorConfig) {
        return new C1261040ioN(packedMonitorConfig);
    }

    public PackedMonitorConfig(C1261040ioN c1261040ioN) {
        this.binderMonitorConfig = c1261040ioN.LIZJ;
        this.lockMonitorConfig = c1261040ioN.LIZLLL;
        this.cpuConfig = c1261040ioN.LJ;
        this.memConfig = c1261040ioN.LJFF;
        this.samplingMonitorConfig = c1261040ioN.LJI;
        this.messageMonitorConfig = c1261040ioN.LJII;
        this.jankFrameMonitorConfig = c1261040ioN.LJIIIIZZ;
        this.fpsMonitorConfig = c1261040ioN.LJIIIZ;
        this.jankMessageMonitorConfig = c1261040ioN.LJIIJ;
        this.anrMonitorConfig = c1261040ioN.LJIIJJI;
        this.appStartMonitorConfig = c1261040ioN.LJIIL;
        this.userExpMapMonitorConfig = c1261040ioN.LJIILIIL;
        this.videoPlayMonitorConfig = c1261040ioN.LJIILL;
        this.metricsMonitorConfig = c1261040ioN.LJIILLIIL;
        this.preciseClock = c1261040ioN.LIZ;
        this.generalMonitorConfig = c1261040ioN.LJIILJJIL;
        this.feedbackMonitorConfig = c1261040ioN.LJIIZILJ;
        this.spikeAllocationMonitorConfig = c1261040ioN.LJIJ;
        this.mainThreadSlowGCMonitorConfig = c1261040ioN.LJIJI;
        this.spikeCPUTimeMonitorConfig = c1261040ioN.LJIJJ;
        this.continuousDropMonitorConfig = c1261040ioN.LJIL;
        this.screenRecordMonitorConfig = c1261040ioN.LJIJJLI;
        this.anrRiskMonitorConfig = c1261040ioN.LJJ;
        this.asyncInit = c1261040ioN.LIZIZ;
    }
}
