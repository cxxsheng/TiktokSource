package com.ss.android.ugc.aweme.dsp.playpage.mainpage;

import X.AbstractC2194381Anh;
import X.C18RH;
import X.C2187991AdO;
import X.C2188001AdP;
import X.C2188381Ae1;
import X.C2189241AfP;
import X.C2189451Afk;
import X.C2191221Aib;
import X.C2191341Ain;
import X.C2191621AjF;
import X.C2194541Anx;
import X.C2194581Ao1;
import Y.AConsumerS133S0100000_46;
import android.os.SystemClock;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.dsp.MDPageKey;
import com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil;
import com.ss.android.ugc.aweme.dsp.common.utils.Type;
import com.ss.android.ugc.aweme.dsp.playerservice.api.DspDataLoader;
import com.ss.android.ugc.aweme.dsp.playerservice.api.DspPlaylist;
import com.ss.android.ugc.aweme.dsp.playerservice.playlist.RecommendPlaylist;
import com.ss.android.ugc.aweme.dsp.playpage.base.MDPlayerBaseViewModel;
import com.ss.android.ugc.aweme.musicdsp.MDMediaStruct;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS518S0200000_46;
import kotlin.jvm.internal.ALambdaS90S0110000_20;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class MainPlayerViewModel extends MDPlayerBaseViewModel {

    /* renamed from: t, reason: collision with root package name */
    public Type f9633t;
    public final int s = 6;
    public boolean u = true;
    public final MutableLiveData<Unit> v = new MutableLiveData<>();

    @Override // com.ss.android.ugc.aweme.dsp.playpage.base.MDPlayerBaseViewModel
    public final int gl1() {
        return this.s;
    }

    @Override // com.ss.android.ugc.aweme.dsp.playpage.base.MDPlayerBaseViewModel
    public final C2189241AfP Zk1() {
        C2189241AfP c2189241AfP = C2189241AfP.LIZJ;
        return C2189241AfP.LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.dsp.playpage.base.MDPlayerBaseViewModel
    public final AbstractC2194381Anh al1() {
        C2191221Aib c2191221AibLIZLLL;
        MDPageKey mDPageKey = this.d;
        if (mDPageKey != null && (c2191221AibLIZLLL = C2191621AjF.LIZLLL(mDPageKey)) != null) {
            return c2191221AibLIZLLL.LIZ;
        }
        return null;
    }

    public final void hl1(DspPlaylist dspPlaylist) {
        AbstractC2194381Anh abstractC2194381AnhAl1;
        AbstractC2194381Anh abstractC2194381AnhAl12 = al1();
        if (abstractC2194381AnhAl12 != null) {
            AbstractC2194381Anh.LJJIJ(abstractC2194381AnhAl12, dspPlaylist, new C18RH("FROM_CHANGE_PLAYLIST_AUTO_SET_DATA_SOURCE"), 4);
        }
        if (this.u && (abstractC2194381AnhAl1 = al1()) != null) {
            abstractC2194381AnhAl1.play(null);
        }
    }

    @Override // com.ss.android.ugc.aweme.dsp.playpage.base.MDPlayerBaseViewModel
    public final void fl1(boolean z) {
        DspPlaylist dspPlaylistLJIILIIL;
        DspDataLoader dspDataLoaderLJI;
        AbstractC2194381Anh abstractC2194381AnhAl1 = al1();
        if (abstractC2194381AnhAl1 != null && (dspPlaylistLJIILIIL = abstractC2194381AnhAl1.LJIILIIL()) != null && (dspDataLoaderLJI = dspPlaylistLJIILIIL.LJI()) != null) {
            C2187991AdO c2187991AdO = new C2187991AdO();
            c2187991AdO.LIZ = this.s;
            c2187991AdO.LIZIZ = this.c;
            c2187991AdO.LIZLLL = Yk1();
            dspDataLoaderLJI.LIZJ(new C2188001AdP(c2187991AdO)).subscribe(new AConsumerS133S0100000_46((Function1) new ALambdaS930S0100000_46(this, 365), 60), new AConsumerS133S0100000_46((Function1) new ALambdaS90S0110000_20(z, this, 4), 60));
        }
    }

    @Override // com.ss.android.ugc.aweme.dsp.playpage.base.MDPlayerBaseViewModel
    public final void el1(boolean z) {
        C2189451Afk c2189451AfkLIZJ;
        DspDataLoader dspDataLoaderLJI;
        ArrayList<MDMediaStruct> arrayList;
        int size;
        ArrayList<MDMediaStruct> arrayList2;
        C2189241AfP c2189241AfP = C2189241AfP.LIZJ;
        if (c2189241AfP != null) {
            C2191341Ain.LIZIZ = SystemClock.uptimeMillis();
            MDPageKey mDPageKey = this.d;
            if (mDPageKey != null) {
                c2189451AfkLIZJ = C2191621AjF.LIZJ(mDPageKey);
            } else {
                c2189451AfkLIZJ = null;
            }
            if (c2189451AfkLIZJ != null && (arrayList = c2189451AfkLIZJ.LIZ) != null && (size = arrayList.size()) > 0 && Intrinsics.areEqual(c2189241AfP, c2189241AfP)) {
                DspPlaylist dspPlaylistLIZ = C2188381Ae1.LIZ(c2189241AfP.LIZ, false);
                if (dspPlaylistLIZ != null) {
                    if (c2189451AfkLIZJ != null) {
                        arrayList2 = c2189451AfkLIZJ.LIZ;
                    } else {
                        arrayList2 = null;
                    }
                    dspPlaylistLIZ.LJFF(C2194541Anx.LIZJ(arrayList2, c2189241AfP));
                    dspPlaylistLIZ.setHasMore(true);
                }
                Type type = Type.TRANSLATE;
                this.f9633t = type;
                MusicLoggerUtil.LJJIIJ(type, size);
                C2191341Ain.LIZJ = SystemClock.uptimeMillis();
                if (c2189451AfkLIZJ != null) {
                    c2189451AfkLIZJ.LIZ = null;
                }
                hl1(dspPlaylistLIZ);
                fl1(false);
                this.f.setValue(Boolean.FALSE);
                this.v.setValue(null);
                return;
            }
            DspPlaylist dspPlaylistLIZ2 = C2188381Ae1.LIZ(c2189241AfP.LIZ, false);
            if (dspPlaylistLIZ2 == null || (dspDataLoaderLJI = dspPlaylistLIZ2.LJI()) == null) {
                return;
            }
            C2187991AdO c2187991AdO = new C2187991AdO();
            c2187991AdO.LIZ = this.s;
            c2187991AdO.LIZIZ = this.c;
            Observable<List<C2194581Ao1>> observableLIZIZ = dspDataLoaderLJI.LIZIZ(new C2188001AdP(c2187991AdO));
            if (observableLIZIZ == null) {
                return;
            }
            observableLIZIZ.subscribe(new AConsumerS133S0100000_46((Function1) new ALambdaS518S0200000_46(this, dspPlaylistLIZ2, 87), 60), new AConsumerS133S0100000_46((Function1) new ALambdaS930S0100000_46(this, 364), 60));
        }
    }

    @Override // com.ss.android.ugc.aweme.dsp.playpage.base.MDPlayerBaseViewModel, com.ss.android.ugc.aweme.player.queue.IMusicQueueListener
    public final void onCurrentDataSourceChanged(C2194581Ao1 c2194581Ao1, C18RH c18rh) {
        AbstractC2194381Anh abstractC2194381AnhAl1;
        DspPlaylist dspPlaylistLJIILIIL;
        super.onCurrentDataSourceChanged(c2194581Ao1, c18rh);
        if (c2194581Ao1 != null && (abstractC2194381AnhAl1 = al1()) != null && (dspPlaylistLJIILIIL = abstractC2194381AnhAl1.LJIILIIL()) != null && dspPlaylistLJIILIIL.LJIILJJIL(c2194581Ao1)) {
            boolean z = true;
            if (dspPlaylistLJIILIIL.LJIILIIL(c2194581Ao1) != dspPlaylistLJIILIIL.LIZIZ().size() - 1 || !(dspPlaylistLJIILIIL instanceof RecommendPlaylist)) {
                z = false;
            }
            fl1(z);
        }
    }
}
