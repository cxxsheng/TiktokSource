package com.ss.bytertc.audio.device.router.device;

import android.content.ContentResolver;
import android.content.Context;
import android.content.SharedPreferences;
import android.media.AudioManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;

/* loaded from: classes30.dex */
public class KaraokeMediaHelper {
    public final int VOLUME_MIN_APP;
    public AudioManager mAudioManager;
    public ContentResolver mContentResolver;
    public Context mContext;
    public int mEnabled;
    public int mEqMode;
    public int mReverbMode;
    public SharedPreferences mSp;
    public int mVolume;
    public final String KARAOKE_ENABLE = "audio_karaoke_enable";
    public final String KARAOKE_VOLUME = "audio_karaoke_volume";
    public final String KARAOKE_EQ = "audio_karaoke_EQ";
    public final String KARAOKE_REVERB = "karaoke_Reverb";
    public final String KARAOKE_SUPPORT = "audio_karaoke_support";
    public final String KARAOKE_APP_SUPPORT = "karaoke_app_support";
    public final String KARAOKE_KTVMODE = "audio_karaoke_ktvmode";
    public final int VOLUME_MAX_APP = 15;
    public boolean mInitialized = false;

    public int getMicVolParam() {
        return this.mVolume;
    }

    public boolean isEnable() {
        if (this.mEnabled == 1) {
            return true;
        }
        return false;
    }

    public void closeKTVDevice() {
        this.mAudioManager.setParameters("audio_karaoke_ktvmode=disable");
        this.mInitialized = false;
    }

    public int getPlayFeedbackParam() {
        if (isEnable()) {
            return 1;
        }
        return 0;
    }

    public boolean isDeviceSupportKaraoke() {
        return this.mAudioManager.getParameters("audio_karaoke_support").contains("true");
    }

    public void openKTVDevice() {
        if (this.mInitialized) {
            return;
        }
        this.mVolume = this.mSp.getInt("audio_karaoke_volume", 50);
        this.mEqMode = this.mSp.getInt("audio_karaoke_EQ", 0);
        this.mReverbMode = this.mSp.getInt("karaoke_Reverb", 0);
        this.mAudioManager.setParameters("audio_karaoke_ktvmode=enable");
        AudioManager audioManager = this.mAudioManager;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("audio_karaoke_volume=");
        sb.append(this.mVolume);
        audioManager.setParameters(StringBuilderCache.release(sb));
        AudioManager audioManager2 = this.mAudioManager;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("audio_karaoke_EQ=");
        sb2.append(this.mEqMode);
        audioManager2.setParameters(StringBuilderCache.release(sb2));
        AudioManager audioManager3 = this.mAudioManager;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("karaoke_Reverb=");
        sb3.append(this.mReverbMode);
        audioManager3.setParameters(StringBuilderCache.release(sb3));
        this.mInitialized = true;
    }

    public static KaraokeMediaHelper getInstance(Context context) {
        return new KaraokeMediaHelper(context);
    }

    public boolean isAppSupportKaraoke(String str) {
        AudioManager audioManager = this.mAudioManager;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("karaoke_app_support:");
        sb.append(str);
        return audioManager.getParameters(StringBuilderCache.release(sb)).contains("true");
    }

    public void setPlayFeedbackParam(int i) {
        if (this.mEnabled == i) {
            return;
        }
        this.mEnabled = i;
        AudioManager audioManager = this.mAudioManager;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("audio_karaoke_enable=");
        sb.append(i);
        audioManager.setParameters(StringBuilderCache.release(sb));
    }

    public void setFeedbackEffect(int i) {
        if (i > 0 && i <= 3 && this.mReverbMode != i) {
            AudioManager audioManager = this.mAudioManager;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("karaoke_Reverb=");
            sb.append(i);
            audioManager.setParameters(StringBuilderCache.release(sb));
            this.mReverbMode = i;
        }
    }

    public void setMicVolParam(int i) {
        if (i > 15) {
            i = 15;
        } else if (i < 0) {
            i = 0;
        }
        if (this.mVolume != i && isEnable()) {
            AudioManager audioManager = this.mAudioManager;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("audio_karaoke_volume=");
            sb.append(i);
            audioManager.setParameters(StringBuilderCache.release(sb));
            this.mVolume = i;
        }
    }

    public KaraokeMediaHelper(Context context) {
        this.mContext = context;
        this.mContentResolver = context.getContentResolver();
        this.mAudioManager = (AudioManager) this.mContext.getSystemService("audio");
        this.mSp = KevaSpAopHook.getSharedPreferences(this.mContext, "loopback_mode", 0);
    }
}
