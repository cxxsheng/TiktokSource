package com.bytedance.android.xr.ringtone.ui.select.page;

import X.C1305204wx;
import X.C1828170xZ6;
import X.C1828290xZI;
import X.C438850H2q;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.xr.ringtone.ui.select.page.enumm.XrRingTonePageState;
import com.bytedance.android.xr.ringtone.ui.select.page.viewmodel.XrRingToneBasePageViewModel;
import com.bytedance.android.xr.ringtone.ui.viewmodel.XrRingToneMediatorViewModel;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.tools.view.widget.DoubleColorBallAnimationView;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS843S0100000_12;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public abstract class XrRingToneBasePageFragment extends Fragment implements SceneInterface {
    public RecyclerView c;
    public View d;
    public View e;
    public View f;
    public View g;
    public DoubleColorBallAnimationView h;
    public DuxTextView j;
    public DuxTextView k;
    public DuxImageView l;

    /* renamed from: m, reason: collision with root package name */
    public DuxTextView f7406m;
    public final Lazy n = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 210));
    public final Lazy o;
    public final Lazy p;
    public final Lazy q;

    public String getSceneFullName() {
        return "com/bytedance/android/xr/ringtone/ui/select/page/XrRingToneBasePageFragment";
    }

    public String getSceneSimpleName() {
        return "XrRingToneBasePageFragment";
    }

    public abstract Class<? extends XrRingToneBasePageViewModel> wV();

    public final C1828290xZI<Music> uV() {
        return (C1828290xZI) this.q.getValue();
    }

    public final XrRingToneBasePageViewModel vV() {
        return (XrRingToneBasePageViewModel) this.p.getValue();
    }

    public XrRingToneBasePageFragment() {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.o = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS867S0100000_36(this, 209));
        this.p = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS867S0100000_36(this, 211));
        this.q = LazyKt__LazyJVMKt.lazy(new ALambdaS843S0100000_12(this, 17));
    }

    public final void fetch() {
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        if (!C438850H2q.LIZ(contextRequireContext)) {
            ((C1828170xZ6) this.n.getValue()).Yk1(XrRingTonePageState.ERROR);
        } else {
            ((C1828170xZ6) this.n.getValue()).Yk1(XrRingTonePageState.LOADING);
            vV().fetch();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        DoubleColorBallAnimationView doubleColorBallAnimationView;
        DuxTextView duxTextView;
        DuxTextView duxTextView2;
        DuxTextView duxTextView3;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.c = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wog);
        this.e = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.r_5_res_0x7f0a78f3);
        this.f = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.pyh);
        this.g = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.hvt);
        this.d = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.szj);
        View view2 = this.f;
        DuxImageView duxImageView = null;
        if (view2 != null) {
            doubleColorBallAnimationView = (DoubleColorBallAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.ek7);
        } else {
            doubleColorBallAnimationView = null;
        }
        this.h = doubleColorBallAnimationView;
        View view3 = this.g;
        if (view3 != null) {
            duxTextView = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id._18v_res_0x7f0ab73a);
        } else {
            duxTextView = null;
        }
        this.j = duxTextView;
        View view4 = this.g;
        if (view4 != null) {
            duxTextView2 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id._18u_res_0x7f0ab739);
        } else {
            duxTextView2 = null;
        }
        this.k = duxTextView2;
        View view5 = this.g;
        if (view5 != null) {
            duxTextView3 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id.bl9);
        } else {
            duxTextView3 = null;
        }
        this.f7406m = duxTextView3;
        View view6 = this.g;
        if (view6 != null) {
            duxImageView = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view6, R.id.mxr);
        }
        this.l = duxImageView;
        DuxTextView duxTextView4 = this.f7406m;
        if (duxTextView4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView4, new ACListenerS40S0100000_2(this, 1015));
        }
        RecyclerView recyclerView = this.c;
        if (recyclerView != null) {
            recyclerView.getParent().requestDisallowInterceptTouchEvent(true);
            recyclerView.setNestedScrollingEnabled(true);
            recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
            recyclerView.setAdapter(uV());
        }
        ((XrRingToneMediatorViewModel) this.o.getValue()).j.observe(getViewLifecycleOwner(), new C1305204wx(new ALambdaS896S0100000_12(this, 54)));
        vV().h.observe(getViewLifecycleOwner(), new C1305204wx(new ALambdaS920S0100000_36(this, 58)));
        ((C1828170xZ6) this.n.getValue()).d.observe(getViewLifecycleOwner(), new C1305204wx(new ALambdaS920S0100000_36(this, 59)));
        fetch();
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d4566, viewGroup, false);
    }
}
