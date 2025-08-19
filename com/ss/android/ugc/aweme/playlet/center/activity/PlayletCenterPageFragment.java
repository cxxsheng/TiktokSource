package com.ss.android.ugc.aweme.playlet.center.activity;

import X.AbstractC1023460cdB;
import X.AbstractC2139608Jr;
import X.C0LMC;
import X.C1114080ezL;
import X.C1297240jkl;
import X.C1297660jlR;
import X.C1345300l0H;
import X.C1351240l9r;
import X.C1360805Ed;
import X.C1539540q3Z;
import X.C1681590tkg;
import X.C1693260u3V;
import X.C1695430u70;
import X.C1697090u9g;
import X.C1B24;
import X.C2002107m4;
import X.C2046107tA;
import X.C2202031B0c;
import X.C2202041B0d;
import X.C2272281Dq3;
import X.C554280Lhn;
import X.C798802xT;
import X.InterfaceC1351250l9s;
import X.InterfaceC1673940tYL;
import X.InterfaceC202373140i;
import X.InterfaceC2137908Ja;
import X.InterfaceC2332408yF;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS57S0200000_46;
import Y.ATListenerS459S0200000_46;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.live.core.utils.ScreenUtils;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.crash.Npth;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.utility.SharedPrefHelper;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonSyntaxException;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.cleanmode.CleanModeCommand;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.cleanmode.CleanModeServiceImpl;
import com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel;
import com.ss.android.ugc.aweme.feed.viewmodel.FlowAwemeSet;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.playlet.center.activity.PlayletCenterPageFragment;
import com.ss.android.ugc.aweme.playlet.center.mob.PlayletCenterLogger;
import com.ss.android.ugc.aweme.playlet.center.mob.PlayletCenterMobExtension;
import com.ss.android.ugc.aweme.playlet.center.preload.PlayletCenterHighDiggUtils;
import com.ss.android.ugc.aweme.playlet.center.vm.PlayletCenterViewModel;
import com.ss.android.ugc.aweme.playlet.center.widget.PlayletCenterAppWidgetGuideHolder;
import com.ss.android.ugc.aweme.playlet.mob.PlayletCenterSourceHolder;
import com.ss.android.ugc.aweme.playlet.optimize.ColdStartManager;
import com.ss.android.ugc.aweme.playlet.service.PlayletAppWidgetGuideServiceImpl;
import com.ss.android.ugc.aweme.playlet.service.PlayletTabService;
import com.ss.android.ugc.aweme.playlet.setting.PlayletPageStatusBarImmersiveExperiment;
import com.ss.android.ugc.aweme.playlet.tab.skywindow.PlayletXTabSkyLightView;
import com.ss.android.ugc.aweme.playlet.widget.IPlayletAppWidgetGuideService;
import com.ss.android.ugc.aweme.playlet.widget.PlayletAppWidgetGuideSource;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.utils.DateUtils;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.aweme.utils.FpsMonitorFactory;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS518S0200000_46;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes42.dex */
public final class PlayletCenterPageFragment extends C1351240l9r implements InterfaceC2137908Ja {
    public int C1;
    public View H0;
    public Aweme H1;
    public View L0;
    public Boolean L1;
    public DmtTextView P0;
    public boolean P1;
    public View T;
    public View U;
    public FrameLayout V;
    public PlayletXTabSkyLightView V0;
    public ImageView W;

    /* renamed from: X, reason: collision with root package name */
    public View f11612X;

    /* renamed from: Y, reason: collision with root package name */
    public View f11613Y;
    public View Z;
    public SharedPrefHelper p1;
    public boolean v1;
    public long y1;
    public final int b1 = C1345300l0H.LIZ() + C1539540q3Z.LIZ(48.0f);
    public float g1 = C1539540q3Z.LIZ(310.0f);
    public final PlayletCenterAppWidgetGuideHolder u1 = new PlayletCenterAppWidgetGuideHolder();
    public final CleanModeCommand x1 = new CleanModeCommand(true, "PlayletCenterPageFragment");
    public final C1B24 T1 = new JsEventSubscriber() { // from class: X.1B24
        @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
        public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
            Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
            XReadableMap params = jsEvent.getParams();
            if (params != null) {
                int i = params.getInt("skyViewHeight");
                PlayletCenterPageFragment playletCenterPageFragment = this.a;
                C1297660jlR c1297660jlRLIZIZ = C1297240jkl.LIZIZ(playletCenterPageFragment.q.getEnterFrom());
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (c1297660jlRLIZIZ.LJIIIZ == 0) {
                    c1297660jlRLIZIZ.LJIIIZ = jCurrentTimeMillis;
                }
                playletCenterPageFragment.g1 = C1539540q3Z.LIZ(i);
                playletCenterPageFragment.jW().A.setValue(new Pair<>(Boolean.TRUE, Float.valueOf(playletCenterPageFragment.g1)));
                playletCenterPageFragment.kW();
            }
        }
    };
    public final Lazy V1 = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 653));

    @Override // X.C1351240l9r
    public final String getEnterFrom() {
        return "playlet_center_page_stream";
    }

    @Override // X.C1351240l9r, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/playlet/center/activity/PlayletCenterPageFragment";
    }

    @Override // X.C1351240l9r, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "PlayletCenterPageFragment";
    }

    public final PlayletCenterViewModel jW() {
        return (PlayletCenterViewModel) this.V1.getValue();
    }

    @Override // X.C1351240l9r, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        Npth.removeTag("playlet_center_scene");
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        PlayletCenterAppWidgetGuideHolder playletCenterAppWidgetGuideHolder = this.u1;
        Disposable disposable = playletCenterAppWidgetGuideHolder.LIZJ;
        if (disposable != null) {
            disposable.dispose();
        }
        playletCenterAppWidgetGuideHolder.LIZJ = null;
    }

    @Override // X.C1351240l9r, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        PlayletXTabSkyLightView playletXTabSkyLightView = this.V0;
        if (playletXTabSkyLightView != null) {
            playletXTabSkyLightView.LJ(null, null, null, Boolean.FALSE);
        }
    }

    @Override // X.C1351240l9r, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        View view;
        super.onResume();
        if (this.v1 && (view = this.H0) != null && view.getTranslationY() > 0.0f) {
            hW(true);
        }
        this.u1.LIZ(true);
        IPlayletAppWidgetGuideService iPlayletAppWidgetGuideServiceLJ = PlayletAppWidgetGuideServiceImpl.LJ();
        if (iPlayletAppWidgetGuideServiceLJ != null) {
            PlayletAppWidgetGuideSource playletAppWidgetGuideSource = PlayletAppWidgetGuideSource.ENTER_PAGE_WITH_UNLOCK_FEED_ADS;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("playlet_center_page_");
            sb.append(playletAppWidgetGuideSource.getValue());
            iPlayletAppWidgetGuideServiceLJ.LIZIZ(playletAppWidgetGuideSource, StringBuilderCache.release(sb), null);
        }
        PlayletXTabSkyLightView playletXTabSkyLightView = this.V0;
        if (playletXTabSkyLightView != null) {
            playletXTabSkyLightView.LJ(null, null, null, Boolean.TRUE);
        }
        if (this.P1) {
            ColdStartManager.LIZ.LJIIIZ(this.q.getPreviousPage(), this.q.getEnterFrom(), "center_page_resume", true);
        }
    }

    @Override // X.C1351240l9r, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        int currentIndex;
        int listCount;
        Aweme aweme;
        long diggCount;
        InterfaceC202373140i adapter;
        List<Aweme> items;
        AwemeStatistics statistics;
        super.onDestroyView();
        EventBusWrapper.unregister(this);
        EventCenter.unregisterJsEventSubscriber("updatePlayletSkyView", this.T1);
        long jCurrentTimeMillis = System.currentTimeMillis() - this.y1;
        Lazy lazy = PlayletCenterLogger.LIZ;
        String enterFrom = this.q.getEnterFrom();
        Intrinsics.checkNotNullExpressionValue(enterFrom, "getEnterFrom(...)");
        String previousPage = this.q.getPreviousPage();
        Intrinsics.checkNotNullExpressionValue(previousPage, "getPreviousPage(...)");
        String str = this.q.extra.get("from");
        String str2 = "";
        if (str == null) {
            str = "";
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
        eventMapBuilderNewBuilder.appendParam("duration", jCurrentTimeMillis);
        eventMapBuilderNewBuilder.appendParam("is_outer", "0");
        eventMapBuilderNewBuilder.appendParam("previous_page", previousPage);
        eventMapBuilderNewBuilder.appendParam("enter_way", "click");
        eventMapBuilderNewBuilder.appendParam("first_page_openway", str);
        String str3 = PlayletCenterLogger.LIZIZ;
        if (str3 != null) {
            str2 = str3;
        }
        eventMapBuilderNewBuilder.appendParam("first_page_openway_ofday", str2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("stay_time", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.playlet.center.mob.PlayletCenterLogger", "com.ss.android.ugc.aweme.playlet.center.mob.PlayletCenterLogger", "logPageStayTime", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
        this.y1 = 0L;
        PlayletCenterSourceHolder.INSTANCE.getClass();
        PlayletCenterSourceHolder.LIZJ();
        C0LMC c0lmc = this.u;
        if (c0lmc != null) {
            currentIndex = c0lmc.getCurrentIndex();
        } else {
            currentIndex = 0;
        }
        C0LMC c0lmc2 = this.u;
        if (c0lmc2 != null) {
            listCount = c0lmc2.getListCount();
        } else {
            listCount = 0;
        }
        int i = currentIndex + 1;
        if (i < listCount) {
            long j = 0;
            Aweme aweme2 = null;
            while (i < listCount) {
                C0LMC c0lmc3 = this.u;
                if (c0lmc3 != null && (adapter = c0lmc3.getAdapter()) != null && (items = adapter.getItems()) != null) {
                    aweme = items.get(i);
                    if (aweme != null && (statistics = aweme.getStatistics()) != null) {
                        diggCount = statistics.getDiggCount();
                    }
                    if (j >= diggCount && aweme != null && aweme.isSeriesAweme() && !C2272281Dq3.LIZIZ.LIZJ(aweme)) {
                        aweme2 = aweme;
                        j = diggCount;
                    }
                    i++;
                } else {
                    aweme = null;
                }
                diggCount = 0;
                if (j >= diggCount) {
                }
                i++;
            }
            PlayletCenterHighDiggUtils.LIZJ(aweme2);
        }
    }

    public final void kW() {
        Pair<Boolean, Float> value;
        Pair<Boolean, Float> value2;
        SharedPreferences sharedPreferences;
        SharedPreferences.Editor editorEdit;
        SharedPreferences.Editor editorPutBoolean;
        Pair<Boolean, Float> value3;
        C2202041B0d c2202041B0d = C2202031B0c.LIZ;
        if (c2202041B0d != null && c2202041B0d.LIZ()) {
            return;
        }
        Boolean value4 = BaseDataFlowViewModel.this.j.getValue();
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual(value4, bool) && (value3 = jW().A.getValue()) != null && value3.getFirst().booleanValue() && Intrinsics.areEqual(this.L1, Boolean.FALSE)) {
            View view = this.Z;
            if (view != null) {
                view.setVisibility(0);
                return;
            }
            return;
        }
        if (Intrinsics.areEqual(BaseDataFlowViewModel.this.j.getValue(), bool) && (value2 = jW().A.getValue()) != null && value2.getFirst().booleanValue() && SettingsManager.getInstance().getBooleanValue("playlet_cold_start_auto_close_skylight", false) && !Intrinsics.areEqual(this.L1, bool)) {
            SharedPrefHelper sharedPrefHelper = this.p1;
            if (sharedPrefHelper != null && sharedPrefHelper.LJ("PlayletCenterPageSkyLightShown", false)) {
                View view2 = this.Z;
                if (view2 != null) {
                    view2.setVisibility(0);
                    return;
                }
                return;
            }
            SharedPrefHelper sharedPrefHelper2 = this.p1;
            if (sharedPrefHelper2 != null && (sharedPreferences = sharedPrefHelper2.LIZ) != null && (editorEdit = sharedPreferences.edit()) != null && (editorPutBoolean = editorEdit.putBoolean("PlayletCenterPageSkyLightShown", true)) != null) {
                editorPutBoolean.commit();
            }
        }
        if (Intrinsics.areEqual(BaseDataFlowViewModel.this.j.getValue(), bool) && (value = jW().A.getValue()) != null && value.getFirst().booleanValue()) {
            View view3 = this.Z;
            if (view3 != null) {
                view3.setVisibility(8);
            }
            View view4 = this.H0;
            if (view4 != null) {
                view4.setTranslationY(this.b1 + this.g1);
            }
            View view5 = this.L0;
            if (view5 != null) {
                view5.setVisibility(0);
            }
            View view6 = this.L0;
            if (view6 != null) {
                view6.setTranslationY(this.b1 + this.g1);
            }
            this.v1 = true;
            lW(true);
            hW(true);
            C1297660jlR c1297660jlRLIZIZ = C1297240jkl.LIZIZ(this.q.getEnterFrom());
            c1297660jlRLIZIZ.LJFF(System.currentTimeMillis());
            c1297660jlRLIZIZ.LIZ();
        }
    }

    @Override // X.C1351240l9r
    public final InterfaceC1351250l9s zV(AbstractC1023460cdB<?, ?> abstractC1023460cdB) {
        final PlayletCenterViewModel playletCenterViewModelJW = jW();
        return new C554280Lhn<FlowAwemeSet>(playletCenterViewModelJW) { // from class: X.0Lho
            @Override // X.C554280Lhn, X.InterfaceC1351250l9s
            public final boolean isDataEmpty() {
                return ((ArrayList) this.g.jW().nl1()).isEmpty();
            }

            @Override // X.C554280Lhn, X.InterfaceC1351250l9s
            public final void request(int i, FeedParam feedParam, int i2, boolean z) {
                InterfaceC2264641Ddj interfaceC2264641Ddj;
                Intrinsics.checkNotNullParameter(feedParam, "feedParam");
                if (i == 2) {
                    i = 1;
                }
                super.request(i, feedParam, i2, z);
                if (i == 1 && CollectionUtils.isEmpty(this.g.jW().nl1()) && (interfaceC2264641Ddj = this.e) != null) {
                    interfaceC2264641Ddj.showLoading();
                }
            }
        };
    }

    public final void hW(boolean z) {
        if (z) {
            CleanModeServiceImpl.LJJIIJZLJL().toggleCleanMode(this, "playlet_center_page_stream", this.x1);
        } else {
            CleanModeServiceImpl.LJJIIJZLJL().toggleCleanMode(this, "playlet_center_page_stream", this.x1.LJ());
        }
    }

    @Override // X.C1351240l9r
    public final void initArguments(Bundle bundle) {
        super.initArguments(bundle);
        FeedParam feedParam = this.q;
        String str = feedParam.extra.get("transfer_params");
        String str2 = "";
        if (str == null) {
            str = "";
        }
        feedParam.setPlayletSchemaTransferParams(str);
        FeedParam feedParam2 = this.q;
        String str3 = feedParam2.extra.get("biz_param");
        if (str3 != null) {
            str2 = str3;
        }
        feedParam2.setPlayletSchemaBizParam(str2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onPlayletTabInsertEvent(C798802xT c798802xT) {
        int currentIndex;
        if (c798802xT == null) {
            return;
        }
        try {
            C0LMC c0lmc = this.u;
            if (c0lmc != null) {
                currentIndex = c0lmc.getCurrentIndex();
            } else {
                currentIndex = 0;
            }
            C0LMC c0lmc2 = this.u;
            if (c0lmc2 != 0) {
                c0lmc2.insertItemList(c798802xT.LIZ, currentIndex + 1);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pla2.cen.act.pla50", "opla4tabinse", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // X.InterfaceC2137908Ja
    public final void Uj(Aweme aweme) {
        if (aweme != null) {
            Lazy lazy = PlayletCenterLogger.LIZ;
            String aid = aweme.getAid();
            String str = "";
            if (aid == null) {
                aid = "";
            }
            String seriesId = aweme.getSeriesId();
            if (seriesId != null) {
                str = seriesId;
            }
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("aweme_id", aid);
            eventMapBuilderNewBuilder.appendParam("series_id", str);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("series_tab_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.playlet.center.mob.PlayletCenterLogger", "com.ss.android.ugc.aweme.playlet.center.mob.PlayletCenterLogger", "logItemShow", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
        }
        Aweme aweme2 = this.H1;
        if (aweme2 != null && Intrinsics.areEqual(aweme2, aweme)) {
            return;
        }
        this.H1 = aweme;
        jW().getClass();
    }

    public final void lW(boolean z) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        View view = this.U;
        ViewGroup.LayoutParams layoutParams = null;
        if (view != null) {
            layoutParams = view.getLayoutParams();
        }
        int iLIZ = 0;
        if (((Boolean) PlayletPageStatusBarImmersiveExperiment.LIZ.getValue()).booleanValue()) {
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                marginLayoutParams2.topMargin = 0 - C1345300l0H.LIZ();
            }
        } else if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            if (z) {
                iLIZ = 0 - C1345300l0H.LIZ();
            }
            marginLayoutParams.topMargin = iLIZ;
        }
        View view2 = this.U;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, layoutParams);
        }
    }

    @Subscribe
    public final void onPlayerControllerRenderFirstFrameEvent(C1681590tkg c1681590tkg) {
        Aweme aweme;
        Aweme currentAweme;
        String aid;
        long jCurrentTimeMillis;
        Aweme aweme2;
        if (IV() == 0) {
            String aid2 = null;
            if (c1681590tkg != null && (aweme = c1681590tkg.LIZ) != null && aweme.getAid() != null && (currentAweme = getCurrentAweme()) != null && currentAweme.getAid() != null) {
                if (c1681590tkg != null && (aweme2 = c1681590tkg.LIZ) != null) {
                    aid = aweme2.getAid();
                } else {
                    aid = null;
                }
                Aweme currentAweme2 = getCurrentAweme();
                if (currentAweme2 != null) {
                    aid2 = currentAweme2.getAid();
                }
                if (TextUtils.equals(aid, aid2)) {
                    C1297660jlR c1297660jlRLIZIZ = C1297240jkl.LIZIZ(this.q.getEnterFrom());
                    PlayerFirstFrameEvent playerFirstFrameEvent = c1681590tkg.LIZJ;
                    if (playerFirstFrameEvent != null) {
                        jCurrentTimeMillis = playerFirstFrameEvent.getCurrentTimeMillis();
                    } else {
                        jCurrentTimeMillis = System.currentTimeMillis();
                    }
                    synchronized (c1297660jlRLIZIZ) {
                        if (c1297660jlRLIZIZ.LJIIJJI == 0) {
                            c1297660jlRLIZIZ.LJIIJJI = jCurrentTimeMillis;
                        }
                    }
                    c1297660jlRLIZIZ.LIZIZ();
                    if (this.P1) {
                        return;
                    } else {
                        this.P1 = true;
                    }
                }
            }
        }
        ColdStartManager.LIZ.LJIIIZ(this.q.getPreviousPage(), this.q.getEnterFrom(), "center_page_first_frame", true);
    }

    @Override // X.C1351240l9r, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        int intExtra;
        FeedParam feedParam;
        String str;
        HashMap<String, String> map;
        String string;
        HashMap<String, String> map2;
        String string2;
        HashMap<String, String> map3;
        Intent intent;
        super.onCreate(bundle);
        initArguments(getArguments());
        PlayletCenterViewModel playletCenterViewModelJW = jW();
        String previousPage = this.q.getPreviousPage();
        Intrinsics.checkNotNullExpressionValue(previousPage, "getPreviousPage(...)");
        playletCenterViewModelJW.getClass();
        playletCenterViewModelJW.C = previousPage;
        PlayletCenterViewModel playletCenterViewModelJW2 = jW();
        String str2 = this.q.extra.get("force_insert_source");
        String str3 = "";
        if (str2 == null) {
            str2 = "";
        }
        playletCenterViewModelJW2.getClass();
        playletCenterViewModelJW2.D = str2;
        PlayletCenterViewModel playletCenterViewModelJW3 = jW();
        String enterFrom = this.q.getEnterFrom();
        Intrinsics.checkNotNullExpressionValue(enterFrom, "getEnterFrom(...)");
        playletCenterViewModelJW3.getClass();
        playletCenterViewModelJW3.E = enterFrom;
        PlayletCenterViewModel playletCenterViewModelJW4 = jW();
        this.q.extra.get("enter_method");
        playletCenterViewModelJW4.getClass();
        PlayletCenterViewModel playletCenterViewModelJW5 = jW();
        String str4 = this.q.extra.get("aweme_id_list");
        if (str4 == null) {
            str4 = "";
        }
        playletCenterViewModelJW5.getClass();
        playletCenterViewModelJW5.F = str4;
        PlayletCenterViewModel playletCenterViewModelJW6 = jW();
        FragmentActivity activity = getActivity();
        if (activity != null && (intent = activity.getIntent()) != null) {
            intExtra = intent.getIntExtra("inner_page_hashcode", 0);
        } else {
            intExtra = 0;
        }
        playletCenterViewModelJW6.H = intExtra;
        try {
            jW().G = (C2046107tA) GsonUtil.fromJson(this.q.getPlayletSchemaTransferParams(), C2046107tA.class);
        } catch (JsonSyntaxException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pla2.cen.act.pla50", "oc", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
            Aweme currentAweme = getCurrentAweme();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Pair[] pairArr = new Pair[3];
            String playletSchemaTransferParams = this.q.getPlayletSchemaTransferParams();
            if (playletSchemaTransferParams == null) {
                playletSchemaTransferParams = "";
            }
            pairArr[0] = TuplesKt.to("task_params", playletSchemaTransferParams);
            String playletSchemaBizParam = this.q.getPlayletSchemaBizParam();
            if (playletSchemaBizParam == null) {
                playletSchemaBizParam = "";
            }
            pairArr[1] = TuplesKt.to("biz_param", playletSchemaBizParam);
            String message = e.getMessage();
            if (message == null) {
                message = "";
            }
            pairArr[2] = TuplesKt.to("error_msg", message);
            C1695430u70.LJI(currentAweme, "playlet_lucky_task_params_error", "playletCenterPageFragment", linkedHashMap, MapsKt__MapsKt.mutableMapOf(pairArr));
        }
        this.p1 = SharedPrefHelper.LIZJ(getContext(), "PlayletCenterPageFragment");
        EventBusWrapper.register(this);
        EventCenter.registerJsEventSubscriber("updatePlayletSkyView", this.T1);
        HashMap map4 = new HashMap();
        map4.put("playlet_center_scene", this.q.getEnterFrom());
        Npth.addTags(map4);
        this.u.setReportPlayTimeWhenFinishingWithSharedPlayer(true);
        C1297660jlR c1297660jlRLIZIZ = C1297240jkl.LIZIZ(this.q.getEnterFrom());
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (c1297660jlRLIZIZ.LJ == 0) {
            c1297660jlRLIZIZ.LJ = jCurrentTimeMillis;
        }
        FeedParam feedParam2 = this.q;
        if ((feedParam2 == null || (map3 = feedParam2.extra) == null || (str = map3.get("from")) == null) && ((feedParam = this.q) == null || (map = feedParam.extra) == null || (str = map.get("previous_page")) == null)) {
            str = "";
        }
        PlayletCenterMobExtension.Companion.getClass();
        ConcurrentHashMap<String, String> concurrentHashMap = PlayletCenterMobExtension.eventNameMap;
        concurrentHashMap.put("first_page_openway", str);
        concurrentHashMap.put("enter_entrance", str);
        Lazy lazy = PlayletCenterLogger.LIZ;
        long jLIZ = C1114080ezL.LIZ();
        Lazy lazy2 = PlayletCenterLogger.LIZ;
        long j = ((Keva) lazy2.getValue()).getLong("update_time", -1L);
        PlayletCenterLogger.LIZIZ = ((Keva) lazy2.getValue()).getString("first_page_openway_ofday", null);
        if (j == -1 || (jLIZ > j && !DateUtils.LJI(j, jLIZ))) {
            ((Keva) lazy2.getValue()).storeString("first_page_openway_ofday", str);
            ((Keva) lazy2.getValue()).storeLong("update_time", jLIZ);
            PlayletCenterLogger.LIZIZ = str;
        }
        String str5 = PlayletCenterLogger.LIZIZ;
        if (str5 == null) {
            str5 = "";
        }
        C1697090u9g.LIZ("playlet_center_page_stream", "first_page_openway_ofday", str5);
        C1697090u9g.LIZ("playlet_center_page_stream", "first_page_openway", str);
        FeedParam feedParam3 = this.q;
        if (feedParam3 != null && (map2 = feedParam3.extra) != null && (string2 = FormatExtensionKtKt.getString(map2, "install_name")) != null) {
            str3 = string2;
        }
        PlayletCenterLogger.LIZJ = str3;
        C1697090u9g.LIZ("playlet_center_page_stream", "install_name", str3);
        HashMap<String, String> map5 = this.q.extra;
        if (map5 == null || (string = FormatExtensionKtKt.getString(map5, "with_sky_view_open")) == null) {
            string = GeckoXAdapter.INVALID_BUCKET_ID;
        }
        if (Intrinsics.areEqual(string, ProfileManager.VERSION)) {
            this.L1 = Boolean.TRUE;
        } else {
            if (!Intrinsics.areEqual(string, "0")) {
                return;
            }
            this.L1 = Boolean.FALSE;
        }
    }

    @Override // X.C1351240l9r, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        ViewGroup.LayoutParams layoutParams;
        boolean z;
        String str;
        HashMap<String, String> map;
        String strLIZIZ;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        C1297660jlR c1297660jlRLIZIZ = C1297240jkl.LIZIZ(this.q.getEnterFrom());
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (c1297660jlRLIZIZ.LJI == 0) {
            c1297660jlRLIZIZ.LJI = jCurrentTimeMillis;
        }
        AbstractC2139608Jr abstractC2139608Jr = (AbstractC2139608Jr) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.viewpager);
        if (abstractC2139608Jr != null) {
            FpsMonitorFactory.Companion companion = FpsMonitorFactory.Companion;
            String eventType = this.q.getEventType();
            Intrinsics.checkNotNullExpressionValue(eventType, "getEventType(...)");
            companion.create(eventType).LIZIZ(abstractC2139608Jr);
        }
        this.U = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._00y_res_0x7f0aafb6);
        this.V = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.yip);
        this.W = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.njy);
        lW(false);
        this.T = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.v4__res_0x7f0a90bb);
        this.f11612X = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0vp_res_0x7f0aaee0);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._00t_res_0x7f0aafb1);
        this.f11613Y = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(this, 3348));
        }
        View view2 = this.f11612X;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS40S0100000_2(this, 3349));
        }
        if (TextUtils.equals(this.q.extra.get("need_show_top_tab"), ProfileManager.VERSION)) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.f7x).setVisibility(0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0zh_res_0x7f0aaf7d).setVisibility(8);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.xt9), new ACListenerS40S0100000_2(this, 3350));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.xt8), new View.OnClickListener() { // from class: X.04hP
                @Override // android.view.View.OnClickListener
                public final void onClick(View view3) {
                    ViewEventTracker.onViewClick(view3);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view3);
                    } else {
                        OperateMonitor.onClick(view3, ViewOnClickListenerC1208804hP.class.getName());
                        LIZ(this, view3);
                    }
                }

                public static void LIZ(ViewOnClickListenerC1208804hP viewOnClickListenerC1208804hP, View view3) {
                    String simpleName;
                    viewOnClickListenerC1208804hP.getClass();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(viewOnClickListenerC1208804hP.toString());
                            sb.append(',');
                            if (view3 == null) {
                                simpleName = null;
                            } else {
                                simpleName = view3.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pla2.cen.act.PlayletCenterPageFragment$initTopViews$4", "com_ss_android_ugc_aweme_playlet_center_activity_PlayletCenterPageFragment$initTopViews$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.f7x).setVisibility(8);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0zh_res_0x7f0aaf7d).setVisibility(0);
        }
        View view3 = this.T;
        String string = null;
        if (view3 != null) {
            layoutParams = view3.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            marginLayoutParams.topMargin = C1345300l0H.LIZ();
        }
        this.P0 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._2tl_res_0x7f0abb22);
        this.H0 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.root_layout);
        this.L0 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.zln);
        this.Z = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cln);
        DmtTextView dmtTextView = this.P0;
        if (dmtTextView != null) {
            C2202041B0d c2202041B0d = C2202031B0c.LIZ;
            if (c2202041B0d != null && (strLIZIZ = c2202041B0d.LIZIZ()) != null) {
                string = strLIZIZ;
            } else {
                Context context = getContext();
                if (context != null) {
                    string = context.getString(R.string.__res_0x7f11b861);
                }
            }
            dmtTextView.setText(string);
        }
        C2202041B0d c2202041B0d2 = C2202031B0c.LIZ;
        if (c2202041B0d2 != null && c2202041B0d2.LIZ()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            View view4 = this.Z;
            if (view4 != null) {
                view4.setVisibility(8);
            }
        } else {
            FrameLayout frameLayout = this.V;
            if (frameLayout != null) {
                frameLayout.setPadding(0, C1345300l0H.LIZ() + C1539540q3Z.LIZ(48.0f), 0, 0);
            }
            final ImageView imageView = this.W;
            if (imageView != null) {
                imageView.getLayoutParams().height = MathKt__MathJVMKt.roundToInt((ScreenUtils.getScreenWidth() * 582.0f) / 390);
                C1693260u3V.LIZIZ.LJIILJJIL("playlet_center", new InterfaceC2332408yF() { // from class: X.1B1O
                    @Override // X.InterfaceC2332408yF
                    public final void onFailure(String error) {
                        Drawable drawable;
                        Intrinsics.checkNotNullParameter(error, "error");
                        ImageView imageView2 = imageView;
                        Context context2 = this.getContext();
                        if (context2 != null) {
                            drawable = context2.getDrawable(R.drawable.__res_0x7f084c12);
                        } else {
                            drawable = null;
                        }
                        imageView2.setBackground(drawable);
                    }

                    @Override // X.InterfaceC2332408yF
                    public final void onSuccess(String result) {
                        Intrinsics.checkNotNullParameter(result, "result");
                        ImageView imageView2 = imageView;
                        if ((imageView2 instanceof ImageView) && imageView2 != null) {
                            imageView2.setScaleType(ImageView.ScaleType.CENTER_CROP);
                            ImageUtil.LJII(imageView2, result);
                        }
                    }
                });
            }
            HashMap map2 = new HashMap();
            String enterFrom = this.q.getEnterFrom();
            if (enterFrom == null) {
                enterFrom = "";
            }
            map2.put("enter_from", enterFrom);
            String enterFrom2 = this.q.getEnterFrom();
            if (enterFrom2 == null) {
                enterFrom2 = "";
            }
            map2.put("first_page", enterFrom2);
            String previousPage = this.q.getPreviousPage();
            if (previousPage == null) {
                previousPage = "";
            }
            map2.put("previous_page", previousPage);
            map2.put("enter_way", "click");
            FeedParam feedParam = this.q;
            if (feedParam == null || (map = feedParam.extra) == null || (str = map.get("from")) == null) {
                str = "";
            }
            map2.put("first_page_openway", str);
            String str2 = PlayletCenterLogger.LIZIZ;
            if (str2 == null) {
                str2 = "";
            }
            map2.put("first_page_openway_ofday", str2);
            map2.put("install_name", PlayletCenterLogger.LIZJ);
            Context context2 = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            PlayletXTabSkyLightView playletXTabSkyLightView = new PlayletXTabSkyLightView(context2, "playlet_center_page_stream", "playlet_center_page_stream", this, jW().B, map2, false, null, new ALambdaS518S0200000_46(this, (PlayletCenterPageFragment) map2, (HashMap<String, String>) 151), new ALambdaS930S0100000_46(this, 709), 192);
            this.V0 = playletXTabSkyLightView;
            FrameLayout frameLayout2 = this.V;
            if (frameLayout2 != null) {
                frameLayout2.addView(playletXTabSkyLightView);
            }
            View view5 = this.Z;
            if (view5 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view5, new ACListenerS57S0200000_46(this, map2, 15));
            }
            View view6 = this.L0;
            if (view6 != null) {
                GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(view6, new ATListenerS459S0200000_46(map2, this, 2));
            }
        }
        jW().Hl1();
        if (Intrinsics.areEqual(BaseDataFlowViewModel.this.j.getValue(), Boolean.TRUE)) {
            this.l.setRefreshing(false);
            this.c.reset(true);
            kW();
            Lazy lazy = PlayletCenterLogger.LIZ;
            String enterFrom3 = this.q.getEnterFrom();
            Intrinsics.checkNotNullExpressionValue(enterFrom3, "getEnterFrom(...)");
            String previousPage2 = this.q.getPreviousPage();
            Intrinsics.checkNotNullExpressionValue(previousPage2, "getPreviousPage(...)");
            String str3 = this.q.extra.get("from");
            if (str3 == null) {
                str3 = "";
            }
            PlayletCenterLogger.LIZ(enterFrom3, previousPage2, str3);
        }
        BaseDataFlowViewModel.this.j.observe(this, new C1360805Ed(new ALambdaS930S0100000_46(this, 710)));
        BaseDataFlowViewModel.this.i.observe(this, new C1360805Ed(new ALambdaS897S0100000_13(this, 603)));
        BaseDataFlowViewModel.this.n.observe(this, new C1360805Ed(new ALambdaS897S0100000_13(this, 604)));
        FragmentActivity activity = getActivity();
        if (activity != null) {
            C2002107m4.Yk1(activity, activity, this);
        }
        this.u.getAdapter().LJIIJ(new InterfaceC1673940tYL() { // from class: X.19cr
            @Override // X.InterfaceC1673940tYL
            public final void notifyDataSetChanged() {
                int count = this.LIZ.u.getAdapter().getCount();
                PlayletCenterPageFragment playletCenterPageFragment = this.LIZ;
                C21575419Oz.LIZJ(count - playletCenterPageFragment.C1, this.LIZ.C1, count, playletCenterPageFragment.q.getEnterFrom(), this.LIZ.q.getPreviousPage());
                this.LIZ.C1 = count;
            }
        });
        PlayletTabService.LJJIJIIJI().LJIIIZ(view);
    }

    @Override // X.C1351240l9r, com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this.y1 = System.currentTimeMillis();
        PlayletCenterSourceHolder playletCenterSourceHolder = PlayletCenterSourceHolder.INSTANCE;
        String enterFrom = this.q.getEnterFrom();
        Intrinsics.checkNotNullExpressionValue(enterFrom, "getEnterFrom(...)");
        playletCenterSourceHolder.getClass();
        PlayletCenterSourceHolder.LIZ(-1, enterFrom);
        playletCenterSourceHolder.updateSubEnterMethod("feed");
        C1297660jlR c1297660jlRLIZIZ = C1297240jkl.LIZIZ(this.q.getEnterFrom());
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (c1297660jlRLIZIZ.LJFF == 0) {
            c1297660jlRLIZIZ.LJFF = jCurrentTimeMillis;
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2828, viewGroup, false);
    }
}
