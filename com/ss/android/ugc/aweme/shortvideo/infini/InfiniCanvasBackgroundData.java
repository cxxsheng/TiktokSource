package com.ss.android.ugc.aweme.shortvideo.infini;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniCanvasBackground;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniCanvasBackgroundData;
import com.ss.android.ugc.aweme.shortvideo.infini.draft.CCG;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class InfiniCanvasBackgroundData implements Parcelable, Serializable {
    public static final Parcelable.Creator<InfiniCanvasBackgroundData> CREATOR = new Parcelable.Creator<InfiniCanvasBackgroundData>() { // from class: X.0QTq
        @Override // android.os.Parcelable.Creator
        public final InfiniCanvasBackgroundData[] newArray(int i) {
            return new InfiniCanvasBackgroundData[i];
        }

        @Override // android.os.Parcelable.Creator
        public final InfiniCanvasBackgroundData createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i = parcel.readInt();
                arrayList = new ArrayList(i);
                for (int i2 = 0; i2 != i; i2++) {
                    arrayList.add(InfiniCanvasBackground.CREATOR.createFromParcel(parcel));
                }
            }
            return new InfiniCanvasBackgroundData(arrayList, parcel.readInt(), parcel.readLong(), (Pair) parcel.readSerializable());
        }
    };

    @CCG(draftName = "actionTime", owner = "zhaoleihe")
    public long actionTime;

    @CCG(draftName = "curIndex", owner = "zhaoleihe")
    public int curIndex;

    @CCG(draftName = "list", owner = "zhaoleihe")
    public List<InfiniCanvasBackground> list;

    @CCG(draftName = "pick_color", owner = "zhaoleihe")
    public Pair<Integer, Integer> pickColor;

    public final InfiniCanvasBackgroundData copy(List<InfiniCanvasBackground> list, int i, long j, Pair<Integer, Integer> pair) {
        return new InfiniCanvasBackgroundData(list, i, j, pair);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InfiniCanvasBackgroundData)) {
            return false;
        }
        InfiniCanvasBackgroundData infiniCanvasBackgroundData = (InfiniCanvasBackgroundData) obj;
        return Intrinsics.areEqual(this.list, infiniCanvasBackgroundData.list) && this.curIndex == infiniCanvasBackgroundData.curIndex && this.actionTime == infiniCanvasBackgroundData.actionTime && Intrinsics.areEqual(this.pickColor, infiniCanvasBackgroundData.pickColor);
    }

    public int hashCode() {
        List<InfiniCanvasBackground> list = this.list;
        int iHashCode = (((list == null ? 0 : list.hashCode()) * 31) + this.curIndex) * 31;
        long j = this.actionTime;
        int i = (iHashCode + ((int) (j ^ (j >>> 32)))) * 31;
        Pair<Integer, Integer> pair = this.pickColor;
        return i + (pair != null ? pair.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InfiniCanvasBackgroundData(list=");
        sb.append(this.list);
        sb.append(", curIndex=");
        sb.append(this.curIndex);
        sb.append(", actionTime=");
        sb.append(this.actionTime);
        sb.append(", pickColor=");
        sb.append(this.pickColor);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        List<InfiniCanvasBackground> list = this.list;
        if (list == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list.size());
            Iterator<InfiniCanvasBackground> it = list.iterator();
            while (it.hasNext()) {
                it.next().writeToParcel(dest, i);
            }
        }
        dest.writeInt(this.curIndex);
        dest.writeLong(this.actionTime);
        dest.writeSerializable(this.pickColor);
    }

    public final long getActionTime() {
        return this.actionTime;
    }

    public final int getCurIndex() {
        return this.curIndex;
    }

    public final List<InfiniCanvasBackground> getList() {
        return this.list;
    }

    public final Pair<Integer, Integer> getPickColor() {
        return this.pickColor;
    }

    public InfiniCanvasBackgroundData() {
        this(null, 0, 0L, null);
    }

    public final void setActionTime(long j) {
        this.actionTime = j;
    }

    public final void setCurIndex(int i) {
        this.curIndex = i;
    }

    public final void setList(List<InfiniCanvasBackground> list) {
        this.list = list;
    }

    public final void setPickColor(Pair<Integer, Integer> pair) {
        this.pickColor = pair;
    }

    public InfiniCanvasBackgroundData(List<InfiniCanvasBackground> list, int i, long j, Pair<Integer, Integer> pair) {
        this.list = list;
        this.curIndex = i;
        this.actionTime = j;
        this.pickColor = pair;
    }
}
