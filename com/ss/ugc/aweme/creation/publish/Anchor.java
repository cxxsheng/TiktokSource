package com.ss.ugc.aweme.creation.publish;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creation.publish.Anchor;
import com.ss.ugc.aweme.creation.publish.AnchorInteractionType;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class Anchor implements Parcelable, Serializable {
    public static final Parcelable.Creator<Anchor> CREATOR = new Parcelable.Creator<Anchor>() { // from class: X.0KK6
        @Override // android.os.Parcelable.Creator
        public final Anchor[] newArray(int i) {
            return new Anchor[i];
        }

        @Override // android.os.Parcelable.Creator
        public final Anchor createFromParcel(Parcel parcel) {
            Integer numValueOf;
            boolean z;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            int i = parcel.readInt();
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            String string5 = parcel.readString();
            AnchorInteractionType anchorInteractionTypeValueOf = null;
            if (parcel.readInt() == 0) {
                numValueOf = null;
            } else {
                numValueOf = Integer.valueOf(parcel.readInt());
            }
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            String string6 = parcel.readString();
            if (parcel.readInt() != 0) {
                anchorInteractionTypeValueOf = AnchorInteractionType.valueOf(parcel.readString());
            }
            int i2 = parcel.readInt();
            LinkedHashMap linkedHashMap = new LinkedHashMap(i2);
            for (int i3 = 0; i3 != i2; i3++) {
                linkedHashMap.put(parcel.readString(), parcel.readString());
            }
            int i4 = parcel.readInt();
            LinkedHashMap linkedHashMap2 = new LinkedHashMap(i4);
            for (int i5 = 0; i5 != i4; i5++) {
                linkedHashMap2.put(parcel.readString(), parcel.readString());
            }
            return new Anchor(i, string, string2, string3, string4, string5, numValueOf, z, string6, anchorInteractionTypeValueOf, linkedHashMap, linkedHashMap2);
        }
    };

    @SerializedName("anchor_track_params")
    public Map<String, String> anchorTrackParams;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public String content;

    @SerializedName("icon")
    public String icon;

    @SerializedName("id")
    public String id;

    @SerializedName("interaction_type")
    public AnchorInteractionType interactionType;

    @SerializedName("is_commerce_anchor")
    public boolean isCommerceAnchor;

    @SerializedName("passive")
    public String passive;

    @SerializedName("publish_params")
    public Map<String, String> publishParams;

    @SerializedName("source")
    public Integer source;

    @SerializedName("tag")
    public String tag;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    @SerializedName("type")
    public int type;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.type);
        dest.writeString(this.icon);
        dest.writeString(this.title);
        dest.writeString(this.id);
        dest.writeString(this.tag);
        dest.writeString(this.content);
        Integer num = this.source;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        dest.writeInt(this.isCommerceAnchor ? 1 : 0);
        dest.writeString(this.passive);
        AnchorInteractionType anchorInteractionType = this.interactionType;
        if (anchorInteractionType == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeString(anchorInteractionType.name());
        }
        Map<String, String> map = this.publishParams;
        dest.writeInt(map.size());
        for (Map.Entry<String, String> entry : map.entrySet()) {
            dest.writeString(entry.getKey());
            dest.writeString(entry.getValue());
        }
        Map<String, String> map2 = this.anchorTrackParams;
        dest.writeInt(map2.size());
        for (Map.Entry<String, String> entry2 : map2.entrySet()) {
            dest.writeString(entry2.getKey());
            dest.writeString(entry2.getValue());
        }
    }

    public final Map<String, String> getAnchorTrackParams() {
        return this.anchorTrackParams;
    }

    public final String getContent() {
        return this.content;
    }

    public final String getIcon() {
        return this.icon;
    }

    public final String getId() {
        return this.id;
    }

    public final AnchorInteractionType getInteractionType() {
        return this.interactionType;
    }

    public final String getPassive() {
        return this.passive;
    }

    public final Map<String, String> getPublishParams() {
        return this.publishParams;
    }

    public final Integer getSource() {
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

    public final boolean isCommerceAnchor() {
        return this.isCommerceAnchor;
    }

    public Anchor() {
        this(-1, null, null, null, null, null, null, true, null, AnchorInteractionType.ANCHOR_INTERACTION_TYPE_DEFAULT, new LinkedHashMap(), new LinkedHashMap());
    }

    public final void setCommerceAnchor(boolean z) {
        this.isCommerceAnchor = z;
    }

    public final void setContent(String str) {
        this.content = str;
    }

    public final void setIcon(String str) {
        this.icon = str;
    }

    public final void setId(String str) {
        this.id = str;
    }

    public final void setInteractionType(AnchorInteractionType anchorInteractionType) {
        this.interactionType = anchorInteractionType;
    }

    public final void setPassive(String str) {
        this.passive = str;
    }

    public final void setSource(Integer num) {
        this.source = num;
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

    public final void setAnchorTrackParams(Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.anchorTrackParams = map;
    }

    public final void setPublishParams(Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.publishParams = map;
    }

    public Anchor(int i, String str, String str2, String str3, String str4, String str5, Integer num, boolean z, String str6, AnchorInteractionType anchorInteractionType, Map<String, String> publishParams, Map<String, String> anchorTrackParams) {
        Intrinsics.checkNotNullParameter(publishParams, "publishParams");
        Intrinsics.checkNotNullParameter(anchorTrackParams, "anchorTrackParams");
        this.type = i;
        this.icon = str;
        this.title = str2;
        this.id = str3;
        this.tag = str4;
        this.content = str5;
        this.source = num;
        this.isCommerceAnchor = z;
        this.passive = str6;
        this.interactionType = anchorInteractionType;
        this.publishParams = publishParams;
        this.anchorTrackParams = anchorTrackParams;
    }
}
