package com.ss.android.ugc.aweme.player.sdk.v3;

import X.C1I0U;
import X.C1I0V;
import X.C1I0X;
import X.InterfaceC20109613fX;
import X.InterfaceC20110413ff;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS412S0000000_52;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes49.dex */
public final class GlobalPlayerHandlerThreadPool implements InterfaceC20109613fX {
    public static final GlobalPlayerHandlerThreadPool LIZIZ = new GlobalPlayerHandlerThreadPool();
    public static final int LIZJ = PlayerSettingCenter.getGlobalPlayThreadPoolSize();
    public static final ConcurrentLinkedQueue<PlayerHandlerThreadWrapper> LIZLLL = new ConcurrentLinkedQueue<>();

    @Override // X.InterfaceC20109613fX
    public final InterfaceC20110413ff LIZIZ(String name) {
        PlayerHandlerThreadWrapper playerHandlerThreadWrapper;
        Intrinsics.checkNotNullParameter(name, "name");
        AFLambdaS412S0000000_52 aFLambdaS412S0000000_52 = AFLambdaS412S0000000_52.get$arr$(59);
        ConcurrentLinkedQueue<PlayerHandlerThreadWrapper> concurrentLinkedQueue = LIZLLL;
        PlayerHandlerThreadWrapper next = null;
        if (concurrentLinkedQueue.size() >= LIZJ || (playerHandlerThreadWrapper = (InterfaceC20110413ff) aFLambdaS412S0000000_52.invoke("N")) == null) {
            Iterator<PlayerHandlerThreadWrapper> it = concurrentLinkedQueue.iterator();
            if (it.hasNext()) {
                next = it.next();
                if (it.hasNext()) {
                    int i = next.d.e;
                    do {
                        PlayerHandlerThreadWrapper next2 = it.next();
                        int i2 = next2.d.e;
                        if (i > i2) {
                            next = next2;
                            i = i2;
                        }
                    } while (it.hasNext());
                }
            }
            playerHandlerThreadWrapper = next;
            if (playerHandlerThreadWrapper == null) {
                playerHandlerThreadWrapper = (InterfaceC20110413ff) aFLambdaS412S0000000_52.invoke("B");
            }
        }
        playerHandlerThreadWrapper.LIZ();
        return playerHandlerThreadWrapper;
    }

    @Override // X.InterfaceC20109613fX
    public final void updateAppState(boolean z) {
        if (z) {
            Iterator<PlayerHandlerThreadWrapper> it = LIZLLL.iterator();
            while (it.hasNext()) {
                C1I0V c1i0v = it.next().d.c;
                if (c1i0v != null) {
                    c1i0v.h.post(new C1I0U(c1i0v));
                }
            }
            return;
        }
        Iterator<PlayerHandlerThreadWrapper> it2 = LIZLLL.iterator();
        while (it2.hasNext()) {
            C1I0V c1i0v2 = it2.next().d.c;
            if (c1i0v2 != null) {
                c1i0v2.h.post(new C1I0X(c1i0v2));
            }
        }
    }

    @Override // X.InterfaceC20109613fX
    public final void LIZ(InterfaceC20110413ff interfaceC20110413ff) {
        if (interfaceC20110413ff != null) {
            interfaceC20110413ff.LIZJ();
        }
        ConcurrentLinkedQueue<PlayerHandlerThreadWrapper> concurrentLinkedQueue = LIZLLL;
        if (concurrentLinkedQueue.size() > LIZJ) {
            ArrayList arrayList = new ArrayList();
            Iterator<PlayerHandlerThreadWrapper> it = concurrentLinkedQueue.iterator();
            while (it.hasNext()) {
                PlayerHandlerThreadWrapper next = it.next();
                if (next.d.e == 0) {
                    arrayList.add(next);
                }
            }
            LIZLLL.removeAll(arrayList);
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                ((PlayerHandlerThreadWrapper) it2.next()).exit();
            }
            List<PlayerHandlerThreadWrapper> list = CollectionsKt___CollectionsKt.toList(LIZLLL);
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            for (PlayerHandlerThreadWrapper playerHandlerThreadWrapper : list) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(playerHandlerThreadWrapper.getName());
                sb.append('#');
                sb.append(playerHandlerThreadWrapper.d.e);
                arrayList2.add(StringBuilderCache.release(sb));
            }
            arrayList2.toString();
        }
    }
}
