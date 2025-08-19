package com.tt.miniapp.component.nativeview;

import com.bytedance.bdp.appbase.service.protocol.media.entity.BDPAudioFocusRequest;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes30.dex */
public class AudioStatus {
    public AudioType audioType;
    public Boolean backgroundAble;
    public String componentId;
    public String componentName;
    public Boolean forBackGround;
    public Boolean pagePauseAble;
    public BDPAudioFocusRequest.ShareMode shareMode = BDPAudioFocusRequest.ShareMode.DEFAULT;
    public String source;
    public AudioStatusState state;

    public enum AudioStatusState {
        PLAYING,
        PAUSE
    }

    public int hashCode() {
        return this.componentId.hashCode();
    }

    public AudioStatus() {
        Boolean bool = Boolean.FALSE;
        this.backgroundAble = bool;
        this.pagePauseAble = bool;
        this.forBackGround = bool;
    }

    public boolean isLive() {
        if (this.state == AudioStatusState.PLAYING) {
            return true;
        }
        return false;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioStatus{audioType=");
        sb.append(this.audioType);
        sb.append('\'');
        sb.append(", componentId='");
        sb.append(this.componentId);
        sb.append('\'');
        sb.append(", componentName='");
        sb.append(this.componentName);
        sb.append('\'');
        sb.append(", state=");
        sb.append(this.state);
        sb.append('\'');
        sb.append(", shareMode=");
        sb.append(this.shareMode);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public enum AudioType {
        AD("ad"),
        COMPONENT("component"),
        BACKGROUND_AUDIO("backgroundAudio"),
        INNER_AUDIO("innerAudio");

        public final String value;

        public static AudioType getType(String str) {
            for (AudioType audioType : values()) {
                if (audioType.value.equals(str)) {
                    return audioType;
                }
            }
            return null;
        }

        AudioType(String str) {
            this.value = str;
        }
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof AudioStatus)) {
            return false;
        }
        return this.componentId.equals(((AudioStatus) obj).componentId);
    }

    public enum AudioPauseReason {
        BACKGROUND("background"),
        PAGEPAUSE("pagePause"),
        AUDIOCROSS("audioCross");

        public final String value;

        AudioPauseReason(String str) {
            this.value = str;
        }
    }
}
