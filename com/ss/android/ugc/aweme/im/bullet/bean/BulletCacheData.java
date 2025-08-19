package com.ss.android.ugc.aweme.im.bullet.bean;

import X.C1745910vQQ;
import X.C1746000vQZ;
import android.util.LruCache;
import com.ss.android.ugc.aweme.im.bullet.abmock.IMBulletScrollFpsOptimize;
import com.ss.android.ugc.aweme.im.bullet.abmock.ImBulletCardOptions;
import com.ss.android.ugc.aweme.im.bullet.api.IContainerView;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class BulletCacheData {
    public boolean LIZ = true;
    public String LIZIZ = "";
    public final LruCache<String, CopyOnWriteArrayList<IContainerView>> LIZJ;
    public String LIZLLL;
    public String LJ;
    public String LJFF;
    public String LJI;
    public int LJII;
    public int LJIIIIZZ;
    public String LJIIIZ;
    public String LJIIJ;
    public String LJIIJJI;
    public final ConcurrentHashMap<String, Integer> LJIIL;
    public final int LJIILIIL;
    public final Lazy LJIILJJIL;

    public final void setPreLoadIsFull(boolean z) {
    }

    public final String getBundle() {
        return this.LJ;
    }

    public final String getBundleInPool() {
        return this.LJFF;
    }

    public final boolean getCanMob() {
        return this.LIZ;
    }

    public final String getCardTypeInPool() {
        return this.LJI;
    }

    public final String getChannel() {
        return this.LIZLLL;
    }

    public final ConcurrentHashMap<String, Integer> getMsgIdSet() {
        return this.LJIIL;
    }

    public final int getX() {
        return this.LJIILIIL;
    }

    public final int LIZ() {
        return ((Number) this.LJIILJJIL.getValue()).intValue();
    }

    public final LruCache<String, CopyOnWriteArrayList<IContainerView>> getCachedContainerList() {
        String str = this.LIZIZ;
        if (str == null || str.length() == 0) {
            this.LIZIZ = "new_no_scroll";
        }
        return this.LIZJ;
    }

    public final boolean isFull() {
        Map<String, CopyOnWriteArrayList<IContainerView>> mapSnapshot = getCachedContainerList().snapshot();
        Intrinsics.checkNotNullExpressionValue(mapSnapshot, "snapshot(...)");
        Iterator<Map.Entry<String, CopyOnWriteArrayList<IContainerView>>> it = mapSnapshot.entrySet().iterator();
        int size = 0;
        while (it.hasNext()) {
            size += it.next().getValue().size();
        }
        if (size < this.LJIILIIL) {
            return false;
        }
        return true;
    }

    public BulletCacheData() {
        boolean z;
        int iLIZJ;
        IMBulletScrollFpsOptimize.LIZ.getClass();
        Lazy lazy = IMBulletScrollFpsOptimize.LIZJ;
        if (((C1746000vQZ) lazy.getValue()).LIZ() == 1 && ((C1746000vQZ) lazy.getValue()).LIZIZ() == 1) {
            z = true;
        } else {
            z = false;
        }
        int iLIZJ2 = 40;
        if (z) {
            ImBulletCardOptions.LIZ.getClass();
            C1745910vQQ c1745910vQQLIZ = ImBulletCardOptions.LIZ();
            if (c1745910vQQLIZ != null) {
                iLIZJ = c1745910vQQLIZ.LIZJ();
            } else {
                iLIZJ = 40;
            }
        } else {
            iLIZJ = 5;
        }
        this.LIZJ = new LruCache<>(iLIZJ);
        this.LIZLLL = "";
        this.LJ = "";
        this.LJFF = "";
        this.LJI = "";
        this.LJIIIZ = "";
        this.LJIIJ = "";
        this.LJIIJJI = "";
        this.LJIIL = new ConcurrentHashMap<>();
        if (((C1746000vQZ) lazy.getValue()).LIZ() == 1 && ((C1746000vQZ) lazy.getValue()).LIZIZ() == 1) {
            ImBulletCardOptions.LIZ.getClass();
            C1745910vQQ c1745910vQQLIZ2 = ImBulletCardOptions.LIZ();
            if (c1745910vQQLIZ2 != null) {
                iLIZJ2 = c1745910vQQLIZ2.LIZJ();
            }
        } else {
            iLIZJ2 = 5;
        }
        this.LJIILIIL = iLIZJ2;
        this.LJIILJJIL = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(292));
    }

    public final void setBulletCount(int i) {
        this.LJIIIIZZ = i;
    }

    public final void setCanMob(boolean z) {
        this.LIZ = z;
    }

    public final void setCellCount(int i) {
        this.LJII = i;
    }

    public final void setAweType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LJIIJJI = str;
    }

    public final void setBundle(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LJ = str;
    }

    public final void setBundleInPool(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LJFF = str;
    }

    public final void setCardType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LJIIJ = str;
    }

    public final void setCardTypeInPool(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LJI = str;
    }

    public final void setChannel(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LIZLLL = str;
    }

    public final void setMsgType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LJIIIZ = str;
    }
}
