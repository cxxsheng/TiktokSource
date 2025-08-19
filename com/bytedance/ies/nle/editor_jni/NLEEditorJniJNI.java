package com.bytedance.ies.nle.editor_jni;

import java.math.BigInteger;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Pair;

/* loaded from: classes19.dex */
public class NLEEditorJniJNI {
    public static final native void ChangeBits_clearChange(long j, ChangeBits changeBits);

    public static final native boolean ChangeBits_hasChange__SWIG_0(long j, ChangeBits changeBits);

    public static final native boolean ChangeBits_hasChange__SWIG_1(long j, ChangeBits changeBits, int i);

    public static final native void ChangeBits_markChange(long j, ChangeBits changeBits, int i);

    public static final native String ChangeBits_toString(long j, ChangeBits changeBits);

    public static final native void ChangeBits_unmarkChange(long j, ChangeBits changeBits, int i);

    public static final native float EffectCamShadowData_angle_get(long j, EffectCamShadowData effectCamShadowData);

    public static final native void EffectCamShadowData_angle_set(long j, EffectCamShadowData effectCamShadowData, float f);

    public static final native float EffectCamShadowData_distance_get(long j, EffectCamShadowData effectCamShadowData);

    public static final native void EffectCamShadowData_distance_set(long j, EffectCamShadowData effectCamShadowData, float f);

    public static final native void INLEMonitor_change_ownership(INLEMonitor iNLEMonitor, long j, boolean z);

    public static final native void INLEMonitor_director_connect(INLEMonitor iNLEMonitor, long j, boolean z, boolean z2);

    public static final native void INLEMonitor_onEvent(long j, INLEMonitor iNLEMonitor, String str, int i, String str2, long j2);

    public static final native void INLEMonitor_onEventSwigExplicitINLEMonitor(long j, INLEMonitor iNLEMonitor, String str, int i, String str2, long j2);

    public static final native long NLEAIMatting_SWIGSmartPtrUpcast(long j);

    public static final native long NLEAIMatting_clone(long j, NLEAIMatting nLEAIMatting);

    public static final native long NLEAIMatting_dynamicCast(long j, NLENode nLENode);

    public static final native long NLEAIMatting_getSegment(long j, NLEAIMatting nLEAIMatting);

    public static final native void NLEAIMatting_setSegment(long j, NLEAIMatting nLEAIMatting, long j2, NLESegmentAIMatting nLESegmentAIMatting);

    public static final native String NLEAlgorithmResourceProtocol_EXTRA_PARAM_INCLUDE_BUILD_IN_RES();

    public static final native String NLEAlgorithmResourceProtocol_PARAM_BUSI_ID();

    public static final native String NLEAlgorithmResourceProtocol_PARAM_MODEL_NAME();

    public static final native String NLEAlgorithmResourceProtocol_PARAM_MODEL_NAME_MAP_STRING();

    public static final native String NLEAlgorithmResourceProtocol_PARAM_REQUIREMENTS();

    public static final native String NLEAlgorithmResourceProtocol_PLATFORM_STRING();

    public static final native long NLEAlgorithmResourceProtocol_SWIGSmartPtrUpcast(long j);

    public static final native HashMap NLEAlgorithmResourceProtocol_getParameters(long j, NLEAlgorithmResourceProtocol nLEAlgorithmResourceProtocol);

    public static final native String NLEAlgorithmResourceProtocol_getSourceFrom(long j, NLEAlgorithmResourceProtocol nLEAlgorithmResourceProtocol);

    public static final native boolean NLEAlgorithmResourceProtocol_isAlgorithmResource(String str);

    public static final native long NLEAudioEffectAdjustParamsInfo_SWIGSmartPtrUpcast(long j);

    public static final native long NLEAudioEffectAdjustParamsInfo_clone(long j, NLEAudioEffectAdjustParamsInfo nLEAudioEffectAdjustParamsInfo);

    public static final native long NLEAudioEffectAdjustParamsInfo_dynamicCast(long j, NLENode nLENode);

    public static final native int NLEAudioEffectAdjustParamsInfo_old_getParameterIndex(long j, NLEAudioEffectAdjustParamsInfo nLEAudioEffectAdjustParamsInfo);

    public static final native int NLEAudioEffectAdjustParamsInfo_old_getPortIndex(long j, NLEAudioEffectAdjustParamsInfo nLEAudioEffectAdjustParamsInfo);

    public static final native double NLEAudioEffectAdjustParamsInfo_old_getValue(long j, NLEAudioEffectAdjustParamsInfo nLEAudioEffectAdjustParamsInfo);

    public static final native boolean NLEAudioEffectAdjustParamsInfo_old_hasParameterIndex(long j, NLEAudioEffectAdjustParamsInfo nLEAudioEffectAdjustParamsInfo);

    public static final native boolean NLEAudioEffectAdjustParamsInfo_old_hasPortIndex(long j, NLEAudioEffectAdjustParamsInfo nLEAudioEffectAdjustParamsInfo);

    public static final native boolean NLEAudioEffectAdjustParamsInfo_old_hasValue(long j, NLEAudioEffectAdjustParamsInfo nLEAudioEffectAdjustParamsInfo);

    public static final native void NLEAudioEffectAdjustParamsInfo_old_setParameterIndex(long j, NLEAudioEffectAdjustParamsInfo nLEAudioEffectAdjustParamsInfo, int i);

    public static final native void NLEAudioEffectAdjustParamsInfo_old_setPortIndex(long j, NLEAudioEffectAdjustParamsInfo nLEAudioEffectAdjustParamsInfo, int i);

    public static final native void NLEAudioEffectAdjustParamsInfo_old_setValue(long j, NLEAudioEffectAdjustParamsInfo nLEAudioEffectAdjustParamsInfo, double d);

    public static final native String NLEAudioResourceNodeMusicID();

    public static final native String NLEAudioTrackTypeExtraKey();

    public static final native String NLEAudioTrackTypeToString(int i);

    public static final native long NLEAutoFillFrame_SWIGSmartPtrUpcast(long j);

    public static final native long NLEAutoFillFrame_clone(long j, NLEAutoFillFrame nLEAutoFillFrame);

    public static final native long NLEAutoFillFrame_dynamicCast(long j, NLENode nLENode);

    public static final native long NLEAutoFillFrame_getSegment(long j, NLEAutoFillFrame nLEAutoFillFrame);

    public static final native boolean NLEAutoFillFrame_old_getisTemplate(long j, NLEAutoFillFrame nLEAutoFillFrame);

    public static final native boolean NLEAutoFillFrame_old_hasisTemplate(long j, NLEAutoFillFrame nLEAutoFillFrame);

    public static final native void NLEAutoFillFrame_old_setisTemplate(long j, NLEAutoFillFrame nLEAutoFillFrame, boolean z);

    public static final native void NLEAutoFillFrame_setSegment(long j, NLEAutoFillFrame nLEAutoFillFrame, long j2, NLESegmentAutoFillFrame nLESegmentAutoFillFrame);

    public static final native String NLEBase64ResourceProtocol_KEY_BASE64();

    public static final native String NLEBase64ResourceProtocol_PLATFORM_STRING();

    public static final native long NLEBase64ResourceProtocol_SWIGSmartPtrUpcast(long j);

    public static final native HashMap NLEBase64ResourceProtocol_getParameters(long j, NLEBase64ResourceProtocol nLEBase64ResourceProtocol);

    public static final native String NLEBase64ResourceProtocol_getSourceFrom(long j, NLEBase64ResourceProtocol nLEBase64ResourceProtocol);

    public static final native boolean NLEBase64ResourceProtocol_isBase64Resource(String str);

    public static final native long NLEBeautyVimoResourceProtocol_NLEBeautyVimoResourceProtocolWithURS(String str);

    public static final native String NLEBeautyVimoResourceProtocol_PARAM_VIMO_ID();

    public static final native String NLEBeautyVimoResourceProtocol_PLATFORM_STRING();

    public static final native long NLEBeautyVimoResourceProtocol_SWIGSmartPtrUpcast(long j);

    public static final native HashMap NLEBeautyVimoResourceProtocol_getParameters(long j, NLEBeautyVimoResourceProtocol nLEBeautyVimoResourceProtocol);

    public static final native String NLEBeautyVimoResourceProtocol_getSourceFrom(long j, NLEBeautyVimoResourceProtocol nLEBeautyVimoResourceProtocol);

    public static final native boolean NLEBeautyVimoResourceProtocol_isBeautyVimoResource(String str);

    public static final native String NLEBeautyVimoResourceProtocol_vimoId_get(long j, NLEBeautyVimoResourceProtocol nLEBeautyVimoResourceProtocol);

    public static final native void NLEBeautyVimoResourceProtocol_vimoId_set(long j, NLEBeautyVimoResourceProtocol nLEBeautyVimoResourceProtocol, String str);

    public static final native void NLEBranchListener_change_ownership(NLEBranchListener nLEBranchListener, long j, boolean z);

    public static final native void NLEBranchListener_director_connect(NLEBranchListener nLEBranchListener, long j, boolean z, boolean z2);

    public static final native void NLEBranchListener_onChanged(long j, NLEBranchListener nLEBranchListener);

    public static final native void NLEBranch_addCommit(long j, NLEBranch nLEBranch, long j2, NLECommit nLECommit);

    public static final native void NLEBranch_clear(long j, NLEBranch nLEBranch);

    public static final native void NLEBranch_clearAfter(long j, NLEBranch nLEBranch, long j2, NLECommit nLECommit);

    public static final native void NLEBranch_clearBefore(long j, NLEBranch nLEBranch, long j2, NLECommit nLECommit);

    public static final native void NLEBranch_collectResources(long j, NLEBranch nLEBranch, ArrayList arrayList);

    public static final native long NLEBranch_commitWithUUID(long j, NLEBranch nLEBranch, String str);

    public static final native ArrayDeque NLEBranch_getCommits(long j, NLEBranch nLEBranch);

    public static final native long NLEBranch_getHead(long j, NLEBranch nLEBranch);

    public static final native long NLEBranch_getHeadNext(long j, NLEBranch nLEBranch);

    public static final native long NLEBranch_getHeadPrev(long j, NLEBranch nLEBranch);

    public static final native long NLEBranch_getNextHead(long j, NLEBranch nLEBranch, int i);

    public static final native long NLEBranch_getPrevHead(long j, NLEBranch nLEBranch, int i);

    public static final native long NLEBranch_goTo(long j, NLEBranch nLEBranch, String str);

    public static final native long NLEBranch_resetToNext__SWIG_0(long j, NLEBranch nLEBranch, int i);

    public static final native long NLEBranch_resetToNext__SWIG_1(long j, NLEBranch nLEBranch);

    public static final native long NLEBranch_resetToPrev__SWIG_0(long j, NLEBranch nLEBranch, int i);

    public static final native long NLEBranch_resetToPrev__SWIG_1(long j, NLEBranch nLEBranch);

    public static final native void NLEBranch_setListener(long j, NLEBranch nLEBranch, long j2, NLEBranchListener nLEBranchListener);

    public static final native void NLEBranch_setMaxCommitCount(long j, NLEBranch nLEBranch, int i);

    public static final native void NLEBranch_trim(long j, NLEBranch nLEBranch, long j2, long j3);

    public static final native boolean NLEBranch_trimRange(long j, NLEBranch nLEBranch, String str, String str2);

    public static final native long NLECaptionDuration_SWIGSmartPtrUpcast(long j);

    public static final native void NLECaptionDuration_addCaptionList(long j, NLECaptionDuration nLECaptionDuration, long j2, NLECaptionItem nLECaptionItem);

    public static final native void NLECaptionDuration_clearCaptionList(long j, NLECaptionDuration nLECaptionDuration);

    public static final native long NLECaptionDuration_clone(long j, NLECaptionDuration nLECaptionDuration);

    public static final native long NLECaptionDuration_dynamicCast(long j, NLENode nLENode);

    public static final native ArrayList NLECaptionDuration_getCaptionLists(long j, NLECaptionDuration nLECaptionDuration);

    public static final native long NLECaptionDuration_getMainCaption(long j, NLECaptionDuration nLECaptionDuration);

    public static final native boolean NLECaptionDuration_removeCaptionList(long j, NLECaptionDuration nLECaptionDuration, long j2, NLECaptionItem nLECaptionItem);

    public static final native void NLECaptionDuration_setMainCaption(long j, NLECaptionDuration nLECaptionDuration, long j2, NLECaptionItem nLECaptionItem);

    public static final native long NLECaptionItem_SWIGSmartPtrUpcast(long j);

    public static final native long NLECaptionItem_clone(long j, NLECaptionItem nLECaptionItem);

    public static final native long NLECaptionItem_dynamicCast(long j, NLENode nLENode);

    public static final native long NLECaptionItem_old_getEndTime(long j, NLECaptionItem nLECaptionItem);

    public static final native boolean NLECaptionItem_old_getIsKey(long j, NLECaptionItem nLECaptionItem);

    public static final native long NLECaptionItem_old_getStartTime(long j, NLECaptionItem nLECaptionItem);

    public static final native String NLECaptionItem_old_getText(long j, NLECaptionItem nLECaptionItem);

    public static final native boolean NLECaptionItem_old_hasEndTime(long j, NLECaptionItem nLECaptionItem);

    public static final native boolean NLECaptionItem_old_hasIsKey(long j, NLECaptionItem nLECaptionItem);

    public static final native boolean NLECaptionItem_old_hasStartTime(long j, NLECaptionItem nLECaptionItem);

    public static final native boolean NLECaptionItem_old_hasText(long j, NLECaptionItem nLECaptionItem);

    public static final native void NLECaptionItem_old_setEndTime(long j, NLECaptionItem nLECaptionItem, long j2);

    public static final native void NLECaptionItem_old_setIsKey(long j, NLECaptionItem nLECaptionItem, boolean z);

    public static final native void NLECaptionItem_old_setStartTime(long j, NLECaptionItem nLECaptionItem, long j2);

    public static final native void NLECaptionItem_old_setText(long j, NLECaptionItem nLECaptionItem, String str);

    public static final native long NLECaptionParam_SWIGSmartPtrUpcast(long j);

    public static final native long NLECaptionParam_clone(long j, NLECaptionParam nLECaptionParam);

    public static final native long NLECaptionParam_dynamicCast(long j, NLENode nLENode);

    public static final native int NLECaptionParam_old_getMaxLinesPerPage(long j, NLECaptionParam nLECaptionParam);

    public static final native int NLECaptionParam_old_getMaxUnitsPerLine(long j, NLECaptionParam nLECaptionParam);

    public static final native boolean NLECaptionParam_old_hasMaxLinesPerPage(long j, NLECaptionParam nLECaptionParam);

    public static final native boolean NLECaptionParam_old_hasMaxUnitsPerLine(long j, NLECaptionParam nLECaptionParam);

    public static final native void NLECaptionParam_old_setMaxLinesPerPage(long j, NLECaptionParam nLECaptionParam, int i);

    public static final native void NLECaptionParam_old_setMaxUnitsPerLine(long j, NLECaptionParam nLECaptionParam, int i);

    public static final native void NLEChangeListener_change_ownership(NLEChangeListener nLEChangeListener, long j, boolean z);

    public static final native void NLEChangeListener_director_connect(NLEChangeListener nLEChangeListener, long j, boolean z, boolean z2);

    public static final native void NLEChangeListener_onChanged(long j, NLEChangeListener nLEChangeListener);

    public static final native long NLECherEffect_SWIGSmartPtrUpcast(long j);

    public static final native long NLECherEffect_clone(long j, NLECherEffect nLECherEffect);

    public static final native long NLECherEffect_dynamicCast(long j, NLENode nLENode);

    public static final native long NLECherEffect_getSegment(long j, NLECherEffect nLECherEffect);

    public static final native void NLECherEffect_setSegment(long j, NLECherEffect nLECherEffect, long j2, NLESegmentCherEffect nLESegmentCherEffect);

    public static final native long NLEChromaChannel_SWIGSmartPtrUpcast(long j);

    public static final native long NLEChromaChannel_clone(long j, NLEChromaChannel nLEChromaChannel);

    public static final native long NLEChromaChannel_dynamicCast(long j, NLENode nLENode);

    public static final native long NLEChromaChannel_getSegment(long j, NLEChromaChannel nLEChromaChannel);

    public static final native void NLEChromaChannel_setSegment(long j, NLEChromaChannel nLEChromaChannel, long j2, NLESegmentChromaChannel nLESegmentChromaChannel);

    public static final native long NLECommit_SWIGSmartPtrUpcast(long j);

    public static final native long NLECommit_clone(long j, NLECommit nLECommit);

    public static final native long NLECommit_dynamicCast(long j, NLENode nLENode);

    public static final native long NLECommit_getModel(long j, NLECommit nLECommit);

    public static final native String NLECommit_old_getDescription(long j, NLECommit nLECommit);

    public static final native long NLECommit_old_getTimeStamp(long j, NLECommit nLECommit);

    public static final native long NLECommit_old_getVersion(long j, NLECommit nLECommit);

    public static final native boolean NLECommit_old_hasDescription(long j, NLECommit nLECommit);

    public static final native boolean NLECommit_old_hasTimeStamp(long j, NLECommit nLECommit);

    public static final native boolean NLECommit_old_hasVersion(long j, NLECommit nLECommit);

    public static final native void NLECommit_old_setDescription(long j, NLECommit nLECommit, String str);

    public static final native void NLECommit_old_setTimeStamp(long j, NLECommit nLECommit, long j2);

    public static final native void NLECommit_old_setVersion(long j, NLECommit nLECommit, long j2);

    public static final native void NLECommit_setModel(long j, NLECommit nLECommit, long j2, NLEModel nLEModel);

    public static final native long NLECurveActionBeam_SWIGSmartPtrUpcast(long j);

    public static final native long NLECurveActionBeam_clone(long j, NLECurveActionBeam nLECurveActionBeam);

    public static final native long NLECurveActionBeam_dynamicCast(long j, NLENode nLENode);

    public static final native long NLECurveActionBeam_old_getCycleTime(long j, NLECurveActionBeam nLECurveActionBeam);

    public static final native boolean NLECurveActionBeam_old_hasCycleTime(long j, NLECurveActionBeam nLECurveActionBeam);

    public static final native void NLECurveActionBeam_old_setCycleTime(long j, NLECurveActionBeam nLECurveActionBeam, long j2);

    public static final native long NLECurveSpeedCalculator_calculateCubePoint(float f, long j, NLEPoint nLEPoint, long j2, NLEPoint nLEPoint2, long j3, NLEPoint nLEPoint3, long j4, NLEPoint nLEPoint4);

    public static final native ArrayList NLECurveSpeedCalculator_generateBezierPathLookupTable(ArrayList arrayList);

    public static final native ArrayList NLECurveSpeedCalculator_generateThirdBezierPathPoints(ArrayList arrayList);

    public static final native double NLECurveSpeedCalculator_getAveCurveSpeedRatio(long j, NLECurveSpeedCalculator nLECurveSpeedCalculator);

    public static final native long NLECurveSpeedCalculator_getBezierPoint(long j, NLEPoint nLEPoint, long j2, NLEPoint nLEPoint2, long j3, long j4);

    public static final native double NLECurveSpeedCalculator_getSpeedRatioBySeqDelta(long j, NLECurveSpeedCalculator nLECurveSpeedCalculator, long j2, long j3);

    public static final native ArrayList NLECurveSpeedCalculator_recursiveCalculateCubePoint(ArrayList arrayList, float f);

    public static final native long NLECurveSpeedCalculator_segmentDelToSequenceDel(long j, NLECurveSpeedCalculator nLECurveSpeedCalculator, long j2, long j3);

    public static final native ArrayList NLECurveSpeedCalculator_segmentPToSequenceP(ArrayList arrayList);

    public static final native long NLECurveSpeedCalculator_sequenceDelToSegmentDel(long j, NLECurveSpeedCalculator nLECurveSpeedCalculator, long j2, long j3);

    public static final native void NLEEditorListener_change_ownership(NLEEditorListener nLEEditorListener, long j, boolean z);

    public static final native void NLEEditorListener_director_connect(NLEEditorListener nLEEditorListener, long j, boolean z, boolean z2);

    public static final native void NLEEditorListener_onChanged(long j, NLEEditorListener nLEEditorListener);

    public static final native void NLEEditor_addConsumer(long j, NLEEditor nLEEditor, long j2, NLEEditorListener nLEEditorListener);

    public static final native boolean NLEEditor_canRedo(long j, NLEEditor nLEEditor);

    public static final native boolean NLEEditor_canUndo(long j, NLEEditor nLEEditor);

    public static final native boolean NLEEditor_commit(long j, NLEEditor nLEEditor);

    public static final native boolean NLEEditor_done__SWIG_0(long j, NLEEditor nLEEditor, String str);

    public static final native boolean NLEEditor_done__SWIG_1(long j, NLEEditor nLEEditor);

    public static final native int NLEEditor_exportEditor(long j, NLEEditor nLEEditor, String str);

    public static final native ArrayList NLEEditor_getAllResources(long j, NLEEditor nLEEditor);

    public static final native long NLEEditor_getBranch(long j, NLEEditor nLEEditor);

    public static final native String NLEEditor_getGlobalExtra(long j, NLEEditor nLEEditor, String str);

    public static final native long NLEEditor_getModel(long j, NLEEditor nLEEditor);

    public static final native long NLEEditor_getStageModel(long j, NLEEditor nLEEditor);

    public static final native boolean NLEEditor_goTo(long j, NLEEditor nLEEditor, String str);

    public static final native boolean NLEEditor_hasChanged(long j, NLEEditor nLEEditor);

    public static final native int NLEEditor_importEditor(long j, NLEEditor nLEEditor, String str);

    public static final native boolean NLEEditor_redo__SWIG_0(long j, NLEEditor nLEEditor, int i);

    public static final native boolean NLEEditor_redo__SWIG_1(long j, NLEEditor nLEEditor);

    public static final native void NLEEditor_removeConsumer(long j, NLEEditor nLEEditor, long j2, NLEEditorListener nLEEditorListener);

    public static final native boolean NLEEditor_resetHead(long j, NLEEditor nLEEditor);

    public static final native int NLEEditor_restore(long j, NLEEditor nLEEditor, String str);

    public static final native void NLEEditor_setBranchListener(long j, NLEEditor nLEEditor, long j2, NLEBranchListener nLEBranchListener);

    public static final native void NLEEditor_setGlobalExtra(long j, NLEEditor nLEEditor, String str, String str2);

    public static final native void NLEEditor_setListener(long j, NLEEditor nLEEditor, long j2, NLEEditorListener nLEEditorListener);

    public static final native void NLEEditor_setMeasureOption(long j, NLEEditor nLEEditor, boolean z);

    public static final native void NLEEditor_setModel(long j, NLEEditor nLEEditor, long j2, NLEModel nLEModel);

    public static final native void NLEEditor_setSynchronizer(long j, NLEEditor nLEEditor, long j2, NLEResourceSynchronizer nLEResourceSynchronizer);

    public static final native String NLEEditor_store(long j, NLEEditor nLEEditor);

    public static final native String NLEEditor_storeWithoutLock(long j, NLEEditor nLEEditor);

    public static final native void NLEEditor_trim(long j, NLEEditor nLEEditor, long j2, long j3);

    public static final native boolean NLEEditor_trimRange(long j, NLEEditor nLEEditor, String str, String str2);

    public static final native boolean NLEEditor_undo__SWIG_0(long j, NLEEditor nLEEditor, int i);

    public static final native boolean NLEEditor_undo__SWIG_1(long j, NLEEditor nLEEditor);

    public static final native String NLEEverPhotoResourceProtocol_KEY_EXTENSION();

    public static final native String NLEEverPhotoResourceProtocol_KEY_MD5();

    public static final native String NLEEverPhotoResourceProtocol_KEY_SIZE();

    public static final native String NLEEverPhotoResourceProtocol_PLATFORM_STRING();

    public static final native long NLEEverPhotoResourceProtocol_SWIGSmartPtrUpcast(long j);

    public static final native HashMap NLEEverPhotoResourceProtocol_getParameters(long j, NLEEverPhotoResourceProtocol nLEEverPhotoResourceProtocol);

    public static final native String NLEEverPhotoResourceProtocol_getSourceFrom(long j, NLEEverPhotoResourceProtocol nLEEverPhotoResourceProtocol);

    public static final native boolean NLEEverPhotoResourceProtocol_isEverPhotoResource(String str);

    public static final native String NLEFilterName_getAI_MATTING();

    public static final native String NLEFilterName_getAUDIO_COMMON_FILTER();

    public static final native String NLEFilterName_getAUDIO_DSP_FILTER();

    public static final native String NLEFilterName_getAUDIO_EFFECT_ADJUST();

    public static final native String NLEFilterName_getAUDIO_FADE_FILTER();

    public static final native String NLEFilterName_getAUDIO_LOUDNESS_BALANCE_FILTER();

    public static final native String NLEFilterName_getAUDIO_MATRIX_FILTER();

    public static final native String NLEFilterName_getAUDIO_SAMI_FILTER();

    public static final native String NLEFilterName_getAUDIO_VOLUME_FILTER();

    public static final native String NLEFilterName_getBEAUTFY_FILTER();

    public static final native String NLEFilterName_getBEAUTY();

    public static final native String NLEFilterName_getBRIGHTNESS();

    public static final native String NLEFilterName_getCOLOR_CURVES();

    public static final native String NLEFilterName_getCOMMON();

    public static final native String NLEFilterName_getCONTRACT();

    public static final native String NLEFilterName_getEFFECT_STICKER();

    public static final native String NLEFilterName_getFADE();

    public static final native String NLEFilterName_getFIGURE_SLIM();

    public static final native String NLEFilterName_getFIGURE_STRETCH();

    public static final native String NLEFilterName_getFIGURE_ZOOM();

    public static final native String NLEFilterName_getHDR();

    public static final native String NLEFilterName_getHIGHLIGHT();

    public static final native String NLEFilterName_getHSL();

    public static final native String NLEFilterName_getLENS_HDR();

    public static final native String NLEFilterName_getLIGHT_SENSATION();

    public static final native String NLEFilterName_getLOG_COLOR_WHEELS();

    public static final native String NLEFilterName_getLUT();

    public static final native String NLEFilterName_getPARTICLE();

    public static final native String NLEFilterName_getPRIMARY_COLOR_WHEELS();

    public static final native String NLEFilterName_getRESHAPE();

    public static final native String NLEFilterName_getSATURATION();

    public static final native String NLEFilterName_getSHADOW();

    public static final native String NLEFilterName_getSHARPEN();

    public static final native String NLEFilterName_getTEMPERATURE();

    public static final native String NLEFilterName_getTONE();

    public static final native String NLEFilterName_getVIDEO_EFFECT();

    public static final native String NLEFilterName_getVIDEO_LENS_HDR();

    public static final native String NLEFilterName_getVIGNETTING();

    public static final native long NLEFilter_SWIGSmartPtrUpcast(long j);

    public static final native long NLEFilter_clone(long j, NLEFilter nLEFilter);

    public static final native long NLEFilter_dynamicCast(long j, NLENode nLENode);

    public static final native long NLEFilter_getSegment(long j, NLEFilter nLEFilter);

    public static final native void NLEFilter_setSegment(long j, NLEFilter nLEFilter, long j2, NLESegmentFilter nLESegmentFilter);

    public static final native boolean NLEGlobalABConfig_enableBrushSegment_get(long j, NLEGlobalABConfig nLEGlobalABConfig);

    public static final native void NLEGlobalABConfig_enableBrushSegment_set(long j, NLEGlobalABConfig nLEGlobalABConfig, boolean z);

    public static final native boolean NLEGlobalABConfig_enableFixComposerRenderCache_get(long j, NLEGlobalABConfig nLEGlobalABConfig);

    public static final native void NLEGlobalABConfig_enableFixComposerRenderCache_set(long j, NLEGlobalABConfig nLEGlobalABConfig, boolean z);

    public static final native boolean NLEGlobalABConfig_enableFixFilterRemoveFail_get(long j, NLEGlobalABConfig nLEGlobalABConfig);

    public static final native void NLEGlobalABConfig_enableFixFilterRemoveFail_set(long j, NLEGlobalABConfig nLEGlobalABConfig, boolean z);

    public static final native boolean NLEGlobalABConfig_enableFixMainTrackUpdate_get(long j, NLEGlobalABConfig nLEGlobalABConfig);

    public static final native void NLEGlobalABConfig_enableFixMainTrackUpdate_set(long j, NLEGlobalABConfig nLEGlobalABConfig, boolean z);

    public static final native boolean NLEGlobalABConfig_enableInfoStickerSegmentRiskyCode_get(long j, NLEGlobalABConfig nLEGlobalABConfig);

    public static final native void NLEGlobalABConfig_enableInfoStickerSegmentRiskyCode_set(long j, NLEGlobalABConfig nLEGlobalABConfig, boolean z);

    public static final native boolean NLEGlobalABConfig_enableLockStore_get(long j, NLEGlobalABConfig nLEGlobalABConfig);

    public static final native void NLEGlobalABConfig_enableLockStore_set(long j, NLEGlobalABConfig nLEGlobalABConfig, boolean z);

    public static final native boolean NLEGlobalABConfig_enableNLEMainFuncWithLock_get(long j, NLEGlobalABConfig nLEGlobalABConfig);

    public static final native void NLEGlobalABConfig_enableNLEMainFuncWithLock_set(long j, NLEGlobalABConfig nLEGlobalABConfig, boolean z);

    public static final native boolean NLEGlobalABConfig_enableNLEMessageAsyncCallback_get(long j, NLEGlobalABConfig nLEGlobalABConfig);

    public static final native void NLEGlobalABConfig_enableNLEMessageAsyncCallback_set(long j, NLEGlobalABConfig nLEGlobalABConfig, boolean z);

    public static final native boolean NLEGlobalABConfig_enableSceneCanvasDMTOpt_get(long j, NLEGlobalABConfig nLEGlobalABConfig);

    public static final native void NLEGlobalABConfig_enableSceneCanvasDMTOpt_set(long j, NLEGlobalABConfig nLEGlobalABConfig, boolean z);

    public static final native boolean NLEGlobalABConfig_enableSkipCompileByCheckHash_get(long j, NLEGlobalABConfig nLEGlobalABConfig);

    public static final native void NLEGlobalABConfig_enableSkipCompileByCheckHash_set(long j, NLEGlobalABConfig nLEGlobalABConfig, boolean z);

    public static final native boolean NLEGlobalABConfig_enableVeDirectlyConsumeNleModel_get(long j, NLEGlobalABConfig nLEGlobalABConfig);

    public static final native void NLEGlobalABConfig_enableVeDirectlyConsumeNleModel_set(long j, NLEGlobalABConfig nLEGlobalABConfig, boolean z);

    public static final native boolean NLEGlobalABConfig_fetchAB_bool(String str);

    public static final native float NLEGlobalABConfig_fetchAB_float(String str);

    public static final native long NLEGlobalABConfig_fetchAB_int64_t(String str);

    public static final native String NLEGlobalABConfig_fetchAB_string(String str);

    public static final native boolean NLEGlobalABConfig_fixNLEPlayerAnr_get(long j, NLEGlobalABConfig nLEGlobalABConfig);

    public static final native void NLEGlobalABConfig_fixNLEPlayerAnr_set(long j, NLEGlobalABConfig nLEGlobalABConfig, boolean z);

    public static final native long NLEGlobalABConfig_getInstance();

    public static final native long NLEGlobalABConfig_hotFunctionOpt_get(long j, NLEGlobalABConfig nLEGlobalABConfig);

    public static final native void NLEGlobalABConfig_hotFunctionOpt_set(long j, NLEGlobalABConfig nLEGlobalABConfig, long j2);

    public static final native long NLEGlobalABConfig_infoStickerSegmentPreloadType_get(long j, NLEGlobalABConfig nLEGlobalABConfig);

    public static final native void NLEGlobalABConfig_infoStickerSegmentPreloadType_set(long j, NLEGlobalABConfig nLEGlobalABConfig, long j2);

    public static final native boolean NLEGlobalABConfig_mAvoidStoppingWhenCanvasRatioChanges_get(long j, NLEGlobalABConfig nLEGlobalABConfig);

    public static final native void NLEGlobalABConfig_mAvoidStoppingWhenCanvasRatioChanges_set(long j, NLEGlobalABConfig nLEGlobalABConfig, boolean z);

    public static final native boolean NLEGlobalABConfig_newTextTemplateCanvasSizeFix_get(long j, NLEGlobalABConfig nLEGlobalABConfig);

    public static final native void NLEGlobalABConfig_newTextTemplateCanvasSizeFix_set(long j, NLEGlobalABConfig nLEGlobalABConfig, boolean z);

    public static final native String NLEImageFixedResourceIds_GetMuseId(String str);

    public static final native String NLEImageFixedResourceIds_kCurveText_get();

    public static final native String NLEImageFixedResourceIds_kEdit_get();

    public static final native String NLEImageFixedResourceIds_kHSL_get();

    public static final native String NLEImageFixedResourceIds_kMaskCircle_get();

    public static final native String NLEImageFixedResourceIds_kMaskHeart_get();

    public static final native String NLEImageFixedResourceIds_kMaskRect_get();

    public static final native String NLEImageFixedResourceIds_kMaskStar_get();

    public static final native String NLEImageFixedResourceIds_kMaskTriangle_get();

    public static final native String NLEImageFixedResourceIds_kSmartImageMatting_get();

    public static final native String NLEInstantMode_InstantStickerRemove_get();

    public static final native String NLEInstantMode_InstantStickerScale_get();

    public static final native String NLEInstantMode_InstantStickerTransform_get();

    public static final native String NLEInstantMode_Key_get();

    public static final native String NLEInstantMode_PivotalStickerUUID_get();

    public static final native String NLEKeyFrameTransientExtrakey_getChromaChannelIntensity();

    public static final native String NLEKeyFrameTransientExtrakey_getChromaChannelShadow();

    public static final native String NLEKeyFrameTransientExtrakey_getFilterIntensity();

    public static final native String NLEKeyFrameTransientExtrakey_getMaskCenterX();

    public static final native String NLEKeyFrameTransientExtrakey_getMaskCenterY();

    public static final native String NLEKeyFrameTransientExtrakey_getMaskHeight();

    public static final native String NLEKeyFrameTransientExtrakey_getMaskRotation();

    public static final native String NLEKeyFrameTransientExtrakey_getMaskRoundCorner();

    public static final native String NLEKeyFrameTransientExtrakey_getMaskWidth();

    public static final native String NLEKeyFrameTransientExtrakey_getMaskfeather();

    public static final native String NLEKeyFrameTransientExtrakey_getSlotAlpha();

    public static final native String NLEKeyFrameTransientExtrakey_getSlotRotation();

    public static final native String NLEKeyFrameTransientExtrakey_getSlotScale();

    public static final native String NLEKeyFrameTransientExtrakey_getSlotVolume();

    public static final native String NLEKeyFrameTransientExtrakey_getSlotX();

    public static final native String NLEKeyFrameTransientExtrakey_getSlotY();

    public static final native String NLEKeyFrameTransientExtrakey_getTextBackgroundColor();

    public static final native String NLEKeyFrameTransientExtrakey_getTextColor();

    public static final native String NLEKeyFrameTransientExtrakey_getTextOutlineColor();

    public static final native String NLEKeyFrameTransientExtrakey_getTextOutlineWidth();

    public static final native String NLEKeyFrameTransientExtrakey_getTextShadowColor();

    public static final native String NLEKeyFrameTransientExtrakey_getTextShadowOffsetX();

    public static final native String NLEKeyFrameTransientExtrakey_getTextShadowOffsetY();

    public static final native String NLEKeyFrameTransientExtrakey_getTextShadowSmoothing();

    public static final native long NLEKeyframeGraphValue_SWIGSmartPtrUpcast(long j);

    public static final native void NLEKeyframeGraphValue_addKeyframeGraphPoint(long j, NLEKeyframeGraphValue nLEKeyframeGraphValue, long j2, NLEPoint nLEPoint);

    public static final native void NLEKeyframeGraphValue_clearKeyframeGraphPoint(long j, NLEKeyframeGraphValue nLEKeyframeGraphValue);

    public static final native long NLEKeyframeGraphValue_clone(long j, NLEKeyframeGraphValue nLEKeyframeGraphValue);

    public static final native long NLEKeyframeGraphValue_dynamicCast(long j, NLENode nLENode);

    public static final native ArrayList NLEKeyframeGraphValue_getKeyframeGraphPoints(long j, NLEKeyframeGraphValue nLEKeyframeGraphValue);

    public static final native boolean NLEKeyframeGraphValue_removeKeyframeGraphPoint(long j, NLEKeyframeGraphValue nLEKeyframeGraphValue, long j2, NLEPoint nLEPoint);

    public static final native long NLELoggerListener_SWIGSmartPtrUpcast(long j);

    public static final native void NLELoggerListener_change_ownership(NLELoggerListener nLELoggerListener, long j, boolean z);

    public static final native void NLELoggerListener_director_connect(NLELoggerListener nLELoggerListener, long j, boolean z, boolean z2);

    public static final native void NLELoggerListener_onLog(long j, NLELoggerListener nLELoggerListener, int i, String str);

    public static final native void NLELogger_d(long j, NLELogger nLELogger, String str);

    public static final native void NLELogger_e(long j, NLELogger nLELogger, String str);

    public static final native void NLELogger_i(long j, NLELogger nLELogger, String str);

    public static final native long NLELogger_obtain();

    public static final native void NLELogger_setDelegate(long j, NLELogger nLELogger, long j2, NLELoggerFunc nLELoggerFunc);

    public static final native void NLELogger_setLogLevel(long j, NLELogger nLELogger, int i);

    public static final native void NLELogger_v(long j, NLELogger nLELogger, String str);

    public static final native void NLELogger_w(long j, NLELogger nLELogger, String str);

    public static final native void NLELogger_wtf(long j, NLELogger nLELogger, String str);

    public static final native String NLELokiResourceProtocol_EXTRA_PARAM_SAVE_PATH();

    public static final native long NLELokiResourceProtocol_NLELokiResourceProtocolWithURS(String str);

    public static final native String NLELokiResourceProtocol_PARAM_EFFECT_ID();

    public static final native String NLELokiResourceProtocol_PARAM_PANEL();

    public static final native String NLELokiResourceProtocol_PARAM_RESOURCE_ID();

    public static final native String NLELokiResourceProtocol_PLATFORM_STRING();

    public static final native long NLELokiResourceProtocol_SWIGSmartPtrUpcast(long j);

    public static final native String NLELokiResourceProtocol_effectId_get(long j, NLELokiResourceProtocol nLELokiResourceProtocol);

    public static final native void NLELokiResourceProtocol_effectId_set(long j, NLELokiResourceProtocol nLELokiResourceProtocol, String str);

    public static final native HashMap NLELokiResourceProtocol_getParameters(long j, NLELokiResourceProtocol nLELokiResourceProtocol);

    public static final native String NLELokiResourceProtocol_getSourceFrom(long j, NLELokiResourceProtocol nLELokiResourceProtocol);

    public static final native boolean NLELokiResourceProtocol_isLokiResource(String str);

    public static final native String NLELokiResourceProtocol_panel_get(long j, NLELokiResourceProtocol nLELokiResourceProtocol);

    public static final native void NLELokiResourceProtocol_panel_set(long j, NLELokiResourceProtocol nLELokiResourceProtocol, String str);

    public static final native String NLELokiResourceProtocol_resourceId_get(long j, NLELokiResourceProtocol nLELokiResourceProtocol);

    public static final native void NLELokiResourceProtocol_resourceId_set(long j, NLELokiResourceProtocol nLELokiResourceProtocol, String str);

    public static final native int NLELokiResourceProtocol_type_get(long j, NLELokiResourceProtocol nLELokiResourceProtocol);

    public static final native void NLELokiResourceProtocol_type_set(long j, NLELokiResourceProtocol nLELokiResourceProtocol, int i);

    public static final native long NLEMVExternalAlgorithmResult_SWIGSmartPtrUpcast(long j);

    public static final native long NLEMVExternalAlgorithmResult_clone(long j, NLEMVExternalAlgorithmResult nLEMVExternalAlgorithmResult);

    public static final native long NLEMVExternalAlgorithmResult_dynamicCast(long j, NLENode nLENode);

    public static final native long NLEMVExternalAlgorithmResult_getMask(long j, NLEMVExternalAlgorithmResult nLEMVExternalAlgorithmResult);

    public static final native long NLEMVExternalAlgorithmResult_getPhoto(long j, NLEMVExternalAlgorithmResult nLEMVExternalAlgorithmResult);

    public static final native String NLEMVExternalAlgorithmResult_old_getAlgorithmName(long j, NLEMVExternalAlgorithmResult nLEMVExternalAlgorithmResult);

    public static final native int NLEMVExternalAlgorithmResult_old_getResultInType(long j, NLEMVExternalAlgorithmResult nLEMVExternalAlgorithmResult);

    public static final native boolean NLEMVExternalAlgorithmResult_old_hasAlgorithmName(long j, NLEMVExternalAlgorithmResult nLEMVExternalAlgorithmResult);

    public static final native boolean NLEMVExternalAlgorithmResult_old_hasResultInType(long j, NLEMVExternalAlgorithmResult nLEMVExternalAlgorithmResult);

    public static final native void NLEMVExternalAlgorithmResult_old_setAlgorithmName(long j, NLEMVExternalAlgorithmResult nLEMVExternalAlgorithmResult, String str);

    public static final native void NLEMVExternalAlgorithmResult_old_setResultInType(long j, NLEMVExternalAlgorithmResult nLEMVExternalAlgorithmResult, int i);

    public static final native void NLEMVExternalAlgorithmResult_setMask(long j, NLEMVExternalAlgorithmResult nLEMVExternalAlgorithmResult, long j2, NLEResourceNode nLEResourceNode);

    public static final native void NLEMVExternalAlgorithmResult_setPhoto(long j, NLEMVExternalAlgorithmResult nLEMVExternalAlgorithmResult, long j2, NLEResourceNode nLEResourceNode);

    public static final native void NLEManifest_registerNLEModelClass();

    public static final native long NLEMask_SWIGSmartPtrUpcast(long j);

    public static final native long NLEMask_clone(long j, NLEMask nLEMask);

    public static final native long NLEMask_dynamicCast(long j, NLENode nLENode);

    public static final native long NLEMask_getSegment(long j, NLEMask nLEMask);

    public static final native void NLEMask_setSegment(long j, NLEMask nLEMask, long j2, NLESegmentMask nLESegmentMask);

    public static final native float NLEMatrix_relativeHeight_get(long j, NLEMatrix nLEMatrix);

    public static final native void NLEMatrix_relativeHeight_set(long j, NLEMatrix nLEMatrix, float f);

    public static final native float NLEMatrix_relativeWidth_get(long j, NLEMatrix nLEMatrix);

    public static final native void NLEMatrix_relativeWidth_set(long j, NLEMatrix nLEMatrix, float f);

    public static final native float NLEMatrix_rotation_get(long j, NLEMatrix nLEMatrix);

    public static final native void NLEMatrix_rotation_set(long j, NLEMatrix nLEMatrix, float f);

    public static final native long NLEMatrix_startTime_get(long j, NLEMatrix nLEMatrix);

    public static final native void NLEMatrix_startTime_set(long j, NLEMatrix nLEMatrix, long j2);

    public static final native String NLEMatrix_toString(long j, NLEMatrix nLEMatrix);

    public static final native float NLEMatrix_transformX_get(long j, NLEMatrix nLEMatrix);

    public static final native void NLEMatrix_transformX_set(long j, NLEMatrix nLEMatrix, float f);

    public static final native float NLEMatrix_transformY_get(long j, NLEMatrix nLEMatrix);

    public static final native void NLEMatrix_transformY_set(long j, NLEMatrix nLEMatrix, float f);

    public static final native int NLEMatrix_transformZ_get(long j, NLEMatrix nLEMatrix);

    public static final native void NLEMatrix_transformZ_set(long j, NLEMatrix nLEMatrix, int i);

    public static final native void NLEMeasure_performMeasure(long j, NLETimeSpaceNode nLETimeSpaceNode);

    public static final native String NLEMediaResourceProtocol_EXTRA_AUTO_UNZIP_get();

    public static final native String NLEMediaResourceProtocol_EXTRA_EXTRA_INFO_get();

    public static final native String NLEMediaResourceProtocol_EXTRA_FILE_URL_get();

    public static final native String NLEMediaResourceProtocol_EXTRA_MD5_get();

    public static final native String NLEMediaResourceProtocol_EXTRA_MEDIA_EXTENSION_get();

    public static final native String NLEMediaResourceProtocol_EXTRA_PARAM_CACHE_DIR_get();

    public static final native String NLEMediaResourceProtocol_EXTRA_PARAM_CHANNEL_ID_get();

    public static final native String NLEMediaResourceProtocol_EXTRA_PARAM_DELETE_LOCAL_RES_RECORD_get();

    public static final native String NLEMediaResourceProtocol_EXTRA_PARAM_DELETE_LOCAL_RES_get();

    public static final native String NLEMediaResourceProtocol_EXTRA_PARAM_DELETE_REMOTE_RES_get();

    public static final native String NLEMediaResourceProtocol_EXTRA_PARAM_MEDIA_ITEM_get();

    public static final native String NLEMediaResourceProtocol_EXTRA_PARAM_SOURCE_PATH_get();

    public static final native String NLEMediaResourceProtocol_KEY_MEDIA_ID_get();

    public static final native String NLEMediaResourceProtocol_KEY_STORE_ID_get();

    public static final native String NLEMediaResourceProtocol_PLATFORM_STRING_get();

    public static final native long NLEMediaResourceProtocol_SWIGSmartPtrUpcast(long j);

    public static final native HashMap NLEMediaResourceProtocol_getParameters(long j, NLEMediaResourceProtocol nLEMediaResourceProtocol);

    public static final native String NLEMediaResourceProtocol_getSourceFrom(long j, NLEMediaResourceProtocol nLEMediaResourceProtocol);

    public static final native boolean NLEMediaResourceProtocol_isMediaResource(String str);

    public static final native long NLEModel_SWIGSmartPtrUpcast(long j);

    public static final native void NLEModel_addTrack(long j, NLEModel nLEModel, long j2, NLETrack nLETrack);

    public static final native void NLEModel_adjustEffectSlotBelow(long j, NLEModel nLEModel, long j2, NLETrackSlot nLETrackSlot);

    public static final native int NLEModel_applyPatch(long j, NLEModel nLEModel, long j2, NLEModel nLEModel2);

    public static final native void NLEModel_clearTrack(long j, NLEModel nLEModel);

    public static final native long NLEModel_clone(long j, NLEModel nLEModel);

    public static final native void NLEModel_copyValueNotMappedToStage(long j, NLEModel nLEModel);

    public static final native long NLEModel_dynamicCast(long j, NLENode nLENode);

    public static final native long NLEModel_findTrackByExtra(long j, NLEModel nLEModel, String str, String str2);

    public static final native long NLEModel_fromNLEJson(String str);

    public static final native ArrayList NLEModel_getAllResources(long j, NLEModel nLEModel);

    public static final native long NLEModel_getCover(long j, NLEModel nLEModel);

    public static final native long NLEModel_getDuration(long j, NLEModel nLEModel);

    public static final native int NLEModel_getEffectLayerMax(long j, NLEModel nLEModel);

    public static final native long NLEModel_getFirstMainTrack(long j, NLEModel nLEModel);

    public static final native long NLEModel_getFirstTrackWithType(long j, NLEModel nLEModel, int i);

    public static final native int NLEModel_getLayerMax(long j, NLEModel nLEModel);

    public static final native long NLEModel_getMainTrack__SWIG_0(long j, NLEModel nLEModel, boolean z);

    public static final native long NLEModel_getMainTrack__SWIG_1(long j, NLEModel nLEModel);

    public static final native long NLEModel_getMaxTargetEndExcludeDisabledNode(long j, NLEModel nLEModel, boolean z);

    public static final native long NLEModel_getMaxTargetEnd__SWIG_0(long j, NLEModel nLEModel, ArrayList arrayList);

    public static final native long NLEModel_getMaxTargetEnd__SWIG_1(long j, NLEModel nLEModel);

    public static final native long NLEModel_getMeasuredEndTime(long j, NLEModel nLEModel);

    public static final native long NLEModel_getMinTargetStart(long j, NLEModel nLEModel);

    public static final native long NLEModel_getRawNLEMatrix(long j, NLEModel nLEModel, long j2, NLETimeSpaceNode nLETimeSpaceNode);

    public static final native long NLEModel_getRenderSetting(long j, NLEModel nLEModel);

    public static final native ArrayList NLEModel_getSortedTracks(long j, NLEModel nLEModel);

    public static final native ArrayList NLEModel_getSortedTracksWithNoNoneTrack(long j, NLEModel nLEModel);

    public static final native long NLEModel_getTrackBySlot(long j, NLEModel nLEModel, long j2, NLETrackSlot nLETrackSlot);

    public static final native long NLEModel_getTrackByUUID(long j, NLEModel nLEModel, String str);

    public static final native ArrayList NLEModel_getTracks(long j, NLEModel nLEModel);

    public static final native ArrayList NLEModel_getTracksWithTypes(long j, NLEModel nLEModel, ArrayList arrayList);

    public static final native int NLEModel_nleImageOnceRenderBehavior_get(long j, NLEModel nLEModel);

    public static final native void NLEModel_nleImageOnceRenderBehavior_set(long j, NLEModel nLEModel, int i);

    public static final native String NLEModel_old_getAlignMode(long j, NLEModel nLEModel);

    public static final native float NLEModel_old_getCanvasRatio(long j, NLEModel nLEModel);

    public static final native int NLEModel_old_getModelScene(long j, NLEModel nLEModel);

    public static final native int NLEModel_old_getSequenceDurationType(long j, NLEModel nLEModel);

    public static final native long NLEModel_old_getStartTime(long j, NLEModel nLEModel);

    public static final native long NLEModel_old_getThousandFps(long j, NLEModel nLEModel);

    public static final native boolean NLEModel_old_hasAlignMode(long j, NLEModel nLEModel);

    public static final native boolean NLEModel_old_hasCanvasRatio(long j, NLEModel nLEModel);

    public static final native boolean NLEModel_old_hasModelScene(long j, NLEModel nLEModel);

    public static final native boolean NLEModel_old_hasSequenceDurationType(long j, NLEModel nLEModel);

    public static final native boolean NLEModel_old_hasThousandFps(long j, NLEModel nLEModel);

    public static final native void NLEModel_old_setAlignMode(long j, NLEModel nLEModel, String str);

    public static final native void NLEModel_old_setCanvasRatio(long j, NLEModel nLEModel, float f);

    public static final native void NLEModel_old_setModelScene(long j, NLEModel nLEModel, int i);

    public static final native void NLEModel_old_setSequenceDurationType(long j, NLEModel nLEModel, int i);

    public static final native void NLEModel_old_setThousandFps(long j, NLEModel nLEModel, long j2);

    public static final native boolean NLEModel_removeTrack(long j, NLEModel nLEModel, long j2, NLETrack nLETrack);

    public static final native void NLEModel_setCover(long j, NLEModel nLEModel, long j2, NLEVideoFrameModel nLEVideoFrameModel);

    public static final native void NLEModel_setRenderSetting(long j, NLEModel nLEModel, long j2, NLERenderSetting nLERenderSetting);

    public static final native void NLEModel_setRewind(long j, NLEModel nLEModel, boolean z, ArrayList arrayList);

    public static final native String NLEModel_toNLEJson(long j, NLEModel nLEModel);

    public static final native int NLEModel_unapplyPatch(long j, NLEModel nLEModel, long j2, NLEModel nLEModel2);

    public static final native void NLEModel_updateRelativeSizeWhileGlobalCanvasChanged(long j, NLEModel nLEModel, float f, float f2);

    public static final native long NLEMonitorParamBuilder_appendParam(long j, NLEMonitorParamBuilder nLEMonitorParamBuilder, String str, String str2);

    public static final native String NLEMonitorParamBuilder_buildParamString(long j, NLEMonitorParamBuilder nLEMonitorParamBuilder);

    public static final native String NLEMonitor_KEY_NLEIMAGE_MEDIA_CONVERT_get();

    public static final native String NLEMonitor_KEY_NLE_EDITOR_RESTORE_get();

    public static final native String NLEMonitor_KEY_NLE_EDITOR_STORE_get();

    public static final native String NLEMonitor_KEY_NLE_MEDIA_CONVERT_get();

    public static final native String NLEMonitor_KEY_NLE_MEDIA_PLAY_FPS_get();

    public static final native String NLEMonitor_KEY_NLE_MEDIA_PLAY_get();

    public static final native String NLEMonitor_PARAM_ERROR_CODE_get();

    public static final native String NLEMonitor_PARAM_ERROR_MSG_get();

    public static final native String NLEMonitor_PARAM_NLE_JSON_SIZE_get();

    public static final native String NLEMonitor_PARAM_VE_API_get();

    public static final native long NLEMonitor_obtain();

    public static final native void NLEMonitor_onEvent__SWIG_0(long j, NLEMonitor nLEMonitor, String str, int i, String str2, long j2);

    public static final native void NLEMonitor_onEvent__SWIG_1(long j, NLEMonitor nLEMonitor, String str, int i, String str2);

    public static final native void NLEMonitor_setListener(long j, NLEMonitor nLEMonitor, long j2, INLEMonitor iNLEMonitor);

    public static final native String NLEMusicResourceProtocol_KEY_CLIP_ID();

    public static final native String NLEMusicResourceProtocol_PLATFORM_STRING();

    public static final native long NLEMusicResourceProtocol_SWIGSmartPtrUpcast(long j);

    public static final native HashMap NLEMusicResourceProtocol_getParameters(long j, NLEMusicResourceProtocol nLEMusicResourceProtocol);

    public static final native String NLEMusicResourceProtocol_getSourceFrom(long j, NLEMusicResourceProtocol nLEMusicResourceProtocol);

    public static final native boolean NLEMusicResourceProtocol_isMusicResource(String str);

    public static final native int NLENewEffectProtocolUtil_convertAmazingToNLETrackSlot(String str, long j, NLETrackSlot nLETrackSlot, int i);

    public static final native int NLENewEffectProtocolUtil_convertPrefabToNLETrackSlot(int i, int i2, int i3, String str, long j, NLETrackSlot nLETrackSlot, String str2, boolean z, String str3, String str4);

    public static final native int NLENewEffectProtocolUtil_updateSegmentPackageInfo(String str, long j, NLEModel nLEModel);

    public static final native int NLENewTextTemplateUtil_convertEmphasisParamJsonToNLETextEmphasis(long j, long j2, NLETextEmphasisParam nLETextEmphasisParam);

    public static final native int NLENewTextTemplateUtil_convertTemplateJsonToNLETrackSlot(String str, long j, NLETrackSlot nLETrackSlot);

    public static final native long NLENodeGroup_SWIGSmartPtrUpcast(long j);

    public static final native void NLENodeGroup_addObject(long j, NLENodeGroup nLENodeGroup, long j2, NLENode nLENode);

    public static final native boolean NLENodeGroup_addToWorking(long j, NLENodeGroup nLENodeGroup, long j2, NLENode nLENode);

    public static final native long NLENodeGroup_clone(long j, NLENodeGroup nLENodeGroup);

    public static final native long NLENodeGroup_dynamicCast(long j, NLENode nLENode);

    public static final native boolean NLENodeGroup_removeObject(long j, NLENodeGroup nLENodeGroup, long j2, NLENode nLENode);

    public static final native void NLENode_addFeature(long j, NLENode nLENode, String str);

    public static final native void NLENode_addListener(long j, NLENode nLENode, long j2, NLEChangeListener nLEChangeListener);

    public static final native long NLENode_addToStage(long j, NLENode nLENode, long j2);

    public static final native boolean NLENode_addToWorking(long j, NLENode nLENode, long j2, NLENode nLENode2);

    public static final native void NLENode_checkFeatureList(long j, NLENode nLENode, String str);

    public static final native void NLENode_clearExtra(long j, NLENode nLENode);

    public static final native void NLENode_clearExtraRecursively(long j, NLENode nLENode, ArrayList arrayList);

    public static final native void NLENode_clearListener(long j, NLENode nLENode);

    public static final native void NLENode_clearTransientExtra(long j, NLENode nLENode);

    public static final native void NLENode_clearUnnecessaryExtraRecursively(long j, NLENode nLENode, ArrayList arrayList);

    public static final native void NLENode_clearWorkingDirty(long j, NLENode nLENode);

    public static final native long NLENode_clone(long j, NLENode nLENode);

    public static final native void NLENode_cloneToNode(long j, NLENode nLENode, long j2, NLENode nLENode2, boolean z);

    public static final native void NLENode_collectResources(long j, NLENode nLENode, ArrayList arrayList);

    public static final native void NLENode_copyValueNotMappedToStage(long j, NLENode nLENode);

    public static final native long NLENode_deepCloneWithUUID(long j, NLENode nLENode, String str);

    public static final native long NLENode_deepClone__SWIG_0(long j, NLENode nLENode);

    public static final native long NLENode_deepClone__SWIG_1(long j, NLENode nLENode, boolean z);

    public static final native boolean NLENode_enableNLEUseProperty(long j, NLENode nLENode);

    public static final native boolean NLENode_equals(long j, NLENode nLENode, long j2, NLENode nLENode2);

    public static final native ArrayList NLENode_getAllHasExtraKeyNode(long j, NLENode nLENode, String str);

    public static final native int NLENode_getClassType(long j, NLENode nLENode);

    public static final native int NLENode_getEnumProperty(long j, NLENode nLENode, String str);

    public static final native String NLENode_getExtra(long j, NLENode nLENode, String str);

    public static final native ArrayList NLENode_getExtraKeys(long j, NLENode nLENode);

    public static final native long NLENode_getId(long j, NLENode nLENode);

    public static final native BigInteger NLENode_getPropertyBigInt(long j, NLENode nLENode, String str);

    public static final native boolean NLENode_getPropertyBoolean(long j, NLENode nLENode, String str);

    public static final native double NLENode_getPropertyDouble(long j, NLENode nLENode, String str);

    public static final native float NLENode_getPropertyFloat(long j, NLENode nLENode, String str);

    public static final native int NLENode_getPropertyInt(long j, NLENode nLENode, String str);

    public static final native long NLENode_getPropertyLong(long j, NLENode nLENode, String str);

    public static final native String NLENode_getPropertyString(long j, NLENode nLENode, String str);

    public static final native long NLENode_getPropertyUInt(long j, NLENode nLENode, String str);

    public static final native ArrayList NLENode_getPropertyVecDouble(long j, NLENode nLENode, String str);

    public static final native ArrayList NLENode_getPropertyVecFloat(long j, NLENode nLENode, String str);

    public static final native ArrayList NLENode_getPropertyVecInt(long j, NLENode nLENode, String str);

    public static final native ArrayList NLENode_getPropertyVecStr(long j, NLENode nLENode, String str);

    public static final native ArrayList NLENode_getPropertyVecUInt32(long j, NLENode nLENode, String str);

    public static final native long NLENode_getStage(long j, NLENode nLENode);

    public static final native String NLENode_getStringId(long j, NLENode nLENode);

    public static final native String NLENode_getTransientExtra(long j, NLENode nLENode, String str);

    public static final native long NLENode_getWorkingDirty(long j, NLENode nLENode);

    public static final native boolean NLENode_hasExtra(long j, NLENode nLENode, String str);

    public static final native boolean NLENode_hasProperty(long j, NLENode nLENode, String str);

    public static final native boolean NLENode_hasTransientExtra(long j, NLENode nLENode, String str);

    public static final native String NLENode_hash(long j, NLENode nLENode);

    public static final native boolean NLENode_isWorkingDirty(long j, NLENode nLENode);

    public static final native boolean NLENode_old_getEnable(long j, NLENode nLENode);

    public static final native String NLENode_old_getName(long j, NLENode nLENode);

    public static final native String NLENode_old_getUUID(long j, NLENode nLENode);

    public static final native boolean NLENode_old_hasEnable(long j, NLENode nLENode);

    public static final native boolean NLENode_old_hasName(long j, NLENode nLENode);

    public static final native boolean NLENode_old_hasUUID(long j, NLENode nLENode);

    public static final native void NLENode_old_setEnable(long j, NLENode nLENode, boolean z);

    public static final native void NLENode_old_setName(long j, NLENode nLENode, String str);

    public static final native void NLENode_removeExtraWithKey(long j, NLENode nLENode, String str);

    public static final native void NLENode_removeTransientExtraWithKey(long j, NLENode nLENode, String str);

    public static final native boolean NLENode_setEnumProperty(long j, NLENode nLENode, String str, int i);

    public static final native void NLENode_setExtra(long j, NLENode nLENode, String str, String str2);

    public static final native boolean NLENode_setPropertyBigInt(long j, NLENode nLENode, String str, BigInteger bigInteger);

    public static final native boolean NLENode_setPropertyBoolean(long j, NLENode nLENode, String str, boolean z);

    public static final native boolean NLENode_setPropertyDouble(long j, NLENode nLENode, String str, double d);

    public static final native boolean NLENode_setPropertyFloat(long j, NLENode nLENode, String str, float f);

    public static final native boolean NLENode_setPropertyInt(long j, NLENode nLENode, String str, int i);

    public static final native boolean NLENode_setPropertyLong(long j, NLENode nLENode, String str, long j2);

    public static final native boolean NLENode_setPropertyString(long j, NLENode nLENode, String str, String str2);

    public static final native boolean NLENode_setPropertyUInt(long j, NLENode nLENode, String str, long j2);

    public static final native boolean NLENode_setPropertyVecDouble(long j, NLENode nLENode, String str, ArrayList arrayList);

    public static final native boolean NLENode_setPropertyVecFloat(long j, NLENode nLENode, String str, ArrayList arrayList);

    public static final native boolean NLENode_setPropertyVecInt(long j, NLENode nLENode, String str, ArrayList arrayList);

    public static final native boolean NLENode_setPropertyVecStr(long j, NLENode nLENode, String str, ArrayList arrayList);

    public static final native boolean NLENode_setPropertyVecUInt32(long j, NLENode nLENode, String str, ArrayList arrayList);

    public static final native void NLENode_setTransientExtra(long j, NLENode nLENode, String str, String str2);

    public static final native void NLENode_testSetEnableNLEModelOptimize(boolean z);

    public static final native String NLENode_toJsonString(long j, NLENode nLENode);

    public static final native String NLENode_toString(long j, NLENode nLENode);

    public static final native void NLENode_traverseAddListener(long j, NLENode nLENode, long j2, NLEChangeListener nLEChangeListener);

    public static final native boolean NLENode_unorderEquals__SWIG_0(long j, NLENode nLENode, long j2, NLENode nLENode2, boolean z);

    public static final native boolean NLENode_unorderEquals__SWIG_1(long j, NLENode nLENode, long j2, NLENode nLENode2);

    public static final native long NLENoiseReduction_SWIGSmartPtrUpcast(long j);

    public static final native long NLENoiseReduction_clone(long j, NLENoiseReduction nLENoiseReduction);

    public static final native long NLENoiseReduction_dynamicCast(long j, NLENode nLENode);

    public static final native long NLEPoint_SWIGSmartPtrUpcast(long j);

    public static final native long NLEPoint_clone(long j, NLEPoint nLEPoint);

    public static final native long NLEPoint_dynamicCast(long j, NLENode nLENode);

    public static final native float NLEPoint_old_getX(long j, NLEPoint nLEPoint);

    public static final native float NLEPoint_old_getY(long j, NLEPoint nLEPoint);

    public static final native boolean NLEPoint_old_hasX(long j, NLEPoint nLEPoint);

    public static final native boolean NLEPoint_old_hasY(long j, NLEPoint nLEPoint);

    public static final native void NLEPoint_old_setX(long j, NLEPoint nLEPoint, float f);

    public static final native void NLEPoint_old_setY(long j, NLEPoint nLEPoint, float f);

    public static final native long NLEPreMvp_SWIGSmartPtrUpcast(long j);

    public static final native long NLEPreMvp_clone(long j, NLEPreMvp nLEPreMvp);

    public static final native long NLEPreMvp_dynamicCast(long j, NLENode nLENode);

    public static final native long NLEPreMvp_getSegment(long j, NLEPreMvp nLEPreMvp);

    public static final native void NLEPreMvp_setSegment(long j, NLEPreMvp nLEPreMvp, long j2, NLESegmentPreMvp nLESegmentPreMvp);

    public static final native long NLEPreprocessResource_SWIGSmartPtrUpcast(long j);

    public static final native long NLEPreprocessResource_clone(long j, NLEPreprocessResource nLEPreprocessResource);

    public static final native long NLEPreprocessResource_dynamicCast(long j, NLENode nLENode);

    public static final native long NLEPreprocessResource_getResource(long j, NLEPreprocessResource nLEPreprocessResource);

    public static final native String NLEPreprocessResource_old_getKeyID(long j, NLEPreprocessResource nLEPreprocessResource);

    public static final native String NLEPreprocessResource_old_getStringValue(long j, NLEPreprocessResource nLEPreprocessResource);

    public static final native boolean NLEPreprocessResource_old_hasKeyID(long j, NLEPreprocessResource nLEPreprocessResource);

    public static final native boolean NLEPreprocessResource_old_hasStringValue(long j, NLEPreprocessResource nLEPreprocessResource);

    public static final native void NLEPreprocessResource_old_setKeyID(long j, NLEPreprocessResource nLEPreprocessResource, String str);

    public static final native void NLEPreprocessResource_old_setStringValue(long j, NLEPreprocessResource nLEPreprocessResource, String str);

    public static final native void NLEPreprocessResource_setResource(long j, NLEPreprocessResource nLEPreprocessResource, long j2, NLEResourceNode nLEResourceNode);

    public static final native long NLERadiusCornerBorderFilter_SWIGSmartPtrUpcast(long j);

    public static final native long NLERadiusCornerBorderFilter_clone(long j, NLERadiusCornerBorderFilter nLERadiusCornerBorderFilter);

    public static final native long NLERadiusCornerBorderFilter_dynamicCast(long j, NLENode nLENode);

    public static final native long NLERadiusCornerBorderFilter_getBorderColor(long j, NLERadiusCornerBorderFilter nLERadiusCornerBorderFilter);

    public static final native float NLERadiusCornerBorderFilter_getBorderWidth(long j, NLERadiusCornerBorderFilter nLERadiusCornerBorderFilter);

    public static final native long NLERadiusCornerBorderFilter_getCornerColor(long j, NLERadiusCornerBorderFilter nLERadiusCornerBorderFilter);

    public static final native float NLERadiusCornerBorderFilter_getCornerRadius(long j, NLERadiusCornerBorderFilter nLERadiusCornerBorderFilter);

    public static final native float NLERadiusCornerBorderFilter_getFeather(long j, NLERadiusCornerBorderFilter nLERadiusCornerBorderFilter);

    public static final native boolean NLERadiusCornerBorderFilter_hasBorderColor(long j, NLERadiusCornerBorderFilter nLERadiusCornerBorderFilter);

    public static final native boolean NLERadiusCornerBorderFilter_hasBorderWidth(long j, NLERadiusCornerBorderFilter nLERadiusCornerBorderFilter);

    public static final native boolean NLERadiusCornerBorderFilter_hasCornerColor(long j, NLERadiusCornerBorderFilter nLERadiusCornerBorderFilter);

    public static final native boolean NLERadiusCornerBorderFilter_hasCornerRadius(long j, NLERadiusCornerBorderFilter nLERadiusCornerBorderFilter);

    public static final native boolean NLERadiusCornerBorderFilter_hasFeather(long j, NLERadiusCornerBorderFilter nLERadiusCornerBorderFilter);

    public static final native void NLERadiusCornerBorderFilter_setBorderColor(long j, NLERadiusCornerBorderFilter nLERadiusCornerBorderFilter, long j2);

    public static final native void NLERadiusCornerBorderFilter_setBorderWidth(long j, NLERadiusCornerBorderFilter nLERadiusCornerBorderFilter, float f);

    public static final native void NLERadiusCornerBorderFilter_setCornerColor(long j, NLERadiusCornerBorderFilter nLERadiusCornerBorderFilter, long j2);

    public static final native void NLERadiusCornerBorderFilter_setCornerRadius(long j, NLERadiusCornerBorderFilter nLERadiusCornerBorderFilter, float f);

    public static final native void NLERadiusCornerBorderFilter_setFeather(long j, NLERadiusCornerBorderFilter nLERadiusCornerBorderFilter, float f);

    public static final native long NLERefactoredComposerFilter_SWIGSmartPtrUpcast(long j);

    public static final native long NLERefactoredComposerFilter_clone(long j, NLERefactoredComposerFilter nLERefactoredComposerFilter);

    public static final native long NLERefactoredComposerFilter_dynamicCast(long j, NLENode nLENode);

    public static final native long NLERefactoredComposerFilter_getSegment(long j, NLERefactoredComposerFilter nLERefactoredComposerFilter);

    public static final native void NLERefactoredComposerFilter_setSegment(long j, NLERefactoredComposerFilter nLERefactoredComposerFilter, long j2, NLERefactoredComposerSegment nLERefactoredComposerSegment);

    public static final native long NLERefactoredComposerSegmentItem_SWIGSmartPtrUpcast(long j);

    public static final native void NLERefactoredComposerSegmentItem_addAttributeList(long j, NLERefactoredComposerSegmentItem nLERefactoredComposerSegmentItem, long j2, NLEStringFloatPair nLEStringFloatPair);

    public static final native void NLERefactoredComposerSegmentItem_addRenderCacheList(long j, NLERefactoredComposerSegmentItem nLERefactoredComposerSegmentItem, long j2, NLEStringStringPair nLEStringStringPair);

    public static final native void NLERefactoredComposerSegmentItem_clearAttributeList(long j, NLERefactoredComposerSegmentItem nLERefactoredComposerSegmentItem);

    public static final native void NLERefactoredComposerSegmentItem_clearRenderCacheList(long j, NLERefactoredComposerSegmentItem nLERefactoredComposerSegmentItem);

    public static final native long NLERefactoredComposerSegmentItem_clone(long j, NLERefactoredComposerSegmentItem nLERefactoredComposerSegmentItem);

    public static final native long NLERefactoredComposerSegmentItem_dynamicCast(long j, NLENode nLENode);

    public static final native ArrayList NLERefactoredComposerSegmentItem_getAttributeLists(long j, NLERefactoredComposerSegmentItem nLERefactoredComposerSegmentItem);

    public static final native ArrayList NLERefactoredComposerSegmentItem_getRenderCacheLists(long j, NLERefactoredComposerSegmentItem nLERefactoredComposerSegmentItem);

    public static final native long NLERefactoredComposerSegmentItem_getResource(long j, NLERefactoredComposerSegmentItem nLERefactoredComposerSegmentItem);

    public static final native long NLERefactoredComposerSegmentItem_old_getEndTime(long j, NLERefactoredComposerSegmentItem nLERefactoredComposerSegmentItem);

    public static final native boolean NLERefactoredComposerSegmentItem_old_getIsVisible(long j, NLERefactoredComposerSegmentItem nLERefactoredComposerSegmentItem);

    public static final native long NLERefactoredComposerSegmentItem_old_getStartTime(long j, NLERefactoredComposerSegmentItem nLERefactoredComposerSegmentItem);

    public static final native boolean NLERefactoredComposerSegmentItem_old_hasEndTime(long j, NLERefactoredComposerSegmentItem nLERefactoredComposerSegmentItem);

    public static final native boolean NLERefactoredComposerSegmentItem_old_hasIsVisible(long j, NLERefactoredComposerSegmentItem nLERefactoredComposerSegmentItem);

    public static final native boolean NLERefactoredComposerSegmentItem_old_hasStartTime(long j, NLERefactoredComposerSegmentItem nLERefactoredComposerSegmentItem);

    public static final native void NLERefactoredComposerSegmentItem_old_setEndTime(long j, NLERefactoredComposerSegmentItem nLERefactoredComposerSegmentItem, long j2);

    public static final native void NLERefactoredComposerSegmentItem_old_setIsVisible(long j, NLERefactoredComposerSegmentItem nLERefactoredComposerSegmentItem, boolean z);

    public static final native void NLERefactoredComposerSegmentItem_old_setStartTime(long j, NLERefactoredComposerSegmentItem nLERefactoredComposerSegmentItem, long j2);

    public static final native boolean NLERefactoredComposerSegmentItem_removeAttributeList(long j, NLERefactoredComposerSegmentItem nLERefactoredComposerSegmentItem, long j2, NLEStringFloatPair nLEStringFloatPair);

    public static final native boolean NLERefactoredComposerSegmentItem_removeRenderCacheList(long j, NLERefactoredComposerSegmentItem nLERefactoredComposerSegmentItem, long j2, NLEStringStringPair nLEStringStringPair);

    public static final native void NLERefactoredComposerSegmentItem_setResource(long j, NLERefactoredComposerSegmentItem nLERefactoredComposerSegmentItem, long j2, NLEResourceNode nLEResourceNode);

    public static final native long NLERefactoredComposerSegment_SWIGSmartPtrUpcast(long j);

    public static final native void NLERefactoredComposerSegment_addRefactoredComposerSegmentItemList(long j, NLERefactoredComposerSegment nLERefactoredComposerSegment, long j2, NLERefactoredComposerSegmentItem nLERefactoredComposerSegmentItem);

    public static final native void NLERefactoredComposerSegment_clearRefactoredComposerSegmentItemList(long j, NLERefactoredComposerSegment nLERefactoredComposerSegment);

    public static final native long NLERefactoredComposerSegment_clone(long j, NLERefactoredComposerSegment nLERefactoredComposerSegment);

    public static final native long NLERefactoredComposerSegment_dynamicCast(long j, NLENode nLENode);

    public static final native ArrayList NLERefactoredComposerSegment_getRefactoredComposerSegmentItemLists(long j, NLERefactoredComposerSegment nLERefactoredComposerSegment);

    public static final native long NLERefactoredComposerSegment_old_getFixedTime(long j, NLERefactoredComposerSegment nLERefactoredComposerSegment);

    public static final native boolean NLERefactoredComposerSegment_old_getIsDynamic(long j, NLERefactoredComposerSegment nLERefactoredComposerSegment);

    public static final native boolean NLERefactoredComposerSegment_old_getSaveInTemplate(long j, NLERefactoredComposerSegment nLERefactoredComposerSegment);

    public static final native boolean NLERefactoredComposerSegment_old_hasFixedTime(long j, NLERefactoredComposerSegment nLERefactoredComposerSegment);

    public static final native boolean NLERefactoredComposerSegment_old_hasIsDynamic(long j, NLERefactoredComposerSegment nLERefactoredComposerSegment);

    public static final native boolean NLERefactoredComposerSegment_old_hasSaveInTemplate(long j, NLERefactoredComposerSegment nLERefactoredComposerSegment);

    public static final native void NLERefactoredComposerSegment_old_setFixedTime(long j, NLERefactoredComposerSegment nLERefactoredComposerSegment, long j2);

    public static final native void NLERefactoredComposerSegment_old_setIsDynamic(long j, NLERefactoredComposerSegment nLERefactoredComposerSegment, boolean z);

    public static final native void NLERefactoredComposerSegment_old_setSaveInTemplate(long j, NLERefactoredComposerSegment nLERefactoredComposerSegment, boolean z);

    public static final native boolean NLERefactoredComposerSegment_removeRefactoredComposerSegmentItemList(long j, NLERefactoredComposerSegment nLERefactoredComposerSegment, long j2, NLERefactoredComposerSegmentItem nLERefactoredComposerSegmentItem);

    public static final native long NLERenderImageResizeInfo_SWIGSmartPtrUpcast(long j);

    public static final native long NLERenderImageResizeInfo_clone(long j, NLERenderImageResizeInfo nLERenderImageResizeInfo);

    public static final native long NLERenderImageResizeInfo_dynamicCast(long j, NLENode nLENode);

    public static final native int NLERenderImageResizeInfo_old_getHeight(long j, NLERenderImageResizeInfo nLERenderImageResizeInfo);

    public static final native int NLERenderImageResizeInfo_old_getResAlgorithm(long j, NLERenderImageResizeInfo nLERenderImageResizeInfo);

    public static final native int NLERenderImageResizeInfo_old_getResFillMode(long j, NLERenderImageResizeInfo nLERenderImageResizeInfo);

    public static final native int NLERenderImageResizeInfo_old_getWidth(long j, NLERenderImageResizeInfo nLERenderImageResizeInfo);

    public static final native boolean NLERenderImageResizeInfo_old_hasHeight(long j, NLERenderImageResizeInfo nLERenderImageResizeInfo);

    public static final native boolean NLERenderImageResizeInfo_old_hasResAlgorithm(long j, NLERenderImageResizeInfo nLERenderImageResizeInfo);

    public static final native boolean NLERenderImageResizeInfo_old_hasResFillMode(long j, NLERenderImageResizeInfo nLERenderImageResizeInfo);

    public static final native boolean NLERenderImageResizeInfo_old_hasWidth(long j, NLERenderImageResizeInfo nLERenderImageResizeInfo);

    public static final native void NLERenderImageResizeInfo_old_setHeight(long j, NLERenderImageResizeInfo nLERenderImageResizeInfo, int i);

    public static final native void NLERenderImageResizeInfo_old_setResAlgorithm(long j, NLERenderImageResizeInfo nLERenderImageResizeInfo, int i);

    public static final native void NLERenderImageResizeInfo_old_setResFillMode(long j, NLERenderImageResizeInfo nLERenderImageResizeInfo, int i);

    public static final native void NLERenderImageResizeInfo_old_setWidth(long j, NLERenderImageResizeInfo nLERenderImageResizeInfo, int i);

    public static final native long NLERenderProxySegment_SWIGSmartPtrUpcast(long j);

    public static final native long NLERenderProxySegment_clone(long j, NLERenderProxySegment nLERenderProxySegment);

    public static final native long NLERenderProxySegment_dynamicCast(long j, NLENode nLENode);

    public static final native long NLERenderProxySegment_getAVFile(long j, NLERenderProxySegment nLERenderProxySegment);

    public static final native long NLERenderProxySegment_getRenderConfigRes(long j, NLERenderProxySegment nLERenderProxySegment);

    public static final native long NLERenderProxySegment_getResource(long j, NLERenderProxySegment nLERenderProxySegment);

    public static final native void NLERenderProxySegment_setAVFile(long j, NLERenderProxySegment nLERenderProxySegment, long j2, NLEResourceAV nLEResourceAV);

    public static final native void NLERenderProxySegment_setRenderConfigRes(long j, NLERenderProxySegment nLERenderProxySegment, long j2, NLEResourceNode nLEResourceNode);

    public static final native long NLERenderSetting_SWIGSmartPtrUpcast(long j);

    public static final native long NLERenderSetting_clone(long j, NLERenderSetting nLERenderSetting);

    public static final native long NLERenderSetting_dynamicCast(long j, NLENode nLENode);

    public static final native long NLERenderSetting_getImageResizeInfo(long j, NLERenderSetting nLERenderSetting);

    public static final native int NLERenderSetting_old_getCanvasHeight(long j, NLERenderSetting nLERenderSetting);

    public static final native int NLERenderSetting_old_getCanvasWidth(long j, NLERenderSetting nLERenderSetting);

    public static final native boolean NLERenderSetting_old_getDisableInternalRefresh(long j, NLERenderSetting nLERenderSetting);

    public static final native boolean NLERenderSetting_old_getDisableSeekAfterPrepare(long j, NLERenderSetting nLERenderSetting);

    public static final native boolean NLERenderSetting_old_getEnableEffect(long j, NLERenderSetting nLERenderSetting);

    public static final native int NLERenderSetting_old_getMaxHeight(long j, NLERenderSetting nLERenderSetting);

    public static final native int NLERenderSetting_old_getMaxWidth(long j, NLERenderSetting nLERenderSetting);

    public static final native long NLERenderSetting_old_getPreviewBackgroundColor(long j, NLERenderSetting nLERenderSetting);

    public static final native int NLERenderSetting_old_getPreviewFillMode(long j, NLERenderSetting nLERenderSetting);

    public static final native boolean NLERenderSetting_old_hasCanvasHeight(long j, NLERenderSetting nLERenderSetting);

    public static final native boolean NLERenderSetting_old_hasCanvasWidth(long j, NLERenderSetting nLERenderSetting);

    public static final native boolean NLERenderSetting_old_hasDisableInternalRefresh(long j, NLERenderSetting nLERenderSetting);

    public static final native boolean NLERenderSetting_old_hasDisableSeekAfterPrepare(long j, NLERenderSetting nLERenderSetting);

    public static final native boolean NLERenderSetting_old_hasEnableEffect(long j, NLERenderSetting nLERenderSetting);

    public static final native boolean NLERenderSetting_old_hasMaxHeight(long j, NLERenderSetting nLERenderSetting);

    public static final native boolean NLERenderSetting_old_hasMaxWidth(long j, NLERenderSetting nLERenderSetting);

    public static final native boolean NLERenderSetting_old_hasPreviewBackgroundColor(long j, NLERenderSetting nLERenderSetting);

    public static final native boolean NLERenderSetting_old_hasPreviewFillMode(long j, NLERenderSetting nLERenderSetting);

    public static final native void NLERenderSetting_old_setCanvasHeight(long j, NLERenderSetting nLERenderSetting, int i);

    public static final native void NLERenderSetting_old_setCanvasWidth(long j, NLERenderSetting nLERenderSetting, int i);

    public static final native void NLERenderSetting_old_setDisableInternalRefresh(long j, NLERenderSetting nLERenderSetting, boolean z);

    public static final native void NLERenderSetting_old_setDisableSeekAfterPrepare(long j, NLERenderSetting nLERenderSetting, boolean z);

    public static final native void NLERenderSetting_old_setEnableEffect(long j, NLERenderSetting nLERenderSetting, boolean z);

    public static final native void NLERenderSetting_old_setMaxHeight(long j, NLERenderSetting nLERenderSetting, int i);

    public static final native void NLERenderSetting_old_setMaxWidth(long j, NLERenderSetting nLERenderSetting, int i);

    public static final native void NLERenderSetting_old_setPreviewBackgroundColor(long j, NLERenderSetting nLERenderSetting, long j2);

    public static final native void NLERenderSetting_old_setPreviewFillMode(long j, NLERenderSetting nLERenderSetting, int i);

    public static final native void NLERenderSetting_setImageResizeInfo(long j, NLERenderSetting nLERenderSetting, long j2, NLERenderImageResizeInfo nLERenderImageResizeInfo);

    public static final native String NLEResTypeToString(int i);

    public static final native long NLEResourceAV_SWIGSmartPtrUpcast(long j);

    public static final native long NLEResourceAV_clone(long j, NLEResourceAV nLEResourceAV);

    public static final native long NLEResourceAV_dynamicCast(long j, NLENode nLENode);

    public static final native String NLEResourceAV_old_getFileInfo(long j, NLEResourceAV nLEResourceAV);

    public static final native boolean NLEResourceAV_old_getHasAudio(long j, NLEResourceAV nLEResourceAV);

    public static final native String NLEResourceAV_old_getReverseResourceFile(long j, NLEResourceAV nLEResourceAV);

    public static final native boolean NLEResourceAV_old_hasFileInfo(long j, NLEResourceAV nLEResourceAV);

    public static final native boolean NLEResourceAV_old_hasHasAudio(long j, NLEResourceAV nLEResourceAV);

    public static final native boolean NLEResourceAV_old_hasReverseResourceFile(long j, NLEResourceAV nLEResourceAV);

    public static final native void NLEResourceAV_old_setFileInfo(long j, NLEResourceAV nLEResourceAV, String str);

    public static final native void NLEResourceAV_old_setHasAudio(long j, NLEResourceAV nLEResourceAV, boolean z);

    public static final native void NLEResourceAV_old_setReverseResourceFile(long j, NLEResourceAV nLEResourceAV, String str);

    public static final native long NLEResourceComposite_SWIGSmartPtrUpcast(long j);

    public static final native long NLEResourceComposite_clone(long j, NLEResourceComposite nLEResourceComposite);

    public static final native long NLEResourceComposite_dynamicCast(long j, NLENode nLENode);

    public static final native long NLEResourceComposite_getCompositeNode(long j, NLEResourceComposite nLEResourceComposite);

    public static final native void NLEResourceComposite_setCompositeNode(long j, NLEResourceComposite nLEResourceComposite, long j2, NLENode nLENode);

    public static final native void NLEResourceFetchCallback_change_ownership(NLEResourceFetchCallback nLEResourceFetchCallback, long j, boolean z);

    public static final native void NLEResourceFetchCallback_director_connect(NLEResourceFetchCallback nLEResourceFetchCallback, long j, boolean z, boolean z2);

    public static final native void NLEResourceFetchCallback_onError(long j, NLEResourceFetchCallback nLEResourceFetchCallback, int i);

    public static final native void NLEResourceFetchCallback_onProgress(long j, NLEResourceFetchCallback nLEResourceFetchCallback, int i);

    public static final native void NLEResourceFetchCallback_onSuccess(long j, NLEResourceFetchCallback nLEResourceFetchCallback, String str, String str2);

    public static final native long NLEResourceGIF_SWIGSmartPtrUpcast(long j);

    public static final native long NLEResourceGIF_clone(long j, NLEResourceGIF nLEResourceGIF);

    public static final native long NLEResourceGIF_dynamicCast(long j, NLENode nLENode);

    public static final native ArrayList NLEResourceGIF_old_getResourceFiles(long j, NLEResourceGIF nLEResourceGIF);

    public static final native boolean NLEResourceGIF_old_hasResourceFiles(long j, NLEResourceGIF nLEResourceGIF);

    public static final native void NLEResourceGIF_old_setResourceFiles(long j, NLEResourceGIF nLEResourceGIF, ArrayList arrayList);

    public static final native String NLEResourceIdConverter_convertAlgorithmResourceWithModelName(String str);

    public static final native String NLEResourceIdConverter_convertAlgorithmResourceWithRequirements(ArrayList arrayList, String str);

    public static final native String NLEResourceIdConverter_convertLokiResourceWithEffectId(String str);

    public static final native String NLEResourceIdConverter_convertLokiResourceWithResourceId(String str, String str2);

    public static final native String NLEResourceIdConverter_convertMusicIdResource(String str);

    public static final native String NLEResourceIdConverter_convertUrlResource(String str);

    public static final native String NLEResourceIdConverter_convertVidResource(String str);

    public static final native HashMap NLEResourceIdParser_getQueryParams(long j, NLEResourceIdParser nLEResourceIdParser);

    public static final native String NLEResourceIdParser_host_get(long j, NLEResourceIdParser nLEResourceIdParser);

    public static final native void NLEResourceIdParser_host_set(long j, NLEResourceIdParser nLEResourceIdParser, String str);

    public static final native String NLEResourceIdParser_protocol_get(long j, NLEResourceIdParser nLEResourceIdParser);

    public static final native void NLEResourceIdParser_protocol_set(long j, NLEResourceIdParser nLEResourceIdParser, String str);

    public static final native String NLEResourceIdParser_query_get(long j, NLEResourceIdParser nLEResourceIdParser);

    public static final native void NLEResourceIdParser_query_set(long j, NLEResourceIdParser nLEResourceIdParser, String str);

    public static final native void NLEResourceIdParser_setQueryParams(long j, NLEResourceIdParser nLEResourceIdParser, HashMap map);

    public static final native long NLEResourceNode_SWIGSmartPtrUpcast(long j);

    public static final native long NLEResourceNode_clone(long j, NLEResourceNode nLEResourceNode);

    public static final native long NLEResourceNode_dynamicCast(long j, NLENode nLENode);

    public static final native String NLEResourceNode_getExtraNLEAudioResourceNodeMusicID(long j, NLEResourceNode nLEResourceNode);

    public static final native boolean NLEResourceNode_isLocal(long j, NLEResourceNode nLEResourceNode);

    public static final native long NLEResourceNode_old_getDuration(long j, NLEResourceNode nLEResourceNode);

    public static final native String NLEResourceNode_old_getEffectId(long j, NLEResourceNode nLEResourceNode);

    public static final native long NLEResourceNode_old_getHeight(long j, NLEResourceNode nLEResourceNode);

    public static final native int NLEResourceNode_old_getNLEImageResourceSpace(long j, NLEResourceNode nLEResourceNode);

    public static final native int NLEResourceNode_old_getNLEImageResourceType(long j, NLEResourceNode nLEResourceNode);

    public static final native boolean NLEResourceNode_old_getNecessary(long j, NLEResourceNode nLEResourceNode);

    public static final native String NLEResourceNode_old_getPlatform(long j, NLEResourceNode nLEResourceNode);

    public static final native String NLEResourceNode_old_getResourceFile(long j, NLEResourceNode nLEResourceNode);

    public static final native String NLEResourceNode_old_getResourceId(long j, NLEResourceNode nLEResourceNode);

    public static final native String NLEResourceNode_old_getResourceName(long j, NLEResourceNode nLEResourceNode);

    public static final native int NLEResourceNode_old_getResourceTag(long j, NLEResourceNode nLEResourceNode);

    public static final native int NLEResourceNode_old_getResourceType(long j, NLEResourceNode nLEResourceNode);

    public static final native long NLEResourceNode_old_getWidth(long j, NLEResourceNode nLEResourceNode);

    public static final native boolean NLEResourceNode_old_hasDuration(long j, NLEResourceNode nLEResourceNode);

    public static final native boolean NLEResourceNode_old_hasEffectId(long j, NLEResourceNode nLEResourceNode);

    public static final native boolean NLEResourceNode_old_hasHeight(long j, NLEResourceNode nLEResourceNode);

    public static final native boolean NLEResourceNode_old_hasNLEImageResourceSpace(long j, NLEResourceNode nLEResourceNode);

    public static final native boolean NLEResourceNode_old_hasNLEImageResourceType(long j, NLEResourceNode nLEResourceNode);

    public static final native boolean NLEResourceNode_old_hasNecessary(long j, NLEResourceNode nLEResourceNode);

    public static final native boolean NLEResourceNode_old_hasPlatform(long j, NLEResourceNode nLEResourceNode);

    public static final native boolean NLEResourceNode_old_hasResourceFile(long j, NLEResourceNode nLEResourceNode);

    public static final native boolean NLEResourceNode_old_hasResourceId(long j, NLEResourceNode nLEResourceNode);

    public static final native boolean NLEResourceNode_old_hasResourceName(long j, NLEResourceNode nLEResourceNode);

    public static final native boolean NLEResourceNode_old_hasResourceTag(long j, NLEResourceNode nLEResourceNode);

    public static final native boolean NLEResourceNode_old_hasResourceType(long j, NLEResourceNode nLEResourceNode);

    public static final native boolean NLEResourceNode_old_hasWidth(long j, NLEResourceNode nLEResourceNode);

    public static final native void NLEResourceNode_old_setDuration(long j, NLEResourceNode nLEResourceNode, long j2);

    public static final native void NLEResourceNode_old_setEffectId(long j, NLEResourceNode nLEResourceNode, String str);

    public static final native void NLEResourceNode_old_setHeight(long j, NLEResourceNode nLEResourceNode, long j2);

    public static final native void NLEResourceNode_old_setNLEImageResourceSpace(long j, NLEResourceNode nLEResourceNode, int i);

    public static final native void NLEResourceNode_old_setNLEImageResourceType(long j, NLEResourceNode nLEResourceNode, int i);

    public static final native void NLEResourceNode_old_setNecessary(long j, NLEResourceNode nLEResourceNode, boolean z);

    public static final native void NLEResourceNode_old_setPlatform(long j, NLEResourceNode nLEResourceNode, String str);

    public static final native void NLEResourceNode_old_setResourceFile(long j, NLEResourceNode nLEResourceNode, String str);

    public static final native void NLEResourceNode_old_setResourceId(long j, NLEResourceNode nLEResourceNode, String str);

    public static final native void NLEResourceNode_old_setResourceName(long j, NLEResourceNode nLEResourceNode, String str);

    public static final native void NLEResourceNode_old_setResourceTag(long j, NLEResourceNode nLEResourceNode, int i);

    public static final native void NLEResourceNode_old_setResourceType(long j, NLEResourceNode nLEResourceNode, int i);

    public static final native void NLEResourceNode_old_setWidth(long j, NLEResourceNode nLEResourceNode, long j2);

    public static final native void NLEResourceNode_setExtraNLEAudioResourceNodeMusicID(long j, NLEResourceNode nLEResourceNode, String str);

    public static final native HashMap NLEResourceProtocol_getParameters(long j, NLEResourceProtocol nLEResourceProtocol);

    public static final native String NLEResourceProtocol_getSourceFrom(long j, NLEResourceProtocol nLEResourceProtocol);

    public static final native String NLEResourceProtocol_toResourceId(long j, NLEResourceProtocol nLEResourceProtocol);

    public static final native void NLEResourceSynchronizer_change_ownership(NLEResourceSynchronizer nLEResourceSynchronizer, long j, boolean z);

    public static final native void NLEResourceSynchronizer_director_connect(NLEResourceSynchronizer nLEResourceSynchronizer, long j, boolean z, boolean z2);

    public static final native int NLEResourceSynchronizer_fetch(long j, NLEResourceSynchronizer nLEResourceSynchronizer, String str, long j2, NLEResourceFetchCallback nLEResourceFetchCallback);

    public static final native int NLEResourceSynchronizer_push(long j, NLEResourceSynchronizer nLEResourceSynchronizer, String str, long j2, NLEResourceFetchCallback nLEResourceFetchCallback);

    public static final native long NLERichTextBloom_SWIGSmartPtrUpcast(long j);

    public static final native long NLERichTextBloom_clone(long j, NLERichTextBloom nLERichTextBloom);

    public static final native long NLERichTextBloom_dynamicCast(long j, NLENode nLENode);

    public static final native long NLERichTextBloom_getResourcePath(long j, NLERichTextBloom nLERichTextBloom);

    public static final native boolean NLERichTextBloom_old_getBloomEnable(long j, NLERichTextBloom nLERichTextBloom);

    public static final native float NLERichTextBloom_old_getBlurDegree(long j, NLERichTextBloom nLERichTextBloom);

    public static final native long NLERichTextBloom_old_getColor(long j, NLERichTextBloom nLERichTextBloom);

    public static final native boolean NLERichTextBloom_old_getColorCustomized(long j, NLERichTextBloom nLERichTextBloom);

    public static final native float NLERichTextBloom_old_getDirX(long j, NLERichTextBloom nLERichTextBloom);

    public static final native float NLERichTextBloom_old_getDirY(long j, NLERichTextBloom nLERichTextBloom);

    public static final native float NLERichTextBloom_old_getRange(long j, NLERichTextBloom nLERichTextBloom);

    public static final native float NLERichTextBloom_old_getStrength(long j, NLERichTextBloom nLERichTextBloom);

    public static final native boolean NLERichTextBloom_old_hasBloomEnable(long j, NLERichTextBloom nLERichTextBloom);

    public static final native boolean NLERichTextBloom_old_hasBlurDegree(long j, NLERichTextBloom nLERichTextBloom);

    public static final native boolean NLERichTextBloom_old_hasColor(long j, NLERichTextBloom nLERichTextBloom);

    public static final native boolean NLERichTextBloom_old_hasColorCustomized(long j, NLERichTextBloom nLERichTextBloom);

    public static final native boolean NLERichTextBloom_old_hasDirX(long j, NLERichTextBloom nLERichTextBloom);

    public static final native boolean NLERichTextBloom_old_hasDirY(long j, NLERichTextBloom nLERichTextBloom);

    public static final native boolean NLERichTextBloom_old_hasRange(long j, NLERichTextBloom nLERichTextBloom);

    public static final native boolean NLERichTextBloom_old_hasStrength(long j, NLERichTextBloom nLERichTextBloom);

    public static final native void NLERichTextBloom_old_setBloomEnable(long j, NLERichTextBloom nLERichTextBloom, boolean z);

    public static final native void NLERichTextBloom_old_setBlurDegree(long j, NLERichTextBloom nLERichTextBloom, float f);

    public static final native void NLERichTextBloom_old_setColor(long j, NLERichTextBloom nLERichTextBloom, long j2);

    public static final native void NLERichTextBloom_old_setColorCustomized(long j, NLERichTextBloom nLERichTextBloom, boolean z);

    public static final native void NLERichTextBloom_old_setDirX(long j, NLERichTextBloom nLERichTextBloom, float f);

    public static final native void NLERichTextBloom_old_setDirY(long j, NLERichTextBloom nLERichTextBloom, float f);

    public static final native void NLERichTextBloom_old_setRange(long j, NLERichTextBloom nLERichTextBloom, float f);

    public static final native void NLERichTextBloom_old_setStrength(long j, NLERichTextBloom nLERichTextBloom, float f);

    public static final native void NLERichTextBloom_setResourcePath(long j, NLERichTextBloom nLERichTextBloom, long j2, NLEResourceNode nLEResourceNode);

    public static final native long NLERichTextDeco_SWIGSmartPtrUpcast(long j);

    public static final native long NLERichTextDeco_clone(long j, NLERichTextDeco nLERichTextDeco);

    public static final native long NLERichTextDeco_dynamicCast(long j, NLENode nLENode);

    public static final native long NLERichTextDeco_getGradient(long j, NLERichTextDeco nLERichTextDeco);

    public static final native long NLERichTextDeco_getSolid(long j, NLERichTextDeco nLERichTextDeco);

    public static final native long NLERichTextDeco_getTexture(long j, NLERichTextDeco nLERichTextDeco);

    public static final native float NLERichTextDeco_old_getAlpha(long j, NLERichTextDeco nLERichTextDeco);

    public static final native boolean NLERichTextDeco_old_getDecoEnable(long j, NLERichTextDeco nLERichTextDeco);

    public static final native int NLERichTextDeco_old_getRenderType(long j, NLERichTextDeco nLERichTextDeco);

    public static final native boolean NLERichTextDeco_old_hasAlpha(long j, NLERichTextDeco nLERichTextDeco);

    public static final native boolean NLERichTextDeco_old_hasDecoEnable(long j, NLERichTextDeco nLERichTextDeco);

    public static final native boolean NLERichTextDeco_old_hasRenderType(long j, NLERichTextDeco nLERichTextDeco);

    public static final native void NLERichTextDeco_old_setAlpha(long j, NLERichTextDeco nLERichTextDeco, float f);

    public static final native void NLERichTextDeco_old_setDecoEnable(long j, NLERichTextDeco nLERichTextDeco, boolean z);

    public static final native void NLERichTextDeco_old_setRenderType(long j, NLERichTextDeco nLERichTextDeco, int i);

    public static final native void NLERichTextDeco_setGradient(long j, NLERichTextDeco nLERichTextDeco, long j2, NLERichTextGradientRender nLERichTextGradientRender);

    public static final native void NLERichTextDeco_setSolid(long j, NLERichTextDeco nLERichTextDeco, long j2, NLERichTextSolidRender nLERichTextSolidRender);

    public static final native void NLERichTextDeco_setTexture(long j, NLERichTextDeco nLERichTextDeco, long j2, NLERichTextTextureRender nLERichTextTextureRender);

    public static final native long NLERichTextGradientRender_SWIGSmartPtrUpcast(long j);

    public static final native long NLERichTextGradientRender_clone(long j, NLERichTextGradientRender nLERichTextGradientRender);

    public static final native long NLERichTextGradientRender_dynamicCast(long j, NLENode nLENode);

    public static final native ArrayList NLERichTextGradientRender_old_getAlpha(long j, NLERichTextGradientRender nLERichTextGradientRender);

    public static final native float NLERichTextGradientRender_old_getAngle(long j, NLERichTextGradientRender nLERichTextGradientRender);

    public static final native ArrayList NLERichTextGradientRender_old_getColor(long j, NLERichTextGradientRender nLERichTextGradientRender);

    public static final native int NLERichTextGradientRender_old_getMode(long j, NLERichTextGradientRender nLERichTextGradientRender);

    public static final native ArrayList NLERichTextGradientRender_old_getPercent(long j, NLERichTextGradientRender nLERichTextGradientRender);

    public static final native boolean NLERichTextGradientRender_old_hasAlpha(long j, NLERichTextGradientRender nLERichTextGradientRender);

    public static final native boolean NLERichTextGradientRender_old_hasAngle(long j, NLERichTextGradientRender nLERichTextGradientRender);

    public static final native boolean NLERichTextGradientRender_old_hasColor(long j, NLERichTextGradientRender nLERichTextGradientRender);

    public static final native boolean NLERichTextGradientRender_old_hasMode(long j, NLERichTextGradientRender nLERichTextGradientRender);

    public static final native boolean NLERichTextGradientRender_old_hasPercent(long j, NLERichTextGradientRender nLERichTextGradientRender);

    public static final native void NLERichTextGradientRender_old_setAlpha(long j, NLERichTextGradientRender nLERichTextGradientRender, ArrayList arrayList);

    public static final native void NLERichTextGradientRender_old_setAngle(long j, NLERichTextGradientRender nLERichTextGradientRender, float f);

    public static final native void NLERichTextGradientRender_old_setColor(long j, NLERichTextGradientRender nLERichTextGradientRender, ArrayList arrayList);

    public static final native void NLERichTextGradientRender_old_setMode(long j, NLERichTextGradientRender nLERichTextGradientRender, int i);

    public static final native void NLERichTextGradientRender_old_setPercent(long j, NLERichTextGradientRender nLERichTextGradientRender, ArrayList arrayList);

    public static final native String NLERichTextRenderTypeToString(int i);

    public static final native long NLERichTextShadow_SWIGSmartPtrUpcast(long j);

    public static final native void NLERichTextShadow_addStrokes(long j, NLERichTextShadow nLERichTextShadow, long j2, NLERichTextStroke nLERichTextStroke);

    public static final native void NLERichTextShadow_clearStrokes(long j, NLERichTextShadow nLERichTextShadow);

    public static final native long NLERichTextShadow_clone(long j, NLERichTextShadow nLERichTextShadow);

    public static final native long NLERichTextShadow_dynamicCast(long j, NLENode nLENode);

    public static final native ArrayList NLERichTextShadow_getStrokess(long j, NLERichTextShadow nLERichTextShadow);

    public static final native float NLERichTextShadow_old_getAngle(long j, NLERichTextShadow nLERichTextShadow);

    public static final native float NLERichTextShadow_old_getDiffuse(long j, NLERichTextShadow nLERichTextShadow);

    public static final native int NLERichTextShadow_old_getDistance(long j, NLERichTextShadow nLERichTextShadow);

    public static final native float NLERichTextShadow_old_getFeather(long j, NLERichTextShadow nLERichTextShadow);

    public static final native boolean NLERichTextShadow_old_hasAngle(long j, NLERichTextShadow nLERichTextShadow);

    public static final native boolean NLERichTextShadow_old_hasDiffuse(long j, NLERichTextShadow nLERichTextShadow);

    public static final native boolean NLERichTextShadow_old_hasDistance(long j, NLERichTextShadow nLERichTextShadow);

    public static final native boolean NLERichTextShadow_old_hasFeather(long j, NLERichTextShadow nLERichTextShadow);

    public static final native void NLERichTextShadow_old_setAngle(long j, NLERichTextShadow nLERichTextShadow, float f);

    public static final native void NLERichTextShadow_old_setDiffuse(long j, NLERichTextShadow nLERichTextShadow, float f);

    public static final native void NLERichTextShadow_old_setDistance(long j, NLERichTextShadow nLERichTextShadow, int i);

    public static final native void NLERichTextShadow_old_setFeather(long j, NLERichTextShadow nLERichTextShadow, float f);

    public static final native boolean NLERichTextShadow_removeStrokes(long j, NLERichTextShadow nLERichTextShadow, long j2, NLERichTextStroke nLERichTextStroke);

    public static final native long NLERichTextSolidRender_SWIGSmartPtrUpcast(long j);

    public static final native long NLERichTextSolidRender_clone(long j, NLERichTextSolidRender nLERichTextSolidRender);

    public static final native long NLERichTextSolidRender_dynamicCast(long j, NLENode nLENode);

    public static final native float NLERichTextSolidRender_old_getAlpha(long j, NLERichTextSolidRender nLERichTextSolidRender);

    public static final native long NLERichTextSolidRender_old_getColor(long j, NLERichTextSolidRender nLERichTextSolidRender);

    public static final native boolean NLERichTextSolidRender_old_hasAlpha(long j, NLERichTextSolidRender nLERichTextSolidRender);

    public static final native boolean NLERichTextSolidRender_old_hasColor(long j, NLERichTextSolidRender nLERichTextSolidRender);

    public static final native void NLERichTextSolidRender_old_setAlpha(long j, NLERichTextSolidRender nLERichTextSolidRender, float f);

    public static final native void NLERichTextSolidRender_old_setColor(long j, NLERichTextSolidRender nLERichTextSolidRender, long j2);

    public static final native long NLERichTextStroke_SWIGSmartPtrUpcast(long j);

    public static final native long NLERichTextStroke_clone(long j, NLERichTextStroke nLERichTextStroke);

    public static final native long NLERichTextStroke_dynamicCast(long j, NLENode nLENode);

    public static final native float NLERichTextStroke_old_getWidth(long j, NLERichTextStroke nLERichTextStroke);

    public static final native boolean NLERichTextStroke_old_hasWidth(long j, NLERichTextStroke nLERichTextStroke);

    public static final native void NLERichTextStroke_old_setWidth(long j, NLERichTextStroke nLERichTextStroke, float f);

    public static final native long NLERichTextStyle_SWIGSmartPtrUpcast(long j);

    public static final native void NLERichTextStyle_addInnerShadows(long j, NLERichTextStyle nLERichTextStyle, long j2, NLERichTextShadow nLERichTextShadow);

    public static final native void NLERichTextStyle_addShadows(long j, NLERichTextStyle nLERichTextStyle, long j2, NLERichTextShadow nLERichTextShadow);

    public static final native void NLERichTextStyle_addStrokes(long j, NLERichTextStyle nLERichTextStyle, long j2, NLERichTextStroke nLERichTextStroke);

    public static final native void NLERichTextStyle_clearInnerShadows(long j, NLERichTextStyle nLERichTextStyle);

    public static final native void NLERichTextStyle_clearShadows(long j, NLERichTextStyle nLERichTextStyle);

    public static final native void NLERichTextStyle_clearStrokes(long j, NLERichTextStyle nLERichTextStyle);

    public static final native long NLERichTextStyle_clone(long j, NLERichTextStyle nLERichTextStyle);

    public static final native long NLERichTextStyle_dynamicCast(long j, NLENode nLENode);

    public static final native long NLERichTextStyle_getBloom(long j, NLERichTextStyle nLERichTextStyle);

    public static final native long NLERichTextStyle_getEffectstyle(long j, NLERichTextStyle nLERichTextStyle);

    public static final native long NLERichTextStyle_getFill(long j, NLERichTextStyle nLERichTextStyle);

    public static final native long NLERichTextStyle_getFont(long j, NLERichTextStyle nLERichTextStyle);

    public static final native ArrayList NLERichTextStyle_getInnerShadowss(long j, NLERichTextStyle nLERichTextStyle);

    public static final native ArrayList NLERichTextStyle_getShadowss(long j, NLERichTextStyle nLERichTextStyle);

    public static final native ArrayList NLERichTextStyle_getStrokess(long j, NLERichTextStyle nLERichTextStyle);

    public static final native boolean NLERichTextStyle_old_getBold(long j, NLERichTextStyle nLERichTextStyle);

    public static final native long NLERichTextStyle_old_getEndIndex(long j, NLERichTextStyle nLERichTextStyle);

    public static final native long NLERichTextStyle_old_getFontSize(long j, NLERichTextStyle nLERichTextStyle);

    public static final native boolean NLERichTextStyle_old_getItalic(long j, NLERichTextStyle nLERichTextStyle);

    public static final native long NLERichTextStyle_old_getStartIndex(long j, NLERichTextStyle nLERichTextStyle);

    public static final native long NLERichTextStyle_old_getTextBackGroundColor(long j, NLERichTextStyle nLERichTextStyle);

    public static final native float NLERichTextStyle_old_getTextBackGroundCornerRadius(long j, NLERichTextStyle nLERichTextStyle);

    public static final native boolean NLERichTextStyle_old_getTextBackGroundEnable(long j, NLERichTextStyle nLERichTextStyle);

    public static final native boolean NLERichTextStyle_old_getUnderline(long j, NLERichTextStyle nLERichTextStyle);

    public static final native boolean NLERichTextStyle_old_getUseLetterColor(long j, NLERichTextStyle nLERichTextStyle);

    public static final native String NLERichTextStyle_old_getVersion(long j, NLERichTextStyle nLERichTextStyle);

    public static final native boolean NLERichTextStyle_old_hasBold(long j, NLERichTextStyle nLERichTextStyle);

    public static final native boolean NLERichTextStyle_old_hasEndIndex(long j, NLERichTextStyle nLERichTextStyle);

    public static final native boolean NLERichTextStyle_old_hasFontSize(long j, NLERichTextStyle nLERichTextStyle);

    public static final native boolean NLERichTextStyle_old_hasItalic(long j, NLERichTextStyle nLERichTextStyle);

    public static final native boolean NLERichTextStyle_old_hasStartIndex(long j, NLERichTextStyle nLERichTextStyle);

    public static final native boolean NLERichTextStyle_old_hasTextBackGroundColor(long j, NLERichTextStyle nLERichTextStyle);

    public static final native boolean NLERichTextStyle_old_hasTextBackGroundCornerRadius(long j, NLERichTextStyle nLERichTextStyle);

    public static final native boolean NLERichTextStyle_old_hasTextBackGroundEnable(long j, NLERichTextStyle nLERichTextStyle);

    public static final native boolean NLERichTextStyle_old_hasUnderline(long j, NLERichTextStyle nLERichTextStyle);

    public static final native boolean NLERichTextStyle_old_hasUseLetterColor(long j, NLERichTextStyle nLERichTextStyle);

    public static final native boolean NLERichTextStyle_old_hasVersion(long j, NLERichTextStyle nLERichTextStyle);

    public static final native void NLERichTextStyle_old_setBold(long j, NLERichTextStyle nLERichTextStyle, boolean z);

    public static final native void NLERichTextStyle_old_setEndIndex(long j, NLERichTextStyle nLERichTextStyle, long j2);

    public static final native void NLERichTextStyle_old_setFontSize(long j, NLERichTextStyle nLERichTextStyle, long j2);

    public static final native void NLERichTextStyle_old_setItalic(long j, NLERichTextStyle nLERichTextStyle, boolean z);

    public static final native void NLERichTextStyle_old_setStartIndex(long j, NLERichTextStyle nLERichTextStyle, long j2);

    public static final native void NLERichTextStyle_old_setTextBackGroundColor(long j, NLERichTextStyle nLERichTextStyle, long j2);

    public static final native void NLERichTextStyle_old_setTextBackGroundCornerRadius(long j, NLERichTextStyle nLERichTextStyle, float f);

    public static final native void NLERichTextStyle_old_setTextBackGroundEnable(long j, NLERichTextStyle nLERichTextStyle, boolean z);

    public static final native void NLERichTextStyle_old_setUnderline(long j, NLERichTextStyle nLERichTextStyle, boolean z);

    public static final native void NLERichTextStyle_old_setUseLetterColor(long j, NLERichTextStyle nLERichTextStyle, boolean z);

    public static final native void NLERichTextStyle_old_setVersion(long j, NLERichTextStyle nLERichTextStyle, String str);

    public static final native boolean NLERichTextStyle_removeInnerShadows(long j, NLERichTextStyle nLERichTextStyle, long j2, NLERichTextShadow nLERichTextShadow);

    public static final native boolean NLERichTextStyle_removeShadows(long j, NLERichTextStyle nLERichTextStyle, long j2, NLERichTextShadow nLERichTextShadow);

    public static final native boolean NLERichTextStyle_removeStrokes(long j, NLERichTextStyle nLERichTextStyle, long j2, NLERichTextStroke nLERichTextStroke);

    public static final native void NLERichTextStyle_setBloom(long j, NLERichTextStyle nLERichTextStyle, long j2, NLERichTextBloom nLERichTextBloom);

    public static final native void NLERichTextStyle_setEffectstyle(long j, NLERichTextStyle nLERichTextStyle, long j2, NLEResourceNode nLEResourceNode);

    public static final native void NLERichTextStyle_setFill(long j, NLERichTextStyle nLERichTextStyle, long j2, NLERichTextDeco nLERichTextDeco);

    public static final native void NLERichTextStyle_setFont(long j, NLERichTextStyle nLERichTextStyle, long j2, NLEResourceNode nLEResourceNode);

    public static final native long NLERichTextTextureRender_SWIGSmartPtrUpcast(long j);

    public static final native long NLERichTextTextureRender_clone(long j, NLERichTextTextureRender nLERichTextTextureRender);

    public static final native long NLERichTextTextureRender_dynamicCast(long j, NLENode nLENode);

    public static final native long NLERichTextTextureRender_getTexturePath(long j, NLERichTextTextureRender nLERichTextTextureRender);

    public static final native float NLERichTextTextureRender_old_getAlpha(long j, NLERichTextTextureRender nLERichTextTextureRender);

    public static final native float NLERichTextTextureRender_old_getAngle(long j, NLERichTextTextureRender nLERichTextTextureRender);

    public static final native int NLERichTextTextureRender_old_getBlend(long j, NLERichTextTextureRender nLERichTextTextureRender);

    public static final native boolean NLERichTextTextureRender_old_getFlipX(long j, NLERichTextTextureRender nLERichTextTextureRender);

    public static final native boolean NLERichTextTextureRender_old_getFlipY(long j, NLERichTextTextureRender nLERichTextTextureRender);

    public static final native int NLERichTextTextureRender_old_getRange(long j, NLERichTextTextureRender nLERichTextTextureRender);

    public static final native float NLERichTextTextureRender_old_getScale(long j, NLERichTextTextureRender nLERichTextTextureRender);

    public static final native boolean NLERichTextTextureRender_old_hasAlpha(long j, NLERichTextTextureRender nLERichTextTextureRender);

    public static final native boolean NLERichTextTextureRender_old_hasAngle(long j, NLERichTextTextureRender nLERichTextTextureRender);

    public static final native boolean NLERichTextTextureRender_old_hasBlend(long j, NLERichTextTextureRender nLERichTextTextureRender);

    public static final native boolean NLERichTextTextureRender_old_hasFlipX(long j, NLERichTextTextureRender nLERichTextTextureRender);

    public static final native boolean NLERichTextTextureRender_old_hasFlipY(long j, NLERichTextTextureRender nLERichTextTextureRender);

    public static final native boolean NLERichTextTextureRender_old_hasRange(long j, NLERichTextTextureRender nLERichTextTextureRender);

    public static final native boolean NLERichTextTextureRender_old_hasScale(long j, NLERichTextTextureRender nLERichTextTextureRender);

    public static final native void NLERichTextTextureRender_old_setAlpha(long j, NLERichTextTextureRender nLERichTextTextureRender, float f);

    public static final native void NLERichTextTextureRender_old_setAngle(long j, NLERichTextTextureRender nLERichTextTextureRender, float f);

    public static final native void NLERichTextTextureRender_old_setBlend(long j, NLERichTextTextureRender nLERichTextTextureRender, int i);

    public static final native void NLERichTextTextureRender_old_setFlipX(long j, NLERichTextTextureRender nLERichTextTextureRender, boolean z);

    public static final native void NLERichTextTextureRender_old_setFlipY(long j, NLERichTextTextureRender nLERichTextTextureRender, boolean z);

    public static final native void NLERichTextTextureRender_old_setRange(long j, NLERichTextTextureRender nLERichTextTextureRender, int i);

    public static final native void NLERichTextTextureRender_old_setScale(long j, NLERichTextTextureRender nLERichTextTextureRender, float f);

    public static final native void NLERichTextTextureRender_setTexturePath(long j, NLERichTextTextureRender nLERichTextTextureRender, long j2, NLEResourceNode nLEResourceNode);

    public static final native long NLERichText_SWIGSmartPtrUpcast(long j);

    public static final native void NLERichText_addStyles(long j, NLERichText nLERichText, long j2, NLERichTextStyle nLERichTextStyle);

    public static final native void NLERichText_clearStyles(long j, NLERichText nLERichText);

    public static final native long NLERichText_clone(long j, NLERichText nLERichText);

    public static final native long NLERichText_dynamicCast(long j, NLENode nLENode);

    public static final native ArrayList NLERichText_getStyless(long j, NLERichText nLERichText);

    public static final native String NLERichText_old_getText(long j, NLERichText nLERichText);

    public static final native boolean NLERichText_old_hasText(long j, NLERichText nLERichText);

    public static final native void NLERichText_old_setText(long j, NLERichText nLERichText, String str);

    public static final native boolean NLERichText_removeStyles(long j, NLERichText nLERichText, long j2, NLERichTextStyle nLERichTextStyle);

    public static final native long NLESegmentAIMatting_SWIGSmartPtrUpcast(long j);

    public static final native void NLESegmentAIMatting_checkFeatureList(long j, NLESegmentAIMatting nLESegmentAIMatting, String str);

    public static final native long NLESegmentAIMatting_clone(long j, NLESegmentAIMatting nLESegmentAIMatting);

    public static final native long NLESegmentAIMatting_dynamicCast(long j, NLENode nLENode);

    public static final native ArrayList NLESegmentAIMatting_getInteractiveTime(long j, NLESegmentAIMatting nLESegmentAIMatting);

    public static final native long NLESegmentAIMatting_getResource(long j, NLESegmentAIMatting nLESegmentAIMatting);

    public static final native long NLESegmentAIMatting_getResourceAiMatting(long j, NLESegmentAIMatting nLESegmentAIMatting);

    public static final native long NLESegmentAIMatting_getResourceAlgorithm(long j, NLESegmentAIMatting nLESegmentAIMatting);

    public static final native boolean NLESegmentAIMatting_hasInteractiveTime(long j, NLESegmentAIMatting nLESegmentAIMatting);

    public static final native long NLESegmentAIMatting_old_getAiMattingCilpEnd(long j, NLESegmentAIMatting nLESegmentAIMatting);

    public static final native long NLESegmentAIMatting_old_getAiMattingCilpStart(long j, NLESegmentAIMatting nLESegmentAIMatting);

    public static final native int NLESegmentAIMatting_old_getArcherStrategy(long j, NLESegmentAIMatting nLESegmentAIMatting);

    public static final native int NLESegmentAIMatting_old_getBlendBackGroundColor(long j, NLESegmentAIMatting nLESegmentAIMatting);

    public static final native int NLESegmentAIMatting_old_getBlendMode(long j, NLESegmentAIMatting nLESegmentAIMatting);

    public static final native boolean NLESegmentAIMatting_old_getDisableDownSampleForBach(long j, NLESegmentAIMatting nLESegmentAIMatting);

    public static final native boolean NLESegmentAIMatting_old_getDisableSaveCacheInCompile(long j, NLESegmentAIMatting nLESegmentAIMatting);

    public static final native boolean NLESegmentAIMatting_old_getMarkBachReturnCrop(long j, NLESegmentAIMatting nLESegmentAIMatting);

    public static final native boolean NLESegmentAIMatting_old_getMarkFeatureSaliency(long j, NLESegmentAIMatting nLESegmentAIMatting);

    public static final native boolean NLESegmentAIMatting_old_getMattingAdjust(long j, NLESegmentAIMatting nLESegmentAIMatting);

    public static final native String NLESegmentAIMatting_old_getMattingTag(long j, NLESegmentAIMatting nLESegmentAIMatting);

    public static final native int NLESegmentAIMatting_old_getMattingType(long j, NLESegmentAIMatting nLESegmentAIMatting);

    public static final native String NLESegmentAIMatting_old_getWorkSpace(long j, NLESegmentAIMatting nLESegmentAIMatting);

    public static final native boolean NLESegmentAIMatting_old_hasAiMattingCilpEnd(long j, NLESegmentAIMatting nLESegmentAIMatting);

    public static final native boolean NLESegmentAIMatting_old_hasAiMattingCilpStart(long j, NLESegmentAIMatting nLESegmentAIMatting);

    public static final native boolean NLESegmentAIMatting_old_hasArcherStrategy(long j, NLESegmentAIMatting nLESegmentAIMatting);

    public static final native boolean NLESegmentAIMatting_old_hasBlendBackGroundColor(long j, NLESegmentAIMatting nLESegmentAIMatting);

    public static final native boolean NLESegmentAIMatting_old_hasBlendMode(long j, NLESegmentAIMatting nLESegmentAIMatting);

    public static final native boolean NLESegmentAIMatting_old_hasDisableDownSampleForBach(long j, NLESegmentAIMatting nLESegmentAIMatting);

    public static final native boolean NLESegmentAIMatting_old_hasDisableSaveCacheInCompile(long j, NLESegmentAIMatting nLESegmentAIMatting);

    public static final native boolean NLESegmentAIMatting_old_hasMarkBachReturnCrop(long j, NLESegmentAIMatting nLESegmentAIMatting);

    public static final native boolean NLESegmentAIMatting_old_hasMarkFeatureSaliency(long j, NLESegmentAIMatting nLESegmentAIMatting);

    public static final native boolean NLESegmentAIMatting_old_hasMattingAdjust(long j, NLESegmentAIMatting nLESegmentAIMatting);

    public static final native boolean NLESegmentAIMatting_old_hasMattingTag(long j, NLESegmentAIMatting nLESegmentAIMatting);

    public static final native boolean NLESegmentAIMatting_old_hasMattingType(long j, NLESegmentAIMatting nLESegmentAIMatting);

    public static final native boolean NLESegmentAIMatting_old_hasWorkSpace(long j, NLESegmentAIMatting nLESegmentAIMatting);

    public static final native void NLESegmentAIMatting_old_setAiMattingCilpEnd(long j, NLESegmentAIMatting nLESegmentAIMatting, long j2);

    public static final native void NLESegmentAIMatting_old_setAiMattingCilpStart(long j, NLESegmentAIMatting nLESegmentAIMatting, long j2);

    public static final native void NLESegmentAIMatting_old_setArcherStrategy(long j, NLESegmentAIMatting nLESegmentAIMatting, int i);

    public static final native void NLESegmentAIMatting_old_setBlendBackGroundColor(long j, NLESegmentAIMatting nLESegmentAIMatting, int i);

    public static final native void NLESegmentAIMatting_old_setBlendMode(long j, NLESegmentAIMatting nLESegmentAIMatting, int i);

    public static final native void NLESegmentAIMatting_old_setDisableDownSampleForBach(long j, NLESegmentAIMatting nLESegmentAIMatting, boolean z);

    public static final native void NLESegmentAIMatting_old_setDisableSaveCacheInCompile(long j, NLESegmentAIMatting nLESegmentAIMatting, boolean z);

    public static final native void NLESegmentAIMatting_old_setMarkBachReturnCrop(long j, NLESegmentAIMatting nLESegmentAIMatting, boolean z);

    public static final native void NLESegmentAIMatting_old_setMarkFeatureSaliency(long j, NLESegmentAIMatting nLESegmentAIMatting, boolean z);

    public static final native void NLESegmentAIMatting_old_setMattingAdjust(long j, NLESegmentAIMatting nLESegmentAIMatting, boolean z);

    public static final native void NLESegmentAIMatting_old_setMattingTag(long j, NLESegmentAIMatting nLESegmentAIMatting, String str);

    public static final native void NLESegmentAIMatting_old_setMattingType(long j, NLESegmentAIMatting nLESegmentAIMatting, int i);

    public static final native void NLESegmentAIMatting_old_setWorkSpace(long j, NLESegmentAIMatting nLESegmentAIMatting, String str);

    public static final native void NLESegmentAIMatting_setInteractiveTime(long j, NLESegmentAIMatting nLESegmentAIMatting, ArrayList arrayList);

    public static final native void NLESegmentAIMatting_setResourceAiMatting(long j, NLESegmentAIMatting nLESegmentAIMatting, long j2, NLEResourceNode nLEResourceNode);

    public static final native void NLESegmentAIMatting_setResourceAlgorithm(long j, NLESegmentAIMatting nLESegmentAIMatting, long j2, NLEResourceNode nLEResourceNode);

    public static final native long NLESegmentAdjustEnhancementFilter_SWIGSmartPtrUpcast(long j);

    public static final native long NLESegmentAdjustEnhancementFilter_clone(long j, NLESegmentAdjustEnhancementFilter nLESegmentAdjustEnhancementFilter);

    public static final native long NLESegmentAdjustEnhancementFilter_dynamicCast(long j, NLENode nLENode);

    public static final native ArrayList NLESegmentAdjustEnhancementFilter_old_getAdjustmentResourceIntensities(long j, NLESegmentAdjustEnhancementFilter nLESegmentAdjustEnhancementFilter);

    public static final native ArrayList NLESegmentAdjustEnhancementFilter_old_getAdjustmentResourcePaths(long j, NLESegmentAdjustEnhancementFilter nLESegmentAdjustEnhancementFilter);

    public static final native ArrayList NLESegmentAdjustEnhancementFilter_old_getAdjustmentTypes(long j, NLESegmentAdjustEnhancementFilter nLESegmentAdjustEnhancementFilter);

    public static final native boolean NLESegmentAdjustEnhancementFilter_old_hasAdjustmentResourceIntensities(long j, NLESegmentAdjustEnhancementFilter nLESegmentAdjustEnhancementFilter);

    public static final native boolean NLESegmentAdjustEnhancementFilter_old_hasAdjustmentResourcePaths(long j, NLESegmentAdjustEnhancementFilter nLESegmentAdjustEnhancementFilter);

    public static final native boolean NLESegmentAdjustEnhancementFilter_old_hasAdjustmentTypes(long j, NLESegmentAdjustEnhancementFilter nLESegmentAdjustEnhancementFilter);

    public static final native void NLESegmentAdjustEnhancementFilter_old_setAdjustmentResourceIntensities(long j, NLESegmentAdjustEnhancementFilter nLESegmentAdjustEnhancementFilter, ArrayList arrayList);

    public static final native void NLESegmentAdjustEnhancementFilter_old_setAdjustmentResourcePaths(long j, NLESegmentAdjustEnhancementFilter nLESegmentAdjustEnhancementFilter, ArrayList arrayList);

    public static final native void NLESegmentAdjustEnhancementFilter_old_setAdjustmentTypes(long j, NLESegmentAdjustEnhancementFilter nLESegmentAdjustEnhancementFilter, ArrayList arrayList);

    public static final native long NLESegmentAudioEffectAdjustFilter_SWIGSmartPtrUpcast(long j);

    public static final native void NLESegmentAudioEffectAdjustFilter_addAdjustInfo(long j, NLESegmentAudioEffectAdjustFilter nLESegmentAudioEffectAdjustFilter, long j2, NLEAudioEffectAdjustParamsInfo nLEAudioEffectAdjustParamsInfo);

    public static final native void NLESegmentAudioEffectAdjustFilter_clearAdjustInfo(long j, NLESegmentAudioEffectAdjustFilter nLESegmentAudioEffectAdjustFilter);

    public static final native long NLESegmentAudioEffectAdjustFilter_clone(long j, NLESegmentAudioEffectAdjustFilter nLESegmentAudioEffectAdjustFilter);

    public static final native long NLESegmentAudioEffectAdjustFilter_dynamicCast(long j, NLENode nLENode);

    public static final native ArrayList NLESegmentAudioEffectAdjustFilter_getAdjustInfos(long j, NLESegmentAudioEffectAdjustFilter nLESegmentAudioEffectAdjustFilter);

    public static final native boolean NLESegmentAudioEffectAdjustFilter_old_getUseAutomation(long j, NLESegmentAudioEffectAdjustFilter nLESegmentAudioEffectAdjustFilter);

    public static final native boolean NLESegmentAudioEffectAdjustFilter_old_hasUseAutomation(long j, NLESegmentAudioEffectAdjustFilter nLESegmentAudioEffectAdjustFilter);

    public static final native void NLESegmentAudioEffectAdjustFilter_old_setUseAutomation(long j, NLESegmentAudioEffectAdjustFilter nLESegmentAudioEffectAdjustFilter, boolean z);

    public static final native boolean NLESegmentAudioEffectAdjustFilter_removeAdjustInfo(long j, NLESegmentAudioEffectAdjustFilter nLESegmentAudioEffectAdjustFilter, long j2, NLEAudioEffectAdjustParamsInfo nLEAudioEffectAdjustParamsInfo);

    public static final native long NLESegmentAudioFadeFilter_SWIGSmartPtrUpcast(long j);

    public static final native long NLESegmentAudioFadeFilter_clone(long j, NLESegmentAudioFadeFilter nLESegmentAudioFadeFilter);

    public static final native long NLESegmentAudioFadeFilter_dynamicCast(long j, NLENode nLENode);

    public static final native long NLESegmentAudioFadeFilter_old_getFadeInLength(long j, NLESegmentAudioFadeFilter nLESegmentAudioFadeFilter);

    public static final native long NLESegmentAudioFadeFilter_old_getFadeOutLength(long j, NLESegmentAudioFadeFilter nLESegmentAudioFadeFilter);

    public static final native boolean NLESegmentAudioFadeFilter_old_hasFadeInLength(long j, NLESegmentAudioFadeFilter nLESegmentAudioFadeFilter);

    public static final native boolean NLESegmentAudioFadeFilter_old_hasFadeOutLength(long j, NLESegmentAudioFadeFilter nLESegmentAudioFadeFilter);

    public static final native void NLESegmentAudioFadeFilter_old_setFadeInLength(long j, NLESegmentAudioFadeFilter nLESegmentAudioFadeFilter, long j2);

    public static final native void NLESegmentAudioFadeFilter_old_setFadeOutLength(long j, NLESegmentAudioFadeFilter nLESegmentAudioFadeFilter, long j2);

    public static final native long NLESegmentAudioLoudnessBalanceFilter_SWIGSmartPtrUpcast(long j);

    public static final native long NLESegmentAudioLoudnessBalanceFilter_clone(long j, NLESegmentAudioLoudnessBalanceFilter nLESegmentAudioLoudnessBalanceFilter);

    public static final native long NLESegmentAudioLoudnessBalanceFilter_dynamicCast(long j, NLENode nLENode);

    public static final native double NLESegmentAudioLoudnessBalanceFilter_old_getAvgLoudness(long j, NLESegmentAudioLoudnessBalanceFilter nLESegmentAudioLoudnessBalanceFilter);

    public static final native double NLESegmentAudioLoudnessBalanceFilter_old_getPeakLoudness(long j, NLESegmentAudioLoudnessBalanceFilter nLESegmentAudioLoudnessBalanceFilter);

    public static final native double NLESegmentAudioLoudnessBalanceFilter_old_getTargetLoudness(long j, NLESegmentAudioLoudnessBalanceFilter nLESegmentAudioLoudnessBalanceFilter);

    public static final native boolean NLESegmentAudioLoudnessBalanceFilter_old_hasAvgLoudness(long j, NLESegmentAudioLoudnessBalanceFilter nLESegmentAudioLoudnessBalanceFilter);

    public static final native boolean NLESegmentAudioLoudnessBalanceFilter_old_hasPeakLoudness(long j, NLESegmentAudioLoudnessBalanceFilter nLESegmentAudioLoudnessBalanceFilter);

    public static final native boolean NLESegmentAudioLoudnessBalanceFilter_old_hasTargetLoudness(long j, NLESegmentAudioLoudnessBalanceFilter nLESegmentAudioLoudnessBalanceFilter);

    public static final native void NLESegmentAudioLoudnessBalanceFilter_old_setAvgLoudness(long j, NLESegmentAudioLoudnessBalanceFilter nLESegmentAudioLoudnessBalanceFilter, double d);

    public static final native void NLESegmentAudioLoudnessBalanceFilter_old_setPeakLoudness(long j, NLESegmentAudioLoudnessBalanceFilter nLESegmentAudioLoudnessBalanceFilter, double d);

    public static final native void NLESegmentAudioLoudnessBalanceFilter_old_setTargetLoudness(long j, NLESegmentAudioLoudnessBalanceFilter nLESegmentAudioLoudnessBalanceFilter, double d);

    public static final native long NLESegmentAudioMatrixFilter_SWIGSmartPtrUpcast(long j);

    public static final native long NLESegmentAudioMatrixFilter_clone(long j, NLESegmentAudioMatrixFilter nLESegmentAudioMatrixFilter);

    public static final native long NLESegmentAudioMatrixFilter_dynamicCast(long j, NLENode nLENode);

    public static final native String NLESegmentAudioMatrixFilter_old_getSamiParam(long j, NLESegmentAudioMatrixFilter nLESegmentAudioMatrixFilter);

    public static final native boolean NLESegmentAudioMatrixFilter_old_hasSamiParam(long j, NLESegmentAudioMatrixFilter nLESegmentAudioMatrixFilter);

    public static final native void NLESegmentAudioMatrixFilter_old_setSamiParam(long j, NLESegmentAudioMatrixFilter nLESegmentAudioMatrixFilter, String str);

    public static final native long NLESegmentAudioSamiFilter_SWIGSmartPtrUpcast(long j);

    public static final native int NLESegmentAudioSamiFilter_TYPE_CE_DENOISE_get();

    public static final native int NLESegmentAudioSamiFilter_TYPE_DENOISE_V2_SPEECH44k_get();

    public static final native int NLESegmentAudioSamiFilter_TYPE_DENOISE_V2_get();

    public static final native int NLESegmentAudioSamiFilter_TYPE_DENOISE_V3_get();

    public static final native int NLESegmentAudioSamiFilter_TYPE_FTGRUE_NOISE_get();

    public static final native int NLESegmentAudioSamiFilter_TYPE_TCNDE_NOISE_get();

    public static final native long NLESegmentAudioSamiFilter_clone(long j, NLESegmentAudioSamiFilter nLESegmentAudioSamiFilter);

    public static final native long NLESegmentAudioSamiFilter_dynamicCast(long j, NLENode nLENode);

    public static final native boolean NLESegmentAudioSamiFilter_old_getEnableSNR(long j, NLESegmentAudioSamiFilter nLESegmentAudioSamiFilter);

    public static final native String NLESegmentAudioSamiFilter_old_getSamiCreateConfigInfo(long j, NLESegmentAudioSamiFilter nLESegmentAudioSamiFilter);

    public static final native String NLESegmentAudioSamiFilter_old_getSamiDenoiseLevel(long j, NLESegmentAudioSamiFilter nLESegmentAudioSamiFilter);

    public static final native String NLESegmentAudioSamiFilter_old_getSamiParam(long j, NLESegmentAudioSamiFilter nLESegmentAudioSamiFilter);

    public static final native String NLESegmentAudioSamiFilter_old_getSamiSnrFilePath(long j, NLESegmentAudioSamiFilter nLESegmentAudioSamiFilter);

    public static final native String NLESegmentAudioSamiFilter_old_getSamiSnrThreshold(long j, NLESegmentAudioSamiFilter nLESegmentAudioSamiFilter);

    public static final native int NLESegmentAudioSamiFilter_old_getSamiType(long j, NLESegmentAudioSamiFilter nLESegmentAudioSamiFilter);

    public static final native boolean NLESegmentAudioSamiFilter_old_hasEnableSNR(long j, NLESegmentAudioSamiFilter nLESegmentAudioSamiFilter);

    public static final native boolean NLESegmentAudioSamiFilter_old_hasSamiCreateConfigInfo(long j, NLESegmentAudioSamiFilter nLESegmentAudioSamiFilter);

    public static final native boolean NLESegmentAudioSamiFilter_old_hasSamiDenoiseLevel(long j, NLESegmentAudioSamiFilter nLESegmentAudioSamiFilter);

    public static final native boolean NLESegmentAudioSamiFilter_old_hasSamiParam(long j, NLESegmentAudioSamiFilter nLESegmentAudioSamiFilter);

    public static final native boolean NLESegmentAudioSamiFilter_old_hasSamiSnrFilePath(long j, NLESegmentAudioSamiFilter nLESegmentAudioSamiFilter);

    public static final native boolean NLESegmentAudioSamiFilter_old_hasSamiSnrThreshold(long j, NLESegmentAudioSamiFilter nLESegmentAudioSamiFilter);

    public static final native boolean NLESegmentAudioSamiFilter_old_hasSamiType(long j, NLESegmentAudioSamiFilter nLESegmentAudioSamiFilter);

    public static final native void NLESegmentAudioSamiFilter_old_setEnableSNR(long j, NLESegmentAudioSamiFilter nLESegmentAudioSamiFilter, boolean z);

    public static final native void NLESegmentAudioSamiFilter_old_setSamiCreateConfigInfo(long j, NLESegmentAudioSamiFilter nLESegmentAudioSamiFilter, String str);

    public static final native void NLESegmentAudioSamiFilter_old_setSamiDenoiseLevel(long j, NLESegmentAudioSamiFilter nLESegmentAudioSamiFilter, String str);

    public static final native void NLESegmentAudioSamiFilter_old_setSamiParam(long j, NLESegmentAudioSamiFilter nLESegmentAudioSamiFilter, String str);

    public static final native void NLESegmentAudioSamiFilter_old_setSamiSnrFilePath(long j, NLESegmentAudioSamiFilter nLESegmentAudioSamiFilter, String str);

    public static final native void NLESegmentAudioSamiFilter_old_setSamiSnrThreshold(long j, NLESegmentAudioSamiFilter nLESegmentAudioSamiFilter, String str);

    public static final native void NLESegmentAudioSamiFilter_old_setSamiType(long j, NLESegmentAudioSamiFilter nLESegmentAudioSamiFilter, int i);

    public static final native long NLESegmentAudioVolumeFilter_SWIGSmartPtrUpcast(long j);

    public static final native long NLESegmentAudioVolumeFilter_clone(long j, NLESegmentAudioVolumeFilter nLESegmentAudioVolumeFilter);

    public static final native long NLESegmentAudioVolumeFilter_dynamicCast(long j, NLENode nLENode);

    public static final native double NLESegmentAudioVolumeFilter_old_getBalancedGain(long j, NLESegmentAudioVolumeFilter nLESegmentAudioVolumeFilter);

    public static final native double NLESegmentAudioVolumeFilter_old_getDbRange(long j, NLESegmentAudioVolumeFilter nLESegmentAudioVolumeFilter);

    public static final native float NLESegmentAudioVolumeFilter_old_getVolume(long j, NLESegmentAudioVolumeFilter nLESegmentAudioVolumeFilter);

    public static final native boolean NLESegmentAudioVolumeFilter_old_hasBalancedGain(long j, NLESegmentAudioVolumeFilter nLESegmentAudioVolumeFilter);

    public static final native boolean NLESegmentAudioVolumeFilter_old_hasDbRange(long j, NLESegmentAudioVolumeFilter nLESegmentAudioVolumeFilter);

    public static final native boolean NLESegmentAudioVolumeFilter_old_hasVolume(long j, NLESegmentAudioVolumeFilter nLESegmentAudioVolumeFilter);

    public static final native void NLESegmentAudioVolumeFilter_old_setBalancedGain(long j, NLESegmentAudioVolumeFilter nLESegmentAudioVolumeFilter, double d);

    public static final native void NLESegmentAudioVolumeFilter_old_setDbRange(long j, NLESegmentAudioVolumeFilter nLESegmentAudioVolumeFilter, double d);

    public static final native void NLESegmentAudioVolumeFilter_old_setVolume(long j, NLESegmentAudioVolumeFilter nLESegmentAudioVolumeFilter, float f);

    public static final native int NLESegmentAudio_REPEAT_INFINITE_get();

    public static final native int NLESegmentAudio_REPEAT_NORMAL_get();

    public static final native long NLESegmentAudio_SWIGSmartPtrUpcast(long j);

    public static final native void NLESegmentAudio_addCurveSpeedPoint(long j, NLESegmentAudio nLESegmentAudio, long j2, NLEPoint nLEPoint);

    public static final native void NLESegmentAudio_addSegCurveSpeedPoint(long j, NLESegmentAudio nLESegmentAudio, long j2, NLEPoint nLEPoint);

    public static final native String NLESegmentAudio_changerToEffectJson(long j, NLESegmentAudio nLESegmentAudio);

    public static final native void NLESegmentAudio_clearCurveSpeedPoint(long j, NLESegmentAudio nLESegmentAudio);

    public static final native void NLESegmentAudio_clearSegCurveSpeedPoint(long j, NLESegmentAudio nLESegmentAudio);

    public static final native long NLESegmentAudio_clone(long j, NLESegmentAudio nLESegmentAudio);

    public static final native long NLESegmentAudio_dynamicCast(long j, NLENode nLENode);

    public static final native long NLESegmentAudio_getAVFile(long j, NLESegmentAudio nLESegmentAudio);

    public static final native float NLESegmentAudio_getAbsSpeed(long j, NLESegmentAudio nLESegmentAudio);

    public static final native long NLESegmentAudio_getCurveActionBeam(long j, NLESegmentAudio nLESegmentAudio);

    public static final native double NLESegmentAudio_getCurveAveSpeed(long j, NLESegmentAudio nLESegmentAudio);

    public static final native ArrayList NLESegmentAudio_getCurveSpeedPoints(long j, NLESegmentAudio nLESegmentAudio);

    public static final native long NLESegmentAudio_getDuration(long j, NLESegmentAudio nLESegmentAudio);

    public static final native long NLESegmentAudio_getDurationWithoutCurveSpeed(long j, NLESegmentAudio nLESegmentAudio);

    public static final native long NLESegmentAudio_getPlayResource(long j, NLESegmentAudio nLESegmentAudio);

    public static final native long NLESegmentAudio_getRawDuration(long j, NLESegmentAudio nLESegmentAudio);

    public static final native long NLESegmentAudio_getResource(long j, NLESegmentAudio nLESegmentAudio);

    public static final native long NLESegmentAudio_getReversedAVFile(long j, NLESegmentAudio nLESegmentAudio);

    public static final native boolean NLESegmentAudio_getRewind(long j, NLESegmentAudio nLESegmentAudio);

    public static final native ArrayList NLESegmentAudio_getSegCurveSpeedPoints(long j, NLESegmentAudio nLESegmentAudio);

    public static final native ArrayList NLESegmentAudio_getSeqCurveSpeedPoints(long j, NLESegmentAudio nLESegmentAudio);

    public static final native double NLESegmentAudio_old_getBalancedGain(long j, NLESegmentAudio nLESegmentAudio);

    public static final native int NLESegmentAudio_old_getChanger(long j, NLESegmentAudio nLESegmentAudio);

    public static final native int NLESegmentAudio_old_getCurveSpeedType(long j, NLESegmentAudio nLESegmentAudio);

    public static final native double NLESegmentAudio_old_getDbRange(long j, NLESegmentAudio nLESegmentAudio);

    public static final native String NLESegmentAudio_old_getDecryptionKey(long j, NLESegmentAudio nLESegmentAudio);

    public static final native long NLESegmentAudio_old_getFadeInLength(long j, NLESegmentAudio nLESegmentAudio);

    public static final native long NLESegmentAudio_old_getFadeOutLength(long j, NLESegmentAudio nLESegmentAudio);

    public static final native float NLESegmentAudio_old_getInitialVolume(long j, NLESegmentAudio nLESegmentAudio);

    public static final native boolean NLESegmentAudio_old_getKeepTone(long j, NLESegmentAudio nLESegmentAudio);

    public static final native int NLESegmentAudio_old_getRepeatCount(long j, NLESegmentAudio nLESegmentAudio);

    public static final native float NLESegmentAudio_old_getSpeed(long j, NLESegmentAudio nLESegmentAudio);

    public static final native long NLESegmentAudio_old_getTimeClipEnd(long j, NLESegmentAudio nLESegmentAudio);

    public static final native long NLESegmentAudio_old_getTimeClipStart(long j, NLESegmentAudio nLESegmentAudio);

    public static final native float NLESegmentAudio_old_getVolume(long j, NLESegmentAudio nLESegmentAudio);

    public static final native boolean NLESegmentAudio_old_hasBalancedGain(long j, NLESegmentAudio nLESegmentAudio);

    public static final native boolean NLESegmentAudio_old_hasChanger(long j, NLESegmentAudio nLESegmentAudio);

    public static final native boolean NLESegmentAudio_old_hasCurveSpeedType(long j, NLESegmentAudio nLESegmentAudio);

    public static final native boolean NLESegmentAudio_old_hasDbRange(long j, NLESegmentAudio nLESegmentAudio);

    public static final native boolean NLESegmentAudio_old_hasDecryptionKey(long j, NLESegmentAudio nLESegmentAudio);

    public static final native boolean NLESegmentAudio_old_hasFadeInLength(long j, NLESegmentAudio nLESegmentAudio);

    public static final native boolean NLESegmentAudio_old_hasFadeOutLength(long j, NLESegmentAudio nLESegmentAudio);

    public static final native boolean NLESegmentAudio_old_hasInitialVolume(long j, NLESegmentAudio nLESegmentAudio);

    public static final native boolean NLESegmentAudio_old_hasKeepTone(long j, NLESegmentAudio nLESegmentAudio);

    public static final native boolean NLESegmentAudio_old_hasRepeatCount(long j, NLESegmentAudio nLESegmentAudio);

    public static final native boolean NLESegmentAudio_old_hasSpeed(long j, NLESegmentAudio nLESegmentAudio);

    public static final native boolean NLESegmentAudio_old_hasTimeClipEnd(long j, NLESegmentAudio nLESegmentAudio);

    public static final native boolean NLESegmentAudio_old_hasTimeClipStart(long j, NLESegmentAudio nLESegmentAudio);

    public static final native boolean NLESegmentAudio_old_hasVolume(long j, NLESegmentAudio nLESegmentAudio);

    public static final native void NLESegmentAudio_old_setBalancedGain(long j, NLESegmentAudio nLESegmentAudio, double d);

    public static final native void NLESegmentAudio_old_setChanger(long j, NLESegmentAudio nLESegmentAudio, int i);

    public static final native void NLESegmentAudio_old_setCurveSpeedType(long j, NLESegmentAudio nLESegmentAudio, int i);

    public static final native void NLESegmentAudio_old_setDbRange(long j, NLESegmentAudio nLESegmentAudio, double d);

    public static final native void NLESegmentAudio_old_setDecryptionKey(long j, NLESegmentAudio nLESegmentAudio, String str);

    public static final native void NLESegmentAudio_old_setFadeInLength(long j, NLESegmentAudio nLESegmentAudio, long j2);

    public static final native void NLESegmentAudio_old_setFadeOutLength(long j, NLESegmentAudio nLESegmentAudio, long j2);

    public static final native void NLESegmentAudio_old_setInitialVolume(long j, NLESegmentAudio nLESegmentAudio, float f);

    public static final native void NLESegmentAudio_old_setKeepTone(long j, NLESegmentAudio nLESegmentAudio, boolean z);

    public static final native void NLESegmentAudio_old_setRepeatCount(long j, NLESegmentAudio nLESegmentAudio, int i);

    public static final native void NLESegmentAudio_old_setSpeed(long j, NLESegmentAudio nLESegmentAudio, float f);

    public static final native void NLESegmentAudio_old_setTimeClipEnd(long j, NLESegmentAudio nLESegmentAudio, long j2);

    public static final native void NLESegmentAudio_old_setTimeClipStart(long j, NLESegmentAudio nLESegmentAudio, long j2);

    public static final native void NLESegmentAudio_old_setVolume(long j, NLESegmentAudio nLESegmentAudio, float f);

    public static final native boolean NLESegmentAudio_removeCurveSpeedPoint(long j, NLESegmentAudio nLESegmentAudio, long j2, NLEPoint nLEPoint);

    public static final native boolean NLESegmentAudio_removeSegCurveSpeedPoint(long j, NLESegmentAudio nLESegmentAudio, long j2, NLEPoint nLEPoint);

    public static final native void NLESegmentAudio_setAVFile(long j, NLESegmentAudio nLESegmentAudio, long j2, NLEResourceAV nLEResourceAV);

    public static final native void NLESegmentAudio_setAbsSpeed(long j, NLESegmentAudio nLESegmentAudio, float f);

    public static final native void NLESegmentAudio_setCurveActionBeam(long j, NLESegmentAudio nLESegmentAudio, long j2, NLECurveActionBeam nLECurveActionBeam);

    public static final native void NLESegmentAudio_setCurveSpeedPoints(long j, NLESegmentAudio nLESegmentAudio, ArrayList arrayList);

    public static final native void NLESegmentAudio_setReversedAVFile(long j, NLESegmentAudio nLESegmentAudio, long j2, NLEResourceAV nLEResourceAV);

    public static final native void NLESegmentAudio_setRewind(long j, NLESegmentAudio nLESegmentAudio, boolean z);

    public static final native void NLESegmentAudio_setSegCurveSpeedPoints(long j, NLESegmentAudio nLESegmentAudio, ArrayList arrayList);

    public static final native long NLESegmentAutoFillFrame_SWIGSmartPtrUpcast(long j);

    public static final native long NLESegmentAutoFillFrame_clone(long j, NLESegmentAutoFillFrame nLESegmentAutoFillFrame);

    public static final native long NLESegmentAutoFillFrame_dynamicCast(long j, NLENode nLENode);

    public static final native long NLESegmentAutoFillFrame_getEffectSDKAutoFillFrame(long j, NLESegmentAutoFillFrame nLESegmentAutoFillFrame);

    public static final native long NLESegmentAutoFillFrame_getResource(long j, NLESegmentAutoFillFrame nLESegmentAutoFillFrame);

    public static final native float NLESegmentAutoFillFrame_old_getAlgScale(long j, NLESegmentAutoFillFrame nLESegmentAutoFillFrame);

    public static final native int NLESegmentAutoFillFrame_old_getAutoFillAlgType(long j, NLESegmentAutoFillFrame nLESegmentAutoFillFrame);

    public static final native boolean NLESegmentAutoFillFrame_old_hasAlgScale(long j, NLESegmentAutoFillFrame nLESegmentAutoFillFrame);

    public static final native boolean NLESegmentAutoFillFrame_old_hasAutoFillAlgType(long j, NLESegmentAutoFillFrame nLESegmentAutoFillFrame);

    public static final native void NLESegmentAutoFillFrame_old_setAlgScale(long j, NLESegmentAutoFillFrame nLESegmentAutoFillFrame, float f);

    public static final native void NLESegmentAutoFillFrame_old_setAutoFillAlgType(long j, NLESegmentAutoFillFrame nLESegmentAutoFillFrame, int i);

    public static final native void NLESegmentAutoFillFrame_setEffectSDKAutoFillFrame(long j, NLESegmentAutoFillFrame nLESegmentAutoFillFrame, long j2, NLEResourceNode nLEResourceNode);

    public static final native long NLESegmentBrickEffect_SWIGSmartPtrUpcast(long j);

    public static final native long NLESegmentBrickEffect_clone(long j, NLESegmentBrickEffect nLESegmentBrickEffect);

    public static final native long NLESegmentBrickEffect_dynamicCast(long j, NLENode nLENode);

    public static final native long NLESegmentBrickEffect_getEffectSDKEffect(long j, NLESegmentBrickEffect nLESegmentBrickEffect);

    public static final native long NLESegmentBrickEffect_getResource(long j, NLESegmentBrickEffect nLESegmentBrickEffect);

    public static final native long NLESegmentBrickEffect_getShapeDataRes(long j, NLESegmentBrickEffect nLESegmentBrickEffect);

    public static final native int NLESegmentBrickEffect_old_getBrickType(long j, NLESegmentBrickEffect nLESegmentBrickEffect);

    public static final native String NLESegmentBrickEffect_old_getEffectJsonParam(long j, NLESegmentBrickEffect nLESegmentBrickEffect);

    public static final native boolean NLESegmentBrickEffect_old_hasBrickType(long j, NLESegmentBrickEffect nLESegmentBrickEffect);

    public static final native boolean NLESegmentBrickEffect_old_hasEffectJsonParam(long j, NLESegmentBrickEffect nLESegmentBrickEffect);

    public static final native void NLESegmentBrickEffect_old_setBrickType(long j, NLESegmentBrickEffect nLESegmentBrickEffect, int i);

    public static final native void NLESegmentBrickEffect_old_setEffectJsonParam(long j, NLESegmentBrickEffect nLESegmentBrickEffect, String str);

    public static final native void NLESegmentBrickEffect_setEffectSDKEffect(long j, NLESegmentBrickEffect nLESegmentBrickEffect, long j2, NLEResourceNode nLEResourceNode);

    public static final native void NLESegmentBrickEffect_setShapeDataRes(long j, NLESegmentBrickEffect nLESegmentBrickEffect, long j2, NLEResourceNode nLEResourceNode);

    public static final native long NLESegmentBrushSticker_SWIGSmartPtrUpcast(long j);

    public static final native long NLESegmentBrushSticker_clone(long j, NLESegmentBrushSticker nLESegmentBrushSticker);

    public static final native long NLESegmentBrushSticker_dynamicCast(long j, NLENode nLENode);

    public static final native long NLESegmentBrushSticker_getBrushTouchPoint(long j, NLESegmentBrushSticker nLESegmentBrushSticker);

    public static final native String NLESegmentBrushSticker_old_getBrushCachePath(long j, NLESegmentBrushSticker nLESegmentBrushSticker);

    public static final native String NLESegmentBrushSticker_old_getBrushInitParam(long j, NLESegmentBrushSticker nLESegmentBrushSticker);

    public static final native int NLESegmentBrushSticker_old_getBrushMultiUndo(long j, NLESegmentBrushSticker nLESegmentBrushSticker);

    public static final native int NLESegmentBrushSticker_old_getBrushOption(long j, NLESegmentBrushSticker nLESegmentBrushSticker);

    public static final native String NLESegmentBrushSticker_old_getBrushParam(long j, NLESegmentBrushSticker nLESegmentBrushSticker);

    public static final native String NLESegmentBrushSticker_old_getBrushPath(long j, NLESegmentBrushSticker nLESegmentBrushSticker);

    public static final native int NLESegmentBrushSticker_old_getBrushUndoCount(long j, NLESegmentBrushSticker nLESegmentBrushSticker);

    public static final native int NLESegmentBrushSticker_old_getUpdateMode(long j, NLESegmentBrushSticker nLESegmentBrushSticker);

    public static final native boolean NLESegmentBrushSticker_old_hasBrushCachePath(long j, NLESegmentBrushSticker nLESegmentBrushSticker);

    public static final native boolean NLESegmentBrushSticker_old_hasBrushInitParam(long j, NLESegmentBrushSticker nLESegmentBrushSticker);

    public static final native boolean NLESegmentBrushSticker_old_hasBrushMultiUndo(long j, NLESegmentBrushSticker nLESegmentBrushSticker);

    public static final native boolean NLESegmentBrushSticker_old_hasBrushOption(long j, NLESegmentBrushSticker nLESegmentBrushSticker);

    public static final native boolean NLESegmentBrushSticker_old_hasBrushParam(long j, NLESegmentBrushSticker nLESegmentBrushSticker);

    public static final native boolean NLESegmentBrushSticker_old_hasBrushPath(long j, NLESegmentBrushSticker nLESegmentBrushSticker);

    public static final native boolean NLESegmentBrushSticker_old_hasBrushUndoCount(long j, NLESegmentBrushSticker nLESegmentBrushSticker);

    public static final native boolean NLESegmentBrushSticker_old_hasUpdateMode(long j, NLESegmentBrushSticker nLESegmentBrushSticker);

    public static final native void NLESegmentBrushSticker_old_setBrushCachePath(long j, NLESegmentBrushSticker nLESegmentBrushSticker, String str);

    public static final native void NLESegmentBrushSticker_old_setBrushInitParam(long j, NLESegmentBrushSticker nLESegmentBrushSticker, String str);

    public static final native void NLESegmentBrushSticker_old_setBrushMultiUndo(long j, NLESegmentBrushSticker nLESegmentBrushSticker, int i);

    public static final native void NLESegmentBrushSticker_old_setBrushOption(long j, NLESegmentBrushSticker nLESegmentBrushSticker, int i);

    public static final native void NLESegmentBrushSticker_old_setBrushParam(long j, NLESegmentBrushSticker nLESegmentBrushSticker, String str);

    public static final native void NLESegmentBrushSticker_old_setBrushPath(long j, NLESegmentBrushSticker nLESegmentBrushSticker, String str);

    public static final native void NLESegmentBrushSticker_old_setBrushUndoCount(long j, NLESegmentBrushSticker nLESegmentBrushSticker, int i);

    public static final native void NLESegmentBrushSticker_old_setUpdateMode(long j, NLESegmentBrushSticker nLESegmentBrushSticker, int i);

    public static final native void NLESegmentBrushSticker_setBrushTouchPoint(long j, NLESegmentBrushSticker nLESegmentBrushSticker, long j2, NLEPoint nLEPoint);

    public static final native long NLESegmentCherEffect_SWIGSmartPtrUpcast(long j);

    public static final native long NLESegmentCherEffect_clone(long j, NLESegmentCherEffect nLESegmentCherEffect);

    public static final native long NLESegmentCherEffect_dynamicCast(long j, NLENode nLENode);

    public static final native int NLESegmentCherEffect_getType(long j, NLESegmentCherEffect nLESegmentCherEffect);

    public static final native ArrayList NLESegmentCherEffect_old_getCherDuration(long j, NLESegmentCherEffect nLESegmentCherEffect);

    public static final native ArrayList NLESegmentCherEffect_old_getCherMatrix(long j, NLESegmentCherEffect nLESegmentCherEffect);

    public static final native boolean NLESegmentCherEffect_old_hasCherDuration(long j, NLESegmentCherEffect nLESegmentCherEffect);

    public static final native boolean NLESegmentCherEffect_old_hasCherMatrix(long j, NLESegmentCherEffect nLESegmentCherEffect);

    public static final native void NLESegmentCherEffect_old_setCherDuration(long j, NLESegmentCherEffect nLESegmentCherEffect, ArrayList arrayList);

    public static final native void NLESegmentCherEffect_old_setCherMatrix(long j, NLESegmentCherEffect nLESegmentCherEffect, ArrayList arrayList);

    public static final native long NLESegmentChromaChannel_SWIGSmartPtrUpcast(long j);

    public static final native long NLESegmentChromaChannel_clone(long j, NLESegmentChromaChannel nLESegmentChromaChannel);

    public static final native long NLESegmentChromaChannel_dynamicCast(long j, NLENode nLENode);

    public static final native long NLESegmentChromaChannel_getEffectSDKChroma(long j, NLESegmentChromaChannel nLESegmentChromaChannel);

    public static final native long NLESegmentChromaChannel_getResource(long j, NLESegmentChromaChannel nLESegmentChromaChannel);

    public static final native long NLESegmentChromaChannel_old_getColor(long j, NLESegmentChromaChannel nLESegmentChromaChannel);

    public static final native float NLESegmentChromaChannel_old_getIntensity(long j, NLESegmentChromaChannel nLESegmentChromaChannel);

    public static final native float NLESegmentChromaChannel_old_getShadow(long j, NLESegmentChromaChannel nLESegmentChromaChannel);

    public static final native boolean NLESegmentChromaChannel_old_hasColor(long j, NLESegmentChromaChannel nLESegmentChromaChannel);

    public static final native boolean NLESegmentChromaChannel_old_hasIntensity(long j, NLESegmentChromaChannel nLESegmentChromaChannel);

    public static final native boolean NLESegmentChromaChannel_old_hasShadow(long j, NLESegmentChromaChannel nLESegmentChromaChannel);

    public static final native void NLESegmentChromaChannel_old_setColor(long j, NLESegmentChromaChannel nLESegmentChromaChannel, long j2);

    public static final native void NLESegmentChromaChannel_old_setIntensity(long j, NLESegmentChromaChannel nLESegmentChromaChannel, float f);

    public static final native void NLESegmentChromaChannel_old_setShadow(long j, NLESegmentChromaChannel nLESegmentChromaChannel, float f);

    public static final native void NLESegmentChromaChannel_setEffectSDKChroma(long j, NLESegmentChromaChannel nLESegmentChromaChannel, long j2, NLEResourceNode nLEResourceNode);

    public static final native long NLESegmentColor_SWIGSmartPtrUpcast(long j);

    public static final native long NLESegmentColor_clone(long j, NLESegmentColor nLESegmentColor);

    public static final native long NLESegmentColor_dynamicCast(long j, NLENode nLENode);

    public static final native long NLESegmentColor_old_getColor(long j, NLESegmentColor nLESegmentColor);

    public static final native long NLESegmentColor_old_getHeight(long j, NLESegmentColor nLESegmentColor);

    public static final native long NLESegmentColor_old_getWidth(long j, NLESegmentColor nLESegmentColor);

    public static final native boolean NLESegmentColor_old_hasColor(long j, NLESegmentColor nLESegmentColor);

    public static final native boolean NLESegmentColor_old_hasHeight(long j, NLESegmentColor nLESegmentColor);

    public static final native boolean NLESegmentColor_old_hasWidth(long j, NLESegmentColor nLESegmentColor);

    public static final native void NLESegmentColor_old_setColor(long j, NLESegmentColor nLESegmentColor, long j2);

    public static final native void NLESegmentColor_old_setHeight(long j, NLESegmentColor nLESegmentColor, long j2);

    public static final native void NLESegmentColor_old_setWidth(long j, NLESegmentColor nLESegmentColor, long j2);

    public static final native long NLESegmentComposerFilter_SWIGSmartPtrUpcast(long j);

    public static final native void NLESegmentComposerFilter_addEffectNodeKeyValuePair(long j, NLESegmentComposerFilter nLESegmentComposerFilter, long j2, NLEStringFloatPair nLEStringFloatPair);

    public static final native void NLESegmentComposerFilter_addRenderCacheStrings(long j, NLESegmentComposerFilter nLESegmentComposerFilter, long j2, NLEStringStringPair nLEStringStringPair);

    public static final native void NLESegmentComposerFilter_addRenderCacheTextures(long j, NLESegmentComposerFilter nLESegmentComposerFilter, long j2, NLEStringStringPair nLEStringStringPair);

    public static final native void NLESegmentComposerFilter_clearEffectNodeKeyValuePair(long j, NLESegmentComposerFilter nLESegmentComposerFilter);

    public static final native void NLESegmentComposerFilter_clearRenderCacheStrings(long j, NLESegmentComposerFilter nLESegmentComposerFilter);

    public static final native void NLESegmentComposerFilter_clearRenderCacheTextures(long j, NLESegmentComposerFilter nLESegmentComposerFilter);

    public static final native long NLESegmentComposerFilter_clone(long j, NLESegmentComposerFilter nLESegmentComposerFilter);

    public static final native long NLESegmentComposerFilter_dynamicCast(long j, NLENode nLENode);

    public static final native ArrayList NLESegmentComposerFilter_getEffectNodeKeyValuePairs(long j, NLESegmentComposerFilter nLESegmentComposerFilter);

    public static final native ArrayList NLESegmentComposerFilter_getRenderCacheStringss(long j, NLESegmentComposerFilter nLESegmentComposerFilter);

    public static final native ArrayList NLESegmentComposerFilter_getRenderCacheTexturess(long j, NLESegmentComposerFilter nLESegmentComposerFilter);

    public static final native ArrayList NLESegmentComposerFilter_old_getEffectTags(long j, NLESegmentComposerFilter nLESegmentComposerFilter);

    public static final native boolean NLESegmentComposerFilter_old_getEnableRefactor(long j, NLESegmentComposerFilter nLESegmentComposerFilter);

    public static final native long NLESegmentComposerFilter_old_getFixedTime(long j, NLESegmentComposerFilter nLESegmentComposerFilter);

    public static final native boolean NLESegmentComposerFilter_old_getIsDynamic(long j, NLESegmentComposerFilter nLESegmentComposerFilter);

    public static final native ArrayList NLESegmentComposerFilter_old_getNodePaths(long j, NLESegmentComposerFilter nLESegmentComposerFilter);

    public static final native int NLESegmentComposerFilter_old_getStatus(long j, NLESegmentComposerFilter nLESegmentComposerFilter);

    public static final native boolean NLESegmentComposerFilter_old_getiOSOptUpdate(long j, NLESegmentComposerFilter nLESegmentComposerFilter);

    public static final native boolean NLESegmentComposerFilter_old_hasEffectTags(long j, NLESegmentComposerFilter nLESegmentComposerFilter);

    public static final native boolean NLESegmentComposerFilter_old_hasEnableRefactor(long j, NLESegmentComposerFilter nLESegmentComposerFilter);

    public static final native boolean NLESegmentComposerFilter_old_hasFixedTime(long j, NLESegmentComposerFilter nLESegmentComposerFilter);

    public static final native boolean NLESegmentComposerFilter_old_hasIsDynamic(long j, NLESegmentComposerFilter nLESegmentComposerFilter);

    public static final native boolean NLESegmentComposerFilter_old_hasNodePaths(long j, NLESegmentComposerFilter nLESegmentComposerFilter);

    public static final native boolean NLESegmentComposerFilter_old_hasStatus(long j, NLESegmentComposerFilter nLESegmentComposerFilter);

    public static final native boolean NLESegmentComposerFilter_old_hasiOSOptUpdate(long j, NLESegmentComposerFilter nLESegmentComposerFilter);

    public static final native void NLESegmentComposerFilter_old_setEffectTags(long j, NLESegmentComposerFilter nLESegmentComposerFilter, ArrayList arrayList);

    public static final native void NLESegmentComposerFilter_old_setEnableRefactor(long j, NLESegmentComposerFilter nLESegmentComposerFilter, boolean z);

    public static final native void NLESegmentComposerFilter_old_setFixedTime(long j, NLESegmentComposerFilter nLESegmentComposerFilter, long j2);

    public static final native void NLESegmentComposerFilter_old_setIsDynamic(long j, NLESegmentComposerFilter nLESegmentComposerFilter, boolean z);

    public static final native void NLESegmentComposerFilter_old_setNodePaths(long j, NLESegmentComposerFilter nLESegmentComposerFilter, ArrayList arrayList);

    public static final native void NLESegmentComposerFilter_old_setStatus(long j, NLESegmentComposerFilter nLESegmentComposerFilter, int i);

    public static final native void NLESegmentComposerFilter_old_setiOSOptUpdate(long j, NLESegmentComposerFilter nLESegmentComposerFilter, boolean z);

    public static final native boolean NLESegmentComposerFilter_removeEffectNodeKeyValuePair(long j, NLESegmentComposerFilter nLESegmentComposerFilter, long j2, NLEStringFloatPair nLEStringFloatPair);

    public static final native boolean NLESegmentComposerFilter_removeRenderCacheStrings(long j, NLESegmentComposerFilter nLESegmentComposerFilter, long j2, NLEStringStringPair nLEStringStringPair);

    public static final native boolean NLESegmentComposerFilter_removeRenderCacheTextures(long j, NLESegmentComposerFilter nLESegmentComposerFilter, long j2, NLEStringStringPair nLEStringStringPair);

    public static final native long NLESegmentComposite_SWIGSmartPtrUpcast(long j);

    public static final native long NLESegmentComposite_clone(long j, NLESegmentComposite nLESegmentComposite);

    public static final native long NLESegmentComposite_dynamicCast(long j, NLENode nLENode);

    public static final native long NLESegmentComposite_getCompositeResource(long j, NLESegmentComposite nLESegmentComposite);

    public static final native long NLESegmentComposite_old_getTimeClipEnd(long j, NLESegmentComposite nLESegmentComposite);

    public static final native long NLESegmentComposite_old_getTimeClipStart(long j, NLESegmentComposite nLESegmentComposite);

    public static final native boolean NLESegmentComposite_old_hasTimeClipEnd(long j, NLESegmentComposite nLESegmentComposite);

    public static final native boolean NLESegmentComposite_old_hasTimeClipStart(long j, NLESegmentComposite nLESegmentComposite);

    public static final native void NLESegmentComposite_old_setTimeClipEnd(long j, NLESegmentComposite nLESegmentComposite, long j2);

    public static final native void NLESegmentComposite_old_setTimeClipStart(long j, NLESegmentComposite nLESegmentComposite, long j2);

    public static final native void NLESegmentComposite_setCompositeResource(long j, NLESegmentComposite nLESegmentComposite, long j2, NLEResourceComposite nLEResourceComposite);

    public static final native long NLESegmentEffectMusicInfo_SWIGSmartPtrUpcast(long j);

    public static final native long NLESegmentEffectMusicInfo_clone(long j, NLESegmentEffectMusicInfo nLESegmentEffectMusicInfo);

    public static final native long NLESegmentEffectMusicInfo_dynamicCast(long j, NLENode nLENode);

    public static final native long NLESegmentEffectMusicInfo_getCover(long j, NLESegmentEffectMusicInfo nLESegmentEffectMusicInfo);

    public static final native long NLESegmentEffectMusicInfo_getLyric(long j, NLESegmentEffectMusicInfo nLESegmentEffectMusicInfo);

    public static final native float NLESegmentEffectMusicInfo_old_getDuration(long j, NLESegmentEffectMusicInfo nLESegmentEffectMusicInfo);

    public static final native String NLESegmentEffectMusicInfo_old_getMusicId(long j, NLESegmentEffectMusicInfo nLESegmentEffectMusicInfo);

    public static final native String NLESegmentEffectMusicInfo_old_getMusicName(long j, NLESegmentEffectMusicInfo nLESegmentEffectMusicInfo);

    public static final native float NLESegmentEffectMusicInfo_old_getSeqIn(long j, NLESegmentEffectMusicInfo nLESegmentEffectMusicInfo);

    public static final native String NLESegmentEffectMusicInfo_old_getSinger(long j, NLESegmentEffectMusicInfo nLESegmentEffectMusicInfo);

    public static final native int NLESegmentEffectMusicInfo_old_getStatus(long j, NLESegmentEffectMusicInfo nLESegmentEffectMusicInfo);

    public static final native float NLESegmentEffectMusicInfo_old_getTotalDuration(long j, NLESegmentEffectMusicInfo nLESegmentEffectMusicInfo);

    public static final native float NLESegmentEffectMusicInfo_old_getTrimIn(long j, NLESegmentEffectMusicInfo nLESegmentEffectMusicInfo);

    public static final native boolean NLESegmentEffectMusicInfo_old_hasDuration(long j, NLESegmentEffectMusicInfo nLESegmentEffectMusicInfo);

    public static final native boolean NLESegmentEffectMusicInfo_old_hasMusicId(long j, NLESegmentEffectMusicInfo nLESegmentEffectMusicInfo);

    public static final native boolean NLESegmentEffectMusicInfo_old_hasMusicName(long j, NLESegmentEffectMusicInfo nLESegmentEffectMusicInfo);

    public static final native boolean NLESegmentEffectMusicInfo_old_hasSeqIn(long j, NLESegmentEffectMusicInfo nLESegmentEffectMusicInfo);

    public static final native boolean NLESegmentEffectMusicInfo_old_hasSinger(long j, NLESegmentEffectMusicInfo nLESegmentEffectMusicInfo);

    public static final native boolean NLESegmentEffectMusicInfo_old_hasStatus(long j, NLESegmentEffectMusicInfo nLESegmentEffectMusicInfo);

    public static final native boolean NLESegmentEffectMusicInfo_old_hasTotalDuration(long j, NLESegmentEffectMusicInfo nLESegmentEffectMusicInfo);

    public static final native boolean NLESegmentEffectMusicInfo_old_hasTrimIn(long j, NLESegmentEffectMusicInfo nLESegmentEffectMusicInfo);

    public static final native void NLESegmentEffectMusicInfo_old_setDuration(long j, NLESegmentEffectMusicInfo nLESegmentEffectMusicInfo, float f);

    public static final native void NLESegmentEffectMusicInfo_old_setMusicId(long j, NLESegmentEffectMusicInfo nLESegmentEffectMusicInfo, String str);

    public static final native void NLESegmentEffectMusicInfo_old_setMusicName(long j, NLESegmentEffectMusicInfo nLESegmentEffectMusicInfo, String str);

    public static final native void NLESegmentEffectMusicInfo_old_setSeqIn(long j, NLESegmentEffectMusicInfo nLESegmentEffectMusicInfo, float f);

    public static final native void NLESegmentEffectMusicInfo_old_setSinger(long j, NLESegmentEffectMusicInfo nLESegmentEffectMusicInfo, String str);

    public static final native void NLESegmentEffectMusicInfo_old_setStatus(long j, NLESegmentEffectMusicInfo nLESegmentEffectMusicInfo, int i);

    public static final native void NLESegmentEffectMusicInfo_old_setTotalDuration(long j, NLESegmentEffectMusicInfo nLESegmentEffectMusicInfo, float f);

    public static final native void NLESegmentEffectMusicInfo_old_setTrimIn(long j, NLESegmentEffectMusicInfo nLESegmentEffectMusicInfo, float f);

    public static final native void NLESegmentEffectMusicInfo_setCover(long j, NLESegmentEffectMusicInfo nLESegmentEffectMusicInfo, long j2, NLEResourceNode nLEResourceNode);

    public static final native void NLESegmentEffectMusicInfo_setLyric(long j, NLESegmentEffectMusicInfo nLESegmentEffectMusicInfo, long j2, NLEResourceNode nLEResourceNode);

    public static final native String NLESegmentEffectMusicInfo_toEffectJsonString(long j, NLESegmentEffectMusicInfo nLESegmentEffectMusicInfo);

    public static final native long NLESegmentEffectSticker_SWIGSmartPtrUpcast(long j);

    public static final native long NLESegmentEffectSticker_clone(long j, NLESegmentEffectSticker nLESegmentEffectSticker);

    public static final native long NLESegmentEffectSticker_dynamicCast(long j, NLENode nLENode);

    public static final native long NLESegmentEffectSticker_getStickerResource(long j, NLESegmentEffectSticker nLESegmentEffectSticker);

    public static final native String NLESegmentEffectSticker_old_getStickerTag(long j, NLESegmentEffectSticker nLESegmentEffectSticker);

    public static final native boolean NLESegmentEffectSticker_old_hasStickerTag(long j, NLESegmentEffectSticker nLESegmentEffectSticker);

    public static final native void NLESegmentEffectSticker_old_setStickerTag(long j, NLESegmentEffectSticker nLESegmentEffectSticker, String str);

    public static final native void NLESegmentEffectSticker_setStickerResource(long j, NLESegmentEffectSticker nLESegmentEffectSticker, long j2, NLEResourceNode nLEResourceNode);

    public static final native long NLESegmentEffect_SWIGSmartPtrUpcast(long j);

    public static final native void NLESegmentEffect_addAdjustParams(long j, NLESegmentEffect nLESegmentEffect, long j2, NLEStringFloatPair nLEStringFloatPair);

    public static final native void NLESegmentEffect_addAssetFile(long j, NLESegmentEffect nLESegmentEffect, long j2, NLEResourceNode nLEResourceNode);

    public static final native void NLESegmentEffect_addRenderCache(long j, NLESegmentEffect nLESegmentEffect, long j2, NLEStringStringPair nLEStringStringPair);

    public static final native void NLESegmentEffect_addStringParams(long j, NLESegmentEffect nLESegmentEffect, long j2, NLEStringStringPair nLEStringStringPair);

    public static final native void NLESegmentEffect_clearAdjustParams(long j, NLESegmentEffect nLESegmentEffect);

    public static final native void NLESegmentEffect_clearAssetFile(long j, NLESegmentEffect nLESegmentEffect);

    public static final native void NLESegmentEffect_clearRenderCache(long j, NLESegmentEffect nLESegmentEffect);

    public static final native void NLESegmentEffect_clearStringParams(long j, NLESegmentEffect nLESegmentEffect);

    public static final native long NLESegmentEffect_clone(long j, NLESegmentEffect nLESegmentEffect);

    public static final native long NLESegmentEffect_dynamicCast(long j, NLENode nLENode);

    public static final native ArrayList NLESegmentEffect_getAdjustParamss(long j, NLESegmentEffect nLESegmentEffect);

    public static final native int NLESegmentEffect_getApplyTargetType(long j, NLESegmentEffect nLESegmentEffect);

    public static final native ArrayList NLESegmentEffect_getAssetFiles(long j, NLESegmentEffect nLESegmentEffect);

    public static final native String NLESegmentEffect_getCachePath(long j, NLESegmentEffect nLESegmentEffect);

    public static final native long NLESegmentEffect_getDraftScene(long j, NLESegmentEffect nLESegmentEffect);

    public static final native String NLESegmentEffect_getEffectName(long j, NLESegmentEffect nLESegmentEffect);

    public static final native long NLESegmentEffect_getEffectSDKEffect(long j, NLESegmentEffect nLESegmentEffect);

    public static final native String NLESegmentEffect_getEffectTag(long j, NLESegmentEffect nLESegmentEffect);

    public static final native long NLESegmentEffect_getFixedTime(long j, NLESegmentEffect nLESegmentEffect);

    public static final native boolean NLESegmentEffect_getIsDynamic(long j, NLESegmentEffect nLESegmentEffect);

    public static final native boolean NLESegmentEffect_getIsSupportTransform(long j, NLESegmentEffect nLESegmentEffect);

    public static final native String NLESegmentEffect_getJsonParam(long j, NLESegmentEffect nLESegmentEffect);

    public static final native long NLESegmentEffect_getMusicInfo(long j, NLESegmentEffect nLESegmentEffect);

    public static final native boolean NLESegmentEffect_getNeedReload(long j, NLESegmentEffect nLESegmentEffect);

    public static final native boolean NLESegmentEffect_getNewEffectProtocol(long j, NLESegmentEffect nLESegmentEffect);

    public static final native ArrayList NLESegmentEffect_getRenderCaches(long j, NLESegmentEffect nLESegmentEffect);

    public static final native long NLESegmentEffect_getResource(long j, NLESegmentEffect nLESegmentEffect);

    public static final native int NLESegmentEffect_getSegmentType(long j, NLESegmentEffect nLESegmentEffect);

    public static final native ArrayList NLESegmentEffect_getStringParamss(long j, NLESegmentEffect nLESegmentEffect);

    public static final native boolean NLESegmentEffect_getSyncLoad(long j, NLESegmentEffect nLESegmentEffect);

    public static final native boolean NLESegmentEffect_getUsePrefabResorce(long j, NLESegmentEffect nLESegmentEffect);

    public static final native boolean NLESegmentEffect_hasApplyTargetType(long j, NLESegmentEffect nLESegmentEffect);

    public static final native boolean NLESegmentEffect_hasCachePath(long j, NLESegmentEffect nLESegmentEffect);

    public static final native boolean NLESegmentEffect_hasEffectName(long j, NLESegmentEffect nLESegmentEffect);

    public static final native boolean NLESegmentEffect_hasEffectTag(long j, NLESegmentEffect nLESegmentEffect);

    public static final native boolean NLESegmentEffect_hasFixedTime(long j, NLESegmentEffect nLESegmentEffect);

    public static final native boolean NLESegmentEffect_hasIsDynamic(long j, NLESegmentEffect nLESegmentEffect);

    public static final native boolean NLESegmentEffect_hasIsSupportTransform(long j, NLESegmentEffect nLESegmentEffect);

    public static final native boolean NLESegmentEffect_hasJsonParam(long j, NLESegmentEffect nLESegmentEffect);

    public static final native boolean NLESegmentEffect_hasNeedReload(long j, NLESegmentEffect nLESegmentEffect);

    public static final native boolean NLESegmentEffect_hasNewEffectProtocol(long j, NLESegmentEffect nLESegmentEffect);

    public static final native boolean NLESegmentEffect_hasSegmentType(long j, NLESegmentEffect nLESegmentEffect);

    public static final native boolean NLESegmentEffect_hasSyncLoad(long j, NLESegmentEffect nLESegmentEffect);

    public static final native boolean NLESegmentEffect_hasUsePrefabResorce(long j, NLESegmentEffect nLESegmentEffect);

    public static final native boolean NLESegmentEffect_removeAdjustParams(long j, NLESegmentEffect nLESegmentEffect, long j2, NLEStringFloatPair nLEStringFloatPair);

    public static final native boolean NLESegmentEffect_removeAssetFile(long j, NLESegmentEffect nLESegmentEffect, long j2, NLEResourceNode nLEResourceNode);

    public static final native boolean NLESegmentEffect_removeRenderCache(long j, NLESegmentEffect nLESegmentEffect, long j2, NLEStringStringPair nLEStringStringPair);

    public static final native boolean NLESegmentEffect_removeStringParams(long j, NLESegmentEffect nLESegmentEffect, long j2, NLEStringStringPair nLEStringStringPair);

    public static final native void NLESegmentEffect_setApplyTargetType(long j, NLESegmentEffect nLESegmentEffect, int i);

    public static final native void NLESegmentEffect_setCachePath(long j, NLESegmentEffect nLESegmentEffect, String str);

    public static final native void NLESegmentEffect_setDraftScene(long j, NLESegmentEffect nLESegmentEffect, long j2, NLEResourceNode nLEResourceNode);

    public static final native void NLESegmentEffect_setEffectName(long j, NLESegmentEffect nLESegmentEffect, String str);

    public static final native void NLESegmentEffect_setEffectSDKEffect(long j, NLESegmentEffect nLESegmentEffect, long j2, NLEResourceNode nLEResourceNode);

    public static final native void NLESegmentEffect_setEffectTag(long j, NLESegmentEffect nLESegmentEffect, String str);

    public static final native void NLESegmentEffect_setFixedTime(long j, NLESegmentEffect nLESegmentEffect, long j2);

    public static final native void NLESegmentEffect_setIsDynamic(long j, NLESegmentEffect nLESegmentEffect, boolean z);

    public static final native void NLESegmentEffect_setIsSupportTransform(long j, NLESegmentEffect nLESegmentEffect, boolean z);

    public static final native void NLESegmentEffect_setJsonParam(long j, NLESegmentEffect nLESegmentEffect, String str);

    public static final native void NLESegmentEffect_setMusicInfo(long j, NLESegmentEffect nLESegmentEffect, long j2, NLESegmentEffectMusicInfo nLESegmentEffectMusicInfo);

    public static final native void NLESegmentEffect_setNeedReload(long j, NLESegmentEffect nLESegmentEffect, boolean z);

    public static final native void NLESegmentEffect_setNewEffectProtocol(long j, NLESegmentEffect nLESegmentEffect, boolean z);

    public static final native void NLESegmentEffect_setSegmentType(long j, NLESegmentEffect nLESegmentEffect, int i);

    public static final native void NLESegmentEffect_setSyncLoad(long j, NLESegmentEffect nLESegmentEffect, boolean z);

    public static final native void NLESegmentEffect_setUsePrefabResorce(long j, NLESegmentEffect nLESegmentEffect, boolean z);

    public static final native long NLESegmentEmojiSticker_SWIGSmartPtrUpcast(long j);

    public static final native long NLESegmentEmojiSticker_clone(long j, NLESegmentEmojiSticker nLESegmentEmojiSticker);

    public static final native long NLESegmentEmojiSticker_dynamicCast(long j, NLENode nLENode);

    public static final native int NLESegmentEmojiSticker_getType(long j, NLESegmentEmojiSticker nLESegmentEmojiSticker);

    public static final native String NLESegmentEmojiSticker_old_getutf8Code(long j, NLESegmentEmojiSticker nLESegmentEmojiSticker);

    public static final native boolean NLESegmentEmojiSticker_old_hasutf8Code(long j, NLESegmentEmojiSticker nLESegmentEmojiSticker);

    public static final native void NLESegmentEmojiSticker_old_setutf8Code(long j, NLESegmentEmojiSticker nLESegmentEmojiSticker, String str);

    public static final native long NLESegmentFilter_SWIGSmartPtrUpcast(long j);

    public static final native void NLESegmentFilter_addAdjustParams(long j, NLESegmentFilter nLESegmentFilter, long j2, NLEStringFloatPair nLEStringFloatPair);

    public static final native void NLESegmentFilter_clearAdjustParams(long j, NLESegmentFilter nLESegmentFilter);

    public static final native long NLESegmentFilter_clone(long j, NLESegmentFilter nLESegmentFilter);

    public static final native long NLESegmentFilter_dynamicCast(long j, NLENode nLENode);

    public static final native ArrayList NLESegmentFilter_getAdjustParamss(long j, NLESegmentFilter nLESegmentFilter);

    public static final native long NLESegmentFilter_getEffectSDKFilter(long j, NLESegmentFilter nLESegmentFilter);

    public static final native long NLESegmentFilter_getResource(long j, NLESegmentFilter nLESegmentFilter);

    public static final native long NLESegmentFilter_getRightFilter(long j, NLESegmentFilter nLESegmentFilter);

    public static final native int NLESegmentFilter_old_getApplyTargetType(long j, NLESegmentFilter nLESegmentFilter);

    public static final native String NLESegmentFilter_old_getFilterName(long j, NLESegmentFilter nLESegmentFilter);

    public static final native float NLESegmentFilter_old_getFilterPosition(long j, NLESegmentFilter nLESegmentFilter);

    public static final native float NLESegmentFilter_old_getIntensity(long j, NLESegmentFilter nLESegmentFilter);

    public static final native int NLESegmentFilter_old_getPositionType(long j, NLESegmentFilter nLESegmentFilter);

    public static final native float NLESegmentFilter_old_getRightIntensity(long j, NLESegmentFilter nLESegmentFilter);

    public static final native boolean NLESegmentFilter_old_getSaveInTemplate(long j, NLESegmentFilter nLESegmentFilter);

    public static final native boolean NLESegmentFilter_old_getUseFilterV3(long j, NLESegmentFilter nLESegmentFilter);

    public static final native boolean NLESegmentFilter_old_hasApplyTargetType(long j, NLESegmentFilter nLESegmentFilter);

    public static final native boolean NLESegmentFilter_old_hasFilterName(long j, NLESegmentFilter nLESegmentFilter);

    public static final native boolean NLESegmentFilter_old_hasFilterPosition(long j, NLESegmentFilter nLESegmentFilter);

    public static final native boolean NLESegmentFilter_old_hasIntensity(long j, NLESegmentFilter nLESegmentFilter);

    public static final native boolean NLESegmentFilter_old_hasPositionType(long j, NLESegmentFilter nLESegmentFilter);

    public static final native boolean NLESegmentFilter_old_hasRightIntensity(long j, NLESegmentFilter nLESegmentFilter);

    public static final native boolean NLESegmentFilter_old_hasSaveInTemplate(long j, NLESegmentFilter nLESegmentFilter);

    public static final native boolean NLESegmentFilter_old_hasUseFilterV3(long j, NLESegmentFilter nLESegmentFilter);

    public static final native void NLESegmentFilter_old_setApplyTargetType(long j, NLESegmentFilter nLESegmentFilter, int i);

    public static final native void NLESegmentFilter_old_setFilterName(long j, NLESegmentFilter nLESegmentFilter, String str);

    public static final native void NLESegmentFilter_old_setFilterPosition(long j, NLESegmentFilter nLESegmentFilter, float f);

    public static final native void NLESegmentFilter_old_setIntensity(long j, NLESegmentFilter nLESegmentFilter, float f);

    public static final native void NLESegmentFilter_old_setPositionType(long j, NLESegmentFilter nLESegmentFilter, int i);

    public static final native void NLESegmentFilter_old_setRightIntensity(long j, NLESegmentFilter nLESegmentFilter, float f);

    public static final native void NLESegmentFilter_old_setSaveInTemplate(long j, NLESegmentFilter nLESegmentFilter, boolean z);

    public static final native void NLESegmentFilter_old_setUseFilterV3(long j, NLESegmentFilter nLESegmentFilter, boolean z);

    public static final native boolean NLESegmentFilter_removeAdjustParams(long j, NLESegmentFilter nLESegmentFilter, long j2, NLEStringFloatPair nLEStringFloatPair);

    public static final native void NLESegmentFilter_setEffectSDKFilter(long j, NLESegmentFilter nLESegmentFilter, long j2, NLEResourceNode nLEResourceNode);

    public static final native void NLESegmentFilter_setRightFilter(long j, NLESegmentFilter nLESegmentFilter, long j2, NLEResourceNode nLEResourceNode);

    public static final native long NLESegmentGIF_SWIGSmartPtrUpcast(long j);

    public static final native long NLESegmentGIF_clone(long j, NLESegmentGIF nLESegmentGIF);

    public static final native long NLESegmentGIF_dynamicCast(long j, NLENode nLENode);

    public static final native long NLESegmentGIF_getGifResource(long j, NLESegmentGIF nLESegmentGIF);

    public static final native long NLESegmentGIF_getResource(long j, NLESegmentGIF nLESegmentGIF);

    public static final native void NLESegmentGIF_setGifResource(long j, NLESegmentGIF nLESegmentGIF, long j2, NLEResourceGIF nLEResourceGIF);

    public static final native long NLESegmentHDRFilter_SWIGSmartPtrUpcast(long j);

    public static final native long NLESegmentHDRFilter_clone(long j, NLESegmentHDRFilter nLESegmentHDRFilter);

    public static final native long NLESegmentHDRFilter_dynamicCast(long j, NLENode nLENode);

    public static final native int NLESegmentHDRFilter_old_getAsfMode(long j, NLESegmentHDRFilter nLESegmentHDRFilter);

    public static final native boolean NLESegmentHDRFilter_old_getDenoise(long j, NLESegmentHDRFilter nLESegmentHDRFilter);

    public static final native String NLESegmentHDRFilter_old_getFilePath(long j, NLESegmentHDRFilter nLESegmentHDRFilter);

    public static final native int NLESegmentHDRFilter_old_getFrameType(long j, NLESegmentHDRFilter nLESegmentHDRFilter);

    public static final native int NLESegmentHDRFilter_old_getHdrMode(long j, NLESegmentHDRFilter nLESegmentHDRFilter);

    public static final native boolean NLESegmentHDRFilter_old_hasAsfMode(long j, NLESegmentHDRFilter nLESegmentHDRFilter);

    public static final native boolean NLESegmentHDRFilter_old_hasDenoise(long j, NLESegmentHDRFilter nLESegmentHDRFilter);

    public static final native boolean NLESegmentHDRFilter_old_hasFilePath(long j, NLESegmentHDRFilter nLESegmentHDRFilter);

    public static final native boolean NLESegmentHDRFilter_old_hasFrameType(long j, NLESegmentHDRFilter nLESegmentHDRFilter);

    public static final native boolean NLESegmentHDRFilter_old_hasHdrMode(long j, NLESegmentHDRFilter nLESegmentHDRFilter);

    public static final native void NLESegmentHDRFilter_old_setAsfMode(long j, NLESegmentHDRFilter nLESegmentHDRFilter, int i);

    public static final native void NLESegmentHDRFilter_old_setDenoise(long j, NLESegmentHDRFilter nLESegmentHDRFilter, boolean z);

    public static final native void NLESegmentHDRFilter_old_setFilePath(long j, NLESegmentHDRFilter nLESegmentHDRFilter, String str);

    public static final native void NLESegmentHDRFilter_old_setFrameType(long j, NLESegmentHDRFilter nLESegmentHDRFilter, int i);

    public static final native void NLESegmentHDRFilter_old_setHdrMode(long j, NLESegmentHDRFilter nLESegmentHDRFilter, int i);

    public static final native long NLESegmentHSLFilter_SWIGSmartPtrUpcast(long j);

    public static final native long NLESegmentHSLFilter_clone(long j, NLESegmentHSLFilter nLESegmentHSLFilter);

    public static final native long NLESegmentHSLFilter_dynamicCast(long j, NLENode nLENode);

    public static final native int NLESegmentHSLFilter_old_getColorType(long j, NLESegmentHSLFilter nLESegmentHSLFilter);

    public static final native double NLESegmentHSLFilter_old_getHue(long j, NLESegmentHSLFilter nLESegmentHSLFilter);

    public static final native double NLESegmentHSLFilter_old_getLightness(long j, NLESegmentHSLFilter nLESegmentHSLFilter);

    public static final native double NLESegmentHSLFilter_old_getSaturation(long j, NLESegmentHSLFilter nLESegmentHSLFilter);

    public static final native boolean NLESegmentHSLFilter_old_hasColorType(long j, NLESegmentHSLFilter nLESegmentHSLFilter);

    public static final native boolean NLESegmentHSLFilter_old_hasHue(long j, NLESegmentHSLFilter nLESegmentHSLFilter);

    public static final native boolean NLESegmentHSLFilter_old_hasLightness(long j, NLESegmentHSLFilter nLESegmentHSLFilter);

    public static final native boolean NLESegmentHSLFilter_old_hasSaturation(long j, NLESegmentHSLFilter nLESegmentHSLFilter);

    public static final native void NLESegmentHSLFilter_old_setColorType(long j, NLESegmentHSLFilter nLESegmentHSLFilter, int i);

    public static final native void NLESegmentHSLFilter_old_setHue(long j, NLESegmentHSLFilter nLESegmentHSLFilter, double d);

    public static final native void NLESegmentHSLFilter_old_setLightness(long j, NLESegmentHSLFilter nLESegmentHSLFilter, double d);

    public static final native void NLESegmentHSLFilter_old_setSaturation(long j, NLESegmentHSLFilter nLESegmentHSLFilter, double d);

    public static final native long NLESegmentImageSticker_SWIGSmartPtrUpcast(long j);

    public static final native long NLESegmentImageSticker_clone(long j, NLESegmentImageSticker nLESegmentImageSticker);

    public static final native long NLESegmentImageSticker_dynamicCast(long j, NLENode nLENode);

    public static final native long NLESegmentImageSticker_getClip(long j, NLESegmentImageSticker nLESegmentImageSticker);

    public static final native long NLESegmentImageSticker_getCrop(long j, NLESegmentImageSticker nLESegmentImageSticker);

    public static final native long NLESegmentImageSticker_getImageFile(long j, NLESegmentImageSticker nLESegmentImageSticker);

    public static final native long NLESegmentImageSticker_getResource(long j, NLESegmentImageSticker nLESegmentImageSticker);

    public static final native int NLESegmentImageSticker_getType(long j, NLESegmentImageSticker nLESegmentImageSticker);

    public static final native boolean NLESegmentImageSticker_old_getNewEffectProtocol(long j, NLESegmentImageSticker nLESegmentImageSticker);

    public static final native boolean NLESegmentImageSticker_old_hasNewEffectProtocol(long j, NLESegmentImageSticker nLESegmentImageSticker);

    public static final native void NLESegmentImageSticker_old_setNewEffectProtocol(long j, NLESegmentImageSticker nLESegmentImageSticker, boolean z);

    public static final native void NLESegmentImageSticker_setClip(long j, NLESegmentImageSticker nLESegmentImageSticker, long j2, NLEStyClip nLEStyClip);

    public static final native void NLESegmentImageSticker_setCrop(long j, NLESegmentImageSticker nLESegmentImageSticker, long j2, NLEStyCrop nLEStyCrop);

    public static final native void NLESegmentImageSticker_setImageFile(long j, NLESegmentImageSticker nLESegmentImageSticker, long j2, NLEResourceNode nLEResourceNode);

    public static final native long NLESegmentImageVideoAnimation_SWIGSmartPtrUpcast(long j);

    public static final native long NLESegmentImageVideoAnimation_clone(long j, NLESegmentImageVideoAnimation nLESegmentImageVideoAnimation);

    public static final native long NLESegmentImageVideoAnimation_dynamicCast(long j, NLENode nLENode);

    public static final native float NLESegmentImageVideoAnimation_old_getBeginScale(long j, NLESegmentImageVideoAnimation nLESegmentImageVideoAnimation);

    public static final native float NLESegmentImageVideoAnimation_old_getEndScale(long j, NLESegmentImageVideoAnimation nLESegmentImageVideoAnimation);

    public static final native boolean NLESegmentImageVideoAnimation_old_hasBeginScale(long j, NLESegmentImageVideoAnimation nLESegmentImageVideoAnimation);

    public static final native boolean NLESegmentImageVideoAnimation_old_hasEndScale(long j, NLESegmentImageVideoAnimation nLESegmentImageVideoAnimation);

    public static final native void NLESegmentImageVideoAnimation_old_setBeginScale(long j, NLESegmentImageVideoAnimation nLESegmentImageVideoAnimation, float f);

    public static final native void NLESegmentImageVideoAnimation_old_setEndScale(long j, NLESegmentImageVideoAnimation nLESegmentImageVideoAnimation, float f);

    public static final native long NLESegmentImage_SWIGSmartPtrUpcast(long j);

    public static final native long NLESegmentImage_clone(long j, NLESegmentImage nLESegmentImage);

    public static final native void NLESegmentImage_copyValueNotMappedToStage(long j, NLESegmentImage nLESegmentImage);

    public static final native long NLESegmentImage_dynamicCast(long j, NLENode nLENode);

    public static final native long NLESegmentImage_getCanvasStyle(long j, NLESegmentImage nLESegmentImage);

    public static final native long NLESegmentImage_getClip(long j, NLESegmentImage nLESegmentImage);

    public static final native long NLESegmentImage_getCrop(long j, NLESegmentImage nLESegmentImage);

    public static final native long NLESegmentImage_getImageFile(long j, NLESegmentImage nLESegmentImage);

    public static final native long NLESegmentImage_getResource(long j, NLESegmentImage nLESegmentImage);

    public static final native float NLESegmentImage_old_getAlpha(long j, NLESegmentImage nLESegmentImage);

    public static final native boolean NLESegmentImage_old_hasAlpha(long j, NLESegmentImage nLESegmentImage);

    public static final native void NLESegmentImage_old_setAlpha(long j, NLESegmentImage nLESegmentImage, float f);

    public static final native void NLESegmentImage_setCanvasStyle(long j, NLESegmentImage nLESegmentImage, long j2, NLEStyCanvas nLEStyCanvas);

    public static final native void NLESegmentImage_setClip(long j, NLESegmentImage nLESegmentImage, long j2, NLEStyClip nLEStyClip);

    public static final native void NLESegmentImage_setCrop(long j, NLESegmentImage nLESegmentImage, long j2, NLEStyCrop nLEStyCrop);

    public static final native void NLESegmentImage_setImageFile(long j, NLESegmentImage nLESegmentImage, long j2, NLEResourceNode nLEResourceNode);

    public static final native long NLESegmentInfoSticker_SWIGSmartPtrUpcast(long j);

    public static final native long NLESegmentInfoSticker_clone(long j, NLESegmentInfoSticker nLESegmentInfoSticker);

    public static final native void NLESegmentInfoSticker_copyValueNotMappedToStage(long j, NLESegmentInfoSticker nLESegmentInfoSticker);

    public static final native long NLESegmentInfoSticker_dynamicCast(long j, NLENode nLENode);

    public static final native long NLESegmentInfoSticker_getBlendMode(long j, NLESegmentInfoSticker nLESegmentInfoSticker);

    public static final native long NLESegmentInfoSticker_getEffectSDKFile(long j, NLESegmentInfoSticker nLESegmentInfoSticker);

    public static final native long NLESegmentInfoSticker_getPrefabTextureFile(long j, NLESegmentInfoSticker nLESegmentInfoSticker);

    public static final native long NLESegmentInfoSticker_getResource(long j, NLESegmentInfoSticker nLESegmentInfoSticker);

    public static final native boolean NLESegmentInfoSticker_old_getAddWithBuffer(long j, NLESegmentInfoSticker nLESegmentInfoSticker);

    public static final native long NLESegmentInfoSticker_old_getFixedTime(long j, NLESegmentInfoSticker nLESegmentInfoSticker);

    public static final native boolean NLESegmentInfoSticker_old_getIsDynamic(long j, NLESegmentInfoSticker nLESegmentInfoSticker);

    public static final native boolean NLESegmentInfoSticker_old_getNewEffectProtocol(long j, NLESegmentInfoSticker nLESegmentInfoSticker);

    public static final native boolean NLESegmentInfoSticker_old_getUsePrefabResorce(long j, NLESegmentInfoSticker nLESegmentInfoSticker);

    public static final native boolean NLESegmentInfoSticker_old_hasAddWithBuffer(long j, NLESegmentInfoSticker nLESegmentInfoSticker);

    public static final native boolean NLESegmentInfoSticker_old_hasFixedTime(long j, NLESegmentInfoSticker nLESegmentInfoSticker);

    public static final native boolean NLESegmentInfoSticker_old_hasIsDynamic(long j, NLESegmentInfoSticker nLESegmentInfoSticker);

    public static final native boolean NLESegmentInfoSticker_old_hasNewEffectProtocol(long j, NLESegmentInfoSticker nLESegmentInfoSticker);

    public static final native boolean NLESegmentInfoSticker_old_hasUsePrefabResorce(long j, NLESegmentInfoSticker nLESegmentInfoSticker);

    public static final native void NLESegmentInfoSticker_old_setAddWithBuffer(long j, NLESegmentInfoSticker nLESegmentInfoSticker, boolean z);

    public static final native void NLESegmentInfoSticker_old_setFixedTime(long j, NLESegmentInfoSticker nLESegmentInfoSticker, long j2);

    public static final native void NLESegmentInfoSticker_old_setIsDynamic(long j, NLESegmentInfoSticker nLESegmentInfoSticker, boolean z);

    public static final native void NLESegmentInfoSticker_old_setNewEffectProtocol(long j, NLESegmentInfoSticker nLESegmentInfoSticker, boolean z);

    public static final native void NLESegmentInfoSticker_old_setUsePrefabResorce(long j, NLESegmentInfoSticker nLESegmentInfoSticker, boolean z);

    public static final native void NLESegmentInfoSticker_setBlendMode(long j, NLESegmentInfoSticker nLESegmentInfoSticker, long j2, NLEStringStringPair nLEStringStringPair);

    public static final native void NLESegmentInfoSticker_setEffectSDKFile(long j, NLESegmentInfoSticker nLESegmentInfoSticker, long j2, NLEResourceNode nLEResourceNode);

    public static final native void NLESegmentInfoSticker_setPrefabTextureFile(long j, NLESegmentInfoSticker nLESegmentInfoSticker, long j2, NLEResourceNode nLEResourceNode);

    public static final native long NLESegmentIntegrationFilter_SWIGSmartPtrUpcast(long j);

    public static final native void NLESegmentIntegrationFilter_addEffectKeyValuePair(long j, NLESegmentIntegrationFilter nLESegmentIntegrationFilter, long j2, NLEStringFloatPair nLEStringFloatPair);

    public static final native void NLESegmentIntegrationFilter_clearEffectKeyValuePair(long j, NLESegmentIntegrationFilter nLESegmentIntegrationFilter);

    public static final native long NLESegmentIntegrationFilter_clone(long j, NLESegmentIntegrationFilter nLESegmentIntegrationFilter);

    public static final native long NLESegmentIntegrationFilter_dynamicCast(long j, NLENode nLENode);

    public static final native ArrayList NLESegmentIntegrationFilter_getEffectKeyValuePairs(long j, NLESegmentIntegrationFilter nLESegmentIntegrationFilter);

    public static final native boolean NLESegmentIntegrationFilter_removeEffectKeyValuePair(long j, NLESegmentIntegrationFilter nLESegmentIntegrationFilter, long j2, NLEStringFloatPair nLEStringFloatPair);

    public static final native String NLESegmentIntegrationFilter_toEffectJsonString(long j, NLESegmentIntegrationFilter nLESegmentIntegrationFilter);

    public static final native long NLESegmentLayerSticker_SWIGSmartPtrUpcast(long j);

    public static final native long NLESegmentLayerSticker_clone(long j, NLESegmentLayerSticker nLESegmentLayerSticker);

    public static final native long NLESegmentLayerSticker_dynamicCast(long j, NLENode nLENode);

    public static final native long NLESegmentLayerSticker_getLayerStickerEffectSDKFile(long j, NLESegmentLayerSticker nLESegmentLayerSticker);

    public static final native long NLESegmentLayerSticker_getResource(long j, NLESegmentLayerSticker nLESegmentLayerSticker);

    public static final native void NLESegmentLayerSticker_setLayerStickerEffectSDKFile(long j, NLESegmentLayerSticker nLESegmentLayerSticker, long j2, NLEResourceNode nLEResourceNode);

    public static final native long NLESegmentMV_SWIGSmartPtrUpcast(long j);

    public static final native String NLESegmentMV_TYPE_AUDIO_get();

    public static final native String NLESegmentMV_TYPE_BGIMG_get();

    public static final native String NLESegmentMV_TYPE_GIF_get();

    public static final native String NLESegmentMV_TYPE_IMAGE_get();

    public static final native String NLESegmentMV_TYPE_RGBA_get();

    public static final native String NLESegmentMV_TYPE_TEXT_get();

    public static final native String NLESegmentMV_TYPE_VIDEO_get();

    public static final native long NLESegmentMV_clone(long j, NLESegmentMV nLESegmentMV);

    public static final native long NLESegmentMV_dynamicCast(long j, NLENode nLENode);

    public static final native long NLESegmentMV_getClip(long j, NLESegmentMV nLESegmentMV);

    public static final native long NLESegmentMV_getCrop(long j, NLESegmentMV nLESegmentMV);

    public static final native long NLESegmentMV_getResource(long j, NLESegmentMV nLESegmentMV);

    public static final native long NLESegmentMV_getSourceFile(long j, NLESegmentMV nLESegmentMV);

    public static final native long NLESegmentMV_old_getHeight(long j, NLESegmentMV nLESegmentMV);

    public static final native String NLESegmentMV_old_getSourceFileType(long j, NLESegmentMV nLESegmentMV);

    public static final native long NLESegmentMV_old_getTimeClipEnd(long j, NLESegmentMV nLESegmentMV);

    public static final native long NLESegmentMV_old_getTimeClipStart(long j, NLESegmentMV nLESegmentMV);

    public static final native float NLESegmentMV_old_getVolume(long j, NLESegmentMV nLESegmentMV);

    public static final native long NLESegmentMV_old_getWidth(long j, NLESegmentMV nLESegmentMV);

    public static final native boolean NLESegmentMV_old_hasHeight(long j, NLESegmentMV nLESegmentMV);

    public static final native boolean NLESegmentMV_old_hasSourceFileType(long j, NLESegmentMV nLESegmentMV);

    public static final native boolean NLESegmentMV_old_hasTimeClipEnd(long j, NLESegmentMV nLESegmentMV);

    public static final native boolean NLESegmentMV_old_hasTimeClipStart(long j, NLESegmentMV nLESegmentMV);

    public static final native boolean NLESegmentMV_old_hasVolume(long j, NLESegmentMV nLESegmentMV);

    public static final native boolean NLESegmentMV_old_hasWidth(long j, NLESegmentMV nLESegmentMV);

    public static final native void NLESegmentMV_old_setHeight(long j, NLESegmentMV nLESegmentMV, long j2);

    public static final native void NLESegmentMV_old_setSourceFileType(long j, NLESegmentMV nLESegmentMV, String str);

    public static final native void NLESegmentMV_old_setTimeClipEnd(long j, NLESegmentMV nLESegmentMV, long j2);

    public static final native void NLESegmentMV_old_setTimeClipStart(long j, NLESegmentMV nLESegmentMV, long j2);

    public static final native void NLESegmentMV_old_setVolume(long j, NLESegmentMV nLESegmentMV, float f);

    public static final native void NLESegmentMV_old_setWidth(long j, NLESegmentMV nLESegmentMV, long j2);

    public static final native void NLESegmentMV_setClip(long j, NLESegmentMV nLESegmentMV, long j2, NLEStyClip nLEStyClip);

    public static final native void NLESegmentMV_setCrop(long j, NLESegmentMV nLESegmentMV, long j2, NLEStyCrop nLEStyCrop);

    public static final native void NLESegmentMV_setSourceFile(long j, NLESegmentMV nLESegmentMV, long j2, NLEResourceNode nLEResourceNode);

    public static final native long NLESegmentMask_SWIGSmartPtrUpcast(long j);

    public static final native long NLESegmentMask_clone(long j, NLESegmentMask nLESegmentMask);

    public static final native long NLESegmentMask_dynamicCast(long j, NLENode nLENode);

    public static final native long NLESegmentMask_getEffectSDKMask(long j, NLESegmentMask nLESegmentMask);

    public static final native long NLESegmentMask_getResource(long j, NLESegmentMask nLESegmentMask);

    public static final native float NLESegmentMask_old_getAspectRatio(long j, NLESegmentMask nLESegmentMask);

    public static final native float NLESegmentMask_old_getCenterX(long j, NLESegmentMask nLESegmentMask);

    public static final native float NLESegmentMask_old_getCenterY(long j, NLESegmentMask nLESegmentMask);

    public static final native float NLESegmentMask_old_getFeather(long j, NLESegmentMask nLESegmentMask);

    public static final native float NLESegmentMask_old_getHeight(long j, NLESegmentMask nLESegmentMask);

    public static final native boolean NLESegmentMask_old_getInvert(long j, NLESegmentMask nLESegmentMask);

    public static final native String NLESegmentMask_old_getMaskType(long j, NLESegmentMask nLESegmentMask);

    public static final native float NLESegmentMask_old_getRotation(long j, NLESegmentMask nLESegmentMask);

    public static final native float NLESegmentMask_old_getRoundCorner(long j, NLESegmentMask nLESegmentMask);

    public static final native float NLESegmentMask_old_getWidth(long j, NLESegmentMask nLESegmentMask);

    public static final native boolean NLESegmentMask_old_hasAspectRatio(long j, NLESegmentMask nLESegmentMask);

    public static final native boolean NLESegmentMask_old_hasCenterX(long j, NLESegmentMask nLESegmentMask);

    public static final native boolean NLESegmentMask_old_hasCenterY(long j, NLESegmentMask nLESegmentMask);

    public static final native boolean NLESegmentMask_old_hasFeather(long j, NLESegmentMask nLESegmentMask);

    public static final native boolean NLESegmentMask_old_hasHeight(long j, NLESegmentMask nLESegmentMask);

    public static final native boolean NLESegmentMask_old_hasInvert(long j, NLESegmentMask nLESegmentMask);

    public static final native boolean NLESegmentMask_old_hasMaskType(long j, NLESegmentMask nLESegmentMask);

    public static final native boolean NLESegmentMask_old_hasRotation(long j, NLESegmentMask nLESegmentMask);

    public static final native boolean NLESegmentMask_old_hasRoundCorner(long j, NLESegmentMask nLESegmentMask);

    public static final native boolean NLESegmentMask_old_hasWidth(long j, NLESegmentMask nLESegmentMask);

    public static final native void NLESegmentMask_old_setAspectRatio(long j, NLESegmentMask nLESegmentMask, float f);

    public static final native void NLESegmentMask_old_setCenterX(long j, NLESegmentMask nLESegmentMask, float f);

    public static final native void NLESegmentMask_old_setCenterY(long j, NLESegmentMask nLESegmentMask, float f);

    public static final native void NLESegmentMask_old_setFeather(long j, NLESegmentMask nLESegmentMask, float f);

    public static final native void NLESegmentMask_old_setHeight(long j, NLESegmentMask nLESegmentMask, float f);

    public static final native void NLESegmentMask_old_setInvert(long j, NLESegmentMask nLESegmentMask, boolean z);

    public static final native void NLESegmentMask_old_setMaskType(long j, NLESegmentMask nLESegmentMask, String str);

    public static final native void NLESegmentMask_old_setRotation(long j, NLESegmentMask nLESegmentMask, float f);

    public static final native void NLESegmentMask_old_setRoundCorner(long j, NLESegmentMask nLESegmentMask, float f);

    public static final native void NLESegmentMask_old_setWidth(long j, NLESegmentMask nLESegmentMask, float f);

    public static final native void NLESegmentMask_setEffectSDKMask(long j, NLESegmentMask nLESegmentMask, long j2, NLEResourceNode nLEResourceNode);

    public static final native String NLESegmentMask_toEffectJson(long j, NLESegmentMask nLESegmentMask, long j2, NLETrackSlot nLETrackSlot);

    public static final native long NLESegmentNewTextTemplate_SWIGSmartPtrUpcast(long j);

    public static final native void NLESegmentNewTextTemplate_addDependencyResource(long j, NLESegmentNewTextTemplate nLESegmentNewTextTemplate, long j2, NLEResourceNode nLEResourceNode);

    public static final native void NLESegmentNewTextTemplate_addShape(long j, NLESegmentNewTextTemplate nLESegmentNewTextTemplate, long j2, NLETextShape nLETextShape);

    public static final native void NLESegmentNewTextTemplate_addSticker(long j, NLESegmentNewTextTemplate nLESegmentNewTextTemplate, long j2, NLEStickerClip nLEStickerClip);

    public static final native void NLESegmentNewTextTemplate_addTextClip(long j, NLESegmentNewTextTemplate nLESegmentNewTextTemplate, long j2, NLETextClip nLETextClip);

    public static final native void NLESegmentNewTextTemplate_clearDependencyResource(long j, NLESegmentNewTextTemplate nLESegmentNewTextTemplate);

    public static final native void NLESegmentNewTextTemplate_clearShape(long j, NLESegmentNewTextTemplate nLESegmentNewTextTemplate);

    public static final native void NLESegmentNewTextTemplate_clearSticker(long j, NLESegmentNewTextTemplate nLESegmentNewTextTemplate);

    public static final native void NLESegmentNewTextTemplate_clearTextClip(long j, NLESegmentNewTextTemplate nLESegmentNewTextTemplate);

    public static final native long NLESegmentNewTextTemplate_clone(long j, NLESegmentNewTextTemplate nLESegmentNewTextTemplate);

    public static final native long NLESegmentNewTextTemplate_dynamicCast(long j, NLENode nLENode);

    public static final native ArrayList NLESegmentNewTextTemplate_getAllResourceNode(long j, NLESegmentNewTextTemplate nLESegmentNewTextTemplate);

    public static final native float NLESegmentNewTextTemplate_getAlpha(long j, NLESegmentNewTextTemplate nLESegmentNewTextTemplate);

    public static final native ArrayList NLESegmentNewTextTemplate_getDependencyResources(long j, NLESegmentNewTextTemplate nLESegmentNewTextTemplate);

    public static final native long NLESegmentNewTextTemplate_getDraftScene(long j, NLESegmentNewTextTemplate nLESegmentNewTextTemplate);

    public static final native long NLESegmentNewTextTemplate_getEffectSDKFile(long j, NLESegmentNewTextTemplate nLESegmentNewTextTemplate);

    public static final native long NLESegmentNewTextTemplate_getResource(long j, NLESegmentNewTextTemplate nLESegmentNewTextTemplate);

    public static final native ArrayList NLESegmentNewTextTemplate_getShapes(long j, NLESegmentNewTextTemplate nLESegmentNewTextTemplate);

    public static final native ArrayList NLESegmentNewTextTemplate_getStickers(long j, NLESegmentNewTextTemplate nLESegmentNewTextTemplate);

    public static final native ArrayList NLESegmentNewTextTemplate_getTextClips(long j, NLESegmentNewTextTemplate nLESegmentNewTextTemplate);

    public static final native int NLESegmentNewTextTemplate_getType(long j, NLESegmentNewTextTemplate nLESegmentNewTextTemplate);

    public static final native boolean NLESegmentNewTextTemplate_hasAlpha(long j, NLESegmentNewTextTemplate nLESegmentNewTextTemplate);

    public static final native boolean NLESegmentNewTextTemplate_old_getNewEffectProtocol(long j, NLESegmentNewTextTemplate nLESegmentNewTextTemplate);

    public static final native boolean NLESegmentNewTextTemplate_old_getUsePrefabResorce(long j, NLESegmentNewTextTemplate nLESegmentNewTextTemplate);

    public static final native boolean NLESegmentNewTextTemplate_old_hasNewEffectProtocol(long j, NLESegmentNewTextTemplate nLESegmentNewTextTemplate);

    public static final native boolean NLESegmentNewTextTemplate_old_hasUsePrefabResorce(long j, NLESegmentNewTextTemplate nLESegmentNewTextTemplate);

    public static final native void NLESegmentNewTextTemplate_old_setNewEffectProtocol(long j, NLESegmentNewTextTemplate nLESegmentNewTextTemplate, boolean z);

    public static final native void NLESegmentNewTextTemplate_old_setUsePrefabResorce(long j, NLESegmentNewTextTemplate nLESegmentNewTextTemplate, boolean z);

    public static final native boolean NLESegmentNewTextTemplate_removeDependencyResource(long j, NLESegmentNewTextTemplate nLESegmentNewTextTemplate, long j2, NLEResourceNode nLEResourceNode);

    public static final native boolean NLESegmentNewTextTemplate_removeShape(long j, NLESegmentNewTextTemplate nLESegmentNewTextTemplate, long j2, NLETextShape nLETextShape);

    public static final native boolean NLESegmentNewTextTemplate_removeSticker(long j, NLESegmentNewTextTemplate nLESegmentNewTextTemplate, long j2, NLEStickerClip nLEStickerClip);

    public static final native boolean NLESegmentNewTextTemplate_removeTextClip(long j, NLESegmentNewTextTemplate nLESegmentNewTextTemplate, long j2, NLETextClip nLETextClip);

    public static final native void NLESegmentNewTextTemplate_setAlpha(long j, NLESegmentNewTextTemplate nLESegmentNewTextTemplate, float f);

    public static final native void NLESegmentNewTextTemplate_setDraftScene(long j, NLESegmentNewTextTemplate nLESegmentNewTextTemplate, long j2, NLEResourceNode nLEResourceNode);

    public static final native void NLESegmentNewTextTemplate_setEffectSDKFile(long j, NLESegmentNewTextTemplate nLESegmentNewTextTemplate, long j2, NLEResourceNode nLEResourceNode);

    public static final native long NLESegmentPreMvp_SWIGSmartPtrUpcast(long j);

    public static final native long NLESegmentPreMvp_clone(long j, NLESegmentPreMvp nLESegmentPreMvp);

    public static final native long NLESegmentPreMvp_dynamicCast(long j, NLENode nLENode);

    public static final native double NLESegmentPreMvp_old_getPosXInCanvas(long j, NLESegmentPreMvp nLESegmentPreMvp);

    public static final native double NLESegmentPreMvp_old_getPosYInCanvas(long j, NLESegmentPreMvp nLESegmentPreMvp);

    public static final native double NLESegmentPreMvp_old_getRotation(long j, NLESegmentPreMvp nLESegmentPreMvp);

    public static final native double NLESegmentPreMvp_old_getScale(long j, NLESegmentPreMvp nLESegmentPreMvp);

    public static final native double NLESegmentPreMvp_old_getWidthHeightRatio(long j, NLESegmentPreMvp nLESegmentPreMvp);

    public static final native boolean NLESegmentPreMvp_old_hasPosXInCanvas(long j, NLESegmentPreMvp nLESegmentPreMvp);

    public static final native boolean NLESegmentPreMvp_old_hasPosYInCanvas(long j, NLESegmentPreMvp nLESegmentPreMvp);

    public static final native boolean NLESegmentPreMvp_old_hasRotation(long j, NLESegmentPreMvp nLESegmentPreMvp);

    public static final native boolean NLESegmentPreMvp_old_hasScale(long j, NLESegmentPreMvp nLESegmentPreMvp);

    public static final native boolean NLESegmentPreMvp_old_hasWidthHeightRatio(long j, NLESegmentPreMvp nLESegmentPreMvp);

    public static final native void NLESegmentPreMvp_old_setPosXInCanvas(long j, NLESegmentPreMvp nLESegmentPreMvp, double d);

    public static final native void NLESegmentPreMvp_old_setPosYInCanvas(long j, NLESegmentPreMvp nLESegmentPreMvp, double d);

    public static final native void NLESegmentPreMvp_old_setRotation(long j, NLESegmentPreMvp nLESegmentPreMvp, double d);

    public static final native void NLESegmentPreMvp_old_setScale(long j, NLESegmentPreMvp nLESegmentPreMvp, double d);

    public static final native void NLESegmentPreMvp_old_setWidthHeightRatio(long j, NLESegmentPreMvp nLESegmentPreMvp, double d);

    public static final native long NLESegmentSticker_SWIGSmartPtrUpcast(long j);

    public static final native void NLESegmentSticker_addStickerAnimation(long j, NLESegmentSticker nLESegmentSticker, long j2, NLEStyStickerAnim nLEStyStickerAnim);

    public static final native void NLESegmentSticker_clearStickerAnimation(long j, NLESegmentSticker nLESegmentSticker);

    public static final native long NLESegmentSticker_clone(long j, NLESegmentSticker nLESegmentSticker);

    public static final native long NLESegmentSticker_dynamicCast(long j, NLENode nLENode);

    public static final native long NLESegmentSticker_getAnimation(long j, NLESegmentSticker nLESegmentSticker);

    public static final native ArrayList NLESegmentSticker_getInfoStringList(long j, NLESegmentSticker nLESegmentSticker);

    public static final native ArrayList NLESegmentSticker_getStickerAnimations(long j, NLESegmentSticker nLESegmentSticker);

    public static final native float NLESegmentSticker_old_getAlpha(long j, NLESegmentSticker nLESegmentSticker);

    public static final native String NLESegmentSticker_old_getEffectInfo(long j, NLESegmentSticker nLESegmentSticker);

    public static final native boolean NLESegmentSticker_old_getVisible(long j, NLESegmentSticker nLESegmentSticker);

    public static final native boolean NLESegmentSticker_old_hasAlpha(long j, NLESegmentSticker nLESegmentSticker);

    public static final native boolean NLESegmentSticker_old_hasEffectInfo(long j, NLESegmentSticker nLESegmentSticker);

    public static final native boolean NLESegmentSticker_old_hasVisible(long j, NLESegmentSticker nLESegmentSticker);

    public static final native void NLESegmentSticker_old_setAlpha(long j, NLESegmentSticker nLESegmentSticker, float f);

    public static final native void NLESegmentSticker_old_setEffectInfo(long j, NLESegmentSticker nLESegmentSticker, String str);

    public static final native void NLESegmentSticker_old_setVisible(long j, NLESegmentSticker nLESegmentSticker, boolean z);

    public static final native boolean NLESegmentSticker_removeStickerAnimation(long j, NLESegmentSticker nLESegmentSticker, long j2, NLEStyStickerAnim nLEStyStickerAnim);

    public static final native void NLESegmentSticker_setAnimation(long j, NLESegmentSticker nLESegmentSticker, long j2, NLEStyStickerAnim nLEStyStickerAnim);

    public static final native void NLESegmentSticker_setInfoStringList(long j, NLESegmentSticker nLESegmentSticker, ArrayList arrayList);

    public static final native long NLESegmentSubtitleSticker_SWIGSmartPtrUpcast(long j);

    public static final native long NLESegmentSubtitleSticker_clone(long j, NLESegmentSubtitleSticker nLESegmentSubtitleSticker);

    public static final native long NLESegmentSubtitleSticker_dynamicCast(long j, NLENode nLENode);

    public static final native long NLESegmentSubtitleSticker_getEffectSDKFile(long j, NLESegmentSubtitleSticker nLESegmentSubtitleSticker);

    public static final native long NLESegmentSubtitleSticker_getResource(long j, NLESegmentSubtitleSticker nLESegmentSubtitleSticker);

    public static final native long NLESegmentSubtitleSticker_getSRTFile(long j, NLESegmentSubtitleSticker nLESegmentSubtitleSticker);

    public static final native long NLESegmentSubtitleSticker_getStyle(long j, NLESegmentSubtitleSticker nLESegmentSubtitleSticker);

    public static final native String NLESegmentSubtitleSticker_old_getConnectedAudioSlotUUID(long j, NLESegmentSubtitleSticker nLESegmentSubtitleSticker);

    public static final native long NLESegmentSubtitleSticker_old_getTimeClipEnd(long j, NLESegmentSubtitleSticker nLESegmentSubtitleSticker);

    public static final native long NLESegmentSubtitleSticker_old_getTimeClipStart(long j, NLESegmentSubtitleSticker nLESegmentSubtitleSticker);

    public static final native boolean NLESegmentSubtitleSticker_old_hasConnectedAudioSlotUUID(long j, NLESegmentSubtitleSticker nLESegmentSubtitleSticker);

    public static final native boolean NLESegmentSubtitleSticker_old_hasTimeClipEnd(long j, NLESegmentSubtitleSticker nLESegmentSubtitleSticker);

    public static final native boolean NLESegmentSubtitleSticker_old_hasTimeClipStart(long j, NLESegmentSubtitleSticker nLESegmentSubtitleSticker);

    public static final native void NLESegmentSubtitleSticker_old_setConnectedAudioSlotUUID(long j, NLESegmentSubtitleSticker nLESegmentSubtitleSticker, String str);

    public static final native void NLESegmentSubtitleSticker_old_setTimeClipEnd(long j, NLESegmentSubtitleSticker nLESegmentSubtitleSticker, long j2);

    public static final native void NLESegmentSubtitleSticker_old_setTimeClipStart(long j, NLESegmentSubtitleSticker nLESegmentSubtitleSticker, long j2);

    public static final native void NLESegmentSubtitleSticker_setEffectSDKFile(long j, NLESegmentSubtitleSticker nLESegmentSubtitleSticker, long j2, NLEResourceNode nLEResourceNode);

    public static final native void NLESegmentSubtitleSticker_setSRTFile(long j, NLESegmentSubtitleSticker nLESegmentSubtitleSticker, long j2, NLEResourceNode nLEResourceNode);

    public static final native void NLESegmentSubtitleSticker_setStyle(long j, NLESegmentSubtitleSticker nLESegmentSubtitleSticker, long j2, NLEStyText nLEStyText);

    public static final native long NLESegmentTextSticker_SWIGSmartPtrUpcast(long j);

    public static final native long NLESegmentTextSticker_clone(long j, NLESegmentTextSticker nLESegmentTextSticker);

    public static final native long NLESegmentTextSticker_dynamicCast(long j, NLENode nLENode);

    public static final native boolean NLESegmentTextSticker_getNewEffectProtocol(long j, NLESegmentTextSticker nLESegmentTextSticker);

    public static final native long NLESegmentTextSticker_getStyle(long j, NLESegmentTextSticker nLESegmentTextSticker);

    public static final native int NLESegmentTextSticker_getType(long j, NLESegmentTextSticker nLESegmentTextSticker);

    public static final native boolean NLESegmentTextSticker_hasNewEffectProtocol(long j, NLESegmentTextSticker nLESegmentTextSticker);

    public static final native String NLESegmentTextSticker_old_getContent(long j, NLESegmentTextSticker nLESegmentTextSticker);

    public static final native boolean NLESegmentTextSticker_old_getIsRichtext(long j, NLESegmentTextSticker nLESegmentTextSticker);

    public static final native String NLESegmentTextSticker_old_getRichContent(long j, NLESegmentTextSticker nLESegmentTextSticker);

    public static final native boolean NLESegmentTextSticker_old_hasContent(long j, NLESegmentTextSticker nLESegmentTextSticker);

    public static final native boolean NLESegmentTextSticker_old_hasIsRichtext(long j, NLESegmentTextSticker nLESegmentTextSticker);

    public static final native boolean NLESegmentTextSticker_old_hasRichContent(long j, NLESegmentTextSticker nLESegmentTextSticker);

    public static final native void NLESegmentTextSticker_old_setContent(long j, NLESegmentTextSticker nLESegmentTextSticker, String str);

    public static final native void NLESegmentTextSticker_old_setIsRichtext(long j, NLESegmentTextSticker nLESegmentTextSticker, boolean z);

    public static final native void NLESegmentTextSticker_old_setRichContent(long j, NLESegmentTextSticker nLESegmentTextSticker, String str);

    public static final native void NLESegmentTextSticker_setEffectSDKJsonString(long j, NLESegmentTextSticker nLESegmentTextSticker, String str);

    public static final native void NLESegmentTextSticker_setNewEffectProtocol(long j, NLESegmentTextSticker nLESegmentTextSticker, boolean z);

    public static final native void NLESegmentTextSticker_setStyle(long j, NLESegmentTextSticker nLESegmentTextSticker, long j2, NLEStyText nLEStyText);

    public static final native String NLESegmentTextSticker_toEffectJson(long j, NLESegmentTextSticker nLESegmentTextSticker);

    public static final native long NLESegmentTextTemplate_SWIGSmartPtrUpcast(long j);

    public static final native void NLESegmentTextTemplate_addDependResource(long j, NLESegmentTextTemplate nLESegmentTextTemplate, long j2, NLEResourceNode nLEResourceNode);

    public static final native void NLESegmentTextTemplate_addFallbackFont(long j, NLESegmentTextTemplate nLESegmentTextTemplate, long j2, NLEResourceNode nLEResourceNode);

    public static final native void NLESegmentTextTemplate_addFont(long j, NLESegmentTextTemplate nLESegmentTextTemplate, long j2, NLEResourceNode nLEResourceNode);

    public static final native void NLESegmentTextTemplate_addTextClip(long j, NLESegmentTextTemplate nLESegmentTextTemplate, long j2, NLETextTemplateClip nLETextTemplateClip);

    public static final native void NLESegmentTextTemplate_clearDependResource(long j, NLESegmentTextTemplate nLESegmentTextTemplate);

    public static final native void NLESegmentTextTemplate_clearFallbackFont(long j, NLESegmentTextTemplate nLESegmentTextTemplate);

    public static final native void NLESegmentTextTemplate_clearFont(long j, NLESegmentTextTemplate nLESegmentTextTemplate);

    public static final native void NLESegmentTextTemplate_clearTextClip(long j, NLESegmentTextTemplate nLESegmentTextTemplate);

    public static final native long NLESegmentTextTemplate_clone(long j, NLESegmentTextTemplate nLESegmentTextTemplate);

    public static final native long NLESegmentTextTemplate_dynamicCast(long j, NLENode nLENode);

    public static final native ArrayList NLESegmentTextTemplate_getDependResources(long j, NLESegmentTextTemplate nLESegmentTextTemplate);

    public static final native long NLESegmentTextTemplate_getEffectSDKFile(long j, NLESegmentTextTemplate nLESegmentTextTemplate);

    public static final native ArrayList NLESegmentTextTemplate_getFallbackFonts(long j, NLESegmentTextTemplate nLESegmentTextTemplate);

    public static final native ArrayList NLESegmentTextTemplate_getFonts(long j, NLESegmentTextTemplate nLESegmentTextTemplate);

    public static final native long NLESegmentTextTemplate_getResource(long j, NLESegmentTextTemplate nLESegmentTextTemplate);

    public static final native ArrayList NLESegmentTextTemplate_getTextClips(long j, NLESegmentTextTemplate nLESegmentTextTemplate);

    public static final native int NLESegmentTextTemplate_getType(long j, NLESegmentTextTemplate nLESegmentTextTemplate);

    public static final native String NLESegmentTextTemplate_old_getAliasType(long j, NLESegmentTextTemplate nLESegmentTextTemplate);

    public static final native float NLESegmentTextTemplate_old_getAlpha(long j, NLESegmentTextTemplate nLESegmentTextTemplate);

    public static final native long NLESegmentTextTemplate_old_getFixedTime(long j, NLESegmentTextTemplate nLESegmentTextTemplate);

    public static final native boolean NLESegmentTextTemplate_old_getIsDynamic(long j, NLESegmentTextTemplate nLESegmentTextTemplate);

    public static final native boolean NLESegmentTextTemplate_old_getNewEffectProtocol(long j, NLESegmentTextTemplate nLESegmentTextTemplate);

    public static final native boolean NLESegmentTextTemplate_old_getUsePrefabResorce(long j, NLESegmentTextTemplate nLESegmentTextTemplate);

    public static final native boolean NLESegmentTextTemplate_old_getVisible(long j, NLESegmentTextTemplate nLESegmentTextTemplate);

    public static final native boolean NLESegmentTextTemplate_old_hasAliasType(long j, NLESegmentTextTemplate nLESegmentTextTemplate);

    public static final native boolean NLESegmentTextTemplate_old_hasAlpha(long j, NLESegmentTextTemplate nLESegmentTextTemplate);

    public static final native boolean NLESegmentTextTemplate_old_hasFixedTime(long j, NLESegmentTextTemplate nLESegmentTextTemplate);

    public static final native boolean NLESegmentTextTemplate_old_hasIsDynamic(long j, NLESegmentTextTemplate nLESegmentTextTemplate);

    public static final native boolean NLESegmentTextTemplate_old_hasNewEffectProtocol(long j, NLESegmentTextTemplate nLESegmentTextTemplate);

    public static final native boolean NLESegmentTextTemplate_old_hasUsePrefabResorce(long j, NLESegmentTextTemplate nLESegmentTextTemplate);

    public static final native boolean NLESegmentTextTemplate_old_hasVisible(long j, NLESegmentTextTemplate nLESegmentTextTemplate);

    public static final native void NLESegmentTextTemplate_old_setAliasType(long j, NLESegmentTextTemplate nLESegmentTextTemplate, String str);

    public static final native void NLESegmentTextTemplate_old_setAlpha(long j, NLESegmentTextTemplate nLESegmentTextTemplate, float f);

    public static final native void NLESegmentTextTemplate_old_setFixedTime(long j, NLESegmentTextTemplate nLESegmentTextTemplate, long j2);

    public static final native void NLESegmentTextTemplate_old_setIsDynamic(long j, NLESegmentTextTemplate nLESegmentTextTemplate, boolean z);

    public static final native void NLESegmentTextTemplate_old_setNewEffectProtocol(long j, NLESegmentTextTemplate nLESegmentTextTemplate, boolean z);

    public static final native void NLESegmentTextTemplate_old_setUsePrefabResorce(long j, NLESegmentTextTemplate nLESegmentTextTemplate, boolean z);

    public static final native void NLESegmentTextTemplate_old_setVisible(long j, NLESegmentTextTemplate nLESegmentTextTemplate, boolean z);

    public static final native boolean NLESegmentTextTemplate_removeDependResource(long j, NLESegmentTextTemplate nLESegmentTextTemplate, long j2, NLEResourceNode nLEResourceNode);

    public static final native boolean NLESegmentTextTemplate_removeFallbackFont(long j, NLESegmentTextTemplate nLESegmentTextTemplate, long j2, NLEResourceNode nLEResourceNode);

    public static final native boolean NLESegmentTextTemplate_removeFont(long j, NLESegmentTextTemplate nLESegmentTextTemplate, long j2, NLEResourceNode nLEResourceNode);

    public static final native boolean NLESegmentTextTemplate_removeTextClip(long j, NLESegmentTextTemplate nLESegmentTextTemplate, long j2, NLETextTemplateClip nLETextTemplateClip);

    public static final native void NLESegmentTextTemplate_setEffectSDKFile(long j, NLESegmentTextTemplate nLESegmentTextTemplate, long j2, NLEResourceNode nLEResourceNode);

    public static final native long NLESegmentTimeEffect_SWIGSmartPtrUpcast(long j);

    public static final native long NLESegmentTimeEffect_clone(long j, NLESegmentTimeEffect nLESegmentTimeEffect);

    public static final native long NLESegmentTimeEffect_dynamicCast(long j, NLENode nLENode);

    public static final native int NLESegmentTimeEffect_getType(long j, NLESegmentTimeEffect nLESegmentTimeEffect);

    public static final native long NLESegmentTimeEffect_old_getTimeEffectType(long j, NLESegmentTimeEffect nLESegmentTimeEffect);

    public static final native boolean NLESegmentTimeEffect_old_hasTimeEffectType(long j, NLESegmentTimeEffect nLESegmentTimeEffect);

    public static final native void NLESegmentTimeEffect_old_setTimeEffectType(long j, NLESegmentTimeEffect nLESegmentTimeEffect, long j2);

    public static final native long NLESegmentTransition_SWIGSmartPtrUpcast(long j);

    public static final native long NLESegmentTransition_clone(long j, NLESegmentTransition nLESegmentTransition);

    public static final native long NLESegmentTransition_dynamicCast(long j, NLENode nLENode);

    public static final native long NLESegmentTransition_getDuration(long j, NLESegmentTransition nLESegmentTransition);

    public static final native long NLESegmentTransition_getEffectSDKTransition(long j, NLESegmentTransition nLESegmentTransition);

    public static final native long NLESegmentTransition_getResource(long j, NLESegmentTransition nLESegmentTransition);

    public static final native int NLESegmentTransition_old_getMediaTransType(long j, NLESegmentTransition nLESegmentTransition);

    public static final native boolean NLESegmentTransition_old_getOverlap(long j, NLESegmentTransition nLESegmentTransition);

    public static final native boolean NLESegmentTransition_old_getTimeChange(long j, NLESegmentTransition nLESegmentTransition);

    public static final native long NLESegmentTransition_old_getTransitionDuration(long j, NLESegmentTransition nLESegmentTransition);

    public static final native boolean NLESegmentTransition_old_hasMediaTransType(long j, NLESegmentTransition nLESegmentTransition);

    public static final native boolean NLESegmentTransition_old_hasOverlap(long j, NLESegmentTransition nLESegmentTransition);

    public static final native boolean NLESegmentTransition_old_hasTimeChange(long j, NLESegmentTransition nLESegmentTransition);

    public static final native boolean NLESegmentTransition_old_hasTransitionDuration(long j, NLESegmentTransition nLESegmentTransition);

    public static final native void NLESegmentTransition_old_setMediaTransType(long j, NLESegmentTransition nLESegmentTransition, int i);

    public static final native void NLESegmentTransition_old_setOverlap(long j, NLESegmentTransition nLESegmentTransition, boolean z);

    public static final native void NLESegmentTransition_old_setTimeChange(long j, NLESegmentTransition nLESegmentTransition, boolean z);

    public static final native void NLESegmentTransition_old_setTransitionDuration(long j, NLESegmentTransition nLESegmentTransition, long j2);

    public static final native void NLESegmentTransition_setEffectSDKTransition(long j, NLESegmentTransition nLESegmentTransition, long j2, NLEResourceNode nLEResourceNode);

    public static final native long NLESegmentVideoAnimation_SWIGSmartPtrUpcast(long j);

    public static final native long NLESegmentVideoAnimation_clone(long j, NLESegmentVideoAnimation nLESegmentVideoAnimation);

    public static final native long NLESegmentVideoAnimation_dynamicCast(long j, NLENode nLENode);

    public static final native long NLESegmentVideoAnimation_getDuration(long j, NLESegmentVideoAnimation nLESegmentVideoAnimation);

    public static final native long NLESegmentVideoAnimation_getEffectSDKVideoAnimation(long j, NLESegmentVideoAnimation nLESegmentVideoAnimation);

    public static final native long NLESegmentVideoAnimation_getResource(long j, NLESegmentVideoAnimation nLESegmentVideoAnimation);

    public static final native String NLESegmentVideoAnimation_old_getAnimJsonParam(long j, NLESegmentVideoAnimation nLESegmentVideoAnimation);

    public static final native long NLESegmentVideoAnimation_old_getAnimationDuration(long j, NLESegmentVideoAnimation nLESegmentVideoAnimation);

    public static final native boolean NLESegmentVideoAnimation_old_hasAnimJsonParam(long j, NLESegmentVideoAnimation nLESegmentVideoAnimation);

    public static final native boolean NLESegmentVideoAnimation_old_hasAnimationDuration(long j, NLESegmentVideoAnimation nLESegmentVideoAnimation);

    public static final native void NLESegmentVideoAnimation_old_setAnimJsonParam(long j, NLESegmentVideoAnimation nLESegmentVideoAnimation, String str);

    public static final native void NLESegmentVideoAnimation_old_setAnimationDuration(long j, NLESegmentVideoAnimation nLESegmentVideoAnimation, long j2);

    public static final native void NLESegmentVideoAnimation_setEffectSDKVideoAnimation(long j, NLESegmentVideoAnimation nLESegmentVideoAnimation, long j2, NLEResourceNode nLEResourceNode);

    public static final native long NLESegmentVideo_SWIGSmartPtrUpcast(long j);

    public static final native long NLESegmentVideo_clone(long j, NLESegmentVideo nLESegmentVideo);

    public static final native long NLESegmentVideo_dynamicCast(long j, NLENode nLENode);

    public static final native long NLESegmentVideo_getBlendFile(long j, NLESegmentVideo nLESegmentVideo);

    public static final native long NLESegmentVideo_getCanvasStyle(long j, NLESegmentVideo nLESegmentVideo);

    public static final native long NLESegmentVideo_getClip(long j, NLESegmentVideo nLESegmentVideo);

    public static final native long NLESegmentVideo_getCrop(long j, NLESegmentVideo nLESegmentVideo);

    public static final native float NLESegmentVideo_old_getAlpha(long j, NLESegmentVideo nLESegmentVideo);

    public static final native int NLESegmentVideo_old_getClipViewIndex(long j, NLESegmentVideo nLESegmentVideo);

    public static final native boolean NLESegmentVideo_old_getEnableAudio(long j, NLESegmentVideo nLESegmentVideo);

    public static final native boolean NLESegmentVideo_old_getIsWithEffect(long j, NLESegmentVideo nLESegmentVideo);

    public static final native boolean NLESegmentVideo_old_getLoopDecode(long j, NLESegmentVideo nLESegmentVideo);

    public static final native int NLESegmentVideo_old_getQualityScoreType(long j, NLESegmentVideo nLESegmentVideo);

    public static final native String NLESegmentVideo_old_getScoreSequenceId(long j, NLESegmentVideo nLESegmentVideo);

    public static final native boolean NLESegmentVideo_old_hasAlpha(long j, NLESegmentVideo nLESegmentVideo);

    public static final native boolean NLESegmentVideo_old_hasClipViewIndex(long j, NLESegmentVideo nLESegmentVideo);

    public static final native boolean NLESegmentVideo_old_hasEnableAudio(long j, NLESegmentVideo nLESegmentVideo);

    public static final native boolean NLESegmentVideo_old_hasIsWithEffect(long j, NLESegmentVideo nLESegmentVideo);

    public static final native boolean NLESegmentVideo_old_hasLoopDecode(long j, NLESegmentVideo nLESegmentVideo);

    public static final native boolean NLESegmentVideo_old_hasQualityScoreType(long j, NLESegmentVideo nLESegmentVideo);

    public static final native boolean NLESegmentVideo_old_hasScoreSequenceId(long j, NLESegmentVideo nLESegmentVideo);

    public static final native void NLESegmentVideo_old_setAlpha(long j, NLESegmentVideo nLESegmentVideo, float f);

    public static final native void NLESegmentVideo_old_setClipViewIndex(long j, NLESegmentVideo nLESegmentVideo, int i);

    public static final native void NLESegmentVideo_old_setEnableAudio(long j, NLESegmentVideo nLESegmentVideo, boolean z);

    public static final native void NLESegmentVideo_old_setIsWithEffect(long j, NLESegmentVideo nLESegmentVideo, boolean z);

    public static final native void NLESegmentVideo_old_setLoopDecode(long j, NLESegmentVideo nLESegmentVideo, boolean z);

    public static final native void NLESegmentVideo_old_setQualityScoreType(long j, NLESegmentVideo nLESegmentVideo, int i);

    public static final native void NLESegmentVideo_old_setScoreSequenceId(long j, NLESegmentVideo nLESegmentVideo, String str);

    public static final native void NLESegmentVideo_setBlendFile(long j, NLESegmentVideo nLESegmentVideo, long j2, NLEResourceNode nLEResourceNode);

    public static final native void NLESegmentVideo_setCanvasStyle(long j, NLESegmentVideo nLESegmentVideo, long j2, NLEStyCanvas nLEStyCanvas);

    public static final native void NLESegmentVideo_setClip(long j, NLESegmentVideo nLESegmentVideo, long j2, NLEStyClip nLEStyClip);

    public static final native void NLESegmentVideo_setCrop(long j, NLESegmentVideo nLESegmentVideo, long j2, NLEStyCrop nLEStyCrop);

    public static final native long NLESegmentVirtual_SWIGSmartPtrUpcast(long j);

    public static final native void NLESegmentVirtual_addVirtualKeyValues(long j, NLESegmentVirtual nLESegmentVirtual, long j2, NLEStringStringPair nLEStringStringPair);

    public static final native void NLESegmentVirtual_clearVirtualKeyValues(long j, NLESegmentVirtual nLESegmentVirtual);

    public static final native long NLESegmentVirtual_clone(long j, NLESegmentVirtual nLESegmentVirtual);

    public static final native long NLESegmentVirtual_dynamicCast(long j, NLENode nLENode);

    public static final native long NLESegmentVirtual_getResource(long j, NLESegmentVirtual nLESegmentVirtual);

    public static final native ArrayList NLESegmentVirtual_getVirtualKeyValuess(long j, NLESegmentVirtual nLESegmentVirtual);

    public static final native long NLESegmentVirtual_getVirtualResource(long j, NLESegmentVirtual nLESegmentVirtual);

    public static final native String NLESegmentVirtual_old_getVirtualType(long j, NLESegmentVirtual nLESegmentVirtual);

    public static final native boolean NLESegmentVirtual_old_hasVirtualType(long j, NLESegmentVirtual nLESegmentVirtual);

    public static final native void NLESegmentVirtual_old_setVirtualType(long j, NLESegmentVirtual nLESegmentVirtual, String str);

    public static final native boolean NLESegmentVirtual_removeVirtualKeyValues(long j, NLESegmentVirtual nLESegmentVirtual, long j2, NLEStringStringPair nLEStringStringPair);

    public static final native void NLESegmentVirtual_setVirtualResource(long j, NLESegmentVirtual nLESegmentVirtual, long j2, NLEResourceNode nLEResourceNode);

    public static final native long NLESegment_SWIGSmartPtrUpcast(long j);

    public static final native long NLESegment_clone(long j, NLESegment nLESegment);

    public static final native long NLESegment_dynamicCast(long j, NLENode nLENode);

    public static final native long NLESegment_getDuration(long j, NLESegment nLESegment);

    public static final native long NLESegment_getResource(long j, NLESegment nLESegment);

    public static final native int NLESegment_getType(long j, NLESegment nLESegment);

    public static final native long NLEShadowCalculator_calculateDistanceAndAngle(long j, ShadowOffset shadowOffset);

    public static final native long NLEShadowCalculator_calculateShadowOffset(long j, EffectCamShadowData effectCamShadowData);

    public static final native long NLESizeUtils_NLESizeMake(float f, float f2);

    public static final native String NLESize_debug(long j, NLESize nLESize);

    public static final native float NLESize_height_get(long j, NLESize nLESize);

    public static final native void NLESize_height_set(long j, NLESize nLESize, float f);

    public static final native boolean NLESize_valid(long j, NLESize nLESize);

    public static final native float NLESize_width_get(long j, NLESize nLESize);

    public static final native void NLESize_width_set(long j, NLESize nLESize, float f);

    public static final native long NLEStickerClip_SWIGSmartPtrUpcast(long j);

    public static final native long NLEStickerClip_clone(long j, NLEStickerClip nLEStickerClip);

    public static final native long NLEStickerClip_dynamicCast(long j, NLENode nLENode);

    public static final native long NLEStringFloatPair_SWIGSmartPtrUpcast(long j);

    public static final native String NLEStringFloatPair_UIANNOTATION_DEFAULT_VALUE_KEY_get();

    public static final native String NLEStringFloatPair_UIANNOTATION_MAX_VALUE_KEY_get();

    public static final native String NLEStringFloatPair_UIANNOTATION_MIN_VALUE_KEY_get();

    public static final native long NLEStringFloatPair_clone(long j, NLEStringFloatPair nLEStringFloatPair);

    public static final native long NLEStringFloatPair_dynamicCast(long j, NLENode nLENode);

    public static final native String NLEStringFloatPair_old_getFirst(long j, NLEStringFloatPair nLEStringFloatPair);

    public static final native float NLEStringFloatPair_old_getSecond(long j, NLEStringFloatPair nLEStringFloatPair);

    public static final native boolean NLEStringFloatPair_old_hasFirst(long j, NLEStringFloatPair nLEStringFloatPair);

    public static final native boolean NLEStringFloatPair_old_hasSecond(long j, NLEStringFloatPair nLEStringFloatPair);

    public static final native void NLEStringFloatPair_old_setFirst(long j, NLEStringFloatPair nLEStringFloatPair, String str);

    public static final native void NLEStringFloatPair_old_setSecond(long j, NLEStringFloatPair nLEStringFloatPair, float f);

    public static final native long NLEStringStringPair_SWIGSmartPtrUpcast(long j);

    public static final native long NLEStringStringPair_clone(long j, NLEStringStringPair nLEStringStringPair);

    public static final native long NLEStringStringPair_dynamicCast(long j, NLENode nLENode);

    public static final native String NLEStringStringPair_old_getFirst(long j, NLEStringStringPair nLEStringStringPair);

    public static final native String NLEStringStringPair_old_getSecond(long j, NLEStringStringPair nLEStringStringPair);

    public static final native boolean NLEStringStringPair_old_hasFirst(long j, NLEStringStringPair nLEStringStringPair);

    public static final native boolean NLEStringStringPair_old_hasSecond(long j, NLEStringStringPair nLEStringStringPair);

    public static final native void NLEStringStringPair_old_setFirst(long j, NLEStringStringPair nLEStringStringPair, String str);

    public static final native void NLEStringStringPair_old_setSecond(long j, NLEStringStringPair nLEStringStringPair, String str);

    public static final native long NLEStyBasicAttributes_SWIGSmartPtrUpcast(long j);

    public static final native void NLEStyBasicAttributes_addAnimInfos(long j, NLEStyBasicAttributes nLEStyBasicAttributes, long j2, NLEStyStickerAnim nLEStyStickerAnim);

    public static final native void NLEStyBasicAttributes_clearAnimInfos(long j, NLEStyBasicAttributes nLEStyBasicAttributes);

    public static final native long NLEStyBasicAttributes_clone(long j, NLEStyBasicAttributes nLEStyBasicAttributes);

    public static final native long NLEStyBasicAttributes_dynamicCast(long j, NLENode nLENode);

    public static final native ArrayList NLEStyBasicAttributes_getAnimInfoss(long j, NLEStyBasicAttributes nLEStyBasicAttributes);

    public static final native long NLEStyBasicAttributes_getResource(long j, NLEStyBasicAttributes nLEStyBasicAttributes);

    public static final native float NLEStyBasicAttributes_old_getAlpha(long j, NLEStyBasicAttributes nLEStyBasicAttributes);

    public static final native float NLEStyBasicAttributes_old_getDuration(long j, NLEStyBasicAttributes nLEStyBasicAttributes);

    public static final native boolean NLEStyBasicAttributes_old_getFlipX(long j, NLEStyBasicAttributes nLEStyBasicAttributes);

    public static final native boolean NLEStyBasicAttributes_old_getFlipY(long j, NLEStyBasicAttributes nLEStyBasicAttributes);

    public static final native int NLEStyBasicAttributes_old_getLayerOrder(long j, NLEStyBasicAttributes nLEStyBasicAttributes);

    public static final native boolean NLEStyBasicAttributes_old_getMainTextTitle(long j, NLEStyBasicAttributes nLEStyBasicAttributes);

    public static final native float NLEStyBasicAttributes_old_getPositionX(long j, NLEStyBasicAttributes nLEStyBasicAttributes);

    public static final native float NLEStyBasicAttributes_old_getPositionY(long j, NLEStyBasicAttributes nLEStyBasicAttributes);

    public static final native float NLEStyBasicAttributes_old_getRotation(long j, NLEStyBasicAttributes nLEStyBasicAttributes);

    public static final native float NLEStyBasicAttributes_old_getScaleX(long j, NLEStyBasicAttributes nLEStyBasicAttributes);

    public static final native float NLEStyBasicAttributes_old_getScaleY(long j, NLEStyBasicAttributes nLEStyBasicAttributes);

    public static final native float NLEStyBasicAttributes_old_getStartTime(long j, NLEStyBasicAttributes nLEStyBasicAttributes);

    public static final native boolean NLEStyBasicAttributes_old_getVisible(long j, NLEStyBasicAttributes nLEStyBasicAttributes);

    public static final native String NLEStyBasicAttributes_old_getWidgetName(long j, NLEStyBasicAttributes nLEStyBasicAttributes);

    public static final native boolean NLEStyBasicAttributes_old_hasAlpha(long j, NLEStyBasicAttributes nLEStyBasicAttributes);

    public static final native boolean NLEStyBasicAttributes_old_hasDuration(long j, NLEStyBasicAttributes nLEStyBasicAttributes);

    public static final native boolean NLEStyBasicAttributes_old_hasFlipX(long j, NLEStyBasicAttributes nLEStyBasicAttributes);

    public static final native boolean NLEStyBasicAttributes_old_hasFlipY(long j, NLEStyBasicAttributes nLEStyBasicAttributes);

    public static final native boolean NLEStyBasicAttributes_old_hasLayerOrder(long j, NLEStyBasicAttributes nLEStyBasicAttributes);

    public static final native boolean NLEStyBasicAttributes_old_hasMainTextTitle(long j, NLEStyBasicAttributes nLEStyBasicAttributes);

    public static final native boolean NLEStyBasicAttributes_old_hasPositionX(long j, NLEStyBasicAttributes nLEStyBasicAttributes);

    public static final native boolean NLEStyBasicAttributes_old_hasPositionY(long j, NLEStyBasicAttributes nLEStyBasicAttributes);

    public static final native boolean NLEStyBasicAttributes_old_hasRotation(long j, NLEStyBasicAttributes nLEStyBasicAttributes);

    public static final native boolean NLEStyBasicAttributes_old_hasScaleX(long j, NLEStyBasicAttributes nLEStyBasicAttributes);

    public static final native boolean NLEStyBasicAttributes_old_hasScaleY(long j, NLEStyBasicAttributes nLEStyBasicAttributes);

    public static final native boolean NLEStyBasicAttributes_old_hasStartTime(long j, NLEStyBasicAttributes nLEStyBasicAttributes);

    public static final native boolean NLEStyBasicAttributes_old_hasVisible(long j, NLEStyBasicAttributes nLEStyBasicAttributes);

    public static final native boolean NLEStyBasicAttributes_old_hasWidgetName(long j, NLEStyBasicAttributes nLEStyBasicAttributes);

    public static final native void NLEStyBasicAttributes_old_setAlpha(long j, NLEStyBasicAttributes nLEStyBasicAttributes, float f);

    public static final native void NLEStyBasicAttributes_old_setDuration(long j, NLEStyBasicAttributes nLEStyBasicAttributes, float f);

    public static final native void NLEStyBasicAttributes_old_setFlipX(long j, NLEStyBasicAttributes nLEStyBasicAttributes, boolean z);

    public static final native void NLEStyBasicAttributes_old_setFlipY(long j, NLEStyBasicAttributes nLEStyBasicAttributes, boolean z);

    public static final native void NLEStyBasicAttributes_old_setLayerOrder(long j, NLEStyBasicAttributes nLEStyBasicAttributes, int i);

    public static final native void NLEStyBasicAttributes_old_setMainTextTitle(long j, NLEStyBasicAttributes nLEStyBasicAttributes, boolean z);

    public static final native void NLEStyBasicAttributes_old_setPositionX(long j, NLEStyBasicAttributes nLEStyBasicAttributes, float f);

    public static final native void NLEStyBasicAttributes_old_setPositionY(long j, NLEStyBasicAttributes nLEStyBasicAttributes, float f);

    public static final native void NLEStyBasicAttributes_old_setRotation(long j, NLEStyBasicAttributes nLEStyBasicAttributes, float f);

    public static final native void NLEStyBasicAttributes_old_setScaleX(long j, NLEStyBasicAttributes nLEStyBasicAttributes, float f);

    public static final native void NLEStyBasicAttributes_old_setScaleY(long j, NLEStyBasicAttributes nLEStyBasicAttributes, float f);

    public static final native void NLEStyBasicAttributes_old_setStartTime(long j, NLEStyBasicAttributes nLEStyBasicAttributes, float f);

    public static final native void NLEStyBasicAttributes_old_setVisible(long j, NLEStyBasicAttributes nLEStyBasicAttributes, boolean z);

    public static final native void NLEStyBasicAttributes_old_setWidgetName(long j, NLEStyBasicAttributes nLEStyBasicAttributes, String str);

    public static final native boolean NLEStyBasicAttributes_removeAnimInfos(long j, NLEStyBasicAttributes nLEStyBasicAttributes, long j2, NLEStyStickerAnim nLEStyStickerAnim);

    public static final native void NLEStyBasicAttributes_setResource(long j, NLEStyBasicAttributes nLEStyBasicAttributes, long j2, NLEResourceNode nLEResourceNode);

    public static final native long NLEStyCanvas_SWIGSmartPtrUpcast(long j);

    public static final native long NLEStyCanvas_clone(long j, NLEStyCanvas nLEStyCanvas);

    public static final native long NLEStyCanvas_dynamicCast(long j, NLENode nLENode);

    public static final native long NLEStyCanvas_getImage(long j, NLEStyCanvas nLEStyCanvas);

    public static final native boolean NLEStyCanvas_old_getAntialiasing(long j, NLEStyCanvas nLEStyCanvas);

    public static final native float NLEStyCanvas_old_getBlurRadius(long j, NLEStyCanvas nLEStyCanvas);

    public static final native long NLEStyCanvas_old_getBorderColor(long j, NLEStyCanvas nLEStyCanvas);

    public static final native long NLEStyCanvas_old_getBorderWidth(long j, NLEStyCanvas nLEStyCanvas);

    public static final native long NLEStyCanvas_old_getColor(long j, NLEStyCanvas nLEStyCanvas);

    public static final native long NLEStyCanvas_old_getEndColor(long j, NLEStyCanvas nLEStyCanvas);

    public static final native long NLEStyCanvas_old_getStartColor(long j, NLEStyCanvas nLEStyCanvas);

    public static final native int NLEStyCanvas_old_getType(long j, NLEStyCanvas nLEStyCanvas);

    public static final native boolean NLEStyCanvas_old_hasAntialiasing(long j, NLEStyCanvas nLEStyCanvas);

    public static final native boolean NLEStyCanvas_old_hasBlurRadius(long j, NLEStyCanvas nLEStyCanvas);

    public static final native boolean NLEStyCanvas_old_hasBorderColor(long j, NLEStyCanvas nLEStyCanvas);

    public static final native boolean NLEStyCanvas_old_hasBorderWidth(long j, NLEStyCanvas nLEStyCanvas);

    public static final native boolean NLEStyCanvas_old_hasColor(long j, NLEStyCanvas nLEStyCanvas);

    public static final native boolean NLEStyCanvas_old_hasEndColor(long j, NLEStyCanvas nLEStyCanvas);

    public static final native boolean NLEStyCanvas_old_hasStartColor(long j, NLEStyCanvas nLEStyCanvas);

    public static final native boolean NLEStyCanvas_old_hasType(long j, NLEStyCanvas nLEStyCanvas);

    public static final native void NLEStyCanvas_old_setAntialiasing(long j, NLEStyCanvas nLEStyCanvas, boolean z);

    public static final native void NLEStyCanvas_old_setBlurRadius(long j, NLEStyCanvas nLEStyCanvas, float f);

    public static final native void NLEStyCanvas_old_setBorderColor(long j, NLEStyCanvas nLEStyCanvas, long j2);

    public static final native void NLEStyCanvas_old_setBorderWidth(long j, NLEStyCanvas nLEStyCanvas, long j2);

    public static final native void NLEStyCanvas_old_setColor(long j, NLEStyCanvas nLEStyCanvas, long j2);

    public static final native void NLEStyCanvas_old_setEndColor(long j, NLEStyCanvas nLEStyCanvas, long j2);

    public static final native void NLEStyCanvas_old_setStartColor(long j, NLEStyCanvas nLEStyCanvas, long j2);

    public static final native void NLEStyCanvas_old_setType(long j, NLEStyCanvas nLEStyCanvas, int i);

    public static final native void NLEStyCanvas_setImage(long j, NLEStyCanvas nLEStyCanvas, long j2, NLEResourceNode nLEResourceNode);

    public static final native long NLEStyClip_SWIGSmartPtrUpcast(long j);

    public static final native long NLEStyClip_clone(long j, NLEStyClip nLEStyClip);

    public static final native long NLEStyClip_dynamicCast(long j, NLENode nLENode);

    public static final native long NLEStyClip_getLeftLower(long j, NLEStyClip nLEStyClip);

    public static final native long NLEStyClip_getLeftUpper(long j, NLEStyClip nLEStyClip);

    public static final native long NLEStyClip_getRightLower(long j, NLEStyClip nLEStyClip);

    public static final native long NLEStyClip_getRightUpper(long j, NLEStyClip nLEStyClip);

    public static final native void NLEStyClip_setLeftLower(long j, NLEStyClip nLEStyClip, long j2, NLEPoint nLEPoint);

    public static final native void NLEStyClip_setLeftUpper(long j, NLEStyClip nLEStyClip, long j2, NLEPoint nLEPoint);

    public static final native void NLEStyClip_setRightLower(long j, NLEStyClip nLEStyClip, long j2, NLEPoint nLEPoint);

    public static final native void NLEStyClip_setRightUpper(long j, NLEStyClip nLEStyClip, long j2, NLEPoint nLEPoint);

    public static final native long NLEStyCrop_SWIGSmartPtrUpcast(long j);

    public static final native long NLEStyCrop_clone(long j, NLEStyCrop nLEStyCrop);

    public static final native long NLEStyCrop_dynamicCast(long j, NLENode nLENode);

    public static final native float NLEStyCrop_getXLeftLower(long j, NLEStyCrop nLEStyCrop);

    public static final native float NLEStyCrop_getXLeftUpper(long j, NLEStyCrop nLEStyCrop);

    public static final native float NLEStyCrop_getXRightLower(long j, NLEStyCrop nLEStyCrop);

    public static final native float NLEStyCrop_getXRightUpper(long j, NLEStyCrop nLEStyCrop);

    public static final native float NLEStyCrop_getYLeftLower(long j, NLEStyCrop nLEStyCrop);

    public static final native float NLEStyCrop_getYLeftUpper(long j, NLEStyCrop nLEStyCrop);

    public static final native float NLEStyCrop_getYRightLower(long j, NLEStyCrop nLEStyCrop);

    public static final native float NLEStyCrop_getYRightUpper(long j, NLEStyCrop nLEStyCrop);

    public static final native boolean NLEStyCrop_hasXLeftLower(long j, NLEStyCrop nLEStyCrop);

    public static final native boolean NLEStyCrop_hasXRightUpper(long j, NLEStyCrop nLEStyCrop);

    public static final native boolean NLEStyCrop_hasYLeftLower(long j, NLEStyCrop nLEStyCrop);

    public static final native boolean NLEStyCrop_hasYRightUpper(long j, NLEStyCrop nLEStyCrop);

    public static final native float NLEStyCrop_old_getXLeft(long j, NLEStyCrop nLEStyCrop);

    public static final native float NLEStyCrop_old_getXRight(long j, NLEStyCrop nLEStyCrop);

    public static final native float NLEStyCrop_old_getYLower(long j, NLEStyCrop nLEStyCrop);

    public static final native float NLEStyCrop_old_getYUpper(long j, NLEStyCrop nLEStyCrop);

    public static final native boolean NLEStyCrop_old_hasXLeft(long j, NLEStyCrop nLEStyCrop);

    public static final native boolean NLEStyCrop_old_hasXRight(long j, NLEStyCrop nLEStyCrop);

    public static final native boolean NLEStyCrop_old_hasYLower(long j, NLEStyCrop nLEStyCrop);

    public static final native boolean NLEStyCrop_old_hasYUpper(long j, NLEStyCrop nLEStyCrop);

    public static final native void NLEStyCrop_old_setXLeft(long j, NLEStyCrop nLEStyCrop, float f);

    public static final native void NLEStyCrop_old_setXRight(long j, NLEStyCrop nLEStyCrop, float f);

    public static final native void NLEStyCrop_old_setYLower(long j, NLEStyCrop nLEStyCrop, float f);

    public static final native void NLEStyCrop_old_setYUpper(long j, NLEStyCrop nLEStyCrop, float f);

    public static final native void NLEStyCrop_setXLeftLower(long j, NLEStyCrop nLEStyCrop, float f);

    public static final native void NLEStyCrop_setXLeftUpper(long j, NLEStyCrop nLEStyCrop, float f);

    public static final native void NLEStyCrop_setXRightLower(long j, NLEStyCrop nLEStyCrop, float f);

    public static final native void NLEStyCrop_setXRightUpper(long j, NLEStyCrop nLEStyCrop, float f);

    public static final native void NLEStyCrop_setYLeftLower(long j, NLEStyCrop nLEStyCrop, float f);

    public static final native void NLEStyCrop_setYLeftUpper(long j, NLEStyCrop nLEStyCrop, float f);

    public static final native void NLEStyCrop_setYRightLower(long j, NLEStyCrop nLEStyCrop, float f);

    public static final native void NLEStyCrop_setYRightUpper(long j, NLEStyCrop nLEStyCrop, float f);

    public static final native ArrayList NLEStyNewText_ARGB2RGBA(long j);

    public static final native int NLEStyNewText_ARGB2RGBInt(long j);

    public static final native ArrayList NLEStyNewText_RGB2RGB(long j);

    public static final native long NLEStyNewText_RGB2RGBInt(ArrayList arrayList);

    public static final native long NLEStyNewText_RGBA2ARGB(ArrayList arrayList);

    public static final native long NLEStyNewText_SWIGSmartPtrUpcast(long j);

    public static final native void NLEStyNewText_addEmphasisParam(long j, NLEStyNewText nLEStyNewText, long j2, NLETextEmphasisParam nLETextEmphasisParam);

    public static final native void NLEStyNewText_addFallbackFontList(long j, NLEStyNewText nLEStyNewText, long j2, NLEResourceNode nLEResourceNode);

    public static final native String NLEStyNewText_argb2hex(long j);

    public static final native void NLEStyNewText_clearEmphasisParam(long j, NLEStyNewText nLEStyNewText);

    public static final native void NLEStyNewText_clearFallbackFontList(long j, NLEStyNewText nLEStyNewText);

    public static final native long NLEStyNewText_clone(long j, NLEStyNewText nLEStyNewText);

    public static final native long NLEStyNewText_dynamicCast(long j, NLENode nLENode);

    public static final native long NLEStyNewText_getAutoFontSizeMax(long j, NLEStyNewText nLEStyNewText);

    public static final native long NLEStyNewText_getAutoFontSizeMin(long j, NLEStyNewText nLEStyNewText);

    public static final native boolean NLEStyNewText_getAutoWrapByWord(long j, NLEStyNewText nLEStyNewText);

    public static final native ArrayList NLEStyNewText_getCanvasColorVector(long j, NLEStyNewText nLEStyNewText);

    public static final native long NLEStyNewText_getEmphasisParams(long j, NLEStyNewText nLEStyNewText);

    public static final native ArrayList NLEStyNewText_getFallbackFontLists(long j, NLEStyNewText nLEStyNewText);

    public static final native ArrayList NLEStyNewText_getKTVColorVector(long j, NLEStyNewText nLEStyNewText);

    public static final native ArrayList NLEStyNewText_getKTVOutlineColorVector(long j, NLEStyNewText nLEStyNewText);

    public static final native ArrayList NLEStyNewText_getKTVShadowColorVector(long j, NLEStyNewText nLEStyNewText);

    public static final native long NLEStyNewText_getShape(long j, NLEStyNewText nLEStyNewText);

    public static final native boolean NLEStyNewText_getWrappingEnabled(long j, NLEStyNewText nLEStyNewText);

    public static final native boolean NLEStyNewText_hasAutoFontSizeMax(long j, NLEStyNewText nLEStyNewText);

    public static final native boolean NLEStyNewText_hasAutoFontSizeMin(long j, NLEStyNewText nLEStyNewText);

    public static final native boolean NLEStyNewText_hasAutoWrapByWord(long j, NLEStyNewText nLEStyNewText);

    public static final native boolean NLEStyNewText_hasWrappingEnabled(long j, NLEStyNewText nLEStyNewText);

    public static final native float NLEStyNewText_old_getBoldValue(long j, NLEStyNewText nLEStyNewText);

    public static final native boolean NLEStyNewText_old_getCanvas(long j, NLEStyNewText nLEStyNewText);

    public static final native long NLEStyNewText_old_getCanvasColor(long j, NLEStyNewText nLEStyNewText);

    public static final native boolean NLEStyNewText_old_getCanvasCustomized(long j, NLEStyNewText nLEStyNewText);

    public static final native float NLEStyNewText_old_getCanvasHeight(long j, NLEStyNewText nLEStyNewText);

    public static final native float NLEStyNewText_old_getCanvasHorizontalOffset(long j, NLEStyNewText nLEStyNewText);

    public static final native boolean NLEStyNewText_old_getCanvasRoundCorner(long j, NLEStyNewText nLEStyNewText);

    public static final native float NLEStyNewText_old_getCanvasRoundRadius(long j, NLEStyNewText nLEStyNewText);

    public static final native float NLEStyNewText_old_getCanvasRoundRadiusScale(long j, NLEStyNewText nLEStyNewText);

    public static final native float NLEStyNewText_old_getCanvasVerticalOffset(long j, NLEStyNewText nLEStyNewText);

    public static final native float NLEStyNewText_old_getCanvasWidth(long j, NLEStyNewText nLEStyNewText);

    public static final native boolean NLEStyNewText_old_getEnableFixedLayout(long j, NLEStyNewText nLEStyNewText);

    public static final native float NLEStyNewText_old_getInnerPadding(long j, NLEStyNewText nLEStyNewText);

    public static final native long NLEStyNewText_old_getItalicDegree(long j, NLEStyNewText nLEStyNewText);

    public static final native long NLEStyNewText_old_getKTVColor(long j, NLEStyNewText nLEStyNewText);

    public static final native long NLEStyNewText_old_getKTVOutlineColor(long j, NLEStyNewText nLEStyNewText);

    public static final native long NLEStyNewText_old_getKTVShadowColor(long j, NLEStyNewText nLEStyNewText);

    public static final native float NLEStyNewText_old_getLetterSpacing(long j, NLEStyNewText nLEStyNewText);

    public static final native float NLEStyNewText_old_getLineMaxWidth(long j, NLEStyNewText nLEStyNewText);

    public static final native float NLEStyNewText_old_getLineSpacing(long j, NLEStyNewText nLEStyNewText);

    public static final native boolean NLEStyNewText_old_getShapeFlipX(long j, NLEStyNewText nLEStyNewText);

    public static final native boolean NLEStyNewText_old_getShapeFlipY(long j, NLEStyNewText nLEStyNewText);

    public static final native boolean NLEStyNewText_old_getTextAdaptiveCanvasEnabled(long j, NLEStyNewText nLEStyNewText);

    public static final native float NLEStyNewText_old_getTextFixedHeight(long j, NLEStyNewText nLEStyNewText);

    public static final native float NLEStyNewText_old_getTextFixedWidth(long j, NLEStyNewText nLEStyNewText);

    public static final native int NLEStyNewText_old_getTypeSettingAlign(long j, NLEStyNewText nLEStyNewText);

    public static final native int NLEStyNewText_old_getTypeSettingKind(long j, NLEStyNewText nLEStyNewText);

    public static final native String NLEStyNewText_old_getVersion(long j, NLEStyNewText nLEStyNewText);

    public static final native boolean NLEStyNewText_old_hasBoldValue(long j, NLEStyNewText nLEStyNewText);

    public static final native boolean NLEStyNewText_old_hasCanvas(long j, NLEStyNewText nLEStyNewText);

    public static final native boolean NLEStyNewText_old_hasCanvasColor(long j, NLEStyNewText nLEStyNewText);

    public static final native boolean NLEStyNewText_old_hasCanvasCustomized(long j, NLEStyNewText nLEStyNewText);

    public static final native boolean NLEStyNewText_old_hasCanvasHeight(long j, NLEStyNewText nLEStyNewText);

    public static final native boolean NLEStyNewText_old_hasCanvasHorizontalOffset(long j, NLEStyNewText nLEStyNewText);

    public static final native boolean NLEStyNewText_old_hasCanvasRoundCorner(long j, NLEStyNewText nLEStyNewText);

    public static final native boolean NLEStyNewText_old_hasCanvasRoundRadius(long j, NLEStyNewText nLEStyNewText);

    public static final native boolean NLEStyNewText_old_hasCanvasRoundRadiusScale(long j, NLEStyNewText nLEStyNewText);

    public static final native boolean NLEStyNewText_old_hasCanvasVerticalOffset(long j, NLEStyNewText nLEStyNewText);

    public static final native boolean NLEStyNewText_old_hasCanvasWidth(long j, NLEStyNewText nLEStyNewText);

    public static final native boolean NLEStyNewText_old_hasEnableFixedLayout(long j, NLEStyNewText nLEStyNewText);

    public static final native boolean NLEStyNewText_old_hasInnerPadding(long j, NLEStyNewText nLEStyNewText);

    public static final native boolean NLEStyNewText_old_hasItalicDegree(long j, NLEStyNewText nLEStyNewText);

    public static final native boolean NLEStyNewText_old_hasKTVColor(long j, NLEStyNewText nLEStyNewText);

    public static final native boolean NLEStyNewText_old_hasKTVOutlineColor(long j, NLEStyNewText nLEStyNewText);

    public static final native boolean NLEStyNewText_old_hasKTVShadowColor(long j, NLEStyNewText nLEStyNewText);

    public static final native boolean NLEStyNewText_old_hasLetterSpacing(long j, NLEStyNewText nLEStyNewText);

    public static final native boolean NLEStyNewText_old_hasLineMaxWidth(long j, NLEStyNewText nLEStyNewText);

    public static final native boolean NLEStyNewText_old_hasLineSpacing(long j, NLEStyNewText nLEStyNewText);

    public static final native boolean NLEStyNewText_old_hasShapeFlipX(long j, NLEStyNewText nLEStyNewText);

    public static final native boolean NLEStyNewText_old_hasShapeFlipY(long j, NLEStyNewText nLEStyNewText);

    public static final native boolean NLEStyNewText_old_hasTextAdaptiveCanvasEnabled(long j, NLEStyNewText nLEStyNewText);

    public static final native boolean NLEStyNewText_old_hasTextFixedHeight(long j, NLEStyNewText nLEStyNewText);

    public static final native boolean NLEStyNewText_old_hasTextFixedWidth(long j, NLEStyNewText nLEStyNewText);

    public static final native boolean NLEStyNewText_old_hasTypeSettingAlign(long j, NLEStyNewText nLEStyNewText);

    public static final native boolean NLEStyNewText_old_hasTypeSettingKind(long j, NLEStyNewText nLEStyNewText);

    public static final native boolean NLEStyNewText_old_hasVersion(long j, NLEStyNewText nLEStyNewText);

    public static final native void NLEStyNewText_old_setBoldValue(long j, NLEStyNewText nLEStyNewText, float f);

    public static final native void NLEStyNewText_old_setCanvas(long j, NLEStyNewText nLEStyNewText, boolean z);

    public static final native void NLEStyNewText_old_setCanvasColor(long j, NLEStyNewText nLEStyNewText, long j2);

    public static final native void NLEStyNewText_old_setCanvasCustomized(long j, NLEStyNewText nLEStyNewText, boolean z);

    public static final native void NLEStyNewText_old_setCanvasHeight(long j, NLEStyNewText nLEStyNewText, float f);

    public static final native void NLEStyNewText_old_setCanvasHorizontalOffset(long j, NLEStyNewText nLEStyNewText, float f);

    public static final native void NLEStyNewText_old_setCanvasRoundCorner(long j, NLEStyNewText nLEStyNewText, boolean z);

    public static final native void NLEStyNewText_old_setCanvasRoundRadius(long j, NLEStyNewText nLEStyNewText, float f);

    public static final native void NLEStyNewText_old_setCanvasRoundRadiusScale(long j, NLEStyNewText nLEStyNewText, float f);

    public static final native void NLEStyNewText_old_setCanvasVerticalOffset(long j, NLEStyNewText nLEStyNewText, float f);

    public static final native void NLEStyNewText_old_setCanvasWidth(long j, NLEStyNewText nLEStyNewText, float f);

    public static final native void NLEStyNewText_old_setEnableFixedLayout(long j, NLEStyNewText nLEStyNewText, boolean z);

    public static final native void NLEStyNewText_old_setInnerPadding(long j, NLEStyNewText nLEStyNewText, float f);

    public static final native void NLEStyNewText_old_setItalicDegree(long j, NLEStyNewText nLEStyNewText, long j2);

    public static final native void NLEStyNewText_old_setKTVColor(long j, NLEStyNewText nLEStyNewText, long j2);

    public static final native void NLEStyNewText_old_setKTVOutlineColor(long j, NLEStyNewText nLEStyNewText, long j2);

    public static final native void NLEStyNewText_old_setKTVShadowColor(long j, NLEStyNewText nLEStyNewText, long j2);

    public static final native void NLEStyNewText_old_setLetterSpacing(long j, NLEStyNewText nLEStyNewText, float f);

    public static final native void NLEStyNewText_old_setLineMaxWidth(long j, NLEStyNewText nLEStyNewText, float f);

    public static final native void NLEStyNewText_old_setLineSpacing(long j, NLEStyNewText nLEStyNewText, float f);

    public static final native void NLEStyNewText_old_setShapeFlipX(long j, NLEStyNewText nLEStyNewText, boolean z);

    public static final native void NLEStyNewText_old_setShapeFlipY(long j, NLEStyNewText nLEStyNewText, boolean z);

    public static final native void NLEStyNewText_old_setTextAdaptiveCanvasEnabled(long j, NLEStyNewText nLEStyNewText, boolean z);

    public static final native void NLEStyNewText_old_setTextFixedHeight(long j, NLEStyNewText nLEStyNewText, float f);

    public static final native void NLEStyNewText_old_setTextFixedWidth(long j, NLEStyNewText nLEStyNewText, float f);

    public static final native void NLEStyNewText_old_setTypeSettingAlign(long j, NLEStyNewText nLEStyNewText, int i);

    public static final native void NLEStyNewText_old_setTypeSettingKind(long j, NLEStyNewText nLEStyNewText, int i);

    public static final native void NLEStyNewText_old_setVersion(long j, NLEStyNewText nLEStyNewText, String str);

    public static final native boolean NLEStyNewText_removeEmphasisParam(long j, NLEStyNewText nLEStyNewText, long j2, NLETextEmphasisParam nLETextEmphasisParam);

    public static final native boolean NLEStyNewText_removeFallbackFontList(long j, NLEStyNewText nLEStyNewText, long j2, NLEResourceNode nLEResourceNode);

    public static final native String NLEStyNewText_rgbaArray2RgbHex(ArrayList arrayList);

    public static final native String NLEStyNewText_rgbaArray2hex(ArrayList arrayList);

    public static final native void NLEStyNewText_setAutoFontSizeMax(long j, NLEStyNewText nLEStyNewText, long j2);

    public static final native void NLEStyNewText_setAutoFontSizeMin(long j, NLEStyNewText nLEStyNewText, long j2);

    public static final native void NLEStyNewText_setAutoWrapByWord(long j, NLEStyNewText nLEStyNewText, boolean z);

    public static final native void NLEStyNewText_setCanvasColorVector(long j, NLEStyNewText nLEStyNewText, ArrayList arrayList);

    public static final native void NLEStyNewText_setKTVColorVector(long j, NLEStyNewText nLEStyNewText, ArrayList arrayList);

    public static final native void NLEStyNewText_setKTVOutlineColorVector(long j, NLEStyNewText nLEStyNewText, ArrayList arrayList);

    public static final native void NLEStyNewText_setKTVShadowColorVector(long j, NLEStyNewText nLEStyNewText, ArrayList arrayList);

    public static final native void NLEStyNewText_setShape(long j, NLEStyNewText nLEStyNewText, long j2, NLEResourceNode nLEResourceNode);

    public static final native void NLEStyNewText_setWrappingEnabled(long j, NLEStyNewText nLEStyNewText, boolean z);

    public static final native String NLEStyNewText_toEffectJsonString(long j, NLEStyNewText nLEStyNewText);

    public static final native long NLEStyRecognizedWord_SWIGSmartPtrUpcast(long j);

    public static final native long NLEStyRecognizedWord_clone(long j, NLEStyRecognizedWord nLEStyRecognizedWord);

    public static final native long NLEStyRecognizedWord_dynamicCast(long j, NLENode nLENode);

    public static final native ArrayList NLEStyRecognizedWord_old_getEndTime(long j, NLEStyRecognizedWord nLEStyRecognizedWord);

    public static final native ArrayList NLEStyRecognizedWord_old_getStartTime(long j, NLEStyRecognizedWord nLEStyRecognizedWord);

    public static final native ArrayList NLEStyRecognizedWord_old_getText(long j, NLEStyRecognizedWord nLEStyRecognizedWord);

    public static final native boolean NLEStyRecognizedWord_old_hasEndTime(long j, NLEStyRecognizedWord nLEStyRecognizedWord);

    public static final native boolean NLEStyRecognizedWord_old_hasStartTime(long j, NLEStyRecognizedWord nLEStyRecognizedWord);

    public static final native boolean NLEStyRecognizedWord_old_hasText(long j, NLEStyRecognizedWord nLEStyRecognizedWord);

    public static final native void NLEStyRecognizedWord_old_setEndTime(long j, NLEStyRecognizedWord nLEStyRecognizedWord, ArrayList arrayList);

    public static final native void NLEStyRecognizedWord_old_setStartTime(long j, NLEStyRecognizedWord nLEStyRecognizedWord, ArrayList arrayList);

    public static final native void NLEStyRecognizedWord_old_setText(long j, NLEStyRecognizedWord nLEStyRecognizedWord, ArrayList arrayList);

    public static final native long NLEStyStickerAnim_SWIGSmartPtrUpcast(long j);

    public static final native void NLEStyStickerAnim_checkFeatureList(long j, NLEStyStickerAnim nLEStyStickerAnim, String str);

    public static final native long NLEStyStickerAnim_clone(long j, NLEStyStickerAnim nLEStyStickerAnim);

    public static final native long NLEStyStickerAnim_dynamicCast(long j, NLENode nLENode);

    public static final native long NLEStyStickerAnim_getInAnim(long j, NLEStyStickerAnim nLEStyStickerAnim);

    public static final native long NLEStyStickerAnim_getOutAnim(long j, NLEStyStickerAnim nLEStyStickerAnim);

    public static final native long NLEStyStickerAnim_getRecognizedWord(long j, NLEStyStickerAnim nLEStyStickerAnim);

    public static final native int NLEStyStickerAnim_old_getInDuration(long j, NLEStyStickerAnim nLEStyStickerAnim);

    public static final native boolean NLEStyStickerAnim_old_getLoop(long j, NLEStyStickerAnim nLEStyStickerAnim);

    public static final native int NLEStyStickerAnim_old_getLoopDuration(long j, NLEStyStickerAnim nLEStyStickerAnim);

    public static final native int NLEStyStickerAnim_old_getOutDuration(long j, NLEStyStickerAnim nLEStyStickerAnim);

    public static final native String NLEStyStickerAnim_old_getScriptType(long j, NLEStyStickerAnim nLEStyStickerAnim);

    public static final native int NLEStyStickerAnim_old_getStartTime(long j, NLEStyStickerAnim nLEStyStickerAnim);

    public static final native boolean NLEStyStickerAnim_old_hasInDuration(long j, NLEStyStickerAnim nLEStyStickerAnim);

    public static final native boolean NLEStyStickerAnim_old_hasLoop(long j, NLEStyStickerAnim nLEStyStickerAnim);

    public static final native boolean NLEStyStickerAnim_old_hasLoopDuration(long j, NLEStyStickerAnim nLEStyStickerAnim);

    public static final native boolean NLEStyStickerAnim_old_hasOutDuration(long j, NLEStyStickerAnim nLEStyStickerAnim);

    public static final native boolean NLEStyStickerAnim_old_hasScriptType(long j, NLEStyStickerAnim nLEStyStickerAnim);

    public static final native boolean NLEStyStickerAnim_old_hasStartTime(long j, NLEStyStickerAnim nLEStyStickerAnim);

    public static final native void NLEStyStickerAnim_old_setInDuration(long j, NLEStyStickerAnim nLEStyStickerAnim, int i);

    public static final native void NLEStyStickerAnim_old_setLoop(long j, NLEStyStickerAnim nLEStyStickerAnim, boolean z);

    public static final native void NLEStyStickerAnim_old_setLoopDuration(long j, NLEStyStickerAnim nLEStyStickerAnim, int i);

    public static final native void NLEStyStickerAnim_old_setOutDuration(long j, NLEStyStickerAnim nLEStyStickerAnim, int i);

    public static final native void NLEStyStickerAnim_old_setScriptType(long j, NLEStyStickerAnim nLEStyStickerAnim, String str);

    public static final native void NLEStyStickerAnim_old_setStartTime(long j, NLEStyStickerAnim nLEStyStickerAnim, int i);

    public static final native void NLEStyStickerAnim_setInAnim(long j, NLEStyStickerAnim nLEStyStickerAnim, long j2, NLEResourceNode nLEResourceNode);

    public static final native void NLEStyStickerAnim_setOutAnim(long j, NLEStyStickerAnim nLEStyStickerAnim, long j2, NLEResourceNode nLEResourceNode);

    public static final native void NLEStyStickerAnim_setRecognizedWord(long j, NLEStyStickerAnim nLEStyStickerAnim, long j2, NLEStyRecognizedWord nLEStyRecognizedWord);

    public static final native ArrayList NLEStyText_ARGB2RGBA(long j);

    public static final native int NLEStyText_ARGB2RGBInt(long j);

    public static final native long NLEStyText_RGBA2ARGB(ArrayList arrayList);

    public static final native long NLEStyText_SWIGSmartPtrUpcast(long j);

    public static final native void NLEStyText_addAnimInfo(long j, NLEStyText nLEStyText, long j2, NLEStyStickerAnim nLEStyStickerAnim);

    public static final native void NLEStyText_addFallbackFontList(long j, NLEStyText nLEStyText, long j2, NLEResourceNode nLEResourceNode);

    public static final native String NLEStyText_argb2hex(long j);

    public static final native void NLEStyText_clearAnimInfo(long j, NLEStyText nLEStyText);

    public static final native void NLEStyText_clearFallbackFontList(long j, NLEStyText nLEStyText);

    public static final native long NLEStyText_clone(long j, NLEStyText nLEStyText);

    public static final native long NLEStyText_dynamicCast(long j, NLENode nLENode);

    public static final native ArrayList NLEStyText_getAnimInfos(long j, NLEStyText nLEStyText);

    public static final native ArrayList NLEStyText_getBackgroundColorVector(long j, NLEStyText nLEStyText);

    public static final native long NLEStyText_getFallbackFont(long j, NLEStyText nLEStyText);

    public static final native ArrayList NLEStyText_getFallbackFontLists(long j, NLEStyText nLEStyText);

    public static final native long NLEStyText_getFlower(long j, NLEStyText nLEStyText);

    public static final native long NLEStyText_getFont(long j, NLEStyText nLEStyText);

    public static final native ArrayList NLEStyText_getKTVColorVector(long j, NLEStyText nLEStyText);

    public static final native ArrayList NLEStyText_getKTVOutlineColorVector(long j, NLEStyText nLEStyText);

    public static final native ArrayList NLEStyText_getKTVShadowColorVector(long j, NLEStyText nLEStyText);

    public static final native ArrayList NLEStyText_getOutlineColorVector(long j, NLEStyText nLEStyText);

    public static final native ArrayList NLEStyText_getShadowColorVector(long j, NLEStyText nLEStyText);

    public static final native long NLEStyText_getShape(long j, NLEStyText nLEStyText);

    public static final native ArrayList NLEStyText_getTextColorVector(long j, NLEStyText nLEStyText);

    public static final native ArrayList NLEStyText_getUseFlowerDefaultColorVector(long j, NLEStyText nLEStyText);

    public static final native int NLEStyText_old_getAlignType(long j, NLEStyText nLEStyText);

    public static final native boolean NLEStyText_old_getBackground(long j, NLEStyText nLEStyText);

    public static final native long NLEStyText_old_getBackgroundColor(long j, NLEStyText nLEStyText);

    public static final native boolean NLEStyText_old_getBackgroundCustomized(long j, NLEStyText nLEStyText);

    public static final native float NLEStyText_old_getBackgroundHeight(long j, NLEStyText nLEStyText);

    public static final native float NLEStyText_old_getBackgroundHorizontalOffset(long j, NLEStyText nLEStyText);

    public static final native boolean NLEStyText_old_getBackgroundRoundCorner(long j, NLEStyText nLEStyText);

    public static final native float NLEStyText_old_getBackgroundRoundRadius(long j, NLEStyText nLEStyText);

    public static final native float NLEStyText_old_getBackgroundRoundRadiusScale(long j, NLEStyText nLEStyText);

    public static final native float NLEStyText_old_getBackgroundVerticalOffset(long j, NLEStyText nLEStyText);

    public static final native float NLEStyText_old_getBackgroundWidth(long j, NLEStyText nLEStyText);

    public static final native boolean NLEStyText_old_getBold(long j, NLEStyText nLEStyText);

    public static final native float NLEStyText_old_getBoldWidth(long j, NLEStyText nLEStyText);

    public static final native float NLEStyText_old_getCharSpacing(long j, NLEStyText nLEStyText);

    public static final native long NLEStyText_old_getFontSize(long j, NLEStyText nLEStyText);

    public static final native float NLEStyText_old_getInnerPadding(long j, NLEStyText nLEStyText);

    public static final native long NLEStyText_old_getItalicDegree(long j, NLEStyText nLEStyText);

    public static final native long NLEStyText_old_getKTVColor(long j, NLEStyText nLEStyText);

    public static final native long NLEStyText_old_getKTVOutlineColor(long j, NLEStyText nLEStyText);

    public static final native long NLEStyText_old_getKTVShadowColor(long j, NLEStyText nLEStyText);

    public static final native float NLEStyText_old_getLineGap(long j, NLEStyText nLEStyText);

    public static final native float NLEStyText_old_getLineMaxWidth(long j, NLEStyText nLEStyText);

    public static final native boolean NLEStyText_old_getOneLineTruncated(long j, NLEStyText nLEStyText);

    public static final native boolean NLEStyText_old_getOutline(long j, NLEStyText nLEStyText);

    public static final native long NLEStyText_old_getOutlineColor(long j, NLEStyText nLEStyText);

    public static final native float NLEStyText_old_getOutlineWidth(long j, NLEStyText nLEStyText);

    public static final native float NLEStyText_old_getSegmentShadowAngle(long j, NLEStyText nLEStyText);

    public static final native float NLEStyText_old_getSegmentShadowDistance(long j, NLEStyText nLEStyText);

    public static final native boolean NLEStyText_old_getShadow(long j, NLEStyText nLEStyText);

    public static final native long NLEStyText_old_getShadowColor(long j, NLEStyText nLEStyText);

    public static final native float NLEStyText_old_getShadowOffsetX(long j, NLEStyText nLEStyText);

    public static final native float NLEStyText_old_getShadowOffsetY(long j, NLEStyText nLEStyText);

    public static final native float NLEStyText_old_getShadowSmoothing(long j, NLEStyText nLEStyText);

    public static final native boolean NLEStyText_old_getShapeFlipX(long j, NLEStyText nLEStyText);

    public static final native boolean NLEStyText_old_getShapeFlipY(long j, NLEStyText nLEStyText);

    public static final native long NLEStyText_old_getTextColor(long j, NLEStyText nLEStyText);

    public static final native String NLEStyText_old_getTruncatedPostfix(long j, NLEStyText nLEStyText);

    public static final native int NLEStyText_old_getTypeSettingKind(long j, NLEStyText nLEStyText);

    public static final native boolean NLEStyText_old_getUnderline(long j, NLEStyText nLEStyText);

    public static final native float NLEStyText_old_getUnderlineOffset(long j, NLEStyText nLEStyText);

    public static final native float NLEStyText_old_getUnderlineWidth(long j, NLEStyText nLEStyText);

    public static final native boolean NLEStyText_old_getUseFlowerDefaultColor(long j, NLEStyText nLEStyText);

    public static final native boolean NLEStyText_old_hasAlignType(long j, NLEStyText nLEStyText);

    public static final native boolean NLEStyText_old_hasBackground(long j, NLEStyText nLEStyText);

    public static final native boolean NLEStyText_old_hasBackgroundColor(long j, NLEStyText nLEStyText);

    public static final native boolean NLEStyText_old_hasBackgroundCustomized(long j, NLEStyText nLEStyText);

    public static final native boolean NLEStyText_old_hasBackgroundHeight(long j, NLEStyText nLEStyText);

    public static final native boolean NLEStyText_old_hasBackgroundHorizontalOffset(long j, NLEStyText nLEStyText);

    public static final native boolean NLEStyText_old_hasBackgroundRoundCorner(long j, NLEStyText nLEStyText);

    public static final native boolean NLEStyText_old_hasBackgroundRoundRadius(long j, NLEStyText nLEStyText);

    public static final native boolean NLEStyText_old_hasBackgroundRoundRadiusScale(long j, NLEStyText nLEStyText);

    public static final native boolean NLEStyText_old_hasBackgroundVerticalOffset(long j, NLEStyText nLEStyText);

    public static final native boolean NLEStyText_old_hasBackgroundWidth(long j, NLEStyText nLEStyText);

    public static final native boolean NLEStyText_old_hasBold(long j, NLEStyText nLEStyText);

    public static final native boolean NLEStyText_old_hasBoldWidth(long j, NLEStyText nLEStyText);

    public static final native boolean NLEStyText_old_hasCharSpacing(long j, NLEStyText nLEStyText);

    public static final native boolean NLEStyText_old_hasFontSize(long j, NLEStyText nLEStyText);

    public static final native boolean NLEStyText_old_hasInnerPadding(long j, NLEStyText nLEStyText);

    public static final native boolean NLEStyText_old_hasItalicDegree(long j, NLEStyText nLEStyText);

    public static final native boolean NLEStyText_old_hasKTVColor(long j, NLEStyText nLEStyText);

    public static final native boolean NLEStyText_old_hasKTVOutlineColor(long j, NLEStyText nLEStyText);

    public static final native boolean NLEStyText_old_hasKTVShadowColor(long j, NLEStyText nLEStyText);

    public static final native boolean NLEStyText_old_hasLineGap(long j, NLEStyText nLEStyText);

    public static final native boolean NLEStyText_old_hasLineMaxWidth(long j, NLEStyText nLEStyText);

    public static final native boolean NLEStyText_old_hasOneLineTruncated(long j, NLEStyText nLEStyText);

    public static final native boolean NLEStyText_old_hasOutline(long j, NLEStyText nLEStyText);

    public static final native boolean NLEStyText_old_hasOutlineColor(long j, NLEStyText nLEStyText);

    public static final native boolean NLEStyText_old_hasOutlineWidth(long j, NLEStyText nLEStyText);

    public static final native boolean NLEStyText_old_hasSegmentShadowAngle(long j, NLEStyText nLEStyText);

    public static final native boolean NLEStyText_old_hasSegmentShadowDistance(long j, NLEStyText nLEStyText);

    public static final native boolean NLEStyText_old_hasShadow(long j, NLEStyText nLEStyText);

    public static final native boolean NLEStyText_old_hasShadowColor(long j, NLEStyText nLEStyText);

    public static final native boolean NLEStyText_old_hasShadowOffsetX(long j, NLEStyText nLEStyText);

    public static final native boolean NLEStyText_old_hasShadowOffsetY(long j, NLEStyText nLEStyText);

    public static final native boolean NLEStyText_old_hasShadowSmoothing(long j, NLEStyText nLEStyText);

    public static final native boolean NLEStyText_old_hasShapeFlipX(long j, NLEStyText nLEStyText);

    public static final native boolean NLEStyText_old_hasShapeFlipY(long j, NLEStyText nLEStyText);

    public static final native boolean NLEStyText_old_hasTextColor(long j, NLEStyText nLEStyText);

    public static final native boolean NLEStyText_old_hasTruncatedPostfix(long j, NLEStyText nLEStyText);

    public static final native boolean NLEStyText_old_hasTypeSettingKind(long j, NLEStyText nLEStyText);

    public static final native boolean NLEStyText_old_hasUnderline(long j, NLEStyText nLEStyText);

    public static final native boolean NLEStyText_old_hasUnderlineOffset(long j, NLEStyText nLEStyText);

    public static final native boolean NLEStyText_old_hasUnderlineWidth(long j, NLEStyText nLEStyText);

    public static final native boolean NLEStyText_old_hasUseFlowerDefaultColor(long j, NLEStyText nLEStyText);

    public static final native void NLEStyText_old_setAlignType(long j, NLEStyText nLEStyText, int i);

    public static final native void NLEStyText_old_setBackground(long j, NLEStyText nLEStyText, boolean z);

    public static final native void NLEStyText_old_setBackgroundColor(long j, NLEStyText nLEStyText, long j2);

    public static final native void NLEStyText_old_setBackgroundCustomized(long j, NLEStyText nLEStyText, boolean z);

    public static final native void NLEStyText_old_setBackgroundHeight(long j, NLEStyText nLEStyText, float f);

    public static final native void NLEStyText_old_setBackgroundHorizontalOffset(long j, NLEStyText nLEStyText, float f);

    public static final native void NLEStyText_old_setBackgroundRoundCorner(long j, NLEStyText nLEStyText, boolean z);

    public static final native void NLEStyText_old_setBackgroundRoundRadius(long j, NLEStyText nLEStyText, float f);

    public static final native void NLEStyText_old_setBackgroundRoundRadiusScale(long j, NLEStyText nLEStyText, float f);

    public static final native void NLEStyText_old_setBackgroundVerticalOffset(long j, NLEStyText nLEStyText, float f);

    public static final native void NLEStyText_old_setBackgroundWidth(long j, NLEStyText nLEStyText, float f);

    public static final native void NLEStyText_old_setBold(long j, NLEStyText nLEStyText, boolean z);

    public static final native void NLEStyText_old_setBoldWidth(long j, NLEStyText nLEStyText, float f);

    public static final native void NLEStyText_old_setCharSpacing(long j, NLEStyText nLEStyText, float f);

    public static final native void NLEStyText_old_setFontSize(long j, NLEStyText nLEStyText, long j2);

    public static final native void NLEStyText_old_setInnerPadding(long j, NLEStyText nLEStyText, float f);

    public static final native void NLEStyText_old_setItalicDegree(long j, NLEStyText nLEStyText, long j2);

    public static final native void NLEStyText_old_setKTVColor(long j, NLEStyText nLEStyText, long j2);

    public static final native void NLEStyText_old_setKTVOutlineColor(long j, NLEStyText nLEStyText, long j2);

    public static final native void NLEStyText_old_setKTVShadowColor(long j, NLEStyText nLEStyText, long j2);

    public static final native void NLEStyText_old_setLineGap(long j, NLEStyText nLEStyText, float f);

    public static final native void NLEStyText_old_setLineMaxWidth(long j, NLEStyText nLEStyText, float f);

    public static final native void NLEStyText_old_setOneLineTruncated(long j, NLEStyText nLEStyText, boolean z);

    public static final native void NLEStyText_old_setOutline(long j, NLEStyText nLEStyText, boolean z);

    public static final native void NLEStyText_old_setOutlineColor(long j, NLEStyText nLEStyText, long j2);

    public static final native void NLEStyText_old_setOutlineWidth(long j, NLEStyText nLEStyText, float f);

    public static final native void NLEStyText_old_setSegmentShadowAngle(long j, NLEStyText nLEStyText, float f);

    public static final native void NLEStyText_old_setSegmentShadowDistance(long j, NLEStyText nLEStyText, float f);

    public static final native void NLEStyText_old_setShadow(long j, NLEStyText nLEStyText, boolean z);

    public static final native void NLEStyText_old_setShadowColor(long j, NLEStyText nLEStyText, long j2);

    public static final native void NLEStyText_old_setShadowOffsetX(long j, NLEStyText nLEStyText, float f);

    public static final native void NLEStyText_old_setShadowOffsetY(long j, NLEStyText nLEStyText, float f);

    public static final native void NLEStyText_old_setShadowSmoothing(long j, NLEStyText nLEStyText, float f);

    public static final native void NLEStyText_old_setShapeFlipX(long j, NLEStyText nLEStyText, boolean z);

    public static final native void NLEStyText_old_setShapeFlipY(long j, NLEStyText nLEStyText, boolean z);

    public static final native void NLEStyText_old_setTextColor(long j, NLEStyText nLEStyText, long j2);

    public static final native void NLEStyText_old_setTruncatedPostfix(long j, NLEStyText nLEStyText, String str);

    public static final native void NLEStyText_old_setTypeSettingKind(long j, NLEStyText nLEStyText, int i);

    public static final native void NLEStyText_old_setUnderline(long j, NLEStyText nLEStyText, boolean z);

    public static final native void NLEStyText_old_setUnderlineOffset(long j, NLEStyText nLEStyText, float f);

    public static final native void NLEStyText_old_setUnderlineWidth(long j, NLEStyText nLEStyText, float f);

    public static final native void NLEStyText_old_setUseFlowerDefaultColor(long j, NLEStyText nLEStyText, boolean z);

    public static final native boolean NLEStyText_removeAnimInfo(long j, NLEStyText nLEStyText, long j2, NLEStyStickerAnim nLEStyStickerAnim);

    public static final native boolean NLEStyText_removeFallbackFontList(long j, NLEStyText nLEStyText, long j2, NLEResourceNode nLEResourceNode);

    public static final native String NLEStyText_rgbaArray2RgbHex(ArrayList arrayList);

    public static final native String NLEStyText_rgbaArray2hex(ArrayList arrayList);

    public static final native void NLEStyText_setBackgroundColorVector(long j, NLEStyText nLEStyText, ArrayList arrayList);

    public static final native void NLEStyText_setFallbackFont(long j, NLEStyText nLEStyText, long j2, NLEResourceNode nLEResourceNode);

    public static final native void NLEStyText_setFlower(long j, NLEStyText nLEStyText, long j2, NLEResourceNode nLEResourceNode);

    public static final native void NLEStyText_setFont(long j, NLEStyText nLEStyText, long j2, NLEResourceNode nLEResourceNode);

    public static final native void NLEStyText_setKTVColorVector(long j, NLEStyText nLEStyText, ArrayList arrayList);

    public static final native void NLEStyText_setKTVOutlineColorVector(long j, NLEStyText nLEStyText, ArrayList arrayList);

    public static final native void NLEStyText_setKTVShadowColorVector(long j, NLEStyText nLEStyText, ArrayList arrayList);

    public static final native void NLEStyText_setOutlineColorVector(long j, NLEStyText nLEStyText, ArrayList arrayList);

    public static final native void NLEStyText_setShadowColorVector(long j, NLEStyText nLEStyText, ArrayList arrayList);

    public static final native void NLEStyText_setShape(long j, NLEStyText nLEStyText, long j2, NLEResourceNode nLEResourceNode);

    public static final native void NLEStyText_setTextColorVector(long j, NLEStyText nLEStyText, ArrayList arrayList);

    public static final native void NLEStyText_setUseFlowerDefaultColorVector(long j, NLEStyText nLEStyText, ArrayList arrayList);

    public static final native String NLEStyText_toEffectJsonString(long j, NLEStyText nLEStyText);

    public static final native long NLETextClip_SWIGSmartPtrUpcast(long j);

    public static final native long NLETextClip_clone(long j, NLETextClip nLETextClip);

    public static final native long NLETextClip_dynamicCast(long j, NLENode nLENode);

    public static final native long NLETextClip_getCaptionDuration(long j, NLETextClip nLETextClip);

    public static final native long NLETextClip_getCaptionParam(long j, NLETextClip nLETextClip);

    public static final native long NLETextClip_getContentStyle(long j, NLETextClip nLETextClip);

    public static final native long NLETextClip_getRichText(long j, NLETextClip nLETextClip);

    public static final native void NLETextClip_setCaptionDuration(long j, NLETextClip nLETextClip, long j2, NLECaptionDuration nLECaptionDuration);

    public static final native void NLETextClip_setCaptionParam(long j, NLETextClip nLETextClip, long j2, NLECaptionParam nLECaptionParam);

    public static final native void NLETextClip_setContentStyle(long j, NLETextClip nLETextClip, long j2, NLEStyNewText nLEStyNewText);

    public static final native void NLETextClip_setRichText(long j, NLETextClip nLETextClip, long j2, NLERichText nLERichText);

    public static final native long NLETextEmphasisParam_SWIGSmartPtrUpcast(long j);

    public static final native long NLETextEmphasisParam_clone(long j, NLETextEmphasisParam nLETextEmphasisParam);

    public static final native long NLETextEmphasisParam_dynamicCast(long j, NLENode nLENode);

    public static final native boolean NLETextEmphasisParam_getAdaptiveFontSizeEnabled(long j, NLETextEmphasisParam nLETextEmphasisParam);

    public static final native long NLETextEmphasisParam_getColor(long j, NLETextEmphasisParam nLETextEmphasisParam);

    public static final native long NLETextEmphasisParam_getEmphasisResource(long j, NLETextEmphasisParam nLETextEmphasisParam);

    public static final native long NLETextEmphasisParam_getEndIndex(long j, NLETextEmphasisParam nLETextEmphasisParam);

    public static final native String NLETextEmphasisParam_getHeightMode(long j, NLETextEmphasisParam nLETextEmphasisParam);

    public static final native float NLETextEmphasisParam_getHeightOffset(long j, NLETextEmphasisParam nLETextEmphasisParam);

    public static final native float NLETextEmphasisParam_getHeightScale(long j, NLETextEmphasisParam nLETextEmphasisParam);

    public static final native String NLETextEmphasisParam_getSpreadMode(long j, NLETextEmphasisParam nLETextEmphasisParam);

    public static final native long NLETextEmphasisParam_getStartIndex(long j, NLETextEmphasisParam nLETextEmphasisParam);

    public static final native float NLETextEmphasisParam_getStrokeWidth(long j, NLETextEmphasisParam nLETextEmphasisParam);

    public static final native String NLETextEmphasisParam_getVerticalAlignmentMode(long j, NLETextEmphasisParam nLETextEmphasisParam);

    public static final native String NLETextEmphasisParam_getVerticalConstraintMode(long j, NLETextEmphasisParam nLETextEmphasisParam);

    public static final native float NLETextEmphasisParam_getVerticalOffset(long j, NLETextEmphasisParam nLETextEmphasisParam);

    public static final native float NLETextEmphasisParam_getWidthOffset(long j, NLETextEmphasisParam nLETextEmphasisParam);

    public static final native float NLETextEmphasisParam_getWidthScale(long j, NLETextEmphasisParam nLETextEmphasisParam);

    public static final native boolean NLETextEmphasisParam_hasAdaptiveFontSizeEnabled(long j, NLETextEmphasisParam nLETextEmphasisParam);

    public static final native boolean NLETextEmphasisParam_hasColor(long j, NLETextEmphasisParam nLETextEmphasisParam);

    public static final native boolean NLETextEmphasisParam_hasEndIndex(long j, NLETextEmphasisParam nLETextEmphasisParam);

    public static final native boolean NLETextEmphasisParam_hasHeightMode(long j, NLETextEmphasisParam nLETextEmphasisParam);

    public static final native boolean NLETextEmphasisParam_hasHeightOffset(long j, NLETextEmphasisParam nLETextEmphasisParam);

    public static final native boolean NLETextEmphasisParam_hasHeightScale(long j, NLETextEmphasisParam nLETextEmphasisParam);

    public static final native boolean NLETextEmphasisParam_hasSpreadMode(long j, NLETextEmphasisParam nLETextEmphasisParam);

    public static final native boolean NLETextEmphasisParam_hasStartIndex(long j, NLETextEmphasisParam nLETextEmphasisParam);

    public static final native boolean NLETextEmphasisParam_hasStrokeWidth(long j, NLETextEmphasisParam nLETextEmphasisParam);

    public static final native boolean NLETextEmphasisParam_hasVerticalAlignmentMode(long j, NLETextEmphasisParam nLETextEmphasisParam);

    public static final native boolean NLETextEmphasisParam_hasVerticalConstraintMode(long j, NLETextEmphasisParam nLETextEmphasisParam);

    public static final native boolean NLETextEmphasisParam_hasVerticalOffset(long j, NLETextEmphasisParam nLETextEmphasisParam);

    public static final native boolean NLETextEmphasisParam_hasWidthOffset(long j, NLETextEmphasisParam nLETextEmphasisParam);

    public static final native boolean NLETextEmphasisParam_hasWidthScale(long j, NLETextEmphasisParam nLETextEmphasisParam);

    public static final native void NLETextEmphasisParam_setAdaptiveFontSizeEnabled(long j, NLETextEmphasisParam nLETextEmphasisParam, boolean z);

    public static final native void NLETextEmphasisParam_setColor(long j, NLETextEmphasisParam nLETextEmphasisParam, long j2);

    public static final native void NLETextEmphasisParam_setEmphasisResource(long j, NLETextEmphasisParam nLETextEmphasisParam, long j2, NLEResourceNode nLEResourceNode);

    public static final native void NLETextEmphasisParam_setEndIndex(long j, NLETextEmphasisParam nLETextEmphasisParam, long j2);

    public static final native void NLETextEmphasisParam_setHeightMode(long j, NLETextEmphasisParam nLETextEmphasisParam, String str);

    public static final native void NLETextEmphasisParam_setHeightOffset(long j, NLETextEmphasisParam nLETextEmphasisParam, float f);

    public static final native void NLETextEmphasisParam_setHeightScale(long j, NLETextEmphasisParam nLETextEmphasisParam, float f);

    public static final native void NLETextEmphasisParam_setSpreadMode(long j, NLETextEmphasisParam nLETextEmphasisParam, String str);

    public static final native void NLETextEmphasisParam_setStartIndex(long j, NLETextEmphasisParam nLETextEmphasisParam, long j2);

    public static final native void NLETextEmphasisParam_setStrokeWidth(long j, NLETextEmphasisParam nLETextEmphasisParam, float f);

    public static final native void NLETextEmphasisParam_setVerticalAlignmentMode(long j, NLETextEmphasisParam nLETextEmphasisParam, String str);

    public static final native void NLETextEmphasisParam_setVerticalConstraintMode(long j, NLETextEmphasisParam nLETextEmphasisParam, String str);

    public static final native void NLETextEmphasisParam_setVerticalOffset(long j, NLETextEmphasisParam nLETextEmphasisParam, float f);

    public static final native void NLETextEmphasisParam_setWidthOffset(long j, NLETextEmphasisParam nLETextEmphasisParam, float f);

    public static final native void NLETextEmphasisParam_setWidthScale(long j, NLETextEmphasisParam nLETextEmphasisParam, float f);

    public static final native long NLETextEmphasisParam_toEffectJson(long j, NLETextEmphasisParam nLETextEmphasisParam, long j2);

    public static final native long NLETextLineParam_SWIGSmartPtrUpcast(long j);

    public static final native long NLETextLineParam_clone(long j, NLETextLineParam nLETextLineParam);

    public static final native long NLETextLineParam_dynamicCast(long j, NLENode nLENode);

    public static final native boolean NLETextLineParam_old_getEnableLine(long j, NLETextLineParam nLETextLineParam);

    public static final native long NLETextLineParam_old_getLineColor(long j, NLETextLineParam nLETextLineParam);

    public static final native ArrayList NLETextLineParam_old_getLineGap(long j, NLETextLineParam nLETextLineParam);

    public static final native ArrayList NLETextLineParam_old_getLineLength(long j, NLETextLineParam nLETextLineParam);

    public static final native int NLETextLineParam_old_getLineType(long j, NLETextLineParam nLETextLineParam);

    public static final native float NLETextLineParam_old_getLineWidth(long j, NLETextLineParam nLETextLineParam);

    public static final native boolean NLETextLineParam_old_hasEnableLine(long j, NLETextLineParam nLETextLineParam);

    public static final native boolean NLETextLineParam_old_hasLineColor(long j, NLETextLineParam nLETextLineParam);

    public static final native boolean NLETextLineParam_old_hasLineGap(long j, NLETextLineParam nLETextLineParam);

    public static final native boolean NLETextLineParam_old_hasLineLength(long j, NLETextLineParam nLETextLineParam);

    public static final native boolean NLETextLineParam_old_hasLineType(long j, NLETextLineParam nLETextLineParam);

    public static final native boolean NLETextLineParam_old_hasLineWidth(long j, NLETextLineParam nLETextLineParam);

    public static final native void NLETextLineParam_old_setEnableLine(long j, NLETextLineParam nLETextLineParam, boolean z);

    public static final native void NLETextLineParam_old_setLineColor(long j, NLETextLineParam nLETextLineParam, long j2);

    public static final native void NLETextLineParam_old_setLineGap(long j, NLETextLineParam nLETextLineParam, ArrayList arrayList);

    public static final native void NLETextLineParam_old_setLineLength(long j, NLETextLineParam nLETextLineParam, ArrayList arrayList);

    public static final native void NLETextLineParam_old_setLineType(long j, NLETextLineParam nLETextLineParam, int i);

    public static final native void NLETextLineParam_old_setLineWidth(long j, NLETextLineParam nLETextLineParam, float f);

    public static final native long NLETextShapeParam_SWIGSmartPtrUpcast(long j);

    public static final native long NLETextShapeParam_clone(long j, NLETextShapeParam nLETextShapeParam);

    public static final native long NLETextShapeParam_dynamicCast(long j, NLENode nLENode);

    public static final native long NLETextShapeParam_getCenterLine(long j, NLETextShapeParam nLETextShapeParam);

    public static final native long NLETextShapeParam_getInLine(long j, NLETextShapeParam nLETextShapeParam);

    public static final native long NLETextShapeParam_getOutLine(long j, NLETextShapeParam nLETextShapeParam);

    public static final native ArrayList NLETextShapeParam_old_getLineGap(long j, NLETextShapeParam nLETextShapeParam);

    public static final native ArrayList NLETextShapeParam_old_getLineLength(long j, NLETextShapeParam nLETextShapeParam);

    public static final native int NLETextShapeParam_old_getLineType(long j, NLETextShapeParam nLETextShapeParam);

    public static final native float NLETextShapeParam_old_getLineWidth(long j, NLETextShapeParam nLETextShapeParam);

    public static final native boolean NLETextShapeParam_old_getShadow(long j, NLETextShapeParam nLETextShapeParam);

    public static final native long NLETextShapeParam_old_getShadowColor(long j, NLETextShapeParam nLETextShapeParam);

    public static final native float NLETextShapeParam_old_getShadowOffsetX(long j, NLETextShapeParam nLETextShapeParam);

    public static final native float NLETextShapeParam_old_getShadowOffsetY(long j, NLETextShapeParam nLETextShapeParam);

    public static final native int NLETextShapeParam_old_getShapeType(long j, NLETextShapeParam nLETextShapeParam);

    public static final native boolean NLETextShapeParam_old_hasLineGap(long j, NLETextShapeParam nLETextShapeParam);

    public static final native boolean NLETextShapeParam_old_hasLineLength(long j, NLETextShapeParam nLETextShapeParam);

    public static final native boolean NLETextShapeParam_old_hasLineType(long j, NLETextShapeParam nLETextShapeParam);

    public static final native boolean NLETextShapeParam_old_hasLineWidth(long j, NLETextShapeParam nLETextShapeParam);

    public static final native boolean NLETextShapeParam_old_hasShadow(long j, NLETextShapeParam nLETextShapeParam);

    public static final native boolean NLETextShapeParam_old_hasShadowColor(long j, NLETextShapeParam nLETextShapeParam);

    public static final native boolean NLETextShapeParam_old_hasShadowOffsetX(long j, NLETextShapeParam nLETextShapeParam);

    public static final native boolean NLETextShapeParam_old_hasShadowOffsetY(long j, NLETextShapeParam nLETextShapeParam);

    public static final native boolean NLETextShapeParam_old_hasShapeType(long j, NLETextShapeParam nLETextShapeParam);

    public static final native void NLETextShapeParam_old_setLineGap(long j, NLETextShapeParam nLETextShapeParam, ArrayList arrayList);

    public static final native void NLETextShapeParam_old_setLineLength(long j, NLETextShapeParam nLETextShapeParam, ArrayList arrayList);

    public static final native void NLETextShapeParam_old_setLineType(long j, NLETextShapeParam nLETextShapeParam, int i);

    public static final native void NLETextShapeParam_old_setLineWidth(long j, NLETextShapeParam nLETextShapeParam, float f);

    public static final native void NLETextShapeParam_old_setShadow(long j, NLETextShapeParam nLETextShapeParam, boolean z);

    public static final native void NLETextShapeParam_old_setShadowColor(long j, NLETextShapeParam nLETextShapeParam, long j2);

    public static final native void NLETextShapeParam_old_setShadowOffsetX(long j, NLETextShapeParam nLETextShapeParam, float f);

    public static final native void NLETextShapeParam_old_setShadowOffsetY(long j, NLETextShapeParam nLETextShapeParam, float f);

    public static final native void NLETextShapeParam_old_setShapeType(long j, NLETextShapeParam nLETextShapeParam, int i);

    public static final native void NLETextShapeParam_setCenterLine(long j, NLETextShapeParam nLETextShapeParam, long j2, NLETextLineParam nLETextLineParam);

    public static final native void NLETextShapeParam_setInLine(long j, NLETextShapeParam nLETextShapeParam, long j2, NLETextLineParam nLETextLineParam);

    public static final native void NLETextShapeParam_setOutLine(long j, NLETextShapeParam nLETextShapeParam, long j2, NLETextLineParam nLETextLineParam);

    public static final native long NLETextShape_SWIGSmartPtrUpcast(long j);

    public static final native long NLETextShape_clone(long j, NLETextShape nLETextShape);

    public static final native long NLETextShape_dynamicCast(long j, NLENode nLENode);

    public static final native long NLETextShape_getShapeParam(long j, NLETextShape nLETextShape);

    public static final native void NLETextShape_setShapeParam(long j, NLETextShape nLETextShape, long j2, NLETextShapeParam nLETextShapeParam);

    public static final native long NLETextTemplateClip_SWIGSmartPtrUpcast(long j);

    public static final native long NLETextTemplateClip_clone(long j, NLETextTemplateClip nLETextTemplateClip);

    public static final native long NLETextTemplateClip_dynamicCast(long j, NLENode nLENode);

    public static final native long NLETextTemplateClip_getContentStyle(long j, NLETextTemplateClip nLETextTemplateClip);

    public static final native String NLETextTemplateClip_old_getContent(long j, NLETextTemplateClip nLETextTemplateClip);

    public static final native int NLETextTemplateClip_old_getIndex(long j, NLETextTemplateClip nLETextTemplateClip);

    public static final native boolean NLETextTemplateClip_old_hasContent(long j, NLETextTemplateClip nLETextTemplateClip);

    public static final native boolean NLETextTemplateClip_old_hasIndex(long j, NLETextTemplateClip nLETextTemplateClip);

    public static final native void NLETextTemplateClip_old_setContent(long j, NLETextTemplateClip nLETextTemplateClip, String str);

    public static final native void NLETextTemplateClip_old_setIndex(long j, NLETextTemplateClip nLETextTemplateClip, int i);

    public static final native void NLETextTemplateClip_setContentStyle(long j, NLETextTemplateClip nLETextTemplateClip, long j2, NLEStyText nLEStyText);

    public static final native long NLETimeEffect_SWIGSmartPtrUpcast(long j);

    public static final native long NLETimeEffect_clone(long j, NLETimeEffect nLETimeEffect);

    public static final native long NLETimeEffect_dynamicCast(long j, NLENode nLENode);

    public static final native long NLETimeEffect_getSegment(long j, NLETimeEffect nLETimeEffect);

    public static final native void NLETimeEffect_setSegment(long j, NLETimeEffect nLETimeEffect, long j2, NLESegmentTimeEffect nLESegmentTimeEffect);

    public static final native long NLETimeMax_get();

    public static final native long NLETimeSpaceNode_SWIGSmartPtrUpcast(long j);

    public static final native long NLETimeSpaceNode_clone(long j, NLETimeSpaceNode nLETimeSpaceNode);

    public static final native void NLETimeSpaceNode_copyValueNotMappedToStage(long j, NLETimeSpaceNode nLETimeSpaceNode);

    public static final native long NLETimeSpaceNode_dynamicCast(long j, NLENode nLENode);

    public static final native float NLETimeSpaceNode_getAbsSpeed(long j, NLETimeSpaceNode nLETimeSpaceNode);

    public static final native long NLETimeSpaceNode_getDuration(long j, NLETimeSpaceNode nLETimeSpaceNode);

    public static final native long NLETimeSpaceNode_getEndTime(long j, NLETimeSpaceNode nLETimeSpaceNode);

    public static final native int NLETimeSpaceNode_getLayer(long j, NLETimeSpaceNode nLETimeSpaceNode);

    public static final native long NLETimeSpaceNode_getMeasuredEndTime(long j, NLETimeSpaceNode nLETimeSpaceNode);

    public static final native long NLETimeSpaceNode_getMeasuredStartTime(long j, NLETimeSpaceNode nLETimeSpaceNode);

    public static final native boolean NLETimeSpaceNode_getRewind(long j, NLETimeSpaceNode nLETimeSpaceNode);

    public static final native boolean NLETimeSpaceNode_hasEndTime(long j, NLETimeSpaceNode nLETimeSpaceNode);

    public static final native boolean NLETimeSpaceNode_old_getMirror_X(long j, NLETimeSpaceNode nLETimeSpaceNode);

    public static final native boolean NLETimeSpaceNode_old_getMirror_Y(long j, NLETimeSpaceNode nLETimeSpaceNode);

    public static final native ArrayList NLETimeSpaceNode_old_getProcessor(long j, NLETimeSpaceNode nLETimeSpaceNode);

    public static final native float NLETimeSpaceNode_old_getRelativeHeight(long j, NLETimeSpaceNode nLETimeSpaceNode);

    public static final native float NLETimeSpaceNode_old_getRelativeWidth(long j, NLETimeSpaceNode nLETimeSpaceNode);

    public static final native float NLETimeSpaceNode_old_getRotation(long j, NLETimeSpaceNode nLETimeSpaceNode);

    public static final native float NLETimeSpaceNode_old_getScale(long j, NLETimeSpaceNode nLETimeSpaceNode);

    public static final native float NLETimeSpaceNode_old_getScaleY(long j, NLETimeSpaceNode nLETimeSpaceNode);

    public static final native float NLETimeSpaceNode_old_getSpeed(long j, NLETimeSpaceNode nLETimeSpaceNode);

    public static final native long NLETimeSpaceNode_old_getStartTime(long j, NLETimeSpaceNode nLETimeSpaceNode);

    public static final native float NLETimeSpaceNode_old_getTransformX(long j, NLETimeSpaceNode nLETimeSpaceNode);

    public static final native float NLETimeSpaceNode_old_getTransformY(long j, NLETimeSpaceNode nLETimeSpaceNode);

    public static final native int NLETimeSpaceNode_old_getTransformZ(long j, NLETimeSpaceNode nLETimeSpaceNode);

    public static final native boolean NLETimeSpaceNode_old_hasMirror_X(long j, NLETimeSpaceNode nLETimeSpaceNode);

    public static final native boolean NLETimeSpaceNode_old_hasMirror_Y(long j, NLETimeSpaceNode nLETimeSpaceNode);

    public static final native boolean NLETimeSpaceNode_old_hasProcessor(long j, NLETimeSpaceNode nLETimeSpaceNode);

    public static final native boolean NLETimeSpaceNode_old_hasRelativeHeight(long j, NLETimeSpaceNode nLETimeSpaceNode);

    public static final native boolean NLETimeSpaceNode_old_hasRelativeWidth(long j, NLETimeSpaceNode nLETimeSpaceNode);

    public static final native boolean NLETimeSpaceNode_old_hasRotation(long j, NLETimeSpaceNode nLETimeSpaceNode);

    public static final native boolean NLETimeSpaceNode_old_hasScale(long j, NLETimeSpaceNode nLETimeSpaceNode);

    public static final native boolean NLETimeSpaceNode_old_hasScaleY(long j, NLETimeSpaceNode nLETimeSpaceNode);

    public static final native boolean NLETimeSpaceNode_old_hasSpeed(long j, NLETimeSpaceNode nLETimeSpaceNode);

    public static final native boolean NLETimeSpaceNode_old_hasStartTime(long j, NLETimeSpaceNode nLETimeSpaceNode);

    public static final native boolean NLETimeSpaceNode_old_hasTransformX(long j, NLETimeSpaceNode nLETimeSpaceNode);

    public static final native boolean NLETimeSpaceNode_old_hasTransformY(long j, NLETimeSpaceNode nLETimeSpaceNode);

    public static final native boolean NLETimeSpaceNode_old_hasTransformZ(long j, NLETimeSpaceNode nLETimeSpaceNode);

    public static final native void NLETimeSpaceNode_old_setMirror_X(long j, NLETimeSpaceNode nLETimeSpaceNode, boolean z);

    public static final native void NLETimeSpaceNode_old_setMirror_Y(long j, NLETimeSpaceNode nLETimeSpaceNode, boolean z);

    public static final native void NLETimeSpaceNode_old_setProcessor(long j, NLETimeSpaceNode nLETimeSpaceNode, ArrayList arrayList);

    public static final native void NLETimeSpaceNode_old_setRelativeHeight(long j, NLETimeSpaceNode nLETimeSpaceNode, float f);

    public static final native void NLETimeSpaceNode_old_setRelativeWidth(long j, NLETimeSpaceNode nLETimeSpaceNode, float f);

    public static final native void NLETimeSpaceNode_old_setRotation(long j, NLETimeSpaceNode nLETimeSpaceNode, float f);

    public static final native void NLETimeSpaceNode_old_setScale(long j, NLETimeSpaceNode nLETimeSpaceNode, float f);

    public static final native void NLETimeSpaceNode_old_setScaleY(long j, NLETimeSpaceNode nLETimeSpaceNode, float f);

    public static final native void NLETimeSpaceNode_old_setSpeed(long j, NLETimeSpaceNode nLETimeSpaceNode, float f);

    public static final native void NLETimeSpaceNode_old_setStartTime(long j, NLETimeSpaceNode nLETimeSpaceNode, long j2);

    public static final native void NLETimeSpaceNode_old_setTransformX(long j, NLETimeSpaceNode nLETimeSpaceNode, float f);

    public static final native void NLETimeSpaceNode_old_setTransformY(long j, NLETimeSpaceNode nLETimeSpaceNode, float f);

    public static final native void NLETimeSpaceNode_old_setTransformZ(long j, NLETimeSpaceNode nLETimeSpaceNode, int i);

    public static final native void NLETimeSpaceNode_setAbsSpeed(long j, NLETimeSpaceNode nLETimeSpaceNode, float f);

    public static final native void NLETimeSpaceNode_setDuration(long j, NLETimeSpaceNode nLETimeSpaceNode, long j2);

    public static final native void NLETimeSpaceNode_setEndTime(long j, NLETimeSpaceNode nLETimeSpaceNode, long j2);

    public static final native void NLETimeSpaceNode_setLayer(long j, NLETimeSpaceNode nLETimeSpaceNode, int i);

    public static final native void NLETimeSpaceNode_setMeasuredEndTime(long j, NLETimeSpaceNode nLETimeSpaceNode, long j2);

    public static final native void NLETimeSpaceNode_setMeasuredStartTime(long j, NLETimeSpaceNode nLETimeSpaceNode, long j2);

    public static final native void NLETimeSpaceNode_setRewind(long j, NLETimeSpaceNode nLETimeSpaceNode, boolean z);

    public static final native long NLETrackAlgorithm_SWIGSmartPtrUpcast(long j);

    public static final native long NLETrackAlgorithm_clone(long j, NLETrackAlgorithm nLETrackAlgorithm);

    public static final native long NLETrackAlgorithm_dynamicCast(long j, NLENode nLENode);

    public static final native float NLETrackAlgorithm_old_getVideoRatio(long j, NLETrackAlgorithm nLETrackAlgorithm);

    public static final native boolean NLETrackAlgorithm_old_hasVideoRatio(long j, NLETrackAlgorithm nLETrackAlgorithm);

    public static final native void NLETrackAlgorithm_old_setVideoRatio(long j, NLETrackAlgorithm nLETrackAlgorithm, float f);

    public static final native String NLETrackBusinessTypeExtraKey();

    public static final native String NLETrackBusinessTypeToString(int i);

    public static final native long NLETrackImageTemplateEffect_SWIGSmartPtrUpcast(long j);

    public static final native long NLETrackImageTemplateEffect_clone(long j, NLETrackImageTemplateEffect nLETrackImageTemplateEffect);

    public static final native long NLETrackImageTemplateEffect_dynamicCast(long j, NLENode nLENode);

    public static final native long NLETrackMV_SWIGSmartPtrUpcast(long j);

    public static final native void NLETrackMV_addMask(long j, NLETrackMV nLETrackMV, long j2, NLEMVExternalAlgorithmResult nLEMVExternalAlgorithmResult);

    public static final native void NLETrackMV_clearMask(long j, NLETrackMV nLETrackMV);

    public static final native long NLETrackMV_clone(long j, NLETrackMV nLETrackMV);

    public static final native long NLETrackMV_dynamicCast(long j, NLENode nLENode);

    public static final native long NLETrackMV_getAlgorithm(long j, NLETrackMV nLETrackMV);

    public static final native long NLETrackMV_getMV(long j, NLETrackMV nLETrackMV);

    public static final native ArrayList NLETrackMV_getMasks(long j, NLETrackMV nLETrackMV);

    public static final native String NLETrackMV_old_getAlgorithmConnectedAudioSlotName(long j, NLETrackMV nLETrackMV);

    public static final native int NLETrackMV_old_getCustomHeight(long j, NLETrackMV nLETrackMV);

    public static final native int NLETrackMV_old_getCustomWidth(long j, NLETrackMV nLETrackMV);

    public static final native String NLETrackMV_old_getExtraParams(long j, NLETrackMV nLETrackMV);

    public static final native int NLETrackMV_old_getMVResolution(long j, NLETrackMV nLETrackMV);

    public static final native boolean NLETrackMV_old_getSingleVideo(long j, NLETrackMV nLETrackMV);

    public static final native boolean NLETrackMV_old_hasAlgorithmConnectedAudioSlotName(long j, NLETrackMV nLETrackMV);

    public static final native boolean NLETrackMV_old_hasCustomHeight(long j, NLETrackMV nLETrackMV);

    public static final native boolean NLETrackMV_old_hasCustomWidth(long j, NLETrackMV nLETrackMV);

    public static final native boolean NLETrackMV_old_hasExtraParams(long j, NLETrackMV nLETrackMV);

    public static final native boolean NLETrackMV_old_hasMVResolution(long j, NLETrackMV nLETrackMV);

    public static final native boolean NLETrackMV_old_hasSingleVideo(long j, NLETrackMV nLETrackMV);

    public static final native void NLETrackMV_old_setAlgorithmConnectedAudioSlotName(long j, NLETrackMV nLETrackMV, String str);

    public static final native void NLETrackMV_old_setCustomHeight(long j, NLETrackMV nLETrackMV, int i);

    public static final native void NLETrackMV_old_setCustomWidth(long j, NLETrackMV nLETrackMV, int i);

    public static final native void NLETrackMV_old_setExtraParams(long j, NLETrackMV nLETrackMV, String str);

    public static final native void NLETrackMV_old_setMVResolution(long j, NLETrackMV nLETrackMV, int i);

    public static final native void NLETrackMV_old_setSingleVideo(long j, NLETrackMV nLETrackMV, boolean z);

    public static final native boolean NLETrackMV_removeMask(long j, NLETrackMV nLETrackMV, long j2, NLEMVExternalAlgorithmResult nLEMVExternalAlgorithmResult);

    public static final native void NLETrackMV_setAlgorithm(long j, NLETrackMV nLETrackMV, long j2, NLEResourceNode nLEResourceNode);

    public static final native void NLETrackMV_setMV(long j, NLETrackMV nLETrackMV, long j2, NLEResourceNode nLEResourceNode);

    public static final native String NLETrackSlot_KEYFRAME_TIMERANGE_KEY_get();

    public static final native long NLETrackSlot_SWIGSmartPtrUpcast(long j);

    public static final native void NLETrackSlot_addChromaChannel(long j, NLETrackSlot nLETrackSlot, long j2, NLEChromaChannel nLEChromaChannel);

    public static final native void NLETrackSlot_addFilter(long j, NLETrackSlot nLETrackSlot, long j2, NLEFilter nLEFilter);

    public static final native void NLETrackSlot_addKeyframe(long j, NLETrackSlot nLETrackSlot, long j2, NLETrackSlot nLETrackSlot2);

    public static final native void NLETrackSlot_addKeyframeValue(long j, NLETrackSlot nLETrackSlot, long j2, NLEKeyframeGraphValue nLEKeyframeGraphValue);

    public static final native void NLETrackSlot_addMask(long j, NLETrackSlot nLETrackSlot, long j2, NLEMask nLEMask);

    public static final native void NLETrackSlot_addNoiceReduction(long j, NLETrackSlot nLETrackSlot, long j2, NLENoiseReduction nLENoiseReduction);

    public static final native String NLETrackSlot_addOrUpdateKeyframe(long j, NLETrackSlot nLETrackSlot, long j2, long j3, boolean z);

    public static final native void NLETrackSlot_addPreprocessRes(long j, NLETrackSlot nLETrackSlot, long j2, NLEPreprocessResource nLEPreprocessResource);

    public static final native void NLETrackSlot_addRefactoredComposerFilter(long j, NLETrackSlot nLETrackSlot, long j2, NLERefactoredComposerFilter nLERefactoredComposerFilter);

    public static final native void NLETrackSlot_addVideoAnim(long j, NLETrackSlot nLETrackSlot, long j2, NLEVideoAnimation nLEVideoAnimation);

    public static final native void NLETrackSlot_addVideoEffect(long j, NLETrackSlot nLETrackSlot, long j2, NLEVideoEffect nLEVideoEffect);

    public static final native void NLETrackSlot_adjustKeyFrame__SWIG_0(long j, NLETrackSlot nLETrackSlot, long j2);

    public static final native void NLETrackSlot_adjustKeyFrame__SWIG_1(long j, NLETrackSlot nLETrackSlot);

    public static final native boolean NLETrackSlot_canKeyFrameAddedForTextSticker(long j, NLETrackSlot nLETrackSlot);

    public static final native void NLETrackSlot_checkFeatureList(long j, NLETrackSlot nLETrackSlot, String str);

    public static final native void NLETrackSlot_clearChromaChannel(long j, NLETrackSlot nLETrackSlot);

    public static final native void NLETrackSlot_clearFilter(long j, NLETrackSlot nLETrackSlot);

    public static final native void NLETrackSlot_clearKeyframe(long j, NLETrackSlot nLETrackSlot);

    public static final native void NLETrackSlot_clearKeyframeValue(long j, NLETrackSlot nLETrackSlot);

    public static final native void NLETrackSlot_clearMask(long j, NLETrackSlot nLETrackSlot);

    public static final native void NLETrackSlot_clearNoiceReduction(long j, NLETrackSlot nLETrackSlot);

    public static final native void NLETrackSlot_clearPreprocessRes(long j, NLETrackSlot nLETrackSlot);

    public static final native void NLETrackSlot_clearRefactoredComposerFilter(long j, NLETrackSlot nLETrackSlot);

    public static final native void NLETrackSlot_clearVideoAnim(long j, NLETrackSlot nLETrackSlot);

    public static final native void NLETrackSlot_clearVideoEffect(long j, NLETrackSlot nLETrackSlot);

    public static final native long NLETrackSlot_clone(long j, NLETrackSlot nLETrackSlot);

    public static final native long NLETrackSlot_createKeyframe(long j, NLETrackSlot nLETrackSlot);

    public static final native long NLETrackSlot_dynamicCast(long j, NLENode nLENode);

    public static final native long NLETrackSlot_getAIMatting(long j, NLETrackSlot nLETrackSlot);

    public static final native long NLETrackSlot_getAudioFilter(long j, NLETrackSlot nLETrackSlot);

    public static final native long NLETrackSlot_getAutoFillFrame(long j, NLETrackSlot nLETrackSlot);

    public static final native ArrayList NLETrackSlot_getChromaChannels(long j, NLETrackSlot nLETrackSlot);

    public static final native long NLETrackSlot_getEndTransition(long j, NLETrackSlot nLETrackSlot);

    public static final native long NLETrackSlot_getFilterByName(long j, NLETrackSlot nLETrackSlot, String str);

    public static final native ArrayList NLETrackSlot_getFilters(long j, NLETrackSlot nLETrackSlot);

    public static final native ArrayList NLETrackSlot_getKeyframeValues(long j, NLETrackSlot nLETrackSlot);

    public static final native ArrayList NLETrackSlot_getKeyframes(long j, NLETrackSlot nLETrackSlot);

    public static final native long NLETrackSlot_getMainSegment(long j, NLETrackSlot nLETrackSlot);

    public static final native ArrayList NLETrackSlot_getMasks(long j, NLETrackSlot nLETrackSlot);

    public static final native ArrayList NLETrackSlot_getNoiceReductions(long j, NLETrackSlot nLETrackSlot);

    public static final native long NLETrackSlot_getPinAlgorithmFile(long j, NLETrackSlot nLETrackSlot);

    public static final native long NLETrackSlot_getPreMvp(long j, NLETrackSlot nLETrackSlot);

    public static final native ArrayList NLETrackSlot_getPreprocessRess(long j, NLETrackSlot nLETrackSlot);

    public static final native long NLETrackSlot_getProxyAndPreprocessResource(long j, NLETrackSlot nLETrackSlot);

    public static final native long NLETrackSlot_getRadiusCornerBorderFilter(long j, NLETrackSlot nLETrackSlot);

    public static final native ArrayList NLETrackSlot_getRefactoredComposerFilters(long j, NLETrackSlot nLETrackSlot);

    public static final native long NLETrackSlot_getRenderProxy(long j, NLETrackSlot nLETrackSlot);

    public static final native ArrayList NLETrackSlot_getSortKeyframe(long j, NLETrackSlot nLETrackSlot);

    public static final native ArrayList NLETrackSlot_getVideoAnims(long j, NLETrackSlot nLETrackSlot);

    public static final native ArrayList NLETrackSlot_getVideoEffects(long j, NLETrackSlot nLETrackSlot);

    public static final native long NLETrackSlot_keyframeAtTime(long j, NLETrackSlot nLETrackSlot, long j2, long j3);

    public static final native long NLETrackSlot_old_getFrozenTime(long j, NLETrackSlot nLETrackSlot);

    public static final native long NLETrackSlot_old_getHeight(long j, NLETrackSlot nLETrackSlot);

    public static final native int NLETrackSlot_old_getKeyframeGraphType(long j, NLETrackSlot nLETrackSlot);

    public static final native ArrayList NLETrackSlot_old_getKeyframesUUIDList(long j, NLETrackSlot nLETrackSlot);

    public static final native String NLETrackSlot_old_getLivePhotoID(long j, NLETrackSlot nLETrackSlot);

    public static final native int NLETrackSlot_old_getLivePhotoType(long j, NLETrackSlot nLETrackSlot);

    public static final native long NLETrackSlot_old_getNormalizeTime(long j, NLETrackSlot nLETrackSlot);

    public static final native String NLETrackSlot_old_getReproductionID(long j, NLETrackSlot nLETrackSlot);

    public static final native long NLETrackSlot_old_getWidth(long j, NLETrackSlot nLETrackSlot);

    public static final native boolean NLETrackSlot_old_hasFrozenTime(long j, NLETrackSlot nLETrackSlot);

    public static final native boolean NLETrackSlot_old_hasHeight(long j, NLETrackSlot nLETrackSlot);

    public static final native boolean NLETrackSlot_old_hasKeyframeGraphType(long j, NLETrackSlot nLETrackSlot);

    public static final native boolean NLETrackSlot_old_hasKeyframesUUIDList(long j, NLETrackSlot nLETrackSlot);

    public static final native boolean NLETrackSlot_old_hasLivePhotoID(long j, NLETrackSlot nLETrackSlot);

    public static final native boolean NLETrackSlot_old_hasLivePhotoType(long j, NLETrackSlot nLETrackSlot);

    public static final native boolean NLETrackSlot_old_hasNormalizeTime(long j, NLETrackSlot nLETrackSlot);

    public static final native boolean NLETrackSlot_old_hasReproductionID(long j, NLETrackSlot nLETrackSlot);

    public static final native boolean NLETrackSlot_old_hasWidth(long j, NLETrackSlot nLETrackSlot);

    public static final native void NLETrackSlot_old_setFrozenTime(long j, NLETrackSlot nLETrackSlot, long j2);

    public static final native void NLETrackSlot_old_setHeight(long j, NLETrackSlot nLETrackSlot, long j2);

    public static final native void NLETrackSlot_old_setKeyframeGraphType(long j, NLETrackSlot nLETrackSlot, int i);

    public static final native void NLETrackSlot_old_setKeyframesUUIDList(long j, NLETrackSlot nLETrackSlot, ArrayList arrayList);

    public static final native void NLETrackSlot_old_setLivePhotoID(long j, NLETrackSlot nLETrackSlot, String str);

    public static final native void NLETrackSlot_old_setLivePhotoType(long j, NLETrackSlot nLETrackSlot, int i);

    public static final native void NLETrackSlot_old_setNormalizeTime(long j, NLETrackSlot nLETrackSlot, long j2);

    public static final native void NLETrackSlot_old_setReproductionID(long j, NLETrackSlot nLETrackSlot, String str);

    public static final native void NLETrackSlot_old_setWidth(long j, NLETrackSlot nLETrackSlot, long j2);

    public static final native boolean NLETrackSlot_removeChromaChannel(long j, NLETrackSlot nLETrackSlot, long j2, NLEChromaChannel nLEChromaChannel);

    public static final native boolean NLETrackSlot_removeFilter(long j, NLETrackSlot nLETrackSlot, long j2, NLEFilter nLEFilter);

    public static final native long NLETrackSlot_removeFilterByName(long j, NLETrackSlot nLETrackSlot, String str);

    public static final native boolean NLETrackSlot_removeKeyframeValue(long j, NLETrackSlot nLETrackSlot, long j2, NLEKeyframeGraphValue nLEKeyframeGraphValue);

    public static final native boolean NLETrackSlot_removeKeyframe__SWIG_0(long j, NLETrackSlot nLETrackSlot, long j2, NLETrackSlot nLETrackSlot2);

    public static final native boolean NLETrackSlot_removeKeyframe__SWIG_1(long j, NLETrackSlot nLETrackSlot, long j2, long j3);

    public static final native boolean NLETrackSlot_removeMask(long j, NLETrackSlot nLETrackSlot, long j2, NLEMask nLEMask);

    public static final native boolean NLETrackSlot_removeNoiceReduction(long j, NLETrackSlot nLETrackSlot, long j2, NLENoiseReduction nLENoiseReduction);

    public static final native boolean NLETrackSlot_removePreprocessRes(long j, NLETrackSlot nLETrackSlot, long j2, NLEPreprocessResource nLEPreprocessResource);

    public static final native boolean NLETrackSlot_removeRefactoredComposerFilter(long j, NLETrackSlot nLETrackSlot, long j2, NLERefactoredComposerFilter nLERefactoredComposerFilter);

    public static final native boolean NLETrackSlot_removeVideoAnim(long j, NLETrackSlot nLETrackSlot, long j2, NLEVideoAnimation nLEVideoAnimation);

    public static final native boolean NLETrackSlot_removeVideoEffect(long j, NLETrackSlot nLETrackSlot, long j2, NLEVideoEffect nLEVideoEffect);

    public static final native void NLETrackSlot_setAIMatting(long j, NLETrackSlot nLETrackSlot, long j2, NLEAIMatting nLEAIMatting);

    public static final native void NLETrackSlot_setAudioFilter(long j, NLETrackSlot nLETrackSlot, long j2, NLEFilter nLEFilter);

    public static final native void NLETrackSlot_setAutoFillFrame(long j, NLETrackSlot nLETrackSlot, long j2, NLEAutoFillFrame nLEAutoFillFrame);

    public static final native void NLETrackSlot_setEndTransition(long j, NLETrackSlot nLETrackSlot, long j2, NLESegmentTransition nLESegmentTransition);

    public static final native void NLETrackSlot_setMainSegment(long j, NLETrackSlot nLETrackSlot, long j2, NLESegment nLESegment);

    public static final native void NLETrackSlot_setPinAlgorithmFile(long j, NLETrackSlot nLETrackSlot, long j2, NLEResourceNode nLEResourceNode);

    public static final native void NLETrackSlot_setPreMvp(long j, NLETrackSlot nLETrackSlot, long j2, NLEPreMvp nLEPreMvp);

    public static final native void NLETrackSlot_setRadiusCornerBorderFilter(long j, NLETrackSlot nLETrackSlot, long j2, NLERadiusCornerBorderFilter nLERadiusCornerBorderFilter);

    public static final native void NLETrackSlot_setRenderProxy(long j, NLETrackSlot nLETrackSlot, long j2, NLETrackSlot nLETrackSlot2);

    public static final native long NLETrackSlot_syncEffectResource(long j, NLETrackSlot nLETrackSlot, long j2, NLETrackSlot nLETrackSlot2);

    public static final native long NLETrackSlot_updateKeyframe(long j, NLETrackSlot nLETrackSlot, long j2, NLETrackSlot nLETrackSlot2);

    public static final native String NLETrackTypeToString(int i);

    public static final native long NLETrackVirtual_SWIGSmartPtrUpcast(long j);

    public static final native long NLETrackVirtual_clone(long j, NLETrackVirtual nLETrackVirtual);

    public static final native long NLETrackVirtual_dynamicCast(long j, NLENode nLENode);

    public static final native long NLETrack_SWIGSmartPtrUpcast(long j);

    public static final native void NLETrack_addFilter(long j, NLETrack nLETrack, long j2, NLEFilter nLEFilter);

    public static final native void NLETrack_addKeyframeSlot(long j, NLETrack nLETrack, long j2, NLETrackSlot nLETrackSlot);

    public static final native void NLETrack_addRefactoredComposerFilter(long j, NLETrack nLETrack, long j2, NLERefactoredComposerFilter nLERefactoredComposerFilter);

    public static final native void NLETrack_addSlot(long j, NLETrack nLETrack, long j2, NLETrackSlot nLETrackSlot);

    public static final native void NLETrack_addSlotAfterSlot(long j, NLETrack nLETrack, long j2, NLETrackSlot nLETrackSlot, long j3, NLETrackSlot nLETrackSlot2);

    public static final native void NLETrack_addSlotAtEnd(long j, NLETrack nLETrack, long j2, NLETrackSlot nLETrackSlot);

    public static final native void NLETrack_addSlotAtIndex__SWIG_0(long j, NLETrack nLETrack, long j2, NLETrackSlot nLETrackSlot, int i);

    public static final native void NLETrack_addSlotAtIndex__SWIG_1(long j, NLETrack nLETrack, long j2, NLETrackSlot nLETrackSlot, int i, boolean z);

    public static final native void NLETrack_addSlotAtStart(long j, NLETrack nLETrack, long j2, NLETrackSlot nLETrackSlot);

    public static final native void NLETrack_addVideoEffect(long j, NLETrack nLETrack, long j2, NLETrackSlot nLETrackSlot);

    public static final native void NLETrack_clearFilter(long j, NLETrack nLETrack);

    public static final native void NLETrack_clearKeyframeSlot(long j, NLETrack nLETrack);

    public static final native void NLETrack_clearRefactoredComposerFilter(long j, NLETrack nLETrack);

    public static final native void NLETrack_clearSlot(long j, NLETrack nLETrack);

    public static final native void NLETrack_clearTrackBusinessType(long j, NLETrack nLETrack);

    public static final native void NLETrack_clearVideoEffect(long j, NLETrack nLETrack);

    public static final native long NLETrack_clone(long j, NLETrack nLETrack);

    public static final native long NLETrack_dynamicCast(long j, NLENode nLENode);

    public static final native long NLETrack_findSlotByExtra(long j, NLETrack nLETrack, String str, String str2);

    public static final native long NLETrack_findSlotByUUID(long j, NLETrack nLETrack, String str);

    public static final native long NLETrack_getCherEffect(long j, NLETrack nLETrack);

    public static final native float NLETrack_getEffectScale(long j, NLETrack nLETrack, float f, float f2);

    public static final native int NLETrack_getExtraNLEAudioTrackType(long j, NLETrack nLETrack);

    public static final native int NLETrack_getExtraTrackBusinessType(long j, NLETrack nLETrack);

    public static final native int NLETrack_getExtraTrackType(long j, NLETrack nLETrack);

    public static final native long NLETrack_getFilterByName(long j, NLETrack nLETrack, String str);

    public static final native ArrayList NLETrack_getFilters(long j, NLETrack nLETrack);

    public static final native ArrayList NLETrack_getKeyframeSlots(long j, NLETrack nLETrack);

    public static final native long NLETrack_getMaxEnd(long j, NLETrack nLETrack);

    public static final native long NLETrack_getMaxEndExcludeDisabledNode(long j, NLETrack nLETrack, boolean z);

    public static final native long NLETrack_getMeasuredEndTime(long j, NLETrack nLETrack);

    public static final native long NLETrack_getMinStart(long j, NLETrack nLETrack);

    public static final native float NLETrack_getOriginalCanvasRatio(long j, NLETrack nLETrack, float f);

    public static final native ArrayList NLETrack_getRefactoredComposerFilters(long j, NLETrack nLETrack);

    public static final native int NLETrack_getResourceType(long j, NLETrack nLETrack);

    public static final native long NLETrack_getSlotByIndex(long j, NLETrack nLETrack, int i);

    public static final native long NLETrack_getSlotByTime(long j, NLETrack nLETrack, long j2);

    public static final native int NLETrack_getSlotIndex(long j, NLETrack nLETrack, long j2, NLETrackSlot nLETrackSlot);

    public static final native ArrayList NLETrack_getSlots(long j, NLETrack nLETrack);

    public static final native ArrayList NLETrack_getSortedSlots(long j, NLETrack nLETrack);

    public static final native long NLETrack_getTimeEffect(long j, NLETrack nLETrack);

    public static final native int NLETrack_getTrackIndex(long j, NLETrack nLETrack);

    public static final native int NLETrack_getTrackType(long j, NLETrack nLETrack);

    public static final native ArrayList NLETrack_getVideoEffects(long j, NLETrack nLETrack);

    public static final native float NLETrack_getVideoScaleAfterFixCenter(long j, NLETrack nLETrack, float f, float f2);

    public static final native boolean NLETrack_isAudioEnable(long j, NLETrack nLETrack);

    public static final native boolean NLETrack_isTimelineChange(long j, NLETrack nLETrack, long j2, NLETrack nLETrack2);

    public static final native boolean NLETrack_moveSlotToIndex__SWIG_0(long j, NLETrack nLETrack, long j2, NLETrackSlot nLETrackSlot, int i);

    public static final native boolean NLETrack_moveSlotToIndex__SWIG_1(long j, NLETrack nLETrack, int i, int i2);

    public static final native boolean NLETrack_old_getMainTrack(long j, NLETrack nLETrack);

    public static final native float NLETrack_old_getVolume(long j, NLETrack nLETrack);

    public static final native boolean NLETrack_old_hasMainTrack(long j, NLETrack nLETrack);

    public static final native boolean NLETrack_old_hasVolume(long j, NLETrack nLETrack);

    public static final native void NLETrack_old_setMainTrack(long j, NLETrack nLETrack, boolean z);

    public static final native void NLETrack_old_setVolume(long j, NLETrack nLETrack, float f);

    public static final native boolean NLETrack_removeFilter(long j, NLETrack nLETrack, long j2, NLEFilter nLEFilter);

    public static final native long NLETrack_removeFilterByName(long j, NLETrack nLETrack, String str);

    public static final native boolean NLETrack_removeKeyframeSlot(long j, NLETrack nLETrack, long j2, NLETrackSlot nLETrackSlot);

    public static final native boolean NLETrack_removeRefactoredComposerFilter(long j, NLETrack nLETrack, long j2, NLERefactoredComposerFilter nLERefactoredComposerFilter);

    public static final native boolean NLETrack_removeSlot(long j, NLETrack nLETrack, long j2, NLETrackSlot nLETrackSlot);

    public static final native boolean NLETrack_removeVideoEffect(long j, NLETrack nLETrack, long j2, NLETrackSlot nLETrackSlot);

    public static final native void NLETrack_setAudioEnable(long j, NLETrack nLETrack, boolean z);

    public static final native void NLETrack_setCherEffect(long j, NLETrack nLETrack, long j2, NLECherEffect nLECherEffect);

    public static final native void NLETrack_setExtraNLEAudioTrackType(long j, NLETrack nLETrack, int i);

    public static final native void NLETrack_setExtraTrackBusinessType(long j, NLETrack nLETrack, int i);

    public static final native void NLETrack_setExtraTrackType(long j, NLETrack nLETrack, int i);

    public static final native void NLETrack_setLayoutInfo(long j, NLETrack nLETrack, float f, float f2, float f3);

    public static final native void NLETrack_setTimeEffect(long j, NLETrack nLETrack, long j2, NLETimeEffect nLETimeEffect);

    public static final native void NLETrack_setTrackIndex(long j, NLETrack nLETrack, int i);

    public static final native long NLETrack_split(long j, NLETrack nLETrack, long j2);

    public static final native Pair NLETrack_splitGetBackSlotPair(long j, NLETrack nLETrack, long j2);

    public static final native Pair NLETrack_splitInSpecificSlot(long j, NLETrack nLETrack, long j2, long j3, NLETrackSlot nLETrackSlot);

    public static final native void NLETrack_timeSort(long j, NLETrack nLETrack);

    public static final native void NLETrack_updateRelativeSizeWhileGlobalCanvasChanged(long j, NLETrack nLETrack, float f, float f2);

    public static final native String NLEUrlResourceProtocol_EXTRA_PARAM_MD5();

    public static final native String NLEUrlResourceProtocol_EXTRA_PARAM_SAVE_PATH();

    public static final native String NLEUrlResourceProtocol_KEY_URL();

    public static final native String NLEUrlResourceProtocol_PLATFORM_STRING();

    public static final native long NLEUrlResourceProtocol_SWIGSmartPtrUpcast(long j);

    public static final native HashMap NLEUrlResourceProtocol_getParameters(long j, NLEUrlResourceProtocol nLEUrlResourceProtocol);

    public static final native String NLEUrlResourceProtocol_getSourceFrom(long j, NLEUrlResourceProtocol nLEUrlResourceProtocol);

    public static final native boolean NLEUrlResourceProtocol_isUrlResource(String str);

    public static final native String NLEVidResourceProtocol_KEY_VID();

    public static final native String NLEVidResourceProtocol_PLATFORM_STRING();

    public static final native long NLEVidResourceProtocol_SWIGSmartPtrUpcast(long j);

    public static final native long NLEVidResourceProtocol_constructFromResourceId(String str);

    public static final native HashMap NLEVidResourceProtocol_getParameters(long j, NLEVidResourceProtocol nLEVidResourceProtocol);

    public static final native String NLEVidResourceProtocol_getSourceFrom(long j, NLEVidResourceProtocol nLEVidResourceProtocol);

    public static final native String NLEVidResourceProtocol_getVid(long j, NLEVidResourceProtocol nLEVidResourceProtocol);

    public static final native boolean NLEVidResourceProtocol_isVidResource(String str);

    public static final native long NLEVideoAnimation_SWIGSmartPtrUpcast(long j);

    public static final native long NLEVideoAnimation_clone(long j, NLEVideoAnimation nLEVideoAnimation);

    public static final native long NLEVideoAnimation_dynamicCast(long j, NLENode nLENode);

    public static final native long NLEVideoAnimation_getSegment(long j, NLEVideoAnimation nLEVideoAnimation);

    public static final native boolean NLEVideoAnimation_old_getIsNewAnim(long j, NLEVideoAnimation nLEVideoAnimation);

    public static final native boolean NLEVideoAnimation_old_hasIsNewAnim(long j, NLEVideoAnimation nLEVideoAnimation);

    public static final native void NLEVideoAnimation_old_setIsNewAnim(long j, NLEVideoAnimation nLEVideoAnimation, boolean z);

    public static final native void NLEVideoAnimation_setSegment(long j, NLEVideoAnimation nLEVideoAnimation, long j2, NLESegmentVideoAnimation nLESegmentVideoAnimation);

    public static final native long NLEVideoEffect_SWIGSmartPtrUpcast(long j);

    public static final native long NLEVideoEffect_clone(long j, NLEVideoEffect nLEVideoEffect);

    public static final native long NLEVideoEffect_dynamicCast(long j, NLENode nLENode);

    public static final native long NLEVideoEffect_getSegment(long j, NLEVideoEffect nLEVideoEffect);

    public static final native void NLEVideoEffect_setSegment(long j, NLEVideoEffect nLEVideoEffect, long j2, NLESegmentEffect nLESegmentEffect);

    public static final native long NLEVideoFrameModel_SWIGSmartPtrUpcast(long j);

    public static final native void NLEVideoFrameModel_addTrack(long j, NLEVideoFrameModel nLEVideoFrameModel, long j2, NLETrack nLETrack);

    public static final native void NLEVideoFrameModel_clearTrack(long j, NLEVideoFrameModel nLEVideoFrameModel);

    public static final native long NLEVideoFrameModel_clone(long j, NLEVideoFrameModel nLEVideoFrameModel);

    public static final native long NLEVideoFrameModel_dynamicCast(long j, NLENode nLENode);

    public static final native long NLEVideoFrameModel_getCoverMaterial(long j, NLEVideoFrameModel nLEVideoFrameModel);

    public static final native long NLEVideoFrameModel_getSnapshot(long j, NLEVideoFrameModel nLEVideoFrameModel);

    public static final native ArrayList NLEVideoFrameModel_getTracks(long j, NLEVideoFrameModel nLEVideoFrameModel);

    public static final native float NLEVideoFrameModel_old_getCanvasRatio(long j, NLEVideoFrameModel nLEVideoFrameModel);

    public static final native long NLEVideoFrameModel_old_getVideoFrameTime(long j, NLEVideoFrameModel nLEVideoFrameModel);

    public static final native boolean NLEVideoFrameModel_old_hasCanvasRatio(long j, NLEVideoFrameModel nLEVideoFrameModel);

    public static final native boolean NLEVideoFrameModel_old_hasVideoFrameTime(long j, NLEVideoFrameModel nLEVideoFrameModel);

    public static final native void NLEVideoFrameModel_old_setCanvasRatio(long j, NLEVideoFrameModel nLEVideoFrameModel, float f);

    public static final native void NLEVideoFrameModel_old_setVideoFrameTime(long j, NLEVideoFrameModel nLEVideoFrameModel, long j2);

    public static final native boolean NLEVideoFrameModel_removeTrack(long j, NLEVideoFrameModel nLEVideoFrameModel, long j2, NLETrack nLETrack);

    public static final native void NLEVideoFrameModel_setCoverMaterial(long j, NLEVideoFrameModel nLEVideoFrameModel, long j2, NLEStyCanvas nLEStyCanvas);

    public static final native void NLEVideoFrameModel_setSnapshot(long j, NLEVideoFrameModel nLEVideoFrameModel, long j2, NLEResourceNode nLEResourceNode);

    public static final native float ShadowOffset_offsetX_get(long j, ShadowOffset shadowOffset);

    public static final native void ShadowOffset_offsetX_set(long j, ShadowOffset shadowOffset, float f);

    public static final native float ShadowOffset_offsetY_get(long j, ShadowOffset shadowOffset);

    public static final native void ShadowOffset_offsetY_set(long j, ShadowOffset shadowOffset, float f);

    public static final native void delete_ChangeBits(long j);

    public static final native void delete_EffectCamShadowData(long j);

    public static final native void delete_INLEMonitor(long j);

    public static final native void delete_NLEAIMatting(long j);

    public static final native void delete_NLEAlgorithmResourceProtocol(long j);

    public static final native void delete_NLEAudioEffectAdjustParamsInfo(long j);

    public static final native void delete_NLEAutoFillFrame(long j);

    public static final native void delete_NLEBase64ResourceProtocol(long j);

    public static final native void delete_NLEBeautyVimoResourceProtocol(long j);

    public static final native void delete_NLEBranch(long j);

    public static final native void delete_NLEBranchListener(long j);

    public static final native void delete_NLECaptionDuration(long j);

    public static final native void delete_NLECaptionItem(long j);

    public static final native void delete_NLECaptionParam(long j);

    public static final native void delete_NLEChangeListener(long j);

    public static final native void delete_NLECherEffect(long j);

    public static final native void delete_NLEChromaChannel(long j);

    public static final native void delete_NLECommit(long j);

    public static final native void delete_NLECurveActionBeam(long j);

    public static final native void delete_NLECurveSpeedCalculator(long j);

    public static final native void delete_NLEEditor(long j);

    public static final native void delete_NLEEditorListener(long j);

    public static final native void delete_NLEEverPhotoResourceProtocol(long j);

    public static final native void delete_NLEFilter(long j);

    public static final native void delete_NLEFilterName(long j);

    public static final native void delete_NLEInstantMode(long j);

    public static final native void delete_NLEKeyFrameTransientExtrakey(long j);

    public static final native void delete_NLEKeyframeGraphValue(long j);

    public static final native void delete_NLELogger(long j);

    public static final native void delete_NLELoggerFunc(long j);

    public static final native void delete_NLELoggerListener(long j);

    public static final native void delete_NLELokiResourceProtocol(long j);

    public static final native void delete_NLEMVExternalAlgorithmResult(long j);

    public static final native void delete_NLEManifest(long j);

    public static final native void delete_NLEMask(long j);

    public static final native void delete_NLEMatrix(long j);

    public static final native void delete_NLEMeasure(long j);

    public static final native void delete_NLEMediaResourceProtocol(long j);

    public static final native void delete_NLEModel(long j);

    public static final native void delete_NLEMonitor(long j);

    public static final native void delete_NLEMonitorParamBuilder(long j);

    public static final native void delete_NLEMusicResourceProtocol(long j);

    public static final native void delete_NLENewEffectProtocolUtil(long j);

    public static final native void delete_NLENewTextTemplateUtil(long j);

    public static final native void delete_NLENode(long j);

    public static final native void delete_NLENodeGroup(long j);

    public static final native void delete_NLENoiseReduction(long j);

    public static final native void delete_NLEPoint(long j);

    public static final native void delete_NLEPreMvp(long j);

    public static final native void delete_NLEPreprocessResource(long j);

    public static final native void delete_NLERadiusCornerBorderFilter(long j);

    public static final native void delete_NLERefactoredComposerFilter(long j);

    public static final native void delete_NLERefactoredComposerSegment(long j);

    public static final native void delete_NLERefactoredComposerSegmentItem(long j);

    public static final native void delete_NLERenderImageResizeInfo(long j);

    public static final native void delete_NLERenderProxySegment(long j);

    public static final native void delete_NLERenderSetting(long j);

    public static final native void delete_NLEResourceAV(long j);

    public static final native void delete_NLEResourceComposite(long j);

    public static final native void delete_NLEResourceFetchCallback(long j);

    public static final native void delete_NLEResourceGIF(long j);

    public static final native void delete_NLEResourceIdConverter(long j);

    public static final native void delete_NLEResourceIdParser(long j);

    public static final native void delete_NLEResourceNode(long j);

    public static final native void delete_NLEResourceProtocol(long j);

    public static final native void delete_NLEResourceSynchronizer(long j);

    public static final native void delete_NLERichText(long j);

    public static final native void delete_NLERichTextBloom(long j);

    public static final native void delete_NLERichTextDeco(long j);

    public static final native void delete_NLERichTextGradientRender(long j);

    public static final native void delete_NLERichTextShadow(long j);

    public static final native void delete_NLERichTextSolidRender(long j);

    public static final native void delete_NLERichTextStroke(long j);

    public static final native void delete_NLERichTextStyle(long j);

    public static final native void delete_NLERichTextTextureRender(long j);

    public static final native void delete_NLESegment(long j);

    public static final native void delete_NLESegmentAIMatting(long j);

    public static final native void delete_NLESegmentAdjustEnhancementFilter(long j);

    public static final native void delete_NLESegmentAudio(long j);

    public static final native void delete_NLESegmentAudioEffectAdjustFilter(long j);

    public static final native void delete_NLESegmentAudioFadeFilter(long j);

    public static final native void delete_NLESegmentAudioLoudnessBalanceFilter(long j);

    public static final native void delete_NLESegmentAudioMatrixFilter(long j);

    public static final native void delete_NLESegmentAudioSamiFilter(long j);

    public static final native void delete_NLESegmentAudioVolumeFilter(long j);

    public static final native void delete_NLESegmentAutoFillFrame(long j);

    public static final native void delete_NLESegmentBrickEffect(long j);

    public static final native void delete_NLESegmentBrushSticker(long j);

    public static final native void delete_NLESegmentCherEffect(long j);

    public static final native void delete_NLESegmentChromaChannel(long j);

    public static final native void delete_NLESegmentColor(long j);

    public static final native void delete_NLESegmentComposerFilter(long j);

    public static final native void delete_NLESegmentComposite(long j);

    public static final native void delete_NLESegmentEffect(long j);

    public static final native void delete_NLESegmentEffectMusicInfo(long j);

    public static final native void delete_NLESegmentEffectSticker(long j);

    public static final native void delete_NLESegmentEmojiSticker(long j);

    public static final native void delete_NLESegmentFilter(long j);

    public static final native void delete_NLESegmentGIF(long j);

    public static final native void delete_NLESegmentHDRFilter(long j);

    public static final native void delete_NLESegmentHSLFilter(long j);

    public static final native void delete_NLESegmentImage(long j);

    public static final native void delete_NLESegmentImageSticker(long j);

    public static final native void delete_NLESegmentImageVideoAnimation(long j);

    public static final native void delete_NLESegmentInfoSticker(long j);

    public static final native void delete_NLESegmentIntegrationFilter(long j);

    public static final native void delete_NLESegmentLayerSticker(long j);

    public static final native void delete_NLESegmentMV(long j);

    public static final native void delete_NLESegmentMask(long j);

    public static final native void delete_NLESegmentNewTextTemplate(long j);

    public static final native void delete_NLESegmentPreMvp(long j);

    public static final native void delete_NLESegmentSticker(long j);

    public static final native void delete_NLESegmentSubtitleSticker(long j);

    public static final native void delete_NLESegmentTextSticker(long j);

    public static final native void delete_NLESegmentTextTemplate(long j);

    public static final native void delete_NLESegmentTimeEffect(long j);

    public static final native void delete_NLESegmentTransition(long j);

    public static final native void delete_NLESegmentVideo(long j);

    public static final native void delete_NLESegmentVideoAnimation(long j);

    public static final native void delete_NLESegmentVirtual(long j);

    public static final native void delete_NLEShadowCalculator(long j);

    public static final native void delete_NLESize(long j);

    public static final native void delete_NLESizeUtils(long j);

    public static final native void delete_NLEStickerClip(long j);

    public static final native void delete_NLEStringFloatPair(long j);

    public static final native void delete_NLEStringStringPair(long j);

    public static final native void delete_NLEStyBasicAttributes(long j);

    public static final native void delete_NLEStyCanvas(long j);

    public static final native void delete_NLEStyClip(long j);

    public static final native void delete_NLEStyCrop(long j);

    public static final native void delete_NLEStyNewText(long j);

    public static final native void delete_NLEStyRecognizedWord(long j);

    public static final native void delete_NLEStyStickerAnim(long j);

    public static final native void delete_NLEStyText(long j);

    public static final native void delete_NLETextClip(long j);

    public static final native void delete_NLETextEmphasisParam(long j);

    public static final native void delete_NLETextLineParam(long j);

    public static final native void delete_NLETextShape(long j);

    public static final native void delete_NLETextShapeParam(long j);

    public static final native void delete_NLETextTemplateClip(long j);

    public static final native void delete_NLETimeEffect(long j);

    public static final native void delete_NLETimeSpaceNode(long j);

    public static final native void delete_NLETrack(long j);

    public static final native void delete_NLETrackAlgorithm(long j);

    public static final native void delete_NLETrackImageTemplateEffect(long j);

    public static final native void delete_NLETrackMV(long j);

    public static final native void delete_NLETrackSlot(long j);

    public static final native void delete_NLETrackVirtual(long j);

    public static final native void delete_NLEUrlResourceProtocol(long j);

    public static final native void delete_NLEVidResourceProtocol(long j);

    public static final native void delete_NLEVideoAnimation(long j);

    public static final native void delete_NLEVideoEffect(long j);

    public static final native void delete_NLEVideoFrameModel(long j);

    public static final native void delete_ShadowOffset(long j);

    public static final native long new_ChangeBits();

    public static final native long new_EffectCamShadowData();

    public static final native long new_INLEMonitor();

    public static final native long new_NLEAIMatting();

    public static final native long new_NLEAlgorithmResourceProtocol__SWIG_0(ArrayList arrayList, String str);

    public static final native long new_NLEAlgorithmResourceProtocol__SWIG_1(String str);

    public static final native long new_NLEAudioEffectAdjustParamsInfo();

    public static final native long new_NLEAutoFillFrame();

    public static final native long new_NLEBase64ResourceProtocol(String str);

    public static final native long new_NLEBeautyVimoResourceProtocol(String str);

    public static final native long new_NLEBranch();

    public static final native long new_NLEBranchListener();

    public static final native long new_NLECaptionDuration();

    public static final native long new_NLECaptionItem();

    public static final native long new_NLECaptionParam();

    public static final native long new_NLEChangeListener();

    public static final native long new_NLECherEffect();

    public static final native long new_NLEChromaChannel();

    public static final native long new_NLECommit();

    public static final native long new_NLECurveActionBeam();

    public static final native long new_NLECurveSpeedCalculator(ArrayList arrayList);

    public static final native long new_NLEEditor();

    public static final native long new_NLEEditorListener();

    public static final native long new_NLEEverPhotoResourceProtocol(String str, long j, String str2);

    public static final native long new_NLEFilter();

    public static final native long new_NLEFilterName();

    public static final native long new_NLEInstantMode();

    public static final native long new_NLEKeyFrameTransientExtrakey();

    public static final native long new_NLEKeyframeGraphValue();

    public static final native long new_NLELogger();

    public static final native long new_NLELoggerListener();

    public static final native long new_NLELokiResourceProtocol__SWIG_0(String str);

    public static final native long new_NLELokiResourceProtocol__SWIG_1(String str, String str2);

    public static final native long new_NLEMVExternalAlgorithmResult();

    public static final native long new_NLEManifest();

    public static final native long new_NLEMask();

    public static final native long new_NLEMatrix();

    public static final native long new_NLEMeasure();

    public static final native long new_NLEMediaResourceProtocol__SWIG_0(String str);

    public static final native long new_NLEMediaResourceProtocol__SWIG_1(String str, String str2);

    public static final native long new_NLEModel();

    public static final native long new_NLEMonitor();

    public static final native long new_NLEMonitorParamBuilder();

    public static final native long new_NLEMusicResourceProtocol(String str);

    public static final native long new_NLENewEffectProtocolUtil();

    public static final native long new_NLENewTextTemplateUtil();

    public static final native long new_NLENodeGroup();

    public static final native long new_NLENoiseReduction();

    public static final native long new_NLEPoint();

    public static final native long new_NLEPreMvp();

    public static final native long new_NLEPreprocessResource();

    public static final native long new_NLERadiusCornerBorderFilter();

    public static final native long new_NLERefactoredComposerFilter();

    public static final native long new_NLERefactoredComposerSegment();

    public static final native long new_NLERefactoredComposerSegmentItem();

    public static final native long new_NLERenderImageResizeInfo();

    public static final native long new_NLERenderProxySegment();

    public static final native long new_NLERenderSetting();

    public static final native long new_NLEResourceAV();

    public static final native long new_NLEResourceComposite();

    public static final native long new_NLEResourceFetchCallback();

    public static final native long new_NLEResourceGIF();

    public static final native long new_NLEResourceIdParser(String str);

    public static final native long new_NLEResourceNode();

    public static final native long new_NLEResourceSynchronizer();

    public static final native long new_NLERichText();

    public static final native long new_NLERichTextBloom();

    public static final native long new_NLERichTextDeco();

    public static final native long new_NLERichTextGradientRender();

    public static final native long new_NLERichTextShadow();

    public static final native long new_NLERichTextSolidRender();

    public static final native long new_NLERichTextStroke();

    public static final native long new_NLERichTextStyle();

    public static final native long new_NLERichTextTextureRender();

    public static final native long new_NLESegment();

    public static final native long new_NLESegmentAIMatting();

    public static final native long new_NLESegmentAdjustEnhancementFilter();

    public static final native long new_NLESegmentAudio();

    public static final native long new_NLESegmentAudioEffectAdjustFilter();

    public static final native long new_NLESegmentAudioFadeFilter();

    public static final native long new_NLESegmentAudioLoudnessBalanceFilter();

    public static final native long new_NLESegmentAudioMatrixFilter();

    public static final native long new_NLESegmentAudioSamiFilter();

    public static final native long new_NLESegmentAudioVolumeFilter();

    public static final native long new_NLESegmentAutoFillFrame();

    public static final native long new_NLESegmentBrickEffect();

    public static final native long new_NLESegmentBrushSticker();

    public static final native long new_NLESegmentCherEffect();

    public static final native long new_NLESegmentChromaChannel();

    public static final native long new_NLESegmentColor();

    public static final native long new_NLESegmentComposerFilter();

    public static final native long new_NLESegmentComposite();

    public static final native long new_NLESegmentEffect();

    public static final native long new_NLESegmentEffectMusicInfo__SWIG_0();

    public static final native long new_NLESegmentEffectMusicInfo__SWIG_1(String str);

    public static final native long new_NLESegmentEffectSticker();

    public static final native long new_NLESegmentEmojiSticker();

    public static final native long new_NLESegmentFilter();

    public static final native long new_NLESegmentGIF();

    public static final native long new_NLESegmentHDRFilter();

    public static final native long new_NLESegmentHSLFilter();

    public static final native long new_NLESegmentImage();

    public static final native long new_NLESegmentImageSticker();

    public static final native long new_NLESegmentImageVideoAnimation();

    public static final native long new_NLESegmentInfoSticker();

    public static final native long new_NLESegmentIntegrationFilter();

    public static final native long new_NLESegmentLayerSticker();

    public static final native long new_NLESegmentMV();

    public static final native long new_NLESegmentMask();

    public static final native long new_NLESegmentNewTextTemplate();

    public static final native long new_NLESegmentPreMvp();

    public static final native long new_NLESegmentSticker();

    public static final native long new_NLESegmentSubtitleSticker();

    public static final native long new_NLESegmentTextSticker__SWIG_0();

    public static final native long new_NLESegmentTextSticker__SWIG_1(String str);

    public static final native long new_NLESegmentTextTemplate();

    public static final native long new_NLESegmentTimeEffect();

    public static final native long new_NLESegmentTransition();

    public static final native long new_NLESegmentVideo();

    public static final native long new_NLESegmentVideoAnimation();

    public static final native long new_NLESegmentVirtual();

    public static final native long new_NLEShadowCalculator();

    public static final native long new_NLESize(float f, float f2);

    public static final native long new_NLESizeUtils();

    public static final native long new_NLEStickerClip();

    public static final native long new_NLEStringFloatPair();

    public static final native long new_NLEStringStringPair();

    public static final native long new_NLEStyBasicAttributes();

    public static final native long new_NLEStyCanvas();

    public static final native long new_NLEStyClip();

    public static final native long new_NLEStyCrop();

    public static final native long new_NLEStyNewText();

    public static final native long new_NLEStyRecognizedWord();

    public static final native long new_NLEStyStickerAnim();

    public static final native long new_NLEStyText__SWIG_0();

    public static final native long new_NLEStyText__SWIG_1(String str, boolean z);

    public static final native long new_NLEStyText__SWIG_2(String str);

    public static final native long new_NLETextClip();

    public static final native long new_NLETextEmphasisParam();

    public static final native long new_NLETextLineParam();

    public static final native long new_NLETextShape();

    public static final native long new_NLETextShapeParam();

    public static final native long new_NLETextTemplateClip();

    public static final native long new_NLETimeEffect();

    public static final native long new_NLETimeSpaceNode();

    public static final native long new_NLETrack();

    public static final native long new_NLETrackAlgorithm();

    public static final native long new_NLETrackImageTemplateEffect();

    public static final native long new_NLETrackMV();

    public static final native long new_NLETrackSlot();

    public static final native long new_NLETrackVirtual();

    public static final native long new_NLEUrlResourceProtocol(String str);

    public static final native long new_NLEVidResourceProtocol(String str);

    public static final native long new_NLEVideoAnimation();

    public static final native long new_NLEVideoEffect();

    public static final native long new_NLEVideoFrameModel();

    public static final native long new_ShadowOffset();

    public static final native void swig_module_init();

    static {
        swig_module_init();
    }

    public static void SwigDirector_NLEBranchListener_onChanged(NLEBranchListener nLEBranchListener) {
        nLEBranchListener.onChanged();
    }

    public static void SwigDirector_NLEChangeListener_onChanged(NLEChangeListener nLEChangeListener) {
        nLEChangeListener.onChanged();
    }

    public static void SwigDirector_NLEEditorListener_onChanged(NLEEditorListener nLEEditorListener) {
        nLEEditorListener.onChanged();
    }

    public static void SwigDirector_NLEResourceFetchCallback_onError(NLEResourceFetchCallback nLEResourceFetchCallback, int i) {
        nLEResourceFetchCallback.onError(i);
    }

    public static void SwigDirector_NLEResourceFetchCallback_onProgress(NLEResourceFetchCallback nLEResourceFetchCallback, int i) {
        nLEResourceFetchCallback.onProgress(i);
    }

    public static void SwigDirector_NLEResourceFetchCallback_onSuccess(NLEResourceFetchCallback nLEResourceFetchCallback, String str, String str2) {
        nLEResourceFetchCallback.onSuccess(str, str2);
    }

    public static void SwigDirector_NLELoggerListener_onLog(NLELoggerListener nLELoggerListener, int i, String str) {
        nLELoggerListener.onLog(LogLevel.swigToEnum(i), str);
    }

    public static int SwigDirector_NLEResourceSynchronizer_fetch(NLEResourceSynchronizer nLEResourceSynchronizer, String str, long j) {
        NLEResourceFetchCallback nLEResourceFetchCallback;
        if (j == 0) {
            nLEResourceFetchCallback = null;
        } else {
            nLEResourceFetchCallback = new NLEResourceFetchCallback(j, true);
        }
        return nLEResourceSynchronizer.fetch(str, nLEResourceFetchCallback);
    }

    public static int SwigDirector_NLEResourceSynchronizer_push(NLEResourceSynchronizer nLEResourceSynchronizer, String str, long j) {
        NLEResourceFetchCallback nLEResourceFetchCallback;
        if (j == 0) {
            nLEResourceFetchCallback = null;
        } else {
            nLEResourceFetchCallback = new NLEResourceFetchCallback(j, true);
        }
        return nLEResourceSynchronizer.push(str, nLEResourceFetchCallback);
    }

    public static void SwigDirector_INLEMonitor_onEvent(INLEMonitor iNLEMonitor, String str, int i, String str2, long j) {
        iNLEMonitor.onEvent(str, i, str2, j);
    }
}
