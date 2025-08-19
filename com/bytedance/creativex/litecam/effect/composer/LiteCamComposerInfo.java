package com.bytedance.creativex.litecam.effect.composer;

import X.C1374620llZ;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.creativex.litecam.effect.composer.LiteCamComposerInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes24.dex */
public final class LiteCamComposerInfo implements Parcelable {
    public static final C1374620llZ CREATOR = new Parcelable.Creator<LiteCamComposerInfo>() { // from class: X.0llZ
        @Override // android.os.Parcelable.Creator
        public final LiteCamComposerInfo[] newArray(int i) {
            return new LiteCamComposerInfo[i];
        }

        @Override // android.os.Parcelable.Creator
        public final LiteCamComposerInfo createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            Intrinsics.checkNotNull(string);
            String string2 = parcel.readString();
            Intrinsics.checkNotNull(string2);
            String string3 = parcel.readString();
            Intrinsics.checkNotNull(string3);
            return new LiteCamComposerInfo(string, string2, string3);
        }
    };
    public final String a;
    public final String b;
    public final String c;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final int hashCode() {
        return (((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiteCamComposerInfo(nodePath=");
        sb.append(this.a);
        sb.append(", extra=");
        sb.append(this.b);
        sb.append(", effectId=");
        sb.append(this.c);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof LiteCamComposerInfo) {
            LiteCamComposerInfo liteCamComposerInfo = (LiteCamComposerInfo) obj;
            if (Intrinsics.areEqual(this.a, liteCamComposerInfo.a)) {
                return true;
            }
            List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) this.a, new String[]{Constants.COLON_SEPARATOR}, false, 0, 6, (Object) null);
            List listSplit$default2 = StringsKt__StringsKt.split$default((CharSequence) liteCamComposerInfo.a, new String[]{Constants.COLON_SEPARATOR}, false, 0, 6, (Object) null);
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

    public LiteCamComposerInfo(String nodePath, String extra, String effectId) {
        Intrinsics.checkNotNullParameter(nodePath, "nodePath");
        Intrinsics.checkNotNullParameter(extra, "extra");
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        this.a = nodePath;
        this.b = extra;
        this.c = effectId;
    }
}
