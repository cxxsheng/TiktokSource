package com.ss.android.ugc.aweme.editSticker.text.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.editSticker.text.bean.EffectTextBgNinePatch;
import com.ss.android.ugc.aweme.editSticker.text.bean.NinePatchDiv;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class EffectTextBgNinePatch implements Parcelable {
    public static final Parcelable.Creator<EffectTextBgNinePatch> CREATOR = new Parcelable.Creator<EffectTextBgNinePatch>() { // from class: X.0vok
        @Override // android.os.Parcelable.Creator
        public final EffectTextBgNinePatch[] newArray(int i) {
            return new EffectTextBgNinePatch[i];
        }

        @Override // android.os.Parcelable.Creator
        public final EffectTextBgNinePatch createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            int i = parcel.readInt();
            ArrayList arrayList = new ArrayList(i);
            for (int i2 = 0; i2 != i; i2++) {
                arrayList.add(NinePatchDiv.CREATOR.createFromParcel(parcel));
            }
            int i3 = parcel.readInt();
            ArrayList arrayList2 = new ArrayList(i3);
            for (int i4 = 0; i4 != i3; i4++) {
                arrayList2.add(NinePatchDiv.CREATOR.createFromParcel(parcel));
            }
            return new EffectTextBgNinePatch(arrayList, arrayList2, parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt());
        }
    };

    @SerializedName("divX")
    public final List<NinePatchDiv> divX;

    @SerializedName("divY")
    public final List<NinePatchDiv> divY;

    @SerializedName("padding_bottom")
    public final int paddingBottom;

    @SerializedName("padding_left")
    public final int paddingLeft;

    @SerializedName("padding_right")
    public final int paddingRight;

    @SerializedName("padding_top")
    public final int paddingTop;

    private Object[] getObjects() {
        return new Object[]{this.divX, this.divY, Integer.valueOf(this.paddingLeft), Integer.valueOf(this.paddingRight), Integer.valueOf(this.paddingTop), Integer.valueOf(this.paddingBottom)};
    }

    public final EffectTextBgNinePatch copy(List<NinePatchDiv> divX, List<NinePatchDiv> divY, int i, int i2, int i3, int i4) {
        Intrinsics.checkNotNullParameter(divX, "divX");
        Intrinsics.checkNotNullParameter(divY, "divY");
        return new EffectTextBgNinePatch(divX, divY, i, i2, i3, i4);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof EffectTextBgNinePatch) {
            return CheckNpe.checkEqual(((EffectTextBgNinePatch) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("EffectTextBgNinePatch:%s,%s,%s,%s,%s,%s", getObjects());
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        List<NinePatchDiv> list = this.divX;
        dest.writeInt(list.size());
        Iterator<NinePatchDiv> it = list.iterator();
        while (it.hasNext()) {
            it.next().writeToParcel(dest, i);
        }
        List<NinePatchDiv> list2 = this.divY;
        dest.writeInt(list2.size());
        Iterator<NinePatchDiv> it2 = list2.iterator();
        while (it2.hasNext()) {
            it2.next().writeToParcel(dest, i);
        }
        dest.writeInt(this.paddingLeft);
        dest.writeInt(this.paddingRight);
        dest.writeInt(this.paddingTop);
        dest.writeInt(this.paddingBottom);
    }

    public final List<NinePatchDiv> getDivX() {
        return this.divX;
    }

    public final List<NinePatchDiv> getDivY() {
        return this.divY;
    }

    public final int getPaddingBottom() {
        return this.paddingBottom;
    }

    public final int getPaddingLeft() {
        return this.paddingLeft;
    }

    public final int getPaddingRight() {
        return this.paddingRight;
    }

    public final int getPaddingTop() {
        return this.paddingTop;
    }

    public EffectTextBgNinePatch() {
        this(new ArrayList(), new ArrayList(), 0, 0, 0, 0);
    }

    public EffectTextBgNinePatch(List<NinePatchDiv> divX, List<NinePatchDiv> divY, int i, int i2, int i3, int i4) {
        Intrinsics.checkNotNullParameter(divX, "divX");
        Intrinsics.checkNotNullParameter(divY, "divY");
        this.divX = divX;
        this.divY = divY;
        this.paddingLeft = i;
        this.paddingRight = i2;
        this.paddingTop = i3;
        this.paddingBottom = i4;
    }
}
