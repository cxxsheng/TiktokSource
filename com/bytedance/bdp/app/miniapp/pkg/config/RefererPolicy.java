package com.bytedance.bdp.app.miniapp.pkg.config;

import X.C1795330wi8;
import android.net.Uri;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.AFLambdaS333S0000000_35;
import kotlin.jvm.internal.ALambdaS866S0100000_35;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public final class RefererPolicy {
    public static final Lazy<JSONObject> LJIIIIZZ = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(120));
    public static final Lazy<JSONObject> LJIIIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(46));
    public static final Lazy<JSONObject> LJIIJ = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(43));
    public static final Lazy<Boolean> LJIIJJI = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(45));
    public static final Lazy<List<String>> LJIIL = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(44));
    public static final Lazy<String> LJIILIIL = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(42));
    public final JSONObject LIZ;
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 92));
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 91));
    public final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 96));
    public final Lazy LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 94));
    public final Lazy LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 95));
    public final Lazy LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 93));
    public final Lazy LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 90));

    public RefererPolicy(JSONObject jSONObject) {
        this.LIZ = jSONObject;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x003d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x006f A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZ(X.C1795330wi8 r7, android.net.Uri r8) {
        /*
            java.lang.String r1 = r7.LIZ
            java.lang.String r0 = "origin"
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            java.util.ArrayList<java.lang.String> r0 = r7.LIZJ
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L19
            java.util.ArrayList<java.lang.String> r0 = r7.LIZIZ
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L19
        L18:
            return r6
        L19:
            java.lang.String r5 = r8.getHost()
            r4 = 0
            if (r5 == 0) goto L2c
            java.util.ArrayList<java.lang.String> r1 = r7.LIZJ
            boolean r0 = r1 instanceof java.util.Collection
            if (r0 == 0) goto L3f
            boolean r0 = r1.isEmpty()
            if (r0 == 0) goto L3f
        L2c:
            r2 = 0
        L2d:
            java.util.ArrayList<java.lang.String> r1 = r7.LIZIZ
            java.lang.String r0 = r8.toString()
            boolean r0 = r1.contains(r0)
            if (r2 != 0) goto L18
            if (r0 != 0) goto L18
            if (r6 != 0) goto L6f
            r6 = 1
            return r6
        L3f:
            java.util.Iterator r3 = r1.iterator()
        L43:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L2c
            java.lang.Object r2 = r3.next()
            java.lang.String r2 = (java.lang.String) r2
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r2)
            if (r0 != 0) goto L6d
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r0 = 46
            r1.append(r0)
            r1.append(r2)
            java.lang.String r2 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r1 = 2
            r0 = 0
            boolean r0 = kotlin.text.StringsKt.endsWith$default(r5, r2, r4, r1, r0)
            if (r0 == 0) goto L43
        L6d:
            r2 = 1
            goto L2d
        L6f:
            r6 = 0
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bdp.app.miniapp.pkg.config.RefererPolicy.LIZ(X.0wi8, android.net.Uri):boolean");
    }

    public final boolean LIZIZ(String capacity, String url, String str) {
        Intrinsics.checkNotNullParameter(capacity, "capacity");
        Intrinsics.checkNotNullParameter(url, "url");
        Uri uri = Uri.parse(url);
        switch (capacity.hashCode()) {
            case -1893147933:
                if (!capacity.equals("canvasImage")) {
                    return false;
                }
                C1795330wi8 c1795330wi8 = (C1795330wi8) this.LIZJ.getValue();
                Intrinsics.checkNotNullExpressionValue(uri, "uri");
                return LIZ(c1795330wi8, uri);
            case -1383206285:
                if (!capacity.equals("previewImage")) {
                    return false;
                }
                C1795330wi8 c1795330wi82 = (C1795330wi8) this.LJFF.getValue();
                Intrinsics.checkNotNullExpressionValue(uri, "uri");
                return LIZ(c1795330wi82, uri);
            case -967670971:
                if (!capacity.equals("backgroundAudioManager")) {
                    return false;
                }
                C1795330wi8 c1795330wi83 = (C1795330wi8) this.LJII.getValue();
                Intrinsics.checkNotNullExpressionValue(uri, "uri");
                return LIZ(c1795330wi83, uri);
            case -714135953:
                if (!capacity.equals("innerAudioContext")) {
                    return false;
                }
                C1795330wi8 c1795330wi84 = (C1795330wi8) this.LJI.getValue();
                Intrinsics.checkNotNullExpressionValue(uri, "uri");
                return LIZ(c1795330wi84, uri);
            case 100313435:
                if (!capacity.equals("image")) {
                    return false;
                }
                if (!LJIIJJI.getValue().booleanValue() && !CollectionsKt___CollectionsKt.contains(LJIIL.getValue(), str)) {
                    return false;
                }
                C1795330wi8 c1795330wi85 = (C1795330wi8) this.LIZIZ.getValue();
                Intrinsics.checkNotNullExpressionValue(uri, "uri");
                return LIZ(c1795330wi85, uri);
            case 112202875:
                if (!capacity.equals(UGCMonitor.TYPE_VIDEO)) {
                    return false;
                }
                C1795330wi8 c1795330wi86 = (C1795330wi8) this.LIZLLL.getValue();
                Intrinsics.checkNotNullExpressionValue(uri, "uri");
                return LIZ(c1795330wi86, uri);
            case 777049837:
                if (!capacity.equals("livePlayer")) {
                    return false;
                }
                C1795330wi8 c1795330wi87 = (C1795330wi8) this.LJ.getValue();
                Intrinsics.checkNotNullExpressionValue(uri, "uri");
                return LIZ(c1795330wi87, uri);
            default:
                return false;
        }
    }
}
