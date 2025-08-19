package com.ss.android.ugc.aweme.custom;

import X.AbstractC2192671Akw;
import X.AbstractC2194381Anh;
import X.C18RH;
import X.C2187991AdO;
import X.C2188001AdP;
import X.C2189431Afi;
import X.C2191221Aib;
import X.C2191621AjF;
import X.C2194581Ao1;
import X.C2195581Apd;
import Y.AConsumerS133S0100000_46;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.dsp.MDPageKey;
import com.ss.android.ugc.aweme.dsp.common.api.bean.dsp.DspScene;
import com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil;
import com.ss.android.ugc.aweme.dsp.playerservice.api.DspDataLoader;
import com.ss.android.ugc.aweme.dsp.playerservice.api.DspPlaylist;
import com.ss.android.ugc.aweme.external.RequestParam;
import com.ss.android.ugc.aweme.player.player.PageContext;
import io.reactivex.disposables.Disposable;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS68S0210000_46;
import kotlin.jvm.internal.ALambdaS90S0110000_20;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class LunaCustomPlayerViewModel extends AbstractC2192671Akw {
    public final int D = 10;
    public RequestParam E;

    @Override // com.ss.android.ugc.aweme.dsp.playpage.base.MDPlayerBaseViewModel
    public final int gl1() {
        return this.D;
    }

    @Override // com.ss.android.ugc.aweme.dsp.playpage.base.MDPlayerBaseViewModel
    public final AbstractC2194381Anh al1() {
        C2191221Aib c2191221AibLIZLLL;
        MDPageKey mDPageKey = this.d;
        if (mDPageKey != null && (c2191221AibLIZLLL = C2191621AjF.LIZLLL(mDPageKey)) != null) {
            return c2191221AibLIZLLL.LIZJ;
        }
        return null;
    }

    @Override // X.AbstractC2192671Akw, com.ss.android.ugc.aweme.dsp.playpage.base.MDPlayerBaseViewModel, X.C1363370lTQ, androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        this.y = null;
        this.z = null;
    }

    @Override // com.ss.android.ugc.aweme.dsp.playpage.base.MDPlayerBaseViewModel, X.InterfaceC2199061AvF
    public final void onError(C2195581Apd errorCode) {
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
        int i = errorCode.LIZ;
        C2195581Apd c2195581Apd = C2195581Apd.LJFF;
        if (i == C2195581Apd.LJFF.LIZ) {
            UIUtils.displayToast(AppContextManager.INSTANCE.getApplicationContext(), R.string.__res_0x7f115fa1);
        }
    }

    @Override // com.ss.android.ugc.aweme.dsp.playpage.base.MDPlayerBaseViewModel
    public final void fl1(boolean z) {
        DspPlaylist dspPlaylistLJIILIIL;
        DspDataLoader dspDataLoaderLJI;
        String musicId;
        AbstractC2194381Anh abstractC2194381AnhAl1 = al1();
        if (abstractC2194381AnhAl1 != null && (dspPlaylistLJIILIIL = abstractC2194381AnhAl1.LJIILIIL()) != null && (dspDataLoaderLJI = dspPlaylistLJIILIIL.LJI()) != null) {
            C2187991AdO c2187991AdO = new C2187991AdO();
            c2187991AdO.LIZ = this.D;
            c2187991AdO.LIZIZ = this.c;
            c2187991AdO.LJI = this.s;
            RequestParam requestParam = this.E;
            if (requestParam != null) {
                musicId = requestParam.getMusicId();
            } else {
                musicId = null;
            }
            c2187991AdO.LIZJ = musicId;
            c2187991AdO.LIZLLL = Yk1();
            Disposable disposableSubscribe = dspDataLoaderLJI.LIZJ(new C2188001AdP(c2187991AdO)).subscribe(new AConsumerS133S0100000_46((Function1) new ALambdaS930S0100000_46(this, 180), 30), new AConsumerS133S0100000_46((Function1) new ALambdaS90S0110000_20(false, this, 2), 30));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
            C2189431Afi.LIZ(disposableSubscribe, this);
        }
    }

    @Override // com.ss.android.ugc.aweme.dsp.playpage.base.MDPlayerBaseViewModel
    public final void el1(boolean z) {
        C2194581Ao1 current;
        PageContext pageContext;
        DspPlaylist dspPlaylistLJIILIIL;
        DspPlaylist dspPlaylistLJIILIIL2;
        List<C2194581Ao1> listLIZIZ;
        AbstractC2194381Anh abstractC2194381AnhAl1 = al1();
        if (abstractC2194381AnhAl1 == null || (dspPlaylistLJIILIIL2 = abstractC2194381AnhAl1.LJIILIIL()) == null || (listLIZIZ = dspPlaylistLJIILIIL2.LIZIZ()) == null || listLIZIZ.size() != 0) {
            this.h.setValue(new C18RH("FROM_LOAD_DATA"));
            AbstractC2194381Anh abstractC2194381AnhAl12 = al1();
            if (abstractC2194381AnhAl12 != null && (current = abstractC2194381AnhAl12.getCurrent()) != null && (pageContext = this.b) != null) {
                MusicLoggerUtil.LJJIII(pageContext, "succeed", current);
            }
        }
        AbstractC2194381Anh abstractC2194381AnhAl13 = al1();
        if (abstractC2194381AnhAl13 != null && (dspPlaylistLJIILIIL = abstractC2194381AnhAl13.LJIILIIL()) != null) {
            DspDataLoader dspDataLoaderLJI = dspPlaylistLJIILIIL.LJI();
            C2187991AdO c2187991AdO = new C2187991AdO();
            c2187991AdO.LIZ = this.D;
            c2187991AdO.LIZIZ = this.c;
            c2187991AdO.LJI = this.s;
            dspDataLoaderLJI.LIZIZ(new C2188001AdP(c2187991AdO)).subscribe(new AConsumerS133S0100000_46((Function1) new ALambdaS68S0210000_46(this, z, dspPlaylistLJIILIIL, 1), 30), new AConsumerS133S0100000_46((Function1) new ALambdaS930S0100000_46(this, 179), 30));
        }
    }

    @Override // X.AbstractC2192671Akw, com.ss.android.ugc.aweme.dsp.playpage.base.MDPlayerBaseViewModel
    public final void cl1(DspScene scene, MDPageKey mDPageKey) {
        DspScene dspScene;
        Intrinsics.checkNotNullParameter(scene, "scene");
        super.cl1(scene, mDPageKey);
        RequestParam requestParam = this.E;
        if (requestParam != null && (dspScene = requestParam.getDspScene()) != null) {
            this.c = dspScene;
        }
    }

    @Override // X.AbstractC2192671Akw, com.ss.android.ugc.aweme.dsp.playpage.base.MDPlayerBaseViewModel, com.ss.android.ugc.aweme.player.queue.IMusicQueueListener
    public final void onCurrentDataSourceChanged(C2194581Ao1 c2194581Ao1, C18RH c18rh) {
        DspPlaylist dspPlaylistLJIILIIL;
        super.onCurrentDataSourceChanged(c2194581Ao1, c18rh);
        if (c2194581Ao1 != null) {
            AbstractC2194381Anh abstractC2194381AnhAl1 = al1();
            if (abstractC2194381AnhAl1 == null || (dspPlaylistLJIILIIL = abstractC2194381AnhAl1.LJIILIIL()) == null || dspPlaylistLJIILIIL.LJIILJJIL(c2194581Ao1)) {
                fl1(false);
            }
        }
    }
}
