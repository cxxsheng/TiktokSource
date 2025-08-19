package com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.quick.presenter;

import X.AbstractC1230380i0v;
import Y.ACListenerS40S0100000_2;
import Y.ASListenerS34S0100000_48;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.util.ScreenUtil;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.quick.presenter.ClickDescFeedLayerReturnBtnPresenter;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.widget.LayerMaskNestedScrollView;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes44.dex */
public final class ClickDescFeedLayerReturnBtnPresenter extends AbstractC1230380i0v implements ByteXGenericLifecycleObserver {
    public final ILargeFontModeService A;
    public final Fragment q;
    public RecyclerView r;
    public FrameLayout s;

    /* renamed from: t, reason: collision with root package name */
    public ImageView f9951t;
    public LayerMaskNestedScrollView u;
    public boolean v;
    public int w;
    public LinearLayout x;
    public int y;
    public final double z;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_RESUME) {
            onActivityResume();
        }
    }

    @Override // X.AbstractC1230380i0v
    public final void LJJIJLIJ() {
        getQuery().LJJ(new ALambdaS879S0100000_48(this, 125));
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onActivityResume() {
        FrameLayout frameLayout = this.s;
        if (frameLayout != null) {
            TimonTransmit.android_view_View_post(frameLayout, new Runnable() { // from class: X.1DVR
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Integer numValueOf;
                    FrameLayout frameLayout2;
                    LayerMaskNestedScrollView layerMaskNestedScrollView = this.a.u;
                    if (layerMaskNestedScrollView != null) {
                        numValueOf = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(layerMaskNestedScrollView));
                    } else {
                        numValueOf = null;
                    }
                    int iLJI = C0G0D.LJI(numValueOf);
                    ClickDescFeedLayerReturnBtnPresenter clickDescFeedLayerReturnBtnPresenter = this.a;
                    if (iLJI > clickDescFeedLayerReturnBtnPresenter.w && (frameLayout2 = clickDescFeedLayerReturnBtnPresenter.s) != null) {
                        frameLayout2.setVisibility(0);
                        frameLayout2.setScaleX(1.0f);
                        frameLayout2.setScaleY(1.0f);
                    }
                }
            });
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ClickDescFeedLayerReturnBtnPresenter(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.q = fragment;
        this.z = 0.86d;
        this.A = LargeFontModeService.LIZ();
    }

    @Override // X.AbstractC1230380i0v
    public final void LJJIL(QModel qModel) {
        int screenHeight;
        this.r = (RecyclerView) getQuery().LJIIJ(R.id.vvs).LJJIJL();
        this.s = (FrameLayout) getQuery().LJIIJ(R.id.v63).LJJIJL();
        this.f9951t = (ImageView) getQuery().LJIIJ(R.id.v64).LJJIJL();
        FrameLayout frameLayout = this.s;
        if (frameLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout, new ACListenerS40S0100000_2(this, 2095));
        }
        LayerMaskNestedScrollView layerMaskNestedScrollView = (LayerMaskNestedScrollView) getQuery().LJIIJ(R.id.sr_).LJJIJL();
        if (layerMaskNestedScrollView != null) {
            if (layerMaskNestedScrollView.getMeasuredHeight() > 0) {
                screenHeight = layerMaskNestedScrollView.getMeasuredHeight();
            } else {
                screenHeight = ScreenUtil.INSTANCE.getScreenHeight();
            }
            this.y = screenHeight;
        } else {
            layerMaskNestedScrollView = null;
        }
        this.u = layerMaskNestedScrollView;
        this.x = (LinearLayout) getQuery().LJIIJ(R.id.content_layout).LJJIJL();
        if (this.A.isLargeFontMode()) {
            FrameLayout frameLayout2 = this.s;
            if (frameLayout2 != null) {
                ViewGroup.LayoutParams layoutParams = frameLayout2.getLayoutParams();
                layoutParams.width = (int) (frameLayout2.getLayoutParams().width * this.A.getCurrentFontScale());
                layoutParams.height = (int) (frameLayout2.getLayoutParams().height * this.A.getCurrentFontScale());
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout2, layoutParams);
            }
            ImageView imageView = this.f9951t;
            if (imageView != null) {
                ViewGroup.LayoutParams layoutParams2 = imageView.getLayoutParams();
                layoutParams2.width = (int) (imageView.getLayoutParams().width * this.A.getCurrentFontScale());
                layoutParams2.height = (int) (imageView.getLayoutParams().height * this.A.getCurrentFontScale());
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, layoutParams2);
            }
        }
        RecyclerView recyclerView = this.r;
        if (recyclerView != null) {
            recyclerView.addOnScrollListener(new ASListenerS34S0100000_48(this, 0));
        }
        LinearLayout linearLayout = this.x;
        if (linearLayout != null) {
            TimonTransmit.android_view_View_post(linearLayout, new Runnable() { // from class: X.1DVS
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    int[] iArr = new int[2];
                    LinearLayout linearLayout2 = this.a.x;
                    if (linearLayout2 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(linearLayout2, iArr);
                    }
                    ClickDescFeedLayerReturnBtnPresenter clickDescFeedLayerReturnBtnPresenter = this.a;
                    int i = clickDescFeedLayerReturnBtnPresenter.y;
                    clickDescFeedLayerReturnBtnPresenter.w = (((int) (i * clickDescFeedLayerReturnBtnPresenter.z)) - i) + iArr[1];
                }
            });
        }
        this.q.getLifecycle().addObserver(this);
    }
}
