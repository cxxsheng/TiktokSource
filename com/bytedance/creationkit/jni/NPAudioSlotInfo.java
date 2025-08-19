package com.bytedance.creationkit.jni;

import com.bytedance.ies.nle.editor_jni.NLETrackSlot;

/* loaded from: classes32.dex */
public class NPAudioSlotInfo extends NPBaseSlotInfo {
    public transient boolean swigCMemOwnDerived;
    public transient long swigCPtr;

    @Override // com.bytedance.creationkit.jni.NPBaseSlotInfo
    public void finalize() {
        delete();
    }

    public String getPath() {
        return NLEPresetJNI.NPAudioSlotInfo_path_get(this.swigCPtr, this);
    }

    public NPAudioSlotInfo() {
        this(NLEPresetJNI.new_NPAudioSlotInfo(), true);
    }

    @Override // com.bytedance.creationkit.jni.NPBaseSlotInfo
    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwnDerived) {
                this.swigCMemOwnDerived = false;
                NLEPresetJNI.delete_NPAudioSlotInfo(j);
            }
            this.swigCPtr = 0L;
        }
        super.delete();
    }

    public static long getCPtr(NPAudioSlotInfo nPAudioSlotInfo) {
        if (nPAudioSlotInfo == null) {
            return 0L;
        }
        return nPAudioSlotInfo.swigCPtr;
    }

    public void setPath(String str) {
        NLEPresetJNI.NPAudioSlotInfo_path_set(this.swigCPtr, this, str);
    }

    @Override // com.bytedance.creationkit.jni.NPBaseSlotInfo
    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwnDerived = z;
        super.swigSetCMemOwn(z);
    }

    public static NPAudioSlotInfo createAudioSlotInfo(NLETrackSlot nLETrackSlot) {
        long jNPAudioSlotInfo_createAudioSlotInfo = NLEPresetJNI.NPAudioSlotInfo_createAudioSlotInfo(NLETrackSlot.LJJJJZI(nLETrackSlot), nLETrackSlot);
        if (jNPAudioSlotInfo_createAudioSlotInfo == 0) {
            return null;
        }
        return new NPAudioSlotInfo(jNPAudioSlotInfo_createAudioSlotInfo, true);
    }

    public NPAudioSlotInfo(long j, boolean z) {
        super(NLEPresetJNI.NPAudioSlotInfo_SWIGSmartPtrUpcast(j), true);
        this.swigCMemOwnDerived = z;
        this.swigCPtr = j;
    }
}
