package com.ss.ugc.effectplatform.model.net;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class StickerUploadAuthKeyModel implements Serializable {
    public String access_key;
    public String current_time;
    public String expired_time;
    public String secret_key;
    public String session_token;
    public String space_name;
    public String upload_domain;

    public final StickerUploadAuthKeyModel copy(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        return new StickerUploadAuthKeyModel(str, str2, str3, str4, str5, str6, str7);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StickerUploadAuthKeyModel)) {
            return false;
        }
        StickerUploadAuthKeyModel stickerUploadAuthKeyModel = (StickerUploadAuthKeyModel) obj;
        return Intrinsics.areEqual(this.session_token, stickerUploadAuthKeyModel.session_token) && Intrinsics.areEqual(this.access_key, stickerUploadAuthKeyModel.access_key) && Intrinsics.areEqual(this.secret_key, stickerUploadAuthKeyModel.secret_key) && Intrinsics.areEqual(this.expired_time, stickerUploadAuthKeyModel.expired_time) && Intrinsics.areEqual(this.current_time, stickerUploadAuthKeyModel.current_time) && Intrinsics.areEqual(this.space_name, stickerUploadAuthKeyModel.space_name) && Intrinsics.areEqual(this.upload_domain, stickerUploadAuthKeyModel.upload_domain);
    }

    public int hashCode() {
        String str = this.session_token;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.access_key;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.secret_key;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.expired_time;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.current_time;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.space_name;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.upload_domain;
        return iHashCode6 + (str7 != null ? str7.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StickerUploadAuthKeyModel(session_token=");
        sb.append((Object) this.session_token);
        sb.append(", access_key=");
        sb.append((Object) this.access_key);
        sb.append(", secret_key=");
        sb.append((Object) this.secret_key);
        sb.append(", expired_time=");
        sb.append((Object) this.expired_time);
        sb.append(", current_time=");
        sb.append((Object) this.current_time);
        sb.append(", space_name=");
        sb.append((Object) this.space_name);
        sb.append(", upload_domain=");
        sb.append((Object) this.upload_domain);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getAccess_key() {
        return this.access_key;
    }

    public final String getCurrent_time() {
        return this.current_time;
    }

    public final String getExpired_time() {
        return this.expired_time;
    }

    public final String getSecret_key() {
        return this.secret_key;
    }

    public final String getSession_token() {
        return this.session_token;
    }

    public final String getSpace_name() {
        return this.space_name;
    }

    public final String getUpload_domain() {
        return this.upload_domain;
    }

    public StickerUploadAuthKeyModel() {
        this(null, null, null, null, null, null, null);
    }

    public final void setAccess_key(String str) {
        this.access_key = str;
    }

    public final void setCurrent_time(String str) {
        this.current_time = str;
    }

    public final void setExpired_time(String str) {
        this.expired_time = str;
    }

    public final void setSecret_key(String str) {
        this.secret_key = str;
    }

    public final void setSession_token(String str) {
        this.session_token = str;
    }

    public final void setSpace_name(String str) {
        this.space_name = str;
    }

    public final void setUpload_domain(String str) {
        this.upload_domain = str;
    }

    public StickerUploadAuthKeyModel(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        this.session_token = str;
        this.access_key = str2;
        this.secret_key = str3;
        this.expired_time = str4;
        this.current_time = str5;
        this.space_name = str6;
        this.upload_domain = str7;
    }
}
