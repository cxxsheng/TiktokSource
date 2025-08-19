package com.ss.android.ugc.aweme.discover.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.squareup.wire.ProtoAdapter;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;

/* loaded from: classes22.dex */
public class HotWordGuideInfoStruct implements Serializable, Parcelable {

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public String content;
    public HotSearchItem targetItem;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    @SerializedName("url")
    public UrlModel url;
    public static final Parcelable.Creator<HotWordGuideInfoStruct> CREATOR = new C445510HSg(HotWordGuideInfoStruct.class);
    public static final ProtoAdapter<HotWordGuideInfoStruct> ADAPTER = new ProtobufHotWordGuideInfoStructV2Adapter();

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.title);
        parcel.writeString(this.content);
        parcel.writeParcelable(this.url, i);
        parcel.writeParcelable(this.targetItem, i);
    }

    public HotWordGuideInfoStruct() {
    }

    public String getContent() {
        return this.content;
    }

    public HotSearchItem getTargetItem() {
        return this.targetItem;
    }

    public String getTitle() {
        return this.title;
    }

    public UrlModel getUrl() {
        return this.url;
    }

    public void setContent(String str) {
        this.content = str;
    }

    public void setTargetItem(HotSearchItem hotSearchItem) {
        this.targetItem = hotSearchItem;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public void setUrl(UrlModel urlModel) {
        this.url = urlModel;
    }

    public HotWordGuideInfoStruct(Parcel parcel) {
        this.title = parcel.readString();
        this.content = parcel.readString();
        this.url = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.targetItem = (HotSearchItem) parcel.readParcelable(HotSearchItem.class.getClassLoader());
    }
}
