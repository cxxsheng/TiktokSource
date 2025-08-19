package com.ss.android.ugc.aweme.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes18.dex */
public class FollowGroup implements Serializable {

    @SerializedName("action_type")
    public int actionType;

    @SerializedName("desc")
    public String desc;
    public int extendGroupType;

    @SerializedName("id")
    public long id;

    @SerializedName("name")
    public String name;
    public String type;

    public int getActionType() {
        return this.actionType;
    }

    public String getDesc() {
        return this.desc;
    }

    public long getId() {
        return this.id;
    }

    public String getName() {
        return this.name;
    }

    public String getType() {
        return this.type;
    }

    public int hashCode() {
        return Objects.hash(Long.valueOf(this.id), Integer.valueOf(this.actionType));
    }

    public void setActionType(int i) {
        this.actionType = i;
    }

    public void setDesc(String str) {
        this.desc = str;
    }

    public void setId(long j) {
        this.id = j;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setType(String str) {
        this.type = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FollowGroup)) {
            return false;
        }
        FollowGroup followGroup = (FollowGroup) obj;
        if (this.id == followGroup.id && this.actionType == followGroup.actionType) {
            return true;
        }
        return false;
    }
}
