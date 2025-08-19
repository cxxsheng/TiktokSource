package com.bytedance.creationkit.jni;

import java.util.ArrayList;

/* loaded from: classes32.dex */
public class EffectTaskUtils {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public EffectTaskUtils() {
        this(NLEPresetJNI.new_EffectTaskUtils(), true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                NLEPresetJNI.delete_EffectTaskUtils(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwn = z;
    }

    public static ArrayList<String> convertToURSByDependencyStr(String str) {
        return NLEPresetJNI.EffectTaskUtils_convertToURSByDependencyStr(str);
    }

    public static long getCPtr(EffectTaskUtils effectTaskUtils) {
        if (effectTaskUtils == null) {
            return 0L;
        }
        return effectTaskUtils.swigCPtr;
    }

    public EffectTaskUtils(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }
}
