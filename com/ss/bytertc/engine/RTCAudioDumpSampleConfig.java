package com.ss.bytertc.engine;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes.dex */
public class RTCAudioDumpSampleConfig {
    public boolean aec_far_in_enable;
    public boolean aec_far_in_ref_enable;
    public boolean aec_near_in_enable;
    public boolean aec_out_enable;
    public boolean agc_out_enable;
    public boolean ainr_out_enable;
    public boolean audio_share_in_enable;
    public boolean audio_share_out_enable;
    public boolean audio_share_win_ref_enable;
    public boolean decoder_out_enable;
    public boolean external_audio_in_enable;
    public boolean front_aec_near_ref_enable;
    public boolean loopback_device_in_enable;
    public boolean mix_out_enable;
    public boolean ns_out_enable;
    public boolean pitchfilter_out_enable;
    public boolean postprocess_out_enable;
    public boolean push_audio_frame_in_enable;
    public boolean remotefilter_out_enable;
    public boolean send2encoder_enable;

    public boolean getAecFarIn() {
        return this.aec_far_in_enable;
    }

    public boolean getAecFarInRef() {
        return this.aec_far_in_ref_enable;
    }

    public boolean getAecNearIn() {
        return this.aec_near_in_enable;
    }

    public boolean getAecOut() {
        return this.aec_out_enable;
    }

    public boolean getAgcOut() {
        return this.agc_out_enable;
    }

    public boolean getAinrOut() {
        return this.ainr_out_enable;
    }

    public boolean getAudioShareIn() {
        return this.audio_share_in_enable;
    }

    public boolean getAudioShareOut() {
        return this.audio_share_out_enable;
    }

    public boolean getAudioShareWinRef() {
        return this.audio_share_win_ref_enable;
    }

    public boolean getDecodeOut() {
        return this.decoder_out_enable;
    }

    public boolean getExternalAudioIn() {
        return this.external_audio_in_enable;
    }

    public boolean getFrontAecRef() {
        return this.front_aec_near_ref_enable;
    }

    public boolean getLoopbackDeviceIn() {
        return this.loopback_device_in_enable;
    }

    public boolean getMixOut() {
        return this.mix_out_enable;
    }

    public boolean getNsOut() {
        return this.ns_out_enable;
    }

    public boolean getPitchFilterOut() {
        return this.pitchfilter_out_enable;
    }

    public boolean getPostProcessOut() {
        return this.postprocess_out_enable;
    }

    public boolean getPushAudioFrameIn() {
        return this.push_audio_frame_in_enable;
    }

    public boolean getRemoteFilterOut() {
        return this.remotefilter_out_enable;
    }

    public boolean getSend2encoder() {
        return this.send2encoder_enable;
    }

    public RTCAudioDumpSampleConfig() {
        reset();
    }

    public void NormalMode() {
        reset();
        this.aec_near_in_enable = true;
        this.aec_far_in_ref_enable = true;
        this.mix_out_enable = true;
    }

    private void reset() {
        this.aec_near_in_enable = false;
        this.aec_far_in_enable = false;
        this.aec_far_in_ref_enable = false;
        this.aec_out_enable = false;
        this.agc_out_enable = false;
        this.ns_out_enable = false;
        this.ainr_out_enable = false;
        this.mix_out_enable = false;
        this.send2encoder_enable = false;
        this.audio_share_in_enable = false;
        this.audio_share_win_ref_enable = false;
        this.audio_share_out_enable = false;
        this.external_audio_in_enable = false;
        this.pitchfilter_out_enable = false;
        this.decoder_out_enable = false;
        this.front_aec_near_ref_enable = false;
        this.postprocess_out_enable = false;
        this.remotefilter_out_enable = false;
        this.push_audio_frame_in_enable = false;
        this.loopback_device_in_enable = false;
    }

    public void AllMode() {
        this.aec_near_in_enable = true;
        this.aec_far_in_enable = true;
        this.aec_far_in_ref_enable = true;
        this.aec_out_enable = true;
        this.agc_out_enable = true;
        this.ns_out_enable = true;
        this.ainr_out_enable = true;
        this.mix_out_enable = true;
        this.send2encoder_enable = true;
        this.audio_share_in_enable = true;
        this.audio_share_win_ref_enable = true;
        this.audio_share_out_enable = true;
        this.external_audio_in_enable = true;
        this.pitchfilter_out_enable = true;
        this.decoder_out_enable = true;
        this.front_aec_near_ref_enable = true;
        this.postprocess_out_enable = true;
        this.remotefilter_out_enable = true;
        this.push_audio_frame_in_enable = true;
        this.loopback_device_in_enable = true;
    }

    public String toString() {
        String strRelease = "[";
        if (this.aec_near_in_enable) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[");
            sb.append("\"aec_near_in\",");
            strRelease = StringBuilderCache.release(sb);
        }
        if (this.aec_far_in_enable) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strRelease);
            sb2.append("\"aec_far_in\",");
            strRelease = StringBuilderCache.release(sb2);
        }
        if (this.aec_far_in_ref_enable) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(strRelease);
            sb3.append("\"aec_far_in_ref\",");
            strRelease = StringBuilderCache.release(sb3);
        }
        if (this.aec_out_enable) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(strRelease);
            sb4.append("\"aec_out\",");
            strRelease = StringBuilderCache.release(sb4);
        }
        if (this.agc_out_enable) {
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append(strRelease);
            sb5.append("\"agc_out\",");
            strRelease = StringBuilderCache.release(sb5);
        }
        if (this.ns_out_enable) {
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append(strRelease);
            sb6.append("\"ns_out\",");
            strRelease = StringBuilderCache.release(sb6);
        }
        if (this.ainr_out_enable) {
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append(strRelease);
            sb7.append("\"ainr_out\",");
            strRelease = StringBuilderCache.release(sb7);
        }
        if (this.mix_out_enable) {
            StringBuilder sb8 = StringBuilderCache.get();
            sb8.append(strRelease);
            sb8.append("\"mix_out\",");
            strRelease = StringBuilderCache.release(sb8);
        }
        if (this.send2encoder_enable) {
            StringBuilder sb9 = StringBuilderCache.get();
            sb9.append(strRelease);
            sb9.append("\"send2encoder\",");
            strRelease = StringBuilderCache.release(sb9);
        }
        if (this.audio_share_in_enable) {
            StringBuilder sb10 = StringBuilderCache.get();
            sb10.append(strRelease);
            sb10.append("\"audio_share_in\",");
            strRelease = StringBuilderCache.release(sb10);
        }
        if (this.audio_share_win_ref_enable) {
            StringBuilder sb11 = StringBuilderCache.get();
            sb11.append(strRelease);
            sb11.append("\"audio_share_win_ref\",");
            strRelease = StringBuilderCache.release(sb11);
        }
        if (this.audio_share_out_enable) {
            StringBuilder sb12 = StringBuilderCache.get();
            sb12.append(strRelease);
            sb12.append("\"audio_share_out\",");
            strRelease = StringBuilderCache.release(sb12);
        }
        if (this.external_audio_in_enable) {
            StringBuilder sb13 = StringBuilderCache.get();
            sb13.append(strRelease);
            sb13.append("\"external_audio_in\",");
            strRelease = StringBuilderCache.release(sb13);
        }
        if (this.pitchfilter_out_enable) {
            StringBuilder sb14 = StringBuilderCache.get();
            sb14.append(strRelease);
            sb14.append("\"pitchfilter_out\",");
            strRelease = StringBuilderCache.release(sb14);
        }
        if (this.decoder_out_enable) {
            StringBuilder sb15 = StringBuilderCache.get();
            sb15.append(strRelease);
            sb15.append("\"decoder_out\",");
            strRelease = StringBuilderCache.release(sb15);
        }
        if (this.front_aec_near_ref_enable) {
            StringBuilder sb16 = StringBuilderCache.get();
            sb16.append(strRelease);
            sb16.append("\"front_aec_near_ref\",");
            strRelease = StringBuilderCache.release(sb16);
        }
        StringBuilder sb17 = StringBuilderCache.get();
        sb17.append(strRelease);
        sb17.append("]");
        return StringBuilderCache.release(sb17);
    }
}
