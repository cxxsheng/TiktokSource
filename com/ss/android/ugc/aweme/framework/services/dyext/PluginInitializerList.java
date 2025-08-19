package com.ss.android.ugc.aweme.framework.services.dyext;

import com.ss.android.ugc.aweme.framework.services.dyext.api.IPluginInitializer;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Deprecated;

@Deprecated(message = "use com.ss.android.ugc.aweme.plugin.PluginDeclareImpl")
/* loaded from: classes47.dex */
public final class PluginInitializerList extends CopyOnWriteArrayList<IPluginInitializer> {
    public volatile boolean isInit;
    public volatile boolean isInitStarted;

    public final boolean isInit() {
        return this.isInit;
    }

    public final boolean isInitStarted() {
        return this.isInitStarted;
    }

    public /* bridge */ int getSize() {
        return super.size();
    }

    @Override // java.util.concurrent.CopyOnWriteArrayList, java.util.List, java.util.Collection
    public final /* bridge */ int size() {
        return getSize();
    }

    public final void setInit(boolean z) {
        this.isInit = z;
    }

    public final void setInitStarted(boolean z) {
        this.isInitStarted = z;
    }

    public /* bridge */ boolean contains(IPluginInitializer iPluginInitializer) {
        return super.contains((Object) iPluginInitializer);
    }

    public /* bridge */ int indexOf(IPluginInitializer iPluginInitializer) {
        return super.indexOf((Object) iPluginInitializer);
    }

    public /* bridge */ int lastIndexOf(IPluginInitializer iPluginInitializer) {
        return super.lastIndexOf((Object) iPluginInitializer);
    }

    public /* bridge */ boolean remove(IPluginInitializer iPluginInitializer) {
        return super.remove((Object) iPluginInitializer);
    }

    public /* bridge */ IPluginInitializer removeAt(int i) {
        return remove(i);
    }

    @Override // java.util.concurrent.CopyOnWriteArrayList, java.util.List, java.util.Collection
    public final /* bridge */ boolean contains(Object obj) {
        if (obj != null && !(obj instanceof IPluginInitializer)) {
            return false;
        }
        return contains((IPluginInitializer) obj);
    }

    @Override // java.util.concurrent.CopyOnWriteArrayList, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj != null && !(obj instanceof IPluginInitializer)) {
            return -1;
        }
        return indexOf((IPluginInitializer) obj);
    }

    @Override // java.util.concurrent.CopyOnWriteArrayList, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj != null && !(obj instanceof IPluginInitializer)) {
            return -1;
        }
        return lastIndexOf((IPluginInitializer) obj);
    }

    @Override // java.util.concurrent.CopyOnWriteArrayList, java.util.List
    public final /* bridge */ IPluginInitializer remove(int i) {
        return removeAt(i);
    }

    @Override // java.util.concurrent.CopyOnWriteArrayList, java.util.List, java.util.Collection
    public final /* bridge */ boolean remove(Object obj) {
        if (obj != null && !(obj instanceof IPluginInitializer)) {
            return false;
        }
        return remove((IPluginInitializer) obj);
    }
}
