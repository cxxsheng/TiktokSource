package com.bytedance.locallife.live.msgcenter;

import X.C1300590jqA;
import X.C2236851Ca0;
import X.C2243851ClI;
import X.C2243891ClM;
import X.InterfaceC2243831ClG;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.locallife.live.msgcenter.interfaces.ReleaseScene;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class MsgCenter implements InterfaceC2243831ClG, JsEventSubscriber {
    public static final MsgCenter a;
    public static final Lazy b;
    public static final C2243851ClI c;
    public static final List<InterfaceC2243831ClG> d;

    public final ConcurrentHashMap<String, CopyOnWriteArrayList<C2243891ClM>> LJ() {
        return (ConcurrentHashMap) b.getValue();
    }

    static {
        MsgCenter msgCenter = new MsgCenter();
        a = msgCenter;
        b = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(18));
        C2243851ClI c2243851ClI = new C2243851ClI();
        c = c2243851ClI;
        d = CollectionsKt__CollectionsKt.listOf((Object[]) new InterfaceC2243831ClG[]{new InterfaceC2243831ClG() { // from class: X.1ClE
            @Override // X.InterfaceC2243831ClG
            public final void LIZ(C2243891ClM subscriber) {
                Intrinsics.checkNotNullParameter(subscriber, "subscriber");
                C2322351Foc.LIZ("unregister_msg_subscriber", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("msg_name", subscriber.LIZ), TuplesKt.to("msg_extra", String.valueOf(subscriber.LIZIZ))));
            }

            @Override // X.InterfaceC2243831ClG
            public final boolean LIZIZ(C2243891ClM subscriber) {
                Intrinsics.checkNotNullParameter(subscriber, "subscriber");
                C2322351Foc.LIZ("register_msg_subscriber", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("msg_name", subscriber.LIZ), TuplesKt.to("msg_extra", String.valueOf(subscriber.LIZIZ))));
                return true;
            }

            @Override // X.InterfaceC2243831ClG
            public final void LIZLLL(ReleaseScene scene, Map<String, ? extends Object> map) {
                Intrinsics.checkNotNullParameter(scene, "scene");
                C2322351Foc.LIZ("release_msg_center", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("msg_release_scene", scene.toString()), TuplesKt.to("msg_extra", String.valueOf(map))));
            }

            @Override // X.InterfaceC2243831ClG
            public final boolean LIZJ(C2236851Ca0 msg, C2243891ClM c2243891ClM) {
                String string;
                Intrinsics.checkNotNullParameter(msg, "msg");
                Pair[] pairArr = new Pair[4];
                pairArr[0] = TuplesKt.to("msg_name", msg.LIZ);
                pairArr[1] = TuplesKt.to("msg_params", String.valueOf(msg.LIZIZ));
                pairArr[2] = TuplesKt.to("msg_extra", String.valueOf(msg.LIZJ));
                if (c2243891ClM == null || (string = c2243891ClM.toString()) == null) {
                    string = "";
                }
                pairArr[3] = TuplesKt.to("msg_target", string);
                C2322351Foc.LIZ("post_live_life_msg", MapsKt__MapsKt.mutableMapOf(pairArr));
                return false;
            }
        }, c2243851ClI, new InterfaceC2243831ClG() { // from class: X.1ClF
            @Override // X.InterfaceC2243831ClG
            public final void LIZ(C2243891ClM subscriber) {
                Intrinsics.checkNotNullParameter(subscriber, "subscriber");
            }

            @Override // X.InterfaceC2243831ClG
            public final boolean LIZIZ(C2243891ClM subscriber) {
                Intrinsics.checkNotNullParameter(subscriber, "subscriber");
                return true;
            }

            @Override // X.InterfaceC2243831ClG
            public final void LIZLLL(ReleaseScene scene, Map<String, ? extends Object> map) {
                Intrinsics.checkNotNullParameter(scene, "scene");
            }

            @Override // X.InterfaceC2243831ClG
            public final boolean LIZJ(C2236851Ca0 msg, C2243891ClM c2243891ClM) {
                Object obj;
                Map<String, Object> map;
                Intrinsics.checkNotNullParameter(msg, "msg");
                if (Intrinsics.areEqual(msg.LIZ, "poi_live_message_deliver")) {
                    Map<String, Object> map2 = msg.LIZIZ;
                    Object obj2 = null;
                    if (map2 != null) {
                        obj = map2.get("type");
                    } else {
                        obj = null;
                    }
                    if (!(obj instanceof Integer)) {
                        obj = null;
                    }
                    if (c2243891ClM != null && (map = c2243891ClM.LIZIZ) != null) {
                        obj2 = map.get("expect_type");
                    }
                    if ((obj2 instanceof Integer) && obj2 != null) {
                        if (Intrinsics.areEqual(obj2, obj)) {
                            C2243891ClM.LIZ(c2243891ClM, msg.LIZ, msg.LIZIZ);
                            return true;
                        }
                        return true;
                    }
                    return false;
                }
                return false;
            }
        }, msgCenter});
    }

    public static boolean LJI(C2243891ClM subscriber) {
        Intrinsics.checkNotNullParameter(subscriber, "subscriber");
        Iterator<T> it = d.iterator();
        boolean zLIZIZ = false;
        while (it.hasNext()) {
            zLIZIZ = ((InterfaceC2243831ClG) it.next()).LIZIZ(subscriber);
        }
        return zLIZIZ;
    }

    public static void LJII(C2243891ClM subscriber) {
        Intrinsics.checkNotNullParameter(subscriber, "subscriber");
        Iterator<T> it = d.iterator();
        while (it.hasNext()) {
            ((InterfaceC2243831ClG) it.next()).LIZ(subscriber);
        }
    }

    @Override // X.InterfaceC2243831ClG
    public final void LIZ(C2243891ClM subscriber) {
        Intrinsics.checkNotNullParameter(subscriber, "subscriber");
        CopyOnWriteArrayList<C2243891ClM> copyOnWriteArrayList = LJ().get(subscriber.LIZ);
        if (copyOnWriteArrayList != null && !copyOnWriteArrayList.isEmpty()) {
            copyOnWriteArrayList.remove(subscriber);
            if (copyOnWriteArrayList.isEmpty()) {
                LJ().remove(subscriber.LIZ);
                EventCenter.unregisterJsEventSubscriber(subscriber.LIZ, this);
            }
        }
    }

    @Override // X.InterfaceC2243831ClG
    public final boolean LIZIZ(C2243891ClM subscriber) {
        Intrinsics.checkNotNullParameter(subscriber, "subscriber");
        String str = subscriber.LIZ;
        CopyOnWriteArrayList<C2243891ClM> copyOnWriteArrayList = LJ().get(str);
        if (copyOnWriteArrayList == null) {
            copyOnWriteArrayList = new CopyOnWriteArrayList<>();
        }
        if (copyOnWriteArrayList.isEmpty()) {
            EventCenter.registerJsEventSubscriber(str, this);
        }
        if (copyOnWriteArrayList.contains(subscriber)) {
            return false;
        }
        ConcurrentHashMap<String, CopyOnWriteArrayList<C2243891ClM>> concurrentHashMapLJ = LJ();
        copyOnWriteArrayList.add(subscriber);
        concurrentHashMapLJ.put(str, copyOnWriteArrayList);
        return true;
    }

    @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
    public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
        LinkedHashMap linkedHashMap;
        Map<String, Object> map;
        Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
        try {
            String eventName = jsEvent.getEventName();
            XReadableMap params = jsEvent.getParams();
            if (params != null && (map = params.toMap()) != null) {
                linkedHashMap = new LinkedHashMap();
                for (Map.Entry<String, Object> entry : map.entrySet()) {
                    if (entry.getValue() != null) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
            } else {
                linkedHashMap = null;
            }
            LJFF(new C2236851Ca0(eventName, linkedHashMap, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("from_event_center", Boolean.TRUE))));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.l.msg18.MsgCenter", "orec1jse", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public final void LJFF(C2236851Ca0 msg) {
        Object obj;
        Object obj2;
        Object obj3;
        Intrinsics.checkNotNullParameter(msg, "msg");
        Map<String, Object> map = msg.LIZJ;
        if (map != null && Intrinsics.areEqual(Boolean.TRUE, map.get("except_transmit_to_event_center"))) {
            Event event = new Event(msg.LIZ, System.currentTimeMillis(), null);
            event.setMapParams(msg.LIZIZ);
            EventCenter.enqueueEvent(event);
            return;
        }
        CopyOnWriteArrayList<C2243891ClM> copyOnWriteArrayList = LJ().get(msg.LIZ);
        if (copyOnWriteArrayList != null) {
            ArrayList arrayList = new ArrayList();
            Iterator<C2243891ClM> it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                C2243891ClM next = it.next();
                C2243891ClM c2243891ClM = next;
                Map<String, Object> map2 = msg.LIZJ;
                if (map2 == null || (obj = map2.get("target_biz_id")) == null) {
                    obj = null;
                }
                if (!(obj instanceof String)) {
                    obj = null;
                }
                Map<String, Object> map3 = c2243891ClM.LIZIZ;
                if (map3 == null || (obj2 = map3.get("biz_id")) == null) {
                    obj2 = null;
                }
                if (!(obj2 instanceof String)) {
                    obj2 = null;
                }
                if (!Intrinsics.areEqual(obj, obj2)) {
                    Map<String, Object> map4 = msg.LIZJ;
                    if (map4 == null || (obj3 = map4.get("target_biz_id")) == null) {
                        obj3 = null;
                    }
                    if (!(obj3 instanceof String) || obj3 == null) {
                    }
                }
                arrayList.add(next);
            }
            if (!arrayList.isEmpty()) {
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    C2243891ClM c2243891ClM2 = (C2243891ClM) it2.next();
                    Iterator<InterfaceC2243831ClG> it3 = d.iterator();
                    while (it3.hasNext() && !it3.next().LIZJ(msg, c2243891ClM2)) {
                    }
                }
                return;
            }
        }
        Iterator<T> it4 = d.iterator();
        while (it4.hasNext()) {
            ((InterfaceC2243831ClG) it4.next()).LIZJ(msg, null);
        }
    }

    @Override // X.InterfaceC2243831ClG
    public final boolean LIZJ(C2236851Ca0 msg, C2243891ClM c2243891ClM) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (c2243891ClM != null) {
            C2243891ClM.LIZ(c2243891ClM, msg.LIZ, msg.LIZIZ);
            if (Unit.INSTANCE != null) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // X.InterfaceC2243831ClG
    public final void LIZLLL(ReleaseScene scene, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        int i = C1300590jqA.LIZ[scene.ordinal()];
        if (i != 1) {
            if (i == 2) {
                Set<String> setKeySet = LJ().keySet();
                Intrinsics.checkNotNullExpressionValue(setKeySet, "msgSubscribers.keys");
                for (String it : setKeySet) {
                    Intrinsics.checkNotNullExpressionValue(it, "it");
                    EventCenter.unregisterJsEventSubscriber(it, this);
                }
                LJ().clear();
                return;
            }
            return;
        }
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        Iterator<Map.Entry<String, CopyOnWriteArrayList<C2243891ClM>>> it2 = LJ().entrySet().iterator();
        while (it2.hasNext()) {
            for (C2243891ClM c2243891ClM : it2.next().getValue()) {
                Map<String, Object> map2 = c2243891ClM.LIZIZ;
                if (map2 != null && Intrinsics.areEqual(Boolean.TRUE, map2.get("global_listener"))) {
                    String str = c2243891ClM.LIZ;
                    CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) concurrentHashMap.get(str);
                    if (copyOnWriteArrayList == null) {
                        copyOnWriteArrayList = new CopyOnWriteArrayList();
                    }
                    copyOnWriteArrayList.add(c2243891ClM);
                    concurrentHashMap.put(str, copyOnWriteArrayList);
                }
            }
        }
        Set<String> setKeySet2 = LJ().keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet2, "msgSubscribers.keys");
        for (String it3 : setKeySet2) {
            if (!concurrentHashMap.containsKey(it3)) {
                Intrinsics.checkNotNullExpressionValue(it3, "it");
                EventCenter.unregisterJsEventSubscriber(it3, this);
            }
        }
        ConcurrentHashMap<String, CopyOnWriteArrayList<C2243891ClM>> concurrentHashMapLJ = LJ();
        concurrentHashMapLJ.clear();
        concurrentHashMapLJ.putAll(concurrentHashMap);
    }
}
