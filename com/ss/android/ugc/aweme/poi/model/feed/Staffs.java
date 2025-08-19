package com.ss.android.ugc.aweme.poi.model.feed;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class Staffs implements Serializable {

    @SerializedName("id")
    public final String id;

    @SerializedName("name")
    public final String name;

    @SerializedName("redirect_url")
    public final String redirect_url;

    @SerializedName("role")
    public final String role;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;

    public final Staffs copy(String str, String str2, String str3, String str4, String str5) {
        return new Staffs(str, str2, str3, str4, str5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Staffs)) {
            return false;
        }
        Staffs staffs = (Staffs) obj;
        return Intrinsics.areEqual(this.id, staffs.id) && Intrinsics.areEqual(this.name, staffs.name) && Intrinsics.areEqual(this.role, staffs.role) && Intrinsics.areEqual(this.title, staffs.title) && Intrinsics.areEqual(this.redirect_url, staffs.redirect_url);
    }

    public int hashCode() {
        String str = this.id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.name;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.role;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.title;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.redirect_url;
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Staffs(id=");
        sb.append(this.id);
        sb.append(", name=");
        sb.append(this.name);
        sb.append(", role=");
        sb.append(this.role);
        sb.append(", title=");
        sb.append(this.title);
        sb.append(", redirect_url=");
        sb.append(this.redirect_url);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final String getRedirect_url() {
        return this.redirect_url;
    }

    public final String getRole() {
        return this.role;
    }

    public final String getTitle() {
        return this.title;
    }

    public Staffs() {
        this(null, null, null, null, null);
    }

    public Staffs(String str, String str2, String str3, String str4, String str5) {
        this.id = str;
        this.name = str2;
        this.role = str3;
        this.title = str4;
        this.redirect_url = str5;
    }
}
