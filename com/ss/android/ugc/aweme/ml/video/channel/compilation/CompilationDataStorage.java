package com.ss.android.ugc.aweme.ml.video.channel.compilation;

import X.C1693080u3D;
import X.C1694520u5X;
import X.C21629519e6;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.longervideo.utils.LongerVideoSizeUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class CompilationDataStorage {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(388));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(389));

    public static Aweme LIZ(String mixId, String str) {
        Intrinsics.checkNotNullParameter(mixId, "mixId");
        List list = (List) ((Map) LIZ.getValue()).get(mixId);
        if (list == null) {
            return null;
        }
        Iterator it = list.iterator();
        int i = 0;
        int i2 = 0;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            if (Intrinsics.areEqual(((Aweme) next).getAid(), str)) {
                i = i2;
                break;
            }
            i2 = i3;
        }
        return (Aweme) CollectionsKt___CollectionsKt.getOrNull(list, i + 1);
    }

    public static boolean LIZIZ(String mixId, List data) {
        Intrinsics.checkNotNullParameter(mixId, "mixId");
        Intrinsics.checkNotNullParameter(data, "data");
        ArrayList arrayList = new ArrayList();
        for (Object obj : data) {
            Aweme aweme = (Aweme) obj;
            boolean zIsHorizontal = LongerVideoSizeUtils.isHorizontal(aweme);
            boolean zLIZ = LongerVideoSizeUtils.LIZ(aweme);
            if (C21629519e6.LJJLIIJ(aweme) && (zIsHorizontal || zLIZ)) {
                if (!C21629519e6.LJIILIIL(aweme) && !C1693080u3D.LIZLLL(aweme) && !C1694520u5X.LIZIZ.LJIIJJI(aweme)) {
                    arrayList.add(obj);
                }
            }
        }
        if (arrayList.isEmpty()) {
            return false;
        }
        Lazy lazy = LIZ;
        if (((Map) lazy.getValue()).get(mixId) == null) {
            ((Map) lazy.getValue()).put(mixId, CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList));
        } else {
            List list = (List) ((Map) lazy.getValue()).get(mixId);
            if (list != null) {
                ArrayList arrayList2 = new ArrayList();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    if (!list.contains(next)) {
                        arrayList2.add(next);
                    }
                }
                if (!arrayList2.isEmpty()) {
                    list.addAll(arrayList2);
                    return true;
                }
            }
        }
        return true;
    }
}
