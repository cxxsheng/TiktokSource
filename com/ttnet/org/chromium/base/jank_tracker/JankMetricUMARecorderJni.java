package com.ttnet.org.chromium.base.jank_tracker;

import com.ttnet.org.chromium.base.JniStaticTestMocker;
import com.ttnet.org.chromium.base.NativeLibraryLoadedStatus;
import com.ttnet.org.chromium.base.jank_tracker.JankMetricUMARecorder;
import com.ttnet.org.chromium.base.natives.GEN_JNI;

/* loaded from: classes50.dex */
public class JankMetricUMARecorderJni implements JankMetricUMARecorder.Natives {
    public static final JniStaticTestMocker<JankMetricUMARecorder.Natives> TEST_HOOKS = new JniStaticTestMocker<JankMetricUMARecorder.Natives>() { // from class: com.ttnet.org.chromium.base.jank_tracker.JankMetricUMARecorderJni.1
        @Override // com.ttnet.org.chromium.base.JniStaticTestMocker
        public void setInstanceForTesting(JankMetricUMARecorder.Natives natives) {
            throw new RuntimeException("Tried to set a JNI mock when mocks aren't enabled!");
        }
    };
    public static JankMetricUMARecorder.Natives testInstance;

    public static JankMetricUMARecorder.Natives get() {
        NativeLibraryLoadedStatus.checkLoaded(false);
        return new JankMetricUMARecorderJni();
    }

    @Override // com.ttnet.org.chromium.base.jank_tracker.JankMetricUMARecorder.Natives
    public void recordJankMetrics(String str, long[] jArr, long[] jArr2, long[] jArr3, int i) {
        GEN_JNI.com_ttnet_org_chromium_base_jank_1tracker_JankMetricUMARecorder_recordJankMetrics(str, jArr, jArr2, jArr3, i);
    }
}
