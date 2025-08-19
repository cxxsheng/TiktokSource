package com.ss.ugc.aweme.creation.camera;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creation.camera.QuickFlashStickerConfig;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public class QuickFlashStickerConfig implements Parcelable, Serializable {
    public static final Parcelable.Creator<QuickFlashStickerConfig> CREATOR = new Parcelable.Creator<QuickFlashStickerConfig>() { // from class: X.03Ua
        @Override // android.os.Parcelable.Creator
        public final QuickFlashStickerConfig[] newArray(int i) {
            return new QuickFlashStickerConfig[i];
        }

        @Override // android.os.Parcelable.Creator
        public final QuickFlashStickerConfig createFromParcel(Parcel parcel) {
            Long lValueOf;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            if (parcel.readInt() == 0) {
                lValueOf = null;
            } else {
                lValueOf = Long.valueOf(parcel.readLong());
            }
            int i = parcel.readInt();
            ArrayList arrayList = new ArrayList(i);
            for (int i2 = 0; i2 != i; i2++) {
                arrayList.add(parcel.readParcelable(QuickFlashStickerConfig.class.getClassLoader()));
            }
            return new QuickFlashStickerConfig(string, string2, lValueOf, arrayList);
        }
    };

    @SerializedName("creator_uid")
    public Long creatorUid;

    @SerializedName("sticker_id")
    public String stickerId;

    @SerializedName("text_info")
    public String textInfo;

    @SerializedName("user_infos")
    public List<QuickFlashStickerUri> userInfos;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.stickerId);
        dest.writeString(this.textInfo);
        Long l = this.creatorUid;
        if (l == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeLong(l.longValue());
        }
        List<QuickFlashStickerUri> list = this.userInfos;
        dest.writeInt(list.size());
        Iterator<QuickFlashStickerUri> it = list.iterator();
        while (it.hasNext()) {
            dest.writeParcelable(it.next(), i);
        }
    }

    public final Long getCreatorUid() {
        return this.creatorUid;
    }

    public final String getStickerId() {
        return this.stickerId;
    }

    public final String getTextInfo() {
        return this.textInfo;
    }

    public final List<QuickFlashStickerUri> getUserInfos() {
        return this.userInfos;
    }

    public QuickFlashStickerConfig() {
        this(null, null, null, new ArrayList());
    }

    public final void setCreatorUid(Long l) {
        this.creatorUid = l;
    }

    public final void setStickerId(String str) {
        this.stickerId = str;
    }

    public final void setTextInfo(String str) {
        this.textInfo = str;
    }

    public final void setUserInfos(List<QuickFlashStickerUri> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.userInfos = list;
    }

    public QuickFlashStickerConfig(String str, String str2, Long l, List<QuickFlashStickerUri> userInfos) {
        Intrinsics.checkNotNullParameter(userInfos, "userInfos");
        this.stickerId = str;
        this.textInfo = str2;
        this.creatorUid = l;
        this.userInfos = userInfos;
    }
}
