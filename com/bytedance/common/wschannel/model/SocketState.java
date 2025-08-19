package com.bytedance.common.wschannel.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.wschannel.event.ChannelType;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class SocketState implements Parcelable {
    public static final Parcelable.Creator<SocketState> CREATOR = new Parcelable.Creator<SocketState>() { // from class: com.bytedance.common.wschannel.model.SocketState.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SocketState[] newArray(int i) {
            return new SocketState[i];
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SocketState createFromParcel(Parcel parcel) {
            return new SocketState(parcel);
        }
    };
    public int channelId;
    public int channelType;
    public int connectionState;
    public int connectionType;
    public String connectionUrl;
    public String error;
    public int errorCode;
    public boolean privateProtocolEnabled;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public SocketState() {
    }

    public int getChannelId() {
        return this.channelId;
    }

    public int getConnectionState() {
        return this.connectionState;
    }

    public int getConnectionType() {
        return this.connectionType;
    }

    public String getConnectionUrl() {
        return this.connectionUrl;
    }

    public int getErrorCode() {
        return this.errorCode;
    }

    public boolean isPrivateProtocolEnabled() {
        return this.privateProtocolEnabled;
    }

    public ChannelType getChannelType() {
        return ChannelType.of(this.channelType);
    }

    public JSONObject toJson() throws JSONException {
        int i;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("channel_id", this.channelId);
            jSONObject.put("type", this.connectionType);
            jSONObject.put("state", this.connectionState);
            jSONObject.put("url", this.connectionUrl);
            jSONObject.put("channel_type", this.channelType);
            jSONObject.put("error", this.error);
            jSONObject.put("error_code", this.errorCode);
            if (this.privateProtocolEnabled) {
                i = 1;
            } else {
                i = 0;
            }
            jSONObject.put("private_protocol_enable", i);
            return jSONObject;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.com.wsc4.mo.SocketState", "tj", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return jSONObject;
        }
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SocketState{connectionType=");
        sb.append(this.connectionType);
        sb.append(", connectionState=");
        sb.append(this.connectionState);
        sb.append(", connectionUrl='");
        sb.append(this.connectionUrl);
        sb.append('\'');
        sb.append(", channelId=");
        sb.append(this.channelId);
        sb.append(", channelType=");
        sb.append(this.channelType);
        sb.append(", error='");
        sb.append(this.error);
        sb.append('\'');
        sb.append(", privateProtocol=");
        sb.append(this.privateProtocolEnabled);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public void setChannelId(int i) {
        this.channelId = i;
    }

    public void setConnectionState(int i) {
        this.connectionState = i;
    }

    public void setConnectionType(int i) {
        this.connectionType = i;
    }

    public void setConnectionUrl(String str) {
        this.connectionUrl = str;
    }

    public void setErrorCode(int i) {
        this.errorCode = i;
    }

    public SocketState(Parcel parcel) {
        boolean z;
        this.connectionType = parcel.readInt();
        this.connectionState = parcel.readInt();
        this.connectionUrl = parcel.readString();
        this.channelId = parcel.readInt();
        this.channelType = parcel.readInt();
        this.error = parcel.readString();
        this.errorCode = parcel.readInt();
        if (parcel.readInt() > 0) {
            z = true;
        } else {
            z = false;
        }
        this.privateProtocolEnabled = z;
    }

    public static SocketState fromJson(JSONObject jSONObject) {
        SocketState socketState = new SocketState();
        socketState.channelId = jSONObject.optInt("channel_id", Integer.MIN_VALUE);
        socketState.connectionType = jSONObject.optInt("type", -1);
        socketState.connectionState = jSONObject.optInt("state", -1);
        socketState.connectionUrl = jSONObject.optString("url", "");
        socketState.channelType = jSONObject.optInt("channel_type");
        socketState.error = jSONObject.optString("error", "");
        socketState.errorCode = jSONObject.optInt("error_code");
        boolean z = false;
        if (jSONObject.optInt("private_protocol_enable", 0) > 0) {
            z = true;
        }
        socketState.privateProtocolEnabled = z;
        return socketState;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.connectionType);
        parcel.writeInt(this.connectionState);
        parcel.writeString(this.connectionUrl);
        parcel.writeInt(this.channelId);
        parcel.writeInt(this.channelType);
        parcel.writeString(this.error);
        parcel.writeInt(this.errorCode);
        parcel.writeInt(this.privateProtocolEnabled ? 1 : 0);
    }
}
