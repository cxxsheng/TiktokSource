package com.ss.android.ugc.aweme.panel;

import X.AbstractC1338620kpV;
import X.C03BC;
import X.C1024360ced;
import X.C14HE;
import X.C1897210zMS;
import X.C552300Leb;
import X.C564520LyJ;
import X.C920003bv;
import X.InterfaceC1067450dm8;
import X.InterfaceC1334110kiE;
import X.InterfaceC2287261EXx;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS25S0200000_12;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.GlobalProxyLancet;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.aweme.track.chain.ITrackContext;
import com.ss.android.ugc.aweme.AvOutsideServiceImpl;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.adapter.AbstractFeedAdapter;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.music.ui.CheckableImageView;
import com.ss.android.ugc.aweme.panel.BaseCollectAndRecordFeedPanel;
import com.ss.android.ugc.aweme.utils.ViewExtentionKt;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes22.dex */
public abstract class BaseCollectAndRecordFeedPanel extends AbstractC1338620kpV {
    public static final /* synthetic */ int q4 = 0;
    public CheckableImageView C3;
    public DmtTextView G3;
    public DuxButton H3;
    public final FeedParam P2;
    public DuxButton P3;
    public final Bundle T2;
    public ViewGroup V2;
    public final int V3;
    public final int b4;
    public final int k4;
    public final int l4;
    public int m4;
    public boolean n4;
    public LinearLayout o3;
    public final Lazy o4;
    public final Lazy p4;

    public abstract int B();

    public abstract void G();

    public abstract void I();

    @Override // X.AbstractC1338620kpV, X.C0LMC, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel, com.ss.android.ugc.aweme.feed.panel.IBaseListFragmentPanel, X.InterfaceC20053613Rr
    public /* bridge */ /* synthetic */ void onLogInfoEvent(long j, long j2, String str) {
        C1024360ced.LIZ(this, j, j2, str);
    }

    @Override // X.AbstractC1338620kpV
    public final void u(View view) {
    }

    public int D() {
        return this.l4;
    }

    public int E() {
        return this.k4;
    }

    @Override // X.AbstractC1338620kpV
    public final boolean w() {
        return this.n4;
    }

    public final HashMap<String, String> C() {
        return (HashMap) this.p4.getValue();
    }

    public void A() {
        CheckableImageView checkableImageView = this.C3;
        if (checkableImageView != null) {
            checkableImageView.LJI();
            checkableImageView.setOnStateChangeListener(new InterfaceC1334110kiE() { // from class: X.0klb
                @Override // X.InterfaceC1334110kiE
                public final void onAnimationEnd() {
                }

                @Override // X.InterfaceC1334110kiE
                public final void onStateChange(int i) {
                    this.LIZ.L();
                }
            });
        }
        this.m4 = 1;
    }

    public void K() {
        CheckableImageView checkableImageView = this.C3;
        if (checkableImageView != null) {
            checkableImageView.LJI();
            checkableImageView.setOnStateChangeListener(new InterfaceC1334110kiE() { // from class: X.0kla
                @Override // X.InterfaceC1334110kiE
                public final void onAnimationEnd() {
                }

                @Override // X.InterfaceC1334110kiE
                public final void onStateChange(int i) {
                    this.LIZ.M();
                }
            });
        }
        this.m4 = 0;
    }

    public final void H() {
        Aweme currentAweme;
        String aid;
        Boolean boolValueOf;
        if (this.n4 && (currentAweme = getCurrentAweme()) != null && (aid = currentAweme.getAid()) != null && !StringsKt__StringsKt.isBlank(aid) && (boolValueOf = Boolean.valueOf(!((List) this.o4.getValue()).contains(aid))) != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            ViewGroup viewGroup = this.V2;
            if (viewGroup != null) {
                ViewExtentionKt.LIZIZ(viewGroup, !zBooleanValue);
            }
            LLZLLIL(zBooleanValue);
        }
    }

    public final void L() {
        this.m4 = 1;
        Context context = getContext();
        if (context == null) {
            return;
        }
        String string = context.getString(this.b4);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        DmtTextView dmtTextView = this.G3;
        if (dmtTextView != null) {
            dmtTextView.setText(string);
            dmtTextView.setContentDescription(string);
            C1897210zMS.LIZIZ(dmtTextView, string);
        }
        CheckableImageView checkableImageView = this.C3;
        if (checkableImageView != null) {
            checkableImageView.setImageResource(R.drawable.__res_0x7f081773);
        }
    }

    public final void M() {
        this.m4 = 0;
        Context context = getContext();
        if (context == null) {
            return;
        }
        String string = context.getString(B());
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        DmtTextView dmtTextView = this.G3;
        if (dmtTextView != null) {
            dmtTextView.setText(string);
            dmtTextView.setContentDescription(string);
            C1897210zMS.LIZIZ(dmtTextView, string);
        }
        CheckableImageView checkableImageView = this.C3;
        if (checkableImageView != null) {
            checkableImageView.setImageResource(R.drawable.__res_0x7f081772);
        }
    }

    @Override // X.AbstractC1338620kpV, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel, X.InterfaceC1978907iK
    public final void onAdapterFinish() {
        ViewGroup.LayoutParams layoutParams;
        super.onAdapterFinish();
        int i = C14HE.LJIIL;
        C14HE c14he = C920003bv.LIZ;
        Activity activity = getActivity();
        c14he.getClass();
        if (C14HE.LJIIIZ(activity) < 52) {
            LinearLayout linearLayout = this.o3;
            if (linearLayout != null) {
                C552300Leb.LIZLLL(linearLayout, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 36, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            }
            DuxButton duxButton = this.H3;
            if (duxButton != null) {
                duxButton.setMinHeight(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 36, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            }
            DuxButton duxButton2 = this.H3;
            if (duxButton2 != null) {
                duxButton2.setMinimumHeight(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 36, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            }
            DuxButton duxButton3 = this.H3;
            if (duxButton3 != null && (layoutParams = duxButton3.getLayoutParams()) != null) {
                layoutParams.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 36, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                DuxButton duxButton4 = this.H3;
                if (duxButton4 != null) {
                    duxButton4.requestLayout();
                }
            }
        }
    }

    @Override // X.AbstractC1338620kpV
    public void x(View view) {
        G();
    }

    @Override // X.AbstractC1338620kpV
    public final void y(boolean z) {
        if (!z) {
            H();
        }
    }

    public final void J(boolean z) {
        DuxButton duxButton = this.H3;
        if (duxButton != null) {
            ViewExtentionKt.LIZIZ(duxButton, !z);
        }
        DuxButton duxButton2 = this.P3;
        if (duxButton2 != null) {
            ViewExtentionKt.LIZIZ(duxButton2, z);
        }
    }

    public final List<ITrackContext> F(Aweme aweme) {
        String aid;
        InterfaceC1067450dm8 trackNode = null;
        if (aweme == null || (aid = aweme.getAid()) == null || StringsKt__StringsKt.isBlank(aid)) {
            return null;
        }
        getFeedContext();
        IFeedViewHolder viewHolderByAwemeId = getViewHolderByAwemeId(aid);
        if (viewHolderByAwemeId != null) {
            trackNode = viewHolderByAwemeId.getTrackNode();
        }
        return C03BC.LIZIZ(trackNode);
    }

    @Override // X.AbstractC1338620kpV
    public View z(RelativeLayout relativeLayout) {
        LinearLayout linearLayout;
        CheckableImageView checkableImageView;
        DmtTextView dmtTextView;
        DuxButton duxButton;
        DuxButton duxButton2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), this.V3, relativeLayout, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        this.V2 = viewGroup;
        ViewGroup.LayoutParams layoutParams = null;
        if (viewGroup != null) {
            linearLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.d6_);
        } else {
            linearLayout = null;
        }
        this.o3 = linearLayout;
        ViewGroup viewGroup2 = this.V2;
        if (viewGroup2 != null) {
            checkableImageView = (CheckableImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.d7k);
        } else {
            checkableImageView = null;
        }
        this.C3 = checkableImageView;
        ViewGroup viewGroup3 = this.V2;
        if (viewGroup3 != null) {
            dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup3, R.id.d7x);
        } else {
            dmtTextView = null;
        }
        this.G3 = dmtTextView;
        ViewGroup viewGroup4 = this.V2;
        if (viewGroup4 != null) {
            duxButton = (DuxButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup4, R.id.yy4);
        } else {
            duxButton = null;
        }
        this.H3 = duxButton;
        ViewGroup viewGroup5 = this.V2;
        if (viewGroup5 != null) {
            duxButton2 = (DuxButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup5, R.id.yy5);
        } else {
            duxButton2 = null;
        }
        this.P3 = duxButton2;
        DuxButton duxButton3 = this.H3;
        if (duxButton3 != null) {
            duxButton3.setText(getContext().getResources().getString(E()));
        }
        if (ABManager.getInstance().getBooleanValue(true, "music_detail_big_font", 31744, false) && LargeFontModeService.LIZ().isLargeFontMode()) {
            CheckableImageView checkableImageView2 = this.C3;
            if (checkableImageView2 != null) {
                layoutParams = checkableImageView2.getLayoutParams();
            }
            if (layoutParams != null) {
                layoutParams.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 24, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                layoutParams.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 24, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            }
            CheckableImageView checkableImageView3 = this.C3;
            if (checkableImageView3 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(checkableImageView3, layoutParams);
            }
            DuxButton duxButton4 = this.H3;
            if (duxButton4 != null) {
                duxButton4.setIconSize(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 24, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            }
            DuxButton duxButton5 = this.P3;
            if (duxButton5 != null) {
                duxButton5.setIconSize(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 24, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            }
        }
        DuxButton duxButton6 = this.H3;
        if (duxButton6 != null) {
            duxButton6.setIconResource(D());
        }
        DuxButton duxButton7 = this.P3;
        if (duxButton7 != null) {
            duxButton7.setIconResource(D());
        }
        LinearLayout linearLayout2 = this.o3;
        if (linearLayout2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout2, new ACListenerS25S0200000_12(linearLayout2, this, 22));
        }
        if (!AvOutsideServiceImpl.LIZ().publishService().appSupportPublish()) {
            DuxButton duxButton8 = this.H3;
            if (duxButton8 != null) {
                duxButton8.setVisibility(8);
            }
            DuxButton duxButton9 = this.P3;
            if (duxButton9 != null) {
                duxButton9.setVisibility(8);
            }
        }
        DuxButton duxButton10 = this.H3;
        if (duxButton10 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxButton10, new ACListenerS16S0200000_2(duxButton10, this, 848));
        }
        DuxButton duxButton11 = this.P3;
        if (duxButton11 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxButton11, new ACListenerS16S0200000_2(duxButton11, this, 849));
        }
        this.mAdapter.u = true;
        C564520LyJ.LIZ(this.H3);
        C564520LyJ.LIZ(this.P3);
        C564520LyJ.LIZ(this.o3);
        return this.V2;
    }

    @Override // X.AbstractC1338620kpV, X.C0LMC, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel, X.AbstractC1979207iN, X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public final void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.mViewPager.LJIIIZ(new InterfaceC2287261EXx() { // from class: X.0klZ
            @Override // X.InterfaceC2287261EXx
            public final /* synthetic */ void RR() {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrollStateChanged(int i) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrolled(int i, float f, int i2) {
            }

            @Override // X.InterfaceC2287261EXx, androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final /* synthetic */ void onPageSelected(int i) {
            }

            @Override // X.InterfaceC2287261EXx
            public final void onCurrentPageDataChanged() {
                this.a.G();
                AbstractFeedAdapter mAdapter = this.a.mAdapter;
                Intrinsics.checkNotNullExpressionValue(mAdapter, "mAdapter");
                int iLIZ = C20347114ck.LIZ(mAdapter);
                if (iLIZ > 0) {
                    this.a.mAdapter.getItem(iLIZ - 1);
                }
                if (iLIZ < this.a.mAdapter.getItems().size()) {
                    this.a.mAdapter.getItem(iLIZ + 1);
                }
                BaseCollectAndRecordFeedPanel baseCollectAndRecordFeedPanel = this.a;
                baseCollectAndRecordFeedPanel.v(baseCollectAndRecordFeedPanel.getCurrentAweme(), this.a.P2);
                this.a.H();
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseCollectAndRecordFeedPanel(FeedParam feedParam, Bundle bundle) {
        super(feedParam);
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        this.P2 = feedParam;
        this.T2 = bundle;
        this.V3 = R.layout.__res_0x7f0d06fd;
        this.b4 = R.string.__res_0x7f1123bf;
        this.k4 = R.string.__res_0x7f112434;
        this.l4 = R.drawable.__res_0x7f081775;
        this.o4 = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 520));
        this.p4 = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(788));
    }
}
