package com.bytedance.creationkit.jni;

import com.bytedance.ies.nle.editor_jni.NLETrackSlot;

/* loaded from: classes32.dex */
public class SlotChangeInfo {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public SlotChangeType getChangeType() {
        return SlotChangeType.swigToEnum(NLEPresetJNI.SlotChangeInfo_changeType_get(this.swigCPtr, this));
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                NLEPresetJNI.delete_SlotChangeInfo(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public NPAudioSlotInfo getAudiotSlotInfo() {
        long jSlotChangeInfo_audiotSlotInfo_get = NLEPresetJNI.SlotChangeInfo_audiotSlotInfo_get(this.swigCPtr, this);
        if (jSlotChangeInfo_audiotSlotInfo_get == 0) {
            return null;
        }
        return new NPAudioSlotInfo(jSlotChangeInfo_audiotSlotInfo_get, true);
    }

    public NPEffectSlotInfo getEffectSlotInfo() {
        long jSlotChangeInfo_effectSlotInfo_get = NLEPresetJNI.SlotChangeInfo_effectSlotInfo_get(this.swigCPtr, this);
        if (jSlotChangeInfo_effectSlotInfo_get == 0) {
            return null;
        }
        return new NPEffectSlotInfo(jSlotChangeInfo_effectSlotInfo_get, true);
    }

    public NPBaseSlotInfo getNewSlotInfo() {
        long jSlotChangeInfo_newSlotInfo_get = NLEPresetJNI.SlotChangeInfo_newSlotInfo_get(this.swigCPtr, this);
        if (jSlotChangeInfo_newSlotInfo_get == 0) {
            return null;
        }
        return new NPBaseSlotInfo(jSlotChangeInfo_newSlotInfo_get, true);
    }

    public NPBaseSlotInfo getOriSlotInfo() {
        long jSlotChangeInfo_oriSlotInfo_get = NLEPresetJNI.SlotChangeInfo_oriSlotInfo_get(this.swigCPtr, this);
        if (jSlotChangeInfo_oriSlotInfo_get == 0) {
            return null;
        }
        return new NPBaseSlotInfo(jSlotChangeInfo_oriSlotInfo_get, true);
    }

    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwn = z;
    }

    public static long getCPtr(SlotChangeInfo slotChangeInfo) {
        if (slotChangeInfo == null) {
            return 0L;
        }
        return slotChangeInfo.swigCPtr;
    }

    public SlotChangeInfo(String str) {
        this(NLEPresetJNI.new_SlotChangeInfo(str), true);
    }

    public void setAudiotSlotInfo(NPAudioSlotInfo nPAudioSlotInfo) {
        NLEPresetJNI.SlotChangeInfo_audiotSlotInfo_set(this.swigCPtr, this, NPAudioSlotInfo.getCPtr(nPAudioSlotInfo), nPAudioSlotInfo);
    }

    public void setChangeType(SlotChangeType slotChangeType) {
        NLEPresetJNI.SlotChangeInfo_changeType_set(this.swigCPtr, this, slotChangeType.swigValue());
    }

    public void setEffectSlotInfo(NPEffectSlotInfo nPEffectSlotInfo) {
        NLEPresetJNI.SlotChangeInfo_effectSlotInfo_set(this.swigCPtr, this, NPEffectSlotInfo.getCPtr(nPEffectSlotInfo), nPEffectSlotInfo);
    }

    public void setNewSlotInfo(NPBaseSlotInfo nPBaseSlotInfo) {
        NLEPresetJNI.SlotChangeInfo_newSlotInfo_set(this.swigCPtr, this, NPBaseSlotInfo.getCPtr(nPBaseSlotInfo), nPBaseSlotInfo);
    }

    public void setOriSlotInfo(NPBaseSlotInfo nPBaseSlotInfo) {
        NLEPresetJNI.SlotChangeInfo_oriSlotInfo_set(this.swigCPtr, this, NPBaseSlotInfo.getCPtr(nPBaseSlotInfo), nPBaseSlotInfo);
    }

    public SlotChangeInfo(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    public static SlotChangeInfo createAudioSlotChangeInfo(NLETrackSlot nLETrackSlot, NLETrackSlot nLETrackSlot2) {
        long jSlotChangeInfo_createAudioSlotChangeInfo = NLEPresetJNI.SlotChangeInfo_createAudioSlotChangeInfo(NLETrackSlot.LJJJJZI(nLETrackSlot), nLETrackSlot, NLETrackSlot.LJJJJZI(nLETrackSlot2), nLETrackSlot2);
        if (jSlotChangeInfo_createAudioSlotChangeInfo == 0) {
            return null;
        }
        return new SlotChangeInfo(jSlotChangeInfo_createAudioSlotChangeInfo, true);
    }

    public static SlotChangeInfo createEffectSlotChangeInfo(NLETrackSlot nLETrackSlot, NLETrackSlot nLETrackSlot2) {
        long jSlotChangeInfo_createEffectSlotChangeInfo = NLEPresetJNI.SlotChangeInfo_createEffectSlotChangeInfo(NLETrackSlot.LJJJJZI(nLETrackSlot), nLETrackSlot, NLETrackSlot.LJJJJZI(nLETrackSlot2), nLETrackSlot2);
        if (jSlotChangeInfo_createEffectSlotChangeInfo == 0) {
            return null;
        }
        return new SlotChangeInfo(jSlotChangeInfo_createEffectSlotChangeInfo, true);
    }

    public static SlotChangeInfo createVideoSlotChangeInfo(NLETrackSlot nLETrackSlot, NLETrackSlot nLETrackSlot2) {
        long jSlotChangeInfo_createVideoSlotChangeInfo = NLEPresetJNI.SlotChangeInfo_createVideoSlotChangeInfo(NLETrackSlot.LJJJJZI(nLETrackSlot), nLETrackSlot, NLETrackSlot.LJJJJZI(nLETrackSlot2), nLETrackSlot2);
        if (jSlotChangeInfo_createVideoSlotChangeInfo == 0) {
            return null;
        }
        return new SlotChangeInfo(jSlotChangeInfo_createVideoSlotChangeInfo, true);
    }
}
