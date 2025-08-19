package com.ss.android.ugc.aweme.feed.long_press_panel.modules.framework;

import X.C1090680eNb;
import X.C1091440eOp;
import X.C299240BhP;
import X.C514000Jz1;
import X.InterfaceC841560Wt5;
import android.R;
import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import com.GlobalProxyLancet;
import com.bytedance.dux.panel.BottomSheetDialog;
import com.bytedance.dux.panel.DuxBasePanelDialog;
import com.ss.android.ugc.aweme.feed.desc.utils.FeedDescExternalKt;
import com.ss.android.ugc.aweme.feed.long_press_panel.ab.LPPNewStyleHeightConfig;
import com.ss.android.ugc.aweme.feed.long_press_panel.base.LPPRootSpace;
import com.ss.android.ugc.aweme.feed.long_press_panel.impl.LongPressPanelFragmentImpl;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelContext;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelViewModel;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS549S0200000_24;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class LPPBlurBackgroundModule extends LongPressPanelAbsModule {
    public final View g;
    public final float h;
    public final Lazy i;
    public final Lazy j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f9904m;
    public final LPPRootSpace n;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "LPPBlurBackgroundModule";
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final InterfaceC841560Wt5 LJJ() {
        return this.n;
    }

    public final FrameLayout LJJIL() {
        BottomSheetDialog bottomSheetDialog;
        Dialog dialog = LJIJ().LJFF;
        if (!(dialog instanceof DuxBasePanelDialog) || (bottomSheetDialog = (BottomSheetDialog) dialog) == null) {
            return null;
        }
        return bottomSheetDialog.getBottomSheet();
    }

    public final GradientDrawable LJJIZ() {
        float f = this.h;
        float[] fArr = {f, f, f, f, 0.0f, 0.0f, 0.0f, 0.0f};
        LongPressPanelFragmentImpl.Companion.getClass();
        return C299240BhP.LIZLLL(0, Integer.valueOf(LongPressPanelFragmentImpl.darkStyleCollapseBgColor), null, null, null, fArr, null);
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final void LJJIJIIJIL() {
        ViewTreeObserver viewTreeObserver;
        WindowManager windowManager;
        C1091440eOp c1091440eOp = (C1091440eOp) this.k.getValue();
        FragmentActivity activity = LJIJ().LIZIZ();
        c1091440eOp.getClass();
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (c1091440eOp.LIZ != null && Build.VERSION.SDK_INT >= 31) {
            activity.getLifecycle().removeObserver(c1091440eOp.LJII);
            Window window = c1091440eOp.LIZ;
            if (window != null && (windowManager = window.getWindowManager()) != null) {
                windowManager.removeCrossWindowBlurEnabledListener(c1091440eOp.LJIIIIZZ);
            }
            View view = c1091440eOp.LIZIZ;
            if (view != null && (viewTreeObserver = view.getViewTreeObserver()) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnDrawListener(viewTreeObserver, c1091440eOp.LJI);
            }
            c1091440eOp.LIZ = null;
            c1091440eOp.LIZIZ = null;
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final void LJJIIJ() {
        ViewGroup viewGroup;
        LiveData liveData;
        ViewTreeObserver viewTreeObserver;
        if (!LPPNewStyleHeightConfig.LIZ()) {
            Window window = LJIJ().LJI;
            if (window != null && (viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById(window, R.id.content)) != null) {
                View view = (View) this.i.getValue();
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, 0);
                layoutParams.gravity = 80;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
                viewGroup.addView((View) this.i.getValue(), 0);
                ((C1091440eOp) this.l.getValue()).LIZ(LJIJ().LIZIZ());
                FrameLayout frameLayoutLJJIL = LJJIL();
                if (frameLayoutLJJIL != null && (viewTreeObserver = frameLayoutLJJIL.getViewTreeObserver()) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnDrawListener(viewTreeObserver, (ViewTreeObserver.OnDrawListener) this.f9904m.getValue());
                }
                LongPressPanelViewModel longPressPanelViewModelLIZLLL = LJIJ().LIZLLL();
                if (longPressPanelViewModelLIZLLL != null && (liveData = (LiveData) longPressPanelViewModelLIZLLL.h.getValue()) != null) {
                    liveData.observe(LJIJ().LIZJ(), new C514000Jz1(new ALambdaS908S0100000_24(this, 459)));
                }
            }
        } else {
            ((C1091440eOp) this.k.getValue()).LIZ(LJIJ().LIZIZ());
        }
        Window window2 = LJIJ().LJI;
        if (window2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setNavigationBarColor(window2, ViewCompat.MEASURED_STATE_MASK);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final View LJJIJ(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.g;
    }

    public LPPBlurBackgroundModule(View rootView, C1090680eNb pUIManager, LongPressPanelParams params) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(pUIManager, "pUIManager");
        Intrinsics.checkNotNullParameter(params, "params");
        this.g = rootView;
        this.b = pUIManager;
        this.d = params;
        LongPressPanelContext longPressPanelContext = pUIManager.LIZIZ;
        Intrinsics.checkNotNullParameter(longPressPanelContext, "<set-?>");
        this.c = longPressPanelContext;
        this.h = TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
        this.i = FeedDescExternalKt.LIZLLL(new ALambdaS855S0100000_24(this, 492));
        this.j = FeedDescExternalKt.LIZLLL(new ALambdaS549S0200000_24(this, params, 66));
        this.k = FeedDescExternalKt.LIZLLL(new ALambdaS855S0100000_24(this, 489));
        this.l = FeedDescExternalKt.LIZLLL(new ALambdaS855S0100000_24(this, 490));
        this.f9904m = FeedDescExternalKt.LIZLLL(new ALambdaS855S0100000_24(this, 491));
        this.n = LPPRootSpace.FRAMEWORK;
    }
}
