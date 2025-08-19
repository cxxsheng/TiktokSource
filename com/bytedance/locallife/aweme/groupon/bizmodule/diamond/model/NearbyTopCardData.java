package com.bytedance.locallife.aweme.groupon.bizmodule.diamond.model;

import java.util.ArrayList;

/* loaded from: classes34.dex */
public final class NearbyTopCardData extends ArrayList<NearbyTopCardDataItem> {
    public /* bridge */ int getSize() {
        return super.size();
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ int size() {
        return getSize();
    }

    public /* bridge */ boolean contains(NearbyTopCardDataItem nearbyTopCardDataItem) {
        return super.contains((Object) nearbyTopCardDataItem);
    }

    public /* bridge */ int indexOf(NearbyTopCardDataItem nearbyTopCardDataItem) {
        return super.indexOf((Object) nearbyTopCardDataItem);
    }

    public /* bridge */ int lastIndexOf(NearbyTopCardDataItem nearbyTopCardDataItem) {
        return super.lastIndexOf((Object) nearbyTopCardDataItem);
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final /* bridge */ NearbyTopCardDataItem remove(int i) {
        return removeAt(i);
    }

    public /* bridge */ NearbyTopCardDataItem removeAt(int i) {
        return remove(i);
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (!(obj instanceof NearbyTopCardDataItem)) {
            return false;
        }
        return contains((NearbyTopCardDataItem) obj);
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (!(obj instanceof NearbyTopCardDataItem)) {
            return -1;
        }
        return indexOf((NearbyTopCardDataItem) obj);
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (!(obj instanceof NearbyTopCardDataItem)) {
            return -1;
        }
        return lastIndexOf((NearbyTopCardDataItem) obj);
    }

    public /* bridge */ boolean remove(NearbyTopCardDataItem nearbyTopCardDataItem) {
        return super.remove((Object) nearbyTopCardDataItem);
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean remove(Object obj) {
        if (!(obj instanceof NearbyTopCardDataItem)) {
            return false;
        }
        return remove((NearbyTopCardDataItem) obj);
    }
}
