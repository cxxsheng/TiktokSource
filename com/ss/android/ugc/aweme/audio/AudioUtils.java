package com.ss.android.ugc.aweme.audio;

import X.C437450Gyq;
import X.C840820Wrt;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.os.Build;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.audio.AudioUtils;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.lang.ref.WeakReference;
import java.math.BigDecimal;

/* loaded from: classes3.dex */
public class AudioUtils {
    public static C437450Gyq onVolumeChangeListener;
    public static boolean registered;
    public static AudioManager sAudioManager;
    public static final boolean DEBUG = false;
    public static int musicStreamMaxVolume = -1;
    public static int currMusicStreamVolume = -1;

    public static double getVolume() {
        double dDoubleValue = 0.0d;
        if (isServiceNull(C840820Wrt.LIZJ())) {
            return 0.0d;
        }
        try {
            if (musicStreamMaxVolume < 0) {
                musicStreamMaxVolume = getMusicMaxVolume(C840820Wrt.LIZJ());
            }
            if (currMusicStreamVolume < 0 || !registered) {
                currMusicStreamVolume = getStreamVolume(C840820Wrt.LIZJ(), 3);
            }
            dDoubleValue = new BigDecimal((currMusicStreamVolume * 1.0d) / musicStreamMaxVolume).setScale(2, 4).doubleValue();
            return dDoubleValue;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.au.aud20", "gvo", "java/lang/Exception", ProfileManager.VERSION);
            return dDoubleValue;
        }
    }

    public static int getCurrentMusicVolume(Context context) {
        return getStreamVolume(context, 3);
    }

    public static boolean isMusicMuted(Context context) {
        return isStreamMuted(context, 3);
    }

    public static int getRingerMode(Context context) {
        if (isServiceNull(context)) {
            return -1;
        }
        return sAudioManager.getRingerMode();
    }

    public static int getMusicMaxVolume(Context context) {
        if (isServiceNull(context)) {
            return -1;
        }
        if (musicStreamMaxVolume < 0) {
            musicStreamMaxVolume = GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamMaxVolume(sAudioManager, 3);
        }
        return musicStreamMaxVolume;
    }

    public static boolean isRingerNormal(Context context) {
        if (isServiceNull(context) || sAudioManager.getRingerMode() != 2) {
            return false;
        }
        return true;
    }

    public static void unregisterVolumeChangedListener(Context context) {
        if (registered) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_unregisterReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_unregisterReceiver(context, onVolumeChangeListener);
                onVolumeChangeListener = null;
                registered = false;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.au.aud20", "unregisterVolumeChangedListener", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    public static int getSoundOutputDevice(Context context) {
        AudioDeviceInfo[] devices;
        if (isServiceNull(context) || (devices = sAudioManager.getDevices(2)) == null) {
            return 3;
        }
        for (AudioDeviceInfo audioDeviceInfo : devices) {
            int type = audioDeviceInfo.getType();
            if (type != 3 && type != 4) {
                if (type == 22) {
                    return 4;
                }
                if (type == 7 || type == 8) {
                    return 2;
                }
            } else {
                return 1;
            }
        }
        return 0;
    }

    public static boolean isOnExternalAudio(Context context) {
        AudioDeviceInfo[] devices;
        if (isServiceNull(context) || (devices = sAudioManager.getDevices(2)) == null) {
            return false;
        }
        for (AudioDeviceInfo audioDeviceInfo : devices) {
            int type = audioDeviceInfo.getType();
            if (type == 3 || type == 4 || type == 7 || type == 8) {
                return true;
            }
        }
        return false;
    }

    public static boolean isServiceNull(Context context) {
        if (sAudioManager == null) {
            try {
                sAudioManager = (AudioManager) context.getApplicationContext().getSystemService("audio");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.au.aud20", "issernu", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        if (sAudioManager == null) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [X.0Gyq] */
    public static void registerVolumeChangedListener(Context context) {
        if (!registered) {
            try {
                if (isServiceNull(context)) {
                    return;
                }
                final AudioManager audioManager = sAudioManager;
                onVolumeChangeListener = new BroadcastReceiver(audioManager) { // from class: X.0Gyq
                    public final WeakReference<AudioManager> LIZ;
                    public AsyncContext _async_context;

                    @Override // android.content.BroadcastReceiver
                    public final void onReceive(Context context2, Intent intent) {
                        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                        try {
                            LIZ(intent);
                        } finally {
                            CallbackContextCarrier.restore(zReplay);
                        }
                    }

                    {
                        this.LIZ = new WeakReference<>(audioManager);
                    }

                    public final void LIZ(Intent intent) {
                        int iCom_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume;
                        AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
                        LocationManagerLancet.dealWithLocationEnableChanged(intent);
                        if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
                            PlayerJatoHelper.onReceiverReceive();
                        }
                        try {
                            if ("android.media.VOLUME_CHANGED_ACTION".equals(intent.getAction()) && intent.getIntExtra("android.media.EXTRA_VOLUME_STREAM_TYPE", -1) == 3 && this.LIZ.get() != null && (iCom_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume = GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume(this.LIZ.get(), 3)) >= 0) {
                                AudioUtils.currMusicStreamVolume = iCom_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume;
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.au.aud74", "com_ss_android_ugc_aweme_audio_AudioUtils$OnVolumeChangeListener__onReceive$___twin___", "java/lang/Exception", ProfileManager.VERSION);
                            AudioUtils.currMusicStreamVolume = -1;
                        }
                    }
                };
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.media.VOLUME_CHANGED_ACTION");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(context, onVolumeChangeListener, intentFilter);
                registered = true;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.au.aud20", "registerVolumeChangedListener", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    public static boolean isStreamMuted(Context context, int i) {
        if (getStreamVolume(context, i) == 0) {
            return true;
        }
        return false;
    }

    public static void checkAndAdjustMusicVolume(Context context, float f) {
        float musicMaxVolume = getMusicMaxVolume(context);
        int currentMusicVolume = getCurrentMusicVolume(context);
        if (musicMaxVolume == -1.0f || currentMusicVolume == -1 || currentMusicVolume / musicMaxVolume <= f) {
            return;
        }
        setMusicVolume(context, f, 16);
    }

    public static int getStreamVolume(Context context, int i) {
        if (isServiceNull(context)) {
            return -1;
        }
        try {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume(sAudioManager, i);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.au.aud20", "gstr1vo", "java/lang/Exception", ProfileManager.VERSION);
            return -1;
        }
    }

    public static void toggleMusicMute(Context context, boolean z) {
        int i;
        if (isServiceNull(context)) {
            return;
        }
        try {
            if (Build.VERSION.SDK_INT > 23) {
                AudioManager audioManager = sAudioManager;
                if (z) {
                    i = -100;
                } else {
                    i = 100;
                }
                audioManager.adjustStreamVolume(3, i, 0);
                return;
            }
            sAudioManager.setStreamMute(3, z);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.au.aud20", "toggleMusicMute", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.logException(e);
        }
    }

    public static boolean raiseMusicVolume(Context context, int i, int i2) {
        getMusicMaxVolume(context);
        getCurrentMusicVolume(context);
        return setMusicVolume(context, getCurrentMusicVolume(context) + i, i2);
    }

    public static void setMusicVolume(Context context, float f, int i) {
        setMusicVolume(context, (int) (f * getMusicMaxVolume(context)), i);
    }

    public static boolean setMusicVolume(Context context, int i, int i2) {
        if (isServiceNull(context)) {
            return false;
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_player_AudioFocusLancet_setStreamVolume(sAudioManager, 3, i, i2);
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.au.aud20", "semuvo", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.logException(e);
            return false;
        }
    }
}
