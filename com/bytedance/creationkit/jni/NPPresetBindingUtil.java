package com.bytedance.creationkit.jni;

import com.bytedance.ies.nle.editor_jni.NLENode;
import java.util.HashSet;

/* loaded from: classes32.dex */
public class NPPresetBindingUtil {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public static String getPRESET_BIND_KEY_NEW_TRACK() {
        return NLEPresetJNI.NPPresetBindingUtil_PRESET_BIND_KEY_NEW_TRACK_get();
    }

    public static String getPresetBindingKey() {
        return NLEPresetJNI.NPPresetBindingUtil_getPresetBindingKey();
    }

    public NPPresetBindingUtil() {
        this(NLEPresetJNI.new_NPPresetBindingUtil(), true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                NLEPresetJNI.delete_NPPresetBindingUtil(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public static long getCPtr(NPPresetBindingUtil nPPresetBindingUtil) {
        if (nPPresetBindingUtil == null) {
            return 0L;
        }
        return nPPresetBindingUtil.swigCPtr;
    }

    public static void removeAllPresetID(NLENode nLENode) {
        NLEPresetJNI.NPPresetBindingUtil_removeAllPresetID(NLENode.getCPtr(nLENode), nLENode);
    }

    public static String getPresetID(NLENode nLENode) {
        return NLEPresetJNI.NPPresetBindingUtil_getPresetID(NLENode.getCPtr(nLENode), nLENode);
    }

    public static HashSet<String> getPresetIDs(NLENode nLENode) {
        return NLEPresetJNI.NPPresetBindingUtil_getPresetIDs(NLENode.getCPtr(nLENode), nLENode);
    }

    public NPPresetBindingUtil(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    public static void unbindPreset(String str, NLENode nLENode) {
        NLEPresetJNI.NPPresetBindingUtil_unbindPreset(str, NLENode.getCPtr(nLENode), nLENode);
    }

    public static void bindPreset(NPPreset nPPreset, NLENode nLENode) {
        NLEPresetJNI.NPPresetBindingUtil_bindPreset(NPPreset.getCPtr(nPPreset), nPPreset, NLENode.getCPtr(nLENode), nLENode);
    }

    public static boolean isRelated(String str, NLENode nLENode) {
        return NLEPresetJNI.NPPresetBindingUtil_isRelated(str, NLENode.getCPtr(nLENode), nLENode);
    }
}
