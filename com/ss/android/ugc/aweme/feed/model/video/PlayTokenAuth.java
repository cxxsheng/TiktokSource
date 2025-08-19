package com.ss.android.ugc.aweme.feed.model.video;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.coremedia.iso.boxes.AuthorBox;
import com.google.gson.annotations.SerializedName;
import com.squareup.wire.ProtoAdapter;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes36.dex */
public class PlayTokenAuth implements Serializable, Parcelable {

    @SerializedName(AuthorBox.TYPE)
    public String auth;
    public int hostIndex;

    @SerializedName("hosts")
    public List<String> hosts;

    @SerializedName("play_auth_token")
    public String playAuthToken;

    @SerializedName("token")
    public String token;

    @SerializedName("tv_token")
    public String tvToken;

    @SerializedName("version")
    public Integer version;

    @SerializedName("vid")
    public String vid;
    public static final Parcelable.Creator<PlayTokenAuth> CREATOR = new C445510HSg(PlayTokenAuth.class);
    public static final ProtoAdapter<PlayTokenAuth> ADAPTER = new ProtobufPlayTokenAuthStructV2Adapter();

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public void resetHostIndex() {
        this.hostIndex = 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.vid);
        parcel.writeString(this.auth);
        parcel.writeString(this.token);
        parcel.writeString(this.playAuthToken);
        parcel.writeStringList(this.hosts);
        if (this.version == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.version.intValue());
        }
        parcel.writeInt(this.hostIndex);
        parcel.writeString(this.tvToken);
    }

    public PlayTokenAuth() {
    }

    public String getAuth() {
        return this.auth;
    }

    public int getHostIndex() {
        return this.hostIndex;
    }

    public List<String> getHosts() {
        return this.hosts;
    }

    public String getPlayAuthToken() {
        return this.playAuthToken;
    }

    public String getToken() {
        return this.token;
    }

    public String getVid() {
        return this.vid;
    }

    public int getVersion() {
        Integer num = this.version;
        if (num == null) {
            return 1;
        }
        return num.intValue();
    }

    public String tryGetHost() {
        List<String> list = this.hosts;
        if (list != null && this.hostIndex < list.size()) {
            return this.hosts.get(this.hostIndex);
        }
        return null;
    }

    public boolean tryUseNextHost() {
        List<String> list = this.hosts;
        if (list != null && this.hostIndex < list.size() - 1) {
            this.hostIndex++;
            return true;
        }
        return false;
    }

    public void setAuth(String str) {
        this.auth = str;
    }

    public void setHostIndex(int i) {
        this.hostIndex = i;
    }

    public void setHosts(List<String> list) {
        this.hosts = list;
    }

    public void setPlayAuthToken(String str) {
        this.playAuthToken = str;
    }

    public void setToken(String str) {
        this.token = str;
    }

    public void setVid(String str) {
        this.vid = str;
    }

    public void setVersion(int i) {
        this.version = Integer.valueOf(i);
    }

    public PlayTokenAuth(Parcel parcel) {
        Integer numValueOf;
        this.vid = parcel.readString();
        this.auth = parcel.readString();
        this.token = parcel.readString();
        this.playAuthToken = parcel.readString();
        this.hosts = parcel.createStringArrayList();
        if (parcel.readByte() == 0) {
            numValueOf = null;
        } else {
            numValueOf = Integer.valueOf(parcel.readInt());
        }
        this.version = numValueOf;
        this.hostIndex = parcel.readInt();
        this.tvToken = parcel.readString();
    }
}
