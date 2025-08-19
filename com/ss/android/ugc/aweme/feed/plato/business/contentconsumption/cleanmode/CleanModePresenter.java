package com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.cleanmode;

import X.C1025120cfr;
import X.C1659500tB3;
import X.C1659650tBI;
import X.C1681980tlJ;
import X.C1690690tzM;
import X.C1695440u71;
import X.C2036407rb;
import X.C2036507rc;
import X.C818150VwQ;
import X.C949103gc;
import X.InterfaceC1659530tB6;
import X.RunnableC1659600tBD;
import X.RunnableC1659610tBE;
import Y.AObjectS157S0100000_19;
import Y.AObjectS170S0100000_33;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.view.ViewKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.commercialize.views.AdHalfWebPageContainer;
import com.ss.android.ugc.aweme.experiment.ViewLeakFixV3;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.cleanmode.CleanModeCommand;
import com.ss.android.ugc.aweme.feed.cleanmode.ICleanModeExecutor;
import com.ss.android.ugc.aweme.feed.controller.FeedPlayerWrapperV3;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.newcleanmode.CleanTiming;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.newcleanmode.FeedScrollWidgetOpt;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.newcleanmode.OptCleanModeAnim;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.feed.ui.DrawChildOptFrameLayout;
import com.ss.android.ugc.aweme.feed.ui.PenetrateTouchRelativeLayout;
import com.ss.android.ugc.aweme.feed.utils.FeedCommonLogger;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS256S0300000_33;
import kotlin.jvm.internal.ALambdaS506S0200000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes28.dex */
public final class CleanModePresenter extends C818150VwQ {
    public final ViewGroup a;
    public final SparseArray<C1681980tlJ> b;
    public final HashMap<String, Integer> c;
    public int d;
    public final HashMap<String, CleanModeCommand> e;
    public final View f;
    public final View g;
    public final View h;
    public final View i;
    public final View j;
    public final TransmitHandler k;
    public final RunnableC1659600tBD l;

    /* renamed from: m, reason: collision with root package name */
    public final RunnableC1659610tBE f9941m;
    public final AObjectS170S0100000_33 n;
    public final AObjectS170S0100000_33 o;
    public final AObjectS157S0100000_19 p;
    public View q;

    public final C949103gc W() {
        Fragment fragment;
        VideoItemParams videoItemParams = this.videoItemParams;
        if (videoItemParams == null || (fragment = videoItemParams.fragment) == null || !fragment.isAdded()) {
            return null;
        }
        return (C949103gc) ViewModelProviders.of(fragment).get(Reflection.getOrCreateKotlinClass(C949103gc.class));
    }

    public final View Y() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.q;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            try {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.h_9_res_0x7f0a391f);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.pla1.bu.con6.cle5.cle6", "gsli1phpro2v", "java/lang/Throwable", ProfileManager.VERSION);
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
            }
            this.q = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // X.C818150VwQ, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        Integer numValueOf;
        super.onUnBind();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VH unBind, position ");
        VideoItemParams videoItemParams = this.videoItemParams;
        if (videoItemParams != null) {
            numValueOf = Integer.valueOf(videoItemParams.selectPosition);
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        ALog.i("CleanModeImpl", StringBuilderCache.release(sb));
    }

    public final void b0(boolean z) {
        AdHalfWebPageContainer adHalfWebPageContainer;
        DrawChildOptFrameLayout drawChildOptFrameLayout;
        PenetrateTouchRelativeLayout penetrateTouchRelativeLayout;
        View view = this.f;
        if ((view instanceof PenetrateTouchRelativeLayout) && (penetrateTouchRelativeLayout = (PenetrateTouchRelativeLayout) view) != null) {
            penetrateTouchRelativeLayout.setSkipAndInvalidate(z);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.ikp);
        if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof DrawChildOptFrameLayout) && (drawChildOptFrameLayout = (DrawChildOptFrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById) != null) {
            drawChildOptFrameLayout.setSkipAndInvalidate(z);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.zp);
        if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 instanceof AdHalfWebPageContainer) && (adHalfWebPageContainer = (AdHalfWebPageContainer) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2) != null) {
            adHalfWebPageContainer.setSkipAndInvalidate(z);
        }
        C1659650tBI c1659650tBI = FeedScrollWidgetOpt.LIZ;
        if (((Boolean) FeedScrollWidgetOpt.LJIILLIIL.getValue()).booleanValue()) {
            View mDanmakuContainer = this.j;
            Intrinsics.checkNotNullExpressionValue(mDanmakuContainer, "mDanmakuContainer");
            HashMap<String, Integer> map = this.c;
            Integer numValueOf = map.get("feed_scroll_widget");
            if (numValueOf == null) {
                int i = this.d;
                this.d = i + 1;
                numValueOf = Integer.valueOf(i);
                map.put("feed_scroll_widget", numValueOf);
            }
            T(mDanmakuContainer, numValueOf.intValue(), 4, z);
        }
    }

    @Override // X.C818150VwQ
    public final void onBindSafe(QModel qModel) {
        Integer numValueOf;
        Aweme aweme;
        super.onBindSafe(qModel);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VH onBind, position ");
        VideoItemParams videoItemParams = this.videoItemParams;
        String aid = null;
        if (videoItemParams != null) {
            numValueOf = Integer.valueOf(videoItemParams.selectPosition);
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(", aid ");
        VideoItemParams videoItemParams2 = this.videoItemParams;
        if (videoItemParams2 != null && (aweme = videoItemParams2.getAweme()) != null) {
            aid = aweme.getAid();
        }
        sb.append(aid);
        ALog.i("CleanModeImpl", StringBuilderCache.release(sb));
        ICleanModeExecutor iCleanModeExecutorLJJIIJ = CleanModeServiceImpl.LJJIIJ();
        VideoItemParams videoItemParams3 = this.videoItemParams;
        CleanModeCommand lastCommand = iCleanModeExecutorLJJIIJ.getLastCommand(videoItemParams3.fragment, videoItemParams3.getEventType());
        if (lastCommand != null && lastCommand.LJI()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("VH onBind, lastCommand: ");
            sb2.append(lastCommand);
            ALog.i("CleanModeImpl", StringBuilderCache.release(sb2));
            V(lastCommand.LJI, lastCommand.LIZIZ, lastCommand.LJIIIIZZ, lastCommand.LIZ);
        }
    }

    /* JADX WARN: Type inference failed for: r0v17, types: [X.0tBD] */
    /* JADX WARN: Type inference failed for: r0v18, types: [X.0tBE] */
    public CleanModePresenter(ViewGroup quickRoot) {
        Intrinsics.checkNotNullParameter(quickRoot, "quickRoot");
        this.a = quickRoot;
        this.b = new SparseArray<>();
        this.c = new HashMap<>();
        this.d = 1;
        this.e = new HashMap<>();
        this.f = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(quickRoot, R.id.jm);
        this.g = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(quickRoot, R.id.j8a);
        this.h = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(quickRoot, R.id.wdv);
        this.i = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(quickRoot, R.id.wdw);
        this.j = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(quickRoot, R.id.igb);
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "CleanModePresenter_<init>_handler");
        this.k = transmitHandler;
        this.l = new Runnable() { // from class: X.0tBD
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                QLiveData<Unit> qLiveData;
                View view = this.a.j;
                if (view != null) {
                    view.setTranslationX(0.0f);
                }
                C949103gc c949103gcW = this.a.W();
                if (c949103gcW != null && (qLiveData = c949103gcW.b) != null) {
                    qLiveData.setValue(Unit.INSTANCE);
                }
            }
        };
        this.f9941m = new Runnable() { // from class: X.0tBE
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                View view = this.a.j;
                if (view != null) {
                    view.setVisibility(4);
                }
            }
        };
        this.n = new AObjectS170S0100000_33(this, 186);
        this.o = new AObjectS170S0100000_33(this, 185);
        this.p = new AObjectS157S0100000_19(this, 54);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.cleanmode.CleanModePresenter$observeVM$2] */
    @Override // X.C818150VwQ
    public final void observeVM(Fragment fragment) {
        String strLJJII;
        Fragment fragment2;
        super.observeVM(fragment);
        if (fragment == null) {
            return;
        }
        FeedItemFragmentVM feedItemFragmentVM = (FeedItemFragmentVM) getQContext().vmOfFragment(FeedItemFragmentVM.class, fragment);
        if (!ViewLeakFixV3.LIZ()) {
            fragment = this.videoItemParams.fragment;
        }
        feedItemFragmentVM.Q4.observe(getQContext().lifecycleOwner(), new Observer() { // from class: X.0t2t
            /* JADX WARN: Removed duplicated region for block: B:21:0x00c3  */
            @Override // androidx.lifecycle.Observer
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onChanged(java.lang.Object r9) {
                /*
                    r8 = this;
                    kotlin.Pair r9 = (kotlin.Pair) r9
                    java.lang.String r0 = "it"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                    java.lang.String r0 = "enterDislikeModeWithFrom: "
                    r1.append(r0)
                    java.lang.Object r0 = r9.getSecond()
                    java.lang.Number r0 = (java.lang.Number) r0
                    int r0 = r0.intValue()
                    r1.append(r0)
                    java.lang.String r0 = ", clear "
                    r1.append(r0)
                    java.lang.Object r0 = r9.getFirst()
                    java.lang.Boolean r0 = (java.lang.Boolean) r0
                    boolean r0 = r0.booleanValue()
                    r1.append(r0)
                    java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                    java.lang.String r0 = "CleanModeImpl"
                    com.ss.android.agilelogger.ALog.i(r0, r1)
                    java.lang.Object r0 = r9.getSecond()
                    java.lang.Number r0 = (java.lang.Number) r0
                    int r1 = r0.intValue()
                    r0 = 7
                    r3 = 0
                    if (r1 != r0) goto Ld5
                    java.lang.Object r0 = r9.getSecond()
                    java.lang.Number r0 = (java.lang.Number) r0
                    int r2 = r0.intValue()
                L50:
                    com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.cleanmode.CleanModePresenter r4 = r8.a
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                    java.lang.String r0 = "dislikeMode"
                    r1.append(r0)
                    r1.append(r2)
                    java.lang.String r2 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                    java.lang.Object r0 = r9.getFirst()
                    java.lang.Boolean r0 = (java.lang.Boolean) r0
                    boolean r6 = r0.booleanValue()
                    r4.getClass()
                    com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService r7 = com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService.INSTANCE
                    X.0tR7 r0 = r7.getSpeedService()
                    boolean r0 = r0.LIZ()
                    r5 = 4
                    if (r0 == 0) goto Lc3
                    com.ss.android.ugc.aweme.kiwi.presenter.QContext r0 = r4.getQContext()
                    android.content.Context r1 = r0.context()
                    com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r4.videoItemParams
                    if (r0 == 0) goto Lc1
                    java.lang.String r0 = r0.getEventType()
                L8c:
                    boolean r0 = r7.isPinchStableView(r1, r0)
                    if (r0 != 0) goto Lc3
                    r0 = 2131376775(0x7f0a3a87, float:1.8373735E38)
                    java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                    java.util.List r0 = kotlin.collections.CollectionsKt.listOf(r0)
                    com.ss.android.ugc.aweme.feed.cleanmode.CleanModeCommand r0 = r4.X(r2, r0, r6)
                    java.lang.String r2 = r0.LIZIZ
                    boolean r1 = r0.LIZ
                    java.util.List<java.lang.Integer> r0 = r0.LJIIIIZZ
                    r4.V(r5, r2, r0, r1)
                Laa:
                    if (r6 == 0) goto Lb3
                    com.ss.android.ugc.aweme.feed.model.VideoItemParams r1 = r4.videoItemParams
                    r0 = 1
                    r1.LJLJJLL(r0)
                Lb2:
                    return
                Lb3:
                    com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r4.videoItemParams
                    boolean r0 = r0.LJJJJLL()
                    if (r0 == 0) goto Lb2
                    com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r4.videoItemParams
                    r0.LJLJJLL(r3)
                    return
                Lc1:
                    r0 = 0
                    goto L8c
                Lc3:
                    java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()
                    com.ss.android.ugc.aweme.feed.cleanmode.CleanModeCommand r0 = r4.X(r2, r0, r6)
                    java.lang.String r2 = r0.LIZIZ
                    boolean r1 = r0.LIZ
                    java.util.List<java.lang.Integer> r0 = r0.LJIIIIZZ
                    r4.V(r5, r2, r0, r1)
                    goto Laa
                Ld5:
                    r2 = 0
                    goto L50
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1654440t2t.onChanged(java.lang.Object):void");
            }
        });
        feedItemFragmentVM.C3.observe(getQContext().lifecycleOwner(), new C1659500tB3(new Function1<Boolean, Unit>() { // from class: com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.cleanmode.CleanModePresenter.observeVM.2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                CleanModeCommand cleanModeCommand;
                if (!bool.booleanValue() && (cleanModeCommand = CleanModePresenter.this.e.get("dislikeMode0")) != null) {
                    CleanModePresenter cleanModePresenter = CleanModePresenter.this;
                    ALog.i("CleanModeImpl", "remove fake dislikeMode0 command");
                    cleanModePresenter.V(4, cleanModeCommand.LJ().LIZIZ, cleanModeCommand.LJ().LJIIIIZZ, cleanModeCommand.LJ().LIZ);
                    cleanModePresenter.e.remove("dislikeMode0");
                }
                return Unit.INSTANCE;
            }
        }));
        CleanModeServiceImpl.LJJIIJ().observeHolderClean(fragment, this.videoItemParams.getEventType(), this.n);
        CleanModeServiceImpl.LJJIIJ().observeHolderAlpha(fragment, this.videoItemParams.getEventType(), this.o);
        if (FeedScrollWidgetOpt.LIZIZ() != CleanTiming.DEFAULT_DO_NOTHING && FeedScrollWidgetOpt.LJ()) {
            VideoItemParams videoItemParams = this.videoItemParams;
            AObjectS157S0100000_19 observer = this.p;
            Intrinsics.checkNotNullParameter(observer, "observer");
            if (fragment != null) {
                if (videoItemParams != null) {
                    strLJJII = videoItemParams.LJJII();
                } else {
                    strLJJII = null;
                }
                C2036507rc c2036507rcLIZ = C2036407rb.LIZ(fragment, strLJJII);
                if (c2036507rcLIZ != null) {
                    c2036507rcLIZ.a.removeObserver(observer);
                    try {
                        LifecycleOwner viewLifecycleOwner = fragment.getViewLifecycleOwner();
                        Result.m1866constructorimpl(viewLifecycleOwner);
                        fragment2 = viewLifecycleOwner;
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.pla1.bu.con6.cle5.SkipDrawChildViewModel", "observeSkipDrawChild", "java/lang/Throwable", ProfileManager.VERSION);
                        Object objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                        fragment2 = objCreateFailure;
                    }
                    if (!Result.m1872isFailureimpl(fragment2)) {
                        fragment = fragment2;
                    }
                    Intrinsics.checkNotNullExpressionValue(fragment, "getOrDefault(...)");
                    c2036507rcLIZ.a.observe(fragment, observer);
                }
            }
        }
    }

    @Override // X.C818150VwQ, com.ss.android.ugc.aweme.kiwi.presenter.QIMust
    public final void mustBind(QModel qModel, QUIManager qUIManager) {
        super.mustBind(qModel, qUIManager);
        b0(false);
    }

    public static List a0(View view, List list) {
        ArrayList arrayList = (ArrayList) list;
        if (arrayList.isEmpty()) {
            return CollectionsKt__CollectionsJVMKt.listOf(view);
        }
        if (arrayList.contains(Integer.valueOf(view.getId()))) {
            arrayList.remove(Integer.valueOf(view.getId()));
            return CollectionsKt__CollectionsKt.emptyList();
        }
        if ((view instanceof ViewGroup) && ((ViewGroup) view).getChildCount() != 0) {
            int size = arrayList.size();
            ArrayList arrayList2 = new ArrayList();
            Iterator<View> it = ViewKt.getChildren(view).iterator();
            while (it.hasNext()) {
                arrayList2.addAll(a0(it.next(), list));
            }
            if (size == arrayList.size()) {
                arrayList2.clear();
                arrayList2.add(view);
            }
            return arrayList2;
        }
        return CollectionsKt__CollectionsJVMKt.listOf(view);
    }

    public final void c0(View view, int i) {
        boolean z;
        QLiveData<Unit> qLiveData;
        if (view instanceof PenetrateTouchRelativeLayout) {
            PenetrateTouchRelativeLayout penetrateTouchRelativeLayout = (PenetrateTouchRelativeLayout) view;
            if (penetrateTouchRelativeLayout.getId() == R.id.jm) {
                penetrateTouchRelativeLayout.LJIILIIL(i, "CleanModePresenter");
                return;
            }
        }
        if (Intrinsics.areEqual(this.j, view) && view.getParent() != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setVisibility: isVisible=");
            if (i == 0) {
                z = true;
            } else {
                z = false;
            }
            sb.append(z);
            sb.append(" handler=");
            sb.append(this.k.hashCode());
            sb.append(" func=");
            sb.append(hashCode());
            StringBuilderCache.release(sb);
            if (i == 0) {
                QmiHandler.removeCallbacks2(this.k, this.f9941m);
                View view2 = this.j;
                if (view2 != null) {
                    view2.setVisibility(0);
                }
                this.k.postDelayed(this.l, 100L);
                return;
            }
            QmiHandler.removeCallbacks2(this.k, this.l);
            View view3 = this.j;
            if (view3 != null) {
                view3.setTranslationX(ScreenUtils.getScreenWidth() * 4.0f);
            }
            this.k.postDelayed(this.f9941m, 100L);
            C949103gc c949103gcW = W();
            if (c949103gcW == null || (qLiveData = c949103gcW.b) == null) {
                return;
            }
            qLiveData.setValue(Unit.INSTANCE);
            return;
        }
        view.setVisibility(i);
    }

    public final CleanModeCommand X(String str, List list, boolean z) {
        if (z) {
            CleanModeCommand cleanModeCommand = this.e.get(str);
            if (cleanModeCommand == null) {
                cleanModeCommand = new CleanModeCommand(true, str);
                cleanModeCommand.LJIIIIZZ(list);
                this.e.put(str, cleanModeCommand);
            }
            return cleanModeCommand;
        }
        CleanModeCommand cleanModeCommand2 = this.e.get(str);
        if (cleanModeCommand2 == null) {
            cleanModeCommand2 = null;
        }
        CleanModeCommand cleanModeCommand3 = cleanModeCommand2;
        if (cleanModeCommand3 != null) {
            this.e.remove(str);
            CleanModeCommand cleanModeCommandLJ = cleanModeCommand3.LJ();
            if (cleanModeCommandLJ != null) {
                return cleanModeCommandLJ;
            }
        }
        CleanModeCommand cleanModeCommand4 = new CleanModeCommand(false, str);
        cleanModeCommand4.LJIIIIZZ(list);
        return cleanModeCommand4;
    }

    public final void V(int i, String str, List list, boolean z) {
        if (z) {
            C1695440u71.LIZIZ(this.videoItemParams.getAweme(), this.videoItemParams.getEventType(), "enter_playlet_clean_mode", "");
            HashMap<String, Integer> map = this.c;
            Integer numValueOf = map.get(str);
            if (numValueOf == null) {
                int i2 = this.d;
                this.d = i2 + 1;
                numValueOf = Integer.valueOf(i2);
                map.put(str, numValueOf);
            }
            U(numValueOf.intValue(), i, str, z, list);
            return;
        }
        C1695440u71.LIZIZ(this.videoItemParams.getAweme(), this.videoItemParams.getEventType(), "exit_playlet_clean_mode", "");
        Integer num = this.c.get(str);
        if (num == null) {
            num = 0;
        }
        U(num.intValue(), i, str, z, list);
        this.c.remove(str);
        if (!this.c.isEmpty()) {
            return;
        }
        this.d = 1;
    }

    public final void T(View view, int i, int i2, boolean z) {
        if (view instanceof ViewStub) {
            return;
        }
        boolean z2 = true;
        if (z) {
            if (this.b.indexOfKey(view.hashCode()) < 0) {
                if (view.getVisibility() != 0) {
                    return;
                } else {
                    this.b.put(view.hashCode(), new C1681980tlJ(view, view.getVisibility()));
                }
            }
            C1681980tlJ c1681980tlJ = this.b.get(view.hashCode());
            if (c1681980tlJ != null) {
                c1681980tlJ.LIZ(i2, i, new ALambdaS506S0200000_33(this, view, 26));
                return;
            }
            return;
        }
        if (this.b.indexOfKey(view.hashCode()) < 0) {
            z2 = false;
        }
        if (!z2) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("no VisibilityManager for view: ");
            sb.append(view.hashCode());
            ALog.i("CleanModeImpl", StringBuilderCache.release(sb));
            return;
        }
        C1681980tlJ c1681980tlJ2 = this.b.get(view.hashCode());
        if (c1681980tlJ2 != null) {
            if (view instanceof PenetrateTouchRelativeLayout) {
                Integer numLast = c1681980tlJ2.LIZIZ.last();
                Intrinsics.checkNotNullExpressionValue(numLast, "last(...)");
                int iIntValue = numLast.intValue();
                if (iIntValue != i) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("curMarPriority: ");
                    sb2.append(iIntValue);
                    sb2.append(", visibility: ");
                    SparseIntArray sparseIntArray = c1681980tlJ2.LIZJ;
                    Integer numLast2 = c1681980tlJ2.LIZIZ.last();
                    Intrinsics.checkNotNullExpressionValue(numLast2, "last(...)");
                    sb2.append(sparseIntArray.get(numLast2.intValue()));
                    ALog.i("CleanModeImpl", StringBuilderCache.release(sb2));
                }
            }
            c1681980tlJ2.LIZ(-1, i, new ALambdaS256S0300000_33(view, c1681980tlJ2, this, 9));
        }
    }

    public final void Z(String str, boolean z, boolean z2, List list) {
        boolean z3;
        FeedCommonLogger feedCommonLogger = FeedCommonLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("process scroll request clearMode: ");
        sb.append(z);
        sb.append(", useSkipDrawChild: ");
        sb.append(z2);
        sb.append(", position ");
        sb.append(this.videoItemParams.selectPosition);
        sb.append(", aid ");
        sb.append(this.videoItemParams.getAweme().getAid());
        sb.append(", curIndex ");
        sb.append(this.videoItemParams.mFeedContext.feedViewPagerContext().LJIIIIZZ());
        feedCommonLogger.i("CleanModeImpl", StringBuilderCache.release(sb));
        boolean z4 = false;
        if (this.videoItemParams.mFeedContext.feedViewPagerContext().LJIIIIZZ() == this.videoItemParams.selectPosition) {
            z3 = true;
        } else {
            z3 = false;
        }
        int i = 4;
        if (z) {
            if (((Boolean) FeedScrollWidgetOpt.LJII.getValue()).booleanValue() || ((this.videoItemParams.mFeedContext.feedViewPagerContext().a.getViewPager().getScrollState() == 1 && z3) || (this.videoItemParams.mFeedContext.feedViewPagerContext().a.getViewPager().getScrollState() == 2 && !z3))) {
                z4 = true;
            }
            if (hasBind() && z4) {
                if (z2) {
                    b0(true);
                    return;
                }
                if (((Number) FeedScrollWidgetOpt.LJIILL.getValue()).intValue() != 1) {
                    i = 8;
                }
                V(i, str, list, true);
                return;
            }
            return;
        }
        if (!((Boolean) FeedScrollWidgetOpt.LJIIIZ.getValue()).booleanValue() && hasBind() && !z3) {
            return;
        }
        if (z2) {
            b0(false);
        } else {
            V(4, str, list, false);
        }
    }

    public final void U(int i, int i2, String str, boolean z, List list) {
        boolean z2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enterCleanMode: ");
        sb.append(str);
        sb.append(", ");
        sb.append(z);
        sb.append(", ");
        sb.append(i);
        sb.append(", ");
        String string = Arrays.toString(CollectionsKt___CollectionsKt.toIntArray(list));
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        sb.append(string);
        sb.append(", ");
        sb.append(hashCode());
        ALog.i("CleanModeImpl", StringBuilderCache.release(sb));
        InterfaceC1659530tB6 interfaceC1659530tB6 = this.videoItemParams.mFeedContext;
        IFeedViewHolder currentViewHolderP = null;
        if (interfaceC1659530tB6 != null) {
            currentViewHolderP = interfaceC1659530tB6.getCurrentViewHolderP();
        }
        boolean z3 = true;
        if (currentViewHolderP != null && currentViewHolderP.blockCommonCleanModeEvent(z)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("block clearMode by holder: ");
            sb2.append(currentViewHolderP);
            ALog.i("CleanModeImpl", StringBuilderCache.release(sb2));
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(list);
        View mGradualBottomView = this.g;
        Intrinsics.checkNotNullExpressionValue(mGradualBottomView, "mGradualBottomView");
        Iterator it = a0(mGradualBottomView, arrayList).iterator();
        while (it.hasNext()) {
            T((View) it.next(), i, i2, z);
        }
        Integer numValueOf = Integer.valueOf(R.id.igb);
        if (!arrayList.contains(numValueOf)) {
            View mDanmakuContainer = this.j;
            Intrinsics.checkNotNullExpressionValue(mDanmakuContainer, "mDanmakuContainer");
            T(mDanmakuContainer, i, i2, z);
        }
        if (Y() != null) {
            View viewY = Y();
            Intrinsics.checkNotNull(viewY);
            if (viewY.getVisibility() == 0 && !arrayList.contains(Integer.valueOf(R.id.h_9_res_0x7f0a391f))) {
                View viewY2 = Y();
                Intrinsics.checkNotNull(viewY2);
                T(viewY2, i, i2, z);
            }
        }
        arrayList.remove(numValueOf);
        View mWidgetContainer = this.f;
        Intrinsics.checkNotNullExpressionValue(mWidgetContainer, "mWidgetContainer");
        if (mWidgetContainer.getVisibility() == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        View mWidgetContainer2 = this.f;
        Intrinsics.checkNotNullExpressionValue(mWidgetContainer2, "mWidgetContainer");
        List listA0 = a0(mWidgetContainer2, arrayList);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("clearWidget: view size: ");
        sb3.append(listA0.size());
        ALog.i("CleanModeImpl", StringBuilderCache.release(sb3));
        Iterator it2 = listA0.iterator();
        while (it2.hasNext()) {
            T((View) it2.next(), i, i2, z);
        }
        if (listA0.size() == 1 && listA0.contains(this.f) && ((Boolean) OptCleanModeAnim.LIZ.getValue()).booleanValue()) {
            try {
                QContext qContext = getQContext();
                C1025120cfr feedItemFragment = this.videoItemParams.feedItemFragment;
                Intrinsics.checkNotNullExpressionValue(feedItemFragment, "feedItemFragment");
                FeedItemFragmentVM feedItemFragmentVM = (FeedItemFragmentVM) qContext.vmOfFragment(FeedItemFragmentVM.class, feedItemFragment);
                if (feedItemFragmentVM != null) {
                    VideoItemParams videoItemParams = this.videoItemParams;
                    if (videoItemParams.selectPosition == videoItemParams.mFeedContext.feedViewPagerContext().LJIIIIZZ()) {
                        View mWidgetContainer3 = this.f;
                        Intrinsics.checkNotNullExpressionValue(mWidgetContainer3, "mWidgetContainer");
                        if (mWidgetContainer3.getVisibility() != 0) {
                            z3 = false;
                        }
                        if (z3 != z2) {
                            if (z3) {
                                if (Intrinsics.areEqual(feedItemFragmentVM.f10066m.getValue(), "stopPlayAnimation") && ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).isPlaying()) {
                                    feedItemFragmentVM.f10066m.setValue("startPlayAnimation");
                                }
                            } else {
                                feedItemFragmentVM.f10066m.setValue("stopPlayAnimation");
                            }
                        }
                    }
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.pla1.bu.con6.cle5.cle6", "troptplani", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        View mSupportCleanModeUnderFunctionLayer = this.i;
        Intrinsics.checkNotNullExpressionValue(mSupportCleanModeUnderFunctionLayer, "mSupportCleanModeUnderFunctionLayer");
        Iterator it3 = a0(mSupportCleanModeUnderFunctionLayer, arrayList).iterator();
        while (it3.hasNext()) {
            T((View) it3.next(), i, i2, z);
        }
        View mSupportCleanModeAboveFunctionLayer = this.h;
        Intrinsics.checkNotNullExpressionValue(mSupportCleanModeAboveFunctionLayer, "mSupportCleanModeAboveFunctionLayer");
        Iterator it4 = a0(mSupportCleanModeAboveFunctionLayer, arrayList).iterator();
        while (it4.hasNext()) {
            T((View) it4.next(), i, i2, z);
        }
    }
}
