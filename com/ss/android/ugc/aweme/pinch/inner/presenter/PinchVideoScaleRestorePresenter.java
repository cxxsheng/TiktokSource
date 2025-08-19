package com.ss.android.ugc.aweme.pinch.inner.presenter;

import X.AbstractC1072510duI;
import X.C1072590duQ;
import X.C1655760t51;
import X.C1656370t60;
import X.C1658270t94;
import X.C1658410t9I;
import X.C287450B8i;
import X.InterfaceC1658360t9D;
import Y.ACListenerS43S0100000_6;
import Y.AObjectS162S0100000_24;
import android.content.Context;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.collection.WeakHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.familiar.feed.pinch.experiment.PinchLargeFontExperiment;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;
import com.ss.android.ugc.aweme.pinch.ui.PinchPlayPauseView;
import com.ss.android.ugc.aweme.pinch.util.VideoPinchUtil;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes18.dex */
public final class PinchVideoScaleRestorePresenter extends AbstractC1072510duI {
    public final ViewGroup k;
    public final View l;

    /* renamed from: m, reason: collision with root package name */
    public View f11569m;
    public C1656370t60 n;
    public PinchPlayPauseView o;
    public boolean p;
    public final AObjectS162S0100000_24 q;

    @Override // X.AbstractC1072510duI
    public final void LJIILLIIL() {
    }

    @Override // X.AbstractC1072510duI
    public final boolean LJIILIIL() {
        return C1655760t51.LIZIZ.LIZ(this.h);
    }

    @Override // X.AbstractC1072510duI
    public final void LJIIL() {
        Fragment fragment;
        FragmentActivity fragmentActivity;
        C1656370t60 c1656370t60;
        MutableLiveData<Pair<String, Boolean>> mutableLiveData;
        C1658270t94 c1658270t94 = this.b;
        if (c1658270t94 != null && (fragmentActivity = c1658270t94.LIZ) != null && (c1656370t60 = this.n) != null && (mutableLiveData = c1656370t60.e) != null) {
            mutableLiveData.observe(fragmentActivity, new C287450B8i(new ALambdaS908S0100000_24(this, 581)));
        }
        C1658410t9I c1658410t9I = this.f;
        if (c1658410t9I != null) {
            C1658270t94 c1658270t942 = this.b;
            if (c1658270t942 != null) {
                fragment = c1658270t942.LIZIZ;
            } else {
                fragment = null;
            }
            c1658410t9I.kk1(fragment, new AObjectS162S0100000_24(this, 104));
        }
    }

    @Override // X.AbstractC1072510duI
    public final void LJIILJJIL() {
        FragmentActivity fragmentActivity;
        Context context;
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        FeedPlayerContext feedPlayerContext;
        WeakHandler weakHandler;
        PinchPlayPauseView pinchPlayPauseView;
        C1658270t94 c1658270t94 = this.b;
        String str = null;
        if (c1658270t94 != null) {
            fragmentActivity = c1658270t94.LIZ;
            str = c1658270t94.LJ;
        } else {
            fragmentActivity = null;
        }
        this.n = C1072590duQ.LIZ(fragmentActivity, str);
        View view = this.l;
        if (view == null || (context = this.e) == null) {
            return;
        }
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.teo);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.l, R.id.ten);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.l, R.id.tep);
        this.f11569m = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.o = (PinchPlayPauseView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.l, R.id.tjm);
        View view2 = this.f11569m;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS43S0100000_6(this, 543));
        }
        C1658270t94 c1658270t942 = this.b;
        if (c1658270t942 != null && (weakHandler = c1658270t942.LIZLLL) != null && (pinchPlayPauseView = this.o) != null) {
            pinchPlayPauseView.LIZJ(weakHandler, true);
        }
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        if (imageView != null && textView != null) {
            textView.setText(R.string.__res_0x7f112e65);
            imageView.setImageDrawable(ContextCompat.getDrawable(context, R.drawable.__res_0x7f084bdf));
            C1658270t94 c1658270t943 = this.b;
            if (c1658270t943 != null && (feedPlayerContext = c1658270t943.LJIILLIIL) != null && feedPlayerContext.LJIJI(this.h)) {
                LJIIZILJ(false);
            }
            if (LargeFontModeService.LIZ().isElderModeEnable()) {
                textView.setTextSize(1, 18.0f);
            } else if (PinchLargeFontExperiment.LIZ()) {
                textView.setTextSize(1, 16.0f);
            }
            if (LargeFontModeService.LIZ().isElderModeEnable() || PinchLargeFontExperiment.LIZ()) {
                ViewGroup.LayoutParams layoutParams3 = imageView.getLayoutParams();
                if (layoutParams3 != null) {
                    float f = 26;
                    layoutParams3.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    layoutParams3.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                }
                imageView.requestLayout();
                PinchPlayPauseView pinchPlayPauseView2 = this.o;
                if (pinchPlayPauseView2 != null && (layoutParams2 = pinchPlayPauseView2.getLayoutParams()) != null) {
                    float f2 = 44;
                    layoutParams2.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    layoutParams2.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                }
                PinchPlayPauseView pinchPlayPauseView3 = this.o;
                if (pinchPlayPauseView3 != null) {
                    float f3 = 0;
                    pinchPlayPauseView3.setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                }
                PinchPlayPauseView pinchPlayPauseView4 = this.o;
                if (pinchPlayPauseView4 != null) {
                    pinchPlayPauseView4.requestLayout();
                }
                View view3 = this.f11569m;
                if (view3 != null && (layoutParams = view3.getLayoutParams()) != null) {
                    layoutParams.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 80, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    layoutParams.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 36, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                }
                View view4 = this.f11569m;
                if (view4 != null) {
                    view4.requestLayout();
                }
            }
        }
    }

    public final void LJIIZILJ(boolean z) {
        this.p = z;
        if (z) {
            PinchPlayPauseView pinchPlayPauseView = this.o;
            if (pinchPlayPauseView != null) {
                pinchPlayPauseView.LJIIIIZZ();
            }
            PinchPlayPauseView pinchPlayPauseView2 = this.o;
            if (pinchPlayPauseView2 != null) {
                pinchPlayPauseView2.setVisibility(8);
                return;
            }
            return;
        }
        PinchPlayPauseView pinchPlayPauseView3 = this.o;
        if (pinchPlayPauseView3 != null) {
            pinchPlayPauseView3.LJIIJ(R.color.__res_0x7f061bed);
        }
        PinchPlayPauseView pinchPlayPauseView4 = this.o;
        if (pinchPlayPauseView4 == null) {
            return;
        }
        pinchPlayPauseView4.setVisibility(0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PinchVideoScaleRestorePresenter(View rootView, ViewGroup parentView) {
        super(rootView);
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        this.k = parentView;
        this.l = LayoutInflater.from(this.e).inflate(R.layout.__res_0x7f0d27fe, parentView);
        this.q = new AObjectS162S0100000_24(this, 105);
    }

    @Override // X.AbstractC1072510duI
    public final void LJIIJ(C1658270t94 c1658270t94, VideoPinchUtil videoPinchUtil) {
        C1658410t9I c1658410t9I;
        C1656370t60 c1656370t60;
        MutableLiveData<Pair<String, Boolean>> mutableLiveData;
        Pair<String, Boolean> value;
        super.LJIIJ(c1658270t94, videoPinchUtil);
        if (LJIILIIL() && videoPinchUtil != null) {
            C1658410t9I c1658410t9I2 = this.f;
            if (c1658410t9I2 != null && c1658410t9I2.Eg1() && (c1658410t9I = this.f) != null && c1658410t9I.Sf0() && (c1656370t60 = this.n) != null && (mutableLiveData = c1656370t60.e) != null && (value = mutableLiveData.getValue()) != null && !value.getSecond().booleanValue()) {
                View view = this.l;
                if (view != null) {
                    view.setVisibility(0);
                }
            } else {
                View view2 = this.l;
                if (view2 != null) {
                    view2.setVisibility(8);
                }
            }
            Fragment fragment = c1658270t94.LIZIZ;
            if (fragment != null) {
                InterfaceC1658360t9D pinchItemViewModel = FeedPinchService.INSTANCE.getPinchItemViewModel(fragment);
                this.g = pinchItemViewModel;
                if (pinchItemViewModel != null) {
                    pinchItemViewModel.c4(fragment, this.q);
                    return;
                }
                return;
            }
            return;
        }
        View view3 = this.l;
        if (view3 == null) {
            return;
        }
        view3.setVisibility(8);
    }
}
