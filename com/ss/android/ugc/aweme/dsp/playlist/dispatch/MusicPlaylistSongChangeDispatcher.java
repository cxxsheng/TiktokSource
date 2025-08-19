package com.ss.android.ugc.aweme.dsp.playlist.dispatch;

import X.C19902612nF;
import X.C19902712nG;
import X.C2186041AaF;
import X.C2194581Ao1;
import X.C2195511ApW;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.ALambdaS170S1100000_46;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.ALambdaS96S1000000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class MusicPlaylistSongChangeDispatcher {
    public static List<? extends C2194581Ao1> LIZ;
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(237));

    public static C2195511ApW LJI() {
        return (C2195511ApW) LIZIZ.getValue();
    }

    public static void LIZ(List sortedData) {
        Intrinsics.checkNotNullParameter(sortedData, "sortedData");
        LJI().LIZIZ(new ALambdaS930S0100000_46(sortedData, (List<C2186041AaF>) 351));
    }

    public static void LIZIZ(String playlistId) {
        Intrinsics.checkNotNullParameter(playlistId, "playlistId");
        LJI().LIZIZ(new ALambdaS96S1000000_46(playlistId, 13));
    }

    public static void LIZJ(List dataList) {
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        LJI().LIZIZ(new ALambdaS930S0100000_46(dataList, (List<C2186041AaF>) 352));
    }

    public static void LJFF(List dataList) {
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        LJI().LIZIZ(new ALambdaS930S0100000_46(dataList, (List<C2186041AaF>) 353));
    }

    public static void LIZLLL(String playlistId, List dataList) {
        Intrinsics.checkNotNullParameter(playlistId, "playlistId");
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        LJI().LIZIZ(new ALambdaS170S1100000_46(playlistId, (String) dataList, (List<? extends C2194581Ao1>) 7));
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(dataList, 10));
        Iterator it = dataList.iterator();
        while (it.hasNext()) {
            arrayList.add(((C2194581Ao1) it.next()).getId());
        }
        EventBusWrapper.post(new C19902612nF(playlistId, arrayList));
    }

    public static void LJ(String playlistId, List dataList) {
        Intrinsics.checkNotNullParameter(playlistId, "playlistId");
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        LJI().LIZIZ(new ALambdaS170S1100000_46(playlistId, (String) dataList, (List<? extends C2194581Ao1>) 8));
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(dataList, 10));
        Iterator it = dataList.iterator();
        while (it.hasNext()) {
            arrayList.add(((C2194581Ao1) it.next()).getId());
        }
        EventBusWrapper.post(new C19902712nG(playlistId, arrayList));
    }
}
