package com.ss.android.ugc.playerkit.simapicommon.model;

import android.text.TextUtils;
import com.coremedia.iso.boxes.AuthorBox;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes36.dex */
public class SimPlayTokenAuth implements Serializable {

    @SerializedName(AuthorBox.TYPE)
    public String auth;
    public int hostIndex;

    @SerializedName("hosts")
    public List<String> hosts;
    public Object origin;

    @SerializedName("token")
    public String token;

    @SerializedName("version")
    public Integer version;

    @SerializedName("vid")
    public String vid;

    public void resetHostIndex() {
        this.hostIndex = 0;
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

    public boolean isValid() {
        if (TextUtils.isEmpty(this.vid) && TextUtils.isEmpty(this.auth) && TextUtils.isEmpty(this.token)) {
            List<String> list = this.hosts;
            if (list == null || list.size() == 0) {
                return false;
            }
            return true;
        }
        return true;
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

    public void setToken(String str) {
        this.token = str;
    }

    public void setVid(String str) {
        this.vid = str;
    }

    public void setVersion(int i) {
        this.version = Integer.valueOf(i);
    }
}
