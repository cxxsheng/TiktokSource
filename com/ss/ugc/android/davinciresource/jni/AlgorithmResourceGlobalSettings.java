package com.ss.ugc.android.davinciresource.jni;

/* loaded from: classes50.dex */
public class AlgorithmResourceGlobalSettings {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public static boolean getAlgorithmModelMappingRuleValid() {
        return DavinciResourceJniJNI.AlgorithmResourceGlobalSettings_getAlgorithmModelMappingRuleValid();
    }

    public static long getResourceFinder() {
        return DavinciResourceJniJNI.AlgorithmResourceGlobalSettings_getResourceFinder();
    }

    public AlgorithmResourceGlobalSettings() {
        this(DavinciResourceJniJNI.new_AlgorithmResourceGlobalSettings(), true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                DavinciResourceJniJNI.delete_AlgorithmResourceGlobalSettings(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public static void setAlgorithmModelMappingRuleValid(boolean z) {
        DavinciResourceJniJNI.AlgorithmResourceGlobalSettings_setAlgorithmModelMappingRuleValid(z);
    }

    public static long getCPtr(AlgorithmResourceGlobalSettings algorithmResourceGlobalSettings) {
        if (algorithmResourceGlobalSettings == null) {
            return 0L;
        }
        return algorithmResourceGlobalSettings.swigCPtr;
    }

    public static void setBuildInModelFinder(IBuildInModelFinder iBuildInModelFinder) {
        DavinciResourceJniJNI.AlgorithmResourceGlobalSettings_setBuildInModelFinder(IBuildInModelFinder.getCPtr(iBuildInModelFinder), iBuildInModelFinder);
    }

    public static void setRequirementsPeeker(IRequirementsPeeker iRequirementsPeeker) {
        DavinciResourceJniJNI.AlgorithmResourceGlobalSettings_setRequirementsPeeker(IRequirementsPeeker.getCPtr(iRequirementsPeeker), iRequirementsPeeker);
    }

    public static long swigRelease(AlgorithmResourceGlobalSettings algorithmResourceGlobalSettings) {
        if (algorithmResourceGlobalSettings != null) {
            if (algorithmResourceGlobalSettings.swigCMemOwn) {
                long j = algorithmResourceGlobalSettings.swigCPtr;
                algorithmResourceGlobalSettings.swigCMemOwn = false;
                algorithmResourceGlobalSettings.delete();
                return j;
            }
            throw new RuntimeException("Cannot release ownership as memory is not owned");
        }
        return 0L;
    }

    public AlgorithmResourceGlobalSettings(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }
}
