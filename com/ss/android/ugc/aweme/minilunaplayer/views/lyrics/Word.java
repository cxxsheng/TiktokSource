package com.ss.android.ugc.aweme.minilunaplayer.views.lyrics;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.minilunaplayer.views.lyrics.Word;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class Word implements Parcelable {
    public static final Parcelable.Creator<Word> CREATOR = new Parcelable.Creator<Word>() { // from class: X.1Atv
        @Override // android.os.Parcelable.Creator
        public final Word[] newArray(int i) {
            return new Word[i];
        }

        @Override // android.os.Parcelable.Creator
        public final Word createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new Word(parcel.readString(), parcel.readLong(), parcel.readLong());
        }
    };
    public final String a;
    public final long b;
    public final long c;

    public final Object[] LIZ() {
        return new Object[]{this.a, Long.valueOf(this.b), Long.valueOf(this.c)};
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Word) {
            return CheckNpe.checkEqual(((Word) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("Word:%s,%s,%s", LIZ());
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.a);
        dest.writeLong(this.b);
        dest.writeLong(this.c);
    }

    public Word(String content, long j, long j2) {
        Intrinsics.checkNotNullParameter(content, "content");
        this.a = content;
        this.b = j;
        this.c = j2;
    }
}
