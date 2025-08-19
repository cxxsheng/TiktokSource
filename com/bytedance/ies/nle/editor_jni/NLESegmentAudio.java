package com.bytedance.ies.nle.editor_jni;

import com.ss.android.vesdk.VEConfigCenter;
import java.util.ArrayList;

/* loaded from: classes19.dex */
public class NLESegmentAudio extends NLESegment {
    public transient boolean swigCMemOwnDerived;
    public transient long swigCPtr;

    @Override // com.bytedance.ies.nle.editor_jni.NLESegment, com.bytedance.ies.nle.editor_jni.NLENode
    public void finalize() {
        delete();
    }

    public static int getREPEAT_INFINITE() {
        return NLEEditorJniJNI.NLESegmentAudio_REPEAT_INFINITE_get();
    }

    public static int getREPEAT_NORMAL() {
        return NLEEditorJniJNI.NLESegmentAudio_REPEAT_NORMAL_get();
    }

    public String changerToEffectJson() {
        return NLEEditorJniJNI.NLESegmentAudio_changerToEffectJson(this.swigCPtr, this);
    }

    public void clearCurveSpeedPoint() {
        NLEEditorJniJNI.NLESegmentAudio_clearCurveSpeedPoint(this.swigCPtr, this);
    }

    public void clearSegCurveSpeedPoint() {
        NLEEditorJniJNI.NLESegmentAudio_clearSegCurveSpeedPoint(this.swigCPtr, this);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLESegment, com.bytedance.ies.nle.editor_jni.NLENode
    /* renamed from: clone */
    public /* bridge */ /* synthetic */ Object mo416clone() {
        return mo416clone();
    }

    public float getAbsSpeed() {
        return NLEEditorJniJNI.NLESegmentAudio_getAbsSpeed(this.swigCPtr, this);
    }

    public double getCurveAveSpeed() {
        return NLEEditorJniJNI.NLESegmentAudio_getCurveAveSpeed(this.swigCPtr, this);
    }

    public ArrayList<NLEPoint> getCurveSpeedPoints() {
        return NLEEditorJniJNI.NLESegmentAudio_getCurveSpeedPoints(this.swigCPtr, this);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLESegment
    public long getDuration() {
        return NLEEditorJniJNI.NLESegmentAudio_getDuration(this.swigCPtr, this);
    }

    public long getDurationWithoutCurveSpeed() {
        return NLEEditorJniJNI.NLESegmentAudio_getDurationWithoutCurveSpeed(this.swigCPtr, this);
    }

    public long getRawDuration() {
        return NLEEditorJniJNI.NLESegmentAudio_getRawDuration(this.swigCPtr, this);
    }

    public boolean getRewind() {
        return NLEEditorJniJNI.NLESegmentAudio_getRewind(this.swigCPtr, this);
    }

    public ArrayList<NLEPoint> getSegCurveSpeedPoints() {
        return NLEEditorJniJNI.NLESegmentAudio_getSegCurveSpeedPoints(this.swigCPtr, this);
    }

    public ArrayList<NLEPoint> getSeqCurveSpeedPoints() {
        return NLEEditorJniJNI.NLESegmentAudio_getSeqCurveSpeedPoints(this.swigCPtr, this);
    }

    public double old_getBalancedGain() {
        return NLEEditorJniJNI.NLESegmentAudio_old_getBalancedGain(this.swigCPtr, this);
    }

    public double old_getDbRange() {
        return NLEEditorJniJNI.NLESegmentAudio_old_getDbRange(this.swigCPtr, this);
    }

    public String old_getDecryptionKey() {
        return NLEEditorJniJNI.NLESegmentAudio_old_getDecryptionKey(this.swigCPtr, this);
    }

    public long old_getFadeInLength() {
        return NLEEditorJniJNI.NLESegmentAudio_old_getFadeInLength(this.swigCPtr, this);
    }

    public long old_getFadeOutLength() {
        return NLEEditorJniJNI.NLESegmentAudio_old_getFadeOutLength(this.swigCPtr, this);
    }

    public float old_getInitialVolume() {
        return NLEEditorJniJNI.NLESegmentAudio_old_getInitialVolume(this.swigCPtr, this);
    }

    public boolean old_getKeepTone() {
        return NLEEditorJniJNI.NLESegmentAudio_old_getKeepTone(this.swigCPtr, this);
    }

    public int old_getRepeatCount() {
        return NLEEditorJniJNI.NLESegmentAudio_old_getRepeatCount(this.swigCPtr, this);
    }

    public float old_getSpeed() {
        return NLEEditorJniJNI.NLESegmentAudio_old_getSpeed(this.swigCPtr, this);
    }

    public long old_getTimeClipEnd() {
        return NLEEditorJniJNI.NLESegmentAudio_old_getTimeClipEnd(this.swigCPtr, this);
    }

    public long old_getTimeClipStart() {
        return NLEEditorJniJNI.NLESegmentAudio_old_getTimeClipStart(this.swigCPtr, this);
    }

    public float old_getVolume() {
        return NLEEditorJniJNI.NLESegmentAudio_old_getVolume(this.swigCPtr, this);
    }

    public boolean old_hasBalancedGain() {
        return NLEEditorJniJNI.NLESegmentAudio_old_hasBalancedGain(this.swigCPtr, this);
    }

    public boolean old_hasChanger() {
        return NLEEditorJniJNI.NLESegmentAudio_old_hasChanger(this.swigCPtr, this);
    }

    public boolean old_hasCurveSpeedType() {
        return NLEEditorJniJNI.NLESegmentAudio_old_hasCurveSpeedType(this.swigCPtr, this);
    }

    public boolean old_hasDbRange() {
        return NLEEditorJniJNI.NLESegmentAudio_old_hasDbRange(this.swigCPtr, this);
    }

    public boolean old_hasDecryptionKey() {
        return NLEEditorJniJNI.NLESegmentAudio_old_hasDecryptionKey(this.swigCPtr, this);
    }

    public boolean old_hasFadeInLength() {
        return NLEEditorJniJNI.NLESegmentAudio_old_hasFadeInLength(this.swigCPtr, this);
    }

    public boolean old_hasFadeOutLength() {
        return NLEEditorJniJNI.NLESegmentAudio_old_hasFadeOutLength(this.swigCPtr, this);
    }

    public boolean old_hasInitialVolume() {
        return NLEEditorJniJNI.NLESegmentAudio_old_hasInitialVolume(this.swigCPtr, this);
    }

    public boolean old_hasKeepTone() {
        return NLEEditorJniJNI.NLESegmentAudio_old_hasKeepTone(this.swigCPtr, this);
    }

    public boolean old_hasRepeatCount() {
        return NLEEditorJniJNI.NLESegmentAudio_old_hasRepeatCount(this.swigCPtr, this);
    }

    public boolean old_hasSpeed() {
        return NLEEditorJniJNI.NLESegmentAudio_old_hasSpeed(this.swigCPtr, this);
    }

    public boolean old_hasTimeClipEnd() {
        return NLEEditorJniJNI.NLESegmentAudio_old_hasTimeClipEnd(this.swigCPtr, this);
    }

    public boolean old_hasTimeClipStart() {
        return NLEEditorJniJNI.NLESegmentAudio_old_hasTimeClipStart(this.swigCPtr, this);
    }

    public boolean old_hasVolume() {
        return NLEEditorJniJNI.NLESegmentAudio_old_hasVolume(this.swigCPtr, this);
    }

    public NLEAudioChanger old_getChanger() {
        return NLEAudioChanger.swigToEnum(NLEEditorJniJNI.NLESegmentAudio_old_getChanger(this.swigCPtr, this));
    }

    public NLECurveSpeedType old_getCurveSpeedType() {
        return NLECurveSpeedType.swigToEnum(NLEEditorJniJNI.NLESegmentAudio_old_getCurveSpeedType(this.swigCPtr, this));
    }

    public NLESegmentAudio() {
        this(NLEEditorJniJNI.new_NLESegmentAudio(), true);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLESegment, com.bytedance.ies.nle.editor_jni.NLENode
    /* renamed from: clone */
    public NLENode mo416clone() {
        long jNLESegmentAudio_clone = NLEEditorJniJNI.NLESegmentAudio_clone(this.swigCPtr, this);
        if (jNLESegmentAudio_clone == 0) {
            return null;
        }
        return new NLENode(jNLESegmentAudio_clone, true);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLESegment, com.bytedance.ies.nle.editor_jni.NLENode
    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwnDerived) {
                this.swigCMemOwnDerived = false;
                NLEEditorJniJNI.delete_NLESegmentAudio(j);
            }
            this.swigCPtr = 0L;
        }
        super.delete();
    }

    public NLEResourceAV getAVFile() {
        long jNLESegmentAudio_getAVFile = NLEEditorJniJNI.NLESegmentAudio_getAVFile(this.swigCPtr, this);
        if (jNLESegmentAudio_getAVFile == 0) {
            return null;
        }
        return new NLEResourceAV(jNLESegmentAudio_getAVFile, true);
    }

    public double getBalancedGain() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return getPropertyDouble("BalancedGain");
        }
        return old_getBalancedGain();
    }

    public NLECurveActionBeam getCurveActionBeam() {
        long jNLESegmentAudio_getCurveActionBeam = NLEEditorJniJNI.NLESegmentAudio_getCurveActionBeam(this.swigCPtr, this);
        if (jNLESegmentAudio_getCurveActionBeam == 0) {
            return null;
        }
        return new NLECurveActionBeam(jNLESegmentAudio_getCurveActionBeam, true);
    }

    public double getDbRange() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return getPropertyDouble("DbRange");
        }
        return old_getDbRange();
    }

    public String getDecryptionKey() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return getPropertyString("DecryptionKey");
        }
        return old_getDecryptionKey();
    }

    public long getFadeInLength() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return getPropertyLong("FadeInLength");
        }
        return old_getFadeInLength();
    }

    public long getFadeOutLength() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return getPropertyLong("FadeOutLength");
        }
        return old_getFadeOutLength();
    }

    public float getInitialVolume() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return getPropertyFloat("InitialVolume");
        }
        return old_getInitialVolume();
    }

    public boolean getKeepTone() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return getPropertyBoolean("KeepTone");
        }
        return old_getKeepTone();
    }

    public NLEResourceNode getPlayResource() {
        long jNLESegmentAudio_getPlayResource = NLEEditorJniJNI.NLESegmentAudio_getPlayResource(this.swigCPtr, this);
        if (jNLESegmentAudio_getPlayResource == 0) {
            return null;
        }
        return new NLEResourceNode(jNLESegmentAudio_getPlayResource, true);
    }

    public int getRepeatCount() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return getPropertyInt("RepeatCount");
        }
        return old_getRepeatCount();
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLESegment
    public NLEResourceNode getResource() {
        long jNLESegmentAudio_getResource = NLEEditorJniJNI.NLESegmentAudio_getResource(this.swigCPtr, this);
        if (jNLESegmentAudio_getResource == 0) {
            return null;
        }
        return new NLEResourceNode(jNLESegmentAudio_getResource, true);
    }

    public NLEResourceAV getReversedAVFile() {
        long jNLESegmentAudio_getReversedAVFile = NLEEditorJniJNI.NLESegmentAudio_getReversedAVFile(this.swigCPtr, this);
        if (jNLESegmentAudio_getReversedAVFile == 0) {
            return null;
        }
        return new NLEResourceAV(jNLESegmentAudio_getReversedAVFile, true);
    }

    public float getSpeed() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return getPropertyFloat("Speed");
        }
        return old_getSpeed();
    }

    public long getTimeClipEnd() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return getPropertyLong("TimeClipEnd");
        }
        return old_getTimeClipEnd();
    }

    public long getTimeClipStart() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return getPropertyLong("TimeClipStart");
        }
        return old_getTimeClipStart();
    }

    public float getVolume() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return getPropertyFloat("Volume");
        }
        return old_getVolume();
    }

    public boolean hasBalancedGain() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return hasProperty("BalancedGain");
        }
        return old_hasBalancedGain();
    }

    public boolean hasChanger() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return hasProperty("Changer");
        }
        return old_hasChanger();
    }

    public boolean hasCurveSpeedType() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return hasProperty("CurveSpeedType");
        }
        return old_hasCurveSpeedType();
    }

    public boolean hasDbRange() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return hasProperty("DbRange");
        }
        return old_hasDbRange();
    }

    public boolean hasDecryptionKey() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return hasProperty("DecryptionKey");
        }
        return old_hasDecryptionKey();
    }

    public boolean hasFadeInLength() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return hasProperty("FadeInLength");
        }
        return old_hasFadeInLength();
    }

    public boolean hasFadeOutLength() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return hasProperty("FadeOutLength");
        }
        return old_hasFadeOutLength();
    }

    public boolean hasInitialVolume() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return hasProperty("InitialVolume");
        }
        return old_hasInitialVolume();
    }

    public boolean hasKeepTone() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return hasProperty("KeepTone");
        }
        return old_hasKeepTone();
    }

    public boolean hasRepeatCount() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return hasProperty("RepeatCount");
        }
        return old_hasRepeatCount();
    }

    public boolean hasSpeed() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return hasProperty("Speed");
        }
        return old_hasSpeed();
    }

    public boolean hasTimeClipEnd() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return hasProperty("TimeClipEnd");
        }
        return old_hasTimeClipEnd();
    }

    public boolean hasTimeClipStart() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return hasProperty("TimeClipStart");
        }
        return old_hasTimeClipStart();
    }

    public boolean hasVolume() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return hasProperty("Volume");
        }
        return old_hasVolume();
    }

    public NLEAudioChanger getChanger() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return NLEAudioChanger.swigToEnum(getEnumProperty("Changer"));
        }
        return old_getChanger();
    }

    public NLECurveSpeedType getCurveSpeedType() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return NLECurveSpeedType.swigToEnum(getEnumProperty("CurveSpeedType"));
        }
        return old_getCurveSpeedType();
    }

    public static long getCPtr(NLESegmentAudio nLESegmentAudio) {
        if (nLESegmentAudio == null) {
            return 0L;
        }
        return nLESegmentAudio.swigCPtr;
    }

    public void old_setBalancedGain(double d) {
        NLEEditorJniJNI.NLESegmentAudio_old_setBalancedGain(this.swigCPtr, this, d);
    }

    public void old_setDbRange(double d) {
        NLEEditorJniJNI.NLESegmentAudio_old_setDbRange(this.swigCPtr, this, d);
    }

    public void old_setDecryptionKey(String str) {
        NLEEditorJniJNI.NLESegmentAudio_old_setDecryptionKey(this.swigCPtr, this, str);
    }

    public void old_setFadeInLength(long j) {
        NLEEditorJniJNI.NLESegmentAudio_old_setFadeInLength(this.swigCPtr, this, j);
    }

    public void old_setFadeOutLength(long j) {
        NLEEditorJniJNI.NLESegmentAudio_old_setFadeOutLength(this.swigCPtr, this, j);
    }

    public void old_setInitialVolume(float f) {
        NLEEditorJniJNI.NLESegmentAudio_old_setInitialVolume(this.swigCPtr, this, f);
    }

    public void old_setKeepTone(boolean z) {
        NLEEditorJniJNI.NLESegmentAudio_old_setKeepTone(this.swigCPtr, this, z);
    }

    public void old_setRepeatCount(int i) {
        NLEEditorJniJNI.NLESegmentAudio_old_setRepeatCount(this.swigCPtr, this, i);
    }

    public void old_setSpeed(float f) {
        NLEEditorJniJNI.NLESegmentAudio_old_setSpeed(this.swigCPtr, this, f);
    }

    public void old_setTimeClipEnd(long j) {
        NLEEditorJniJNI.NLESegmentAudio_old_setTimeClipEnd(this.swigCPtr, this, j);
    }

    public void old_setTimeClipStart(long j) {
        NLEEditorJniJNI.NLESegmentAudio_old_setTimeClipStart(this.swigCPtr, this, j);
    }

    public void old_setVolume(float f) {
        NLEEditorJniJNI.NLESegmentAudio_old_setVolume(this.swigCPtr, this, f);
    }

    public void setAbsSpeed(float f) {
        NLEEditorJniJNI.NLESegmentAudio_setAbsSpeed(this.swigCPtr, this, f);
    }

    public void setCurveSpeedPoints(ArrayList<NLEPoint> arrayList) {
        NLEEditorJniJNI.NLESegmentAudio_setCurveSpeedPoints(this.swigCPtr, this, arrayList);
    }

    public void setRewind(boolean z) {
        NLEEditorJniJNI.NLESegmentAudio_setRewind(this.swigCPtr, this, z);
    }

    public void setSegCurveSpeedPoints(ArrayList<NLEPoint> arrayList) {
        NLEEditorJniJNI.NLESegmentAudio_setSegCurveSpeedPoints(this.swigCPtr, this, arrayList);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLESegment, com.bytedance.ies.nle.editor_jni.NLENode
    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwnDerived = z;
        super.swigSetCMemOwn(z);
    }

    public void addCurveSpeedPoint(NLEPoint nLEPoint) {
        NLEEditorJniJNI.NLESegmentAudio_addCurveSpeedPoint(this.swigCPtr, this, NLEPoint.LIZ(nLEPoint), nLEPoint);
    }

    public void addSegCurveSpeedPoint(NLEPoint nLEPoint) {
        NLEEditorJniJNI.NLESegmentAudio_addSegCurveSpeedPoint(this.swigCPtr, this, NLEPoint.LIZ(nLEPoint), nLEPoint);
    }

    public void old_setChanger(NLEAudioChanger nLEAudioChanger) {
        NLEEditorJniJNI.NLESegmentAudio_old_setChanger(this.swigCPtr, this, nLEAudioChanger.swigValue());
    }

    public void old_setCurveSpeedType(NLECurveSpeedType nLECurveSpeedType) {
        NLEEditorJniJNI.NLESegmentAudio_old_setCurveSpeedType(this.swigCPtr, this, nLECurveSpeedType.swigValue());
    }

    public boolean removeCurveSpeedPoint(NLEPoint nLEPoint) {
        return NLEEditorJniJNI.NLESegmentAudio_removeCurveSpeedPoint(this.swigCPtr, this, NLEPoint.LIZ(nLEPoint), nLEPoint);
    }

    public boolean removeSegCurveSpeedPoint(NLEPoint nLEPoint) {
        return NLEEditorJniJNI.NLESegmentAudio_removeSegCurveSpeedPoint(this.swigCPtr, this, NLEPoint.LIZ(nLEPoint), nLEPoint);
    }

    public void setAVFile(NLEResourceAV nLEResourceAV) {
        NLEEditorJniJNI.NLESegmentAudio_setAVFile(this.swigCPtr, this, NLEResourceAV.LJIJJLI(nLEResourceAV), nLEResourceAV);
    }

    public void setCurveActionBeam(NLECurveActionBeam nLECurveActionBeam) {
        NLEEditorJniJNI.NLESegmentAudio_setCurveActionBeam(this.swigCPtr, this, NLECurveActionBeam.LIZ(nLECurveActionBeam), nLECurveActionBeam);
    }

    public void setReversedAVFile(NLEResourceAV nLEResourceAV) {
        NLEEditorJniJNI.NLESegmentAudio_setReversedAVFile(this.swigCPtr, this, NLEResourceAV.LJIJJLI(nLEResourceAV), nLEResourceAV);
    }

    public static NLESegmentAudio dynamicCast(NLENode nLENode) {
        long jNLESegmentAudio_dynamicCast = NLEEditorJniJNI.NLESegmentAudio_dynamicCast(NLENode.getCPtr(nLENode), nLENode);
        if (jNLESegmentAudio_dynamicCast == 0) {
            return null;
        }
        return new NLESegmentAudio(jNLESegmentAudio_dynamicCast, true);
    }

    public void setBalancedGain(double d) {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setPropertyDouble("BalancedGain", d);
        } else {
            old_setBalancedGain(d);
        }
    }

    public void setChanger(NLEAudioChanger nLEAudioChanger) {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setEnumProperty("Changer", nLEAudioChanger.swigValue());
        } else {
            old_setChanger(nLEAudioChanger);
        }
    }

    public void setCurveSpeedType(NLECurveSpeedType nLECurveSpeedType) {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setEnumProperty("CurveSpeedType", nLECurveSpeedType.swigValue());
        } else {
            old_setCurveSpeedType(nLECurveSpeedType);
        }
    }

    public void setDbRange(double d) {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setPropertyDouble("DbRange", d);
        } else {
            old_setDbRange(d);
        }
    }

    public void setDecryptionKey(String str) {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setPropertyString("DecryptionKey", str);
        } else {
            old_setDecryptionKey(str);
        }
    }

    public void setFadeInLength(long j) {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setPropertyLong("FadeInLength", j);
        } else {
            old_setFadeInLength(j);
        }
    }

    public void setFadeOutLength(long j) {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setPropertyLong("FadeOutLength", j);
        } else {
            old_setFadeOutLength(j);
        }
    }

    public void setInitialVolume(float f) {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setPropertyFloat("InitialVolume", f);
        } else {
            old_setInitialVolume(f);
        }
    }

    public void setKeepTone(boolean z) {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setPropertyBoolean("KeepTone", z);
        } else {
            old_setKeepTone(z);
        }
    }

    public void setRepeatCount(int i) {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setPropertyInt("RepeatCount", i);
        } else {
            old_setRepeatCount(i);
        }
    }

    public void setSpeed(float f) {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setPropertyFloat("Speed", f);
        } else {
            old_setSpeed(f);
        }
    }

    public void setTimeClipEnd(long j) {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setPropertyLong("TimeClipEnd", j);
        } else {
            old_setTimeClipEnd(j);
        }
    }

    public void setTimeClipStart(long j) {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setPropertyLong("TimeClipStart", j);
        } else {
            old_setTimeClipStart(j);
        }
    }

    public void setVolume(float f) {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setPropertyFloat("Volume", f);
        } else {
            old_setVolume(f);
        }
    }

    public NLESegmentAudio(long j, boolean z) {
        super(NLEEditorJniJNI.NLESegmentAudio_SWIGSmartPtrUpcast(j), true);
        this.swigCMemOwnDerived = z;
        this.swigCPtr = j;
    }
}
