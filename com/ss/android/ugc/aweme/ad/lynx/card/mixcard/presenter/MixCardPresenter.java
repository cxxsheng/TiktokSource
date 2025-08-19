package com.ss.android.ugc.aweme.ad.lynx.card.mixcard.presenter;

import X.C08OV;
import X.C1353790lDy;
import X.C1353810lE0;
import X.C146D;
import X.C1566130qkS;
import X.C1566190qkY;
import X.C1566250qke;
import X.C1566260qkf;
import X.C1569510qpu;
import X.C1572890qvM;
import X.C1572910qvO;
import X.C1573010qvY;
import X.C1573030qva;
import X.C1573050qvc;
import X.C1673740tY1;
import X.C1673830tYA;
import X.C19818112Zc;
import X.C21401018iL;
import X.C21401518iQ;
import X.C507450JoS;
import X.C951690alQ;
import X.C959550ay6;
import X.C966903jU;
import Y.AObjectS162S0100000_24;
import Y.AObjectS168S0100000_31;
import android.R;
import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.GlobalProxyLancet;
import com.bytedance.ies.android.rifle.loader.IRifleContainerViewHandler;
import com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.ss.android.ugc.aweme.ad.base.lifecycle.feed.AdFeedUIControlVM;
import com.ss.android.ugc.aweme.commercialize.ab.AdComponentDirectShowExperiment;
import com.ss.android.ugc.aweme.commercialize.ab.SlideBackExperiment;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.commercialize.model.feed.model.AdLynxContainerModel;
import com.ss.android.ugc.aweme.commercialize.utils.FollowModelHelper;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeSplashInfo;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.ALambdaS915S0100000_31;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class MixCardPresenter extends QPresenter {

    /* renamed from: O, reason: collision with root package name */
    public C146D f8509O;
    public C1573050qvc P;
    public C1572910qvO a;
    public C21401018iL b;
    public C1673740tY1 c;
    public AdFeedUIControlVM d;
    public C1566260qkf e;
    public IRifleContainerViewHandler f;
    public long g;
    public boolean h;
    public IKitViewService j;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public long f8510m;
    public long p;
    public C1572890qvM s;

    /* renamed from: t, reason: collision with root package name */
    public C966903jU f8511t;
    public C1573010qvY u;
    public C1566130qkS v;
    public FullScreenCardPresenter w;
    public C1353810lE0 x;
    public C1353790lDy y;
    public volatile int i = 1;
    public long k = -1;
    public int n = -1;
    public String o = "";
    public final List<String> q = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"fetch", "sendLogV3", "sendLog", "sendAdLog", "getVideoProgressTime", "x.getAppInfo", "followUser", "getAdUserProfile"});
    public final Lazy r = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS855S0100000_24(this, 181));
    public final AObjectS168S0100000_31 z = new AObjectS168S0100000_31(this, 17);
    public final AObjectS168S0100000_31 A = new AObjectS168S0100000_31(this, 15);
    public final AObjectS162S0100000_24 B = new AObjectS162S0100000_24(this, 11);
    public final AObjectS168S0100000_31 C = new AObjectS168S0100000_31(this, 18);
    public final AObjectS168S0100000_31 D = new AObjectS168S0100000_31(this, 19);
    public final AObjectS168S0100000_31 E = new AObjectS168S0100000_31(this, 16);
    public final AObjectS168S0100000_31 F = new AObjectS168S0100000_31(this, 24);
    public final AObjectS168S0100000_31 G = new AObjectS168S0100000_31(this, 27);
    public final AObjectS168S0100000_31 H = new AObjectS168S0100000_31(this, 26);
    public final AObjectS168S0100000_31 I = new AObjectS168S0100000_31(this, 21);

    /* renamed from: J, reason: collision with root package name */
    public final AObjectS168S0100000_31 f8508J = new AObjectS168S0100000_31(this, 22);
    public final AObjectS168S0100000_31 K = new AObjectS168S0100000_31(this, 23);
    public final AObjectS168S0100000_31 L = new AObjectS168S0100000_31(this, 25);
    public final AObjectS168S0100000_31 M = new AObjectS168S0100000_31(this, 20);
    public final AObjectS168S0100000_31 N = new AObjectS168S0100000_31(this, 28);

    public final ViewGroup U() {
        return (ViewGroup) this.r.getValue();
    }

    public final long V() {
        if (this.k == -1) {
            return -1L;
        }
        return System.currentTimeMillis() - this.k;
    }

    public final void Y() {
        Activity activity;
        Window window;
        ViewGroup viewGroup;
        IRifleContainerViewHandler iRifleContainerViewHandler = this.f;
        if (iRifleContainerViewHandler != null) {
            iRifleContainerViewHandler.release();
        }
        this.f = null;
        ViewGroup viewGroupU = U();
        if (viewGroupU != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroupU);
        }
        C1566130qkS c1566130qkS = this.v;
        if (c1566130qkS != null) {
            c1566130qkS.LIZIZ();
            IRifleContainerViewHandler iRifleContainerViewHandler2 = c1566130qkS.LJIIJ;
            if (iRifleContainerViewHandler2 != null) {
                iRifleContainerViewHandler2.release();
            }
            c1566130qkS.LJIIJ = null;
            ViewGroup viewGroup2 = c1566130qkS.LJIIIZ;
            if (viewGroup2 != null) {
                viewGroup2.setVisibility(8);
            }
            ViewGroup viewGroup3 = c1566130qkS.LJIIIZ;
            if (viewGroup3 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup3);
            }
            Context context = c1566130qkS.LIZ;
            if ((context instanceof Activity) && (activity = (Activity) context) != null && (window = activity.getWindow()) != null && (viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById(window, R.id.content)) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, c1566130qkS.LJIIIZ);
            }
            c1566130qkS.LJIIIZ = null;
            c1566130qkS.LJIIJJI = AnimationContainerLoadStatus.INIT;
            c1566130qkS.LJIIL = "";
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        C1673830tYA<C21401518iQ> c1673830tYA;
        C1673830tYA<Boolean> c1673830tYA2;
        QArchLiveData<Object> qArchLiveData;
        C1673830tYA<Integer> c1673830tYA3;
        QArchLiveData<Boolean> qArchLiveData2;
        C1673830tYA<Integer> c1673830tYA4;
        QArchLiveData<Boolean> qArchLiveData3;
        QArchLiveData<Object> qArchLiveData4;
        QArchLiveData<Pair<String, Object>> qArchLiveData5;
        QArchLiveData<Pair<String, Object>> qArchLiveData6;
        C1673830tYA<Boolean> c1673830tYA5;
        C1572910qvO c1572910qvO = this.a;
        if (c1572910qvO != null) {
            c1572910qvO.c.removeObserver(this.z);
            c1572910qvO.b.removeObserver(this.A);
            c1572910qvO.e.removeObserver(this.B);
            c1572910qvO.g.removeObserver(this.C);
            c1572910qvO.f.removeObserver(this.D);
            c1572910qvO.h.removeObserver(this.E);
            c1572910qvO.d.removeObserver(this.F);
            c1572910qvO.x.removeObserver(this.f8508J);
            c1572910qvO.y.removeObserver(this.K);
            c1572910qvO.v.removeObserver(this.L);
            c1572910qvO.o.removeObserver(this.N);
        }
        C21401018iL c21401018iL = this.b;
        if (c21401018iL != null) {
            c21401018iL.a.removeObserver(this.G);
        }
        C1673740tY1 c1673740tY1 = this.c;
        if (c1673740tY1 != null && (c1673830tYA5 = c1673740tY1.d) != null) {
            c1673830tYA5.removeObserver(this.H);
        }
        C1573010qvY c1573010qvY = this.u;
        if (c1573010qvY != null) {
            C1572910qvO c1572910qvO2 = c1573010qvY.LIZIZ;
            if (c1572910qvO2 != null && (qArchLiveData6 = c1572910qvO2.i) != null) {
                qArchLiveData6.removeObserver(c1573010qvY.LIZJ);
            }
            C1572910qvO c1572910qvO3 = c1573010qvY.LIZIZ;
            if (c1572910qvO3 != null && (qArchLiveData5 = c1572910qvO3.j) != null) {
                qArchLiveData5.removeObserver(c1573010qvY.LIZLLL);
            }
        }
        C1566130qkS c1566130qkS = this.v;
        if (c1566130qkS != null) {
            C1673740tY1 c1673740tY12 = c1566130qkS.LJI;
            if (c1673740tY12 != null) {
                c1673740tY12.d.removeObserver(c1566130qkS.LJII);
                c1673740tY12.j.removeObserver(c1566130qkS.LJIIIIZZ);
            }
            C1572910qvO c1572910qvO4 = c1566130qkS.LIZLLL;
            if (c1572910qvO4 != null && (qArchLiveData4 = c1572910qvO4.r) != null) {
                qArchLiveData4.removeObserver(c1566130qkS.LJ);
            }
        }
        C1353810lE0 c1353810lE0 = this.x;
        if (c1353810lE0 != null) {
            C1572910qvO c1572910qvO5 = c1353810lE0.LIZIZ;
            if (c1572910qvO5 != null && (qArchLiveData3 = c1572910qvO5.B) != null) {
                qArchLiveData3.removeObserver(c1353810lE0.LIZLLL);
            }
            C1673740tY1 c1673740tY13 = c1353810lE0.LIZJ;
            if (c1673740tY13 != null && (c1673830tYA4 = c1673740tY13.f3616m) != null) {
                c1673830tYA4.removeObserver(c1353810lE0.LJ);
            }
        }
        C1353790lDy c1353790lDy = this.y;
        if (c1353790lDy != null) {
            C1572910qvO c1572910qvO6 = c1353790lDy.LIZJ;
            if (c1572910qvO6 != null && (qArchLiveData2 = c1572910qvO6.B) != null) {
                qArchLiveData2.removeObserver(c1353790lDy.LIZLLL);
            }
            C1673740tY1 c1673740tY14 = c1353790lDy.LIZIZ;
            if (c1673740tY14 != null && (c1673830tYA3 = c1673740tY14.f3616m) != null) {
                c1673830tYA3.removeObserver(c1353790lDy.LJ);
            }
        }
        this.e = null;
        this.a = null;
        View view = getView();
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.view.ViewGroup");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews((ViewGroup) view);
        FullScreenCardPresenter fullScreenCardPresenter = this.w;
        if (fullScreenCardPresenter != null) {
            C1572910qvO c1572910qvO7 = fullScreenCardPresenter.LIZLLL;
            if (c1572910qvO7 != null && (qArchLiveData = c1572910qvO7.b) != null) {
                qArchLiveData.setValue(null);
            }
            C1673740tY1 c1673740tY15 = fullScreenCardPresenter.LJ;
            if (c1673740tY15 != null) {
                c1673740tY15.d.removeObserver((Observer) fullScreenCardPresenter.LJI.getValue());
            }
        }
        C1673740tY1 c1673740tY16 = this.c;
        if (c1673740tY16 != null && (c1673830tYA2 = c1673740tY16.h) != null) {
            c1673830tYA2.removeObserver(this.I);
        }
        AdFeedUIControlVM adFeedUIControlVM = this.d;
        if (adFeedUIControlVM != null && (c1673830tYA = adFeedUIControlVM.f) != null) {
            c1673830tYA.removeObserver(new C507450JoS(new ALambdaS915S0100000_31(this, 123)));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:184:0x03a4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void W() {
        /*
            Method dump skipped, instructions count: 989
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.ad.lynx.card.mixcard.presenter.MixCardPresenter.W():void");
    }

    @Subscribe
    public final void followStatusChange(FollowStatus status) throws JSONException {
        Intrinsics.checkNotNullParameter(status, "status");
        Lazy lazy = FollowModelHelper.LIZ;
        String secUserId = status.getSecUserId();
        Intrinsics.checkNotNullExpressionValue(secUserId, "getSecUserId(...)");
        FollowModelHelper.LIZIZ(status.getFollowStatus(), secUserId);
        IKitViewService iKitViewService = this.j;
        if (iKitViewService != null) {
            int followStatus = status.getFollowStatus();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("follow_status", followStatus);
            iKitViewService.sendEvent("videoFollowStatusUpdate", jSONObject);
        }
    }

    public final void X(boolean z) {
        if (z) {
            this.p = System.currentTimeMillis();
            EventBusWrapper.register(this);
            this.l = 0;
            this.f8510m = System.currentTimeMillis() - this.p;
            return;
        }
        C1572890qvM c1572890qvM = this.s;
        if (c1572890qvM != null) {
            c1572890qvM.LIZ("last_status", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("result", Integer.valueOf(this.l)), TuplesKt.to("duration", Long.valueOf(this.f8510m)), TuplesKt.to("err_code", Integer.valueOf(this.n)), TuplesKt.to(MiPushCommandMessage.KEY_REASON, this.o)));
        }
        this.l = 0;
        this.n = -1;
        this.o = "";
        this.f8510m = 0L;
        EventBusWrapper.unregister(this);
    }

    public final void T(int i) {
        AdLynxContainerModel adLynxContainerModel;
        String str;
        AdLynxContainerModel adLynxContainerModel2;
        C1566260qkf c1566260qkf = this.e;
        if (c1566260qkf != null && (adLynxContainerModel = c1566260qkf.i) != null) {
            long showButtonSeconds = adLynxContainerModel.getShowButtonSeconds();
            int showButtonSeconds2 = adLynxContainerModel.getShowButtonSeconds();
            c1566260qkf.n.invoke(new C959550ay6(showButtonSeconds, showButtonSeconds2, adLynxContainerModel.getShowButtonColorSeconds()));
            if (i != 0) {
                if (i != 1) {
                    str = "";
                } else {
                    str = "render fail";
                }
            } else {
                str = "resource load fail";
            }
            C1566260qkf c1566260qkf2 = this.e;
            if (c1566260qkf2 != null && (adLynxContainerModel2 = c1566260qkf2.i) != null && adLynxContainerModel2.getSceneType() == 3) {
                FullScreenCardPresenter fullScreenCardPresenter = this.w;
                if (fullScreenCardPresenter != null) {
                    fullScreenCardPresenter.LIZ(str);
                }
            } else {
                Z(i, showButtonSeconds2);
            }
            Y();
            C1572890qvM c1572890qvM = this.s;
            if (c1572890qvM != null) {
                c1572890qvM.LIZJ(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("result", 1), TuplesKt.to("err_code", Integer.valueOf(i)), TuplesKt.to(MiPushCommandMessage.KEY_REASON, str)));
            }
            this.l = 6;
            this.f8510m = System.currentTimeMillis() - this.p;
            this.n = i;
            this.o = str;
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) throws JSONException {
        C1566260qkf c1566260qkf;
        boolean z;
        C1566260qkf c1566260qkf2;
        AdLynxContainerModel adLynxContainerModel;
        QArchLiveData<Object> qArchLiveData;
        AdLynxContainerModel adLynxContainerModel2;
        AdLynxContainerModel adLynxContainerModel3;
        C1566260qkf c1566260qkf3;
        Fragment fragment;
        C1572910qvO c1572910qvO;
        C1673740tY1 c1673740tY1;
        C1673830tYA<Integer> c1673830tYA;
        QArchLiveData<Boolean> qArchLiveData2;
        C1566260qkf c1566260qkf4;
        Fragment fragment2;
        C1572910qvO c1572910qvO2;
        C1673740tY1 c1673740tY12;
        C1673830tYA<Integer> c1673830tYA2;
        QArchLiveData<Boolean> qArchLiveData3;
        Fragment fragment3;
        C1572910qvO c1572910qvO3;
        C1566260qkf c1566260qkf5;
        Fragment fragment4;
        C1572910qvO c1572910qvO4;
        QArchLiveData<Pair<String, Object>> qArchLiveData4;
        QArchLiveData<Pair<String, Object>> qArchLiveData5;
        C1673830tYA<Boolean> c1673830tYA3;
        AdLynxContainerModel adLynxContainerModel4;
        ViewGroup viewGroupU;
        C1566260qkf c1566260qkf6;
        AwemeRawAd awemeRawAd;
        AwemeSplashInfo splashInfo;
        ViewGroup viewGroupU2;
        C1566260qkf c1566260qkf7;
        AwemeRawAd awemeRawAd2;
        AwemeSplashInfo splashInfo2;
        AwemeSplashInfo.NewStyleInfo newStyleInfo;
        ViewGroup viewGroupU3;
        AdLynxContainerModel adLynxContainerModel5;
        AdLynxContainerModel adLynxContainerModel6;
        AdLynxContainerModel adLynxContainerModel7;
        C1572910qvO c1572910qvO5;
        C21401018iL c21401018iL;
        C146D value;
        C1573050qvc c1573050qvc;
        C1573030qva c1573030qva;
        C1673830tYA<C146D> c1673830tYA4;
        C1673830tYA<C21401518iQ> c1673830tYA5;
        C21401518iQ value2;
        C21401518iQ value3;
        C1673830tYA<C21401518iQ> c1673830tYA6;
        C1673830tYA<C21401518iQ> c1673830tYA7;
        C1673830tYA<Boolean> c1673830tYA8;
        C1572910qvO c1572910qvO6 = null;
        if ((qModel instanceof C1566260qkf) && (c1566260qkf = (C1566260qkf) qModel) != null) {
            this.e = c1566260qkf;
            Fragment fragment5 = getQContext().getUiManager().getFragment();
            if (fragment5 != null) {
                ViewModelProvider viewModelProviderLIZ = C951690alQ.LIZ(fragment5, null, true);
                if (viewModelProviderLIZ != null) {
                    c1572910qvO5 = (C1572910qvO) viewModelProviderLIZ.get(C1572910qvO.class);
                } else {
                    c1572910qvO5 = null;
                }
                this.a = c1572910qvO5;
                ViewModelProvider viewModelProviderLIZ2 = C951690alQ.LIZ(fragment5, null, true);
                if (viewModelProviderLIZ2 != null) {
                    c21401018iL = (C21401018iL) viewModelProviderLIZ2.get(C21401018iL.class);
                } else {
                    c21401018iL = null;
                }
                this.b = c21401018iL;
                C1673740tY1 c1673740tY1LIZ = C08OV.LIZ(fragment5, 6);
                this.c = c1673740tY1LIZ;
                if (c1673740tY1LIZ != null && (c1673830tYA8 = c1673740tY1LIZ.h) != null) {
                    c1673830tYA8.observe(fragment5, this.I, false);
                }
                AdFeedUIControlVM adFeedUIControlVMLIZ = AdFeedUIControlVM.Companion.LIZ(fragment5);
                this.d = adFeedUIControlVMLIZ;
                if (adFeedUIControlVMLIZ != null && (c1673830tYA7 = adFeedUIControlVMLIZ.f) != null) {
                    c1673830tYA7.observe(fragment5, this.M, false);
                }
                AdFeedUIControlVM adFeedUIControlVM = this.d;
                if (adFeedUIControlVM != null && (c1673830tYA5 = adFeedUIControlVM.f) != null && (value2 = c1673830tYA5.getValue()) != null && value2.LIZ) {
                    AObjectS168S0100000_31 aObjectS168S0100000_31 = this.M;
                    AdFeedUIControlVM adFeedUIControlVM2 = this.d;
                    if (adFeedUIControlVM2 != null && (c1673830tYA6 = adFeedUIControlVM2.f) != null) {
                        value3 = c1673830tYA6.getValue();
                    } else {
                        value3 = null;
                    }
                    Intrinsics.checkNotNull(value3);
                    aObjectS168S0100000_31.onChanged(value3);
                }
                ViewModelProvider viewModelProviderLIZ3 = C951690alQ.LIZ(fragment5, null, true);
                if (viewModelProviderLIZ3 != null && (c1573030qva = (C1573030qva) viewModelProviderLIZ3.get(C1573030qva.class)) != null && (c1673830tYA4 = c1573030qva.a) != null) {
                    value = c1673830tYA4.getValue();
                } else {
                    value = null;
                }
                this.f8509O = value;
                ViewModelProvider viewModelProviderLIZ4 = C951690alQ.LIZ(fragment5, null, true);
                if (viewModelProviderLIZ4 != null) {
                    c1573050qvc = (C1573050qvc) viewModelProviderLIZ4.get(C1573050qvc.class);
                } else {
                    c1573050qvc = null;
                }
                this.P = c1573050qvc;
            }
            String refer = c1566260qkf.h.LIZ.LJI;
            if (refer == null && ((adLynxContainerModel7 = c1566260qkf.i) == null || (refer = adLynxContainerModel7.getRefer()) == null)) {
                refer = "unknown";
            }
            this.s = new C1572890qvM(refer, (C1566260qkf) qModel);
            C1566260qkf c1566260qkf8 = this.e;
            if (c1566260qkf8 != null && (adLynxContainerModel6 = c1566260qkf8.i) != null && adLynxContainerModel6.getLynxType() == 23) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                LayoutInflater layoutInflaterFrom = LayoutInflater.from(getView().getContext());
                View view = getView();
                Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.view.ViewGroup");
                layoutInflaterFrom.inflate(com.ss.android.ugc.aweme.R.layout.__res_0x7f0d01b7, (ViewGroup) view);
            } else {
                LayoutInflater layoutInflaterFrom2 = LayoutInflater.from(getView().getContext());
                View view2 = getView();
                Intrinsics.checkNotNull(view2, "null cannot be cast to non-null type android.view.ViewGroup");
                layoutInflaterFrom2.inflate(com.ss.android.ugc.aweme.R.layout.__res_0x7f0d01be, (ViewGroup) view2);
            }
            C1566260qkf c1566260qkf9 = this.e;
            if (c1566260qkf9 != null && (viewGroupU3 = U()) != null && (adLynxContainerModel5 = c1566260qkf9.i) != null && adLynxContainerModel5.getLynxType() == 15) {
                this.u = new C1573010qvY(viewGroupU3);
            }
            C1566260qkf c1566260qkf10 = this.e;
            if (c1566260qkf10 != null && c1566260qkf10.i != null && (viewGroupU2 = U()) != null && (c1566260qkf7 = this.e) != null && (awemeRawAd2 = c1566260qkf7.s) != null && (splashInfo2 = awemeRawAd2.getSplashInfo()) != null && (newStyleInfo = splashInfo2.getNewStyleInfo()) != null && newStyleInfo.isGoodsCardStyle()) {
                this.x = new C1353810lE0(viewGroupU2);
            }
            C1566260qkf c1566260qkf11 = this.e;
            if (c1566260qkf11 != null && (adLynxContainerModel4 = c1566260qkf11.i) != null && (viewGroupU = U()) != null && adLynxContainerModel4.getLynxType() == 23 && adLynxContainerModel4.getSceneType() == 3 && (c1566260qkf6 = this.e) != null && (awemeRawAd = c1566260qkf6.s) != null && (splashInfo = awemeRawAd.getSplashInfo()) != null && splashInfo.isPendant) {
                this.y = new C1353790lDy(viewGroupU);
            }
            LifecycleOwner lifecycleOwner = getQContext().lifecycleOwner();
            C1572910qvO c1572910qvO7 = this.a;
            if (c1572910qvO7 != null) {
                c1572910qvO7.c.observe(lifecycleOwner, this.z);
                c1572910qvO7.b.observe(lifecycleOwner, this.A);
                c1572910qvO7.e.observe(lifecycleOwner, this.B);
                c1572910qvO7.g.observe(lifecycleOwner, this.C);
                c1572910qvO7.f.observe(lifecycleOwner, this.D);
                c1572910qvO7.h.observe(lifecycleOwner, this.E);
                c1572910qvO7.d.observe(lifecycleOwner, this.F);
                c1572910qvO7.x.observe(lifecycleOwner, this.f8508J);
                c1572910qvO7.y.observe(lifecycleOwner, this.K);
                c1572910qvO7.v.observe(lifecycleOwner, this.L);
                c1572910qvO7.o.observe(lifecycleOwner, this.N, false);
            }
            C21401018iL c21401018iL2 = this.b;
            if (c21401018iL2 != null) {
                c21401018iL2.a.observe(lifecycleOwner, this.G);
            }
            C1673740tY1 c1673740tY13 = this.c;
            if (c1673740tY13 != null && (c1673830tYA3 = c1673740tY13.d) != null) {
                c1673830tYA3.observe(lifecycleOwner, this.H, false);
            }
            C1573010qvY c1573010qvY = this.u;
            if (c1573010qvY != null && (c1566260qkf5 = this.e) != null && (fragment4 = c1566260qkf5.a) != null) {
                ViewModelProvider viewModelProviderLIZ5 = C951690alQ.LIZ(fragment4, null, true);
                if (viewModelProviderLIZ5 != null) {
                    c1572910qvO4 = (C1572910qvO) viewModelProviderLIZ5.get(C1572910qvO.class);
                } else {
                    c1572910qvO4 = null;
                }
                c1573010qvY.LIZIZ = c1572910qvO4;
                if (c1572910qvO4 != null && (qArchLiveData5 = c1572910qvO4.i) != null) {
                    qArchLiveData5.observe(fragment4, c1573010qvY.LIZJ);
                }
                C1572910qvO c1572910qvO8 = c1573010qvY.LIZIZ;
                if (c1572910qvO8 != null && (qArchLiveData4 = c1572910qvO8.j) != null) {
                    qArchLiveData4.observe(fragment4, c1573010qvY.LIZLLL);
                }
            }
            C1566130qkS c1566130qkS = this.v;
            if (c1566130qkS != null) {
                C1566260qkf c1566260qkf12 = this.e;
                if (c1566260qkf12 != null) {
                    fragment3 = c1566260qkf12.a;
                } else {
                    fragment3 = null;
                }
                Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
                if (fragment3 != null) {
                    c1566130qkS.LIZIZ();
                    ViewModelProvider viewModelProviderLIZ6 = C951690alQ.LIZ(fragment3, null, true);
                    if (viewModelProviderLIZ6 != null && (c1572910qvO3 = (C1572910qvO) viewModelProviderLIZ6.get(C1572910qvO.class)) != null) {
                        c1572910qvO3.r.observe(fragment3, c1566130qkS.LJ);
                    } else {
                        c1572910qvO3 = null;
                    }
                    c1566130qkS.LIZLLL = c1572910qvO3;
                    C1673740tY1 c1673740tY1LIZ2 = C08OV.LIZ(fragment3, 6);
                    if (c1673740tY1LIZ2 != null) {
                        c1673740tY1LIZ2.d.observe(lifecycleOwner, c1566130qkS.LJII, false);
                        c1673740tY1LIZ2.j.observe(lifecycleOwner, c1566130qkS.LJIIIIZZ, false);
                    } else {
                        c1673740tY1LIZ2 = null;
                    }
                    c1566130qkS.LJI = c1673740tY1LIZ2;
                }
            }
            C1353810lE0 c1353810lE0 = this.x;
            if (c1353810lE0 != null && (c1566260qkf4 = this.e) != null && (fragment2 = c1566260qkf4.a) != null) {
                ViewModelProvider viewModelProviderLIZ7 = C951690alQ.LIZ(fragment2, null, true);
                if (viewModelProviderLIZ7 != null) {
                    c1572910qvO2 = (C1572910qvO) viewModelProviderLIZ7.get(C1572910qvO.class);
                } else {
                    c1572910qvO2 = null;
                }
                c1353810lE0.LIZIZ = c1572910qvO2;
                if (c1572910qvO2 != null && (qArchLiveData3 = c1572910qvO2.B) != null) {
                    qArchLiveData3.observe(fragment2, c1353810lE0.LIZLLL);
                }
                ViewModelProvider viewModelProviderLIZ8 = C951690alQ.LIZ(fragment2, null, true);
                if (viewModelProviderLIZ8 != null) {
                    c1673740tY12 = (C1673740tY1) viewModelProviderLIZ8.get(C1673740tY1.class);
                } else {
                    c1673740tY12 = null;
                }
                c1353810lE0.LIZJ = c1673740tY12;
                if (c1673740tY12 != null && (c1673830tYA2 = c1673740tY12.f3616m) != null) {
                    c1673830tYA2.observe(fragment2, c1353810lE0.LJ, false);
                }
            }
            C1353790lDy c1353790lDy = this.y;
            if (c1353790lDy != null && (c1566260qkf3 = this.e) != null && (fragment = c1566260qkf3.a) != null) {
                ViewModelProvider viewModelProviderLIZ9 = C951690alQ.LIZ(fragment, null, true);
                if (viewModelProviderLIZ9 != null) {
                    c1572910qvO = (C1572910qvO) viewModelProviderLIZ9.get(C1572910qvO.class);
                } else {
                    c1572910qvO = null;
                }
                c1353790lDy.LIZJ = c1572910qvO;
                if (c1572910qvO != null && (qArchLiveData2 = c1572910qvO.B) != null) {
                    qArchLiveData2.observe(fragment, c1353790lDy.LIZLLL);
                }
                ViewModelProvider viewModelProviderLIZ10 = C951690alQ.LIZ(fragment, null, true);
                if (viewModelProviderLIZ10 != null) {
                    c1673740tY1 = (C1673740tY1) viewModelProviderLIZ10.get(C1673740tY1.class);
                } else {
                    c1673740tY1 = null;
                }
                c1353790lDy.LIZIZ = c1673740tY1;
                if (c1673740tY1 != null && (c1673830tYA = c1673740tY1.f3616m) != null) {
                    c1673830tYA.observe(fragment, c1353790lDy.LJ, false);
                }
            }
            C1566260qkf c1566260qkf13 = this.e;
            if ((c1566260qkf13 != null && (adLynxContainerModel3 = c1566260qkf13.i) != null && adLynxContainerModel3.getSceneType() == 2) || ((c1566260qkf2 = this.e) != null && (adLynxContainerModel2 = c1566260qkf2.i) != null && adLynxContainerModel2.getSceneType() == 4)) {
                this.v = new C1566130qkS(getQContext().context(), this.e);
                return;
            }
            C1566260qkf c1566260qkf14 = this.e;
            if (c1566260qkf14 == null || (adLynxContainerModel = c1566260qkf14.i) == null || adLynxContainerModel.getSceneType() != 3) {
                return;
            }
            FullScreenCardPresenter fullScreenCardPresenter = new FullScreenCardPresenter(getView(), getQContext().getUiManager().getFragment(), this.e);
            this.w = fullScreenCardPresenter;
            Fragment fragment6 = fullScreenCardPresenter.LIZIZ;
            if (fragment6 == null) {
                return;
            }
            C1673740tY1 c1673740tY1LIZ3 = C08OV.LIZ(fragment6, 6);
            fullScreenCardPresenter.LJ = c1673740tY1LIZ3;
            if (c1673740tY1LIZ3 != null) {
                c1673740tY1LIZ3.d.observe(fragment6, (Observer) fullScreenCardPresenter.LJI.getValue(), false);
            }
            ViewModelProvider viewModelProviderLIZ11 = C951690alQ.LIZ(fragment6, null, true);
            if (viewModelProviderLIZ11 != null) {
                c1572910qvO6 = (C1572910qvO) viewModelProviderLIZ11.get(C1572910qvO.class);
            }
            fullScreenCardPresenter.LIZLLL = c1572910qvO6;
            if (c1572910qvO6 == null || (qArchLiveData = c1572910qvO6.q) == null) {
                return;
            }
            qArchLiveData.observe(fragment6, (Observer) fullScreenCardPresenter.LJII.getValue());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void Z(int i, int i2) {
        AdLynxContainerModel adLynxContainerModel;
        int i3;
        QArchLiveData qArchLiveData;
        Long l;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(MiPushCommandMessage.KEY_REASON, Integer.valueOf(i));
        linkedHashMap.put("show_button_second", Integer.valueOf(i2));
        C21401018iL c21401018iL = this.b;
        if (c21401018iL != null && (qArchLiveData = c21401018iL.c) != null && (l = (Long) qArchLiveData.getValue()) != null) {
            linkedHashMap.put("show_time", Long.valueOf(l.longValue()));
        }
        C1566260qkf c1566260qkf = this.e;
        if (c1566260qkf != null) {
            adLynxContainerModel = c1566260qkf.i;
        } else {
            adLynxContainerModel = null;
        }
        if (C1569510qpu.LIZ(adLynxContainerModel)) {
            C1566260qkf c1566260qkf2 = this.e;
            if (c1566260qkf2 != null) {
                i3 = c1566260qkf2.q;
            } else {
                i3 = 0;
            }
            linkedHashMap.put("enter_from", Integer.valueOf(i3));
            linkedHashMap.put("event", "interactive_assistant_card");
        }
        a0("othershow_fail", linkedHashMap);
    }

    public final void a0(String str, Map<String, Object> map) {
        C1566190qkY c1566190qkY;
        AdLynxContainerModel adLynxContainerModel;
        AdLynxContainerModel adLynxContainerModel2;
        Integer feedCardType;
        C1566260qkf c1566260qkf = this.e;
        if (c1566260qkf != null && (c1566190qkY = c1566260qkf.g) != null) {
            C1566250qke c1566250qke = c1566190qkY.LIZ;
            if (map != null) {
                map.putAll(c1566190qkY.LIZJ);
            }
            boolean z = true;
            if (map != null) {
                map.put("is_scroll_back", Boolean.valueOf(SlideBackExperiment.LIZ(this.f8509O, true)));
                map.put("is_direct_show", Boolean.valueOf(AdComponentDirectShowExperiment.LIZ(this.f8509O, true)));
            }
            String str2 = c1566190qkY.LIZIZ;
            C1566260qkf c1566260qkf2 = this.e;
            if (c1566260qkf2 != null && (adLynxContainerModel2 = c1566260qkf2.i) != null && (feedCardType = adLynxContainerModel2.getFeedCardType()) != null && feedCardType.intValue() == 1) {
                str2 = "card";
            }
            C1566260qkf c1566260qkf3 = this.e;
            if (c1566260qkf3 != null) {
                adLynxContainerModel = c1566260qkf3.i;
            } else {
                adLynxContainerModel = null;
            }
            String str3 = "draw_ad";
            if (C1569510qpu.LIZ(adLynxContainerModel) && Intrinsics.areEqual(str, "othershow_fail")) {
                C1566260qkf c1566260qkf4 = this.e;
                if (c1566260qkf4 == null || c1566260qkf4.q != 2) {
                    z = false;
                }
                str2 = "interactive_assistant_card";
                if (z) {
                    str3 = "inner_aggregation_ad";
                }
            }
            C19818112Zc c19818112ZcLIZ = AdLogService.LJI().LIZ(str3, str, c1566250qke.LIZJ, c1566250qke.LIZLLL, String.valueOf(c1566250qke.LJ), null);
            c19818112ZcLIZ.LIZLLL(str2, "refer");
            if (LoaderUtil.INSTANCE.isNotNullOrEmpty(str2)) {
                c19818112ZcLIZ.LIZJ(str2, "sub_refer");
            }
            c19818112ZcLIZ.LIZ(map);
            c19818112ZcLIZ.LJIIIZ();
        }
    }
}
