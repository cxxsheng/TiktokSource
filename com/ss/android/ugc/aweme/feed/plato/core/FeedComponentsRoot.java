package com.ss.android.ugc.aweme.feed.plato.core;

import X.AnonymousClass1454;
import X.C096T;
import X.C096U;
import X.C096W;
import X.C1653670t1e;
import X.C1680020ti9;
import X.C1690660tzJ;
import X.C1692490u2G;
import X.C1692800u2l;
import X.C1693090u3E;
import X.C1694520u5X;
import X.C1697760uAl;
import X.C1780460wK9;
import X.C2032007qt;
import X.C21629519e6;
import X.C788130Up6;
import X.C817540VvR;
import X.InterfaceC1659530tB6;
import X.InterfaceC2195308c8;
import Y.AComparatorS55S0000000_1;
import android.app.Activity;
import android.content.res.Configuration;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashAdServices;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.familiar.service.FamiliarTabService;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.BulletHolderManager;
import com.ss.android.ugc.aweme.feed.cleanmode.CleanModeCommand;
import com.ss.android.ugc.aweme.feed.cleanmode.CleanModeExecutor;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.ab.FeedComponentBootFinishTimeoutExp;
import com.ss.android.ugc.aweme.feed.plato.ab.FeedComponentIgnoreSortOpt;
import com.ss.android.ugc.aweme.feed.plato.ab.FeedComponentPerfOptAB;
import com.ss.android.ugc.aweme.feed.plato.ab.FeedComponentSortCompatOpt;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory;
import com.ss.android.ugc.aweme.feed.plato.business.mlvideo.playermode.FeedVideoPlayerCtrlModeManager;
import com.ss.android.ugc.aweme.feed.plato.business.mlvideo.playermode.FeedVideoPlayerCtrlSettingsConfig;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.feed.plato.core.ComponentCreateType;
import com.ss.android.ugc.aweme.feed.plato.core.FeedComponentsRoot;
import com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent;
import com.ss.android.ugc.aweme.feed.play.QPlayVM;
import com.ss.android.ugc.aweme.feed.settings.SplashAdClickEventSettings;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.lego.LegoExecutor;
import com.ss.android.ugc.aweme.o.common.logger.DPlayerLogger;
import com.ss.android.ugc.aweme.playlet.experiment.SeriesInnerFirstFrameOptimizeExperiment;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS517S0200000_44;
import kotlin.jvm.internal.ALambdaS529S0200000_4;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class FeedComponentsRoot extends FeedComponentGroup {
    public final boolean l;

    /* renamed from: m, reason: collision with root package name */
    public final LinkedHashMap<String, Object[]> f10001m;
    public final Lazy n;
    public boolean o;
    public Function1<? super IBaseListFragmentComponentFactory, Boolean> p;
    public final Lazy q;
    public final Lazy r;
    public final List<String> s;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "FeedComponentsRoot";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.FeedComponentGroup, com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroy() {
        super.onDestroy();
        Lazy lazy = FeedComponentPerfOptAB.LIZ;
        if (FeedComponentPerfOptAB.LIZ(getEventType())) {
            ThreadUtils.LIZ((C096T) this.r.getValue());
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.FeedComponentGroup, com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onContentPrepared() {
        C1680020ti9 c1680020ti9;
        super.onContentPrepared();
        QPlayVM qPlayVM = (QPlayVM) this.n.getValue();
        if (qPlayVM != null && (c1680020ti9 = qPlayVM.c) != null) {
            c1680020ti9.removeObserver((C096U) this.q.getValue());
        }
        LegoExecutor.INSTANCE.workExecutor(false).submit(new Runnable() { // from class: X.07hE
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                AbsFeedComponent absFeedComponent;
                final FeedComponentsRoot feedComponentsRoot = this.a;
                feedComponentsRoot.getClass();
                ServiceManager.get();
                Set<? extends IBaseListFragmentComponentFactory> setCom_ss_android_ugc_aweme_feed_plato_business_contentconsumption_IBaseListFragmentComponentFactory = MonsterSingleTon.com_ss_android_ugc_aweme_feed_plato_business_contentconsumption_IBaseListFragmentComponentFactory(true);
                Intrinsics.checkNotNull(setCom_ss_android_ugc_aweme_feed_plato_business_contentconsumption_IBaseListFragmentComponentFactory);
                Collection<IBaseListFragmentComponentFactory> collectionLJLIL = feedComponentsRoot.LJLIL(setCom_ss_android_ugc_aweme_feed_plato_business_contentconsumption_IBaseListFragmentComponentFactory);
                C087W c087w = new C087W();
                ArrayList arrayList = new ArrayList();
                for (Object obj : collectionLJLIL) {
                    IBaseListFragmentComponentFactory iBaseListFragmentComponentFactory = (IBaseListFragmentComponentFactory) obj;
                    Lazy lazy = FeedComponentPerfOptAB.LIZ;
                    if (FeedComponentPerfOptAB.LIZIZ(feedComponentsRoot.getEventType(), iBaseListFragmentComponentFactory) && iBaseListFragmentComponentFactory.createType() == ComponentCreateType.BOOT_FINISH && iBaseListFragmentComponentFactory.LIZ(feedComponentsRoot.a.getFeedParamP())) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList2.add(((IBaseListFragmentComponentFactory) it.next()).LIZIZ(feedComponentsRoot.a));
                }
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    final IFeedComponent iFeedComponent = (IFeedComponent) it2.next();
                    feedComponentsRoot.LJJZ(iFeedComponent);
                    if ((iFeedComponent instanceof AbsFeedComponent) && (absFeedComponent = (AbsFeedComponent) iFeedComponent) != null) {
                        absFeedComponent.setCreateType(ComponentCreateType.BOOT_FINISH);
                    }
                    Intrinsics.checkNotNullExpressionValue(iFeedComponent.getClass().getSimpleName(), "getSimpleName(...)");
                    ((LinkedList) c087w.LIZ).offer(new Runnable() { // from class: com.ss.android.ugc.aweme.feed.plato.core.FeedComponentsRoot$registerBootFinishComponent$3$1
                        public CallbackRunnable _d_p;

                        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
                        @Override // java.lang.Runnable
                        public final void run() {
                            Object objCreateFailure;
                            FeedComponentsRoot feedComponentsRoot2 = feedComponentsRoot;
                            LinkedHashMap<String, Object[]> lifecycles = feedComponentsRoot2.f10001m;
                            IFeedComponent component = iFeedComponent;
                            ALambdaS517S0200000_44 aLambdaS517S0200000_44 = new ALambdaS517S0200000_44(feedComponentsRoot2, component, 26);
                            Intrinsics.checkNotNullParameter(lifecycles, "lifecycles");
                            Intrinsics.checkNotNullParameter(component, "component");
                            for (Map.Entry<String, Object[]> entry : lifecycles.entrySet()) {
                                try {
                                    String key = entry.getKey();
                                    Object[] value = entry.getValue();
                                    switch (key.hashCode()) {
                                        case -2026803701:
                                            if (key.equals("onHiddenChanged")) {
                                                Boolean bool = (Boolean) value[0];
                                                if (bool == null) {
                                                    C1780460wK9.LIZ(entry, component);
                                                    break;
                                                } else {
                                                    component.LJ(bool.booleanValue());
                                                    break;
                                                }
                                            }
                                            break;
                                        case -1765049968:
                                            if (key.equals("handleRefreshResult")) {
                                                List<? extends Aweme> list = (List) value[0];
                                                Boolean bool2 = (Boolean) value[1];
                                                if (list != null && bool2 != null) {
                                                    component.LJJJLZIJ(list, bool2.booleanValue());
                                                    break;
                                                } else {
                                                    C1780460wK9.LIZ(entry, component);
                                                    break;
                                                }
                                            }
                                            break;
                                        case -1731490556:
                                            if (key.equals("invokeViewHolderSelected")) {
                                                IFeedViewHolder iFeedViewHolder = (IFeedViewHolder) value[0];
                                                Integer num = (Integer) value[1];
                                                if (iFeedViewHolder != null && num != null) {
                                                    component.Hq(iFeedViewHolder, num.intValue());
                                                    break;
                                                } else {
                                                    C1780460wK9.LIZ(entry, component);
                                                    break;
                                                }
                                            }
                                            break;
                                        case -1723941981:
                                            if (key.equals("handleLoadMore")) {
                                                List<? extends Aweme> list2 = (List) value[0];
                                                Boolean bool3 = (Boolean) value[1];
                                                if (list2 != null && bool3 != null) {
                                                    component.LJJLIIIJJI(list2, bool3.booleanValue());
                                                    break;
                                                } else {
                                                    C1780460wK9.LIZ(entry, component);
                                                    break;
                                                }
                                            }
                                            break;
                                        case -1667145603:
                                            if (key.equals("invokeViewHolderUnSelected")) {
                                                component.ce((IFeedViewHolder) value[0]);
                                                break;
                                            }
                                            break;
                                        case -1548975101:
                                            if (key.equals("afterSaveInstanceState")) {
                                                component.afterSaveInstanceState((Bundle) value[0]);
                                                break;
                                            }
                                            break;
                                        case -1503245728:
                                            if (key.equals("onDestroyView")) {
                                                component.onDestroyView();
                                                break;
                                            }
                                            break;
                                        case -1491459488:
                                            if (key.equals("onSaveInstanceState")) {
                                                component.onSaveInstanceState((Bundle) value[0]);
                                                break;
                                            }
                                            break;
                                        case -1401315045:
                                            if (key.equals("onDestroy")) {
                                                component.onDestroy();
                                                break;
                                            }
                                            break;
                                        case -1392331422:
                                            if (key.equals("handlePauseP")) {
                                                C1690660tzJ c1690660tzJ = (C1690660tzJ) value[0];
                                                if (c1690660tzJ == null) {
                                                    C1780460wK9.LIZ(entry, component);
                                                    break;
                                                } else {
                                                    component.handlePauseP(c1690660tzJ);
                                                    break;
                                                }
                                            }
                                            break;
                                        case -1340212393:
                                            if (key.equals("onPause")) {
                                                component.onPause();
                                                break;
                                            }
                                            break;
                                        case -1336895037:
                                            if (key.equals("onStart")) {
                                                component.onStart();
                                                break;
                                            }
                                            break;
                                        case -1305818768:
                                            if (key.equals("showLoadMoreError")) {
                                                Exception exc = (Exception) value[0];
                                                if (exc == null) {
                                                    C1780460wK9.LIZ(entry, component);
                                                    break;
                                                } else {
                                                    component.showLoadMoreError(exc);
                                                    break;
                                                }
                                            }
                                            break;
                                        case -1012956543:
                                            if (key.equals("onStop")) {
                                                component.onStop();
                                                break;
                                            }
                                            break;
                                        case -961324231:
                                            if (key.equals("onRefreshResult")) {
                                                List<? extends Aweme> list3 = (List) value[0];
                                                if (list3 == null) {
                                                    C1780460wK9.LIZ(entry, component);
                                                    break;
                                                } else {
                                                    component.onRefreshResult(list3);
                                                    break;
                                                }
                                            }
                                            break;
                                        case -886488578:
                                            if (key.equals("onPageScrollStateChanged")) {
                                                Integer num2 = (Integer) value[0];
                                                if (num2 == null) {
                                                    C1780460wK9.LIZ(entry, component);
                                                    break;
                                                } else {
                                                    component.onPageScrollStateChanged(num2.intValue());
                                                    break;
                                                }
                                            }
                                            break;
                                        case -573088891:
                                            if (key.equals("onAdaptationFinish")) {
                                                component.VL();
                                                break;
                                            }
                                            break;
                                        case -283577353:
                                            if (key.equals("onContentPrepared")) {
                                                component.onContentPrepared();
                                                break;
                                            }
                                            break;
                                        case -233781414:
                                            if (key.equals("onPageScrolled")) {
                                                Integer num3 = (Integer) value[0];
                                                Float f = (Float) value[1];
                                                Integer num4 = (Integer) value[2];
                                                if (num3 != null && f != null && num4 != null) {
                                                    component.onPageScrolled(num3.intValue(), f.floatValue(), num4.intValue());
                                                    break;
                                                } else {
                                                    C1780460wK9.LIZ(entry, component);
                                                    break;
                                                }
                                            }
                                            break;
                                        case 126661882:
                                            if (key.equals("onActivityCreated")) {
                                                component.onActivityCreated((Bundle) value[0]);
                                                break;
                                            }
                                            break;
                                        case 248544387:
                                            if (key.equals("onViewStateRestored")) {
                                                component.onViewStateRestored((Bundle) value[0]);
                                                break;
                                            }
                                            break;
                                        case 414896384:
                                            if (key.equals("onCreateView")) {
                                                component.onCreateView((LayoutInflater) value[0], (ViewGroup) value[1], (Bundle) value[2]);
                                                break;
                                            }
                                            break;
                                        case 489001212:
                                            key.equals("checkCanPlay");
                                            break;
                                        case 713332003:
                                            if (key.equals("onCurrentPageDataChange")) {
                                                component.LJIIIZ();
                                                break;
                                            }
                                            break;
                                        case 991151364:
                                            if (key.equals("onAttach")) {
                                                component.onAttach((Activity) value[0], (Fragment) value[1]);
                                                break;
                                            }
                                            break;
                                        case 1046116283:
                                            if (key.equals("onCreate")) {
                                                component.onCreate((Bundle) value[0]);
                                                break;
                                            }
                                            break;
                                        case 1063186002:
                                            if (key.equals("onDetach")) {
                                                component.onDetach();
                                                break;
                                            }
                                            break;
                                        case 1334737315:
                                            if (key.equals("onLoadError")) {
                                                component.onLoadError((Throwable) value[0]);
                                                break;
                                            }
                                            break;
                                        case 1356972381:
                                            if (key.equals("onConfigurationChanged")) {
                                                component.onConfigurationChanged((Configuration) value[0]);
                                                break;
                                            }
                                            break;
                                        case 1359955401:
                                            if (key.equals("onPageSelected")) {
                                                Integer num5 = (Integer) value[0];
                                                if (num5 == null) {
                                                    C1780460wK9.LIZ(entry, component);
                                                    break;
                                                } else {
                                                    component.onPageSelected(num5.intValue());
                                                    break;
                                                }
                                            }
                                            break;
                                        case 1463983852:
                                            if (key.equals("onResume")) {
                                                component.onResume();
                                                break;
                                            }
                                            break;
                                        case 1498091812:
                                            if (key.equals("onViewCreated")) {
                                                component.onViewCreated((View) value[0], (Bundle) value[1]);
                                                break;
                                            }
                                            break;
                                        case 1630086074:
                                            if (key.equals("onPageStartToSettle")) {
                                                Integer num6 = (Integer) value[0];
                                                if (num6 == null) {
                                                    C1780460wK9.LIZ(entry, component);
                                                    break;
                                                } else {
                                                    component.LJLILLLLZI(num6.intValue());
                                                    break;
                                                }
                                            }
                                            break;
                                        case 1675143803:
                                            if (key.equals("handleResumeP")) {
                                                C1690660tzJ c1690660tzJ2 = (C1690660tzJ) value[0];
                                                if (c1690660tzJ2 == null) {
                                                    C1780460wK9.LIZ(entry, component);
                                                    break;
                                                } else {
                                                    component.handleResumeP(c1690660tzJ2);
                                                    break;
                                                }
                                            }
                                            break;
                                    }
                                    component.getClass();
                                    entry.getKey();
                                    objCreateFailure = 0;
                                    Result.m1866constructorimpl(objCreateFailure);
                                } catch (Throwable th) {
                                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.ut.fee48", "dispatchLifecycleMethod$common_feed_release", "java/lang/Throwable", ProfileManager.VERSION);
                                    objCreateFailure = ResultKt.createFailure(th);
                                    Result.m1866constructorimpl(objCreateFailure);
                                }
                                if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
                                    C1780460wK9.LIZ(entry, component);
                                }
                                aLambdaS517S0200000_44.invoke(entry);
                            }
                        }
                    });
                }
                C087X action = c087w.LIZIZ;
                Intrinsics.checkNotNullParameter(action, "action");
                ThreadUtils.runOnUiThread(action);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.FeedComponentGroup, com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent
    public final void handleSingleClick() {
        String eventType;
        FragmentActivity fragmentActivity;
        VideoItemParams videoItemParams;
        Aweme currentAweme = getCurrentAweme();
        if (currentAweme != null) {
            Iterator<IFeedComponent> it = LJL("disableSingleClickOnce", new Object[0]).iterator();
            while (it.hasNext()) {
                if (it.next().rq(currentAweme)) {
                    return;
                }
            }
        }
        DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
        DPlayerLogger.LJIIIZ("FeedComponentsRoot", "handleSingleClick", "try resume play or try pause play for tap", "", getEventType(), null);
        if (this.a.feedViewPagerContext().LIZ()) {
            Aweme currentItem = this.a.feedDataContext().getCurrentItem();
            if (currentItem != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("tap aweme.desc = ");
                sb.append(currentItem.getDesc());
                DPlayerLogger.LJIIIZ("FeedComponentsRoot", "handleSingleClick", StringBuilderCache.release(sb), currentItem.getAid(), getEventType(), null);
                if (SplashAdClickEventSettings.LIZ()) {
                    SplashAdServices.LIZ().LIZIZ();
                }
                if (C21629519e6.LJJIJ(currentItem)) {
                    DPlayerLogger.LJIIIZ("FeedComponentsRoot", "handleSingleClick", "tap for image aweme!", currentItem.getAid(), getEventType(), null);
                    this.a.handleCleanModeForImageP();
                } else if (BulletHolderManager.LJIIIZ(currentItem, getEventType())) {
                    DPlayerLogger.LJIIIZ("FeedComponentsRoot", "handleSingleClick", "tap for bullet holder aweme!", currentItem.getAid(), getEventType(), null);
                } else if (currentItem.isHotSpotRankCard()) {
                    DPlayerLogger.LJIIIZ("FeedComponentsRoot", "handleSingleClick", "tap for hotspot rank aweme!", currentItem.getAid(), getEventType(), null);
                } else if (currentItem.getAwemeType() == 106) {
                    DPlayerLogger.LJIIIZ("FeedComponentsRoot", "handleSingleClick", "tap for hotspot discuss aweme!", currentItem.getAid(), getEventType(), null);
                } else if (C2032007qt.LIZ(currentItem)) {
                    DPlayerLogger.LJIIIZ("FeedComponentsRoot", "handleSingleClick", "tap for playable aweme!", currentItem.getAid(), getEventType(), null);
                } else if (C1653670t1e.LIZ(currentItem)) {
                    DPlayerLogger.LJIIIZ("FeedComponentsRoot", "handleSingleClick", "tap for interactive video aweme!", currentItem.getAid(), getEventType(), null);
                } else if (!C1697760uAl.LIZIZ.LJIIJJI(currentItem, Integer.valueOf(this.a.feedPlayerContext().currentPosition(currentItem))) && !C1694520u5X.LIZIZ.LJII(currentItem, Integer.valueOf(this.a.feedPlayerContext().currentPosition(currentItem))) && !C1692490u2G.LIZIZ.LJIIJ(currentItem, Integer.valueOf(this.a.feedPlayerContext().currentPosition(currentItem)))) {
                    if (C1693090u3E.LJIIJ(currentItem) && C1692800u2l.LIZJ(currentItem)) {
                        DPlayerLogger.LJIIIZ("FeedComponentsRoot", "handleSingleClick", "tap for device over video aweme!", currentItem.getAid(), getEventType(), null);
                    } else {
                        DPlayerLogger.LJIIIZ("FeedComponentsRoot", "handleSingleClick", "tap for video aweme!", currentItem.getAid(), getEventType(), null);
                        if (!TextUtils.isEmpty(currentItem.getAid())) {
                            super.handleSingleClick();
                            InterfaceC1659530tB6 feedContext = this.a;
                            Lazy lazy = FeedVideoPlayerCtrlModeManager.LIZ;
                            Intrinsics.checkNotNullParameter(feedContext, "feedContext");
                            FeedParam feedParamP = feedContext.getFeedParamP();
                            Aweme currentItem2 = feedContext.feedDataContext().getCurrentItem();
                            if (currentItem2 != null && (eventType = feedParamP.getEventType()) != null && eventType.length() != 0 && FeedVideoPlayerCtrlModeManager.LIZ() && FeedVideoPlayerCtrlSettingsConfig.LIZ() && ((Keva) FeedVideoPlayerCtrlModeManager.LIZ.getValue()).getBoolean("key_has_switched_settings", false)) {
                                if (FeedPinchService.INSTANCE.isPinchStableView(feedContext.getActivityP(), feedContext.getFeedParamP().getEventType())) {
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("event = ");
                                    sb2.append(eventType);
                                    sb2.append(", awemeType = ");
                                    sb2.append(currentItem2.getAwemeType());
                                    sb2.append(", in pinch.");
                                    String msg = StringBuilderCache.release(sb2);
                                    Intrinsics.checkNotNullParameter(msg, "msg");
                                } else if (FeedVideoPlayerCtrlModeManager.LJ(currentItem2, eventType)) {
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append("event = ");
                                    sb3.append(eventType);
                                    sb3.append(", awemeType = ");
                                    sb3.append(currentItem2.getAwemeType());
                                    sb3.append(", in black list, return.");
                                    String msg2 = StringBuilderCache.release(sb3);
                                    Intrinsics.checkNotNullParameter(msg2, "msg");
                                } else {
                                    Fragment fragmentP = this.a.getFragmentP();
                                    if (fragmentP != null) {
                                        Activity activityP = this.a.getActivityP();
                                        String str = null;
                                        if ((activityP instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) activityP) != null) {
                                            boolean zIsPinchingOrStableView = FeedPinchService.INSTANCE.getPinchService().isPinchingOrStableView(fragmentActivity, this.a.getFeedParamP().getEventType());
                                            List<String> list = this.s;
                                            CleanModeCommand lastCommand = CleanModeExecutor.INSTANCE.getLastCommand(fragmentP, this.a.getFeedParamP().getEventType());
                                            if (lastCommand != null) {
                                                str = lastCommand.LIZIZ;
                                            }
                                            boolean zContains = CollectionsKt___CollectionsKt.contains(list, str);
                                            if (!zIsPinchingOrStableView && !zContains) {
                                                C788130Up6.LIZ.getClass();
                                                C096W c096w = (C096W) C788130Up6.LJFF(C096W.class, fragmentP);
                                                if (c096w != null && c096w.isAnimating()) {
                                                    CrashlyticsWrapper.log(3, "BaseListFragmentPanel", "ability?.isAnimating() == true");
                                                } else {
                                                    IFeedViewHolder currentViewHolderP = this.a.getCurrentViewHolderP();
                                                    if (currentViewHolderP != null && (videoItemParams = currentViewHolderP.getVideoItemParams()) != null) {
                                                        videoItemParams.canDragSeekBarBeforeEnterCleanMode = -1;
                                                    }
                                                    FeedVideoPlayerCtrlModeManager.LIZIZ(FeedVideoPlayerCtrlModeManager.ExitPlayerCtrlModeType.FROM_USER, this.a);
                                                }
                                            } else {
                                                LJLJI(currentItem);
                                            }
                                        }
                                    }
                                }
                                LJLJI(currentItem);
                            } else {
                                LJLJI(currentItem);
                            }
                        } else {
                            String string = currentItem.toString();
                            if (string == null) {
                                string = "null aweme";
                            }
                            CrashlyticsWrapper.log(3, "Aweme", string);
                            CrashlyticsWrapper.catchException(new IllegalStateException("aid is empty,maybe is bug,please contact liuyiming.777"));
                        }
                    }
                } else {
                    DPlayerLogger.LJIIIZ("FeedComponentsRoot", "handleSingleClick", "tap for payment preview video aweme!", currentItem.getAid(), getEventType(), null);
                }
                InterfaceC2195308c8 currentFeedUGViewP = this.a.getCurrentFeedUGViewP();
                if (currentFeedUGViewP != null) {
                    currentFeedUGViewP.tryDismissInteractStickerPop();
                    return;
                }
                return;
            }
            return;
        }
        CrashlyticsWrapper.catchException(new IllegalStateException("adapter or viewpager is null,maybe is bug,please contact liuyiming.777"));
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.FeedComponentGroup, com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void handlePauseP(C1690660tzJ params) {
        Intrinsics.checkNotNullParameter(params, "params");
        super.handlePauseP(params);
        IFeedViewHolder currentViewHolder = getCurrentViewHolder();
        if (currentViewHolder != null) {
            currentViewHolder.handlePauseP(params);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.FeedComponentGroup, com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void handleResumeP(C1690660tzJ params) {
        Intrinsics.checkNotNullParameter(params, "params");
        super.handleResumeP(params);
        IFeedViewHolder currentViewHolder = getCurrentViewHolder();
        if (currentViewHolder != null) {
            currentViewHolder.handleResumeP(params);
        }
    }

    public final void LJLJI(Aweme aweme) {
        FragmentActivity fragmentActivity;
        DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
        DPlayerLogger.LJIIIZ("FeedComponentsRoot", "handlePauseOrPlay", "fromUser: true", aweme.getAid(), getEventType(), null);
        MobClickHelper.onEvent(getContext(), "click", UGCMonitor.TYPE_VIDEO, aweme.getAid(), 0L);
        this.a.feedPlayerContext().LJIILL(aweme, true);
        AnonymousClass1454 anonymousClass1454 = AnonymousClass1454.LIZIZ;
        Activity activityP = this.a.getActivityP();
        if (activityP instanceof FragmentActivity) {
            fragmentActivity = (FragmentActivity) activityP;
        } else {
            fragmentActivity = null;
        }
        anonymousClass1454.LJIJJ(fragmentActivity, aweme, getEventType());
    }

    public final Collection<IBaseListFragmentComponentFactory> LJLIL(Set<? extends IBaseListFragmentComponentFactory> factories) {
        if (((Boolean) FeedComponentSortCompatOpt.LIZ.getValue()).booleanValue()) {
            FeedParam feedParam = this.a.getFeedParamP();
            Intrinsics.checkNotNullParameter(feedParam, "feedParam");
            Intrinsics.checkNotNullParameter(factories, "factories");
            if (Intrinsics.areEqual(feedParam.getEventType(), "homepage_familiar") && feedParam.getPageType() == 22) {
                System.currentTimeMillis();
                ArrayList arrayList = new ArrayList(factories.size());
                List<String> sortedFamiliarFeedComponentIds = FamiliarTabService.INSTANCE.getSortedFamiliarFeedComponentIds();
                if (sortedFamiliarFeedComponentIds.size() == 2) {
                    IBaseListFragmentComponentFactory iBaseListFragmentComponentFactory = null;
                    IBaseListFragmentComponentFactory iBaseListFragmentComponentFactory2 = null;
                    for (IBaseListFragmentComponentFactory iBaseListFragmentComponentFactory3 : factories) {
                        if (iBaseListFragmentComponentFactory == null && Intrinsics.areEqual(iBaseListFragmentComponentFactory3.getId(), sortedFamiliarFeedComponentIds.get(0))) {
                            if (iBaseListFragmentComponentFactory2 != null) {
                                arrayList.add(iBaseListFragmentComponentFactory3);
                                arrayList.add(iBaseListFragmentComponentFactory2);
                            }
                            iBaseListFragmentComponentFactory = iBaseListFragmentComponentFactory3;
                        } else if (iBaseListFragmentComponentFactory2 == null && Intrinsics.areEqual(iBaseListFragmentComponentFactory3.getId(), sortedFamiliarFeedComponentIds.get(1))) {
                            if (iBaseListFragmentComponentFactory != null) {
                                arrayList.add(iBaseListFragmentComponentFactory);
                                arrayList.add(iBaseListFragmentComponentFactory3);
                            }
                            iBaseListFragmentComponentFactory2 = iBaseListFragmentComponentFactory3;
                        } else {
                            arrayList.add(iBaseListFragmentComponentFactory3);
                        }
                    }
                    return arrayList;
                }
                return factories;
            }
            return factories;
        }
        Lazy lazy = FeedComponentIgnoreSortOpt.LIZ;
        if (Intrinsics.areEqual(getEventType(), "homepage_hot") && ((Boolean) FeedComponentIgnoreSortOpt.LIZ.getValue()).booleanValue()) {
            return factories;
        }
        C817540VvR c817540VvR = SeriesInnerFirstFrameOptimizeExperiment.LIZ;
        String eventType = getEventType();
        if (SeriesInnerFirstFrameOptimizeExperiment.LIZ().LJIIIZ() && Intrinsics.areEqual(eventType, "playlet")) {
            return factories;
        }
        return CollectionsKt___CollectionsKt.sortedWith(factories, new AComparatorS55S0000000_1(22));
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.FeedComponentGroup, com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent
    public final boolean checkCanPlay(Aweme aweme, int i) {
        return super.checkCanPlay(aweme, i);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.FeedComponentGroup
    public final List<IFeedComponent> LJL(String methodName, Object... args) {
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        Intrinsics.checkNotNullParameter(args, "args");
        Lazy lazy = FeedComponentPerfOptAB.LIZ;
        if (FeedComponentPerfOptAB.LIZ(getEventType())) {
            this.f10001m.put(methodName, args);
        }
        return super.LJL(methodName, Arrays.copyOf(args, args.length));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedComponentsRoot(InterfaceC1659530tB6 feedContext, boolean z) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.l = z;
        this.f10001m = new LinkedHashMap<>();
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 266));
        this.q = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 267));
        this.r = LazyKt__LazyJVMKt.lazy(new ALambdaS529S0200000_4(this, feedContext, 55));
        this.s = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"widget_uni_clean_mode", "familiar_pinch"});
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.FeedComponentGroup, com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        C1680020ti9 c1680020ti9;
        Fragment fragment;
        super.onViewCreated(view, bundle);
        Lazy lazy = FeedComponentPerfOptAB.LIZ;
        if (FeedComponentPerfOptAB.LIZ(getEventType())) {
            if (!Intrinsics.areEqual(getEventType(), "homepage_hot") && this.a.feedPlayerContext().LJIIJJI().getPlayState().isPlaying()) {
                ((C096U) this.q.getValue()).onChanged(null);
                return;
            }
            ThreadUtils.LIZJ(((Number) FeedComponentBootFinishTimeoutExp.LIZ.getValue()).longValue(), (C096T) this.r.getValue());
            QPlayVM qPlayVM = (QPlayVM) this.n.getValue();
            if (qPlayVM == null || (c1680020ti9 = qPlayVM.c) == null || (fragment = getFragment()) == null) {
                return;
            }
            c1680020ti9.observe(fragment, (C096U) this.q.getValue());
        }
    }
}
