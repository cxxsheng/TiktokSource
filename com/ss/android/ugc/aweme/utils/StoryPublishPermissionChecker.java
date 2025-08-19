package com.ss.android.ugc.aweme.utils;

import X.C764880Tsh;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class StoryPublishPermissionChecker {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(696));
    public static final ConcurrentHashMap<String, C764880Tsh> LIZIZ = new ConcurrentHashMap<>();
    public static final CopyOnWriteArrayList<String> LIZJ = new CopyOnWriteArrayList<>();
    public static final Keva LIZLLL = Keva.getRepo("story_publish_checker");

    public static boolean LIZIZ() {
        return ((Boolean) LIZ.getValue()).booleanValue();
    }

    public static void LIZLLL(String creationId) {
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        if (!LIZIZ()) {
            return;
        }
        LIZIZ.remove(creationId);
        LIZJ.clear();
        Keva keva = LIZLLL;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("story_publish_permission_item");
        sb.append(creationId);
        keva.erase(StringBuilderCache.release(sb));
    }

    public static void LIZJ(int i, int i2, String creationId, List dontShareList) {
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        Intrinsics.checkNotNullParameter(dontShareList, "dontShareList");
        if (!LIZIZ()) {
            return;
        }
        ConcurrentHashMap<String, C764880Tsh> concurrentHashMap = LIZIZ;
        C764880Tsh c764880Tsh = concurrentHashMap.get(creationId);
        if (c764880Tsh == null) {
            c764880Tsh = new C764880Tsh(dontShareList, i, i2);
        }
        c764880Tsh.LIZ = i;
        c764880Tsh.LIZJ = true;
        c764880Tsh.LIZLLL = dontShareList;
        c764880Tsh.LIZIZ = i2;
        concurrentHashMap.put(creationId, c764880Tsh);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x006d A[PHI: r16
      0x006d: PHI (r16v1 boolean) = (r16v0 boolean), (r16v4 boolean), (r16v4 boolean), (r16v4 boolean), (r16v4 boolean) binds: [B:58:0x0141, B:17:0x0052, B:18:0x0054, B:19:0x0056, B:27:0x006b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0114  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZ(final boolean r26, final boolean r27, final java.lang.String r28, final int r29, int r30, final java.util.List r31, final java.lang.String r32, final java.lang.String r33) {
        /*
            Method dump skipped, instructions count: 325
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.utils.StoryPublishPermissionChecker.LIZ(boolean, boolean, java.lang.String, int, int, java.util.List, java.lang.String, java.lang.String):boolean");
    }
}
