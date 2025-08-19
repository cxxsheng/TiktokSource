package com.ss.android.ugc.aweme.dsp.playpage.singlepage.subpage;

import X.AbstractC2194381Anh;
import X.C18RH;
import X.C2187991AdO;
import X.C2188001AdP;
import X.C2191221Aib;
import X.C2191621AjF;
import X.C2194581Ao1;
import Y.AConsumerS133S0100000_46;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.dsp.MDPageKey;
import com.ss.android.ugc.aweme.dsp.TabInfo;
import com.ss.android.ugc.aweme.dsp.guider.background.BackgroundPlayableGuideLogicCenter;
import com.ss.android.ugc.aweme.dsp.playerservice.api.DspDataLoader;
import com.ss.android.ugc.aweme.dsp.playerservice.api.DspPlaylist;
import com.ss.android.ugc.aweme.dsp.playpage.base.MDPlayerBaseViewModel;
import com.ss.android.ugc.aweme.player.queue.PlayMode;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS68S0210000_46;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class SubPlayerViewModel extends MDPlayerBaseViewModel {
    public final int s = 6;

    /* renamed from: t, reason: collision with root package name */
    public TabInfo f9638t;
    public BackgroundPlayableGuideLogicCenter u;
    public String v;

    @Override // com.ss.android.ugc.aweme.dsp.playpage.base.MDPlayerBaseViewModel
    public final int gl1() {
        return this.s;
    }

    @Override // com.ss.android.ugc.aweme.dsp.playpage.base.MDPlayerBaseViewModel
    public final AbstractC2194381Anh al1() {
        MDPageKey mDPageKey = this.d;
        if (mDPageKey != null) {
            if (Intrinsics.areEqual(this.v, "TYPE_CONTROLLER_MAIN")) {
                C2191221Aib c2191221AibLIZLLL = C2191621AjF.LIZLLL(mDPageKey);
                if (c2191221AibLIZLLL != null) {
                    return c2191221AibLIZLLL.LIZ;
                }
                return null;
            }
            C2191221Aib c2191221AibLIZLLL2 = C2191621AjF.LIZLLL(mDPageKey);
            if (c2191221AibLIZLLL2 != null) {
                return c2191221AibLIZLLL2.LIZIZ;
            }
            return null;
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.dsp.playpage.base.MDPlayerBaseViewModel, com.ss.android.ugc.aweme.player.queue.IMusicQueueListener
    public final void onPlayModeChanged(PlayMode mode) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        TransmitHandler transmitHandler = new TransmitHandler();
        QmiHandler.setName2(transmitHandler, "SubPlayerViewModel_onPlayModeChanged");
        transmitHandler.post(new Runnable() { // from class: X.1Akj
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.i.setValue(null);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.dsp.playpage.base.MDPlayerBaseViewModel
    public final void el1(boolean z) {
        DspPlaylist dspPlaylistLJIILIIL;
        AbstractC2194381Anh abstractC2194381AnhAl1 = al1();
        if (abstractC2194381AnhAl1 != null && (dspPlaylistLJIILIIL = abstractC2194381AnhAl1.LJIILIIL()) != null) {
            DspDataLoader dspDataLoaderLJI = dspPlaylistLJIILIIL.LJI();
            C2187991AdO c2187991AdO = new C2187991AdO();
            c2187991AdO.LIZ = this.s;
            c2187991AdO.LIZIZ = this.c;
            c2187991AdO.LIZLLL = Yk1();
            dspDataLoaderLJI.LIZIZ(new C2188001AdP(c2187991AdO)).subscribe(new AConsumerS133S0100000_46((Function1) new ALambdaS68S0210000_46(this, z, dspPlaylistLJIILIIL, 5), 63), new AConsumerS133S0100000_46((Function1) new ALambdaS930S0100000_46(this, 369), 63));
        }
    }

    @Override // com.ss.android.ugc.aweme.dsp.playpage.base.MDPlayerBaseViewModel, com.ss.android.ugc.aweme.player.queue.IMusicQueueListener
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
