package com.bytedance.common.wschannel.event;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class MessageAckEvent {
    public final int mChannelId;
    public JSONObject mLogInfo;
    public final int mMethodId;
    public final int mServiceId;
    public MessageState mState = MessageState.Default;
    public final String mUniqueId;

    public enum MessageState {
        Default(0),
        TimeOut(1),
        Failed(2),
        Success(3);

        public final int mState;

        public int getTypeValue() {
            return this.mState;
        }

        public static MessageState valueOf(int i) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        return Default;
                    }
                    return Success;
                }
                return Failed;
            }
            return TimeOut;
        }

        MessageState(int i) {
            this.mState = i;
        }
    }

    public int getChannelId() {
        return this.mChannelId;
    }

    public JSONObject getLogInfo() {
        return this.mLogInfo;
    }

    public int getMethodId() {
        return this.mMethodId;
    }

    public int getServiceId() {
        return this.mServiceId;
    }

    public MessageState getState() {
        return this.mState;
    }

    public String getUniqueId() {
        return this.mUniqueId;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UniqueId:");
        sb.append(this.mUniqueId);
        sb.append(", ChannelId:");
        sb.append(this.mChannelId);
        sb.append(", methodId:");
        sb.append(this.mMethodId);
        sb.append(", state:");
        sb.append(this.mState);
        sb.append(", logInfo:");
        sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(this.mLogInfo));
        return StringBuilderCache.release(sb);
    }

    public void setState(MessageState messageState) {
        this.mState = messageState;
    }

    public MessageAckEvent(String str, int i, int i2, int i3, String str2) {
        this.mUniqueId = str;
        this.mChannelId = i;
        this.mServiceId = i2;
        this.mMethodId = i3;
        try {
            this.mLogInfo = new JSONObject(str2);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.com.wsc4.ev.MessageAckEvent", "<i", "org/json/JSONException", ProfileManager.VERSION);
        }
    }
}
