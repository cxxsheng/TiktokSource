package com.ss.ugc.aweme.commerce;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.ugc.aweme.commerce.Anchor;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class Anchor implements Parcelable, Serializable {
    public static final Parcelable.Creator<Anchor> CREATOR = new Parcelable.Creator<Anchor>() { // from class: X.0Fmh
        @Override // android.os.Parcelable.Creator
        public final Anchor[] newArray(int i) {
            return new Anchor[i];
        }

        @Override // android.os.Parcelable.Creator
        public final Anchor createFromParcel(Parcel parcel) {
            boolean z;
            Boolean boolValueOf;
            boolean z2;
            Boolean boolValueOf2;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            int i = parcel.readInt();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            UrlModel urlModel = (UrlModel) parcel.readSerializable();
            int i2 = parcel.readInt();
            String string4 = parcel.readString();
            String string5 = parcel.readString();
            String string6 = parcel.readString();
            String string7 = parcel.readString();
            if (parcel.readInt() == 0) {
                boolValueOf = null;
            } else {
                if (parcel.readInt() != 0) {
                    z = true;
                } else {
                    z = false;
                }
                boolValueOf = Boolean.valueOf(z);
            }
            int i3 = parcel.readInt();
            LinkedHashMap linkedHashMap = new LinkedHashMap(i3);
            for (int i4 = 0; i4 != i3; i4++) {
                linkedHashMap.put(parcel.readString(), parcel.readString());
            }
            int i5 = parcel.readInt();
            LinkedHashMap linkedHashMap2 = new LinkedHashMap(i5);
            for (int i6 = 0; i6 != i5; i6++) {
                linkedHashMap2.put(parcel.readString(), parcel.readString());
            }
            if (parcel.readInt() == 0) {
                boolValueOf2 = null;
            } else {
                if (parcel.readInt() != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                boolValueOf2 = Boolean.valueOf(z2);
            }
            int i7 = parcel.readInt();
            LinkedHashMap linkedHashMap3 = new LinkedHashMap(i7);
            for (int i8 = 0; i8 != i7; i8++) {
                linkedHashMap3.put(parcel.readString(), parcel.readString());
            }
            return new Anchor(string, i, string2, string3, urlModel, i2, string4, string5, string6, string7, boolValueOf, linkedHashMap, linkedHashMap2, boolValueOf2, linkedHashMap3, parcel.readString());
        }
    };

    @SerializedName("anchor_track_params")
    public Map<String, String> anchorTrackParams;

    @SerializedName("can_modify_anchor")
    public Boolean canModifyAnchor;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public String content;

    @SerializedName("from")
    public String from;

    @SerializedName("icon")
    public UrlModel icon;

    @SerializedName("id")
    public String id;

    @SerializedName("is_silent_add")
    public Boolean isSilentAdd;

    @SerializedName("life_publish_finish_params")
    public Map<String, String> lifePublishFinishParams;

    @SerializedName("mp_url")
    public String mpUrl;

    @SerializedName("open_url")
    public String openUrl;

    @SerializedName("publish_params")
    public Map<String, String> publishParams;

    @SerializedName("source")
    public int source;

    @SerializedName("tag")
    public String tag;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    @SerializedName("type")
    public int type;

    @SerializedName("web_url")
    public String webUrl;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.id);
        dest.writeInt(this.type);
        dest.writeString(this.content);
        dest.writeString(this.title);
        dest.writeSerializable(this.icon);
        dest.writeInt(this.source);
        dest.writeString(this.openUrl);
        dest.writeString(this.mpUrl);
        dest.writeString(this.webUrl);
        dest.writeString(this.tag);
        Boolean bool = this.canModifyAnchor;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        Map<String, String> map = this.publishParams;
        dest.writeInt(map.size());
        for (Map.Entry<String, String> entry : map.entrySet()) {
            dest.writeString(entry.getKey());
            dest.writeString(entry.getValue());
        }
        Map<String, String> map2 = this.lifePublishFinishParams;
        dest.writeInt(map2.size());
        for (Map.Entry<String, String> entry2 : map2.entrySet()) {
            dest.writeString(entry2.getKey());
            dest.writeString(entry2.getValue());
        }
        Boolean bool2 = this.isSilentAdd;
        if (bool2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool2.booleanValue() ? 1 : 0);
        }
        Map<String, String> map3 = this.anchorTrackParams;
        dest.writeInt(map3.size());
        for (Map.Entry<String, String> entry3 : map3.entrySet()) {
            dest.writeString(entry3.getKey());
            dest.writeString(entry3.getValue());
        }
        dest.writeString(this.from);
    }

    public final Map<String, String> getAnchorTrackParams() {
        return this.anchorTrackParams;
    }

    public final Boolean getCanModifyAnchor() {
        return this.canModifyAnchor;
    }

    public final String getContent() {
        return this.content;
    }

    public final String getFrom() {
        return this.from;
    }

    public final UrlModel getIcon() {
        return this.icon;
    }

    public final String getId() {
        return this.id;
    }

    public final Map<String, String> getLifePublishFinishParams() {
        return this.lifePublishFinishParams;
    }

    public final String getMpUrl() {
        return this.mpUrl;
    }

    public final String getOpenUrl() {
        return this.openUrl;
    }

    public final Map<String, String> getPublishParams() {
        return this.publishParams;
    }

    public final int getSource() {
        return this.source;
    }

    public final String getTag() {
        return this.tag;
    }

    public final String getTitle() {
        return this.title;
    }

    public final int getType() {
        return this.type;
    }

    public final String getWebUrl() {
        return this.webUrl;
    }

    public final Boolean isSilentAdd() {
        return this.isSilentAdd;
    }

    public Anchor() {
        this(null, -1, null, null, null, 0, null, null, null, null, null, new LinkedHashMap(), new LinkedHashMap(), null, new LinkedHashMap(), null);
    }

    public final void setCanModifyAnchor(Boolean bool) {
        this.canModifyAnchor = bool;
    }

    public final void setContent(String str) {
        this.content = str;
    }

    public final void setFrom(String str) {
        this.from = str;
    }

    public final void setIcon(UrlModel urlModel) {
        this.icon = urlModel;
    }

    public final void setId(String str) {
        this.id = str;
    }

    public final void setMpUrl(String str) {
        this.mpUrl = str;
    }

    public final void setOpenUrl(String str) {
        this.openUrl = str;
    }

    public final void setSilentAdd(Boolean bool) {
        this.isSilentAdd = bool;
    }

    public final void setSource(int i) {
        this.source = i;
    }

    public final void setTag(String str) {
        this.tag = str;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public final void setType(int i) {
        this.type = i;
    }

    public final void setWebUrl(String str) {
        this.webUrl = str;
    }

    public final void setAnchorTrackParams(Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.anchorTrackParams = map;
    }

    public final void setLifePublishFinishParams(Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.lifePublishFinishParams = map;
    }

    public final void setPublishParams(Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.publishParams = map;
    }

    public Anchor(String str, int i, String str2, String str3, UrlModel urlModel, int i2, String str4, String str5, String str6, String str7, Boolean bool, Map<String, String> publishParams, Map<String, String> lifePublishFinishParams, Boolean bool2, Map<String, String> anchorTrackParams, String str8) {
        Intrinsics.checkNotNullParameter(publishParams, "publishParams");
        Intrinsics.checkNotNullParameter(lifePublishFinishParams, "lifePublishFinishParams");
        Intrinsics.checkNotNullParameter(anchorTrackParams, "anchorTrackParams");
        this.id = str;
        this.type = i;
        this.content = str2;
        this.title = str3;
        this.icon = urlModel;
        this.source = i2;
        this.openUrl = str4;
        this.mpUrl = str5;
        this.webUrl = str6;
        this.tag = str7;
        this.canModifyAnchor = bool;
        this.publishParams = publishParams;
        this.lifePublishFinishParams = lifePublishFinishParams;
        this.isSilentAdd = bool2;
        this.anchorTrackParams = anchorTrackParams;
        this.from = str8;
    }
}
