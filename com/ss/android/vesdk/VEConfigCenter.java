package com.ss.android.vesdk;

import X.C1764660vuf;
import X.C1765120vvP;
import X.C1787420wVN;
import X.InterfaceC1778310wGg;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.vesdk.runtime.TEConfigCenter;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public class VEConfigCenter {
    public static volatile VEConfigCenter sInstance;
    public boolean mIsEnableByteBench;
    public final Map<String, ValuePkt> sConfigs = new HashMap();
    public final Map<String, ValuePkt> sModifiedConfigs = new ConcurrentHashMap();
    public static VEABSetType mABSetType = VEABSetType.VEABSetType_Default;
    public static final Object sByteBenchLock = new Object();
    public static boolean enablePreloadSo = false;

    /* loaded from: classes19.dex */
    public enum ABType {
        FOREFFECT,
        FORCAMERA
    }

    public enum ConfigType {
        CONFIG_TYPE_AB,
        CONFIG_TYPE_SETTINGS,
        CONFIG_TYPE_DEFAULT
    }

    public enum DataType {
        BOOLEAN,
        INTEGER,
        LONG,
        FLOAT,
        STRING
    }

    public void initByteBench() {
    }

    public static class ValuePkt {
        public ABType abType;
        public ConfigType configType;
        public DataType dataType;
        public String description;
        public AtomicBoolean locked = new AtomicBoolean(false);
        public Object value;

        public ABType getABType() {
            return this.abType;
        }

        public ConfigType getConfigType() {
            return this.configType;
        }

        public DataType getDataType() {
            return this.dataType;
        }

        public <T> T getValue() {
            return (T) this.value;
        }

        public String toString() {
            Object obj = this.value;
            if (obj != null) {
                return obj.toString();
            }
            return "";
        }

        public <T> T getValueAndLock() {
            if (!this.locked.get()) {
                this.locked.set(true);
            }
            return (T) this.value;
        }

        public void setAbType(ABType aBType) {
            this.abType = aBType;
        }

        public ValuePkt updateValue(Object obj) {
            if (this.locked.get()) {
                return this;
            }
            this.value = obj;
            return this;
        }

        public ValuePkt(DataType dataType, Object obj, ConfigType configType, String str) {
            this.value = obj;
            this.dataType = dataType;
            this.configType = configType;
            this.description = str;
        }
    }

    public Map<String, ValuePkt> getConfigs() {
        return this.sConfigs;
    }

    private void initConfigCenter() {
        DataType dataType = DataType.STRING;
        ConfigType configType = ConfigType.CONFIG_TYPE_AB;
        addConfig("wide_camera_id", new ValuePkt(dataType, GeckoXAdapter.INVALID_BUCKET_ID, configType, "wide camera device id"));
        DataType dataType2 = DataType.BOOLEAN;
        Boolean bool = Boolean.FALSE;
        addConfig("veabtest_fix_crash_opt", new ValuePkt(dataType2, bool, configType, "fix some crash"));
        addConfig("veabtest_new_event_trace", new ValuePkt(dataType2, bool, configType, "add new event trace"));
        addConfig("enable_android_hdr2sdr_support", new ValuePkt(dataType2, bool, configType, "enable android hdr2sdr support"));
        addConfig("enable_android_hdr_preview_support", new ValuePkt(dataType2, bool, configType, "enable android hdr preview support"));
        addConfig("veabtest_enable_hdr_flag_supported", new ValuePkt(dataType2, bool, configType, "lv/cc hdr flag for export"));
        addConfig("enable_android_hw_hdr_compile_support", new ValuePkt(dataType2, bool, configType, "enable android hw hdr compile support"));
        addConfig("crossplat_glbase_fbo", new ValuePkt(dataType2, bool, configType, "enable crossplat glbase fbo"));
        addConfig("vboost_compile", new ValuePkt(dataType2, bool, configType, "enable vboost compile"));
        DataType dataType3 = DataType.INTEGER;
        addConfig("use_open_gl_three", new ValuePkt(dataType3, 1, configType, "use GLES3.0"));
        addConfig("vesdk_max_cache_count", new ValuePkt(dataType3, 0, configType, "config max cache count for input decode frame"));
        addConfig("gpu_syncobject_type", new ValuePkt(dataType3, 0, ConfigType.CONFIG_TYPE_DEFAULT, "GPU SyncObject type: 0-glFence; 1-eglFence; 2-glFinish"));
        Boolean bool2 = Boolean.TRUE;
        addConfig("compile_probe_use_byte264", new ValuePkt(dataType2, bool2, configType, "compile_probe use libbyte264"));
        addConfig("compile_probe_crf", new ValuePkt(dataType3, -1, configType, "compile probe use crf"));
        addConfig("compile_probe_interval_frame", new ValuePkt(dataType3, -1, configType, "compile probe interval frame"));
        addConfig("compile_probe_sleep_time", new ValuePkt(dataType3, -1, configType, "compile probe sleep time"));
        addConfig("use_byte264", new ValuePkt(dataType2, bool, configType, "use libbyte264"));
        addConfig("aeabtest_v2api", new ValuePkt(dataType2, bool, configType, "use new audiosdk api"));
        addConfig("color_space", new ValuePkt(dataType2, bool2, configType, "color space"));
        addConfig("vesdk_audiomix_replace", new ValuePkt(dataType2, bool2, configType, "vesdk_audiomix_replace"));
        addConfig("ve_enable_audio_clipping_protection_gain", new ValuePkt(dataType2, bool, configType, "Enable audio clipping protection gain to replace climiter. Code is in TEAudioComposeUnit. Use case is for video compilation."));
        addConfig("ve_enable_audio_clipping_protection_gain_experiment", new ValuePkt(dataType2, bool, configType, "Enable audio clipping protection gain experiment. Use case is for video compilation."));
        DataType dataType4 = DataType.FLOAT;
        addConfig("ve_audio_clipping_protection_gain", new ValuePkt(dataType4, Float.valueOf(1.0f), configType, "Audio clipping protection gain to replace climiter. The value should be less than 1.0f and greater than 0.f. Code is in TEAudioComposeUnit. Use case is for video compilation."));
        Float fValueOf = Float.valueOf(0.0f);
        addConfig("ve_compilation_climiter_pre_gain_db", new ValuePkt(dataType4, fValueOf, configType, "Add a pre-gain for climiter. The value should be in dB unit. Code is in TEAudioComposeUnit. Use case is for video compilation."));
        addConfig("enable_record_mpeg4", new ValuePkt(dataType2, bool, configType, "enable record mpeg4"));
        addConfig("ve_enable_record_hevc", new ValuePkt(dataType2, bool, configType, "enable record hevc"));
        addConfig("ve_record_codec_type", new ValuePkt(dataType3, 0, configType, "record codec type"));
        addConfig("vesdk_audio_hw_encoder", new ValuePkt(dataType2, bool, configType, "audio hw encoder"));
        Float fValueOf2 = Float.valueOf(-1.0f);
        addConfig("ve_recorder_fps_downgrade", new ValuePkt(dataType4, fValueOf2, configType, "Downgrading recorder fps."));
        addConfig("video_duration_opt", new ValuePkt(dataType2, bool, configType, "video_duration_opt"));
        addConfig("enable_render_lib", new ValuePkt(dataType2, bool, configType, "vesdk enable render lib"));
        addConfig("renderlib_fbo_opt", new ValuePkt(dataType2, bool, configType, "vesdk renderlib fbo opt"));
        addConfig("vesdk_use_agfxcontext", new ValuePkt(dataType2, bool, configType, "vesdk enable agfx ctx"));
        addConfig("ve_use_titan_recorder_engine", new ValuePkt(dataType2, bool, configType, "use titan recorder engine"));
        addConfig("enable_duet_gl_finish", new ValuePkt(dataType2, bool, configType, "enable duet glFinish"));
        addConfig("ve_enable_preload_effect_res", new ValuePkt(dataType2, bool, configType, "enable preload effect res"));
        addConfig("ve_disable_effect_internal_setting", new ValuePkt(dataType2, bool, configType, "disable effect internal setting"));
        addConfig("ve_enable_titan_auto_test_log", new ValuePkt(dataType2, bool, configType, "enable titan auto test log"));
        addConfig("ve_opt_first_frame", new ValuePkt(dataType2, bool, configType, "opt first frame"));
        addConfig("ve_opt_first_frame_bypass_effect_frame_cnt", new ValuePkt(dataType3, 3, configType, "opt first frame bypass effect frame cnt"));
        addConfig("ve_camera_frame_update_independent_thread", new ValuePkt(dataType2, bool, configType, "camera frame update independent thread"));
        addConfig("ve_set_camera_two_output", new ValuePkt(dataType2, bool, configType, "ve set camera two output"));
        addConfig("ve_enable_camera_metadata", new ValuePkt(dataType2, bool, configType, "enable camera metadata"));
        addConfig("ve_titan_gpu_render_opt", new ValuePkt(dataType2, bool, configType, "opt titan gpu render follow"));
        addConfig("ve_titan_init_and_start_opt", new ValuePkt(dataType2, bool, configType, "opt titan init and start follow"));
        addConfig("ve_downscale_render_and_record_origin_content", new ValuePkt(dataType3, 0, configType, "ve downscale render and record origin content"));
        addConfig("ve_camera_output_and_update_strategy", new ValuePkt(dataType3, 0, configType, "ve camera output and update strategy"));
        addConfig("ve_enable_three_buffer", new ValuePkt(dataType2, bool, configType, "enable 3 buffer"));
        addConfig("ve_async_detection", new ValuePkt(dataType2, bool, configType, "effect async detection"));
        addConfig("ve_retry_count", new ValuePkt(dataType3, 0, configType, "camera open retry"));
        addConfig("ve_retry_start_preview_count", new ValuePkt(dataType3, 0, configType, "start preview retry count"));
        addConfig("ve_enable_stop_preview_optimize", new ValuePkt(dataType2, bool, configType, "stop preview async optimize"));
        addConfig("ve_enable_compile_buffer_hw_encode", new ValuePkt(dataType2, bool, configType, "Android Hw encode compile "));
        addConfig("ve_enable_render_encode_resolution_align4", new ValuePkt(dataType2, bool, configType, "render and encode resolution can be align4"));
        addConfig("ve_small_window_double_thread_decode", new ValuePkt(dataType2, bool, configType, "ve small window double thread decode"));
        ConfigType configType2 = ConfigType.CONFIG_TYPE_SETTINGS;
        addConfig("ve_camera_enable_previewing_fallback", new ValuePkt(dataType2, bool, configType2, "camera enable previewing fallback"));
        addConfig("ve_enable_background_strategy", new ValuePkt(dataType2, bool2, configType2, "enable background strategy"));
        addConfig("ve_release_mic_timeout", new ValuePkt(dataType3, 0, configType2, "release mic timeout"));
        addConfig("ve_enable_pin_refactor", new ValuePkt(dataType2, bool, configType, "dmt take pin refactor"));
        addConfig("ve_enable_engine_monitor_report", new ValuePkt(dataType2, bool, configType, "enable engine monitor report"));
        addConfig("ve_enable_hwdecode_dequeue_inputbuffer_opt", new ValuePkt(dataType2, bool, configType, "MediaCodec dequeue video inputBuffer opt"));
        addConfig("ve_async_set_sensor_data", new ValuePkt(dataType2, bool, configType, "Send sensor data to effect asynchronously."));
        addConfig("enable_remux_color_info", new ValuePkt(dataType2, bool2, configType, "enable remux color info"));
        addConfig("remux_video_res", new ValuePkt(dataType3, -1, configType, "remux video res"));
        addConfig("ve_compile_report", new ValuePkt(dataType3, 0, configType, "compile report state"));
        addConfig("vesdk_gbu_trace_info", new ValuePkt(dataType3, 0, configType, "vesdk gbu pipeline trace info"));
        addConfig("ve_enable_compile_timeout_diagnosis", new ValuePkt(dataType2, bool, configType, "compile timeout diagnosis"));
        addConfig("ve_enable_refactor_audio", new ValuePkt(dataType2, bool, configType, "enable audio refactor"));
        addConfig("privacy_error_action", new ValuePkt(dataType3, 2, configType, "privacy_error_action"));
        addConfig("privacy_error_check_interval", new ValuePkt(dataType3, 1000, configType, "privacy_error_check_interval"));
        addConfig("privacy_error_check_threshold", new ValuePkt(dataType3, 3000, configType, "privacy_error_check_threshold"));
        addConfig("ve_enable_oes_texture_shot_screen", new ValuePkt(dataType2, bool, configType, "enable 2d texture shot screen"));
        addConfig("ve_enable_hwdecode_playback_dropframe_opt", new ValuePkt(dataType2, bool, configType, "hwdecode playback dropframe opt"));
        addConfig("ve_enable_upload_virtual_mem_size", new ValuePkt(dataType2, bool, configType, "enable upload virtual mem size"));
        addConfig("ve_enable_mpeg24vp89_hwdecoder2", new ValuePkt(dataType2, bool, configType, "enable mpeg24 vp89 hwdecoder"));
        addConfig("ve_enable_imageAlgorithmReuseAndOptForAmazing", new ValuePkt(dataType2, bool, configType, "imageAlgorithm Reuse and optForAmazing"));
        addConfig("byteVC1_10bit_hardware_encoder_timeout", new ValuePkt(dataType3, 10000, configType, "byteVC1 10bit hardware encoder timeout params"));
        addConfig("ve_enable_memory_mode", new ValuePkt(dataType2, bool, configType, "enable low memory mode"));
        addConfig("ve_low_memory_threshold", new ValuePkt(dataType3, 300, configType, "low memory mode threshold"));
        addConfig("ve_compile_codec_type", new ValuePkt(dataType3, 0, configType, "compile support bytevc1 encode"));
        addConfig("ve_compile_hw_bytevc1_max_pixel_count", new ValuePkt(dataType3, 8294400, configType, "compile bytevc1 max pixel count"));
        addConfig("ve_enable_sys_karaoke", new ValuePkt(dataType2, bool, configType2, "enable sys karaoke"));
        addConfig("ve_enable_common_earback", new ValuePkt(dataType2, bool2, configType2, "enable common earback"));
        addConfig("ve_enable_aaduio", new ValuePkt(dataType2, bool2, configType2, "enable aaudio"));
        addConfig("ve_enable_pip_resolution_opt", new ValuePkt(dataType2, bool, configType, "enable pip resolution opt"));
        addConfig("ve_hardware_encode_fallback", new ValuePkt(dataType3, 0, configType, "config for hardware encode fallback to soft, DO NOT set NON-ZERO ON LINE"));
        addConfig("ve_asf_amount", new ValuePkt(dataType4, fValueOf2, configType, "ve_asf_amount"));
        addConfig("ve_asf_over_ratio", new ValuePkt(dataType4, fValueOf2, configType, "ve_asf_over_ratio"));
        addConfig("ve_asf_gpu_power_level", new ValuePkt(dataType3, 4, configType, "ve_asf_gpu_power_level"));
        addConfig("ve_asf_init_delay_frame_cnt", new ValuePkt(dataType3, 0, configType, "ve_asf_init_delay_frame_cnt"));
        addConfig("ve_asf_process_delay_frame_cnt", new ValuePkt(dataType3, 0, configType, "ve_asf_process_delay_frame_cnt"));
        addConfig("ve_duet_audio_delay_mt_opt", new ValuePkt(dataType4, fValueOf, configType, "Duet audio delay mt optimize. 0 is no opt."));
        addConfig("ve_enable_optimize_audio_delay", new ValuePkt(dataType3, 0, configType, "opt audio delay when stop record"));
        addConfig("ve_enable_vboost", new ValuePkt(dataType2, bool, configType, "opt performance when open/close camera and stop record"));
        addConfig("ve_vboost_timeout", new ValuePkt(dataType3, Integer.valueOf(LivePhotoEditExperiments.DEFAULT), configType2, "VBoost timeout"));
        addConfig("ve_enable_effect_render_without_glreadpixels", new ValuePkt(dataType2, bool, configType, "enable effect render without glreadpixels"));
        addConfig("ve_enable_global_decoder_pool", new ValuePkt(dataType3, 0, configType, "enable global decoder pool"));
        addConfig("ve_enable_decoder_dispatch", new ValuePkt(dataType3, 0, configType, "enable global dispatch for decoder tasks"));
        addConfig("ve_enable_decoder_dispatch2", new ValuePkt(dataType3, 0, configType, "enable global dispatch "));
        addConfig("ve_disable_ffmpeg_command", new ValuePkt(dataType2, bool, configType, "ve_disable_ffmpeg_command "));
        addConfig("ve_enable_decoder_schedule_opt_hw", new ValuePkt(dataType3, 0, configType, "enable decoder schedule for hw"));
        addConfig("ve_enable_fix_seek_last_frame", new ValuePkt(dataType2, bool2, configType, "fix seek no last frame"));
        addConfig("ve_enable_first_reader_preload", new ValuePkt(dataType2, bool, configType, "first frame reader preload"));
        addConfig("ve_enable_first_reader_preload_preview", new ValuePkt(dataType2, bool, configType, "first frame reader preload for preview"));
        addConfig("ve_enable_readermanager_refactor", new ValuePkt(dataType2, bool, configType, "description tevideoreader manager refactor"));
        addConfig("ve_enable_readermanager_global", new ValuePkt(dataType2, bool, configType, "description tevideoreader manager global"));
        addConfig("ve_enable_video_frame_cache", new ValuePkt(dataType3, 0, configType, "andorid support video frame cache"));
        addConfig("ve_enable_schdule_device_capability_opt", new ValuePkt(dataType3, 0, configType, "description enable  device monitor opt"));
        addConfig("ve_enable_schdule_preload", new ValuePkt(dataType3, 0, configType, "ve_enable_schdule_preload"));
        addConfig("ve_hwdecode_support_rt_and_or", new ValuePkt(dataType2, bool, configType, "hw decode support real-time and operating-rate"));
        addConfig("ve_camera_enable_preview_fake_frame", new ValuePkt(dataType2, bool, configType, "ve camera enable preview fake frame"));
        addConfig("ve_camera_enable_preview_fake_frame_gaussian_blur", new ValuePkt(dataType2, bool, configType, "ve camera enable preview fake frame gaussian_blur"));
        addConfig("ve_camera_enable_preview_pure_color_background", new ValuePkt(dataType2, bool, configType, "ve_camera_enable_preview_pure_color_background"));
        addConfig("ve_camera_preview_pure_color_background_rgba", new ValuePkt(dataType3, 0, configType, "ve_camera_preview_pure_color_background_rgba"));
        addConfig("ve_mediacodec_resource_reasonable_distribute", new ValuePkt(dataType2, bool, configType, "mediacodec resource reasonable distribute"));
        addConfig("ve_aec_sample_rate_opt", new ValuePkt(dataType2, bool, configType, "aec sample rate opt"));
        addConfig("vesdk_ffmpeg_enable_video_timestamp_monotonic", new ValuePkt(dataType2, bool, configType, "enable ffmpeg video timestamp monotonic"));
        addConfig("ve_titan_release_block_time_real", new ValuePkt(dataType3, -1, configType, "Titan release block time"));
        addConfig("ve_shotscreen_delay_max_frame", new ValuePkt(dataType3, 20, configType2, "shotscreen delay max frame"));
        addConfig("ve_shotscreen_delay_threshold", new ValuePkt(dataType3, 10, configType2, "shotscreen delay light frame num threshold"));
        addConfig("ve_enable_audio_reader_preload_reuse", new ValuePkt(dataType2, bool, configType, "support audioReader preload and reuse"));
        addConfig("ve_enable_veimage_optimize_quality", new ValuePkt(dataType2, bool, configType, "VEImage enable optimize quality"));
        addConfig("ve_titan_follow_shot_independent_thread", new ValuePkt(dataType2, bool, configType, "follow shot independent thread."));
        addConfig("ve_titan_cross_plat_recorder_graph", new ValuePkt(dataType2, bool, configType, "enable cross platform recorder graph for titan."));
        addConfig("ve_enable_seek_preload_drop_frame", new ValuePkt(dataType2, bool, configType, "seek and preload drop frame"));
        addConfig("ve_enable_amazing_feature_handle_cache", new ValuePkt(dataType2, bool, configType, "amazing feature handle cache"));
        addConfig("ve_enable_image_preload", new ValuePkt(dataType2, bool, configType, "enable image preload when display"));
        addConfig("ve_ban_hw_extra_data_loop", new ValuePkt(dataType2, bool, configType, "Ban mediacodec sps/pps loop & some opt"));
        addConfig("ve_titan_max_count_of_render_frame_buffer", new ValuePkt(dataType3, 30, configType, "Set max count of titan`s frame buffer cache"));
        addConfig("ve_enable_amazing_feature_handle_preload", new ValuePkt(dataType2, bool, configType, "amazing feature handle preload"));
        addConfig("ve_enable_titan_audio_graph_refactor", new ValuePkt(dataType2, bool, configType, "enable titan audio graph refactor."));
        addConfig("ve_enable_bgm_mic_delay_opt", new ValuePkt(dataType2, bool, configType, "enable bgm mic delay opt"));
        addConfig("ve_enable_luma_detect_ec", new ValuePkt(dataType2, bool, configType, "enable luma detect ec"));
        addConfig("ve_enable_luma_detect", new ValuePkt(dataType2, bool2, configType, "enable luma detect"));
        addConfig("ve_luma_detect_ec_exe_rate", new ValuePkt(dataType3, 15, configType, "luma detect ec execute rate"));
        addConfig("ve_titan_release_gpu_resource", new ValuePkt(dataType2, bool, configType, "titan release gpu resource."));
        addConfig("ve_enable_recorder_native_api", new ValuePkt(dataType2, bool, configType, "enable recorder native api"));
        addConfig("ve_anable_codec2_output_format_align_16", new ValuePkt(dataType2, bool, configType, "enable mediacodec output format align 16"));
        addConfig("ve_enable_titan_engine_monitor", new ValuePkt(dataType2, bool, configType2, "enable titan engine monitor"));
        addConfig("vesdk_use_bytevcremux_in_publish", new ValuePkt(dataType2, bool, configType, "enable bytevc1 remux"));
        addConfig("ve_enable_forward_ongoingseek_opt", new ValuePkt(dataType2, bool, configType, "enable forward ongoingseek opt"));
        addConfig("ve_enable_video_reader_hw_overload_fallback_opt", new ValuePkt(dataType2, bool, configType, "enable video reader hw_overload fallback opt"));
        addConfig("enable_lens_smart_adjust", new ValuePkt(dataType2, bool2, configType, "enable lens smart adjust"));
        addConfig("enable_lens_edit_async_process", new ValuePkt(dataType2, bool, configType, "enable lens async process"));
        addConfig("enable_lens_edit_params", new ValuePkt(dataType, "", configType, "enable_lens_edit_params"));
        addConfig("ve_effect_memory_config", new ValuePkt(dataType, "", configType, "effect memory info config"));
        addConfig("EnableImageTextureCache", new ValuePkt(dataType2, bool, configType, "EnableImageTextureCache"));
        addConfig("enable_frame_texture_cache", new ValuePkt(dataType3, 0, configType, "enable_frame_texture_cache"));
        addConfig("EnableImageTextureCacheForMultiTrack", new ValuePkt(dataType2, bool, configType, "EnableImageTextureCacheForMultiTrack"));
        addConfig("ve_enable_adaptive_encode_level", new ValuePkt(dataType2, bool, configType, "enable adaptive encode level"));
        addConfig("ve_enable_limit_min_encode_fps", new ValuePkt(dataType2, bool2, configType, "enable limit min encode fps"));
        addConfig("ve_encoder_qp_range", new ValuePkt(dataType, "", configType, "encoder qp range"));
        addConfig("ve_encoder_qp_range_for_recorder", new ValuePkt(dataType, "", configType, "encoder qp range for recorder"));
        addConfig("ve_encoder_b_frame", new ValuePkt(dataType, "", configType, "encoder b frame"));
        addConfig("veabtest_hdr_effect_optimization", new ValuePkt(dataType2, bool, configType, "description hdr video effect optimization, hdr2sdr effect sdr2hdr"));
        addConfig("ve_encoder_initial_qp", new ValuePkt(dataType, "", configType, "encoder initial qp"));
        addConfig("ve_compile_remux_bitrate_json", new ValuePkt(dataType, "", configType, "compile remux bitrate json"));
        addConfig("veabtest_remuxerror_fix_1280", new ValuePkt(dataType2, bool2, configType, "veabtest remuxerror fix 1280"));
        addConfig("ve_enable_hw_decoder_support_rotate", new ValuePkt(dataType2, bool, configType, "enable hw decoder support rotate"));
        addConfig("ve_enable_uri_convert_android_q", new ValuePkt(dataType2, bool2, configType, "enable uri convert android q"));
        addConfig("ve_enable_uri_convert_android_q_cache", new ValuePkt(dataType2, bool2, configType, "enable uri convert android q cache"));
        addConfig("ve_titan_thread_pool_opt", new ValuePkt(dataType3, 0, configType, "enable titan thread pool opt."));
        addConfig("ve_compile_gl_fence_ab", new ValuePkt(dataType3, 0, configType, "compile glfence, 0 - glfinish; 1 - glfence & wait on server; 2 - glfence & wait on client"));
        addConfig("veabtest_enablePreviewQualityOpt", new ValuePkt(dataType2, bool, configType, "enable preview quality opt"));
        addConfig("veabtest_enableUpSamplingOpt", new ValuePkt(dataType2, bool, configType, "enable upsampling opt"));
        addConfig("veabtest_enableDownSamplingOpt", new ValuePkt(dataType2, bool, configType, "enable udownsampling render screen opt"));
        addConfig("veabtest_enableGradientCanvasOpt", new ValuePkt(dataType2, bool, configType, "enable gradient canvas opt"));
        addConfig("veabtest_enableCrossplatCanvasOpt", new ValuePkt(dataType2, bool, configType, "enable crossplat canvas opt"));
        addConfig("veabtest_enableCrossplatCanvasDownscaleOpt", new ValuePkt(dataType2, bool, configType, "enable crossplat canvas downscale opt"));
        addConfig("ve_enable_compile_hw_encoder_opt", new ValuePkt(dataType2, bool, configType, "enable hw compile encoder optimization"));
        addConfig("ve_onekey_cv_detect_frame", new ValuePkt(dataType3, 3, configType, "cv detect frame"));
        addConfig("ve_onekey_process_all_algo_params", new ValuePkt(dataType, "", configType, "lens onekey all algo params"));
        addConfig("ve_onekey_detect_denoise_result", new ValuePkt(dataType3, -1, configType, "the detect result of denoise"));
        addConfig("ve_onekey_detect_scene_case_result", new ValuePkt(dataType3, -1, configType, "the detect result of scene case"));
        addConfig("ve_audio_source_type", new ValuePkt(dataType3, 1, configType, "set recorder audio source type"));
        addConfig("ve_enable_lv_audio_graph_refactor", new ValuePkt(dataType2, bool, configType, "enable lv audio graph refactor"));
        addConfig("ve_enable_odd_display", new ValuePkt(dataType3, 0, configType, "ve enable odd display"));
        addConfig("ve_enable_img_downsample_calculate_opt", new ValuePkt(dataType2, bool, configType, "ve enable img downsample calculate opt"));
        addConfig("ve_enable_sys_image_decoder", new ValuePkt(dataType2, bool, configType, "ve enable sys image decoder"));
        addConfig("ve_enable_recorder_veperformance", new ValuePkt(dataType3, 0, configType, "ve_enable_recorder_veperformance"));
        addConfig("ve_enable_editor_veperformance_android", new ValuePkt(dataType3, 0, configType, "ve_enable_editor_veperformance_android"));
        addConfig("ve_enable_fastlanczos_edit_display", new ValuePkt(dataType2, bool, configType, "ve enable fastlanczos edit display"));
        addConfig("ve_enable_bytebench", new ValuePkt(dataType2, bool2, configType, "ve enable get result from bytebench"));
        addConfig("ve_enable_model_hot_update", new ValuePkt(dataType2, bool, configType, "enable model hot update"));
        addConfig("ve_compile_hide_ve_metadata", new ValuePkt(dataType2, bool, configType, "hide ve metadata"));
        addConfig("ve_enable_part_remux", new ValuePkt(dataType2, bool, configType, "enable part remux optimization"));
        addConfig("ve_enable_seek_parallel_decode", new ValuePkt(dataType2, bool, configType, "ve enable seek parallel decode"));
        addConfig("ve_enable_seek_backward_drop_opt", new ValuePkt(dataType2, bool, configType, "ve enable seek backward opt"));
        addConfig("ve_enable_veimage_gl_nearst", new ValuePkt(dataType3, 0, configType, "ve enable veimage gl nearst"));
        addConfig("ve_enable_veimage_lanczos_resample", new ValuePkt(dataType3, 0, configType, "ve enable veimage lanczos resample"));
        addConfig("ve_enable_veimage_publish_dp", new ValuePkt(dataType2, bool, configType, "ve enable veimage publish dp"));
        addConfig("ve_enable_veimage_smart_composition", new ValuePkt(dataType2, bool, configType, "ve enable veimage smart composition"));
        addConfig("ve_enable_veimage_smart_composition_lens_para", new ValuePkt(dataType, "", configType, "ve enable veimage smart composition lens para"));
        addConfig("ve_enable_veimage_render_cache", new ValuePkt(dataType2, bool2, configType, "ve enable veimage render cache"));
        addConfig("ve_enable_veimage_open_contrast", new ValuePkt(dataType2, bool2, configType, "ve enable veimage open contrast"));
        addConfig("ve_enable_matting_optimize", new ValuePkt(dataType3, 0, configType, "ve enable matting optimize"));
        addConfig("ve_enable_veimage_compress_quality", new ValuePkt(dataType3, 100, configType, "ve nable veimage compress quality"));
        addConfig("ve_enable_fix_ve_image_event_track", new ValuePkt(dataType2, bool2, configType, "ve enable fix ve image event track"));
        addConfig("ve_enable_android_webp_encode_opt", new ValuePkt(dataType2, bool, configType, "ve enable webp encode optimization"));
        addConfig("ve_enable_matting_use_hw", new ValuePkt(dataType3, 0, configType, "ve enable matting use hw"));
        addConfig("ve_enable_backend_dispatch", new ValuePkt(dataType, "", configType, "ve_enable_backend_dispatch"));
        addConfig("ve_enable_matting_backend", new ValuePkt(dataType2, bool, configType, "ve_enable_matting_backend"));
        addConfig("ve_kernel_enable_new_thread_model", new ValuePkt(dataType2, bool, configType, "ve kernel: use the new thread model."));
        addConfig("ve_kernel_enable_new_thread_model_for_edit_compile", new ValuePkt(dataType2, bool, configType, "ve kernel: use the new thread model for edit and compile."));
        addConfig("ve_kernel_enable_config_new_thread_model_by_ab", new ValuePkt(dataType2, bool, configType, "ve kernel: use ab to config new thread model."));
        addConfig("ve_kernel_max_num_of_core_workers_in_new_thread_model", new ValuePkt(dataType3, 10, configType, "ve kernel: the max number of core workers in new thread model."));
        addConfig("ve_kernel_max_num_of_works_for_core_worker_in_new_thread_model", new ValuePkt(dataType3, 10, configType, "ve kernel: the max number of works for core worker in new thread model."));
        addConfig("ve_kernel_new_thread_model_thread_bound_name", new ValuePkt(dataType2, bool, configType, "ve kernel new thread model use thread bound name."));
        addConfig("ve_enable_high_gif_optimize", new ValuePkt(dataType3, 0, configType, "ve_enable_high_gif_optimize"));
        addConfig("ve_enable_global_preload", new ValuePkt(dataType3, 0, configType, "ve_enable_global_preload"));
        addConfig("ve_titan_hw_dec_res_min_side", new ValuePkt(dataType3, -1, configType, "If titan decode video`s min side >= this size will use hardware decoder"));
        addConfig("ve_enable_titan_multi_speed_opt", new ValuePkt(dataType2, bool, configType, "ve enable titan multi speed opt"));
        addConfig("ve_enable_aaudio_mic_record", new ValuePkt(dataType2, bool, configType, "enable aaudio mic recording"));
        addConfig("ve_enable_audio_track_play", new ValuePkt(dataType2, bool, configType, "enable audio track fallback solution"));
        addConfig("ve_enable_audio_track_adjustment", new ValuePkt(dataType3, 0, configType, "enable audio track av sync adjustment"));
        addConfig("ve_max_supported_effect_video_players", new ValuePkt(dataType3, 2, configType, "maximum video players supported in VideoPlayerInterface"));
        addConfig("ve_enable_aaudio_unit", new ValuePkt(dataType2, bool, configType, "enable audio rendering using aaudio in the editor"));
        addConfig("ve_enable_aaudio_for_audio_track", new ValuePkt(dataType2, bool, configType, "enable audio rendering using aaudio in the recorder instead of audiotrack"));
        addConfig("ve_enable_aaudio_for_opensl", new ValuePkt(dataType2, bool, configType, "enable audio rendering using aaudio in the recorder instead of opensl"));
        addConfig("ve_override_recorder_buffer_size", new ValuePkt(dataType3, 0, configType, "buffer size for recorder audio playback"));
        addConfig("ve_override_recorder_sample_count", new ValuePkt(dataType3, 0, configType, "audio organize samples count for recorder audio playback"));
        addConfig("ve_enable_always_on_audio_stream", new ValuePkt(dataType2, bool, configType, "send silence in place of stopping audio stream for recorder audio playback"));
        addConfig("ve_report_frequency", new ValuePkt(dataType3, 3, configType, "ve report frequency"));
        addConfig("ve_enable_titan_nv21_buffer_render_chain", new ValuePkt(dataType2, bool, configType, "enable titan nv21 buffer render chain"));
        addConfig("ve_enable_titan_opt_lanczos_screen", new ValuePkt(dataType2, bool, configType, "ve enable titan opt lanczos for screen"));
        addConfig("ve_content_adaptive_coding_mode", new ValuePkt(dataType3, -1, configType, "ve set content adaptive coding mode"));
        addConfig("ve_ffmpeg_codec_mem_reuse", new ValuePkt(dataType2, bool, configType, "ve use ffmpeg codec buffer pool in bytevc1 decode"));
        addConfig("ve_camera_prop_cache", new ValuePkt(dataType2, bool, configType, "read camera prop in cache for next use"));
        addConfig("ve_camera_preload_effect_algo", new ValuePkt(dataType2, bool, configType, "ve camera preload effect algo"));
        addConfig("ve_shot_screen_two_frame_opt", new ValuePkt(dataType3, 0, configType, "shot screen two frame opt"));
        addConfig("ve_titan_camera_cpu_opt", new ValuePkt(dataType2, bool, configType, "opt TECameraServer thread cpu"));
        addConfig("ve_recorder_encode_gop_size", new ValuePkt(dataType3, 0, configType, "override recorder encode gop size"));
        addConfig("ve_editor_first_frame_with_surface_opt", new ValuePkt(dataType2, bool, configType, "draw first frame when surface is ready"));
        addConfig("veabtest_compile_async_pipeline_processor", new ValuePkt(dataType2, bool, configType, "compile use async pipeline processor"));
        addConfig("ve_titan_init_thread_pool_opt", new ValuePkt(dataType2, bool, configType, "opt opengl create message in initthreadpool"));
        addConfig("veabtest_compile_hash_opt", new ValuePkt(dataType2, bool, configType, "compile hash opt"));
        addConfig("ve_titan_shot_screen_opt", new ValuePkt(dataType3, 0, configType, "shoot screen use bitmap but except shoot two frame"));
        addConfig("ve_effect_segment_and_filter_reuse", new ValuePkt(dataType2, bool, configType, "reuse effect segment and filter process"));
        addConfig("ve_enable_nth_preview_frame_callback", new ValuePkt(dataType3, -1, configType, "Enable the N-th preview frame callback"));
        addConfig("ve_applog_opt", new ValuePkt(dataType2, bool, configType, "applog opt"));
        addConfig("veabtest_applog_only_report_bussiness", new ValuePkt(dataType2, bool, configType, "enable report business only"));
        addConfig("ve_fix_mediacodec_decode_runloop", new ValuePkt(dataType2, bool, configType, "fix mediacodec decode runloop"));
        addConfig("ve_image_texture_size_opt", new ValuePkt(dataType3, 0, configType, "opt image size when decode"));
        addConfig("ve_fix_blend_only_texture", new ValuePkt(dataType2, bool, configType, "fix blend only texture"));
        addConfig("ve_editor_texture_opt", new ValuePkt(dataType2, bool, configType, "editor texture opt"));
        addConfig("ve_fix_canvas_clear", new ValuePkt(dataType2, bool, configType, "fix canvas clear"));
        addConfig("ve_editor_template_stat", new ValuePkt(dataType2, bool, configType, "editor template stat"));
        addConfig("ve_editor_video_anim_opt", new ValuePkt(dataType3, 0, configType, "opt video anim mem"));
        addConfig("ve_editor_video_anim_cache", new ValuePkt(dataType3, 0, configType, "opt video anim cache and fps"));
        addConfig("ve_editor_video_anim_preload", new ValuePkt(dataType3, 0, configType, "opt anim load time"));
        addConfig("ve_editor_gbu_size_opt", new ValuePkt(dataType3, 0, configType, "opt editor gbu size"));
        addConfig("ve_editor_debug_canvas_red", new ValuePkt(dataType2, bool, configType, "render canvas with red color"));
        addConfig("ve_editor_debug_log", new ValuePkt(dataType2, bool, configType, "open ve debug log"));
        addConfig("ve_editor_get_display_image_size_opt", new ValuePkt(dataType2, bool, configType, "getDisplayImage size opt"));
        addConfig("ve_editor_texture_opt_two", new ValuePkt(dataType2, bool, configType, "editor texture opt two"));
        addConfig("veabtest_reuse_diff_size_texture", new ValuePkt(dataType2, bool, configType, "reuse texture with different size (resolution) in verenderer, android only"));
        addConfig("veabtest_mediacodec_fix_powervr", new ValuePkt(dataType2, bool, configType, "fix mtk driver bugs in mediacodec api, android only"));
        addConfig("veabtest_gles_render_experiment", new ValuePkt(dataType3, 0, configType, "used for gles driver debugging while some bugs unable to be reproduced locally, android only"));
        addConfig("veabtest_destroy_gl_context_with_mutex", new ValuePkt(dataType2, bool, configType, "use mutex to avoid parallel glcontext destroy, android only"));
        addConfig("veabtest_unbind_agfx_and_glbase_fbo", new ValuePkt(dataType2, bool, configType, "unbind agfx and glbase fbo ab, used for cc experiment only"));
        addConfig("veabtest_reuse_diff_size_texture_del_and_new", new ValuePkt(dataType3, 0, configType, "reuse texture with different size by delete-new, android cc only"));
        addConfig("ve_enable_camera_fps_double_check_in_image_mode", new ValuePkt(dataType2, bool2, configType, "ve enable camera fps double check in image mode"));
        addConfig("ve_enable_encode_operating_rate", new ValuePkt(dataType3, 0, configType, "ve enable encode operating rate"));
        addConfig("ve_encode_support_operating_rate", new ValuePkt(dataType, "", configType, "ve encode support operating rate"));
        addConfig("ve_decode_support_operating_rate", new ValuePkt(dataType, "", configType, "ve decode support operating rate"));
        addConfig("ve_enable_record_encode_operating_rate", new ValuePkt(dataType3, 0, configType, "ve enable record encode operating rate"));
        addConfig("ve_enable_set_preview_surface_priority", new ValuePkt(dataType2, bool, configType, "ve enable set preview surface priority"));
        addConfig("ve_enable_editor_fake_frame_aspect", new ValuePkt(dataType2, bool, configType, "ve enable editor fake frame aspect"));
        addConfig("ve_enable_fix_detach_wav_format", new ValuePkt(dataType2, bool2, configType, "ve enable fix detach wav format for detachAudioFromVideos"));
        addConfig("ve_enable_pass_effect_when_no_effect_filter", new ValuePkt(dataType2, bool, configType, "ve enable pass effect when no effect filter"));
        addConfig("ve_encode_color_space_bt601", new ValuePkt(dataType2, bool, configType, "ve encode color space bt601"));
        addConfig("ve_smartcodec_video_json_setting", new ValuePkt(dataType, "", configType, "ve smartcodec video json setting"));
        addConfig("ve_crop_encode_operating_rate", new ValuePkt(dataType3, 0, configType, "ve crop encode operating rate"));
        addConfig("ve_enanle_titan_audio_decode_time_opt", new ValuePkt(dataType2, bool, configType, "ve enable titan audio decode time opt"));
        addConfig("ve_enable_recorder_bitratio_calibrate", new ValuePkt(dataType2, bool, configType, "ve enable recorder bitratio calibrate"));
        addConfig("ve_enable_encode_buffer_operating_rate", new ValuePkt(dataType2, bool2, configType, "ve enable encode buffer operating rate"));
        addConfig("ve_enable_opt_hwdecode_moire", new ValuePkt(dataType2, bool, configType, "ve enable opt hw decode moire"));
        addConfig("ve_enable_recorder_effect_texture_pool", new ValuePkt(dataType2, bool, configType, "enable recorder effect bin texture pool"));
        addConfig("ve_enable_first_frame_opt_public", new ValuePkt(dataType2, bool, configType, "ve enable first frame opt of public api"));
        addConfig("ve_enable_opt_hwencode_dts", new ValuePkt(dataType2, bool, configType, "ve enable opt hw encode dts"));
        addConfig("ve_enable_preview_size_change_opt1", new ValuePkt(dataType2, bool, configType, "ve enable preview size change optimize solution 1"));
        addConfig("ve_gif_decoder_cache", new ValuePkt(dataType2, bool, configType, "ve gif decoder cache"));
        addConfig("ve_enable_titan_video_decode_opt", new ValuePkt(dataType2, bool, configType, "ve titan video decode opt"));
        addConfig("veabtest_enableFeaturePcmf32", new ValuePkt(dataType2, bool, configType, "ve set audio pipeline pcm format f32"));
        addConfig("ve_enable_export_pip_opt", new ValuePkt(dataType2, bool, configType, "ve enable export pip opt"));
        addConfig("veabtest_enableFeatureAudioEncodeSetCutOff", new ValuePkt(dataType2, bool, configType, "enable audio encode set cutoff 18k"));
        addConfig("veabtest_opt_canvas_by_check_filter", new ValuePkt(dataType2, bool, configType, "ve enable canvas by check filter"));
        addConfig("ve_enable_compile_param_dump", new ValuePkt(dataType2, bool, configType, "ve enable compile config dump"));
        addConfig("veabtest_enable_seek_noise_opt", new ValuePkt(dataType2, bool, configType, "enable seek noise opt"));
        addConfig("veabtest_enable_effect_super_resolution", new ValuePkt(dataType2, bool, configType, "enable effect super resolution"));
        addConfig("veabtest_enable_unifygraphstate", new ValuePkt(dataType2, bool2, configType, "ve enable unify graph state"));
        addConfig("ve_enable_titan_audio_chain_reader_init", new ValuePkt(dataType2, bool, configType, "ve enable titan audio chain reader init"));
        addConfig("veabtest_hevc_seek_optimization", new ValuePkt(dataType2, bool, configType, "ve hevc seek optimization"));
        addConfig("veabtest_aboffline_performance", new ValuePkt(dataType2, bool, configType, "ve enable the AB offline key for performance"));
        addConfig("veabtest_aboffline_jy_android", new ValuePkt(dataType2, bool, configType, "ve enable the LV Android AB offline key for performance"));
        addConfig("ve_enable_cache_file_info_opt", new ValuePkt(dataType2, bool, configType, "ve enable cache file info opt"));
        addConfig("ve_enable_operating_rate_support_2k4k", new ValuePkt(dataType2, bool, configType, "ve enable operating rate support 2k4k"));
        addConfig("ve_enable_titan_multitrack_decode", new ValuePkt(dataType2, bool, configType, "ve enable multitrack decode"));
        addConfig("ve_enable_titan_sw_encode", new ValuePkt(dataType2, bool, configType, "ve enable sw encode"));
        addConfig("veabtest_enable_titan_async_stop", new ValuePkt(dataType2, bool, configType, "ve titan enable async stop"));
        addConfig("veabtest_enable_effect_output_tex_cache_opt", new ValuePkt(dataType2, bool, configType, "enable effectSDK output texture 3 buffer"));
        addConfig("veabtest_enable_follow_shot_gl_crash_fix", new ValuePkt(dataType2, bool2, configType, "enable follow shot gl crash fix"));
        addConfig("veabtest_decode_av_sync", new ValuePkt(dataType2, bool, configType, "ve decode av sync"));
        addConfig("ve_enable_crossplat_logic_unify", new ValuePkt(dataType2, bool2, configType, "ve enable crossplat logic unify"));
        addConfig("veabtest_get_media_info_optimization", new ValuePkt(dataType2, bool, configType, "ve enable get media info optimization"));
        addConfig("veabtest_find_stream_info_optimization", new ValuePkt(dataType2, bool, configType, "ve enable find stream info optimization"));
        addConfig("veabtest_media_mime_type_opt", new ValuePkt(dataType2, bool, configType, "ve enable get media mime type opt"));
        addConfig("ve_enable_recorder_encode_glcontext_reuse", new ValuePkt(dataType2, bool2, configType, "ve enable recorder encode glcontext reuse"));
        addConfig("veabtest_enbale_readerunit_merge_fps_pts", new ValuePkt(dataType2, bool, configType, "ve enable merge byfps and bypts"));
        addConfig("ve_enable_realtime_camext_bin", new ValuePkt(dataType2, bool2, configType, "ve enable realtime camext bin"));
        addConfig("ve_enable_error_code_opt", new ValuePkt(dataType2, bool, configType, "ve enable error code opt"));
        addConfig("ve_unify_new_compile_strategy", new ValuePkt(dataType2, bool, configType, "ve unify new compile strategy"));
        addConfig("ve_enable_result_opt", new ValuePkt(dataType2, bool2, configType, "ve enable result opt"));
        addConfig("ve_enable_hw_decoder_use_surfacetexture_matrix", new ValuePkt(dataType2, bool, configType, "description hw decoder use surfacetexture matrix"));
        addConfig("veabtest_fixAudioDriveEOS", new ValuePkt(dataType2, bool, configType, "veabtest_fixAudioDriveEOS"));
        addConfig("veabtest_hook_image_copy", new ValuePkt(dataType2, bool, configType, "ve enable hook android::ImageCopy to fix crash on SM7325"));
        addConfig("ve_enable_resize_image_optimize", new ValuePkt(dataType2, bool, configType, "ve enable use libyuv::ARGBScale to scale rgba image"));
        addConfig("veabtest_enable_editor_matting", new ValuePkt(dataType2, bool, configType, "ve_enable_editor_matting"));
        addConfig("veabtest_matting_async_count", new ValuePkt(dataType3, 0, configType, "TEBachMattingProcessUnit async matting thread count"));
        addConfig("veabtest_matting_complete_segment", new ValuePkt(dataType2, bool, configType, "matting complete segment"));
        addConfig("ve_enable_algorithm_cache", new ValuePkt(dataType2, bool, configType, "ve enable algorithm pre cache"));
        addConfig("ve_update_rich_text_opt", new ValuePkt(dataType2, bool, configType, "ve update rich text api opt"));
        addConfig("veabtest_opt_alg_las_opt", new ValuePkt(dataType2, bool, configType, "optimaize lvs algorithm"));
        addConfig("ve_enable_commit_opt", new ValuePkt(dataType2, bool, configType, "ve enable commit opt"));
        addConfig("ve_enable_transition_opt", new ValuePkt(dataType2, bool, configType, "ve enable transition opt"));
        addConfig("ve_enable_track_effect", new ValuePkt(dataType2, bool, configType, "ve enable track effect"));
        addConfig("ve_enable_effects_atomic", new ValuePkt(dataType2, bool, configType, "ve enable effectsatomic"));
        addConfig("ve_enable_swing_clear_texture", new ValuePkt(dataType2, bool2, configType, "ve_enable_swing_clear_texture"));
        addConfig("veabtest_report_predict_compile_file_info", new ValuePkt(dataType2, bool, configType, "veabtest_report_predict_compile_file_info"));
        addConfig("ve_enable_sw_encode_process_opt", new ValuePkt(dataType2, bool, configType, "ve_enable_editor_sw_encode_opt"));
        addConfig("veabtest_fix_anr_of_audio_player", new ValuePkt(dataType2, bool, configType, "fix anr of release engine"));
        addConfig("ve_enable_change_surface_opt", new ValuePkt(dataType2, bool, configType, "enable change surface optimize"));
        addConfig("veabtest_record_thread_priority", new ValuePkt(dataType3, 0, configType, "change record thread priority"));
        addConfig("veabtest_enbale_refresh_display_frame_opt", new ValuePkt(dataType2, bool, configType, "veabtest_enbale_refresh_display_frame_opt"));
        addConfig("ve_enable_seek_with_speed", new ValuePkt(dataType2, bool, configType, "ve_enable_seek_with_speed"));
        addConfig("ve_enable_hms_qr_scan", new ValuePkt(dataType2, bool, configType, "enable change hms qrcode scan"));
        addConfig("ve_enable_hms_scan_types", new ValuePkt(dataType3, 1, configType, "set hms scan types"));
        addConfig("ve_enable_hms_scan_zoom", new ValuePkt(dataType3, 5, configType, "enable hms scan zoom & reset max count"));
        addConfig("ve_enable_refresh_opt", new ValuePkt(dataType2, bool, configType, "ve refresh opt"));
        addConfig("veabtest_enable_switch_sticker", new ValuePkt(dataType2, bool, configType, "veabtest_enable_switch_sticker"));
        addConfig("veabtest_fix_large_audio_sample_anr", new ValuePkt(dataType2, bool2, configType, "fix large audio sample anr"));
        addConfig("veabtest_audio_gbu_refactor_1", new ValuePkt(dataType2, bool, configType, "audio gbu refactor 1"));
        addConfig("veabtest_adjust_audio_effect_order", new ValuePkt(dataType2, bool, configType, "apply audio effect in the specified order"));
        addConfig("veabtest_optimizeAudioDelayOpt", new ValuePkt(dataType2, bool, configType, "veabtest_optimizeAudioDelayOpt"));
        addConfig("veabtest_export_audio_quality_opt", new ValuePkt(dataType2, bool, configType, "enable audio quality option when export"));
        addConfig("veabtest_RemoveUnusedCanvasHandler", new ValuePkt(dataType2, bool, configType, "veabtest_RemoveUnusedCanvasHandler"));
        addConfig("ve_enable_effect_delay_init", new ValuePkt(dataType2, bool, configType, "enable effect delay init"));
        addConfig("ve_enable_record_effect_lazy_loading", new ValuePkt(dataType2, bool, configType, "record effect lazy loading"));
        addConfig("veabtest_asyncCopyAndConcat", new ValuePkt(dataType2, bool, configType, "veabtest_asyncCopyAndConcat"));
        addConfig("ve_enable_recorder_simply_project", new ValuePkt(dataType2, bool, configType, "Recorder simply project switch"));
        addConfig("ve_hwencode_detect_duration", new ValuePkt(dataType3, 0, configType, "ve hwencode detect duration"));
        addConfig("ve_enable_sync_withorigin_frame", new ValuePkt(dataType2, bool, configType, "ve enable sync with origin preview frame"));
        addConfig("ve_distinguish_camera_type_for_rdhw", new ValuePkt(dataType2, bool, configType, "ve distinguish camera type for RDHW"));
        addConfig("ve_enable_record_hw_decode", new ValuePkt(dataType3, 0, configType, "ve enable record hw decode"));
        addConfig("veabtest_enable_audio_skip_samples_opt", new ValuePkt(dataType2, bool, configType, "enable audio skip_samples opt"));
        addConfig("ve_enable_camera_first_frame_opt", new ValuePkt(dataType2, bool, configType, "ve enable camera first frame display opt"));
        addConfig("ve_enable_recorder_photo_delay_opt", new ValuePkt(dataType2, bool, configType, "ve enable recorder photo delay opt"));
        addConfig("veabtest_enable_imagereader_refactor", new ValuePkt(dataType2, bool, configType, "ve enable imagereader refactor"));
        addConfig("ve_clip_effect_bin_filter_time_interval_bugfix", new ValuePkt(dataType2, bool, configType, "ve_clip_effect_bin_filter_time_interval_bugfix"));
        addConfig("veabtest_compile_progress_update_json", new ValuePkt(dataType, "", configType, "veabtest_compile_progress_update_json"));
        addConfig("ve_enable_titan_audio_thread_opt", new ValuePkt(dataType2, bool, configType, "ve_enable_titan_audio_thread_opt"));
        addConfig("ve_enable_titan_gl_thread_delay", new ValuePkt(dataType2, bool, configType, "ve_enable_titan_gl_thread_delay_init"));
        addConfig("ve_titan_gl_thread_delay_level", new ValuePkt(dataType3, 7, configType, "ve_titan_gl_thread_delay_level"));
        addConfig("ve_titan_gl_thread_delay_frame", new ValuePkt(dataType3, 2, configType, "ve_titan_gl_thread_delay_frame"));
        addConfig("ve_titan_audio_thread_use_poolV2", new ValuePkt(dataType2, bool, configType, "ve_titan_audio_thread_use_poolV2"));
        addConfig("ve_titan_release_hold_thread", new ValuePkt(dataType2, bool, configType, "ve_titan_release_hold_thread"));
        addConfig("ve_titan_release_hold_level", new ValuePkt(dataType3, 133, configType, "ve_titan_release_hold_level"));
        addConfig("ve_kernel_memory_opt", new ValuePkt(dataType3, 0, configType, "ve_kernel_memory_opt"));
        addConfig("ve_titan_stop_release_opt", new ValuePkt(dataType2, bool, configType, "ve_titan_stop_release_opt"));
        addConfig("ve_titan_release_context_resource", new ValuePkt(dataType2, bool, configType, "ve_titan_release_context_resource"));
        addConfig("ve_enable_audioencode_cap_merge", new ValuePkt(dataType2, bool, configType, "ve enable audioencode cap merge"));
        addConfig("ve_titan_audio_opt", new ValuePkt(dataType2, bool, configType, "ve titan audio opt"));
        addConfig("ve_shared_egl_context_for_camera_texture_to_editor", new ValuePkt(dataType2, bool, configType, "ve_shared_egl_context_for_camera_texture_to_editor"));
        addConfig("ve_enable_ab_sync_opt", new ValuePkt(dataType2, bool, configType, "ve enable ab sync opt"));
        addConfig("ve_eanble_protect_track_context", new ValuePkt(dataType2, bool, configType, "ve_eanble_protect_track_context"));
        addConfig("ve_skip_lens_watermark_process", new ValuePkt(dataType2, bool, configType, "ve_skip_lens_watermark_process"));
        addConfig("ve_lens_invisible_watermark_opt", new ValuePkt(dataType3, 0, configType, "lens invisible watermark opt strategy"));
        addConfig("veabtest_enable_imagereader_refactor", new ValuePkt(dataType2, bool, configType, "ve enable imagereader refactor"));
        addConfig("ve_enable_record_canvas_size_opt", new ValuePkt(dataType2, bool, configType, "ve enable record canvas size opt"));
        addConfig("ve_sub_seq_opt", new ValuePkt(dataType2, bool, configType, "opt subsequence performance"));
        addConfig("ve_streaming_edit_undertake", new ValuePkt(dataType3, 1, configType, "ve streaming edit undertake"));
        addConfig("veabtest_heif_decode_by_libttheif", new ValuePkt(dataType2, bool, configType, "decode heif/heic use libttHeif"));
        addConfig("ve_enable_stream_edit_cache_bugfix", new ValuePkt(dataType2, bool, configType, "ve_enable_stream_edit_cache_bugfix"));
        addConfig("veabtest_force_render_effect_filter", new ValuePkt(dataType2, bool, configType, "veabtest_force_render_effect_filter"));
        addConfig("veabtest_enable_recover_composer_after_effect_ready", new ValuePkt(dataType2, bool, configType, "veabtest_enable_recover_composer_after_effect_ready"));
        addConfig("veabtest_disenable_recover_composer", new ValuePkt(dataType2, bool, configType, "veabtest_disenable_recover_composer"));
        addConfig("ve_enable_record_effect_filter_opt", new ValuePkt(dataType2, bool, configType, "ve_enable_record_effect_filter_opt"));
        addConfig("veabtest_audioBalancedGain", new ValuePkt(dataType2, bool, configType, "enable audio bgm balanced gain"));
        addConfig("ve_enable_image_decode_sharpness_opt", new ValuePkt(dataType2, bool, configType, "ve_enable_image_decode_sharpness_opt"));
        addConfig("ve_opensles_player_destroy_timeout_ms", new ValuePkt(dataType3, 0, configType, "ve_editor_open_sles_player_destroy_timeout_ms"));
        addConfig("veabtest_enable_jpeg_multi_thread_decode", new ValuePkt(dataType2, bool, configType, "ve enable jpeg multi-thread decode"));
        addConfig("veabtest_limit_android_os_version_for_powervr_gl_bugfix", new ValuePkt(dataType2, bool, configType, "trying to fix gl crash by limit some gl logic in vesdk"));
        addConfig("ve_enable_repair_decode_chain", new ValuePkt(dataType2, bool, configType, "ve enable repair decode chain"));
        addConfig("ve_enable_transform_unit_refactor", new ValuePkt(dataType2, bool, configType, "ve enable transform unit refactor"));
        addConfig("veabtest_jpeg_multi_thread_decode_count", new ValuePkt(dataType3, 0, configType, "ve jpeg multi-thread decode count"));
        addConfig("ve_enable_opt_avsyncunit_crash", new ValuePkt(dataType2, bool2, configType, "fix avsyncunit crash"));
        addConfig("ve_enable_video_hw_native_encode", new ValuePkt(dataType2, bool, configType, "ve enable video hw native encode"));
        addConfig("veabtest_enable_android_png_decode_opt", new ValuePkt(dataType2, bool, configType, "enable android png decode optimization"));
        addConfig("veabtest_enable_android_jpg_decode_opt", new ValuePkt(dataType2, bool, configType, "enable android jpg decode optimization"));
        addConfig("veabtest_enable_bytevc1sw_upgrade", new ValuePkt(dataType2, bool, configType, "ve enable bytevc1 sw encoder upgrade"));
        addConfig("ve_camera_enable_surface_sharing", new ValuePkt(dataType2, bool, configType, "ve camera enable surface sharing"));
        addConfig("ve_enable_yuv_buffer_capture_block", new ValuePkt(dataType2, bool, configType, "camera2 capture yuv block list"));
        addConfig("ve_enable_yuv_buffer_capture_compat_mode", new ValuePkt(dataType2, bool, configType, "camera2 capture yuv compat mode"));
        addConfig("ve_preset_effect_opt", new ValuePkt(dataType2, bool, configType, "ve preset effect opt"));
        addConfig("ve_enable_get_mediainfo_timeout", new ValuePkt(dataType3, -1, configType, "ve_enable_get_mediainfo_timeout"));
        addConfig("ve_enable_risky_video_detection", new ValuePkt(dataType2, bool, configType, "enable risky video detection"));
        addConfig("veabtest_opt_darSize", new ValuePkt(dataType2, bool, configType, "enable opt get video size"));
        addConfig("ve_enable_enigma_optimization", new ValuePkt(dataType3, 0, configType, "enable enigma optimization"));
        addConfig("ve_enable_scan_optimization", new ValuePkt(dataType2, bool, configType, "enable scan optimization"));
        addConfig("ve_enable_global_render_resource", new ValuePkt(dataType3, 0, configType, "enable global render resource"));
        addConfig("ve_enable_swing_simplify", new ValuePkt(dataType2, bool, configType, "enable swing simplify"));
        addConfig("ve_enable_fix_photo_rotate_resolution", new ValuePkt(dataType2, bool, configType, "enable fix photo rotate resolution"));
        addConfig("ve_enable_copy_watermark_json", new ValuePkt(dataType2, bool, configType, "enable copy watermark json"));
        addConfig("veabtest_optAudioDuration", new ValuePkt(dataType2, bool, configType, "enable opt audio duration"));
        addConfig("ve_enable_rec_pixel_copy_strategy", new ValuePkt(dataType3, 0, configType, "enable recorder shot screen pixel copy strategy."));
        addConfig("veabtest_enable_infini_single_handle", new ValuePkt(dataType2, bool, configType, "infini single handle for hot update"));
        addConfig("veabtest_optimizeEditorMemory", new ValuePkt(dataType2, bool, configType, "opt editor memory"));
        addConfig("ve_enable_opt_get_images", new ValuePkt(dataType2, bool, configType, "ve enable opt get images"));
        addConfig("veabtest_delayInitStickerHandler", new ValuePkt(dataType2, bool, configType, "delay init sticker handler"));
        addConfig("veabtest_delayInitEffectHandler", new ValuePkt(dataType2, bool, configType, "delay init effect handler"));
        addConfig("veabtest_delayInitCanvasHandler", new ValuePkt(dataType2, bool, configType, "delay init canvas handler"));
        addConfig("veabtest_removeSendMsgDefaultParam", new ValuePkt(dataType2, bool2, configType, "remove send msg default param"));
        addConfig("veabtest_enable_fix_AVSyncUnit2_stack_overflow", new ValuePkt(dataType2, bool, configType, "enable fix AVSyncUnit2 stack overflow"));
        addConfig("ve_enable_audio_play_refactor", new ValuePkt(dataType2, bool, configType, "veabtest_enable_audio_play_refactor"));
        addConfig("enable_unify_effect", new ValuePkt(dataType2, bool, configType, "enable_unify_effect"));
        addConfig("enable_unify_effect_frame_cache", new ValuePkt(dataType2, bool2, configType, "enable_unify_effect_frame_cache"));
        addConfig("enable_video_first_frame_opt", new ValuePkt(dataType2, bool, configType, "enable_video_first_frame_opt"));
        addConfig("ve_audio_thread_priority", new ValuePkt(dataType3, 0, configType, "set audio thread priority"));
        addConfig("ve_blur_frame_when_switching_camera", new ValuePkt(dataType3, 0, configType, "ve_blur_frame_when_switching_camera"));
        addConfig("ve_enable_flash_getFrame_optimization", new ValuePkt(dataType2, bool, configType, "enable flash getFrame optimization"));
        addConfig("ve_record_audio_opt_v2", new ValuePkt(dataType2, bool, configType, "enable record audio opt v2"));
        addConfig("ve_record_audio_opt_v3", new ValuePkt(dataType2, bool, configType, "enable record audio opt v3"));
        addConfig("ve_record_audio_speed_opt", new ValuePkt(dataType2, bool, configType, "enable record audio speed opt"));
        addConfig("ve_enable_use_image_allocator", new ValuePkt(dataType2, bool, configType, "enable use image allocator"));
        addConfig("ve_enable_max_imagetexture_buffer_count", new ValuePkt(dataType3, 10, configType, "max imagetexture buffer count"));
        addConfig("ve_enable_max_free_imagetexture_buffer_count", new ValuePkt(dataType3, 10, configType, "max free imagetexture buffer count"));
        addConfig("ve_enable_renderlib_fix", new ValuePkt(dataType2, bool2, configType, "ve enable renderlib fix"));
        addConfig("ve_enable_renderlib_fix_crash", new ValuePkt(dataType2, bool2, configType, "ve enable renderlib fix crash"));
        addConfig("veabtest_fix_use_effect_in_filter_process_unit", new ValuePkt(dataType2, bool, configType, "fix useEffect in TEFilterProcessUnit"));
        addConfig("veabtest_cache_camera_manager", new ValuePkt(dataType2, bool, configType, "cache camera manager"));
        addConfig("enable_effect_segment_reuse_and_preload", new ValuePkt(dataType3, 0, configType, "enable_effect_segment_reuse_and_preload"));
        addConfig("enable_fix_crash_multi_clip_effect_bin", new ValuePkt(dataType2, bool2, configType, "enable_fix_crash_multi_clip_effect_bin"));
        addConfig("veabtest_cache_frame_need_effect", new ValuePkt(dataType2, bool, configType, "first cached camera frame need effect"));
        addConfig("ve_enable_post_pending_task_that_require_gl_env", new ValuePkt(dataType2, bool, configType, "ve_enable_post_pending_task_that_require_gl_env"));
        addConfig("veabtest_core_fb_cache_anr_opt", new ValuePkt(dataType2, bool, configType, "veabtest_core_fb_cache_anr_opt"));
        addConfig("veabtest_clearFboCacheWhenUpdateTimeline", new ValuePkt(dataType2, bool, configType, "Clear FBO cache when update graph timeline to optimize memory"));
        addConfig("veabtest_safe_render_cache_when_multi_thread", new ValuePkt(dataType2, bool, configType, "veabtest_safe_render_cache_when_multi_thread"));
        addConfig("veabtest_enableLoopDecode", new ValuePkt(dataType2, bool, configType, "enable decode loop for template"));
        addConfig("ve_enable_recorder_disable_audio_capture_low_latency", new ValuePkt(dataType2, bool, configType, "disable recorder audio capture low latency"));
        addConfig("ve_recorder_mic_thread_priority", new ValuePkt(dataType3, 0, configType, "mic thread priority"));
        addConfig("ve_enable_cache_cpumodel", new ValuePkt(dataType2, bool, configType, "enable cache cpumodel"));
        addConfig("ve_enable_report_business", new ValuePkt(dataType2, bool, configType, "veabtest_enable_report_business"));
        addConfig("veabtest_enableMattingUnit2MultiAlgorithm", new ValuePkt(dataType2, bool, configType, "veabtest_enableMattingUnit2MultiAlgorithm"));
        addConfig("veabtest_quick_result_for_single_stream_capture", new ValuePkt(dataType2, bool, configType, "enable quick result for single stream capture"));
        addConfig("ve_media_info_pool_size", new ValuePkt(dataType3, 0, configType, "ve media info pool size"));
        addConfig("ve_enable_eis_ois_hw", new ValuePkt(dataType2, bool, configType, "veabtest_enable_eis_ois_hw"));
        addConfig("ve_camera_stabilization_mode", new ValuePkt(dataType3, -1, configType, "ve_camera_stabilization_mode"));
        addConfig("ve_enable_media_info_cache_key_opt", new ValuePkt(dataType2, bool, configType, "ve enable media info cache key opt"));
        addConfig("veabtest_remux_callback_opt", new ValuePkt(dataType2, bool, configType, "remux callback opt"));
        addConfig("ve_enable_effect_process_async_v2", new ValuePkt(dataType2, bool, configType, "Effect process async v2"));
        addConfig("ve_enable_effect_process_async_v2_encode_high_priority", new ValuePkt(dataType2, bool, configType, "Effect process async v2 encode high priority"));
        addConfig("ve_enable_camera_sample_frame_task_high_priority", new ValuePkt(dataType2, bool, configType, "Camera sample frame high priority"));
        addConfig("ve_effect_process_async_v2_cache_size", new ValuePkt(dataType3, 3, configType, "Effect process async v2 cache size"));
        addConfig("ve_enable_audio_seek_async", new ValuePkt(dataType2, bool, configType, "audio seek async"));
        addConfig("veabtest_remux_callback_opt_cache_size", new ValuePkt(dataType3, -1, configType, "remux callback opt cache size"));
        addConfig("veabtest_remux_callback_opt_cache_max_size", new ValuePkt(dataType3, -1, configType, "remux callback opt cache max size"));
        addConfig("ve_check_audio_file_opt", new ValuePkt(dataType3, 0, configType, "check audio file opt"));
        addConfig("veabtest_fixCropAccuracy", new ValuePkt(dataType2, bool, configType, "fix crop accuracy to avoid useless crop"));
        addConfig("veabtest_glPassthroughOpt", new ValuePkt(dataType2, bool, configType, "enable passthrough opt"));
        addConfig("veabtest_transition_preload_opt", new ValuePkt(dataType2, bool, configType, "transition preload optimize"));
        addConfig("veabtest_transition_preload_time", new ValuePkt(dataType3, 1, configType, "transition preload time"));
        addConfig("veabtest_clearFboCacheWhenUpdateTimeline", new ValuePkt(dataType2, bool, configType, "veabtest_clearFboCacheWhenUpdateTimeline"));
        addConfig("ve_enable_camera2_zsl_capture_v2", new ValuePkt(dataType2, bool, configType, "ve enable camera2 zsl v2"));
        addConfig("ve_enable_camera2_single_picture_stream", new ValuePkt(dataType2, bool, configType, "ve enable camera2 single picture stream for preview & shot"));
        addConfig("ve_camera_zsl_strategy_focus_timeout", new ValuePkt(dataType3, 300, configType, "ve camera zsl strategy focus timeout."));
        addConfig("ve_dump_frame_frags", new ValuePkt(dataType3, 0, configType, "ve dump frame flags."));
        addConfig("ve_dump_frame_save_dir", new ValuePkt(dataType, "", configType, "ve dump frame save dir."));
        addConfig("ve_enable_camera1_zsl_capture", new ValuePkt(dataType2, bool, configType, "ve enable camera1 zsl"));
        addConfig("ve_support_camera1_zsl", new ValuePkt(dataType2, bool, configType, "Support camera1 zsl flag"));
        addConfig("ve_support_camera2_zsl", new ValuePkt(dataType2, bool, configType, "Support camera2 zsl flag"));
        addConfig("ve_support_camera2_zsl_v2", new ValuePkt(dataType2, bool, configType, "Support camera2 zsl v2 flag"));
        addConfig("ve_enable_record_get_frame_mem_opt", new ValuePkt(dataType2, bool, configType, "Recorder get frame memory opt"));
        addConfig("ve_enable_fix_camera_open_repeat", new ValuePkt(dataType2, bool2, configType, "Fix camera open repeat."));
        addConfig("enable_effect_segment_reuse_and_preload", new ValuePkt(dataType3, 0, configType, "enable_effect_segment_reuse_and_preload"));
        addConfig("enable_gl_source_bin_discard_useless_frame", new ValuePkt(dataType2, bool, configType, "enable_gl_source_bin_discard_useless_frame"));
        addConfig("ve_media_info_pool_size", new ValuePkt(dataType3, 0, configType, "ve media info pool size"));
        addConfig("ve_enable_stop_cam_repeating_before_capture", new ValuePkt(dataType2, bool, configType, "enable stop camera repeating before capture"));
        addConfig("ve_fix_get_picture_size", new ValuePkt(dataType2, bool, configType, "fix image mode get picture size return wrong value"));
        addConfig("veabtest_fix_common_algo_with_matting_msg", new ValuePkt(dataType2, bool2, configType, "fix common algorithm with matting msg"));
        addConfig("veabtest_high_freq_render_flush", new ValuePkt(dataType3, 0, configType, "veabtest_high_freq_render_flush"));
        addConfig("ve_enable_render_without_avsync_when_no_audio_clips", new ValuePkt(dataType2, bool, configType, "enable render without avsync to fix low fps"));
        addConfig("veabtest_timeline_with_nle_model", new ValuePkt(dataType2, bool, configType, "veabtest_timeline_with_nle_model"));
        addConfig("veabtest_delay_report_camera_capacity", new ValuePkt(dataType2, bool, configType, "delay report camera capacity for bytebench"));
        addConfig("veabtest_delay_init_gyro", new ValuePkt(dataType2, bool, configType, "delay init gyro until focus at point when touch screen"));
        addConfig("ve_fix_get_frame", new ValuePkt(dataType2, bool, configType, "ve_fix_get_frame"));
        addConfig("enable_fix_crash_vebach_image_result", new ValuePkt(dataType2, bool2, configType, "enable_fix_crash_vebach_image_result"));
        addConfig("veabtest_fix_recover_composer_when_width_height_changed", new ValuePkt(dataType2, bool, configType, "fix recover composer invalid when width height changed"));
        addConfig("veabtest_saveEffectSegmentRealTime", new ValuePkt(dataType2, bool, configType, "veabtest_saveEffectSegmentRealTime"));
        addConfig("veabtest_optimizeAdvanceEdit", new ValuePkt(dataType2, bool, configType, "opt advance edit abilities"));
        addConfig("EnableMultiThreadDecode", new ValuePkt(dataType2, bool, configType, "EnableMultiThreadDecode"));
        addConfig("ve_seek_precision_opt", new ValuePkt(dataType2, bool, configType, "seek precision opt"));
        addConfig("EnableSeekOpt", new ValuePkt(dataType2, bool, configType, "enable seek opt"));
        addConfig("veabtest_common_resource_finder_setter", new ValuePkt(dataType2, bool, configType, "enable setting ep common resource finder"));
        addConfig("veabtest_enable_nlemodel_optimize", new ValuePkt(dataType2, bool, configType, "NLEModel optimization, change NLE property container from map to vector"));
        addConfig("veabtest_video_animation_uses_effect_segment", new ValuePkt(dataType2, bool, configType, "veabtest_video_animation_uses_effect_segment"));
        addConfig("veabtest_fix_composer_filter_invalid", new ValuePkt(dataType2, bool, configType, "fix composer filter invalid"));
        addConfig("veabtest_enable_effect_reuse", new ValuePkt(dataType2, bool, configType, "enable effect reuse"));
        addConfig("veabtest_forceBeautyRunAlgorithm", new ValuePkt(dataType2, bool, configType, "Force run algorithm for beauty composer."));
        addConfig("veabtest_forceDisableGenderAlgorithm", new ValuePkt(dataType2, bool, configType, "Force Disable Effect Gender Detect Algorithm"));
        addConfig("veabtest_segment_bugfix_for_same_track_id", new ValuePkt(dataType2, bool2, configType, "veabtest_segment_bugfix_for_same_track_id"));
        addConfig("veabtest_lazy_and_preload_effect_segment", new ValuePkt(dataType3, 0, configType, "veabtest_lazy_and_preload_effect_segment"));
        addConfig("ve_enable_record_oes22d_ahardwarebuffer", new ValuePkt(dataType2, bool, configType, "Enable OES to 2D AHardwareBuffer for Record"));
        addConfig("veabtest_mvp_renderer_use_amg_wrap_mode", new ValuePkt(dataType2, bool, configType, "veabtest_mvp_renderer_use_amg_wrap_mode"));
        addConfig("ve_enable_fix_read_audio_sample", new ValuePkt(dataType2, bool, configType, "ve_enable_fix_read_audio_sample"));
        addConfig("ve_enable_render_frame_mem_opt", new ValuePkt(dataType2, bool, configType, "Enable render frame api memory optimize"));
        addConfig("ve_enable_render_frame_effect_opt", new ValuePkt(dataType2, bool, configType, "Enable render frame api effect input ratio optimize"));
        addConfig("ve_enable_render_frame_async_fix", new ValuePkt(dataType2, bool, configType, "Enable render frame async fix"));
        addConfig("ve_enable_cam_close_anr_opt", new ValuePkt(dataType3, 0, configType, "Enable close camera ANR optimize"));
        addConfig("ve_enable_compile_image_with_origin", new ValuePkt(dataType2, bool, configType, "Enable compile image with decode origin frame"));
        addConfig("ve_vq_score_omni_opt_flags", new ValuePkt(dataType3, 0, configType, "vq_score_omni opt flags"));
        addConfig("ve_kernel_framebuffercache_lru_fix", new ValuePkt(dataType2, bool, configType, "framebuffercache lru fix"));
        addConfig("ve_kernel_framebuffercache_clear_by_threshold", new ValuePkt(dataType2, bool, configType, "framebuffercache add clear threshold"));
        addConfig("ve_kernel_framebuffercache_threshold_value", new ValuePkt(dataType3, 40000000, configType, "framebuffercache threshold value"));
        addConfig("ve_kernel_framebuffercache_clear_time", new ValuePkt(dataType3, 20000, configType, "framebuffercache clear time"));
        addConfig("veabtest_fixMainTrackUpdate", new ValuePkt(dataType2, bool2, configType, "fix maintrack update"));
        addConfig("ve_enable_2d_engine_time_refactor", new ValuePkt(dataType2, bool2, configType, "enable 2d engine time refactor"));
        addConfig("veabtest_AvoidStoppingWhenCanvasRatioChanges", new ValuePkt(dataType2, bool, configType, "veabtest_AvoidStoppingWhenCanvasRatioChanges"));
        addConfig("veabtest_EnablePipelineSizeOptInTransformUnit", new ValuePkt(dataType2, bool, configType, "veabtest_EnablePipelineSizeOptInTransformUnit"));
        addConfig("veabtest_fixNleDeleteClipProblem", new ValuePkt(dataType2, bool2, configType, "Fix display problem if pause editor and delete the last video clip."));
        addConfig("veabtest_fix_filter_remove_fail", new ValuePkt(dataType2, bool2, configType, "fix filter remove fail when maintrack updat"));
        addConfig("veabtest_decode_nontarget_stream_discard", new ValuePkt(dataType2, bool, configType, "decode nontarget stream discard"));
        addConfig("enable_effect_super_resolution_edit", new ValuePkt(dataType2, bool, configType, "enable effect super resolution in editor scene"));
        addConfig("veabtest_editor_effect_to_segment", new ValuePkt(dataType2, bool, configType, "switch editor effect to segment interface"));
        addConfig("veabtest_vrsr_unit_config", new ValuePkt(dataType, "", configType, "vrsr unit config"));
        addConfig("ve_heif_enc_preset_index", new ValuePkt(dataType3, 0, configType, "heif enc preset"));
        addConfig("veabtest_fix_set_data_source_anr", new ValuePkt(dataType3, 0, configType, "fix set data source anr"));
        addConfig("veabtest_refactoreEffectSegment", new ValuePkt(dataType2, bool, configType, "Refactor effect segment"));
        addConfig("ve_enable_force_sw_decode", new ValuePkt(dataType2, bool, configType, "ve enable force sw decode"));
        addConfig("veabtest_enable_AutoTestStablizeMemoryUsage", new ValuePkt(dataType2, bool, configType, "reduce probability of unstable memory usage for auto test to improve accuracy of memory test"));
        addConfig("ve_enable_template_memory_degradation", new ValuePkt(dataType2, bool, configType, "ve_enable_template_memory_degradation"));
        addConfig("ve_template_cpu_memory_degradation_size", new ValuePkt(dataType3, 0, configType, "ve_template_cpu_memory_degradation_size"));
        addConfig("ve_template_gpu_memory_degradation_size", new ValuePkt(dataType3, 0, configType, "ve_template_gpu_memory_degradation_size"));
        addConfig("veabtest_native_opt_for_saliency_matting", new ValuePkt(dataType2, bool, configType, "veabtest_native_opt_for_saliency_matting"));
        addConfig("veabtest_MaxVideoReaderCount", new ValuePkt(dataType3, 8, configType, "veabtest_MaxVideoReaderCount"));
        addConfig("veabtest_uninit_effect_on_demand", new ValuePkt(dataType3, 0, configType, "veabtest_uninit_effect_on_demand"));
        addConfig("veabtest_hot_function_opt", new ValuePkt(dataType3, 0, configType, "veabtest_hot_function_opt"));
        addConfig("veabtest_autoSetResourceDuration", new ValuePkt(dataType2, bool, configType, "Auto set resource file duration for NLETrackSlot."));
        addConfig("ve_enable_multi_shotScreen", new ValuePkt(dataType2, bool, configType, "ve enable multi shotScreen"));
        addConfig("veabtest_fix_recordSpeedReset", new ValuePkt(dataType2, bool2, configType, "fix speed reset when stop record"));
        addConfig("veabtest_dynamic_canvas_resolution", new ValuePkt(dataType2, bool, configType, "support dynamic canvas resolution"));
        addConfig("veabtest_enable_nle_api_property", new ValuePkt(dataType2, bool, configType, "enable new property for nle api"));
        addConfig("veabtest_force_algorithm_clip_changed", new ValuePkt(dataType2, bool, configType, "force algorithm when clip changed"));
        addConfig("veabtest_opt_stutter_rate_value", new ValuePkt(dataType2, bool, configType, "opt stutter rate value"));
        addConfig("ve_fix_multi_shotScreen_black", new ValuePkt(dataType2, bool2, configType, "ve fix multi shotScreen black"));
        addConfig("veabtest_enableInfoStickerSegmentRiskyCode", new ValuePkt(dataType2, bool2, configType, "Enable some risky code for info sticker segment"));
        addConfig("veabtest_enableBrushSegment", new ValuePkt(dataType2, bool, configType, "Use effect segment protocol to implement brush"));
        addConfig("veabtest_backend_support_skip_audio", new ValuePkt(dataType2, bool2, configType, "skip recording audio for AI effect"));
        addConfig("veabtest_preload_effect_resource_opt", new ValuePkt(dataType2, bool, configType, "veabtest_preload_effect_resource_opt"));
        addConfig("veabtest_audio_allocator_mem_reuse", new ValuePkt(dataType2, bool, configType, "veabtest_audio_allocator_mem_reuse"));
        addConfig("veabtest_support_dolby_vision_mux", new ValuePkt(dataType2, bool, configType, "support dolby vision mux"));
        addConfig("veabtest_audio_backend_multi_thread_fix", new ValuePkt(dataType2, bool, configType, "veabtest_audio_backend_multi_thread_fix"));
        addConfig("veabtest_preset_preprocess_flow_opt", new ValuePkt(dataType2, bool, configType, "veabtest_preset_preprocess_flow_opt"));
        addConfig("veabtest_nle_message_async_callback", new ValuePkt(dataType2, bool, configType, "veabtest_nle_message_async_callback"));
        addConfig("veabtest_nle_main_func_with_lock", new ValuePkt(dataType2, bool, configType, "veabtest_nle_main_func_with_lock"));
        addConfig("veabtest_enable_ongoing_seek_opt", new ValuePkt(dataType2, bool, configType, "enable ongoing seek opt"));
        addConfig("veabtest_preload_gl_resource_for_editor", new ValuePkt(dataType2, bool, configType, "veabtest_preload_gl_resource_for_editor"));
        addConfig("veabtest_template_cache_expireSeconds", new ValuePkt(dataType3, 0, configType, "veabtest_template_cache_expireSeconds"));
        addConfig("veabtest_fixRefreshInvalid", new ValuePkt(dataType3, 0, configType, "veabtest_fixRefreshInvalid"));
        addConfig("veabtest_infoStickerSegmentPreloadType", new ValuePkt(dataType3, 0, configType, "veabtest_infoStickerSegmentPreloadType"));
        addConfig("veabtest_preset_preprocess_flow_opt2", new ValuePkt(dataType2, bool, configType, "veabtest_preset_preprocess_flow_opt2"));
        addConfigsFromEffect();
        addConfigsFromCamera();
        initByteBench();
    }

    public String getValue(String str, String str2) {
        InterfaceC1778310wGg interfaceC1778310wGgLIZ;
        ValuePkt valuePkt = this.sConfigs.get(str);
        if (((Boolean) this.sConfigs.get("ve_enable_bytebench").getValue()).booleanValue() && (interfaceC1778310wGgLIZ = C1787420wVN.LIZJ().LIZ()) != null && interfaceC1778310wGgLIZ.LIZ(str)) {
            return interfaceC1778310wGgLIZ.LJ(str, str2);
        }
        return (valuePkt == null || valuePkt.getValue() == null) ? str2 : (String) valuePkt.getValue();
    }

    public void clear() {
        this.sConfigs.clear();
    }

    public VEConfigCenter() {
        initConfigCenter();
    }

    public static VEConfigCenter getInstance() {
        if (sInstance == null) {
            synchronized (VEConfigCenter.class) {
                if (sInstance == null) {
                    sInstance = new VEConfigCenter();
                }
            }
        }
        return sInstance;
    }

    private void emendCoconfig() {
        boolean zBooleanValue = getInstance().getValue("veabtest_unbind_agfx_and_glbase_fbo", false).booleanValue();
        boolean zBooleanValue2 = getInstance().getValue("enable_render_lib", false).booleanValue();
        boolean zBooleanValue3 = getInstance().getValue("crossplat_glbase_fbo", false).booleanValue();
        if (zBooleanValue && zBooleanValue3 && !zBooleanValue2) {
            return;
        }
        TEConfigCenter.LIZ("crossplat_glbase_fbo", new ValuePkt(DataType.BOOLEAN, Boolean.valueOf(getInstance().getValue("enable_render_lib", false).booleanValue()), ConfigType.CONFIG_TYPE_AB, "crossplat_glbase_fbo"));
    }

    public String exportToJson() throws JSONException {
        JSONArray jSONArray = new JSONArray();
        for (Map.Entry<String, ValuePkt> entry : this.sConfigs.entrySet()) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("key", entry.getKey());
                if (entry.getValue() != null) {
                    jSONObject.put(MiPushMessage.KEY_DESC, entry.getValue().description);
                    jSONObject.put("dataType", entry.getValue().dataType);
                    jSONObject.put("value", entry.getValue().value);
                    jSONObject.put("configType", entry.getValue().configType);
                }
                jSONArray.put(jSONObject);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.ve.VEConfigCenter", "exportToJson", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return "";
            }
        }
        return jSONArray.toString();
    }

    private void addConfigsFromCamera() {
        ValuePkt valuePkt;
        JSONArray jSONArray = new JSONArray();
        try {
            JSONArray jSONArray2 = new JSONArray("[{\"key\" : \"ve_camera_type\",\"dataType\": 1,\"defaultVal\": 0,\"description\": \"camera type\"},{\"key\": \"ve_is_in_camera2_blocklist\",\"dataType\": 0,\"defaultVal\": true,\"description\": \"is in camera2 blocklist\"},{\"key\": \"ve_camera_wide_angle\",\"dataType\": 1,\"defaultVal\": -1,\"description\": \"wide angle\"},{\"key\": \"ve_camera_stablization\",\"dataType\": 1,\"defaultVal\": -1,\"description\": \"stablization\"},{\"key\": \"ve_camera_fps_range\",\"dataType\": 1,\"defaultVal\": 7,\"description\": \"camera lowest fps\"},{\"key\": \"ve_camera_focus_timeout\",\"dataType\": 1,\"defaultVal\": 2500,\"description\": \"camera focus timeout in ms\"},{\"key\": \"ve_camera_enable_previewing_fallback\",\"dataType\": 0,\"defaultVal\": false,\"description\": \"camera enable previewing fallback\"},{\"key\":\"ve_enable_wide_fov_for_samsung\",\"dataType\":0,\"defaultVal\": false,\"description\": \"enable wide fov\"},{\"key\": \"ve_camera_open_close_sync\",\"dataType\": 0,\"defaultVal\": true,\"description\": \"camera open close sync\"},{\"key\": \"ve_force_close_camera_when_timeout\",\"dataType\": 0,\"defaultVal\": false,\"description\": \"if force close camera when close time out\"},{\"key\": \"frame_rate_strategy\",\"dataType\": 1,\"defaultVal\": 0,\"description\": \"frame rate strategy\"},{\"key\": \"is_use_setrecordinghint\",\"dataType\": 0,\"defaultVal\": false,\"description\": \"is use setrecordinghint\"},{\"key\": \"ve_camera_fps_max\",\"dataType\": 1,\"defaultVal\": 30,\"description\": \"camera fps max limit\"},{\"key\": \"ve_enable_open_camera1_optimize\",\"dataType\": 0,\"defaultVal\": true,\"description\": \"enable open camera1 optimize\"},{\"key\": \"ve_enable_open_camera1_crs\",\"dataType\": 0,\"defaultVal\": false,\"description\": \"enable open camera1 crash\"},{\"key\": \"ve_enable_gc_for_camera_metadata\",\"dataType\": 1,\"defaultVal\": 0,\"description\": \"enable manual gc for camera metadata\"},{\"key\": \"ve_camera_scene_diff_fps_opt\",\"dataType\": 0,\"defaultVal\": false,\"description\": \"enable camera scene diff fps opt\"},{\"key\": \"ve_enable_refactor_camera_focus\",\"dataType\": 0,\"defaultVal\": false,\"description\": \"enable refactor camera focus\"},{\"key\": \"ve_enable_camera2_zsl_capture\",\"dataType\": 0,\"defaultVal\": false,\"description\": \"enable camera2 zsl capture\"},{\"key\": \"ve_enable_yuv_buffer_capture_v2\",\"dataType\": 1,\"defaultVal\": 0,\"description\": \"enable camera yuv buffer capture\"},{\"key\": \"ve_enable_camera_capture_stream\",\"dataType\": 0,\"defaultVal\": true,\"description\": \"enable take picture via camera capture stream\"},{\"key\": \"ve_enable_camera_devices_cache\",\"dataType\": 0,\"defaultVal\": false,\"description\": \"enable camera devices cache to optimize SelectCamera\"},{\"key\": \"ve_camera_ai_augmentation\",\"dataType\": 1,\"defaultVal\": 0,\"description\": \"ai augmentation\"},{\"key\": \"ve_enable_face_detection\",\"dataType\": 1,\"defaultVal\": 0,\"description\": \"enable face detection and strategy\"},{\"key\": \"ve_enable_camera_api2_detect\",\"dataType\": 0,\"defaultVal\": false,\"description\": \"enable camera api2 detection\"},{\"key\": \"ve_disable_camera_hdr\",\"dataType\": 0,\"defaultVal\": false,\"description\": \"disable camera hdr\"},{\"key\": \"ve_enable_camera_noise_reduce\",\"dataType\": 0,\"defaultVal\": false,\"description\": \"enable noise reduce for vendor camera\"},{\"key\": \"ve_camera_need_proxy_camera_device\",\"dataType\": 0,\"defaultVal\": false,\"description\": \"whether need to proxy camera device\"},{\"key\": \"ve_support_camera_multicam_zoom\",\"dataType\": 0,\"defaultVal\": false,\"description\": \"enable camera2 multicam zoom\"},{\"key\": \"ve_camera_zoom_ratio_max\",\"dataType\": 2,\"defaultVal\": -1,\"description\": \"camera2 multicam zoom ratio max value\"},{\"key\": \"ve_camera_zoom_ratio_min\",\"dataType\": 2,\"defaultVal\": -1,\"description\": \"camera2 multicam zoom ratio min value\"},{\"key\": \"ve_enable_camera_preview_template\",\"dataType\": 0,\"defaultVal\": false,\"description\": \"camera session template of video mode\"},{\"key\": \"ve_enable_camera2_deferred_surface\",\"dataType\": 0,\"defaultVal\": false,\"description\": \"enable deferred surface to createCaptureSession\"},{\"key\": \"ve_enable_camera2_abort_session_capture\",\"dataType\": 0,\"defaultVal\": false,\"description\": \"enable camera2 abort session capture\"},{\"key\": \"ve_enable_camera2_monitor_gyroscope\",\"dataType\": 0,\"defaultVal\": false,\"description\": \"enable monitor gyroscope for camera2 focus\"},{\"key\": \"ve_enable_force_close_camera_opt\",\"dataType\": 0,\"defaultVal\": false,\"description\": \"trigger close camera double check\"},{\"key\": \"ve_enable_camera2_session_close\",\"dataType\": 0,\"defaultVal\": true,\"description\": \"enable camera2 session close\"},{\"key\": \"ve_enable_collect_camera_capbilities\",\"dataType\": 0,\"defaultVal\": false,\"description\": \"enable collect camera capbilities\"},{\"key\": \"ve_enable_camera_switch_camera1_optimize\",\"dataType\": 0,\"defaultVal\": false,\"description\": \"ve enable camera switch camera1 optimize\"},{\"key\": \"ve_camera_capture_hdr\",\"dataType\": 0,\"defaultVal\": false,\"description\": \"enable hdr when use capture mode\"},{\"key\": \"ve_support_dual_camera\",\"dataType\": 1,\"defaultVal\": 0,\"description\": \"Whether dual-camera is supported\"},{\"key\": \"ve_dual_camera_expansion_scheme\",\"dataType\": 0,\"defaultVal\": false,\"description\": \"Whether to use dual-camera expansion scheme\"},{\"key\": \"key_camera_capture_mfnr\",\"dataType\": 1,\"defaultVal\": 0,\"description\": \"vendor mfnr algorithm type\"},{\"key\": \"ve_camera_disable_rdhw_record\",\"dataType\": 0,\"defaultVal\": false,\"description\": \"disable huawei record\"}]");
            for (int i = 0; i < jSONArray2.length(); i++) {
                jSONArray.put(jSONArray2.get(i));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ve.VECameraConfigCenter", "requestABInfo", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        try {
            JSONArray jSONArray3 = new JSONArray(jSONArray.toString());
            for (int i2 = 0; i2 < jSONArray3.length(); i2++) {
                JSONObject jSONObject = JSONArrayProtectorUtils.getJSONObject(jSONArray3, i2);
                int i3 = JSONObjectProtectorUtils.getInt(jSONObject, "dataType");
                String string = JSONObjectProtectorUtils.getString(jSONObject, MiPushMessage.KEY_DESC);
                if (i3 != 0) {
                    if (i3 != 1) {
                        if (i3 != 2) {
                            if (i3 == 3) {
                                valuePkt = new ValuePkt(DataType.STRING, JSONObjectProtectorUtils.getString(jSONObject, "defaultVal"), ConfigType.CONFIG_TYPE_AB, string);
                            }
                        } else {
                            valuePkt = new ValuePkt(DataType.FLOAT, Float.valueOf((float) JSONObjectProtectorUtils.getDouble(jSONObject, "defaultVal")), ConfigType.CONFIG_TYPE_AB, string);
                        }
                    } else {
                        valuePkt = new ValuePkt(DataType.INTEGER, Integer.valueOf(JSONObjectProtectorUtils.getInt(jSONObject, "defaultVal")), ConfigType.CONFIG_TYPE_AB, string);
                    }
                } else {
                    valuePkt = new ValuePkt(DataType.BOOLEAN, Boolean.valueOf(JSONObjectProtectorUtils.getBoolean(jSONObject, "defaultVal")), ConfigType.CONFIG_TYPE_AB, string);
                }
                valuePkt.setAbType(ABType.FORCAMERA);
                addConfig(JSONObjectProtectorUtils.getString(jSONObject, "key"), valuePkt);
            }
        } catch (JSONException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.ve.VEConfigCenter", "addConfigsFromCamera", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
        }
    }

    private void addConfigsFromEffect() {
        String str;
        ValuePkt valuePkt;
        try {
            str = (String) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bef.effectsdk.EffectABConfig").getDeclaredMethod("requestABInfoWithLicenseArray", String[].class, Boolean.TYPE), null, new Object[]{new String[]{"ve_record", "ve_enigma", "ve_edit", "ve_edit|preview", "ve_edit|compile", "ve_mv", "ve_detector", "ve_image"}, Boolean.TRUE});
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ve.VEConfigCenter", "addConfigsFromEffect", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            str = "";
        }
        try {
            JSONArray jSONArray = new JSONArray(str);
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject jSONObject = JSONArrayProtectorUtils.getJSONObject(jSONArray, i);
                int i2 = JSONObjectProtectorUtils.getInt(jSONObject, "dataType");
                String string = JSONObjectProtectorUtils.getString(jSONObject, MiPushMessage.KEY_DESC);
                if (i2 != 0) {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            if (i2 == 3) {
                                valuePkt = new ValuePkt(DataType.STRING, JSONObjectProtectorUtils.getString(jSONObject, "defaultVal"), ConfigType.CONFIG_TYPE_AB, string);
                            }
                        } else {
                            valuePkt = new ValuePkt(DataType.FLOAT, Float.valueOf((float) JSONObjectProtectorUtils.getDouble(jSONObject, "defaultVal")), ConfigType.CONFIG_TYPE_AB, string);
                        }
                    } else {
                        valuePkt = new ValuePkt(DataType.INTEGER, Integer.valueOf(JSONObjectProtectorUtils.getInt(jSONObject, "defaultVal")), ConfigType.CONFIG_TYPE_AB, string);
                    }
                } else {
                    valuePkt = new ValuePkt(DataType.BOOLEAN, Boolean.valueOf(JSONObjectProtectorUtils.getBoolean(jSONObject, "defaultVal")), ConfigType.CONFIG_TYPE_AB, string);
                }
                valuePkt.setAbType(ABType.FOREFFECT);
                addConfig(JSONObjectProtectorUtils.getString(jSONObject, "key"), valuePkt);
            }
        } catch (JSONException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.ve.VEConfigCenter", "addConfigsFromEffect", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
        }
    }

    public String exportRecordToJson() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry<String, ValuePkt> entry : this.sConfigs.entrySet()) {
            try {
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.ve.VEConfigCenter", "exportRecordToJson", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            if (!entry.getValue().getABType().equals(ABType.FOREFFECT) && (entry.getKey().contains("camera") || entry.getKey().contains("record") || entry.getKey().equals("use_open_gl_three") || entry.getKey().equals("frame_rate_strategy") || entry.getKey().equals("video_duration_opt") || entry.getKey().equals("ve_enable_oes_texture_shot_screen") || entry.getKey().equals("ve_enable_wide_fov_for_samsung") || entry.getKey().equals("ve_enable_stop_preview_optimize") || entry.getKey().equals("ve_enable_refactor_audio"))) {
                jSONObject.put(entry.getKey(), entry.getValue().value);
            }
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
    }

    public int syncConfigToNative() throws NoSuchMethodException, SecurityException {
        Map<String, ValuePkt> map;
        C1765120vvP.LJI("VEConfigCenter", "syncConfigToNative...");
        if (getValue("ve_enable_ab_sync_opt", false).booleanValue()) {
            map = this.sModifiedConfigs;
        } else {
            map = this.sConfigs;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("configMap size = ");
        sb.append(this.sConfigs.size());
        sb.append(" modified size = ");
        sb.append(this.sModifiedConfigs.size());
        sb.append(" syncmap size = ");
        sb.append(map.size());
        C1765120vvP.LJI("VEConfigCenter", StringBuilderCache.release(sb));
        for (Map.Entry<String, ValuePkt> entry : map.entrySet()) {
            if (entry.getValue().abType == ABType.FOREFFECT) {
                updateEffectConfig(entry.getKey(), entry.getValue());
            } else if (entry.getValue().abType != ABType.FORCAMERA) {
                TEConfigCenter.LIZ(entry.getKey(), entry.getValue());
                if (entry.getKey() == "enable_render_lib" || entry.getKey() == "crossplat_glbase_fbo") {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(entry.getKey());
                    sb2.append("=");
                    sb2.append(entry.getValue());
                    C1765120vvP.LJI("VEConfigCenter", StringBuilderCache.release(sb2));
                }
            }
        }
        emendCoconfig();
        C1765120vvP.LJI("VEConfigCenter", "syncConfigToNative...end");
        return 0;
    }

    private void setConfigsDefaultValue() {
        int i = C1764660vuf.LIZ[mABSetType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i == 5) {
                            Boolean bool = Boolean.TRUE;
                            updateValue("ve_enable_bytebench", bool);
                            updateValue("ve_enable_titan_audio_graph_refactor", bool);
                            updateValue("ve_titan_gpu_render_opt", bool);
                            updateValue("enable_render_lib", bool);
                            updateValue("crossplat_glbase_fbo", bool);
                            return;
                        }
                        return;
                    }
                    Boolean bool2 = Boolean.TRUE;
                    updateValue("ve_enable_preview_size_change_opt1", bool2);
                    updateValue("ve_titan_release_block_time_real", 0);
                    updateValue("ve_enable_recorder_photo_delay_opt", bool2);
                    updateValue("ve_enable_readermanager_refactor", bool2);
                    return;
                }
                updateValue("ve_enable_global_decoder_pool", 1);
                Boolean bool3 = Boolean.TRUE;
                updateValue("veabtest_enable_seek_noise_opt", bool3);
                updateValue("veabtest_hook_image_copy", bool3);
                updateValue("ve_enable_image_preload", bool3);
                updateValue("veabtest_get_media_info_optimization", bool3);
                updateValue("veabtest_find_stream_info_optimization", bool3);
                updateValue("ve_enable_preview_size_change_opt1", bool3);
                updateValue("ve_enable_seek_parallel_decode", bool3);
                updateValue("ve_enable_seek_backward_drop_opt", bool3);
                updateValue("EnableImageTextureCache", bool3);
                updateValue("ve_anable_codec2_output_format_align_16", bool3);
                updateValue("ve_gif_decoder_cache", bool3);
                updateValue("ve_enable_encode_operating_rate", 120);
                updateValue("ve_enable_camera_switch_camera1_optimize", bool3);
                updateValue("ve_force_close_camera_when_timeout", bool3);
                updateValue("veabtest_hevc_seek_optimization", bool3);
                updateValue("ve_enable_decoder_schedule_opt_hw", 0);
                updateValue("ve_camera_output_and_update_strategy", 3);
                updateValue("ve_enable_titan_video_decode_opt", bool3);
                updateValue("ve_enable_decoder_dispatch", 2);
                updateValue("ve_enable_compile_hw_encoder_opt", bool3);
                updateValue("ve_enable_hw_decoder_support_rotate", bool3);
                updateValue("ve_enable_amazing_feature_handle_cache", bool3);
                updateValue("ve_enable_lv_audio_graph_refactor", bool3);
                updateValue("ve_enable_backend_dispatch", "{cpu: -1, gpu: -1, duration: 500}");
                updateValue("ve_enable_audio_reader_preload_reuse", bool3);
                updateValue("ve_enable_opt_hwencode_dts", bool3);
                updateValue("ve_camera_fps_range", 15);
                updateValue("ve_enable_forward_ongoingseek_opt", bool3);
                updateValue("use_byte264", bool3);
                updateValue("ve_enable_video_reader_hw_overload_fallback_opt", bool3);
                updateValue("ve_enable_seek_preload_drop_frame", bool3);
                updateValue("ve_titan_follow_shot_independent_thread", bool3);
                updateValue("ve_enable_effect_render_without_glreadpixels", bool3);
                updateValue("enable_android_hdr2sdr_support", bool3);
                updateValue("ve_enable_pip_resolution_opt", bool3);
                updateValue("ve_enable_render_encode_resolution_align4", bool3);
                updateValue("ve_enable_mpeg24vp89_hwdecoder2", bool3);
                updateValue("ve_enable_hwdecode_playback_dropframe_opt", bool3);
                updateValue("ve_small_window_double_thread_decode", bool3);
                updateValue("ve_enable_imageAlgorithmReuseAndOptForAmazing", bool3);
                updateValue("ve_retry_count", 50);
                updateValue("ve_enable_readermanager_refactor", bool3);
                updateValue("ve_titan_release_block_time_real", 0);
                updateValue("ve_enable_recorder_photo_delay_opt", bool3);
                return;
            }
            Boolean bool4 = Boolean.TRUE;
            updateValue("ve_enable_titan_audio_graph_refactor", bool4);
            updateValue("ve_enable_readermanager_refactor", bool4);
            updateValue("ve_enable_global_decoder_pool", 1);
            updateValue("ve_enable_audio_seek_async", bool4);
            updateValue("ve_record_audio_speed_opt", bool4);
            updateValue("veabtest_audio_backend_multi_thread_fix", bool4);
            updateValue("veabtest_fix_set_data_source_anr", 119);
            return;
        }
        Boolean bool5 = Boolean.TRUE;
        updateValue("ve_enable_titan_audio_graph_refactor", bool5);
        updateValue("ve_enable_readermanager_refactor", bool5);
    }

    public static void setEnablePreloadSo(boolean z) {
        enablePreloadSo = z;
    }

    public Object removeConfig(String str) {
        return this.sConfigs.remove(str);
    }

    public void setABSetType(VEABSetType vEABSetType) {
        mABSetType = vEABSetType;
        int i = TEConfigCenter.LIZ;
        TEConfigCenter.nativeSetABSetType(vEABSetType.ordinal());
        setConfigsDefaultValue();
    }

    public void updateConfigToNative(String str) {
        ValuePkt valuePkt = this.sConfigs.get(str);
        if (valuePkt == null) {
            return;
        }
        TEConfigCenter.LIZ(str, valuePkt);
    }

    private int importFromJson(String str) {
        try {
            new JSONArray(str);
            this.sConfigs.clear();
            return 0;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ve.VEConfigCenter", "importFromJson", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return 0;
        }
    }

    public ValuePkt getValue(String str) {
        InterfaceC1778310wGg interfaceC1778310wGgLIZ;
        ValuePkt valuePkt = this.sConfigs.get(str);
        if (((Boolean) this.sConfigs.get("ve_enable_bytebench").getValue()).booleanValue() && (interfaceC1778310wGgLIZ = C1787420wVN.LIZJ().LIZ()) != null && interfaceC1778310wGgLIZ.LIZ(str)) {
            int i = C1764660vuf.LIZIZ[valuePkt.dataType.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i == 5) {
                                return new ValuePkt(DataType.BOOLEAN, Integer.valueOf(getValue(str, 0)), ConfigType.CONFIG_TYPE_AB, "");
                            }
                            return valuePkt;
                        }
                        return new ValuePkt(DataType.BOOLEAN, Long.valueOf(getValue(str, 0)), ConfigType.CONFIG_TYPE_AB, "");
                    }
                    return new ValuePkt(DataType.BOOLEAN, Float.valueOf(getValue(str, 0.0f)), ConfigType.CONFIG_TYPE_AB, "");
                }
                return new ValuePkt(DataType.BOOLEAN, getValue(str, ""), ConfigType.CONFIG_TYPE_AB, "");
            }
            return new ValuePkt(DataType.BOOLEAN, Boolean.valueOf(getValue(str, false).booleanValue()), ConfigType.CONFIG_TYPE_AB, "");
        }
        return valuePkt;
    }

    public int addConfig(String str, ValuePkt valuePkt) {
        if (this.sConfigs.containsKey(str)) {
            return -100;
        }
        setValue(str, valuePkt);
        return 0;
    }

    public Boolean getValueIgnoreByteBench(String str, boolean z) {
        ValuePkt valuePkt = this.sConfigs.get(str);
        if (valuePkt != null && valuePkt.getValue() != null) {
            return (Boolean) valuePkt.getValue();
        }
        return Boolean.valueOf(z);
    }

    public long getValue(String str, long j) {
        InterfaceC1778310wGg interfaceC1778310wGgLIZ;
        ValuePkt valuePkt = this.sConfigs.get(str);
        if (((Boolean) this.sConfigs.get("ve_enable_bytebench").getValue()).booleanValue() && (interfaceC1778310wGgLIZ = C1787420wVN.LIZJ().LIZ()) != null && interfaceC1778310wGgLIZ.LIZ(str)) {
            return interfaceC1778310wGgLIZ.LJIIIIZZ(j, str);
        }
        if (valuePkt != null && valuePkt.getValue() != null) {
            return ((Long) valuePkt.getValue()).longValue();
        }
        return j;
    }

    public ValuePkt setValue(String str, ValuePkt valuePkt) {
        ValuePkt valuePktPut = this.sConfigs.put(str, valuePkt);
        if (valuePkt.abType == ABType.FOREFFECT && str.equals("enable_jnionload_pthreadonce")) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bef.effectsdk.EffectABConfig").getDeclaredMethod("enableJniOnloadThreadOnce", Boolean.TYPE), null, new Object[]{valuePkt.getValue()});
                return valuePktPut;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.ve.VEConfigCenter", "seva", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return valuePktPut;
    }

    public Object updateValue(String str, Object obj) {
        ValuePkt valuePkt = this.sConfigs.get(str);
        if (valuePkt == null) {
            return null;
        }
        Object obj2 = valuePkt.value;
        valuePkt.updateValue(obj);
        if (valuePkt.abType == ABType.FOREFFECT && str.equals("enable_jnionload_pthreadonce")) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bef.effectsdk.EffectABConfig").getDeclaredMethod("enableJniOnloadThreadOnce", Boolean.TYPE), null, new Object[]{obj});
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.ve.VEConfigCenter", "uva", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        if (!obj2.equals(valuePkt.value)) {
            this.sModifiedConfigs.put(str, valuePkt);
        }
        return obj2;
    }

    private void updateEffectConfig(String str, ValuePkt valuePkt) throws NoSuchMethodException, SecurityException {
        if (valuePkt.getABType() != ABType.FOREFFECT) {
            return;
        }
        try {
            Method declaredMethod = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.ss.android.vesdk.runtime.VEEffectConfig").getDeclaredMethod("setABConfigValue", String.class, Object.class, Integer.TYPE);
            int i = C1764660vuf.LIZIZ[valuePkt.getDataType().ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4 && i != 5) {
                            return;
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, null, new Object[]{str, valuePkt.getValue(), 1});
                        return;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, null, new Object[]{str, valuePkt.getValue(), 2});
                    return;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, null, new Object[]{str, valuePkt.getValue(), 3});
                return;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, null, new Object[]{str, valuePkt.getValue(), 0});
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ve.VEConfigCenter", "updateEffectConfig", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public int getValue(String str, int i) {
        InterfaceC1778310wGg interfaceC1778310wGgLIZ;
        ValuePkt valuePkt = this.sConfigs.get(str);
        if (((Boolean) this.sConfigs.get("ve_enable_bytebench").getValue()).booleanValue() && (interfaceC1778310wGgLIZ = C1787420wVN.LIZJ().LIZ()) != null && interfaceC1778310wGgLIZ.LIZ(str)) {
            return interfaceC1778310wGgLIZ.LJII(i, str);
        }
        if (valuePkt != null && valuePkt.getValue() != null) {
            return ((Integer) valuePkt.getValue()).intValue();
        }
        return i;
    }

    public float getValue(String str, float f) {
        InterfaceC1778310wGg interfaceC1778310wGgLIZ;
        ValuePkt valuePkt = this.sConfigs.get(str);
        if (((Boolean) this.sConfigs.get("ve_enable_bytebench").getValue()).booleanValue() && (interfaceC1778310wGgLIZ = C1787420wVN.LIZJ().LIZ()) != null && interfaceC1778310wGgLIZ.LIZ(str)) {
            return interfaceC1778310wGgLIZ.LIZJ(f, str);
        }
        if (valuePkt != null && valuePkt.getValue() != null) {
            return ((Float) valuePkt.getValue()).floatValue();
        }
        return f;
    }

    public Boolean getValue(String str, boolean z) {
        InterfaceC1778310wGg interfaceC1778310wGgLIZ;
        ValuePkt valuePkt = this.sConfigs.get(str);
        if (((Boolean) this.sConfigs.get("ve_enable_bytebench").getValue()).booleanValue() && (interfaceC1778310wGgLIZ = C1787420wVN.LIZJ().LIZ()) != null && interfaceC1778310wGgLIZ.LIZ(str)) {
            return Boolean.valueOf(interfaceC1778310wGgLIZ.LJIIJ(str, z));
        }
        if (valuePkt != null && valuePkt.getValue() != null) {
            return (Boolean) valuePkt.getValue();
        }
        return Boolean.valueOf(z);
    }
}
