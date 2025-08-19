package com.ss.android.ugc.aweme.ml.video.panel.model;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.ml.video.panel.model.EpisodePanelEnterParams;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class EpisodePanelEnterParams implements QModel, Parcelable {
    public static final Parcelable.Creator<EpisodePanelEnterParams> CREATOR = new Parcelable.Creator<EpisodePanelEnterParams>() { // from class: X.0XIB
        @Override // android.os.Parcelable.Creator
        public final EpisodePanelEnterParams[] newArray(int i) {
            return new EpisodePanelEnterParams[i];
        }

        @Override // android.os.Parcelable.Creator
        public final EpisodePanelEnterParams createFromParcel(Parcel parcel) {
            boolean z;
            boolean z2;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            CharSequence charSequence = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
            String string = parcel.readString();
            String string2 = parcel.readString();
            int i = parcel.readInt();
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            int i2 = parcel.readInt();
            LinkedHashMap linkedHashMap = new LinkedHashMap(i2);
            for (int i3 = 0; i3 != i2; i3++) {
                linkedHashMap.put(parcel.readString(), parcel.readString());
            }
            if (parcel.readInt() != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            return new EpisodePanelEnterParams(charSequence, string, string2, i, z, linkedHashMap, z2);
        }
    };
    public final CharSequence a;
    public final String b;
    public final String c;
    public final int d;
    public final boolean e;
    public final Map<String, String> f;
    public final boolean g;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.model.QModel
    public final int modelType() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        TextUtils.writeToParcel(this.a, dest, i);
        dest.writeString(this.b);
        dest.writeString(this.c);
        dest.writeInt(this.d);
        dest.writeInt(this.e ? 1 : 0);
        Map<String, String> map = this.f;
        dest.writeInt(map.size());
        for (Map.Entry<String, String> entry : map.entrySet()) {
            dest.writeString(entry.getKey());
            dest.writeString(entry.getValue());
        }
        dest.writeInt(this.g ? 1 : 0);
    }

    public EpisodePanelEnterParams(CharSequence title, String albumId, String aid, int i, boolean z, Map<String, String> extra, boolean z2) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(albumId, "albumId");
        Intrinsics.checkNotNullParameter(aid, "aid");
        Intrinsics.checkNotNullParameter(extra, "extra");
        this.a = title;
        this.b = albumId;
        this.c = aid;
        this.d = i;
        this.e = z;
        this.f = extra;
        this.g = z2;
    }

    public /* synthetic */ EpisodePanelEnterParams(CharSequence charSequence, String str, String str2, int i, boolean z, Map map, boolean z2, int i2) {
        this(charSequence, str, str2, (i2 & 8) != 0 ? 0 : i, (i2 & 16) != 0 ? false : z, (i2 & 32) != 0 ? MapsKt__MapsKt.emptyMap() : map, (i2 & 64) != 0 ? false : z2);
    }
}
