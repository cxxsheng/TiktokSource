package com.bytedance.android.livesdkapi.service;

import X.InterfaceC2267101Dhh;
import X.InterfaceC279550Aqk;
import X.InterfaceC279730Ar2;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.ss.android.ugc.aweme.xtab.singlefeed.LiveHomeTabComponent$listener$1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes52.dex */
public final class XTabRoomCacheService implements InterfaceC2267101Dhh {
    public static long LIZLLL;
    public static boolean LJI;
    public static boolean LJII;
    public static boolean LJIIJ;
    public static boolean LJIIJJI;
    public static int LJIILJJIL;
    public static boolean LJIILL;
    public static final XTabRoomCacheService INSTANCE = new XTabRoomCacheService();
    public static List<Room> LIZ = new ArrayList();
    public static final List<InterfaceC279730Ar2> LIZIZ = new ArrayList();
    public static List<Room> LIZJ = new ArrayList();
    public static String LJ = "0";
    public static final NextLiveData LJFF = new NextLiveData();
    public static String LJIIIIZZ = "";
    public static String LJIIIZ = "";
    public static long LJIIL = -1;
    public static int LJIILIIL = -1;
    public static final Map<String, InterfaceC279550Aqk> LJIILLIIL = new LinkedHashMap();

    @Override // X.InterfaceC279550Aqk
    public final void LIZJ(int i) {
    }

    @Override // X.InterfaceC279550Aqk
    public final void LJ() {
    }

    @Override // X.InterfaceC279550Aqk
    public final void LJIIIIZZ(boolean z) {
    }

    @Override // X.InterfaceC279550Aqk
    public final void LJIIJ() {
    }

    @Override // X.InterfaceC279550Aqk
    public final void LJIIJJI() {
        LJIILJJIL = 0;
    }

    @Override // X.InterfaceC279550Aqk
    public void setDraw(int i) {
    }

    @Override // X.InterfaceC2267101Dhh
    public final boolean LIZ() {
        return LJI;
    }

    @Override // X.InterfaceC2267101Dhh
    public final boolean LIZLLL() {
        return LJII;
    }

    @Override // X.InterfaceC279550Aqk
    public final String LJFF() {
        return LJ;
    }

    @Override // X.InterfaceC279550Aqk
    public final long LJI() {
        return LIZLLL;
    }

    @Override // X.InterfaceC2267101Dhh
    public final boolean LJIILIIL() {
        return LJIIJ;
    }

    @Override // X.InterfaceC279550Aqk
    public int getContentCategory() {
        return LJIILJJIL;
    }

    @Override // X.InterfaceC279550Aqk
    public MutableLiveData<Integer> getDataUpdate() {
        return LJFF;
    }

    @Override // X.InterfaceC2267101Dhh
    public final String getEnterFromMerge() {
        return LJIIIIZZ;
    }

    @Override // X.InterfaceC2267101Dhh
    public final String getEnterMethod() {
        return LJIIIZ;
    }

    @Override // X.InterfaceC279550Aqk
    public List<Room> getPrecessRoomList() {
        return LIZJ;
    }

    @Override // X.InterfaceC279550Aqk
    public List<Room> getRoomList() {
        return LIZ;
    }

    @Override // X.InterfaceC279550Aqk
    public boolean isLandscape() {
        return LJIILL;
    }

    @Override // X.InterfaceC279550Aqk
    public void onRestoreItem() {
        Iterator it = ((ArrayList) LIZIZ).iterator();
        while (it.hasNext()) {
            ((InterfaceC279730Ar2) it.next()).onRestoreItem();
        }
    }

    @Override // X.InterfaceC279550Aqk
    public void positionChange() {
        if (LJIILIIL >= 0 && LJIIL >= 0) {
            Iterator it = ((ArrayList) LIZIZ).iterator();
            while (it.hasNext()) {
                ((InterfaceC279730Ar2) it.next()).LIZJ(LJIILIIL, LJIIL);
            }
            LJIILIIL = -1;
            LJIIL = -1L;
        }
    }

    @Override // X.InterfaceC279550Aqk
    public void setDrawRoomId(long j) {
        LIZLLL = j;
    }

    @Override // X.InterfaceC2267101Dhh
    public void setEnterFromMerge(String str) {
        LJIIIIZZ = str;
    }

    @Override // X.InterfaceC2267101Dhh
    public void setEnterMethod(String str) {
        LJIIIZ = str;
    }

    @Override // X.InterfaceC2267101Dhh
    public void setFromFinish(boolean z) {
        LJII = z;
    }

    @Override // X.InterfaceC2267101Dhh
    public void setLanding(boolean z) {
        LJI = z;
    }

    @Override // X.InterfaceC279550Aqk
    public void setLandscape(boolean z) {
        LJIILL = z;
    }

    @Override // X.InterfaceC2267101Dhh
    public void setPushLanding(boolean z) {
        LJIIJ = z;
    }

    @Override // X.InterfaceC279550Aqk
    public final void LIZIZ(List<Room> roomList) {
        Intrinsics.checkNotNullParameter(roomList, "roomList");
        LIZ = roomList;
    }

    @Override // X.InterfaceC279550Aqk
    public final void LJIIIZ(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        LJ = str;
    }

    @Override // X.InterfaceC279550Aqk
    public final void LJIILJJIL(List<Room> rooms) {
        Intrinsics.checkNotNullParameter(rooms, "rooms");
        LIZJ = rooms;
    }

    @Override // X.InterfaceC279550Aqk
    public final void LJII(LiveHomeTabComponent$listener$1 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((ArrayList) LIZIZ).add(listener);
    }

    @Override // X.InterfaceC279550Aqk
    public final void LJIIL(LiveHomeTabComponent$listener$1 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((ArrayList) LIZIZ).remove(listener);
    }

    public static InterfaceC279550Aqk LJIILL(String uniqueLabel) {
        Intrinsics.checkNotNullParameter(uniqueLabel, "uniqueLabel");
        Map<String, InterfaceC279550Aqk> map = LJIILLIIL;
        InterfaceC279550Aqk interfaceC279550Aqk = (InterfaceC279550Aqk) ((LinkedHashMap) map).get(uniqueLabel);
        if (interfaceC279550Aqk != null) {
            return interfaceC279550Aqk;
        }
        MultiTabRoomCache multiTabRoomCache = new MultiTabRoomCache(uniqueLabel);
        map.put(uniqueLabel, multiTabRoomCache);
        return multiTabRoomCache;
    }

    @JvmStatic
    public static final boolean LJIILLIIL(String str) {
        if (str == null || !(!StringsKt__StringsKt.isBlank(str)) || Intrinsics.areEqual(str, "undefine")) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC279550Aqk
    public void onStoreItem(Set<String> roomList) {
        Intrinsics.checkNotNullParameter(roomList, "roomList");
        Iterator it = ((ArrayList) LIZIZ).iterator();
        while (it.hasNext()) {
            ((InterfaceC279730Ar2) it.next()).onStoreItem(roomList);
        }
    }

    @Override // X.InterfaceC279550Aqk
    public void removeRoom(long j) {
        Iterator it = ((ArrayList) LIZIZ).iterator();
        while (it.hasNext()) {
            ((InterfaceC279730Ar2) it.next()).LIZLLL(j);
        }
    }

    @Override // X.InterfaceC279550Aqk
    public void triggerLoadMore(int i) {
        Iterator it = ((ArrayList) LIZIZ).iterator();
        while (it.hasNext()) {
            ((InterfaceC279730Ar2) it.next()).LIZ();
        }
    }

    @Override // X.InterfaceC279550Aqk
    public void markPositionChange(int i, long j) {
        int i2 = LJIILIIL;
        LJIILIIL = i;
        LJIIL = j;
        Iterator it = ((ArrayList) LIZIZ).iterator();
        while (it.hasNext()) {
            ((InterfaceC279730Ar2) it.next()).LIZIZ(i2, LJIIL);
        }
    }
}
