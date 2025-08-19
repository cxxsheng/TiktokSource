package com.ss.android.ugc.aweme.commercialize.utils;

import X.C966050b8a;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;

/* loaded from: classes17.dex */
public final class FeedSlideSource {
    public static final FeedSlideSource LIZ = new FeedSlideSource();
    public static final C966050b8a LIZIZ = new C966050b8a(0);
    public static int LIZJ = -1;
    public static int LIZLLL = -1;
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(426));
    public static final Map<Integer, C966050b8a> LJFF = new LinkedHashMap();

    public static boolean LIZ(int i) {
        if (((Boolean) LJ.getValue()).booleanValue()) {
            Map<Integer, C966050b8a> map = LJFF;
            Integer numValueOf = Integer.valueOf(i);
            LinkedHashMap linkedHashMap = (LinkedHashMap) map;
            Object obj = linkedHashMap.get(numValueOf);
            if (obj == null) {
                obj = LIZIZ;
                linkedHashMap.put(numValueOf, obj);
            }
            C966050b8a c966050b8a = (C966050b8a) obj;
            if (c966050b8a.LIZJ < c966050b8a.LIZIZ) {
                return true;
            }
            return false;
        }
        if (LIZLLL < LIZJ) {
            return true;
        }
        return false;
    }

    public static void LIZIZ(int i, int i2) {
        LIZJ = LIZLLL;
        LIZLLL = i2;
        if (((Boolean) LJ.getValue()).booleanValue()) {
            Map<Integer, C966050b8a> map = LJFF;
            Integer numValueOf = Integer.valueOf(i);
            LinkedHashMap linkedHashMap = (LinkedHashMap) map;
            Object obj = linkedHashMap.get(numValueOf);
            if (obj == null) {
                obj = LIZIZ;
                linkedHashMap.put(numValueOf, obj);
            }
            C966050b8a c966050b8a = (C966050b8a) obj;
            if (c966050b8a.LIZIZ == -1 && !c966050b8a.LIZ.getAndSet(true)) {
                obj = null;
            }
            C966050b8a c966050b8a2 = (C966050b8a) obj;
            if (c966050b8a2 != null) {
                c966050b8a2.LIZIZ = c966050b8a2.LIZJ;
                c966050b8a2.LIZJ = i2;
            }
        }
    }
}
