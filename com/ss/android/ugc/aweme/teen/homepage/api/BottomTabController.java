package com.ss.android.ugc.aweme.teen.homepage.api;

import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class BottomTabController {
    public static final BottomTabController INSTANCE = new BottomTabController();
    public static final ArrayList<OnTabSelectedChange> LIZ = new ArrayList<>();
    public static String LIZIZ = "";
    public static boolean LIZJ = true;
    public static String LIZLLL;
    public static String LJ;

    public final boolean getChangeTabWithoutJumpOtherChannel() {
        return LIZJ;
    }

    public final String getCurrentTabID() {
        return LIZIZ;
    }

    public final String getNormalEnterMethod() {
        return LIZLLL;
    }

    public final String getTargetChannelId() {
        return LJ;
    }

    public final void setChangeTabWithoutJumpOtherChannel(boolean z) {
        LIZJ = z;
    }

    public final void setNormalEnterMethod(String str) {
        LIZLLL = str;
    }

    public final void setTargetChannelId(String str) {
        LJ = str;
    }

    public final void registerObservers(OnTabSelectedChange listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        LIZ.add(listener);
    }

    public final void unregisterObservers(OnTabSelectedChange listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ArrayList<OnTabSelectedChange> arrayList = LIZ;
        if (arrayList.contains(listener)) {
            arrayList.remove(listener);
        }
    }

    public final void notifyTabSelectedChange(String previousTabID, String currentTabID) {
        Intrinsics.checkNotNullParameter(previousTabID, "previousTabID");
        Intrinsics.checkNotNullParameter(currentTabID, "currentTabID");
        LIZIZ = currentTabID;
        Iterator<OnTabSelectedChange> it = LIZ.iterator();
        while (it.hasNext()) {
            it.next().onTabSelectedChange(previousTabID, currentTabID);
        }
    }
}
