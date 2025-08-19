package com.ss.android.ugc.aweme.emoji.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class Relation implements Serializable, Parcelable {
    public static final Parcelable.Creator<Relation> CREATOR = new C445510HSg(Relation.class);
    public final String KEY_CONTINUOUS_SHOW;
    public final String KEY_RANDOM_SHOW;
    public final String KEY_RECEIVER_SHOW;
    public final String KEY_SENDER_SHOW;
    public final int TYPE_ACTIVITY;
    public final int TYPE_PERMANENT;

    @SerializedName("config")
    public Map<String, String> config;
    public final List<Integer> curSupportRelationType;

    @SerializedName("emoji_ids")
    public final List<String> emojiIds;
    public int maxRandomValue;
    public int minRandomValue;

    @SerializedName("name")
    public String name;

    @SerializedName("type")
    public Integer type;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final boolean isSupportRelationType() {
        return true;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.TYPE_PERMANENT);
        parcel.writeInt(this.TYPE_ACTIVITY);
        parcel.writeString(this.KEY_SENDER_SHOW);
        parcel.writeString(this.KEY_RECEIVER_SHOW);
        parcel.writeString(this.KEY_RANDOM_SHOW);
        parcel.writeString(this.KEY_CONTINUOUS_SHOW);
        parcel.writeList(this.curSupportRelationType);
        parcel.writeStringList(this.emojiIds);
        parcel.writeString(this.name);
        if (this.type == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.type.intValue());
        }
        parcel.writeMap(this.config);
        parcel.writeInt(this.minRandomValue);
        parcel.writeInt(this.maxRandomValue);
    }

    public final Map<String, String> getConfig() {
        return this.config;
    }

    public final List<String> getEmojiIds() {
        return this.emojiIds;
    }

    public final int getMaxRandomValue() {
        return this.maxRandomValue;
    }

    public final int getMinRandomValue() {
        return this.minRandomValue;
    }

    public final String getName() {
        return this.name;
    }

    public final Integer getType() {
        return this.type;
    }

    public final boolean isActivityRelation() {
        Integer num = this.type;
        int i = this.TYPE_ACTIVITY;
        if (num != null && num.intValue() == i) {
            return true;
        }
        return false;
    }

    public final boolean isContinuousShow() {
        if (getContinuousShowCount() > 0) {
            return true;
        }
        return false;
    }

    public final boolean isPermanentRelation() {
        Integer num = this.type;
        int i = this.TYPE_PERMANENT;
        if (num != null && num.intValue() == i) {
            return true;
        }
        return false;
    }

    public final boolean isRandomShow() {
        if (getRandomShowWeight() > 0) {
            return true;
        }
        return false;
    }

    public final int getContinuousShowCount() {
        String str;
        Map<String, String> map = this.config;
        if (map != null && (str = map.get(this.KEY_CONTINUOUS_SHOW)) != null) {
            return Integer.parseInt(str);
        }
        return 0;
    }

    public final int getRandomShowWeight() {
        String str;
        Map<String, String> map = this.config;
        if (map != null && (str = map.get(this.KEY_RANDOM_SHOW)) != null) {
            return Integer.parseInt(str);
        }
        return 0;
    }

    public final boolean isReceiverShow() {
        String str;
        Map<String, String> map = this.config;
        if (map != null) {
            str = map.get(this.KEY_RECEIVER_SHOW);
        } else {
            str = null;
        }
        return Intrinsics.areEqual(str, ProfileManager.VERSION);
    }

    public final boolean isSenderShow() {
        String str;
        Map<String, String> map = this.config;
        if (map != null) {
            str = map.get(this.KEY_SENDER_SHOW);
        } else {
            str = null;
        }
        return Intrinsics.areEqual(str, ProfileManager.VERSION);
    }

    public Relation() {
        this.TYPE_PERMANENT = 1;
        this.TYPE_ACTIVITY = 2;
        this.KEY_SENDER_SHOW = "sender_show";
        this.KEY_RECEIVER_SHOW = "receiver_show";
        this.KEY_RANDOM_SHOW = "random_show";
        this.KEY_CONTINUOUS_SHOW = "continuous_show";
        ArrayList arrayList = new ArrayList();
        arrayList.add(1);
        arrayList.add(2);
        this.curSupportRelationType = arrayList;
        this.minRandomValue = -1;
        this.maxRandomValue = -1;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Relation(emojiIds=");
        sb.append(this.emojiIds);
        sb.append(", name=");
        sb.append(this.name);
        sb.append(", type=");
        sb.append(this.type);
        sb.append(", config=");
        sb.append(this.config);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void setConfig(Map<String, String> map) {
        this.config = map;
    }

    public final void setMaxRandomValue(int i) {
        this.maxRandomValue = i;
    }

    public final void setMinRandomValue(int i) {
        this.minRandomValue = i;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public final void setType(Integer num) {
        this.type = num;
    }

    public Relation(Parcel parcel) {
        Integer numValueOf;
        this.TYPE_PERMANENT = 1;
        this.TYPE_ACTIVITY = 2;
        this.KEY_SENDER_SHOW = "sender_show";
        this.KEY_RECEIVER_SHOW = "receiver_show";
        this.KEY_RANDOM_SHOW = "random_show";
        this.KEY_CONTINUOUS_SHOW = "continuous_show";
        ArrayList arrayList = new ArrayList();
        arrayList.add(1);
        arrayList.add(2);
        this.curSupportRelationType = arrayList;
        this.minRandomValue = -1;
        this.maxRandomValue = -1;
        this.TYPE_PERMANENT = parcel.readInt();
        this.TYPE_ACTIVITY = parcel.readInt();
        this.KEY_SENDER_SHOW = parcel.readString();
        this.KEY_RECEIVER_SHOW = parcel.readString();
        this.KEY_RANDOM_SHOW = parcel.readString();
        this.KEY_CONTINUOUS_SHOW = parcel.readString();
        this.curSupportRelationType = parcel.readArrayList(Relation.class.getClassLoader());
        this.emojiIds = parcel.createStringArrayList();
        this.name = parcel.readString();
        if (parcel.readByte() == 0) {
            numValueOf = null;
        } else {
            numValueOf = Integer.valueOf(parcel.readInt());
        }
        this.type = numValueOf;
        this.config = parcel.readHashMap(Relation.class.getClassLoader());
        this.minRandomValue = parcel.readInt();
        this.maxRandomValue = parcel.readInt();
    }
}
