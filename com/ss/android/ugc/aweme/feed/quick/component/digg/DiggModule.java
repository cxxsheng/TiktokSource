package com.ss.android.ugc.aweme.feed.quick.component.digg;

import X.C14BZ;
import X.C20265814Bh;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.activity.ComponentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.commercialize.utils.ReportFeedAdAction;
import com.ss.android.ugc.aweme.feed.helper.ReportNewUserBehavior;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.quick.component.digg.DiggAction;
import com.ss.android.ugc.aweme.feed.quick.component.digg.DiggViewModel;
import com.ss.android.ugc.aweme.feed.quick.component.digg.GlobalDiggStateManager;
import com.ss.android.ugc.aweme.feed.quick.component.digg.util.QGroupPresenterExt;
import com.ss.android.ugc.aweme.feed.service.INearbyService;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.metrics.LikeVideoEvent;
import com.ss.android.ugc.aweme.metrics.LikeVideoUnLoginEvent;
import com.ss.android.ugc.aweme.o.common.logger.LoggerType;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class DiggModule extends QUIModule implements ViewModelStoreOwner {
    public final /* synthetic */ C14BZ a;
    public boolean b;
    public final List<QUIModule> c;
    public final QGroupPresenterExt d;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "DiggModule";
    }

    @Override // androidx.lifecycle.ViewModelStoreOwner
    public final ViewModelStore getViewModelStore() {
        return this.a.a;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        synchronized (this) {
            if (!this.b) {
                this.b = true;
                LJIIZILJ(this.c, this.d);
            }
        }
        return this.d;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        synchronized (this) {
            if (!this.b) {
                this.b = true;
                LJIIZILJ(this.c, this.d);
            }
        }
        return this.c;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        return frameLayout;
    }

    public final void LJIIZILJ(List<? extends QUIModule> list, QIPresenter qIPresenter) {
        C20265814Bh c20265814Bh;
        if (qIPresenter instanceof QGroupPresenterExt) {
            Iterator<QIPresenter> it = ((QGroupPresenter) qIPresenter).getPresenters().iterator();
            while (it.hasNext()) {
                QIPresenter next = it.next();
                if ((next instanceof C20265814Bh) && (c20265814Bh = (C20265814Bh) next) != null) {
                    Intrinsics.checkNotNullParameter(this, "<set-?>");
                    c20265814Bh.a = this;
                }
            }
        }
        if (qIPresenter instanceof C20265814Bh) {
            C20265814Bh c20265814Bh2 = (C20265814Bh) qIPresenter;
            c20265814Bh2.getClass();
            Intrinsics.checkNotNullParameter(this, "<set-?>");
            c20265814Bh2.a = this;
        }
        if (list != null) {
            for (QUIModule qUIModule : list) {
                LJIIZILJ(qUIModule.getSubModules(), qUIModule.presenter());
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public DiggModule(final String host, int i, List<? extends QUIModule> list, List<? extends QIPresenter> list2) {
        super(i);
        Intrinsics.checkNotNullParameter(host, "host");
        this.a = new C14BZ();
        this.c = list;
        QGroupPresenterExt qGroupPresenterExt = new QGroupPresenterExt();
        qGroupPresenterExt.add(new C20265814Bh(host) { // from class: X.14Bt
            public final String d;
            public final C14AF e;

            @Override // X.C20265814Bh
            public final InterfaceC20267514By T() {
                return this.e;
            }

            /* JADX WARN: Type inference failed for: r0v1, types: [X.14AF] */
            {
                Intrinsics.checkNotNullParameter(host, "host");
                this.d = host;
                this.e = new InterfaceC20267514By() { // from class: X.14AF
                    @Override // X.InterfaceC20267514By
                    public final void LIZIZ(DiggAction action) {
                        Intrinsics.checkNotNullParameter(action, "action");
                    }

                    @Override // X.InterfaceC20267514By
                    public final void LJII(DiggAction action) {
                        Intrinsics.checkNotNullParameter(action, "action");
                    }

                    @Override // X.InterfaceC20267514By
                    public final void LIZLLL(Aweme aweme, DiggAction diggAction) {
                        C14A5.LJI(aweme, diggAction);
                    }

                    @Override // X.InterfaceC20267514By
                    public final void LJFF(Aweme aweme, DiggAction diggAction) {
                        C14A5.LJFF(aweme, diggAction);
                    }

                    @Override // X.InterfaceC20267514By
                    public final void LJIIIIZZ(Aweme aweme, DiggAction diggAction) {
                        C14A5.LIZIZ(aweme, diggAction);
                    }

                    @Override // X.InterfaceC20267514By
                    public final void LIZ(Aweme aweme, DiggAction diggAction, Throwable th) {
                        C14A5.LJ(aweme, diggAction);
                    }

                    @Override // X.InterfaceC20267514By
                    public final void LJ(Aweme aweme, final DiggAction action, final Throwable th) {
                        Intrinsics.checkNotNullParameter(aweme, "aweme");
                        Intrinsics.checkNotNullParameter(action, "action");
                        final C20267014Bt c20267014Bt = this.LIZ;
                        ThreadUtils.runOnUiThread(new Runnable() { // from class: X.14AG
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                int i2;
                                Context context = getQContext().context();
                                Throwable th2 = th;
                                if (action == DiggAction.DIGG) {
                                    i2 = R.string.__res_0x7f112497;
                                } else {
                                    i2 = R.string.__res_0x7f11b4dc;
                                }
                                C819590Vyk.LJFF(context, th2, i2);
                            }
                        });
                    }

                    @Override // X.InterfaceC20267514By
                    public final void LIZJ(Aweme aweme, DiggAction diggAction, EventJsonBuilder eventJsonBuilder, String str, String str2) {
                        C14A5.LIZLLL(aweme, diggAction, eventJsonBuilder, str, str2);
                    }

                    @Override // X.InterfaceC20267514By
                    public final void LJI(Aweme aweme, DiggAction diggAction, LikeVideoEvent likeVideoEvent, String str, String str2) {
                        C14A5.LIZJ(aweme, diggAction, likeVideoEvent, str, str2);
                    }
                };
            }

            @Override // X.C20265814Bh
            public final void X(QModel model, InterfaceC1666690tMe diggParams) {
                Intrinsics.checkNotNullParameter(model, "model");
                Intrinsics.checkNotNullParameter(diggParams, "diggParams");
                C1341530kuC.LIZJ(V(), "DiggCorePresenter", "onDiggUnBind");
                DiggViewModel diggViewModelU = U();
                diggViewModelU.h.postValue(null);
                diggViewModelU.b = null;
                diggViewModelU.a = null;
                diggViewModelU.c = null;
                diggViewModelU.f.dispose();
                WeakHashMap<InterfaceC1067880dmp, C14C3> weakHashMap = GlobalDiggStateManager.LIZ;
                GlobalDiggStateManager.LIZLLL(diggViewModelU.j);
            }

            @Override // X.C20265814Bh
            public final void W(QModel model, InterfaceC1666690tMe diggParams) {
                long diggCount;
                Intrinsics.checkNotNullParameter(model, "model");
                Intrinsics.checkNotNullParameter(diggParams, "diggParams");
                InterfaceC1666690tMe interfaceC1666690tMe = this.c;
                if (interfaceC1666690tMe != null) {
                    LifecycleOwner fragment = getQContext().getFragment();
                    if (fragment == null) {
                        fragment = getQContext().activity();
                        if (!(fragment instanceof ComponentActivity)) {
                            fragment = null;
                        }
                    }
                    DiggViewModel diggViewModelU = U();
                    String host2 = this.d;
                    diggViewModelU.getClass();
                    Intrinsics.checkNotNullParameter(host2, "host");
                    diggViewModelU.d = host2;
                    diggViewModelU.e = C1341520kuB.LIZ(host2, LoggerType.DIGG);
                    AwemeStatistics statistics = interfaceC1666690tMe.getAweme().getStatistics();
                    if (statistics != null) {
                        diggCount = statistics.getDiggCount();
                    } else {
                        diggCount = 0;
                    }
                    boolean z = true;
                    if (interfaceC1666690tMe.getAweme().getUserDigg() != 1) {
                        z = false;
                    }
                    C1062680deR c1062680deRLIZJ = new C1062680deR(diggCount, z).LIZJ();
                    diggViewModelU.c = interfaceC1666690tMe;
                    diggViewModelU.b = interfaceC1666690tMe.getAweme();
                    diggViewModelU.a = c1062680deRLIZJ;
                    diggViewModelU.h.postValue(c1062680deRLIZJ);
                    WeakHashMap<InterfaceC1067880dmp, C14C3> weakHashMap = GlobalDiggStateManager.LIZ;
                    GlobalDiggStateManager.LIZIZ(diggViewModelU.j, fragment);
                }
                C1341530kuC.LIZJ(V(), "DiggCorePresenter", "onDiggBind");
            }
        });
        qGroupPresenterExt.add(new C20265814Bh() { // from class: X.14Bb
            public final C20265614Bf d = new InterfaceC20267514By() { // from class: X.14Bf
                @Override // X.InterfaceC20267514By
                public final void LIZIZ(DiggAction action) {
                    Intrinsics.checkNotNullParameter(action, "action");
                }

                @Override // X.InterfaceC20267514By
                public final void LJII(DiggAction action) {
                    Intrinsics.checkNotNullParameter(action, "action");
                }

                @Override // X.InterfaceC20267514By
                public final void LIZLLL(Aweme aweme, DiggAction diggAction) {
                    C14A5.LJI(aweme, diggAction);
                }

                @Override // X.InterfaceC20267514By
                public final void LJFF(Aweme aweme, DiggAction action) {
                    Intrinsics.checkNotNullParameter(aweme, "aweme");
                    Intrinsics.checkNotNullParameter(action, "action");
                    InterfaceC1666690tMe interfaceC1666690tMe = this.LIZ.c;
                    if (interfaceC1666690tMe == null) {
                        return;
                    }
                    if (action == DiggAction.DIGG) {
                        ReportFeedAdAction.RetrofitApi retrofitApi = ReportFeedAdAction.LIZ;
                        ReportFeedAdAction.LIZIZ(interfaceC1666690tMe.getEnterFrom(), aweme, 2);
                    }
                    C2178271A6s.LJ("feed_digg_api_monitor", null, null, interfaceC1666690tMe.getEnterFrom(), aweme.getAwemeType(), null, null, 96);
                }

                @Override // X.InterfaceC20267514By
                public final void LJIIIIZZ(Aweme aweme, DiggAction action) {
                    Intrinsics.checkNotNullParameter(aweme, "aweme");
                    Intrinsics.checkNotNullParameter(action, "action");
                    InterfaceC1666690tMe interfaceC1666690tMe = this.LIZ.c;
                    if (interfaceC1666690tMe == null) {
                        return;
                    }
                    C14A9.LIZ(true, action, interfaceC1666690tMe.getEnterFrom(), U().d);
                }

                @Override // X.InterfaceC20267514By
                public final void LIZ(Aweme aweme, DiggAction action, Throwable th) {
                    Intrinsics.checkNotNullParameter(aweme, "aweme");
                    Intrinsics.checkNotNullParameter(action, "action");
                    InterfaceC1666690tMe interfaceC1666690tMe = this.LIZ.c;
                    if (interfaceC1666690tMe == null) {
                        return;
                    }
                    C2178271A6s.LJ("feed_digg_api_monitor", th, C2178271A6s.LIZ(th), interfaceC1666690tMe.getEnterFrom(), aweme.getAwemeType(), null, null, 96);
                }

                @Override // X.InterfaceC20267514By
                public final void LJ(Aweme aweme, DiggAction action, Throwable th) {
                    Intrinsics.checkNotNullParameter(aweme, "aweme");
                    Intrinsics.checkNotNullParameter(action, "action");
                    InterfaceC1666690tMe interfaceC1666690tMe = this.LIZ.c;
                    if (interfaceC1666690tMe == null) {
                        return;
                    }
                    C14A9.LIZ(false, action, interfaceC1666690tMe.getEnterFrom(), U().d);
                }

                @Override // X.InterfaceC20267514By
                public final void LIZJ(Aweme aweme, DiggAction diggAction, EventJsonBuilder eventJsonBuilder, String str, String str2) {
                    C14A5.LIZLLL(aweme, diggAction, eventJsonBuilder, str, str2);
                }

                @Override // X.InterfaceC20267514By
                public final void LJI(Aweme aweme, DiggAction diggAction, LikeVideoEvent likeVideoEvent, String str, String str2) {
                    C14A5.LIZJ(aweme, diggAction, likeVideoEvent, str, str2);
                }
            };

            @Override // X.C20265814Bh
            public final InterfaceC20267514By T() {
                return this.d;
            }
        });
        qGroupPresenterExt.add(new C20265814Bh() { // from class: X.14AE
            public final C14AD d = new InterfaceC20267514By() { // from class: X.14AD
                @Override // X.InterfaceC20267514By
                public final void LIZIZ(DiggAction action) {
                    Intrinsics.checkNotNullParameter(action, "action");
                }

                @Override // X.InterfaceC20267514By
                public final void LJII(DiggAction action) {
                    Intrinsics.checkNotNullParameter(action, "action");
                }

                @Override // X.InterfaceC20267514By
                public final void LIZLLL(Aweme aweme, DiggAction diggAction) {
                    C14A5.LJI(aweme, diggAction);
                }

                @Override // X.InterfaceC20267514By
                public final void LJFF(Aweme aweme, DiggAction diggAction) {
                    C14A5.LJFF(aweme, diggAction);
                }

                @Override // X.InterfaceC20267514By
                public final void LJIIIIZZ(Aweme aweme, DiggAction action) {
                    Intrinsics.checkNotNullParameter(aweme, "aweme");
                    Intrinsics.checkNotNullParameter(action, "action");
                    String aid = aweme.getAid();
                    int i2 = C775070ULu.LIZ[action.ordinal()];
                    int i3 = 1;
                    if (i2 != 1) {
                        if (i2 == 2) {
                            i3 = 0;
                        } else {
                            throw new NoWhenBranchMatchedException();
                        }
                    }
                    C14AC.LIZIZ(Integer.valueOf(i3), aid);
                }

                @Override // X.InterfaceC20267514By
                public final void LIZ(Aweme aweme, DiggAction diggAction, Throwable th) {
                    C14A5.LJ(aweme, diggAction);
                }

                @Override // X.InterfaceC20267514By
                public final void LJ(Aweme aweme, DiggAction action, Throwable th) {
                    Intrinsics.checkNotNullParameter(aweme, "aweme");
                    Intrinsics.checkNotNullParameter(action, "action");
                    C14AC.LIZ(C21629519e6.LJFF(aweme));
                }

                @Override // X.InterfaceC20267514By
                public final void LIZJ(Aweme aweme, DiggAction diggAction, EventJsonBuilder eventJsonBuilder, String str, String str2) {
                    C14A5.LIZLLL(aweme, diggAction, eventJsonBuilder, str, str2);
                }

                @Override // X.InterfaceC20267514By
                public final void LJI(Aweme aweme, DiggAction diggAction, LikeVideoEvent likeVideoEvent, String str, String str2) {
                    C14A5.LIZJ(aweme, diggAction, likeVideoEvent, str, str2);
                }
            };

            @Override // X.C20265814Bh
            public final InterfaceC20267514By T() {
                return this.d;
            }
        });
        qGroupPresenterExt.add(new C20265814Bh() { // from class: X.14Ba
            public final C21606919aS d = new InterfaceC20267514By() { // from class: X.19aS
                @Override // X.InterfaceC20267514By
                public final void LJII(DiggAction action) {
                    Intrinsics.checkNotNullParameter(action, "action");
                }

                @Override // X.InterfaceC20267514By
                public final void LIZIZ(DiggAction action) {
                    Intrinsics.checkNotNullParameter(action, "action");
                    InterfaceC1666690tMe interfaceC1666690tMe = this.LIZ.c;
                    if (interfaceC1666690tMe == null) {
                        return;
                    }
                    LikeVideoUnLoginEvent likeVideoUnLoginEvent = new LikeVideoUnLoginEvent();
                    likeVideoUnLoginEvent.LIZJ = interfaceC1666690tMe.getEnterFrom();
                    likeVideoUnLoginEvent.LJJL = interfaceC1666690tMe.getPageType();
                    String aid = interfaceC1666690tMe.getAweme().getAid();
                    if (aid == null) {
                        aid = "";
                    }
                    likeVideoUnLoginEvent.LJJJJZ = aid;
                    likeVideoUnLoginEvent.LJJJJIZL(interfaceC1666690tMe.getAweme());
                    likeVideoUnLoginEvent.LJJJLL = "click_like";
                    likeVideoUnLoginEvent.LJJJLZIJ = !C2374909Ce.LIZ() ? 1 : 0;
                    likeVideoUnLoginEvent.LJJJZ = 1;
                    likeVideoUnLoginEvent.post();
                    if (!C2374909Ce.LIZ()) {
                        C2374909Ce.LIZIZ();
                    }
                }

                @Override // X.InterfaceC20267514By
                public final void LJFF(Aweme aweme, DiggAction diggAction) {
                    C14A5.LJFF(aweme, diggAction);
                }

                @Override // X.InterfaceC20267514By
                public final void LJIIIIZZ(Aweme aweme, DiggAction diggAction) {
                    C14A5.LIZIZ(aweme, diggAction);
                }

                @Override // X.InterfaceC20267514By
                public final void LIZLLL(Aweme aweme, DiggAction action) {
                    String enterFrom;
                    Intrinsics.checkNotNullParameter(aweme, "aweme");
                    Intrinsics.checkNotNullParameter(action, "action");
                    if (!C2374909Ce.LIZ()) {
                        C2374909Ce.LIZIZ();
                    }
                    InterfaceC1666690tMe interfaceC1666690tMe = this.LIZ.c;
                    if (interfaceC1666690tMe != null && (enterFrom = interfaceC1666690tMe.getEnterFrom()) != null && enterFrom.length() > 0 && ReportNewUserBehavior.LIZJ() && action == DiggAction.DIGG) {
                        String aid = aweme.getAid();
                        if (aid == null) {
                            aid = "";
                        }
                        ReportNewUserBehavior.LIZ(new C1987207jf(aid, 1, System.currentTimeMillis(), enterFrom));
                    }
                }

                @Override // X.InterfaceC20267514By
                public final void LIZ(Aweme aweme, DiggAction diggAction, Throwable th) {
                    C14A5.LJ(aweme, diggAction);
                }

                @Override // X.InterfaceC20267514By
                public final void LJ(Aweme aweme, DiggAction diggAction, Throwable th) {
                    C14A5.LIZ(aweme, diggAction);
                }

                @Override // X.InterfaceC20267514By
                public final void LJI(Aweme aweme, DiggAction action, LikeVideoEvent event, String enterFrom, String enterMethod) {
                    INearbyService iNearbyService;
                    InterfaceC1006670cC6 interfaceC1006670cC6LLLLLILLIL;
                    String str;
                    Intrinsics.checkNotNullParameter(aweme, "aweme");
                    Intrinsics.checkNotNullParameter(action, "action");
                    Intrinsics.checkNotNullParameter(event, "event");
                    Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
                    Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
                    if (action == DiggAction.DIGG && (iNearbyService = (INearbyService) C1283360jON.LIZ(INearbyService.class)) != null && (interfaceC1006670cC6LLLLLILLIL = iNearbyService.LLLLLILLIL()) != null) {
                        if (interfaceC1006670cC6LLLLLILLIL.LIZ(aweme)) {
                            str = ProfileManager.VERSION;
                        } else {
                            str = "0";
                        }
                        event.LJJJJLI = str;
                        event.LJJJJJL = interfaceC1006670cC6LLLLLILLIL.LIZLLL(aweme, TokenCert.Companion.with("bpea-nearby_feed_digger_presenter_handle_digg_like_get_mob_distance_from_cache"));
                        event.LJJJJL = iNearbyService.getCurrentCityCode();
                        C0YWG.LIZIZ(getQContext().context()).installToMetrics(event);
                    }
                }

                @Override // X.InterfaceC20267514By
                public final void LIZJ(Aweme aweme, DiggAction action, EventJsonBuilder jsonBuilder, String enterFrom, String enterMethod) {
                    VideoItemParams videoItemParams;
                    FeedParam feedParamLJJ;
                    Intrinsics.checkNotNullParameter(aweme, "aweme");
                    Intrinsics.checkNotNullParameter(action, "action");
                    Intrinsics.checkNotNullParameter(jsonBuilder, "jsonBuilder");
                    Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
                    Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
                    QModel qModel = this.LIZ.b;
                    if (!(qModel instanceof VideoItemParams) || (videoItemParams = (VideoItemParams) qModel) == null || (feedParamLJJ = videoItemParams.LJJ()) == null) {
                        return;
                    }
                    if (action == DiggAction.DIGG) {
                        jsonBuilder.addValuePair("author_id", C16EO.LIZJ(aweme));
                        jsonBuilder.addValuePair("request_id", C16EO.LJJIIZ(feedParamLJJ.getPageType(), aweme));
                        jsonBuilder.addValuePair("is_photo", C16EO.LJIILLIIL(aweme));
                        String strLJJIFFI = C16EO.LJJIFFI(aweme);
                        if (strLJJIFFI != null && strLJJIFFI.length() > 0) {
                            jsonBuilder.addValuePair("poi_id", C16EO.LJJIFFI(aweme));
                        }
                        if (C16EO.LJJJJJ(feedParamLJJ.getEnterFrom())) {
                            jsonBuilder.addValuePair("poi_type", C16EO.LJJII(aweme));
                            jsonBuilder.addValuePair("poi_channel", "");
                            jsonBuilder.addValuePair("city_info", C16EO.LJI());
                            jsonBuilder.addValuePair("distance_info", C16EO.LJIIIZ(aweme));
                            return;
                        }
                        return;
                    }
                    jsonBuilder.getHasMap();
                }
            };

            @Override // X.C20265814Bh
            public final InterfaceC20267514By T() {
                return this.d;
            }
        });
        qGroupPresenterExt.add(new C20265814Bh() { // from class: X.14A7
            public final C14A6 d = new InterfaceC20267514By() { // from class: X.14A6
                @Override // X.InterfaceC20267514By
                public final void LIZIZ(DiggAction action) {
                    Intrinsics.checkNotNullParameter(action, "action");
                }

                @Override // X.InterfaceC20267514By
                public final void LJII(DiggAction action) {
                    Intrinsics.checkNotNullParameter(action, "action");
                }

                @Override // X.InterfaceC20267514By
                public final void LIZLLL(Aweme aweme, DiggAction diggAction) {
                    C14A5.LJI(aweme, diggAction);
                }

                @Override // X.InterfaceC20267514By
                public final void LJFF(Aweme aweme, DiggAction diggAction) {
                    C14A5.LJFF(aweme, diggAction);
                }

                @Override // X.InterfaceC20267514By
                public final void LJIIIIZZ(Aweme aweme, DiggAction diggAction) {
                    C14A5.LIZIZ(aweme, diggAction);
                }

                @Override // X.InterfaceC20267514By
                public final void LIZ(Aweme aweme, DiggAction diggAction, Throwable th) {
                    C14A5.LJ(aweme, diggAction);
                }

                @Override // X.InterfaceC20267514By
                public final void LJ(Aweme aweme, DiggAction diggAction, Throwable th) {
                    C14A5.LIZ(aweme, diggAction);
                }

                @Override // X.InterfaceC20267514By
                public final void LIZJ(Aweme aweme, DiggAction diggAction, EventJsonBuilder eventJsonBuilder, String str, String str2) {
                    C14A5.LIZLLL(aweme, diggAction, eventJsonBuilder, str, str2);
                }

                @Override // X.InterfaceC20267514By
                public final void LJI(Aweme aweme, DiggAction diggAction, LikeVideoEvent likeVideoEvent, String str, String str2) {
                    C14A5.LIZJ(aweme, diggAction, likeVideoEvent, str, str2);
                }
            };

            @Override // X.C20265814Bh
            public final InterfaceC20267514By T() {
                return this.d;
            }
        });
        if (list2 != null) {
            Iterator<? extends QIPresenter> it = list2.iterator();
            while (it.hasNext()) {
                qGroupPresenterExt.add(it.next());
            }
        }
        this.d = qGroupPresenterExt;
    }
}
