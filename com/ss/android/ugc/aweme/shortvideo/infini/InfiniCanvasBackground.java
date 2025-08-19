package com.ss.android.ugc.aweme.shortvideo.infini;

import X.C761350Tn0;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniCanvasBackground;
import com.ss.android.ugc.aweme.shortvideo.infini.draft.CCG;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class InfiniCanvasBackground implements Parcelable, Serializable {

    @CCG(draftName = "end_color", owner = "zhaoleihe")
    public final int endColor;

    @CCG(draftName = "file_path", owner = "zhaoleihe")
    public final String filePath;

    @CCG(draftName = "from", owner = "zhaoleihe")
    public final String from;

    @CCG(draftName = "start_color", owner = "zhaoleihe")
    public final int startColor;

    @CCG(draftName = "type", owner = "zhaoleihe")
    public final int type;
    public static final C761350Tn0 Companion = new C761350Tn0();
    public static final Parcelable.Creator<InfiniCanvasBackground> CREATOR = new Parcelable.Creator<InfiniCanvasBackground>() { // from class: X.0Tmz
        @Override // android.os.Parcelable.Creator
        public final InfiniCanvasBackground[] newArray(int i) {
            return new InfiniCanvasBackground[i];
        }

        @Override // android.os.Parcelable.Creator
        public final InfiniCanvasBackground createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new InfiniCanvasBackground(parcel.readInt(), parcel.readString(), parcel.readInt(), parcel.readInt(), parcel.readString());
        }
    };

    public final InfiniCanvasBackground copy(int i, String str, int i2, int i3, String str2) {
        return new InfiniCanvasBackground(i, str, i2, i3, str2);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InfiniCanvasBackground(type=");
        sb.append(this.type);
        sb.append(", filePath=");
        sb.append(this.filePath);
        sb.append(", startColor=");
        sb.append(this.startColor);
        sb.append(", endColor=");
        sb.append(this.endColor);
        sb.append(", from=");
        sb.append(this.from);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.type);
        dest.writeString(this.filePath);
        dest.writeInt(this.startColor);
        dest.writeInt(this.endColor);
        dest.writeString(this.from);
    }

    public final int getEndColor() {
        return this.endColor;
    }

    public final String getFilePath() {
        return this.filePath;
    }

    public final String getFrom() {
        return this.from;
    }

    public final int getStartColor() {
        return this.startColor;
    }

    public final int getType() {
        return this.type;
    }

    public int hashCode() {
        int iHashCode;
        int i = this.type * 31;
        String str = this.filePath;
        if (str != null) {
            iHashCode = str.hashCode();
        } else {
            iHashCode = 0;
        }
        return ((((i + iHashCode) * 31) + this.startColor) * 31) + this.endColor;
    }

    public boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(InfiniCanvasBackground.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.infini.InfiniCanvasBackground");
        InfiniCanvasBackground infiniCanvasBackground = (InfiniCanvasBackground) obj;
        int i = this.type;
        if (i != infiniCanvasBackground.type) {
            return false;
        }
        if (i != 0) {
            if (i != 2) {
                if (i != 3) {
                    return true;
                }
                return Intrinsics.areEqual(this.filePath, infiniCanvasBackground.filePath);
            }
            if (this.startColor == infiniCanvasBackground.startColor && this.endColor == infiniCanvasBackground.endColor) {
                return true;
            }
            return false;
        }
        if (this.startColor == infiniCanvasBackground.startColor) {
            return true;
        }
        return false;
    }

    public InfiniCanvasBackground(int i, String str, int i2, int i3, String str2) {
        this.type = i;
        this.filePath = str;
        this.startColor = i2;
        this.endColor = i3;
        this.from = str2;
    }
}
