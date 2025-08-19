package com.tt.miniapp.audio.audiocontext;

import android.media.AudioManager;
import android.text.TextUtils;
import android.util.SparseArray;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import com.tt.miniapp.audio.module.AudioStateModule;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes30.dex */
public abstract class AudioManager {
    public static boolean isAppInBackground;
    public static boolean isAudioFocusChangePause;
    public final BdpAppContext mAppContext;
    public SparseArray<AudioStateModule> playingAudioId = new SparseArray<>();
    public String type;

    public static class BaseMedia {
        public int audioId;
        public boolean autoPlay;
        public int buffer;
        public boolean isBgAudio;
        public boolean isPlayToSeek;
        public boolean isPreparing;
        public boolean loop;
        public AudioManager.OnAudioFocusChangeListener mAudioFocusChangeListener;
        public boolean obeyMuteSwitch;
        public String src;
        public boolean startByUser;
        public volatile int state;
        public float volume;
        public String xToutiaoToken;
        public String xToutiaoVideoModel;
    }

    public interface BgSendMsgStateListener {
        void onSendMsgState(int i, String str, Map<String, Object> map);
    }

    public interface TaskListener {
        void onFail(int i, String str, Throwable th);

        void onSuccess();
    }

    public abstract AudioState getAudioState(int i, TaskListener taskListener);

    public String getTAG() {
        return "tma_AudioManager";
    }

    public abstract void onEnterBackground();

    public abstract void onEnterForeground();

    public abstract void pause(int i, TaskListener taskListener);

    public abstract void play(int i, TaskListener taskListener);

    public abstract void releaseAllPlayers();

    public abstract void releaseAudio(int i, TaskListener taskListener);

    public abstract void seek(int i, int i2, TaskListener taskListener);

    public void sendMsgState(int i, String str, Map<String, Object> map) {
    }

    public abstract void setAudioState(AudioStateModule audioStateModule, TaskListener taskListener);

    public abstract void stop(int i, TaskListener taskListener);

    public static class AudioState {
        public boolean autoplay;
        public long buffered;
        public long currentTime;
        public long duration;
        public boolean loop;
        public double numOfChannels;
        public boolean obeyMuteSwitch;
        public boolean paused;
        public double playbackRate;
        public double sampleBit;
        public double sampleRate;
        public String src;
        public long startTime;
        public float volume;
        public String xToutiaoToken;
        public String xToutiaoVideoModel;

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("AudioState{src='");
            sb.append(this.src);
            sb.append('\'');
            sb.append(", xToutiaoToken='");
            sb.append(this.xToutiaoToken);
            sb.append('\'');
            sb.append(", xToutiaoVideoModel='");
            sb.append(this.xToutiaoVideoModel);
            sb.append('\'');
            sb.append(", startTime=");
            sb.append(this.startTime);
            sb.append(", paused=");
            sb.append(this.paused);
            sb.append(", currentTime=");
            sb.append(this.currentTime);
            sb.append(", duration=");
            sb.append(this.duration);
            sb.append(", obeyMuteSwitch=");
            sb.append(this.obeyMuteSwitch);
            sb.append(", buffered=");
            sb.append(this.buffered);
            sb.append(", autoplay=");
            sb.append(this.autoplay);
            sb.append(", loop=");
            sb.append(this.loop);
            sb.append(", volume=");
            sb.append(this.volume);
            sb.append('}');
            return StringBuilderCache.release(sb);
        }
    }

    public AudioManager(BdpAppContext bdpAppContext) {
        this.mAppContext = bdpAppContext;
    }

    public void sendMsgState(int i, String str) {
        sendMsgState(i, str, null);
    }

    public void sendErrorMsg(int i, int i2, int i3, String str, String str2) {
        BdpLogger.e(getTAG(), "audioId:", Integer.valueOf(i), "errCode:", Integer.valueOf(i3), "errMsg:", str2);
        HashMap map = new HashMap();
        map.put("errNo", Integer.valueOf(i2));
        map.put("errorCode", Integer.valueOf(i3));
        map.put("errorType", str);
        if (TextUtils.isEmpty(str2)) {
            str2 = "";
        }
        map.put(BgAudioManagerClient.API_CALLBACK_ERRMSG, str2);
        sendMsgState(i, "error", map);
    }
}
