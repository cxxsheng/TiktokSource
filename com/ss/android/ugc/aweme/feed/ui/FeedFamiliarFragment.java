package com.ss.android.ugc.aweme.feed.ui;

import O.O;
import X.AbstractC1023460cdB;
import X.C083V;
import X.C0G80;
import X.C0UFB;
import X.C1009790cH8;
import X.C1012910cMA;
import X.C1023480cdD;
import X.C1023540cdJ;
import X.C1023550cdK;
import X.C1023590cdO;
import X.C1023600cdP;
import X.C1023860cdp;
import X.C1023910cdu;
import X.C1024040ce7;
import X.C1024050ce8;
import X.C1024060ce9;
import X.C1024200ceN;
import X.C1024350cec;
import X.C1024710cfC;
import X.C1024950cfa;
import X.C1024980cfd;
import X.C1025020cfh;
import X.C1025060cfl;
import X.C1025110cfq;
import X.C1025160cfv;
import X.C1025410cgK;
import X.C10W6;
import X.C1318760kJT;
import X.C1384070m0o;
import X.C13U1;
import X.C140Z;
import X.C1679660thZ;
import X.C1682400tlz;
import X.C1690660tzJ;
import X.C19353610gt;
import X.C1BTL;
import X.C20637215iR;
import X.C2254131D4m;
import X.C2265751DfW;
import X.C464620I3t;
import X.C788130Up6;
import X.C807040VeV;
import X.C807250Veq;
import X.C822060W6n;
import X.C854203Fh;
import X.C985403mT;
import X.C986103ma;
import X.InterfaceC1025030cfi;
import X.InterfaceC1025050cfk;
import X.InterfaceC1025070cfm;
import X.InterfaceC1025670cgk;
import X.InterfaceC1067450dm8;
import X.InterfaceC1079350e5K;
import X.InterfaceC1403770mWa;
import X.InterfaceC1666790tMo;
import X.InterfaceC194797112y;
import X.InterfaceC1972907hM;
import X.InterfaceC20053613Rr;
import X.InterfaceC20123613hn;
import X.InterfaceC202373140i;
import X.InterfaceC20637815iX;
import X.InterfaceC21013084y;
import X.InterfaceC994480bsR;
import X.InterfaceC999670c0o;
import Y.ACallableS410S0100000_23;
import Y.AObjectS161S0100000_23;
import android.content.Context;
import android.content.Intent;
import android.database.DataSetObserver;
import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProvider;
import bolts.Continuation;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageShowParams;
import com.bytedance.android.ug.legacy.api.experiment.FamiliarDesktopIconStyleExperiment;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.example.ug.explore.api.widget.AppWidgetKey;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.analysis.Analysis;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.component.AnalysisStayTimeFragmentComponent;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.common.presenter.BaseListPresenter;
import com.ss.android.ugc.aweme.common.presenter.InsertParam;
import com.ss.android.ugc.aweme.familiar.friends_story.exp.StoryExpManager;
import com.ss.android.ugc.aweme.familiar.multitab.ui.FamiliarFragment;
import com.ss.android.ugc.aweme.familiar.param.FTFeedCRUDScene;
import com.ss.android.ugc.aweme.familiar.performance.lego.FamiliarFeedStatusViewInflate;
import com.ss.android.ugc.aweme.familiar.service.FamiliarTabService;
import com.ss.android.ugc.aweme.familiar.service.IFamiliarCachePreloadService;
import com.ss.android.ugc.aweme.feed.adapter.AbstractFeedAdapter;
import com.ss.android.ugc.aweme.feed.adapter.FeedRecallHelper;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeed;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeedList;
import com.ss.android.ugc.aweme.feed.exp.ClickFamiliarPreRequestExp;
import com.ss.android.ugc.aweme.feed.exp.FTFeedOptExp;
import com.ss.android.ugc.aweme.feed.listener.InsertResult;
import com.ss.android.ugc.aweme.feed.listener.ReplaceResult;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FamiliarFeedModel;
import com.ss.android.ugc.aweme.feed.model.FamiliarFeedModelUtils;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.model.coordinator.FTFeedFlowCoordinator;
import com.ss.android.ugc.aweme.feed.model.coordinator.FTFeedRefreshParam;
import com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel;
import com.ss.android.ugc.aweme.feed.preload.refactor.FamiliarFeedPreloadManager;
import com.ss.android.ugc.aweme.feed.preload.refactor.FamiliarFeedStashType;
import com.ss.android.ugc.aweme.feed.preload.refactor.FamiliarFeedUnreadRecommendManager;
import com.ss.android.ugc.aweme.feed.presenter.FullFeedFamiliarFetchPresenter;
import com.ss.android.ugc.aweme.feed.quick.helper.uisize.FeedRightMenu;
import com.ss.android.ugc.aweme.feed.statistics.FeedDrawStatistics;
import com.ss.android.ugc.aweme.feed.ui.FeedFamiliarFragment;
import com.ss.android.ugc.aweme.feed.ui.visibility.VisibilityControlledFrameLayout;
import com.ss.android.ugc.aweme.feed.ui.visibility.VisibilityControlledImageView;
import com.ss.android.ugc.aweme.feed.widget.FeedSwipeRefreshLayout;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.goldbooster.GoldBoosterDowngradeImpl;
import com.ss.android.ugc.aweme.im.sdk.providedservices.IMExternalMessageSplitService;
import com.ss.android.ugc.aweme.im.service.IIMMessageSplitService;
import com.ss.android.ugc.aweme.interaction.api.fastinteraction.utils.FollowPublishPushLandingManager;
import com.ss.android.ugc.aweme.interaction.api.fastinteraction.utils.LandingState;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.lazy.LazyFragmentPagerAdapter;
import com.ss.android.ugc.aweme.main.BaseMainPageExperimentHelper;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.SoftReference;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS563S0200000_38;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import org.greenrobot.eventbus.EventBus;
import org.json.JSONObject;

/* loaded from: classes17.dex */
public final class FeedFamiliarFragment extends C140Z<FullFeedFamiliarFetchPresenter> implements WeakHandler.IHandler, InterfaceC994480bsR, InterfaceC1025670cgk, LazyFragmentPagerAdapter.Laziable, QViewModelOwner, InterfaceC1079350e5K, InterfaceC1025030cfi, InterfaceC21013084y<Aweme>, InterfaceC1972907hM {
    public static final /* synthetic */ KProperty<Object>[] S;
    public boolean A;
    public InterfaceC1025050cfk D;
    public final WeakHandler E;
    public AnalysisStayTimeFragmentComponent F;
    public boolean G;
    public boolean H;
    public C1024950cfa I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f10094J;
    public boolean K;
    public final List<String> L;
    public final C1024350cec M;
    public final Lazy N;

    /* renamed from: O, reason: collision with root package name */
    public final Lazy f10095O;
    public final Lazy P;
    public final Function0<Boolean> Q;
    public final AObjectS161S0100000_23 R;
    public View w;
    public C1318760kJT z;
    public Map<Integer, View> v = new LinkedHashMap();
    public final Lazy x = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 393));
    public final Lazy y = LazyKt__LazyJVMKt.lazy((FeedFamiliarFragment$feedFragmentPanel$2) new Function0<FamiliarFullFeedFragmentPanel>() { // from class: com.ss.android.ugc.aweme.feed.ui.FeedFamiliarFragment$feedFragmentPanel$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ FamiliarFullFeedFragmentPanel invoke() {
            FamiliarFullFeedFragmentPanel familiarFullFeedFragmentPanel;
            SoftReference<FamiliarFullFeedFragmentPanel> softReference = C1025160cfv.LIZ;
            C1025160cfv.LIZ = null;
            if (softReference == null || (familiarFullFeedFragmentPanel = softReference.get()) == null) {
                return new FamiliarFullFeedFragmentPanel();
            }
            return familiarFullFeedFragmentPanel;
        }
    });
    public final C1024200ceN B = new C1024200ceN(12, "last_leave_familiar_fragment_time_millis", "feed_familiar_fragment", false);
    public int C = 7;

    @Override // X.C1BXO
    public final void Gs() {
    }

    @Override // X.C1BXO
    public final String Gv() {
        return "friend_moment";
    }

    @Override // X.InterfaceC21013084y
    public final /* synthetic */ InsertResult Ja(InsertParam insertParam) {
        return null;
    }

    @Override // X.C1BXO
    public final Fragment LLILII() {
        return this;
    }

    @Override // X.InterfaceC1025670cgk
    public final void Nv(String latestTab) {
        Intrinsics.checkNotNullParameter(latestTab, "latestTab");
    }

    @Override // X.C1BXO
    public final void TB() {
    }

    @Override // X.C1BXO
    public final boolean e() {
        return false;
    }

    @Override // X.C1BXO
    public final boolean f() {
        return false;
    }

    @Override // X.InterfaceC994480bsR
    public final String f1() {
        return "FeedFamiliarFragment";
    }

    @Override // X.C1BXO
    public final String g() {
        return "homepage_familiar";
    }

    @Override // X.C1B2O
    public final String getEnterFrom() {
        return "homepage_familiar";
    }

    @Override // X.C140Z, X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/feed/ui/FeedFamiliarFragment";
    }

    @Override // X.C140Z, X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "FeedFamiliarFragment";
    }

    @Override // X.C1BXO
    public final void hV(String tabName) {
        Intrinsics.checkNotNullParameter(tabName, "tabName");
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.aweme.base.api.IBindEventBus
    public final boolean isRegisterEventBus() {
        return true;
    }

    @Override // X.InterfaceC2253781D3d
    public final boolean jD() {
        return true;
    }

    @Override // X.InterfaceC1700890uFo
    public final void onHide() {
    }

    @Override // X.C140Z, X.InterfaceC1700890uFo
    public final void onShow() {
    }

    @Override // X.InterfaceC1025670cgk
    public final void setEnterMethod(String enterMethod) {
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
    }

    @Override // X.C140Z
    public final BaseListFragmentPanel HV() {
        return TV();
    }

    @Override // X.InterfaceC1025030cfi
    public final boolean Pf0() {
        return UV();
    }

    @Override // X.InterfaceC1025030cfi
    public final void QS() {
        nf(false);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner
    public final ViewModelProvider.Factory getFactory() {
        return new C1025410cgK();
    }

    @Override // X.C140Z
    public final void MV() {
        Qt(3);
        EventBusWrapper.post(new C0UFB());
    }

    public final C1025020cfh SV() {
        return (C1025020cfh) this.f10095O.getValue();
    }

    public final FamiliarFullFeedFragmentPanel TV() {
        return (FamiliarFullFeedFragmentPanel) this.y.getValue();
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.aweme.analysis.AnalysisProvider
    public final Analysis getAnalysis() {
        Analysis analysis = new Analysis();
        analysis.setLabelName("homepage_familiar");
        return analysis;
    }

    @Override // X.C1BXO
    public final Aweme getCurrentAweme() {
        return TV().getCurrentAweme();
    }

    @Override // X.InterfaceC1025030cfi
    public final InterfaceC194797112y getIsShowEmptyGuideView() {
        InterfaceC1025050cfk interfaceC1025050cfk = this.D;
        if (interfaceC1025050cfk instanceof InterfaceC194797112y) {
            return (InterfaceC194797112y) interfaceC1025050cfk;
        }
        return null;
    }

    @Override // X.InterfaceC1025030cfi
    public final DmtStatusView getStatusView() {
        DmtStatusView dmtStatusViewIV = IV(true);
        Intrinsics.checkNotNullExpressionValue(dmtStatusViewIV, "getStatusViewSafely(...)");
        return dmtStatusViewIV;
    }

    @Override // X.InterfaceC1681770tky
    public final IFeedViewHolder getViewHolder() {
        return TV().getCurFeedViewHolder();
    }

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(FeedFamiliarFragment.class, "lastLeaveTimeMillis", "getLastLeaveTimeMillis()J", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        S = new KProperty[]{mutablePropertyReference1Impl};
    }

    @Override // X.C140Z
    public final boolean BV() {
        T t2;
        AbstractC1023460cdB abstractC1023460cdB;
        if (!super.BV() || (t2 = this.r) == 0 || (abstractC1023460cdB = (AbstractC1023460cdB) t2.getModel()) == null || !abstractC1023460cdB.isHasMore()) {
            return false;
        }
        return true;
    }

    public final boolean UV() {
        C1024710cfC c1024710cfC = (C1024710cfC) EventBus.getDefault().getStickyEvent(C1024710cfC.class);
        if (c1024710cfC != null && Intrinsics.areEqual(c1024710cfC.LJ, "FAMILIAR")) {
            return true;
        }
        return false;
    }

    @Override // X.C1BXO
    public final View d() {
        InterfaceC20637815iX interfaceC20637815iXUH0;
        InterfaceC1025070cfm interfaceC1025070cfmLJI = C1025110cfq.LJI();
        if (interfaceC1025070cfmLJI != null && (interfaceC20637815iXUH0 = interfaceC1025070cfmLJI.UH0()) != null) {
            return interfaceC20637815iXUH0.d();
        }
        return null;
    }

    @Override // X.InterfaceC1025030cfi
    public final float pr() {
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.h_t);
        if (view_$_findCachedViewById != null) {
            return view_$_findCachedViewById.getAlpha();
        }
        return 1.0f;
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.ss.android.ugc.common.component.ComponentProvidor
    public final SparseArray<InterfaceC1403770mWa> registerComponents() {
        SparseArray<InterfaceC1403770mWa> sparseArrayRegisterComponents = super.registerComponents();
        Intrinsics.checkNotNullExpressionValue(sparseArrayRegisterComponents, "registerComponents(...)");
        sparseArrayRegisterComponents.append(C1012910cMA.LIZJ, TV());
        return sparseArrayRegisterComponents;
    }

    @Override // X.C140Z
    public final BaseListPresenter GV() {
        if (ClickFamiliarPreRequestExp.LIZ()) {
            if (this.r == 0) {
                this.r = C1023600cdP.LIZLLL;
            }
            T mFeedFetchPresenter = this.r;
            Intrinsics.checkNotNullExpressionValue(mFeedFetchPresenter, "mFeedFetchPresenter");
            return mFeedFetchPresenter;
        }
        if (FTFeedOptExp.LIZ()) {
            return new C1023540cdJ((FTFeedFlowCoordinator) this.x.getValue());
        }
        return new FullFeedFamiliarFetchPresenter();
    }

    public final void WV() {
        if (ClickFamiliarPreRequestExp.LIZ() && C1023600cdP.LIZ) {
            C1023600cdP.LIZ = false;
            log("开始监听");
            C1023600cdP.LIZJ.observe(this, new C854203Fh(new ALambdaS907S0100000_23(this, 394)));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002c  */
    @Override // X.InterfaceC928370a9o
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onLoadMore() {
        /*
            r4 = this;
            T extends com.ss.android.ugc.aweme.common.presenter.BaseListPresenter r3 = r4.r
            com.ss.android.ugc.aweme.feed.presenter.FullFeedFamiliarFetchPresenter r3 = (com.ss.android.ugc.aweme.feed.presenter.FullFeedFamiliarFetchPresenter) r3
            r2 = 4
            java.lang.Integer r1 = java.lang.Integer.valueOf(r2)
            if (r1 == 0) goto L2c
            int r0 = r1.intValue()
            if (r0 != r2) goto L22
            java.lang.String r1 = "slide_up"
        L13:
            r3.getClass()
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            if (r0 != 0) goto L1e
            r3.c = r1
        L1e:
            r4.ZV()
            return
        L22:
            int r1 = r1.intValue()
            r0 = 5
            if (r1 != r0) goto L2c
            java.lang.String r1 = "prefetch"
            goto L13
        L2c:
            r1 = 0
            goto L13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.ui.FeedFamiliarFragment.onLoadMore():void");
    }

    @Override // X.C1B2O, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        QArchLiveData<Boolean> qArchLiveData;
        super.onPause();
        C1024950cfa c1024950cfa = this.I;
        if (c1024950cfa != null) {
            c1024950cfa.LJFF = false;
            c1024950cfa.LJ = false;
            c1024950cfa.LIZ(false);
        }
        AnalysisStayTimeFragmentComponent analysisStayTimeFragmentComponent = this.F;
        if (analysisStayTimeFragmentComponent != null) {
            analysisStayTimeFragmentComponent.onPause();
        }
        C1025020cfh c1025020cfhSV = SV();
        if (c1025020cfhSV != null && (qArchLiveData = c1025020cfhSV.b) != null) {
            qArchLiveData.setValue(Boolean.FALSE);
        }
        InterfaceC1025050cfk interfaceC1025050cfk = this.D;
        if (interfaceC1025050cfk != null) {
            interfaceC1025050cfk.setIsForeground(false);
        }
        C19353610gt.LIZIZ("homepage_familiar");
        this.f10094J = !getUserVisibleHintCompat();
    }

    @Override // X.C140Z, X.InterfaceC928370a9o
    public final void Cc() {
        Integer numValueOf;
        int iIntValue;
        C2254131D4m c2254131D4m = C2254131D4m.LIZ;
        Aweme currentAweme = TV().getCurrentAweme();
        if (currentAweme != null) {
            numValueOf = Integer.valueOf(currentAweme.isFromFamiliarCache());
        } else {
            numValueOf = null;
        }
        c2254131D4m.getClass();
        C986103ma.LIZ("FamiliarTabStatistics", "mobFamiliarLoadMoreShow, cacheType = " + numValueOf + ", requestType = " + C2254131D4m.LJIIJJI + ", responseType = " + C2254131D4m.LJIIJ);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (numValueOf != null) {
            iIntValue = numValueOf.intValue();
        } else {
            iIntValue = 0;
        }
        eventMapBuilderNewBuilder.appendParam("cache_type", iIntValue);
        eventMapBuilderNewBuilder.appendParam("request_type", C2254131D4m.LJIIJJI);
        eventMapBuilderNewBuilder.appendParam("response_type", C2254131D4m.LJIIJ);
        eventMapBuilderNewBuilder.appendParam("is_waterfall_flow", StoryExpManager.LIZ() ? 1 : 0);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("familiar_loadmore_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.statistics.FamiliarTabStatistics", "com.ss.android.ugc.aweme.feed.statistics.FamiliarTabStatistics", "mobFamiliarLoadMoreShow", "(Ljava/lang/Integer;)V", "0");
        VE();
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0055  */
    @Override // X.C140Z
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean NV() {
        /*
            r5 = this;
            T extends com.ss.android.ugc.aweme.common.presenter.BaseListPresenter r0 = r5.r
            X.0G80 r0 = r0.getModel()
            X.0cdB r0 = (X.AbstractC1023460cdB) r0
            r2 = 1
            r1 = 0
            if (r0 == 0) goto L57
            java.util.List r0 = r0.getItems()
            if (r0 == 0) goto L57
            java.lang.Object r0 = kotlin.collections.CollectionsKt.lastOrNull(r0)
            com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed r0 = (com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed) r0
            if (r0 == 0) goto L57
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.getAweme()
            if (r0 == 0) goto L57
            int r0 = r0.isFromFamiliarCache()
            if (r0 != 0) goto L57
            T extends com.ss.android.ugc.aweme.common.presenter.BaseListPresenter r4 = r5.r
            com.ss.android.ugc.aweme.feed.presenter.FullFeedFamiliarFetchPresenter r4 = (com.ss.android.ugc.aweme.feed.presenter.FullFeedFamiliarFetchPresenter) r4
            r4.a = r2
            r3 = 5
            java.lang.Integer r2 = java.lang.Integer.valueOf(r3)
            if (r2 == 0) goto L55
            int r1 = r2.intValue()
            r0 = 4
            if (r1 != r0) goto L4c
            java.lang.String r1 = "slide_up"
        L3c:
            r4.getClass()
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            if (r0 != 0) goto L47
            r4.c = r1
        L47:
            boolean r0 = r5.ZV()
            return r0
        L4c:
            int r0 = r2.intValue()
            if (r0 != r3) goto L55
            java.lang.String r1 = "prefetch"
            goto L3c
        L55:
            r1 = 0
            goto L3c
        L57:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.ui.FeedFamiliarFragment.NV():boolean");
    }

    public final boolean ZV() {
        if (FTFeedOptExp.LIZ()) {
            return ((FullFeedFamiliarFetchPresenter) this.r).LJJLIIIJILLIZJL();
        }
        T t2 = this.r;
        List items = ((AbstractC1023460cdB) this.r.getModel()).getItems();
        this.r.getClass();
        Boolean boolValueOf = Boolean.valueOf(FullFeedFamiliarFetchPresenter.LJJJLL());
        C2254131D4m.LIZ.getClass();
        return t2.sendRequest(4, new C1023860cdp(2, 0L, 0, items, null, null, 0, null, 0, null, boolValueOf, C2254131D4m.LIZIZ(), false, null, null, 1036278));
    }

    @Override // X.C140Z, X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        this.I = null;
        C1025110cfq.LIZ(this);
        String str = FollowPublishPushLandingManager.LIZ;
        FollowPublishPushLandingManager.LIZIZ = LandingState.DEFAULT;
        FollowPublishPushLandingManager.LIZ = "";
        Set<String> set = C1024040ce7.LIZ;
        Boolean boolLIZLLL = C1024050ce8.LIZ.LIZLLL();
        if (boolLIZLLL == null || boolLIZLLL.booleanValue()) {
            FeedRecallHelper feedRecallHelper = FeedRecallHelper.LIZ;
            C1024060ce9 c1024060ce9 = C1024040ce7.LIZIZ;
            feedRecallHelper.getClass();
            FeedRecallHelper.LJIIIZ(c1024060ce9);
        }
        boolean z = C1023600cdP.LIZ;
        C986103ma.LIZ("FamiliarFeedPreRequestManager", "onFragmentDestroy, 还原数据");
        C1023600cdP.LIZIZ = true;
        C1023600cdP.LIZ = false;
        C1023600cdP.LIZLLL.bindModel(new FamiliarFeedModel(null));
    }

    /* JADX WARN: Type inference failed for: r0v13, types: [X.0cec] */
    public FeedFamiliarFragment() {
        WeakHandler weakHandler = new WeakHandler(this);
        QmiHandler.setName2(weakHandler, "FeedFamiliarFragment_<init>_weakHandler");
        this.E = weakHandler;
        this.H = true;
        this.L = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"publish_red_pack", "weekend_publish_red_pack", "jianying_excitation", "vocation_publish_diary_activity_2022", "creation_new_challenge_task", "publish_guide_feed_card"});
        this.M = new InterfaceC20053613Rr() { // from class: X.0cec
            @Override // X.InterfaceC20053613Rr
            public final /* synthetic */ void onAllUrlInvalid(String str, boolean z) {
            }

            @Override // X.InterfaceC20053613Rr
            public /* bridge */ /* synthetic */ void onLogInfoEvent(long j, long j2, String str) {
                C1024360ced.LIZ(this, j, j2, str);
            }

            @Override // X.InterfaceC20053613Rr
            public /* bridge */ /* synthetic */ void onMdlInternalEvent(int i, JSONObject jSONObject) {
                C1024360ced.LIZIZ(this, i, jSONObject);
            }

            @Override // X.InterfaceC20053613Rr
            public /* bridge */ /* synthetic */ void onStrategyEvent(String str, int i, int i2, String str2) {
                C1024360ced.LIZJ(this, str, i, i2, str2);
            }

            @Override // X.InterfaceC20053613Rr
            public final void onDownloadProgress(String str, long j, long j2) {
                FeedFamiliarFragment feedFamiliarFragment = this.a;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("downloadProgressListener key: ");
                sb.append(str);
                sb.append(", totalBytes: ");
                sb.append(j);
                sb.append(", downloadedBytes: ");
                sb.append(j2);
                feedFamiliarFragment.log(StringBuilderCache.release(sb));
                if (j2 == j) {
                    C1024130ceG.h.LJJIJLIJ(j, str);
                }
            }
        };
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.N = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS854S0100000_23(this, 394));
        this.f10095O = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS832S0100000_1(this, 252));
        this.P = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS854S0100000_23(this, 395));
        this.Q = new ALambdaS854S0100000_23(this, 392);
        this.R = new AObjectS161S0100000_23(this, 82);
    }

    @Override // X.C140Z, X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        String str = FollowPublishPushLandingManager.LIZ;
        FollowPublishPushLandingManager.LIZIZ = LandingState.DEFAULT;
        FollowPublishPushLandingManager.LIZ = "";
        C13U1.LIZ().LJFF(this.M);
        this.D = null;
        TV().LLLLLLZ(null);
        TV().setCheckLoadMoreListener(null);
        TV().setDeleteItemListener(null);
        TV().onDestroyView();
        this.r.unBindView();
        C1025060cfl.LIZ = null;
        C1024980cfd.LIZIZ = true;
        C1024980cfd.LIZ = false;
        if (C1024980cfd.LIZIZ || (!C1024980cfd.LIZ && C1024980cfd.LIZJ == null)) {
            C1024980cfd.LIZJ = null;
        }
        if (C1024980cfd.LIZIZ || (!C1024980cfd.LIZ && C1024980cfd.LIZLLL == null)) {
            C1024980cfd.LIZLLL = null;
        }
        if (C1024980cfd.LIZIZ || (!C1024980cfd.LIZ && C1024980cfd.LJ == null)) {
            C1024980cfd.LJ = null;
        }
        if (C1024980cfd.LIZIZ || (!C1024980cfd.LIZ && C1024980cfd.LJFF == null)) {
            C1024980cfd.LJFF = null;
        }
        if (C1024980cfd.LIZIZ || (!C1024980cfd.LIZ && C1024980cfd.LJI == null)) {
            C1024980cfd.LJI = null;
        }
        C1024980cfd.LIZIZ = false;
        this.F = null;
        ((LinkedHashMap) this.v).clear();
    }

    /* JADX WARN: Removed duplicated region for block: B:86:0x0187  */
    @Override // X.C1B2O, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onResume() {
        /*
            Method dump skipped, instructions count: 397
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.ui.FeedFamiliarFragment.onResume():void");
    }

    public final void log(String str) {
        C986103ma.LIZ("FeedFamiliarFragment", str);
    }

    @Override // X.C140Z, X.InterfaceC1964307fy
    public final C083V FR(String str) {
        ((FullFeedFamiliarFetchPresenter) this.r).Nf0(str, FTFeedCRUDScene.FEED_FAMILIAR_FRAGMENT);
        return null;
    }

    @Override // X.C140Z, X.InterfaceC1964307fy
    public final boolean deleteItem(String str) {
        return ((FullFeedFamiliarFetchPresenter) this.r).Nf0(str, FTFeedCRUDScene.FEED_FAMILIAR_FRAGMENT);
    }

    @Override // X.InterfaceC1025030cfi
    public final void B40(String str) {
        IFeedViewHolder curFeedViewHolder;
        VideoItemParams videoItemParams;
        InterfaceC1666790tMo interfaceC1666790tMo;
        if (!C10W6.LJIIIZ() && (curFeedViewHolder = TV().getCurFeedViewHolder()) != null && (videoItemParams = curFeedViewHolder.getVideoItemParams()) != null && (interfaceC1666790tMo = videoItemParams.commonVideoDelegate) != null) {
            interfaceC1666790tMo.LJIIIIZZ(str);
        }
    }

    public final void RV(final C1690660tzJ params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (!isViewValid()) {
            this.E.post(new Runnable() { // from class: X.0ce5
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    FeedFamiliarFragment feedFamiliarFragment = this.a;
                    C1690660tzJ c1690660tzJ = params;
                    boolean zPush = SceneContextTracker.push(feedFamiliarFragment, "handleResumeP", "fragment");
                    feedFamiliarFragment.handleResumeP(c1690660tzJ);
                    SceneContextTracker.pop(zPush);
                }
            });
        } else {
            TV().handleResumeP(params);
        }
    }

    @Override // X.InterfaceC1025030cfi
    public final void e21(float f) {
        View view_$_findCachedViewById;
        if (getView() != null && (view_$_findCachedViewById = _$_findCachedViewById(R.id.h_t)) != null) {
            view_$_findCachedViewById.setAlpha(f);
        }
    }

    @Override // X.C1B2O, X.InterfaceC1025670cgk
    public final void handleResumeP(C1690660tzJ c1690660tzJ) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            RV(c1690660tzJ);
        } else {
            C822060W6n.LIZIZ(FeedFamiliarFragment.class.getSimpleName());
            RV(c1690660tzJ);
        }
    }

    @Override // X.C1B2O, androidx.fragment.app.Fragment
    public final void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        FeedDrawStatistics feedDrawStatistics = FeedDrawStatistics.LIZ;
        FeedDrawStatistics.LJI(0, false);
        super.onAttach(context);
        OV("onAttach");
    }

    @Override // androidx.fragment.app.Fragment
    public final void onHiddenChanged(boolean z) {
        C1024950cfa c1024950cfa = this.I;
        if (c1024950cfa != null) {
            c1024950cfa.LJFF = true;
            c1024950cfa.LIZ(!z);
        }
        super.onHiddenChanged(z);
        AnalysisStayTimeFragmentComponent analysisStayTimeFragmentComponent = this.F;
        if (analysisStayTimeFragmentComponent != null) {
            analysisStayTimeFragmentComponent.LIZIZ(!z);
        }
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment
    public final void setUserVisibleHintCompat(boolean z) {
        QArchLiveData<Boolean> qArchLiveData;
        super.setUserVisibleHintCompat(z);
        C1025020cfh c1025020cfhSV = SV();
        if (c1025020cfhSV != null && (qArchLiveData = c1025020cfhSV.a) != null) {
            qArchLiveData.setValue(Boolean.valueOf(z));
        }
    }

    public static void XV(boolean z) {
        IIMMessageSplitService iIMMessageSplitServiceCreateIIMMessageSplitServicebyMonsterPlugin;
        IIMMessageSplitService iIMMessageSplitServiceCreateIIMMessageSplitServicebyMonsterPlugin2 = IMExternalMessageSplitService.createIIMMessageSplitServicebyMonsterPlugin(false);
        if (iIMMessageSplitServiceCreateIIMMessageSplitServicebyMonsterPlugin2 != null && iIMMessageSplitServiceCreateIIMMessageSplitServicebyMonsterPlugin2.isImPageSplitToFamiliar()) {
            if (z && (iIMMessageSplitServiceCreateIIMMessageSplitServicebyMonsterPlugin = IMExternalMessageSplitService.createIIMMessageSplitServicebyMonsterPlugin(false)) != null) {
                iIMMessageSplitServiceCreateIIMMessageSplitServicebyMonsterPlugin.clearWhiteListCell();
            }
            IIMMessageSplitService iIMMessageSplitServiceCreateIIMMessageSplitServicebyMonsterPlugin3 = IMExternalMessageSplitService.createIIMMessageSplitServicebyMonsterPlugin(false);
            if (iIMMessageSplitServiceCreateIIMMessageSplitServicebyMonsterPlugin3 != null) {
                iIMMessageSplitServiceCreateIIMMessageSplitServicebyMonsterPlugin3.refreshFriendTabTopData();
            }
        }
    }

    @Override // X.InterfaceC21013084y
    public final void LLZZLLIL(InsertParam<Aweme> insertParam) {
        ArrayList arrayList;
        List<Aweme> list = insertParam.toInsertList;
        if (list != null) {
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            for (Aweme aweme : list) {
                FamiliarFeed familiarFeed = new FamiliarFeed();
                familiarFeed.setFeedType(1);
                familiarFeed.setAweme(aweme);
                arrayList.add(familiarFeed);
            }
        } else {
            arrayList = null;
        }
        ((FullFeedFamiliarFetchPresenter) this.r).LJJLI(insertParam.position, arrayList);
    }

    @Override // X.C140Z, X.InterfaceC1964307fy
    public final C083V N6(String str) {
        String str2 = "";
        if (FTFeedOptExp.LIZ()) {
            C1023480cdD c1023480cdD = (C1023480cdD) this.P.getValue();
            if (c1023480cdD != null) {
                if (str == null) {
                    str = "";
                }
                c1023480cdD.Yk1(str, true, true, FTFeedCRUDScene.FEED_FAMILIAR_FRAGMENT);
                return null;
            }
            return null;
        }
        FullFeedFamiliarFetchPresenter fullFeedFamiliarFetchPresenter = (FullFeedFamiliarFetchPresenter) this.r;
        if (str != null) {
            str2 = str;
        }
        fullFeedFamiliarFetchPresenter.deleteItemByUid(str2);
        TV().LLLLLJLJLL(str);
        return null;
    }

    public final View _$_findCachedViewById(int i) {
        if (this.v == null) {
            this.v = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.v.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this.v.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message msg) {
        DataSetObserver dataSetObserver;
        AbstractFeedAdapter abstractFeedAdapter;
        Intrinsics.checkNotNullParameter(msg, "msg");
        Object obj = msg.obj;
        if ((obj instanceof DataSetObserver) && (dataSetObserver = (DataSetObserver) obj) != null) {
            try {
                InterfaceC202373140i adapter = TV().getAdapter();
                if ((adapter instanceof AbstractFeedAdapter) && (abstractFeedAdapter = (AbstractFeedAdapter) adapter) != null) {
                    abstractFeedAdapter.unregisterDataSetObserver(dataSetObserver);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ui.fee212", "unr1dseobs1", "java/lang/Exception", ProfileManager.VERSION);
                CrashlyticsWrapper.log(4, "FeedFamiliarFragment", O.C("FeedFamiliarFragment unregisterDataSetObserver: ", e.getMessage()));
            }
        }
    }

    @Override // X.C1B2O, X.InterfaceC1025670cgk
    public final void handlePauseP(C1690660tzJ params) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            Intrinsics.checkNotNullParameter(params, "params");
            TV().handlePauseP(params);
        } else {
            C822060W6n.LIZ(FeedFamiliarFragment.class.getSimpleName());
            Intrinsics.checkNotNullParameter(params, "params");
            TV().handlePauseP(params);
        }
    }

    @Override // X.C140Z
    public final DmtStatusView EV(Context context) {
        DmtStatusView dmtStatusViewLIZ;
        FamiliarFeedStatusViewInflate familiarFeedStatusViewInflate = new FamiliarFeedStatusViewInflate();
        FamiliarFeedStatusViewInflate familiarFeedStatusViewInflate2 = (FamiliarFeedStatusViewInflate) Lego.INSTANCE.getComponent(familiarFeedStatusViewInflate);
        if (familiarFeedStatusViewInflate2 != null) {
            familiarFeedStatusViewInflate = familiarFeedStatusViewInflate2;
        }
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        SoftReference<DmtStatusView> softReference = familiarFeedStatusViewInflate.a;
        if (softReference != null && (dmtStatusViewLIZ = softReference.get()) != null) {
            if (dmtStatusViewLIZ.getParent() != null) {
                familiarFeedStatusViewInflate.e = true;
                dmtStatusViewLIZ = familiarFeedStatusViewInflate.LIZ(contextRequireContext, true, false);
            } else {
                familiarFeedStatusViewInflate.LIZJ(true);
            }
        } else {
            dmtStatusViewLIZ = familiarFeedStatusViewInflate.LIZ(contextRequireContext, true, false);
        }
        Function0<Boolean> clickRetry = this.Q;
        Intrinsics.checkNotNullParameter(clickRetry, "clickRetry");
        familiarFeedStatusViewInflate.b = new WeakReference<>(clickRetry);
        familiarFeedStatusViewInflate.c = new SoftReference<>(new ALambdaS563S0200000_38(this, familiarFeedStatusViewInflate, 47));
        return dmtStatusViewLIZ;
    }

    @Override // X.InterfaceC2253781D3d
    public final void Qt(int i) {
        if (i == 10 && (UV() || this.G)) {
            return;
        }
        if (!isViewValid()) {
            if (i != 10) {
                i = 1;
            }
            this.C = i;
            return;
        }
        FullFeedFamiliarFetchPresenter fullFeedFamiliarFetchPresenter = (FullFeedFamiliarFetchPresenter) this.r;
        String strLIZ = C1023910cdu.LIZ(Integer.valueOf(i));
        fullFeedFamiliarFetchPresenter.getClass();
        if (!TextUtils.isEmpty(strLIZ)) {
            fullFeedFamiliarFetchPresenter.b = strLIZ;
        }
        if (i != 1 && i != 2) {
            nf(false);
        } else {
            nf(true);
        }
        C1023910cdu.LJFF(getCurrentAweme(), Integer.valueOf(i));
    }

    @Override // X.C1B2O
    public final void handlePageStop(boolean z) {
        C0G80 model;
        QArchLiveData<Boolean> qArchLiveData;
        super.handlePageStop(z);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("life onPageStop trigger by nav ");
        sb.append(z);
        String str = StringBuilderCache.release(sb);
        Intrinsics.checkNotNullParameter(str, "str");
        EventBusWrapper.post(new C1679660thZ(2, TV().getCurrentAweme(), TV()));
        EventBusWrapper.post(new C1384070m0o(2, TV().getCurrentAweme()));
        C1025020cfh c1025020cfhSV = SV();
        if (c1025020cfhSV != null && (qArchLiveData = c1025020cfhSV.a) != null) {
            qArchLiveData.setValue(Boolean.FALSE);
        }
        TV().handlePageStop(z);
        FamiliarFeedList familiarFeedList = null;
        BtmSDK.INSTANCE.onPageHide((Fragment) this, (Boolean) null);
        GoldBoosterDowngradeImpl.LIZ().updateDiggTaskRequestStatus(false);
        FamiliarFeedUnreadRecommendManager familiarFeedUnreadRecommendManager = FamiliarFeedUnreadRecommendManager.f;
        T t2 = this.r;
        if (t2 != 0 && (model = t2.getModel()) != null) {
            familiarFeedList = (FamiliarFeedList) model.getData();
        }
        familiarFeedUnreadRecommendManager.LJJIJL(familiarFeedList);
    }

    @Override // X.C1B2O
    public final void handlePageResume(final boolean z) {
        boolean z2;
        QArchLiveData<Boolean> qArchLiveData;
        View view;
        Context context;
        if (((Number) FamiliarDesktopIconStyleExperiment.LIZ.getValue()).intValue() == 3) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z2 && (context = getContext()) != null) {
            C464620I3t.LIZ(context, null, AppWidgetKey.FRIEND_WIDGET);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("life  onPageResume trigger by nav ");
        sb.append(z);
        String str = StringBuilderCache.release(sb);
        Intrinsics.checkNotNullParameter(str, "str");
        if (!getUserVisibleHint()) {
            return;
        }
        if (!isViewValid()) {
            this.E.post(new Runnable() { // from class: X.0cfj
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.handlePageResume(z);
                }
            });
            return;
        }
        super.handlePageResume(z);
        if (IPadCommonServiceDelegate.INSTANCE.LJII() && C1BTL.LIZIZ.LJ() && (view = this.w) != null) {
            C807040VeV c807040VeV = C807040VeV.LIZ;
            FeedRightMenu feedRightMenu = FeedRightMenu.AUTO_PLAY;
            C807250Veq c807250VeqLIZLLL = C2265751DfW.LIZIZ.LIZLLL(getActivity());
            c807040VeV.getClass();
            C807040VeV.LIZ(feedRightMenu, view, null, c807250VeqLIZLLL);
        }
        if (AccountProxyService.userService().isLogin() && this.A) {
            this.A = false;
            this.o.setEnabled(true);
            nf(false);
        }
        EventBusWrapper.post(new C1679660thZ(1, TV().getCurrentAweme(), TV()));
        EventBusWrapper.post(new C1384070m0o(1, TV().getCurrentAweme()));
        if (z) {
            TV().tryResumePlay();
        } else {
            TV().handlePageResume();
        }
        IFeedViewHolder viewHolder = getViewHolder();
        if (viewHolder != null) {
            C1682400tlz c1682400tlz = C1682400tlz.LIZ;
            Aweme aweme = viewHolder.getAweme();
            c1682400tlz.getClass();
            if (C1682400tlz.LJIIJ(aweme)) {
                viewHolder.onPanelHandlePageResume();
            }
        }
        C1025020cfh c1025020cfhSV = SV();
        if (c1025020cfhSV != null && (qArchLiveData = c1025020cfhSV.a) != null) {
            qArchLiveData.setValue(Boolean.TRUE);
        }
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        PageShowParams pageShowParams = new PageShowParams();
        pageShowParams.setReuse(true);
        btmSDK.onPageShow((Fragment) this, (Boolean) null, pageShowParams);
        XV(true);
    }

    @Override // X.C140Z, X.C1B2O
    public final boolean nf(boolean z) {
        List<FamiliarFeed> items;
        List<FamiliarFeed> items2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tryRefresh ");
        sb.append(z);
        log(StringBuilderCache.release(sb));
        if (!AccountProxyService.userService().isLogin()) {
            TV().showLoadEmpty();
            C1009790cH8.LIZ(true, true);
            return false;
        }
        if (super.nf(z)) {
            log("checkPreloadWhenResume");
            if (FTFeedOptExp.LIZ()) {
                return ((FullFeedFamiliarFetchPresenter) this.r).LJJLIIJ(new FTFeedRefreshParam(null, z, FamiliarFeedStashType.NONE, true, this.C));
            }
            FamiliarFeedPreloadManager familiarFeedPreloadManager = FamiliarFeedPreloadManager.f;
            if (familiarFeedPreloadManager.LJJJI(null, z, true)) {
                FeedDrawStatistics feedDrawStatistics = FeedDrawStatistics.LIZ;
                FeedDrawStatistics.LJIIIZ();
                FamiliarFeedList familiarFeedListLJ = familiarFeedPreloadManager.LJ(false);
                if (familiarFeedListLJ != null) {
                    items2 = familiarFeedListLJ.getItems();
                } else {
                    items2 = null;
                }
                FeedDrawStatistics.LJIIJ();
                FullFeedFamiliarFetchPresenter fullFeedFamiliarFetchPresenter = (FullFeedFamiliarFetchPresenter) this.r;
                FamiliarFeedStashType familiarFeedStashType = FamiliarFeedStashType.PRELOAD;
                fullFeedFamiliarFetchPresenter.LJJLIIIJ(familiarFeedStashType, items2);
                TV().L1 = true;
                C2254131D4m.LIZ.getClass();
                C2254131D4m.LJFF(familiarFeedStashType, "resume_enter");
                FeedDrawStatistics.LJIIJJI();
                aW(familiarFeedStashType, null, true);
                return true;
            }
            FamiliarFeedUnreadRecommendManager familiarFeedUnreadRecommendManager = FamiliarFeedUnreadRecommendManager.f;
            if (familiarFeedUnreadRecommendManager.LJJIJLIJ(null, z)) {
                FeedDrawStatistics feedDrawStatistics2 = FeedDrawStatistics.LIZ;
                FeedDrawStatistics.LJIIIZ();
                FamiliarFeedList familiarFeedListLJ2 = familiarFeedUnreadRecommendManager.LJ(false);
                if (familiarFeedListLJ2 != null) {
                    items = familiarFeedListLJ2.getItems();
                } else {
                    items = null;
                }
                FeedDrawStatistics.LJIIJ();
                ((FullFeedFamiliarFetchPresenter) this.r).LJJLIIIJ(FamiliarFeedStashType.PRELOAD, items);
                TV().L1 = true;
                C2254131D4m c2254131D4m = C2254131D4m.LIZ;
                FamiliarFeedStashType familiarFeedStashType2 = FamiliarFeedStashType.CACHE_UNREAD;
                c2254131D4m.getClass();
                C2254131D4m.LJFF(familiarFeedStashType2, "resume_enter");
                FeedDrawStatistics.LJIIJJI();
                aW(familiarFeedStashType2, null, false);
                return true;
            }
            C2254131D4m c2254131D4m2 = C2254131D4m.LIZ;
            FamiliarFeedStashType familiarFeedStashType3 = FamiliarFeedStashType.NONE;
            c2254131D4m2.getClass();
            C2254131D4m.LJFF(familiarFeedStashType3, "resume_enter");
            FeedDrawStatistics feedDrawStatistics3 = FeedDrawStatistics.LIZ;
            FeedDrawStatistics.LJIIJJI();
            return aW(familiarFeedStashType3, null, false);
        }
        log("sendRefreshEndEvent");
        C1009790cH8.LIZ(true, true);
        return false;
    }

    @Override // X.C140Z, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        IIMMessageSplitService iIMMessageSplitServiceCreateIIMMessageSplitServicebyMonsterPlugin;
        FragmentActivity fragmentActivity;
        super.onCreate(bundle);
        InterfaceC20123613hn interfaceC20123613hnLIZLLL = C19353610gt.LIZLLL(C985403mT.LIZ("homepage_familiar"), "homepage_familiar");
        boolean z = true;
        if (interfaceC20123613hnLIZLLL != null && (getParentFragment() instanceof FamiliarFragment)) {
            interfaceC20123613hnLIZLLL.LIZJ(1, "is_multi_tab");
        }
        C1025110cfq.LJII(this);
        C788130Up6.LIZ.getClass();
        C788130Up6.LIZ(InterfaceC1025030cfi.class, this, this);
        Set<String> set = C1024040ce7.LIZ;
        Boolean boolLIZLLL = C1024050ce8.LIZ.LIZLLL();
        if (boolLIZLLL == null || boolLIZLLL.booleanValue()) {
            FeedRecallHelper feedRecallHelper = FeedRecallHelper.LIZ;
            C1024060ce9 c1024060ce9 = C1024040ce7.LIZIZ;
            feedRecallHelper.getClass();
            FeedRecallHelper.LJII(c1024060ce9);
        }
        this.I = new C1024950cfa(new ALambdaS907S0100000_23(this, 395), new ALambdaS907S0100000_23(this, 396));
        IIMMessageSplitService iIMMessageSplitServiceCreateIIMMessageSplitServicebyMonsterPlugin2 = IMExternalMessageSplitService.createIIMMessageSplitServicebyMonsterPlugin(false);
        if (iIMMessageSplitServiceCreateIIMMessageSplitServicebyMonsterPlugin2 == null || !iIMMessageSplitServiceCreateIIMMessageSplitServicebyMonsterPlugin2.isImPageSplitToFamiliar()) {
            z = false;
        }
        if (z && (iIMMessageSplitServiceCreateIIMMessageSplitServicebyMonsterPlugin = IMExternalMessageSplitService.createIIMMessageSplitServicebyMonsterPlugin(false)) != null) {
            Context context = getContext();
            if (context instanceof FragmentActivity) {
                fragmentActivity = (FragmentActivity) context;
            } else {
                fragmentActivity = null;
            }
            iIMMessageSplitServiceCreateIIMMessageSplitServicebyMonsterPlugin.subscribe(fragmentActivity);
        }
        OV("onCreate");
        BtmSDK.INSTANCE.registerBtmPageOnCreate(this, "a1128.b9655", (String) null);
        C1023600cdP.LIZIZ = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0035  */
    @Override // X.C1B2O, androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setUserVisibleHint(boolean r13) {
        /*
            r12 = this;
            super.setUserVisibleHint(r13)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "life visible2User "
            r1.append(r0)
            r1.append(r13)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "str"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            com.ss.android.ugc.aweme.base.component.AnalysisStayTimeFragmentComponent r0 = r12.F
            if (r0 == 0) goto L1f
            r0.LIZIZ(r13)
        L1f:
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.feed.experiment.ColdBootPanelInitOpt.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r2 = 1
            r1 = 0
            if (r0 == 0) goto Le3
            if (r13 != 0) goto Le3
            boolean r0 = X.C1025100cfp.LIZ
            if (r0 != 0) goto Le3
        L35:
            long r3 = java.lang.System.currentTimeMillis()
            X.0ceN r5 = r12.B
            kotlin.reflect.KProperty<java.lang.Object>[] r0 = com.ss.android.ugc.aweme.feed.ui.FeedFamiliarFragment.S
            r0 = r0[r1]
            r5.LIZIZ(r12, r0, r3)
            X.0cfk r0 = r12.D
            if (r0 == 0) goto L49
            r0.LIZJ()
        L49:
            boolean r0 = r12.isViewValid()
            if (r0 == 0) goto L54
            java.lang.String r0 = "homepage_familiar"
            X.C19353610gt.LIZIZ(r0)
        L54:
            X.0cfk r0 = r12.D
            if (r0 == 0) goto L5b
            r0.setIsForeground(r13)
        L5b:
            if (r13 == 0) goto Laf
            com.ss.android.ugc.aweme.feed.ui.FamiliarFullFeedFragmentPanel r0 = r12.TV()
            java.lang.String r3 = r0.getEventType()
            java.lang.String r0 = "getEventType(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0)
            X.C2265801Dfb.LIZ(r3)
            com.bytedance.android.xrtc.api.proxy.IXrtcProxyService r3 = com.bytedance.android.xrtc.proxy.XrtcProxyServiceImpl.LJJIJ()
            boolean r0 = r3.LIZ()
            if (r0 == 0) goto L7e
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r12.getCurrentAweme()
            r3.LJJI(r0, r2)
        L7e:
            X.0cfk r0 = r12.D
            if (r0 == 0) goto Laf
            boolean r0 = r0.getIsShowEmptyGuideView()
            if (r0 != r2) goto Laf
            X.0cfk r0 = r12.D
            if (r0 == 0) goto Le1
            boolean r0 = r0.getEmptyGuideViewType()
            if (r0 != r2) goto Le1
            r4 = 1
        L93:
            java.lang.String r5 = "enter_homepage_familiar_empty"
            com.ss.android.ugc.aweme.app.event.EventMapBuilder r3 = com.ss.android.ugc.aweme.app.event.EventMapBuilder.newBuilder()
            java.lang.String r0 = "type"
            r3.appendParam(r0, r4)
            java.util.Map r6 = r3.builder()
            java.lang.String r7 = "com.ss.android.ugc.aweme.feed.statistics.FamiliarEmptyStatistics"
            java.lang.String r8 = "com.ss.android.ugc.aweme.feed.statistics.FamiliarEmptyStatistics"
            java.lang.String r9 = "mobEnterHomepageFamiliarEmpty"
            java.lang.String r10 = "(I)V"
            java.lang.String r11 = "0"
            com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.mobClickHelperOnEventV3(r5, r6, r7, r8, r9, r10, r11)
        Laf:
            X.0cfa r0 = r12.I
            if (r0 == 0) goto Lb8
            r0.LJ = r2
            r0.LIZ(r13)
        Lb8:
            boolean r0 = r12.isViewValid()
            if (r0 == 0) goto Le0
            boolean r0 = r12.UV()
            if (r0 == 0) goto Le0
            if (r13 == 0) goto Lee
            r12.G = r2
            org.greenrobot.eventbus.EventBus r1 = org.greenrobot.eventbus.EventBus.getDefault()
            java.lang.Class<X.0cfC> r0 = X.C1024710cfC.class
            java.lang.Object r2 = r1.removeStickyEvent(r0)
            X.0cfC r2 = (X.C1024710cfC) r2
            org.greenrobot.eventbus.EventBus r1 = org.greenrobot.eventbus.EventBus.getDefault()
            X.0UTO r0 = new X.0UTO
            r0.<init>(r2)
            r1.postSticky(r0)
        Le0:
            return
        Le1:
            r4 = 0
            goto L93
        Le3:
            com.ss.android.ugc.aweme.feed.ui.FamiliarFullFeedFragmentPanel r0 = r12.TV()
            r0.setUserVisibleHint(r13)
            if (r13 != 0) goto L54
            goto L35
        Lee:
            r12.G = r1
            org.greenrobot.eventbus.EventBus r1 = org.greenrobot.eventbus.EventBus.getDefault()
            java.lang.Class<X.0cfC> r0 = X.C1024710cfC.class
            r1.removeStickyEvent(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.ui.FeedFamiliarFragment.setUserVisibleHint(boolean):void");
    }

    @Override // X.InterfaceC1079350e5K
    public final InterfaceC1067450dm8 hQ0(String str, String str2) {
        IFeedViewHolder viewHolderByAwemeId;
        if (TextUtils.equals(TV().getEventType(), str) && (viewHolderByAwemeId = TV().getViewHolderByAwemeId(str2)) != null) {
            return viewHolderByAwemeId.getTrackNode();
        }
        return null;
    }

    @Deprecated(message = "数据请求相关逻辑迁出 FeedFamiliarFragment,如需修改同步修改至 FTFeedFlowCoordinator", replaceWith = @ReplaceWith(expression = "FTFeedFlowCoordinator", imports = {}))
    public final void YV(FamiliarFeedStashType familiarFeedStashType, String str) {
        FullFeedFamiliarFetchPresenter fullFeedFamiliarFetchPresenter = (FullFeedFamiliarFetchPresenter) this.r;
        String strLIZ = C1023910cdu.LIZ(Integer.valueOf(this.C));
        fullFeedFamiliarFetchPresenter.getClass();
        if (!TextUtils.isEmpty(strLIZ)) {
            fullFeedFamiliarFetchPresenter.b = strLIZ;
        }
        int i = C1023590cdO.LIZ[familiarFeedStashType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    TV().L1 = true;
                    aW(familiarFeedStashType, str, true);
                    return;
                }
                return;
            }
            aW(familiarFeedStashType, str, false);
            return;
        }
        aW(familiarFeedStashType, str, false);
    }

    @Override // X.InterfaceC1025030cfi
    public final void uM0(int i, int i2) {
        int i3;
        InterfaceC20637815iX interfaceC20637815iXLIZ;
        if (getView() == null) {
            return;
        }
        TV().getClass();
        ViewGroup layout = null;
        if (!BaseMainPageExperimentHelper.LIZ() && (interfaceC20637815iXLIZ = C20637215iR.LIZ.LIZ()) != null) {
            layout = interfaceC20637815iXLIZ.getLayout();
        }
        int i4 = 0;
        if (layout instanceof VisibilityControlledFrameLayout) {
            ((VisibilityControlledFrameLayout) layout).LIZLLL(i, i2, false, false);
        } else if (layout != null) {
            if (i >= 0) {
                i3 = i;
            } else {
                i3 = 0;
            }
            layout.setVisibility(i3);
        }
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.h_r);
        if (view_$_findCachedViewById != null) {
            if (i >= 0) {
                i4 = i;
            }
            view_$_findCachedViewById.setVisibility(i4);
        }
        VisibilityControlledImageView visibilityControlledImageView = (VisibilityControlledImageView) _$_findCachedViewById(R.id.h_t);
        if (visibilityControlledImageView != null) {
            visibilityControlledImageView.LIZ(i, i2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:134:0x033d  */
    @Override // X.C140Z, X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onViewCreated(final android.view.View r18, android.os.Bundle r19) {
        /*
            Method dump skipped, instructions count: 863
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.ui.FeedFamiliarFragment.onViewCreated(android.view.View, android.os.Bundle):void");
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityResult(int i, int i2, Intent intent) {
        InterfaceC1025050cfk interfaceC1025050cfk;
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "fragment");
        super.onActivityResult(i, i2, intent);
        if (i == 1 && (interfaceC1025050cfk = this.D) != null) {
            interfaceC1025050cfk.LIZ();
        }
        SceneContextTracker.pop(zPush);
    }

    @Deprecated(message = "数据请求相关逻辑迁出 FeedFamiliarFragment,如需修改同步修改至 FTFeedFlowCoordinator", replaceWith = @ReplaceWith(expression = "FTFeedFlowCoordinator", imports = {}))
    public final void VV(FamiliarFeedStashType familiarFeedStashType, List<FamiliarFeed> list, String str) {
        int size;
        FamiliarFeedStashType familiarFeedStashType2 = FamiliarFeedStashType.CACHE;
        InterfaceC20123613hn interfaceC20123613hnLIZJ = C19353610gt.LIZJ("homepage_familiar");
        if (list != null) {
            size = list.size();
        } else {
            size = 0;
        }
        interfaceC20123613hnLIZJ.LJIIIZ(size);
        ((FullFeedFamiliarFetchPresenter) this.r).LJJLIIIJ(familiarFeedStashType, list);
        C19353610gt.LIZJ("homepage_familiar").LJIIZILJ();
        FeedDrawStatistics feedDrawStatistics = FeedDrawStatistics.LIZ;
        FeedDrawStatistics.LJIIJJI();
        YV(familiarFeedStashType, str);
    }

    @Override // X.C140Z, X.C1B2O, com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        PV("onCreateView");
        IFamiliarCachePreloadService iFamiliarCachePreloadServiceCachePreloadService = FamiliarTabService.INSTANCE.cachePreloadService();
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        this.w = iFamiliarCachePreloadServiceCachePreloadService.LJIIIZ(R.layout.__res_0x7f0d1068, contextRequireContext);
        OV("onCreateView");
        C1024950cfa c1024950cfa = this.I;
        if (c1024950cfa != null) {
            c1024950cfa.LIZLLL = true;
        }
        return this.w;
    }

    @Override // X.InterfaceC1025030cfi
    public final void MK(String str, String str2, final String str3) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handlePushAwemeIdWhenCold, ");
        sb.append(str);
        sb.append(',');
        sb.append(str2);
        sb.append(',');
        sb.append(str3);
        log(StringBuilderCache.release(sb));
        if (str != null) {
            TV().f3105m = str;
            FamiliarFeedModelUtils.INSTANCE.getClass();
            FamiliarFeedModelUtils.LJIILL(str, "cold");
        }
        if (str2 != null) {
            TV().n = str2;
        }
        if (AccountProxyService.userService().isLogin()) {
            if (!ClickFamiliarPreRequestExp.LIZ() || !C1023600cdP.LIZ) {
                FTFeedRefreshParam fTFeedRefreshParam = new FTFeedRefreshParam(str3, false, FamiliarFeedStashType.CACHE, false, this.C);
                if (FTFeedOptExp.LIZ()) {
                    ((FullFeedFamiliarFetchPresenter) this.r).LJJJJZI(fTFeedRefreshParam);
                    return;
                }
                final FamiliarFeedStashType familiarFeedStashTypeLIZJ = C1023550cdK.LIZJ(fTFeedRefreshParam);
                C2254131D4m.LIZ.getClass();
                C2254131D4m.LJFF(familiarFeedStashTypeLIZJ, "first_enter");
                Task.call(new ACallableS410S0100000_23(familiarFeedStashTypeLIZJ, 16), ThreadPoolHelper.getIOExecutor()).continueWith(new Continuation() { // from class: X.0cdM
                    @Override // bolts.Continuation
                    public final Object then(Task task) {
                        List<FamiliarFeed> arrayList;
                        FeedDrawStatistics feedDrawStatistics = FeedDrawStatistics.LIZ;
                        FeedDrawStatistics.LJIIJ();
                        Collection collection = (Collection) task.getResult();
                        if (collection != null && !collection.isEmpty()) {
                            arrayList = (List) task.getResult();
                        } else {
                            arrayList = new ArrayList<>();
                        }
                        this.a.VV(familiarFeedStashTypeLIZJ, arrayList, str3);
                        return Unit.INSTANCE;
                    }
                }, Task.UI_THREAD_EXECUTOR);
                return;
            }
            return;
        }
        this.A = true;
        TV().showLoadEmpty();
        FeedSwipeRefreshLayout feedSwipeRefreshLayout = this.o;
        if (feedSwipeRefreshLayout == null) {
            return;
        }
        feedSwipeRefreshLayout.setEnabled(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x0133  */
    @kotlin.Deprecated(message = "数据请求相关逻辑迁出 FeedFamiliarFragment,如需修改同步修改至 FTFeedFlowCoordinator", replaceWith = @kotlin.ReplaceWith(expression = "FTFeedFlowCoordinator", imports = {}))
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean aW(com.ss.android.ugc.aweme.feed.preload.refactor.FamiliarFeedStashType r24, java.lang.String r25, boolean r26) {
        /*
            Method dump skipped, instructions count: 350
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.ui.FeedFamiliarFragment.aW(com.ss.android.ugc.aweme.feed.preload.refactor.FamiliarFeedStashType, java.lang.String, boolean):boolean");
    }

    @Override // X.InterfaceC1972907hM
    public final ReplaceResult replaceItems(List<? extends Aweme> newItemList, int i, int i2, InterfaceC999670c0o interfaceC999670c0o) {
        FamiliarFeedModel familiarFeedModel;
        Intrinsics.checkNotNullParameter(newItemList, "newItemList");
        T t2 = this.r;
        if (t2 == 0 || (familiarFeedModel = (FamiliarFeedModel) t2.getModel()) == null) {
            return null;
        }
        return familiarFeedModel.replaceItems(newItemList, i, i2, interfaceC999670c0o);
    }
}
