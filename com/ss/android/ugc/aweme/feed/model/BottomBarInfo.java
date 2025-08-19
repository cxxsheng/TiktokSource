package com.ss.android.ugc.aweme.feed.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.utils.StringJsonAdapterFactory;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.HashMap;

/* loaded from: classes28.dex */
public class BottomBarInfo implements Serializable, Parcelable {
    public static final Parcelable.Creator<BottomBarInfo> CREATOR = new C445510HSg(BottomBarInfo.class);

    @SerializedName("business_type")
    public int businessType;

    @SerializedName("bar_container")
    public BottomBarContainer container;

    @SerializedName("desc")
    public String desc;

    @SerializedName("separator_dot")
    public BottomBarSeparator dotSeparator;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public String extra;

    @SerializedName("head_icon")
    public BottomBarIcon headIcon;

    @SerializedName("id")
    public String id;

    @SerializedName("main_content")
    public BottomBarContent mainContent;

    @SerializedName("name")
    public String name;

    @SerializedName("priority")
    public int priority;

    @SerializedName("schema")
    public String schema;

    @SerializedName("schema_type")
    public int schemaType;

    @SerializedName("show_strategy")
    public BottomBarShowStrategy showStrategy;

    @SerializedName("sub_content")
    public BottomBarContent subContent;

    @SerializedName("tail_icon")
    public BottomBarIcon tailIcon;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public BottomBarTitle title;

    @SerializedName("tracer_info")
    @JsonAdapter(StringJsonAdapterFactory.class)
    public HashMap<String, String> tracerInfo;

    @SerializedName("view_type")
    public int viewType;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.id);
        parcel.writeString(this.name);
        parcel.writeInt(this.viewType);
        parcel.writeString(this.desc);
        parcel.writeInt(this.priority);
        parcel.writeInt(this.businessType);
        parcel.writeString(this.schema);
        parcel.writeInt(this.schemaType);
        parcel.writeParcelable(this.showStrategy, i);
        parcel.writeParcelable(this.headIcon, i);
        parcel.writeParcelable(this.title, i);
        parcel.writeParcelable(this.dotSeparator, i);
        parcel.writeParcelable(this.mainContent, i);
        parcel.writeParcelable(this.subContent, i);
        parcel.writeParcelable(this.tailIcon, i);
        parcel.writeParcelable(this.container, i);
        parcel.writeString(this.extra);
        parcel.writeMap(this.tracerInfo);
    }

    public BottomBarInfo() {
        this.businessType = 1;
    }

    public BottomBarInfo(Parcel parcel) {
        this.businessType = 1;
        this.id = parcel.readString();
        this.name = parcel.readString();
        this.viewType = parcel.readInt();
        this.desc = parcel.readString();
        this.priority = parcel.readInt();
        this.businessType = parcel.readInt();
        this.schema = parcel.readString();
        this.schemaType = parcel.readInt();
        this.showStrategy = (BottomBarShowStrategy) parcel.readParcelable(BottomBarShowStrategy.class.getClassLoader());
        this.headIcon = (BottomBarIcon) parcel.readParcelable(BottomBarIcon.class.getClassLoader());
        this.title = (BottomBarTitle) parcel.readParcelable(BottomBarTitle.class.getClassLoader());
        this.dotSeparator = (BottomBarSeparator) parcel.readParcelable(BottomBarSeparator.class.getClassLoader());
        this.mainContent = (BottomBarContent) parcel.readParcelable(BottomBarContent.class.getClassLoader());
        this.subContent = (BottomBarContent) parcel.readParcelable(BottomBarContent.class.getClassLoader());
        this.tailIcon = (BottomBarIcon) parcel.readParcelable(BottomBarIcon.class.getClassLoader());
        this.container = (BottomBarContainer) parcel.readParcelable(BottomBarContainer.class.getClassLoader());
        this.extra = parcel.readString();
        this.tracerInfo = parcel.readHashMap(BottomBarInfo.class.getClassLoader());
    }
}
