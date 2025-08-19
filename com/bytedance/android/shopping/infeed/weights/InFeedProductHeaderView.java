package com.bytedance.android.shopping.infeed.weights;

import X.C0XNL;
import X.C15VZ;
import X.C15W7;
import X.C15WD;
import X.C20572115Vc;
import X.C344430DVm;
import X.C357840Dtj;
import X.InterfaceC342360DNn;
import X.RunnableC20619515fa;
import Y.ACListenerS40S0100000_2;
import Y.AObjectS331S0100000_42;
import Y.AObjectS828S0100000_40;
import Y.ASListenerS30S0100000_42;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.OrientationHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.utils.ScreenUtils;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.api.video.ECVideoPlayerView;
import com.bytedance.android.shopping.feed.utils.RecyclerViewExtensionKt;
import com.bytedance.android.shopping.infeed.data.idl.HeaderBannerItemType;
import com.bytedance.android.shopping.infeed.ui.InFeedProductBannerIndicatorAnimator;
import com.bytedance.android.shopping.inflow.cardui.product.header.indicator.ProductCardProgressIndicator;
import com.bytedance.android.shopping.inflow.cardui.product.header.layoutmanager.SmoothScrollLayoutManager;
import com.bytedance.android.shopping.widget.banner.PrimeHorizontalRecyclerView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes38.dex */
public final class InFeedProductHeaderView extends FrameLayout {
    public static final /* synthetic */ int v = 0;
    public final PrimeHorizontalRecyclerView a;
    public final InFeedProductHeaderNumIndicator b;
    public final ProductCardProgressIndicator c;
    public final FrameLayout d;
    public ProductCardProgressIndicator e;
    public final InFeedProductBannerIndicatorAnimator f;
    public C15W7 g;
    public final C344430DVm h;
    public RunnableC20619515fa i;
    public boolean j;
    public final OrientationHelper k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public InterfaceC342360DNn f7139m;
    public View.OnClickListener n;
    public final ACListenerS40S0100000_2 o;
    public boolean p;
    public final AObjectS828S0100000_40 q;
    public Function1<? super Boolean, Unit> r;
    public final AObjectS331S0100000_42 s;

    /* renamed from: t, reason: collision with root package name */
    public final ASListenerS30S0100000_42 f7140t;
    public final List<C15WD> u;

    public final C15W7 getBannerAdapter() {
        return this.g;
    }

    public final boolean getIgnoreAnimCall() {
        return this.j;
    }

    public final C344430DVm getOverScrollSnapHelper() {
        return this.h;
    }

    public final ProductCardProgressIndicator getProgressIndicator() {
        return this.c;
    }

    public final PrimeHorizontalRecyclerView getRecyclerView() {
        return this.a;
    }

    public final ProductCardProgressIndicator getVideoProgress() {
        return this.e;
    }

    public final FrameLayout getVideoProgressContainer() {
        return this.d;
    }

    public final int getItemCount() {
        C15W7 c15w7 = this.g;
        if (c15w7 != null) {
            return ((ArrayList) c15w7.d).size();
        }
        return 0;
    }

    public final void LJ() {
        if ((this.l != 0 || !LIZIZ()) && !this.j && this.l < getItemCount()) {
            this.f.LIZIZ();
        }
    }

    public final boolean LIZIZ() {
        List<C15WD> list = this.u;
        if (list == null || ((ArrayList) list).size() <= 0) {
            return false;
        }
        if (((C15WD) ((ArrayList) this.u).get(0)).LIZ != HeaderBannerItemType.LivePlayback && ((C15WD) ((ArrayList) this.u).get(0)).LIZ != HeaderBannerItemType.CoverVideo) {
            return false;
        }
        return true;
    }

    public final void LIZLLL() {
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition;
        C20572115Vc c20572115Vc;
        ECVideoPlayerView videoPlayerView;
        if (LIZIZ() && (viewHolderFindViewHolderForAdapterPosition = this.a.findViewHolderForAdapterPosition(0)) != null && (viewHolderFindViewHolderForAdapterPosition instanceof C15VZ)) {
            View view = viewHolderFindViewHolderForAdapterPosition.itemView;
            if ((view instanceof C20572115Vc) && (c20572115Vc = (C20572115Vc) view) != null && (videoPlayerView = c20572115Vc.getVideoPlayerView()) != null) {
                videoPlayerView.play();
            }
        }
    }

    public final void LJFF() {
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition;
        C20572115Vc c20572115Vc;
        ECVideoPlayerView videoPlayerView;
        if (LIZIZ() && (viewHolderFindViewHolderForAdapterPosition = this.a.findViewHolderForAdapterPosition(0)) != null && (viewHolderFindViewHolderForAdapterPosition instanceof C15VZ)) {
            View view = viewHolderFindViewHolderForAdapterPosition.itemView;
            if ((view instanceof C20572115Vc) && (c20572115Vc = (C20572115Vc) view) != null && (videoPlayerView = c20572115Vc.getVideoPlayerView()) != null) {
                videoPlayerView.stop();
            }
        }
    }

    public final int getCurrentSelected() {
        View viewFindCenterView;
        int position;
        int size;
        OrientationHelper orientationHelper = this.k;
        if (orientationHelper == null || (viewFindCenterView = RecyclerViewExtensionKt.findCenterView(this.a, orientationHelper, null)) == null) {
            return 0;
        }
        RecyclerView.LayoutManager layoutManager = this.a.getLayoutManager();
        if ((layoutManager instanceof LinearLayoutManager) && layoutManager != null) {
            position = layoutManager.getPosition(viewFindCenterView);
        } else {
            position = 0;
        }
        C15W7 c15w7 = this.g;
        if (c15w7 != null) {
            size = ((ArrayList) c15w7.d).size();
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

    public final void setBannerAdapter(C15W7 c15w7) {
        this.g = c15w7;
    }

    public final void setIgnoreAnimCall(boolean z) {
        this.j = z;
    }

    public final void setVideoProgress(ProductCardProgressIndicator productCardProgressIndicator) {
        this.e = productCardProgressIndicator;
    }

    public final void LIZ(boolean z) {
        if (z) {
            this.d.setVisibility(0);
            this.c.setVisibility(4);
        } else {
            this.d.setVisibility(8);
            this.c.setVisibility(0);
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.inf8.wei.inf84", "com_bytedance_android_shopping_infeed_weights_InFeedProductHeaderView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setMute(boolean z) {
        C20572115Vc c20572115Vc;
        ECVideoPlayerView videoPlayerView;
        this.p = z;
        C15W7 c15w7 = this.g;
        if (c15w7 != null) {
            c15w7.b = z;
        }
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = this.a.findViewHolderForAdapterPosition(0);
        if (viewHolderFindViewHolderForAdapterPosition != null && (viewHolderFindViewHolderForAdapterPosition instanceof C15VZ)) {
            View view = viewHolderFindViewHolderForAdapterPosition.itemView;
            if ((view instanceof C20572115Vc) && (c20572115Vc = (C20572115Vc) view) != null && (videoPlayerView = c20572115Vc.getVideoPlayerView()) != null) {
                videoPlayerView.mute(z);
            }
        }
    }

    public final void LIZJ(int i) {
        int i2 = this.l;
        this.l = i;
        this.b.LIZ(i + 1, getItemCount());
        boolean z = true;
        float f = 0.0f;
        if (this.l == 0 && LIZIZ()) {
            ProductCardProgressIndicator productCardProgressIndicator = this.e;
            if (productCardProgressIndicator != null) {
                productCardProgressIndicator.LIZJ(0.0f);
            }
            LIZ(true);
        }
        if (i2 == 0 && this.l != 0 && LIZIZ()) {
            TimonTransmit.android_view_View_post(this.a, new Runnable() { // from class: X.15fw
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LJFF();
                }
            });
            LIZ(false);
            C15W7 c15w7 = this.g;
            if (c15w7 != null) {
                c15w7.f4191m = false;
            }
            this.h.LIZJ = false;
            this.j = false;
            this.c.setFillCurrent(false);
            ProductCardProgressIndicator productCardProgressIndicator2 = this.c;
            if (this.j) {
                f = 1.0f;
            }
            productCardProgressIndicator2.LIZIZ(f, i);
            this.i = null;
            LJ();
        } else {
            ProductCardProgressIndicator productCardProgressIndicator3 = this.c;
            if (this.j) {
                f = 1.0f;
            }
            productCardProgressIndicator3.LIZIZ(f, i);
        }
        RunnableC20619515fa runnableC20619515fa = this.i;
        if (runnableC20619515fa != null) {
            runnableC20619515fa.run();
        }
        InterfaceC342360DNn interfaceC342360DNn = this.f7139m;
        if (interfaceC342360DNn != null) {
            int i3 = this.l;
            if (i3 != getItemCount() - 1) {
                z = false;
            }
            interfaceC342360DNn.LIZ(i3, z, this.j);
        }
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = this.a.findViewHolderForAdapterPosition(i);
        C15W7 c15w72 = this.g;
        if (c15w72 != null) {
            c15w72.LLLLIL(viewHolderFindViewHolderForAdapterPosition);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InFeedProductHeaderView(Context context, AttributeSet attributeSet) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f = new InFeedProductBannerIndicatorAnimator(this);
        C344430DVm c344430DVm = new C344430DVm();
        this.h = c344430DVm;
        this.o = new ACListenerS40S0100000_2(this, 880);
        this.p = true;
        this.q = new AObjectS828S0100000_40(this, 0);
        this.s = new AObjectS331S0100000_42(this, 2);
        this.f7140t = new ASListenerS30S0100000_42(this, 7);
        this.u = new ArrayList();
        FrameLayout.inflate(context, R.layout.__res_0x7f0d344b, this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.u2__res_0x7f0a8a1b);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.c = (ProductCardProgressIndicator) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._4fm_res_0x7f0ac58b);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.d = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.e = (ProductCardProgressIndicator) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._4h2_res_0x7f0ac5ed);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.lq__res_0x7f0a4f89);
        PrimeHorizontalRecyclerView primeHorizontalRecyclerView = (PrimeHorizontalRecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        SmoothScrollLayoutManager smoothScrollLayoutManager = new SmoothScrollLayoutManager(context);
        smoothScrollLayoutManager.setItemPrefetchEnabled(false);
        primeHorizontalRecyclerView.setLayoutManager(smoothScrollLayoutManager);
        try {
            c344430DVm.attachToRecyclerView(primeHorizontalRecyclerView);
        } catch (IllegalStateException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.inf8.wei.inf84", "<i", "java/lang/IllegalStateException", ProfileManager.VERSION);
            String message = e.getMessage();
            ECExceptionMonitor.ensureNotReachHere(message == null ? "" : message);
        }
        primeHorizontalRecyclerView.addOnScrollListener(this.f7140t);
        this.k = OrientationHelper.createOrientationHelper(primeHorizontalRecyclerView.getLayoutManager(), 0);
        primeHorizontalRecyclerView.setItemViewCacheSize(0);
        primeHorizontalRecyclerView.setTouchCallback(new ALambdaS873S0100000_42(this, 70));
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "apply(...)");
        this.a = primeHorizontalRecyclerView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.rz0);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        InFeedProductHeaderNumIndicator inFeedProductHeaderNumIndicator = (InFeedProductHeaderNumIndicator) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        this.b = inFeedProductHeaderNumIndicator;
        int statusBarHeightNew = ScreenUtils.getStatusBarHeightNew();
        if (statusBarHeightNew > 0) {
            ViewGroup.LayoutParams layoutParams = inFeedProductHeaderNumIndicator.getLayoutParams();
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                marginLayoutParams.topMargin = statusBarHeightNew + C357840Dtj.LIZIZ(52);
            }
        }
    }
}
