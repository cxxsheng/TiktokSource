package com.ss.android.ugc.pendant_base.playlet_video;

import X.C03FX;
import X.C1109560es3;
import X.C1114080ezL;
import X.C1126060fIf;
import X.C1126820fJt;
import X.C1127330fKi;
import X.C1127350fKk;
import X.C1132830fTa;
import X.C1132900fTh;
import X.C1132940fTl;
import X.C1132950fTm;
import X.C1132980fTp;
import X.C1132990fTq;
import X.C1133120fU3;
import X.C1133130fU4;
import X.C1133210fUC;
import X.C1133220fUD;
import X.C1133420fUX;
import X.C1133600fUp;
import X.C1135130fXI;
import X.C1136530fZY;
import X.C1136560fZb;
import X.C1136570fZc;
import X.C1136580fZd;
import X.C1136590fZe;
import X.C1136600fZf;
import X.C1136620fZh;
import X.C1397410mMK;
import X.C1693080u3D;
import X.C1693090u3E;
import X.C1694520u5X;
import X.C1694940u6D;
import X.C1697760uAl;
import X.C943410aY4;
import X.C943420aY5;
import X.InterfaceC1126030fIc;
import X.InterfaceC1129310fNu;
import X.InterfaceC1133570fUm;
import X.InterfaceC1133860fVF;
import X.InterfaceC1133990fVS;
import X.InterfaceC1659530tB6;
import Y.ACListenerS30S0200000_17;
import android.content.ComponentCallbacks2;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.normalize.NormalizedExtendData;
import com.ss.android.ugc.aweme.playlet.model.PlayletVideoParam;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.pendant_base.playlet_video.PlayletVideoPendantComponent;
import com.ss.android.ugc.pendant_base.playlet_video.hepler.CountDownCacheHelper;
import com.ss.android.ugc.pendant_base.playlet_video.net.IPlayletVideoNetApi;
import com.ss.ugc.aweme.SeriesStructV2;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.ALambdaS498S0200000_25;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.ALambdaS909S0100000_25;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public final class PlayletVideoPendantComponent extends AbsFeedComponent {
    public final Lazy j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f14064m;
    public boolean n;
    public final Lazy o;
    public boolean p;
    public boolean q;
    public boolean r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f14065t;
    public final Lazy u;
    public final Lazy v;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "PlayletVideoPendantComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroy() {
        EventBusWrapper.unregister(this);
    }

    public final C1136600fZf LJLJL() {
        return (C1136600fZf) this.j.getValue();
    }

    public final C1133420fUX LJLL() {
        return (C1133420fUX) this.k.getValue();
    }

    public final void LJZ() {
        InterfaceC1133990fVS interfaceC1133990fVS;
        C1133420fUX c1133420fUXLJLL = LJLL();
        if (c1133420fUXLJLL != null && (interfaceC1133990fVS = (InterfaceC1133990fVS) c1133420fUXLJLL.b.query(InterfaceC1133990fVS.class)) != null) {
            interfaceC1133990fVS.LJIJI("playlet_video");
        }
    }

    public final boolean LJJZ() {
        InterfaceC1133570fUm interfaceC1133570fUm;
        InterfaceC1133860fVF interfaceC1133860fVF;
        C1133420fUX c1133420fUXLJLL = LJLL();
        if (c1133420fUXLJLL != null && (interfaceC1133860fVF = (InterfaceC1133860fVF) c1133420fUXLJLL.b.query(InterfaceC1133860fVF.class)) != null && interfaceC1133860fVF.LJLLL()) {
            return true;
        }
        C1133420fUX c1133420fUXLJLL2 = LJLL();
        if (c1133420fUXLJLL2 != null && (interfaceC1133570fUm = (InterfaceC1133570fUm) c1133420fUXLJLL2.b.query(InterfaceC1133570fUm.class)) != null && interfaceC1133570fUm.LJJIZ()) {
            return true;
        }
        return false;
    }

    public final C1136570fZc LJL() {
        List<C1136570fZc> listLIZIZ;
        C1136580fZd c1136580fZdLIZ;
        C943420aY5 value = LJLJL().e.getValue();
        C1136570fZc c1136570fZc = null;
        if (value != null && (c1136580fZdLIZ = value.LIZ()) != null) {
            listLIZIZ = c1136580fZdLIZ.LIZIZ();
        } else {
            listLIZIZ = null;
        }
        int iLJLLI = LJLLI();
        if (listLIZIZ != null) {
            for (C1136570fZc c1136570fZc2 : listLIZIZ) {
                Integer numLIZJ = c1136570fZc2.LIZJ();
                if (numLIZJ != null && numLIZJ.intValue() == iLJLLI) {
                    c1136570fZc = c1136570fZc2;
                }
            }
        }
        return c1136570fZc;
    }

    public final C1136570fZc LJLIL() {
        C1136580fZd c1136580fZdLIZ;
        List<C1136570fZc> listLIZIZ;
        C943420aY5 value = LJLJL().e.getValue();
        C1136570fZc c1136570fZc = null;
        if (value != null && (c1136580fZdLIZ = value.LIZ()) != null && (listLIZIZ = c1136580fZdLIZ.LIZIZ()) != null) {
            for (C1136570fZc c1136570fZc2 : listLIZIZ) {
                Integer numLIZJ = c1136570fZc2.LIZJ();
                if (numLIZJ != null && numLIZJ.intValue() == 3) {
                    c1136570fZc = c1136570fZc2;
                }
            }
        }
        return c1136570fZc;
    }

    public final Integer LJLJI() {
        InterfaceC1129310fNu interfaceC1129310fNu;
        PlayletVideoParam playletVideoParamM;
        ComponentCallbacks2 currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (currentActivity == null) {
            currentActivity = ActivityStack.getTopActivity();
        }
        if (!(currentActivity instanceof InterfaceC1129310fNu) || (interfaceC1129310fNu = (InterfaceC1129310fNu) currentActivity) == null || (playletVideoParamM = interfaceC1129310fNu.M()) == null) {
            return null;
        }
        return Integer.valueOf(playletVideoParamM.getInspireTypeByGoldTask());
    }

    public final String LJLJJLL() {
        SeriesStructV2 seriesStructV2;
        if (C1694520u5X.LIZIZ.LJIIJJI(getCurrentAweme())) {
            return "inc_ad";
        }
        C1697760uAl.LIZIZ.LJIIL(getCurrentAweme());
        Aweme currentAweme = getCurrentAweme();
        if (currentAweme != null && (seriesStructV2 = currentAweme.seriesInfo) != null && Intrinsics.areEqual(C1694940u6D.LJI(seriesStructV2), Boolean.TRUE)) {
            return "inc_pay";
        }
        return "";
    }

    public final int LJLLI() {
        SeriesStructV2 seriesStructV2;
        if (C1694520u5X.LIZIZ.LJIIJJI(getCurrentAweme())) {
            return 1;
        }
        if (C1697760uAl.LIZIZ.LJIIL(getCurrentAweme())) {
            return 3;
        }
        Aweme currentAweme = getCurrentAweme();
        if (currentAweme != null && (seriesStructV2 = currentAweme.seriesInfo) != null) {
            Intrinsics.areEqual(C1694940u6D.LJI(seriesStructV2), Boolean.TRUE);
        }
        Integer numLJLJI = LJLJI();
        if (numLJLJI != null && numLJLJI.intValue() == 1) {
            return 1;
        }
        return 2;
    }

    public final void LLFZ() {
        if (this.q) {
            return;
        }
        this.q = true;
        Integer numLJLJI = LJLJI();
        if (numLJLJI != null) {
            int iIntValue = numLJLJI.intValue();
            ALog.i("PlayletVideoPendantComponent", "sendReadTaskGetRequest is called.");
            IPlayletVideoNetApi iPlayletVideoNetApi = C943410aY4.LIZ;
            C943410aY4.LIZIZ(iIntValue, LJLJJLL(), new ALambdaS909S0100000_25(this, 320), new ALambdaS909S0100000_25(this, 321));
        }
    }

    public final void LJZI() {
        int iIntValue;
        String strLJ;
        Integer numLIZLLL;
        NormalizedExtendData normalizedExtendDataZk1;
        C1133130fU4 c1133130fU4;
        C1132900fTh c1132900fTh;
        C1133420fUX c1133420fUXLJLL = LJLL();
        CharSequence charSequenceLIZIZ = null;
        if (c1133420fUXLJLL != null && (normalizedExtendDataZk1 = c1133420fUXLJLL.Zk1()) != null && (c1133130fU4 = normalizedExtendDataZk1.LIZ) != null && (c1132900fTh = c1133130fU4.LIZ) != null) {
            charSequenceLIZIZ = c1132900fTh.LIZIZ();
        }
        String strValueOf = String.valueOf(charSequenceLIZIZ);
        C1136570fZc c1136570fZcLJLIL = LJLIL();
        if (c1136570fZcLJLIL != null && (numLIZLLL = c1136570fZcLJLIL.LIZLLL()) != null) {
            iIntValue = numLIZLLL.intValue();
        } else {
            iIntValue = 0;
        }
        C1136570fZc c1136570fZcLJLIL2 = LJLIL();
        if (c1136570fZcLJLIL2 == null || (strLJ = c1136570fZcLJLIL2.LJ()) == null) {
            strLJ = "";
        }
        C1136560fZb.LIZIZ(iIntValue, LJLJJLL(), strLJ, strValueOf);
    }

    public final void LJZL() {
        int iIntValue;
        String strLJ;
        Integer numLIZLLL;
        NormalizedExtendData normalizedExtendDataZk1;
        C1133130fU4 c1133130fU4;
        C1132900fTh c1132900fTh;
        C1133420fUX c1133420fUXLJLL = LJLL();
        CharSequence charSequenceLIZIZ = null;
        if (c1133420fUXLJLL != null && (normalizedExtendDataZk1 = c1133420fUXLJLL.Zk1()) != null && (c1133130fU4 = normalizedExtendDataZk1.LIZ) != null && (c1132900fTh = c1133130fU4.LIZ) != null) {
            charSequenceLIZIZ = c1132900fTh.LIZIZ();
        }
        String strValueOf = String.valueOf(charSequenceLIZIZ);
        C1136570fZc c1136570fZcLJL = LJL();
        if (c1136570fZcLJL != null && (numLIZLLL = c1136570fZcLJL.LIZLLL()) != null) {
            iIntValue = numLIZLLL.intValue();
        } else {
            iIntValue = 0;
        }
        C1136570fZc c1136570fZcLJL2 = LJL();
        if (c1136570fZcLJL2 == null || (strLJ = c1136570fZcLJL2.LJ()) == null) {
            strLJ = "";
        }
        C1136560fZb.LIZIZ(iIntValue, LJLJJLL(), strLJ, strValueOf);
    }

    public final void LLD() {
        int iIntValue;
        String strLJ;
        Integer numLIZLLL;
        NormalizedExtendData normalizedExtendDataZk1;
        C1133130fU4 c1133130fU4;
        C1132900fTh c1132900fTh;
        if (getCurrentAweme() == null) {
            this.n = true;
            return;
        }
        C1133420fUX c1133420fUXLJLL = LJLL();
        CharSequence charSequenceLIZIZ = null;
        if (c1133420fUXLJLL != null && (normalizedExtendDataZk1 = c1133420fUXLJLL.Zk1()) != null && (c1133130fU4 = normalizedExtendDataZk1.LIZ) != null && (c1132900fTh = c1133130fU4.LIZ) != null) {
            charSequenceLIZIZ = c1132900fTh.LIZIZ();
        }
        String strValueOf = String.valueOf(charSequenceLIZIZ);
        C1136570fZc c1136570fZcLJL = LJL();
        if (c1136570fZcLJL != null && (numLIZLLL = c1136570fZcLJL.LIZLLL()) != null) {
            iIntValue = numLIZLLL.intValue();
        } else {
            iIntValue = 0;
        }
        C1136570fZc c1136570fZcLJL2 = LJL();
        if (c1136570fZcLJL2 == null || (strLJ = c1136570fZcLJL2.LJ()) == null) {
            strLJ = "";
        }
        C1136560fZb.LIZJ(iIntValue, LJLJJLL(), strLJ, strValueOf);
    }

    public final void LLI() {
        String aid;
        C1132950fTm c1132950fTmLJI;
        String strLIZLLL;
        C1133420fUX c1133420fUXLJLL;
        InterfaceC1133990fVS interfaceC1133990fVS;
        C1133120fU3 c1133120fU3LIZLLL;
        C1136580fZd c1136580fZdLIZ;
        C1132990fTq c1132990fTqLIZ;
        C1132980fTp c1132980fTpLIZJ;
        if (LJJZ()) {
            LJZ();
            return;
        }
        C1136570fZc c1136570fZcLJL = LJL();
        if (c1136570fZcLJL == null) {
            LJZ();
            return;
        }
        if (C1693090u3E.LJIIIIZZ(getCurrentAweme()) && !C1693090u3E.LJIIIZ(getCurrentAweme()) && !C1693090u3E.LJIIJ(getCurrentAweme())) {
            LJZ();
            ALog.i("PlayletVideoPendantComponent", "aweme is not preview type");
            return;
        }
        if (C1693080u3D.LIZJ(getCurrentAweme()) && !C1693090u3E.LJ(getCurrentAweme()) && !C1693090u3E.LJFF(getCurrentAweme())) {
            LJZ();
            ALog.i("PlayletVideoPendantComponent", "aweme ads is not preview type");
            return;
        }
        Aweme currentAweme = getCurrentAweme();
        if (currentAweme == null || (aid = currentAweme.getAid()) == null) {
            aid = "";
        }
        C1136590fZe c1136590fZeLIZJ = CountDownCacheHelper.LIZJ(aid);
        if ((c1136590fZeLIZJ == null || !c1136590fZeLIZJ.LJII) && !c1136570fZcLJL.LJFF()) {
            String value = LJLJL().d.getValue();
            C943420aY5 value2 = LJLJL().e.getValue();
            String strLJ = null;
            if (value2 != null && (c1136580fZdLIZ = value2.LIZ()) != null && (c1132990fTqLIZ = c1136580fZdLIZ.LIZ()) != null && (c1132980fTpLIZJ = c1132990fTqLIZ.LIZJ()) != null) {
                c1132950fTmLJI = c1132980fTpLIZJ.LJI();
            } else {
                c1132950fTmLJI = null;
            }
            if (c1132950fTmLJI != null && (c1133120fU3LIZLLL = c1132950fTmLJI.LIZLLL()) != null) {
                strLIZLLL = c1133120fU3LIZLLL.LIZLLL();
            } else {
                strLIZLLL = null;
                if (c1132950fTmLJI != null) {
                }
                ACListenerS30S0200000_17 aCListenerS30S0200000_17 = new ACListenerS30S0200000_17(new C1133120fU3(strLIZLLL, strLJ, null, null, null), this, 23);
                C1127330fKi c1127330fKi = new C1127330fKi(new C1127350fKk(C1135130fXI.LJII, new C1132900fTh(CollectionsKt__CollectionsJVMKt.listOf(new C1132940fTl(value, "#701400", false, null, 10.0f, "playlet_video")), null, null, null, null, false, null, null, 254), null, null, 0, 0, 0, 0.0f, 0.0f, 0.0f, 0, aCListenerS30S0200000_17, aCListenerS30S0200000_17, 4092), "playlet_video", 100, 8);
                c1133420fUXLJLL = LJLL();
                if (c1133420fUXLJLL == null && (interfaceC1133990fVS = (InterfaceC1133990fVS) c1133420fUXLJLL.b.query(InterfaceC1133990fVS.class)) != null) {
                    interfaceC1133990fVS.LJIILJJIL(c1127330fKi);
                    return;
                }
                return;
            }
            C1133120fU3 c1133120fU3LIZLLL2 = c1132950fTmLJI.LIZLLL();
            if (c1133120fU3LIZLLL2 != null) {
                strLJ = c1133120fU3LIZLLL2.LJ();
            }
            ACListenerS30S0200000_17 aCListenerS30S0200000_172 = new ACListenerS30S0200000_17(new C1133120fU3(strLIZLLL, strLJ, null, null, null), this, 23);
            C1127330fKi c1127330fKi2 = new C1127330fKi(new C1127350fKk(C1135130fXI.LJII, new C1132900fTh(CollectionsKt__CollectionsJVMKt.listOf(new C1132940fTl(value, "#701400", false, null, 10.0f, "playlet_video")), null, null, null, null, false, null, null, 254), null, null, 0, 0, 0, 0.0f, 0.0f, 0.0f, 0, aCListenerS30S0200000_172, aCListenerS30S0200000_172, 4092), "playlet_video", 100, 8);
            c1133420fUXLJLL = LJLL();
            if (c1133420fUXLJLL == null) {
                return;
            } else {
                return;
            }
        }
        LJZ();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEventPlayletVideoModel(C1136580fZd c1136580fZd) {
        if (c1136580fZd == null) {
            return;
        }
        ALog.i("PlayletVideoPendantComponent", "onEventPlayletVideoModel is called.");
        LLII(c1136580fZd);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayletVideoPendantComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 471));
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 472));
        this.l = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(608));
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 469));
        this.f14065t = LazyKt__LazyJVMKt.lazy((PlayletVideoPendantComponent$mainHandler$2) new Function0<Handler>() { // from class: com.ss.android.ugc.pendant_base.playlet_video.PlayletVideoPendantComponent$mainHandler$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Handler invoke() {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "PlayletVideoPendantComponent$mainHandler$2_invoke");
                return transmitHandler;
            }
        });
        this.u = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 468));
        this.v = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 470));
    }

    public final void LJLLJ(C1132990fTq c1132990fTq) {
        NormalizedExtendData normalizedExtendDataLJI;
        NormalizedExtendData normalizedExtendDataLJI2 = null;
        C1133220fUD c1133220fUDLJII = null;
        normalizedExtendDataLJI2 = null;
        if (c1132990fTq != null) {
            NormalizedExtendData normalizedExtendDataLJI3 = C1132830fTa.LJI(c1132990fTq, null, false);
            if (normalizedExtendDataLJI3 != null && normalizedExtendDataLJI3.LIZIZ()) {
                if (c1132990fTq != null) {
                    normalizedExtendDataLJI = C1132830fTa.LJI(c1132990fTq, new ACListenerS30S0200000_17(c1132990fTq, this, 25), false);
                    c1133220fUDLJII = C1132830fTa.LJII(c1132990fTq);
                } else {
                    normalizedExtendDataLJI = null;
                }
                C1133420fUX c1133420fUXLJLL = LJLL();
                if (c1133420fUXLJLL != null) {
                    c1133420fUXLJLL.Yk1(normalizedExtendDataLJI, c1133220fUDLJII, (C1136530fZY) this.v.getValue());
                    return;
                }
                return;
            }
            if (c1132990fTq != null) {
                normalizedExtendDataLJI2 = C1132830fTa.LJI(c1132990fTq, new ACListenerS30S0200000_17(c1132990fTq, this, 24), false);
            }
        }
        C1133420fUX c1133420fUXLJLL2 = LJLL();
        if (c1133420fUXLJLL2 == null) {
            return;
        }
        C1136620fZh c1136620fZh = (C1136620fZh) this.u.getValue();
        c1133420fUXLJLL2.bl1();
        InterfaceC1133860fVF interfaceC1133860fVF = (InterfaceC1133860fVF) c1133420fUXLJLL2.b.query(InterfaceC1133860fVF.class);
        if (interfaceC1133860fVF == null) {
            return;
        }
        interfaceC1133860fVF.LLLLZLLLI(normalizedExtendDataLJI2, new C1133600fUp(c1136620fZh, c1133420fUXLJLL2));
    }

    public final void LLII(C1136580fZd c1136580fZd) {
        boolean zBooleanValue;
        MutableLiveData<Boolean> mutableLiveData;
        MutableLiveData<Boolean> mutableLiveData2;
        MutableLiveData<Boolean> mutableLiveData3;
        Boolean value;
        C1133420fUX c1133420fUXLJLL = LJLL();
        if (c1133420fUXLJLL != null && (mutableLiveData3 = c1133420fUXLJLL.a) != null && (value = mutableLiveData3.getValue()) != null) {
            zBooleanValue = value.booleanValue();
        } else {
            zBooleanValue = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tryHandlePlayletVideoModel is called, onViewCreated = ");
        sb.append(zBooleanValue);
        sb.append('.');
        ALog.i("PlayletVideoPendantComponent", StringBuilderCache.release(sb));
        if (zBooleanValue) {
            LJLLLL(c1136580fZd);
            return;
        }
        C1133420fUX c1133420fUXLJLL2 = LJLL();
        if (c1133420fUXLJLL2 != null && (mutableLiveData2 = c1133420fUXLJLL2.a) != null) {
            mutableLiveData2.removeObservers(LJJLIIJ());
        }
        C1133420fUX c1133420fUXLJLL3 = LJLL();
        if (c1133420fUXLJLL3 == null || (mutableLiveData = c1133420fUXLJLL3.a) == null) {
            return;
        }
        mutableLiveData.observe(LJJLIIJ(), new C03FX(new ALambdaS498S0200000_25(this, c1136580fZd, 82)));
    }

    public final void LLIFFJFJJ(C1136530fZY c1136530fZY) {
        C1133120fU3 c1133120fU3 = new C1133120fU3(null, "2", null, null, null);
        NormalizedExtendData normalizedExtendData = new NormalizedExtendData(new C1133130fU4(new C1132900fTh(CollectionsKt__CollectionsJVMKt.listOf(new C1132940fTl("看完付费集可赚金币", "#FFFFFF", true, null, 15.0f, null)), null, null, null, null, false, null, null, 254), new C1132900fTh(CollectionsKt__CollectionsJVMKt.listOf(new C1132940fTl("去看付费集", "#FFC531", false, null, 12.0f, null)), null, null, new C1126820fJt("https://p3.douyinpic.com/aweme-server-static-resource/040126_lite_opendant_s.png~tplv-obj.image", null, null, 11, 1, 30), 2, false, null, null, 230), 0, 0, 0, new ACListenerS30S0200000_17(c1133120fU3, this, 27), new ACListenerS30S0200000_17(c1133120fU3, this, 26), 124), "playlet_video", 5000L, 100, NormalizedExtendData.ExtendType.GUIDE.getType(), null, 32);
        C1133220fUD c1133220fUD = new C1133220fUD(new C1133210fUC("https://lf3-cdn-tos.douyinstatic.com/obj/aweme-server-static-resource/040126_jinbi_normalized.zip", "8e3b0e3f1f870bac77afdba8dbbae460"), null, 6);
        C1133420fUX c1133420fUXLJLL = LJLL();
        if (c1133420fUXLJLL != null) {
            c1133420fUXLJLL.Yk1(normalizedExtendData, c1133220fUD, c1136530fZY);
        }
    }

    public final void LJLLLL(final C1136580fZd c1136580fZd) {
        int iLIZJ;
        String strLIZIZ;
        Map<String, String> mapLIZ;
        String str;
        String str2;
        C1126060fIf c1126060fIfLIZ;
        C1132990fTq c1132990fTqLIZ = null;
        numValueOf = null;
        Integer numValueOf = null;
        c1132990fTqLIZ = null;
        c1132990fTqLIZ = null;
        if (c1136580fZd != null) {
            List<C1136570fZc> listLIZIZ = c1136580fZd.LIZIZ();
            int iLIZJ2 = 0;
            if (listLIZIZ != null) {
                int iLJLLI = LJLLI();
                if (!listLIZIZ.isEmpty()) {
                    boolean zLJFF = false;
                    for (C1136570fZc c1136570fZc : listLIZIZ) {
                        Integer numLIZJ = c1136570fZc.LIZJ();
                        if (numLIZJ != null && numLIZJ.intValue() == iLJLLI) {
                            zLJFF = c1136570fZc.LJFF();
                        }
                    }
                    if (zLJFF) {
                        LJZ();
                    }
                }
            }
            if (c1136580fZd != null) {
                C1109560es3 c1109560es3LIZJ = c1136580fZd.LIZJ();
                if (c1109560es3LIZJ != null && c1109560es3LIZJ.LIZLLL()) {
                    if (c1109560es3LIZJ != null) {
                        iLIZJ = c1109560es3LIZJ.LIZJ();
                    } else {
                        iLIZJ = 0;
                    }
                    String str3 = "";
                    if (c1109560es3LIZJ == null || (strLIZIZ = c1109560es3LIZJ.LIZIZ()) == null) {
                        strLIZIZ = "";
                    }
                    InterfaceC1126030fIc toastService = ((IGoldBoosterService) this.l.getValue()).getToastService();
                    if (toastService != null && (c1126060fIfLIZ = toastService.LIZ()) != null) {
                        c1126060fIfLIZ.LJI(iLIZJ, strLIZIZ);
                    }
                    if (c1109560es3LIZJ != null) {
                        iLIZJ2 = c1109560es3LIZJ.LIZJ();
                        String strLIZIZ2 = c1109560es3LIZJ.LIZIZ();
                        if (strLIZIZ2 != null) {
                            str3 = strLIZIZ2;
                        }
                        mapLIZ = c1109560es3LIZJ.LIZ();
                    } else {
                        mapLIZ = null;
                    }
                    if (mapLIZ != null) {
                        str = mapLIZ.get("task_id");
                        str2 = mapLIZ.get("task_key");
                    } else {
                        str = null;
                        str2 = null;
                    }
                    if (str != null) {
                        try {
                            numValueOf = Integer.valueOf(Integer.parseInt(str));
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.pen.pla13.pla114", "minc1pla4vitoase", "java/lang/Throwable", ProfileManager.VERSION);
                            Result.m1866constructorimpl(ResultKt.createFailure(th));
                        }
                    }
                    Result.m1866constructorimpl(Unit.INSTANCE);
                    if (str2 != null && numValueOf != null) {
                        int iIntValue = numValueOf.intValue();
                        String pageName = LJLJJLL();
                        String text = "+" + iLIZJ2 + str3;
                        Intrinsics.checkNotNullParameter(pageName, "pageName");
                        Intrinsics.checkNotNullParameter(text, "text");
                        try {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("page_name", pageName);
                            jSONObject.put("type", "reward");
                            jSONObject.put("text", text);
                            jSONObject.put("task_id", iIntValue);
                            jSONObject.put("task_name", str2);
                            TrackerAttributionWrapper.appLogNewUtilsOnEventV3("inc_playlet_video_toast_show", jSONObject, "com.ss.android.ugc.pendant_base.playlet_video.hepler.PlayletMobHelper", "com.ss.android.ugc.pendant_base.playlet_video.hepler.PlayletMobHelper", "mobIncPlayletVideoToastShowEvent", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)V", "0");
                            Result.m1866constructorimpl(Unit.INSTANCE);
                        } catch (Throwable th2) {
                            CatcherTrace.reportThrowable(th2, "c.s.a.u.pen.pla13.hep.pla23", "minc1pla4vitoase", "java/lang/Throwable", ProfileManager.VERSION);
                            Result.m1866constructorimpl(ResultKt.createFailure(th2));
                        }
                    }
                    ((Handler) this.f14065t.getValue()).postDelayed(new Runnable() { // from class: X.0fZi
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            C1132990fTq c1132990fTqLIZ2;
                            PlayletVideoPendantComponent playletVideoPendantComponent = this.a;
                            C1136580fZd c1136580fZd2 = c1136580fZd;
                            if (c1136580fZd2 != null) {
                                c1132990fTqLIZ2 = c1136580fZd2.LIZ();
                            } else {
                                c1132990fTqLIZ2 = null;
                            }
                            playletVideoPendantComponent.LJLLJ(c1132990fTqLIZ2);
                            this.a.getClass();
                        }
                    }, PageSessionHandleDelay.DEFAULT);
                    return;
                }
                if (c1136580fZd != null) {
                    c1132990fTqLIZ = c1136580fZd.LIZ();
                }
            }
        }
        LJLLJ(c1132990fTqLIZ);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageSelected(int i) {
        List<C1136570fZc> listLIZIZ;
        Boolean boolValueOf;
        C1136580fZd c1136580fZdLIZ;
        super.onPageSelected(i);
        if (!this.a.feedPlayerContext().LJIJJLI(getCurrentAweme())) {
            LJZ();
        }
        C943420aY5 value = LJLJL().e.getValue();
        Boolean boolValueOf2 = null;
        if (value != null && (c1136580fZdLIZ = value.LIZ()) != null) {
            listLIZIZ = c1136580fZdLIZ.LIZIZ();
        } else {
            listLIZIZ = null;
        }
        if (listLIZIZ != null) {
            if (!(!listLIZIZ.isEmpty())) {
                listLIZIZ = null;
            }
            if (listLIZIZ != null) {
                boolValueOf = null;
                for (C1136570fZc c1136570fZc : listLIZIZ) {
                    Integer numLIZJ = c1136570fZc.LIZJ();
                    if (numLIZJ != null && numLIZJ.intValue() == 2) {
                        boolValueOf2 = Boolean.valueOf(c1136570fZc.LJFF());
                    } else {
                        Integer numLIZJ2 = c1136570fZc.LIZJ();
                        if (numLIZJ2 != null && numLIZJ2.intValue() == 3) {
                            boolValueOf = Boolean.valueOf(c1136570fZc.LJFF());
                        }
                    }
                }
            } else {
                boolValueOf = null;
            }
            int iLJLLI = LJLLI();
            if (Intrinsics.areEqual(boolValueOf2, Boolean.TRUE) && Intrinsics.areEqual(boolValueOf, Boolean.FALSE) && iLJLLI == 2) {
                long jLIZ = C1114080ezL.LIZ();
                long j = CountDownCacheHelper.LIZIZ().getLong("show_series_inc_pay_time", 0L);
                if (j <= 0) {
                    CountDownCacheHelper.LIZIZ().storeLong("show_series_inc_pay_time", jLIZ);
                    LLIFFJFJJ((C1136530fZY) this.v.getValue());
                    ALog.i("PlayletVideoPendantComponent", "tryShowSeriesIncPayTips is called, showSeriesIncPayTime = " + j + '.');
                } else {
                    long j2 = CountDownCacheHelper.LIZIZ().getLong("show_series_inc_pay_time", 0L);
                    if (jLIZ - (j2 - ((28800000 + j2) % 86400000)) >= 86400000) {
                        CountDownCacheHelper.LIZIZ().storeLong("show_series_inc_pay_time", jLIZ);
                        LLIFFJFJJ((C1136530fZY) this.v.getValue());
                        ALog.i("PlayletVideoPendantComponent", "tryShowSeriesIncPayTips is called, showSeriesIncPayTime = " + j + '.');
                    }
                }
            }
        }
        if (i == 0 && !this.f14064m) {
            this.f14064m = true;
            String pageName = LJLJJLL();
            Intrinsics.checkNotNullParameter(pageName, "pageName");
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("page_name", pageName);
                TrackerAttributionWrapper.appLogNewUtilsOnEventV3("inc_playlet_video_icon_show", jSONObject, "com.ss.android.ugc.pendant_base.playlet_video.hepler.PlayletMobHelper", "com.ss.android.ugc.pendant_base.playlet_video.hepler.PlayletMobHelper", "mobIncPlayletVideoIconShowEvent", "(Ljava/lang/String;)V", "0");
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.pen.pla13.hep.pla23", "minc1pla4viicse", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        if (this.n) {
            this.n = false;
            LLD();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        boolean zBooleanValue;
        MutableLiveData<Boolean> mutableLiveData;
        MutableLiveData<Boolean> mutableLiveData2;
        MutableLiveData<Boolean> mutableLiveData3;
        Boolean value;
        MutableLiveData<Boolean> mutableLiveData4;
        this.a.feedPlayerContext().observer(LJJLIIJ(), (C1397410mMK) this.o.getValue());
        LJLJL().c.observe(LJJLIIJ(), new C03FX(new ALambdaS909S0100000_25(this, 316)));
        LJLJL().d.observe(LJJLIIJ(), new C03FX(new ALambdaS909S0100000_25(this, 317)));
        LJLJL().e.observe(LJJLIIJ(), new C03FX(new ALambdaS909S0100000_25(this, 318)));
        C1133420fUX c1133420fUXLJLL = LJLL();
        if (c1133420fUXLJLL != null && (mutableLiveData4 = c1133420fUXLJLL.d) != null) {
            mutableLiveData4.observe(LJJLIIJ(), new C03FX(new ALambdaS909S0100000_25(this, 319)));
        }
        C1133420fUX c1133420fUXLJLL2 = LJLL();
        if (c1133420fUXLJLL2 != null && (mutableLiveData3 = c1133420fUXLJLL2.a) != null && (value = mutableLiveData3.getValue()) != null) {
            zBooleanValue = value.booleanValue();
        } else {
            zBooleanValue = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("trySendReadTaskGetRequest is called, onViewCreated = ");
        sb.append(zBooleanValue);
        sb.append('.');
        ALog.i("PlayletVideoPendantComponent", StringBuilderCache.release(sb));
        if (zBooleanValue) {
            LLFZ();
        } else {
            C1133420fUX c1133420fUXLJLL3 = LJLL();
            if (c1133420fUXLJLL3 != null && (mutableLiveData2 = c1133420fUXLJLL3.a) != null) {
                mutableLiveData2.removeObservers(LJJLIIJ());
            }
            C1133420fUX c1133420fUXLJLL4 = LJLL();
            if (c1133420fUXLJLL4 != null && (mutableLiveData = c1133420fUXLJLL4.a) != null) {
                mutableLiveData.observe(LJJLIIJ(), new C03FX(new ALambdaS901S0100000_17(this, 953)));
            }
        }
        this.f14064m = false;
        if (!EventBusWrapper.isRegistered(this)) {
            EventBusWrapper.register(this);
        }
    }
}
