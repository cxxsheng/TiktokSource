package com.ss.android.ugc.aweme.commerce.sdk.videoexpandcontent.videodoublefeeddetail.view.banner;

import X.C04DP;
import X.C0XNL;
import X.C1027220cjF;
import X.C20655415lN;
import X.C618600O7z;
import X.InterfaceC20655715lQ;
import Y.ASListenerS14S0200000_42;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.OrientationHelper;
import androidx.recyclerview.widget.PagerSnapHelper;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.vcloud.vctrace.BuildConfig;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commerce.sdk.videoexpandcontent.videodoublefeeddetail.model.TrendCardStruct;
import com.ss.android.ugc.aweme.commerce.sdk.widget.BannerRecyclerView;
import com.ss.android.ugc.aweme.commerce.sdk.widget.SlowScrollLinearLayoutManager;
import defpackage.v2;
import java.util.LinkedList;
import java.util.List;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class DoubleFeedViewPagerWrapper extends FrameLayout {
    public final BannerRecyclerView a;
    public final C20655415lN b;
    public final PagerSnapHelper c;
    public final DoubleFeedImageSlideListProgressBar d;
    public final OrientationHelper e;
    public final LinkedList<InterfaceC20655715lQ> f;
    public int g;
    public C04DP h;

    public final int getCurPagePos() {
        return this.g;
    }

    public final C04DP getOnItemClickListener() {
        return this.h;
    }

    public final OrientationHelper getOrientationHelper() {
        return this.e;
    }

    public final DoubleFeedImageSlideListProgressBar getProgressBarDoubleFeed() {
        return this.d;
    }

    public final PagerSnapHelper getSnapHelper() {
        return this.c;
    }

    public final BannerRecyclerView getViewPager() {
        return this.a;
    }

    public final void setCurPagePos(int i) {
        this.g = i;
    }

    public final void setOnItemClickListener(C04DP c04dp) {
        this.b.b = c04dp;
        this.h = c04dp;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.videoexpandcontent.videodoublefeeddetail.v.ban.DoubleFeedViewPagerWrapper", "com_ss_android_ugc_aweme_commerce_sdk_videoexpandcontent_videodoublefeeddetail_view_banner_DoubleFeedViewPagerWrapper_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setData(List<TrendCardStruct> list) {
        if (list == null) {
            return;
        }
        this.b.a = list;
        this.a.scrollToPosition(0);
        this.b.notifyDataSetChanged();
        this.g = 0;
        DoubleFeedImageSlideListProgressBar doubleFeedImageSlideListProgressBar = this.d;
        doubleFeedImageSlideListProgressBar.setImageSlideListProgressBar(Integer.valueOf(list.size()));
        doubleFeedImageSlideListProgressBar.setOnProgressBarSelected(new ALambdaS926S0100000_42(this, BuildConfig.VERSION_CODE));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DoubleFeedViewPagerWrapper(Context context) throws Exception {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        LinkedList<InterfaceC20655715lQ> linkedList = new LinkedList<>();
        this.f = linkedList;
        if (C1027220cjF.LIZIZ().getViewByAsyncInflater(context, R.layout.__res_0x7f0d0d22, this, true) == null) {
            C618600O7z.LIZ(context, R.layout.__res_0x7f0d0d22, this, true);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.znt);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        BannerRecyclerView bannerRecyclerView = (BannerRecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.a = bannerRecyclerView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._4pr_res_0x7f0ac722);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.d = (DoubleFeedImageSlideListProgressBar) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        C20655415lN c20655415lN = new C20655415lN();
        this.b = c20655415lN;
        bannerRecyclerView.setAdapter(c20655415lN);
        SlowScrollLinearLayoutManager slowScrollLinearLayoutManager = new SlowScrollLinearLayoutManager(context);
        slowScrollLinearLayoutManager.a *= 2.5f;
        bannerRecyclerView.setLayoutManager(slowScrollLinearLayoutManager);
        PagerSnapHelper pagerSnapHelper = new PagerSnapHelper();
        this.c = pagerSnapHelper;
        pagerSnapHelper.attachToRecyclerView(bannerRecyclerView);
        OrientationHelper orientationHelperCreateOrientationHelper = OrientationHelper.createOrientationHelper(bannerRecyclerView.getLayoutManager(), 0);
        Intrinsics.checkNotNullExpressionValue(orientationHelperCreateOrientationHelper, "createOrientationHelper(...)");
        this.e = orientationHelperCreateOrientationHelper;
        bannerRecyclerView.setNestedScrollingEnabled(false);
        bannerRecyclerView.addOnScrollListener(new ASListenerS14S0200000_42(this, 10));
        linkedList.add(new InterfaceC20655715lQ() { // from class: X.15lP
            @Override // X.InterfaceC20655715lQ
            public final void onPageSelected(int i) {
                this.LIZ.setCurPagePos(i);
                this.LIZ.getProgressBarDoubleFeed().setProgress(this.LIZ.getCurPagePos());
            }
        });
    }
}
