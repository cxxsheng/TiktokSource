package com.ss.android.ugc.aweme.pinch.inner.presenter;

import X.AbstractC1072510duI;
import X.C055L;
import X.C1072590duQ;
import X.C1297210jki;
import X.C1401720mTH;
import X.C1655760t51;
import X.C1655810t56;
import X.C1656370t60;
import X.C1658270t94;
import X.C1658410t9I;
import X.C1658980tAD;
import X.C1669840tRj;
import X.C1670030tS2;
import X.C1670630tT0;
import X.C21620319cc;
import X.C545980LMr;
import X.InterfaceC1658360t9D;
import X.InterfaceC1659000tAF;
import X.InterfaceC1669870tRm;
import X.InterfaceC2385909Gk;
import Y.AObjectS162S0100000_24;
import Y.AObjectS166S0100000_29;
import Y.AObserverS259S0100000_29;
import Y.AObserverS263S0100000_33;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Build;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.collection.WeakHandler;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.familiar.feed.api.pinch.model.PinchDetailFeedParam;
import com.ss.android.ugc.aweme.familiar.feed.pinch.experiment.PinchLargeFontExperiment;
import com.ss.android.ugc.aweme.feed.experiment.FollowUpPlaybackSequenceExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner;
import com.ss.android.ugc.aweme.longervideo.service.LongerVideoProxyService;
import com.ss.android.ugc.aweme.pinch.experiment.PinchViewLandscapeEntryPosOpt;
import com.ss.android.ugc.aweme.pinch.inner.presenter.PinchVideoBelowBarPresenter;
import com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.greenrobot.eventbus.Subscribe;
import t.TimonTransmit;

/* loaded from: classes28.dex */
public final class PinchVideoBelowBarPresenter extends AbstractC1072510duI {
    public final C1670030tS2 A;
    public boolean B;
    public final ViewGroup k;
    public final View l;

    /* renamed from: m, reason: collision with root package name */
    public View f11566m;
    public C1401720mTH n;
    public FeedItemFragmentVM o;
    public C1656370t60 p;
    public C1655810t56 q;
    public InterfaceC1669870tRm r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f11567t;
    public boolean u;
    public boolean v;
    public int w;
    public int x;
    public final Lazy y;
    public final C1669840tRj z;

    @Override // X.AbstractC1072510duI
    public final void LJIIJJI() {
    }

    public final void LJIJJ() {
        View view = this.l;
        if (view != null) {
            view.setVisibility(8);
        }
        this.u = true;
        this.f11567t = false;
    }

    public final void LJJIFFI() {
        View view = this.l;
        if (view != null) {
            view.setVisibility(0);
        }
        this.u = false;
        this.f11567t = true;
    }

    @Override // X.AbstractC1072510duI
    public final void LJIILLIIL() {
        EventBusWrapper.unregister(this);
        if (FollowUpPlaybackSequenceExperiment.LIZIZ() || ((Boolean) PinchViewLandscapeEntryPosOpt.LIZ.getValue()).booleanValue()) {
            LJIIZILJ(false);
        }
    }

    public final void LJIJ() {
        if (this.B) {
            LongerVideoProxyService.landscapeService().LJFF().LJ(this.A);
            this.B = false;
        }
    }

    public final boolean LJIJJLI() {
        C1658270t94 c1658270t94;
        Fragment fragment;
        FragmentActivity activity;
        if (Build.VERSION.SDK_INT < 24 || (c1658270t94 = this.b) == null || (fragment = c1658270t94.LIZIZ) == null || (activity = fragment.getActivity()) == null || !activity.isInMultiWindowMode()) {
            return false;
        }
        return true;
    }

    @Override // X.AbstractC1072510duI
    public final void LJIILL() {
        C1658270t94 c1658270t94;
        Function0<? extends View> function0;
        final View viewInvoke;
        if (C1655760t51.LIZIZ.LIZJ() && (c1658270t94 = this.b) != null && (function0 = c1658270t94.LJIIIIZZ) != null && (viewInvoke = function0.invoke()) != null) {
            TimonTransmit.android_view_View_post(viewInvoke, new Runnable() { // from class: X.0tRl
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    PinchVideoBelowBarPresenter pinchVideoBelowBarPresenter = this.a;
                    pinchVideoBelowBarPresenter.LJJ(viewInvoke, pinchVideoBelowBarPresenter.k);
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x006c  */
    @Override // X.AbstractC1072510duI
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJIILIIL() {
        /*
            r8 = this;
            android.content.Context r7 = r8.e
            boolean r0 = r7 instanceof androidx.fragment.app.FragmentActivity
            r6 = 0
            if (r0 == 0) goto L6e
            androidx.fragment.app.FragmentActivity r7 = (androidx.fragment.app.FragmentActivity) r7
        L9:
            r3 = 0
            if (r7 == 0) goto L35
            boolean r0 = com.ss.android.ugc.aweme.feed.experiment.FollowUpPlaybackSequenceExperiment.LIZIZ()
            r5 = 1
            if (r0 == 0) goto L4e
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r8.h
            boolean r0 = r8.LJJI(r0)
            if (r0 == 0) goto L35
            X.0t9I r4 = r8.f
            if (r4 == 0) goto L6c
            X.0t94 r0 = r8.b
            if (r0 == 0) goto L4b
            com.ss.android.ugc.aweme.feed.model.Aweme r2 = r0.LJII
            java.lang.String r1 = r0.LJ
            com.ss.android.ugc.aweme.feed.param.FeedParam r0 = r0.LJIJI
            if (r0 == 0) goto L2f
            java.lang.String r6 = r0.getTabName()
        L2f:
            boolean r0 = r4.JK(r7, r2, r1, r6)
            if (r0 != r5) goto L6c
        L35:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = " on VideoBelowBarPresenter needShow "
            r1.append(r0)
            r1.append(r3)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "jiangy"
            com.ss.android.agilelogger.ALog.d(r0, r1)
            return r3
        L4b:
            r2 = r6
            r1 = r6
            goto L2f
        L4e:
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r8.h
            boolean r0 = r8.LJJI(r0)
            if (r0 == 0) goto L35
            X.0t9I r2 = r8.f
            if (r2 == 0) goto L6c
            X.0t94 r0 = r8.b
            if (r0 == 0) goto L69
            com.ss.android.ugc.aweme.feed.model.Aweme r1 = r0.LJII
            java.lang.String r0 = r0.LJ
        L62:
            boolean r0 = r2.JK(r7, r1, r0, r6)
            if (r0 != r5) goto L6c
            goto L35
        L69:
            r1 = r6
            r0 = r6
            goto L62
        L6c:
            r3 = 1
            goto L35
        L6e:
            r7 = r6
            goto L9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.pinch.inner.presenter.PinchVideoBelowBarPresenter.LJIILIIL():boolean");
    }

    @Override // X.AbstractC1072510duI
    public final void LJIIL() {
        C1658410t9I c1658410t9I;
        Fragment fragment;
        Fragment fragment2;
        FeedItemFragmentVM feedItemFragmentVM;
        QLiveData<Configuration> qLiveData;
        Fragment fragment3;
        FragmentActivity fragmentActivity;
        QLiveData<Boolean> qLiveData2;
        QArchLiveData qArchLiveData;
        MutableLiveData<Pair<String, Boolean>> mutableLiveData;
        Fragment fragment4;
        Fragment fragment5;
        C1658410t9I c1658410t9I2 = this.f;
        Fragment fragment6 = null;
        if (c1658410t9I2 != null) {
            C1658270t94 c1658270t94 = this.b;
            if (c1658270t94 != null) {
                fragment5 = c1658270t94.LIZIZ;
            } else {
                fragment5 = null;
            }
            c1658410t9I2.V30(fragment5, new AObjectS162S0100000_24(this, 97));
        }
        C1658410t9I c1658410t9I3 = this.f;
        if (c1658410t9I3 != null) {
            C1658270t94 c1658270t942 = this.b;
            if (c1658270t942 != null) {
                fragment4 = c1658270t942.LIZIZ;
            } else {
                fragment4 = null;
            }
            c1658410t9I3.IS(fragment4, new AObjectS162S0100000_24(this, 98));
        }
        C1658270t94 c1658270t943 = this.b;
        if (c1658270t943 != null && (fragmentActivity = c1658270t943.LIZ) != null) {
            C1656370t60 c1656370t60 = this.p;
            if (c1656370t60 != null && (mutableLiveData = c1656370t60.e) != null) {
                mutableLiveData.observe(fragmentActivity, new C055L(new ALambdaS908S0100000_24(this, 580)));
            }
            C1401720mTH c1401720mTH = this.n;
            if (c1401720mTH != null && (qArchLiveData = c1401720mTH.d) != null) {
                qArchLiveData.observe(fragmentActivity, new C055L(new ALambdaS917S0100000_33(this, 535)));
            }
            C1655810t56 c1655810t56 = this.q;
            if (c1655810t56 != null && (qLiveData2 = c1655810t56.E) != null) {
                qLiveData2.observe(fragmentActivity, new AObserverS259S0100000_29(this, 115));
            }
        }
        C1658410t9I c1658410t9I4 = this.f;
        if (c1658410t9I4 != null) {
            C1658270t94 c1658270t944 = this.b;
            if (c1658270t944 != null) {
                fragment3 = c1658270t944.LIZIZ;
            } else {
                fragment3 = null;
            }
            c1658410t9I4.ta0(fragment3, new AObjectS162S0100000_24(this, 99));
        }
        C1658270t94 c1658270t945 = this.b;
        if (c1658270t945 != null && (fragment2 = c1658270t945.LIZIZ) != null && (feedItemFragmentVM = this.o) != null && (qLiveData = feedItemFragmentVM.S4) != null) {
            qLiveData.observe(fragment2, new AObserverS263S0100000_33(this, 151));
        }
        InterfaceC1658360t9D interfaceC1658360t9D = this.g;
        if (interfaceC1658360t9D != null) {
            C1658270t94 c1658270t946 = this.b;
            if (c1658270t946 != null) {
                fragment = c1658270t946.LIZIZ;
            } else {
                fragment = null;
            }
            interfaceC1658360t9D.j31(fragment, new AObjectS166S0100000_29(this, 181));
        }
        if (FollowUpPlaybackSequenceExperiment.LIZIZ() && (c1658410t9I = this.f) != null) {
            C1658270t94 c1658270t947 = this.b;
            if (c1658270t947 != null) {
                fragment6 = c1658270t947.LIZIZ;
            }
            c1658410t9I.cE0(fragment6, new AObjectS162S0100000_24(this, 100));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1072510duI
    public final void LJIILJJIL() {
        Fragment fragment;
        FragmentActivity fragmentActivity;
        String str;
        C1658980tAD c1658980tADLIZIZ;
        FeedItemFragmentVM feedItemFragmentVM;
        Context context;
        Fragment fragment2;
        Fragment fragment3;
        QArchLiveData qArchLiveData;
        PinchDetailFeedParam pinchDetailFeedParam;
        InterfaceC1659000tAF interfaceC1659000tAF;
        C1297210jki c1297210jki = C1401720mTH.e;
        C1658270t94 c1658270t94 = this.b;
        C1655810t56 c1655810t56 = null;
        if (c1658270t94 != null) {
            fragment = c1658270t94.LIZIZ;
        } else {
            fragment = null;
        }
        c1297210jki.getClass();
        this.n = C1297210jki.LIZ(fragment);
        C1658270t94 c1658270t942 = this.b;
        if (c1658270t942 != null) {
            fragmentActivity = c1658270t942.LIZ;
            str = c1658270t942.LJ;
        } else {
            fragmentActivity = null;
            str = null;
        }
        this.p = C1072590duQ.LIZ(fragmentActivity, str);
        C1401720mTH c1401720mTH = this.n;
        if (c1401720mTH != null && (qArchLiveData = c1401720mTH.b) != null && (pinchDetailFeedParam = (PinchDetailFeedParam) qArchLiveData.getValue()) != null && (interfaceC1659000tAF = pinchDetailFeedParam.C) != null) {
            c1658980tADLIZIZ = interfaceC1659000tAF.LIZIZ();
        } else {
            c1658980tADLIZIZ = null;
        }
        this.r = c1658980tADLIZIZ;
        C1658270t94 c1658270t943 = this.b;
        if (c1658270t943 != null && (fragment3 = c1658270t943.LIZIZ) != 0 && (fragment3 instanceof QViewModelOwner)) {
            feedItemFragmentVM = (FeedItemFragmentVM) ViewModelProviders.of(fragment3, ((QViewModelOwner) fragment3).getFactory()).get(FeedItemFragmentVM.class);
        } else {
            feedItemFragmentVM = null;
        }
        this.o = feedItemFragmentVM;
        C1658270t94 c1658270t944 = this.b;
        if (c1658270t944 != null && (fragment2 = c1658270t944.LIZIZ) != 0 && (fragment2 instanceof QViewModelOwner)) {
            c1655810t56 = (C1655810t56) ViewModelProviders.of(fragment2, ((QViewModelOwner) fragment2).getFactory()).get(C1655810t56.class);
        }
        this.q = c1655810t56;
        View view = this.l;
        if (view == null || (context = this.e) == null) {
            return;
        }
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.n8a);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.l, R.id.n7__res_0x7f0a5edc);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.l, R.id.n8b);
        this.f11566m = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setTranslationY(0.0f);
        }
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        if (imageView != null && textView != null) {
            textView.setText(R.string.__res_0x7f111ac6);
            imageView.setImageDrawable(ContextCompat.getDrawable(context, R.drawable.__res_0x7f0814b3));
            if (C21620319cc.LIZIZ.LIZJ().LJIIZILJ() != null) {
                textView.setTextSize(1, r8.LIZLLL);
                ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
                if (layoutParams != null) {
                    layoutParams.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, r8.LIZJ, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    layoutParams.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, r8.LIZJ, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                }
                ViewGroup.LayoutParams layoutParams2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
                if (layoutParams2 != null) {
                    layoutParams2.width = -2;
                    layoutParams2.height = LongerVideoProxyService.landscapeService().LJIILIIL();
                }
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundResource(R.drawable.__res_0x7f0812ed);
                imageView.requestLayout();
            } else if (LargeFontModeService.LIZ().isElderModeEnable()) {
                textView.setTextSize(1, 18.0f);
                ViewGroup.LayoutParams layoutParams3 = imageView.getLayoutParams();
                if (layoutParams3 != null) {
                    float f = 26;
                    layoutParams3.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    layoutParams3.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                }
                ViewGroup.LayoutParams layoutParams4 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
                if (layoutParams4 != null) {
                    layoutParams4.width = -2;
                    layoutParams4.height = LongerVideoProxyService.landscapeService().LJIILIIL();
                }
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundResource(R.drawable.__res_0x7f0812ed);
                imageView.requestLayout();
            } else if (PinchLargeFontExperiment.LIZ()) {
                textView.setTextSize(1, 14.0f);
                ViewGroup.LayoutParams layoutParams5 = imageView.getLayoutParams();
                if (layoutParams5 != null) {
                    float f2 = 26;
                    layoutParams5.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    layoutParams5.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                }
                ViewGroup.LayoutParams layoutParams6 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
                if (layoutParams6 != null) {
                    layoutParams6.width = -2;
                    layoutParams6.height = LongerVideoProxyService.landscapeService().LJIILIIL();
                }
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundResource(R.drawable.__res_0x7f0812ed);
                imageView.requestLayout();
            }
        }
        EventBusWrapper.register(this);
    }

    public final boolean LJJI(Aweme aweme) {
        InterfaceC1669870tRm interfaceC1669870tRm;
        if (aweme == null) {
            return false;
        }
        C1658410t9I c1658410t9I = this.f;
        if (c1658410t9I != null && c1658410t9I.Zj() && ((interfaceC1669870tRm = this.r) == null || !interfaceC1669870tRm.LIZ())) {
            return false;
        }
        C1670630tT0.LIZ.getClass();
        boolean zLIZJ = C1670630tT0.LIZJ(aweme);
        Context context = this.e;
        if (context != null) {
            if (!zLIZJ || Settings.Global.getInt(context.getContentResolver(), "always_finish_activities", 0) == 1) {
                return false;
            }
            return true;
        }
        return zLIZJ;
    }

    public final void LJIIZILJ(boolean z) {
        Function0<? extends View> function0;
        View viewInvoke;
        ViewTreeObserver viewTreeObserver;
        Function0<? extends View> function02;
        View viewInvoke2;
        ViewTreeObserver viewTreeObserver2;
        if (z) {
            if (!this.v) {
                this.v = true;
                C1658270t94 c1658270t94 = this.b;
                if (c1658270t94 != null && (function02 = c1658270t94.LJIIIIZZ) != null && (viewInvoke2 = function02.invoke()) != null && (viewTreeObserver2 = viewInvoke2.getViewTreeObserver()) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewTreeObserver2, (ViewTreeObserver.OnGlobalLayoutListener) this.y.getValue());
                    return;
                }
                return;
            }
            return;
        }
        if (!this.v) {
            return;
        }
        this.v = false;
        C1658270t94 c1658270t942 = this.b;
        if (c1658270t942 == null || (function0 = c1658270t942.LJIIIIZZ) == null || (viewInvoke = function0.invoke()) == null || (viewTreeObserver = viewInvoke.getViewTreeObserver()) == null) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserver, (ViewTreeObserver.OnGlobalLayoutListener) this.y.getValue());
    }

    public final void LJIL(boolean z) {
        C1658410t9I c1658410t9I;
        String aid;
        String aid2;
        Aweme aweme;
        Aweme aweme2;
        if (FollowUpPlaybackSequenceExperiment.LIZIZ() && z) {
            C1658410t9I c1658410t9I2 = this.f;
            if (c1658410t9I2 != null && (aweme2 = c1658410t9I2.H) != null) {
                aid = aweme2.getAid();
            } else {
                aid = null;
            }
            C1658270t94 c1658270t94 = this.b;
            if (c1658270t94 != null && (aweme = c1658270t94.LJII) != null) {
                aid2 = aweme.getAid();
            } else {
                aid2 = null;
            }
            if (!Intrinsics.areEqual(aid, aid2)) {
                return;
            }
        }
        if (!LJIJJLI()) {
            C1670630tT0.LIZ.getClass();
            if (!C1670630tT0.LIZ(null)) {
                if (z && LJJI(this.h) && (c1658410t9I = this.f) != null && c1658410t9I.Eg1()) {
                    if (C1655760t51.LIZIZ.LIZIZ(this.h)) {
                        C1658410t9I c1658410t9I3 = this.f;
                        if (c1658410t9I3 != null && c1658410t9I3.Sf0()) {
                            LJIJJ();
                            return;
                        } else {
                            LJJIFFI();
                            return;
                        }
                    }
                    LJJIFFI();
                    return;
                }
                LJIJJ();
                return;
            }
        }
        LJIJJ();
    }

    @Subscribe
    public final void onSeekBarDragEvent(C545980LMr event) {
        boolean z;
        String aid;
        Aweme aweme;
        String aid2;
        String aid3;
        Aweme aweme2;
        Intrinsics.checkNotNullParameter(event, "event");
        View view = this.l;
        if (view != null && view.getVisibility() == 0) {
            z = true;
        } else {
            z = false;
        }
        String aid4 = null;
        if (z) {
            Aweme aweme3 = event.LIZIZ;
            if (aweme3 != null) {
                aid2 = aweme3.getAid();
            } else {
                aid2 = null;
            }
            C1658270t94 c1658270t94 = this.b;
            if (c1658270t94 != null && (aweme2 = c1658270t94.LJII) != null) {
                aid3 = aweme2.getAid();
            } else {
                aid3 = null;
            }
            if (TextUtils.equals(aid2, aid3) && event.LIZ) {
                this.s = true;
                View view2 = this.l;
                if (view2 != null) {
                    view2.setVisibility(8);
                }
                this.f11567t = false;
                return;
            }
        }
        if (this.s) {
            Aweme aweme4 = event.LIZIZ;
            if (aweme4 != null) {
                aid = aweme4.getAid();
            } else {
                aid = null;
            }
            C1658270t94 c1658270t942 = this.b;
            if (c1658270t942 != null && (aweme = c1658270t942.LJII) != null) {
                aid4 = aweme.getAid();
            }
            if (TextUtils.equals(aid, aid4) && !event.LIZ) {
                this.s = false;
                View view3 = this.l;
                if (view3 != null) {
                    view3.setVisibility(0);
                }
                this.f11567t = true;
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v8, types: [X.0tRj] */
    /* JADX WARN: Type inference failed for: r0v9, types: [X.0tS2] */
    public PinchVideoBelowBarPresenter(View rootView, ViewGroup parentView) {
        super(rootView);
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        this.k = parentView;
        this.l = LayoutInflater.from(this.e).inflate(R.layout.__res_0x7f0d0898, parentView);
        this.f11567t = true;
        this.y = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 871));
        this.z = new ByteXGenericLifecycleObserver() { // from class: X.0tRj
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_RESUME) {
                    onResume();
                } else if (event == Lifecycle.Event.ON_PAUSE) {
                    onPause();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
            public final void onPause() {
                this.a.LJIJ();
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
            public final void onResume() {
                PinchVideoBelowBarPresenter pinchVideoBelowBarPresenter = this.a;
                if (!pinchVideoBelowBarPresenter.B) {
                    pinchVideoBelowBarPresenter.B = true;
                    LongerVideoProxyService.landscapeService().LJFF().LIZLLL(pinchVideoBelowBarPresenter.A);
                }
            }
        };
        this.A = new InterfaceC2385909Gk() { // from class: X.0tS2
            @Override // X.InterfaceC2385909Gk
            public final void LJIIIZ() {
            }

            @Override // X.InterfaceC2385909Gk
            public final AbstractC2385609Gh LJIIJ() {
                return null;
            }

            @Override // X.InterfaceC2385909Gk
            public final String LJI() {
                C1658270t94 c1658270t94 = this.LIZ.b;
                if (c1658270t94 != null) {
                    return c1658270t94.LJ;
                }
                return null;
            }

            @Override // X.InterfaceC2385909Gk
            public final Aweme LJII() {
                C1658270t94 c1658270t94 = this.LIZ.b;
                if (c1658270t94 != null) {
                    return c1658270t94.LJII;
                }
                return null;
            }

            @Override // X.InterfaceC2385909Gk
            public final AbstractC2385609Gh LJIIIIZZ() {
                Aweme aweme;
                View view;
                Aweme aweme2;
                Aweme aweme3;
                DialogShowingManager.Companion companion = DialogShowingManager.Companion;
                Context context = this.LIZ.e;
                Intrinsics.checkNotNull(context);
                String str = null;
                if (companion.getInstance(context).isAnyDialogShowing(true)) {
                    C1658270t94 c1658270t94 = this.LIZ.b;
                    if (c1658270t94 != null) {
                        aweme3 = c1658270t94.LJII;
                        str = c1658270t94.LJ;
                    } else {
                        aweme3 = null;
                    }
                    return new C2385509Gg(aweme3, str, "pop_up");
                }
                PinchVideoBelowBarPresenter pinchVideoBelowBarPresenter = this.LIZ;
                if (pinchVideoBelowBarPresenter.f11567t || ((view = pinchVideoBelowBarPresenter.l) != null && view.getVisibility() == 0)) {
                    PinchVideoBelowBarPresenter pinchVideoBelowBarPresenter2 = this.LIZ;
                    pinchVideoBelowBarPresenter2.LJIJI(pinchVideoBelowBarPresenter2.b, false);
                    C1658270t94 c1658270t942 = this.LIZ.b;
                    if (c1658270t942 != null) {
                        aweme = c1658270t942.LJII;
                        str = c1658270t942.LJ;
                    } else {
                        aweme = null;
                    }
                    return new C2385409Gf(aweme, str);
                }
                C1658270t94 c1658270t943 = this.LIZ.b;
                if (c1658270t943 != null) {
                    aweme2 = c1658270t943.LJII;
                    str = c1658270t943.LJ;
                } else {
                    aweme2 = null;
                }
                return new C2385509Gg(aweme2, str, "pop_up");
            }
        };
    }

    public final void LJIJI(final C1658270t94 c1658270t94, boolean z) {
        boolean z2 = true;
        int i = !z ? 1 : 0;
        C1658410t9I c1658410t9I = this.f;
        if (c1658410t9I == null || !c1658410t9I.Zj()) {
            z2 = false;
        }
        if (z2) {
            InterfaceC1669870tRm interfaceC1669870tRm = this.r;
            if (interfaceC1669870tRm != null) {
                interfaceC1669870tRm.LIZIZ(i, this.h);
            }
            View view = this.l;
            if (view != null) {
                TimonTransmit.android_view_View_postDelayed(view, new Runnable() { // from class: X.0duc
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        WeakHandler weakHandler;
                        C1658270t94 c1658270t942 = c1658270t94;
                        if (c1658270t942 != null && (weakHandler = c1658270t942.LIZLLL) != null) {
                            weakHandler.sendEmptyMessage(3);
                        }
                    }
                }, 100L);
                return;
            }
            return;
        }
        C1658410t9I c1658410t9I2 = this.f;
        if (c1658410t9I2 != null) {
            c1658410t9I2.E80(i, this.h);
        }
        View view2 = this.l;
        if (view2 == null) {
            return;
        }
        TimonTransmit.android_view_View_postDelayed(view2, new Runnable() { // from class: X.0dud
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                WeakHandler weakHandler;
                C1658270t94 c1658270t942 = c1658270t94;
                if (c1658270t942 != null && (weakHandler = c1658270t942.LIZLLL) != null) {
                    weakHandler.sendEmptyMessage(3);
                }
            }
        }, 100L);
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0105  */
    @Override // X.AbstractC1072510duI
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIJ(X.C1658270t94 r9, com.ss.android.ugc.aweme.pinch.util.VideoPinchUtil r10) {
        /*
            Method dump skipped, instructions count: 421
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.pinch.inner.presenter.PinchVideoBelowBarPresenter.LJIIJ(X.0t94, com.ss.android.ugc.aweme.pinch.util.VideoPinchUtil):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0102  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJ(android.view.View r8, android.view.ViewGroup r9) {
        /*
            Method dump skipped, instructions count: 270
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.pinch.inner.presenter.PinchVideoBelowBarPresenter.LJJ(android.view.View, android.view.ViewGroup):void");
    }
}
