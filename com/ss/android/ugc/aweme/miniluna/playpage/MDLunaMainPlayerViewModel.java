package com.ss.android.ugc.aweme.miniluna.playpage;

import X.AbstractC2192671Akw;
import X.AbstractC2194381Anh;
import X.C18RH;
import X.C2187991AdO;
import X.C2188001AdP;
import X.C2188381Ae1;
import X.C2189241AfP;
import X.C2189431Afi;
import X.C2191221Aib;
import X.C2191341Ain;
import X.C2191621AjF;
import X.C2194581Ao1;
import Y.AConsumerS133S0100000_46;
import android.os.SystemClock;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable;
import com.ss.android.ugc.aweme.dsp.MDPageKey;
import com.ss.android.ugc.aweme.dsp.common.api.bean.dsp.DspScene;
import com.ss.android.ugc.aweme.dsp.common.utils.Type;
import com.ss.android.ugc.aweme.dsp.entrance.EntranceUtils;
import com.ss.android.ugc.aweme.dsp.playerservice.api.DspDataLoader;
import com.ss.android.ugc.aweme.dsp.playerservice.api.DspPlaylist;
import com.ss.android.ugc.aweme.dsp.playerservice.datasource.MDLunaDataSource;
import com.ss.android.ugc.aweme.dsp.playerservice.playlist.LunaDailyMixPlaylist;
import com.ss.android.ugc.aweme.external.CommentParams;
import com.ss.android.ugc.aweme.external.RequestParam;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.BehaviorSubject;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS111S0110000_46;
import kotlin.jvm.internal.ALambdaS68S0210000_46;
import kotlin.jvm.internal.ALambdaS90S0110000_20;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class MDLunaMainPlayerViewModel extends AbstractC2192671Akw {

    /* renamed from: J, reason: collision with root package name */
    public static final /* synthetic */ int f11278J = 0;
    public Type E;
    public boolean G;
    public boolean H;
    public RequestParam I;
    public final int D = 6;
    public final MutableLiveData<Unit> F = new MutableLiveData<>();

    @Override // com.ss.android.ugc.aweme.dsp.playpage.base.MDPlayerBaseViewModel
    public final int gl1() {
        return this.D;
    }

    @Override // com.ss.android.ugc.aweme.dsp.playpage.base.MDPlayerBaseViewModel
    public final C2189241AfP Zk1() {
        C2189241AfP c2189241AfP = C2189241AfP.LIZJ;
        return C2189241AfP.LJIIJ;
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

    @Override // X.AbstractC2192671Akw, com.ss.android.ugc.aweme.dsp.playpage.base.MDPlayerBaseViewModel, X.C1363370lTQ, androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        this.z = null;
        this.y = null;
        EventBusWrapper.unregister(this);
    }

    @Override // com.ss.android.ugc.aweme.dsp.playpage.base.MDPlayerBaseViewModel
    public final void fl1(boolean z) {
        DspPlaylist dspPlaylistLJIILIIL;
        DspDataLoader dspDataLoaderLJI;
        AbstractC2194381Anh abstractC2194381AnhAl1 = al1();
        if (abstractC2194381AnhAl1 != null && (dspPlaylistLJIILIIL = abstractC2194381AnhAl1.LJIILIIL()) != null && (dspDataLoaderLJI = dspPlaylistLJIILIIL.LJI()) != null && !dspDataLoaderLJI.LIZJ) {
            C2187991AdO c2187991AdO = new C2187991AdO();
            c2187991AdO.LIZ = this.D;
            c2187991AdO.LIZIZ = this.c;
            c2187991AdO.LIZLLL = Yk1();
            c2187991AdO.LJI = this.s;
            dspDataLoaderLJI.LIZJ(new C2188001AdP(c2187991AdO)).subscribe(new AConsumerS133S0100000_46((Function1) new ALambdaS930S0100000_46(this, 540), 89), new AConsumerS133S0100000_46((Function1) new ALambdaS90S0110000_20(z, this, 6), 89));
        }
    }

    @Override // com.ss.android.ugc.aweme.dsp.playpage.base.MDPlayerBaseViewModel
    public final void el1(boolean z) {
        DspDataLoader dspDataLoaderLJI;
        BehaviorSubject<List<IPlayable>> behaviorSubject;
        Disposable disposableSubscribe;
        if (this.G) {
            if (this.H) {
                RequestParam requestParam = this.I;
                if (requestParam != null) {
                    EntranceUtils entranceUtils = EntranceUtils.LIZ;
                    MDPageKey mDPageKey = this.d;
                    entranceUtils.getClass();
                    EntranceUtils.LJFF(mDPageKey, requestParam);
                    this.H = false;
                    return;
                }
                return;
            }
            MDPageKey mDPageKey2 = this.d;
            if (mDPageKey2 == null || (behaviorSubject = C2191621AjF.LIZJ(mDPageKey2).LJII) == null || (disposableSubscribe = behaviorSubject.subscribe(new AConsumerS133S0100000_46((Function1) new ALambdaS111S0110000_46(this, z, 13), 89), new AConsumerS133S0100000_46((Function1) new ALambdaS930S0100000_46(this, 538), 89))) == null) {
                return;
            }
            C2189431Afi.LIZ(disposableSubscribe, this);
            return;
        }
        C2189241AfP c2189241AfP = C2189241AfP.LJIIJ;
        if (c2189241AfP == null) {
            return;
        }
        C2191341Ain.LIZIZ = SystemClock.uptimeMillis();
        DspPlaylist dspPlaylistLIZ = C2188381Ae1.LIZ(c2189241AfP.LIZ, false);
        if (dspPlaylistLIZ == null || (dspDataLoaderLJI = dspPlaylistLIZ.LJI()) == null) {
            return;
        }
        C2187991AdO c2187991AdO = new C2187991AdO();
        c2187991AdO.LIZ = this.D;
        c2187991AdO.LIZIZ = this.c;
        c2187991AdO.LJI = this.s;
        Observable<List<C2194581Ao1>> observableLIZIZ = dspDataLoaderLJI.LIZIZ(new C2188001AdP(c2187991AdO));
        if (observableLIZIZ == null) {
            return;
        }
        observableLIZIZ.subscribe(new AConsumerS133S0100000_46((Function1) new ALambdaS68S0210000_46(this, dspPlaylistLIZ, z, 6), 89), new AConsumerS133S0100000_46((Function1) new ALambdaS930S0100000_46(this, 539), 89));
    }

    @Override // X.AbstractC2192671Akw, com.ss.android.ugc.aweme.dsp.playpage.base.MDPlayerBaseViewModel
    public final void cl1(DspScene scene, MDPageKey mDPageKey) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        super.cl1(scene, mDPageKey);
        EventBusWrapper.register(this);
    }

    @Override // X.AbstractC2192671Akw, com.ss.android.ugc.aweme.dsp.playpage.base.MDPlayerBaseViewModel, com.ss.android.ugc.aweme.player.queue.IMusicQueueListener
    public final void onCurrentDataSourceChanged(C2194581Ao1 c2194581Ao1, C18RH c18rh) {
        final MDLunaDataSource mDLunaDataSource;
        CommentParams insertCommentParams;
        AbstractC2194381Anh abstractC2194381AnhAl1;
        DspPlaylist dspPlaylistLJIILIIL;
        boolean z;
        super.onCurrentDataSourceChanged(c2194581Ao1, c18rh);
        if (c2194581Ao1 != null && (abstractC2194381AnhAl1 = al1()) != null && (dspPlaylistLJIILIIL = abstractC2194381AnhAl1.LJIILIIL()) != null && dspPlaylistLJIILIIL.LJIILJJIL(c2194581Ao1)) {
            if (dspPlaylistLJIILIIL.LJIILIIL(c2194581Ao1) == dspPlaylistLJIILIIL.LIZIZ().size() - 1 && (dspPlaylistLJIILIIL instanceof LunaDailyMixPlaylist)) {
                z = true;
            } else {
                z = false;
            }
            fl1(z);
        }
        if ((c2194581Ao1 instanceof MDLunaDataSource) && (mDLunaDataSource = (MDLunaDataSource) c2194581Ao1) != null && (insertCommentParams = mDLunaDataSource.getLunaOriginData().getInsertCommentParams()) != null && insertCommentParams.getShowComment()) {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "MDLunaMainPlayerViewModel_checkInsertCommentPanel");
            transmitHandler.post(new Runnable() { // from class: X.0lTu
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.w.postValue(new C1363680lTv(mDLunaDataSource));
                }
            });
        }
    }
}
