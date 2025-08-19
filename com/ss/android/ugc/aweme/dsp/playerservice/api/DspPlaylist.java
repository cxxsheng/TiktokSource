package com.ss.android.ugc.aweme.dsp.playerservice.api;

import X.C1920200zxX;
import X.C2188241Adn;
import X.C2189241AfP;
import X.C2192501Akf;
import X.C2193281Alv;
import X.C2194521Anv;
import X.C2194581Ao1;
import X.C2195311ApC;
import X.InterfaceC2188361Adz;
import X.InterfaceC2188581AeL;
import X.InterfaceC2195061Aon;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.dsp.common.api.bean.dsp.CopyrightStatus;
import com.ss.android.ugc.aweme.player.queue.PlayMode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes42.dex */
public abstract class DspPlaylist implements InterfaceC2195061Aon {
    public int LJ;
    public InterfaceC2188361Adz LJI;
    public String LJII;
    public InterfaceC2188581AeL LJIIIZ;
    public boolean LIZ = true;
    public final CopyOnWriteArrayList<C2194581Ao1> LIZIZ = new CopyOnWriteArrayList<>();
    public final CopyOnWriteArrayList<C2194581Ao1> LIZJ = new CopyOnWriteArrayList<>();
    public final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(254));
    public final HashSet<String> LJFF = new HashSet<>();
    public final Lazy LJIIIIZZ = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(223));

    public abstract DspDataLoader LJI();

    public abstract PlayMode LJIIIZ();

    public abstract C2189241AfP LJIIJJI();

    public boolean LJIIL() {
        return false;
    }

    public boolean LJIILJJIL(C2194581Ao1 dataSource) {
        Intrinsics.checkNotNullParameter(dataSource, "dataSource");
        return false;
    }

    public abstract void LJIILL(PlayMode playMode);

    @Override // X.InterfaceC2195061Aon
    public String getId() {
        return "";
    }

    @Override // X.InterfaceC2195061Aon
    public void release() {
        this.LJIIIZ = null;
    }

    public CopyOnWriteArrayList<C2194581Ao1> LJII() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC2195061Aon
    public boolean getHasMore() {
        return this.LIZ;
    }

    @Override // X.InterfaceC2195061Aon
    public final List<C2194581Ao1> LIZIZ() {
        if (LJIIIZ() == PlayMode.SHUFFLE) {
            return this.LIZJ;
        }
        return LJII();
    }

    public final C2192501Akf LJIIIIZZ() {
        return (C2192501Akf) this.LJIIIIZZ.getValue();
    }

    public final ConcurrentHashMap<String, C1920200zxX> LJIIJ() {
        return (ConcurrentHashMap) this.LIZLLL.getValue();
    }

    public final void LJ() {
        LJII().clear();
        this.LIZJ.clear();
        this.LJFF.clear();
    }

    @Override // X.InterfaceC2195061Aon
    public void setHasMore(boolean z) {
        this.LIZ = z;
    }

    public final void setMQueueType(String str) {
        this.LJII = str;
    }

    public final void LJIILLIIL(C2194581Ao1 dataSource) {
        Intrinsics.checkNotNullParameter(dataSource, "dataSource");
        dataSource.setRiskInfo(LJIIJ().get(dataSource.getId()));
    }

    public int LJIILIIL(C2194581Ao1 dataSource) {
        Intrinsics.checkNotNullParameter(dataSource, "dataSource");
        Iterator<C2194581Ao1> it = LJII().iterator();
        int i = 0;
        while (it.hasNext()) {
            if (!Intrinsics.areEqual(dataSource.getId(), it.next().getId())) {
                i++;
            } else {
                return i;
            }
        }
        return -1;
    }

    public final void LJFF(List<C2194521Anv> infoList) {
        Intrinsics.checkNotNullParameter(infoList, "infoList");
        ArrayList arrayList = new ArrayList();
        CopyOnWriteArrayList<C2194521Anv> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
        for (C2194521Anv c2194521Anv : infoList) {
            CopyrightStatus copyrightStatus = c2194521Anv.LJIJ;
            if (copyrightStatus != null && copyrightStatus.canPlay()) {
                String str = c2194521Anv.LJFF;
                if (str != null) {
                    if (this.LJFF.contains(str)) {
                        arrayList.add(c2194521Anv);
                    } else {
                        this.LJFF.add(str);
                        LJII().add(c2194521Anv);
                        copyOnWriteArrayList.add(c2194521Anv);
                    }
                }
                LJIILLIIL(c2194521Anv);
            } else {
                arrayList.add(c2194521Anv);
            }
        }
        LIZLLL(copyOnWriteArrayList);
        infoList.removeAll(arrayList);
    }

    @Override // X.InterfaceC2195061Aon
    public final void LIZJ(PlayMode playMode) {
        String id;
        Object objCreateFailure;
        String id2;
        String id3;
        Intrinsics.checkNotNullParameter(playMode, "playMode");
        if (LJIIIIZZ().LIZ != null) {
            int i = -1;
            int i2 = 0;
            if (playMode == PlayMode.SHUFFLE) {
                Iterator<C2194581Ao1> it = LJII().iterator();
                int i3 = 0;
                while (true) {
                    if (it.hasNext()) {
                        String id4 = it.next().getId();
                        C2194581Ao1 c2194581Ao1 = LJIIIIZZ().LIZ;
                        if (c2194581Ao1 != null) {
                            id3 = c2194581Ao1.getId();
                        } else {
                            id3 = null;
                        }
                        if (Intrinsics.areEqual(id4, id3)) {
                            break;
                        } else {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                        break;
                    }
                }
                int iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(i3, this.LIZJ.size() - 1);
                Collections.shuffle(this.LIZJ);
                Iterator<C2194581Ao1> it2 = this.LIZJ.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    String id5 = it2.next().getId();
                    C2194581Ao1 c2194581Ao12 = LJIIIIZZ().LIZ;
                    if (c2194581Ao12 != null) {
                        id2 = c2194581Ao12.getId();
                    } else {
                        id2 = null;
                    }
                    if (Intrinsics.areEqual(id5, id2)) {
                        i = i2;
                        break;
                    }
                    i2++;
                }
                if (iCoerceAtMost >= 0 && i >= 0) {
                    try {
                        Collections.swap(this.LIZJ, iCoerceAtMost, i);
                        LIZ(iCoerceAtMost);
                        objCreateFailure = Unit.INSTANCE;
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ds.pla12.api.dsp3", "chaplmod1", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
                        LIZ(i);
                        return;
                    }
                    return;
                }
                return;
            }
            Iterator<C2194581Ao1> it3 = LJII().iterator();
            while (true) {
                if (!it3.hasNext()) {
                    break;
                }
                String id6 = it3.next().getId();
                C2194581Ao1 c2194581Ao13 = LJIIIIZZ().LIZ;
                if (c2194581Ao13 != null) {
                    id = c2194581Ao13.getId();
                } else {
                    id = null;
                }
                if (Intrinsics.areEqual(id6, id)) {
                    i = i2;
                    break;
                }
                i2++;
            }
            LIZ(i);
        }
    }

    public final void LIZLLL(CopyOnWriteArrayList<C2194521Anv> itemToShuffle) {
        String id;
        Intrinsics.checkNotNullParameter(itemToShuffle, "itemToShuffle");
        if (itemToShuffle.isEmpty()) {
            return;
        }
        if (LJIIIZ() == PlayMode.SHUFFLE) {
            if (LJIIIIZZ().LIZ == null) {
                LIZ(0);
                C2194521Anv c2194521AnvRemove = itemToShuffle.remove(0);
                Collections.shuffle(itemToShuffle);
                itemToShuffle.add(0, c2194521AnvRemove);
            } else {
                Iterator<C2194581Ao1> it = this.LIZJ.iterator();
                int i = 0;
                while (true) {
                    if (it.hasNext()) {
                        String id2 = it.next().getId();
                        C2194581Ao1 c2194581Ao1 = LJIIIIZZ().LIZ;
                        if (c2194581Ao1 != null) {
                            id = c2194581Ao1.getId();
                        } else {
                            id = null;
                        }
                        if (Intrinsics.areEqual(id2, id)) {
                            break;
                        } else {
                            i++;
                        }
                    } else {
                        i = -1;
                        break;
                    }
                }
                LIZ(i);
                itemToShuffle.addAll(new CopyOnWriteArrayList(this.LIZJ.subList(getCurrentIndex() + 1, this.LIZJ.size())));
                Collections.shuffle(itemToShuffle);
                itemToShuffle.addAll(0, new CopyOnWriteArrayList(this.LIZJ.subList(0, getCurrentIndex() + 1)));
                this.LIZJ.clear();
            }
        }
        this.LIZJ.addAll(itemToShuffle);
    }

    public final void filter2AddPlayListSong(List<C2194521Anv> infoList, boolean z) {
        Intrinsics.checkNotNullParameter(infoList, "infoList");
        ArrayList arrayList = new ArrayList();
        CopyOnWriteArrayList<C2194521Anv> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
        for (C2194521Anv c2194521Anv : infoList) {
            if (!C2188241Adn.LIZ(c2194521Anv) && (!z || !C2193281Alv.LIZ(c2194521Anv))) {
                arrayList.add(c2194521Anv);
            } else {
                C2195311ApC c2195311ApC = CopyrightStatus.Companion;
                Long dspStatus = c2194521Anv.getDspStatus();
                c2195311ApC.getClass();
                CopyrightStatus copyrightStatusLIZ = C2195311ApC.LIZ(dspStatus);
                if (copyrightStatusLIZ == null || !copyrightStatusLIZ.canPlay() || (!z && C2193281Alv.LIZ(c2194521Anv))) {
                    arrayList.add(c2194521Anv);
                } else {
                    String str = c2194521Anv.LJFF;
                    if (str != null) {
                        if (this.LJFF.contains(str)) {
                            arrayList.add(c2194521Anv);
                        } else {
                            this.LJFF.add(str);
                            LJII().add(c2194521Anv);
                            copyOnWriteArrayList.add(c2194521Anv);
                        }
                    }
                    LJIILLIIL(c2194521Anv);
                }
            }
        }
        LIZLLL(copyOnWriteArrayList);
        infoList.removeAll(arrayList);
    }
}
