package com.tt.miniapp.report.timeline;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class TLPointCache {
    public ArrayList<TLPoint> mNotClearList;
    public final ArrayList<TLPoint> mTLPointList = new ArrayList<>();

    public final void clear() {
        synchronized (this.mTLPointList) {
            this.mTLPointList.clear();
        }
    }

    public final List<TLPoint> getPoints() {
        ArrayList arrayList;
        synchronized (this.mTLPointList) {
            arrayList = new ArrayList();
            ArrayList<TLPoint> arrayList2 = this.mNotClearList;
            if (arrayList2 != null) {
                arrayList.addAll(arrayList2);
            }
            arrayList.addAll(this.mTLPointList);
        }
        return arrayList;
    }

    public final void addNoClearPoint(TLPoint point) {
        Intrinsics.checkNotNullParameter(point, "point");
        synchronized (this) {
            ArrayList<TLPoint> arrayList = this.mNotClearList;
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                this.mNotClearList = arrayList;
            }
            arrayList.add(point);
        }
    }

    public final void addPoint(TLPoint point) {
        Intrinsics.checkNotNullParameter(point, "point");
        synchronized (this.mTLPointList) {
            this.mTLPointList.add(point);
        }
    }
}
