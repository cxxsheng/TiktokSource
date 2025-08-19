package com.ss.android.ugc.aweme.socialnotice.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.socialnotice.bean.NoticeConfigStruct;
import com.ss.android.ugc.aweme.socialnotice.bean.NoticeOptionsStruct;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class NoticeConfigStruct implements Parcelable {
    public static final Parcelable.Creator<NoticeConfigStruct> CREATOR = new Parcelable.Creator<NoticeConfigStruct>() { // from class: X.0zyP
        @Override // android.os.Parcelable.Creator
        public final NoticeConfigStruct[] newArray(int i) {
            return new NoticeConfigStruct[i];
        }

        @Override // android.os.Parcelable.Creator
        public final NoticeConfigStruct createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            int i = parcel.readInt();
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i2 = parcel.readInt();
                arrayList = new ArrayList(i2);
                for (int i3 = 0; i3 != i2; i3++) {
                    arrayList.add(NoticeOptionsStruct.CREATOR.createFromParcel(parcel));
                }
            }
            return new NoticeConfigStruct(string, string2, i, arrayList);
        }
    };

    @SerializedName("key")
    public String a;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String b;

    @SerializedName("select_value")
    public int c;

    @SerializedName("option_list")
    public List<NoticeOptionsStruct> d;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.a);
        dest.writeString(this.b);
        dest.writeInt(this.c);
        List<NoticeOptionsStruct> list = this.d;
        if (list == null) {
            dest.writeInt(0);
            return;
        }
        dest.writeInt(1);
        dest.writeInt(list.size());
        Iterator<NoticeOptionsStruct> it = list.iterator();
        while (it.hasNext()) {
            it.next().writeToParcel(dest, i);
        }
    }

    public final List<NoticeOptionsStruct> LIZ() {
        return this.d;
    }

    public final int LIZIZ() {
        return this.c;
    }

    public final String LIZJ() {
        return this.b;
    }

    public final String getKey() {
        return this.a;
    }

    public NoticeConfigStruct() {
        this(null, null, 0, null);
    }

    public final void LIZLLL(int i) {
        this.c = i;
    }

    public NoticeConfigStruct(String str, String str2, int i, List<NoticeOptionsStruct> list) {
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = list;
    }
}
