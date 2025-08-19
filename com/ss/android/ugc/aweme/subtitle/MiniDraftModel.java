package com.ss.android.ugc.aweme.subtitle;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.subtitle.Canvas;
import com.ss.android.ugc.aweme.subtitle.MiniDraftModel;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class MiniDraftModel implements Parcelable, Serializable {
    public static final Parcelable.Creator<MiniDraftModel> CREATOR = new Parcelable.Creator<MiniDraftModel>() { // from class: X.0lhX
        @Override // android.os.Parcelable.Creator
        public final MiniDraftModel[] newArray(int i) {
            return new MiniDraftModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final MiniDraftModel createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            Canvas canvas = (Canvas) parcel.readSerializable();
            int i = parcel.readInt();
            ArrayList arrayList2 = null;
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i2 = parcel.readInt();
                arrayList = new ArrayList(i2);
                for (int i3 = 0; i3 != i2; i3++) {
                    arrayList.add(parcel.readSerializable());
                }
            }
            int i4 = parcel.readInt();
            if (parcel.readInt() != 0) {
                int i5 = parcel.readInt();
                arrayList2 = new ArrayList(i5);
                for (int i6 = 0; i6 != i5; i6++) {
                    arrayList2.add(parcel.readSerializable());
                }
            }
            return new MiniDraftModel(canvas, i, arrayList, i4, arrayList2);
        }
    };

    @SerializedName("canvas")
    public final Canvas canvas;

    @SerializedName("duration")
    public final int duration;

    @SerializedName("miniTextTemplates")
    public final List<MiniTextTemplate> miniTextTemplates;

    @SerializedName("targetTrackIndex")
    public final int targetTrackIndex;

    @SerializedName("texts")
    public final List<Text> texts;

    private Object[] getObjects() {
        return new Object[]{this.canvas, Integer.valueOf(this.duration), this.miniTextTemplates, Integer.valueOf(this.targetTrackIndex), this.texts};
    }

    public final MiniDraftModel copy(Canvas canvas, int i, List<MiniTextTemplate> list, int i2, List<Text> list2) {
        return new MiniDraftModel(canvas, i, list, i2, list2);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof MiniDraftModel) {
            return CheckNpe.checkEqual(((MiniDraftModel) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("MiniDraftModel:%s,%s,%s,%s,%s", getObjects());
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeSerializable(this.canvas);
        dest.writeInt(this.duration);
        List<MiniTextTemplate> list = this.miniTextTemplates;
        if (list == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list.size());
            Iterator<MiniTextTemplate> it = list.iterator();
            while (it.hasNext()) {
                dest.writeSerializable(it.next());
            }
        }
        dest.writeInt(this.targetTrackIndex);
        List<Text> list2 = this.texts;
        if (list2 == null) {
            dest.writeInt(0);
            return;
        }
        dest.writeInt(1);
        dest.writeInt(list2.size());
        Iterator<Text> it2 = list2.iterator();
        while (it2.hasNext()) {
            dest.writeSerializable(it2.next());
        }
    }

    public final Canvas getCanvas() {
        return this.canvas;
    }

    public final int getDuration() {
        return this.duration;
    }

    public final List<MiniTextTemplate> getMiniTextTemplates() {
        return this.miniTextTemplates;
    }

    public final int getTargetTrackIndex() {
        return this.targetTrackIndex;
    }

    public final List<Text> getTexts() {
        return this.texts;
    }

    public MiniDraftModel(Canvas canvas, int i, List<MiniTextTemplate> list, int i2, List<Text> list2) {
        this.canvas = canvas;
        this.duration = i;
        this.miniTextTemplates = list;
        this.targetTrackIndex = i2;
        this.texts = list2;
    }
}
