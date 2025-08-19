package com.bytedance.android.livesdk.vscore_impl.component.tabs;

import X.AnonymousClass0701;
import X.C06FB;
import X.C07JV;
import X.C1809506w6;
import X.C1809606w7;
import X.C1883907Ji;
import X.InterfaceC1554805w7;
import android.content.res.Configuration;
import android.view.View;
import com.bytedance.android.livesdk.vscore_api.tab.MultiTabType;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeExtraInfo;
import com.bytedance.android.livesdkapi.depend.model.live.vs.MultiTab;
import com.bytedance.ies.sdk.widgets.DataCenter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class MultiTabManagerImpl implements InterfaceC1554805w7 {
    public static final MultiTabManagerImpl LIZ = new MultiTabManagerImpl();
    public static final Map<Integer, C06FB> LIZIZ = new LinkedHashMap();
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(372));
    public static final Map<Long, C1809506w6> LIZLLL = new LinkedHashMap();
    public static final Map<Integer, String> LJ = new LinkedHashMap();

    @Override // X.InterfaceC1554805w7
    public final void LIZ() {
    }

    public final void LJ() {
        ((LinkedHashMap) LIZLLL).clear();
    }

    public final void LIZLLL() {
        ((LinkedHashMap) LIZIZ).clear();
        ((LinkedHashMap) LIZLLL).clear();
    }

    public final C06FB LJIIJ(DataCenter dataCenter) {
        if (dataCenter == null) {
            return null;
        }
        int iHashCode = dataCenter.hashCode();
        return (C06FB) ((LinkedHashMap) LIZIZ).get(Integer.valueOf(iHashCode));
    }

    public static int LIZJ(IRoom iRoom) {
        EpisodeExtraInfo episodeExtraInfoLIZ;
        MultiTab multiTab;
        List<MultiTab.TabItem> validTabs;
        if (iRoom == null || (episodeExtraInfoLIZ = C1883907Ji.LIZ(iRoom)) == null || (multiTab = episodeExtraInfoLIZ.multiTab) == null || (validTabs = multiTab.getValidTabs()) == null) {
            return 0;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : validTabs) {
            if (((MultiTab.TabItem) obj).getTabType() == 3) {
                arrayList.add(obj);
            }
        }
        return arrayList.size();
    }

    public static MultiTab.TabItem LJFF(IRoom iRoom) {
        EpisodeExtraInfo episodeExtraInfoLIZ;
        MultiTab multiTab;
        List<MultiTab.TabItem> validTabs;
        Object obj = null;
        if (iRoom == null || (episodeExtraInfoLIZ = C1883907Ji.LIZ(iRoom)) == null || (multiTab = episodeExtraInfoLIZ.multiTab) == null || (validTabs = multiTab.getValidTabs()) == null) {
            return null;
        }
        Iterator<T> it = validTabs.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (((MultiTab.TabItem) next).getTabId() == MultiTabType.PUBLIC_INTERACT_TAB.getTabId()) {
                obj = next;
                break;
            }
        }
        return (MultiTab.TabItem) obj;
    }

    public final boolean LJIIJJI(DataCenter dataCenter) {
        IRoom iRoomLJ;
        EpisodeExtraInfo episodeExtraInfoLIZ;
        MultiTab multiTab;
        List<MultiTab.TabItem> validTabs;
        if (LJI(dataCenter) && dataCenter != null && (iRoomLJ = C1883907Ji.LJ(dataCenter)) != null && (episodeExtraInfoLIZ = C1883907Ji.LIZ(iRoomLJ)) != null && (multiTab = episodeExtraInfoLIZ.multiTab) != null && (validTabs = multiTab.getValidTabs()) != null) {
            Iterator<T> it = validTabs.iterator();
            while (it.hasNext()) {
                MultiTab.Bubble bubble = ((MultiTab.TabItem) it.next()).getBubble();
                if (bubble != null && bubble.getSwitch() == 1) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean LJII(DataCenter dataCenter) {
        C07JV c07jvLJIJI;
        IRoom iRoomRoom;
        EpisodeExtraInfo episodeExtraInfoLIZ;
        MultiTab multiTab;
        if (!((Boolean) LIZJ.getValue()).booleanValue() || (c07jvLJIJI = AnonymousClass0701.LJIJI(dataCenter, null)) == null) {
            return false;
        }
        if (dataCenter == null || (iRoomRoom = C1883907Ji.LJ(dataCenter)) == null) {
            iRoomRoom = c07jvLJIJI.room();
        }
        if (iRoomRoom == null || !iRoomRoom.isMergeVSRoom() || (episodeExtraInfoLIZ = C1883907Ji.LIZ(iRoomRoom)) == null || (multiTab = episodeExtraInfoLIZ.multiTab) == null || multiTab.getValidTabs() == null || LIZJ(iRoomRoom) < 1 || LJFF(iRoomRoom) == null) {
            return false;
        }
        return true;
    }

    public final boolean LJI(DataCenter dataCenter) {
        C07JV c07jvLJIJI;
        IRoom iRoomRoom;
        EpisodeExtraInfo episodeExtraInfoLIZ;
        MultiTab multiTab;
        boolean z = false;
        if (!((Boolean) LIZJ.getValue()).booleanValue() || (c07jvLJIJI = AnonymousClass0701.LJIJI(dataCenter, null)) == null) {
            return false;
        }
        if ((dataCenter == null || (iRoomRoom = C1883907Ji.LJ(dataCenter)) == null) && (iRoomRoom = c07jvLJIJI.room()) == null) {
            return false;
        }
        Boolean boolLLJJIJIIJIL = c07jvLJIJI.LLJJIJIIJIL();
        Map<Long, C1809506w6> map = LIZLLL;
        if (map.containsKey(Long.valueOf(iRoomRoom.getId()))) {
            Object obj = ((LinkedHashMap) map).get(Long.valueOf(iRoomRoom.getId()));
            Intrinsics.checkNotNull(obj);
            C1809506w6 c1809506w6 = (C1809506w6) obj;
            if (Intrinsics.areEqual(Boolean.valueOf(c1809506w6.LIZIZ), boolLLJJIJIIJIL)) {
                return c1809506w6.LIZ;
            }
        }
        if (iRoomRoom.isMergeVSRoom() && (episodeExtraInfoLIZ = C1883907Ji.LIZ(iRoomRoom)) != null && (multiTab = episodeExtraInfoLIZ.multiTab) != null && multiTab.getValidTabs() != null) {
            if (LIZJ(iRoomRoom) >= 1 && LJFF(iRoomRoom) != null && !Intrinsics.areEqual(boolLLJJIJIIJIL, Boolean.TRUE)) {
                z = true;
            }
            map.put(Long.valueOf(iRoomRoom.getId()), new C1809506w6(z, Intrinsics.areEqual(boolLLJJIJIIJIL, Boolean.TRUE)));
            return z;
        }
        map.put(Long.valueOf(iRoomRoom.getId()), new C1809506w6(false, Intrinsics.areEqual(boolLLJJIJIIJIL, Boolean.TRUE)));
        return false;
    }

    public final void LIZIZ(View view, Configuration config) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(config, "config");
        C1809606w7.LIZ(view, config);
    }

    public final boolean LJIIIZ(long j, DataCenter dataCenter) {
        IRoom iRoomLJ;
        EpisodeExtraInfo episodeExtraInfoLIZ;
        MultiTab multiTab;
        List<MultiTab.TabItem> validTabs;
        if (dataCenter != null && (iRoomLJ = C1883907Ji.LJ(dataCenter)) != null && (episodeExtraInfoLIZ = C1883907Ji.LIZ(iRoomLJ)) != null && (multiTab = episodeExtraInfoLIZ.multiTab) != null && (validTabs = multiTab.getValidTabs()) != null) {
            for (Object obj : validTabs) {
                if (((MultiTab.TabItem) obj).getTabId() == j) {
                    if (obj != null) {
                        return true;
                    }
                    return false;
                }
            }
            return false;
        }
        return false;
    }

    public final boolean LJIIIIZZ(Room room, boolean z) {
        EpisodeExtraInfo episodeExtraInfoLIZ;
        MultiTab multiTab;
        List<MultiTab.TabItem> validTabs;
        if (room == null || !room.isMergeVSRoom() || (episodeExtraInfoLIZ = C1883907Ji.LIZ(room)) == null || (multiTab = episodeExtraInfoLIZ.multiTab) == null || (validTabs = multiTab.getValidTabs()) == null || LIZJ(room) < 1 || LJFF(room) == null || z) {
            return false;
        }
        if (!(validTabs instanceof Collection) || !validTabs.isEmpty()) {
            Iterator<T> it = validTabs.iterator();
            while (it.hasNext()) {
                if (((MultiTab.TabItem) it.next()).getTabId() == MultiTabType.CHANNEL_CHAT_TAB.getTabId()) {
                    return false;
                }
            }
        }
        return true;
    }
}
