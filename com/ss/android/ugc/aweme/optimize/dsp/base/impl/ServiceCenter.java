package com.ss.android.ugc.aweme.optimize.dsp.base.impl;

import X.C2199841AwV;
import X.C2199851AwW;
import X.InterfaceC2194801AoN;
import X.InterfaceC2199861AwX;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS405S0000000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class ServiceCenter {
    public static final ServiceCenter LIZ = new ServiceCenter();
    public static final ConcurrentHashMap<String, C2199841AwV> LIZIZ = new ConcurrentHashMap<>();

    public static void LJ(String namespace) {
        Intrinsics.checkNotNullParameter(namespace, "namespace");
        C2199841AwV c2199841AwVRemove = LIZIZ.remove(namespace);
        if (c2199841AwVRemove != null) {
            AFLambdaS405S0000000_46 action = AFLambdaS405S0000000_46.get$arr$(248);
            Intrinsics.checkNotNullParameter(action, "action");
            Iterator<Map.Entry<String, InterfaceC2199861AwX>> it = c2199841AwVRemove.LIZ.entrySet().iterator();
            while (it.hasNext()) {
                action.invoke(c2199841AwVRemove.LIZ.remove(it.next().getKey()));
            }
        }
    }

    public static C2199841AwV LIZJ(String namespace, ConcurrentHashMap concurrentHashMap) {
        C2199841AwV c2199841AwV = (C2199841AwV) concurrentHashMap.get(namespace);
        if (c2199841AwV == null) {
            C2199851AwW c2199851AwW = new C2199851AwW();
            Intrinsics.checkNotNullParameter(namespace, "namespace");
            c2199851AwW.LIZIZ = namespace;
            C2199841AwV c2199841AwV2 = new C2199841AwV(c2199851AwW);
            concurrentHashMap.put(namespace, c2199841AwV2);
            return c2199841AwV2;
        }
        return c2199841AwV;
    }

    public static InterfaceC2199861AwX LIZLLL(Class clazz, String namespace) {
        Intrinsics.checkNotNullParameter(namespace, "namespace");
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        C2199841AwV c2199841AwVLIZJ = LIZJ(namespace, LIZIZ);
        String name = clazz.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        InterfaceC2199861AwX interfaceC2199861AwX = c2199841AwVLIZJ.LIZ.get(name);
        if (!(interfaceC2199861AwX instanceof InterfaceC2199861AwX)) {
            return null;
        }
        return interfaceC2199861AwX;
    }

    public static InterfaceC2199861AwX LJFF(Class clazz, String namespace) {
        Intrinsics.checkNotNullParameter(namespace, "namespace");
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        C2199841AwV c2199841AwV = LIZIZ.get(namespace);
        if (c2199841AwV != null) {
            String name = clazz.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            InterfaceC2199861AwX interfaceC2199861AwXRemove = c2199841AwV.LIZ.remove(name);
            if (interfaceC2199861AwXRemove != null) {
                interfaceC2199861AwXRemove.onUnRegister();
                return interfaceC2199861AwXRemove;
            }
            return null;
        }
        return null;
    }

    public final ServiceCenter LIZIZ(String namespace, Class clazz, InterfaceC2199861AwX serviceInst) {
        Intrinsics.checkNotNullParameter(namespace, "namespace");
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(serviceInst, "serviceInst");
        C2199841AwV c2199841AwVLIZJ = LIZJ(namespace, LIZIZ);
        String name = clazz.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        c2199841AwVLIZJ.LIZ(serviceInst, name);
        return this;
    }

    public final ServiceCenter LIZ(String namespace, Class clazz, InterfaceC2194801AoN serviceInst, Function1 action) {
        Intrinsics.checkNotNullParameter(namespace, "namespace");
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(serviceInst, "serviceInst");
        Intrinsics.checkNotNullParameter(action, "action");
        C2199841AwV c2199841AwVLIZJ = LIZJ(namespace, LIZIZ);
        String name = clazz.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        c2199841AwVLIZJ.LIZ(serviceInst, name);
        action.invoke(serviceInst);
        return this;
    }
}
