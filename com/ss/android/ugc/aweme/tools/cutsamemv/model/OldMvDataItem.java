package com.ss.android.ugc.aweme.tools.cutsamemv.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.OldMvDataItem;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class OldMvDataItem implements Parcelable {
    public static final Parcelable.Creator<OldMvDataItem> CREATOR = new Parcelable.Creator<OldMvDataItem>() { // from class: X.0Fkx
        @Override // android.os.Parcelable.Creator
        public final OldMvDataItem[] newArray(int i) {
            return new OldMvDataItem[i];
        }

        @Override // android.os.Parcelable.Creator
        public final OldMvDataItem createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new OldMvDataItem((Effect) parcel.readParcelable(OldMvDataItem.class.getClassLoader()), parcel.createStringArrayList(), parcel.readLong(), parcel.readInt(), parcel.readInt(), (User) parcel.readSerializable());
        }
    };
    public User author;
    public final Effect effect;
    public final int templateMaxMaterial;
    public final int templateMinMaterial;
    public final List<String> urlPrefixList;
    public long usageAmount;

    public final OldMvDataItem copy(Effect effect, List<String> urlPrefixList, long j, int i, int i2, User user) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        Intrinsics.checkNotNullParameter(urlPrefixList, "urlPrefixList");
        return new OldMvDataItem(effect, urlPrefixList, j, i, i2, user);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OldMvDataItem)) {
            return false;
        }
        OldMvDataItem oldMvDataItem = (OldMvDataItem) obj;
        return Intrinsics.areEqual(this.effect, oldMvDataItem.effect) && Intrinsics.areEqual(this.urlPrefixList, oldMvDataItem.urlPrefixList) && this.usageAmount == oldMvDataItem.usageAmount && this.templateMaxMaterial == oldMvDataItem.templateMaxMaterial && this.templateMinMaterial == oldMvDataItem.templateMinMaterial && Intrinsics.areEqual(this.author, oldMvDataItem.author);
    }

    public int hashCode() {
        int iHashCode = ((this.effect.hashCode() * 31) + this.urlPrefixList.hashCode()) * 31;
        long j = this.usageAmount;
        int i = (((((iHashCode + ((int) (j ^ (j >>> 32)))) * 31) + this.templateMaxMaterial) * 31) + this.templateMinMaterial) * 31;
        User user = this.author;
        return i + (user == null ? 0 : user.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OldMvDataItem(effect=");
        sb.append(this.effect);
        sb.append(", urlPrefixList=");
        sb.append(this.urlPrefixList);
        sb.append(", usageAmount=");
        sb.append(this.usageAmount);
        sb.append(", templateMaxMaterial=");
        sb.append(this.templateMaxMaterial);
        sb.append(", templateMinMaterial=");
        sb.append(this.templateMinMaterial);
        sb.append(", author=");
        sb.append(this.author);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeParcelable(this.effect, i);
        dest.writeStringList(this.urlPrefixList);
        dest.writeLong(this.usageAmount);
        dest.writeInt(this.templateMaxMaterial);
        dest.writeInt(this.templateMinMaterial);
        dest.writeSerializable(this.author);
    }

    public final User getAuthor() {
        return this.author;
    }

    public final Effect getEffect() {
        return this.effect;
    }

    public final int getTemplateMaxMaterial() {
        return this.templateMaxMaterial;
    }

    public final int getTemplateMinMaterial() {
        return this.templateMinMaterial;
    }

    public final List<String> getUrlPrefixList() {
        return this.urlPrefixList;
    }

    public final long getUsageAmount() {
        return this.usageAmount;
    }

    public final void setAuthor(User user) {
        this.author = user;
    }

    public final void setUsageAmount(long j) {
        this.usageAmount = j;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public OldMvDataItem(Effect effect) {
        this(effect, new ArrayList(), 0L, 0, 0, null);
        Intrinsics.checkNotNullParameter(effect, "effect");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public OldMvDataItem(Effect effect, List<String> urlPrefixList) {
        this(effect, urlPrefixList, 0L, 0, 0, null);
        Intrinsics.checkNotNullParameter(effect, "effect");
        Intrinsics.checkNotNullParameter(urlPrefixList, "urlPrefixList");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public OldMvDataItem(Effect effect, List<String> urlPrefixList, long j) {
        this(effect, urlPrefixList, j, 0, 0, null);
        Intrinsics.checkNotNullParameter(effect, "effect");
        Intrinsics.checkNotNullParameter(urlPrefixList, "urlPrefixList");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public OldMvDataItem(Effect effect, List<String> urlPrefixList, long j, int i) {
        this(effect, urlPrefixList, j, i, 0, null);
        Intrinsics.checkNotNullParameter(effect, "effect");
        Intrinsics.checkNotNullParameter(urlPrefixList, "urlPrefixList");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public OldMvDataItem(Effect effect, List<String> urlPrefixList, long j, int i, int i2) {
        this(effect, urlPrefixList, j, i, i2, null);
        Intrinsics.checkNotNullParameter(effect, "effect");
        Intrinsics.checkNotNullParameter(urlPrefixList, "urlPrefixList");
    }

    public OldMvDataItem(Effect effect, List<String> urlPrefixList, long j, int i, int i2, User user) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        Intrinsics.checkNotNullParameter(urlPrefixList, "urlPrefixList");
        this.effect = effect;
        this.urlPrefixList = urlPrefixList;
        this.usageAmount = j;
        this.templateMaxMaterial = i;
        this.templateMinMaterial = i2;
        this.author = user;
    }
}
