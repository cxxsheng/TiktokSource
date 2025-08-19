package com.ss.avframework.statics;

import com.ss.avframework.utils.TEBundle;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class StaticsReport extends TEBundle {

    public interface StaticReportInterface {
        boolean getStaticsReport(StaticsReport staticsReport);
    }

    public double getAudioEncodeRealBps() {
        return getDouble("estream_aenc_real_bps");
    }

    public int getAudioStreamdB() {
        return getInt("estream_audio_stream_db");
    }

    public double getCostTimeProessPerFrame() {
        return getDouble("vtrack_cost_time_ppf");
    }

    public int getFrameAfterEffectGlFinishTime() {
        return getInt("FinishEffectGLFinish");
    }

    public int getFrameCameraCaptureTime() {
        return getInt("FinishCameraCapture");
    }

    public int getFrameCaptureToProcessorLatency() {
        return getInt("StartProcessor");
    }

    public int getFrameCostCaptureToEffect() {
        return getInt("cost_capture_to_effect");
    }

    public int getFrameCostEffect() {
        return getInt("cost_capture_pure_effect");
    }

    public int getFrameCostEffectToEncode() {
        return getInt("cost_effect_to_encode");
    }

    public int getFrameCostEncode() {
        return getInt("cost_capture_pure_encode");
    }

    public int getFrameCostEncodeToSend() {
        return getInt("cost_capture_encode_to_send");
    }

    public int getFrameEffectProcessTime() {
        return getInt("FinishEffectProcess");
    }

    public int getFrameEncoderDrawSurfaceTime() {
        return getInt("FinishDrawSurface");
    }

    public int getFrameOesTo2DTime() {
        return getInt("FinishOesTo2D");
    }

    public int getFramePostProcessAlgorithmTime() {
        return getInt("FinishPostProcessAlgorithm");
    }

    public int getFrameProcessToEncoderLatency() {
        return getInt("StartEncode");
    }

    public int getFrameProcessToRenderLatency() {
        return getInt("StartRender");
    }

    public int getFrameRenderTime() {
        return getInt("FinishRender");
    }

    public int getFrameUpdateTexImageTime() {
        return getInt("FinishUpdateTexImage");
    }

    public int getRealVideoGopMs() {
        return getInt("estream_real_video_gop");
    }

    public double getTransportDropCount() {
        return getDouble("estream_transport_video_drop_count");
    }

    public double getTransportDuration() {
        return getDouble("estream_transport_duration");
    }

    public double getTransportPackageAverageDelay() {
        return getDouble("estream_transport_package_delay");
    }

    public double getVideoDropCount() {
        return getDouble("estream_video_drop_count");
    }

    public int getVideoEncodePSNRFromKeyFrame() {
        return getInt("estream_video_enc_psnr_key_frame");
    }

    public int getVideoEncodePSNRFromNoKeyFrame() {
        return getInt("estream_video_enc_psnr_no_key_frame");
    }

    public String getVideoEncodePSNRList() {
        return getString("estream_video_enc_psnr_list");
    }

    public double getVideoEncodeRealBps() {
        return getDouble("estream_venc_real_bps");
    }

    public double getVideoEncodeRealFps() {
        return getDouble("estream_venc_real_fps");
    }

    public String getVideoFrameDetectPerformance() {
        return getString("video_frame_detect_performance");
    }

    public String getVideoFrameDetectResult() {
        return getString("video_frame_detect_result");
    }

    public int getVideoFrameQP() {
        return getInt("estream_video_frame_qp");
    }

    public double getVideoSourceDeliverFps() {
        return getDouble("vsourc_deliver_fps");
    }

    public double getVideoSourceDropFps() {
        return getDouble("vsourc_drop_fps");
    }

    public double getVideoTransportRealBps() {
        return getDouble("estream_transport_real_bps");
    }

    public double getVideoTransportRealFps() {
        return getDouble("estream_transport_real_fps");
    }

    public double getVideoSourceFps() {
        return getVideoSourceDeliverFps() + getVideoSourceDropFps();
    }

    public int getSingleFrameTime() {
        return getFrameUpdateTexImageTime() + getFrameOesTo2DTime() + getFrameEffectProcessTime() + getFramePostProcessAlgorithmTime() + getFrameAfterEffectGlFinishTime();
    }

    public String getVideoFrameElapse() {
        return String.format("[%d, %d, %d, %d, %d]", Integer.valueOf(getFrameCostCaptureToEffect()), Integer.valueOf(getFrameCostEffect()), Integer.valueOf(getFrameCostEffectToEncode()), Integer.valueOf(getFrameCostEncode()), Integer.valueOf(getFrameCostEncodeToSend()));
    }

    public String getVideoFrameElapseV2() {
        return String.format("[%d, %d, %d, %d, %d, %d, %d, %d, %d, %d, %d]", Integer.valueOf(getFrameCameraCaptureTime()), Integer.valueOf(getFrameCaptureToProcessorLatency()), Integer.valueOf(getFrameUpdateTexImageTime()), Integer.valueOf(getFrameOesTo2DTime()), Integer.valueOf(getFrameEffectProcessTime()), Integer.valueOf(getFramePostProcessAlgorithmTime()), Integer.valueOf(getFrameAfterEffectGlFinishTime()), Integer.valueOf(getFrameProcessToRenderLatency()), Integer.valueOf(getFrameRenderTime()), Integer.valueOf(getFrameProcessToEncoderLatency()), Integer.valueOf(getFrameEncoderDrawSurfaceTime()));
    }

    public void getVideoFrameElapseV2Disperse(JSONObject jSONObject) throws JSONException {
        if (jSONObject == null) {
            return;
        }
        jSONObject.put("camera_capture_time", getFrameCameraCaptureTime());
        jSONObject.put("finish_process_to_next_capture", getFrameCaptureToProcessorLatency());
        jSONObject.put("update_tex_image_time", getFrameUpdateTexImageTime());
        jSONObject.put("oes_to_2d_time", getFrameOesTo2DTime());
        jSONObject.put("effect_process_time_v2", getFrameEffectProcessTime());
        jSONObject.put("post_process_algorithm_time", getFramePostProcessAlgorithmTime());
        jSONObject.put("after_effect_gl_finish_time", getFrameAfterEffectGlFinishTime());
        jSONObject.put("process_to_render_latency", getFrameProcessToRenderLatency());
        jSONObject.put("render_time", getFrameRenderTime());
        jSONObject.put("process_to_encoder_latency", getFrameProcessToEncoderLatency());
        jSONObject.put("encoder_draw_surface_time", getFrameEncoderDrawSurfaceTime());
    }
}
