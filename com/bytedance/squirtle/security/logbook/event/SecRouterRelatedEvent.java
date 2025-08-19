package com.bytedance.squirtle.security.logbook.event;

import X.AbstractC5747025u;
import X.AnonymousClass0262;
import X.C026V;
import X.C02G4;
import X.C1235900i9p;
import X.C5625021c;
import X.C5626021d;
import X.C5742025p;
import X.C5743025q;
import X.C5745025s;
import android.net.Uri;
import com.bytedance.squirtle.security.classify.KeyPathClassifier;
import com.bytedance.squirtle.security.logbook.log.RouterRelatedLog;
import com.bytedance.squirtle.security.network.KeyPathClassifierHolder;
import com.bytedance.squirtle.security.route.api.RouteLogType;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.MapsKt___MapsKt;
import kotlin.collections.SetsKt__SetsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes.dex */
public final class SecRouterRelatedEvent extends AbstractC5747025u {
    public Map<String, C5742025p> LIZIZ;
    public final String LIZLLL;
    public final C5745025s LJ;
    public final RouteLogType LJFF;
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(new Function0<Sequence<? extends RouterRelatedLog>>() { // from class: com.bytedance.squirtle.security.logbook.event.SecRouterRelatedEvent$asyncLog$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Sequence<? extends RouterRelatedLog> invoke() {
            final SecRouterRelatedEvent secRouterRelatedEvent = this.this$0;
            if (secRouterRelatedEvent.LIZIZ == null) {
                secRouterRelatedEvent.LIZIZ = new LinkedHashMap();
                List list = CollectionsKt___CollectionsKt.toList(((LinkedHashMap) ((KeyPathClassifier) KeyPathClassifierHolder.LIZ.getValue()).LIZIZ(new C5626021d(SetsKt__SetsJVMKt.setOf(5), secRouterRelatedEvent.LJ.LIZIZ, 2))).values());
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    if (((C5625021c) obj).LIZIZ == 5) {
                        arrayList.add(obj);
                    }
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    for (Map.Entry<String, Object> entry : ((C5625021c) it.next()).LIZLLL.entrySet()) {
                        String key = entry.getKey();
                        Object value = entry.getValue();
                        if (value instanceof String) {
                            String str = (String) value;
                            String str2 = "";
                            if (StringsKt__StringsJVMKt.startsWith(str, "http", true)) {
                                String strLIZIZ = C026V.LIZIZ(str);
                                Map<String, ?> mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to("event_type", C1235900i9p.LIZIZ(secRouterRelatedEvent.LJFF)), TuplesKt.to("normalized_api", strLIZIZ), TuplesKt.to("normalized_url", secRouterRelatedEvent.LIZLLL), TuplesKt.to("related_keypath", key));
                                List<C5743025q> list2 = secRouterRelatedEvent.LIZJ;
                                if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                                    Iterator<T> it2 = list2.iterator();
                                    while (it2.hasNext()) {
                                        if (((C5743025q) it2.next()).LIZJ(mapMapOf)) {
                                            break;
                                        }
                                    }
                                }
                                Map<String, C5742025p> map = secRouterRelatedEvent.LIZIZ;
                                if (map == null) {
                                    Intrinsics.throwNpe();
                                }
                                String str3 = secRouterRelatedEvent.LJ.LJ;
                                if (str3 != null) {
                                    str2 = str3;
                                }
                                map.put(key, new C5742025p(strLIZIZ, "open_web", str2));
                            } else {
                                String strLIZJ = C026V.LIZJ(str);
                                Map<String, ?> mapMapOf2 = MapsKt__MapsKt.mapOf(TuplesKt.to("event_type", C1235900i9p.LIZIZ(secRouterRelatedEvent.LJFF)), TuplesKt.to("normalized_api", strLIZJ), TuplesKt.to("normalized_url", secRouterRelatedEvent.LIZLLL), TuplesKt.to("related_keypath", key));
                                List<C5743025q> list3 = secRouterRelatedEvent.LIZJ;
                                if (!(list3 instanceof Collection) || !list3.isEmpty()) {
                                    Iterator<T> it3 = list3.iterator();
                                    while (it3.hasNext()) {
                                        if (((C5743025q) it3.next()).LIZJ(mapMapOf2)) {
                                            break;
                                        }
                                    }
                                }
                                Map<String, C5742025p> map2 = secRouterRelatedEvent.LIZIZ;
                                if (map2 == null) {
                                    Intrinsics.throwNpe();
                                }
                                String str4 = secRouterRelatedEvent.LJ.LJ;
                                if (str4 != null) {
                                    str2 = str4;
                                }
                                map2.put(key, new C5742025p(strLIZJ, "open_router", str2));
                            }
                        }
                    }
                }
            }
            Map<String, C5742025p> map3 = secRouterRelatedEvent.LIZIZ;
            if (map3 == null) {
                Intrinsics.throwNpe();
            }
            return SequencesKt___SequencesKt.map(MapsKt___MapsKt.asSequence(map3), new Function1<Map.Entry<? extends String, ? extends C5742025p>, RouterRelatedLog>() { // from class: com.bytedance.squirtle.security.logbook.event.SecRouterRelatedEvent$generateAsyncLog$1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ RouterRelatedLog invoke(Map.Entry<? extends String, ? extends C5742025p> entry2) {
                    int iIntValue;
                    Map.Entry<? extends String, ? extends C5742025p> entry3 = entry2;
                    SecRouterRelatedEvent secRouterRelatedEvent2 = secRouterRelatedEvent;
                    String key2 = entry3.getKey();
                    C5742025p value2 = entry3.getValue();
                    secRouterRelatedEvent2.getClass();
                    LinkedHashSet linkedHashSet = new LinkedHashSet();
                    String str5 = secRouterRelatedEvent2.LJ.LJFF;
                    if (str5 != null) {
                        linkedHashSet.add(str5);
                    }
                    linkedHashSet.add(value2.LIZIZ);
                    String str6 = value2.LIZ;
                    C5745025s c5745025s = secRouterRelatedEvent2.LJ;
                    Uri uri = c5745025s.LIZIZ;
                    String str7 = c5745025s.LIZJ;
                    long j = c5745025s.LIZLLL;
                    Integer num = AnonymousClass0262.LIZ.LJI().get(secRouterRelatedEvent2.LJ.LIZIZ.getHost());
                    if (num == null && (num = AnonymousClass0262.LIZ.LJI().get("__default")) == null) {
                        iIntValue = Constants.ASSEMBLE_PUSH_RETRY_INTERVAL;
                    } else {
                        iIntValue = num.intValue();
                    }
                    RouterRelatedLog routerRelatedLog = new RouterRelatedLog(str6, uri, str7, j, j + iIntValue, C1235900i9p.LIZ(secRouterRelatedEvent2.LJFF), value2.LIZJ, secRouterRelatedEvent2.LJ.LIZ, secRouterRelatedEvent2.LIZLLL);
                    Iterator it4 = linkedHashSet.iterator();
                    while (it4.hasNext()) {
                        String str8 = (String) it4.next();
                        if (!Intrinsics.areEqual(str8, "diverse_deeplink") && !StringsKt__StringsJVMKt.startsWith$default(str8, "target", false, 2, null)) {
                            LinkedHashMap linkedHashMap = (LinkedHashMap) routerRelatedLog.LJI;
                            Object linkedHashSet2 = linkedHashMap.get(str8);
                            if (linkedHashSet2 == null) {
                                linkedHashSet2 = new LinkedHashSet();
                                linkedHashMap.put(str8, linkedHashSet2);
                            }
                            ((Set) linkedHashSet2).add(key2);
                        } else {
                            routerRelatedLog.LJIIIIZZ.add(str8);
                        }
                    }
                    return routerRelatedLog;
                }
            });
        }
    });
    public final List<C5743025q> LIZJ = AnonymousClass0262.LIZ.LIZIZ();

    public SecRouterRelatedEvent(C5745025s c5745025s, RouteLogType routeLogType) {
        String strTrimEnd;
        this.LJ = c5745025s;
        this.LJFF = routeLogType;
        Uri uri = c5745025s.LIZIZ;
        String scheme = uri.getScheme();
        if (scheme != null && StringsKt__StringsJVMKt.startsWith$default(scheme, "http", false, 2, null)) {
            strTrimEnd = StringsKt__StringsKt.trimEnd(C026V.LIZLLL(new C02G4(uri), C026V.LIZIZ), '/');
        } else {
            strTrimEnd = StringsKt__StringsKt.trimEnd(C026V.LIZLLL(new C02G4(uri), C026V.LIZ), '/');
        }
        this.LIZLLL = strTrimEnd;
    }
}
