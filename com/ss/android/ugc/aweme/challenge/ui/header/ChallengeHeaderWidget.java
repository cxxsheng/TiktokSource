package com.ss.android.ugc.aweme.challenge.ui.header;

import X.AbstractC1330370kcC;
import X.C05FI;
import X.C1329640kb1;
import X.InterfaceC1329650kb2;
import Y.AObjectS165S0100000_28;
import Y.AObjectS83S0200000_28;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.LinearLayout;
import androidx.core.app.ComponentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.WidgetManager;
import com.ss.android.ugc.aweme.challenge.viewmodel.ChallengeDetailViewModel;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public class ChallengeHeaderWidget extends AbstractC1330370kcC {
    public LinearLayout h;
    public ViewGroup i;
    public boolean j;
    public ViewStub u;
    public View v;
    public C05FI x;
    public final Lazy k = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(77));
    public final Lazy l = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(78));

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f8866m = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(80));
    public final Lazy n = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(83));
    public final Lazy o = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(82));
    public final Lazy p = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(79));
    public final Lazy q = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(84));
    public final Lazy r = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(202));
    public final Lazy s = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(81));

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f8867t = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 53));
    public final Lazy w = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 52));

    @Override // X.AbstractC1330370kcC
    public int LJIILLIIL() {
        return R.layout.__res_0x7f0d0643;
    }

    @Override // X.AbstractC1330370kcC, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final int LJIJJLI() {
        return this.b.getHeight();
    }

    @Override // X.AbstractC1330370kcC
    public final void onPause() {
        super.onPause();
        EventBusWrapper.unregister(this);
    }

    @Override // X.AbstractC1330370kcC
    public final void onResume() {
        super.onResume();
        EventBusWrapper.register(this);
    }

    public final C1329640kb1 LJIJI() {
        return (C1329640kb1) this.p.getValue();
    }

    public LiveData<Unit> LJIJJ() {
        return (LiveData) this.w.getValue();
    }

    public final void LJJ(C05FI onCheckChangeListener) {
        Intrinsics.checkNotNullParameter(onCheckChangeListener, "onCheckChangeListener");
        if (this.j) {
            C1329640kb1 c1329640kb1LJIJI = LJIJI();
            c1329640kb1LJIJI.getClass();
            Iterator it = ((ArrayList) c1329640kb1LJIJI.l).iterator();
            while (it.hasNext()) {
                ((InterfaceC1329650kb2) it.next()).LJII(onCheckChangeListener);
            }
            return;
        }
        this.x = onCheckChangeListener;
    }

    public void LJJI(float f) {
        ViewGroup viewGroup = this.i;
        if (viewGroup != null) {
            viewGroup.setAlpha(1 - f);
        }
        if (this.j) {
            Iterator it = ((ArrayList) LJIJI().l).iterator();
            while (it.hasNext()) {
                ((InterfaceC1329650kb2) it.next()).LJ(f);
            }
        }
    }

    @Override // X.AbstractC1330370kcC
    public void LJIJ(View view) {
        if (view == null) {
            return;
        }
        WidgetManager widgetManagerLJIIZILJ = LJIIZILJ();
        widgetManagerLJIIZILJ.load(R.id.blk, (AbstractC1330370kcC) this.k.getValue());
        widgetManagerLJIIZILJ.load(R.id.bqm, (AbstractC1330370kcC) this.l.getValue(), false);
        widgetManagerLJIIZILJ.load(R.id.fv_, (AbstractC1330370kcC) this.f8866m.getValue());
        widgetManagerLJIIZILJ.load(R.id.yb5, (AbstractC1330370kcC) this.n.getValue());
        widgetManagerLJIIZILJ.load(R.id.qnc, (AbstractC1330370kcC) this.o.getValue());
        widgetManagerLJIIZILJ.load(LJIJI());
        widgetManagerLJIIZILJ.load(R.id.yj_, (AbstractC1330370kcC) this.q.getValue());
        widgetManagerLJIIZILJ.load(R.id.in5, (AbstractC1330370kcC) this.r.getValue());
        widgetManagerLJIIZILJ.load(R.id.c_y_res_0x7f0a19d4, (AbstractC1330370kcC) this.s.getValue());
        this.h = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.lv8);
        this.i = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.c_b_res_0x7f0a19bd);
        MutableLiveData<Boolean> mutableLiveData = ((ChallengeDetailViewModel) this.f8867t.getValue()).o;
        Context context = this.a;
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        mutableLiveData.observe((ComponentActivity) context, new AObjectS165S0100000_28(this, 17));
        this.j = true;
        C05FI c05fi = this.x;
        if (c05fi != null) {
            LJJ(c05fi);
        }
        MutableLiveData mutableLiveData2 = ((ChallengeDetailViewModel) this.f8867t.getValue()).j;
        Context context2 = this.a;
        Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        mutableLiveData2.observe((ComponentActivity) context2, new AObjectS83S0200000_28(view, this, 1));
        MutableLiveData mutableLiveData3 = ((ChallengeDetailViewModel) this.f8867t.getValue()).j;
        Context context3 = this.a;
        Intrinsics.checkNotNull(context3, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        mutableLiveData3.observe((ComponentActivity) context3, new AObjectS83S0200000_28(view, this, 2));
    }
}
