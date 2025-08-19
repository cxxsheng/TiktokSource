package com.ss.android.ugc.aweme.miniluna.idl.base;

import X.C1760070vnG;
import X.InterfaceC1760130vnM;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.miniluna.idl.base.UrlInfo;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class UrlInfo implements Parcelable {
    public static final C1760070vnG CREATOR = new Parcelable.Creator<UrlInfo>() { // from class: X.0vnG
        @Override // android.os.Parcelable.Creator
        public final UrlInfo[] newArray(int i) {
            return new UrlInfo[i];
        }

        @Override // android.os.Parcelable.Creator
        public final UrlInfo createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new UrlInfo(parcel);
        }
    };

    @SerializedName("need_complete_url")
    public Boolean needCompleteUrl;

    @SerializedName("template")
    public String template;

    @SerializedName("template_prefix")
    public String templatePrefix;

    @SerializedName("uri")
    public String uri;

    @SerializedName("urls")
    public ArrayList<String> urls;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final Boolean getNeedCompleteUrl() {
        return this.needCompleteUrl;
    }

    public final String getTemplate() {
        return this.template;
    }

    public final String getTemplatePrefix() {
        return this.templatePrefix;
    }

    public final String getUri() {
        return this.uri;
    }

    public final ArrayList<String> getUrls() {
        return this.urls;
    }

    public String toString() {
        return this.uri;
    }

    public UrlInfo() {
        this.urls = new ArrayList<>();
        this.uri = "";
        this.needCompleteUrl = Boolean.FALSE;
    }

    public final String getValidUrl() {
        Iterator<String> it = this.urls.iterator();
        while (it.hasNext()) {
            String next = it.next();
            if (next.length() > 0) {
                return next;
            }
        }
        return "";
    }

    public final boolean isValidUrl() {
        if (!this.urls.isEmpty()) {
            if (Intrinsics.areEqual(this.needCompleteUrl, Boolean.TRUE) || this.uri.length() > 0) {
                return true;
            }
            return false;
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = this.uri.hashCode();
        int size = this.urls.size() - 1;
        for (int i = 0; i < size; i++) {
            iHashCode &= this.urls.get(i).hashCode();
        }
        return iHashCode;
    }

    public final void setNeedCompleteUrl(Boolean bool) {
        this.needCompleteUrl = bool;
    }

    public final void setTemplate(String str) {
        this.template = str;
    }

    public final void setTemplatePrefix(String str) {
        this.templatePrefix = str;
    }

    public final void setUri(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.uri = str;
    }

    public final void setUrls(ArrayList<String> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
        this.urls = arrayList;
    }

    public final String getFormatUri(InterfaceC1760130vnM format) {
        Intrinsics.checkNotNullParameter(format, "format");
        return format.LIZ(this);
    }

    public boolean equals(Object obj) {
        if (obj instanceof UrlInfo) {
            return Intrinsics.areEqual(this.uri, ((UrlInfo) obj).uri);
        }
        return false;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public UrlInfo(Parcel parcel) {
        this();
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        String string = parcel.readString();
        this.uri = string == null ? "" : string;
        parcel.readStringList(this.urls);
        this.templatePrefix = parcel.readString();
        this.template = parcel.readString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeString(this.uri);
        parcel.writeStringList(this.urls);
        parcel.writeString(this.templatePrefix);
        parcel.writeString(this.template);
    }
}
