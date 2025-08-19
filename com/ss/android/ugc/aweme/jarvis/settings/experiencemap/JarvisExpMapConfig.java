package com.ss.android.ugc.aweme.jarvis.settings.experiencemap;

import X.C1261500ip7;
import com.bytedance.jarvis.experiencemap.config.Config;
import com.bytedance.jarvis.experiencemap.config.impl.CpuConfig;
import com.bytedance.jarvis.experiencemap.config.impl.ElseConfig;
import com.bytedance.jarvis.experiencemap.config.impl.GcConfig;
import com.bytedance.jarvis.experiencemap.config.impl.InteractConfig;
import com.bytedance.jarvis.experiencemap.config.impl.LightCpuConfig;
import com.bytedance.jarvis.experiencemap.config.impl.LightMemoryConfig;
import com.bytedance.jarvis.experiencemap.config.impl.MemoryConfig;
import com.bytedance.jarvis.experiencemap.config.impl.TrafficConfig;
import com.bytedance.jarvis.experiencemap.config.impl.ViewConfig;
import com.bytedance.jarvis.experiencemap.config.impl.VisionConfig;

/* loaded from: classes21.dex */
public class JarvisExpMapConfig {
    public int bgIntervalTime;
    public int bufferSize;
    public CpuConfig cpu;
    public LightCpuConfig cpuLight;
    public GcConfig gc;
    public InteractConfig interact;
    public int intervalTime;
    public MemoryConfig memory;
    public LightMemoryConfig memoryLight;
    public boolean open;
    public ElseConfig other;
    public int reportMode;
    public TrafficConfig traffic;
    public ViewConfig view;
    public VisionConfig vision;

    public int getBgIntervalTime() {
        return this.bgIntervalTime;
    }

    public int getBufferSize() {
        return this.bufferSize;
    }

    public CpuConfig getCpu() {
        return this.cpu;
    }

    public LightCpuConfig getCpuLight() {
        return this.cpuLight;
    }

    public GcConfig getGc() {
        return this.gc;
    }

    public InteractConfig getInteract() {
        return this.interact;
    }

    public int getIntervalTime() {
        return this.intervalTime;
    }

    public MemoryConfig getMemory() {
        return this.memory;
    }

    public LightMemoryConfig getMemoryLight() {
        return this.memoryLight;
    }

    public ElseConfig getOther() {
        return this.other;
    }

    public int getReportMode() {
        return this.reportMode;
    }

    public TrafficConfig getTraffic() {
        return this.traffic;
    }

    public ViewConfig getView() {
        return this.view;
    }

    public VisionConfig getVision() {
        return this.vision;
    }

    public boolean isOpen() {
        return this.open;
    }

    public Config packed() {
        C1261500ip7 c1261500ip7Builder = Config.builder();
        c1261500ip7Builder.LIZ = this.open;
        c1261500ip7Builder.LIZIZ = this.bufferSize;
        c1261500ip7Builder.LIZJ = this.reportMode;
        c1261500ip7Builder.LIZLLL = this.intervalTime;
        c1261500ip7Builder.LJ = this.bgIntervalTime;
        c1261500ip7Builder.LJFF = this.cpu;
        c1261500ip7Builder.LJI = this.cpuLight;
        c1261500ip7Builder.LJII = this.gc;
        c1261500ip7Builder.LJIIIIZZ = this.memory;
        c1261500ip7Builder.LJIIIZ = this.memoryLight;
        c1261500ip7Builder.LJIIJ = this.traffic;
        c1261500ip7Builder.LJIIJJI = this.vision;
        c1261500ip7Builder.LJIIL = this.interact;
        c1261500ip7Builder.LJIILIIL = this.other;
        c1261500ip7Builder.LJIILJJIL = this.view;
        c1261500ip7Builder.LJIILL = false;
        return new Config(c1261500ip7Builder);
    }

    public void setBgIntervalTime(int i) {
        this.bgIntervalTime = i;
    }

    public void setBufferSize(int i) {
        this.bufferSize = i;
    }

    public void setCpu(CpuConfig cpuConfig) {
        this.cpu = cpuConfig;
    }

    public void setCpuLight(LightCpuConfig lightCpuConfig) {
        this.cpuLight = lightCpuConfig;
    }

    public void setGc(GcConfig gcConfig) {
        this.gc = gcConfig;
    }

    public void setInteract(InteractConfig interactConfig) {
        this.interact = interactConfig;
    }

    public void setIntervalTime(int i) {
        this.intervalTime = i;
    }

    public void setMemory(MemoryConfig memoryConfig) {
        this.memory = memoryConfig;
    }

    public void setMemoryLight(LightMemoryConfig lightMemoryConfig) {
        this.memoryLight = lightMemoryConfig;
    }

    public void setOpen(boolean z) {
        this.open = z;
    }

    public void setOther(ElseConfig elseConfig) {
        this.other = elseConfig;
    }

    public void setReportMode(int i) {
        this.reportMode = i;
    }

    public void setTraffic(TrafficConfig trafficConfig) {
        this.traffic = trafficConfig;
    }

    public void setView(ViewConfig viewConfig) {
        this.view = viewConfig;
    }

    public void setVision(VisionConfig visionConfig) {
        this.vision = visionConfig;
    }
}
