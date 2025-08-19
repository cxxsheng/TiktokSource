package com.ss.android.ugc.aweme.shortvideo;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.LiveDuetParam;
import com.ss.android.ugc.tools.utils.FileAdapterUtils;
import java.io.File;
import java.io.FilenameFilter;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes9.dex */
public final class LiveDuetParam implements Parcelable {
    public static final Parcelable.Creator<LiveDuetParam> CREATOR = new Parcelable.Creator<LiveDuetParam>() { // from class: X.0RYa
        @Override // android.os.Parcelable.Creator
        public final LiveDuetParam[] newArray(int i) {
            return new LiveDuetParam[i];
        }

        @Override // android.os.Parcelable.Creator
        public final LiveDuetParam createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new LiveDuetParam(parcel.readString());
        }
    };
    public final String a;
    public File[] b;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof LiveDuetParam) && Intrinsics.areEqual(this.a, ((LiveDuetParam) obj).a);
    }

    public final int hashCode() {
        String str = this.a;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveDuetParam(picPath=");
        sb.append(this.a);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.a);
    }

    public LiveDuetParam() {
        this(null);
    }

    public final File[] LIZ() {
        File[] fileArr = this.b;
        if (fileArr != null) {
            return fileArr;
        }
        String str = this.a;
        if (str != null) {
            File file = new File(str);
            if (file.isDirectory()) {
                File[] fileArrListFiles = file.listFiles(new FilenameFilter() { // from class: X.0epl
                    @Override // java.io.FilenameFilter
                    public final boolean accept(File file2, String str2) {
                        Intrinsics.checkNotNull(str2);
                        if (!StringsKt__StringsJVMKt.startsWith$default(str2, "Picture", false, 2, null)) {
                            return false;
                        }
                        String strSubstring = str2.substring(7);
                        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                        if (!new Regex("[0-9]+.*").matches(strSubstring)) {
                            return false;
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(file2.getPath());
                        sb.append(File.separator);
                        sb.append(str2);
                        if (!FileAdapterUtils.LJIJ(StringBuilderCache.release(sb), true)) {
                            return false;
                        }
                        return true;
                    }
                });
                Intrinsics.checkNotNullExpressionValue(fileArrListFiles, "listFiles(...)");
                return (File[]) ArraysKt___ArraysKt.sortedArray(fileArrListFiles);
            }
            return null;
        }
        return null;
    }

    public LiveDuetParam(String str) {
        this.a = str;
    }
}
