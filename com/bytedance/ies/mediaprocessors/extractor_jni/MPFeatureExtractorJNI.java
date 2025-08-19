package com.bytedance.ies.mediaprocessors.extractor_jni;

import com.bytedance.ies.mediaprocessors.delegates_jni.INetworkDelegate;
import com.bytedance.ies.mediaprocessors.delegates_jni.IThreadDelegate;
import com.bytedance.ies.mediaprocessors.delegates_jni.MapVoidFunc;
import com.bytedance.ies.mediaprocessors.extractor_jni.MultiResult;
import com.bytedance.ies.mediaprocessors.extractor_jni.StringFloatMap;
import com.bytedance.ies.mediaprocessors.extractor_jni.StringLongMap;
import com.bytedance.ies.mediaprocessors.extractor_jni.StringStringMap;
import java.math.BigInteger;

/* loaded from: classes50.dex */
public class MPFeatureExtractorJNI {
    public static final native String AlgorithmTypeC300_get();

    public static final native String AlgorithmTypeClip128_get();

    public static final native String AlgorithmTypeRelation_get();

    public static final native String AppConfig_accessKey_get(long j, AppConfig appConfig);

    public static final native void AppConfig_accessKey_set(long j, AppConfig appConfig, String str);

    public static final native String AppConfig_appID_get(long j, AppConfig appConfig);

    public static final native void AppConfig_appID_set(long j, AppConfig appConfig, String str);

    public static final native String AppConfig_appVersion_get(long j, AppConfig appConfig);

    public static final native void AppConfig_appVersion_set(long j, AppConfig appConfig, String str);

    public static final native String AppConfig_bachApplicationName_get(long j, AppConfig appConfig);

    public static final native void AppConfig_bachApplicationName_set(long j, AppConfig appConfig, String str);

    public static final native String AppConfig_cacheDir_get(long j, AppConfig appConfig);

    public static final native void AppConfig_cacheDir_set(long j, AppConfig appConfig, String str);

    public static final native long AppConfig_davinciHeaderFeild_get(long j, AppConfig appConfig);

    public static final native void AppConfig_davinciHeaderFeild_set(long j, AppConfig appConfig, long j2, MapVoidFunc mapVoidFunc);

    public static final native String AppConfig_deviceId_get(long j, AppConfig appConfig);

    public static final native void AppConfig_deviceId_set(long j, AppConfig appConfig, String str);

    public static final native String AppConfig_deviceType_get(long j, AppConfig appConfig);

    public static final native void AppConfig_deviceType_set(long j, AppConfig appConfig, String str);

    public static final native String AppConfig_host_get(long j, AppConfig appConfig);

    public static final native void AppConfig_host_set(long j, AppConfig appConfig, String str);

    public static final native long AppConfig_networkDelegate_get(long j, AppConfig appConfig);

    public static final native void AppConfig_networkDelegate_set(long j, AppConfig appConfig, long j2, INetworkDelegate iNetworkDelegate);

    public static final native String AppConfig_platformSdkVersion_get(long j, AppConfig appConfig);

    public static final native void AppConfig_platformSdkVersion_set(long j, AppConfig appConfig, String str);

    public static final native String AppConfig_platform_get(long j, AppConfig appConfig);

    public static final native void AppConfig_platform_set(long j, AppConfig appConfig, String str);

    public static final native String AppConfig_sdkVersion_get(long j, AppConfig appConfig);

    public static final native void AppConfig_sdkVersion_set(long j, AppConfig appConfig, String str);

    public static final native String AppConfig_status_get(long j, AppConfig appConfig);

    public static final native void AppConfig_status_set(long j, AppConfig appConfig, String str);

    public static final native long AppConfig_threadDelegate_get(long j, AppConfig appConfig);

    public static final native void AppConfig_threadDelegate_set(long j, AppConfig appConfig, long j2, IThreadDelegate iThreadDelegate);

    public static final native void BachAlgorithmInput_change_ownership(BachAlgorithmInput bachAlgorithmInput, long j, boolean z);

    public static final native void BachAlgorithmInput_director_connect(BachAlgorithmInput bachAlgorithmInput, long j, boolean z, boolean z2);

    public static final native int BachAlgorithmInput_type(long j, BachAlgorithmInput bachAlgorithmInput);

    public static final native String BachFeatureData_featureData_get(long j, BachFeatureData bachFeatureData);

    public static final native void BachFeatureData_featureData_set(long j, BachFeatureData bachFeatureData, String str);

    public static final native int BachFeatureData_featureLen_get(long j, BachFeatureData bachFeatureData);

    public static final native void BachFeatureData_featureLen_set(long j, BachFeatureData bachFeatureData, int i);

    public static final native void ByteArrayCallBack_change_ownership(ByteArrayCallBack byteArrayCallBack, long j, boolean z);

    public static final native void ByteArrayCallBack_director_connect(ByteArrayCallBack byteArrayCallBack, long j, boolean z, boolean z2);

    public static final native void ByteArrayCallBack_onResult(long j, ByteArrayCallBack byteArrayCallBack, byte[] bArr);

    public static final native void CacheAdapter_change_ownership(CacheAdapter cacheAdapter, long j, boolean z);

    public static final native void CacheAdapter_clear(long j, CacheAdapter cacheAdapter, long j2, VecString vecString);

    public static final native void CacheAdapter_clearAll(long j, CacheAdapter cacheAdapter);

    public static final native void CacheAdapter_clearTypes__SWIG_0(long j, CacheAdapter cacheAdapter, long j2, VecAlgorithmType vecAlgorithmType);

    public static final native void CacheAdapter_clearTypes__SWIG_1(long j, CacheAdapter cacheAdapter, long j2, VecString vecString);

    public static final native void CacheAdapter_director_connect(CacheAdapter cacheAdapter, long j, boolean z, boolean z2);

    public static final native long CacheAdapter_query__SWIG_0(long j, CacheAdapter cacheAdapter, long j2, Input input);

    public static final native long CacheAdapter_query__SWIG_1(long j, CacheAdapter cacheAdapter, String str, String str2);

    public static final native void CacheAdapter_save__SWIG_0(long j, CacheAdapter cacheAdapter, long j2, FeatureResultList featureResultList);

    public static final native void CacheAdapter_save__SWIG_1(long j, CacheAdapter cacheAdapter, long j2, Result result);

    public static final native long Config_appConfig_get(long j, Config config);

    public static final native void Config_appConfig_set(long j, Config config, long j2, AppConfig appConfig);

    public static final native long Config_clone(long j, Config config);

    public static final native int Config_cursorMaxSize_get(long j, Config config);

    public static final native void Config_cursorMaxSize_set(long j, Config config, int i);

    public static final native String Config_dbPath_get(long j, Config config);

    public static final native void Config_dbPath_set(long j, Config config, String str);

    public static final native String Config_graph_get(long j, Config config);

    public static final native void Config_graph_set(long j, Config config, String str);

    public static final native long Config_modelsDownloadCallback_get(long j, Config config);

    public static final native void Config_modelsDownloadCallback_set(long j, Config config, long j2);

    public static final native String Config_modelsName_get(long j, Config config);

    public static final native void Config_modelsName_set(long j, Config config, String str);

    public static final native String CoverUtil_getAlgorithmConf(int i);

    public static final native String CoverUtil_getDefaultModels();

    public static final native String CoverUtil_getMemoryAddress(byte[] bArr);

    public static final native void CoverUtil_releaseObject(byte[] bArr);

    public static final native int ErrorPair_first_get(long j, ErrorPair errorPair);

    public static final native void ErrorPair_first_set(long j, ErrorPair errorPair, int i);

    public static final native String ErrorPair_second_get(long j, ErrorPair errorPair);

    public static final native void ErrorPair_second_set(long j, ErrorPair errorPair, String str);

    public static final native void Extractor_clearAll(long j, Extractor extractor);

    public static final native void Extractor_clearAssets(long j, Extractor extractor, long j2, VecString vecString);

    public static final native void Extractor_clearTypes__SWIG_0(long j, Extractor extractor, long j2, VecString vecString);

    public static final native void Extractor_clearTypes__SWIG_1(long j, Extractor extractor, long j2, VecAlgorithmType vecAlgorithmType);

    public static final native long Extractor_extractFeatures__SWIG_0(long j, Extractor extractor, long j2, Input input, boolean z, long j3, ErrorPair errorPair);

    public static final native long Extractor_extractFeatures__SWIG_1(long j, Extractor extractor, long j2, Input input, boolean z);

    public static final native long Extractor_extractFeatures__SWIG_2(long j, Extractor extractor, long j2, MultiAlgorithmInput multiAlgorithmInput, boolean z, long j3, ErrorPair errorPair);

    public static final native long Extractor_extractFeatures__SWIG_3(long j, Extractor extractor, long j2, MultiAlgorithmInput multiAlgorithmInput, boolean z);

    public static final native boolean Extractor_fetchModelSuccess(long j, Extractor extractor);

    public static final native String Extractor_fetchResourceFromCache(long j, Extractor extractor, String str);

    public static final native long Extractor_loadedModels();

    public static final native long Extractor_makeInstance__SWIG_0(long j, Config config, long j2, CacheAdapter cacheAdapter, long j3, CacheAdapter cacheAdapter2, boolean z);

    public static final native long Extractor_makeInstance__SWIG_1(long j, Config config, long j2, CacheAdapter cacheAdapter, long j3, CacheAdapter cacheAdapter2);

    public static final native long Extractor_queryFeatures__SWIG_0(long j, Extractor extractor, long j2, Input input, boolean z);

    public static final native long Extractor_queryFeatures__SWIG_1(long j, Extractor extractor, long j2, Input input);

    public static final native long FeatureResultList_capacity(long j, FeatureResultList featureResultList);

    public static final native void FeatureResultList_clear(long j, FeatureResultList featureResultList);

    public static final native void FeatureResultList_doAdd__SWIG_0(long j, FeatureResultList featureResultList, long j2, Result result);

    public static final native void FeatureResultList_doAdd__SWIG_1(long j, FeatureResultList featureResultList, int i, long j2, Result result);

    public static final native long FeatureResultList_doGet(long j, FeatureResultList featureResultList, int i);

    public static final native long FeatureResultList_doRemove(long j, FeatureResultList featureResultList, int i);

    public static final native void FeatureResultList_doRemoveRange(long j, FeatureResultList featureResultList, int i, int i2);

    public static final native long FeatureResultList_doSet(long j, FeatureResultList featureResultList, int i, long j2, Result result);

    public static final native int FeatureResultList_doSize(long j, FeatureResultList featureResultList);

    public static final native boolean FeatureResultList_isEmpty(long j, FeatureResultList featureResultList);

    public static final native void FeatureResultList_reserve(long j, FeatureResultList featureResultList, long j2);

    public static final native void IResult_change_ownership(IResult iResult, long j, boolean z);

    public static final native void IResult_director_connect(IResult iResult, long j, boolean z, boolean z2);

    public static final native int ImageBuffer_format_get(long j, ImageBuffer imageBuffer);

    public static final native void ImageBuffer_format_set(long j, ImageBuffer imageBuffer, int i);

    public static final native int ImageBuffer_height_get(long j, ImageBuffer imageBuffer);

    public static final native void ImageBuffer_height_set(long j, ImageBuffer imageBuffer, int i);

    public static final native BigInteger ImageBuffer_length_get(long j, ImageBuffer imageBuffer);

    public static final native void ImageBuffer_length_set(long j, ImageBuffer imageBuffer, BigInteger bigInteger);

    public static final native void ImageBuffer_recycle(long j, ImageBuffer imageBuffer);

    public static final native int ImageBuffer_rotateMode_get(long j, ImageBuffer imageBuffer);

    public static final native void ImageBuffer_rotateMode_set(long j, ImageBuffer imageBuffer, int i);

    public static final native void ImageBuffer_setData(long j, ImageBuffer imageBuffer, byte[] bArr);

    public static final native int ImageBuffer_width_get(long j, ImageBuffer imageBuffer);

    public static final native void ImageBuffer_width_set(long j, ImageBuffer imageBuffer, int i);

    public static final native String Input_algorithmConf_get(long j, Input input);

    public static final native void Input_algorithmConf_set(long j, Input input, String str);

    public static final native String Input_algorithmKey__SWIG_0(long j, Input input, int i);

    public static final native String Input_algorithmKey__SWIG_1(long j, Input input);

    public static final native long Input_floatParams_get(long j, Input input);

    public static final native void Input_floatParams_set(long j, Input input, long j2, StringFloatMap stringFloatMap);

    public static final native long Input_intParams_get(long j, Input input);

    public static final native void Input_intParams_set(long j, Input input, long j2, StringLongMap stringLongMap);

    public static final native long Input_resList_get(long j, Input input);

    public static final native void Input_resList_set(long j, Input input, long j2, ResourceList resourceList);

    public static final native long Input_stringParams_get(long j, Input input);

    public static final native void Input_stringParams_set(long j, Input input, long j2, StringStringMap stringStringMap);

    public static final native int Input_type_get(long j, Input input);

    public static final native void Input_type_set(long j, Input input, int i);

    public static final native long MemoryCache_SWIGSmartPtrUpcast(long j);

    public static final native void MemoryCache_clear(long j, MemoryCache memoryCache, long j2, VecString vecString);

    public static final native void MemoryCache_clearAll(long j, MemoryCache memoryCache);

    public static final native void MemoryCache_clearTypes__SWIG_0(long j, MemoryCache memoryCache, long j2, VecAlgorithmType vecAlgorithmType);

    public static final native void MemoryCache_clearTypes__SWIG_1(long j, MemoryCache memoryCache, long j2, VecString vecString);

    public static final native long MemoryCache_query__SWIG_0(long j, MemoryCache memoryCache, long j2, Input input);

    public static final native long MemoryCache_query__SWIG_1(long j, MemoryCache memoryCache, String str, String str2);

    public static final native void MemoryCache_save__SWIG_0(long j, MemoryCache memoryCache, long j2, FeatureResultList featureResultList);

    public static final native void MemoryCache_save__SWIG_1(long j, MemoryCache memoryCache, long j2, Result result);

    public static final native String MultiAlgorithmInput_algorithmConf_get(long j, MultiAlgorithmInput multiAlgorithmInput);

    public static final native void MultiAlgorithmInput_algorithmConf_set(long j, MultiAlgorithmInput multiAlgorithmInput, String str);

    public static final native String MultiAlgorithmInput_algorithmKey__SWIG_0(long j, MultiAlgorithmInput multiAlgorithmInput, String str);

    public static final native String MultiAlgorithmInput_algorithmKey__SWIG_1(long j, MultiAlgorithmInput multiAlgorithmInput, int i);

    public static final native String MultiAlgorithmInput_confMd5_get(long j, MultiAlgorithmInput multiAlgorithmInput);

    public static final native void MultiAlgorithmInput_confMd5_set(long j, MultiAlgorithmInput multiAlgorithmInput, String str);

    public static final native long MultiAlgorithmInput_resList_get(long j, MultiAlgorithmInput multiAlgorithmInput);

    public static final native void MultiAlgorithmInput_resList_set(long j, MultiAlgorithmInput multiAlgorithmInput, long j2, ResourceList resourceList);

    public static final native long MultiAlgorithmInput_stringTypes_get(long j, MultiAlgorithmInput multiAlgorithmInput);

    public static final native void MultiAlgorithmInput_stringTypes_set(long j, MultiAlgorithmInput multiAlgorithmInput, long j2, VecString vecString);

    public static final native long MultiAlgorithmInput_types_get(long j, MultiAlgorithmInput multiAlgorithmInput);

    public static final native void MultiAlgorithmInput_types_set(long j, MultiAlgorithmInput multiAlgorithmInput, long j2, VecAlgorithmType vecAlgorithmType);

    public static final native long MultiResult_ResultItem_data_get(long j, MultiResult.ResultItem resultItem);

    public static final native void MultiResult_ResultItem_data_set(long j, MultiResult.ResultItem resultItem, long j2);

    public static final native void MultiResult_ResultItem_memcpyStructResult(long j, MultiResult.ResultItem resultItem, byte[] bArr);

    public static final native long MultiResult_ResultItem_size_get(long j, MultiResult.ResultItem resultItem);

    public static final native void MultiResult_ResultItem_size_set(long j, MultiResult.ResultItem resultItem, long j2);

    public static final native String MultiResult_ResultItem_stringType_get(long j, MultiResult.ResultItem resultItem);

    public static final native void MultiResult_ResultItem_stringType_set(long j, MultiResult.ResultItem resultItem, String str);

    public static final native int MultiResult_ResultItem_type_get(long j, MultiResult.ResultItem resultItem);

    public static final native void MultiResult_ResultItem_type_set(long j, MultiResult.ResultItem resultItem, int i);

    public static final native long MultiResult_SWIGSmartPtrUpcast(long j);

    public static final native String MultiResult_assetId_get(long j, MultiResult multiResult);

    public static final native void MultiResult_assetId_set(long j, MultiResult multiResult, String str);

    public static final native void MultiResult_clear(long j, MultiResult multiResult);

    public static final native void MultiResult_emplace__SWIG_0(long j, MultiResult multiResult, int i, long j2, long j3);

    public static final native void MultiResult_emplace__SWIG_1(long j, MultiResult multiResult, String str, long j2, long j3);

    public static final native long MultiResult_getResultItem__SWIG_0(long j, MultiResult multiResult, String str);

    public static final native long MultiResult_getResultItem__SWIG_1(long j, MultiResult multiResult, int i);

    public static final native long MultiResult_resultCount(long j, MultiResult multiResult);

    public static final native long MultiResult_stringTypes_get(long j, MultiResult multiResult);

    public static final native void MultiResult_stringTypes_set(long j, MultiResult multiResult, long j2, VecString vecString);

    public static final native long MultiResult_types_get(long j, MultiResult multiResult);

    public static final native void MultiResult_types_set(long j, MultiResult multiResult, long j2, VecAlgorithmType vecAlgorithmType);

    public static final native void NativeStringUtils_getJavaDataFromByte(long j, long j2, long j3, ByteArrayCallBack byteArrayCallBack);

    public static final native long ResourceList_capacity(long j, ResourceList resourceList);

    public static final native void ResourceList_clear(long j, ResourceList resourceList);

    public static final native void ResourceList_doAdd__SWIG_0(long j, ResourceList resourceList, long j2, Resource resource);

    public static final native void ResourceList_doAdd__SWIG_1(long j, ResourceList resourceList, int i, long j2, Resource resource);

    public static final native long ResourceList_doGet(long j, ResourceList resourceList, int i);

    public static final native long ResourceList_doRemove(long j, ResourceList resourceList, int i);

    public static final native void ResourceList_doRemoveRange(long j, ResourceList resourceList, int i, int i2);

    public static final native long ResourceList_doSet(long j, ResourceList resourceList, int i, long j2, Resource resource);

    public static final native int ResourceList_doSize(long j, ResourceList resourceList);

    public static final native boolean ResourceList_isEmpty(long j, ResourceList resourceList);

    public static final native void ResourceList_reserve(long j, ResourceList resourceList, long j2);

    public static final native String Resource_assetId_get(long j, Resource resource);

    public static final native void Resource_assetId_set(long j, Resource resource, String str);

    public static final native String Resource_assetPath_get(long j, Resource resource);

    public static final native void Resource_assetPath_set(long j, Resource resource, String str);

    public static final native long Resource_buffer_get(long j, Resource resource);

    public static final native void Resource_buffer_set(long j, Resource resource, long j2, ImageBuffer imageBuffer);

    public static final native boolean Resource_isInvalidResource(long j, Resource resource);

    public static final native long Result_SWIGSmartPtrUpcast(long j);

    public static final native String Result_algorithmKey_get(long j, Result result);

    public static final native void Result_algorithmKey_set(long j, Result result, String str);

    public static final native String Result_algorithmStringType_get(long j, Result result);

    public static final native void Result_algorithmStringType_set(long j, Result result, String str);

    public static final native int Result_algorithmType_get(long j, Result result);

    public static final native void Result_algorithmType_set(long j, Result result, int i);

    public static final native String Result_assetId_get(long j, Result result);

    public static final native void Result_assetId_set(long j, Result result, String str);

    public static final native void Result_freeResult(long j, Result result);

    public static final native boolean Result_freeStringTypeResult(long j, Result result);

    public static final native void Result_freeStructResult(long j, Result result);

    public static final native void Result_memcpyStructResult(long j, Result result, byte[] bArr);

    public static final native void Result_resetData(long j, Result result);

    public static final native long Result_resultLength_get(long j, Result result);

    public static final native void Result_resultLength_set(long j, Result result, long j2);

    public static final native long Result_result_get(long j, Result result);

    public static final native void Result_result_set(long j, Result result, long j2);

    public static final native void Result_setResultNative(long j, Result result, byte[] bArr);

    public static final native String StringFloatMap_Iterator_getKey(long j, StringFloatMap.Iterator iterator);

    public static final native long StringFloatMap_Iterator_getNextUnchecked(long j, StringFloatMap.Iterator iterator);

    public static final native float StringFloatMap_Iterator_getValue(long j, StringFloatMap.Iterator iterator);

    public static final native boolean StringFloatMap_Iterator_isNot(long j, StringFloatMap.Iterator iterator, long j2, StringFloatMap.Iterator iterator2);

    public static final native void StringFloatMap_Iterator_setValue(long j, StringFloatMap.Iterator iterator, float f);

    public static final native long StringFloatMap_begin(long j, StringFloatMap stringFloatMap);

    public static final native void StringFloatMap_clear(long j, StringFloatMap stringFloatMap);

    public static final native boolean StringFloatMap_containsImpl(long j, StringFloatMap stringFloatMap, String str);

    public static final native long StringFloatMap_end(long j, StringFloatMap stringFloatMap);

    public static final native long StringFloatMap_find(long j, StringFloatMap stringFloatMap, String str);

    public static final native boolean StringFloatMap_isEmpty(long j, StringFloatMap stringFloatMap);

    public static final native void StringFloatMap_putUnchecked(long j, StringFloatMap stringFloatMap, String str, float f);

    public static final native void StringFloatMap_removeUnchecked(long j, StringFloatMap stringFloatMap, long j2, StringFloatMap.Iterator iterator);

    public static final native int StringFloatMap_sizeImpl(long j, StringFloatMap stringFloatMap);

    public static final native String StringLongMap_Iterator_getKey(long j, StringLongMap.Iterator iterator);

    public static final native long StringLongMap_Iterator_getNextUnchecked(long j, StringLongMap.Iterator iterator);

    public static final native long StringLongMap_Iterator_getValue(long j, StringLongMap.Iterator iterator);

    public static final native boolean StringLongMap_Iterator_isNot(long j, StringLongMap.Iterator iterator, long j2, StringLongMap.Iterator iterator2);

    public static final native void StringLongMap_Iterator_setValue(long j, StringLongMap.Iterator iterator, long j2);

    public static final native long StringLongMap_begin(long j, StringLongMap stringLongMap);

    public static final native void StringLongMap_clear(long j, StringLongMap stringLongMap);

    public static final native boolean StringLongMap_containsImpl(long j, StringLongMap stringLongMap, String str);

    public static final native long StringLongMap_end(long j, StringLongMap stringLongMap);

    public static final native long StringLongMap_find(long j, StringLongMap stringLongMap, String str);

    public static final native boolean StringLongMap_isEmpty(long j, StringLongMap stringLongMap);

    public static final native void StringLongMap_putUnchecked(long j, StringLongMap stringLongMap, String str, long j2);

    public static final native void StringLongMap_removeUnchecked(long j, StringLongMap stringLongMap, long j2, StringLongMap.Iterator iterator);

    public static final native int StringLongMap_sizeImpl(long j, StringLongMap stringLongMap);

    public static final native String StringStringMap_Iterator_getKey(long j, StringStringMap.Iterator iterator);

    public static final native long StringStringMap_Iterator_getNextUnchecked(long j, StringStringMap.Iterator iterator);

    public static final native String StringStringMap_Iterator_getValue(long j, StringStringMap.Iterator iterator);

    public static final native boolean StringStringMap_Iterator_isNot(long j, StringStringMap.Iterator iterator, long j2, StringStringMap.Iterator iterator2);

    public static final native void StringStringMap_Iterator_setValue(long j, StringStringMap.Iterator iterator, String str);

    public static final native long StringStringMap_begin(long j, StringStringMap stringStringMap);

    public static final native void StringStringMap_clear(long j, StringStringMap stringStringMap);

    public static final native boolean StringStringMap_containsImpl(long j, StringStringMap stringStringMap, String str);

    public static final native long StringStringMap_end(long j, StringStringMap stringStringMap);

    public static final native long StringStringMap_find(long j, StringStringMap stringStringMap, String str);

    public static final native boolean StringStringMap_isEmpty(long j, StringStringMap stringStringMap);

    public static final native void StringStringMap_putUnchecked(long j, StringStringMap stringStringMap, String str, String str2);

    public static final native void StringStringMap_removeUnchecked(long j, StringStringMap stringStringMap, long j2, StringStringMap.Iterator iterator);

    public static final native int StringStringMap_sizeImpl(long j, StringStringMap stringStringMap);

    public static final native void StructResultCopyCallBack_change_ownership(StructResultCopyCallBack structResultCopyCallBack, long j, boolean z);

    public static final native void StructResultCopyCallBack_director_connect(StructResultCopyCallBack structResultCopyCallBack, long j, boolean z, boolean z2);

    public static final native void StructResultCopyCallBack_onResult(long j, StructResultCopyCallBack structResultCopyCallBack, byte[] bArr);

    public static final native long VecAlgorithmType_capacity(long j, VecAlgorithmType vecAlgorithmType);

    public static final native void VecAlgorithmType_clear(long j, VecAlgorithmType vecAlgorithmType);

    public static final native void VecAlgorithmType_doAdd__SWIG_0(long j, VecAlgorithmType vecAlgorithmType, int i);

    public static final native void VecAlgorithmType_doAdd__SWIG_1(long j, VecAlgorithmType vecAlgorithmType, int i, int i2);

    public static final native int VecAlgorithmType_doGet(long j, VecAlgorithmType vecAlgorithmType, int i);

    public static final native int VecAlgorithmType_doRemove(long j, VecAlgorithmType vecAlgorithmType, int i);

    public static final native void VecAlgorithmType_doRemoveRange(long j, VecAlgorithmType vecAlgorithmType, int i, int i2);

    public static final native int VecAlgorithmType_doSet(long j, VecAlgorithmType vecAlgorithmType, int i, int i2);

    public static final native int VecAlgorithmType_doSize(long j, VecAlgorithmType vecAlgorithmType);

    public static final native boolean VecAlgorithmType_isEmpty(long j, VecAlgorithmType vecAlgorithmType);

    public static final native void VecAlgorithmType_reserve(long j, VecAlgorithmType vecAlgorithmType, long j2);

    public static final native long VecMultiResult_capacity(long j, VecMultiResult vecMultiResult);

    public static final native void VecMultiResult_clear(long j, VecMultiResult vecMultiResult);

    public static final native void VecMultiResult_doAdd__SWIG_0(long j, VecMultiResult vecMultiResult, long j2, MultiResult multiResult);

    public static final native void VecMultiResult_doAdd__SWIG_1(long j, VecMultiResult vecMultiResult, int i, long j2, MultiResult multiResult);

    public static final native long VecMultiResult_doGet(long j, VecMultiResult vecMultiResult, int i);

    public static final native long VecMultiResult_doRemove(long j, VecMultiResult vecMultiResult, int i);

    public static final native void VecMultiResult_doRemoveRange(long j, VecMultiResult vecMultiResult, int i, int i2);

    public static final native long VecMultiResult_doSet(long j, VecMultiResult vecMultiResult, int i, long j2, MultiResult multiResult);

    public static final native int VecMultiResult_doSize(long j, VecMultiResult vecMultiResult);

    public static final native boolean VecMultiResult_isEmpty(long j, VecMultiResult vecMultiResult);

    public static final native void VecMultiResult_reserve(long j, VecMultiResult vecMultiResult, long j2);

    public static final native long VecString_capacity(long j, VecString vecString);

    public static final native void VecString_clear(long j, VecString vecString);

    public static final native void VecString_doAdd__SWIG_0(long j, VecString vecString, String str);

    public static final native void VecString_doAdd__SWIG_1(long j, VecString vecString, int i, String str);

    public static final native String VecString_doGet(long j, VecString vecString, int i);

    public static final native String VecString_doRemove(long j, VecString vecString, int i);

    public static final native void VecString_doRemoveRange(long j, VecString vecString, int i, int i2);

    public static final native String VecString_doSet(long j, VecString vecString, int i, String str);

    public static final native int VecString_doSize(long j, VecString vecString);

    public static final native boolean VecString_isEmpty(long j, VecString vecString);

    public static final native void VecString_reserve(long j, VecString vecString, long j2);

    public static final native String _SRC_ARFRAME_KEY__get();

    public static final native void _SRC_ARFRAME_KEY__set(String str);

    public static final native String _SRC_ARRAY_KEY_0__get();

    public static final native void _SRC_ARRAY_KEY_0__set(String str);

    public static final native String _SRC_ARRAY_KEY_1__get();

    public static final native void _SRC_ARRAY_KEY_1__set(String str);

    public static final native String _SRC_ARRAY_KEY__get();

    public static final native void _SRC_ARRAY_KEY__set(String str);

    public static final native String _SRC_AUDIO_KEY_0__get();

    public static final native void _SRC_AUDIO_KEY_0__set(String str);

    public static final native String _SRC_AUDIO_KEY_1__get();

    public static final native void _SRC_AUDIO_KEY_1__set(String str);

    public static final native String _SRC_AUDIO_KEY__get();

    public static final native void _SRC_AUDIO_KEY__set(String str);

    public static final native String _SRC_DATA_KEY_0__get();

    public static final native void _SRC_DATA_KEY_0__set(String str);

    public static final native String _SRC_DATA_KEY_1__get();

    public static final native void _SRC_DATA_KEY_1__set(String str);

    public static final native String _SRC_DATA_KEY__get();

    public static final native void _SRC_DATA_KEY__set(String str);

    public static final native void delete_AppConfig(long j);

    public static final native void delete_BachAlgorithmInput(long j);

    public static final native void delete_BachFeatureData(long j);

    public static final native void delete_ByteArrayCallBack(long j);

    public static final native void delete_CacheAdapter(long j);

    public static final native void delete_Config(long j);

    public static final native void delete_CoverUtil(long j);

    public static final native void delete_ErrorPair(long j);

    public static final native void delete_Extractor(long j);

    public static final native void delete_FeatureResultList(long j);

    public static final native void delete_IResult(long j);

    public static final native void delete_ImageBuffer(long j);

    public static final native void delete_Input(long j);

    public static final native void delete_MemoryCache(long j);

    public static final native void delete_MultiAlgorithmInput(long j);

    public static final native void delete_MultiResult(long j);

    public static final native void delete_MultiResult_ResultItem(long j);

    public static final native void delete_NativeStringUtils(long j);

    public static final native void delete_Resource(long j);

    public static final native void delete_ResourceList(long j);

    public static final native void delete_Result(long j);

    public static final native void delete_StringFloatMap(long j);

    public static final native void delete_StringFloatMap_Iterator(long j);

    public static final native void delete_StringLongMap(long j);

    public static final native void delete_StringLongMap_Iterator(long j);

    public static final native void delete_StringStringMap(long j);

    public static final native void delete_StringStringMap_Iterator(long j);

    public static final native void delete_StructResultCopyCallBack(long j);

    public static final native void delete_VecAlgorithmType(long j);

    public static final native void delete_VecMultiResult(long j);

    public static final native void delete_VecString(long j);

    public static final native String join__SWIG_0(long j, VecString vecString, String str);

    public static final native String join__SWIG_1(long j, VecString vecString);

    public static final native long new_AppConfig();

    public static final native long new_BachAlgorithmInput(int i);

    public static final native long new_BachFeatureData();

    public static final native long new_ByteArrayCallBack();

    public static final native long new_CacheAdapter();

    public static final native long new_Config();

    public static final native long new_CoverUtil();

    public static final native long new_ErrorPair__SWIG_0();

    public static final native long new_ErrorPair__SWIG_1(int i, String str);

    public static final native long new_ErrorPair__SWIG_2(long j, ErrorPair errorPair);

    public static final native long new_Extractor__SWIG_0(long j, Config config, long j2, CacheAdapter cacheAdapter, long j3, CacheAdapter cacheAdapter2, boolean z);

    public static final native long new_Extractor__SWIG_1(long j, Config config, long j2, CacheAdapter cacheAdapter, long j3, CacheAdapter cacheAdapter2);

    public static final native long new_FeatureResultList__SWIG_0();

    public static final native long new_FeatureResultList__SWIG_1(long j, FeatureResultList featureResultList);

    public static final native long new_FeatureResultList__SWIG_2(int i, long j, Result result);

    public static final native long new_IResult();

    public static final native long new_ImageBuffer__SWIG_0();

    public static final native long new_ImageBuffer__SWIG_1(int i, int i2, String str, BigInteger bigInteger);

    public static final native long new_Input__SWIG_0();

    public static final native long new_Input__SWIG_1(long j, ResourceList resourceList, String str, long j2, StringLongMap stringLongMap, int i);

    public static final native long new_Input__SWIG_2(long j, ResourceList resourceList, String str, long j2, StringLongMap stringLongMap, long j3, StringFloatMap stringFloatMap, long j4, StringStringMap stringStringMap, int i);

    public static final native long new_MemoryCache(int i);

    public static final native long new_MultiAlgorithmInput(long j, ResourceList resourceList, String str, long j2, VecAlgorithmType vecAlgorithmType, long j3, VecString vecString);

    public static final native long new_MultiResult();

    public static final native long new_MultiResult_ResultItem__SWIG_0();

    public static final native long new_MultiResult_ResultItem__SWIG_1(int i, long j, long j2);

    public static final native long new_MultiResult_ResultItem__SWIG_2(String str, long j, long j2);

    public static final native long new_NativeStringUtils();

    public static final native long new_ResourceList__SWIG_0();

    public static final native long new_ResourceList__SWIG_1(long j, ResourceList resourceList);

    public static final native long new_ResourceList__SWIG_2(int i, long j, Resource resource);

    public static final native long new_Resource__SWIG_0();

    public static final native long new_Resource__SWIG_1(String str);

    public static final native long new_Resource__SWIG_2(String str, String str2, long j, ImageBuffer imageBuffer);

    public static final native long new_Result__SWIG_0();

    public static final native long new_Result__SWIG_1(String str, String str2, String str3, long j, int i);

    public static final native long new_Result__SWIG_2(String str, String str2, int i);

    public static final native long new_Result__SWIG_3(String str, String str2, int i, long j, int i2);

    public static final native long new_StringFloatMap__SWIG_0();

    public static final native long new_StringFloatMap__SWIG_1(long j, StringFloatMap stringFloatMap);

    public static final native long new_StringLongMap__SWIG_0();

    public static final native long new_StringLongMap__SWIG_1(long j, StringLongMap stringLongMap);

    public static final native long new_StringStringMap__SWIG_0();

    public static final native long new_StringStringMap__SWIG_1(long j, StringStringMap stringStringMap);

    public static final native long new_StructResultCopyCallBack();

    public static final native long new_VecAlgorithmType__SWIG_0();

    public static final native long new_VecAlgorithmType__SWIG_1(long j, VecAlgorithmType vecAlgorithmType);

    public static final native long new_VecAlgorithmType__SWIG_2(int i, int i2);

    public static final native long new_VecMultiResult__SWIG_0();

    public static final native long new_VecMultiResult__SWIG_1(long j, VecMultiResult vecMultiResult);

    public static final native long new_VecMultiResult__SWIG_2(int i, long j, MultiResult multiResult);

    public static final native long new_VecString__SWIG_0();

    public static final native long new_VecString__SWIG_1(long j, VecString vecString);

    public static final native long new_VecString__SWIG_2(int i, String str);

    public static final native void onResult(byte[] bArr);

    public static final native long split__SWIG_0(String str, String str2);

    public static final native long split__SWIG_1(String str);

    public static final native int strContains(String str, String str2);

    public static final native void swig_module_init();

    static {
        swig_module_init();
    }

    public static void SwigDirector_CacheAdapter_clearAll(CacheAdapter cacheAdapter) {
        cacheAdapter.clearAll();
    }

    public static void SwigDirector_ByteArrayCallBack_onResult(ByteArrayCallBack byteArrayCallBack, byte[] bArr) {
        byteArrayCallBack.onResult(bArr);
    }

    public static void SwigDirector_StructResultCopyCallBack_onResult(StructResultCopyCallBack structResultCopyCallBack, byte[] bArr) {
        structResultCopyCallBack.onResult(bArr);
    }

    public static void SwigDirector_CacheAdapter_clear(CacheAdapter cacheAdapter, long j) {
        cacheAdapter.clear(new VecString(j, false));
    }

    public static void SwigDirector_CacheAdapter_clearTypes__SWIG_0(CacheAdapter cacheAdapter, long j) {
        cacheAdapter.clearTypes(new VecAlgorithmType(j, false));
    }

    public static void SwigDirector_CacheAdapter_clearTypes__SWIG_1(CacheAdapter cacheAdapter, long j) {
        cacheAdapter.clearTypes(new VecString(j, false));
    }

    public static void SwigDirector_CacheAdapter_save__SWIG_0(CacheAdapter cacheAdapter, long j) {
        cacheAdapter.save(new FeatureResultList(j, false));
    }

    public static long SwigDirector_CacheAdapter_query__SWIG_0(CacheAdapter cacheAdapter, long j) {
        Input input;
        if (j == 0) {
            input = null;
        } else {
            input = new Input(j);
        }
        FeatureResultList featureResultListQuery = cacheAdapter.query(input);
        if (featureResultListQuery == null) {
            return 0L;
        }
        return featureResultListQuery.a;
    }

    public static void SwigDirector_CacheAdapter_save__SWIG_1(CacheAdapter cacheAdapter, long j) {
        Result result;
        if (j == 0) {
            result = null;
        } else {
            result = new Result(j, true);
        }
        cacheAdapter.save(result);
    }

    public static long SwigDirector_CacheAdapter_query__SWIG_1(CacheAdapter cacheAdapter, String str, String str2) {
        return Result.getCPtr(cacheAdapter.query(str, str2));
    }
}
