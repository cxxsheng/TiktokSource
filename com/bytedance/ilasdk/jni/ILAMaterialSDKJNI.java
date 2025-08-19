package com.bytedance.ilasdk.jni;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ilasdk.jni.AssetMediaTypeSet;
import com.bytedance.ilasdk.jni.IntVectorStringMap;
import com.bytedance.ilasdk.jni.ModelTypeSet;
import com.bytedance.ilasdk.jni.ShortSet;
import com.bytedance.ilasdk.jni.StringAssetLocationMap;
import com.bytedance.ilasdk.jni.StringAssetMap;
import com.bytedance.ilasdk.jni.StringBooleanMap;
import com.bytedance.ilasdk.jni.StringIntMap;
import com.bytedance.ilasdk.jni.StringScanResultMap;
import com.bytedance.ilasdk.jni.StringScanResultVectorMap;
import com.bytedance.ilasdk.jni.StringScanTagVectorMap;
import com.bytedance.ilasdk.jni.StringSet;
import com.bytedance.ilasdk.jni.StringStringMap;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes32.dex */
public class ILAMaterialSDKJNI {
    public static final native void ABSettingDelegate_GetSetting(long j, ABSettingDelegate aBSettingDelegate, long j2, ValueWrapper valueWrapper);

    public static final native void ABSettingDelegate_GetSettingSwigExplicitABSettingDelegate(long j, ABSettingDelegate aBSettingDelegate, long j2, ValueWrapper valueWrapper);

    public static final native void ABSettingDelegate_change_ownership(ABSettingDelegate aBSettingDelegate, long j, boolean z);

    public static final native void ABSettingDelegate_director_connect(ABSettingDelegate aBSettingDelegate, long j, boolean z, boolean z2);

    public static final native boolean ABSettingManager_AlignSmallestResolution(long j, ABSettingManager aBSettingManager);

    public static final native boolean ABSettingManager_AllTaskPauseReleaseBach(long j, ABSettingManager aBSettingManager);

    public static final native boolean ABSettingManager_BeginScanOptimize(long j, ABSettingManager aBSettingManager);

    public static final native boolean ABSettingManager_BugFixAssetScan(long j, ABSettingManager aBSettingManager);

    public static final native void ABSettingManager_Delegate(long j, ABSettingManager aBSettingManager, long j2, ABSettingDelegate aBSettingDelegate);

    public static final native boolean ABSettingManager_EnableABReversal(long j, ABSettingManager aBSettingManager);

    public static final native boolean ABSettingManager_EnableAndroidNewDecoder(long j, ABSettingManager aBSettingManager);

    public static final native boolean ABSettingManager_EnableC1500(long j, ABSettingManager aBSettingManager);

    public static final native boolean ABSettingManager_EnableClip12830M(long j, ABSettingManager aBSettingManager);

    public static final native boolean ABSettingManager_EnableDownloadModelScene(long j, ABSettingManager aBSettingManager);

    public static final native boolean ABSettingManager_EnableFaceCluster(long j, ABSettingManager aBSettingManager);

    public static final native boolean ABSettingManager_EnableFindResourceOptimize(long j, ABSettingManager aBSettingManager);

    public static final native boolean ABSettingManager_EnableRERunFace(long j, ABSettingManager aBSettingManager);

    public static final native boolean ABSettingManager_EnableRequestSplitTextServerFailedReturnEmptySearchResult(long j, ABSettingManager aBSettingManager);

    public static final native boolean ABSettingManager_EnableSearchAoi(long j, ABSettingManager aBSettingManager);

    public static final native boolean ABSettingManager_EnableTopicFollowCode(long j, ABSettingManager aBSettingManager);

    public static final native int ABSettingManager_ExtractMaxFaceLimit(long j, ABSettingManager aBSettingManager);

    public static final native int ABSettingManager_FaceClusterMaxLimit(long j, ABSettingManager aBSettingManager);

    public static final native String ABSettingManager_GetAICreationFaceJsonSettingString(long j, ABSettingManager aBSettingManager);

    public static final native String ABSettingManager_GetAIPhotoFaceJsonSettingString(long j, ABSettingManager aBSettingManager);

    public static final native String ABSettingManager_GetFaceClusterFilterJsonString(long j, ABSettingManager aBSettingManager);

    public static final native long ABSettingManager_GetSearchFirstTagMapping(long j, ABSettingManager aBSettingManager);

    public static final native void ABSettingManager_GetSetting(long j, ABSettingManager aBSettingManager, long j2, ValueWrapper valueWrapper);

    public static final native boolean ABSettingManager_IgnoreCopyVideoToSandBox(long j, ABSettingManager aBSettingManager);

    public static final native int ABSettingManager_LongitudeLimitSize(long j, ABSettingManager aBSettingManager);

    public static final native boolean ABSettingManager_PastMemoryV2(long j, ABSettingManager aBSettingManager);

    public static final native void ABSettingManager_ReleaseInstance();

    public static final native int ABSettingManager_ScanLimitSize(long j, ABSettingManager aBSettingManager);

    public static final native boolean ABSettingManager_ThreadPoolInitOption(long j, ABSettingManager aBSettingManager);

    public static final native boolean ABSettingManager_ThreadPoolPriorityOpt(long j, ABSettingManager aBSettingManager);

    public static final native long ABSettingManager_instance();

    public static final native long AssetLocation_aoi_get(long j, AssetLocation assetLocation);

    public static final native void AssetLocation_aoi_set(long j, AssetLocation assetLocation, long j2, LocationItem locationItem);

    public static final native String AssetLocation_asset_id__get(long j, AssetLocation assetLocation);

    public static final native void AssetLocation_asset_id__set(long j, AssetLocation assetLocation, String str);

    public static final native long AssetLocation_city__get(long j, AssetLocation assetLocation);

    public static final native void AssetLocation_city__set(long j, AssetLocation assetLocation, long j2, LocationItem locationItem);

    public static final native long AssetLocation_continent__get(long j, AssetLocation assetLocation);

    public static final native void AssetLocation_continent__set(long j, AssetLocation assetLocation, long j2, LocationItem locationItem);

    public static final native long AssetLocation_country__get(long j, AssetLocation assetLocation);

    public static final native void AssetLocation_country__set(long j, AssetLocation assetLocation, long j2, LocationItem locationItem);

    public static final native long AssetLocation_district__get(long j, AssetLocation assetLocation);

    public static final native void AssetLocation_district__set(long j, AssetLocation assetLocation, long j2, LocationItem locationItem);

    public static final native double AssetLocation_latitude__get(long j, AssetLocation assetLocation);

    public static final native void AssetLocation_latitude__set(long j, AssetLocation assetLocation, double d);

    public static final native double AssetLocation_longitude__get(long j, AssetLocation assetLocation);

    public static final native void AssetLocation_longitude__set(long j, AssetLocation assetLocation, double d);

    public static final native int AssetLocation_status__get(long j, AssetLocation assetLocation);

    public static final native void AssetLocation_status__set(long j, AssetLocation assetLocation, int i);

    public static final native long AssetLocation_subdivision__get(long j, AssetLocation assetLocation);

    public static final native void AssetLocation_subdivision__set(long j, AssetLocation assetLocation, long j2, LocationItem locationItem);

    public static final native long AssetLocation_town__get(long j, AssetLocation assetLocation);

    public static final native void AssetLocation_town__set(long j, AssetLocation assetLocation, long j2, LocationItem locationItem);

    public static final native int AssetMediaTypeSet_Iterator_derefUnchecked(long j, AssetMediaTypeSet.Iterator iterator);

    public static final native void AssetMediaTypeSet_Iterator_incrementUnchecked(long j, AssetMediaTypeSet.Iterator iterator);

    public static final native boolean AssetMediaTypeSet_Iterator_isNot(long j, AssetMediaTypeSet.Iterator iterator, long j2, AssetMediaTypeSet.Iterator iterator2);

    public static final native boolean AssetMediaTypeSet_addImpl(long j, AssetMediaTypeSet assetMediaTypeSet, int i);

    public static final native long AssetMediaTypeSet_begin(long j, AssetMediaTypeSet assetMediaTypeSet);

    public static final native void AssetMediaTypeSet_clear(long j, AssetMediaTypeSet assetMediaTypeSet);

    public static final native boolean AssetMediaTypeSet_containsImpl(long j, AssetMediaTypeSet assetMediaTypeSet, int i);

    public static final native long AssetMediaTypeSet_end(long j, AssetMediaTypeSet assetMediaTypeSet);

    public static final native boolean AssetMediaTypeSet_hasNextImpl(long j, AssetMediaTypeSet assetMediaTypeSet, long j2, AssetMediaTypeSet.Iterator iterator);

    public static final native boolean AssetMediaTypeSet_isEmpty(long j, AssetMediaTypeSet assetMediaTypeSet);

    public static final native boolean AssetMediaTypeSet_removeImpl(long j, AssetMediaTypeSet assetMediaTypeSet, int i);

    public static final native int AssetMediaTypeSet_sizeImpl(long j, AssetMediaTypeSet assetMediaTypeSet);

    public static final native long AssetVector_capacity(long j, AssetVector assetVector);

    public static final native void AssetVector_clear(long j, AssetVector assetVector);

    public static final native void AssetVector_doAdd__SWIG_0(long j, AssetVector assetVector, long j2, Asset asset);

    public static final native void AssetVector_doAdd__SWIG_1(long j, AssetVector assetVector, int i, long j2, Asset asset);

    public static final native long AssetVector_doGet(long j, AssetVector assetVector, int i);

    public static final native long AssetVector_doRemove(long j, AssetVector assetVector, int i);

    public static final native void AssetVector_doRemoveRange(long j, AssetVector assetVector, int i, int i2);

    public static final native long AssetVector_doSet(long j, AssetVector assetVector, int i, long j2, Asset asset);

    public static final native int AssetVector_doSize(long j, AssetVector assetVector);

    public static final native boolean AssetVector_isEmpty(long j, AssetVector assetVector);

    public static final native void AssetVector_reserve(long j, AssetVector assetVector, long j2);

    public static final native String Asset_asset_id__get(long j, Asset asset);

    public static final native void Asset_asset_id__set(long j, Asset asset, String str);

    public static final native long Asset_buffer__get(long j, Asset asset);

    public static final native void Asset_buffer__set(long j, Asset asset, long j2, DecodeImageBufferVector decodeImageBufferVector);

    public static final native long Asset_create_time_ms__get(long j, Asset asset);

    public static final native void Asset_create_time_ms__set(long j, Asset asset, long j2);

    public static final native long Asset_duration_ms__get(long j, Asset asset);

    public static final native void Asset_duration_ms__set(long j, Asset asset, long j2);

    public static final native boolean Asset_has_set_location__get(long j, Asset asset);

    public static final native void Asset_has_set_location__set(long j, Asset asset, boolean z);

    public static final native int Asset_height__get(long j, Asset asset);

    public static final native void Asset_height__set(long j, Asset asset, int i);

    public static final native double Asset_latitude__get(long j, Asset asset);

    public static final native void Asset_latitude__set(long j, Asset asset, double d);

    public static final native double Asset_longitude__get(long j, Asset asset);

    public static final native void Asset_longitude__set(long j, Asset asset, double d);

    public static final native int Asset_media_type__get(long j, Asset asset);

    public static final native void Asset_media_type__set(long j, Asset asset, int i);

    public static final native int Asset_rotate_mode__get(long j, Asset asset);

    public static final native void Asset_rotate_mode__set(long j, Asset asset, int i);

    public static final native String Asset_source__get(long j, Asset asset);

    public static final native void Asset_source__set(long j, Asset asset, String str);

    public static final native double Asset_vida_score__get(long j, Asset asset);

    public static final native void Asset_vida_score__set(long j, Asset asset, double d);

    public static final native int Asset_width__get(long j, Asset asset);

    public static final native void Asset_width__set(long j, Asset asset, int i);

    public static final native boolean BaseConfig_UseNewFaceModel(long j, BaseConfig baseConfig);

    public static final native long BaseConfig_all_model_type(long j, BaseConfig baseConfig);

    public static final native String BaseConfig_app_id__get(long j, BaseConfig baseConfig);

    public static final native void BaseConfig_app_id__set(long j, BaseConfig baseConfig, String str);

    public static final native String BaseConfig_app_name__get(long j, BaseConfig baseConfig);

    public static final native void BaseConfig_app_name__set(long j, BaseConfig baseConfig, String str);

    public static final native String BaseConfig_app_version__get(long j, BaseConfig baseConfig);

    public static final native void BaseConfig_app_version__set(long j, BaseConfig baseConfig, String str);

    public static final native boolean BaseConfig_auto_trigger_scan__get(long j, BaseConfig baseConfig);

    public static final native void BaseConfig_auto_trigger_scan__set(long j, BaseConfig baseConfig, boolean z);

    public static final native int BaseConfig_cv_thread_num__get(long j, BaseConfig baseConfig);

    public static final native void BaseConfig_cv_thread_num__set(long j, BaseConfig baseConfig, int i);

    public static final native String BaseConfig_db_path__get(long j, BaseConfig baseConfig);

    public static final native void BaseConfig_db_path__set(long j, BaseConfig baseConfig, String str);

    public static final native int BaseConfig_decode_queue_length__get(long j, BaseConfig baseConfig);

    public static final native void BaseConfig_decode_queue_length__set(long j, BaseConfig baseConfig, int i);

    public static final native String BaseConfig_device_id__get(long j, BaseConfig baseConfig);

    public static final native void BaseConfig_device_id__set(long j, BaseConfig baseConfig, String str);

    public static final native String BaseConfig_device_name__get(long j, BaseConfig baseConfig);

    public static final native void BaseConfig_device_name__set(long j, BaseConfig baseConfig, String str);

    public static final native String BaseConfig_device_type__get(long j, BaseConfig baseConfig);

    public static final native void BaseConfig_device_type__set(long j, BaseConfig baseConfig, String str);

    public static final native boolean BaseConfig_enable_strategy__get(long j, BaseConfig baseConfig);

    public static final native void BaseConfig_enable_strategy__set(long j, BaseConfig baseConfig, boolean z);

    public static final native long BaseConfig_face_model__get(long j, BaseConfig baseConfig);

    public static final native void BaseConfig_face_model__set(long j, BaseConfig baseConfig, long j2, ModelVector modelVector);

    public static final native int BaseConfig_frame_height__get(long j, BaseConfig baseConfig);

    public static final native void BaseConfig_frame_height__set(long j, BaseConfig baseConfig, int i);

    public static final native int BaseConfig_frame_width__get(long j, BaseConfig baseConfig);

    public static final native void BaseConfig_frame_width__set(long j, BaseConfig baseConfig, int i);

    public static final native boolean BaseConfig_is_rough_get(long j, BaseConfig baseConfig);

    public static final native void BaseConfig_is_rough_set(long j, BaseConfig baseConfig, boolean z);

    public static final native String BaseConfig_model_cache_dir__get(long j, BaseConfig baseConfig);

    public static final native void BaseConfig_model_cache_dir__set(long j, BaseConfig baseConfig, String str);

    public static final native long BaseConfig_model_name__get(long j, BaseConfig baseConfig);

    public static final native void BaseConfig_model_name__set(long j, BaseConfig baseConfig, long j2, ModelNameInfoVector modelNameInfoVector);

    public static final native String BaseConfig_platform__get(long j, BaseConfig baseConfig);

    public static final native void BaseConfig_platform__set(long j, BaseConfig baseConfig, String str);

    public static final native String BaseConfig_search_model_path__get(long j, BaseConfig baseConfig);

    public static final native void BaseConfig_search_model_path__set(long j, BaseConfig baseConfig, String str);

    public static final native float BaseConfig_similarity_threshold__get(long j, BaseConfig baseConfig);

    public static final native void BaseConfig_similarity_threshold__set(long j, BaseConfig baseConfig, float f);

    public static final native int BaseConfig_video_max_frame__get(long j, BaseConfig baseConfig);

    public static final native void BaseConfig_video_max_frame__set(long j, BaseConfig baseConfig, int i);

    public static final native long BoolVector_capacity(long j, BoolVector boolVector);

    public static final native void BoolVector_clear(long j, BoolVector boolVector);

    public static final native void BoolVector_doAdd__SWIG_0(long j, BoolVector boolVector, boolean z);

    public static final native void BoolVector_doAdd__SWIG_1(long j, BoolVector boolVector, int i, boolean z);

    public static final native boolean BoolVector_doGet(long j, BoolVector boolVector, int i);

    public static final native boolean BoolVector_doRemove(long j, BoolVector boolVector, int i);

    public static final native void BoolVector_doRemoveRange(long j, BoolVector boolVector, int i, int i2);

    public static final native boolean BoolVector_doSet(long j, BoolVector boolVector, int i, boolean z);

    public static final native int BoolVector_doSize(long j, BoolVector boolVector);

    public static final native boolean BoolVector_isEmpty(long j, BoolVector boolVector);

    public static final native void BoolVector_reserve(long j, BoolVector boolVector, long j2);

    public static final native long CalculateResolution(long j, ImageSize imageSize, long j2, ImageSize imageSize2);

    public static final native void CommonCallbackDelegate_Callback(long j, CommonCallbackDelegate commonCallbackDelegate, int i);

    public static final native void CommonCallbackDelegate_CallbackSwigExplicitCommonCallbackDelegate(long j, CommonCallbackDelegate commonCallbackDelegate, int i);

    public static final native void CommonCallbackDelegate_change_ownership(CommonCallbackDelegate commonCallbackDelegate, long j, boolean z);

    public static final native void CommonCallbackDelegate_director_connect(CommonCallbackDelegate commonCallbackDelegate, long j, boolean z, boolean z2);

    public static final native String DBPath(long j, BaseConfig baseConfig);

    public static final native long DBTableIndex();

    public static final native long DBTableList();

    public static final native long DBViewMomentDataAddColumn();

    public static final native long DecodeImageBufferVector_capacity(long j, DecodeImageBufferVector decodeImageBufferVector);

    public static final native void DecodeImageBufferVector_clear(long j, DecodeImageBufferVector decodeImageBufferVector);

    public static final native void DecodeImageBufferVector_doAdd__SWIG_0(long j, DecodeImageBufferVector decodeImageBufferVector, long j2, DecodeImageBuffer decodeImageBuffer);

    public static final native void DecodeImageBufferVector_doAdd__SWIG_1(long j, DecodeImageBufferVector decodeImageBufferVector, int i, long j2, DecodeImageBuffer decodeImageBuffer);

    public static final native long DecodeImageBufferVector_doGet(long j, DecodeImageBufferVector decodeImageBufferVector, int i);

    public static final native long DecodeImageBufferVector_doRemove(long j, DecodeImageBufferVector decodeImageBufferVector, int i);

    public static final native void DecodeImageBufferVector_doRemoveRange(long j, DecodeImageBufferVector decodeImageBufferVector, int i, int i2);

    public static final native long DecodeImageBufferVector_doSet(long j, DecodeImageBufferVector decodeImageBufferVector, int i, long j2, DecodeImageBuffer decodeImageBuffer);

    public static final native int DecodeImageBufferVector_doSize(long j, DecodeImageBufferVector decodeImageBufferVector);

    public static final native boolean DecodeImageBufferVector_isEmpty(long j, DecodeImageBufferVector decodeImageBufferVector);

    public static final native void DecodeImageBufferVector_reserve(long j, DecodeImageBufferVector decodeImageBufferVector, long j2);

    public static final native int DecodeImageBuffer_flipMode__get(long j, DecodeImageBuffer decodeImageBuffer);

    public static final native void DecodeImageBuffer_flipMode__set(long j, DecodeImageBuffer decodeImageBuffer, int i);

    public static final native int DecodeImageBuffer_format__get(long j, DecodeImageBuffer decodeImageBuffer);

    public static final native void DecodeImageBuffer_format__set(long j, DecodeImageBuffer decodeImageBuffer, int i);

    public static final native long DecodeImageBuffer_frame__get(long j, DecodeImageBuffer decodeImageBuffer);

    public static final native void DecodeImageBuffer_frame__set(long j, DecodeImageBuffer decodeImageBuffer, long j2);

    public static final native int DecodeImageBuffer_height__get(long j, DecodeImageBuffer decodeImageBuffer);

    public static final native void DecodeImageBuffer_height__set(long j, DecodeImageBuffer decodeImageBuffer, int i);

    public static final native void DecodeImageBuffer_recycle(long j, DecodeImageBuffer decodeImageBuffer);

    public static final native int DecodeImageBuffer_rotateMode__get(long j, DecodeImageBuffer decodeImageBuffer);

    public static final native void DecodeImageBuffer_rotateMode__set(long j, DecodeImageBuffer decodeImageBuffer, int i);

    public static final native void DecodeImageBuffer_setData(long j, DecodeImageBuffer decodeImageBuffer, byte[] bArr);

    public static final native int DecodeImageBuffer_width__get(long j, DecodeImageBuffer decodeImageBuffer);

    public static final native void DecodeImageBuffer_width__set(long j, DecodeImageBuffer decodeImageBuffer, int i);

    public static final native float DeviceInfo_battery__get(long j, DeviceInfo deviceInfo);

    public static final native void DeviceInfo_battery__set(long j, DeviceInfo deviceInfo, float f);

    public static final native float DeviceInfo_cpu_process_usage__get(long j, DeviceInfo deviceInfo);

    public static final native void DeviceInfo_cpu_process_usage__set(long j, DeviceInfo deviceInfo, float f);

    public static final native float DeviceInfo_cpu_usage__get(long j, DeviceInfo deviceInfo);

    public static final native void DeviceInfo_cpu_usage__set(long j, DeviceInfo deviceInfo, float f);

    public static final native float DeviceInfo_memory__get(long j, DeviceInfo deviceInfo);

    public static final native void DeviceInfo_memory__set(long j, DeviceInfo deviceInfo, float f);

    public static final native float DeviceInfo_memory_usage__get(long j, DeviceInfo deviceInfo);

    public static final native void DeviceInfo_memory_usage__set(long j, DeviceInfo deviceInfo, float f);

    public static final native float DeviceInfo_temp__get(long j, DeviceInfo deviceInfo);

    public static final native void DeviceInfo_temp__set(long j, DeviceInfo deviceInfo, float f);

    public static final native long DoubleVector_capacity(long j, DoubleVector doubleVector);

    public static final native void DoubleVector_clear(long j, DoubleVector doubleVector);

    public static final native void DoubleVector_doAdd__SWIG_0(long j, DoubleVector doubleVector, double d);

    public static final native void DoubleVector_doAdd__SWIG_1(long j, DoubleVector doubleVector, int i, double d);

    public static final native double DoubleVector_doGet(long j, DoubleVector doubleVector, int i);

    public static final native double DoubleVector_doRemove(long j, DoubleVector doubleVector, int i);

    public static final native void DoubleVector_doRemoveRange(long j, DoubleVector doubleVector, int i, int i2);

    public static final native double DoubleVector_doSet(long j, DoubleVector doubleVector, int i, double d);

    public static final native int DoubleVector_doSize(long j, DoubleVector doubleVector);

    public static final native boolean DoubleVector_isEmpty(long j, DoubleVector doubleVector);

    public static final native void DoubleVector_reserve(long j, DoubleVector doubleVector, long j2);

    public static final native long ExtraFrameDelegate_ExtraFrame(long j, ExtraFrameDelegate extraFrameDelegate, long j2);

    public static final native long ExtraFrameDelegate_ExtraFrameSwigExplicitExtraFrameDelegate(long j, ExtraFrameDelegate extraFrameDelegate, long j2);

    public static final native void ExtraFrameDelegate_change_ownership(ExtraFrameDelegate extraFrameDelegate, long j, boolean z);

    public static final native void ExtraFrameDelegate_director_connect(ExtraFrameDelegate extraFrameDelegate, long j, boolean z, boolean z2);

    public static final native long FaceClusterVector_capacity(long j, FaceClusterVector faceClusterVector);

    public static final native void FaceClusterVector_clear(long j, FaceClusterVector faceClusterVector);

    public static final native void FaceClusterVector_doAdd__SWIG_0(long j, FaceClusterVector faceClusterVector, long j2, FaceCluster faceCluster);

    public static final native void FaceClusterVector_doAdd__SWIG_1(long j, FaceClusterVector faceClusterVector, int i, long j2, FaceCluster faceCluster);

    public static final native long FaceClusterVector_doGet(long j, FaceClusterVector faceClusterVector, int i);

    public static final native long FaceClusterVector_doRemove(long j, FaceClusterVector faceClusterVector, int i);

    public static final native void FaceClusterVector_doRemoveRange(long j, FaceClusterVector faceClusterVector, int i, int i2);

    public static final native long FaceClusterVector_doSet(long j, FaceClusterVector faceClusterVector, int i, long j2, FaceCluster faceCluster);

    public static final native int FaceClusterVector_doSize(long j, FaceClusterVector faceClusterVector);

    public static final native boolean FaceClusterVector_isEmpty(long j, FaceClusterVector faceClusterVector);

    public static final native void FaceClusterVector_reserve(long j, FaceClusterVector faceClusterVector, long j2);

    public static final native long FaceCluster_asset_infos__get(long j, FaceCluster faceCluster);

    public static final native void FaceCluster_asset_infos__set(long j, FaceCluster faceCluster, long j2, FaceVector faceVector);

    public static final native long FaceCluster_cover_face__get(long j, FaceCluster faceCluster);

    public static final native void FaceCluster_cover_face__set(long j, FaceCluster faceCluster, long j2, Face face);

    public static final native int FaceCluster_id__get(long j, FaceCluster faceCluster);

    public static final native void FaceCluster_id__set(long j, FaceCluster faceCluster, int i);

    public static final native String FaceCluster_name__get(long j, FaceCluster faceCluster);

    public static final native void FaceCluster_name__set(long j, FaceCluster faceCluster, String str);

    public static final native int FaceFilter_max_face_in_per_asset__get(long j, FaceFilter faceFilter);

    public static final native void FaceFilter_max_face_in_per_asset__set(long j, FaceFilter faceFilter, int i);

    public static final native float FaceFilter_max_face_incomplete_prob_get(long j, FaceFilter faceFilter);

    public static final native void FaceFilter_max_face_incomplete_prob_set(long j, FaceFilter faceFilter, float f);

    public static final native float FaceFilter_max_face_occlusion_prob_get(long j, FaceFilter faceFilter);

    public static final native void FaceFilter_max_face_occlusion_prob_set(long j, FaceFilter faceFilter, float f);

    public static final native int FaceFilter_max_face_pitch_abs__get(long j, FaceFilter faceFilter);

    public static final native void FaceFilter_max_face_pitch_abs__set(long j, FaceFilter faceFilter, int i);

    public static final native float FaceFilter_max_face_proportion__get(long j, FaceFilter faceFilter);

    public static final native void FaceFilter_max_face_proportion__set(long j, FaceFilter faceFilter, float f);

    public static final native int FaceFilter_max_face_roll_abs__get(long j, FaceFilter faceFilter);

    public static final native void FaceFilter_max_face_roll_abs__set(long j, FaceFilter faceFilter, int i);

    public static final native int FaceFilter_max_face_yaw_abs__get(long j, FaceFilter faceFilter);

    public static final native void FaceFilter_max_face_yaw_abs__set(long j, FaceFilter faceFilter, int i);

    public static final native float FaceFilter_min_face_proportion__get(long j, FaceFilter faceFilter);

    public static final native void FaceFilter_min_face_proportion__set(long j, FaceFilter faceFilter, float f);

    public static final native float FaceFilter_min_real_face_prob_get(long j, FaceFilter faceFilter);

    public static final native void FaceFilter_min_real_face_prob_set(long j, FaceFilter faceFilter, float f);

    public static final native float FaceRect_height_get(long j, FaceRect faceRect);

    public static final native void FaceRect_height_set(long j, FaceRect faceRect, float f);

    public static final native float FaceRect_width_get(long j, FaceRect faceRect);

    public static final native void FaceRect_width_set(long j, FaceRect faceRect, float f);

    public static final native float FaceRect_x_get(long j, FaceRect faceRect);

    public static final native void FaceRect_x_set(long j, FaceRect faceRect, float f);

    public static final native float FaceRect_y_get(long j, FaceRect faceRect);

    public static final native void FaceRect_y_set(long j, FaceRect faceRect, float f);

    public static final native long FaceVector_capacity(long j, FaceVector faceVector);

    public static final native void FaceVector_clear(long j, FaceVector faceVector);

    public static final native void FaceVector_doAdd__SWIG_0(long j, FaceVector faceVector, long j2, Face face);

    public static final native void FaceVector_doAdd__SWIG_1(long j, FaceVector faceVector, int i, long j2, Face face);

    public static final native long FaceVector_doGet(long j, FaceVector faceVector, int i);

    public static final native long FaceVector_doRemove(long j, FaceVector faceVector, int i);

    public static final native void FaceVector_doRemoveRange(long j, FaceVector faceVector, int i, int i2);

    public static final native long FaceVector_doSet(long j, FaceVector faceVector, int i, long j2, Face face);

    public static final native int FaceVector_doSize(long j, FaceVector faceVector);

    public static final native boolean FaceVector_isEmpty(long j, FaceVector faceVector);

    public static final native void FaceVector_reserve(long j, FaceVector faceVector, long j2);

    public static final native long Face_GetFaceRect(long j, Face face);

    public static final native float Face_GetProportion(long j, Face face);

    public static final native boolean Face_IsMale(long j, Face face);

    public static final native float Face_age__get(long j, Face face);

    public static final native void Face_age__set(long j, Face face, float f);

    public static final native String Face_asset_id__get(long j, Face face);

    public static final native void Face_asset_id__set(long j, Face face, String str);

    public static final native float Face_attractive__get(long j, Face face);

    public static final native void Face_attractive__set(long j, Face face, float f);

    public static final native float Face_bottom__get(long j, Face face);

    public static final native void Face_bottom__set(long j, Face face, float f);

    public static final native float Face_boy_prob__get(long j, Face face);

    public static final native void Face_boy_prob__set(long j, Face face, float f);

    public static final native float Face_eye_dist__get(long j, Face face);

    public static final native void Face_eye_dist__set(long j, Face face, float f);

    public static final native long Face_face_id__get(long j, Face face);

    public static final native void Face_face_id__set(long j, Face face, long j2);

    public static final native float Face_face_incomplete_prob__get(long j, Face face);

    public static final native void Face_face_incomplete_prob__set(long j, Face face, float f);

    public static final native float Face_face_occlusion_prob__get(long j, Face face);

    public static final native void Face_face_occlusion_prob__set(long j, Face face, float f);

    public static final native long Face_features__get(long j, Face face);

    public static final native void Face_features__set(long j, Face face, long j2, FloatVector floatVector);

    public static final native long Face_frame__get(long j, Face face);

    public static final native void Face_frame__set(long j, Face face, long j2);

    public static final native float Face_happy_score__get(long j, Face face);

    public static final native void Face_happy_score__set(long j, Face face, float f);

    public static final native float Face_left__get(long j, Face face);

    public static final native void Face_left__set(long j, Face face, float f);

    public static final native float Face_pitch__get(long j, Face face);

    public static final native void Face_pitch__set(long j, Face face, float f);

    public static final native float Face_quality__get(long j, Face face);

    public static final native void Face_quality__set(long j, Face face, float f);

    public static final native float Face_real_face_prob__get(long j, Face face);

    public static final native void Face_real_face_prob__set(long j, Face face, float f);

    public static final native float Face_right__get(long j, Face face);

    public static final native void Face_right__set(long j, Face face, float f);

    public static final native float Face_roll__get(long j, Face face);

    public static final native void Face_roll__set(long j, Face face, float f);

    public static final native float Face_score__get(long j, Face face);

    public static final native void Face_score__set(long j, Face face, float f);

    public static final native float Face_top__get(long j, Face face);

    public static final native void Face_top__set(long j, Face face, float f);

    public static final native float Face_yaw__get(long j, Face face);

    public static final native void Face_yaw__set(long j, Face face, float f);

    public static final native long FloatVector_capacity(long j, FloatVector floatVector);

    public static final native void FloatVector_clear(long j, FloatVector floatVector);

    public static final native void FloatVector_doAdd__SWIG_0(long j, FloatVector floatVector, float f);

    public static final native void FloatVector_doAdd__SWIG_1(long j, FloatVector floatVector, int i, float f);

    public static final native float FloatVector_doGet(long j, FloatVector floatVector, int i);

    public static final native float FloatVector_doRemove(long j, FloatVector floatVector, int i);

    public static final native void FloatVector_doRemoveRange(long j, FloatVector floatVector, int i, int i2);

    public static final native float FloatVector_doSet(long j, FloatVector floatVector, int i, float f);

    public static final native int FloatVector_doSize(long j, FloatVector floatVector);

    public static final native boolean FloatVector_isEmpty(long j, FloatVector floatVector);

    public static final native void FloatVector_reserve(long j, FloatVector floatVector, long j2);

    public static final native String HandleScanResult_tag_result_get(long j, HandleScanResult handleScanResult);

    public static final native void HandleScanResult_tag_result_set(long j, HandleScanResult handleScanResult, String str);

    public static final native void ILAUpdateLoggerDelegate(long j, LoggerDelegate loggerDelegate);

    public static final native long ITMCreateScan__SWIG_0(long j, BaseConfig baseConfig, long j2, ModelDelegate modelDelegate, long j3);

    public static final native long ITMCreateScan__SWIG_1(long j, BaseConfig baseConfig, long j2, ModelDelegate modelDelegate);

    public static final native long ITMDecodeAssetDelegate_DecodeAsset(long j, ITMDecodeAssetDelegate iTMDecodeAssetDelegate, String str, String str2, int i, long j2, LongVector longVector, long j3, LongVector longVector2, int i2, int i3, boolean z);

    public static final native long ITMDecodeAssetDelegate_DecodeAssetSwigExplicitITMDecodeAssetDelegate(long j, ITMDecodeAssetDelegate iTMDecodeAssetDelegate, String str, String str2, int i, long j2, LongVector longVector, long j3, LongVector longVector2, int i2, int i3, boolean z);

    public static final native void ITMDecodeAssetDelegate_change_ownership(ITMDecodeAssetDelegate iTMDecodeAssetDelegate, long j, boolean z);

    public static final native void ITMDecodeAssetDelegate_director_connect(ITMDecodeAssetDelegate iTMDecodeAssetDelegate, long j, boolean z, boolean z2);

    public static final native long ITMHandleOriginScanResult(long j, ScanResultVector scanResultVector, int i, long j2, StringStringMap stringStringMap);

    public static final native void ITMHandleOriginScanResultInBeauty(long j, ScanResultVector scanResultVector, long j2, StringStringMap stringStringMap, long j3, HandleScanResult handleScanResult);

    public static final native void ITMHandleOriginScanResultInPixe(long j, ScanResultVector scanResultVector, long j2, StringStringMap stringStringMap, long j3, HandleScanResult handleScanResult);

    public static final native int ITMReadAssetLatLngDelegate_UpdateLatLng(long j, ITMReadAssetLatLngDelegate iTMReadAssetLatLngDelegate, int i, long j2, Asset asset);

    public static final native int ITMReadAssetLatLngDelegate_UpdateLatLngSwigExplicitITMReadAssetLatLngDelegate(long j, ITMReadAssetLatLngDelegate iTMReadAssetLatLngDelegate, int i, long j2, Asset asset);

    public static final native void ITMReadAssetLatLngDelegate_change_ownership(ITMReadAssetLatLngDelegate iTMReadAssetLatLngDelegate, long j, boolean z);

    public static final native void ITMReadAssetLatLngDelegate_director_connect(ITMReadAssetLatLngDelegate iTMReadAssetLatLngDelegate, long j, boolean z, boolean z2);

    public static final native String ITMScan_AddScanTask(long j, ITMScan iTMScan, long j2, AssetVector assetVector, long j3, ScanTaskConfig scanTaskConfig);

    public static final native String ITMScan_BeautifyRecognize(long j, ITMScan iTMScan, long j2, AssetVector assetVector, long j3, ScanTaskConfig scanTaskConfig, long j4, StringStringMap stringStringMap, long j5, ScanBeautifyDelegate scanBeautifyDelegate);

    public static final native int ITMScan_BeginScan(long j, ITMScan iTMScan);

    public static final native String ITMScan_CVRecognize(long j, ITMScan iTMScan, long j2, AssetVector assetVector, long j3, ScanTaskConfig scanTaskConfig, long j4, ScanProgressDelegate scanProgressDelegate, long j5, ScanFinishDelegate scanFinishDelegate);

    public static final native boolean ITMScan_CachedModels(long j, ITMScan iTMScan, long j2, ModelTypeSet modelTypeSet);

    public static final native int ITMScan_CancelAllTask(long j, ITMScan iTMScan);

    public static final native int ITMScan_CancelTask(long j, ITMScan iTMScan, String str);

    public static final native int ITMScan_DeleteAsset(long j, ITMScan iTMScan, long j2, StringVector stringVector);

    public static final native void ITMScan_DownloadCommonModels(long j, ITMScan iTMScan);

    public static final native void ITMScan_DownloadModels__SWIG_0(long j, ITMScan iTMScan);

    public static final native void ITMScan_DownloadModels__SWIG_1(long j, ITMScan iTMScan, long j2, ModelTypeSet modelTypeSet, long j3, CommonCallbackDelegate commonCallbackDelegate);

    public static final native long ITMScan_FilterSimilarity(long j, ITMScan iTMScan, long j2, StringVector stringVector, float f);

    public static final native void ITMScan_HandleMemoryWaring(long j, ITMScan iTMScan);

    public static final native void ITMScan_ILAUpdateDecodeAsset(long j, ITMScan iTMScan, long j2, ITMDecodeAssetDelegate iTMDecodeAssetDelegate);

    public static final native void ITMScan_InitAlgorithm(long j, ITMScan iTMScan, long j2, ModelTypeSet modelTypeSet);

    public static final native int ITMScan_PauseAllTask(long j, ITMScan iTMScan);

    public static final native int ITMScan_PauseTask(long j, ITMScan iTMScan, String str);

    public static final native long ITMScan_QueryAsset(long j, ITMScan iTMScan, long j2, StringVector stringVector);

    public static final native long ITMScan_QueryAssetIdsByTagId(long j, ITMScan iTMScan, String str, int i);

    public static final native String ITMScan_QueryModelVersion(long j, ITMScan iTMScan, int i);

    public static final native int ITMScan_QueryScanAssetsNum(long j, ITMScan iTMScan);

    public static final native double ITMScan_QueryScanCoverage(long j, ITMScan iTMScan);

    public static final native long ITMScan_QueryScanResult__SWIG_0(long j, ITMScan iTMScan, long j2, StringVector stringVector, long j3);

    public static final native long ITMScan_QueryScanResult__SWIG_1(long j, ITMScan iTMScan, long j2, StringVector stringVector);

    public static final native long ITMScan_QuerySimilariCluster(long j, ITMScan iTMScan);

    public static final native double ITMScan_QuerySpecifyAlgorithmCoverage(long j, ITMScan iTMScan, long j2, ModelTypeSet modelTypeSet);

    public static final native long ITMScan_QueryTag__SWIG_0(long j, ITMScan iTMScan, int i, int i2);

    public static final native long ITMScan_QueryTag__SWIG_1(long j, ITMScan iTMScan, int i);

    public static final native long ITMScan_QueryTag__SWIG_2(long j, ITMScan iTMScan, long j2, StringVector stringVector, int i);

    public static final native double ITMScan_QueryUnrecognizedRatio(long j, ITMScan iTMScan, int i);

    public static final native void ITMScan_ReInitBachSystem(long j, ITMScan iTMScan);

    public static final native void ITMScan_ReleaseAlgorithm(long j, ITMScan iTMScan, long j2, ModelTypeSet modelTypeSet);

    public static final native void ITMScan_ReportScanCountDistinguishModelByScene(long j, ITMScan iTMScan, int i);

    public static final native int ITMScan_ResumeAllTask(long j, ITMScan iTMScan);

    public static final native int ITMScan_ResumeTask(long j, ITMScan iTMScan, String str);

    public static final native void ITMScan_SyncData(long j, ITMScan iTMScan, long j2, StringSet stringSet);

    public static final native boolean ITMScan_TriggerFaceCluster(long j, ITMScan iTMScan);

    public static final native int ITMScan_UpdateAsset(long j, ITMScan iTMScan, long j2, AssetVector assetVector);

    public static final native void ITMScan_UpdateDecodeAsset(long j, ITMScan iTMScan, long j2, ITMDecodeAssetDelegate iTMDecodeAssetDelegate);

    public static final native void ITMScan_UpdateLogLevel(long j, ITMScan iTMScan, int i);

    public static final native void ITMScan_UpdateScanAssetTotal(long j, ITMScan iTMScan, int i);

    public static final native void ITMScan_UpdateThresholdValue(long j, ITMScan iTMScan, long j2, DeviceInfo deviceInfo);

    public static final native void ITMUpdateLoggerDelegate(long j, LoggerDelegate loggerDelegate);

    public static final native int ImageSize_height__get(long j, ImageSize imageSize);

    public static final native void ImageSize_height__set(long j, ImageSize imageSize, int i);

    public static final native int ImageSize_width__get(long j, ImageSize imageSize);

    public static final native void ImageSize_width__set(long j, ImageSize imageSize, int i);

    public static final native int IntVectorStringMap_Iterator_getKey(long j, IntVectorStringMap.Iterator iterator);

    public static final native long IntVectorStringMap_Iterator_getNextUnchecked(long j, IntVectorStringMap.Iterator iterator);

    public static final native long IntVectorStringMap_Iterator_getValue(long j, IntVectorStringMap.Iterator iterator);

    public static final native boolean IntVectorStringMap_Iterator_isNot(long j, IntVectorStringMap.Iterator iterator, long j2, IntVectorStringMap.Iterator iterator2);

    public static final native void IntVectorStringMap_Iterator_setValue(long j, IntVectorStringMap.Iterator iterator, long j2, StringVector stringVector);

    public static final native long IntVectorStringMap_begin(long j, IntVectorStringMap intVectorStringMap);

    public static final native void IntVectorStringMap_clear(long j, IntVectorStringMap intVectorStringMap);

    public static final native boolean IntVectorStringMap_containsImpl(long j, IntVectorStringMap intVectorStringMap, int i);

    public static final native long IntVectorStringMap_end(long j, IntVectorStringMap intVectorStringMap);

    public static final native long IntVectorStringMap_find(long j, IntVectorStringMap intVectorStringMap, int i);

    public static final native boolean IntVectorStringMap_isEmpty(long j, IntVectorStringMap intVectorStringMap);

    public static final native void IntVectorStringMap_putUnchecked(long j, IntVectorStringMap intVectorStringMap, int i, long j2, StringVector stringVector);

    public static final native void IntVectorStringMap_removeUnchecked(long j, IntVectorStringMap intVectorStringMap, long j2, IntVectorStringMap.Iterator iterator);

    public static final native int IntVectorStringMap_sizeImpl(long j, IntVectorStringMap intVectorStringMap);

    public static final native long IntVector_capacity(long j, IntVector intVector);

    public static final native void IntVector_clear(long j, IntVector intVector);

    public static final native void IntVector_doAdd__SWIG_0(long j, IntVector intVector, int i);

    public static final native void IntVector_doAdd__SWIG_1(long j, IntVector intVector, int i, int i2);

    public static final native int IntVector_doGet(long j, IntVector intVector, int i);

    public static final native int IntVector_doRemove(long j, IntVector intVector, int i);

    public static final native void IntVector_doRemoveRange(long j, IntVector intVector, int i, int i2);

    public static final native int IntVector_doSet(long j, IntVector intVector, int i, int i2);

    public static final native int IntVector_doSize(long j, IntVector intVector);

    public static final native boolean IntVector_isEmpty(long j, IntVector intVector);

    public static final native void IntVector_reserve(long j, IntVector intVector, long j2);

    public static final native long LocationClusterVector_capacity(long j, LocationClusterVector locationClusterVector);

    public static final native void LocationClusterVector_clear(long j, LocationClusterVector locationClusterVector);

    public static final native void LocationClusterVector_doAdd__SWIG_0(long j, LocationClusterVector locationClusterVector, long j2, LocationCluster locationCluster);

    public static final native void LocationClusterVector_doAdd__SWIG_1(long j, LocationClusterVector locationClusterVector, int i, long j2, LocationCluster locationCluster);

    public static final native long LocationClusterVector_doGet(long j, LocationClusterVector locationClusterVector, int i);

    public static final native long LocationClusterVector_doRemove(long j, LocationClusterVector locationClusterVector, int i);

    public static final native void LocationClusterVector_doRemoveRange(long j, LocationClusterVector locationClusterVector, int i, int i2);

    public static final native long LocationClusterVector_doSet(long j, LocationClusterVector locationClusterVector, int i, long j2, LocationCluster locationCluster);

    public static final native int LocationClusterVector_doSize(long j, LocationClusterVector locationClusterVector);

    public static final native boolean LocationClusterVector_isEmpty(long j, LocationClusterVector locationClusterVector);

    public static final native void LocationClusterVector_reserve(long j, LocationClusterVector locationClusterVector, long j2);

    public static final native long LocationCluster_asset_ids__get(long j, LocationCluster locationCluster);

    public static final native void LocationCluster_asset_ids__set(long j, LocationCluster locationCluster, long j2, StringVector stringVector);

    public static final native long LocationCluster_cover_asset__get(long j, LocationCluster locationCluster);

    public static final native void LocationCluster_cover_asset__set(long j, LocationCluster locationCluster, long j2, Asset asset);

    public static final native String LocationCluster_name__get(long j, LocationCluster locationCluster);

    public static final native void LocationCluster_name__set(long j, LocationCluster locationCluster, String str);

    public static final native String LocationItem_asci_name__get(long j, LocationItem locationItem);

    public static final native void LocationItem_asci_name__set(long j, LocationItem locationItem, String str);

    public static final native int LocationItem_distance__get(long j, LocationItem locationItem);

    public static final native void LocationItem_distance__set(long j, LocationItem locationItem, int i);

    public static final native String LocationItem_id__get(long j, LocationItem locationItem);

    public static final native void LocationItem_id__set(long j, LocationItem locationItem, String str);

    public static final native String LocationItem_local_id__get(long j, LocationItem locationItem);

    public static final native void LocationItem_local_id__set(long j, LocationItem locationItem, String str);

    public static final native String LocationItem_name__get(long j, LocationItem locationItem);

    public static final native void LocationItem_name__set(long j, LocationItem locationItem, String str);

    public static final native int LocationItem_type__get(long j, LocationItem locationItem);

    public static final native void LocationItem_type__set(long j, LocationItem locationItem, int i);

    public static final native String LocationItem_type_code__get(long j, LocationItem locationItem);

    public static final native void LocationItem_type_code__set(long j, LocationItem locationItem, String str);

    public static final native void LoggerDelegate_Log(long j, LoggerDelegate loggerDelegate, int i, String str, String str2);

    public static final native void LoggerDelegate_change_ownership(LoggerDelegate loggerDelegate, long j, boolean z);

    public static final native void LoggerDelegate_director_connect(LoggerDelegate loggerDelegate, long j, boolean z, boolean z2);

    public static final native void Logger_Log(int i, String str, String str2);

    public static final native String Logger_LogSeverityTo_String(int i);

    public static final native void Logger_UpdateLogLevel(long j, Logger logger, int i);

    public static final native void Logger_function_log(long j, Logger logger, long j2, LoggerDelegate loggerDelegate);

    public static final native void Logger_ila_function_log(long j, Logger logger, long j2, LoggerDelegate loggerDelegate);

    public static final native long Logger_instance();

    public static final native long LongVector_capacity(long j, LongVector longVector);

    public static final native void LongVector_clear(long j, LongVector longVector);

    public static final native void LongVector_doAdd__SWIG_0(long j, LongVector longVector, long j2);

    public static final native void LongVector_doAdd__SWIG_1(long j, LongVector longVector, int i, long j2);

    public static final native long LongVector_doGet(long j, LongVector longVector, int i);

    public static final native long LongVector_doRemove(long j, LongVector longVector, int i);

    public static final native void LongVector_doRemoveRange(long j, LongVector longVector, int i, int i2);

    public static final native long LongVector_doSet(long j, LongVector longVector, int i, long j2);

    public static final native int LongVector_doSize(long j, LongVector longVector);

    public static final native boolean LongVector_isEmpty(long j, LongVector longVector);

    public static final native void LongVector_reserve(long j, LongVector longVector, long j2);

    public static final native void ModelDelegate_DownloadModels(long j, ModelDelegate modelDelegate, long j2, ModelVector modelVector, long j3, ModelDownloadCallback modelDownloadCallback);

    public static final native long ModelDelegate_JudgeUpdateAlgorithm(long j, ModelDelegate modelDelegate, long j2, ModelVector modelVector, long j3, ModelVector modelVector2);

    public static final native long ModelDelegate_ModelInfos(long j, ModelDelegate modelDelegate);

    public static final native void ModelDelegate_PreloadModels(long j, ModelDelegate modelDelegate, String str, long j2, ModelNameInfoVector modelNameInfoVector);

    public static final native int ModelDelegate_VerifyIntegrity(long j, ModelDelegate modelDelegate);

    public static final native void ModelDelegate_change_ownership(ModelDelegate modelDelegate, long j, boolean z);

    public static final native void ModelDelegate_director_connect(ModelDelegate modelDelegate, long j, boolean z, boolean z2);

    public static final native void ModelDownloadCallback_Callback(long j, ModelDownloadCallback modelDownloadCallback, int i, long j2, ModelVector modelVector, boolean z);

    public static final native long ModelNameInfoVector_capacity(long j, ModelNameInfoVector modelNameInfoVector);

    public static final native void ModelNameInfoVector_clear(long j, ModelNameInfoVector modelNameInfoVector);

    public static final native void ModelNameInfoVector_doAdd__SWIG_0(long j, ModelNameInfoVector modelNameInfoVector, long j2, ModelNameInfo modelNameInfo);

    public static final native void ModelNameInfoVector_doAdd__SWIG_1(long j, ModelNameInfoVector modelNameInfoVector, int i, long j2, ModelNameInfo modelNameInfo);

    public static final native long ModelNameInfoVector_doGet(long j, ModelNameInfoVector modelNameInfoVector, int i);

    public static final native long ModelNameInfoVector_doRemove(long j, ModelNameInfoVector modelNameInfoVector, int i);

    public static final native void ModelNameInfoVector_doRemoveRange(long j, ModelNameInfoVector modelNameInfoVector, int i, int i2);

    public static final native long ModelNameInfoVector_doSet(long j, ModelNameInfoVector modelNameInfoVector, int i, long j2, ModelNameInfo modelNameInfo);

    public static final native int ModelNameInfoVector_doSize(long j, ModelNameInfoVector modelNameInfoVector);

    public static final native boolean ModelNameInfoVector_isEmpty(long j, ModelNameInfoVector modelNameInfoVector);

    public static final native void ModelNameInfoVector_reserve(long j, ModelNameInfoVector modelNameInfoVector, long j2);

    public static final native String ModelNameInfo_model_name__get(long j, ModelNameInfo modelNameInfo);

    public static final native void ModelNameInfo_model_name__set(long j, ModelNameInfo modelNameInfo, String str);

    public static final native int ModelNameInfo_model_type__get(long j, ModelNameInfo modelNameInfo);

    public static final native void ModelNameInfo_model_type__set(long j, ModelNameInfo modelNameInfo, int i);

    public static final native int ModelTypeSet_Iterator_derefUnchecked(long j, ModelTypeSet.Iterator iterator);

    public static final native void ModelTypeSet_Iterator_incrementUnchecked(long j, ModelTypeSet.Iterator iterator);

    public static final native boolean ModelTypeSet_Iterator_isNot(long j, ModelTypeSet.Iterator iterator, long j2, ModelTypeSet.Iterator iterator2);

    public static final native boolean ModelTypeSet_addImpl(long j, ModelTypeSet modelTypeSet, int i);

    public static final native long ModelTypeSet_begin(long j, ModelTypeSet modelTypeSet);

    public static final native void ModelTypeSet_clear(long j, ModelTypeSet modelTypeSet);

    public static final native boolean ModelTypeSet_containsImpl(long j, ModelTypeSet modelTypeSet, int i);

    public static final native long ModelTypeSet_end(long j, ModelTypeSet modelTypeSet);

    public static final native boolean ModelTypeSet_hasNextImpl(long j, ModelTypeSet modelTypeSet, long j2, ModelTypeSet.Iterator iterator);

    public static final native boolean ModelTypeSet_isEmpty(long j, ModelTypeSet modelTypeSet);

    public static final native boolean ModelTypeSet_removeImpl(long j, ModelTypeSet modelTypeSet, int i);

    public static final native int ModelTypeSet_sizeImpl(long j, ModelTypeSet modelTypeSet);

    public static final native long ModelVector_capacity(long j, ModelVector modelVector);

    public static final native void ModelVector_clear(long j, ModelVector modelVector);

    public static final native void ModelVector_doAdd__SWIG_0(long j, ModelVector modelVector, long j2, Model model);

    public static final native void ModelVector_doAdd__SWIG_1(long j, ModelVector modelVector, int i, long j2, Model model);

    public static final native long ModelVector_doGet(long j, ModelVector modelVector, int i);

    public static final native long ModelVector_doRemove(long j, ModelVector modelVector, int i);

    public static final native void ModelVector_doRemoveRange(long j, ModelVector modelVector, int i, int i2);

    public static final native long ModelVector_doSet(long j, ModelVector modelVector, int i, long j2, Model model);

    public static final native int ModelVector_doSize(long j, ModelVector modelVector);

    public static final native boolean ModelVector_isEmpty(long j, ModelVector modelVector);

    public static final native void ModelVector_reserve(long j, ModelVector modelVector, long j2);

    public static final native String Model_md5__get(long j, Model model);

    public static final native void Model_md5__set(long j, Model model, String str);

    public static final native String Model_model_file_path__get(long j, Model model);

    public static final native void Model_model_file_path__set(long j, Model model, String str);

    public static final native String Model_model_name__get(long j, Model model);

    public static final native void Model_model_name__set(long j, Model model, String str);

    public static final native int Model_model_type__get(long j, Model model);

    public static final native void Model_model_type__set(long j, Model model, int i);

    public static final native void MonitorDelegate_Monitor(long j, MonitorDelegate monitorDelegate, String str, long j2, ValudeWrapperVector valudeWrapperVector, long j3, ValudeWrapperVector valudeWrapperVector2, long j4, ValudeWrapperVector valudeWrapperVector3);

    public static final native void MonitorDelegate_change_ownership(MonitorDelegate monitorDelegate, long j, boolean z);

    public static final native void MonitorDelegate_director_connect(MonitorDelegate monitorDelegate, long j, boolean z, boolean z2);

    public static final native void ReleaseScan();

    public static final native void ScanBeautifyDelegate_OneClickFinish(long j, ScanBeautifyDelegate scanBeautifyDelegate, int i, String str, long j2, StringIntMap stringIntMap);

    public static final native void ScanBeautifyDelegate_OneClickFinishSwigExplicitScanBeautifyDelegate(long j, ScanBeautifyDelegate scanBeautifyDelegate, int i, String str, long j2, StringIntMap stringIntMap);

    public static final native void ScanBeautifyDelegate_OneClickProgress(long j, ScanBeautifyDelegate scanBeautifyDelegate, int i, int i2, int i3, long j2, Asset asset, long j3, ScanResult scanResult, boolean z, boolean z2);

    public static final native void ScanBeautifyDelegate_OneClickProgressSwigExplicitScanBeautifyDelegate(long j, ScanBeautifyDelegate scanBeautifyDelegate, int i, int i2, int i3, long j2, Asset asset, long j3, ScanResult scanResult, boolean z, boolean z2);

    public static final native void ScanBeautifyDelegate_change_ownership(ScanBeautifyDelegate scanBeautifyDelegate, long j, boolean z);

    public static final native void ScanBeautifyDelegate_director_connect(ScanBeautifyDelegate scanBeautifyDelegate, long j, boolean z, boolean z2);

    public static final native void ScanFinishDelegate_Finish(long j, ScanFinishDelegate scanFinishDelegate, int i, long j2, StringVector stringVector, long j3, StringIntMap stringIntMap);

    public static final native void ScanFinishDelegate_FinishSwigExplicitScanFinishDelegate(long j, ScanFinishDelegate scanFinishDelegate, int i, long j2, StringVector stringVector, long j3, StringIntMap stringIntMap);

    public static final native void ScanFinishDelegate_change_ownership(ScanFinishDelegate scanFinishDelegate, long j, boolean z);

    public static final native void ScanFinishDelegate_director_connect(ScanFinishDelegate scanFinishDelegate, long j, boolean z, boolean z2);

    public static final native void ScanProgressDelegate_Progress(long j, ScanProgressDelegate scanProgressDelegate, int i, int i2, int i3, long j2, Asset asset, long j3, ScanResult scanResult, boolean z, boolean z2);

    public static final native void ScanProgressDelegate_ProgressSwigExplicitScanProgressDelegate(long j, ScanProgressDelegate scanProgressDelegate, int i, int i2, int i3, long j2, Asset asset, long j3, ScanResult scanResult, boolean z, boolean z2);

    public static final native void ScanProgressDelegate_change_ownership(ScanProgressDelegate scanProgressDelegate, long j, boolean z);

    public static final native void ScanProgressDelegate_director_connect(ScanProgressDelegate scanProgressDelegate, long j, boolean z, boolean z2);

    public static final native long ScanResultVector_capacity(long j, ScanResultVector scanResultVector);

    public static final native void ScanResultVector_clear(long j, ScanResultVector scanResultVector);

    public static final native void ScanResultVector_doAdd__SWIG_0(long j, ScanResultVector scanResultVector, long j2, ScanResult scanResult);

    public static final native void ScanResultVector_doAdd__SWIG_1(long j, ScanResultVector scanResultVector, int i, long j2, ScanResult scanResult);

    public static final native long ScanResultVector_doGet(long j, ScanResultVector scanResultVector, int i);

    public static final native long ScanResultVector_doRemove(long j, ScanResultVector scanResultVector, int i);

    public static final native void ScanResultVector_doRemoveRange(long j, ScanResultVector scanResultVector, int i, int i2);

    public static final native long ScanResultVector_doSet(long j, ScanResultVector scanResultVector, int i, long j2, ScanResult scanResult);

    public static final native int ScanResultVector_doSize(long j, ScanResultVector scanResultVector);

    public static final native boolean ScanResultVector_isEmpty(long j, ScanResultVector scanResultVector);

    public static final native void ScanResultVector_reserve(long j, ScanResultVector scanResultVector, long j2);

    public static final native String ScanResult_asset_id__get(long j, ScanResult scanResult);

    public static final native void ScanResult_asset_id__set(long j, ScanResult scanResult, String str);

    public static final native boolean ScanResult_big_leader__get(long j, ScanResult scanResult);

    public static final native void ScanResult_big_leader__set(long j, ScanResult scanResult, boolean z);

    public static final native long ScanResult_clip128_30m_normal__get(long j, ScanResult scanResult);

    public static final native void ScanResult_clip128_30m_normal__set(long j, ScanResult scanResult, long j2, FloatVector floatVector);

    public static final native long ScanResult_clip128_normal__get(long j, ScanResult scanResult);

    public static final native void ScanResult_clip128_normal__set(long j, ScanResult scanResult, long j2, DoubleVector doubleVector);

    public static final native float ScanResult_face_score__get(long j, ScanResult scanResult);

    public static final native void ScanResult_face_score__set(long j, ScanResult scanResult, float f);

    public static final native long ScanResult_faces__get(long j, ScanResult scanResult);

    public static final native void ScanResult_faces__set(long j, ScanResult scanResult, long j2, FaceVector faceVector);

    public static final native long ScanResult_frame__get(long j, ScanResult scanResult);

    public static final native void ScanResult_frame__set(long j, ScanResult scanResult, long j2);

    public static final native float ScanResult_meanless_score__get(long j, ScanResult scanResult);

    public static final native void ScanResult_meanless_score__set(long j, ScanResult scanResult, float f);

    public static final native long ScanResult_models_scanned__get(long j, ScanResult scanResult);

    public static final native void ScanResult_models_scanned__set(long j, ScanResult scanResult, long j2, ModelTypeSet modelTypeSet);

    public static final native boolean ScanResult_porn__get(long j, ScanResult scanResult);

    public static final native void ScanResult_porn__set(long j, ScanResult scanResult, boolean z);

    public static final native float ScanResult_portrait_score__get(long j, ScanResult scanResult);

    public static final native void ScanResult_portrait_score__set(long j, ScanResult scanResult, float f);

    public static final native float ScanResult_quality_score__get(long j, ScanResult scanResult);

    public static final native void ScanResult_quality_score__set(long j, ScanResult scanResult, float f);

    public static final native float ScanResult_score__get(long j, ScanResult scanResult);

    public static final native void ScanResult_score__set(long j, ScanResult scanResult, float f);

    public static final native float ScanResult_sharpness_score__get(long j, ScanResult scanResult);

    public static final native void ScanResult_sharpness_score__set(long j, ScanResult scanResult, float f);

    public static final native long ScanResult_skeletons__get(long j, ScanResult scanResult);

    public static final native void ScanResult_skeletons__set(long j, ScanResult scanResult, long j2, SkeletonVector skeletonVector);

    public static final native long ScanResult_tags__get(long j, ScanResult scanResult);

    public static final native void ScanResult_tags__set(long j, ScanResult scanResult, long j2, TagVector tagVector);

    public static final native float ScanResult_vida_score__get(long j, ScanResult scanResult);

    public static final native void ScanResult_vida_score__set(long j, ScanResult scanResult, float f);

    public static final native long ScanTaskConfig_cur_asset_ids__get(long j, ScanTaskConfig scanTaskConfig);

    public static final native void ScanTaskConfig_cur_asset_ids__set(long j, ScanTaskConfig scanTaskConfig, long j2, StringSet stringSet);

    public static final native long ScanTaskConfig_extra_frame__get(long j, ScanTaskConfig scanTaskConfig);

    public static final native void ScanTaskConfig_extra_frame__set(long j, ScanTaskConfig scanTaskConfig, long j2, ExtraFrameDelegate extraFrameDelegate);

    public static final native long ScanTaskConfig_model_type__get(long j, ScanTaskConfig scanTaskConfig);

    public static final native void ScanTaskConfig_model_type__set(long j, ScanTaskConfig scanTaskConfig, long j2, ShortSet shortSet);

    public static final native boolean ScanTaskConfig_parse_asset_location__get(long j, ScanTaskConfig scanTaskConfig);

    public static final native void ScanTaskConfig_parse_asset_location__set(long j, ScanTaskConfig scanTaskConfig, boolean z);

    public static final native int ScanTaskConfig_priority__get(long j, ScanTaskConfig scanTaskConfig);

    public static final native void ScanTaskConfig_priority__set(long j, ScanTaskConfig scanTaskConfig, int i);

    public static final native boolean ScanTaskConfig_save_db__get(long j, ScanTaskConfig scanTaskConfig);

    public static final native void ScanTaskConfig_save_db__set(long j, ScanTaskConfig scanTaskConfig, boolean z);

    public static final native int ScanTaskConfig_scene__get(long j, ScanTaskConfig scanTaskConfig);

    public static final native void ScanTaskConfig_scene__set(long j, ScanTaskConfig scanTaskConfig, int i);

    public static final native boolean ScanTaskConfig_skip_scan_asset__get(long j, ScanTaskConfig scanTaskConfig);

    public static final native void ScanTaskConfig_skip_scan_asset__set(long j, ScanTaskConfig scanTaskConfig, boolean z);

    public static final native boolean ScanTaskConfig_strategy__get(long j, ScanTaskConfig scanTaskConfig);

    public static final native void ScanTaskConfig_strategy__set(long j, ScanTaskConfig scanTaskConfig, boolean z);

    public static final native boolean ScanTaskConfig_sync_asset__get(long j, ScanTaskConfig scanTaskConfig);

    public static final native void ScanTaskConfig_sync_asset__set(long j, ScanTaskConfig scanTaskConfig, boolean z);

    public static final native String ScanTaskConfig_task_id__get(long j, ScanTaskConfig scanTaskConfig);

    public static final native void ScanTaskConfig_task_id__set(long j, ScanTaskConfig scanTaskConfig, String str);

    public static final native long SearchFilter_exInclude_tags_get(long j, SearchFilter searchFilter);

    public static final native void SearchFilter_exInclude_tags_set(long j, SearchFilter searchFilter, long j2, IntVectorStringMap intVectorStringMap);

    public static final native long SearchFilter_face_filter__get(long j, SearchFilter searchFilter);

    public static final native void SearchFilter_face_filter__set(long j, SearchFilter searchFilter, long j2, FaceFilter faceFilter);

    public static final native long SearchFilter_filter_asset_types__get(long j, SearchFilter searchFilter);

    public static final native void SearchFilter_filter_asset_types__set(long j, SearchFilter searchFilter, long j2, AssetMediaTypeSet assetMediaTypeSet);

    public static final native long SearchFilter_filter_ids__get(long j, SearchFilter searchFilter);

    public static final native void SearchFilter_filter_ids__set(long j, SearchFilter searchFilter, long j2, StringSet stringSet);

    public static final native long SearchFilter_include_tags_get(long j, SearchFilter searchFilter);

    public static final native void SearchFilter_include_tags_set(long j, SearchFilter searchFilter, long j2, IntVectorStringMap intVectorStringMap);

    public static final native float SearchFilter_max_aspect_ratio__get(long j, SearchFilter searchFilter);

    public static final native void SearchFilter_max_aspect_ratio__set(long j, SearchFilter searchFilter, float f);

    public static final native long SearchFilter_max_height__get(long j, SearchFilter searchFilter);

    public static final native void SearchFilter_max_height__set(long j, SearchFilter searchFilter, long j2);

    public static final native long SearchFilter_max_width__get(long j, SearchFilter searchFilter);

    public static final native void SearchFilter_max_width__set(long j, SearchFilter searchFilter, long j2);

    public static final native float SearchFilter_min_aspect_ratio__get(long j, SearchFilter searchFilter);

    public static final native void SearchFilter_min_aspect_ratio__set(long j, SearchFilter searchFilter, float f);

    public static final native long SearchFilter_min_height__get(long j, SearchFilter searchFilter);

    public static final native void SearchFilter_min_height__set(long j, SearchFilter searchFilter, long j2);

    public static final native float SearchFilter_min_sharpness_score_get(long j, SearchFilter searchFilter);

    public static final native void SearchFilter_min_sharpness_score_set(long j, SearchFilter searchFilter, float f);

    public static final native long SearchFilter_min_width__get(long j, SearchFilter searchFilter);

    public static final native void SearchFilter_min_width__set(long j, SearchFilter searchFilter, long j2);

    public static final native int SearchFilter_page_count__get(long j, SearchFilter searchFilter);

    public static final native void SearchFilter_page_count__set(long j, SearchFilter searchFilter, int i);

    public static final native int SearchFilter_page_offset__get(long j, SearchFilter searchFilter);

    public static final native void SearchFilter_page_offset__set(long j, SearchFilter searchFilter, int i);

    public static final native short ShortSet_Iterator_derefUnchecked(long j, ShortSet.Iterator iterator);

    public static final native void ShortSet_Iterator_incrementUnchecked(long j, ShortSet.Iterator iterator);

    public static final native boolean ShortSet_Iterator_isNot(long j, ShortSet.Iterator iterator, long j2, ShortSet.Iterator iterator2);

    public static final native boolean ShortSet_addImpl(long j, ShortSet shortSet, short s);

    public static final native long ShortSet_begin(long j, ShortSet shortSet);

    public static final native void ShortSet_clear(long j, ShortSet shortSet);

    public static final native boolean ShortSet_containsImpl(long j, ShortSet shortSet, short s);

    public static final native long ShortSet_end(long j, ShortSet shortSet);

    public static final native boolean ShortSet_hasNextImpl(long j, ShortSet shortSet, long j2, ShortSet.Iterator iterator);

    public static final native boolean ShortSet_isEmpty(long j, ShortSet shortSet);

    public static final native boolean ShortSet_removeImpl(long j, ShortSet shortSet, short s);

    public static final native int ShortSet_sizeImpl(long j, ShortSet shortSet);

    public static final native long ShortVector_capacity(long j, ShortVector shortVector);

    public static final native void ShortVector_clear(long j, ShortVector shortVector);

    public static final native void ShortVector_doAdd__SWIG_0(long j, ShortVector shortVector, short s);

    public static final native void ShortVector_doAdd__SWIG_1(long j, ShortVector shortVector, int i, short s);

    public static final native short ShortVector_doGet(long j, ShortVector shortVector, int i);

    public static final native short ShortVector_doRemove(long j, ShortVector shortVector, int i);

    public static final native void ShortVector_doRemoveRange(long j, ShortVector shortVector, int i, int i2);

    public static final native short ShortVector_doSet(long j, ShortVector shortVector, int i, short s);

    public static final native int ShortVector_doSize(long j, ShortVector shortVector);

    public static final native boolean ShortVector_isEmpty(long j, ShortVector shortVector);

    public static final native void ShortVector_reserve(long j, ShortVector shortVector, long j2);

    public static final native long SkeletonCoordinateVector_capacity(long j, SkeletonCoordinateVector skeletonCoordinateVector);

    public static final native void SkeletonCoordinateVector_clear(long j, SkeletonCoordinateVector skeletonCoordinateVector);

    public static final native void SkeletonCoordinateVector_doAdd__SWIG_0(long j, SkeletonCoordinateVector skeletonCoordinateVector, long j2, SkeletonCoordinate skeletonCoordinate);

    public static final native void SkeletonCoordinateVector_doAdd__SWIG_1(long j, SkeletonCoordinateVector skeletonCoordinateVector, int i, long j2, SkeletonCoordinate skeletonCoordinate);

    public static final native long SkeletonCoordinateVector_doGet(long j, SkeletonCoordinateVector skeletonCoordinateVector, int i);

    public static final native long SkeletonCoordinateVector_doRemove(long j, SkeletonCoordinateVector skeletonCoordinateVector, int i);

    public static final native void SkeletonCoordinateVector_doRemoveRange(long j, SkeletonCoordinateVector skeletonCoordinateVector, int i, int i2);

    public static final native long SkeletonCoordinateVector_doSet(long j, SkeletonCoordinateVector skeletonCoordinateVector, int i, long j2, SkeletonCoordinate skeletonCoordinate);

    public static final native int SkeletonCoordinateVector_doSize(long j, SkeletonCoordinateVector skeletonCoordinateVector);

    public static final native boolean SkeletonCoordinateVector_isEmpty(long j, SkeletonCoordinateVector skeletonCoordinateVector);

    public static final native void SkeletonCoordinateVector_reserve(long j, SkeletonCoordinateVector skeletonCoordinateVector, long j2);

    public static final native float SkeletonCoordinate_x_get(long j, SkeletonCoordinate skeletonCoordinate);

    public static final native void SkeletonCoordinate_x_set(long j, SkeletonCoordinate skeletonCoordinate, float f);

    public static final native float SkeletonCoordinate_y_get(long j, SkeletonCoordinate skeletonCoordinate);

    public static final native void SkeletonCoordinate_y_set(long j, SkeletonCoordinate skeletonCoordinate, float f);

    public static final native long SkeletonVector_capacity(long j, SkeletonVector skeletonVector);

    public static final native void SkeletonVector_clear(long j, SkeletonVector skeletonVector);

    public static final native void SkeletonVector_doAdd__SWIG_0(long j, SkeletonVector skeletonVector, long j2, Skeleton skeleton);

    public static final native void SkeletonVector_doAdd__SWIG_1(long j, SkeletonVector skeletonVector, int i, long j2, Skeleton skeleton);

    public static final native long SkeletonVector_doGet(long j, SkeletonVector skeletonVector, int i);

    public static final native long SkeletonVector_doRemove(long j, SkeletonVector skeletonVector, int i);

    public static final native void SkeletonVector_doRemoveRange(long j, SkeletonVector skeletonVector, int i, int i2);

    public static final native long SkeletonVector_doSet(long j, SkeletonVector skeletonVector, int i, long j2, Skeleton skeleton);

    public static final native int SkeletonVector_doSize(long j, SkeletonVector skeletonVector);

    public static final native boolean SkeletonVector_isEmpty(long j, SkeletonVector skeletonVector);

    public static final native void SkeletonVector_reserve(long j, SkeletonVector skeletonVector, long j2);

    public static final native String Skeleton_asset_id_get(long j, Skeleton skeleton);

    public static final native void Skeleton_asset_id_set(long j, Skeleton skeleton, String str);

    public static final native float Skeleton_bottom_get(long j, Skeleton skeleton);

    public static final native void Skeleton_bottom_set(long j, Skeleton skeleton, float f);

    public static final native long Skeleton_frame_get(long j, Skeleton skeleton);

    public static final native void Skeleton_frame_set(long j, Skeleton skeleton, long j2);

    public static final native float Skeleton_left_get(long j, Skeleton skeleton);

    public static final native void Skeleton_left_set(long j, Skeleton skeleton, float f);

    public static final native long Skeleton_points_detected_get(long j, Skeleton skeleton);

    public static final native void Skeleton_points_detected_set(long j, Skeleton skeleton, long j2, BoolVector boolVector);

    public static final native long Skeleton_points_score_get(long j, Skeleton skeleton);

    public static final native void Skeleton_points_score_set(long j, Skeleton skeleton, long j2, FloatVector floatVector);

    public static final native long Skeleton_points_xy_get(long j, Skeleton skeleton);

    public static final native void Skeleton_points_xy_set(long j, Skeleton skeleton, long j2, SkeletonCoordinateVector skeletonCoordinateVector);

    public static final native float Skeleton_right_get(long j, Skeleton skeleton);

    public static final native void Skeleton_right_set(long j, Skeleton skeleton, float f);

    public static final native long Skeleton_skeleton_id_get(long j, Skeleton skeleton);

    public static final native void Skeleton_skeleton_id_set(long j, Skeleton skeleton, long j2);

    public static final native float Skeleton_top_get(long j, Skeleton skeleton);

    public static final native void Skeleton_top_set(long j, Skeleton skeleton, float f);

    public static final native String StringAssetLocationMap_Iterator_getKey(long j, StringAssetLocationMap.Iterator iterator);

    public static final native long StringAssetLocationMap_Iterator_getNextUnchecked(long j, StringAssetLocationMap.Iterator iterator);

    public static final native long StringAssetLocationMap_Iterator_getValue(long j, StringAssetLocationMap.Iterator iterator);

    public static final native boolean StringAssetLocationMap_Iterator_isNot(long j, StringAssetLocationMap.Iterator iterator, long j2, StringAssetLocationMap.Iterator iterator2);

    public static final native void StringAssetLocationMap_Iterator_setValue(long j, StringAssetLocationMap.Iterator iterator, long j2, AssetLocation assetLocation);

    public static final native long StringAssetLocationMap_begin(long j, StringAssetLocationMap stringAssetLocationMap);

    public static final native void StringAssetLocationMap_clear(long j, StringAssetLocationMap stringAssetLocationMap);

    public static final native boolean StringAssetLocationMap_containsImpl(long j, StringAssetLocationMap stringAssetLocationMap, String str);

    public static final native long StringAssetLocationMap_end(long j, StringAssetLocationMap stringAssetLocationMap);

    public static final native long StringAssetLocationMap_find(long j, StringAssetLocationMap stringAssetLocationMap, String str);

    public static final native boolean StringAssetLocationMap_isEmpty(long j, StringAssetLocationMap stringAssetLocationMap);

    public static final native void StringAssetLocationMap_putUnchecked(long j, StringAssetLocationMap stringAssetLocationMap, String str, long j2, AssetLocation assetLocation);

    public static final native void StringAssetLocationMap_removeUnchecked(long j, StringAssetLocationMap stringAssetLocationMap, long j2, StringAssetLocationMap.Iterator iterator);

    public static final native int StringAssetLocationMap_sizeImpl(long j, StringAssetLocationMap stringAssetLocationMap);

    public static final native String StringAssetMap_Iterator_getKey(long j, StringAssetMap.Iterator iterator);

    public static final native long StringAssetMap_Iterator_getNextUnchecked(long j, StringAssetMap.Iterator iterator);

    public static final native long StringAssetMap_Iterator_getValue(long j, StringAssetMap.Iterator iterator);

    public static final native boolean StringAssetMap_Iterator_isNot(long j, StringAssetMap.Iterator iterator, long j2, StringAssetMap.Iterator iterator2);

    public static final native void StringAssetMap_Iterator_setValue(long j, StringAssetMap.Iterator iterator, long j2, Asset asset);

    public static final native long StringAssetMap_begin(long j, StringAssetMap stringAssetMap);

    public static final native void StringAssetMap_clear(long j, StringAssetMap stringAssetMap);

    public static final native boolean StringAssetMap_containsImpl(long j, StringAssetMap stringAssetMap, String str);

    public static final native long StringAssetMap_end(long j, StringAssetMap stringAssetMap);

    public static final native long StringAssetMap_find(long j, StringAssetMap stringAssetMap, String str);

    public static final native boolean StringAssetMap_isEmpty(long j, StringAssetMap stringAssetMap);

    public static final native void StringAssetMap_putUnchecked(long j, StringAssetMap stringAssetMap, String str, long j2, Asset asset);

    public static final native void StringAssetMap_removeUnchecked(long j, StringAssetMap stringAssetMap, long j2, StringAssetMap.Iterator iterator);

    public static final native int StringAssetMap_sizeImpl(long j, StringAssetMap stringAssetMap);

    public static final native String StringBooleanMap_Iterator_getKey(long j, StringBooleanMap.Iterator iterator);

    public static final native long StringBooleanMap_Iterator_getNextUnchecked(long j, StringBooleanMap.Iterator iterator);

    public static final native boolean StringBooleanMap_Iterator_getValue(long j, StringBooleanMap.Iterator iterator);

    public static final native boolean StringBooleanMap_Iterator_isNot(long j, StringBooleanMap.Iterator iterator, long j2, StringBooleanMap.Iterator iterator2);

    public static final native void StringBooleanMap_Iterator_setValue(long j, StringBooleanMap.Iterator iterator, boolean z);

    public static final native long StringBooleanMap_begin(long j, StringBooleanMap stringBooleanMap);

    public static final native void StringBooleanMap_clear(long j, StringBooleanMap stringBooleanMap);

    public static final native boolean StringBooleanMap_containsImpl(long j, StringBooleanMap stringBooleanMap, String str);

    public static final native long StringBooleanMap_end(long j, StringBooleanMap stringBooleanMap);

    public static final native long StringBooleanMap_find(long j, StringBooleanMap stringBooleanMap, String str);

    public static final native boolean StringBooleanMap_isEmpty(long j, StringBooleanMap stringBooleanMap);

    public static final native void StringBooleanMap_putUnchecked(long j, StringBooleanMap stringBooleanMap, String str, boolean z);

    public static final native void StringBooleanMap_removeUnchecked(long j, StringBooleanMap stringBooleanMap, long j2, StringBooleanMap.Iterator iterator);

    public static final native int StringBooleanMap_sizeImpl(long j, StringBooleanMap stringBooleanMap);

    public static final native String StringIntMap_Iterator_getKey(long j, StringIntMap.Iterator iterator);

    public static final native long StringIntMap_Iterator_getNextUnchecked(long j, StringIntMap.Iterator iterator);

    public static final native int StringIntMap_Iterator_getValue(long j, StringIntMap.Iterator iterator);

    public static final native boolean StringIntMap_Iterator_isNot(long j, StringIntMap.Iterator iterator, long j2, StringIntMap.Iterator iterator2);

    public static final native void StringIntMap_Iterator_setValue(long j, StringIntMap.Iterator iterator, int i);

    public static final native long StringIntMap_begin(long j, StringIntMap stringIntMap);

    public static final native void StringIntMap_clear(long j, StringIntMap stringIntMap);

    public static final native boolean StringIntMap_containsImpl(long j, StringIntMap stringIntMap, String str);

    public static final native long StringIntMap_end(long j, StringIntMap stringIntMap);

    public static final native long StringIntMap_find(long j, StringIntMap stringIntMap, String str);

    public static final native boolean StringIntMap_isEmpty(long j, StringIntMap stringIntMap);

    public static final native void StringIntMap_putUnchecked(long j, StringIntMap stringIntMap, String str, int i);

    public static final native void StringIntMap_removeUnchecked(long j, StringIntMap stringIntMap, long j2, StringIntMap.Iterator iterator);

    public static final native int StringIntMap_sizeImpl(long j, StringIntMap stringIntMap);

    public static final native String StringModelNameInfoVectorPair_first_get(long j, StringModelNameInfoVectorPair stringModelNameInfoVectorPair);

    public static final native void StringModelNameInfoVectorPair_first_set(long j, StringModelNameInfoVectorPair stringModelNameInfoVectorPair, String str);

    public static final native long StringModelNameInfoVectorPair_second_get(long j, StringModelNameInfoVectorPair stringModelNameInfoVectorPair);

    public static final native void StringModelNameInfoVectorPair_second_set(long j, StringModelNameInfoVectorPair stringModelNameInfoVectorPair, long j2, ModelNameInfoVector modelNameInfoVector);

    public static final native String StringScanResultMap_Iterator_getKey(long j, StringScanResultMap.Iterator iterator);

    public static final native long StringScanResultMap_Iterator_getNextUnchecked(long j, StringScanResultMap.Iterator iterator);

    public static final native long StringScanResultMap_Iterator_getValue(long j, StringScanResultMap.Iterator iterator);

    public static final native boolean StringScanResultMap_Iterator_isNot(long j, StringScanResultMap.Iterator iterator, long j2, StringScanResultMap.Iterator iterator2);

    public static final native void StringScanResultMap_Iterator_setValue(long j, StringScanResultMap.Iterator iterator, long j2, ScanResult scanResult);

    public static final native long StringScanResultMap_begin(long j, StringScanResultMap stringScanResultMap);

    public static final native void StringScanResultMap_clear(long j, StringScanResultMap stringScanResultMap);

    public static final native boolean StringScanResultMap_containsImpl(long j, StringScanResultMap stringScanResultMap, String str);

    public static final native long StringScanResultMap_end(long j, StringScanResultMap stringScanResultMap);

    public static final native long StringScanResultMap_find(long j, StringScanResultMap stringScanResultMap, String str);

    public static final native boolean StringScanResultMap_isEmpty(long j, StringScanResultMap stringScanResultMap);

    public static final native void StringScanResultMap_putUnchecked(long j, StringScanResultMap stringScanResultMap, String str, long j2, ScanResult scanResult);

    public static final native void StringScanResultMap_removeUnchecked(long j, StringScanResultMap stringScanResultMap, long j2, StringScanResultMap.Iterator iterator);

    public static final native int StringScanResultMap_sizeImpl(long j, StringScanResultMap stringScanResultMap);

    public static final native String StringScanResultVectorMap_Iterator_getKey(long j, StringScanResultVectorMap.Iterator iterator);

    public static final native long StringScanResultVectorMap_Iterator_getNextUnchecked(long j, StringScanResultVectorMap.Iterator iterator);

    public static final native long StringScanResultVectorMap_Iterator_getValue(long j, StringScanResultVectorMap.Iterator iterator);

    public static final native boolean StringScanResultVectorMap_Iterator_isNot(long j, StringScanResultVectorMap.Iterator iterator, long j2, StringScanResultVectorMap.Iterator iterator2);

    public static final native void StringScanResultVectorMap_Iterator_setValue(long j, StringScanResultVectorMap.Iterator iterator, long j2, ScanResultVector scanResultVector);

    public static final native long StringScanResultVectorMap_begin(long j, StringScanResultVectorMap stringScanResultVectorMap);

    public static final native void StringScanResultVectorMap_clear(long j, StringScanResultVectorMap stringScanResultVectorMap);

    public static final native boolean StringScanResultVectorMap_containsImpl(long j, StringScanResultVectorMap stringScanResultVectorMap, String str);

    public static final native long StringScanResultVectorMap_end(long j, StringScanResultVectorMap stringScanResultVectorMap);

    public static final native long StringScanResultVectorMap_find(long j, StringScanResultVectorMap stringScanResultVectorMap, String str);

    public static final native boolean StringScanResultVectorMap_isEmpty(long j, StringScanResultVectorMap stringScanResultVectorMap);

    public static final native void StringScanResultVectorMap_putUnchecked(long j, StringScanResultVectorMap stringScanResultVectorMap, String str, long j2, ScanResultVector scanResultVector);

    public static final native void StringScanResultVectorMap_removeUnchecked(long j, StringScanResultVectorMap stringScanResultVectorMap, long j2, StringScanResultVectorMap.Iterator iterator);

    public static final native int StringScanResultVectorMap_sizeImpl(long j, StringScanResultVectorMap stringScanResultVectorMap);

    public static final native String StringScanTagVectorMap_Iterator_getKey(long j, StringScanTagVectorMap.Iterator iterator);

    public static final native long StringScanTagVectorMap_Iterator_getNextUnchecked(long j, StringScanTagVectorMap.Iterator iterator);

    public static final native long StringScanTagVectorMap_Iterator_getValue(long j, StringScanTagVectorMap.Iterator iterator);

    public static final native boolean StringScanTagVectorMap_Iterator_isNot(long j, StringScanTagVectorMap.Iterator iterator, long j2, StringScanTagVectorMap.Iterator iterator2);

    public static final native void StringScanTagVectorMap_Iterator_setValue(long j, StringScanTagVectorMap.Iterator iterator, long j2, TagVector tagVector);

    public static final native long StringScanTagVectorMap_begin(long j, StringScanTagVectorMap stringScanTagVectorMap);

    public static final native void StringScanTagVectorMap_clear(long j, StringScanTagVectorMap stringScanTagVectorMap);

    public static final native boolean StringScanTagVectorMap_containsImpl(long j, StringScanTagVectorMap stringScanTagVectorMap, String str);

    public static final native long StringScanTagVectorMap_end(long j, StringScanTagVectorMap stringScanTagVectorMap);

    public static final native long StringScanTagVectorMap_find(long j, StringScanTagVectorMap stringScanTagVectorMap, String str);

    public static final native boolean StringScanTagVectorMap_isEmpty(long j, StringScanTagVectorMap stringScanTagVectorMap);

    public static final native void StringScanTagVectorMap_putUnchecked(long j, StringScanTagVectorMap stringScanTagVectorMap, String str, long j2, TagVector tagVector);

    public static final native void StringScanTagVectorMap_removeUnchecked(long j, StringScanTagVectorMap stringScanTagVectorMap, long j2, StringScanTagVectorMap.Iterator iterator);

    public static final native int StringScanTagVectorMap_sizeImpl(long j, StringScanTagVectorMap stringScanTagVectorMap);

    public static final native String StringSet_Iterator_derefUnchecked(long j, StringSet.Iterator iterator);

    public static final native void StringSet_Iterator_incrementUnchecked(long j, StringSet.Iterator iterator);

    public static final native boolean StringSet_Iterator_isNot(long j, StringSet.Iterator iterator, long j2, StringSet.Iterator iterator2);

    public static final native boolean StringSet_addImpl(long j, StringSet stringSet, String str);

    public static final native long StringSet_begin(long j, StringSet stringSet);

    public static final native void StringSet_clear(long j, StringSet stringSet);

    public static final native boolean StringSet_containsImpl(long j, StringSet stringSet, String str);

    public static final native long StringSet_end(long j, StringSet stringSet);

    public static final native boolean StringSet_hasNextImpl(long j, StringSet stringSet, long j2, StringSet.Iterator iterator);

    public static final native boolean StringSet_isEmpty(long j, StringSet stringSet);

    public static final native boolean StringSet_removeImpl(long j, StringSet stringSet, String str);

    public static final native int StringSet_sizeImpl(long j, StringSet stringSet);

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

    public static final native long StringVectorVector_capacity(long j, StringVectorVector stringVectorVector);

    public static final native void StringVectorVector_clear(long j, StringVectorVector stringVectorVector);

    public static final native void StringVectorVector_doAdd__SWIG_0(long j, StringVectorVector stringVectorVector, long j2, StringVector stringVector);

    public static final native void StringVectorVector_doAdd__SWIG_1(long j, StringVectorVector stringVectorVector, int i, long j2, StringVector stringVector);

    public static final native long StringVectorVector_doGet(long j, StringVectorVector stringVectorVector, int i);

    public static final native long StringVectorVector_doRemove(long j, StringVectorVector stringVectorVector, int i);

    public static final native void StringVectorVector_doRemoveRange(long j, StringVectorVector stringVectorVector, int i, int i2);

    public static final native long StringVectorVector_doSet(long j, StringVectorVector stringVectorVector, int i, long j2, StringVector stringVector);

    public static final native int StringVectorVector_doSize(long j, StringVectorVector stringVectorVector);

    public static final native boolean StringVectorVector_isEmpty(long j, StringVectorVector stringVectorVector);

    public static final native void StringVectorVector_reserve(long j, StringVectorVector stringVectorVector, long j2);

    public static final native long StringVector_capacity(long j, StringVector stringVector);

    public static final native void StringVector_clear(long j, StringVector stringVector);

    public static final native void StringVector_doAdd__SWIG_0(long j, StringVector stringVector, String str);

    public static final native void StringVector_doAdd__SWIG_1(long j, StringVector stringVector, int i, String str);

    public static final native String StringVector_doGet(long j, StringVector stringVector, int i);

    public static final native String StringVector_doRemove(long j, StringVector stringVector, int i);

    public static final native void StringVector_doRemoveRange(long j, StringVector stringVector, int i, int i2);

    public static final native String StringVector_doSet(long j, StringVector stringVector, int i, String str);

    public static final native int StringVector_doSize(long j, StringVector stringVector);

    public static final native boolean StringVector_isEmpty(long j, StringVector stringVector);

    public static final native void StringVector_reserve(long j, StringVector stringVector, long j2);

    public static final native long TagAssetInfoVector_capacity(long j, TagAssetInfoVector tagAssetInfoVector);

    public static final native void TagAssetInfoVector_clear(long j, TagAssetInfoVector tagAssetInfoVector);

    public static final native void TagAssetInfoVector_doAdd__SWIG_0(long j, TagAssetInfoVector tagAssetInfoVector, long j2, TagAssetInfo tagAssetInfo);

    public static final native void TagAssetInfoVector_doAdd__SWIG_1(long j, TagAssetInfoVector tagAssetInfoVector, int i, long j2, TagAssetInfo tagAssetInfo);

    public static final native long TagAssetInfoVector_doGet(long j, TagAssetInfoVector tagAssetInfoVector, int i);

    public static final native long TagAssetInfoVector_doRemove(long j, TagAssetInfoVector tagAssetInfoVector, int i);

    public static final native void TagAssetInfoVector_doRemoveRange(long j, TagAssetInfoVector tagAssetInfoVector, int i, int i2);

    public static final native long TagAssetInfoVector_doSet(long j, TagAssetInfoVector tagAssetInfoVector, int i, long j2, TagAssetInfo tagAssetInfo);

    public static final native int TagAssetInfoVector_doSize(long j, TagAssetInfoVector tagAssetInfoVector);

    public static final native boolean TagAssetInfoVector_isEmpty(long j, TagAssetInfoVector tagAssetInfoVector);

    public static final native void TagAssetInfoVector_reserve(long j, TagAssetInfoVector tagAssetInfoVector, long j2);

    public static final native String TagAssetInfo_asset_id__get(long j, TagAssetInfo tagAssetInfo);

    public static final native void TagAssetInfo_asset_id__set(long j, TagAssetInfo tagAssetInfo, String str);

    public static final native long TagAssetInfo_create_time_ms__get(long j, TagAssetInfo tagAssetInfo);

    public static final native void TagAssetInfo_create_time_ms__set(long j, TagAssetInfo tagAssetInfo, long j2);

    public static final native float TagAssetInfo_tag_prob__get(long j, TagAssetInfo tagAssetInfo);

    public static final native void TagAssetInfo_tag_prob__set(long j, TagAssetInfo tagAssetInfo, float f);

    public static final native long TagVector_capacity(long j, TagVector tagVector);

    public static final native void TagVector_clear(long j, TagVector tagVector);

    public static final native void TagVector_doAdd__SWIG_0(long j, TagVector tagVector, long j2, Tag tag);

    public static final native void TagVector_doAdd__SWIG_1(long j, TagVector tagVector, int i, long j2, Tag tag);

    public static final native long TagVector_doGet(long j, TagVector tagVector, int i);

    public static final native long TagVector_doRemove(long j, TagVector tagVector, int i);

    public static final native void TagVector_doRemoveRange(long j, TagVector tagVector, int i, int i2);

    public static final native long TagVector_doSet(long j, TagVector tagVector, int i, long j2, Tag tag);

    public static final native int TagVector_doSize(long j, TagVector tagVector);

    public static final native boolean TagVector_isEmpty(long j, TagVector tagVector);

    public static final native void TagVector_reserve(long j, TagVector tagVector, long j2);

    public static final native int Tag_asset_count__get(long j, Tag tag);

    public static final native void Tag_asset_count__set(long j, Tag tag, int i);

    public static final native long Tag_asset_ids__get(long j, Tag tag);

    public static final native void Tag_asset_ids__set(long j, Tag tag, long j2, TagAssetInfoVector tagAssetInfoVector);

    public static final native long Tag_cover_asset__get(long j, Tag tag);

    public static final native void Tag_cover_asset__set(long j, Tag tag, long j2, Asset asset);

    public static final native int Tag_sortSize_get(long j, Tag tag);

    public static final native void Tag_sortSize_set(long j, Tag tag, int i);

    public static final native float Tag_tag_area__get(long j, Tag tag);

    public static final native void Tag_tag_area__set(long j, Tag tag, float f);

    public static final native String Tag_tag_id__get(long j, Tag tag);

    public static final native void Tag_tag_id__set(long j, Tag tag, String str);

    public static final native String Tag_tag_name__get(long j, Tag tag);

    public static final native void Tag_tag_name__set(long j, Tag tag, String str);

    public static final native float Tag_tag_prob__get(long j, Tag tag);

    public static final native void Tag_tag_prob__set(long j, Tag tag, float f);

    public static final native int Tag_type__get(long j, Tag tag);

    public static final native void Tag_type__set(long j, Tag tag, int i);

    public static final native void TeaDelegate_TeaEvent(long j, TeaDelegate teaDelegate, String str, long j2, ValudeWrapperVector valudeWrapperVector);

    public static final native void TeaDelegate_change_ownership(TeaDelegate teaDelegate, long j, boolean z);

    public static final native void TeaDelegate_director_connect(TeaDelegate teaDelegate, long j, boolean z, boolean z2);

    public static final native String TeaEventName_decode_task_cost_get();

    public static final native void TeaEventName_decode_task_cost_set(String str);

    public static final native String TeaEventName_ila_aggregate_cost__get();

    public static final native void TeaEventName_ila_aggregate_cost__set(String str);

    public static final native String TeaEventName_ila_aggregate_first_cost__get();

    public static final native void TeaEventName_ila_aggregate_first_cost__set(String str);

    public static final native String TeaEventName_ila_aggregate_similarity_cost__get();

    public static final native void TeaEventName_ila_aggregate_similarity_cost__set(String str);

    public static final native String TeaEventName_ila_common_search_cost__get();

    public static final native void TeaEventName_ila_common_search_cost__set(String str);

    public static final native String TeaEventName_ila_common_search_count__get();

    public static final native void TeaEventName_ila_common_search_count__set(String str);

    public static final native String TeaEventName_ila_download_model_get();

    public static final native void TeaEventName_ila_download_model_set(String str);

    public static final native String TeaEventName_ila_error_info_get();

    public static final native void TeaEventName_ila_error_info_set(String str);

    public static final native String TeaEventName_ila_get_assets_time__get();

    public static final native void TeaEventName_ila_get_assets_time__set(String str);

    public static final native String TeaEventName_ila_past_year_aggregate__get();

    public static final native void TeaEventName_ila_past_year_aggregate__set(String str);

    public static final native String TeaEventName_ila_read_location_cache_state__get();

    public static final native void TeaEventName_ila_read_location_cache_state__set(String str);

    public static final native String TeaEventName_ila_scan_count_distinguish_model__get();

    public static final native void TeaEventName_ila_scan_count_distinguish_model__set(String str);

    public static final native String TeaEventName_ila_scan_cv_failed__get();

    public static final native void TeaEventName_ila_scan_cv_failed__set(String str);

    public static final native String TeaEventName_ila_scan_finish__get();

    public static final native void TeaEventName_ila_scan_finish__set(String str);

    public static final native String TeaEventName_ila_scan_init__get();

    public static final native void TeaEventName_ila_scan_init__set(String str);

    public static final native String TeaEventName_ila_scan_per_cost__get();

    public static final native void TeaEventName_ila_scan_per_cost__set(String str);

    public static final native String TeaEventName_ila_scan_ratio__get();

    public static final native void TeaEventName_ila_scan_ratio__set(String str);

    public static final native String TeaEventName_ila_search_error_code__get();

    public static final native void TeaEventName_ila_search_error_code__set(String str);

    public static final native String TeaEventName_ila_search_event__get();

    public static final native void TeaEventName_ila_search_event__set(String str);

    public static final native String TeaEventName_ila_search_face_cluter_time__get();

    public static final native void TeaEventName_ila_search_face_cluter_time__set(String str);

    public static final native String TeaEventName_ila_search_iccv_server_api_get();

    public static final native void TeaEventName_ila_search_iccv_server_api_set(String str);

    public static final native String TeaEventName_ila_search_location_cluter_time__get();

    public static final native void TeaEventName_ila_search_location_cluter_time__set(String str);

    public static final native String TeaEventName_ila_search_prepare_time__get();

    public static final native void TeaEventName_ila_search_prepare_time__set(String str);

    public static final native String TeaEventName_ila_search_query_cost__get();

    public static final native void TeaEventName_ila_search_query_cost__set(String str);

    public static final native String TeaEventName_ila_search_tag_cluter_time__get();

    public static final native void TeaEventName_ila_search_tag_cluter_time__set(String str);

    public static final native String TeaEventName_ila_search_task__get();

    public static final native void TeaEventName_ila_search_task__set(String str);

    public static final native String TeaEventName_ila_search_time_cluter_time__get();

    public static final native void TeaEventName_ila_search_time_cluter_time__set(String str);

    public static final native String TeaEventName_ila_strategy_threshold__get();

    public static final native void TeaEventName_ila_strategy_threshold__set(String str);

    public static final native String TeaEventName_ila_tag_report__get();

    public static final native void TeaEventName_ila_tag_report__set(String str);

    public static final native String TeaEventName_scan_init_error__get();

    public static final native void TeaEventName_scan_init_error__set(String str);

    public static final native long TimeClusterVector_capacity(long j, TimeClusterVector timeClusterVector);

    public static final native void TimeClusterVector_clear(long j, TimeClusterVector timeClusterVector);

    public static final native void TimeClusterVector_doAdd__SWIG_0(long j, TimeClusterVector timeClusterVector, long j2, TimeCluster timeCluster);

    public static final native void TimeClusterVector_doAdd__SWIG_1(long j, TimeClusterVector timeClusterVector, int i, long j2, TimeCluster timeCluster);

    public static final native long TimeClusterVector_doGet(long j, TimeClusterVector timeClusterVector, int i);

    public static final native long TimeClusterVector_doRemove(long j, TimeClusterVector timeClusterVector, int i);

    public static final native void TimeClusterVector_doRemoveRange(long j, TimeClusterVector timeClusterVector, int i, int i2);

    public static final native long TimeClusterVector_doSet(long j, TimeClusterVector timeClusterVector, int i, long j2, TimeCluster timeCluster);

    public static final native int TimeClusterVector_doSize(long j, TimeClusterVector timeClusterVector);

    public static final native boolean TimeClusterVector_isEmpty(long j, TimeClusterVector timeClusterVector);

    public static final native void TimeClusterVector_reserve(long j, TimeClusterVector timeClusterVector, long j2);

    public static final native long TimeCluster_asset_ids__get(long j, TimeCluster timeCluster);

    public static final native void TimeCluster_asset_ids__set(long j, TimeCluster timeCluster, long j2, StringVector stringVector);

    public static final native long TimeCluster_cover_asset__get(long j, TimeCluster timeCluster);

    public static final native void TimeCluster_cover_asset__set(long j, TimeCluster timeCluster, long j2, Asset asset);

    public static final native String TimeCluster_name__get(long j, TimeCluster timeCluster);

    public static final native void TimeCluster_name__set(long j, TimeCluster timeCluster, String str);

    public static final native int TimeCluster_time_cluster_type__get(long j, TimeCluster timeCluster);

    public static final native void TimeCluster_time_cluster_type__set(long j, TimeCluster timeCluster, int i);

    public static final native void UpdateABSettingDelegate(long j, ABSettingDelegate aBSettingDelegate);

    public static final native void UpdateMonitorDelegate(long j, MonitorDelegate monitorDelegate);

    public static final native void UpdateTeaDelegate(long j, TeaDelegate teaDelegate);

    public static final native long ValudeWrapperVector_capacity(long j, ValudeWrapperVector valudeWrapperVector);

    public static final native void ValudeWrapperVector_clear(long j, ValudeWrapperVector valudeWrapperVector);

    public static final native void ValudeWrapperVector_doAdd__SWIG_0(long j, ValudeWrapperVector valudeWrapperVector, long j2, ValueWrapper valueWrapper);

    public static final native void ValudeWrapperVector_doAdd__SWIG_1(long j, ValudeWrapperVector valudeWrapperVector, int i, long j2, ValueWrapper valueWrapper);

    public static final native long ValudeWrapperVector_doGet(long j, ValudeWrapperVector valudeWrapperVector, int i);

    public static final native long ValudeWrapperVector_doRemove(long j, ValudeWrapperVector valudeWrapperVector, int i);

    public static final native void ValudeWrapperVector_doRemoveRange(long j, ValudeWrapperVector valudeWrapperVector, int i, int i2);

    public static final native long ValudeWrapperVector_doSet(long j, ValudeWrapperVector valudeWrapperVector, int i, long j2, ValueWrapper valueWrapper);

    public static final native int ValudeWrapperVector_doSize(long j, ValudeWrapperVector valudeWrapperVector);

    public static final native boolean ValudeWrapperVector_isEmpty(long j, ValudeWrapperVector valudeWrapperVector);

    public static final native void ValudeWrapperVector_reserve(long j, ValudeWrapperVector valudeWrapperVector, long j2);

    public static final native String ValueWrapper_ContentString(long j, ValueWrapper valueWrapper);

    public static final native void ValueWrapper_Update(long j, ValueWrapper valueWrapper, long j2, ValueWrapper valueWrapper2);

    public static final native float ValueWrapper_float_value__get(long j, ValueWrapper valueWrapper);

    public static final native void ValueWrapper_float_value__set(long j, ValueWrapper valueWrapper, float f);

    public static final native int ValueWrapper_int_value__get(long j, ValueWrapper valueWrapper);

    public static final native void ValueWrapper_int_value__set(long j, ValueWrapper valueWrapper, int i);

    public static final native String ValueWrapper_key_name__get(long j, ValueWrapper valueWrapper);

    public static final native void ValueWrapper_key_name__set(long j, ValueWrapper valueWrapper, String str);

    public static final native String ValueWrapper_str_value__get(long j, ValueWrapper valueWrapper);

    public static final native void ValueWrapper_str_value__set(long j, ValueWrapper valueWrapper, String str);

    public static final native int ValueWrapper_type__get(long j, ValueWrapper valueWrapper);

    public static final native void ValueWrapper_type__set(long j, ValueWrapper valueWrapper, int i);

    public static final native void delete_ABSettingDelegate(long j);

    public static final native void delete_Asset(long j);

    public static final native void delete_AssetLocation(long j);

    public static final native void delete_AssetMediaTypeSet(long j);

    public static final native void delete_AssetMediaTypeSet_Iterator(long j);

    public static final native void delete_AssetVector(long j);

    public static final native void delete_BaseConfig(long j);

    public static final native void delete_BoolVector(long j);

    public static final native void delete_CommonCallbackDelegate(long j);

    public static final native void delete_DecodeImageBuffer(long j);

    public static final native void delete_DecodeImageBufferVector(long j);

    public static final native void delete_DeviceInfo(long j);

    public static final native void delete_DoubleVector(long j);

    public static final native void delete_ExtraFrameDelegate(long j);

    public static final native void delete_Face(long j);

    public static final native void delete_FaceCluster(long j);

    public static final native void delete_FaceClusterVector(long j);

    public static final native void delete_FaceFilter(long j);

    public static final native void delete_FaceRect(long j);

    public static final native void delete_FaceVector(long j);

    public static final native void delete_FloatVector(long j);

    public static final native void delete_HandleScanResult(long j);

    public static final native void delete_ITMDecodeAssetDelegate(long j);

    public static final native void delete_ITMReadAssetLatLngDelegate(long j);

    public static final native void delete_ITMScan(long j);

    public static final native void delete_ImageSize(long j);

    public static final native void delete_IntVector(long j);

    public static final native void delete_IntVectorStringMap(long j);

    public static final native void delete_IntVectorStringMap_Iterator(long j);

    public static final native void delete_LocationCluster(long j);

    public static final native void delete_LocationClusterVector(long j);

    public static final native void delete_LocationItem(long j);

    public static final native void delete_LoggerDelegate(long j);

    public static final native void delete_LongVector(long j);

    public static final native void delete_Model(long j);

    public static final native void delete_ModelDelegate(long j);

    public static final native void delete_ModelDownloadCallback(long j);

    public static final native void delete_ModelNameInfo(long j);

    public static final native void delete_ModelNameInfoVector(long j);

    public static final native void delete_ModelTypeSet(long j);

    public static final native void delete_ModelTypeSet_Iterator(long j);

    public static final native void delete_ModelVector(long j);

    public static final native void delete_MonitorDelegate(long j);

    public static final native void delete_ScanBeautifyDelegate(long j);

    public static final native void delete_ScanFinishDelegate(long j);

    public static final native void delete_ScanProgressDelegate(long j);

    public static final native void delete_ScanResult(long j);

    public static final native void delete_ScanResultVector(long j);

    public static final native void delete_ScanTaskConfig(long j);

    public static final native void delete_SearchFilter(long j);

    public static final native void delete_ShortSet(long j);

    public static final native void delete_ShortSet_Iterator(long j);

    public static final native void delete_ShortVector(long j);

    public static final native void delete_Skeleton(long j);

    public static final native void delete_SkeletonCoordinate(long j);

    public static final native void delete_SkeletonCoordinateVector(long j);

    public static final native void delete_SkeletonVector(long j);

    public static final native void delete_StringAssetLocationMap(long j);

    public static final native void delete_StringAssetLocationMap_Iterator(long j);

    public static final native void delete_StringAssetMap(long j);

    public static final native void delete_StringAssetMap_Iterator(long j);

    public static final native void delete_StringBooleanMap(long j);

    public static final native void delete_StringBooleanMap_Iterator(long j);

    public static final native void delete_StringIntMap(long j);

    public static final native void delete_StringIntMap_Iterator(long j);

    public static final native void delete_StringModelNameInfoVectorPair(long j);

    public static final native void delete_StringScanResultMap(long j);

    public static final native void delete_StringScanResultMap_Iterator(long j);

    public static final native void delete_StringScanResultVectorMap(long j);

    public static final native void delete_StringScanResultVectorMap_Iterator(long j);

    public static final native void delete_StringScanTagVectorMap(long j);

    public static final native void delete_StringScanTagVectorMap_Iterator(long j);

    public static final native void delete_StringSet(long j);

    public static final native void delete_StringSet_Iterator(long j);

    public static final native void delete_StringStringMap(long j);

    public static final native void delete_StringStringMap_Iterator(long j);

    public static final native void delete_StringVector(long j);

    public static final native void delete_StringVectorVector(long j);

    public static final native void delete_Tag(long j);

    public static final native void delete_TagAssetInfo(long j);

    public static final native void delete_TagAssetInfoVector(long j);

    public static final native void delete_TagVector(long j);

    public static final native void delete_TeaDelegate(long j);

    public static final native void delete_TeaEventName(long j);

    public static final native void delete_TimeCluster(long j);

    public static final native void delete_TimeClusterVector(long j);

    public static final native void delete_ValudeWrapperVector(long j);

    public static final native void delete_ValueWrapper(long j);

    public static final native long new_ABSettingDelegate();

    public static final native long new_Asset();

    public static final native long new_AssetLocation();

    public static final native long new_AssetMediaTypeSet__SWIG_0();

    public static final native long new_AssetMediaTypeSet__SWIG_1(long j, AssetMediaTypeSet assetMediaTypeSet);

    public static final native long new_AssetVector__SWIG_0();

    public static final native long new_AssetVector__SWIG_1(long j, AssetVector assetVector);

    public static final native long new_AssetVector__SWIG_2(int i, long j, Asset asset);

    public static final native long new_BaseConfig(String str);

    public static final native long new_BoolVector__SWIG_0();

    public static final native long new_BoolVector__SWIG_1(long j, BoolVector boolVector);

    public static final native long new_BoolVector__SWIG_2(int i, boolean z);

    public static final native long new_CommonCallbackDelegate();

    public static final native long new_DecodeImageBuffer();

    public static final native long new_DecodeImageBufferVector__SWIG_0();

    public static final native long new_DecodeImageBufferVector__SWIG_1(long j, DecodeImageBufferVector decodeImageBufferVector);

    public static final native long new_DecodeImageBufferVector__SWIG_2(int i, long j, DecodeImageBuffer decodeImageBuffer);

    public static final native long new_DeviceInfo();

    public static final native long new_DoubleVector__SWIG_0();

    public static final native long new_DoubleVector__SWIG_1(long j, DoubleVector doubleVector);

    public static final native long new_DoubleVector__SWIG_2(int i, double d);

    public static final native long new_ExtraFrameDelegate();

    public static final native long new_Face();

    public static final native long new_FaceCluster();

    public static final native long new_FaceClusterVector__SWIG_0();

    public static final native long new_FaceClusterVector__SWIG_1(long j, FaceClusterVector faceClusterVector);

    public static final native long new_FaceClusterVector__SWIG_2(int i, long j, FaceCluster faceCluster);

    public static final native long new_FaceFilter();

    public static final native long new_FaceRect();

    public static final native long new_FaceVector__SWIG_0();

    public static final native long new_FaceVector__SWIG_1(long j, FaceVector faceVector);

    public static final native long new_FaceVector__SWIG_2(int i, long j, Face face);

    public static final native long new_FloatVector__SWIG_0();

    public static final native long new_FloatVector__SWIG_1(long j, FloatVector floatVector);

    public static final native long new_FloatVector__SWIG_2(int i, float f);

    public static final native long new_HandleScanResult();

    public static final native long new_ITMDecodeAssetDelegate();

    public static final native long new_ITMReadAssetLatLngDelegate();

    public static final native long new_ImageSize();

    public static final native long new_IntVectorStringMap__SWIG_0();

    public static final native long new_IntVectorStringMap__SWIG_1(long j, IntVectorStringMap intVectorStringMap);

    public static final native long new_IntVector__SWIG_0();

    public static final native long new_IntVector__SWIG_1(long j, IntVector intVector);

    public static final native long new_IntVector__SWIG_2(int i, int i2);

    public static final native long new_LocationCluster(String str, String str2);

    public static final native long new_LocationClusterVector__SWIG_0();

    public static final native long new_LocationClusterVector__SWIG_1(long j, LocationClusterVector locationClusterVector);

    public static final native long new_LocationClusterVector__SWIG_2(int i, long j, LocationCluster locationCluster);

    public static final native long new_LocationItem();

    public static final native long new_LoggerDelegate();

    public static final native long new_LongVector__SWIG_0();

    public static final native long new_LongVector__SWIG_1(long j, LongVector longVector);

    public static final native long new_LongVector__SWIG_2(int i, long j);

    public static final native long new_ModelDelegate();

    public static final native long new_ModelDownloadCallback();

    public static final native long new_ModelNameInfo(String str, int i);

    public static final native long new_ModelNameInfoVector__SWIG_0();

    public static final native long new_ModelNameInfoVector__SWIG_1(long j, ModelNameInfoVector modelNameInfoVector);

    public static final native long new_ModelNameInfoVector__SWIG_2(int i, long j, ModelNameInfo modelNameInfo);

    public static final native long new_ModelTypeSet__SWIG_0();

    public static final native long new_ModelTypeSet__SWIG_1(long j, ModelTypeSet modelTypeSet);

    public static final native long new_ModelVector__SWIG_0();

    public static final native long new_ModelVector__SWIG_1(long j, ModelVector modelVector);

    public static final native long new_ModelVector__SWIG_2(int i, long j, Model model);

    public static final native long new_Model__SWIG_0();

    public static final native long new_Model__SWIG_1(String str, String str2, int i);

    public static final native long new_MonitorDelegate();

    public static final native long new_ScanBeautifyDelegate();

    public static final native long new_ScanFinishDelegate();

    public static final native long new_ScanProgressDelegate();

    public static final native long new_ScanResult();

    public static final native long new_ScanResultVector__SWIG_0();

    public static final native long new_ScanResultVector__SWIG_1(long j, ScanResultVector scanResultVector);

    public static final native long new_ScanResultVector__SWIG_2(int i, long j, ScanResult scanResult);

    public static final native long new_ScanTaskConfig__SWIG_0(int i);

    public static final native long new_ScanTaskConfig__SWIG_1();

    public static final native long new_SearchFilter();

    public static final native long new_ShortSet__SWIG_0();

    public static final native long new_ShortSet__SWIG_1(long j, ShortSet shortSet);

    public static final native long new_ShortVector__SWIG_0();

    public static final native long new_ShortVector__SWIG_1(long j, ShortVector shortVector);

    public static final native long new_ShortVector__SWIG_2(int i, short s);

    public static final native long new_Skeleton();

    public static final native long new_SkeletonCoordinate(float f, float f2);

    public static final native long new_SkeletonCoordinateVector__SWIG_0();

    public static final native long new_SkeletonCoordinateVector__SWIG_1(long j, SkeletonCoordinateVector skeletonCoordinateVector);

    public static final native long new_SkeletonCoordinateVector__SWIG_2(int i, long j, SkeletonCoordinate skeletonCoordinate);

    public static final native long new_SkeletonVector__SWIG_0();

    public static final native long new_SkeletonVector__SWIG_1(long j, SkeletonVector skeletonVector);

    public static final native long new_SkeletonVector__SWIG_2(int i, long j, Skeleton skeleton);

    public static final native long new_StringAssetLocationMap__SWIG_0();

    public static final native long new_StringAssetLocationMap__SWIG_1(long j, StringAssetLocationMap stringAssetLocationMap);

    public static final native long new_StringAssetMap__SWIG_0();

    public static final native long new_StringAssetMap__SWIG_1(long j, StringAssetMap stringAssetMap);

    public static final native long new_StringBooleanMap__SWIG_0();

    public static final native long new_StringBooleanMap__SWIG_1(long j, StringBooleanMap stringBooleanMap);

    public static final native long new_StringIntMap__SWIG_0();

    public static final native long new_StringIntMap__SWIG_1(long j, StringIntMap stringIntMap);

    public static final native long new_StringModelNameInfoVectorPair__SWIG_0();

    public static final native long new_StringModelNameInfoVectorPair__SWIG_1(String str, long j, ModelNameInfoVector modelNameInfoVector);

    public static final native long new_StringModelNameInfoVectorPair__SWIG_2(long j, StringModelNameInfoVectorPair stringModelNameInfoVectorPair);

    public static final native long new_StringScanResultMap__SWIG_0();

    public static final native long new_StringScanResultMap__SWIG_1(long j, StringScanResultMap stringScanResultMap);

    public static final native long new_StringScanResultVectorMap__SWIG_0();

    public static final native long new_StringScanResultVectorMap__SWIG_1(long j, StringScanResultVectorMap stringScanResultVectorMap);

    public static final native long new_StringScanTagVectorMap__SWIG_0();

    public static final native long new_StringScanTagVectorMap__SWIG_1(long j, StringScanTagVectorMap stringScanTagVectorMap);

    public static final native long new_StringSet__SWIG_0();

    public static final native long new_StringSet__SWIG_1(long j, StringSet stringSet);

    public static final native long new_StringStringMap__SWIG_0();

    public static final native long new_StringStringMap__SWIG_1(long j, StringStringMap stringStringMap);

    public static final native long new_StringVectorVector__SWIG_0();

    public static final native long new_StringVectorVector__SWIG_1(long j, StringVectorVector stringVectorVector);

    public static final native long new_StringVectorVector__SWIG_2(int i, long j, StringVector stringVector);

    public static final native long new_StringVector__SWIG_0();

    public static final native long new_StringVector__SWIG_1(long j, StringVector stringVector);

    public static final native long new_StringVector__SWIG_2(int i, String str);

    public static final native long new_Tag();

    public static final native long new_TagAssetInfo();

    public static final native long new_TagAssetInfoVector__SWIG_0();

    public static final native long new_TagAssetInfoVector__SWIG_1(long j, TagAssetInfoVector tagAssetInfoVector);

    public static final native long new_TagAssetInfoVector__SWIG_2(int i, long j, TagAssetInfo tagAssetInfo);

    public static final native long new_TagVector__SWIG_0();

    public static final native long new_TagVector__SWIG_1(long j, TagVector tagVector);

    public static final native long new_TagVector__SWIG_2(int i, long j, Tag tag);

    public static final native long new_TeaDelegate();

    public static final native long new_TeaEventName();

    public static final native long new_TimeCluster(String str, long j, Asset asset, int i);

    public static final native long new_TimeClusterVector__SWIG_0();

    public static final native long new_TimeClusterVector__SWIG_1(long j, TimeClusterVector timeClusterVector);

    public static final native long new_TimeClusterVector__SWIG_2(int i, long j, TimeCluster timeCluster);

    public static final native long new_ValudeWrapperVector__SWIG_0();

    public static final native long new_ValudeWrapperVector__SWIG_1(long j, ValudeWrapperVector valudeWrapperVector);

    public static final native long new_ValudeWrapperVector__SWIG_2(int i, long j, ValueWrapper valueWrapper);

    public static final native long new_ValueWrapper__SWIG_0(String str, int i);

    public static final native long new_ValueWrapper__SWIG_1(String str, float f);

    public static final native long new_ValueWrapper__SWIG_2(String str, String str2);

    public static final native void swig_module_init();

    static {
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("ILAMaterialSDK");
        } catch (UnsatisfiedLinkError e) {
            CatcherTrace.reportThrowable(e, "c.b.ila.jni.ILAMaterialSDKJNI", "<clinit>", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
            System.err.println("Native code library failed to load. \n" + e);
        }
        swig_module_init();
    }

    public static int SwigDirector_ModelDelegate_VerifyIntegrity(ModelDelegate modelDelegate) {
        return modelDelegate.VerifyIntegrity();
    }

    public static long SwigDirector_ModelDelegate_ModelInfos(ModelDelegate modelDelegate) {
        return ModelVector.getCPtr(modelDelegate.ModelInfos());
    }

    public static void SwigDirector_CommonCallbackDelegate_Callback(CommonCallbackDelegate commonCallbackDelegate, int i) {
        commonCallbackDelegate.Callback(i);
    }

    public static long SwigDirector_ExtraFrameDelegate_ExtraFrame(ExtraFrameDelegate extraFrameDelegate, long j) {
        return LongVector.getCPtr(extraFrameDelegate.ExtraFrame(j));
    }

    public static void SwigDirector_ABSettingDelegate_GetSetting(ABSettingDelegate aBSettingDelegate, long j) {
        ValueWrapper valueWrapper;
        if (j == 0) {
            valueWrapper = null;
        } else {
            valueWrapper = new ValueWrapper(j, true);
        }
        aBSettingDelegate.GetSetting(valueWrapper);
    }

    public static void SwigDirector_ModelDelegate_PreloadModels(ModelDelegate modelDelegate, String str, long j) {
        modelDelegate.PreloadModels(str, new ModelNameInfoVector(j, false));
    }

    public static void SwigDirector_TeaDelegate_TeaEvent(TeaDelegate teaDelegate, String str, long j) {
        teaDelegate.TeaEvent(str, new ValudeWrapperVector(j, false));
    }

    public static int SwigDirector_ITMReadAssetLatLngDelegate_UpdateLatLng(ITMReadAssetLatLngDelegate iTMReadAssetLatLngDelegate, int i, long j) {
        Asset asset;
        PermissionState permissionStateSwigToEnum = PermissionState.swigToEnum(i);
        if (j == 0) {
            asset = null;
        } else {
            asset = new Asset(j, true);
        }
        return iTMReadAssetLatLngDelegate.UpdateLatLng(permissionStateSwigToEnum, asset);
    }

    public static void SwigDirector_ModelDelegate_DownloadModels(ModelDelegate modelDelegate, long j, long j2) {
        ModelDownloadCallback modelDownloadCallback;
        ModelVector modelVector = new ModelVector(j, false);
        if (j2 == 0) {
            modelDownloadCallback = null;
        } else {
            modelDownloadCallback = new ModelDownloadCallback(j2, true);
        }
        modelDelegate.DownloadModels(modelVector, modelDownloadCallback);
    }

    public static long SwigDirector_ModelDelegate_JudgeUpdateAlgorithm(ModelDelegate modelDelegate, long j, long j2) {
        return StringVector.getCPtr(modelDelegate.JudgeUpdateAlgorithm(new ModelVector(j, false), new ModelVector(j2, false)));
    }

    public static void SwigDirector_LoggerDelegate_Log(LoggerDelegate loggerDelegate, int i, String str, String str2) {
        loggerDelegate.Log(i, str, str2);
    }

    public static void SwigDirector_ScanBeautifyDelegate_OneClickFinish(ScanBeautifyDelegate scanBeautifyDelegate, int i, String str, long j) {
        scanBeautifyDelegate.OneClickFinish(i, str, new StringIntMap(j, true));
    }

    public static void SwigDirector_ScanFinishDelegate_Finish(ScanFinishDelegate scanFinishDelegate, int i, long j, long j2) {
        scanFinishDelegate.Finish(i, new StringVector(j, true), new StringIntMap(j2, true));
    }

    public static void SwigDirector_MonitorDelegate_Monitor(MonitorDelegate monitorDelegate, String str, long j, long j2, long j3) {
        monitorDelegate.Monitor(str, new ValudeWrapperVector(j, false), new ValudeWrapperVector(j2, false), new ValudeWrapperVector(j3, false));
    }

    public static void SwigDirector_ScanBeautifyDelegate_OneClickProgress(ScanBeautifyDelegate scanBeautifyDelegate, int i, int i2, int i3, long j, long j2, boolean z, boolean z2) {
        Asset asset;
        ScanResult scanResult = null;
        if (j == 0) {
            asset = null;
        } else {
            asset = new Asset(j, true);
        }
        if (j2 != 0) {
            scanResult = new ScanResult(j2, true);
        }
        scanBeautifyDelegate.OneClickProgress(i, i2, i3, asset, scanResult, z, z2);
    }

    public static void SwigDirector_ScanProgressDelegate_Progress(ScanProgressDelegate scanProgressDelegate, int i, int i2, int i3, long j, long j2, boolean z, boolean z2) {
        Asset asset;
        ScanResult scanResult = null;
        if (j == 0) {
            asset = null;
        } else {
            asset = new Asset(j, true);
        }
        if (j2 != 0) {
            scanResult = new ScanResult(j2, true);
        }
        scanProgressDelegate.Progress(i, i2, i3, asset, scanResult, z, z2);
    }

    public static long SwigDirector_ITMDecodeAssetDelegate_DecodeAsset(ITMDecodeAssetDelegate iTMDecodeAssetDelegate, String str, String str2, int i, long j, long j2, int i2, int i3, boolean z) {
        return DecodeImageBufferVector.getCPtr(iTMDecodeAssetDelegate.DecodeAsset(str, str2, AssetMediaType.swigToEnum(i), new LongVector(j, false), new LongVector(j2, false), i2, i3, z));
    }
}
