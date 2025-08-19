package com.ss.android.ugc.playerkit.exp.model;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes36.dex */
public final class DaspSignalConfig {
    public boolean enable;
    public boolean jsonOpt;
    public boolean lazy;
    public HashMap<String, ArrayList<String>> mlFeatureSignals;
    public long probeInterval;
    public HashMap<String, RealtimeSignal> realtimeSignals;
    public HashMap<String, SampleSignal> sampleSignals;
    public HashMap<String, HashMap<String, SolariaSignal>> solariaSignals;

    public final boolean getEnable() {
        return this.enable;
    }

    public final boolean getJsonOpt() {
        return this.jsonOpt;
    }

    public final boolean getLazy() {
        return this.lazy;
    }

    public final HashMap<String, ArrayList<String>> getMlFeatureSignals() {
        return this.mlFeatureSignals;
    }

    public final long getProbeInterval() {
        return this.probeInterval;
    }

    public final HashMap<String, RealtimeSignal> getRealtimeSignals() {
        return this.realtimeSignals;
    }

    public final HashMap<String, SampleSignal> getSampleSignals() {
        return this.sampleSignals;
    }

    public final HashMap<String, HashMap<String, SolariaSignal>> getSolariaSignals() {
        return this.solariaSignals;
    }

    public final String formatOutput() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[enable: ");
        sb.append(this.enable);
        sb.append(" | lazy: ");
        sb.append(this.lazy);
        sb.append(" | probeInterval: ");
        sb.append(this.probeInterval);
        sb.append(']');
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strRelease);
        sb2.append("sample(");
        String strRelease2 = StringBuilderCache.release(sb2);
        HashMap<String, SampleSignal> map = this.sampleSignals;
        if (map != null) {
            for (Map.Entry<String, SampleSignal> entry : map.entrySet()) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(strRelease2);
                sb3.append('{');
                sb3.append(entry.getKey());
                sb3.append(" : ");
                sb3.append(entry.getValue());
                sb3.append("} ;");
                strRelease2 = StringBuilderCache.release(sb3);
            }
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(strRelease2);
        sb4.append(")\n realtime(");
        String strRelease3 = StringBuilderCache.release(sb4);
        HashMap<String, RealtimeSignal> map2 = this.realtimeSignals;
        if (map2 != null) {
            for (Map.Entry<String, RealtimeSignal> entry2 : map2.entrySet()) {
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append(strRelease3);
                sb5.append(entry2.getKey());
                sb5.append(" ;");
                strRelease3 = StringBuilderCache.release(sb5);
            }
        }
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append(strRelease3);
        sb6.append(")\n solaria(");
        String strRelease4 = StringBuilderCache.release(sb6);
        HashMap<String, HashMap<String, SolariaSignal>> map3 = this.solariaSignals;
        if (map3 != null) {
            for (Map.Entry<String, HashMap<String, SolariaSignal>> entry3 : map3.entrySet()) {
                StringBuilder sb7 = StringBuilderCache.get();
                sb7.append(strRelease4);
                sb7.append(entry3.getKey());
                sb7.append(" ;");
                strRelease4 = StringBuilderCache.release(sb7);
            }
        }
        StringBuilder sb8 = StringBuilderCache.get();
        sb8.append(strRelease4);
        sb8.append(')');
        return StringBuilderCache.release(sb8);
    }

    public final void setEnable(boolean z) {
        this.enable = z;
    }

    public final void setJsonOpt(boolean z) {
        this.jsonOpt = z;
    }

    public final void setLazy(boolean z) {
        this.lazy = z;
    }

    public final void setMlFeatureSignals(HashMap<String, ArrayList<String>> map) {
        this.mlFeatureSignals = map;
    }

    public final void setProbeInterval(long j) {
        this.probeInterval = j;
    }

    public final void setRealtimeSignals(HashMap<String, RealtimeSignal> map) {
        this.realtimeSignals = map;
    }

    public final void setSampleSignals(HashMap<String, SampleSignal> map) {
        this.sampleSignals = map;
    }

    public final void setSolariaSignals(HashMap<String, HashMap<String, SolariaSignal>> map) {
        this.solariaSignals = map;
    }
}
