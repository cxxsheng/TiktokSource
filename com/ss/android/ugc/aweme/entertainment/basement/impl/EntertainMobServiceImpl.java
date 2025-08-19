package com.ss.android.ugc.aweme.entertainment.basement.impl;

import X.C03O2;
import X.C1351760lAh;
import X.C1695220u6f;
import X.C1695330u6q;
import X.C1697130u9k;
import X.C1697140u9l;
import X.C1697170u9o;
import X.C1697210u9s;
import X.C1697220u9t;
import X.C1697250u9w;
import X.InterfaceC1697110u9i;
import X.InterfaceC1697150u9m;
import X.InterfaceC1697310uA2;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.entertainment.ab.MobExp;
import com.ss.android.ugc.aweme.entertainment.mob.context.EnterData;
import com.ss.android.ugc.aweme.entertainment.mob.spi.IEntertainApiMobService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.playlet.mob.MobTracker;
import com.ss.android.ugc.aweme.playlet.mob.MobTrackerChain;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedDeque;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes28.dex */
public final class EntertainMobServiceImpl implements IEntertainApiMobService {
    public static volatile EntertainMobServiceImpl LIZ;

    public static EntertainMobServiceImpl LJJIJLIJ() {
        if (LIZ == null) {
            synchronized (EntertainMobServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new EntertainMobServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.entertainment.mob.spi.IEntertainApiMobService
    public final InterfaceC1697110u9i LIZ() {
        return C1697140u9l.LJ();
    }

    @Override // com.ss.android.ugc.aweme.entertainment.mob.spi.IEntertainApiMobService
    public final InterfaceC1697110u9i LJJIII() {
        return C1697140u9l.LJ();
    }

    @Override // com.ss.android.ugc.aweme.entertainment.mob.spi.IEntertainApiMobService
    public final InterfaceC1697150u9m LJIIIIZZ() {
        if (MobExp.LIZ()) {
            return C1697140u9l.LIZLLL();
        }
        MobTracker.INSTANCE.getClass();
        return MobTracker.LJFF();
    }

    @Override // com.ss.android.ugc.aweme.entertainment.mob.spi.IEntertainApiMobService
    public final void LJJIIZ() {
        if (MobExp.LIZ()) {
            C1697140u9l.LIZJ("personal_homepage");
        } else {
            MobTracker.INSTANCE.getClass();
            MobTracker.LJ("personal_homepage");
        }
    }

    @Override // com.ss.android.ugc.aweme.entertainment.mob.spi.IEntertainApiMobService
    public final void LJIJI(String str) {
        MobTrackerChain.Companion.LIZLLL(str);
    }

    @Override // com.ss.android.ugc.aweme.entertainment.mob.spi.IEntertainApiMobService
    public final void LJII(String eventType) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        MobTrackerChain.Companion.LJIIIZ(eventType);
    }

    @Override // com.ss.android.ugc.aweme.entertainment.mob.spi.IEntertainApiMobService
    public final void LJIJJLI(InterfaceC1697150u9m context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C1697140u9l.LIZ(context);
    }

    @Override // com.ss.android.ugc.aweme.entertainment.mob.spi.IEntertainApiMobService
    public final void LJJIJ(String eventType) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        MobTrackerChain.Companion.LJIIJ(eventType);
    }

    @Override // com.ss.android.ugc.aweme.entertainment.mob.spi.IEntertainApiMobService
    public final void LJJIJIL(String str) {
        InterfaceC1697110u9i interfaceC1697110u9iLJ = C1697140u9l.LJ();
        ConcurrentHashMap<InterfaceC1697110u9i, ConcurrentLinkedDeque<InterfaceC1697310uA2>> concurrentHashMap = C1697140u9l.LIZJ;
        Intrinsics.checkNotNull(concurrentHashMap, "null cannot be cast to non-null type kotlin.collections.Map<out com.ss.android.ugc.aweme.entertainment.mob.context.IMobContext, java.util.concurrent.ConcurrentLinkedDeque<com.ss.android.ugc.aweme.entertainment.mob.context.IMobContext>>");
        C1697140u9l.LIZIZ(str, interfaceC1697110u9iLJ, concurrentHashMap);
    }

    @Override // com.ss.android.ugc.aweme.entertainment.mob.spi.IEntertainApiMobService
    public final void LJJIJL(String str) {
        InterfaceC1697150u9m interfaceC1697150u9mLIZLLL = C1697140u9l.LIZLLL();
        ConcurrentHashMap<InterfaceC1697150u9m, ConcurrentLinkedDeque<InterfaceC1697110u9i>> concurrentHashMap = C1697140u9l.LIZIZ;
        Intrinsics.checkNotNull(concurrentHashMap, "null cannot be cast to non-null type kotlin.collections.Map<com.ss.android.ugc.aweme.entertainment.mob.context.IMobContext, java.util.concurrent.ConcurrentLinkedDeque<com.ss.android.ugc.aweme.entertainment.mob.context.IMobContext>>");
        C1697140u9l.LIZIZ(str, interfaceC1697150u9mLIZLLL, concurrentHashMap);
    }

    @Override // com.ss.android.ugc.aweme.entertainment.mob.spi.IEntertainApiMobService
    public final InterfaceC1697150u9m LIZJ(String str) {
        if (MobExp.LIZ()) {
            return C1697140u9l.LJIIIIZZ(str);
        }
        MobTracker.INSTANCE.getClass();
        return MobTracker.LJIIIIZZ(str);
    }

    @Override // com.ss.android.ugc.aweme.entertainment.mob.spi.IEntertainApiMobService
    public final void LJIIJJI(Map<String, String> map) {
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                if (entry.getValue() != null) {
                    if (MobExp.LIZ()) {
                        InterfaceC1697150u9m interfaceC1697150u9mLIZLLL = C1697140u9l.LIZLLL();
                        if (interfaceC1697150u9mLIZLLL != null) {
                            MobTrackerChain.Companion.LIZIZ(interfaceC1697150u9mLIZLLL.key(), entry.getKey(), entry.getValue());
                        }
                    } else {
                        MobTracker.INSTANCE.getClass();
                        InterfaceC1697150u9m interfaceC1697150u9mLJFF = MobTracker.LJFF();
                        if (interfaceC1697150u9mLJFF != null) {
                            MobTracker.LIZJ(interfaceC1697150u9mLJFF.key(), entry.getKey(), entry.getValue());
                        }
                    }
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.entertainment.mob.spi.IEntertainApiMobService
    public final void LJJI(Map<String, String> map) {
        String strKey;
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                if (entry.getValue() != null) {
                    if (MobExp.LIZ()) {
                        String key = entry.getKey();
                        String value = entry.getValue();
                        Intrinsics.checkNotNullParameter(key, "key");
                        Intrinsics.checkNotNullParameter(value, "value");
                        ConcurrentHashMap<InterfaceC1697150u9m, ConcurrentLinkedDeque<InterfaceC1697150u9m>> concurrentHashMap = C1697140u9l.LIZ;
                        C1697170u9o c1697170u9o = C1697140u9l.LJ;
                        if (c1697170u9o != null) {
                            c1697170u9o.LJIJI(key, value);
                        }
                    } else {
                        MobTracker.INSTANCE.getClass();
                        InterfaceC1697150u9m interfaceC1697150u9mLJFF = MobTracker.LJFF();
                        if (interfaceC1697150u9mLJFF == null || (strKey = interfaceC1697150u9mLJFF.key()) == null) {
                            strKey = "";
                        }
                        MobTracker.LIZJ(strKey, entry.getKey(), entry.getValue());
                    }
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.entertainment.mob.spi.IEntertainApiMobService
    public final void LJJIIJ(Map<String, String> map) {
        InterfaceC1697150u9m interfaceC1697150u9mLIZLLL;
        InterfaceC1697150u9m interfaceC1697150u9mLJIJ;
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                if (entry.getValue() != null && MobExp.LIZ() && (interfaceC1697150u9mLIZLLL = C1697140u9l.LIZLLL()) != null && (interfaceC1697150u9mLJIJ = interfaceC1697150u9mLIZLLL.LJIJ()) != null) {
                    String key = entry.getKey();
                    String value = entry.getValue();
                    value.toString();
                    interfaceC1697150u9mLJIJ.LJIJI(key, value);
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.entertainment.mob.spi.IEntertainApiMobService
    public final boolean LIZLLL(String str) {
        ConcurrentLinkedDeque<InterfaceC1697150u9m> concurrentLinkedDeque;
        InterfaceC1697150u9m interfaceC1697150u9mPeek;
        if (MobExp.LIZ()) {
            ConcurrentLinkedDeque<InterfaceC1697150u9m> concurrentLinkedDeque2 = C1697140u9l.LIZLLL;
            if (concurrentLinkedDeque2.size() > 0) {
                InterfaceC1697150u9m interfaceC1697150u9mPeek2 = concurrentLinkedDeque2.peek();
                InterfaceC1697150u9m interfaceC1697150u9m = null;
                if (interfaceC1697150u9mPeek2 != null && (concurrentLinkedDeque = C1697140u9l.LIZ.get(interfaceC1697150u9mPeek2)) != null) {
                    Iterator<InterfaceC1697150u9m> it = concurrentLinkedDeque.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        InterfaceC1697150u9m next = it.next();
                        if (Intrinsics.areEqual(next.key(), str)) {
                            interfaceC1697150u9m = next;
                            break;
                        }
                    }
                    InterfaceC1697150u9m interfaceC1697150u9m2 = interfaceC1697150u9m;
                    if (interfaceC1697150u9m2 != null) {
                        if (concurrentLinkedDeque.size() > 1 && (interfaceC1697150u9mPeek = concurrentLinkedDeque.peek()) != null) {
                            interfaceC1697150u9mPeek.onUnBind();
                        }
                        concurrentLinkedDeque.remove(interfaceC1697150u9m2);
                        concurrentLinkedDeque.push(interfaceC1697150u9m2);
                        C1697220u9t c1697220u9t = C1697210u9s.LIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("changeContextToTop ");
                        sb.append(str);
                        String strRelease = StringBuilderCache.release(sb);
                        c1697220u9t.getClass();
                        C1697220u9t.LIZJ("MobStackTracker", strRelease);
                        interfaceC1697150u9m2.onBind();
                        return true;
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        MobTracker mobTracker = MobTracker.INSTANCE;
        if (str == null) {
            str = "";
        }
        mobTracker.getClass();
        return MobTracker.LJ(str);
    }

    @Override // com.ss.android.ugc.aweme.entertainment.mob.spi.IEntertainApiMobService
    public final void LJIILL(String str, String str2) {
        MobTrackerChain.Companion.LIZJ(str, str2);
    }

    @Override // com.ss.android.ugc.aweme.entertainment.mob.spi.IEntertainApiMobService
    public final InterfaceC1697110u9i LJIJ(String str, String str2) {
        return C1697140u9l.LJIIIZ(str, str2);
    }

    @Override // com.ss.android.ugc.aweme.entertainment.mob.spi.IEntertainApiMobService
    public final void LIZIZ(String str, EnterData enterData) {
        ((HashMap) C1351760lAh.LIZ).put("", str);
        C1697140u9l.LJIIJ(str, enterData);
    }

    @Override // com.ss.android.ugc.aweme.entertainment.mob.spi.IEntertainApiMobService
    public final void LJIL(final String str, EnterData enterData) {
        MobTrackerChain.Companion.LJII(str, enterData, new Function2<String, EnterData, InterfaceC1697150u9m>() { // from class: com.ss.android.ugc.aweme.entertainment.basement.impl.EntertainMobServiceImpl$registerContext$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ InterfaceC1697150u9m invoke(String str2, EnterData enterData2) {
                return new C1697250u9w(str, enterData2);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.entertainment.mob.spi.IEntertainApiMobService
    public final void LJJ(String str, Map<String, String> map) {
        InterfaceC1697150u9m interfaceC1697150u9mLJIIIIZZ = C1697140u9l.LJIIIIZZ(str);
        if (interfaceC1697150u9mLJIIIIZZ != null) {
            interfaceC1697150u9mLJIIIIZZ.LIZIZ(map);
        }
    }

    @Override // com.ss.android.ugc.aweme.entertainment.mob.spi.IEntertainApiMobService
    public final void LJJIIJZLJL(String str, Map<String, String> map) {
        InterfaceC1697150u9m interfaceC1697150u9mLJIIIIZZ = C1697140u9l.LJIIIIZZ(str);
        if (interfaceC1697150u9mLJIIIIZZ != null) {
            interfaceC1697150u9mLJIIIIZZ.LJ(map);
        }
    }

    @Override // com.ss.android.ugc.aweme.entertainment.mob.spi.IEntertainApiMobService
    public final void LJIIJ(String str, String str2) {
        if (MobExp.LIZ()) {
            MobTrackerChain.Companion.LJIIIIZZ(str, str2);
        } else {
            MobTracker.INSTANCE.getClass();
            MobTracker.LJIIJ(str, str2);
        }
    }

    @Override // com.ss.android.ugc.aweme.entertainment.mob.spi.IEntertainApiMobService
    public final Map LJJII(String str, C1695330u6q c1695330u6q) {
        if (str == null) {
            str = "";
        }
        C1695220u6f c1695220u6f = new C1695220u6f(str, "reportAdViewing");
        c1695220u6f.LJ(c1695330u6q);
        return C1697130u9k.LIZ(c1695220u6f.LIZIZ(false, false), false, null, 7);
    }

    @Override // com.ss.android.ugc.aweme.entertainment.mob.spi.IEntertainApiMobService
    public final void LJJIJIIJI(String str, String key) {
        if (MobExp.LIZ()) {
            Intrinsics.checkNotNullParameter(key, "key");
            ConcurrentHashMap<InterfaceC1697150u9m, ConcurrentLinkedDeque<InterfaceC1697150u9m>> concurrentHashMap = C1697140u9l.LIZ;
            InterfaceC1697150u9m interfaceC1697150u9mLJIIIIZZ = C1697140u9l.LJIIIIZZ(str);
            if (interfaceC1697150u9mLJIIIIZZ != null) {
                interfaceC1697150u9mLJIIIIZZ.LIZ(key);
                return;
            }
            return;
        }
        MobTracker.INSTANCE.getClass();
        MobTracker.LJIIJJI(str, key);
    }

    @Override // com.ss.android.ugc.aweme.entertainment.mob.spi.IEntertainApiMobService
    public final InterfaceC1697150u9m LJFF(String eventType, Function1<? super String, ? extends InterfaceC1697150u9m> createFirstAction) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(createFirstAction, "createFirstAction");
        if (MobExp.LIZ()) {
            ConcurrentHashMap<InterfaceC1697150u9m, ConcurrentLinkedDeque<InterfaceC1697150u9m>> concurrentHashMap = C1697140u9l.LIZ;
            InterfaceC1697150u9m interfaceC1697150u9mLIZLLL = C1697140u9l.LIZLLL();
            InterfaceC1697150u9m interfaceC1697150u9mInvoke = createFirstAction.invoke(eventType);
            if (interfaceC1697150u9mLIZLLL == null) {
                C1697140u9l.LIZ(interfaceC1697150u9mInvoke);
                return interfaceC1697150u9mInvoke;
            }
            interfaceC1697150u9mLIZLLL.LJFF(interfaceC1697150u9mInvoke);
            C1697140u9l.LIZ(interfaceC1697150u9mInvoke);
            return interfaceC1697150u9mInvoke;
        }
        MobTracker.INSTANCE.getClass();
        return MobTracker.LJIIIZ(eventType, createFirstAction);
    }

    @Override // com.ss.android.ugc.aweme.entertainment.mob.spi.IEntertainApiMobService
    public final String LJI(String str, String key) {
        if (MobExp.LIZ()) {
            Intrinsics.checkNotNullParameter(key, "key");
            ConcurrentHashMap<InterfaceC1697150u9m, ConcurrentLinkedDeque<InterfaceC1697150u9m>> concurrentHashMap = C1697140u9l.LIZ;
            InterfaceC1697150u9m interfaceC1697150u9mLJIIIIZZ = C1697140u9l.LJIIIIZZ(str);
            if (interfaceC1697150u9mLJIIIIZZ != null) {
                return interfaceC1697150u9mLJIIIIZZ.getExtraParams(key);
            }
            return null;
        }
        MobTracker.INSTANCE.getClass();
        return MobTracker.LJI(str, key);
    }

    @Override // com.ss.android.ugc.aweme.entertainment.mob.spi.IEntertainApiMobService
    public final String LJJIIZI(String str, String str2) {
        if (MobExp.LIZ()) {
            InterfaceC1697150u9m interfaceC1697150u9mLJIIIIZZ = C1697140u9l.LJIIIIZZ(str);
            if (interfaceC1697150u9mLJIIIIZZ == null) {
                return null;
            }
            return interfaceC1697150u9mLJIIIIZZ.getParams(str2);
        }
        MobTracker mobTracker = MobTracker.INSTANCE;
        if (str == null) {
            str = "";
        }
        mobTracker.getClass();
        InterfaceC1697150u9m interfaceC1697150u9mLJIIIIZZ2 = MobTracker.LJIIIIZZ(str);
        if (interfaceC1697150u9mLJIIIIZZ2 == null) {
            return null;
        }
        return interfaceC1697150u9mLJIIIIZZ2.getParams(str2);
    }

    @Override // com.ss.android.ugc.aweme.entertainment.mob.spi.IEntertainApiMobService
    public final void LJIJJ(String str, String key, String str2) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (MobExp.LIZ()) {
            MobTrackerChain.Companion.LIZ(str, key, str2);
            return;
        }
        MobTracker mobTracker = MobTracker.INSTANCE;
        if (str == null) {
            str = "";
        }
        mobTracker.getClass();
        MobTracker.LIZ(str, key, str2);
    }

    @Override // com.ss.android.ugc.aweme.entertainment.mob.spi.IEntertainApiMobService
    public final void LJIILJJIL(String str, String key, String str2) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (str2 != null) {
            if (MobExp.LIZ()) {
                InterfaceC1697150u9m interfaceC1697150u9mLJIIIIZZ = C1697140u9l.LJIIIIZZ(str);
                if (interfaceC1697150u9mLJIIIIZZ != null) {
                    interfaceC1697150u9mLJIIIIZZ.LJIJI(key, str2);
                    return;
                }
                return;
            }
            MobTracker mobTracker = MobTracker.INSTANCE;
            if (str == null) {
                str = "";
            }
            mobTracker.getClass();
            InterfaceC1697150u9m interfaceC1697150u9mLJIIIIZZ2 = MobTracker.LJIIIIZZ(str);
            if (interfaceC1697150u9mLJIIIIZZ2 == null) {
                return;
            }
            interfaceC1697150u9mLJIIIIZZ2.LJIJI(key, str2);
        }
    }

    @Override // com.ss.android.ugc.aweme.entertainment.mob.spi.IEntertainApiMobService
    public final Map LJJIJIIJIL(String str, String str2, C1695330u6q c1695330u6q) {
        if (MobExp.LIZ()) {
            if (str == null) {
                str = "";
            }
            if (str2 == null) {
                str2 = "";
            }
            C1695220u6f c1695220u6f = new C1695220u6f(str, str2);
            c1695220u6f.LJ(c1695330u6q);
            return C1697130u9k.LIZ(c1695220u6f.LIZIZ(false, false), true, null, 6);
        }
        MobTracker mobTracker = MobTracker.INSTANCE;
        if (str == null) {
            str = "";
        }
        mobTracker.getClass();
        MobTracker.LJII(null, str, false);
        return null;
    }

    @Override // com.ss.android.ugc.aweme.entertainment.mob.spi.IEntertainApiMobService
    public final InterfaceC1697150u9m LJIIL(String str, String str2, String str3) {
        InterfaceC1697110u9i interfaceC1697110u9iLJ;
        ConcurrentLinkedDeque<InterfaceC1697310uA2> concurrentLinkedDeque;
        ConcurrentHashMap<InterfaceC1697150u9m, ConcurrentLinkedDeque<InterfaceC1697150u9m>> concurrentHashMap = C1697140u9l.LIZ;
        if (str2 != null && str2.length() != 0) {
            interfaceC1697110u9iLJ = C1697140u9l.LJIIIZ(str2, str3);
        } else {
            interfaceC1697110u9iLJ = C1697140u9l.LJ();
        }
        InterfaceC1697310uA2 interfaceC1697310uA2 = null;
        if (interfaceC1697110u9iLJ == null || (concurrentLinkedDeque = C1697140u9l.LIZJ.get(interfaceC1697110u9iLJ)) == null || concurrentLinkedDeque.size() <= 0) {
            return null;
        }
        Iterator<InterfaceC1697310uA2> it = concurrentLinkedDeque.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            InterfaceC1697310uA2 next = it.next();
            if (Intrinsics.areEqual(next.key(), str)) {
                interfaceC1697310uA2 = next;
                break;
            }
        }
        return interfaceC1697310uA2;
    }

    @Override // com.ss.android.ugc.aweme.entertainment.mob.spi.IEntertainApiMobService
    public final void LJIIZILJ(Aweme aweme, String str, Map map) {
        Map mapPlus;
        Map map2 = map;
        if (MobExp.LIZ()) {
            if (str == null) {
                str = "";
            }
            C1695220u6f c1695220u6f = new C1695220u6f(str, "ce_iaacontent_button_show");
            c1695220u6f.LIZLLL(aweme);
            c1695220u6f.LJIIIIZZ = true;
            c1695220u6f.LIZ(map2);
            c1695220u6f.LIZIZ(false, false).LIZ(null);
            return;
        }
        MobTracker mobTracker = MobTracker.INSTANCE;
        if (str == null) {
            str = "";
        }
        mobTracker.getClass();
        Map mapLJII = MobTracker.LJII(aweme, str, false);
        if (mapLJII != null && (mapPlus = MapsKt__MapsKt.plus(map2, mapLJII)) != null) {
            map2 = mapPlus;
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("ce_iaacontent_button_show", (Map<String, String>) map2, "com.ss.android.ugc.aweme.entertainment.basement.impl.EntertainMobServiceImpl", "com.ss.android.ugc.aweme.entertainment.basement.impl.EntertainMobServiceImpl", "onEventV3WithTrackerParams", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;ZLcom/ss/android/ugc/aweme/feed/model/Aweme;)V", "0");
    }

    @Override // com.ss.android.ugc.aweme.entertainment.mob.spi.IEntertainApiMobService
    public final void LJ(String str, List list, Map map, Aweme aweme) {
        if (str == null) {
            str = "";
        }
        C1695220u6f c1695220u6f = new C1695220u6f(str, "ce_comment_header_area_click");
        c1695220u6f.LIZLLL(aweme);
        if (map == null) {
            map = MapsKt__MapsKt.emptyMap();
        }
        c1695220u6f.LIZ(map);
        if (list != null) {
            for (Object key : list) {
                Intrinsics.checkNotNullParameter(key, "key");
                ((ArrayList) c1695220u6f.LJII).add(key);
            }
        }
        c1695220u6f.LIZIZ(false, false).LIZ(null);
    }

    @Override // com.ss.android.ugc.aweme.entertainment.mob.spi.IEntertainApiMobService
    public final void LJIIIZ(String str, String str2, JSONObject jSONObject, boolean z, Aweme aweme) throws JSONException {
        if (MobExp.LIZ()) {
            if (str == null) {
                str = "";
            }
            C1695220u6f c1695220u6f = new C1695220u6f(str, str2);
            c1695220u6f.LIZLLL(aweme);
            c1695220u6f.LIZIZ(false, false).LIZ(jSONObject);
            return;
        }
        MobTracker mobTracker = MobTracker.INSTANCE;
        if (str == null) {
            str = "";
        }
        mobTracker.getClass();
        Map mapLJII = MobTracker.LJII(aweme, str, z);
        if (mapLJII != null) {
            for (Map.Entry entry : mapLJII.entrySet()) {
                if (jSONObject != null) {
                    jSONObject.put((String) entry.getKey(), entry.getValue());
                }
            }
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str2, jSONObject, "com.ss.android.ugc.aweme.entertainment.basement.impl.EntertainMobServiceImpl", "com.ss.android.ugc.aweme.entertainment.basement.impl.EntertainMobServiceImpl", "onEventV3WithTrackerParams", "(Ljava/lang/String;Ljava/lang/String;Lorg/json/JSONObject;ZLcom/ss/android/ugc/aweme/feed/model/Aweme;)V", "0");
    }

    @Override // com.ss.android.ugc.aweme.entertainment.mob.spi.IEntertainApiMobService
    public final void LJJIFFI(String str, String str2, Map<String, String> map, Aweme aweme, Object obj) {
        Map<String, String> mapPlus;
        Map<String, String> map2 = map;
        String str3 = str2;
        if (MobExp.LIZ()) {
            if (str == null) {
                str = "";
            }
            if (str3 == null) {
                str3 = "";
            }
            C1695220u6f c1695220u6f = new C1695220u6f(str, str3);
            c1695220u6f.LIZLLL(aweme);
            c1695220u6f.LJ(obj);
            if (map2 != null) {
                c1695220u6f.LIZ(map2);
            }
            c1695220u6f.LIZIZ(false, false).LIZ(null);
            return;
        }
        MobTracker mobTracker = MobTracker.INSTANCE;
        if (str == null) {
            str = "";
        }
        mobTracker.getClass();
        Map mapLJII = MobTracker.LJII(aweme, str, false);
        if (mapLJII != null && map2 != null && (mapPlus = MapsKt__MapsKt.plus(map2, mapLJII)) != null) {
            map2 = mapPlus;
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str3, map2, "com.ss.android.ugc.aweme.entertainment.basement.impl.EntertainMobServiceImpl", "com.ss.android.ugc.aweme.entertainment.basement.impl.EntertainMobServiceImpl", "onEventV3WithTrackerParams", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/Object;)V", "0");
    }

    @Override // com.ss.android.ugc.aweme.entertainment.mob.spi.IEntertainApiMobService
    public final void LJIILIIL(String str, String str2, List<? extends C03O2> list, Map<String, String> map, Aweme aweme, Object obj) {
        Map<String, String> mapPlus;
        Map<String, String> map2 = map;
        if (MobExp.LIZ()) {
            if (str == null) {
                str = "";
            }
            C1695220u6f c1695220u6f = new C1695220u6f(str, str2);
            c1695220u6f.LIZLLL(aweme);
            c1695220u6f.LJ(obj);
            for (C03O2 constraint : list) {
                Intrinsics.checkNotNullParameter(constraint, "constraint");
                ((ArrayList) c1695220u6f.LIZJ).add(constraint);
            }
            if (map2 != null) {
                c1695220u6f.LIZ(map2);
            }
            c1695220u6f.LIZIZ(false, false).LIZ(null);
            return;
        }
        MobTracker mobTracker = MobTracker.INSTANCE;
        if (str == null) {
            str = "";
        }
        mobTracker.getClass();
        Map mapLJII = MobTracker.LJII(aweme, str, false);
        if (mapLJII != null && map2 != null && (mapPlus = MapsKt__MapsKt.plus(map2, mapLJII)) != null) {
            map2 = mapPlus;
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str2, map2, "com.ss.android.ugc.aweme.entertainment.basement.impl.EntertainMobServiceImpl", "com.ss.android.ugc.aweme.entertainment.basement.impl.EntertainMobServiceImpl", "onEventV3WithTrackerParams", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/Object;)V", "0");
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0093  */
    @Override // com.ss.android.ugc.aweme.entertainment.mob.spi.IEntertainApiMobService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.Map<java.lang.String, java.lang.String> LJIILLIIL(java.lang.String r7, java.lang.String r8, java.util.Map<java.lang.String, java.lang.String> r9, com.ss.android.ugc.aweme.feed.model.Aweme r10, java.util.List<java.lang.String> r11, java.lang.Boolean r12, boolean r13) {
        /*
            r6 = this;
            boolean r1 = com.ss.android.ugc.aweme.entertainment.ab.MobExp.LIZ()
            java.lang.String r0 = ""
            r4 = 0
            r5 = 0
            if (r1 == 0) goto L4b
            X.0u6f r3 = new X.0u6f
            if (r7 != 0) goto Lf
            r7 = r0
        Lf:
            if (r8 != 0) goto L12
            r8 = r0
        L12:
            r3.<init>(r7, r8)
            r3.LIZLLL(r10)
            if (r11 == 0) goto L35
            java.util.Iterator r2 = r11.iterator()
        L1e:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L35
            java.lang.Object r1 = r2.next()
            java.lang.String r0 = "key"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            java.util.List<java.lang.String> r0 = r3.LJII
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            r0.add(r1)
            goto L1e
        L35:
            if (r9 == 0) goto L3a
            r3.LIZ(r9)
        L3a:
            if (r12 == 0) goto L40
            boolean r5 = r12.booleanValue()
        L40:
            r0 = 0
            com.ss.android.ugc.aweme.playlet.mob.MobTrackerChain r1 = r3.LIZIZ(r5, r0)
            r0 = 6
            java.util.Map r0 = X.C1697130u9k.LIZ(r1, r13, r4, r0)
            return r0
        L4b:
            com.ss.android.ugc.aweme.playlet.mob.MobTracker r1 = com.ss.android.ugc.aweme.playlet.mob.MobTracker.INSTANCE
            if (r7 != 0) goto L50
            r7 = r0
        L50:
            if (r12 == 0) goto L96
            boolean r0 = r12.booleanValue()
        L56:
            r1.getClass()
            java.util.Map r0 = com.ss.android.ugc.aweme.playlet.mob.MobTracker.LJII(r10, r7, r0)
            if (r0 == 0) goto L93
            if (r9 == 0) goto L98
            java.util.Map r0 = kotlin.collections.MapsKt.plus(r9, r0)
            if (r0 == 0) goto L93
            r9 = r0
        L68:
            java.util.LinkedHashMap r5 = new java.util.LinkedHashMap
            r5.<init>()
            java.util.Set r0 = r9.entrySet()
            java.util.Iterator r3 = r0.iterator()
        L75:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L99
            java.lang.Object r2 = r3.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            java.lang.Object r0 = r2.getValue()
            if (r0 == 0) goto L75
            java.lang.Object r1 = r2.getKey()
            java.lang.Object r0 = r2.getValue()
            r5.put(r1, r0)
            goto L75
        L93:
            if (r9 == 0) goto L98
            goto L68
        L96:
            r0 = 0
            goto L56
        L98:
            r5 = r4
        L99:
            boolean r0 = r5 instanceof java.util.Map
            if (r0 == 0) goto L9e
            return r5
        L9e:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.entertainment.basement.impl.EntertainMobServiceImpl.LJIILLIIL(java.lang.String, java.lang.String, java.util.Map, com.ss.android.ugc.aweme.feed.model.Aweme, java.util.List, java.lang.Boolean, boolean):java.util.Map");
    }
}
