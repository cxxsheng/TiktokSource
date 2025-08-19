package com.ss.android.ugc.aweme.services.composer.common;

import android.os.Parcel;
import android.os.Parcelable;
import java.io.Serializable;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class StartPage implements Parcelable, Serializable {
    public String page;
    public static final PageName PageName = new PageName();
    public static final Parcelable.Creator<StartPage> CREATOR = new Creator();

    public static final class Creator implements Parcelable.Creator<StartPage> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final StartPage createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new StartPage(parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final StartPage[] newArray(int i) {
            return new StartPage[i];
        }
    }

    public static final class PageName {
        @Deprecated(message = "已在editor中集中处理，留着做兼容")
        public static /* synthetic */ void getRICH_TEXT$annotations() {
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.page);
    }

    public final String getPage() {
        return this.page;
    }

    public StartPage() {
        this(null);
    }

    public final void setPage(String str) {
        this.page = str;
    }

    public StartPage(String str) {
        this.page = str;
    }
}
