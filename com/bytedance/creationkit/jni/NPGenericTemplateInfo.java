package com.bytedance.creationkit.jni;

import X.C1879570yu0;
import X.C782310Ufi;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: classes32.dex */
public class NPGenericTemplateInfo {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    /* loaded from: classes13.dex */
    public enum NPGenericTemplateSubType {
        None(0),
        MusicBeats(1);

        public final int swigValue;

        public final int swigValue() {
            return this.swigValue;
        }

        public static NPGenericTemplateSubType swigToEnum(int i) {
            NPGenericTemplateSubType[] nPGenericTemplateSubTypeArr = (NPGenericTemplateSubType[]) NPGenericTemplateSubType.class.getEnumConstants();
            if (i < nPGenericTemplateSubTypeArr.length && i >= 0) {
                NPGenericTemplateSubType nPGenericTemplateSubType = nPGenericTemplateSubTypeArr[i];
                if (nPGenericTemplateSubType.swigValue == i) {
                    return nPGenericTemplateSubType;
                }
            }
            for (NPGenericTemplateSubType nPGenericTemplateSubType2 : nPGenericTemplateSubTypeArr) {
                if (nPGenericTemplateSubType2.swigValue == i) {
                    return nPGenericTemplateSubType2;
                }
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("No enum ");
            sb.append(NPGenericTemplateSubType.class);
            sb.append(" with value ");
            sb.append(i);
            throw new IllegalArgumentException(StringBuilderCache.release(sb));
        }

        NPGenericTemplateSubType() {
            int i = C782310Ufi.LIZ;
            C782310Ufi.LIZ = i + 1;
            this.swigValue = i;
        }

        NPGenericTemplateSubType(NPGenericTemplateSubType nPGenericTemplateSubType) {
            int i = nPGenericTemplateSubType.swigValue;
            this.swigValue = i;
            C782310Ufi.LIZ = i + 1;
        }

        NPGenericTemplateSubType(int i) {
            this.swigValue = i;
            C782310Ufi.LIZ = i + 1;
        }
    }

    public enum NPGenericTemplateType {
        None(-1),
        LokiEffect(0),
        Xingtu(1),
        Vimo(2),
        XiangSu(3),
        XiangsuImage(4),
        Qingyan(5);

        public final int swigValue;

        public final int swigValue() {
            return this.swigValue;
        }

        public static NPGenericTemplateType swigToEnum(int i) {
            NPGenericTemplateType[] nPGenericTemplateTypeArr = (NPGenericTemplateType[]) NPGenericTemplateType.class.getEnumConstants();
            if (i < nPGenericTemplateTypeArr.length && i >= 0) {
                NPGenericTemplateType nPGenericTemplateType = nPGenericTemplateTypeArr[i];
                if (nPGenericTemplateType.swigValue == i) {
                    return nPGenericTemplateType;
                }
            }
            for (NPGenericTemplateType nPGenericTemplateType2 : nPGenericTemplateTypeArr) {
                if (nPGenericTemplateType2.swigValue == i) {
                    return nPGenericTemplateType2;
                }
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("No enum ");
            sb.append(NPGenericTemplateType.class);
            sb.append(" with value ");
            sb.append(i);
            throw new IllegalArgumentException(StringBuilderCache.release(sb));
        }

        NPGenericTemplateType() {
            int i = C1879570yu0.LIZ;
            C1879570yu0.LIZ = i + 1;
            this.swigValue = i;
        }

        NPGenericTemplateType(int i) {
            this.swigValue = i;
            C1879570yu0.LIZ = i + 1;
        }

        NPGenericTemplateType(NPGenericTemplateType nPGenericTemplateType) {
            int i = nPGenericTemplateType.swigValue;
            this.swigValue = i;
            C1879570yu0.LIZ = i + 1;
        }
    }

    public void finalize() {
        delete();
    }

    public boolean containPreprocessInfo() {
        return NLEPresetJNI.NPGenericTemplateInfo_containPreprocessInfo(this.swigCPtr, this);
    }

    public String getAIRecommendInfo() {
        return NLEPresetJNI.NPGenericTemplateInfo_getAIRecommendInfo(this.swigCPtr, this);
    }

    public String getAlignMode() {
        return NLEPresetJNI.NPGenericTemplateInfo_getAlignMode(this.swigCPtr, this);
    }

    public HashMap<String, String> getExtraMap() {
        return NLEPresetJNI.NPGenericTemplateInfo_getExtraMap(this.swigCPtr, this);
    }

    public String getLVExtra() {
        return NLEPresetJNI.NPGenericTemplateInfo_getLVExtra(this.swigCPtr, this);
    }

    public String getMD5() {
        return NLEPresetJNI.NPGenericTemplateInfo_getMD5(this.swigCPtr, this);
    }

    public String getNLETemplateJson() {
        return NLEPresetJNI.NPGenericTemplateInfo_getNLETemplateJson(this.swigCPtr, this);
    }

    public String getSource() {
        return NLEPresetJNI.NPGenericTemplateInfo_getSource(this.swigCPtr, this);
    }

    public String getSummary() {
        return NLEPresetJNI.NPGenericTemplateInfo_getSummary(this.swigCPtr, this);
    }

    public String getTemplateID() {
        return NLEPresetJNI.NPGenericTemplateInfo_getTemplateID(this.swigCPtr, this);
    }

    public String getURL() {
        return NLEPresetJNI.NPGenericTemplateInfo_getURL(this.swigCPtr, this);
    }

    public ArrayList<String> getUrsList() {
        return NLEPresetJNI.NPGenericTemplateInfo_getUrsList(this.swigCPtr, this);
    }

    public boolean isDynamicTemplate() {
        return NLEPresetJNI.NPGenericTemplateInfo_isDynamicTemplate(this.swigCPtr, this);
    }

    public boolean isMusicBeatsTemplate() {
        return NLEPresetJNI.NPGenericTemplateInfo_isMusicBeatsTemplate(this.swigCPtr, this);
    }

    public boolean isVideoTemplate() {
        return NLEPresetJNI.NPGenericTemplateInfo_isVideoTemplate(this.swigCPtr, this);
    }

    public NPGenericTemplateInfo() {
        this(NLEPresetJNI.new_NPGenericTemplateInfo__SWIG_2(), true);
    }

    public NPGenericTemplateSubType getTemplateSubType() {
        return NPGenericTemplateSubType.swigToEnum(NLEPresetJNI.NPGenericTemplateInfo_getTemplateSubType(this.swigCPtr, this));
    }

    public NPGenericTemplateType getTemplateType() {
        return NPGenericTemplateType.swigToEnum(NLEPresetJNI.NPGenericTemplateInfo_getTemplateType(this.swigCPtr, this));
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                NLEPresetJNI.delete_NPGenericTemplateInfo(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwn = z;
    }

    public static long getCPtr(NPGenericTemplateInfo nPGenericTemplateInfo) {
        if (nPGenericTemplateInfo == null) {
            return 0L;
        }
        return nPGenericTemplateInfo.swigCPtr;
    }

    public void setAIRecommendInfo(String str) {
        NLEPresetJNI.NPGenericTemplateInfo_setAIRecommendInfo(this.swigCPtr, this, str);
    }

    public void setExtraMap(HashMap<String, String> map) {
        NLEPresetJNI.NPGenericTemplateInfo_setExtraMap(this.swigCPtr, this, map);
    }

    public void setLVExtra(String str) {
        NLEPresetJNI.NPGenericTemplateInfo_setLVExtra(this.swigCPtr, this, str);
    }

    public void setNLETemplateJson(String str) {
        NLEPresetJNI.NPGenericTemplateInfo_setNLETemplateJson(this.swigCPtr, this, str);
    }

    public void setSummary(String str) {
        NLEPresetJNI.NPGenericTemplateInfo_setSummary(this.swigCPtr, this, str);
    }

    public void setUrsList(ArrayList<String> arrayList) {
        NLEPresetJNI.NPGenericTemplateInfo_setUrsList(this.swigCPtr, this, arrayList);
    }

    public void setTemplateSubType(NPGenericTemplateSubType nPGenericTemplateSubType) {
        NLEPresetJNI.NPGenericTemplateInfo_setTemplateSubType(this.swigCPtr, this, nPGenericTemplateSubType.swigValue());
    }

    public NPGenericTemplateInfo(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    public NPGenericTemplateInfo(NPGenericTemplateType nPGenericTemplateType, String str, String str2, String str3) {
        this(NLEPresetJNI.new_NPGenericTemplateInfo__SWIG_1(nPGenericTemplateType.swigValue(), str, str2, str3), true);
    }

    public NPGenericTemplateInfo(NPGenericTemplateType nPGenericTemplateType, String str, String str2, String str3, HashMap<String, String> map) {
        this(NLEPresetJNI.new_NPGenericTemplateInfo__SWIG_0(nPGenericTemplateType.swigValue(), str, str2, str3, map), true);
    }
}
