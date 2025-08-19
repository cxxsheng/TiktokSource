package com.ss.android.ugc.aweme.minilunaplayer.views.lyrics.longlyrics.indicatorlyrics;

import X.AbstractC2194381Anh;
import X.AbstractC2198651Aua;
import X.AbstractC2198771Aum;
import X.C1363370lTQ;
import X.C2193521AmJ;
import X.C2194261AnV;
import X.C2194581Ao1;
import X.C2198591AuU;
import X.C2198611AuW;
import X.C2198641AuZ;
import X.C2198781Aun;
import X.C2198831Aus;
import X.C2198861Auv;
import X.InterfaceC2198901Auz;
import X.InterfaceC2255908lu;
import X.InterfaceC675090QTg;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.dsp.playerservice.datasource.MDLunaDataSource;
import com.ss.android.ugc.aweme.minilunaplayer.views.lyrics.longlyrics.indicatorlyrics.indicator.UpdateIndicatorViewType;
import com.ss.android.ugc.aweme.minilunaplayer.views.lyrics.longlyrics.indicatorlyrics.lyrics.LyricsLiveDataController;
import com.ss.android.ugc.aweme.minilunaplayer.views.lyrics.longlyrics.indicatorlyrics.lyrics.data.UpdateLyricsMethod;
import com.ss.android.ugc.aweme.minilunaplayer.views.lyrics.longlyrics.indicatorlyrics.lyrics.view.viewholder.LyricView;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class IndicatorAndLyricsViewModel extends C1363370lTQ implements InterfaceC2255908lu, InterfaceC675090QTg, InterfaceC2198901Auz {
    public final ArrayList<AbstractC2198651Aua<?>> c = new ArrayList<>();
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 872));
    public final MutableLiveData e = Zk1().a;
    public final MutableLiveData<Boolean> f = Zk1().c;
    public final Lazy g;
    public final MutableLiveData h;
    public final MutableLiveData<C2198861Auv> i;
    public final MutableLiveData<C2198831Aus> j;
    public AbstractC2194381Anh k;

    @Override // X.InterfaceC2255908lu
    public void onReceiveFirstMoveEvent() {
        Zk1().onReceiveFirstMoveEvent();
    }

    @Override // X.InterfaceC2255908lu
    public void onReceiveUpEvent() {
        Zk1().onReceiveUpEvent();
    }

    public final LyricsLiveDataController Zk1() {
        return (LyricsLiveDataController) this.d.getValue();
    }

    @Override // X.C1363370lTQ, androidx.lifecycle.ViewModel
    public final void onCleared() {
        Iterator<AbstractC2198651Aua<?>> it = this.c.iterator();
        while (it.hasNext()) {
            it.next().LIZ();
        }
        super.onCleared();
    }

    @Override // X.InterfaceC2198901Auz
    public final void Vr0() {
        int iLongValue;
        AbstractC2194381Anh abstractC2194381Anh = this.k;
        if (abstractC2194381Anh != null) {
            Long lYk1 = null;
            Integer numLJFF = Zk1().LJFF(null, null);
            if (numLJFF != null) {
                lYk1 = Yk1(numLJFF.intValue());
            }
            MutableLiveData<C2198831Aus> mutableLiveData = this.j;
            Long lLJIIIIZZ = abstractC2194381Anh.LJIIIIZZ();
            if (lLJIIIIZZ != null) {
                iLongValue = (int) lLJIIIIZZ.longValue();
            } else {
                iLongValue = 0;
            }
            mutableLiveData.postValue(new C2198831Aus(numLJFF, lYk1, iLongValue));
        }
    }

    public IndicatorAndLyricsViewModel() {
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 871));
        this.g = lazy;
        this.h = ((AbstractC2198651Aua) lazy.getValue()).a;
        this.i = new MutableLiveData<>();
        this.j = new MutableLiveData<>();
    }

    @Override // X.InterfaceC675090QTg
    public final void ko0(LyricView lyricView) {
        Intrinsics.checkNotNullParameter(lyricView, "lyricView");
    }

    public final Long Yk1(int i) {
        AbstractC2198771Aum abstractC2198771Aum;
        CopyOnWriteArrayList<AbstractC2198771Aum> copyOnWriteArrayList = Zk1().f;
        if (copyOnWriteArrayList != null) {
            abstractC2198771Aum = (AbstractC2198771Aum) CollectionsKt___CollectionsKt.getOrNull(copyOnWriteArrayList, i);
        } else {
            abstractC2198771Aum = null;
        }
        if (!(abstractC2198771Aum instanceof C2198641AuZ)) {
            return null;
        }
        return Long.valueOf(((C2198641AuZ) abstractC2198771Aum).LJ.b);
    }

    public final void al1(UpdateIndicatorViewType updateIndicatorViewType) {
        Integer num;
        Intrinsics.checkNotNullParameter(updateIndicatorViewType, "updateIndicatorViewType");
        C2198591AuU c2198591AuU = (C2198591AuU) this.g.getValue();
        c2198591AuU.getClass();
        Disposable disposable = c2198591AuU.c;
        if (disposable != null) {
            disposable.dispose();
        }
        C2198781Aun c2198781Aun = (C2198781Aun) c2198591AuU.a.getValue();
        String str = null;
        if (c2198781Aun != null) {
            num = c2198781Aun.LIZIZ;
        } else {
            num = null;
        }
        C2198781Aun c2198781Aun2 = (C2198781Aun) c2198591AuU.a.getValue();
        if (c2198781Aun2 != null) {
            str = c2198781Aun2.LIZJ;
        }
        c2198591AuU.LIZIZ(new C2198781Aun(updateIndicatorViewType, num, str, false, true));
    }

    public final void bl1(int i) {
        C2194581Ao1 current;
        long jLIZIZ;
        MDLunaDataSource mDLunaDataSource;
        Long lYk1 = Yk1(i);
        if (lYk1 == null) {
            C2194261AnV.LIZIZ.LIZIZ("IndicatorAndLyricsViewModel, start seek player to lyric and play startTime is null", null, null);
            return;
        }
        AbstractC2194381Anh abstractC2194381Anh = this.k;
        if (abstractC2194381Anh != null) {
            long jLongValue = lYk1.longValue();
            AbstractC2194381Anh abstractC2194381Anh2 = this.k;
            if (abstractC2194381Anh2 != null) {
                current = abstractC2194381Anh2.getCurrent();
            } else {
                current = null;
            }
            if ((current instanceof MDLunaDataSource) && (mDLunaDataSource = (MDLunaDataSource) current) != null) {
                jLIZIZ = C2193521AmJ.LIZIZ(mDLunaDataSource);
            } else {
                jLIZIZ = 0;
            }
            AbstractC2194381Anh.LJJIIZ(abstractC2194381Anh, jLongValue - jLIZIZ);
        }
        AbstractC2194381Anh abstractC2194381Anh3 = this.k;
        if (abstractC2194381Anh3 != null) {
            abstractC2194381Anh3.LJJIIJZLJL(null);
        }
    }

    @Override // X.InterfaceC2198901Auz
    public final void BB0(UpdateIndicatorViewType updateIndicatorViewType) {
        LyricsLiveDataController lyricsLiveDataControllerZk1;
        List<AbstractC2198771Aum> listLIZLLL;
        Intrinsics.checkNotNullParameter(updateIndicatorViewType, "updateIndicatorViewType");
        if (updateIndicatorViewType != UpdateIndicatorViewType.SCROLL_CONTRIBUTOR_SENTENCES && (listLIZLLL = (lyricsLiveDataControllerZk1 = Zk1()).LIZLLL()) != null) {
            Iterator it = ((CopyOnWriteArrayList) listLIZLLL).iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                AbstractC2198771Aum abstractC2198771Aum = (AbstractC2198771Aum) it.next();
                if (abstractC2198771Aum instanceof C2198641AuZ) {
                    C2198641AuZ c2198641AuZ = (C2198641AuZ) abstractC2198771Aum;
                    if (Intrinsics.areEqual(c2198641AuZ.LJIIJ, Boolean.TRUE)) {
                        c2198641AuZ.LJIIJ = Boolean.FALSE;
                        break;
                    }
                }
            }
            Integer num = lyricsLiveDataControllerZk1.g;
            if (num != null) {
                lyricsLiveDataControllerZk1.LIZIZ(new C2198611AuW(listLIZLLL, Integer.valueOf(num.intValue()), lyricsLiveDataControllerZk1.j, UpdateLyricsMethod.SELECTED_LYRIC_CHANGED));
            }
        }
    }

    @Override // X.InterfaceC2255908lu
    public final void y70(Integer num, Integer num2) {
        Zk1().y70(num, num2);
        ((C2198591AuU) this.g.getValue()).y70(num, num2);
    }

    @Override // X.InterfaceC675080QTf
    public final void em(Boolean bool, Integer num) {
        AbstractC2194381Anh abstractC2194381Anh = this.k;
        if (abstractC2194381Anh != null) {
            Integer numLJFF = Zk1().LJFF(null, null);
            if (numLJFF != null) {
                Yk1(numLJFF.intValue());
            }
            LyricsLiveDataController lyricsLiveDataControllerZk1 = Zk1();
            if (num == null) {
                lyricsLiveDataControllerZk1.getClass();
            } else {
                CopyOnWriteArrayList<AbstractC2198771Aum> copyOnWriteArrayList = lyricsLiveDataControllerZk1.f;
                if (copyOnWriteArrayList != null) {
                    CollectionsKt___CollectionsKt.getOrNull(copyOnWriteArrayList, num.intValue());
                }
            }
            MutableLiveData<C2198861Auv> mutableLiveData = this.i;
            Long lLJIIIIZZ = abstractC2194381Anh.LJIIIIZZ();
            if (lLJIIIIZZ != null) {
                lLJIIIIZZ.longValue();
            }
            mutableLiveData.postValue(new C2198861Auv(num, bool));
        }
    }

    public final void cl1(Boolean bool, boolean z, int i, long j, boolean z2, UpdateIndicatorViewType updateIndicatorViewType) {
        Intrinsics.checkNotNullParameter(updateIndicatorViewType, "updateIndicatorViewType");
        if (this.k != null) {
            ((C2198591AuU) this.g.getValue()).LIZJ(Boolean.TRUE, z, i, j, z2, updateIndicatorViewType);
        }
    }
}
