package com.bytedance.ies.nle.editor_jni;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.vesdk.VEConfigCenter;
import java.math.BigInteger;
import java.util.ArrayList;

/* loaded from: classes19.dex */
public class NLENode {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public void clearExtra() {
        NLEEditorJniJNI.NLENode_clearExtra(this.swigCPtr, this);
    }

    public void clearListener() {
        NLEEditorJniJNI.NLENode_clearListener(this.swigCPtr, this);
    }

    public void clearTransientExtra() {
        NLEEditorJniJNI.NLENode_clearTransientExtra(this.swigCPtr, this);
    }

    public void clearWorkingDirty() {
        NLEEditorJniJNI.NLENode_clearWorkingDirty(this.swigCPtr, this);
    }

    public void copyValueNotMappedToStage() {
        NLEEditorJniJNI.NLENode_copyValueNotMappedToStage(this.swigCPtr, this);
    }

    public boolean enableNLEUseProperty() {
        return NLEEditorJniJNI.NLENode_enableNLEUseProperty(this.swigCPtr, this);
    }

    public ArrayList<String> getExtraKeys() {
        return NLEEditorJniJNI.NLENode_getExtraKeys(this.swigCPtr, this);
    }

    public long getId() {
        return NLEEditorJniJNI.NLENode_getId(this.swigCPtr, this);
    }

    public String getStringId() {
        return NLEEditorJniJNI.NLENode_getStringId(this.swigCPtr, this);
    }

    public String hash() {
        return NLEEditorJniJNI.NLENode_hash(this.swigCPtr, this);
    }

    public boolean isWorkingDirty() {
        return NLEEditorJniJNI.NLENode_isWorkingDirty(this.swigCPtr, this);
    }

    public boolean old_getEnable() {
        return NLEEditorJniJNI.NLENode_old_getEnable(this.swigCPtr, this);
    }

    public String old_getName() {
        return NLEEditorJniJNI.NLENode_old_getName(this.swigCPtr, this);
    }

    public String old_getUUID() {
        return NLEEditorJniJNI.NLENode_old_getUUID(this.swigCPtr, this);
    }

    public boolean old_hasEnable() {
        return NLEEditorJniJNI.NLENode_old_hasEnable(this.swigCPtr, this);
    }

    public boolean old_hasName() {
        return NLEEditorJniJNI.NLENode_old_hasName(this.swigCPtr, this);
    }

    public boolean old_hasUUID() {
        return NLEEditorJniJNI.NLENode_old_hasUUID(this.swigCPtr, this);
    }

    public String toJsonString() {
        return NLEEditorJniJNI.NLENode_toJsonString(this.swigCPtr, this);
    }

    public String toString() {
        return NLEEditorJniJNI.NLENode_toString(this.swigCPtr, this);
    }

    public NLEClassType getClassType() {
        return NLEClassType.swigToEnum(NLEEditorJniJNI.NLENode_getClassType(this.swigCPtr, this));
    }

    public ChangeBits getWorkingDirty() {
        return new ChangeBits(NLEEditorJniJNI.NLENode_getWorkingDirty(this.swigCPtr, this), true);
    }

    @Override // 
    /* renamed from: clone, reason: merged with bridge method [inline-methods] */
    public NLENode mo416clone() {
        long jNLENode_clone = NLEEditorJniJNI.NLENode_clone(this.swigCPtr, this);
        if (jNLENode_clone == 0) {
            return null;
        }
        return new NLENode(jNLENode_clone, true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                NLEEditorJniJNI.delete_NLENode(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public boolean getEnable() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return getPropertyBoolean("Enable");
        }
        return old_getEnable();
    }

    public String getName() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return getPropertyString("Name");
        }
        return old_getName();
    }

    public NLENode getStage() {
        long jNLENode_getStage = NLEEditorJniJNI.NLENode_getStage(this.swigCPtr, this);
        if (jNLENode_getStage == 0) {
            return null;
        }
        return new NLENode(jNLENode_getStage, true);
    }

    public String getUUID() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return getPropertyString("UUID");
        }
        return old_getUUID();
    }

    public boolean hasEnable() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return hasProperty("Enable");
        }
        return old_hasEnable();
    }

    public boolean hasName() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return hasProperty("Name");
        }
        return old_hasName();
    }

    public boolean hasUUID() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return hasProperty("UUID");
        }
        return old_hasUUID();
    }

    public NLENode deepClone() {
        long jNLENode_deepClone__SWIG_0 = NLEEditorJniJNI.NLENode_deepClone__SWIG_0(this.swigCPtr, this);
        if (jNLENode_deepClone__SWIG_0 == 0) {
            return null;
        }
        return new NLENode(jNLENode_deepClone__SWIG_0, true);
    }

    public static void testSetEnableNLEModelOptimize(boolean z) {
        NLEEditorJniJNI.NLENode_testSetEnableNLEModelOptimize(z);
    }

    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwn = z;
    }

    public static long getCPtr(NLENode nLENode) {
        if (nLENode == null) {
            return 0L;
        }
        return nLENode.swigCPtr;
    }

    public void addFeature(String str) {
        NLEEditorJniJNI.NLENode_addFeature(this.swigCPtr, this, str);
    }

    public void checkFeatureList(String str) {
        NLEEditorJniJNI.NLENode_checkFeatureList(this.swigCPtr, this, str);
    }

    public void clearExtraRecursively(ArrayList<String> arrayList) {
        NLEEditorJniJNI.NLENode_clearExtraRecursively(this.swigCPtr, this, arrayList);
    }

    public void clearUnnecessaryExtraRecursively(ArrayList<String> arrayList) {
        NLEEditorJniJNI.NLENode_clearUnnecessaryExtraRecursively(this.swigCPtr, this, arrayList);
    }

    public void collectResources(ArrayList<NLEResourceNode> arrayList) {
        NLEEditorJniJNI.NLENode_collectResources(this.swigCPtr, this, arrayList);
    }

    public int getEnumProperty(String str) {
        return NLEEditorJniJNI.NLENode_getEnumProperty(this.swigCPtr, this, str);
    }

    public String getExtra(String str) {
        return NLEEditorJniJNI.NLENode_getExtra(this.swigCPtr, this, str);
    }

    public BigInteger getPropertyBigInt(String str) {
        return NLEEditorJniJNI.NLENode_getPropertyBigInt(this.swigCPtr, this, str);
    }

    public boolean getPropertyBoolean(String str) {
        return NLEEditorJniJNI.NLENode_getPropertyBoolean(this.swigCPtr, this, str);
    }

    public double getPropertyDouble(String str) {
        return NLEEditorJniJNI.NLENode_getPropertyDouble(this.swigCPtr, this, str);
    }

    public float getPropertyFloat(String str) {
        return NLEEditorJniJNI.NLENode_getPropertyFloat(this.swigCPtr, this, str);
    }

    public int getPropertyInt(String str) {
        return NLEEditorJniJNI.NLENode_getPropertyInt(this.swigCPtr, this, str);
    }

    public long getPropertyLong(String str) {
        return NLEEditorJniJNI.NLENode_getPropertyLong(this.swigCPtr, this, str);
    }

    public String getPropertyString(String str) {
        return NLEEditorJniJNI.NLENode_getPropertyString(this.swigCPtr, this, str);
    }

    public long getPropertyUInt(String str) {
        return NLEEditorJniJNI.NLENode_getPropertyUInt(this.swigCPtr, this, str);
    }

    public ArrayList<Double> getPropertyVecDouble(String str) {
        return NLEEditorJniJNI.NLENode_getPropertyVecDouble(this.swigCPtr, this, str);
    }

    public ArrayList<Float> getPropertyVecFloat(String str) {
        return NLEEditorJniJNI.NLENode_getPropertyVecFloat(this.swigCPtr, this, str);
    }

    public ArrayList<Integer> getPropertyVecInt(String str) {
        return NLEEditorJniJNI.NLENode_getPropertyVecInt(this.swigCPtr, this, str);
    }

    public ArrayList<String> getPropertyVecStr(String str) {
        return NLEEditorJniJNI.NLENode_getPropertyVecStr(this.swigCPtr, this, str);
    }

    public ArrayList<Long> getPropertyVecUInt32(String str) {
        return NLEEditorJniJNI.NLENode_getPropertyVecUInt32(this.swigCPtr, this, str);
    }

    public String getTransientExtra(String str) {
        return NLEEditorJniJNI.NLENode_getTransientExtra(this.swigCPtr, this, str);
    }

    public boolean hasExtra(String str) {
        return NLEEditorJniJNI.NLENode_hasExtra(this.swigCPtr, this, str);
    }

    public boolean hasProperty(String str) {
        return NLEEditorJniJNI.NLENode_hasProperty(this.swigCPtr, this, str);
    }

    public boolean hasTransientExtra(String str) {
        return NLEEditorJniJNI.NLENode_hasTransientExtra(this.swigCPtr, this, str);
    }

    public void old_setEnable(boolean z) {
        NLEEditorJniJNI.NLENode_old_setEnable(this.swigCPtr, this, z);
    }

    public void old_setName(String str) {
        NLEEditorJniJNI.NLENode_old_setName(this.swigCPtr, this, str);
    }

    public void removeExtraWithKey(String str) {
        NLEEditorJniJNI.NLENode_removeExtraWithKey(this.swigCPtr, this, str);
    }

    public void removeTransientExtraWithKey(String str) {
        NLEEditorJniJNI.NLENode_removeTransientExtraWithKey(this.swigCPtr, this, str);
    }

    public void addListener(NLEChangeListener nLEChangeListener) {
        NLEEditorJniJNI.NLENode_addListener(this.swigCPtr, this, NLEChangeListener.getCPtr(nLEChangeListener), nLEChangeListener);
    }

    public boolean addToWorking(NLENode nLENode) {
        return NLEEditorJniJNI.NLENode_addToWorking(this.swigCPtr, this, getCPtr(nLENode), nLENode);
    }

    public boolean equals(NLENode nLENode) {
        return NLEEditorJniJNI.NLENode_equals(this.swigCPtr, this, getCPtr(nLENode), nLENode);
    }

    public void traverseAddListener(NLEChangeListener nLEChangeListener) {
        NLEEditorJniJNI.NLENode_traverseAddListener(this.swigCPtr, this, NLEChangeListener.getCPtr(nLEChangeListener), nLEChangeListener);
    }

    public boolean unorderEquals(NLENode nLENode) {
        return NLEEditorJniJNI.NLENode_unorderEquals__SWIG_1(this.swigCPtr, this, getCPtr(nLENode), nLENode);
    }

    public NLENode addToStage(long j) {
        long jNLENode_addToStage = NLEEditorJniJNI.NLENode_addToStage(this.swigCPtr, this, j);
        if (jNLENode_addToStage == 0) {
            return null;
        }
        return new NLENode(jNLENode_addToStage, true);
    }

    public NLENode deepClone(boolean z) {
        long jNLENode_deepClone__SWIG_1 = NLEEditorJniJNI.NLENode_deepClone__SWIG_1(this.swigCPtr, this, z);
        if (jNLENode_deepClone__SWIG_1 == 0) {
            return null;
        }
        return new NLENode(jNLENode_deepClone__SWIG_1, true);
    }

    public NLENode deepCloneWithUUID(String str) {
        long jNLENode_deepCloneWithUUID = NLEEditorJniJNI.NLENode_deepCloneWithUUID(this.swigCPtr, this, str);
        if (jNLENode_deepCloneWithUUID == 0) {
            return null;
        }
        return new NLENode(jNLENode_deepCloneWithUUID, true);
    }

    public void setEnable(boolean z) {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setPropertyBoolean("Enable", z);
        } else {
            old_setEnable(z);
        }
    }

    public void setName(String str) {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setPropertyString("Name", str);
        } else {
            old_setName(str);
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            try {
                return equals((NLENode) obj);
            } catch (ClassCastException e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.nl.editor_jni.NLENode", "equ", "java/lang/ClassCastException", ProfileManager.VERSION);
            }
        }
        return false;
    }

    public NLENode(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    public boolean setEnumProperty(String str, int i) {
        return NLEEditorJniJNI.NLENode_setEnumProperty(this.swigCPtr, this, str, i);
    }

    public void setExtra(String str, String str2) {
        NLEEditorJniJNI.NLENode_setExtra(this.swigCPtr, this, str, str2);
    }

    public boolean setPropertyBigInt(String str, BigInteger bigInteger) {
        return NLEEditorJniJNI.NLENode_setPropertyBigInt(this.swigCPtr, this, str, bigInteger);
    }

    public boolean setPropertyBoolean(String str, boolean z) {
        return NLEEditorJniJNI.NLENode_setPropertyBoolean(this.swigCPtr, this, str, z);
    }

    public boolean setPropertyDouble(String str, double d) {
        return NLEEditorJniJNI.NLENode_setPropertyDouble(this.swigCPtr, this, str, d);
    }

    public boolean setPropertyFloat(String str, float f) {
        return NLEEditorJniJNI.NLENode_setPropertyFloat(this.swigCPtr, this, str, f);
    }

    public boolean setPropertyInt(String str, int i) {
        return NLEEditorJniJNI.NLENode_setPropertyInt(this.swigCPtr, this, str, i);
    }

    public boolean setPropertyLong(String str, long j) {
        return NLEEditorJniJNI.NLENode_setPropertyLong(this.swigCPtr, this, str, j);
    }

    public boolean setPropertyString(String str, String str2) {
        return NLEEditorJniJNI.NLENode_setPropertyString(this.swigCPtr, this, str, str2);
    }

    public boolean setPropertyUInt(String str, long j) {
        return NLEEditorJniJNI.NLENode_setPropertyUInt(this.swigCPtr, this, str, j);
    }

    public boolean setPropertyVecDouble(String str, ArrayList<Double> arrayList) {
        return NLEEditorJniJNI.NLENode_setPropertyVecDouble(this.swigCPtr, this, str, arrayList);
    }

    public boolean setPropertyVecFloat(String str, ArrayList<Float> arrayList) {
        return NLEEditorJniJNI.NLENode_setPropertyVecFloat(this.swigCPtr, this, str, arrayList);
    }

    public boolean setPropertyVecInt(String str, ArrayList<Integer> arrayList) {
        return NLEEditorJniJNI.NLENode_setPropertyVecInt(this.swigCPtr, this, str, arrayList);
    }

    public boolean setPropertyVecStr(String str, ArrayList<String> arrayList) {
        return NLEEditorJniJNI.NLENode_setPropertyVecStr(this.swigCPtr, this, str, arrayList);
    }

    public boolean setPropertyVecUInt32(String str, ArrayList<Long> arrayList) {
        return NLEEditorJniJNI.NLENode_setPropertyVecUInt32(this.swigCPtr, this, str, arrayList);
    }

    public void setTransientExtra(String str, String str2) {
        NLEEditorJniJNI.NLENode_setTransientExtra(this.swigCPtr, this, str, str2);
    }

    public static ArrayList<NLENode> getAllHasExtraKeyNode(NLENode nLENode, String str) {
        return NLEEditorJniJNI.NLENode_getAllHasExtraKeyNode(getCPtr(nLENode), nLENode, str);
    }

    public void cloneToNode(NLENode nLENode, boolean z) {
        NLEEditorJniJNI.NLENode_cloneToNode(this.swigCPtr, this, getCPtr(nLENode), nLENode, z);
    }

    public boolean unorderEquals(NLENode nLENode, boolean z) {
        return NLEEditorJniJNI.NLENode_unorderEquals__SWIG_0(this.swigCPtr, this, getCPtr(nLENode), nLENode, z);
    }
}
