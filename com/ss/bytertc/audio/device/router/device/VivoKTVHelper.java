package com.ss.bytertc.audio.device.router.device;

import android.content.Context;
import android.media.AudioManager;
import android.os.Build;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.xiaomi.mipush.sdk.Constants;
import java.util.StringTokenizer;

/* loaded from: classes30.dex */
public class VivoKTVHelper {
    public static final int[][] EQCustomGain;
    public static final int[][] EchoCustomParams;
    public static final int[][] ReverbCustomParams;
    public static final int effect_size;
    public static VivoKTVHelper mVivoKTVHelper;
    public AudioManager mAudioManager;
    public Context mContext;
    public final Object mParamLock = new Object();

    public int getEffectSize() {
        return effect_size;
    }

    public int getExtSpeakerParam() {
        return getKTVParam("vivo_ktv_ext_speaker");
    }

    public int getMicTypeParam() {
        return getKTVParam("vivo_ktv_mic_type");
    }

    public int getMicVolParam() {
        return getKTVParam("vivo_ktv_volume_mic");
    }

    public int getPlayFeedbackParam() {
        return getKTVParam("vivo_ktv_play_source");
    }

    public int getPreModeParam() {
        return getKTVParam("vivo_ktv_preset_effect");
    }

    public int getVoiceOutParam() {
        return getKTVParam("vivo_ktv_rec_source");
    }

    public void closeKTVDevice() {
        this.mAudioManager.setParameters("vivo_ktv_mode=0");
    }

    public void openKTVDevice() {
        this.mAudioManager.setParameters("vivo_ktv_mode=1");
    }

    public boolean isDeviceSupportKaraoke() {
        int i;
        if (Build.MANUFACTURER.trim().contains("vivo")) {
            StringTokenizer stringTokenizer = new StringTokenizer(this.mAudioManager.getParameters("vivo_ktv_mic_type"), "=");
            if (stringTokenizer.countTokens() == 2 && stringTokenizer.nextToken().equals("vivo_ktv_mic_type") && ((i = Integer.parseInt(stringTokenizer.nextToken())) == 1 || i == 0)) {
                return true;
            }
        }
        return false;
    }

    static {
        int[][] iArr = {new int[]{CameraPositionSearchWaitTime.DEFAULT, 1000, LivePhotoEditExperiments.DEFAULT, 4500, 1000, 1500}, new int[]{5000, 4500, 1200, 4500, 6500, 1200}, new int[]{4500, 8000, 1000, ReportExperiment.REPORT_RANDOM_MAX, 6500, 1500}, new int[]{2500, 3000, 1500, ReportExperiment.REPORT_RANDOM_MAX, 5000, 1500}, new int[]{3500, 5500, 1500, 5000, 5500, 1500}, new int[]{ReportExperiment.REPORT_RANDOM_MAX, 3000, 1000, 2500, 5500, 1200}, new int[]{LivePhotoEditExperiments.DEFAULT, 5000, 800, 4500, 3000, 1200}, new int[]{20, LivePhotoEditExperiments.DEFAULT, 60, 4500, 5000, 1500}, new int[]{0, 0, 0, ReportExperiment.REPORT_RANDOM_MAX, 0, 1200}};
        ReverbCustomParams = iArr;
        effect_size = iArr.length;
        EQCustomGain = new int[][]{new int[]{0, 0, 0, 2, 2}, new int[]{0, 0, 0, 0, 0}, new int[]{3, 4, 2, 0, -3}, new int[]{3, 2, 0, 0, 2}, new int[]{3, 2, 0, -1, -3}, new int[]{2, 2, 2, 0, 0}, new int[]{5, 2, -2, 1, 3}, new int[]{-2, 0, 1, 2, 1}, new int[]{0, 0, 0, 0, 0}};
        EchoCustomParams = new int[][]{new int[]{3200, 150, 1500, Constants.ASSEMBLE_PUSH_RETRY_INTERVAL}};
    }

    public static VivoKTVHelper getInstance(Context context) {
        if (mVivoKTVHelper == null) {
            mVivoKTVHelper = new VivoKTVHelper(context);
        }
        return mVivoKTVHelper;
    }

    public VivoKTVHelper(Context context) {
        this.mContext = context;
        this.mAudioManager = (AudioManager) context.getSystemService("audio");
    }

    private void setGramophoneParams(int i) {
        if (i == 7) {
            this.mAudioManager.setParameters("vivo_ktv_reverb_preset=4");
        } else {
            this.mAudioManager.setParameters("vivo_ktv_reverb_preset=0");
        }
    }

    public void setCustomMode(int i) {
        synchronized (this.mParamLock) {
            setExtSpeakerParam(0);
            setGramophoneParams(i);
            setReverbParams(i);
            setEQParams(i);
            setEchoParams(i);
        }
    }

    public void setExtSpeakerParam(int i) {
        synchronized (this.mParamLock) {
            if (this.mAudioManager != null) {
                this.mAudioManager.setParameters("vivo_ktv_ext_speaker=" + i);
            }
        }
    }

    public void setMicVolParam(int i) {
        synchronized (this.mParamLock) {
            if (this.mAudioManager != null) {
                this.mAudioManager.setParameters("vivo_ktv_volume_mic=" + i);
            }
        }
    }

    public void setPlayFeedbackParam(int i) {
        synchronized (this.mParamLock) {
            AudioManager audioManager = this.mAudioManager;
            if (audioManager != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("vivo_ktv_play_source=");
                sb.append(i);
                audioManager.setParameters(StringBuilderCache.release(sb));
            }
        }
    }

    public void setVoiceOutParam(int i) {
        synchronized (this.mParamLock) {
            AudioManager audioManager = this.mAudioManager;
            if (audioManager != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("vivo_ktv_rec_source=");
                sb.append(i);
                audioManager.setParameters(StringBuilderCache.release(sb));
            }
        }
    }

    private int getKTVParam(String str) {
        if (Build.MANUFACTURER.trim().contains("vivo")) {
            StringTokenizer stringTokenizer = new StringTokenizer(this.mAudioManager.getParameters(str), "=");
            if (stringTokenizer.countTokens() == 2 && str.equals(stringTokenizer.nextToken())) {
                return Integer.parseInt(stringTokenizer.nextToken().trim());
            }
            return 0;
        }
        return 0;
    }

    private void setEchoParams(int i) {
        if (i == 4) {
            this.mAudioManager.setParameters("vivo_ktv_echo_enable=1");
            AudioManager audioManager = this.mAudioManager;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("vivo_ktv_echo_feedback=");
            int[][] iArr = EchoCustomParams;
            sb.append(iArr[0][0]);
            audioManager.setParameters(StringBuilderCache.release(sb));
            AudioManager audioManager2 = this.mAudioManager;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("vivo_ktv_echo_delay=");
            sb2.append(iArr[0][1]);
            audioManager2.setParameters(StringBuilderCache.release(sb2));
            AudioManager audioManager3 = this.mAudioManager;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("vivo_ktv_echo_wet=");
            sb3.append(iArr[0][2]);
            audioManager3.setParameters(StringBuilderCache.release(sb3));
            AudioManager audioManager4 = this.mAudioManager;
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("vivo_ktv_echo_dry=");
            sb4.append(iArr[0][3]);
            audioManager4.setParameters(StringBuilderCache.release(sb4));
        }
    }

    private void setEQParams(int i) {
        AudioManager audioManager = this.mAudioManager;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("vivo_ktv_miceq_band1=");
        int[][] iArr = EQCustomGain;
        sb.append(iArr[i][0] + 8);
        audioManager.setParameters(StringBuilderCache.release(sb));
        AudioManager audioManager2 = this.mAudioManager;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("vivo_ktv_miceq_band2=");
        sb2.append(iArr[i][1] + 8);
        audioManager2.setParameters(StringBuilderCache.release(sb2));
        AudioManager audioManager3 = this.mAudioManager;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("vivo_ktv_miceq_band3=");
        sb3.append(iArr[i][2] + 8);
        audioManager3.setParameters(StringBuilderCache.release(sb3));
        AudioManager audioManager4 = this.mAudioManager;
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("vivo_ktv_miceq_band4=");
        sb4.append(iArr[i][3] + 8);
        audioManager4.setParameters(StringBuilderCache.release(sb4));
        AudioManager audioManager5 = this.mAudioManager;
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("vivo_ktv_miceq_band5=");
        sb5.append(iArr[i][4] + 8);
        audioManager5.setParameters(StringBuilderCache.release(sb5));
    }

    private void setReverbParams(int i) {
        AudioManager audioManager = this.mAudioManager;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("vivo_ktv_rb_roomsize=");
        int[][] iArr = ReverbCustomParams;
        sb.append(iArr[i][0]);
        audioManager.setParameters(StringBuilderCache.release(sb));
        AudioManager audioManager2 = this.mAudioManager;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("vivo_ktv_rb_damp=");
        sb2.append(iArr[i][1]);
        audioManager2.setParameters(StringBuilderCache.release(sb2));
        AudioManager audioManager3 = this.mAudioManager;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("vivo_ktv_rb_wet=");
        sb3.append(iArr[i][2]);
        audioManager3.setParameters(StringBuilderCache.release(sb3));
        AudioManager audioManager4 = this.mAudioManager;
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("vivo_ktv_rb_dry=");
        sb4.append(iArr[i][3]);
        audioManager4.setParameters(StringBuilderCache.release(sb4));
        AudioManager audioManager5 = this.mAudioManager;
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("vivo_ktv_rb_width=");
        sb5.append(iArr[i][4]);
        audioManager5.setParameters(StringBuilderCache.release(sb5));
        AudioManager audioManager6 = this.mAudioManager;
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("vivo_ktv_rb_gain=");
        sb6.append(iArr[i][5]);
        audioManager6.setParameters(StringBuilderCache.release(sb6));
        this.mAudioManager.setParameters("vivo_ktv_echo_enable=0");
    }
}
