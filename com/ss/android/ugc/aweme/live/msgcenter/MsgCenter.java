package com.ss.android.ugc.aweme.live.msgcenter;

import X.C2236861Ca1;
import X.C2243861ClJ;
import X.C2243901ClN;
import X.C774380UJd;
import X.InterfaceC2243781ClB;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.live.msgcenter.interfaces.ReleaseScene;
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
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class MsgCenter implements InterfaceC2243781ClB, JsEventSubscriber {
    public static final MsgCenter a;
    public static final Lazy b;
    public static final C2243861ClJ c;
    public static final List<InterfaceC2243781ClB> d;

    public final ConcurrentHashMap<String, CopyOnWriteArrayList<C2243901ClN>> LJ() {
        return (ConcurrentHashMap) b.getValue();
    }

    static {
        MsgCenter msgCenter = new MsgCenter();
        a = msgCenter;
        b = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(379));
        C2243861ClJ c2243861ClJ = new C2243861ClJ();
        c = c2243861ClJ;
        d = CollectionsKt__CollectionsKt.listOf((Object[]) new InterfaceC2243781ClB[]{new InterfaceC2243781ClB() { // from class: X.1ClD
            @Override // X.InterfaceC2243781ClB
            public final boolean LIZ(C2243901ClN subscriber) {
                Intrinsics.checkNotNullParameter(subscriber, "subscriber");
                C2322381Fof.LIZ("register_msg_subscriber", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("msg_name", subscriber.LIZ), TuplesKt.to("msg_extra", String.valueOf(subscriber.LIZIZ))));
                return true;
            }

            @Override // X.InterfaceC2243781ClB
            public final void LIZLLL(C2243901ClN subscriber) {
                Intrinsics.checkNotNullParameter(subscriber, "subscriber");
                C2322381Fof.LIZ("unregister_msg_subscriber", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("msg_name", subscriber.LIZ), TuplesKt.to("msg_extra", String.valueOf(subscriber.LIZIZ))));
            }

            @Override // X.InterfaceC2243781ClB
            public final void LIZIZ(ReleaseScene scene, Map<String, ? extends Object> map) {
                Intrinsics.checkNotNullParameter(scene, "scene");
                C2322381Fof.LIZ("release_msg_center", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("msg_release_scene", scene.toString()), TuplesKt.to("msg_extra", String.valueOf(map))));
            }

            @Override // X.InterfaceC2243781ClB
            public final boolean LIZJ(C2236861Ca1 msg, C2243901ClN c2243901ClN) {
                String string;
                Intrinsics.checkNotNullParameter(msg, "msg");
                Pair[] pairArr = new Pair[4];
                pairArr[0] = TuplesKt.to("msg_name", msg.LIZ);
                pairArr[1] = TuplesKt.to("msg_params", String.valueOf(msg.LIZIZ));
                pairArr[2] = TuplesKt.to("msg_extra", String.valueOf(msg.LIZJ));
                if (c2243901ClN == null || (string = c2243901ClN.toString()) == null) {
                    string = "";
                }
                pairArr[3] = TuplesKt.to("msg_target", string);
                C2322381Fof.LIZ("post_live_life_msg", MapsKt__MapsKt.mutableMapOf(pairArr));
                return false;
            }
        }, c2243861ClJ, new InterfaceC2243781ClB() { // from class: X.1ClA
            @Override // X.InterfaceC2243781ClB
            public final boolean LIZ(C2243901ClN subscriber) {
                Intrinsics.checkNotNullParameter(subscriber, "subscriber");
                return true;
            }

            @Override // X.InterfaceC2243781ClB
            public final void LIZLLL(C2243901ClN subscriber) {
                Intrinsics.checkNotNullParameter(subscriber, "subscriber");
            }

            @Override // X.InterfaceC2243781ClB
            public final void LIZIZ(ReleaseScene scene, Map<String, ? extends Object> map) {
                Intrinsics.checkNotNullParameter(scene, "scene");
            }

            @Override // X.InterfaceC2243781ClB
            public final boolean LIZJ(C2236861Ca1 msg, C2243901ClN c2243901ClN) {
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
                    if (c2243901ClN != null && (map = c2243901ClN.LIZIZ) != null) {
                        obj2 = map.get("expect_type");
                    }
                    if ((obj2 instanceof Integer) && obj2 != null) {
                        if (Intrinsics.areEqual(obj2, obj)) {
                            C2243901ClN.LIZ(c2243901ClN, msg.LIZ, msg.LIZIZ);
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

    public static boolean LJI(C2243901ClN subscriber) {
        Intrinsics.checkNotNullParameter(subscriber, "subscriber");
        Iterator<T> it = d.iterator();
        boolean zLIZ = false;
        while (it.hasNext()) {
            zLIZ = ((InterfaceC2243781ClB) it.next()).LIZ(subscriber);
        }
        return zLIZ;
    }

    public static void LJII(C2243901ClN subscriber) {
        Intrinsics.checkNotNullParameter(subscriber, "subscriber");
        Iterator<T> it = d.iterator();
        while (it.hasNext()) {
            ((InterfaceC2243781ClB) it.next()).LIZLLL(subscriber);
        }
    }

    @Override // X.InterfaceC2243781ClB
    public final boolean LIZ(C2243901ClN subscriber) {
        Intrinsics.checkNotNullParameter(subscriber, "subscriber");
        String str = subscriber.LIZ;
        CopyOnWriteArrayList<C2243901ClN> copyOnWriteArrayList = LJ().get(str);
        if (copyOnWriteArrayList == null) {
            copyOnWriteArrayList = new CopyOnWriteArrayList<>();
        }
        if (copyOnWriteArrayList.isEmpty()) {
            EventCenter.registerJsEventSubscriber(str, this);
        }
        if (copyOnWriteArrayList.contains(subscriber)) {
            return false;
        }
        ConcurrentHashMap<String, CopyOnWriteArrayList<C2243901ClN>> concurrentHashMapLJ = LJ();
        copyOnWriteArrayList.add(subscriber);
        concurrentHashMapLJ.put(str, copyOnWriteArrayList);
        return true;
    }

    @Override // X.InterfaceC2243781ClB
    public final void LIZLLL(C2243901ClN subscriber) {
        Intrinsics.checkNotNullParameter(subscriber, "subscriber");
        CopyOnWriteArrayList<C2243901ClN> copyOnWriteArrayList = LJ().get(subscriber.LIZ);
        if (copyOnWriteArrayList != null && !copyOnWriteArrayList.isEmpty()) {
            copyOnWriteArrayList.remove(subscriber);
            if (copyOnWriteArrayList.isEmpty()) {
                LJ().remove(subscriber.LIZ);
                EventCenter.unregisterJsEventSubscriber(subscriber.LIZ, this);
            }
        }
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
            LJFF(new C2236861Ca1(eventName, linkedHashMap, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("from_event_center", Boolean.TRUE))));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.msg18.MsgCenter", "orec1jse", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public final void LJFF(C2236861Ca1 msg) {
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
        CopyOnWriteArrayList<C2243901ClN> copyOnWriteArrayList = LJ().get(msg.LIZ);
        if (copyOnWriteArrayList != null) {
            ArrayList arrayList = new ArrayList();
            Iterator<C2243901ClN> it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                C2243901ClN next = it.next();
                C2243901ClN c2243901ClN = next;
                Map<String, Object> map2 = msg.LIZJ;
                if (map2 == null || (obj = map2.get("target_biz_id")) == null) {
                    obj = null;
                }
                if (!(obj instanceof String)) {
                    obj = null;
                }
                Map<String, Object> map3 = c2243901ClN.LIZIZ;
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
                    C2243901ClN c2243901ClN2 = (C2243901ClN) it2.next();
                    Iterator<InterfaceC2243781ClB> it3 = d.iterator();
                    while (it3.hasNext() && !it3.next().LIZJ(msg, c2243901ClN2)) {
                    }
                }
                return;
            }
        }
        Iterator<T> it4 = d.iterator();
        while (it4.hasNext()) {
            ((InterfaceC2243781ClB) it4.next()).LIZJ(msg, null);
        }
    }

    @Override // X.InterfaceC2243781ClB
    public final boolean LIZJ(C2236861Ca1 msg, C2243901ClN c2243901ClN) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (c2243901ClN != null) {
            C2243901ClN.LIZ(c2243901ClN, msg.LIZ, msg.LIZIZ);
            if (Unit.INSTANCE != null) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // X.InterfaceC2243781ClB
    public final void LIZIZ(ReleaseScene scene, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        int i = C774380UJd.LIZ[scene.ordinal()];
        MsgCenter msgCenter = a;
        if (i != 1) {
            if (i == 2) {
                Set<String> setKeySet = LJ().keySet();
                Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
                for (String str : setKeySet) {
                    Intrinsics.checkNotNull(str);
                    EventCenter.unregisterJsEventSubscriber(str, msgCenter);
                }
                LJ().clear();
                return;
            }
            throw new NoWhenBranchMatchedException();
        }
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        Iterator<Map.Entry<String, CopyOnWriteArrayList<C2243901ClN>>> it = LJ().entrySet().iterator();
        while (it.hasNext()) {
            for (C2243901ClN c2243901ClN : it.next().getValue()) {
                Map<String, Object> map2 = c2243901ClN.LIZIZ;
                if (map2 != null && Intrinsics.areEqual(Boolean.TRUE, map2.get("global_listener"))) {
                    String str2 = c2243901ClN.LIZ;
                    CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) concurrentHashMap.get(str2);
                    if (copyOnWriteArrayList == null) {
                        copyOnWriteArrayList = new CopyOnWriteArrayList();
                    }
                    copyOnWriteArrayList.add(c2243901ClN);
                    concurrentHashMap.put(str2, copyOnWriteArrayList);
                }
            }
        }
        Set<String> setKeySet2 = LJ().keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet2, "<get-keys>(...)");
        for (String str3 : setKeySet2) {
            if (!concurrentHashMap.containsKey(str3)) {
                Intrinsics.checkNotNull(str3);
                EventCenter.unregisterJsEventSubscriber(str3, msgCenter);
            }
        }
        ConcurrentHashMap<String, CopyOnWriteArrayList<C2243901ClN>> concurrentHashMapLJ = LJ();
        concurrentHashMapLJ.clear();
        concurrentHashMapLJ.putAll(concurrentHashMap);
    }
}
