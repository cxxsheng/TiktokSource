package com.ss.android.ugc.aweme.tools.cutsamemv.model;

import X.C098S;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.CutsameDataItem;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class CutsameDataItem implements Parcelable {
    public static final Parcelable.Creator<CutsameDataItem> CREATOR = new Parcelable.Creator<CutsameDataItem>() { // from class: X.0FoM
        @Override // android.os.Parcelable.Creator
        public final CutsameDataItem[] newArray(int i) {
            return new CutsameDataItem[i];
        }

        @Override // android.os.Parcelable.Creator
        public final CutsameDataItem createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new CutsameDataItem((User) parcel.readSerializable(), (Music) parcel.readSerializable(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt(), parcel.readLong(), parcel.readString(), parcel.readString(), parcel.readInt(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt(), parcel.readString(), parcel.readString(), parcel.createStringArrayList());
        }
    };
    public final User author;
    public final String description;
    public final List<String> effectInfo;
    public final String extra;
    public int fragmentCount;
    public final int freePaidTemplate;
    public final int itemType;
    public final String md5;
    public final Music music;
    public final String nleTemplateMd5;
    public final String nleTemplateUrl;
    public final String openClientKey;
    public final String openShareId;
    public final String paidTemplateTips;
    public final String paidTemplateTipsColor;
    public final String sdkVersion;
    public final String templateUrl;
    public final String title;
    public final long usageAmount;

    public final CutsameDataItem copy(User user, Music music, String title, String description, String templateUrl, int i, long j, String extra, String sdkVersion, int i2, String str, String str2, String str3, String nleTemplateUrl, String str4, int i3, String str5, String str6, List<String> list) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(templateUrl, "templateUrl");
        Intrinsics.checkNotNullParameter(extra, "extra");
        Intrinsics.checkNotNullParameter(sdkVersion, "sdkVersion");
        Intrinsics.checkNotNullParameter(nleTemplateUrl, "nleTemplateUrl");
        return new CutsameDataItem(user, music, title, description, templateUrl, i, j, extra, sdkVersion, i2, str, str2, str3, nleTemplateUrl, str4, i3, str5, str6, list);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CutsameDataItem)) {
            return false;
        }
        CutsameDataItem cutsameDataItem = (CutsameDataItem) obj;
        return Intrinsics.areEqual(this.author, cutsameDataItem.author) && Intrinsics.areEqual(this.music, cutsameDataItem.music) && Intrinsics.areEqual(this.title, cutsameDataItem.title) && Intrinsics.areEqual(this.description, cutsameDataItem.description) && Intrinsics.areEqual(this.templateUrl, cutsameDataItem.templateUrl) && this.fragmentCount == cutsameDataItem.fragmentCount && this.usageAmount == cutsameDataItem.usageAmount && Intrinsics.areEqual(this.extra, cutsameDataItem.extra) && Intrinsics.areEqual(this.sdkVersion, cutsameDataItem.sdkVersion) && this.itemType == cutsameDataItem.itemType && Intrinsics.areEqual(this.md5, cutsameDataItem.md5) && Intrinsics.areEqual(this.openShareId, cutsameDataItem.openShareId) && Intrinsics.areEqual(this.openClientKey, cutsameDataItem.openClientKey) && Intrinsics.areEqual(this.nleTemplateUrl, cutsameDataItem.nleTemplateUrl) && Intrinsics.areEqual(this.nleTemplateMd5, cutsameDataItem.nleTemplateMd5) && this.freePaidTemplate == cutsameDataItem.freePaidTemplate && Intrinsics.areEqual(this.paidTemplateTips, cutsameDataItem.paidTemplateTips) && Intrinsics.areEqual(this.paidTemplateTipsColor, cutsameDataItem.paidTemplateTipsColor) && Intrinsics.areEqual(this.effectInfo, cutsameDataItem.effectInfo);
    }

    public int hashCode() {
        User user = this.author;
        int iHashCode = (user == null ? 0 : user.hashCode()) * 31;
        Music music = this.music;
        int iHashCode2 = (((((((((iHashCode + (music == null ? 0 : music.hashCode())) * 31) + this.title.hashCode()) * 31) + this.description.hashCode()) * 31) + this.templateUrl.hashCode()) * 31) + this.fragmentCount) * 31;
        long j = this.usageAmount;
        int iHashCode3 = (((((((iHashCode2 + ((int) (j ^ (j >>> 32)))) * 31) + this.extra.hashCode()) * 31) + this.sdkVersion.hashCode()) * 31) + this.itemType) * 31;
        String str = this.md5;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.openShareId;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.openClientKey;
        int iHashCode6 = (((iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.nleTemplateUrl.hashCode()) * 31;
        String str4 = this.nleTemplateMd5;
        int iHashCode7 = (((iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31) + this.freePaidTemplate) * 31;
        String str5 = this.paidTemplateTips;
        int iHashCode8 = (iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.paidTemplateTipsColor;
        int iHashCode9 = (iHashCode8 + (str6 == null ? 0 : str6.hashCode())) * 31;
        List<String> list = this.effectInfo;
        return iHashCode9 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        return "CutsameDataItem(author=" + this.author + ", music=" + this.music + ", title=" + this.title + ", description=" + this.description + ", templateUrl=" + this.templateUrl + ", fragmentCount=" + this.fragmentCount + ", usageAmount=" + this.usageAmount + ", extra=" + this.extra + ", sdkVersion=" + this.sdkVersion + ", itemType=" + this.itemType + ", md5=" + this.md5 + ", openShareId=" + this.openShareId + ", openClientKey=" + this.openClientKey + ", nleTemplateUrl=" + this.nleTemplateUrl + ", nleTemplateMd5=" + this.nleTemplateMd5 + ", freePaidTemplate=" + this.freePaidTemplate + ", paidTemplateTips=" + this.paidTemplateTips + ", paidTemplateTipsColor=" + this.paidTemplateTipsColor + ", effectInfo=" + this.effectInfo + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeSerializable(this.author);
        dest.writeSerializable(this.music);
        dest.writeString(this.title);
        dest.writeString(this.description);
        dest.writeString(this.templateUrl);
        dest.writeInt(this.fragmentCount);
        dest.writeLong(this.usageAmount);
        dest.writeString(this.extra);
        dest.writeString(this.sdkVersion);
        dest.writeInt(this.itemType);
        dest.writeString(this.md5);
        dest.writeString(this.openShareId);
        dest.writeString(this.openClientKey);
        dest.writeString(this.nleTemplateUrl);
        dest.writeString(this.nleTemplateMd5);
        dest.writeInt(this.freePaidTemplate);
        dest.writeString(this.paidTemplateTips);
        dest.writeString(this.paidTemplateTipsColor);
        dest.writeStringList(this.effectInfo);
    }

    public final User getAuthor() {
        return this.author;
    }

    public final String getDescription() {
        return this.description;
    }

    public final List<String> getEffectInfo() {
        return this.effectInfo;
    }

    public final String getExtra() {
        return this.extra;
    }

    public final int getFragmentCount() {
        return this.fragmentCount;
    }

    public final int getFreePaidTemplate() {
        return this.freePaidTemplate;
    }

    public final int getItemType() {
        return this.itemType;
    }

    public final String getMd5() {
        return this.md5;
    }

    public final Music getMusic() {
        return this.music;
    }

    public final String getNleTemplateMd5() {
        return this.nleTemplateMd5;
    }

    public final String getNleTemplateUrl() {
        return this.nleTemplateUrl;
    }

    public final String getOpenClientKey() {
        return this.openClientKey;
    }

    public final String getOpenShareId() {
        return this.openShareId;
    }

    public final String getPaidTemplateTips() {
        return this.paidTemplateTips;
    }

    public final String getPaidTemplateTipsColor() {
        return this.paidTemplateTipsColor;
    }

    public final String getSdkVersion() {
        return this.sdkVersion;
    }

    public final String getTemplateUrl() {
        return this.templateUrl;
    }

    public final String getTitle() {
        return this.title;
    }

    public final long getUsageAmount() {
        return this.usageAmount;
    }

    public final boolean isDynamicTemplate() {
        Boolean boolValueOf;
        String str = this.extra;
        if (str != null) {
            boolValueOf = Boolean.valueOf(StringsKt__StringsKt.contains((CharSequence) str, (CharSequence) "DYNAMIC_T", true));
        } else {
            boolValueOf = null;
        }
        return C098S.LIZIZ(boolValueOf);
    }

    public final boolean isNLETemplateUrlEmpty() {
        if (this.nleTemplateUrl.length() == 0 || Intrinsics.areEqual(this.nleTemplateUrl, "not_set")) {
            return true;
        }
        return false;
    }

    public final boolean isValid() {
        if (!TextUtils.isEmpty(this.templateUrl) && !TextUtils.isEmpty(this.extra) && !TextUtils.isEmpty(this.md5)) {
            return true;
        }
        return false;
    }

    public CutsameDataItem() {
        this(null, null, "not_set", "not_set", "not_set", 0, 0L, "not_set", "not_set", -1, "not_set", null, null, "not_set", "not_set", -1, null, null, null);
    }

    public final boolean isValidForNLETemplate() {
        if (!TextUtils.isEmpty(this.nleTemplateUrl) && !TextUtils.isEmpty(this.extra) && !TextUtils.isEmpty(this.nleTemplateMd5) && !Intrinsics.areEqual(this.nleTemplateUrl, "not_set")) {
            return true;
        }
        return false;
    }

    public final String getTemplateVersion() {
        boolean z;
        Object objCreateFailure;
        String str = this.extra;
        if (str.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        String str2 = null;
        if (!z) {
            str = null;
        }
        if (str != null) {
            try {
                objCreateFailure = new JSONObject(this.extra).optString("version");
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.cut.mo.cut28", "gtemve", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = "";
            }
            str2 = (String) objCreateFailure;
        }
        if (str2 == null) {
            return "";
        }
        return str2;
    }

    public final void setFragmentCount(int i) {
        this.fragmentCount = i;
    }

    public CutsameDataItem(User user, Music music, String title, String description, String templateUrl, int i, long j, String extra, String sdkVersion, int i2, String str, String str2, String str3, String nleTemplateUrl, String str4, int i3, String str5, String str6, List<String> list) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(templateUrl, "templateUrl");
        Intrinsics.checkNotNullParameter(extra, "extra");
        Intrinsics.checkNotNullParameter(sdkVersion, "sdkVersion");
        Intrinsics.checkNotNullParameter(nleTemplateUrl, "nleTemplateUrl");
        this.author = user;
        this.music = music;
        this.title = title;
        this.description = description;
        this.templateUrl = templateUrl;
        this.fragmentCount = i;
        this.usageAmount = j;
        this.extra = extra;
        this.sdkVersion = sdkVersion;
        this.itemType = i2;
        this.md5 = str;
        this.openShareId = str2;
        this.openClientKey = str3;
        this.nleTemplateUrl = nleTemplateUrl;
        this.nleTemplateMd5 = str4;
        this.freePaidTemplate = i3;
        this.paidTemplateTips = str5;
        this.paidTemplateTipsColor = str6;
        this.effectInfo = list;
    }
}
