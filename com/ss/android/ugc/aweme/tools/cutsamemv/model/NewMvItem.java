package com.ss.android.ugc.aweme.tools.cutsamemv.model;

import X.C619602Nb;
import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.CutsameDataItem;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.NewMvItem;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.OldMvDataItem;
import com.ss.android.ugc.effectmanager.common.model.UrlModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class NewMvItem implements Parcelable {
    public static final Parcelable.Creator<NewMvItem> CREATOR = new Parcelable.Creator<NewMvItem>() { // from class: X.0FoN
        @Override // android.os.Parcelable.Creator
        public final NewMvItem[] newArray(int i) {
            return new NewMvItem[i];
        }

        @Override // android.os.Parcelable.Creator
        public final NewMvItem createFromParcel(Parcel parcel) {
            boolean z;
            OldMvDataItem oldMvDataItemCreateFromParcel;
            boolean z2;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            int i = parcel.readInt();
            long j = parcel.readLong();
            Video video = (Video) parcel.readSerializable();
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            CutsameDataItem cutsameDataItemCreateFromParcel = null;
            if (parcel.readInt() == 0) {
                oldMvDataItemCreateFromParcel = null;
            } else {
                oldMvDataItemCreateFromParcel = OldMvDataItem.CREATOR.createFromParcel(parcel);
            }
            OldMvDataItem oldMvDataItem = oldMvDataItemCreateFromParcel;
            if (parcel.readInt() != 0) {
                cutsameDataItemCreateFromParcel = CutsameDataItem.CREATOR.createFromParcel(parcel);
            }
            CutsameDataItem cutsameDataItem = cutsameDataItemCreateFromParcel;
            ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
            String string = parcel.readString();
            if (parcel.readInt() != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            return new NewMvItem(i, j, video, z, oldMvDataItem, cutsameDataItem, arrayListCreateStringArrayList, string, z2, parcel.readString(), parcel.readString(), parcel.readString());
        }
    };
    public final String awemeAuthorId;
    public final ArrayList<String> challengeIds;
    public boolean collect;
    public final CutsameDataItem cutsameDataItem;
    public final long id;
    public int imuseTemplateType;
    public final boolean isImuseData;
    public String lokiId;
    public final String mvRequestId;
    public final OldMvDataItem oldMvDataItem;
    public final int type;
    public final String vidFeatures;
    public final Video video;

    public final NewMvItem copy(int i, long j, Video video, boolean z, OldMvDataItem oldMvDataItem, CutsameDataItem cutsameDataItem, ArrayList<String> arrayList, String mvRequestId, boolean z2, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(video, "video");
        Intrinsics.checkNotNullParameter(mvRequestId, "mvRequestId");
        return new NewMvItem(i, j, video, z, oldMvDataItem, cutsameDataItem, arrayList, mvRequestId, z2, str, str2, str3);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NewMvItem)) {
            return false;
        }
        NewMvItem newMvItem = (NewMvItem) obj;
        return this.type == newMvItem.type && this.id == newMvItem.id && Intrinsics.areEqual(this.video, newMvItem.video) && this.collect == newMvItem.collect && Intrinsics.areEqual(this.oldMvDataItem, newMvItem.oldMvDataItem) && Intrinsics.areEqual(this.cutsameDataItem, newMvItem.cutsameDataItem) && Intrinsics.areEqual(this.challengeIds, newMvItem.challengeIds) && Intrinsics.areEqual(this.mvRequestId, newMvItem.mvRequestId) && this.isImuseData == newMvItem.isImuseData && Intrinsics.areEqual(this.lokiId, newMvItem.lokiId) && Intrinsics.areEqual(this.awemeAuthorId, newMvItem.awemeAuthorId) && Intrinsics.areEqual(this.vidFeatures, newMvItem.vidFeatures);
    }

    public int hashCode() {
        int i = this.type * 31;
        long j = this.id;
        int iHashCode = (((((i + ((int) (j ^ (j >>> 32)))) * 31) + this.video.hashCode()) * 31) + (this.collect ? 1231 : 1237)) * 31;
        OldMvDataItem oldMvDataItem = this.oldMvDataItem;
        int iHashCode2 = (iHashCode + (oldMvDataItem == null ? 0 : oldMvDataItem.hashCode())) * 31;
        CutsameDataItem cutsameDataItem = this.cutsameDataItem;
        int iHashCode3 = (iHashCode2 + (cutsameDataItem == null ? 0 : cutsameDataItem.hashCode())) * 31;
        ArrayList<String> arrayList = this.challengeIds;
        int iHashCode4 = (((((iHashCode3 + (arrayList == null ? 0 : arrayList.hashCode())) * 31) + this.mvRequestId.hashCode()) * 31) + (this.isImuseData ? 1231 : 1237)) * 31;
        String str = this.lokiId;
        int iHashCode5 = (iHashCode4 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.awemeAuthorId;
        int iHashCode6 = (iHashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.vidFeatures;
        return iHashCode6 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        return "NewMvItem(type=" + this.type + ", id=" + this.id + ", video=" + this.video + ", collect=" + this.collect + ", oldMvDataItem=" + this.oldMvDataItem + ", cutsameDataItem=" + this.cutsameDataItem + ", challengeIds=" + this.challengeIds + ", mvRequestId=" + this.mvRequestId + ", isImuseData=" + this.isImuseData + ", lokiId=" + this.lokiId + ", awemeAuthorId=" + this.awemeAuthorId + ", vidFeatures=" + this.vidFeatures + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.type);
        dest.writeLong(this.id);
        dest.writeSerializable(this.video);
        dest.writeInt(this.collect ? 1 : 0);
        OldMvDataItem oldMvDataItem = this.oldMvDataItem;
        if (oldMvDataItem == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            oldMvDataItem.writeToParcel(dest, i);
        }
        CutsameDataItem cutsameDataItem = this.cutsameDataItem;
        if (cutsameDataItem == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            cutsameDataItem.writeToParcel(dest, i);
        }
        dest.writeStringList(this.challengeIds);
        dest.writeString(this.mvRequestId);
        dest.writeInt(this.isImuseData ? 1 : 0);
        dest.writeString(this.lokiId);
        dest.writeString(this.awemeAuthorId);
        dest.writeString(this.vidFeatures);
    }

    public final String getAwemeAuthorId() {
        return this.awemeAuthorId;
    }

    public final ArrayList<String> getChallengeIds() {
        return this.challengeIds;
    }

    public final boolean getCollect() {
        return this.collect;
    }

    public final CutsameDataItem getCutsameDataItem() {
        return this.cutsameDataItem;
    }

    public final long getId() {
        return this.id;
    }

    public final int getImuseTemplateType() {
        return this.imuseTemplateType;
    }

    public final String getLokiId() {
        return this.lokiId;
    }

    public final String getMvRequestId() {
        return this.mvRequestId;
    }

    public final OldMvDataItem getOldMvDataItem() {
        return this.oldMvDataItem;
    }

    public final int getType() {
        return this.type;
    }

    public final String getVidFeatures() {
        return this.vidFeatures;
    }

    public final Video getVideo() {
        return this.video;
    }

    public final boolean isImuseData() {
        return this.isImuseData;
    }

    public final boolean isJianying() {
        if (this.type == 13) {
            return true;
        }
        return false;
    }

    public final String getContentType() {
        int i = this.type;
        if (i == 0) {
            return "mv";
        }
        if (i != 1) {
            if (i != 2) {
                if (i != 13) {
                    return "mv";
                }
                return "jianying";
            }
            return "ai_upload";
        }
        return "jianying_mv";
    }

    public final String getTemplateName() {
        String name;
        OldMvDataItem oldMvDataItem = this.oldMvDataItem;
        if (oldMvDataItem == null || (name = oldMvDataItem.getEffect().getName()) == null) {
            CutsameDataItem cutsameDataItem = this.cutsameDataItem;
            if (cutsameDataItem != null) {
                return cutsameDataItem.getTitle();
            }
            return null;
        }
        return name;
    }

    public final long getUsageCount() {
        OldMvDataItem oldMvDataItem = this.oldMvDataItem;
        if (oldMvDataItem != null) {
            return oldMvDataItem.getUsageAmount();
        }
        CutsameDataItem cutsameDataItem = this.cutsameDataItem;
        if (cutsameDataItem != null) {
            return cutsameDataItem.getUsageAmount();
        }
        return 0L;
    }

    public final boolean isCutsame() {
        int i = this.type;
        if (i == 1 || 2 == i || 3 == i || 4 == i || 5 == i || 13 == i) {
            return true;
        }
        return false;
    }

    public final String mvTypeStr() {
        int i = this.type;
        if (i == 0) {
            return "mv";
        }
        if (i != 1) {
            if (i != 2) {
                if (i != 13) {
                    return "mv";
                }
                return "jianying";
            }
            return "ai_upload";
        }
        return "jianying_mv";
    }

    public final String getSourceMd5() {
        Effect effect;
        int i = this.type;
        if (i == 0) {
            OldMvDataItem oldMvDataItem = this.oldMvDataItem;
            if (oldMvDataItem == null || (effect = oldMvDataItem.getEffect()) == null) {
                return null;
            }
            return effect.getId();
        }
        if (1 != i && 2 != i && 3 != i && 4 != i && 5 != i) {
            return "";
        }
        CutsameDataItem cutsameDataItem = this.cutsameDataItem;
        if (cutsameDataItem == null) {
            return null;
        }
        return cutsameDataItem.getMd5();
    }

    public final String getSourceUrl() {
        List<String> urlList;
        Effect effect;
        UrlModel fileUrl;
        List<String> urlList2;
        Effect effect2;
        UrlModel fileUrl2;
        int i = this.type;
        if (i == 0) {
            OldMvDataItem oldMvDataItem = this.oldMvDataItem;
            if (oldMvDataItem != null && (effect2 = oldMvDataItem.getEffect()) != null && (fileUrl2 = effect2.getFileUrl()) != null) {
                urlList = fileUrl2.getUrlList();
            } else {
                urlList = null;
            }
            if (C619602Nb.LIZ(urlList)) {
                return "";
            }
            OldMvDataItem oldMvDataItem2 = this.oldMvDataItem;
            if (oldMvDataItem2 == null || (effect = oldMvDataItem2.getEffect()) == null || (fileUrl = effect.getFileUrl()) == null || (urlList2 = fileUrl.getUrlList()) == null) {
                return null;
            }
            return urlList2.get(0);
        }
        if (1 != i && 2 != i && 3 != i && 4 != i && 5 != i) {
            return "";
        }
        CutsameDataItem cutsameDataItem = this.cutsameDataItem;
        if (cutsameDataItem == null) {
            return null;
        }
        return cutsameDataItem.getTemplateUrl();
    }

    public final void setCollect(boolean z) {
        this.collect = z;
    }

    public final void setImuseTemplateType(int i) {
        this.imuseTemplateType = i;
    }

    public final void setLokiId(String str) {
        this.lokiId = str;
    }

    public NewMvItem(int i, long j, Video video, boolean z, OldMvDataItem oldMvDataItem, CutsameDataItem cutsameDataItem, ArrayList<String> arrayList, String mvRequestId, boolean z2, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(video, "video");
        Intrinsics.checkNotNullParameter(mvRequestId, "mvRequestId");
        this.type = i;
        this.id = j;
        this.video = video;
        this.collect = z;
        this.oldMvDataItem = oldMvDataItem;
        this.cutsameDataItem = cutsameDataItem;
        this.challengeIds = arrayList;
        this.mvRequestId = mvRequestId;
        this.isImuseData = z2;
        this.lokiId = str;
        this.awemeAuthorId = str2;
        this.vidFeatures = str3;
        this.imuseTemplateType = 1;
    }
}
