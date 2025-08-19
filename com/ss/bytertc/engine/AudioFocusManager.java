package com.ss.bytertc.engine;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.os.Build;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;

/* loaded from: classes31.dex */
public class AudioFocusManager {
    public boolean isAudioFocusLoss;
    public Application.ActivityLifecycleCallbacks mActivityLifecycleCallback = new Application.ActivityLifecycleCallbacks() { // from class: com.ss.bytertc.engine.AudioFocusManager.2
        public static AudioFocusRequest.Builder android_media_AudioFocusRequest$Builder_fork_by_transmit_setOnAudioFocusChangeListener(AudioFocusRequest.Builder builder, AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener) {
            if (onAudioFocusChangeListener != null) {
                CallbackContextCarrier.captureAndSet(onAudioFocusChangeListener);
            }
            return builder.setOnAudioFocusChangeListener(onAudioFocusChangeListener);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
            int iCom_ss_android_ugc_aweme_lancet_player_AudioFocusLancet_requestAudioFocus_com_ss_android_ugc_aweme_lancet_LowMemoryOptLancet_requestAudioFocus;
            AudioManager audioManager = AudioFocusManager.this.getAudioManager();
            AudioFocusManager audioFocusManager = AudioFocusManager.this;
            if (audioFocusManager.isAudioFocusLoss && audioManager != null) {
                if (Build.VERSION.SDK_INT < 26) {
                    iCom_ss_android_ugc_aweme_lancet_player_AudioFocusLancet_requestAudioFocus_com_ss_android_ugc_aweme_lancet_LowMemoryOptLancet_requestAudioFocus = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_player_AudioFocusLancet_requestAudioFocus_com_ss_android_ugc_aweme_lancet_LowMemoryOptLancet_requestAudioFocus(audioManager, audioFocusManager.onAudioFocusChangeListener, 3, 1);
                } else {
                    iCom_ss_android_ugc_aweme_lancet_player_AudioFocusLancet_requestAudioFocus_com_ss_android_ugc_aweme_lancet_LowMemoryOptLancet_requestAudioFocus = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_player_AudioFocusLancet_requestAudioFocus_com_ss_android_ugc_aweme_lancet_LowMemoryOptLancet_requestAudioFocus(audioManager, android_media_AudioFocusRequest$Builder_fork_by_transmit_setOnAudioFocusChangeListener(new AudioFocusRequest.Builder(1), AudioFocusManager.this.onAudioFocusChangeListener).build());
                }
                if (iCom_ss_android_ugc_aweme_lancet_player_AudioFocusLancet_requestAudioFocus_com_ss_android_ugc_aweme_lancet_LowMemoryOptLancet_requestAudioFocus == 1) {
                    AudioFocusManager.this.mCallback.startMicrophone();
                    AudioFocusManager.this.mCallback.startSpeakerphone();
                }
                AudioFocusManager.this.isAudioFocusLoss = false;
            }
        }
    };
    public AudioManager mAudioManager;
    public Callback mCallback;
    public Context mContext;
    public AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener;

    public interface Callback {
        void higherVolume();

        void lowerVolume();

        void startMicrophone();

        void startSpeakerphone();

        void stopMicrophone();

        void stopSpeakerphone();
    }

    public static AudioFocusRequest.Builder android_media_AudioFocusRequest$Builder_fork_by_transmit_setOnAudioFocusChangeListener(AudioFocusRequest.Builder builder, AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener) {
        if (onAudioFocusChangeListener != null) {
            CallbackContextCarrier.captureAndSet(onAudioFocusChangeListener);
        }
        return builder.setOnAudioFocusChangeListener(onAudioFocusChangeListener);
    }

    public void releaseAudioFocus() {
        releaseAudioFocus(false);
    }

    public AudioManager getAudioManager() {
        if (this.mAudioManager == null) {
            this.mAudioManager = (AudioManager) this.mContext.getApplicationContext().getSystemService("audio");
        }
        return this.mAudioManager;
    }

    public void release() {
        Context context = this.mContext;
        if (context instanceof Application) {
            ((Application) context).unregisterActivityLifecycleCallbacks(this.mActivityLifecycleCallback);
        }
        releaseAudioFocus();
    }

    public void requestAudioFocus() {
        AudioManager audioManager = getAudioManager();
        if (audioManager != null) {
            if (Build.VERSION.SDK_INT < 26) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_player_AudioFocusLancet_requestAudioFocus_com_ss_android_ugc_aweme_lancet_LowMemoryOptLancet_requestAudioFocus(audioManager, this.onAudioFocusChangeListener, 3, 1);
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_player_AudioFocusLancet_requestAudioFocus_com_ss_android_ugc_aweme_lancet_LowMemoryOptLancet_requestAudioFocus(audioManager, android_media_AudioFocusRequest$Builder_fork_by_transmit_setOnAudioFocusChangeListener(new AudioFocusRequest.Builder(1), this.onAudioFocusChangeListener).build());
            }
            this.isAudioFocusLoss = false;
        }
    }

    public void releaseAudioFocus(boolean z) {
        AudioManager audioManager = getAudioManager();
        if (audioManager != null) {
            if (Build.VERSION.SDK_INT < 26) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_player_AudioFocusLancet_abandonAudioFocus(audioManager, this.onAudioFocusChangeListener);
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_player_AudioFocusLancet_abandonAudioFocusRequest(audioManager, android_media_AudioFocusRequest$Builder_fork_by_transmit_setOnAudioFocusChangeListener(new AudioFocusRequest.Builder(1), this.onAudioFocusChangeListener).build());
            }
            this.isAudioFocusLoss = z;
        }
    }

    public AudioFocusManager(Context context, Callback callback) {
        this.mContext = context;
        this.mCallback = callback;
        this.onAudioFocusChangeListener = new AudioManager.OnAudioFocusChangeListener(context) { // from class: com.ss.bytertc.engine.AudioFocusManager.1
            public AsyncContext _async_context;
            public AudioManager audioManager;
            public final /* synthetic */ Context val$context;

            @Override // android.media.AudioManager.OnAudioFocusChangeListener
            public void onAudioFocusChange(int i) {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    com_ss_bytertc_engine_AudioFocusManager$1_fork_by_transmit_onAudioFocusChange(i);
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }

            public void com_ss_bytertc_engine_AudioFocusManager$1_fork_by_transmit_onAudioFocusChange(int i) {
                if (i == -2) {
                    AudioFocusManager.this.mCallback.stopSpeakerphone();
                    AudioFocusManager.this.mCallback.stopMicrophone();
                    return;
                }
                if (i == 1) {
                    AudioFocusManager.this.mCallback.higherVolume();
                    AudioFocusManager.this.mCallback.startSpeakerphone();
                    AudioFocusManager.this.mCallback.startMicrophone();
                } else if (i == -1) {
                    AudioFocusManager.this.mCallback.stopSpeakerphone();
                    AudioFocusManager.this.mCallback.stopMicrophone();
                    AudioFocusManager.this.releaseAudioFocus(true);
                } else {
                    if (i != -3) {
                        return;
                    }
                    AudioFocusManager.this.mCallback.lowerVolume();
                }
            }

            {
                this.val$context = context;
                this.audioManager = (AudioManager) context.getSystemService("audio");
            }
        };
        Context context2 = this.mContext;
        if (context2 instanceof Application) {
            ((Application) context2).registerActivityLifecycleCallbacks(this.mActivityLifecycleCallback);
        }
    }
}
