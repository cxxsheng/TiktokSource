package com.ss.android.ugc.aweme.hotspot.xtab.common;

import O.O;
import X.C1008830cFa;
import X.C1009220cGD;
import X.C1009230cGE;
import X.C1231970i3U;
import X.C1680020ti9;
import X.C1690690tzM;
import X.C1B1T;
import X.C1B1Y;
import X.C1ER5;
import X.C2202291B1c;
import X.C552720LfH;
import X.InterfaceC1009080cFz;
import X.InterfaceC1009290cGK;
import X.InterfaceC1009300cGL;
import X.InterfaceC1659530tB6;
import X.InterfaceC202373140i;
import X.InterfaceC547840LTv;
import X.InterfaceC933910aIk;
import Y.AObjectS95S0200000_44;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.adapter.AbstractFeedAdapter;
import com.ss.android.ugc.aweme.feed.controller.FeedPlayerWrapperV3;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel;
import com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FeedDataPresenterProvider;
import com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FeedErrorOrEmptyViewProvider;
import com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FeedMobDataContributor;
import com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullFeedExtensionsFactory;
import com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullFeedExtensionsFactory$getErrorOrEmptyViewProvider$1;
import com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.SkyViewProvider;
import com.ss.android.ugc.aweme.feed.play.QPlayVM;
import com.ss.android.ugc.aweme.homepage.land.router.HomePageRouteServiceImpl;
import com.ss.android.ugc.aweme.homepage.land.router.IHomePageRouteService;
import com.ss.android.ugc.aweme.hotspot.ab.HotSpotChannelBackgroundAB;
import com.ss.android.ugc.aweme.hotspot.ab.HotSpotChannelCacheAB;
import com.ss.android.ugc.aweme.hotspot.ab.HotSpotChannelFeedABOpt;
import com.ss.android.ugc.aweme.hotspot.ab.HotSpotChannelPlayerAB;
import com.ss.android.ugc.aweme.hotspot.ab.HotSpotChannelPushAB;
import com.ss.android.ugc.aweme.hotspot.ab.HotSpotChannelSkyLightFirstShowAB;
import com.ss.android.ugc.aweme.hotspot.ab.HotSpotFirstSkyLightShow;
import com.ss.android.ugc.aweme.hotspot.ab.HotSpotSkyLightEnterShow;
import com.ss.android.ugc.aweme.hotspot.ab.HotspotMemoryLeakFixAb;
import com.ss.android.ugc.aweme.hotspot.ab.channel.HotSpotChannelPushOptAB;
import com.ss.android.ugc.aweme.hotspot.utils.HotSpotChannelBackgroundUtil;
import com.ss.android.ugc.aweme.hotspot.xtab.common.FoldSkyLightOnceStatus;
import com.ss.android.ugc.aweme.hotspot.xtab.data.HotSpotChannelDataPreload;
import com.ss.android.ugc.aweme.hotspot.xtab.skylight.ISkyLightController;
import com.ss.android.ugc.aweme.hotspot.xtab.skylight.SkyLightStateController;
import com.ss.android.ugc.aweme.hotspot.xtab.view.HotSpotXTabSkyLightView;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes42.dex */
public final class HotSpotXTabExtensionsFactory implements FullFeedExtensionsFactory {
    public static final /* synthetic */ int k = 0;
    public boolean a;
    public String b;
    public final IHomePageRouteService c;
    public boolean d;
    public C1009220cGD e;
    public boolean f;
    public boolean g;
    public int h;
    public boolean i;
    public final MutableLiveData<String> j;

    @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullFeedExtensionsFactory
    public final InterfaceC1009290cGK LJIJJ() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullFeedExtensionsFactory
    public final void LJIJJLI(C1009230cGE c1009230cGE) {
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullFeedExtensionsFactory
    public final InterfaceC1009300cGL LJJ() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.extension.IFeedExt
    public final String getId() {
        return "homepage_trending";
    }

    static {
        new Object() { // from class: X.14DR
        };
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullFeedExtensionsFactory
    public final FeedErrorOrEmptyViewProvider LJIIJ() {
        return new FullFeedExtensionsFactory$getErrorOrEmptyViewProvider$1();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullFeedExtensionsFactory
    public final SkyViewProvider LJIJ() {
        return new SkyViewProvider() { // from class: com.ss.android.ugc.aweme.hotspot.xtab.common.HotSpotXTabExtensionsFactory$getSkyViewProvider$1
            @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.SkyViewProvider, X.InterfaceC994480bsR
            public final String f1() {
                return "homepage_trending";
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.SkyViewProvider
            public final String fz() {
                return "hideSkylight";
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.SkyViewProvider
            public final void gF(View view) {
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.SkyViewProvider
            public final void jT() {
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.SkyViewProvider
            public final void qN() {
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.SkyViewProvider
            public final void vg(View view) {
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.SkyViewProvider
            public final void yo(View view, String str, String str2) {
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.SkyViewProvider
            public final boolean IQ() {
                return C1B1Y.LIZ();
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.SkyViewProvider
            public final String CR() {
                String string = AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f113a1a);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                return string;
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.SkyViewProvider
            public final boolean kJ() {
                if (!((Boolean) HotSpotSkyLightEnterShow.LIZIZ.getValue()).booleanValue() && !C1B1Y.LIZJ) {
                    return false;
                }
                return true;
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.SkyViewProvider
            public final void Ln(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.SkyViewProvider
            public final void WR(boolean z) {
                if (!z) {
                    C1B1Y.LIZJ = false;
                }
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.SkyViewProvider
            public final Drawable KQ(Context context) {
                ViewGroup.LayoutParams layoutParams;
                View view;
                View view2;
                Intrinsics.checkNotNullParameter(context, "context");
                C552720LfH c552720LfH = (C552720LfH) HotSpotChannelBackgroundAB.LIZJ.getValue();
                if (c552720LfH != null && c552720LfH.LIZ()) {
                    if (ScreenUtils.getScreenSize()[1] > 0) {
                        C1009220cGD c1009220cGD = this.a.e;
                        if (c1009220cGD != null && (view2 = c1009220cGD.x2) != null) {
                            layoutParams = view2.getLayoutParams();
                            if (layoutParams != null) {
                                HotspotBackgroundPrefetch.LIZ.getClass();
                                layoutParams.height = (int) HotspotBackgroundPrefetch.LIZJ;
                            }
                        } else {
                            layoutParams = null;
                        }
                        C1009220cGD c1009220cGD2 = this.a.e;
                        if (c1009220cGD2 != null && (view = c1009220cGD2.x2) != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
                        }
                    }
                    HotspotBackgroundPrefetch hotspotBackgroundPrefetch = HotspotBackgroundPrefetch.LIZ;
                    final HotSpotXTabExtensionsFactory hotSpotXTabExtensionsFactory = this.a;
                    InterfaceC547840LTv interfaceC547840LTv = new InterfaceC547840LTv() { // from class: X.1B1Q
                        @Override // X.InterfaceC547840LTv
                        public final void LIZ(Drawable drawable) {
                            View view3;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("onGetBackgroundDrawable ");
                            sb.append(drawable);
                            ALog.i("HotspotBackgroundPrefetch", StringBuilderCache.release(sb));
                            C1009220cGD c1009220cGD3 = hotSpotXTabExtensionsFactory.e;
                            if (c1009220cGD3 != null && (view3 = c1009220cGD3.x2) != null) {
                                view3.setBackground(drawable);
                            }
                        }
                    };
                    hotspotBackgroundPrefetch.getClass();
                    return HotspotBackgroundPrefetch.LIZ(interfaceC547840LTv);
                }
                HotspotBackgroundPrefetch.LIZ.getClass();
                HotSpotChannelBackgroundUtil.LIZ();
                return context.getResources().getDrawable(R.drawable.__res_0x7f0824da);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.SkyViewProvider
            public final void Gf(C1ER5 controller, View view) {
                Intrinsics.checkNotNullParameter(controller, "controller");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.SkyViewProvider
            public final void II(Context context, View view) {
                Intrinsics.checkNotNullParameter(context, "context");
            }

            /* JADX WARN: Type inference failed for: r1v4, types: [T, Y.AObjectS95S0200000_44, androidx.lifecycle.Observer] */
            @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.SkyViewProvider
            public final View ec(Context context, InterfaceC1659530tB6 iFeedContext) {
                InterfaceC202373140i adapter;
                BaseListFragmentPanel baseListFragmentPanel;
                final Fragment fragmentP;
                QPlayVM qPlayVM;
                BaseListFragmentPanel baseListFragmentPanel2;
                BaseListFragmentPanel baseListFragmentPanel3;
                QPlayVM qPlayVM2;
                C1680020ti9 c1680020ti9;
                AbstractFeedAdapter abstractFeedAdapter;
                BaseListFragmentPanel baseListFragmentPanel4;
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(iFeedContext, "iFeedContext");
                HotSpotXTabExtensionsFactory hotSpotXTabExtensionsFactory = this.a;
                hotSpotXTabExtensionsFactory.a = true;
                boolean z = iFeedContext instanceof C1231970i3U;
                C1009220cGD c1009220cGD = null;
                if (z && (baseListFragmentPanel4 = (BaseListFragmentPanel) iFeedContext) != null) {
                    adapter = baseListFragmentPanel4.getAdapter();
                } else {
                    adapter = null;
                }
                if ((adapter instanceof AbstractFeedAdapter) && (abstractFeedAdapter = (AbstractFeedAdapter) adapter) != null) {
                    abstractFeedAdapter.LJJLIIIJLJLI(0);
                }
                C2202291B1c.LIZJ(HotSpotChannelLaunchState.FRAGMENT_CREATE);
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                if (z && (baseListFragmentPanel = (BaseListFragmentPanel) iFeedContext) != null && (fragmentP = baseListFragmentPanel.getFragmentP()) != null) {
                    ?? aObjectS95S0200000_44 = new AObjectS95S0200000_44(objectRef, iFeedContext, 14);
                    objectRef.element = aObjectS95S0200000_44;
                    if (z && (baseListFragmentPanel3 = (BaseListFragmentPanel) iFeedContext) != null && (qPlayVM2 = baseListFragmentPanel3.getQPlayVM()) != null && (c1680020ti9 = qPlayVM2.c) != null) {
                        c1680020ti9.observe(fragmentP, aObjectS95S0200000_44);
                    }
                    BtmSDK.INSTANCE.registerPageInstance(fragmentP, "a1128.b293805", true);
                    if (HotSpotChannelPushAB.LIZ()) {
                        C1B1T c1b1t = C1B1T.LIZ;
                        if (z && (baseListFragmentPanel2 = (BaseListFragmentPanel) iFeedContext) != null) {
                            qPlayVM = baseListFragmentPanel2.getQPlayVM();
                        } else {
                            qPlayVM = null;
                        }
                        final IHomePageRouteService routeService = hotSpotXTabExtensionsFactory.c;
                        c1b1t.getClass();
                        Intrinsics.checkNotNullParameter(routeService, "routeService");
                        if (HotspotMemoryLeakFixAb.LIZ()) {
                            C1B1T.LJ = new WeakReference<>(qPlayVM);
                        } else {
                            C1B1T.LIZLLL = qPlayVM;
                        }
                        C1B1T.LJFF(fragmentP, routeService);
                        fragmentP.getLifecycle().addObserver(new LifecycleEventObserver() { // from class: X.1B1U
                            @Override // androidx.lifecycle.LifecycleEventObserver
                            public final void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
                                Intrinsics.checkNotNullParameter(source, "source");
                                Intrinsics.checkNotNullParameter(event, "event");
                                int i = C277300An7.LIZ[event.ordinal()];
                                if (i != 1) {
                                    if (i == 2) {
                                        C1B1T.LIZ.getClass();
                                        C1B1T.LJ();
                                        return;
                                    }
                                    return;
                                }
                                C1B1T c1b1t2 = C1B1T.LIZ;
                                Fragment fragment = fragmentP;
                                IHomePageRouteService iHomePageRouteService = routeService;
                                if (C1B1T.LJII) {
                                    c1b1t2.getClass();
                                    C1B1T.LJII = false;
                                } else {
                                    c1b1t2.getClass();
                                    C1B1T.LJFF(fragment, iHomePageRouteService);
                                }
                            }
                        });
                    }
                }
                HotSpotXTabExtensionsFactory hotSpotXTabExtensionsFactory2 = this.a;
                if (iFeedContext instanceof C1009220cGD) {
                    c1009220cGD = (C1009220cGD) iFeedContext;
                }
                hotSpotXTabExtensionsFactory2.e = c1009220cGD;
                hotSpotXTabExtensionsFactory2.j.setValue(HotSpotXTabExtensionsFactory.LJJIIJ(hotSpotXTabExtensionsFactory2.c.getRouteParams()));
                return new HotSpotXTabSkyLightView(context, iFeedContext, this.a.j);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.SkyViewProvider
            public final void Ot(View view, List<? extends Aweme> data) {
                String aid;
                boolean zEquals;
                ISkyLightController iSkyLightControllerLJ;
                Intrinsics.checkNotNullParameter(data, "data");
                if (HotSpotChannelPushAB.LIZ()) {
                    ALambdaS877S0100000_46 aLambdaS877S0100000_46 = new ALambdaS877S0100000_46(view, 818);
                    if (C1B1T.LIZJ() && HotSpotChannelPushOptAB.LIZ() && C1B1T.LJIIIZ) {
                        ArrayList arrayList = new ArrayList();
                        Iterator<T> it = data.iterator();
                        while (it.hasNext()) {
                            String aid2 = ((Aweme) it.next()).getAid();
                            if (aid2 != null) {
                                arrayList.add(aid2);
                            }
                        }
                        if (!arrayList.contains(C1B1T.LIZIZ())) {
                            aLambdaS877S0100000_46.invoke();
                            ArrayList arrayList2 = new ArrayList();
                            Iterator<T> it2 = data.iterator();
                            while (it2.hasNext()) {
                                String aid3 = ((Aweme) it2.next()).getAid();
                                if (aid3 != null) {
                                    arrayList2.add(aid3);
                                }
                            }
                            C1B1T.LIZLLL(501, O.C("aweme filter: ", CollectionsKt___CollectionsKt.joinToString$default(arrayList2, null, null, null, 0, null, null, 63, null)));
                        }
                    }
                    C1B1T.LJIIIIZZ = false;
                }
                HotSpotXTabExtensionsFactory hotSpotXTabExtensionsFactory = this.a;
                if (data.size() != 1) {
                    zEquals = false;
                } else {
                    Aweme aweme = (Aweme) CollectionsKt___CollectionsKt.firstOrNull((List) data);
                    if (aweme != null) {
                        aid = aweme.getAid();
                    } else {
                        aid = null;
                    }
                    zEquals = TextUtils.equals(aid, hotSpotXTabExtensionsFactory.b);
                }
                if (this.a.d && !C1B1Y.LIZ()) {
                    if (((Number) HotSpotChannelSkyLightFirstShowAB.LIZ.getValue()).intValue() == 1) {
                        if (!this.a.i && (iSkyLightControllerLJ = SkyLightStateController.LJ()) != null) {
                            iSkyLightControllerLJ.LIZLLL(false, true);
                        }
                    } else {
                        ISkyLightController iSkyLightControllerLJ2 = SkyLightStateController.LJ();
                        if (iSkyLightControllerLJ2 != null) {
                            iSkyLightControllerLJ2.LIZLLL(false, true);
                        }
                    }
                } else {
                    ISkyLightController iSkyLightControllerLJ3 = SkyLightStateController.LJ();
                    if (iSkyLightControllerLJ3 != null) {
                        iSkyLightControllerLJ3.LIZJ(false);
                    }
                    C1B1Y.LIZ = false;
                    if (C1B1Y.LIZIZ == FoldSkyLightOnceStatus.FOLD_SKY_LIGHT) {
                        C1B1Y.LIZIZ = FoldSkyLightOnceStatus.NOT_FOLD_SKY_LIGHT;
                    }
                }
                if (!HotSpotChannelCacheAB.LIZ() || !zEquals) {
                    this.a.i = false;
                }
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "HotSpotXTabExtensionsFactory$getSkyViewProvider$1_handleRefresh");
                transmitHandler.post(new Runnable() { // from class: X.1B1X
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        boolean z = C1B1Y.LIZ;
                        FoldSkyLightOnceStatus foldSkyLightOnce = FoldSkyLightOnceStatus.NOT_FOLD_SKY_LIGHT;
                        Intrinsics.checkNotNullParameter(foldSkyLightOnce, "foldSkyLightOnce");
                        C1B1Y.LIZIZ = foldSkyLightOnce;
                    }
                });
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.SkyViewProvider
            public final void CO(Context context, String str, View view) {
                Intrinsics.checkNotNullParameter(context, "context");
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullFeedExtensionsFactory
    public final FeedMobDataContributor LJIJI() {
        return new FeedMobDataContributor() { // from class: com.ss.android.ugc.aweme.hotspot.xtab.common.HotSpotXTabExtensionsFactory$getMobDataContributor$1
            @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FeedMobDataContributor
            public final String getEventType() {
                return "homepage_trending";
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FeedMobDataContributor
            public final int getPageType() {
                return 34;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullFeedExtensionsFactory
    public final InterfaceC1009080cFz LJJIFFI() {
        return new InterfaceC1009080cFz() { // from class: X.1B1P
            @Override // X.InterfaceC1009080cFz, X.InterfaceC994470bsQ
            public final String getChannelName() {
                return "hotspot";
            }

            @Override // X.InterfaceC994470bsQ
            public final /* synthetic */ boolean isDarkMode() {
                return true;
            }

            @Override // X.InterfaceC994470bsQ
            public final boolean l3() {
                return true;
            }

            @Override // X.InterfaceC994470bsQ
            public final void s(String str, String str2) {
            }
        };
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [T, java.lang.Long] */
    @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullFeedExtensionsFactory
    public final FeedDataPresenterProvider LJIIL() {
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = 0L;
        return new FeedDataPresenterProvider() { // from class: com.ss.android.ugc.aweme.hotspot.xtab.common.HotSpotXTabExtensionsFactory$getDataFetcher$1
            @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FeedDataPresenterProvider
            public final void LJIILJJIL(FeedItemList feedItemList) {
                C2202291B1c.LIZJ(HotSpotChannelLaunchState.DATA_BACK);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FeedDataPresenterProvider
            public final void LJFF(FeedItemList feedItemList) {
                T tValueOf;
                Ref.ObjectRef<Long> objectRef2 = objectRef;
                if (feedItemList != null) {
                    tValueOf = Long.valueOf(feedItemList.getMaxCursor());
                } else {
                    tValueOf = 0;
                }
                objectRef2.element = tValueOf;
                C2202291B1c.LIZJ(HotSpotChannelLaunchState.DATA_HANDLED);
                this.a.f = false;
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FeedDataPresenterProvider
            public final Observable<FeedItemList> LJIIIZ(C1008830cFa request) {
                Intrinsics.checkNotNullParameter(request, "request");
                ALog.d("HotSpotXTabExtensions", "getFeedListObservable");
                return HotSpotChannelDataPreload.LIZ(request);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FeedDataPresenterProvider
            public final void LJJIII(C1008830cFa request) {
                String string;
                boolean z;
                int i;
                Intrinsics.checkNotNullParameter(request, "request");
                C2202291B1c.LIZJ(HotSpotChannelLaunchState.DATA_LOAD);
                Bundle routeParams = this.a.c.getRouteParams();
                request.LIZJ = "/aweme/v1/channel/hotspot/";
                Map<String, String> map = request.LIZLLL;
                Ref.ObjectRef<Long> objectRef2 = objectRef;
                HotSpotXTabExtensionsFactory hotSpotXTabExtensionsFactory = this.a;
                Lazy lazy = HotSpotChannelFeedABOpt.LIZ;
                if (((Number) lazy.getValue()).intValue() > 0) {
                    map.put("hotspot_feed_ab_opt", String.valueOf(((Number) lazy.getValue()).intValue()));
                }
                map.put("count", "6");
                map.put("channel_id", "97");
                map.put("max_cursor", String.valueOf(objectRef2.element));
                String string2 = null;
                if (routeParams != null && routeParams.getString("seed_gid_list") != null) {
                    map.put("seed_gid_list", routeParams.getString("seed_gid_list"));
                }
                if (routeParams != null && routeParams.getString("hotspot_feed_params") != null) {
                    map.put("hotspot_feed_params", routeParams.getString("hotspot_feed_params"));
                }
                if (routeParams != null) {
                    string = routeParams.getString("req_type");
                    if (string != null) {
                        map.put("req_type", string);
                    }
                } else {
                    string = null;
                }
                if (Intrinsics.areEqual(string, ProfileManager.VERSION) && hotSpotXTabExtensionsFactory.f) {
                    z = true;
                    map.put("place_flag", ProfileManager.VERSION);
                    if (routeParams != null) {
                        string2 = routeParams.getString("fold_skylight");
                    }
                    if (Intrinsics.areEqual(string2, ProfileManager.VERSION)) {
                        C1B1Y.LIZ = true;
                    }
                } else {
                    z = false;
                }
                if ((request.LIZIZ() == 0 || request.LIZIZ() == 1) && HotSpotChannelPushOptAB.LIZ()) {
                    C1B1T.LIZ.getClass();
                    C1B1T.LJIIIZ = z;
                }
                int iLIZIZ = request.LIZIZ();
                if (iLIZIZ != 0) {
                    i = 2;
                    if (iLIZIZ != 2) {
                        if (!request.LJFF.getBoolean("is_prefetch", false) && hotSpotXTabExtensionsFactory.g) {
                            hotSpotXTabExtensionsFactory.g = false;
                            request.LIZJ();
                            i = 1;
                        } else {
                            i = 3;
                        }
                    }
                } else {
                    i = 1;
                }
                map.put("hotspot_rt", String.valueOf(i));
                int i2 = request.LIZ;
                if (i2 == 1) {
                    hotSpotXTabExtensionsFactory.h = 0;
                } else {
                    if (i2 != 4) {
                        return;
                    }
                    int i3 = hotSpotXTabExtensionsFactory.h + 1;
                    hotSpotXTabExtensionsFactory.h = i3;
                    map.put("loadmore_count", String.valueOf(i3));
                }
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FeedDataPresenterProvider
            public final void LJ(FeedItemList feedItemList, int i) {
                Aweme aweme;
                List<Aweme> items;
                LJIILJJIL(feedItemList);
                if (i == 1 && HotSpotChannelPlayerAB.LIZJ) {
                    IPlayerManager iPlayerManagerLIZJ = C1690690tzM.LIZJ();
                    if (feedItemList != null && (items = feedItemList.getItems()) != null) {
                        aweme = (Aweme) CollectionsKt___CollectionsKt.firstOrNull((List) items);
                    } else {
                        aweme = null;
                    }
                    ((FeedPlayerWrapperV3) iPlayerManagerLIZJ).LLFFF(aweme);
                }
            }
        };
    }

    public HotSpotXTabExtensionsFactory() {
        IHomePageRouteService iHomePageRouteServiceLJIIIIZZ = HomePageRouteServiceImpl.LJIIIIZZ();
        Intrinsics.checkNotNullExpressionValue(iHomePageRouteServiceLJIIIIZZ, "getService(...)");
        this.c = iHomePageRouteServiceLJIIIIZZ;
        this.d = ((Boolean) HotSpotFirstSkyLightShow.LIZIZ.getValue()).booleanValue();
        this.f = true;
        this.g = true;
        this.i = true;
        this.j = new MutableLiveData<>();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullFeedExtensionsFactory
    public final void LIZLLL(InterfaceC933910aIk iTabRequest) {
        Intrinsics.checkNotNullParameter(iTabRequest, "iTabRequest");
    }

    public static String LJJIIJ(Bundle bundle) {
        String string;
        String string2;
        String string3 = null;
        if (bundle != null) {
            string = bundle.getString("req_type");
        } else {
            string = null;
        }
        if (!Intrinsics.areEqual(string, ProfileManager.VERSION)) {
            if (bundle != null) {
                string3 = bundle.getString("need_refresh");
            }
            if (!Intrinsics.areEqual(string3, ProfileManager.VERSION)) {
                if (bundle == null || (string2 = bundle.getString("insert_data")) == null) {
                    return "";
                }
                return string2;
            }
            return "{\"landing_event_card\":1}";
        }
        return "{\"landing_event_card\":1}";
    }

    public static void LJJIIJZLJL(String str, String str2, String str3, boolean z) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("previous", str);
        if (!z) {
            eventMapBuilderNewBuilder.appendParam("fail_reason", str2);
            eventMapBuilderNewBuilder.appendParam("schemaURL", str3);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("hotspot_channel_jump_with_schema", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.hotspot.xtab.common.HotSpotXTabExtensionsFactory", "com.ss.android.ugc.aweme.hotspot.xtab.common.HotSpotXTabExtensionsFactory", "mobJump2SearchDetail", "(ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }
}
