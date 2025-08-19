package com.ss.android.ugc.aweme.hotspot.yellowbar.qversion.module;

import X.C1699130uCy;
import X.C16DV;
import X.C19270310Kk;
import X.C1994307ko;
import X.C1IUN;
import X.C21577819Px;
import X.C562730LvQ;
import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.constants.BottomBarName;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.uimodule.DisplayStatus;
import com.ss.android.ugc.aweme.feed.quick.uimodule.FeedBottomBaseModule;
import com.ss.android.ugc.aweme.feed.quick.uimodule.QUIModuleBusinessScene;
import com.ss.android.ugc.aweme.hotspot.ab.HotspotHotSoonCommonBottomBarAb;
import com.ss.android.ugc.aweme.hotspot.data.HotSpotRequestType;
import com.ss.android.ugc.aweme.hotspot.yellowbar.qversion.presenter.CommonYellowBarPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.legoImp.inflate.X2CItemFeed;
import com.ss.android.ugc.aweme.profile.model.HotListStruct;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchBottomBarShowSwitchAB;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import com.ss.ugc.aweme.FeedComponentHideCtrl;
import io.reactivex.schedulers.Schedulers;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public class FeedBottomHotListV2Module extends FeedBottomBaseModule {
    public final String d;

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.FeedBottomBaseModule, com.ss.android.ugc.aweme.feed.quick.uimodule.entry.FeedEntryModule
    public final DisplayStatus LJIL() {
        return DisplayStatus.MASTER_AND_GUEST_STATE;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.FeedBottomBaseModule, com.ss.android.ugc.aweme.feed.quick.uimodule.entry.FeedEntryModule
    public final String LJJII() {
        return BottomBarName.TRENDING_PAGE.getNameValue();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public QIPresenter presenter() {
        QGroupPresenter qGroupPresenter = new QGroupPresenter();
        qGroupPresenter.add(new CommonYellowBarPresenter());
        return qGroupPresenter;
    }

    @Override // X.InterfaceC792730UwW
    public int priority() {
        if (TextUtils.equals(this.d, "homepage_trending")) {
            int priority = BottomBarName.COMPILATION_DETAIL_NEW.getPriority();
            if (priority >= Integer.MAX_VALUE) {
                return UserPublishActiveness.INVALID_VALUE;
            }
            return priority + 1;
        }
        C21577819Px.LIZ.getClass();
        return C21577819Px.LJIILJJIL;
    }

    public FeedBottomHotListV2Module(String str) {
        super((Object) null);
        this.d = str;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.FeedBottomBaseModule, com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            View view = ((X2CItemFeed) Lego.INSTANCE.getInflate(X2CItemFeed.class)).getView(context, R.layout.__res_0x7f0d15d1);
            final long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
            Schedulers.newThread().scheduleDirect(new Runnable() { // from class: X.0Utd
                public CallbackRunnable _d_p;
                public final /* synthetic */ int b = 1;

                @Override // java.lang.Runnable
                public final void run() {
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("duration", jCurrentTimeMillis2);
                    eventMapBuilderNewBuilder.appendParam("is_native", this.b);
                    eventMapBuilderNewBuilder.appendParam(Scene.SCENE_SERVICE, "create");
                    eventMapBuilderNewBuilder.appendParam("enter_from", this.d);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("yellow_bar_view_duration", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.hotspot.yellowbar.qversion.module.FeedBottomHotListV2Module", "com.ss.android.ugc.aweme.hotspot.yellowbar.qversion.module.FeedBottomHotListV2Module$mobCreateView$1", "run", "()V", "0");
                }
            });
            Intrinsics.checkNotNull(view);
            return view;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.hot.ye.qv.mod.fee342", "ocv", "java/lang/Exception", ProfileManager.VERSION);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d15d1, viewGroup, false);
            final long jCurrentTimeMillis3 = System.currentTimeMillis() - jCurrentTimeMillis;
            Schedulers.newThread().scheduleDirect(new Runnable() { // from class: X.0Utd
                public CallbackRunnable _d_p;
                public final /* synthetic */ int b = 1;

                @Override // java.lang.Runnable
                public final void run() {
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("duration", jCurrentTimeMillis3);
                    eventMapBuilderNewBuilder.appendParam("is_native", this.b);
                    eventMapBuilderNewBuilder.appendParam(Scene.SCENE_SERVICE, "create");
                    eventMapBuilderNewBuilder.appendParam("enter_from", this.d);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("yellow_bar_view_duration", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.hotspot.yellowbar.qversion.module.FeedBottomHotListV2Module", "com.ss.android.ugc.aweme.hotspot.yellowbar.qversion.module.FeedBottomHotListV2Module$mobCreateView$1", "run", "()V", "0");
                }
            });
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.FeedBottomBaseModule
    public int LJJIJIIJIL(Aweme aweme, VideoItemParams params, String eventType) {
        HotListStruct hotListStruct;
        FeedComponentHideCtrl feedComponentHideCtrl;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(params, "params");
        if (C19270310Kk.LIZIZ.LJIILL().LIZJ(aweme, "hot_spot_bar_close", eventType) || (hotListStruct = aweme.getHotListStruct()) == null) {
            return 8;
        }
        boolean z = true;
        if (LJIJ() == QUIModuleBusinessScene.FEED && "homepage_hot".equals(eventType) && (feedComponentHideCtrl = aweme.feedComponentHideCtrl) != null && feedComponentHideCtrl.hideHotspot) {
            return 8;
        }
        if (!params.isInFlowFeed) {
            if (((Boolean) HotspotHotSoonCommonBottomBarAb.LIZ.getValue()).booleanValue()) {
                return 8;
            }
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                callScope.getCallResult();
                return 8;
            }
            callScope.getCallResult();
        }
        if (TextUtils.equals(eventType, "homepage_trending") && aweme.isHotListAweme()) {
            return 0;
        }
        if (C1699130uCy.LJJIFFI(aweme, eventType) || !(!TextUtils.equals("compilation_detail", params.getEventType()))) {
            return 8;
        }
        if (hotListStruct.isLocalHot()) {
            String eventType2 = params.getEventType();
            Intrinsics.checkNotNullExpressionValue(eventType2, "getEventType(...)");
            if (!TextUtils.equals("homepage_fresh", eventType2)) {
                return 8;
            }
        }
        if (aweme.getSpotType() != HotSpotRequestType.NORMAL_VIDEO_LIST.getValue() && aweme.getSpotType() != HotSpotRequestType.HIDDEN_VIDEO.getValue() && aweme.isHotListAweme()) {
            return 0;
        }
        if (TextUtils.equals(eventType, "trending_detail_subpage") && aweme.isHotListAweme()) {
            return 0;
        }
        if (SearchBottomBarShowSwitchAB.LIZ() && C1IUN.LIZJ.d(params.getEventType())) {
            boolean z2 = params.isInFlowFeed;
            if (z2) {
                C16DV c16dv = C16DV.LIZ;
                Context context = this.b;
                Intrinsics.checkNotNull(context);
                c16dv.getClass();
                if (!C16DV.LJ(context, aweme, true)) {
                    return 8;
                }
            } else if (!z2) {
                C16DV c16dv2 = C16DV.LIZ;
                Context context2 = this.b;
                Intrinsics.checkNotNull(context2);
                c16dv2.getClass();
                Intrinsics.checkNotNullParameter(context2, "context");
                C1994307ko.b.getClass();
                if (C562730LvQ.LIZ(context2).isHotSpot() || !aweme.isHotListAweme()) {
                    return 8;
                }
                HotListStruct hotListStruct2 = aweme.getHotListStruct();
                if (hotListStruct2 != null && hotListStruct2.disableDisplayInner == 1) {
                    return 8;
                }
            } else {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            if (!C1IUN.LIZJ.d(params.getEventType()) || !params.isInFlowFeed) {
                z = false;
            }
            C16DV c16dv3 = C16DV.LIZ;
            Context context3 = this.b;
            Intrinsics.checkNotNull(context3);
            c16dv3.getClass();
            if (!C16DV.LJ(context3, aweme, z)) {
                return 8;
            }
        }
        return 0;
    }
}
