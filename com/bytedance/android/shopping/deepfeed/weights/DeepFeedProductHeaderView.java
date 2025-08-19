package com.bytedance.android.shopping.deepfeed.weights;

import X.C0XNL;
import X.C15W6;
import X.C15W8;
import X.C15WB;
import X.C15WD;
import X.C15ZL;
import X.C344450DVo;
import X.InterfaceC1792860we9;
import X.InterfaceC342360DNn;
import X.RunnableC20619415fZ;
import Y.ACListenerS40S0100000_2;
import Y.AObjectS325S0100000_35;
import Y.AObjectS827S0100000_35;
import Y.ASListenerS30S0100000_42;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.OrientationHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.core.utils.ScreenUtils;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.api.video.ECVideoPlayerView;
import com.bytedance.android.shopping.deepfeed.ui.DeepFeedProductBannerIndicatorAnimator;
import com.bytedance.android.shopping.deepfeed.weights.DeepFeedProductHeaderView;
import com.bytedance.android.shopping.deepfeed.weights.common.ProductMarqueeTextView;
import com.bytedance.android.shopping.deepfeed.weights.common.ProductTextView;
import com.bytedance.android.shopping.deepfeed.weights.video.VideoCoverLayout;
import com.bytedance.android.shopping.feed.utils.RecyclerViewExtensionKt;
import com.bytedance.android.shopping.infeed.data.idl.HeaderBannerItemType;
import com.bytedance.android.shopping.infeed.data.idl.InFeedUrlModel;
import com.bytedance.android.shopping.inflow.cardui.product.header.indicator.ProductCardProgressIndicator;
import com.bytedance.android.shopping.inflow.cardui.product.header.layoutmanager.SmoothScrollLayoutManager;
import com.bytedance.android.shopping.widget.banner.PrimeHorizontalRecyclerView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes38.dex */
public final class DeepFeedProductHeaderView extends FrameLayout {
    public static final /* synthetic */ int G = 0;
    public final View A;
    public final AObjectS827S0100000_35 B;
    public Function1<? super Boolean, Unit> C;
    public final AObjectS325S0100000_35 D;
    public final ASListenerS30S0100000_42 E;
    public final List<C15WD> F;
    public final PrimeHorizontalRecyclerView a;
    public final ProductCardProgressIndicator b;
    public final FrameLayout c;
    public VideoCoverLayout d;
    public final DeepFeedProductBannerIndicatorAnimator e;
    public C15W6 f;
    public final C344450DVo g;
    public RunnableC20619415fZ h;
    public boolean i;
    public final OrientationHelper j;
    public int k;
    public InterfaceC342360DNn l;

    /* renamed from: m, reason: collision with root package name */
    public View.OnClickListener f7107m;
    public final ACListenerS40S0100000_2 n;
    public final SimpleDraweeView o;
    public final ProductMarqueeTextView p;
    public final ConstraintLayout q;
    public ConstraintLayout r;
    public final ProductTextView s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f7108t;
    public final ImageView u;
    public final ImageView v;
    public List<C15ZL> w;
    public List<InFeedUrlModel> x;
    public List<C15WD> y;
    public final View z;

    public final C15W6 getBannerAdapter() {
        return this.f;
    }

    public final boolean getIgnoreAnimCall() {
        return this.i;
    }

    public final ImageView getMuteIcon() {
        return this.u;
    }

    public final C344450DVo getOverScrollSnapHelper() {
        return this.g;
    }

    public final ProductCardProgressIndicator getProgressIndicator() {
        return this.b;
    }

    public final FrameLayout getProgressIndicatorContainer() {
        return this.c;
    }

    public final PrimeHorizontalRecyclerView getRecyclerView() {
        return this.a;
    }

    public final ConstraintLayout getSearchContainer() {
        return this.r;
    }

    public final ConstraintLayout getShopContainer() {
        return this.q;
    }

    public final SimpleDraweeView getShopLogo() {
        return this.o;
    }

    public final ProductMarqueeTextView getShopName() {
        return this.p;
    }

    public final ImageView getUnmuteIcon() {
        return this.v;
    }

    public final VideoCoverLayout getVideoProgressContainer() {
        return this.d;
    }

    public final int getItemCount() {
        C15W6 c15w6 = this.f;
        if (c15w6 != null) {
            return ((ArrayList) c15w6.e).size();
        }
        return 0;
    }

    public final boolean LIZIZ() {
        HeaderBannerItemType headerBannerItemType;
        if (((ArrayList) this.F).size() <= 0) {
            return false;
        }
        C15WD c15wd = (C15WD) CollectionsKt___CollectionsKt.getOrNull(this.F, 0);
        if (c15wd != null) {
            headerBannerItemType = c15wd.LIZ;
        } else {
            headerBannerItemType = null;
        }
        if (headerBannerItemType != HeaderBannerItemType.CoverVideo) {
            return false;
        }
        return true;
    }

    public final void LJFF() {
        if ((this.k != 0 || !LIZIZ()) && !this.i && this.k < getItemCount()) {
            this.e.LIZIZ();
        }
    }

    public final void LJ() {
        this.q.setVisibility(0);
        this.q.setAlpha(0.0f);
        this.q.animate().alpha(1.0f).setDuration(200L).start();
    }

    public final void LJI() {
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition;
        C15W8 c15w8;
        ECVideoPlayerView videoPlayerView;
        if (LIZIZ() && (viewHolderFindViewHolderForAdapterPosition = this.a.findViewHolderForAdapterPosition(0)) != null && (viewHolderFindViewHolderForAdapterPosition instanceof C15WB)) {
            View view = viewHolderFindViewHolderForAdapterPosition.itemView;
            if ((view instanceof C15W8) && (c15w8 = (C15W8) view) != null && (videoPlayerView = c15w8.getVideoPlayerView()) != null) {
                videoPlayerView.stop();
            }
        }
    }

    public final void LIZLLL() {
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition;
        C15W8 c15w8;
        ECVideoPlayerView videoPlayerView;
        C15W8 c15w82;
        ECVideoPlayerView videoPlayerView2;
        if (LIZIZ() && (viewHolderFindViewHolderForAdapterPosition = this.a.findViewHolderForAdapterPosition(0)) != null && (viewHolderFindViewHolderForAdapterPosition instanceof C15WB)) {
            C15WB c15wb = (C15WB) viewHolderFindViewHolderForAdapterPosition;
            View view = c15wb.itemView;
            if (!(view instanceof C15W8) || (c15w82 = (C15W8) view) == null || (videoPlayerView2 = c15w82.getVideoPlayerView()) == null || !videoPlayerView2.isPlaying()) {
                View view2 = c15wb.itemView;
                if ((view2 instanceof C15W8) && (c15w8 = (C15W8) view2) != null && (videoPlayerView = c15w8.getVideoPlayerView()) != null) {
                    videoPlayerView.play();
                }
                c15wb.h2();
            }
        }
    }

    public final int getCurrentSelected() {
        View viewFindCenterView;
        int position;
        int size;
        OrientationHelper orientationHelper = this.j;
        if (orientationHelper == null || (viewFindCenterView = RecyclerViewExtensionKt.findCenterView(this.a, orientationHelper, null)) == null) {
            return 0;
        }
        RecyclerView.LayoutManager layoutManager = this.a.getLayoutManager();
        if ((layoutManager instanceof LinearLayoutManager) && layoutManager != null) {
            position = layoutManager.getPosition(viewFindCenterView);
        } else {
            position = 0;
        }
        C15W6 c15w6 = this.f;
        if (c15w6 != null) {
            size = ((ArrayList) c15w6.e).size();
        } else {
            size = 0;
        }
        if (position >= size) {
            if (LIZIZ()) {
                this.a.scrollToPosition(1);
                return 1;
            }
            this.a.scrollToPosition(0);
            return 0;
        }
        return position;
    }

    public final void setBannerAdapter(C15W6 c15w6) {
        this.f = c15w6;
    }

    public final void setIgnoreAnimCall(boolean z) {
        this.i = z;
    }

    public final void setSearchContainer(ConstraintLayout constraintLayout) {
        this.r = constraintLayout;
    }

    public final void setVideoProgressContainer(VideoCoverLayout videoCoverLayout) {
        this.d = videoCoverLayout;
    }

    public final void LIZ(boolean z) {
        if (z) {
            this.u.setVisibility(0);
            this.v.setVisibility(4);
        } else {
            this.u.setVisibility(4);
            this.v.setVisibility(0);
        }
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.deepfeed.wei.DeepFeedProductHeaderView", "com_bytedance_android_shopping_deepfeed_weights_DeepFeedProductHeaderView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setMute(boolean z) {
        C15W8 c15w8;
        ECVideoPlayerView videoPlayerView;
        C15W8 c15w82;
        ECVideoPlayerView videoPlayerView2;
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = this.a.findViewHolderForAdapterPosition(0);
        if (viewHolderFindViewHolderForAdapterPosition != null && (viewHolderFindViewHolderForAdapterPosition instanceof C15WB)) {
            View view = viewHolderFindViewHolderForAdapterPosition.itemView;
            if ((view instanceof C15W8) && (c15w82 = (C15W8) view) != null && (videoPlayerView2 = c15w82.getVideoPlayerView()) != null) {
                videoPlayerView2.mute(z);
            }
            if (!z) {
                View view2 = viewHolderFindViewHolderForAdapterPosition.itemView;
                if ((view2 instanceof C15W8) && (c15w8 = (C15W8) view2) != null && (videoPlayerView = c15w8.getVideoPlayerView()) != null) {
                    videoPlayerView.LJIILIIL();
                }
            }
        }
    }

    public final void LIZJ(int i, boolean z) {
        RunnableC20619415fZ runnableC20619415fZ;
        VideoCoverLayout videoCoverLayout;
        int i2 = this.k;
        this.k = i;
        float f = 0.0f;
        if (i == 0 && LIZIZ() && (videoCoverLayout = this.d) != null) {
            videoCoverLayout.setProgress(0.0f);
        }
        boolean z2 = false;
        if (i2 == 0 && this.k != 0 && LIZIZ()) {
            TimonTransmit.android_view_View_post(this.a, new Runnable() { // from class: X.15fu
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LJI();
                }
            });
            C15W6 c15w6 = this.f;
            if (c15w6 != null) {
                c15w6.n = false;
            }
            this.g.LIZJ = false;
            this.i = false;
            this.b.setFillCurrent(false);
            ProductCardProgressIndicator productCardProgressIndicator = this.b;
            if (this.i) {
                f = 1.0f;
            }
            productCardProgressIndicator.LIZIZ(f, i);
            this.h = null;
            LJFF();
        } else {
            ProductCardProgressIndicator productCardProgressIndicator2 = this.b;
            if (this.i) {
                f = 1.0f;
            }
            productCardProgressIndicator2.LIZIZ(f, i);
        }
        if (z && (runnableC20619415fZ = this.h) != null) {
            runnableC20619415fZ.run();
        }
        InterfaceC342360DNn interfaceC342360DNn = this.l;
        if (interfaceC342360DNn != null) {
            int i3 = this.k;
            if (i3 == getItemCount() - 1) {
                z2 = true;
            }
            interfaceC342360DNn.LIZ(i3, z2, this.i);
        }
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = this.a.findViewHolderForAdapterPosition(i);
        C15W6 c15w62 = this.f;
        if (c15w62 != null) {
            c15w62.LLLLJI(viewHolderFindViewHolderForAdapterPosition);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeepFeedProductHeaderView(Context context, AttributeSet attributeSet) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.e = new DeepFeedProductBannerIndicatorAnimator(this);
        C344450DVo c344450DVo = new C344450DVo();
        this.g = c344450DVo;
        this.n = new ACListenerS40S0100000_2(this, 872);
        this.B = new AObjectS827S0100000_35(this, 0);
        this.D = new AObjectS325S0100000_35(this, 0);
        this.E = new ASListenerS30S0100000_42(this, 5);
        this.F = new ArrayList();
        FrameLayout.inflate(context, R.layout.__res_0x7f0d3419, this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.u2__res_0x7f0a8a1b);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.b = (ProductCardProgressIndicator) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.gdu);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.c = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        VideoCoverLayout videoCoverLayout = (VideoCoverLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._4fm_res_0x7f0ac58b);
        if (videoCoverLayout != null) {
            videoCoverLayout.setCallback(new InterfaceC1792860we9() { // from class: X.15ez
                @Override // X.InterfaceC1792860we9
                public final void LIZLLL() {
                }

                @Override // X.InterfaceC1792860we9
                public final void LJ() {
                }

                @Override // X.InterfaceC1792860we9
                public final void LIZIZ() {
                    ConstraintLayout searchContainer = this.LIZ.getSearchContainer();
                    if (searchContainer != null) {
                        searchContainer.setVisibility(8);
                    }
                }

                @Override // X.InterfaceC1792860we9
                public final void LIZ() {
                    ConstraintLayout searchContainer;
                    DeepFeedProductHeaderView deepFeedProductHeaderView = this.LIZ;
                    if (deepFeedProductHeaderView.f7108t && (searchContainer = deepFeedProductHeaderView.getSearchContainer()) != null) {
                        searchContainer.setVisibility(0);
                    }
                    this.LIZ.LIZLLL();
                }

                @Override // X.InterfaceC1792860we9
                public final void LIZJ(float f) {
                    RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition;
                    C15W8 c15w8;
                    ECVideoPlayerView videoPlayerView;
                    DeepFeedProductHeaderView deepFeedProductHeaderView = this.LIZ;
                    float f2 = f * 100;
                    if (deepFeedProductHeaderView.LIZIZ() && (viewHolderFindViewHolderForAdapterPosition = deepFeedProductHeaderView.a.findViewHolderForAdapterPosition(0)) != null && (viewHolderFindViewHolderForAdapterPosition instanceof C15WB)) {
                        View view = viewHolderFindViewHolderForAdapterPosition.itemView;
                        if ((view instanceof C15W8) && (c15w8 = (C15W8) view) != null && (videoPlayerView = c15w8.getVideoPlayerView()) != null) {
                            videoPlayerView.seekTo(f2);
                        }
                    }
                }
            });
        } else {
            videoCoverLayout = null;
        }
        this.d = videoCoverLayout;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.x87);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.o = (SimpleDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.x9k);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        ProductMarqueeTextView productMarqueeTextView = (ProductMarqueeTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        this.p = productMarqueeTextView;
        productMarqueeTextView.setWeight(Integer.valueOf(LivePhotoEditExperiments.DEFAULT));
        int statusBarHeightNew = ScreenUtils.getStatusBarHeightNew();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.x79);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        ConstraintLayout constraintLayout = (ConstraintLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        this.q = constraintLayout;
        if (statusBarHeightNew > 0) {
            ViewGroup.LayoutParams layoutParams = constraintLayout.getLayoutParams();
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                marginLayoutParams.topMargin = statusBarHeightNew;
            }
        }
        this.r = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.x2z);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.w6e);
        ProductTextView productTextView = (ProductTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        productTextView.setWeight(Integer.valueOf(LivePhotoEditExperiments.DEFAULT));
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "apply(...)");
        this.s = productTextView;
        this.z = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.fdm);
        this.A = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.fa0);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.lq__res_0x7f0a4f89);
        PrimeHorizontalRecyclerView primeHorizontalRecyclerView = (PrimeHorizontalRecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        SmoothScrollLayoutManager smoothScrollLayoutManager = new SmoothScrollLayoutManager(context);
        smoothScrollLayoutManager.setItemPrefetchEnabled(false);
        smoothScrollLayoutManager.b = PluginResourcesKt.pluginResources(smoothScrollLayoutManager.a).getDisplayMetrics().density * 0.15f;
        primeHorizontalRecyclerView.setLayoutManager(smoothScrollLayoutManager);
        try {
            c344450DVo.attachToRecyclerView(primeHorizontalRecyclerView);
        } catch (IllegalStateException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.deepfeed.wei.DeepFeedProductHeaderView", "<i", "java/lang/IllegalStateException", ProfileManager.VERSION);
            String message = e.getMessage();
            ECExceptionMonitor.ensureNotReachHere(message == null ? "" : message);
        }
        primeHorizontalRecyclerView.addOnScrollListener(this.E);
        this.j = OrientationHelper.createOrientationHelper(primeHorizontalRecyclerView.getLayoutManager(), 0);
        primeHorizontalRecyclerView.setItemViewCacheSize(0);
        primeHorizontalRecyclerView.setTouchCallback(new ALambdaS873S0100000_42(this, 67));
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "apply(...)");
        this.a = primeHorizontalRecyclerView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.j6u);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        this.u = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.nsx);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "findViewById(...)");
        this.v = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9;
    }
}
