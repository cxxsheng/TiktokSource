package com.bytedance.ies.bullet.secure;

import X.C1545090qCW;
import android.net.Uri;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class WebViewPermissionKeva {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(162));
    public static final CopyOnWriteArrayList<String> LIZIZ = new CopyOnWriteArrayList<>();

    public static String LIZ(String str, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append('|');
        sb.append(str2);
        return StringBuilderCache.release(sb);
    }

    public static C1545090qCW LIZIZ(String origin, String resource) {
        Intrinsics.checkNotNullParameter(origin, "origin");
        Intrinsics.checkNotNullParameter(resource, "resource");
        String strLIZ = LIZ(origin, resource);
        Boolean boolValueOf = Boolean.valueOf(LIZIZ.contains(strLIZ));
        if (!boolValueOf.booleanValue()) {
            boolValueOf = null;
        }
        if (boolValueOf != null) {
            boolValueOf.booleanValue();
            return new C1545090qCW(true, false);
        }
        Lazy lazy = LIZ;
        if (!((Keva) lazy.getValue()).contains(strLIZ)) {
            return null;
        }
        return new C1545090qCW(((Keva) lazy.getValue()).getBoolean(strLIZ, false), true);
    }

    public static void LIZJ(String origin, String resource, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(origin, "origin");
        Intrinsics.checkNotNullParameter(resource, "resource");
        if (z2) {
            LIZIZ.add(LIZ(origin, resource));
            return;
        }
        Lazy lazy = LIZ;
        if (((Keva) lazy.getValue()).count() >= 80) {
            ((Keva) lazy.getValue()).clear();
        }
        ((Keva) lazy.getValue()).storeBoolean(LIZ(origin, resource), z);
    }

    public static void LIZLLL(Uri origin, List resourceList, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(origin, "origin");
        Intrinsics.checkNotNullParameter(resourceList, "resourceList");
        String string = origin.toString();
        Intrinsics.checkNotNullExpressionValue(string, "origin.toString()");
        Iterator it = resourceList.iterator();
        while (it.hasNext()) {
            LIZJ(string, (String) it.next(), z, z2);
        }
    }
}
