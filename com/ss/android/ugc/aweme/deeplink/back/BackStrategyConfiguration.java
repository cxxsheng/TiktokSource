package com.ss.android.ugc.aweme.deeplink.back;

import X.C1252740iaz;
import java.util.ArrayList;

/* loaded from: classes21.dex */
public final class BackStrategyConfiguration extends ArrayList<C1252740iaz> {
    public /* bridge */ int getSize() {
        return super.size();
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ int size() {
        return getSize();
    }

    public /* bridge */ boolean contains(C1252740iaz c1252740iaz) {
        return super.contains((Object) c1252740iaz);
    }

    public /* bridge */ int indexOf(C1252740iaz c1252740iaz) {
        return super.indexOf((Object) c1252740iaz);
    }

    public /* bridge */ int lastIndexOf(C1252740iaz c1252740iaz) {
        return super.lastIndexOf((Object) c1252740iaz);
    }

    public /* bridge */ boolean remove(C1252740iaz c1252740iaz) {
        return super.remove((Object) c1252740iaz);
    }

    public /* bridge */ C1252740iaz removeAt(int i) {
        return remove(i);
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (!(obj instanceof C1252740iaz)) {
            return false;
        }
        return contains((C1252740iaz) obj);
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (!(obj instanceof C1252740iaz)) {
            return -1;
        }
        return indexOf((C1252740iaz) obj);
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (!(obj instanceof C1252740iaz)) {
            return -1;
        }
        return lastIndexOf((C1252740iaz) obj);
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final /* bridge */ C1252740iaz remove(int i) {
        return removeAt(i);
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean remove(Object obj) {
        if (!(obj instanceof C1252740iaz)) {
            return false;
        }
        return remove((C1252740iaz) obj);
    }
}
