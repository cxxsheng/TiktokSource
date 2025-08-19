package com.ss.android.ugc.aweme.custom;

import X.AbstractC2194381Anh;
import X.C18RH;
import X.C2187991AdO;
import X.C2188001AdP;
import X.C2189431Afi;
import X.C2191221Aib;
import X.C2191251Aie;
import X.C2191621AjF;
import X.C2194521Anv;
import X.C2194581Ao1;
import X.C2195581Apd;
import Y.AConsumerS133S0100000_46;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.dsp.MDPageKey;
import com.ss.android.ugc.aweme.dsp.TabInfo;
import com.ss.android.ugc.aweme.dsp.common.api.bean.dsp.DspScene;
import com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil;
import com.ss.android.ugc.aweme.dsp.entrance.EntranceUtils;
import com.ss.android.ugc.aweme.dsp.guider.background.BackgroundPlayableGuideLogicCenter;
import com.ss.android.ugc.aweme.dsp.playerservice.api.DspDataLoader;
import com.ss.android.ugc.aweme.dsp.playerservice.api.DspPlaylist;
import com.ss.android.ugc.aweme.dsp.playpage.base.MDPlayerBaseViewModel;
import com.ss.android.ugc.aweme.external.RequestParam;
import com.ss.android.ugc.aweme.musicdsp.MDMediaStruct;
import com.ss.android.ugc.aweme.player.player.PageContext;
import com.ss.android.ugc.aweme.shortvideo.model.MusicModel;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.BehaviorSubject;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS111S0110000_46;
import kotlin.jvm.internal.ALambdaS68S0210000_46;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class CustomPlayerViewModel extends MDPlayerBaseViewModel {
    public final BackgroundPlayableGuideLogicCenter A;

    /* renamed from: t, reason: collision with root package name */
    public boolean f9284t;
    public boolean u;
    public RequestParam v;
    public boolean x;
    public final TabInfo z;
    public final int s = 10;
    public final MutableLiveData<MusicModel> w = new MutableLiveData<>();
    public boolean y = true;

    @Override // com.ss.android.ugc.aweme.dsp.playpage.base.MDPlayerBaseViewModel
    public final int gl1() {
        return this.s;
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

    public CustomPlayerViewModel() {
        TabInfo tabInfo = TabInfo.DSP_PLAY_PAGE;
        this.z = tabInfo;
        this.A = new BackgroundPlayableGuideLogicCenter(this, tabInfo);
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
            c2187991AdO.LIZ = this.s;
            c2187991AdO.LIZIZ = this.c;
            RequestParam requestParam = this.v;
            if (requestParam != null) {
                musicId = requestParam.getMusicId();
            } else {
                musicId = null;
            }
            c2187991AdO.LIZJ = musicId;
            c2187991AdO.LIZLLL = Yk1();
            Disposable disposableSubscribe = dspDataLoaderLJI.LIZJ(new C2188001AdP(c2187991AdO)).subscribe(new AConsumerS133S0100000_46((Function1) new ALambdaS930S0100000_46(this, 177), 29), new AConsumerS133S0100000_46((Function1) new ALambdaS111S0110000_46(false, this, 2), 29));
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
        BehaviorSubject<List<MDMediaStruct>> behaviorSubject;
        Disposable disposableSubscribe;
        C2194581Ao1 c2194581Ao1 = null;
        if (this.x) {
            if (this.f9284t) {
                RequestParam requestParam = this.v;
                if (requestParam != null) {
                    EntranceUtils entranceUtils = EntranceUtils.LIZ;
                    MDPageKey mDPageKey = this.d;
                    entranceUtils.getClass();
                    EntranceUtils.LJFF(mDPageKey, requestParam);
                    this.f9284t = false;
                    return;
                }
                return;
            }
            MDPageKey mDPageKey2 = this.d;
            if (mDPageKey2 == null || (behaviorSubject = C2191621AjF.LIZJ(mDPageKey2).LJI) == null || (disposableSubscribe = behaviorSubject.subscribe(new AConsumerS133S0100000_46((Function1) new ALambdaS930S0100000_46(this, 175), 29), new AConsumerS133S0100000_46((Function1) AFLambdaS383S0000000_25.get$arr$(291), 29))) == null) {
                return;
            }
            C2189431Afi.LIZ(disposableSubscribe, this);
            return;
        }
        AbstractC2194381Anh abstractC2194381AnhAl1 = al1();
        if (abstractC2194381AnhAl1 == null || (dspPlaylistLJIILIIL2 = abstractC2194381AnhAl1.LJIILIIL()) == null || (listLIZIZ = dspPlaylistLJIILIIL2.LIZIZ()) == null || listLIZIZ.size() != 0) {
            this.h.setValue(new C18RH("FROM_LOAD_DATA"));
            AbstractC2194381Anh abstractC2194381AnhAl12 = al1();
            if (abstractC2194381AnhAl12 != null && (current = abstractC2194381AnhAl12.getCurrent()) != null && (pageContext = this.b) != null) {
                if (current instanceof C2194521Anv) {
                    c2194581Ao1 = current;
                }
                MusicLoggerUtil.LJJIII(pageContext, "succeed", c2194581Ao1);
            }
        }
        AbstractC2194381Anh abstractC2194381AnhAl13 = al1();
        if (abstractC2194381AnhAl13 == null || (dspPlaylistLJIILIIL = abstractC2194381AnhAl13.LJIILIIL()) == null) {
            return;
        }
        DspDataLoader dspDataLoaderLJI = dspPlaylistLJIILIIL.LJI();
        C2187991AdO c2187991AdO = new C2187991AdO();
        c2187991AdO.LIZ = this.s;
        c2187991AdO.LIZIZ = this.c;
        dspDataLoaderLJI.LIZIZ(new C2188001AdP(c2187991AdO)).subscribe(new AConsumerS133S0100000_46((Function1) new ALambdaS68S0210000_46(this, z, dspPlaylistLJIILIIL, 0), 29), new AConsumerS133S0100000_46((Function1) new ALambdaS930S0100000_46(this, 176), 29));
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

    @Override // com.ss.android.ugc.aweme.dsp.playpage.base.MDPlayerBaseViewModel
    public final void cl1(DspScene scene, MDPageKey mDPageKey) {
        DspScene dspScene;
        Intrinsics.checkNotNullParameter(scene, "scene");
        super.cl1(scene, mDPageKey);
        RequestParam requestParam = this.v;
        if (requestParam != null && (dspScene = requestParam.getDspScene()) != null) {
            this.c = dspScene;
        }
        boolean z = true;
        this.A.LIZIZ(new C2191251Aie(this.d, this.z, AccountProxyService.userService().isLogin(), z, z));
    }
}
