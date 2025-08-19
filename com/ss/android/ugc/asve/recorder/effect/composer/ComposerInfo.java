package com.ss.android.ugc.asve.recorder.effect.composer;

import X.C706310RgQ;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.asve.recorder.effect.composer.ComposerInfo;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes9.dex */
public final class ComposerInfo implements Parcelable {
    public static final C706310RgQ CREATOR = new Parcelable.Creator<ComposerInfo>() { // from class: X.0RgQ
        @Override // android.os.Parcelable.Creator
        public final ComposerInfo[] newArray(int i) {
            return new ComposerInfo[i];
        }

        @Override // android.os.Parcelable.Creator
        public final ComposerInfo createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            Intrinsics.checkNotNull(string);
            String string2 = parcel.readString();
            Intrinsics.checkNotNull(string2);
            String string3 = parcel.readString();
            Intrinsics.checkNotNull(string3);
            return new ComposerInfo(string, string2, string3, null, 8);
        }
    };
    public String a;
    public final String b;
    public final String c;
    public final String d;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final int hashCode() {
        int iHashCode = ((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31;
        String str = this.d;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ComposerInfo(nodePath=");
        sb.append(this.a);
        sb.append(", extra=");
        sb.append(this.b);
        sb.append(", effectId=");
        sb.append(this.c);
        sb.append(", key=");
        sb.append(this.d);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getEffectId() {
        return this.c;
    }

    public final String getExtra() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ComposerInfo) {
            ComposerInfo composerInfo = (ComposerInfo) obj;
            if (Intrinsics.areEqual(this.a, composerInfo.a)) {
                return true;
            }
            List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) this.a, new String[]{Constants.COLON_SEPARATOR}, false, 0, 6, (Object) null);
            List listSplit$default2 = StringsKt__StringsKt.split$default((CharSequence) composerInfo.a, new String[]{Constants.COLON_SEPARATOR}, false, 0, 6, (Object) null);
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
    }

    public ComposerInfo(String nodePath, String extra, String effectId, String str) {
        Intrinsics.checkNotNullParameter(nodePath, "nodePath");
        Intrinsics.checkNotNullParameter(extra, "extra");
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        this.a = nodePath;
        this.b = extra;
        this.c = effectId;
        this.d = str;
    }

    public /* synthetic */ ComposerInfo(String str, String str2, String str3, String str4, int i) {
        this(str, str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? "" : str4);
    }
}
