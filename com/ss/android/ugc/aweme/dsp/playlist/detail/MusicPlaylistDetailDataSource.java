package com.ss.android.ugc.aweme.dsp.playlist.detail;

import X.C2187861AdB;
import X.C2188401Ae3;
import X.C2189041Af5;
import X.C2194521Anv;
import X.C2194581Ao1;
import X.C807740Vfd;
import X.InterfaceC2190901Ai5;
import Y.AFunctionS477S0100000_46;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.dsp.common.repo.DspRepository;
import com.ss.android.ugc.aweme.dsp.playlist.dispatch.MusicPlaylistSongChangeDispatcher;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS170S1100000_46;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.ALambdaS96S1000000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class MusicPlaylistDetailDataSource {
    public static final List<MusicPlaylistWrapper> LIZ;
    public static String LIZIZ;
    public static String LIZJ;
    public static boolean LIZLLL;

    static {
        InterfaceC2190901Ai5 interfaceC2190901Ai5 = new InterfaceC2190901Ai5() { // from class: com.ss.android.ugc.aweme.dsp.playlist.detail.MusicPlaylistDetailDataSource.1
            @Override // X.InterfaceC2190901Ai5
            public final void H90(List<C2187861AdB> dataList) {
                Intrinsics.checkNotNullParameter(dataList, "dataList");
            }

            @Override // X.InterfaceC2190901Ai5
            public final void Io(List<? extends C2194521Anv> dataList) {
                Intrinsics.checkNotNullParameter(dataList, "dataList");
            }

            @Override // X.InterfaceC2190901Ai5
            public final void Wi0(String playlistId) {
                Intrinsics.checkNotNullParameter(playlistId, "playlistId");
            }

            @Override // X.InterfaceC2190901Ai5
            public final void qn(List<String> sortedData) {
                Intrinsics.checkNotNullParameter(sortedData, "sortedData");
            }

            @Override // X.InterfaceC2190901Ai5
            public final void R71(String playlistId, List<? extends C2194581Ao1> dataList) {
                Intrinsics.checkNotNullParameter(playlistId, "playlistId");
                Intrinsics.checkNotNullParameter(dataList, "dataList");
                if (Intrinsics.areEqual(playlistId, MusicPlaylistDetailDataSource.LIZIZ)) {
                    Iterator<T> it = dataList.iterator();
                    while (it.hasNext()) {
                        CollectionsKt__MutableCollectionsKt.removeAll((List) MusicPlaylistDetailDataSource.LIZ, (Function1) new ALambdaS930S0100000_46((C2194581Ao1) it.next(), 298));
                    }
                }
            }

            @Override // X.InterfaceC2190901Ai5
            public final void yK0(String playlistId, List<? extends C2194581Ao1> dataList) {
                Intrinsics.checkNotNullParameter(playlistId, "playlistId");
                Intrinsics.checkNotNullParameter(dataList, "dataList");
                if (Intrinsics.areEqual(playlistId, MusicPlaylistDetailDataSource.LIZIZ) && ((ArrayList) MusicPlaylistDetailDataSource.LIZ).size() > 0) {
                    for (C2194581Ao1 c2194581Ao1 : dataList) {
                        if (c2194581Ao1 instanceof C2194521Anv) {
                            c2194581Ao1.setSourceQueue(MusicPlaylistDetailDataSource.LIZJ);
                        }
                    }
                    List<MusicPlaylistWrapper> list = MusicPlaylistDetailDataSource.LIZ;
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(dataList, 10));
                    for (Object obj : dataList) {
                        C2189041Af5 c2189041Af5 = new C2189041Af5();
                        c2189041Af5.setData(obj);
                        arrayList.add(c2189041Af5);
                    }
                    ((ArrayList) list).addAll(1, arrayList);
                }
            }
        };
        List<? extends C2194581Ao1> list = MusicPlaylistSongChangeDispatcher.LIZ;
        MusicPlaylistSongChangeDispatcher.LJI().LIZ(interfaceC2190901Ai5);
        LIZ = new ArrayList();
        LIZIZ = "";
        LIZJ = "";
    }

    public static void LIZIZ() {
        ((ArrayList) LIZ).clear();
        LIZJ = "";
        LIZLLL = false;
        LIZIZ = "";
    }

    public static void LIZ(String playlistId) {
        Intrinsics.checkNotNullParameter(playlistId, "playlistId");
        if (TextUtils.equals(playlistId, LIZIZ)) {
            ((ArrayList) LIZ).clear();
            LIZJ = "";
            LIZLLL = false;
            LIZIZ = "";
        }
    }

    public static Observable LIZJ(String playlistId, Integer num, String queueName, boolean z) {
        int iLJIILLIIL;
        Intrinsics.checkNotNullParameter(playlistId, "playlistId");
        Intrinsics.checkNotNullParameter(queueName, "queueName");
        if (z && num != null && num.intValue() == 4) {
            iLJIILLIIL = C807740Vfd.LIZ().LJIILLIIL();
        } else {
            iLJIILLIIL = 10;
        }
        Observable map = DspRepository.LJIIIZ(true, 0L, playlistId, z, iLJIILLIIL, 202).map(new AFunctionS477S0100000_46(new ALambdaS96S1000000_46(queueName, 10), 17));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }

    public static Observable LIZLLL(int i, long j, String playlistId, Integer num, String queueName, boolean z) {
        Intrinsics.checkNotNullParameter(playlistId, "playlistId");
        Intrinsics.checkNotNullParameter(queueName, "queueName");
        int iLIZ = C2188401Ae3.LIZ();
        if (z && num != null && num.intValue() == 4) {
            iLIZ = C807740Vfd.LIZ().LJIILLIIL();
        }
        Observable map = DspRepository.LJIIIZ(false, j, playlistId, z, iLIZ, i).map(new AFunctionS477S0100000_46(new ALambdaS96S1000000_46(queueName, 11), 17)).map(new AFunctionS477S0100000_46(new ALambdaS170S1100000_46(num, playlistId, 5), 17));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }
}
