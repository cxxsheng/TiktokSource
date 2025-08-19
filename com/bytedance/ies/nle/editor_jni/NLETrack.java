package com.bytedance.ies.nle.editor_jni;

import com.ss.android.vesdk.VEConfigCenter;
import java.util.ArrayList;
import kotlin.Pair;

/* loaded from: classes19.dex */
public class NLETrack extends NLETimeSpaceNode {
    public transient boolean LIZIZ;
    public transient long swigCPtr;

    @Override // com.bytedance.ies.nle.editor_jni.NLETimeSpaceNode, com.bytedance.ies.nle.editor_jni.NLENode
    public void finalize() {
        delete();
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLETimeSpaceNode
    public final long LIZLLL() {
        return NLEEditorJniJNI.NLETrack_getMeasuredEndTime(this.swigCPtr, this);
    }

    public final void LJJJJJL() {
        NLEEditorJniJNI.NLETrack_clearFilter(this.swigCPtr, this);
    }

    public final void LJJJJL() {
        NLEEditorJniJNI.NLETrack_clearSlot(this.swigCPtr, this);
    }

    public final ArrayList<NLEFilter> LJJLI() {
        return NLEEditorJniJNI.NLETrack_getFilters(this.swigCPtr, this);
    }

    public final ArrayList<NLETrackSlot> LJJLIIIIJ() {
        return NLEEditorJniJNI.NLETrack_getKeyframeSlots(this.swigCPtr, this);
    }

    public final long LJJLIIIJILLIZJL() {
        return NLEEditorJniJNI.NLETrack_getMaxEnd(this.swigCPtr, this);
    }

    public final ArrayList<NLERefactoredComposerFilter> LJJLIIIJJI() {
        return NLEEditorJniJNI.NLETrack_getRefactoredComposerFilters(this.swigCPtr, this);
    }

    public final ArrayList<NLETrackSlot> LJJLIIIJLLLLLLLZ() {
        return NLEEditorJniJNI.NLETrack_getSlots(this.swigCPtr, this);
    }

    public final ArrayList<NLETrackSlot> LJJLIIJ() {
        return NLEEditorJniJNI.NLETrack_getSortedSlots(this.swigCPtr, this);
    }

    public final ArrayList<NLETrackSlot> LJJLJLI() {
        return NLEEditorJniJNI.NLETrack_getVideoEffects(this.swigCPtr, this);
    }

    public final void LJLJJI() {
        NLEEditorJniJNI.NLETrack_timeSort(this.swigCPtr, this);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLETimeSpaceNode, com.bytedance.ies.nle.editor_jni.NLENode
    /* renamed from: clone */
    public /* bridge */ /* synthetic */ Object mo416clone() {
        return mo416clone();
    }

    public final NLEAudioTrackType LJJJLL() {
        return NLEAudioTrackType.swigToEnum(NLEEditorJniJNI.NLETrack_getExtraNLEAudioTrackType(this.swigCPtr, this));
    }

    public final NLETrackBusinessType LJJJLZIJ() {
        return NLETrackBusinessType.swigToEnum(NLEEditorJniJNI.NLETrack_getExtraTrackBusinessType(this.swigCPtr, this));
    }

    public final NLETrackType LJJJZ() {
        return NLETrackType.swigToEnum(NLEEditorJniJNI.NLETrack_getExtraTrackType(this.swigCPtr, this));
    }

    public final NLEResType LJJLIIIJJIZ() {
        return NLEResType.swigToEnum(NLEEditorJniJNI.NLETrack_getResourceType(this.swigCPtr, this));
    }

    public final NLETrackType LJJLJ() {
        return NLETrackType.swigToEnum(NLEEditorJniJNI.NLETrack_getTrackType(this.swigCPtr, this));
    }

    public NLETrack() {
        this(NLEEditorJniJNI.new_NLETrack(), true);
    }

    public final boolean LJJLIIIJ() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return getPropertyBoolean("MainTrack");
        }
        return NLEEditorJniJNI.NLETrack_old_getMainTrack(this.swigCPtr, this);
    }

    public final NLETimeEffect LJJLIL() {
        long jNLETrack_getTimeEffect = NLEEditorJniJNI.NLETrack_getTimeEffect(this.swigCPtr, this);
        if (jNLETrack_getTimeEffect == 0) {
            return null;
        }
        return new NLETimeEffect(jNLETrack_getTimeEffect, true);
    }

    public final boolean LJJZ() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return hasProperty("MainTrack");
        }
        return NLEEditorJniJNI.NLETrack_old_hasMainTrack(this.swigCPtr, this);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLETimeSpaceNode, com.bytedance.ies.nle.editor_jni.NLENode
    /* renamed from: clone */
    public NLENode mo416clone() {
        long jNLETrack_clone = NLEEditorJniJNI.NLETrack_clone(this.swigCPtr, this);
        if (jNLETrack_clone == 0) {
            return null;
        }
        return new NLENode(jNLETrack_clone, true);
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLETimeSpaceNode, com.bytedance.ies.nle.editor_jni.NLENode
    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.LIZIZ) {
                this.LIZIZ = false;
                NLEEditorJniJNI.delete_NLETrack(j);
            }
            this.swigCPtr = 0L;
        }
        super.delete();
    }

    public final float getVolume() {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            return getPropertyFloat("Volume");
        }
        return NLEEditorJniJNI.NLETrack_old_getVolume(this.swigCPtr, this);
    }

    public static long LJJJJZI(NLETrack nLETrack) {
        if (nLETrack == null) {
            return 0L;
        }
        return nLETrack.swigCPtr;
    }

    @Override // com.bytedance.ies.nle.editor_jni.NLETimeSpaceNode, com.bytedance.ies.nle.editor_jni.NLENode
    public void swigSetCMemOwn(boolean z) {
        this.LIZIZ = z;
        super.swigSetCMemOwn(z);
    }

    public final void LJJJI(NLEFilter nLEFilter) {
        NLEEditorJniJNI.NLETrack_addFilter(this.swigCPtr, this, NLEFilter.LJJJIL(nLEFilter), nLEFilter);
    }

    public final void LJJJIL(NLERefactoredComposerFilter nLERefactoredComposerFilter) {
        NLEEditorJniJNI.NLETrack_addRefactoredComposerFilter(this.swigCPtr, this, NLERefactoredComposerFilter.LJJJIL(nLERefactoredComposerFilter), nLERefactoredComposerFilter);
    }

    public final void LJJJJ(NLETrackSlot nLETrackSlot) {
        NLEEditorJniJNI.NLETrack_addSlot(this.swigCPtr, this, NLETrackSlot.LJJJJZI(nLETrackSlot), nLETrackSlot);
    }

    public final void LJJJJIZL(NLETrackSlot nLETrackSlot) {
        NLEEditorJniJNI.NLETrack_addSlotAtEnd(this.swigCPtr, this, NLETrackSlot.LJJJJZI(nLETrackSlot), nLETrackSlot);
    }

    public final int LJJLIIIJLJLI(NLETrackSlot nLETrackSlot) {
        return NLEEditorJniJNI.NLETrack_getSlotIndex(this.swigCPtr, this, NLETrackSlot.LJJJJZI(nLETrackSlot), nLETrackSlot);
    }

    public final boolean LJJZZI(NLEFilter nLEFilter) {
        return NLEEditorJniJNI.NLETrack_removeFilter(this.swigCPtr, this, NLEFilter.LJJJIL(nLEFilter), nLEFilter);
    }

    public final void LJJZZIII(NLERefactoredComposerFilter nLERefactoredComposerFilter) {
        NLEEditorJniJNI.NLETrack_removeRefactoredComposerFilter(this.swigCPtr, this, NLERefactoredComposerFilter.LJJJIL(nLERefactoredComposerFilter), nLERefactoredComposerFilter);
    }

    public final void LJL(NLETrackSlot nLETrackSlot) {
        NLEEditorJniJNI.NLETrack_removeSlot(this.swigCPtr, this, NLETrackSlot.LJJJJZI(nLETrackSlot), nLETrackSlot);
    }

    public final void LJLI(NLEAudioTrackType nLEAudioTrackType) {
        NLEEditorJniJNI.NLETrack_setExtraNLEAudioTrackType(this.swigCPtr, this, nLEAudioTrackType.swigValue());
    }

    public final void LJLIIIL(NLETrackBusinessType nLETrackBusinessType) {
        NLEEditorJniJNI.NLETrack_setExtraTrackBusinessType(this.swigCPtr, this, nLETrackBusinessType.swigValue());
    }

    public final void LJLIIL(NLETrackType nLETrackType) {
        NLEEditorJniJNI.NLETrack_setExtraTrackType(this.swigCPtr, this, nLETrackType.swigValue());
    }

    public final void LJLILLLLZI(NLETimeEffect nLETimeEffect) {
        NLEEditorJniJNI.NLETrack_setTimeEffect(this.swigCPtr, this, NLETimeEffect.LJJJI(nLETimeEffect), nLETimeEffect);
    }

    public static NLETrack LJJJJLI(NLENode nLENode) {
        long jNLETrack_dynamicCast = NLEEditorJniJNI.NLETrack_dynamicCast(NLENode.getCPtr(nLENode), nLENode);
        if (jNLETrack_dynamicCast == 0) {
            return null;
        }
        return new NLETrack(jNLETrack_dynamicCast, true);
    }

    public final NLETrackSlot LJJJJLL(String str) {
        long jNLETrack_findSlotByExtra = NLEEditorJniJNI.NLETrack_findSlotByExtra(this.swigCPtr, this, "slot_extra_music_id", str);
        if (jNLETrack_findSlotByExtra == 0) {
            return null;
        }
        return new NLETrackSlot(jNLETrack_findSlotByExtra, true);
    }

    public final NLETrackSlot LJJJJZ(String str) {
        long jNLETrack_findSlotByUUID = NLEEditorJniJNI.NLETrack_findSlotByUUID(this.swigCPtr, this, str);
        if (jNLETrack_findSlotByUUID == 0) {
            return null;
        }
        return new NLETrackSlot(jNLETrack_findSlotByUUID, true);
    }

    public final NLEFilter LJJL(String str) {
        long jNLETrack_getFilterByName = NLEEditorJniJNI.NLETrack_getFilterByName(this.swigCPtr, this, str);
        if (jNLETrack_getFilterByName == 0) {
            return null;
        }
        return new NLEFilter(jNLETrack_getFilterByName, true);
    }

    public final NLETrackSlot LJJLIIIJL(int i) {
        long jNLETrack_getSlotByIndex = NLEEditorJniJNI.NLETrack_getSlotByIndex(this.swigCPtr, this, i);
        if (jNLETrack_getSlotByIndex == 0) {
            return null;
        }
        return new NLETrackSlot(jNLETrack_getSlotByIndex, true);
    }

    public final void LJLIL(boolean z) {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setPropertyBoolean("MainTrack", z);
        } else {
            NLEEditorJniJNI.NLETrack_old_setMainTrack(this.swigCPtr, this, z);
        }
    }

    public final void setVolume(float f) {
        if (VEConfigCenter.getInstance().getValue("veabtest_enable_nle_api_property", false).booleanValue()) {
            setPropertyFloat("Volume", f);
        } else {
            NLEEditorJniJNI.NLETrack_old_setVolume(this.swigCPtr, this, f);
        }
    }

    public final float LJJJLIIL(float f, float f2) {
        return NLEEditorJniJNI.NLETrack_getEffectScale(this.swigCPtr, this, f, f2);
    }

    public final float LJJLL(float f, float f2) {
        return NLEEditorJniJNI.NLETrack_getVideoScaleAfterFixCenter(this.swigCPtr, this, f, f2);
    }

    public NLETrack(long j, boolean z) {
        super(NLEEditorJniJNI.NLETrack_SWIGSmartPtrUpcast(j), true);
        this.LIZIZ = z;
        this.swigCPtr = j;
    }

    public final void LJJJJJ(NLETrackSlot nLETrackSlot, int i) {
        NLEEditorJniJNI.NLETrack_addSlotAtIndex__SWIG_0(this.swigCPtr, this, NLETrackSlot.LJJJJZI(nLETrackSlot), nLETrackSlot, i);
    }

    public final Pair<NLETrackSlot, NLETrackSlot> LJLJI(long j, NLETrackSlot nLETrackSlot) {
        return NLEEditorJniJNI.NLETrack_splitInSpecificSlot(this.swigCPtr, this, j, NLETrackSlot.LJJJJZI(nLETrackSlot), nLETrackSlot);
    }

    public final void LJJJJI(NLETrackSlot nLETrackSlot, NLETrackSlot nLETrackSlot2) {
        NLEEditorJniJNI.NLETrack_addSlotAfterSlot(this.swigCPtr, this, NLETrackSlot.LJJJJZI(nLETrackSlot), nLETrackSlot, NLETrackSlot.LJJJJZI(nLETrackSlot2), nLETrackSlot2);
    }
}
