package com.ss.android.ugc.aweme.jarvis.settings;

import X.C1261040ioN;
import com.bytedance.jarvis.core.config.PackedMonitorConfig;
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
public class JarvisConfig {
    public AnrMonitorConfig anrMonitorConfig;
    public ANRRiskMonitorConfig anrRiskMonitorConfig;
    public boolean apmAllocationListener;
    public AppStartMonitorConfig appStartMonitorConfig;
    public boolean asyncInit;
    public BinderMonitorConfig binderMonitorConfig;
    public ContinuousDropMonitorConfig continuousDropMonitorConfig;
    public CpuMonitorConfig cpuConfig;
    public FeedbackMonitorConfig feedbackMonitorConfig;
    public FpsMonitorConfig fpsMonitorConfig;
    public GeneralMonitorConfig generalMonitorConfig;
    public JankFrameMonitorConfig jankFrameMonitorConfig;
    public JankMessageMonitorConfig jankMessageMonitorConfig;
    public LockMonitorConfig lockMonitorConfig;
    public MemMonitorConfig memConfig;
    public MessageMonitorConfig messageMonitorConfig;
    public MetricsMonitorConfig metricsMonitorConfig;
    public SamplingMonitorConfig samplingMonitorConfig;
    public ScreenRecordMonitorConfig screenRecordMonitorConfig;
    public int sliceDurationMs = 60000;
    public boolean sliceMode;
    public MainThreadSlowGCMonitorConfig slowGCMonitorConfig;
    public SpikeAllocationMonitorConfig spikeAllocationMonitorConfig;
    public SpikeCPUTimeMonitorConfig spikeCPUTimeMonitorConfig;
    public UserExpMapMonitorConfig userExpMapMonitorConfig;
    public VideoPlayMonitorConfig videoPlayMonitorConfig;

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

    public int getSliceDurationMs() {
        return this.sliceDurationMs;
    }

    public MainThreadSlowGCMonitorConfig getSlowGCMonitorConfig() {
        return this.slowGCMonitorConfig;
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

    public boolean isApmAllocationListener() {
        return this.apmAllocationListener;
    }

    public boolean isAsyncInit() {
        return this.asyncInit;
    }

    public boolean isSliceMode() {
        return this.sliceMode;
    }

    public PackedMonitorConfig packed() {
        C1261040ioN c1261040ioNBuilder = PackedMonitorConfig.builder();
        c1261040ioNBuilder.LIZJ = this.binderMonitorConfig;
        c1261040ioNBuilder.LIZLLL = this.lockMonitorConfig;
        c1261040ioNBuilder.LJ = this.cpuConfig;
        c1261040ioNBuilder.LJFF = this.memConfig;
        c1261040ioNBuilder.LJIIJJI = this.anrMonitorConfig;
        c1261040ioNBuilder.LJIIL = this.appStartMonitorConfig;
        c1261040ioNBuilder.LJIIIIZZ = this.jankFrameMonitorConfig;
        c1261040ioNBuilder.LJIIJ = this.jankMessageMonitorConfig;
        c1261040ioNBuilder.LJIIIZ = this.fpsMonitorConfig;
        c1261040ioNBuilder.LJII = this.messageMonitorConfig;
        c1261040ioNBuilder.LJIILIIL = this.userExpMapMonitorConfig;
        c1261040ioNBuilder.LJI = this.samplingMonitorConfig;
        c1261040ioNBuilder.LJIILJJIL = this.generalMonitorConfig;
        c1261040ioNBuilder.LJIIZILJ = this.feedbackMonitorConfig;
        c1261040ioNBuilder.LJIILLIIL = this.metricsMonitorConfig;
        c1261040ioNBuilder.LJIJ = this.spikeAllocationMonitorConfig;
        c1261040ioNBuilder.LJIJI = this.slowGCMonitorConfig;
        c1261040ioNBuilder.LJIJJ = this.spikeCPUTimeMonitorConfig;
        c1261040ioNBuilder.LIZIZ = this.asyncInit;
        c1261040ioNBuilder.LJIILL = this.videoPlayMonitorConfig;
        c1261040ioNBuilder.LJIJJLI = this.screenRecordMonitorConfig;
        c1261040ioNBuilder.LJIL = this.continuousDropMonitorConfig;
        c1261040ioNBuilder.LJJ = this.anrRiskMonitorConfig;
        return new PackedMonitorConfig(c1261040ioNBuilder);
    }

    public void setAnrMonitorConfig(AnrMonitorConfig anrMonitorConfig) {
        this.anrMonitorConfig = anrMonitorConfig;
    }

    public void setAnrRiskMonitorConfig(ANRRiskMonitorConfig aNRRiskMonitorConfig) {
        this.anrRiskMonitorConfig = aNRRiskMonitorConfig;
    }

    public void setApmAllocationListener(boolean z) {
        this.apmAllocationListener = z;
    }

    public void setAppStartMonitorConfig(AppStartMonitorConfig appStartMonitorConfig) {
        this.appStartMonitorConfig = appStartMonitorConfig;
    }

    public void setAsyncInit(boolean z) {
        this.asyncInit = z;
    }

    public void setBinderMonitorConfig(BinderMonitorConfig binderMonitorConfig) {
        this.binderMonitorConfig = binderMonitorConfig;
    }

    public void setContinuousDropMonitorConfig(ContinuousDropMonitorConfig continuousDropMonitorConfig) {
        this.continuousDropMonitorConfig = continuousDropMonitorConfig;
    }

    public void setCpuConfig(CpuMonitorConfig cpuMonitorConfig) {
        this.cpuConfig = cpuMonitorConfig;
    }

    public void setFeedbackMonitorConfig(FeedbackMonitorConfig feedbackMonitorConfig) {
        this.feedbackMonitorConfig = feedbackMonitorConfig;
    }

    public void setFpsMonitorConfig(FpsMonitorConfig fpsMonitorConfig) {
        this.fpsMonitorConfig = fpsMonitorConfig;
    }

    public void setGeneralMonitorConfig(GeneralMonitorConfig generalMonitorConfig) {
        this.generalMonitorConfig = generalMonitorConfig;
    }

    public void setJankFrameMonitorConfig(JankFrameMonitorConfig jankFrameMonitorConfig) {
        this.jankFrameMonitorConfig = jankFrameMonitorConfig;
    }

    public void setJankMessageMonitorConfig(JankMessageMonitorConfig jankMessageMonitorConfig) {
        this.jankMessageMonitorConfig = jankMessageMonitorConfig;
    }

    public void setLockMonitorConfig(LockMonitorConfig lockMonitorConfig) {
        this.lockMonitorConfig = lockMonitorConfig;
    }

    public void setMemConfig(MemMonitorConfig memMonitorConfig) {
        this.memConfig = memMonitorConfig;
    }

    public void setMessageMonitorConfig(MessageMonitorConfig messageMonitorConfig) {
        this.messageMonitorConfig = messageMonitorConfig;
    }

    public void setMetricsMonitorConfig(MetricsMonitorConfig metricsMonitorConfig) {
        this.metricsMonitorConfig = metricsMonitorConfig;
    }

    public void setSamplingMonitorConfig(SamplingMonitorConfig samplingMonitorConfig) {
        this.samplingMonitorConfig = samplingMonitorConfig;
    }

    public void setScreenRecordMonitorConfig(ScreenRecordMonitorConfig screenRecordMonitorConfig) {
        this.screenRecordMonitorConfig = screenRecordMonitorConfig;
    }

    public void setSliceDurationMs(int i) {
        this.sliceDurationMs = i;
    }

    public void setSliceMode(boolean z) {
        this.sliceMode = z;
    }

    public void setSlowGCMonitorConfig(MainThreadSlowGCMonitorConfig mainThreadSlowGCMonitorConfig) {
        this.slowGCMonitorConfig = mainThreadSlowGCMonitorConfig;
    }

    public void setSpikeAllocationMonitorConfig(SpikeAllocationMonitorConfig spikeAllocationMonitorConfig) {
        this.spikeAllocationMonitorConfig = spikeAllocationMonitorConfig;
    }

    public void setSpikeCPUTimeMonitorConfig(SpikeCPUTimeMonitorConfig spikeCPUTimeMonitorConfig) {
        this.spikeCPUTimeMonitorConfig = spikeCPUTimeMonitorConfig;
    }

    public void setUserExpMapMonitorConfig(UserExpMapMonitorConfig userExpMapMonitorConfig) {
        this.userExpMapMonitorConfig = userExpMapMonitorConfig;
    }

    public void setVideoPlayMonitorConfig(VideoPlayMonitorConfig videoPlayMonitorConfig) {
        this.videoPlayMonitorConfig = videoPlayMonitorConfig;
    }
}
