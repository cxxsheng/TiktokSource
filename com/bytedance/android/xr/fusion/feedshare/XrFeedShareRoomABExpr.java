package com.bytedance.android.xr.fusion.feedshare;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;

@ABKey("voip_feed_share_room_ab_map")
/* loaded from: classes31.dex */
public final class XrFeedShareRoomABExpr {

    @Group(isDefault = true, value = "对照组")
    public static final XrFeedShareRoomConfig LIZ = new XrFeedShareRoomConfig();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(133));
    public static final boolean LIZJ;
    public static final boolean LIZLLL;
    public static final boolean LJ;
    public static final boolean LJFF;

    public static XrFeedShareRoomConfig LIZ() {
        return (XrFeedShareRoomConfig) LIZIZ.getValue();
    }

    static {
        XrFeedShareRoomConfig xrFeedShareRoomConfigLIZ;
        boolean z;
        boolean z2;
        boolean z3;
        Integer supportLongVideoDetailEntrance;
        Integer supportLongVideoScroll;
        Integer supportLongVideoTab;
        Integer supportPhotos;
        XrFeedShareRoomConfig xrFeedShareRoomConfigLIZ2 = LIZ();
        boolean z4 = true;
        if ((xrFeedShareRoomConfigLIZ2 != null && (supportPhotos = xrFeedShareRoomConfigLIZ2.getSupportPhotos()) != null && supportPhotos.intValue() == 1) || (xrFeedShareRoomConfigLIZ = LIZ()) == null || xrFeedShareRoomConfigLIZ.getSupportPhotos() == null) {
            z = true;
        } else {
            z = false;
        }
        LIZJ = z;
        XrFeedShareRoomConfig xrFeedShareRoomConfigLIZ3 = LIZ();
        if (xrFeedShareRoomConfigLIZ3 != null && (supportLongVideoTab = xrFeedShareRoomConfigLIZ3.getSupportLongVideoTab()) != null && supportLongVideoTab.intValue() == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        LIZLLL = z2;
        XrFeedShareRoomConfig xrFeedShareRoomConfigLIZ4 = LIZ();
        if (xrFeedShareRoomConfigLIZ4 != null && (supportLongVideoScroll = xrFeedShareRoomConfigLIZ4.getSupportLongVideoScroll()) != null && supportLongVideoScroll.intValue() == 1) {
            z3 = true;
        } else {
            z3 = false;
        }
        LJ = z3;
        XrFeedShareRoomConfig xrFeedShareRoomConfigLIZ5 = LIZ();
        if (xrFeedShareRoomConfigLIZ5 == null || (supportLongVideoDetailEntrance = xrFeedShareRoomConfigLIZ5.getSupportLongVideoDetailEntrance()) == null || supportLongVideoDetailEntrance.intValue() != 1) {
            z4 = false;
        }
        LJFF = z4;
    }
}
