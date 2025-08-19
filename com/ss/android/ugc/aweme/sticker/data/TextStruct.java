package com.ss.android.ugc.aweme.sticker.data;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.sticker.data.CreateAnchorInfo;
import com.ss.android.ugc.aweme.sticker.data.TextStruct;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class TextStruct implements Parcelable {
    public static final Parcelable.Creator<TextStruct> CREATOR = new Parcelable.Creator<TextStruct>() { // from class: X.0TER
        @Override // android.os.Parcelable.Creator
        public final TextStruct[] newArray(int i) {
            return new TextStruct[i];
        }

        @Override // android.os.Parcelable.Creator
        public final TextStruct createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            int i = parcel.readInt();
            ArrayList arrayList = new ArrayList(i);
            for (int i2 = 0; i2 != i; i2++) {
                arrayList.add(CreateAnchorInfo.CREATOR.createFromParcel(parcel));
            }
            return new TextStruct(arrayList);
        }
    };

    @SerializedName("anchors")
    public final List<CreateAnchorInfo> anchors;

    private Object[] getObjects() {
        return new Object[]{this.anchors};
    }

    public final TextStruct copy(List<CreateAnchorInfo> anchors) {
        Intrinsics.checkNotNullParameter(anchors, "anchors");
        return new TextStruct(anchors);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof TextStruct) {
            return CheckNpe.checkEqual(((TextStruct) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("TextStruct:%s", getObjects());
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        List<CreateAnchorInfo> list = this.anchors;
        dest.writeInt(list.size());
        Iterator<CreateAnchorInfo> it = list.iterator();
        while (it.hasNext()) {
            it.next().writeToParcel(dest, i);
        }
    }

    public final List<CreateAnchorInfo> getAnchors() {
        return this.anchors;
    }

    public TextStruct() {
        this(new ArrayList());
    }

    public TextStruct(List<CreateAnchorInfo> anchors) {
        Intrinsics.checkNotNullParameter(anchors, "anchors");
        this.anchors = anchors;
    }
}
