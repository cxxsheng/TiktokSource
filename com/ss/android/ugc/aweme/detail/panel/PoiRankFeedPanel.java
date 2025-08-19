package com.ss.android.ugc.aweme.detail.panel;

import X.AbstractC20739915z0;
import X.C0LMC;
import X.C1024360ced;
import X.C1318760kJT;
import X.C14HE;
import X.C20744015zf;
import X.C21629419e5;
import X.InterfaceC1659530tB6;
import X.InterfaceC2238708j8;
import X.InterfaceC928600aAB;
import Y.ACListenerS24S0400000_42;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModel;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.dimens.DimensUtilKt;
import com.bytedance.commerce.base.res.ResUtilKt;
import com.bytedance.commerce.base.string.StringUtilKt;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.scene.Scene;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.detail.PoiRankDetailFeedPagerAdapter;
import com.ss.android.ugc.aweme.detail.panel.PoiRankFeedPanel;
import com.ss.android.ugc.aweme.feed.adapter.AbstractFeedAdapter;
import com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.BaseFeedPageParams;
import com.ss.android.ugc.aweme.feed.model.PoiServiceButtonStruct;
import com.ss.android.ugc.aweme.feed.model.poi.SimplePoiInfoStruct;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.poi.PoiCreateInstanceImpl;
import com.ss.android.ugc.aweme.poi.PoiMobServiceImpl;
import com.ss.android.ugc.aweme.poi.PoiServiceImpl;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.poi.service.IPoiCreateInstanceService;
import com.ss.android.ugc.aweme.poi.service.IPoiMobService;
import com.ss.android.ugc.aweme.poi.service.IPoiService;
import com.ss.android.ugc.aweme.poi.utils.PoiMobConstants;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS340S0000000_42;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes38.dex */
public final class PoiRankFeedPanel extends C0LMC {
    public View C2;
    public DmtTextView G2;
    public final Lazy H2 = LazyKt__LazyJVMKt.lazy(AFLambdaS340S0000000_42.get$arr$(94));
    public View P2;
    public ViewModel T2;

    @Override // X.C0LMC, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel, com.ss.android.ugc.aweme.feed.panel.IBaseListFragmentPanel, X.InterfaceC20053613Rr
    public /* bridge */ /* synthetic */ void onLogInfoEvent(long j, long j2, String str) {
        C1024360ced.LIZ(this, j, j2, str);
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel, X.InterfaceC1978907iK
    public final void onAdapterFinish() {
        super.onAdapterFinish();
        u();
    }

    public final IPoiService w() {
        Object value = this.H2.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (IPoiService) value;
    }

    public final String v() {
        String searchParams = this.param.getSearchParams();
        if (searchParams != null && StringUtilKt.isNotNullOrEmpty(searchParams)) {
            JsonObject asJsonObject = GsonProtectorUtils.parse(new JsonParser(), searchParams).getAsJsonObject();
            asJsonObject.addProperty("list_item_id", getAweme().getAid());
            String string = asJsonObject.toString();
            if (string != null) {
                return string;
            }
        }
        return "";
    }

    public final void u() {
        View view;
        ViewGroup viewGroup;
        if (C14HE.LJIJ > 0 && getDataPrefetched() && (view = this.C2) != null && view.getVisibility() == 8) {
            Aweme currentAweme = getCurrentAweme();
            if (this.C2 != null && currentAweme != null) {
                SimplePoiInfoStruct simplePoiInfoStruct = currentAweme.getSimplePoiInfoStruct();
                View view2 = this.C2;
                if (view2 != null) {
                    view2.setVisibility(0);
                }
                IPoiCreateInstanceService iPoiCreateInstanceServiceLJJJJIZL = PoiCreateInstanceImpl.LJJJJIZL();
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                this.P2 = iPoiCreateInstanceServiceLJJJJIZL.LJJJI(context);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, DimensUtilKt.getDp(40));
                layoutParams.weight = 1.0f;
                View view3 = this.P2;
                if (view3 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view3, layoutParams);
                }
                View view4 = this.P2;
                if (view4 != null) {
                    view4.setBackground(ResUtilKt.getDrawable(R.drawable.__res_0x7f081306));
                }
                View view5 = this.C2;
                DmtTextView dmtTextView = null;
                if ((view5 instanceof LinearLayout) && (viewGroup = (ViewGroup) view5) != null) {
                    viewGroup.addView(this.P2);
                }
                View view6 = this.C2;
                if (view6 != null) {
                    dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view6, R.id._2x3_res_0x7f0abbd4);
                }
                this.G2 = dmtTextView;
                if (getAweme().getSimplePoiInfoStruct() != null) {
                    Intrinsics.checkNotNull(simplePoiInfoStruct);
                    x(simplePoiInfoStruct, currentAweme);
                }
                y(currentAweme);
            }
        }
    }

    @Override // X.C0LMC
    public final void LLLF(View view) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        super.LLLF(view);
        if (view != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.t8j);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.C2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(C20744015zf event) {
        Aweme currentAweme;
        SimplePoiInfoStruct simplePoiInfoStruct;
        C1318760kJT c1318760kJT;
        Intrinsics.checkNotNullParameter(event, "event");
        PoiStruct poiStruct = event.LIZIZ;
        if (poiStruct == null || (currentAweme = getCurrentAweme()) == null || (simplePoiInfoStruct = currentAweme.getSimplePoiInfoStruct()) == null || !Intrinsics.areEqual(simplePoiInfoStruct.getPoiId(), poiStruct.getPoiId())) {
            return;
        }
        simplePoiInfoStruct.setCollectStatus(poiStruct.getCollectStatus());
        w().LJIILLIIL(this.P2, simplePoiInfoStruct, getAweme());
        IFeedViewHolder curFeedViewHolder = getCurFeedViewHolder();
        if ((curFeedViewHolder instanceof VideoViewHolder) && (c1318760kJT = ((BaseFeedViewHolder) curFeedViewHolder).a) != null) {
            c1318760kJT.bl1(Boolean.TRUE, "update_collect_status");
        }
    }

    public final void y(Aweme aweme) {
        PoiServiceButtonStruct poiServiceButtonStruct;
        SimplePoiInfoStruct simplePoiInfoStruct;
        DmtTextView dmtTextView = this.G2;
        if (dmtTextView == null) {
            return;
        }
        SimplePoiInfoStruct simplePoiInfoStruct2 = aweme.getSimplePoiInfoStruct();
        String poiId = null;
        if (simplePoiInfoStruct2 != null && (poiServiceButtonStruct = simplePoiInfoStruct2.getPoiServiceButtonStruct()) != null && poiServiceButtonStruct.getDisplayType() != 0) {
            dmtTextView.setVisibility(0);
            dmtTextView.setText(poiServiceButtonStruct.getTitle());
            String sessionId = this.param.getPoiFeedParam().getSessionId();
            if (sessionId == null || sessionId.length() == 0) {
                this.param.getPoiFeedParam().setSessionId(PoiServiceImpl.LLJJJJLIIL().LLIL());
            }
            AbstractC20739915z0 abstractC20739915z0LJJI = PoiCreateInstanceImpl.LJJJJIZL().LJJI(poiServiceButtonStruct.getDisplayType(), w().LJJIIZ(aweme, getContext(), this.param.getPoiFeedParam().getSessionId(), this.param));
            Aweme currentAweme = getCurrentAweme();
            if (currentAweme != null) {
                simplePoiInfoStruct = currentAweme.getSimplePoiInfoStruct();
            } else {
                simplePoiInfoStruct = null;
            }
            IPoiMobService iPoiMobServiceLJJIJIL = PoiMobServiceImpl.LJJIJIL();
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", this.param.getEventType());
            eventMapBuilderNewBuilder.appendParam("search_params", v());
            eventMapBuilderNewBuilder.appendParamIfNotNull(Scene.SCENE_SERVICE, this.param.getScene());
            if (simplePoiInfoStruct != null) {
                poiId = simplePoiInfoStruct.getPoiId();
            }
            eventMapBuilderNewBuilder.appendParam("poi_id", poiId);
            iPoiMobServiceLJJIJIL.LJJIFFI(simplePoiInfoStruct, "service_btn_show", eventMapBuilderNewBuilder);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView, new ACListenerS24S0400000_42(dmtTextView, this, abstractC20739915z0LJJI, aweme, 2));
            return;
        }
        dmtTextView.setVisibility(8);
    }

    @Override // X.C0LMC, X.C0XH9
    public final void onRefreshResult(List<Object> list, boolean z) throws NumberFormatException {
        super.onRefreshResult(list, z);
        u();
    }

    @Override // X.C0LMC, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel, X.AbstractC1979207iN, X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public final void onViewCreated(View view, Bundle bundle) throws Throwable {
        super.onViewCreated(view, bundle);
        addOnPageChangeListener(new ViewPager.SimpleOnPageChangeListener() { // from class: X.15zS
            @Override // androidx.viewpager.widget.ViewPager.SimpleOnPageChangeListener, androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrolled(int i, float f, int i2) {
                super.onPageScrolled(i, f, i2);
                PoiRankFeedPanel poiRankFeedPanel = this.a;
                View view2 = poiRankFeedPanel.P2;
                if (view2 != null) {
                    poiRankFeedPanel.w().LJLIIIL(view2);
                }
            }
        });
    }

    @Override // X.C0LMC, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public final void handlePageChange(Aweme aweme, int i) {
        super.handlePageChange(aweme, i);
        if (aweme == null) {
            return;
        }
        SimplePoiInfoStruct simplePoiInfoStruct = aweme.getSimplePoiInfoStruct();
        if (simplePoiInfoStruct != null) {
            x(simplePoiInfoStruct, aweme);
        }
        y(aweme);
    }

    public final void x(SimplePoiInfoStruct simplePoiInfoStruct, Aweme aweme) {
        if (this.T2 == null) {
            IPoiCreateInstanceService iPoiCreateInstanceServiceLJJJJIZL = PoiCreateInstanceImpl.LJJJJIZL();
            Fragment fragment = getFragment();
            Intrinsics.checkNotNullExpressionValue(fragment, "getFragment(...)");
            this.T2 = iPoiCreateInstanceServiceLJJJJIZL.LIZ(fragment);
        }
        PoiStruct poiStruct = new PoiStruct();
        poiStruct.poiId = simplePoiInfoStruct.getPoiId();
        poiStruct.setCollectStatus(simplePoiInfoStruct.isCollected() ? 1 : 0);
        HashMap<String, String> map = new HashMap<>();
        map.put("enter_from", this.param.getEventType());
        map.put("is_important_poi", PoiMobConstants.LIZIZ(simplePoiInfoStruct.getPoiBackendType()));
        View view = this.P2;
        if (view != null) {
            IPoiService iPoiServiceW = w();
            FeedParam feedParam = this.param;
            ViewModel viewModel = this.T2;
            Intrinsics.checkNotNull(viewModel);
            iPoiServiceW.LJIIJJI(view, aweme, feedParam, simplePoiInfoStruct, poiStruct, map, viewModel);
        }
    }

    @Override // X.C0LMC, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public final AbstractFeedAdapter createFeedPagerAdapter(Context context, LayoutInflater inflater, InterfaceC2238708j8<C21629419e5> listener, InterfaceC1659530tB6 feedContext, Fragment fragment, View.OnTouchListener tapTouchListener, BaseFeedPageParams baseFeedPageParams, InterfaceC928600aAB iHandlePlay) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(tapTouchListener, "tapTouchListener");
        Intrinsics.checkNotNullParameter(baseFeedPageParams, "baseFeedPageParams");
        Intrinsics.checkNotNullParameter(iHandlePlay, "iHandlePlay");
        return new PoiRankDetailFeedPagerAdapter(context, inflater, listener, feedContext, fragment, tapTouchListener, baseFeedPageParams, iHandlePlay);
    }
}
