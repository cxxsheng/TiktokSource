package com.bytedance.ies.nle.editor_jni;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.HashSet;

/* loaded from: classes19.dex */
public class NLETemplateJNI {
    public static final native void INLEMaterialHandleDelegate_change_ownership(INLEMaterialHandleDelegate iNLEMaterialHandleDelegate, long j, boolean z);

    public static final native void INLEMaterialHandleDelegate_director_connect(INLEMaterialHandleDelegate iNLEMaterialHandleDelegate, long j, boolean z, boolean z2);

    public static final native void INLEMaterialHandleDelegate_resizeImage(long j, INLEMaterialHandleDelegate iNLEMaterialHandleDelegate, String str, String str2, long j2, NLESize nLESize, long j3, NLESize nLESize2, long j4, NLEMaterialHandleCallback nLEMaterialHandleCallback);

    public static final native void INLEMaterialHandleDelegate_resizeVideo(long j, INLEMaterialHandleDelegate iNLEMaterialHandleDelegate, String str, String str2, long j2, NLESize nLESize, long j3, NLESize nLESize2, long j4, long j5, long j6, NLEMaterialHandleCallback nLEMaterialHandleCallback);

    public static final native void INLETemplateMattingServiceCallback_change_ownership(INLETemplateMattingServiceCallback iNLETemplateMattingServiceCallback, long j, boolean z);

    public static final native void INLETemplateMattingServiceCallback_director_connect(INLETemplateMattingServiceCallback iNLETemplateMattingServiceCallback, long j, boolean z, boolean z2);

    public static final native void INLETemplateMattingServiceCallback_onError(long j, INLETemplateMattingServiceCallback iNLETemplateMattingServiceCallback, long j2, NLETrackSlot nLETrackSlot, int i, String str);

    public static final native void INLETemplateMattingServiceCallback_onErrorSwigExplicitINLETemplateMattingServiceCallback(long j, INLETemplateMattingServiceCallback iNLETemplateMattingServiceCallback, long j2, NLETrackSlot nLETrackSlot, int i, String str);

    public static final native void INLETemplateMattingServiceCallback_onProgress(long j, INLETemplateMattingServiceCallback iNLETemplateMattingServiceCallback, float f);

    public static final native void INLETemplateMattingServiceCallback_onProgressSwigExplicitINLETemplateMattingServiceCallback(long j, INLETemplateMattingServiceCallback iNLETemplateMattingServiceCallback, float f);

    public static final native void INLETemplateMattingServiceCallback_onSuccess(long j, INLETemplateMattingServiceCallback iNLETemplateMattingServiceCallback);

    public static final native void INLETemplateMattingServiceCallback_onSuccessSwigExplicitINLETemplateMattingServiceCallback(long j, INLETemplateMattingServiceCallback iNLETemplateMattingServiceCallback);

    public static final native boolean INLETemplateMattingService_cancel(long j, INLETemplateMattingService iNLETemplateMattingService);

    public static final native void INLETemplateMattingService_change_ownership(INLETemplateMattingService iNLETemplateMattingService, long j, boolean z);

    public static final native void INLETemplateMattingService_director_connect(INLETemplateMattingService iNLETemplateMattingService, long j, boolean z, boolean z2);

    public static final native boolean INLETemplateMattingService_start(long j, INLETemplateMattingService iNLETemplateMattingService);

    public static final native void INLETemplatePreHandler_change_ownership(INLETemplatePreHandler iNLETemplatePreHandler, long j, boolean z);

    public static final native void INLETemplatePreHandler_director_connect(INLETemplatePreHandler iNLETemplatePreHandler, long j, boolean z, boolean z2);

    public static final native void INLETemplatePreHandler_preHandle(long j, INLETemplatePreHandler iNLETemplatePreHandler, long j2, NLEModel nLEModel);

    public static final native void INLETemplatePreHandler_preHandleSwigExplicitINLETemplatePreHandler(long j, INLETemplatePreHandler iNLETemplatePreHandler, long j2, NLEModel nLEModel);

    public static final native long NLEAIMappingInfo_SWIGSmartPtrUpcast(long j);

    public static final native void NLEAIMappingInfo_checkFeatureList(long j, NLEAIMappingInfo nLEAIMappingInfo, String str);

    public static final native long NLEAIMappingInfo_clone(long j, NLEAIMappingInfo nLEAIMappingInfo);

    public static final native long NLEAIMappingInfo_dynamicCast(long j, NLENode nLENode);

    public static final native boolean NLEAIMappingInfo_old_getAdaptiveImage(long j, NLEAIMappingInfo nLEAIMappingInfo);

    public static final native boolean NLEAIMappingInfo_old_getAsyncRequest(long j, NLEAIMappingInfo nLEAIMappingInfo);

    public static final native String NLEAIMappingInfo_old_getEffectId(long j, NLEAIMappingInfo nLEAIMappingInfo);

    public static final native ArrayList NLEAIMappingInfo_old_getExtraInputMappings(long j, NLEAIMappingInfo nLEAIMappingInfo);

    public static final native String NLEAIMappingInfo_old_getKeyUUID(long j, NLEAIMappingInfo nLEAIMappingInfo);

    public static final native boolean NLEAIMappingInfo_old_getNeedAIAvatar(long j, NLEAIMappingInfo nLEAIMappingInfo);

    public static final native String NLEAIMappingInfo_old_getParamsPath(long j, NLEAIMappingInfo nLEAIMappingInfo);

    public static final native long NLEAIMappingInfo_old_getTimestamp(long j, NLEAIMappingInfo nLEAIMappingInfo);

    public static final native int NLEAIMappingInfo_old_getType(long j, NLEAIMappingInfo nLEAIMappingInfo);

    public static final native String NLEAIMappingInfo_old_getWorkflowPath(long j, NLEAIMappingInfo nLEAIMappingInfo);

    public static final native boolean NLEAIMappingInfo_old_hasAdaptiveImage(long j, NLEAIMappingInfo nLEAIMappingInfo);

    public static final native boolean NLEAIMappingInfo_old_hasAsyncRequest(long j, NLEAIMappingInfo nLEAIMappingInfo);

    public static final native boolean NLEAIMappingInfo_old_hasEffectId(long j, NLEAIMappingInfo nLEAIMappingInfo);

    public static final native boolean NLEAIMappingInfo_old_hasExtraInputMappings(long j, NLEAIMappingInfo nLEAIMappingInfo);

    public static final native boolean NLEAIMappingInfo_old_hasKeyUUID(long j, NLEAIMappingInfo nLEAIMappingInfo);

    public static final native boolean NLEAIMappingInfo_old_hasNeedAIAvatar(long j, NLEAIMappingInfo nLEAIMappingInfo);

    public static final native boolean NLEAIMappingInfo_old_hasParamsPath(long j, NLEAIMappingInfo nLEAIMappingInfo);

    public static final native boolean NLEAIMappingInfo_old_hasTimestamp(long j, NLEAIMappingInfo nLEAIMappingInfo);

    public static final native boolean NLEAIMappingInfo_old_hasType(long j, NLEAIMappingInfo nLEAIMappingInfo);

    public static final native boolean NLEAIMappingInfo_old_hasWorkflowPath(long j, NLEAIMappingInfo nLEAIMappingInfo);

    public static final native void NLEAIMappingInfo_old_setAdaptiveImage(long j, NLEAIMappingInfo nLEAIMappingInfo, boolean z);

    public static final native void NLEAIMappingInfo_old_setAsyncRequest(long j, NLEAIMappingInfo nLEAIMappingInfo, boolean z);

    public static final native void NLEAIMappingInfo_old_setEffectId(long j, NLEAIMappingInfo nLEAIMappingInfo, String str);

    public static final native void NLEAIMappingInfo_old_setExtraInputMappings(long j, NLEAIMappingInfo nLEAIMappingInfo, ArrayList arrayList);

    public static final native void NLEAIMappingInfo_old_setKeyUUID(long j, NLEAIMappingInfo nLEAIMappingInfo, String str);

    public static final native void NLEAIMappingInfo_old_setNeedAIAvatar(long j, NLEAIMappingInfo nLEAIMappingInfo, boolean z);

    public static final native void NLEAIMappingInfo_old_setParamsPath(long j, NLEAIMappingInfo nLEAIMappingInfo, String str);

    public static final native void NLEAIMappingInfo_old_setTimestamp(long j, NLEAIMappingInfo nLEAIMappingInfo, long j2);

    public static final native void NLEAIMappingInfo_old_setType(long j, NLEAIMappingInfo nLEAIMappingInfo, int i);

    public static final native void NLEAIMappingInfo_old_setWorkflowPath(long j, NLEAIMappingInfo nLEAIMappingInfo, String str);

    public static final native void NLEBaseTemplateZipProgressHandler_change_ownership(NLEBaseTemplateZipProgressHandler nLEBaseTemplateZipProgressHandler, long j, boolean z);

    public static final native void NLEBaseTemplateZipProgressHandler_director_connect(NLEBaseTemplateZipProgressHandler nLEBaseTemplateZipProgressHandler, long j, boolean z, boolean z2);

    public static final native void NLEBaseTemplateZipProgressHandler_invoke(long j, NLEBaseTemplateZipProgressHandler nLEBaseTemplateZipProgressHandler, float f);

    public static final native void NLEBaseTemplateZipProgressHandler_invokeSwigExplicitNLEBaseTemplateZipProgressHandler(long j, NLEBaseTemplateZipProgressHandler nLEBaseTemplateZipProgressHandler, float f);

    public static final native void NLEContextProcessorFunc_change_ownership(NLEContextProcessorFunc nLEContextProcessorFunc, long j, boolean z);

    public static final native String NLEContextProcessorFunc_decrypt(long j, NLEContextProcessorFunc nLEContextProcessorFunc, String str);

    public static final native void NLEContextProcessorFunc_director_connect(NLEContextProcessorFunc nLEContextProcessorFunc, long j, boolean z, boolean z2);

    public static final native String NLEContextProcessorFunc_encrypt(long j, NLEContextProcessorFunc nLEContextProcessorFunc, String str);

    public static final native String NLEContextProcessor_decrypt(long j, NLEContextProcessor nLEContextProcessor, String str);

    public static final native String NLEContextProcessor_encrypt(long j, NLEContextProcessor nLEContextProcessor, String str);

    public static final native long NLEContextProcessor_processor();

    public static final native void NLEContextProcessor_setDelegate(long j, NLEContextProcessor nLEContextProcessor, long j2, NLEContextProcessorFunc nLEContextProcessorFunc);

    public static final native long NLECustomInfo_SWIGSmartPtrUpcast(long j);

    public static final native long NLECustomInfo_clone(long j, NLECustomInfo nLECustomInfo);

    public static final native long NLECustomInfo_dynamicCast(long j, NLENode nLENode);

    public static final native int NLECustomInfo_old_getInfoIndex(long j, NLECustomInfo nLECustomInfo);

    public static final native String NLECustomInfo_old_getInfoTag(long j, NLECustomInfo nLECustomInfo);

    public static final native String NLECustomInfo_old_getRelatedUuid(long j, NLECustomInfo nLECustomInfo);

    public static final native String NLECustomInfo_old_getWidgetName(long j, NLECustomInfo nLECustomInfo);

    public static final native boolean NLECustomInfo_old_hasInfoIndex(long j, NLECustomInfo nLECustomInfo);

    public static final native boolean NLECustomInfo_old_hasInfoTag(long j, NLECustomInfo nLECustomInfo);

    public static final native boolean NLECustomInfo_old_hasRelatedUuid(long j, NLECustomInfo nLECustomInfo);

    public static final native boolean NLECustomInfo_old_hasWidgetName(long j, NLECustomInfo nLECustomInfo);

    public static final native void NLECustomInfo_old_setInfoIndex(long j, NLECustomInfo nLECustomInfo, int i);

    public static final native void NLECustomInfo_old_setInfoTag(long j, NLECustomInfo nLECustomInfo, String str);

    public static final native void NLECustomInfo_old_setRelatedUuid(long j, NLECustomInfo nLECustomInfo, String str);

    public static final native void NLECustomInfo_old_setWidgetName(long j, NLECustomInfo nLECustomInfo, String str);

    public static final native long NLEFTemplateDynamicSlotCutter_cutTemplateWithDynamicSlots(ArrayList arrayList, ArrayList arrayList2, long j, NLETemplateModel nLETemplateModel);

    public static final native ArrayList NLEFTemplateDynamicSlotCutter_fetchRecommendSlotDuratioinsFromLab(String str, int i);

    public static final native ArrayList NLELabRecommendSlotsInfo_getSlotRecommendDurations(long j, NLELabRecommendSlotsInfo nLELabRecommendSlotsInfo);

    public static final native String NLELabRecommendSlotsInfo_labVersion_get(long j, NLELabRecommendSlotsInfo nLELabRecommendSlotsInfo);

    public static final native void NLELabRecommendSlotsInfo_labVersion_set(long j, NLELabRecommendSlotsInfo nLELabRecommendSlotsInfo, String str);

    public static final native void NLELabRecommendSlotsInfo_setSlotRecommendDurations(long j, NLELabRecommendSlotsInfo nLELabRecommendSlotsInfo, ArrayList arrayList);

    public static final native int NLELabRecommendSlotsInfo_slotCount_get(long j, NLELabRecommendSlotsInfo nLELabRecommendSlotsInfo);

    public static final native void NLELabRecommendSlotsInfo_slotCount_set(long j, NLELabRecommendSlotsInfo nLELabRecommendSlotsInfo, int i);

    public static final native long NLEMappingNode_SWIGSmartPtrUpcast(long j);

    public static final native void NLEMappingNode_addAiInfos(long j, NLEMappingNode nLEMappingNode, long j2, NLEAIMappingInfo nLEAIMappingInfo);

    public static final native void NLEMappingNode_addCustomInfo(long j, NLEMappingNode nLEMappingNode, long j2, NLECustomInfo nLECustomInfo);

    public static final native void NLEMappingNode_addTTSInfos(long j, NLEMappingNode nLEMappingNode, long j2, NLETTSMappingInfo nLETTSMappingInfo);

    public static final native void NLEMappingNode_clearAiInfos(long j, NLEMappingNode nLEMappingNode);

    public static final native void NLEMappingNode_clearCustomInfo(long j, NLEMappingNode nLEMappingNode);

    public static final native void NLEMappingNode_clearTTSInfos(long j, NLEMappingNode nLEMappingNode);

    public static final native long NLEMappingNode_clone(long j, NLEMappingNode nLEMappingNode);

    public static final native long NLEMappingNode_dynamicCast(long j, NLENode nLENode);

    public static final native ArrayList NLEMappingNode_getAiInfoss(long j, NLEMappingNode nLEMappingNode);

    public static final native ArrayList NLEMappingNode_getCustomInfos(long j, NLEMappingNode nLEMappingNode);

    public static final native ArrayList NLEMappingNode_getPreprocessVector(long j, NLEMappingNode nLEMappingNode);

    public static final native long NLEMappingNode_getSlotInfo(long j, NLEMappingNode nLEMappingNode);

    public static final native ArrayList NLEMappingNode_getTTSInfoss(long j, NLEMappingNode nLEMappingNode);

    public static final native boolean NLEMappingNode_hasPreprocessVector(long j, NLEMappingNode nLEMappingNode);

    public static final native boolean NLEMappingNode_old_getAdaptiveAIImage(long j, NLEMappingNode nLEMappingNode);

    public static final native boolean NLEMappingNode_old_getAiAsyncRequest(long j, NLEMappingNode nLEMappingNode);

    public static final native String NLEMappingNode_old_getDetectId(long j, NLEMappingNode nLEMappingNode);

    public static final native int NLEMappingNode_old_getDetectType(long j, NLEMappingNode nLEMappingNode);

    public static final native boolean NLEMappingNode_old_getIsExtraSlot(long j, NLEMappingNode nLEMappingNode);

    public static final native String NLEMappingNode_old_getKeyClassName(long j, NLEMappingNode nLEMappingNode);

    public static final native String NLEMappingNode_old_getKeyUUID(long j, NLEMappingNode nLEMappingNode);

    public static final native String NLEMappingNode_old_getPreAIGCI2V(long j, NLEMappingNode nLEMappingNode);

    public static final native String NLEMappingNode_old_getPreAIGCId(long j, NLEMappingNode nLEMappingNode);

    public static final native String NLEMappingNode_old_getPreAIGCParPath(long j, NLEMappingNode nLEMappingNode);

    public static final native String NLEMappingNode_old_getPreAIGCPath(long j, NLEMappingNode nLEMappingNode);

    public static final native String NLEMappingNode_old_getReproductionID(long j, NLEMappingNode nLEMappingNode);

    public static final native int NLEMappingNode_old_getSlotDecodeMode(long j, NLEMappingNode nLEMappingNode);

    public static final native String NLEMappingNode_old_getUrs(long j, NLEMappingNode nLEMappingNode);

    public static final native boolean NLEMappingNode_old_hasAdaptiveAIImage(long j, NLEMappingNode nLEMappingNode);

    public static final native boolean NLEMappingNode_old_hasAiAsyncRequest(long j, NLEMappingNode nLEMappingNode);

    public static final native boolean NLEMappingNode_old_hasDetectId(long j, NLEMappingNode nLEMappingNode);

    public static final native boolean NLEMappingNode_old_hasDetectType(long j, NLEMappingNode nLEMappingNode);

    public static final native boolean NLEMappingNode_old_hasIsExtraSlot(long j, NLEMappingNode nLEMappingNode);

    public static final native boolean NLEMappingNode_old_hasKeyClassName(long j, NLEMappingNode nLEMappingNode);

    public static final native boolean NLEMappingNode_old_hasKeyUUID(long j, NLEMappingNode nLEMappingNode);

    public static final native boolean NLEMappingNode_old_hasPreAIGCI2V(long j, NLEMappingNode nLEMappingNode);

    public static final native boolean NLEMappingNode_old_hasPreAIGCId(long j, NLEMappingNode nLEMappingNode);

    public static final native boolean NLEMappingNode_old_hasPreAIGCParPath(long j, NLEMappingNode nLEMappingNode);

    public static final native boolean NLEMappingNode_old_hasPreAIGCPath(long j, NLEMappingNode nLEMappingNode);

    public static final native boolean NLEMappingNode_old_hasReproductionID(long j, NLEMappingNode nLEMappingNode);

    public static final native boolean NLEMappingNode_old_hasSlotDecodeMode(long j, NLEMappingNode nLEMappingNode);

    public static final native boolean NLEMappingNode_old_hasUrs(long j, NLEMappingNode nLEMappingNode);

    public static final native void NLEMappingNode_old_setAdaptiveAIImage(long j, NLEMappingNode nLEMappingNode, boolean z);

    public static final native void NLEMappingNode_old_setAiAsyncRequest(long j, NLEMappingNode nLEMappingNode, boolean z);

    public static final native void NLEMappingNode_old_setDetectId(long j, NLEMappingNode nLEMappingNode, String str);

    public static final native void NLEMappingNode_old_setDetectType(long j, NLEMappingNode nLEMappingNode, int i);

    public static final native void NLEMappingNode_old_setIsExtraSlot(long j, NLEMappingNode nLEMappingNode, boolean z);

    public static final native void NLEMappingNode_old_setKeyClassName(long j, NLEMappingNode nLEMappingNode, String str);

    public static final native void NLEMappingNode_old_setKeyUUID(long j, NLEMappingNode nLEMappingNode, String str);

    public static final native void NLEMappingNode_old_setPreAIGCI2V(long j, NLEMappingNode nLEMappingNode, String str);

    public static final native void NLEMappingNode_old_setPreAIGCId(long j, NLEMappingNode nLEMappingNode, String str);

    public static final native void NLEMappingNode_old_setPreAIGCParPath(long j, NLEMappingNode nLEMappingNode, String str);

    public static final native void NLEMappingNode_old_setPreAIGCPath(long j, NLEMappingNode nLEMappingNode, String str);

    public static final native void NLEMappingNode_old_setReproductionID(long j, NLEMappingNode nLEMappingNode, String str);

    public static final native void NLEMappingNode_old_setSlotDecodeMode(long j, NLEMappingNode nLEMappingNode, int i);

    public static final native void NLEMappingNode_old_setUrs(long j, NLEMappingNode nLEMappingNode, String str);

    public static final native boolean NLEMappingNode_removeAiInfos(long j, NLEMappingNode nLEMappingNode, long j2, NLEAIMappingInfo nLEAIMappingInfo);

    public static final native boolean NLEMappingNode_removeCustomInfo(long j, NLEMappingNode nLEMappingNode, long j2, NLECustomInfo nLECustomInfo);

    public static final native boolean NLEMappingNode_removeTTSInfos(long j, NLEMappingNode nLEMappingNode, long j2, NLETTSMappingInfo nLETTSMappingInfo);

    public static final native void NLEMappingNode_setPreprocessVector(long j, NLEMappingNode nLEMappingNode, ArrayList arrayList);

    public static final native void NLEMappingNode_setSlotInfo(long j, NLEMappingNode nLEMappingNode, long j2, NLESlotInfo nLESlotInfo);

    public static final native void NLEMaterialHandleCallback_change_ownership(NLEMaterialHandleCallback nLEMaterialHandleCallback, long j, boolean z);

    public static final native void NLEMaterialHandleCallback_director_connect(NLEMaterialHandleCallback nLEMaterialHandleCallback, long j, boolean z, boolean z2);

    public static final native void NLEMaterialHandleCallback_onFailure(long j, NLEMaterialHandleCallback nLEMaterialHandleCallback, int i, String str);

    public static final native void NLEMaterialHandleCallback_onProgress(long j, NLEMaterialHandleCallback nLEMaterialHandleCallback, float f);

    public static final native void NLEMaterialHandleCallback_onSuccess(long j, NLEMaterialHandleCallback nLEMaterialHandleCallback, String str, long j2, NLESize nLESize);

    public static final native int NLEMutableDecoder_decodeMutableItems(long j, NLEMutableDecoder nLEMutableDecoder, long j2, NLETemplateModel nLETemplateModel, String str);

    public static final native String NLEMutableEncoder_encodeMutableItems(long j, NLEMutableEncoder nLEMutableEncoder, long j2, NLETemplateModel nLETemplateModel);

    public static final native boolean NLESingleSlotMattingTask_cancel(long j, NLESingleSlotMattingTask nLESingleSlotMattingTask);

    public static final native boolean NLESingleSlotMattingTask_start(long j, NLESingleSlotMattingTask nLESingleSlotMattingTask);

    public static final native long NLESlotInfo_SWIGSmartPtrUpcast(long j);

    public static final native long NLESlotInfo_clone(long j, NLESlotInfo nLESlotInfo);

    public static final native long NLESlotInfo_dynamicCast(long j, NLENode nLENode);

    public static final native int NLESlotInfo_old_getHint(long j, NLESlotInfo nLESlotInfo);

    public static final native int NLESlotInfo_old_getType(long j, NLESlotInfo nLESlotInfo);

    public static final native boolean NLESlotInfo_old_hasHint(long j, NLESlotInfo nLESlotInfo);

    public static final native boolean NLESlotInfo_old_hasType(long j, NLESlotInfo nLESlotInfo);

    public static final native void NLESlotInfo_old_setHint(long j, NLESlotInfo nLESlotInfo, int i);

    public static final native void NLESlotInfo_old_setType(long j, NLESlotInfo nLESlotInfo, int i);

    public static final native long NLETTSMappingInfo_SWIGSmartPtrUpcast(long j);

    public static final native long NLETTSMappingInfo_clone(long j, NLETTSMappingInfo nLETTSMappingInfo);

    public static final native long NLETTSMappingInfo_dynamicCast(long j, NLENode nLENode);

    public static final native String NLETTSMappingInfo_old_getAudioKeyUUID(long j, NLETTSMappingInfo nLETTSMappingInfo);

    public static final native String NLETTSMappingInfo_old_getAudioSpeakerID(long j, NLETTSMappingInfo nLETTSMappingInfo);

    public static final native float NLETTSMappingInfo_old_getAudioSpeed(long j, NLETTSMappingInfo nLETTSMappingInfo);

    public static final native String NLETTSMappingInfo_old_getKeyUUID(long j, NLETTSMappingInfo nLETTSMappingInfo);

    public static final native boolean NLETTSMappingInfo_old_hasAudioKeyUUID(long j, NLETTSMappingInfo nLETTSMappingInfo);

    public static final native boolean NLETTSMappingInfo_old_hasAudioSpeakerID(long j, NLETTSMappingInfo nLETTSMappingInfo);

    public static final native boolean NLETTSMappingInfo_old_hasAudioSpeed(long j, NLETTSMappingInfo nLETTSMappingInfo);

    public static final native boolean NLETTSMappingInfo_old_hasKeyUUID(long j, NLETTSMappingInfo nLETTSMappingInfo);

    public static final native void NLETTSMappingInfo_old_setAudioKeyUUID(long j, NLETTSMappingInfo nLETTSMappingInfo, String str);

    public static final native void NLETTSMappingInfo_old_setAudioSpeakerID(long j, NLETTSMappingInfo nLETTSMappingInfo, String str);

    public static final native void NLETTSMappingInfo_old_setAudioSpeed(long j, NLETTSMappingInfo nLETTSMappingInfo, float f);

    public static final native void NLETTSMappingInfo_old_setKeyUUID(long j, NLETTSMappingInfo nLETTSMappingInfo, String str);

    public static final native void NLETemplateConvertCallback_change_ownership(NLETemplateConvertCallback nLETemplateConvertCallback, long j, boolean z);

    public static final native void NLETemplateConvertCallback_director_connect(NLETemplateConvertCallback nLETemplateConvertCallback, long j, boolean z, boolean z2);

    public static final native void NLETemplateConvertCallback_onFailure(long j, NLETemplateConvertCallback nLETemplateConvertCallback, int i, String str);

    public static final native void NLETemplateConvertCallback_onProgress(long j, NLETemplateConvertCallback nLETemplateConvertCallback, float f);

    public static final native void NLETemplateConvertCallback_onSuccess(long j, NLETemplateConvertCallback nLETemplateConvertCallback, String str);

    public static final native boolean NLETemplateConverter_checkUnSupportFeature(long j, NLEModel nLEModel);

    public static final native long NLETemplateConverter_normalizeDraft(long j, NLEModel nLEModel, long j2, INLETemplatePreHandler iNLETemplatePreHandler);

    public static final native void NLETemplateConverter_setMaterialDelegate(long j, NLETemplateConverter nLETemplateConverter, long j2, INLEMaterialHandleDelegate iNLEMaterialHandleDelegate);

    public static final native void NLETemplateConverter_setPreHandler(long j, NLETemplateConverter nLETemplateConverter, long j2, INLETemplatePreHandler iNLETemplatePreHandler);

    public static final native void NLETemplateConverter_setUnMutableVideoSlot(long j, NLETemplateConverter nLETemplateConverter, ArrayList arrayList);

    public static final native String NLETemplateConverter_storeToZipFromDraft__SWIG_0(long j, NLETemplateConverter nLETemplateConverter, String str);

    public static final native void NLETemplateConverter_storeToZipFromDraft__SWIG_1(long j, NLETemplateConverter nLETemplateConverter, String str, long j2, NLETemplateConvertCallback nLETemplateConvertCallback);

    public static final native long NLETemplateEditor_SWIGUpcast(long j);

    public static final native long NLETemplateMattingService_SWIGSmartPtrUpcast(long j);

    public static final native boolean NLETemplateMattingService_cancel(long j, NLETemplateMattingService nLETemplateMattingService);

    public static final native long NLETemplateMattingService_createSingleMattingTask__SWIG_0(long j, NLETrackSlot nLETrackSlot, long j2, NLEModel nLEModel, String str, long j3, INLETemplateMattingServiceCallback iNLETemplateMattingServiceCallback, String str2);

    public static final native long NLETemplateMattingService_createSingleMattingTask__SWIG_1(long j, NLETrackSlot nLETrackSlot, long j2, NLEModel nLEModel, String str, long j3, INLETemplateMattingServiceCallback iNLETemplateMattingServiceCallback);

    public static final native String NLETemplateMattingService_getMattingWorkSpace__SWIG_0(String str, String str2, String str3, String str4);

    public static final native String NLETemplateMattingService_getMattingWorkSpace__SWIG_1(String str, String str2, String str3);

    public static final native String NLETemplateMattingService_getMattingWorkSpace__SWIG_2(String str, String str2);

    public static final native boolean NLETemplateMattingService_start(long j, NLETemplateMattingService nLETemplateMattingService);

    public static final native String NLETemplateModel_NLE_TEMPLATE_JSON_FILENAME();

    public static final native long NLETemplateModel_SWIGSmartPtrUpcast(long j);

    public static final native ArrayList NLETemplateModel_allMutableItemUUIDs(long j, NLETemplateModel nLETemplateModel);

    public static final native boolean NLETemplateModel_canSupportFeatureBits(ArrayList arrayList);

    public static final native long NLETemplateModel_clone(long j, NLETemplateModel nLETemplateModel);

    public static final native String NLETemplateModel_compressTemplateJson(String str);

    public static final native long NLETemplateModel_convertNLEMappingNode(long j, NLETemplateModel nLETemplateModel, long j2, NLENode nLENode);

    public static final native long NLETemplateModel_createFromDraft(long j, NLEModel nLEModel);

    public static final native String NLETemplateModel_createLocalRelativePath(long j, NLEResourceNode nLEResourceNode);

    public static final native long NLETemplateModel_dynamicCast(long j, NLENode nLENode);

    public static final native ArrayList NLETemplateModel_getAllMutableItems(long j, NLETemplateModel nLETemplateModel);

    public static final native ArrayList NLETemplateModel_getAllMutableTextClipsFromSlot(long j, NLETemplateModel nLETemplateModel, long j2, NLETrackSlot nLETrackSlot);

    public static final native long NLETemplateModel_getExtraMutableItemParent(long j, NLETemplateModel nLETemplateModel, long j2, NLEMappingNode nLEMappingNode);

    public static final native ArrayList NLETemplateModel_getFeatureBits(long j, NLETemplateModel nLETemplateModel);

    public static final native ArrayList NLETemplateModel_getFeatureBitsFromFeatureList(String str);

    public static final native int NLETemplateModel_getFeatureIndex(String str);

    public static final native ArrayList NLETemplateModel_getFeatures(long j, NLETemplateModel nLETemplateModel);

    public static final native void NLETemplateModel_getFeaturesAndBits(long j, NLETemplateModel nLETemplateModel, ArrayList arrayList, ArrayList arrayList2);

    public static final native ArrayList NLETemplateModel_getMutableAssetItems(long j, NLETemplateModel nLETemplateModel);

    public static final native long NLETemplateModel_getMutableItemWithSlot(long j, NLETemplateModel nLETemplateModel, long j2, NLETrackSlot nLETrackSlot);

    public static final native ArrayList NLETemplateModel_getMutableTextItems(long j, NLETemplateModel nLETemplateModel);

    public static final native String NLETemplateModel_getReproductionID(long j, NLETemplateModel nLETemplateModel, long j2, NLETrackSlot nLETrackSlot);

    public static final native long NLETemplateModel_getSlotWithMutableItem(long j, NLEModel nLEModel, long j2, NLEMappingNode nLEMappingNode);

    public static final native ArrayList NLETemplateModel_getSupportFeatureBits__SWIG_0(HashSet hashSet);

    public static final native ArrayList NLETemplateModel_getSupportFeatureBits__SWIG_1();

    public static final native String NLETemplateModel_getSupportFeatureList();

    public static final native long NLETemplateModel_getTemplateCanvasSize(long j, NLETemplateModel nLETemplateModel);

    public static final native long NLETemplateModel_getTemplateInfo(long j, NLETemplateModel nLETemplateModel);

    public static final native boolean NLETemplateModel_isSlotAndMutableItemMatched(long j, NLETrackSlot nLETrackSlot, long j2, NLEMappingNode nLEMappingNode);

    public static final native long NLETemplateModel_restore(String str);

    public static final native long NLETemplateModel_restoreFromPath(String str);

    public static final native long NLETemplateModel_saveToDraft(long j, NLETemplateModel nLETemplateModel);

    public static final native void NLETemplateModel_setTemplateInfo(long j, NLETemplateModel nLETemplateModel, long j2, TemplateInfo templateInfo);

    public static final native String NLETemplateModel_store(long j, NLETemplateModel nLETemplateModel);

    public static final native String NLETemplateModel_storeToZip__SWIG_0(long j, NLETemplateModel nLETemplateModel, String str, String str2, long j2, NLEBaseTemplateZipProgressHandler nLEBaseTemplateZipProgressHandler);

    public static final native String NLETemplateModel_storeToZip__SWIG_1(long j, NLETemplateModel nLETemplateModel, String str, String str2, String str3, long j2, NLEBaseTemplateZipProgressHandler nLEBaseTemplateZipProgressHandler);

    public static final native String NLETemplateModel_templateJsonDecompress(String str);

    public static final native void NLETemplateModel_updateResourcePath(long j, NLETemplateModel nLETemplateModel, String str, String str2);

    public static final native boolean NLETemplateMusicBeatsService_containAlgorithmApi(long j, NLETemplateMusicBeatsService nLETemplateMusicBeatsService);

    public static final native int NLETemplateMusicBeatsService_genRandomSolve(long j, NLETemplateMusicBeatsService nLETemplateMusicBeatsService);

    public static final native String NLETemplateMusicBeatsService_generateAlgorithmPathsIfNeeded(long j, NLETemplateMusicBeatsService nLETemplateMusicBeatsService, String str, String str2, long j2, long j3);

    public static final native long NLETemplateMusicBeatsService_getAllVideoRangeData(long j, NLETemplateMusicBeatsService nLETemplateMusicBeatsService);

    public static final native int NLETemplateMusicBeatsService_initSmartAlgorithm(long j, NLETemplateMusicBeatsService nLETemplateMusicBeatsService, long j2, long j3, long j4);

    public static final native void NLETemplateMusicBeatsService_setDataSource(long j, NLETemplateMusicBeatsService nLETemplateMusicBeatsService, long j2, NLEModel nLEModel);

    public static final native long TemplateConfig_SWIGSmartPtrUpcast(long j);

    public static final native long TemplateConfig_clone(long j, TemplateConfig templateConfig);

    public static final native long TemplateConfig_dynamicCast(long j, NLENode nLENode);

    public static final native String TemplateConfig_old_getCanvasRatio(long j, TemplateConfig templateConfig);

    public static final native boolean TemplateConfig_old_hasCanvasRatio(long j, TemplateConfig templateConfig);

    public static final native void TemplateConfig_old_setCanvasRatio(long j, TemplateConfig templateConfig, String str);

    public static final native long TemplateInfo_SWIGSmartPtrUpcast(long j);

    public static final native void TemplateInfo_addMutableItems(long j, TemplateInfo templateInfo, long j2, NLEMappingNode nLEMappingNode);

    public static final native void TemplateInfo_clearMutableItems(long j, TemplateInfo templateInfo);

    public static final native long TemplateInfo_clone(long j, TemplateInfo templateInfo);

    public static final native long TemplateInfo_dynamicCast(long j, NLENode nLENode);

    public static final native long TemplateInfo_getConfig(long j, TemplateInfo templateInfo);

    public static final native long TemplateInfo_getCoverModel(long j, TemplateInfo templateInfo);

    public static final native long TemplateInfo_getCoverRes(long j, TemplateInfo templateInfo);

    public static final native boolean TemplateInfo_getDynamicTemplate(long j, TemplateInfo templateInfo);

    public static final native ArrayList TemplateInfo_getMutableItemss(long j, TemplateInfo templateInfo);

    public static final native boolean TemplateInfo_hasDynamicTemplate(long j, TemplateInfo templateInfo);

    public static final native String TemplateInfo_old_getCompressJSON(long j, TemplateInfo templateInfo);

    public static final native String TemplateInfo_old_getDesc(long j, TemplateInfo templateInfo);

    public static final native boolean TemplateInfo_old_getDynamicElement(long j, TemplateInfo templateInfo);

    public static final native boolean TemplateInfo_old_getEditable(long j, TemplateInfo templateInfo);

    public static final native boolean TemplateInfo_old_getNewEffectSegmentKeyframe(long j, TemplateInfo templateInfo);

    public static final native boolean TemplateInfo_old_getNewTextTemplateKeyFrame(long j, TemplateInfo templateInfo);

    public static final native BigInteger TemplateInfo_old_getOriginalJSONSize(long j, TemplateInfo templateInfo);

    public static final native String TemplateInfo_old_getParentTemplateId(long j, TemplateInfo templateInfo);

    public static final native String TemplateInfo_old_getPlatform(long j, TemplateInfo templateInfo);

    public static final native String TemplateInfo_old_getTag(long j, TemplateInfo templateInfo);

    public static final native String TemplateInfo_old_getTemplateId(long j, TemplateInfo templateInfo);

    public static final native String TemplateInfo_old_getTitle(long j, TemplateInfo templateInfo);

    public static final native boolean TemplateInfo_old_getVariableRatio(long j, TemplateInfo templateInfo);

    public static final native boolean TemplateInfo_old_hasCompressJSON(long j, TemplateInfo templateInfo);

    public static final native boolean TemplateInfo_old_hasDesc(long j, TemplateInfo templateInfo);

    public static final native boolean TemplateInfo_old_hasDynamicElement(long j, TemplateInfo templateInfo);

    public static final native boolean TemplateInfo_old_hasEditable(long j, TemplateInfo templateInfo);

    public static final native boolean TemplateInfo_old_hasNewEffectSegmentKeyframe(long j, TemplateInfo templateInfo);

    public static final native boolean TemplateInfo_old_hasNewTextTemplateKeyFrame(long j, TemplateInfo templateInfo);

    public static final native boolean TemplateInfo_old_hasOriginalJSONSize(long j, TemplateInfo templateInfo);

    public static final native boolean TemplateInfo_old_hasParentTemplateId(long j, TemplateInfo templateInfo);

    public static final native boolean TemplateInfo_old_hasPlatform(long j, TemplateInfo templateInfo);

    public static final native boolean TemplateInfo_old_hasTag(long j, TemplateInfo templateInfo);

    public static final native boolean TemplateInfo_old_hasTemplateId(long j, TemplateInfo templateInfo);

    public static final native boolean TemplateInfo_old_hasTitle(long j, TemplateInfo templateInfo);

    public static final native boolean TemplateInfo_old_hasVariableRatio(long j, TemplateInfo templateInfo);

    public static final native void TemplateInfo_old_setCompressJSON(long j, TemplateInfo templateInfo, String str);

    public static final native void TemplateInfo_old_setDesc(long j, TemplateInfo templateInfo, String str);

    public static final native void TemplateInfo_old_setDynamicElement(long j, TemplateInfo templateInfo, boolean z);

    public static final native void TemplateInfo_old_setEditable(long j, TemplateInfo templateInfo, boolean z);

    public static final native void TemplateInfo_old_setNewEffectSegmentKeyframe(long j, TemplateInfo templateInfo, boolean z);

    public static final native void TemplateInfo_old_setNewTextTemplateKeyFrame(long j, TemplateInfo templateInfo, boolean z);

    public static final native void TemplateInfo_old_setOriginalJSONSize(long j, TemplateInfo templateInfo, BigInteger bigInteger);

    public static final native void TemplateInfo_old_setParentTemplateId(long j, TemplateInfo templateInfo, String str);

    public static final native void TemplateInfo_old_setPlatform(long j, TemplateInfo templateInfo, String str);

    public static final native void TemplateInfo_old_setTag(long j, TemplateInfo templateInfo, String str);

    public static final native void TemplateInfo_old_setTemplateId(long j, TemplateInfo templateInfo, String str);

    public static final native void TemplateInfo_old_setTitle(long j, TemplateInfo templateInfo, String str);

    public static final native void TemplateInfo_old_setVariableRatio(long j, TemplateInfo templateInfo, boolean z);

    public static final native boolean TemplateInfo_removeMutableItems(long j, TemplateInfo templateInfo, long j2, NLEMappingNode nLEMappingNode);

    public static final native long TemplateInfo_restore(String str);

    public static final native void TemplateInfo_setConfig(long j, TemplateInfo templateInfo, long j2, TemplateConfig templateConfig);

    public static final native void TemplateInfo_setCoverModel(long j, TemplateInfo templateInfo, long j2, NLEVideoFrameModel nLEVideoFrameModel);

    public static final native void TemplateInfo_setCoverRes(long j, TemplateInfo templateInfo, long j2, NLEResourceNode nLEResourceNode);

    public static final native void TemplateInfo_setDynamicTemplate(long j, TemplateInfo templateInfo, boolean z);

    public static final native String TemplateInfo_store(long j, TemplateInfo templateInfo);

    public static final native void delete_INLEMaterialHandleDelegate(long j);

    public static final native void delete_INLETemplateMattingService(long j);

    public static final native void delete_INLETemplateMattingServiceCallback(long j);

    public static final native void delete_INLETemplatePreHandler(long j);

    public static final native void delete_NLEAIMappingInfo(long j);

    public static final native void delete_NLEBaseTemplateZipProgressHandler(long j);

    public static final native void delete_NLEContextProcessor(long j);

    public static final native void delete_NLEContextProcessorFunc(long j);

    public static final native void delete_NLECustomInfo(long j);

    public static final native void delete_NLEFTemplateDynamicSlotCutter(long j);

    public static final native void delete_NLELabRecommendSlotsInfo(long j);

    public static final native void delete_NLEMappingNode(long j);

    public static final native void delete_NLEMaterialHandleCallback(long j);

    public static final native void delete_NLEMutableDecoder(long j);

    public static final native void delete_NLEMutableEncoder(long j);

    public static final native void delete_NLESingleSlotMattingTask(long j);

    public static final native void delete_NLESlotInfo(long j);

    public static final native void delete_NLETTSMappingInfo(long j);

    public static final native void delete_NLETemplateConvertCallback(long j);

    public static final native void delete_NLETemplateConverter(long j);

    public static final native void delete_NLETemplateEditor(long j);

    public static final native void delete_NLETemplateMattingService(long j);

    public static final native void delete_NLETemplateModel(long j);

    public static final native void delete_NLETemplateMusicBeatsService(long j);

    public static final native void delete_TemplateConfig(long j);

    public static final native void delete_TemplateInfo(long j);

    public static final native long new_INLEMaterialHandleDelegate();

    public static final native long new_INLETemplateMattingService();

    public static final native long new_INLETemplateMattingServiceCallback();

    public static final native long new_INLETemplatePreHandler();

    public static final native long new_NLEAIMappingInfo();

    public static final native long new_NLEBaseTemplateZipProgressHandler();

    public static final native long new_NLEContextProcessor();

    public static final native long new_NLEContextProcessorFunc();

    public static final native long new_NLECustomInfo();

    public static final native long new_NLEFTemplateDynamicSlotCutter();

    public static final native long new_NLELabRecommendSlotsInfo();

    public static final native long new_NLEMappingNode();

    public static final native long new_NLEMaterialHandleCallback();

    public static final native long new_NLEMutableDecoder();

    public static final native long new_NLEMutableEncoder();

    public static final native long new_NLESingleSlotMattingTask__SWIG_0(long j, NLETrackSlot nLETrackSlot, long j2, NLEModel nLEModel, String str, long j3, INLETemplateMattingServiceCallback iNLETemplateMattingServiceCallback, String str2);

    public static final native long new_NLESingleSlotMattingTask__SWIG_1(long j, NLETrackSlot nLETrackSlot, long j2, NLEModel nLEModel, String str, long j3, INLETemplateMattingServiceCallback iNLETemplateMattingServiceCallback);

    public static final native long new_NLESlotInfo();

    public static final native long new_NLETTSMappingInfo();

    public static final native long new_NLETemplateConvertCallback();

    public static final native long new_NLETemplateConverter(long j, NLEModel nLEModel, String str, String str2);

    public static final native long new_NLETemplateEditor();

    public static final native long new_NLETemplateMattingService(long j, NLETemplateModel nLETemplateModel, String str, String str2, long j2, INLETemplateMattingServiceCallback iNLETemplateMattingServiceCallback);

    public static final native long new_NLETemplateModel();

    public static final native long new_NLETemplateMusicBeatsService();

    public static final native long new_TemplateConfig();

    public static final native long new_TemplateInfo();

    public static final native void swig_module_init();

    static {
        swig_module_init();
    }

    public static void SwigDirector_INLETemplateMattingServiceCallback_onSuccess(INLETemplateMattingServiceCallback iNLETemplateMattingServiceCallback) {
        iNLETemplateMattingServiceCallback.onSuccess();
    }

    public static boolean SwigDirector_INLETemplateMattingService_cancel(INLETemplateMattingService iNLETemplateMattingService) {
        return iNLETemplateMattingService.LIZ();
    }

    public static boolean SwigDirector_INLETemplateMattingService_start(INLETemplateMattingService iNLETemplateMattingService) {
        return iNLETemplateMattingService.LIZJ();
    }

    public static void SwigDirector_INLETemplateMattingServiceCallback_onProgress(INLETemplateMattingServiceCallback iNLETemplateMattingServiceCallback, float f) {
        iNLETemplateMattingServiceCallback.onProgress(f);
    }

    public static void SwigDirector_NLEBaseTemplateZipProgressHandler_invoke(NLEBaseTemplateZipProgressHandler nLEBaseTemplateZipProgressHandler, float f) {
        nLEBaseTemplateZipProgressHandler.invoke(f);
    }

    public static void SwigDirector_NLEMaterialHandleCallback_onProgress(NLEMaterialHandleCallback nLEMaterialHandleCallback, float f) {
        nLEMaterialHandleCallback.LIZJ(f);
    }

    public static void SwigDirector_NLETemplateConvertCallback_onProgress(NLETemplateConvertCallback nLETemplateConvertCallback, float f) {
        nLETemplateConvertCallback.LIZIZ(f);
    }

    public static void SwigDirector_NLETemplateConvertCallback_onSuccess(NLETemplateConvertCallback nLETemplateConvertCallback, String str) {
        nLETemplateConvertCallback.LIZJ(str);
    }

    public static String SwigDirector_NLEContextProcessorFunc_decrypt(NLEContextProcessorFunc nLEContextProcessorFunc, String str) {
        return nLEContextProcessorFunc.LIZ(str);
    }

    public static String SwigDirector_NLEContextProcessorFunc_encrypt(NLEContextProcessorFunc nLEContextProcessorFunc, String str) {
        return nLEContextProcessorFunc.LIZIZ(str);
    }

    public static void SwigDirector_INLETemplatePreHandler_preHandle(INLETemplatePreHandler iNLETemplatePreHandler, long j) {
        NLEModel nLEModel;
        if (j == 0) {
            nLEModel = null;
        } else {
            nLEModel = new NLEModel(j, true);
        }
        iNLETemplatePreHandler.LIZ(nLEModel);
    }

    public static void SwigDirector_NLEMaterialHandleCallback_onFailure(NLEMaterialHandleCallback nLEMaterialHandleCallback, int i, String str) {
        nLEMaterialHandleCallback.LIZIZ(i, str);
    }

    public static void SwigDirector_NLETemplateConvertCallback_onFailure(NLETemplateConvertCallback nLETemplateConvertCallback, int i, String str) {
        nLETemplateConvertCallback.LIZ(i, str);
    }

    public static void SwigDirector_NLEMaterialHandleCallback_onSuccess(NLEMaterialHandleCallback nLEMaterialHandleCallback, String str, long j) {
        NLESize nLESize;
        if (j == 0) {
            nLESize = null;
        } else {
            nLESize = new NLESize(j, true);
        }
        nLEMaterialHandleCallback.LIZLLL(str, nLESize);
    }

    public static void SwigDirector_INLETemplateMattingServiceCallback_onError(INLETemplateMattingServiceCallback iNLETemplateMattingServiceCallback, long j, int i, String str) {
        NLETrackSlot nLETrackSlot;
        if (j == 0) {
            nLETrackSlot = null;
        } else {
            nLETrackSlot = new NLETrackSlot(j, true);
        }
        iNLETemplateMattingServiceCallback.onError(nLETrackSlot, i, str);
    }

    public static void SwigDirector_INLEMaterialHandleDelegate_resizeImage(INLEMaterialHandleDelegate iNLEMaterialHandleDelegate, String str, String str2, long j, long j2, long j3) {
        NLESize nLESize;
        NLESize nLESize2;
        NLEMaterialHandleCallback nLEMaterialHandleCallback = null;
        if (j == 0) {
            nLESize = null;
        } else {
            nLESize = new NLESize(j, true);
        }
        if (j2 == 0) {
            nLESize2 = null;
        } else {
            nLESize2 = new NLESize(j2, true);
        }
        if (j3 != 0) {
            nLEMaterialHandleCallback = new NLEMaterialHandleCallback(j3, true);
        }
        iNLEMaterialHandleDelegate.LIZ(str, str2, nLESize, nLESize2, nLEMaterialHandleCallback);
    }

    public static void SwigDirector_INLEMaterialHandleDelegate_resizeVideo(INLEMaterialHandleDelegate iNLEMaterialHandleDelegate, String str, String str2, long j, long j2, long j3, long j4, long j5) {
        NLESize nLESize;
        NLESize nLESize2;
        NLEMaterialHandleCallback nLEMaterialHandleCallback = null;
        if (j == 0) {
            nLESize = null;
        } else {
            nLESize = new NLESize(j, true);
        }
        if (j2 == 0) {
            nLESize2 = null;
        } else {
            nLESize2 = new NLESize(j2, true);
        }
        if (j5 != 0) {
            nLEMaterialHandleCallback = new NLEMaterialHandleCallback(j5, true);
        }
        iNLEMaterialHandleDelegate.LIZIZ(str, str2, nLESize, nLESize2, j3, j4, nLEMaterialHandleCallback);
    }
}
