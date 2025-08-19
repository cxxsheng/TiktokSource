package com.bytedance.jarvis.experiencemap.config;

import X.C1261500ip7;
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
public class Config {
    public final int bgIntervalTime;
    public final int bufferSize;
    public final CpuConfig cpu;
    public final LightCpuConfig cpuLight;
    public final boolean debugMode;
    public final GcConfig gc;
    public final InteractConfig interact;
    public final int intervalTime;
    public final MemoryConfig memory;
    public final LightMemoryConfig memoryLight;
    public final boolean open;
    public final ElseConfig other;
    public final int reportMode;
    public final TrafficConfig traffic;
    public final ViewConfig view;
    public final VisionConfig vision;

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

    public boolean isDebugMode() {
        return this.debugMode;
    }

    public boolean isOpen() {
        return this.open;
    }

    public static C1261500ip7 builder() {
        return new C1261500ip7();
    }

    public Config(C1261500ip7 c1261500ip7) {
        this.open = c1261500ip7.LIZ;
        this.bufferSize = c1261500ip7.LIZIZ;
        this.reportMode = c1261500ip7.LIZJ;
        this.intervalTime = c1261500ip7.LIZLLL;
        this.bgIntervalTime = c1261500ip7.LJ;
        this.cpu = c1261500ip7.LJFF;
        this.cpuLight = c1261500ip7.LJI;
        this.gc = c1261500ip7.LJII;
        this.memory = c1261500ip7.LJIIIIZZ;
        this.memoryLight = c1261500ip7.LJIIIZ;
        this.traffic = c1261500ip7.LJIIJ;
        this.vision = c1261500ip7.LJIIJJI;
        this.interact = c1261500ip7.LJIIL;
        this.other = c1261500ip7.LJIILIIL;
        this.view = c1261500ip7.LJIILJJIL;
        this.debugMode = c1261500ip7.LJIILL;
    }
}
