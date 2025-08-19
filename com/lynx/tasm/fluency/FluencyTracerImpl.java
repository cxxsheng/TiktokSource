package com.lynx.tasm.fluency;

import com.bytedance.scene.Scene;
import com.lynx.tasm.LynxBooleanOption;
import com.lynx.tasm.base.TraceEvent;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.eventreport.LynxEventReporter;
import com.lynx.tasm.fluency.LynxFpsTracer;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes46.dex */
public class FluencyTracerImpl {
    public final WeakReference<LynxContext> mContext;
    public Map<Integer, LynxFpsTracer> mKeyedTracer = new HashMap();

    public static class FluencyTracerConfig {
        public String scene = "";
        public String tag = "";
        public double pageConfigProbability = -1.0d;
        public LynxBooleanOption enabledBySampling = LynxBooleanOption.UNSET;

        public LynxBooleanOption getEnabledBySampling() {
            return this.enabledBySampling;
        }

        public double getPageConfigProbability() {
            return this.pageConfigProbability;
        }

        public String getScene() {
            return this.scene;
        }

        public String getTag() {
            return this.tag;
        }

        public void setEnabledBySampling(LynxBooleanOption lynxBooleanOption) {
            this.enabledBySampling = lynxBooleanOption;
        }

        public void setPageConfigProbability(double d) {
            this.pageConfigProbability = d;
        }

        public void setScene(String str) {
            this.scene = str;
        }

        public void setTag(String str) {
            this.tag = str;
        }
    }

    public static class LynxFluencyCallback implements LynxFpsTracer.IFluencyCallback {
        public final FluencyTracerConfig mConfig;
        public final int mInstanceId;

        @Override // com.lynx.tasm.fluency.LynxFpsTracer.IFluencyCallback
        public void report(final LynxFpsTracer.LynxFpsRawMetrics lynxFpsRawMetrics) {
            LynxEventReporter.onEvent("lynxsdk_fluency_event", this.mInstanceId, new LynxEventReporter.PropsBuilder() { // from class: X.1EiW
                @Override // com.lynx.tasm.eventreport.LynxEventReporter.PropsBuilder
                public final Map build() {
                    return this.LIZ.lambda$report$0(lynxFpsRawMetrics);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ Map lambda$report$0(LynxFpsTracer.LynxFpsRawMetrics lynxFpsRawMetrics) {
            HashMap map = new HashMap();
            map.put("lynxsdk_fluency_scene", this.mConfig.getScene());
            map.put("lynxsdk_fluency_tag", this.mConfig.getTag());
            map.put("lynxsdk_fluency_maximum_frames", Integer.valueOf(lynxFpsRawMetrics.maximumFrames));
            map.put("lynxsdk_fluency_frames_number", Integer.valueOf(lynxFpsRawMetrics.frames));
            map.put("lynxsdk_fluency_fps", Integer.valueOf(lynxFpsRawMetrics.fps));
            map.put("lynxsdk_fluency_dur", Long.valueOf(lynxFpsRawMetrics.duration));
            map.put("lynxsdk_fluency_drop1_count", Integer.valueOf(lynxFpsRawMetrics.drop1));
            map.put("lynxsdk_fluency_drop1_duration", Long.valueOf(lynxFpsRawMetrics.drop1Duration));
            map.put("lynxsdk_fluency_drop3_count", Integer.valueOf(lynxFpsRawMetrics.drop3));
            map.put("lynxsdk_fluency_drop3_duration", Long.valueOf(lynxFpsRawMetrics.drop3Duration));
            map.put("lynxsdk_fluency_drop7_count", Integer.valueOf(lynxFpsRawMetrics.drop7));
            map.put("lynxsdk_fluency_drop7_duration", Long.valueOf(lynxFpsRawMetrics.drop7Duration));
            map.put("lynxsdk_fluency_drop25_count", Integer.valueOf(lynxFpsRawMetrics.drop25));
            map.put("lynxsdk_fluency_drop25_duration", Long.valueOf(lynxFpsRawMetrics.drop25Duration));
            map.put("lynxsdk_fluency_drop1_count_per_second", Double.valueOf((lynxFpsRawMetrics.drop1 * 1000.0d) / lynxFpsRawMetrics.duration));
            map.put("lynxsdk_fluency_drop3_count_per_second", Double.valueOf((lynxFpsRawMetrics.drop3 * 1000.0d) / lynxFpsRawMetrics.duration));
            map.put("lynxsdk_fluency_drop7_count_per_second", Double.valueOf((lynxFpsRawMetrics.drop7 * 1000.0d) / lynxFpsRawMetrics.duration));
            map.put("lynxsdk_fluency_drop25_count_per_second", Double.valueOf((lynxFpsRawMetrics.drop25 * 1000.0d) / lynxFpsRawMetrics.duration));
            map.put("lynxsdk_fluency_drop1_ratio", Double.valueOf((lynxFpsRawMetrics.drop1Duration * 1000.0d) / lynxFpsRawMetrics.duration));
            map.put("lynxsdk_fluency_drop3_ratio", Double.valueOf((lynxFpsRawMetrics.drop3Duration * 1000.0d) / lynxFpsRawMetrics.duration));
            map.put("lynxsdk_fluency_drop7_ratio", Double.valueOf((lynxFpsRawMetrics.drop7Duration * 1000.0d) / lynxFpsRawMetrics.duration));
            map.put("lynxsdk_fluency_drop25_ratio", Double.valueOf((lynxFpsRawMetrics.drop25Duration * 1000.0d) / lynxFpsRawMetrics.duration));
            map.put("lynxsdk_fluency_pageconfig_probability", Double.valueOf(this.mConfig.getPageConfigProbability()));
            map.put("lynxsdk_fluency_enabled_by_sampling", Integer.valueOf(this.mConfig.getEnabledBySampling().ordinal()));
            return map;
        }

        public LynxFluencyCallback(FluencyTracerConfig fluencyTracerConfig, int i) {
            this.mConfig = fluencyTracerConfig;
            this.mInstanceId = i;
        }
    }

    public FluencyTracerImpl(LynxContext lynxContext) {
        this.mContext = new WeakReference<>(lynxContext);
    }

    public void stop(int i) {
        LynxFpsTracer lynxFpsTracer = this.mKeyedTracer.get(Integer.valueOf(i));
        if (lynxFpsTracer != null) {
            lynxFpsTracer.stop();
            this.mKeyedTracer.remove(Integer.valueOf(i));
        }
        TraceEvent.instant(0L, "StopFluencyTrace");
    }

    private LynxFpsTracer initLynxTracer(LynxContext lynxContext, FluencyTracerConfig fluencyTracerConfig) {
        LynxFpsTracer lynxFpsTracer = new LynxFpsTracer(lynxContext);
        lynxFpsTracer.setFluencyCallback(new LynxFluencyCallback(fluencyTracerConfig, lynxContext.getInstanceId()));
        return lynxFpsTracer;
    }

    public void start(int i, FluencyTracerConfig fluencyTracerConfig) {
        LynxFpsTracer lynxFpsTracerInitLynxTracer = this.mKeyedTracer.get(Integer.valueOf(i));
        if (lynxFpsTracerInitLynxTracer == null) {
            LynxContext lynxContext = this.mContext.get();
            if (lynxContext == null) {
                return;
            }
            lynxFpsTracerInitLynxTracer = initLynxTracer(lynxContext, fluencyTracerConfig);
            this.mKeyedTracer.put(Integer.valueOf(i), lynxFpsTracerInitLynxTracer);
        }
        lynxFpsTracerInitLynxTracer.start();
        if (TraceEvent.isTracingStarted()) {
            HashMap map = new HashMap();
            map.put(Scene.SCENE_SERVICE, fluencyTracerConfig.scene);
            map.put("tag", fluencyTracerConfig.tag);
            TraceEvent.instant(0L, "StartFluencyTrace", map);
        }
    }
}
