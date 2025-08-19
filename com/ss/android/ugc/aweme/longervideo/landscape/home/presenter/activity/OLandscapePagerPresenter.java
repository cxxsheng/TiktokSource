package com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.activity;

import X.C086T;
import X.C09BI;
import X.C09IQ;
import X.C09JW;
import X.C1056660dUj;
import X.C1298350jmY;
import X.C2280208pp;
import X.C2371909Ba;
import X.C2372009Bb;
import X.C2372109Bc;
import X.C2372909Bk;
import X.InterfaceC1056670dUk;
import Y.AObjectS144S0100000_4;
import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.dataguard.cacheinvalidate.BusinessType;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenterKt;
import com.ss.android.ugc.aweme.kiwi.viewpager.QListDataSource;
import com.ss.android.ugc.aweme.kiwi.viewpager.QViewPager2;
import com.ss.android.ugc.aweme.kiwi.viewpager.internal.QViewPager2Adapter;
import com.ss.android.ugc.aweme.longervideo.landscape.home.activity.LandscapeFeedActivity;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.activity.OLandscapePagerPresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeActivityBasePresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.home.uimodule.LandscapeORootModule;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.aweme.longervideo.landscape.viewmodel.LandscapeActivityVM;
import com.ss.android.ugc.aweme.longervideo.service.ILandscapeDataSource;
import com.ss.android.ugc.aweme.longervideo.service.LandscapeListData;
import com.ss.android.ugc.aweme.longervideo.service.LongerVideoProxyService;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.FpsMonitorFactory;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.ALambdaS477S0200000_4;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes45.dex */
public final class OLandscapePagerPresenter extends LandscapeActivityBasePresenter implements InterfaceC1056670dUk {
    public ViewPager2 g;
    public QViewPager2 h;
    public final Lazy i = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 401));
    public final C09BI j = LongerVideoProxyService.landscapeService().LJFF();

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeActivityBasePresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        super.onUnBind();
        QmiHandler.removeCallbacksAndMessages2(X(), null);
        EventBusWrapper.unregister(this);
        C1056660dUj.LIZJ(BusinessType.FEED_VIDEO, this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v13, types: [T, java.lang.Object] */
    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeActivityBasePresenter
    public final void Z() {
        if (this.h != null && this.g != null) {
            EventBusWrapper.register(this);
            V().p.observe(getQContext().lifecycleOwner(), new AObjectS144S0100000_4(this, 144));
            V().R.observe(getQContext().lifecycleOwner(), new C2280208pp(new ALambdaS888S0100000_4(this, 482)));
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            ViewPager2 viewPager2 = this.g;
            if (viewPager2 != null) {
                Iterator<View> it = new C2372009Bb(viewPager2).iterator();
                while (true) {
                    C2371909Ba c2371909Ba = (C2371909Ba) it;
                    if (!c2371909Ba.hasNext()) {
                        break;
                    }
                    ?? next = c2371909Ba.next();
                    if (next instanceof RecyclerView) {
                        objectRef.element = next;
                    }
                }
            }
            if (objectRef.element == 0) {
                CrashlyticsWrapper.catchException(new NullPointerException("ViewPager2的RecyclerView获取失败！"));
            }
            RecyclerView recyclerView = (RecyclerView) objectRef.element;
            if (recyclerView != null) {
                recyclerView.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: X.09BZ
                    public boolean a;

                    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
                    public final void onScrollStateChanged(RecyclerView recyclerView2, int i) {
                        boolean z;
                        Intrinsics.checkNotNullParameter(recyclerView2, "recyclerView");
                        super.onScrollStateChanged(recyclerView2, i);
                        if (i == 2) {
                            z = true;
                        } else {
                            z = false;
                        }
                        this.a = z;
                        if (i == 0) {
                            this.b.V().Ml1(-1);
                        }
                    }

                    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
                    public final void onScrolled(RecyclerView recyclerView2, int i, int i2) {
                        Intrinsics.checkNotNullParameter(recyclerView2, "recyclerView");
                        super.onScrolled(recyclerView2, i, i2);
                        if (Math.abs(i2) < ((Number) this.b.i.getValue()).intValue() || this.a) {
                            return;
                        }
                        if (i2 > 0) {
                            this.b.V().Ml1(this.b.V().z4 + 1);
                        } else {
                            this.b.V().Ml1(this.b.V().z4 - 1);
                        }
                    }
                });
            }
            U().w.observe(getQContext().lifecycleOwner(), new C2280208pp(new ALambdaS477S0200000_4(objectRef, (Ref.ObjectRef<RecyclerView>) this, (OLandscapePagerPresenter) 73)));
            ViewPager2 viewPager22 = this.g;
            if (viewPager22 != null) {
                viewPager22.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() { // from class: X.09A7
                    @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
                    public final void onPageScrollStateChanged(int i) {
                        this.a.V().y4 = i;
                    }
                });
            }
            C1056660dUj.LIZIZ(BusinessType.FEED_VIDEO, this);
            V().f11117Y.observe(getQContext().lifecycleOwner(), new AObjectS144S0100000_4(this, 145));
            FpsMonitorFactory.Companion.create("landscape_page_monitor").startRecyclerView((RecyclerView) objectRef.element);
        }
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeActivityBasePresenter
    public final void a0() {
        ILandscapeDataSource iLandscapeDataSource;
        ViewPager2 viewPager2;
        RecyclerView recyclerView;
        ISimPlayer iSimPlayerLLIIJLIL;
        LandscapeListData inputListData;
        String aid;
        ArrayList arrayList = new ArrayList();
        QListDataSource qListDataSource = V().jl1().LIZJ;
        if (qListDataSource instanceof ILandscapeDataSource) {
            iLandscapeDataSource = (ILandscapeDataSource) qListDataSource;
        } else {
            iLandscapeDataSource = null;
        }
        if (iLandscapeDataSource != null && (inputListData = iLandscapeDataSource.getInputListData()) != null) {
            Aweme awemeLIZ = inputListData.LIZ();
            if (awemeLIZ != null) {
                aid = awemeLIZ.getAid();
            } else {
                aid = null;
            }
            boolean z = inputListData.LIZJ;
            for (Aweme aweme : inputListData.LIZ) {
                LandscapeFeedItem landscapeFeedItem = new LandscapeFeedItem();
                landscapeFeedItem.setAweme(aweme);
                landscapeFeedItem.setStartPlay(true);
                if (Intrinsics.areEqual(aweme.getAid(), aid)) {
                    landscapeFeedItem.setFirst(true);
                    landscapeFeedItem.setFirstEnter(true);
                    landscapeFeedItem.setFirstVideoReported(true);
                    landscapeFeedItem.setPausePlayOnFeed(z);
                    landscapeFeedItem.setPausePlayOnLandscape(z);
                    landscapeFeedItem.setMuteOnFeed(inputListData.LIZLLL);
                    landscapeFeedItem.setSourceId(V().o3);
                    LandscapeActivityVM landscapeActivityVMV = V();
                    landscapeActivityVMV.v = landscapeActivityVMV.A;
                    landscapeActivityVMV.A = landscapeFeedItem;
                }
                landscapeFeedItem.setFromPage(V().p1);
                landscapeFeedItem.setAncestorPage(V().u1);
                landscapeFeedItem.setRelatedVideo(V().zl1());
                arrayList.add(landscapeFeedItem);
            }
        }
        if (arrayList.size() == 0) {
            Activity[] activityStack = ActivityStack.getActivityStack();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("landscape items.size = 0, stack = ");
            sb.append(activityStack.length);
            CrashlyticsWrapper.log(6, null, StringBuilderCache.release(sb));
            if (activityStack.length <= 1) {
                SmartRouter.buildRoute(getQContext().context(), "aweme://main").open();
            }
            ((LandscapeFeedActivity) getQContext().activity()).finish();
            return;
        }
        if (arrayList.size() > 1 && (iSimPlayerLLIIJLIL = V().LLIIJLIL()) != null) {
            iSimPlayerLLIIJLIL.execCommand(C1298350jmY.c);
        }
        final QViewPager2 qViewPager2 = (QViewPager2) getQuery().find(R.id.p7_).view();
        this.h = qViewPager2;
        if (qViewPager2 != null) {
            FragmentActivity activity = getQContext().activity();
            Intrinsics.checkNotNullParameter(activity, "activity");
            qViewPager2.b = new QViewPager2Adapter(activity);
            qViewPager2.a.setSaveEnabled(false);
            ViewPager2 viewPager22 = qViewPager2.a;
            QViewPager2Adapter qViewPager2Adapter = qViewPager2.b;
            if (qViewPager2Adapter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
                qViewPager2Adapter = null;
            }
            viewPager22.setAdapter(qViewPager2Adapter);
            qViewPager2.a.setOrientation(1);
            qViewPager2.a.setOverScrollMode(2);
            qViewPager2.a.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() { // from class: X.09Bd
                @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
                public final void onPageSelected(int i) {
                    QViewPager2Adapter qViewPager2Adapter2 = qViewPager2.b;
                    AbstractC2372409Bf abstractC2372409Bf = null;
                    if (qViewPager2Adapter2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("adapter");
                        qViewPager2Adapter2 = null;
                    }
                    C2372309Be c2372309Be = qViewPager2Adapter2.c;
                    if (c2372309Be != null) {
                        WeakReference<AbstractC2372409Bf> weakReference = c2372309Be.b.get(c2372309Be.a.LLLLIL(i));
                        if (weakReference != null) {
                            abstractC2372409Bf = weakReference.get();
                        }
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("onPageSelected, pos(");
                        sb2.append(i);
                        sb2.append(')');
                        c2372309Be.LIZ(abstractC2372409Bf, StringBuilderCache.release(sb2));
                        c2372309Be.LIZIZ(abstractC2372409Bf);
                    }
                }
            });
            if (qViewPager2.a.getChildCount() > 0) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(qViewPager2.a, 0);
                if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof RecyclerView) && (recyclerView = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt) != null) {
                    recyclerView.setItemAnimator(null);
                }
            }
        }
        QViewPager2 qViewPager22 = this.h;
        if (qViewPager22 != null) {
            QViewPager2Adapter qViewPager2Adapter2 = qViewPager22.b;
            if (qViewPager2Adapter2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
                qViewPager2Adapter2 = null;
            }
            qViewPager2Adapter2.getClass();
            qViewPager2Adapter2.b.put(0, LandscapeORootModule.class);
        }
        QViewPager2 qViewPager23 = this.h;
        if (qViewPager23 != null) {
            viewPager2 = qViewPager23.getViewPager2();
        } else {
            viewPager2 = null;
        }
        this.g = viewPager2;
        if (viewPager2 != null) {
            viewPager2.setOffscreenPageLimit(1);
        }
        QViewPager2 qViewPager24 = this.h;
        if (qViewPager24 != null) {
            C2372909Bk dataCenter = V().jl1();
            Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
            QViewPager2Adapter adapter = qViewPager24.b;
            if (adapter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
                adapter = null;
            }
            dataCenter.getClass();
            Intrinsics.checkNotNullParameter(adapter, "adapter");
            dataCenter.LIZ = adapter;
            C09IQ callBack = dataCenter.LJIIJJI;
            adapter.getClass();
            Intrinsics.checkNotNullParameter(callBack, "callBack");
            adapter.a = new C09JW<>(adapter, callBack);
            dataCenter.LIZIZ = qViewPager24;
            dataCenter.LJII = true;
            QViewPager2Adapter qViewPager2Adapter3 = qViewPager24.b;
            if (qViewPager2Adapter3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
                qViewPager2Adapter3 = null;
            }
            qViewPager2Adapter3.getClass();
            qViewPager2Adapter3.d = dataCenter;
        }
        QViewPager2 qViewPager25 = this.h;
        if (qViewPager25 != null) {
            AFLambdaS356S0000000_4 listener = AFLambdaS356S0000000_4.get$arr$(416);
            Intrinsics.checkNotNullParameter(listener, "listener");
            QViewPager2Adapter qViewPager2Adapter4 = qViewPager25.b;
            if (qViewPager2Adapter4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
                qViewPager2Adapter4 = null;
            }
            qViewPager2Adapter4.f = listener;
        }
        final LandscapeActivityVM landscapeActivityVMV2 = V();
        landscapeActivityVMV2.getClass();
        C2372909Bk c2372909BkJl1 = landscapeActivityVMV2.jl1();
        Runnable runnable = new Runnable() { // from class: X.09AC
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                LandscapeActivityVM landscapeActivityVM = landscapeActivityVMV2;
                landscapeActivityVM.q.setValue(landscapeActivityVM.jl1().getList());
            }
        };
        c2372909BkJl1.getClass();
        c2372909BkJl1.LJJI(arrayList, runnable);
        V().q.observe(getQContext().lifecycleOwner(), new AObjectS144S0100000_4(this, 146));
        BuildersKt__Builders_commonKt.launch$default(QPresenterKt.LIZ(this), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new OLandscapePagerPresenter$onPreBind$4(this, null), 2, null);
    }

    public final void b0(String aId) {
        LandscapeActivityVM landscapeActivityVMV = V();
        landscapeActivityVMV.getClass();
        Intrinsics.checkNotNullParameter(aId, "aId");
        int iLJJII = landscapeActivityVMV.jl1().LJJII(null, aId);
        LandscapeActivityVM landscapeActivityVMV2 = V();
        if (iLJJII + 1 == V().fl1()) {
            iLJJII--;
        }
        landscapeActivityVMV2.Ml1(iLJJII);
        V().Il1();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void handleDislikeEvent(C2372109Bc event) {
        String aid;
        String aid2;
        LandscapeFeedItem landscapeFeedItemLJIILIIL;
        Aweme aweme;
        Intrinsics.checkNotNullParameter(event, "event");
        Aweme aweme2 = event.LIZIZ;
        if (aweme2 != null && aweme2.getAid() != null) {
            Aweme aweme3 = event.LIZIZ;
            if (aweme3 != null) {
                aid = aweme3.getAid();
            } else {
                aid = null;
            }
            Intrinsics.checkNotNull(aid);
            if (V().z4 >= 0 && V().z4 <= V().jl1().LJIJ()) {
                C2372909Bk c2372909BkJl1 = V().jl1();
                if (c2372909BkJl1 != null && (landscapeFeedItemLJIILIIL = c2372909BkJl1.LJIILIIL(V().z4)) != null && (aweme = landscapeFeedItemLJIILIIL.getAweme()) != null) {
                    aid2 = aweme.getAid();
                } else {
                    aid2 = null;
                }
                if (!Intrinsics.areEqual(aid, aid2) || !V().C3) {
                    return;
                }
                if (V().L1) {
                    if (V().hasNext()) {
                        b0(aid);
                    } else {
                        b0(aid);
                        if (V().fl1() == 0) {
                            V().Il1();
                            V().LLIIJLIL().pause();
                            U().u.postValue(Boolean.TRUE);
                        }
                    }
                    V().E4 = 3;
                    return;
                }
                LandscapeActivityVM landscapeActivityVMV = V();
                landscapeActivityVMV.E4 = 3;
                landscapeActivityVMV.Cl1(landscapeActivityVMV.z4 + 1, null);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [T, java.lang.Object] */
    @Override // X.InterfaceC1056670dUk
    public final void LLJJJJJIL(BusinessType businessType, String str) {
        if (businessType == BusinessType.FEED_VIDEO && str != null && str.length() != 0) {
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            try {
                ?? FromJson = new Gson().fromJson(str, new TypeToken<ArrayList<C086T>>() { // from class: X.087d
                }.getType());
                objectRef.element = FromJson;
                if (FromJson == 0) {
                    return;
                }
                X().post(new Runnable() { // from class: X.086b
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        final String aid;
                        LandscapeFeedItem landscapeFeedItem;
                        Aweme aweme;
                        final OLandscapePagerPresenter oLandscapePagerPresenter = this;
                        final ArrayList<C086T> arrayList = objectRef.element;
                        oLandscapePagerPresenter.getClass();
                        try {
                            int i = oLandscapePagerPresenter.V().z4;
                            if (i >= 0) {
                                List<LandscapeFeedItem> listMl1 = oLandscapePagerPresenter.V().ml1();
                                if (listMl1 != null && (landscapeFeedItem = listMl1.get(i)) != null && (aweme = landscapeFeedItem.getAweme()) != null) {
                                    aid = aweme.getAid();
                                } else {
                                    aid = null;
                                }
                                for (C086T c086t : arrayList) {
                                    if (!oLandscapePagerPresenter.getQContext().activity().isFinishing()) {
                                        if (c086t != null && !TextUtils.isEmpty(c086t.LIZ()) && Intrinsics.areEqual(c086t.LIZ(), aid)) {
                                            oLandscapePagerPresenter.V().f11116X.postValue(c086t.LIZ());
                                        }
                                        LandscapeActivityVM landscapeActivityVMV = oLandscapePagerPresenter.V();
                                        String strLIZ = c086t.LIZ();
                                        landscapeActivityVMV.getClass();
                                        if (!TextUtils.isEmpty(strLIZ)) {
                                            Set<String> set = landscapeActivityVMV.C4;
                                            Intrinsics.checkNotNull(strLIZ);
                                            ((HashSet) set).add(strLIZ);
                                        }
                                    } else {
                                        return;
                                    }
                                }
                                oLandscapePagerPresenter.X().postDelayed(new Runnable() { // from class: X.086U
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        List<C086T> list = arrayList;
                                        OLandscapePagerPresenter oLandscapePagerPresenter2 = oLandscapePagerPresenter;
                                        String str2 = aid;
                                        for (C086T c086t2 : list) {
                                            if (oLandscapePagerPresenter2.getQContext().activity().isFinishing()) {
                                                return;
                                            }
                                            if (c086t2 != null && !TextUtils.isEmpty(c086t2.LIZ()) && !Intrinsics.areEqual(c086t2.LIZ(), str2)) {
                                                String strLIZ2 = c086t2.LIZ();
                                                Intrinsics.checkNotNull(strLIZ2);
                                                oLandscapePagerPresenter2.b0(strLIZ2);
                                            }
                                        }
                                    }
                                }, 300L);
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lon.lan.hom.pre.act.ola", "inv4ca", "java/lang/Exception", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        }
                    }
                });
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.lon.lan.hom.pre.act.ola", "ocal1", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
        }
    }
}
