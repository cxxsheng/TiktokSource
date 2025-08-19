package com.ss.android.ugc.aweme.search.caption;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.GsonBuilder;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class ToastMsg implements Serializable, Parcelable {
    public static final Parcelable.Creator<ToastMsg> CREATOR = new C445510HSg(ToastMsg.class);

    @SerializedName("expiration")
    public final int expiration;

    @SerializedName("filter_disable_guess")
    public final boolean filterDisableGuess;

    @SerializedName("limit_times")
    public final int limitTimes;

    @SerializedName("log_pb")
    public final String logPb;

    @SerializedName("search_keyword")
    public final String searchKeyword;

    @SerializedName("show_seconds")
    public final int showSeconds;

    @SerializedName("show_style")
    public final int showStyle;

    @SerializedName("style_4_index")
    public final int style4index;

    @SerializedName("text")
    public final String text;

    @SerializedName("toast_source")
    public final String toastSource;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.text);
        parcel.writeString(this.searchKeyword);
        parcel.writeInt(this.expiration);
        parcel.writeInt(this.showStyle);
        parcel.writeInt(this.limitTimes);
        parcel.writeInt(this.showSeconds);
        parcel.writeInt(this.style4index);
        parcel.writeByte(this.filterDisableGuess ? (byte) 1 : (byte) 0);
        parcel.writeString(this.toastSource);
        parcel.writeString(this.logPb);
    }

    public final int getExpiration() {
        return this.expiration;
    }

    public final boolean getFilterDisableGuess() {
        return this.filterDisableGuess;
    }

    public final int getLimitTimes() {
        return this.limitTimes;
    }

    public final String getLogPb() {
        return this.logPb;
    }

    public final String getSearchKeyword() {
        return this.searchKeyword;
    }

    public final int getShowSeconds() {
        return this.showSeconds;
    }

    public final int getShowStyle() {
        return this.showStyle;
    }

    public final int getStyle4index() {
        return this.style4index;
    }

    public final String getText() {
        return this.text;
    }

    public final String getToastSource() {
        return this.toastSource;
    }

    public ToastMsg() {
        this.text = "";
        this.searchKeyword = "";
        this.showStyle = 3;
        this.filterDisableGuess = true;
        this.toastSource = "";
        this.logPb = "";
    }

    public String toString() {
        String json = GsonProtectorUtils.toJson(new GsonBuilder().create(), this);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        return json;
    }

    public ToastMsg(Parcel parcel) {
        this.text = "";
        this.searchKeyword = "";
        this.showStyle = 3;
        this.filterDisableGuess = true;
        this.toastSource = "";
        this.logPb = "";
        this.text = parcel.readString();
        this.searchKeyword = parcel.readString();
        this.expiration = parcel.readInt();
        this.showStyle = parcel.readInt();
        this.limitTimes = parcel.readInt();
        this.showSeconds = parcel.readInt();
        this.style4index = parcel.readInt();
        this.filterDisableGuess = parcel.readByte() != 0;
        this.toastSource = parcel.readString();
        this.logPb = parcel.readString();
    }
}
