package com.ss.android.ugc.aweme.utils;

import X.C764880Tsh;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class StoryPermissionBeforePublishChecker {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(695));
    public static final ConcurrentHashMap<String, C764880Tsh> LIZIZ = new ConcurrentHashMap<>();
    public static final CopyOnWriteArrayList<String> LIZJ = new CopyOnWriteArrayList<>();

    public static void LIZIZ(int i, int i2, String creationId, List dontShareList) {
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        Intrinsics.checkNotNullParameter(dontShareList, "dontShareList");
        if (!((Boolean) LIZ.getValue()).booleanValue()) {
            return;
        }
        ConcurrentHashMap<String, C764880Tsh> concurrentHashMap = LIZIZ;
        C764880Tsh c764880Tsh = concurrentHashMap.get(creationId);
        if (c764880Tsh == null) {
            c764880Tsh = new C764880Tsh(dontShareList, i, i2);
        }
        c764880Tsh.LIZ = i;
        c764880Tsh.LIZLLL = dontShareList;
        c764880Tsh.LIZIZ = i2;
        concurrentHashMap.put(creationId, c764880Tsh);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00d4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(java.lang.String r17, int r18, java.lang.Integer r19, java.util.List r20, java.lang.String r21) {
        /*
            Method dump skipped, instructions count: 218
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.utils.StoryPermissionBeforePublishChecker.LIZ(java.lang.String, int, java.lang.Integer, java.util.List, java.lang.String):void");
    }
}
