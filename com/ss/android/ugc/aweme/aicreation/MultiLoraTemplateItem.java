package com.ss.android.ugc.aweme.aicreation;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.aicreation.MultiLoraTemplateItem;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class MultiLoraTemplateItem implements Parcelable {
    public static final Parcelable.Creator<MultiLoraTemplateItem> CREATOR = new Parcelable.Creator<MultiLoraTemplateItem>() { // from class: X.0GM4
        @Override // android.os.Parcelable.Creator
        public final MultiLoraTemplateItem[] newArray(int i) {
            return new MultiLoraTemplateItem[i];
        }

        @Override // android.os.Parcelable.Creator
        public final MultiLoraTemplateItem createFromParcel(Parcel parcel) {
            boolean z;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            int i = parcel.readInt();
            String string = parcel.readString();
            ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
            int i2 = parcel.readInt();
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            return new MultiLoraTemplateItem(i, i2, string, z, arrayListCreateStringArrayList);
        }
    };
    public final int a;
    public final String b;
    public final List<String> c;
    public final int d;
    public final boolean e;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MultiLoraTemplateItem)) {
            return false;
        }
        MultiLoraTemplateItem multiLoraTemplateItem = (MultiLoraTemplateItem) obj;
        return this.a == multiLoraTemplateItem.a && Intrinsics.areEqual(this.b, multiLoraTemplateItem.b) && Intrinsics.areEqual(this.c, multiLoraTemplateItem.c) && this.d == multiLoraTemplateItem.d && this.e == multiLoraTemplateItem.e;
    }

    public final int hashCode() {
        int iHashCode = ((this.a * 31) + this.b.hashCode()) * 31;
        List<String> list = this.c;
        return ((((iHashCode + (list == null ? 0 : list.hashCode())) * 31) + this.d) * 31) + (this.e ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MultiLoraTemplateItem(personNum=");
        sb.append(this.a);
        sb.append(", previewImageUrl=");
        sb.append(this.b);
        sb.append(", previewImageUrlList=");
        sb.append(this.c);
        sb.append(", generateTime=");
        sb.append(this.d);
        sb.append(", isAsync=");
        sb.append(this.e);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.a);
        dest.writeString(this.b);
        dest.writeStringList(this.c);
        dest.writeInt(this.d);
        dest.writeInt(this.e ? 1 : 0);
    }

    public MultiLoraTemplateItem(int i, int i2, String previewImageUrl, boolean z, List list) {
        Intrinsics.checkNotNullParameter(previewImageUrl, "previewImageUrl");
        this.a = i;
        this.b = previewImageUrl;
        this.c = list;
        this.d = i2;
        this.e = z;
    }
}
