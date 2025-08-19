package com.ss.android.ugc.aweme.im.sdk.group.model;

import X.C445510HSg;
import X.C553510LgY;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.service.model.PhotoParam;
import java.io.Serializable;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class ChatThemeBg implements Serializable, Parcelable {
    public static final Parcelable.Creator<ChatThemeBg> CREATOR = new C445510HSg(ChatThemeBg.class);
    public static final C553510LgY Companion = new Object() { // from class: X.0LgY
    };
    public static final ChatThemeBg DEFAULT = new ChatThemeBg("local", "", "", "");

    @SerializedName("md5")
    public final String md5;

    @SerializedName("oid")
    public final String oid;
    public PhotoParam originParam;

    @SerializedName("skey")
    public final String skey;
    public int type;

    @SerializedName("url")
    public String url;
    public UrlModel urlModel;

    public final ChatThemeBg copy(String str, String str2, String str3, String str4) {
        return new ChatThemeBg(str, str2, str3, str4);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ChatThemeBg)) {
            return false;
        }
        ChatThemeBg chatThemeBg = (ChatThemeBg) obj;
        return Intrinsics.areEqual(this.oid, chatThemeBg.oid) && Intrinsics.areEqual(this.skey, chatThemeBg.skey) && Intrinsics.areEqual(this.md5, chatThemeBg.md5) && Intrinsics.areEqual(this.url, chatThemeBg.url);
    }

    public int hashCode() {
        String str = this.oid;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.skey;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.md5;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.url;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ChatThemeBg(oid=");
        sb.append(this.oid);
        sb.append(", skey=");
        sb.append(this.skey);
        sb.append(", md5=");
        sb.append(this.md5);
        sb.append(", url=");
        sb.append(this.url);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.oid);
        parcel.writeString(this.skey);
        parcel.writeString(this.md5);
        parcel.writeString(this.url);
        parcel.writeParcelable(this.urlModel, i);
        parcel.writeInt(this.type);
        parcel.writeParcelable(this.originParam, i);
    }

    public final String getMd5() {
        return this.md5;
    }

    public final String getOid() {
        return this.oid;
    }

    public final PhotoParam getOriginParam() {
        return this.originParam;
    }

    public final String getSkey() {
        return this.skey;
    }

    public final int getType() {
        return this.type;
    }

    public final String getUrl() {
        return this.url;
    }

    public final UrlModel getUrlModel() {
        return this.urlModel;
    }

    public ChatThemeBg() {
        this(null, null, null, null);
    }

    public final boolean isDefaultBg() {
        if (Intrinsics.areEqual(this.oid, "local")) {
            return true;
        }
        String str = this.url;
        if (str == null || str.length() == 0) {
            String str2 = this.skey;
            if ((str2 == null || str2.length() == 0) && this.originParam == null) {
                String str3 = this.oid;
                if (str3 == null || str3.length() == 0) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public final void setOriginParam(PhotoParam photoParam) {
        this.originParam = photoParam;
    }

    public final void setType(int i) {
        this.type = i;
    }

    public final void setUrl(String str) {
        this.url = str;
    }

    public final void setUrlModel(UrlModel urlModel) {
        String str;
        List<String> urlList;
        if (urlModel != null && (urlList = urlModel.getUrlList()) != null) {
            str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList);
        } else {
            str = null;
        }
        this.url = str;
        this.urlModel = urlModel;
    }

    public ChatThemeBg(Parcel parcel) {
        this(null, null, null, null);
        this.oid = parcel.readString();
        this.skey = parcel.readString();
        this.md5 = parcel.readString();
        this.url = parcel.readString();
        this.urlModel = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.type = parcel.readInt();
        this.originParam = (PhotoParam) parcel.readParcelable(PhotoParam.class.getClassLoader());
    }

    public ChatThemeBg(String str, String str2, String str3, String str4) {
        this.oid = str;
        this.skey = str2;
        this.md5 = str3;
        this.url = str4;
    }
}
