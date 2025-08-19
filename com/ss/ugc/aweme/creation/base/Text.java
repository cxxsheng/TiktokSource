package com.ss.ugc.aweme.creation.base;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creation.base.Text;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public class Text implements Parcelable, Serializable {
    public static final Parcelable.Creator<Text> CREATOR = new Parcelable.Creator<Text>() { // from class: X.0Flg
        @Override // android.os.Parcelable.Creator
        public final Text[] newArray(int i) {
            return new Text[i];
        }

        @Override // android.os.Parcelable.Creator
        public final Text createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            int i = parcel.readInt();
            ArrayList arrayList = new ArrayList(i);
            for (int i2 = 0; i2 != i; i2++) {
                arrayList.add(parcel.readParcelable(Text.class.getClassLoader()));
            }
            return new Text(string, string2, arrayList);
        }
    };

    @SerializedName("body")
    public String body;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public List<TextExtra> extra;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.title);
        dest.writeString(this.body);
        List<TextExtra> list = this.extra;
        dest.writeInt(list.size());
        Iterator<TextExtra> it = list.iterator();
        while (it.hasNext()) {
            dest.writeParcelable(it.next(), i);
        }
    }

    public final String getBody() {
        return this.body;
    }

    public final List<TextExtra> getExtra() {
        return this.extra;
    }

    public final String getTitle() {
        return this.title;
    }

    public Text() {
        this(null, null, new ArrayList());
    }

    public final void setBody(String str) {
        this.body = str;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public final void setExtra(List<TextExtra> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.extra = list;
    }

    public Text(String str, String str2, List<TextExtra> extra) {
        Intrinsics.checkNotNullParameter(extra, "extra");
        this.title = str;
        this.body = str2;
        this.extra = extra;
    }
}
