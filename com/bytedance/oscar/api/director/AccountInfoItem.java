package com.bytedance.oscar.api.director;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes14.dex */
public final class AccountInfoItem {

    @SerializedName("_id")
    public String id = "";
    public String phone = "";
    public String code = "";
    public String password = "";
    public String name = "";
    public String owner = "";
    public String uid = "";
    public String createdAt = "";

    public final String getCode() {
        return this.code;
    }

    public final String getCreatedAt() {
        return this.createdAt;
    }

    public final String getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final String getOwner() {
        return this.owner;
    }

    public final String getPassword() {
        return this.password;
    }

    public final String getPhone() {
        return this.phone;
    }

    public final String getUid() {
        return this.uid;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AccountInfoItem(id='");
        sb.append(this.id);
        sb.append("', phone='");
        sb.append(this.phone);
        sb.append("', code='");
        sb.append(this.code);
        sb.append("', password='");
        sb.append(this.password);
        sb.append("', name='");
        sb.append(this.name);
        sb.append("', owner='");
        sb.append(this.owner);
        sb.append("', uid='");
        sb.append(this.uid);
        sb.append("', createdAt='");
        sb.append(this.createdAt);
        sb.append("')");
        return StringBuilderCache.release(sb);
    }

    public final void setCode(String str) {
        this.code = str;
    }

    public final void setCreatedAt(String str) {
        this.createdAt = str;
    }

    public final void setId(String str) {
        this.id = str;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public final void setOwner(String str) {
        this.owner = str;
    }

    public final void setPassword(String str) {
        this.password = str;
    }

    public final void setPhone(String str) {
        this.phone = str;
    }

    public final void setUid(String str) {
        this.uid = str;
    }
}
