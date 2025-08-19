package com.ss.android.ugc.aweme.feed.quick.uimodule.avoid;

import O.O;
import X.C1025120cfr;
import X.C1179204cd;
import X.C1790750wak;
import X.C1790770wam;
import X.C1791160wbP;
import X.C19L7;
import X.C19QB;
import X.C19QE;
import X.C19QG;
import X.C2254751D6w;
import X.C783420UhV;
import X.C946660adJ;
import X.C951690alQ;
import X.C953440aoF;
import X.InterfaceC1790950wb4;
import X.InterfaceC1791130wbM;
import X.InterfaceC930603dd;
import android.os.Handler;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.feedavoidextremecase.utils.FeedComponentMobUtils;
import com.ss.android.ugc.aweme.feed.quick.uimodule.avoid.FeedAvoidPresenter;
import com.ss.android.ugc.aweme.feed.quick.uimodule.avoid.ab.FeedAvoidMaxCountExperiment;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.feed.utils.CoCreatorUtils;
import com.ss.android.ugc.aweme.kiwi.extension.QIManagerBindListener;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIMust;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.kiwi.util.QExecutor;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.pizza_impl.component.PzComponent;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.pizza_api.PzDomainName;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS333S0000000_35;
import kotlin.jvm.internal.AFLambdaS403S0000000_44;
import kotlin.jvm.internal.ALambdaS928S0100000_44;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class FeedAvoidPresenter extends QPresenter implements QIMust {
    public static boolean k;
    public VideoItemParams b;
    public Aweme c;
    public FeedItemFragmentVM f;
    public QUIManager g;
    public boolean h;
    public boolean i;
    public C19L7 j;
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(156));
    public HashMap<String, C953440aoF> d = new HashMap<>();
    public final ArrayList<InterfaceC1790950wb4> e = new ArrayList<>();

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QIMust
    public final void mustUnbind() {
        QUIManager qUIManager = this.g;
        if (qUIManager != null) {
            qUIManager.setBindListener2(null);
        }
        this.h = false;
        this.i = false;
        C19L7 c19l7 = this.j;
        if (c19l7 != null) {
            c19l7.c = false;
        }
        if (!this.e.isEmpty()) {
            InterfaceC1791130wbM interfaceC1791130wbM = (InterfaceC1791130wbM) this.a.getValue();
            if (interfaceC1791130wbM != null) {
                interfaceC1791130wbM.LIZJ(this.e);
            }
            this.e.clear();
        }
        this.d.clear();
    }

    public final boolean V() {
        Aweme aweme = this.c;
        if (aweme == null || aweme.isAd() || aweme.isRelieve() || C19QB.LIZIZ(aweme)) {
            return false;
        }
        if (!((Set) AvoidAwemeWhiteListKt.LIZ.getValue()).contains(Integer.valueOf(aweme.getAwemeType()))) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("awemeType：");
            sb.append(aweme.getAwemeType());
            sb.append(" 视频类型不在白名单中");
            StringBuilderCache.release(sb);
            return false;
        }
        return true;
    }

    public final void T() {
        InterfaceC1791130wbM interfaceC1791130wbM = (InterfaceC1791130wbM) this.a.getValue();
        if (!this.d.isEmpty() && interfaceC1791130wbM != null) {
            Lazy lazy = FeedAvoidMaxCountExperiment.LIZ;
            int size = this.d.size();
            Lazy lazy2 = FeedAvoidMaxCountExperiment.LIZ;
            if (((Number) lazy2.getValue()).intValue() > 0 && size <= ((Number) lazy2.getValue()).intValue()) {
                return;
            }
            C2254751D6w c2254751D6w = C2254751D6w.LIZIZ;
            PzDomainName pzDomainName = PzDomainName.FeedInteraction;
            if (!c2254751D6w.LJFF(pzDomainName.getValue())) {
                c2254751D6w.LJI(pzDomainName.getValue());
                return;
            }
            new Function0<String>() { // from class: com.ss.android.ugc.aweme.feed.quick.uimodule.avoid.FeedAvoidPresenter$judgeAvoidAndHideModules$3
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ String invoke() {
                    HashMap<String, C953440aoF> map = this.this$0.d;
                    ArrayList arrayList = new ArrayList(map.size());
                    Iterator<Map.Entry<String, C953440aoF>> it = map.entrySet().iterator();
                    while (it.hasNext()) {
                        arrayList.add(it.next().getKey());
                    }
                    return O.C("待展示组件列表：", CollectionsKt___CollectionsKt.joinToString$default(arrayList, null, null, null, 0, null, null, 63, null));
                }
            };
            final HashMap<String, C953440aoF> map = new HashMap<>();
            ArrayList arrayList = new ArrayList();
            for (Map.Entry<String, C953440aoF> entry : this.d.entrySet()) {
                String componentId = entry.getKey();
                C1791160wbP c1791160wbP = new C1791160wbP();
                Intrinsics.checkNotNullParameter(componentId, "componentId");
                c1791160wbP.LIZ = componentId;
                PzComponent pzComponentHd = interfaceC1791130wbM.hd(c1791160wbP.LIZ());
                this.e.add(pzComponentHd);
                if (interfaceC1791130wbM.LJ(pzComponentHd).LJ()) {
                    arrayList.add(pzComponentHd);
                } else {
                    map.put(entry.getKey(), entry.getValue());
                }
            }
            if (!map.isEmpty()) {
                new Function0<String>() { // from class: com.ss.android.ugc.aweme.feed.quick.uimodule.avoid.FeedAvoidPresenter$judgeAvoidAndHideModules$5
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ String invoke() {
                        HashMap<String, C953440aoF> map2 = map;
                        ArrayList arrayList2 = new ArrayList(map2.size());
                        Iterator<Map.Entry<String, C953440aoF>> it = map2.entrySet().iterator();
                        while (it.hasNext()) {
                            arrayList2.add(it.next().getKey());
                        }
                        return O.C("校验失败组件列表：", CollectionsKt___CollectionsKt.joinToString$default(arrayList2, null, null, null, 0, null, null, 63, null));
                    }
                };
            }
            C1790770wam c1790770wamLIZ = interfaceC1791130wbM.LIZ(arrayList);
            if (c1790770wamLIZ.LIZIZ.isEmpty()) {
                return;
            }
            List<C1790750wak> list = c1790770wamLIZ.LIZIZ;
            final ArrayList arrayList2 = new ArrayList();
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                C953440aoF c953440aoF = this.d.get(((C1790750wak) it.next()).LIZ.id());
                if (c953440aoF != null) {
                    View view = c953440aoF.LIZIZ;
                    if (view != null) {
                        ViewExtensionsKt.makeGone(view);
                    }
                    arrayList2.add(c953440aoF);
                }
            }
            if (!arrayList2.isEmpty()) {
                C19L7 c19l7 = this.j;
                if (c19l7 != null) {
                    c19l7.c = true;
                }
                QExecutor.INSTANCE.main().post(new Runnable() { // from class: X.19QH
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C19L7 c19l72;
                        ArrayList<C953440aoF> arrayList3 = arrayList2;
                        FeedAvoidPresenter feedAvoidPresenter = this;
                        Iterator<C953440aoF> it2 = arrayList3.iterator();
                        while (it2.hasNext()) {
                            C953440aoF next = it2.next();
                            C19QG c19qg = next.LIZJ;
                            if (c19qg != null) {
                                c19qg.LJIILJJIL(feedAvoidPresenter.b);
                            }
                            if (Intrinsics.areEqual(next.LIZ, "action_button")) {
                                C19L7 c19l73 = feedAvoidPresenter.j;
                                if (c19l73 != null) {
                                    c19l73.a = true;
                                }
                            } else if (Intrinsics.areEqual(next.LIZ, "bottom_bar") && (c19l72 = feedAvoidPresenter.j) != null) {
                                c19l72.b = true;
                            }
                        }
                    }
                });
                StringBuilder sb = StringBuilderCache.get();
                sb.append("被隐藏组件 ");
                sb.append(CollectionsKt___CollectionsKt.joinToString$default(arrayList2, null, null, null, 0, null, AFLambdaS403S0000000_44.get$arr$(150), 31, null));
                U(StringBuilderCache.release(sb));
            }
            Iterator<T> it2 = c1790770wamLIZ.LIZ.iterator();
            while (it2.hasNext()) {
                C953440aoF c953440aoF2 = this.d.get(((InterfaceC1790950wb4) it2.next()).id());
                if (c953440aoF2 != null) {
                    map.put(c953440aoF2.LIZ, c953440aoF2);
                }
            }
            new Function0<String>() { // from class: com.ss.android.ugc.aweme.feed.quick.uimodule.avoid.FeedAvoidPresenter$judgeAvoidAndHideModules$7
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ String invoke() {
                    HashMap<String, C953440aoF> map2 = map;
                    ArrayList arrayList3 = new ArrayList(map2.size());
                    Iterator<Map.Entry<String, C953440aoF>> it3 = map2.entrySet().iterator();
                    while (it3.hasNext()) {
                        arrayList3.add(it3.next().getKey());
                    }
                    return O.C("可展示组件 ", CollectionsKt___CollectionsKt.joinToString$default(arrayList3, null, null, null, 0, null, null, 63, null));
                }
            };
            this.d = map;
        }
    }

    public final void U(String str) {
        String nickname;
        User author;
        StringBuilder sb = StringBuilderCache.get();
        Aweme aweme = this.c;
        if (aweme != null && (author = aweme.getAuthor()) != null) {
            nickname = author.getNickname();
        } else {
            nickname = null;
        }
        sb.append(nickname);
        sb.append(' ');
        sb.append(str);
        ALog.i("FeedComponentAvoid", StringBuilderCache.release(sb));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void W(QUIModule qUIModule) {
        View view;
        User author;
        if (qUIModule != 0 && (view = qUIModule.getView()) != null && view.getVisibility() == 0) {
            String nickname = null;
            if (qUIModule instanceof C19QG) {
                C19QG c19qg = (C19QG) qUIModule;
                int i = C19QE.LIZ[c19qg.LJI().ordinal()];
                if (i != 1) {
                    if (i == 2) {
                        this.d.put(c19qg.LIZJ().LIZ, new C953440aoF(c19qg.LIZJ().LIZ, qUIModule.getView(), (C19QG) qUIModule));
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                } else {
                    List<QUIModule> subModules = qUIModule.getSubModules();
                    if (subModules != null) {
                        Iterator<QUIModule> it = subModules.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            QUIModule next = it.next();
                            View view2 = next.getView();
                            if (view2 != null && view2.getVisibility() == 0 && !(next instanceof InterfaceC930603dd)) {
                                HashMap<String, C953440aoF> map = this.d;
                                C19QG c19qg2 = (C19QG) qUIModule;
                                Intrinsics.checkNotNullParameter(c19qg2, "<this>");
                                map.put(c19qg2.LIZJ().LIZ, new C953440aoF(c19qg2.LIZJ().LIZ, qUIModule.getView(), c19qg2));
                                StringBuilder sb = StringBuilderCache.get();
                                Aweme aweme = this.c;
                                if (aweme != null && (author = aweme.getAuthor()) != null) {
                                    nickname = author.getNickname();
                                }
                                sb.append(nickname);
                                sb.append(" 有子Module需要展示 ");
                                sb.append(next);
                                StringBuilderCache.release(sb);
                            }
                        }
                    }
                }
            } else if (qUIModule == 0) {
                return;
            }
            List<QUIModule> subModules2 = qUIModule.getSubModules();
            if (subModules2 != null) {
                Iterator<QUIModule> it2 = subModules2.iterator();
                while (it2.hasNext()) {
                    W(it2.next());
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QIMust
    public final void mustBind(QModel qModel, final QUIManager qUIManager) {
        VideoItemParams videoItemParams;
        Aweme aweme;
        C1025120cfr c1025120cfr;
        QArchLiveData<C946660adJ> qArchLiveData;
        FeedItemFragmentVM feedItemFragmentVM = null;
        if (qModel instanceof VideoItemParams) {
            videoItemParams = (VideoItemParams) qModel;
        } else {
            videoItemParams = null;
        }
        this.b = videoItemParams;
        this.g = qUIManager;
        if (videoItemParams != null) {
            aweme = videoItemParams.getAweme();
        } else {
            aweme = null;
        }
        this.c = aweme;
        if (!k) {
            k = true;
            C2254751D6w.LIZIZ.LJIIIIZZ(FeedAvoidM2NStrategy.class, "feed_interaction_selected_component_limit");
        }
        this.h = true;
        VideoItemParams videoItemParams2 = this.b;
        if (videoItemParams2 != null) {
            c1025120cfr = videoItemParams2.feedItemFragment;
        } else {
            c1025120cfr = null;
        }
        if (this.f == null && c1025120cfr != null) {
            ViewModelProvider viewModelProviderLIZ = C951690alQ.LIZ(c1025120cfr, null, true);
            if (viewModelProviderLIZ != null) {
                feedItemFragmentVM = (FeedItemFragmentVM) viewModelProviderLIZ.get(FeedItemFragmentVM.class);
            }
            this.f = feedItemFragmentVM;
            if (feedItemFragmentVM != null && (qArchLiveData = feedItemFragmentVM.B6) != null) {
                qArchLiveData.observe(c1025120cfr, new C1179204cd(new ALambdaS928S0100000_44(this, 130)));
            }
        }
        if (this.j == null && c1025120cfr != null) {
            this.j = C783420UhV.LIZ(c1025120cfr);
        }
        C19L7 c19l7 = this.j;
        if (c19l7 != null) {
            c19l7.a = false;
            c19l7.b = false;
        }
        if (V()) {
            QIManagerBindListener qIManagerBindListener = new QIManagerBindListener() { // from class: X.19QJ
                @Override // com.ss.android.ugc.aweme.kiwi.extension.QIManagerBindListener
                public final void onBindInnerFinish() {
                    final String aid;
                    Aweme aweme2 = this.LIZ.c;
                    if (aweme2 != null) {
                        aid = aweme2.getAid();
                    } else {
                        aid = null;
                    }
                    Handler handlerLIZIZ = QExecutor.INSTANCE.LIZIZ();
                    final FeedAvoidPresenter feedAvoidPresenter = this.LIZ;
                    final QUIManager qUIManager2 = qUIManager;
                    handlerLIZIZ.post(new Runnable() { // from class: X.19QK
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            Handler handlerMain = QExecutor.INSTANCE.main();
                            final FeedAvoidPresenter feedAvoidPresenter2 = feedAvoidPresenter;
                            final QUIManager qUIManager3 = qUIManager2;
                            final String str = aid;
                            handlerMain.post(new Runnable() { // from class: X.19QI
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    String aid2;
                                    QUIModule rootModule;
                                    Fragment fragment;
                                    QLiveData<Boolean> qLiveData;
                                    FeedItemFragmentVM feedItemFragmentVM2 = feedAvoidPresenter2.f;
                                    if (feedItemFragmentVM2 != null && (qLiveData = feedItemFragmentVM2.b) != null && Intrinsics.areEqual(qLiveData.getValue(), Boolean.TRUE)) {
                                        feedAvoidPresenter2.U("页面已被选中，不走避让逻辑");
                                        return;
                                    }
                                    QUIManager qUIManager4 = qUIManager3;
                                    if (qUIManager4 != null && qUIManager4.getFragment() != null && ((fragment = qUIManager3.getFragment()) == null || fragment.getActivity() == null)) {
                                        return;
                                    }
                                    if (CoCreatorUtils.LJFF(feedAvoidPresenter2.c)) {
                                        feedAvoidPresenter2.U("共创视频，不进行避让");
                                        return;
                                    }
                                    Aweme aweme3 = feedAvoidPresenter2.c;
                                    if (aweme3 != null) {
                                        aid2 = aweme3.getAid();
                                    } else {
                                        aid2 = null;
                                    }
                                    if (Intrinsics.areEqual(str, aid2)) {
                                        QUIManager qUIManager5 = qUIManager3;
                                        if (qUIManager5 != null) {
                                            rootModule = qUIManager5.getRootModule();
                                        } else {
                                            rootModule = null;
                                        }
                                        try {
                                            feedAvoidPresenter2.W(rootModule);
                                            FeedAvoidPresenter feedAvoidPresenter3 = feedAvoidPresenter2;
                                            feedAvoidPresenter3.getClass();
                                            if (C815160Vrb.LIZ(feedAvoidPresenter3.c)) {
                                                feedAvoidPresenter3.d.put("risk_warn", new C953440aoF("risk_warn", null, null));
                                            }
                                            FeedComponentMobUtils feedComponentMobUtils = FeedComponentMobUtils.LIZ;
                                            VideoItemParams videoItemParams3 = feedAvoidPresenter3.b;
                                            feedComponentMobUtils.getClass();
                                            if (FeedComponentMobUtils.LIZ(videoItemParams3)) {
                                                feedAvoidPresenter3.d.put("desc_inner_tag", new C953440aoF("desc_inner_tag", null, null));
                                            }
                                            feedAvoidPresenter2.T();
                                            feedAvoidPresenter2.i = true;
                                        } catch (Exception e) {
                                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.q.uim.avo.FeedAvoidPresenter$initBindListener2$1$onBindInnerFinish$1$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                                            EnsureManager.ensureNotReachHere(e, "收集组件展示信息异常");
                                        }
                                    }
                                }
                            });
                        }
                    });
                }
            };
            if (qUIManager != null) {
                qUIManager.setBindListener2(qIManagerBindListener);
            }
        }
    }
}
