package com.ss.android.ugc.aweme.discover.mixfeed.player.live;

import X.InterfaceC909250Zey;
import android.os.Bundle;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class SearchLiveStatusListenerDelegate implements InterfaceC909250Zey {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(730));

    @Override // com.bytedance.android.livesdkapi.paidlive.PaidLiveCallback
    public final void LLJJ(Bundle bundle) {
    }

    public final List<InterfaceC909250Zey> LIZLLL() {
        return (List) this.a.getValue();
    }

    @Override // X.InterfaceC909250Zey
    public final void LIZIZ() {
        List<InterfaceC909250Zey> listLIZLLL = LIZLLL();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZLLL, 10));
        Iterator<T> it = listLIZLLL.iterator();
        while (it.hasNext()) {
            ((InterfaceC909250Zey) it.next()).LIZIZ();
            arrayList.add(Unit.INSTANCE);
        }
    }

    @Override // X.InterfaceC909250Zey
    public final void LIZJ() {
        List<InterfaceC909250Zey> listLIZLLL = LIZLLL();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZLLL, 10));
        Iterator<T> it = listLIZLLL.iterator();
        while (it.hasNext()) {
            ((InterfaceC909250Zey) it.next()).LIZJ();
            arrayList.add(Unit.INSTANCE);
        }
    }

    @Override // X.InterfaceC909250Zey
    public final void LJ() {
        List<InterfaceC909250Zey> listLIZLLL = LIZLLL();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZLLL, 10));
        Iterator<T> it = listLIZLLL.iterator();
        while (it.hasNext()) {
            ((InterfaceC909250Zey) it.next()).LJ();
            arrayList.add(Unit.INSTANCE);
        }
    }

    @Override // X.InterfaceC909250Zey
    public final void LJFF() {
        List<InterfaceC909250Zey> listLIZLLL = LIZLLL();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZLLL, 10));
        Iterator<T> it = listLIZLLL.iterator();
        while (it.hasNext()) {
            ((InterfaceC909250Zey) it.next()).LJFF();
            arrayList.add(Unit.INSTANCE);
        }
    }

    @Override // X.InterfaceC909250Zey
    public final void onBind() {
        List<InterfaceC909250Zey> listLIZLLL = LIZLLL();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZLLL, 10));
        Iterator<T> it = listLIZLLL.iterator();
        while (it.hasNext()) {
            ((InterfaceC909250Zey) it.next()).onBind();
            arrayList.add(Unit.INSTANCE);
        }
    }

    @Override // X.InterfaceC909250Zey
    public final void onDestroy() {
        List<InterfaceC909250Zey> listLIZLLL = LIZLLL();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZLLL, 10));
        Iterator<T> it = listLIZLLL.iterator();
        while (it.hasNext()) {
            ((InterfaceC909250Zey) it.next()).onDestroy();
            arrayList.add(Unit.INSTANCE);
        }
    }

    @Override // X.InterfaceC909250Zey
    public final void onFinish() {
        List<InterfaceC909250Zey> listLIZLLL = LIZLLL();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZLLL, 10));
        Iterator<T> it = listLIZLLL.iterator();
        while (it.hasNext()) {
            ((InterfaceC909250Zey) it.next()).onFinish();
            arrayList.add(Unit.INSTANCE);
        }
    }

    @Override // X.InterfaceC909250Zey
    public final void onFirstFrame() {
        List<InterfaceC909250Zey> listLIZLLL = LIZLLL();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZLLL, 10));
        Iterator<T> it = listLIZLLL.iterator();
        while (it.hasNext()) {
            ((InterfaceC909250Zey) it.next()).onFirstFrame();
            arrayList.add(Unit.INSTANCE);
        }
    }

    @Override // X.InterfaceC909250Zey
    public final void onIdle() {
        List<InterfaceC909250Zey> listLIZLLL = LIZLLL();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZLLL, 10));
        Iterator<T> it = listLIZLLL.iterator();
        while (it.hasNext()) {
            ((InterfaceC909250Zey) it.next()).onIdle();
            arrayList.add(Unit.INSTANCE);
        }
    }

    @Override // X.InterfaceC909250Zey
    public final void onInit() {
        List<InterfaceC909250Zey> listLIZLLL = LIZLLL();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZLLL, 10));
        Iterator<T> it = listLIZLLL.iterator();
        while (it.hasNext()) {
            ((InterfaceC909250Zey) it.next()).onInit();
            arrayList.add(Unit.INSTANCE);
        }
    }

    @Override // X.InterfaceC909250Zey
    public final void onLoading() {
        List<InterfaceC909250Zey> listLIZLLL = LIZLLL();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZLLL, 10));
        Iterator<T> it = listLIZLLL.iterator();
        while (it.hasNext()) {
            ((InterfaceC909250Zey) it.next()).onLoading();
            arrayList.add(Unit.INSTANCE);
        }
    }

    @Override // X.InterfaceC909250Zey
    public final void onPause() {
        List<InterfaceC909250Zey> listLIZLLL = LIZLLL();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZLLL, 10));
        Iterator<T> it = listLIZLLL.iterator();
        while (it.hasNext()) {
            ((InterfaceC909250Zey) it.next()).onPause();
            arrayList.add(Unit.INSTANCE);
        }
    }

    @Override // X.InterfaceC909250Zey
    public final void onPlaying() {
        List<InterfaceC909250Zey> listLIZLLL = LIZLLL();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZLLL, 10));
        Iterator<T> it = listLIZLLL.iterator();
        while (it.hasNext()) {
            ((InterfaceC909250Zey) it.next()).onPlaying();
            arrayList.add(Unit.INSTANCE);
        }
    }

    @Override // X.InterfaceC909250Zey
    public final void onStop() {
        List<InterfaceC909250Zey> listLIZLLL = LIZLLL();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZLLL, 10));
        Iterator<T> it = listLIZLLL.iterator();
        while (it.hasNext()) {
            ((InterfaceC909250Zey) it.next()).onStop();
            arrayList.add(Unit.INSTANCE);
        }
    }

    @Override // X.InterfaceC909250Zey
    public final void onError(String info) {
        Intrinsics.checkNotNullParameter(info, "info");
        List<InterfaceC909250Zey> listLIZLLL = LIZLLL();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZLLL, 10));
        Iterator<T> it = listLIZLLL.iterator();
        while (it.hasNext()) {
            ((InterfaceC909250Zey) it.next()).onError(info);
            arrayList.add(Unit.INSTANCE);
        }
    }

    @Override // X.InterfaceC909250Zey, com.bytedance.android.livesdkapi.paidlive.PaidLiveCallback
    public final void refreshStreamUrl(IRoom iRoom) {
        List<InterfaceC909250Zey> listLIZLLL = LIZLLL();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZLLL, 10));
        Iterator<T> it = listLIZLLL.iterator();
        while (it.hasNext()) {
            ((InterfaceC909250Zey) it.next()).refreshStreamUrl(iRoom);
            arrayList.add(Unit.INSTANCE);
        }
    }

    @Override // X.InterfaceC909250Zey, com.bytedance.android.livesdkapi.paidlive.PaidLiveCallback
    public final void LIZ(int i, Long l, String str, boolean z) {
        List<InterfaceC909250Zey> listLIZLLL = LIZLLL();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZLLL, 10));
        Iterator<T> it = listLIZLLL.iterator();
        while (it.hasNext()) {
            ((InterfaceC909250Zey) it.next()).LIZ(i, l, str, z);
            arrayList.add(Unit.INSTANCE);
        }
    }
}
