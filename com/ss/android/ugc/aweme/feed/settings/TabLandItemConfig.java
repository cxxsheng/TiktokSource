package com.ss.android.ugc.aweme.feed.settings;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.settings.TabLandItemConfig;
import com.ss.android.ugc.aweme.utils.AbstractParcelableAdapter;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes36.dex */
public final class TabLandItemConfig extends AbstractParcelableAdapter {
    public static final Parcelable.Creator<TabLandItemConfig> CREATOR = new Parcelable.Creator<TabLandItemConfig>() { // from class: X.13K0
        @Override // android.os.Parcelable.Creator
        public final TabLandItemConfig[] newArray(int i) {
            return new TabLandItemConfig[i];
        }

        @Override // android.os.Parcelable.Creator
        public final TabLandItemConfig createFromParcel(Parcel source) {
            Intrinsics.checkNotNullParameter(source, "source");
            return new TabLandItemConfig(source);
        }
    };

    @SerializedName("tab_id")
    public String a;

    @SerializedName("internal_day")
    public float b;

    @SerializedName("event_type_array")
    public Integer[] c;

    @SerializedName("bottom_bar_type")
    public String[] d;

    @SerializedName("trigger_limit")
    public int e;

    @SerializedName("progress")
    public Integer f;

    @SerializedName("show_frequency_entire_life_cycle")
    public int g;

    @SerializedName("video_duration_progress_limit")
    public Integer h;

    @SerializedName("play_time")
    public Integer i;

    @SerializedName("exit")
    public ExitConfig j;

    @Override // com.ss.android.ugc.aweme.utils.AbstractParcelableAdapter, android.os.Parcelable
    public final int describeContents() {
        return super.describeContents();
    }

    public final String[] LIZ() {
        return this.d;
    }

    public final Integer[] LIZIZ() {
        return this.c;
    }

    public final ExitConfig LIZJ() {
        return this.j;
    }

    public final float LIZLLL() {
        return this.b;
    }

    public final Integer LJ() {
        return this.i;
    }

    public final Integer LJFF() {
        return this.f;
    }

    public final int LJI() {
        return this.g;
    }

    public final String LJII() {
        return this.a;
    }

    public final int LJIIIIZZ() {
        return this.e;
    }

    public final Integer LJIIIZ() {
        return this.h;
    }

    public TabLandItemConfig() {
        this.a = "";
        this.b = 3.0f;
        this.c = new Integer[]{1, 2, 3, 4, 5, 6, 8};
        this.d = new String[]{"trending_page"};
        this.e = 3;
        this.f = 100;
    }

    public final String toString() {
        String string;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TabLandItemConfig(tabId=");
        sb.append(this.a);
        sb.append(", internalDay=");
        sb.append(this.b);
        sb.append(", event_type_array=");
        Integer[] numArr = this.c;
        if (numArr != null) {
            string = Arrays.toString(numArr);
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        } else {
            string = null;
        }
        sb.append(string);
        sb.append(", trigger_limit=");
        sb.append(this.e);
        sb.append(", progress=");
        sb.append(this.f);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void LJIIJ(String str) {
        this.a = str;
    }

    public TabLandItemConfig(Parcel parcel) {
        String string;
        Integer[] numArr;
        Integer numValueOf;
        Integer numValueOf2;
        Integer numValueOf3;
        this();
        if (this.VALUE_NULL == parcel.readInt()) {
            string = null;
        } else {
            string = parcel.readString();
            Intrinsics.checkNotNull(string);
        }
        this.a = string;
        this.b = parcel.readFloat();
        int i = parcel.readInt();
        if (i == 0) {
            numArr = null;
        } else {
            numArr = new Integer[i];
            for (int i2 = 0; i2 < i; i2++) {
                numArr[i2] = Integer.valueOf(parcel.readInt());
            }
        }
        this.c = numArr;
        this.e = parcel.readInt();
        if (this.VALUE_NULL == parcel.readInt()) {
            numValueOf = null;
        } else {
            numValueOf = Integer.valueOf(parcel.readInt());
        }
        this.f = numValueOf;
        this.g = parcel.readInt();
        if (this.VALUE_NULL == parcel.readInt()) {
            numValueOf2 = null;
        } else {
            numValueOf2 = Integer.valueOf(parcel.readInt());
        }
        this.h = numValueOf2;
        if (this.VALUE_NULL == parcel.readInt()) {
            numValueOf3 = null;
        } else {
            numValueOf3 = Integer.valueOf(parcel.readInt());
        }
        this.i = numValueOf3;
        this.j = this.VALUE_NULL != parcel.readInt() ? ExitConfig.CREATOR.createFromParcel(parcel) : null;
    }

    @Override // com.ss.android.ugc.aweme.utils.AbstractParcelableAdapter, android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        int i2;
        int length;
        int i3;
        int i4;
        int i5;
        int i6;
        Intrinsics.checkNotNullParameter(dest, "dest");
        String str = this.a;
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            i2 = this.VALUE_NON_NULL;
        } else {
            i2 = this.VALUE_NULL;
        }
        dest.writeInt(i2);
        if (this.VALUE_NON_NULL == i2) {
            Intrinsics.checkNotNull(str);
            dest.writeString(str);
        }
        dest.writeFloat(this.b);
        Integer[] numArr = this.c;
        if (numArr != null) {
            length = numArr.length;
        } else {
            length = 0;
        }
        dest.writeInt(length);
        if (length > 0) {
            Intrinsics.checkNotNull(numArr);
            for (Integer num : numArr) {
                dest.writeInt(num.intValue());
            }
        }
        dest.writeInt(this.e);
        Integer num2 = this.f;
        if (num2 == null) {
            i3 = this.VALUE_NULL;
        } else {
            i3 = this.VALUE_NON_NULL;
        }
        dest.writeInt(i3);
        if (this.VALUE_NON_NULL == i3) {
            Intrinsics.checkNotNull(num2);
            dest.writeInt(num2.intValue());
        }
        dest.writeInt(this.g);
        Integer num3 = this.h;
        if (num3 == null) {
            i4 = this.VALUE_NULL;
        } else {
            i4 = this.VALUE_NON_NULL;
        }
        dest.writeInt(i4);
        if (this.VALUE_NON_NULL == i4) {
            Intrinsics.checkNotNull(num3);
            dest.writeInt(num3.intValue());
        }
        Integer num4 = this.i;
        if (num4 == null) {
            i5 = this.VALUE_NULL;
        } else {
            i5 = this.VALUE_NON_NULL;
        }
        dest.writeInt(i5);
        if (this.VALUE_NON_NULL == i5) {
            Intrinsics.checkNotNull(num4);
            dest.writeInt(num4.intValue());
        }
        ExitConfig exitConfig = this.j;
        if (exitConfig == null) {
            i6 = this.VALUE_NULL;
        } else {
            i6 = this.VALUE_NON_NULL;
        }
        dest.writeInt(i6);
        if (this.VALUE_NON_NULL == i6) {
            Intrinsics.checkNotNull(exitConfig);
            exitConfig.writeToParcel(dest, 0);
        }
    }
}
