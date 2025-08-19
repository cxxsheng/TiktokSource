package com.ss.ugc.live.sdk.platform;

import X.AbstractC2257061DFt;
import X.C1408970mey;
import X.C1602880rhj;
import X.C1DGQ;
import X.C1DGR;
import X.C1DGX;
import X.C1DH2;
import X.C1DHK;
import X.C2257091DFw;
import X.C2257191DGg;
import X.C2257201DGh;
import X.C2257211DGi;
import X.C2257311DGs;
import X.C2257331DGu;
import X.InterfaceC202425142i;
import X.InterfaceC2257751DIk;
import X.InterfaceC938860aQj;
import X.InterfaceC944980aab;
import com.bytedance.android.livesdk.livehybrid.middleware.lite.impl.ability.longlink.LiveHybridLiteMessageDecoder;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.WeakContainer;
import com.bytedance.retrofit2.Retrofit;
import com.ss.ugc.live.sdk.message.compress.ZstdDepend;
import com.ss.ugc.live.sdk.message.interfaces.IInterceptor;
import com.ss.ugc.live.sdk.message.interfaces.OnInterceptListener;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageDuplicateListener;
import com.ss.ugc.live.sdk.message.wrsc.IWRDSDecoder;
import com.ss.ugc.live.sdk.message.wrsc.OnRoomDataSyncListener;
import com.ss.ugc.live.sdk.message.wrsc.WRDSConfig;
import com.ss.ugc.live.sdk.message.wrsc.WRDSManager;
import com.ss.ugc.live.sdk.message.wrsc.WRDSMessagePlugin;
import com.ss.ugc.live.sdk.msg.unify.business.UnifyLiveMessageDispatcher;
import com.ss.ugc.live.sdk.platform.bytelink.ByteLinkClient;
import com.ss.ugc.live.sdk.platform.bytelink.data.idl.TenantPublishers;
import com.ss.ugc.live.sdk.platform.imbroadcast.IMBroadcast;
import com.ss.ugc.live.sdk.platform.utils.Supplier;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS407S0000000_48;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes44.dex */
public final class MessagePlatform {
    public static Retrofit LIZ;
    public static AbstractC2257061DFt LIZIZ;
    public static boolean LJI;
    public static ZstdDepend LJII;
    public static final MessagePlatform LJIIJ = new MessagePlatform();
    public static final List<C1DGR> LIZJ = new CopyOnWriteArrayList();
    public static final List<IWRDSDecoder> LIZLLL = new CopyOnWriteArrayList();
    public static final List<InterfaceC938860aQj> LJ = new CopyOnWriteArrayList();
    public static final List<Supplier<Map<String, String>>> LJFF = new CopyOnWriteArrayList();
    public static final IMBroadcast LJIIIIZZ = new IMBroadcast();
    public static InterfaceC202425142i LJIIIZ = new C2257191DGg();

    public static AbstractC2257061DFt LIZLLL() {
        AbstractC2257061DFt abstractC2257061DFt = LIZIZ;
        if (abstractC2257061DFt == null) {
            Intrinsics.throwUninitializedPropertyAccessException("depend");
        }
        return abstractC2257061DFt;
    }

    @JvmStatic
    public static final InterfaceC202425142i LIZ() {
        if (LJI) {
            InterfaceC202425142i interfaceC202425142i = LJIIIZ;
            if (interfaceC202425142i instanceof C2257191DGg) {
                if (interfaceC202425142i != null) {
                    C2257191DGg c2257191DGg = (C2257191DGg) interfaceC202425142i;
                    ByteLinkClient byteLinkClient = new ByteLinkClient();
                    for (Map.Entry<String, Pair<TenantPublishers, InterfaceC2257751DIk>> entry : c2257191DGg.a.entrySet()) {
                        byteLinkClient.LIZLLL(entry.getKey(), entry.getValue().getFirst(), entry.getValue().getSecond());
                    }
                    for (Map.Entry<String, WeakContainer<InterfaceC944980aab>> entry2 : c2257191DGg.b.entrySet()) {
                        for (InterfaceC944980aab listener : entry2.getValue()) {
                            String key = entry2.getKey();
                            Intrinsics.checkNotNullExpressionValue(listener, "listener");
                            byteLinkClient.LJII(key, listener);
                        }
                    }
                    byteLinkClient.LIZIZ(c2257191DGg.c);
                    LJIIIZ = byteLinkClient;
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type com.ss.ugc.live.sdk.platform.bytelink.TempByteLinkClient");
                }
            }
        }
        return LJIIIZ;
    }

    @JvmStatic
    public static final void injectCommonParamsSupplier(Supplier<Map<String, String>> supplier) {
        Intrinsics.checkNotNullParameter(supplier, "supplier");
        ((CopyOnWriteArrayList) LJFF).add(supplier);
    }

    public static C1602880rhj LIZIZ(int i, String scene, long j, String str, Map map, C1DGR c1dgr, int i2) {
        Object next;
        WRDSManager wRDSManager;
        C1DGR c1dgr2 = c1dgr;
        Map customParams = map;
        String str2 = str;
        Object obj = null;
        if ((i2 & 8) != 0) {
            str2 = null;
        }
        if ((i2 & 16) != 0) {
            customParams = MapsKt__MapsKt.emptyMap();
        }
        if ((i2 & 256) != 0) {
            c1dgr2 = null;
        }
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(customParams, "customParams");
        if (LJI) {
            C2257091DFw c2257091DFw = C1DGQ.LIZ;
            LJIIJ.getClass();
            IInterceptor iInterceptorLJIIJ = LIZLLL().LJIIJ();
            ArrayList arrayList = new ArrayList();
            if (iInterceptorLJIIJ != null) {
                if (!arrayList.isEmpty()) {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        if (Intrinsics.areEqual(it.next().getClass(), iInterceptorLJIIJ.getClass())) {
                            break;
                        }
                    }
                    arrayList.add(iInterceptorLJIIJ);
                } else {
                    arrayList.add(iInterceptorLJIIJ);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            if (iInterceptorLJIIJ instanceof OnInterceptListener) {
                if (!arrayList2.isEmpty()) {
                    Iterator it2 = arrayList2.iterator();
                    while (it2.hasNext()) {
                        if (Intrinsics.areEqual(it2.next().getClass(), iInterceptorLJIIJ.getClass())) {
                            break;
                        }
                    }
                    arrayList2.add(iInterceptorLJIIJ);
                } else {
                    arrayList2.add(iInterceptorLJIIJ);
                }
            }
            C1DGX c1dgx = new C1DGX(i, scene, j, str2, customParams, arrayList, arrayList2, c1dgr2, null);
            ArrayList arrayList3 = new ArrayList();
            Iterator it3 = arrayList3.iterator();
            while (true) {
                if (it3.hasNext()) {
                    next = it3.next();
                    if (next instanceof WRDSMessagePlugin) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            if (next instanceof WRDSMessagePlugin) {
                obj = next;
            }
            WRDSMessagePlugin wRDSMessagePlugin = (WRDSMessagePlugin) obj;
            if (wRDSMessagePlugin == null) {
                AbstractC2257061DFt abstractC2257061DFt = LIZIZ;
                if (abstractC2257061DFt == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("depend");
                }
                wRDSManager = new WRDSManager(j, new WRDSConfig(20, SetsKt__SetsKt.emptySet()), abstractC2257061DFt.LJIIIZ());
                C2257201DGh c2257201DGh = c1dgx.LIZJ;
                AbstractC2257061DFt abstractC2257061DFt2 = LIZIZ;
                if (abstractC2257061DFt2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("depend");
                }
                arrayList3.add(new WRDSMessagePlugin(900001, c2257201DGh, wRDSManager, abstractC2257061DFt2.LJIIIIZZ(), "WebcastRoomDataSyncMessage"));
                if (iInterceptorLJIIJ instanceof OnRoomDataSyncListener) {
                    wRDSManager.addAllRoomDataSyncListener((OnRoomDataSyncListener) iInterceptorLJIIJ);
                }
            } else {
                wRDSManager = wRDSMessagePlugin.getWRDSManager();
            }
            return new C1602880rhj(C1408970mey.LIZIZ(c1dgx, arrayList3), wRDSManager);
        }
        throw new RuntimeException("message platform has not init");
    }

    public static C2257311DGs LIZJ(int i, int i2, long j, Map customParams, List list, List list2, List list3, LiveHybridLiteMessageDecoder liveHybridLiteMessageDecoder, int i3) {
        long jLongValue;
        Object next;
        WRDSManager wRDSManager;
        Long longOrNull;
        Long longOrNull2;
        int i4 = i;
        LiveHybridLiteMessageDecoder liveHybridLiteMessageDecoder2 = liveHybridLiteMessageDecoder;
        List list4 = list3;
        List list5 = list2;
        List list6 = list;
        if ((i3 & 1) != 0) {
            i4 = 100000;
        }
        if ((i3 & 16) != 0) {
            list6 = null;
        }
        if ((i3 & 32) != 0) {
            list5 = null;
        }
        if ((i3 & 64) != 0) {
            list4 = null;
        }
        if ((i3 & 128) != 0) {
            liveHybridLiteMessageDecoder2 = null;
        }
        Intrinsics.checkNotNullParameter(customParams, "customParams");
        if (LJI) {
            HashMap map = new HashMap();
            Iterator it = ((CopyOnWriteArrayList) LJFF).iterator();
            while (it.hasNext()) {
                Map map2 = (Map) ((Supplier) it.next()).get();
                if (map2 != null && (true ^ map2.isEmpty())) {
                    map.putAll(map2);
                }
            }
            map.putAll(customParams);
            map.put("room_id", String.valueOf(j));
            C2257091DFw c2257091DFw = C1DGQ.LIZ;
            HashMap map3 = new HashMap(map);
            MessagePlatform messagePlatform = LJIIJ;
            messagePlatform.getClass();
            LIZLLL().LJII();
            map3.put("live_id", String.valueOf(1));
            C1DH2 c1dh2 = new C1DH2(AFLambdaS407S0000000_48.get$arr$(203));
            map3.putAll(c1dh2.LIZIZ());
            map3.put("support_wrds", ProfileManager.VERSION);
            map3.put("support_cache", ProfileManager.VERSION);
            C2257201DGh c2257201DGh = new C2257201DGh(liveHybridLiteMessageDecoder2, null);
            String str = (String) map.get("room_id");
            long jLongValue2 = 0;
            if (str != null && (longOrNull2 = StringsKt__StringNumberConversionsKt.toLongOrNull(str)) != null) {
                jLongValue = longOrNull2.longValue();
            } else {
                jLongValue = 0;
            }
            messagePlatform.getClass();
            IInterceptor iInterceptorLJIIJ = LIZLLL().LJIIJ();
            ArrayList arrayList = new ArrayList();
            if (list4 != null) {
                arrayList.addAll(list4);
            }
            Iterator it2 = arrayList.iterator();
            while (true) {
                if (it2.hasNext()) {
                    next = it2.next();
                    if (next instanceof WRDSMessagePlugin) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            if (!(next instanceof WRDSMessagePlugin)) {
                next = null;
            }
            WRDSMessagePlugin wRDSMessagePlugin = (WRDSMessagePlugin) next;
            if (wRDSMessagePlugin == null) {
                LJIIJ.getClass();
                wRDSManager = new WRDSManager(jLongValue, new WRDSConfig(20, SetsKt__SetsKt.emptySet()), LIZLLL().LJIIIZ());
                arrayList.add(new WRDSMessagePlugin(900001, c2257201DGh, wRDSManager, LIZLLL().LJIIIIZZ(), "WebcastRoomDataSyncMessage"));
                if (iInterceptorLJIIJ instanceof OnRoomDataSyncListener) {
                    wRDSManager.addAllRoomDataSyncListener((OnRoomDataSyncListener) iInterceptorLJIIJ);
                }
            } else {
                wRDSManager = wRDSMessagePlugin.getWRDSManager();
            }
            C2257331DGu c2257331DGu = new C2257331DGu(i4, i2, map3, new C2257211DGi(c2257201DGh, arrayList), c1dh2);
            final ArrayList arrayList2 = new ArrayList();
            if (list6 != null) {
                arrayList2.addAll(list6);
            }
            if (iInterceptorLJIIJ != null) {
                if (!arrayList2.isEmpty()) {
                    Iterator it3 = arrayList2.iterator();
                    while (it3.hasNext()) {
                        if (Intrinsics.areEqual(it3.next().getClass(), iInterceptorLJIIJ.getClass())) {
                            break;
                        }
                    }
                    arrayList2.add(iInterceptorLJIIJ);
                } else {
                    arrayList2.add(iInterceptorLJIIJ);
                }
            }
            final ArrayList arrayList3 = new ArrayList();
            if (list5 != null) {
                arrayList3.addAll(list5);
            }
            if (iInterceptorLJIIJ instanceof OnInterceptListener) {
                if (!arrayList3.isEmpty()) {
                    Iterator it4 = arrayList3.iterator();
                    while (it4.hasNext()) {
                        if (Intrinsics.areEqual(it4.next().getClass(), iInterceptorLJIIJ.getClass())) {
                            break;
                        }
                    }
                    arrayList3.add(iInterceptorLJIIJ);
                } else {
                    arrayList3.add(iInterceptorLJIIJ);
                }
            }
            C1DHK c1dhk = new C1DHK() { // from class: X.0mmI
                @Override // X.C1DHK
                public final void LIZIZ() {
                }

                @Override // X.C1DHK
                public final long LIZJ() {
                    return 1200L;
                }

                @Override // X.C1DHK
                public final boolean LIZLLL() {
                    return true;
                }

                @Override // X.C1DHK
                public final OnMessageDuplicateListener LJ() {
                    return null;
                }

                @Override // X.C1DHK
                public final int LJI() {
                    return 512;
                }

                @Override // X.C1DHK
                public final long LJII() {
                    return 200L;
                }

                @Override // X.C1DHK
                public final C1DHO LJIIIIZZ() {
                    return null;
                }

                @Override // X.C1DHK
                public final List<OnInterceptListener> LJIIIZ() {
                    return arrayList3;
                }

                @Override // X.C1DHK
                public final List<IInterceptor> getInterceptors() {
                    return arrayList2;
                }

                @Override // X.C1DHK
                public final List<C18C7> LIZ() {
                    return CollectionsKt__CollectionsKt.emptyList();
                }

                @Override // X.C1DHK
                public final Set<String> LJFF() {
                    return SetsKt__SetsKt.emptySet();
                }
            };
            String str2 = (String) map.get("room_id");
            if (str2 != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str2)) != null) {
                jLongValue2 = longOrNull.longValue();
            }
            LJIIJ.getClass();
            return new C2257311DGs(c2257331DGu, new UnifyLiveMessageDispatcher(jLongValue2, c2257331DGu, c1dhk, LIZLLL().LJIIIIZZ(), arrayList), wRDSManager);
        }
        throw new RuntimeException("message platform has not init");
    }
}
