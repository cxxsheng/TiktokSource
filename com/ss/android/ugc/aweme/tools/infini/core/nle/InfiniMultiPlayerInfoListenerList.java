package com.ss.android.ugc.aweme.tools.infini.core.nle;

import X.InterfaceC741680SwN;
import X.InterfaceC767380Twj;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class InfiniMultiPlayerInfoListenerList extends CopyOnWriteArrayList<InterfaceC767380Twj> implements InterfaceC767380Twj {
    public /* bridge */ int getSize() {
        return super.size();
    }

    @Override // java.util.concurrent.CopyOnWriteArrayList, java.util.List, java.util.Collection
    public final /* bridge */ int size() {
        return getSize();
    }

    public /* bridge */ boolean contains(InterfaceC767380Twj interfaceC767380Twj) {
        return super.contains((Object) interfaceC767380Twj);
    }

    public /* bridge */ int indexOf(InterfaceC767380Twj interfaceC767380Twj) {
        return super.indexOf((Object) interfaceC767380Twj);
    }

    public /* bridge */ int lastIndexOf(InterfaceC767380Twj interfaceC767380Twj) {
        return super.lastIndexOf((Object) interfaceC767380Twj);
    }

    public /* bridge */ boolean remove(InterfaceC767380Twj interfaceC767380Twj) {
        return super.remove((Object) interfaceC767380Twj);
    }

    public /* bridge */ InterfaceC767380Twj removeAt(int i) {
        return remove(i);
    }

    @Override // java.util.concurrent.CopyOnWriteArrayList, java.util.List, java.util.Collection
    public final /* bridge */ boolean contains(Object obj) {
        if (obj != null && !(obj instanceof InterfaceC767380Twj)) {
            return false;
        }
        return contains((InterfaceC767380Twj) obj);
    }

    @Override // java.util.concurrent.CopyOnWriteArrayList, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj != null && !(obj instanceof InterfaceC767380Twj)) {
            return -1;
        }
        return indexOf((InterfaceC767380Twj) obj);
    }

    @Override // java.util.concurrent.CopyOnWriteArrayList, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj != null && !(obj instanceof InterfaceC767380Twj)) {
            return -1;
        }
        return lastIndexOf((InterfaceC767380Twj) obj);
    }

    @Override // java.util.concurrent.CopyOnWriteArrayList, java.util.List
    public final /* bridge */ InterfaceC767380Twj remove(int i) {
        return removeAt(i);
    }

    @Override // X.InterfaceC767380Twj
    public void onPlayerEnd(InterfaceC741680SwN pack) {
        Intrinsics.checkNotNullParameter(pack, "pack");
        Iterator<InterfaceC767380Twj> it = iterator();
        while (it.hasNext()) {
            it.next().onPlayerEnd(pack);
        }
    }

    @Override // X.InterfaceC767380Twj
    public void onPlayerPause(InterfaceC741680SwN pack) {
        Intrinsics.checkNotNullParameter(pack, "pack");
        Iterator<InterfaceC767380Twj> it = iterator();
        while (it.hasNext()) {
            it.next().onPlayerPause(pack);
        }
    }

    @Override // X.InterfaceC767380Twj
    public void onPlayerPrepared(InterfaceC741680SwN pack) {
        Intrinsics.checkNotNullParameter(pack, "pack");
        Iterator<InterfaceC767380Twj> it = iterator();
        while (it.hasNext()) {
            it.next().onPlayerPrepared(pack);
        }
    }

    @Override // X.InterfaceC767380Twj
    public void onPlayerReleased(InterfaceC741680SwN pack) {
        Intrinsics.checkNotNullParameter(pack, "pack");
        Iterator<InterfaceC767380Twj> it = iterator();
        while (it.hasNext()) {
            it.next().onPlayerReleased(pack);
        }
    }

    @Override // X.InterfaceC767380Twj
    public void onPlayerStart(InterfaceC741680SwN pack) {
        Intrinsics.checkNotNullParameter(pack, "pack");
        Iterator<InterfaceC767380Twj> it = iterator();
        while (it.hasNext()) {
            it.next().onPlayerStart(pack);
        }
    }

    @Override // java.util.concurrent.CopyOnWriteArrayList, java.util.List, java.util.Collection
    public final /* bridge */ boolean remove(Object obj) {
        if (obj != null && !(obj instanceof InterfaceC767380Twj)) {
            return false;
        }
        return remove((InterfaceC767380Twj) obj);
    }
}
