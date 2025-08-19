package com.ss.android.ugc.aweme.playlet.model;

import java.util.ArrayList;

/* loaded from: classes28.dex */
public final class InValidList extends ArrayList<RelatedItemTagInfo> {
    public static final InValidList INSTANCE = new InValidList();

    public /* bridge */ int getSize() {
        return super.size();
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ int size() {
        return getSize();
    }

    public /* bridge */ boolean contains(RelatedItemTagInfo relatedItemTagInfo) {
        return super.contains((Object) relatedItemTagInfo);
    }

    public /* bridge */ int indexOf(RelatedItemTagInfo relatedItemTagInfo) {
        return super.indexOf((Object) relatedItemTagInfo);
    }

    public /* bridge */ int lastIndexOf(RelatedItemTagInfo relatedItemTagInfo) {
        return super.lastIndexOf((Object) relatedItemTagInfo);
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final /* bridge */ RelatedItemTagInfo remove(int i) {
        return removeAt(i);
    }

    public /* bridge */ RelatedItemTagInfo removeAt(int i) {
        return remove(i);
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (!(obj instanceof RelatedItemTagInfo)) {
            return false;
        }
        return contains((RelatedItemTagInfo) obj);
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (!(obj instanceof RelatedItemTagInfo)) {
            return -1;
        }
        return indexOf((RelatedItemTagInfo) obj);
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (!(obj instanceof RelatedItemTagInfo)) {
            return -1;
        }
        return lastIndexOf((RelatedItemTagInfo) obj);
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean remove(Object obj) {
        if (!(obj instanceof RelatedItemTagInfo)) {
            return false;
        }
        return remove((RelatedItemTagInfo) obj);
    }

    public /* bridge */ boolean remove(RelatedItemTagInfo relatedItemTagInfo) {
        return super.remove((Object) relatedItemTagInfo);
    }
}
