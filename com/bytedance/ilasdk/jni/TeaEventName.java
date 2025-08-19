package com.bytedance.ilasdk.jni;

/* loaded from: classes32.dex */
public class TeaEventName {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public static String getDecode_task_cost() {
        return ILAMaterialSDKJNI.TeaEventName_decode_task_cost_get();
    }

    public static String getIla_aggregate_cost_() {
        return ILAMaterialSDKJNI.TeaEventName_ila_aggregate_cost__get();
    }

    public static String getIla_aggregate_first_cost_() {
        return ILAMaterialSDKJNI.TeaEventName_ila_aggregate_first_cost__get();
    }

    public static String getIla_aggregate_similarity_cost_() {
        return ILAMaterialSDKJNI.TeaEventName_ila_aggregate_similarity_cost__get();
    }

    public static String getIla_common_search_cost_() {
        return ILAMaterialSDKJNI.TeaEventName_ila_common_search_cost__get();
    }

    public static String getIla_common_search_count_() {
        return ILAMaterialSDKJNI.TeaEventName_ila_common_search_count__get();
    }

    public static String getIla_download_model() {
        return ILAMaterialSDKJNI.TeaEventName_ila_download_model_get();
    }

    public static String getIla_error_info() {
        return ILAMaterialSDKJNI.TeaEventName_ila_error_info_get();
    }

    public static String getIla_get_assets_time_() {
        return ILAMaterialSDKJNI.TeaEventName_ila_get_assets_time__get();
    }

    public static String getIla_past_year_aggregate_() {
        return ILAMaterialSDKJNI.TeaEventName_ila_past_year_aggregate__get();
    }

    public static String getIla_read_location_cache_state_() {
        return ILAMaterialSDKJNI.TeaEventName_ila_read_location_cache_state__get();
    }

    public static String getIla_scan_count_distinguish_model_() {
        return ILAMaterialSDKJNI.TeaEventName_ila_scan_count_distinguish_model__get();
    }

    public static String getIla_scan_cv_failed_() {
        return ILAMaterialSDKJNI.TeaEventName_ila_scan_cv_failed__get();
    }

    public static String getIla_scan_finish_() {
        return ILAMaterialSDKJNI.TeaEventName_ila_scan_finish__get();
    }

    public static String getIla_scan_init_() {
        return ILAMaterialSDKJNI.TeaEventName_ila_scan_init__get();
    }

    public static String getIla_scan_per_cost_() {
        return ILAMaterialSDKJNI.TeaEventName_ila_scan_per_cost__get();
    }

    public static String getIla_scan_ratio_() {
        return ILAMaterialSDKJNI.TeaEventName_ila_scan_ratio__get();
    }

    public static String getIla_search_error_code_() {
        return ILAMaterialSDKJNI.TeaEventName_ila_search_error_code__get();
    }

    public static String getIla_search_event_() {
        return ILAMaterialSDKJNI.TeaEventName_ila_search_event__get();
    }

    public static String getIla_search_face_cluter_time_() {
        return ILAMaterialSDKJNI.TeaEventName_ila_search_face_cluter_time__get();
    }

    public static String getIla_search_iccv_server_api() {
        return ILAMaterialSDKJNI.TeaEventName_ila_search_iccv_server_api_get();
    }

    public static String getIla_search_location_cluter_time_() {
        return ILAMaterialSDKJNI.TeaEventName_ila_search_location_cluter_time__get();
    }

    public static String getIla_search_prepare_time_() {
        return ILAMaterialSDKJNI.TeaEventName_ila_search_prepare_time__get();
    }

    public static String getIla_search_query_cost_() {
        return ILAMaterialSDKJNI.TeaEventName_ila_search_query_cost__get();
    }

    public static String getIla_search_tag_cluter_time_() {
        return ILAMaterialSDKJNI.TeaEventName_ila_search_tag_cluter_time__get();
    }

    public static String getIla_search_task_() {
        return ILAMaterialSDKJNI.TeaEventName_ila_search_task__get();
    }

    public static String getIla_search_time_cluter_time_() {
        return ILAMaterialSDKJNI.TeaEventName_ila_search_time_cluter_time__get();
    }

    public static String getIla_strategy_threshold_() {
        return ILAMaterialSDKJNI.TeaEventName_ila_strategy_threshold__get();
    }

    public static String getIla_tag_report_() {
        return ILAMaterialSDKJNI.TeaEventName_ila_tag_report__get();
    }

    public static String getScan_init_error_() {
        return ILAMaterialSDKJNI.TeaEventName_scan_init_error__get();
    }

    public TeaEventName() {
        this(ILAMaterialSDKJNI.new_TeaEventName(), true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                ILAMaterialSDKJNI.delete_TeaEventName(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public static void setDecode_task_cost(String str) {
        ILAMaterialSDKJNI.TeaEventName_decode_task_cost_set(str);
    }

    public static void setIla_aggregate_cost_(String str) {
        ILAMaterialSDKJNI.TeaEventName_ila_aggregate_cost__set(str);
    }

    public static void setIla_aggregate_first_cost_(String str) {
        ILAMaterialSDKJNI.TeaEventName_ila_aggregate_first_cost__set(str);
    }

    public static void setIla_aggregate_similarity_cost_(String str) {
        ILAMaterialSDKJNI.TeaEventName_ila_aggregate_similarity_cost__set(str);
    }

    public static void setIla_common_search_cost_(String str) {
        ILAMaterialSDKJNI.TeaEventName_ila_common_search_cost__set(str);
    }

    public static void setIla_common_search_count_(String str) {
        ILAMaterialSDKJNI.TeaEventName_ila_common_search_count__set(str);
    }

    public static void setIla_download_model(String str) {
        ILAMaterialSDKJNI.TeaEventName_ila_download_model_set(str);
    }

    public static void setIla_error_info(String str) {
        ILAMaterialSDKJNI.TeaEventName_ila_error_info_set(str);
    }

    public static void setIla_get_assets_time_(String str) {
        ILAMaterialSDKJNI.TeaEventName_ila_get_assets_time__set(str);
    }

    public static void setIla_past_year_aggregate_(String str) {
        ILAMaterialSDKJNI.TeaEventName_ila_past_year_aggregate__set(str);
    }

    public static void setIla_read_location_cache_state_(String str) {
        ILAMaterialSDKJNI.TeaEventName_ila_read_location_cache_state__set(str);
    }

    public static void setIla_scan_count_distinguish_model_(String str) {
        ILAMaterialSDKJNI.TeaEventName_ila_scan_count_distinguish_model__set(str);
    }

    public static void setIla_scan_cv_failed_(String str) {
        ILAMaterialSDKJNI.TeaEventName_ila_scan_cv_failed__set(str);
    }

    public static void setIla_scan_finish_(String str) {
        ILAMaterialSDKJNI.TeaEventName_ila_scan_finish__set(str);
    }

    public static void setIla_scan_init_(String str) {
        ILAMaterialSDKJNI.TeaEventName_ila_scan_init__set(str);
    }

    public static void setIla_scan_per_cost_(String str) {
        ILAMaterialSDKJNI.TeaEventName_ila_scan_per_cost__set(str);
    }

    public static void setIla_scan_ratio_(String str) {
        ILAMaterialSDKJNI.TeaEventName_ila_scan_ratio__set(str);
    }

    public static void setIla_search_error_code_(String str) {
        ILAMaterialSDKJNI.TeaEventName_ila_search_error_code__set(str);
    }

    public static void setIla_search_event_(String str) {
        ILAMaterialSDKJNI.TeaEventName_ila_search_event__set(str);
    }

    public static void setIla_search_face_cluter_time_(String str) {
        ILAMaterialSDKJNI.TeaEventName_ila_search_face_cluter_time__set(str);
    }

    public static void setIla_search_iccv_server_api(String str) {
        ILAMaterialSDKJNI.TeaEventName_ila_search_iccv_server_api_set(str);
    }

    public static void setIla_search_location_cluter_time_(String str) {
        ILAMaterialSDKJNI.TeaEventName_ila_search_location_cluter_time__set(str);
    }

    public static void setIla_search_prepare_time_(String str) {
        ILAMaterialSDKJNI.TeaEventName_ila_search_prepare_time__set(str);
    }

    public static void setIla_search_query_cost_(String str) {
        ILAMaterialSDKJNI.TeaEventName_ila_search_query_cost__set(str);
    }

    public static void setIla_search_tag_cluter_time_(String str) {
        ILAMaterialSDKJNI.TeaEventName_ila_search_tag_cluter_time__set(str);
    }

    public static void setIla_search_task_(String str) {
        ILAMaterialSDKJNI.TeaEventName_ila_search_task__set(str);
    }

    public static void setIla_search_time_cluter_time_(String str) {
        ILAMaterialSDKJNI.TeaEventName_ila_search_time_cluter_time__set(str);
    }

    public static void setIla_strategy_threshold_(String str) {
        ILAMaterialSDKJNI.TeaEventName_ila_strategy_threshold__set(str);
    }

    public static void setIla_tag_report_(String str) {
        ILAMaterialSDKJNI.TeaEventName_ila_tag_report__set(str);
    }

    public static void setScan_init_error_(String str) {
        ILAMaterialSDKJNI.TeaEventName_scan_init_error__set(str);
    }

    public static long getCPtr(TeaEventName teaEventName) {
        if (teaEventName == null) {
            return 0L;
        }
        return teaEventName.swigCPtr;
    }

    public static long swigRelease(TeaEventName teaEventName) {
        if (teaEventName != null) {
            if (teaEventName.swigCMemOwn) {
                long j = teaEventName.swigCPtr;
                teaEventName.swigCMemOwn = false;
                teaEventName.delete();
                return j;
            }
            throw new RuntimeException("Cannot release ownership as memory is not owned");
        }
        return 0L;
    }

    public TeaEventName(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }
}
