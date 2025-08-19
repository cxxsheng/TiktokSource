package com.bytedance.android.xrsdk.api.host;

import X.AnonymousClass1494;
import X.C1815160xE7;
import X.C1815220xED;
import X.C1815270xEI;
import X.C1815280xEJ;
import X.C1815410xEW;
import X.C1815440xEZ;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.bytedance.android.xrsdk.api.host.IXrtcHostFeedShareComponent;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* loaded from: classes31.dex */
public interface IXrFeedShareService {
    void LIZ(Function0 function0, boolean z);

    void LIZIZ(String str);

    boolean LIZJ();

    void LIZLLL();

    boolean LJ();

    Bundle LJFF();

    boolean LJI();

    void LJII(boolean z);

    C1815410xEW LJIIIIZZ();

    void LJIIIZ(C1815280xEJ c1815280xEJ);

    void LJIIJ(String str, Function1 function1, boolean z);

    void LJIIJJI(int i);

    void LJIIL(C1815220xED c1815220xED);

    void LJIILIIL();

    void LJIILJJIL(C1815270xEI c1815270xEI);

    void LJIILL(Fragment fragment, boolean z, IXrtcHostFeedShareComponent.TargetUserType targetUserType, Long l, IXrtcHostFeedShareComponent.ShareFeedStatus shareFeedStatus, boolean z2, boolean z3, int i);

    void LJIILLIIL(boolean z);

    void LJIIZILJ(C1815440xEZ c1815440xEZ);

    AnonymousClass1494 LJIJ(String str, boolean z, C1815160xE7 c1815160xE7, boolean z2);

    void LJIJI(Object obj, Function1<Object, Unit> function1);

    void LJIJJ(String str, String str2);

    void LJIJJLI(Integer num, Integer num2, String str, Function1 function1, boolean z, boolean z2, boolean z3);

    void LJIL(Bundle bundle, C1815160xE7 c1815160xE7, Function2 function2);

    void onSlidingChangeEvent();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes13.dex */
    public static final class XrFeedPanelTabIndex {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ XrFeedPanelTabIndex[] $VALUES;
        public static final XrFeedPanelTabIndex FAVORITE;
        public static final XrFeedPanelTabIndex GAME;
        public static final XrFeedPanelTabIndex LIVE;
        public static final XrFeedPanelTabIndex NOT_USED;
        public static final XrFeedPanelTabIndex PUBLISH;
        public static final XrFeedPanelTabIndex RECOMMEND;
        public static final XrFeedPanelTabIndex THEATER;
        public static final XrFeedPanelTabIndex WATCH_VIDEO;
        public final int value;

        public static EnumEntries<XrFeedPanelTabIndex> getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }

        public static XrFeedPanelTabIndex[] values() {
            return (XrFeedPanelTabIndex[]) $VALUES.clone();
        }

        static {
            XrFeedPanelTabIndex xrFeedPanelTabIndex = new XrFeedPanelTabIndex("NOT_USED", 0, -1);
            NOT_USED = xrFeedPanelTabIndex;
            XrFeedPanelTabIndex xrFeedPanelTabIndex2 = new XrFeedPanelTabIndex("RECOMMEND", 1, 1);
            RECOMMEND = xrFeedPanelTabIndex2;
            XrFeedPanelTabIndex xrFeedPanelTabIndex3 = new XrFeedPanelTabIndex("LIVE", 2, 6);
            LIVE = xrFeedPanelTabIndex3;
            XrFeedPanelTabIndex xrFeedPanelTabIndex4 = new XrFeedPanelTabIndex("PUBLISH", 3, 2);
            PUBLISH = xrFeedPanelTabIndex4;
            XrFeedPanelTabIndex xrFeedPanelTabIndex5 = new XrFeedPanelTabIndex("FAVORITE", 4, 3);
            FAVORITE = xrFeedPanelTabIndex5;
            XrFeedPanelTabIndex xrFeedPanelTabIndex6 = new XrFeedPanelTabIndex("WATCH_VIDEO", 5, 8);
            WATCH_VIDEO = xrFeedPanelTabIndex6;
            XrFeedPanelTabIndex xrFeedPanelTabIndex7 = new XrFeedPanelTabIndex("THEATER", 6, 9);
            THEATER = xrFeedPanelTabIndex7;
            XrFeedPanelTabIndex xrFeedPanelTabIndex8 = new XrFeedPanelTabIndex("GAME", 7, 10);
            GAME = xrFeedPanelTabIndex8;
            XrFeedPanelTabIndex[] xrFeedPanelTabIndexArr = {xrFeedPanelTabIndex, xrFeedPanelTabIndex2, xrFeedPanelTabIndex3, xrFeedPanelTabIndex4, xrFeedPanelTabIndex5, xrFeedPanelTabIndex6, xrFeedPanelTabIndex7, xrFeedPanelTabIndex8};
            $VALUES = xrFeedPanelTabIndexArr;
            $ENTRIES = EnumEntriesKt.enumEntries(xrFeedPanelTabIndexArr);
        }

        public static XrFeedPanelTabIndex valueOf(String str) {
            return (XrFeedPanelTabIndex) Enum.valueOf(XrFeedPanelTabIndex.class, str);
        }

        public XrFeedPanelTabIndex(String str, int i, int i2) {
            this.value = i2;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes13.dex */
    public static final class XrFeedShareRoomUpdateAction {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ XrFeedShareRoomUpdateAction[] $VALUES;
        public static final XrFeedShareRoomUpdateAction JOIN_ROOM;
        public static final XrFeedShareRoomUpdateAction LEAVE_ROOM;
        public static final XrFeedShareRoomUpdateAction NOT_USED;
        public static final XrFeedShareRoomUpdateAction SWITCH_ON_THE_CALL;
        public final int value;

        public static EnumEntries<XrFeedShareRoomUpdateAction> getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }

        public static XrFeedShareRoomUpdateAction[] values() {
            return (XrFeedShareRoomUpdateAction[]) $VALUES.clone();
        }

        static {
            XrFeedShareRoomUpdateAction xrFeedShareRoomUpdateAction = new XrFeedShareRoomUpdateAction("NOT_USED", 0, 0);
            NOT_USED = xrFeedShareRoomUpdateAction;
            XrFeedShareRoomUpdateAction xrFeedShareRoomUpdateAction2 = new XrFeedShareRoomUpdateAction("JOIN_ROOM", 1, 1);
            JOIN_ROOM = xrFeedShareRoomUpdateAction2;
            XrFeedShareRoomUpdateAction xrFeedShareRoomUpdateAction3 = new XrFeedShareRoomUpdateAction("LEAVE_ROOM", 2, 2);
            LEAVE_ROOM = xrFeedShareRoomUpdateAction3;
            XrFeedShareRoomUpdateAction xrFeedShareRoomUpdateAction4 = new XrFeedShareRoomUpdateAction("SWITCH_ON_THE_CALL", 3, 3);
            SWITCH_ON_THE_CALL = xrFeedShareRoomUpdateAction4;
            XrFeedShareRoomUpdateAction[] xrFeedShareRoomUpdateActionArr = {xrFeedShareRoomUpdateAction, xrFeedShareRoomUpdateAction2, xrFeedShareRoomUpdateAction3, xrFeedShareRoomUpdateAction4};
            $VALUES = xrFeedShareRoomUpdateActionArr;
            $ENTRIES = EnumEntriesKt.enumEntries(xrFeedShareRoomUpdateActionArr);
        }

        public static XrFeedShareRoomUpdateAction valueOf(String str) {
            return (XrFeedShareRoomUpdateAction) Enum.valueOf(XrFeedShareRoomUpdateAction.class, str);
        }

        public XrFeedShareRoomUpdateAction(String str, int i, int i2) {
            this.value = i2;
        }
    }
}
