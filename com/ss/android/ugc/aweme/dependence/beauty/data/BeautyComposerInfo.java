package com.ss.android.ugc.aweme.dependence.beauty.data;

import X.C705640RfL;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.dependence.beauty.data.BeautyComposerInfo;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes9.dex */
public final class BeautyComposerInfo implements Parcelable {
    public static final C705640RfL CREATOR = new Parcelable.Creator<BeautyComposerInfo>() { // from class: X.0RfL
        @Override // android.os.Parcelable.Creator
        public final BeautyComposerInfo[] newArray(int i) {
            return new BeautyComposerInfo[i];
        }

        @Override // android.os.Parcelable.Creator
        public final BeautyComposerInfo createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String str = "";
            if (string == null) {
                string = "";
            }
            String string2 = parcel.readString();
            if (string2 == null) {
                string2 = "";
            }
            String string3 = parcel.readString();
            if (string3 == null) {
                string3 = "";
            }
            String string4 = parcel.readString();
            if (string4 != null) {
                str = string4;
            }
            return new BeautyComposerInfo(string, string2, string3, str);
        }
    };
    public final String a;
    public final String b;
    public final String c;
    public final String d;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final int hashCode() {
        return (((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BeautyComposerInfo(nodePath=");
        sb.append(this.a);
        sb.append(", extra=");
        sb.append(this.b);
        sb.append(", effectId=");
        sb.append(this.c);
        sb.append(", resourceId=");
        sb.append(this.d);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof BeautyComposerInfo) {
            BeautyComposerInfo beautyComposerInfo = (BeautyComposerInfo) obj;
            if (Intrinsics.areEqual(this.a, beautyComposerInfo.a)) {
                return true;
            }
            List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) this.a, new String[]{Constants.COLON_SEPARATOR}, false, 0, 6, (Object) null);
            List listSplit$default2 = StringsKt__StringsKt.split$default((CharSequence) beautyComposerInfo.a, new String[]{Constants.COLON_SEPARATOR}, false, 0, 6, (Object) null);
            if (listSplit$default.size() >= 2 && listSplit$default2.size() >= 2 && Intrinsics.areEqual(listSplit$default.get(0), listSplit$default2.get(0)) && Intrinsics.areEqual(listSplit$default.get(1), listSplit$default2.get(1))) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeString(this.a);
        parcel.writeString(this.b);
        parcel.writeString(this.c);
        parcel.writeString(this.d);
    }

    public /* synthetic */ BeautyComposerInfo(String str, String str2, String str3) {
        this(str, str2, str3, "");
    }

    public BeautyComposerInfo(String nodePath, String extra, String effectId, String resourceId) {
        Intrinsics.checkNotNullParameter(nodePath, "nodePath");
        Intrinsics.checkNotNullParameter(extra, "extra");
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        Intrinsics.checkNotNullParameter(resourceId, "resourceId");
        this.a = nodePath;
        this.b = extra;
        this.c = effectId;
        this.d = resourceId;
    }
}
