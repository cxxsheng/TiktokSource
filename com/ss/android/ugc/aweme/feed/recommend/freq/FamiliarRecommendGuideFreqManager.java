package com.ss.android.ugc.aweme.feed.recommend.freq;

import X.C1024190ceM;
import androidx.core.util.Pair;
import com.bytedance.keva.Keva;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes35.dex */
public final class FamiliarRecommendGuideFreqManager {
    public static final FamiliarRecommendGuideFreqManager LIZ;
    public static final /* synthetic */ KProperty<Object>[] LIZIZ;
    public static final CopyOnWriteArraySet<String> LIZJ;
    public static final C1024190ceM LIZLLL;
    public static final Lazy LJ;
    public static final Lazy LJFF;
    public static List<Pair<String, Boolean>> LJI;

    public static Keva LIZ() {
        return (Keva) LJFF.getValue();
    }

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(FamiliarRecommendGuideFreqManager.class, "tagDiskShowCount", "getTagDiskShowCount()I", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        LIZIZ = new KProperty[]{mutablePropertyReference1Impl};
        LIZ = new FamiliarRecommendGuideFreqManager();
        LIZJ = new CopyOnWriteArraySet<>();
        LIZLLL = new C1024190ceM(8, "tag_total_show_cnt", "RecommendToFriendsSnackBarManager", false);
        LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(563));
        LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(564));
        LJI = new ArrayList();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0099  */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v4, types: [java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZIZ(java.lang.String r19, java.lang.String[] r20) {
        /*
            Method dump skipped, instructions count: 384
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.recommend.freq.FamiliarRecommendGuideFreqManager.LIZIZ(java.lang.String, java.lang.String[]):boolean");
    }
}
