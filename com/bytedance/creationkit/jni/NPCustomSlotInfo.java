package com.bytedance.creationkit.jni;

/* loaded from: classes32.dex */
public class NPCustomSlotInfo {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public String getCacheKey() {
        return NLEPresetJNI.NPCustomSlotInfo_getCacheKey(this.swigCPtr, this);
    }

    public String getEffectPath() {
        return NLEPresetJNI.NPCustomSlotInfo_getEffectPath(this.swigCPtr, this);
    }

    public int getInfoIndex() {
        return NLEPresetJNI.NPCustomSlotInfo_getInfoIndex(this.swigCPtr, this);
    }

    public String getInfoTag() {
        return NLEPresetJNI.NPCustomSlotInfo_getInfoTag(this.swigCPtr, this);
    }

    public String getMaterialID() {
        return NLEPresetJNI.NPCustomSlotInfo_getMaterialID(this.swigCPtr, this);
    }

    public String getMaterialPath() {
        return NLEPresetJNI.NPCustomSlotInfo_getMaterialPath(this.swigCPtr, this);
    }

    public String getSlotID() {
        return NLEPresetJNI.NPCustomSlotInfo_getSlotID(this.swigCPtr, this);
    }

    public String getSlotType() {
        return NLEPresetJNI.NPCustomSlotInfo_getSlotType(this.swigCPtr, this);
    }

    public String getUrs() {
        return NLEPresetJNI.NPCustomSlotInfo_getUrs(this.swigCPtr, this);
    }

    public String getWidgetName() {
        return NLEPresetJNI.NPCustomSlotInfo_getWidgetName(this.swigCPtr, this);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                NLEPresetJNI.delete_NPCustomSlotInfo(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwn = z;
    }

    public static long getCPtr(NPCustomSlotInfo nPCustomSlotInfo) {
        if (nPCustomSlotInfo == null) {
            return 0L;
        }
        return nPCustomSlotInfo.swigCPtr;
    }

    public String getExtraInfo(String str) {
        return NLEPresetJNI.NPCustomSlotInfo_getExtraInfo(this.swigCPtr, this, str);
    }

    public boolean hasExtraInfo(String str) {
        return NLEPresetJNI.NPCustomSlotInfo_hasExtraInfo(this.swigCPtr, this, str);
    }

    public void setEffectPath(String str) {
        NLEPresetJNI.NPCustomSlotInfo_setEffectPath(this.swigCPtr, this, str);
    }

    public void setInfoIndex(int i) {
        NLEPresetJNI.NPCustomSlotInfo_setInfoIndex(this.swigCPtr, this, i);
    }

    public void setInfoTag(String str) {
        NLEPresetJNI.NPCustomSlotInfo_setInfoTag(this.swigCPtr, this, str);
    }

    public void setMaterialID(String str) {
        NLEPresetJNI.NPCustomSlotInfo_setMaterialID(this.swigCPtr, this, str);
    }

    public void setMaterialPath(String str) {
        NLEPresetJNI.NPCustomSlotInfo_setMaterialPath(this.swigCPtr, this, str);
    }

    public void setSlotID(String str) {
        NLEPresetJNI.NPCustomSlotInfo_setSlotID(this.swigCPtr, this, str);
    }

    public void setSlotType(String str) {
        NLEPresetJNI.NPCustomSlotInfo_setSlotType(this.swigCPtr, this, str);
    }

    public void setUrs(String str) {
        NLEPresetJNI.NPCustomSlotInfo_setUrs(this.swigCPtr, this, str);
    }

    public void setWidgetName(String str) {
        NLEPresetJNI.NPCustomSlotInfo_setWidgetName(this.swigCPtr, this, str);
    }

    public NPCustomSlotInfo(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    public void setExtraInfo(String str, String str2) {
        NLEPresetJNI.NPCustomSlotInfo_setExtraInfo(this.swigCPtr, this, str, str2);
    }

    public NPCustomSlotInfo(String str, String str2, int i, String str3, String str4, String str5, String str6, String str7) {
        this(NLEPresetJNI.new_NPCustomSlotInfo(str, str2, i, str3, str4, str5, str6, str7), true);
    }
}
