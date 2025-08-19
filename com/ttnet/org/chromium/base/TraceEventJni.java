package com.ttnet.org.chromium.base;

import com.ttnet.org.chromium.base.TraceEvent;
import com.ttnet.org.chromium.base.natives.GEN_JNI;

/* loaded from: classes50.dex */
public class TraceEventJni implements TraceEvent.Natives {
    public static final JniStaticTestMocker<TraceEvent.Natives> TEST_HOOKS = new JniStaticTestMocker<TraceEvent.Natives>() { // from class: com.ttnet.org.chromium.base.TraceEventJni.1
        @Override // com.ttnet.org.chromium.base.JniStaticTestMocker
        public void setInstanceForTesting(TraceEvent.Natives natives) {
            throw new RuntimeException("Tried to set a JNI mock when mocks aren't enabled!");
        }
    };
    public static TraceEvent.Natives testInstance;

    @Override // com.ttnet.org.chromium.base.TraceEvent.Natives
    public void initViewHierarchyDump() {
        GEN_JNI.com_ttnet_org_chromium_base_TraceEvent_initViewHierarchyDump();
    }

    @Override // com.ttnet.org.chromium.base.TraceEvent.Natives
    public void registerEnabledObserver() {
        GEN_JNI.com_ttnet_org_chromium_base_TraceEvent_registerEnabledObserver();
    }

    @Override // com.ttnet.org.chromium.base.TraceEvent.Natives
    public void stopATrace() {
        GEN_JNI.com_ttnet_org_chromium_base_TraceEvent_stopATrace();
    }

    @Override // com.ttnet.org.chromium.base.TraceEvent.Natives
    public boolean viewHierarchyDumpEnabled() {
        return GEN_JNI.com_ttnet_org_chromium_base_TraceEvent_viewHierarchyDumpEnabled();
    }

    public static TraceEvent.Natives get() {
        NativeLibraryLoadedStatus.checkLoaded(true);
        return new TraceEventJni();
    }

    @Override // com.ttnet.org.chromium.base.TraceEvent.Natives
    public void beginToplevel(String str) {
        GEN_JNI.com_ttnet_org_chromium_base_TraceEvent_beginToplevel(str);
    }

    @Override // com.ttnet.org.chromium.base.TraceEvent.Natives
    public void endToplevel(String str) {
        GEN_JNI.com_ttnet_org_chromium_base_TraceEvent_endToplevel(str);
    }

    @Override // com.ttnet.org.chromium.base.TraceEvent.Natives
    public void setupATraceStartupTrace(String str) {
        GEN_JNI.com_ttnet_org_chromium_base_TraceEvent_setupATraceStartupTrace(str);
    }

    @Override // com.ttnet.org.chromium.base.TraceEvent.Natives
    public void startATrace(String str) {
        GEN_JNI.com_ttnet_org_chromium_base_TraceEvent_startATrace(str);
    }

    @Override // com.ttnet.org.chromium.base.TraceEvent.Natives
    public void begin(String str, String str2) {
        GEN_JNI.com_ttnet_org_chromium_base_TraceEvent_begin(str, str2);
    }

    @Override // com.ttnet.org.chromium.base.TraceEvent.Natives
    public void end(String str, String str2) {
        GEN_JNI.com_ttnet_org_chromium_base_TraceEvent_end(str, str2);
    }

    @Override // com.ttnet.org.chromium.base.TraceEvent.Natives
    public void finishAsync(String str, long j) {
        GEN_JNI.com_ttnet_org_chromium_base_TraceEvent_finishAsync(str, j);
    }

    @Override // com.ttnet.org.chromium.base.TraceEvent.Natives
    public void instant(String str, String str2) {
        GEN_JNI.com_ttnet_org_chromium_base_TraceEvent_instant(str, str2);
    }

    @Override // com.ttnet.org.chromium.base.TraceEvent.Natives
    public void instantAndroidIPC(String str, long j) {
        GEN_JNI.com_ttnet_org_chromium_base_TraceEvent_instantAndroidIPC(str, j);
    }

    @Override // com.ttnet.org.chromium.base.TraceEvent.Natives
    public void startAsync(String str, long j) {
        GEN_JNI.com_ttnet_org_chromium_base_TraceEvent_startAsync(str, j);
    }

    @Override // com.ttnet.org.chromium.base.TraceEvent.Natives
    public long startActivityDump(String str, long j) {
        return GEN_JNI.com_ttnet_org_chromium_base_TraceEvent_startActivityDump(str, j);
    }

    @Override // com.ttnet.org.chromium.base.TraceEvent.Natives
    public void addViewDump(int i, int i2, boolean z, boolean z2, String str, String str2, long j) {
        GEN_JNI.com_ttnet_org_chromium_base_TraceEvent_addViewDump(i, i2, z, z2, str, str2, j);
    }
}
