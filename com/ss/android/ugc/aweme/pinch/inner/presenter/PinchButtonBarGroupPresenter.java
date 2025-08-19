package com.ss.android.ugc.aweme.pinch.inner.presenter;

import X.AbstractC1072510duI;
import X.C1072360du3;
import X.C1072500duH;
import X.C1072590duQ;
import X.C14HE;
import X.C1656370t60;
import X.C1658270t94;
import X.C1658410t9I;
import X.C21629519e6;
import X.C510570JtU;
import X.C920003bv;
import X.InterfaceC1072480duF;
import X.InterfaceC1658360t9D;
import Y.AObjectS162S0100000_24;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.pinch.experiment.JXPinchLayoutOpt;
import com.ss.android.ugc.aweme.pinch.experiment.PinchVideoBottomBarSettings;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS549S0200000_24;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class PinchButtonBarGroupPresenter extends C1072500duH {
    public final View l;

    /* renamed from: m, reason: collision with root package name */
    public AbstractC1072510duI f11561m;
    public final Lazy n;
    public final Lazy o;
    public final Lazy p;
    public boolean q;
    public final Lazy r;

    @Override // X.C1072500duH, X.AbstractC1072510duI
    public final void LJIILLIIL() {
        super.LJIILLIIL();
        this.l.setVisibility(8);
        this.k.clear();
    }

    @Override // X.AbstractC1072510duI
    public final void LJIIJJI() {
        Fragment fragment;
        InterfaceC1658360t9D interfaceC1658360t9D = this.g;
        if (interfaceC1658360t9D != null) {
            C1658270t94 c1658270t94 = this.b;
            if (c1658270t94 != null) {
                fragment = c1658270t94.LIZIZ;
            } else {
                fragment = null;
            }
            interfaceC1658360t9D.UD(fragment, new AObjectS162S0100000_24(this, 90));
        }
    }

    @Override // X.AbstractC1072510duI
    public final boolean LJIILIIL() {
        Aweme aweme;
        C1658270t94 c1658270t94;
        Aweme aweme2 = this.h;
        if (((aweme2 == null || aweme2.getAwemeType() != 133) && ((aweme = this.h) == null || aweme.getAwemeType() != 134)) || ((c1658270t94 = this.b) != null && c1658270t94.LJJIJIL)) {
            return true;
        }
        return false;
    }

    public final void LJI() {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        MutableLiveData<Boolean> mutableLiveData;
        InterfaceC1072480duF interfaceC1072480duF;
        ViewGroup.LayoutParams layoutParams = this.l.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        } else {
            marginLayoutParams = null;
        }
        if (marginLayoutParams != null) {
            marginLayoutParams.bottomMargin = 0;
        }
        this.l.requestLayout();
        int i = C14HE.LJIIL;
        C14HE c14he = C920003bv.LIZ;
        if (!c14he.LJIIIIZZ && !JXPinchLayoutOpt.LIZ()) {
            this.l.setBackgroundColor(0);
        } else {
            this.l.setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
        }
        Object obj = this.f11561m;
        if ((obj instanceof InterfaceC1072480duF) && (interfaceC1072480duF = (InterfaceC1072480duF) obj) != null) {
            interfaceC1072480duF.LJI();
        }
        C1658410t9I c1658410t9I = this.f;
        if (c1658410t9I != null && (mutableLiveData = c1658410t9I.Q) != null) {
            mutableLiveData.setValue(Boolean.valueOf(c14he.LJIIIIZZ));
        }
    }

    @Override // X.AbstractC1072510duI
    public final void LJIIL() {
        FragmentActivity fragmentActivity;
        C1656370t60 c1656370t60LIZ;
        MutableLiveData<Pair<String, Boolean>> mutableLiveData;
        Fragment fragment;
        Fragment fragment2;
        C1658410t9I c1658410t9I = this.f;
        Fragment fragment3 = null;
        if (c1658410t9I != null) {
            C1658270t94 c1658270t94 = this.b;
            if (c1658270t94 != null) {
                fragment2 = c1658270t94.LIZIZ;
            } else {
                fragment2 = null;
            }
            c1658410t9I.V30(fragment2, new AObjectS162S0100000_24(this, 91));
        }
        C1658410t9I c1658410t9I2 = this.f;
        if (c1658410t9I2 != null) {
            C1658270t94 c1658270t942 = this.b;
            if (c1658270t942 != null) {
                fragment = c1658270t942.LIZIZ;
            } else {
                fragment = null;
            }
            c1658410t9I2.IS(fragment, new AObjectS162S0100000_24(this, 92));
        }
        C1658410t9I c1658410t9I3 = this.f;
        if (c1658410t9I3 != null) {
            C1658270t94 c1658270t943 = this.b;
            if (c1658270t943 != null) {
                fragment3 = c1658270t943.LIZIZ;
            }
            c1658410t9I3.Ws(fragment3, new AObjectS162S0100000_24(this, 93));
        }
        C1658270t94 c1658270t944 = this.b;
        if (c1658270t944 != null && (fragmentActivity = c1658270t944.LIZ) != null && (c1656370t60LIZ = C1072590duQ.LIZ(fragmentActivity, this.i)) != null && (mutableLiveData = c1656370t60LIZ.e) != null) {
            mutableLiveData.observe(fragmentActivity, new C510570JtU(new ALambdaS908S0100000_24(this, 577)));
        }
    }

    @Override // X.AbstractC1072510duI
    public final void LJIILJJIL() {
        boolean z;
        AbstractC1072510duI abstractC1072510duI;
        Aweme aweme;
        int duration;
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this.l, new View.OnTouchListener() { // from class: X.0duJ
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return true;
            }
        });
        C1658410t9I c1658410t9I = this.f;
        if (c1658410t9I != null && !c1658410t9I.Eg1()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            this.l.setVisibility(8);
        }
        if (PinchVideoBottomBarSettings.LIZ()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.l, R.id.ykm).setVisibility(8);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.l, R.id._4cz_res_0x7f0ac520).setVisibility(8);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.l, R.id._4c0_res_0x7f0ac521).setVisibility(8);
        }
        Iterator<AbstractC1072510duI> it = this.k.iterator();
        while (it.hasNext()) {
            it.next().LJIILLIIL();
        }
        this.k.clear();
        if (!C21629519e6.LJJJIL(this.h) && !C21629519e6.LJIJI(this.h)) {
            C1658270t94 c1658270t94 = this.b;
            if (c1658270t94 != null && c1658270t94.LJJIJIL && C21629519e6.LJJIFFI(this.h)) {
                abstractC1072510duI = (AbstractC1072510duI) this.r.getValue();
            } else {
                abstractC1072510duI = (AbstractC1072510duI) this.o.getValue();
            }
        } else {
            abstractC1072510duI = (AbstractC1072510duI) this.n.getValue();
        }
        this.f11561m = abstractC1072510duI;
        if (PinchVideoBottomBarSettings.LIZ() && (aweme = this.h) != null) {
            Video video = aweme.getVideo();
            if (video != null) {
                duration = video.getDuration();
            } else {
                duration = -1;
            }
            if (duration > ((Number) PinchVideoBottomBarSettings.LIZLLL.getValue()).longValue() * 1000 && C21629519e6.LJJLIL(aweme) && (this.f11561m instanceof C1072360du3)) {
                this.f11561m = (AbstractC1072510duI) this.p.getValue();
            }
        }
        AbstractC1072510duI abstractC1072510duI2 = this.f11561m;
        if (abstractC1072510duI2 != null) {
            this.k.add(abstractC1072510duI2);
        }
        LJI();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PinchButtonBarGroupPresenter(View rootView, View view) {
        super(rootView);
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(view, "view");
        this.l = view;
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS549S0200000_24(rootView, this, 88));
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS549S0200000_24(rootView, this, 89));
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS549S0200000_24(rootView, this, 90));
        this.r = LazyKt__LazyJVMKt.lazy(new ALambdaS549S0200000_24(rootView, this, 87));
    }
}
