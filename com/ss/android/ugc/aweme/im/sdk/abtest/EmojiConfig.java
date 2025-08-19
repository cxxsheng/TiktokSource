package com.ss.android.ugc.aweme.im.sdk.abtest;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import java.util.HashMap;

/* loaded from: classes29.dex */
public final class EmojiConfig implements Parcelable {
    public static final Parcelable.Creator<EmojiConfig> CREATOR = new C445510HSg(EmojiConfig.class);

    @SerializedName("id")
    public long a;

    @SerializedName("animate_url")
    public UrlModelConfig b;

    @SerializedName("static_url")
    public UrlModelConfig c;

    @SerializedName("animate_type")
    public String d;

    @SerializedName("static_type")
    public String e;

    @SerializedName("width")
    public int f;

    @SerializedName("height")
    public int g;

    @SerializedName("display_name")
    public String h;

    @SerializedName("origin_package_id")
    public long i;

    @SerializedName("sticker_type")
    public int j;

    @SerializedName("version")
    public String k;

    @SerializedName("display_name_lang")
    public HashMap<String, String> l;

    /* renamed from: m, reason: collision with root package name */
    @SerializedName("log_pb")
    public LogPbBean f10647m;

    @SerializedName("light_id")
    public String n;

    @SerializedName("light_url")
    public String o;

    @SerializedName("light_icon")
    public String p;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.a);
        parcel.writeParcelable(this.b, i);
        parcel.writeParcelable(this.c, i);
        parcel.writeString(this.d);
        parcel.writeString(this.e);
        parcel.writeInt(this.f);
        parcel.writeInt(this.g);
        parcel.writeString(this.h);
        parcel.writeLong(this.i);
        parcel.writeInt(this.j);
        parcel.writeString(this.k);
        parcel.writeMap(this.l);
        parcel.writeParcelable(this.f10647m, i);
        parcel.writeString(this.n);
        parcel.writeString(this.o);
        parcel.writeString(this.p);
    }

    public EmojiConfig() {
    }

    public final String LIZ() {
        return this.p;
    }

    public final String LIZIZ() {
        return this.n;
    }

    public final String LIZJ() {
        return this.o;
    }

    public final Emoji LIZLLL() {
        UrlModel urlModel;
        Emoji emoji = new Emoji();
        emoji.setId(this.a);
        UrlModelConfig urlModelConfig = this.b;
        UrlModel urlModel2 = null;
        if (urlModelConfig != null) {
            urlModel = urlModelConfig.toUrlModel();
        } else {
            urlModel = null;
        }
        emoji.setAnimateUrl(urlModel);
        UrlModelConfig urlModelConfig2 = this.c;
        if (urlModelConfig2 != null) {
            urlModel2 = urlModelConfig2.toUrlModel();
        }
        emoji.setStaticUrl(urlModel2);
        emoji.setAnimateType(this.d);
        emoji.setStaticType(this.e);
        emoji.setWidth(this.f);
        emoji.setHeight(this.g);
        emoji.setDisplayName(this.h);
        emoji.setResourcesId(this.i);
        emoji.setStickerType(this.j);
        emoji.setVersion(this.k);
        emoji.setDisplayNameLangs(this.l);
        emoji.setLogPb(this.f10647m);
        return emoji;
    }

    public EmojiConfig(Parcel parcel) {
        this.a = parcel.readLong();
        this.b = (UrlModelConfig) parcel.readParcelable(UrlModelConfig.class.getClassLoader());
        this.c = (UrlModelConfig) parcel.readParcelable(UrlModelConfig.class.getClassLoader());
        this.d = parcel.readString();
        this.e = parcel.readString();
        this.f = parcel.readInt();
        this.g = parcel.readInt();
        this.h = parcel.readString();
        this.i = parcel.readLong();
        this.j = parcel.readInt();
        this.k = parcel.readString();
        this.l = parcel.readHashMap(EmojiConfig.class.getClassLoader());
        this.f10647m = (LogPbBean) parcel.readParcelable(LogPbBean.class.getClassLoader());
        this.n = parcel.readString();
        this.o = parcel.readString();
        this.p = parcel.readString();
    }
}
