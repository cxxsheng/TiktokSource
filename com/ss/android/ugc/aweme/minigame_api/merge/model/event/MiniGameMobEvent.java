package com.ss.android.ugc.aweme.minigame_api.merge.model.event;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.Serializable;
import org.json.JSONObject;

/* loaded from: classes28.dex */
public class MiniGameMobEvent implements Serializable {
    public String eventName;
    public String eventType;
    public String extra;
    public String launchFrom;
    public Serializable params;

    public String getEventName() {
        return this.eventName;
    }

    public String getEventType() {
        return this.eventType;
    }

    public String getLaunchFrom() {
        return this.launchFrom;
    }

    public <T> T getParams() {
        return (T) this.params;
    }

    public static class Builder {
        public String eventName;
        public String eventType;
        public String extra;
        public String launchFrom;
        public Serializable params;

        public static Builder builder() {
            return new Builder();
        }

        public MiniGameMobEvent build() {
            MiniGameMobEvent miniGameMobEvent = new MiniGameMobEvent();
            miniGameMobEvent.launchFrom = this.launchFrom;
            miniGameMobEvent.eventName = this.eventName;
            miniGameMobEvent.extra = this.extra;
            miniGameMobEvent.params = this.params;
            miniGameMobEvent.eventType = this.eventType;
            return miniGameMobEvent;
        }

        public Builder setEventName(String str) {
            this.eventName = str;
            return this;
        }

        public Builder setEventType(String str) {
            this.eventType = str;
            return this;
        }

        public Builder setExtra(String str) {
            this.extra = str;
            return this;
        }

        public Builder setLaunchFrom(String str) {
            this.launchFrom = str;
            return this;
        }

        public Builder setParams(Serializable serializable) {
            this.params = serializable;
            return this;
        }
    }

    public MiniGameMobEvent() {
        MiniGameMobEventManager.inst();
    }

    public JSONObject getExtra() {
        try {
            return new JSONObject(this.extra);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min14.me.mo.ev.min80", "gex", "java/lang/Exception", ProfileManager.VERSION);
            return new JSONObject();
        }
    }
}
