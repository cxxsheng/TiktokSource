package com.ss.android.ugc.aweme.dsp.common.arch;

import X.C1363370lTQ;
import X.C2189291AfU;
import X.C2193161Alj;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.activity.OnBackPressedCallback;
import androidx.activity.OnBackPressedDispatcher;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.res.ResourcesCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.theme.ThemeHelperKt;
import com.bytedance.ies.dmt.ui.widget.DoubleColorBallAnimationView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.dsp.MDPageKey;
import com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment;
import com.ss.android.ugc.aweme.dsp.common.arch.page.Page;
import com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaCommonParams;
import com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaLoggerUtil;
import com.ss.android.ugc.aweme.dsp.luna.MiniLunaPage;
import com.ss.android.ugc.aweme.dsp.luna.MiniLunaSceneName;
import com.ss.android.ugc.aweme.dsp.luna.MiniLunaSubPage;
import com.ss.android.ugc.aweme.dsp.playpage.widget.MDErrorView;
import com.ss.android.ugc.aweme.external.MiniLunaPageParams;
import com.ss.android.ugc.aweme.feed.ui.GifImageSpanUtilsKt;
import com.ss.android.ugc.aweme.miniluna.DspType;
import com.ss.android.ugc.aweme.player.player.PageContext;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import java.util.HashMap;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public abstract class MDBaseFragment extends Fragment implements SceneInterface {
    public final Page c;
    public MDPageKey d;
    public PageContext e;
    public C1363370lTQ f;
    public View g;
    public MDErrorView h;
    public DoubleColorBallAnimationView j;
    public boolean k;
    public Long l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f9590m;

    public MDBaseFragment() {
        this(0);
    }

    public void CV() {
        this.k = true;
    }

    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/dsp/common/arch/MDBaseFragment";
    }

    public String getSceneSimpleName() {
        return "MDBaseFragment";
    }

    public abstract void initView(View view);

    public abstract int layoutId();

    public abstract void observeLiveData();

    public abstract C1363370lTQ uV();

    public HashMap<String, String> xV() {
        return null;
    }

    public boolean wV() {
        return this.k;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        DoubleColorBallAnimationView doubleColorBallAnimationView = this.j;
        if (doubleColorBallAnimationView != null) {
            doubleColorBallAnimationView.LIZJ();
        }
        this.j = null;
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        this.f9590m = false;
        if (getUserVisibleHint()) {
            AV();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        this.f9590m = true;
        if (getUserVisibleHint()) {
            BV();
        }
    }

    public final void hideLoadingView() {
        DoubleColorBallAnimationView doubleColorBallAnimationView = this.j;
        if (doubleColorBallAnimationView != null) {
            if (doubleColorBallAnimationView.getParent() != null) {
                ViewParent parent = doubleColorBallAnimationView.getParent();
                Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) parent, doubleColorBallAnimationView);
            }
            DoubleColorBallAnimationView doubleColorBallAnimationView2 = this.j;
            if (doubleColorBallAnimationView2 != null) {
                doubleColorBallAnimationView2.LIZJ();
            }
        }
    }

    public void vV() {
        GifImageSpanUtilsKt.tryCatch(new ALambdaS851S0100000_20(this, 316), AFLambdaS353S0000000_1.get$arr$(280));
    }

    public void zV() {
        MDErrorView mDErrorView = this.h;
        if (mDErrorView != null && mDErrorView.getParent() != null) {
            ViewParent parent = mDErrorView.getParent();
            Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) parent, mDErrorView);
        }
    }

    public final void AV() {
        Long l;
        if (wV() && (l = this.l) != null) {
            long jLongValue = l.longValue();
            MiniLunaPageParams miniLunaPageParams = null;
            this.l = null;
            long jCurrentTimeMillis = System.currentTimeMillis() - jLongValue;
            MiniLunaCommonParams miniLunaCommonParamsLIZ = C2189291AfU.LIZ(this.e, DspType.MINI);
            PageContext pageContext = this.e;
            if (pageContext != null) {
                miniLunaPageParams = pageContext.g;
            }
            MiniLunaLoggerUtil.LJJ(jCurrentTimeMillis, miniLunaCommonParamsLIZ, miniLunaPageParams, xV());
        }
    }

    public final void BV() {
        MiniLunaPageParams miniLunaPageParams;
        if (!wV()) {
            return;
        }
        this.l = Long.valueOf(System.currentTimeMillis());
        MiniLunaCommonParams miniLunaCommonParamsLIZ = C2189291AfU.LIZ(this.e, DspType.MINI);
        PageContext pageContext = this.e;
        if (pageContext != null) {
            miniLunaPageParams = pageContext.g;
        } else {
            miniLunaPageParams = null;
        }
        MiniLunaLoggerUtil.LJIL(miniLunaCommonParamsLIZ, miniLunaPageParams, xV());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void showLoadingView() {
        Context context;
        ViewGroup viewGroup;
        View view = this.g;
        if (((view instanceof FrameLayout) || (view instanceof ConstraintLayout)) && (context = getContext()) != null) {
            ConstraintLayout.LayoutParams layoutParams = null;
            if (this.j == null) {
                this.j = new DoubleColorBallAnimationView(context, null, 0, "aweme_dsp_impl_MDBaseFragment");
                View view2 = this.g;
                if (view2 instanceof FrameLayout) {
                    FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams((int) UIUtils.dip2Px(context, 32.0f), (int) UIUtils.dip2Px(context, 32.0f));
                    layoutParams2.gravity = 17;
                    layoutParams = layoutParams2;
                } else if (view2 instanceof ConstraintLayout) {
                    ConstraintLayout.LayoutParams layoutParams3 = new ConstraintLayout.LayoutParams((int) UIUtils.dip2Px(context, 32.0f), (int) UIUtils.dip2Px(context, 32.0f));
                    layoutParams3.topToTop = 0;
                    layoutParams3.bottomToBottom = 0;
                    layoutParams3.startToStart = 0;
                    layoutParams3.endToEnd = 0;
                    layoutParams = layoutParams3;
                }
                DoubleColorBallAnimationView doubleColorBallAnimationView = this.j;
                if (doubleColorBallAnimationView != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(doubleColorBallAnimationView, layoutParams);
                }
            }
            DoubleColorBallAnimationView doubleColorBallAnimationView2 = this.j;
            if (doubleColorBallAnimationView2 != null) {
                if (doubleColorBallAnimationView2.getParent() != null) {
                    ViewParent parent = doubleColorBallAnimationView2.getParent();
                    Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) parent, doubleColorBallAnimationView2);
                }
                View view3 = this.g;
                if ((view3 instanceof ViewGroup) && (viewGroup = (ViewGroup) view3) != null) {
                    viewGroup.addView(this.j);
                }
                DoubleColorBallAnimationView doubleColorBallAnimationView3 = this.j;
                if (doubleColorBallAnimationView3 != null) {
                    doubleColorBallAnimationView3.LIZIZ();
                }
            }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MDBaseFragment(int i) {
        this(Page.Null);
        Page.Companion.getClass();
    }

    public MDBaseFragment(Page page) {
        Intrinsics.checkNotNullParameter(page, "page");
        this.c = page;
    }

    @Override // androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        if (this.f9590m) {
            if (z) {
                BV();
            } else {
                AV();
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        PageContext pageContext;
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        Bundle arguments = getArguments();
        if (arguments != null && arguments.getBoolean("mini_luna")) {
            CV();
        }
        this.d = C2193161Alj.LIZ();
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            pageContext = (PageContext) arguments2.getParcelable("EXTRA_KEY_PAGE_CONTEXT");
        } else {
            pageContext = null;
        }
        this.e = pageContext;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void FV(View.OnClickListener onClickListener) {
        ViewGroup viewGroup;
        View view = this.g;
        if (!(view instanceof FrameLayout) && !(view instanceof ConstraintLayout)) {
            return;
        }
        ConstraintLayout.LayoutParams layoutParams = null;
        if (this.h == null) {
            this.h = new MDErrorView(getContext(), null);
            View view2 = this.g;
            if (view2 instanceof FrameLayout) {
                FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
                layoutParams2.gravity = 17;
                layoutParams = layoutParams2;
            } else if (view2 instanceof ConstraintLayout) {
                ConstraintLayout.LayoutParams layoutParams3 = new ConstraintLayout.LayoutParams(-2, -2);
                layoutParams3.topToTop = 0;
                layoutParams3.bottomToBottom = 0;
                layoutParams3.startToStart = 0;
                layoutParams3.endToEnd = 0;
                layoutParams = layoutParams3;
            }
            MDErrorView mDErrorView = this.h;
            if (mDErrorView != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(mDErrorView, layoutParams);
            }
        }
        MDErrorView mDErrorView2 = this.h;
        if (mDErrorView2 != null) {
            if (mDErrorView2.getParent() != null) {
                ViewParent parent = mDErrorView2.getParent();
                Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) parent, mDErrorView2);
            }
            mDErrorView2.setRetryClickListener(onClickListener);
            View view3 = this.g;
            if ((view3 instanceof ViewGroup) && (viewGroup = (ViewGroup) view3) != null) {
                viewGroup.addView(this.h);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        OnBackPressedDispatcher onBackPressedDispatcher;
        PageContext pageContext;
        MiniLunaPageParams miniLunaPageParams;
        String page;
        super.onCreate(bundle);
        if (wV() && (pageContext = this.e) != null && (miniLunaPageParams = pageContext.f) != null) {
            MiniLunaSceneName scene = this.c.getScene();
            if (scene != null) {
                miniLunaPageParams.setSceneName(scene.getSceneName());
            }
            MiniLunaPage page2 = this.c.getPage();
            if (page2 != null) {
                miniLunaPageParams.setMiniPage(page2.getPage());
            }
            MiniLunaSubPage subPage = this.c.getSubPage();
            if (subPage == null || (page = subPage.getPage()) == null) {
                page = "";
            }
            miniLunaPageParams.setMiniSubPage(page);
        }
        FragmentActivity activity = getActivity();
        if (activity != null && (onBackPressedDispatcher = activity.getOnBackPressedDispatcher()) != null) {
            onBackPressedDispatcher.addCallback(this, new OnBackPressedCallback() { // from class: X.0X19
                @Override // androidx.activity.OnBackPressedCallback
                public final void handleOnBackPressed() {
                    MDBaseFragment mDBaseFragment = this.LIZ;
                    mDBaseFragment.getClass();
                    if (mDBaseFragment instanceof C2193661AmX) {
                        this.LIZ.vV();
                    } else {
                        setEnabled(false);
                        FragmentActivity activity2 = this.LIZ.getActivity();
                        if (activity2 != null) {
                            activity2.onBackPressed();
                        }
                    }
                    try {
                        C0XNK.LJII.LJIILIIL("onBackPressed", false, null);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ds.com.arc.MDBaseFragment$handleBackPress$1", "com_ss_android_ugc_aweme_dsp_common_arch_MDBaseFragment$handleBackPress$1_com_bytedance_android_replay_business_viewinfo_ViewActionLancet_handleOnBackPressed", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }

                {
                    super(true);
                }
            });
        }
        C1363370lTQ c1363370lTQUV = uV();
        if (c1363370lTQUV != null) {
            c1363370lTQUV.b = this.e;
        } else {
            c1363370lTQUV = null;
        }
        this.f = c1363370lTQUV;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initView(view);
        observeLiveData();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, layoutId(), viewGroup, false);
        this.g = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public static void EV(MDBaseFragment mDBaseFragment, String str, String str2, String str3, boolean z, int i, int i2) {
        boolean z2;
        if ((i2 & 1) != 0) {
            str = "";
        }
        if ((i2 & 2) != 0) {
            str2 = "";
        }
        if ((i2 & 4) != 0) {
            str3 = "";
        }
        if ((i2 & 8) != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if ((i2 & 16) != 0) {
            z = false;
        }
        if ((i2 & 32) != 0) {
            i = 0;
        }
        MDErrorView mDErrorView = mDBaseFragment.h;
        if (mDErrorView != null) {
            mDErrorView.LIZJ(str, str2, str3);
            mDErrorView.setImageVisibility(z2);
            if (z && !TiktokSkinHelper.isNightMode()) {
                mDErrorView.getContext().getApplicationInfo();
                ImageView imageView = mDErrorView.a;
                if (imageView != null) {
                    Context context = mDErrorView.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    imageView.setImageDrawable(ThemeHelperKt.getNightDrawable(context, R.drawable.__res_0x7f0840bf));
                }
                TextView textView = mDErrorView.b;
                if (textView != null) {
                    textView.setTextColor(ResourcesCompat.getColor(mDErrorView.getResources(), R.color.__res_0x7f060095, mDErrorView.getContext().getTheme()));
                }
                TextView textView2 = mDErrorView.c;
                if (textView2 != null) {
                    textView2.setTextColor(ResourcesCompat.getColor(mDErrorView.getResources(), R.color.__res_0x7f060097, mDErrorView.getContext().getTheme()));
                }
                TextView textView3 = mDErrorView.d;
                if (textView3 != null) {
                    textView3.setTextColor(ResourcesCompat.getColor(textView3.getResources(), R.color.__res_0x7f060095, textView3.getContext().getTheme()));
                    textView3.setBackgroundResource(R.drawable.__res_0x7f084592);
                }
            }
            if (i != 0) {
                mDErrorView.setLogo(i);
            }
        }
    }
}
