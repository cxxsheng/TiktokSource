package com.bytedance.android.livesdkapi.service;

import X.InterfaceC279550Aqk;
import X.InterfaceC279730Ar2;
import android.os.Handler;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.service.MultiTabRoomCache;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.xtab.singlefeed.LiveHomeTabComponent$listener$1;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class MultiTabRoomCache implements InterfaceC279550Aqk {
    public List<Room> LIZ;
    public final List<InterfaceC279730Ar2> LIZIZ;
    public List<Room> LIZJ;
    public final Lazy LIZLLL;
    public long LJ;
    public String LJFF;
    public final NextLiveData LJI;
    public long LJII;
    public int LJIIIIZZ;
    public int LJIIIZ;
    public boolean LJIIJ;
    public int LJIIJJI;
    public boolean LJIIL;

    @Override // X.InterfaceC279550Aqk
    public final void LJ() {
    }

    @Override // X.InterfaceC279550Aqk
    public final void LJIIJ() {
    }

    @Override // X.InterfaceC279550Aqk
    public final void LJIIJJI() {
        this.LJIIIZ = 0;
    }

    @Override // X.InterfaceC279550Aqk
    public final void setDraw(int i) {
    }

    @Override // X.InterfaceC279550Aqk
    public final String LJFF() {
        return this.LJFF;
    }

    @Override // X.InterfaceC279550Aqk
    public final long LJI() {
        return this.LJ;
    }

    @Override // X.InterfaceC279550Aqk
    public final int getContentCategory() {
        return this.LJIIIZ;
    }

    @Override // X.InterfaceC279550Aqk
    public final MutableLiveData<Integer> getDataUpdate() {
        return this.LJI;
    }

    @Override // X.InterfaceC279550Aqk
    public final List<Room> getPrecessRoomList() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC279550Aqk
    public final List<Room> getRoomList() {
        return this.LIZ;
    }

    @Override // X.InterfaceC279550Aqk
    public final boolean isLandscape() {
        return this.LJIIJ;
    }

    @Override // X.InterfaceC279550Aqk
    public final void onRestoreItem() {
        Iterator it = ((ArrayList) this.LIZIZ).iterator();
        while (it.hasNext()) {
            ((InterfaceC279730Ar2) it.next()).onRestoreItem();
        }
    }

    @Override // X.InterfaceC279550Aqk
    public final void positionChange() {
        if (this.LJIIIIZZ >= 0 && this.LJII >= 0) {
            Iterator it = ((ArrayList) this.LIZIZ).iterator();
            while (it.hasNext()) {
                ((InterfaceC279730Ar2) it.next()).LIZJ(this.LJIIIIZZ, this.LJII);
            }
            this.LJIIIIZZ = -1;
            this.LJII = -1L;
        }
    }

    @Override // X.InterfaceC279550Aqk
    public final void LIZJ(int i) {
        this.LJIIJJI = i;
    }

    @Override // X.InterfaceC279550Aqk
    public final void LJIIIIZZ(boolean z) {
        this.LJIIL = z;
    }

    @Override // X.InterfaceC279550Aqk
    public final void setDrawRoomId(long j) {
        this.LJ = j;
    }

    @Override // X.InterfaceC279550Aqk
    public final void setLandscape(boolean z) {
        this.LJIIJ = z;
    }

    @Override // X.InterfaceC279550Aqk
    public final void LJIIIZ(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LJFF = str;
    }

    @Override // X.InterfaceC279550Aqk
    public final void LJIILJJIL(List<Room> rooms) {
        Intrinsics.checkNotNullParameter(rooms, "rooms");
        this.LIZJ = rooms;
    }

    @Override // X.InterfaceC279550Aqk
    public final void LJII(LiveHomeTabComponent$listener$1 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((ArrayList) this.LIZIZ).add(listener);
    }

    @Override // X.InterfaceC279550Aqk
    public final void LJIIL(LiveHomeTabComponent$listener$1 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((ArrayList) this.LIZIZ).remove(listener);
    }

    @Override // X.InterfaceC279550Aqk
    public final void onStoreItem(Set<String> roomList) {
        Intrinsics.checkNotNullParameter(roomList, "roomList");
        Iterator it = ((ArrayList) this.LIZIZ).iterator();
        while (it.hasNext()) {
            ((InterfaceC279730Ar2) it.next()).onStoreItem(roomList);
        }
    }

    @Override // X.InterfaceC279550Aqk
    public final void removeRoom(long j) {
        Iterator it = ((ArrayList) this.LIZIZ).iterator();
        while (it.hasNext()) {
            ((InterfaceC279730Ar2) it.next()).LIZLLL(j);
        }
    }

    @Override // X.InterfaceC279550Aqk
    public final void triggerLoadMore(int i) {
        Iterator it = ((ArrayList) this.LIZIZ).iterator();
        while (it.hasNext()) {
            ((InterfaceC279730Ar2) it.next()).LIZ();
        }
    }

    public MultiTabRoomCache(String uniqueLabel) {
        Intrinsics.checkNotNullParameter(uniqueLabel, "uniqueLabel");
        this.LIZ = new ArrayList();
        this.LIZIZ = new ArrayList();
        this.LIZJ = new ArrayList();
        this.LIZLLL = LazyKt__LazyJVMKt.lazy((MultiTabRoomCache$uiHandler$2) new Function0<Handler>() { // from class: com.bytedance.android.livesdkapi.service.MultiTabRoomCache$uiHandler$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Handler invoke() {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "MultiTabRoomCache$uiHandler$2_invoke");
                return transmitHandler;
            }
        });
        this.LJFF = "0";
        this.LJI = new NextLiveData();
        this.LJII = -1L;
        this.LJIIIIZZ = -1;
        this.LJIIJJI = -1;
    }

    @Override // X.InterfaceC279550Aqk
    public final void LIZIZ(List<Room> roomList) {
        Intrinsics.checkNotNullParameter(roomList, "roomList");
        this.LIZ = roomList;
        if (this.LJIIJJI > 0 && !this.LJIIL && roomList.size() - this.LJIIJJI > 0) {
            final int size = roomList.size() - this.LJIIJJI;
            final ArrayList arrayList = new ArrayList();
            List<Room> listSubList = roomList.subList(0, size);
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSubList, 10));
            Iterator<T> it = listSubList.iterator();
            while (it.hasNext()) {
                arrayList2.add(Long.valueOf(((Room) it.next()).getRoomId()));
            }
            arrayList.addAll(arrayList2);
            ((Handler) this.LIZLLL.getValue()).post(new Runnable(arrayList, this, size) { // from class: X.08DL
                public CallbackRunnable _d_p;
                public final /* synthetic */ List<Long> a;
                public final /* synthetic */ MultiTabRoomCache b;

                @Override // java.lang.Runnable
                public final void run() {
                    List<Long> list = this.a;
                    MultiTabRoomCache multiTabRoomCache = this.b;
                    Iterator<T> it2 = list.iterator();
                    while (it2.hasNext()) {
                        multiTabRoomCache.removeRoom(((Number) it2.next()).longValue());
                    }
                }
            });
        }
    }

    @Override // X.InterfaceC279550Aqk
    public final void markPositionChange(int i, long j) {
        int i2 = this.LJIIIIZZ;
        this.LJIIIIZZ = i;
        this.LJII = j;
        Iterator it = ((ArrayList) this.LIZIZ).iterator();
        while (it.hasNext()) {
            ((InterfaceC279730Ar2) it.next()).LIZIZ(i2, this.LJII);
        }
    }
}
