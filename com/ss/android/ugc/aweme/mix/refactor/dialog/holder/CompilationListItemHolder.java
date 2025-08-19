package com.ss.android.ugc.aweme.mix.refactor.dialog.holder;

import X.C1034320cuh;
import X.C1448205ev;
import X.C1509205ol;
import X.C1510505oy;
import X.C1699210uD6;
import X.C1699430uDS;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.widget.DuxCheckBox;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.mix.api.Source;
import com.ss.android.ugc.aweme.mix.refactor.dialog.CompilationListFragment;
import java.util.HashMap;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes28.dex */
public final class CompilationListItemHolder extends C1034320cuh {
    public final Lazy A;
    public final boolean e;
    public final View f;
    public final View g;
    public final RemoteImageView h;
    public final DuxTextView i;
    public final DuxTextView j;
    public final DuxTextView k;
    public final DuxTextView l;

    /* renamed from: m, reason: collision with root package name */
    public final DuxTextView f11306m;
    public final DuxTextView n;
    public final Lazy o;
    public final Lazy p;
    public final Lazy q;
    public final Lazy r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f11307t;
    public final Lazy u;
    public final DuxImageView v;
    public final Lazy w;
    public Aweme x;
    public int y;
    public boolean z;

    public final C1509205ol i2() {
        return (C1509205ol) this.A.getValue();
    }

    public final DuxTextView j2() {
        Object value = this.q.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (DuxTextView) value;
    }

    public final DuxImageView k2() {
        Object value = this.p.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (DuxImageView) value;
    }

    public final DuxCheckBox l2() {
        Object value = this.w.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (DuxCheckBox) value;
    }

    public final void h2() {
        j2().setTextColor(this.c);
        this.i.setTextColor(this.d);
        this.j.setTextColor(this.c);
        this.k.setTextColor(this.c);
        this.f11306m.setTextColor(this.c);
        this.n.setTextColor(this.c);
        Object value = this.o.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        Drawable drawableMutate = ((ImageView) value).getDrawable().mutate();
        Intrinsics.checkNotNullExpressionValue(drawableMutate, "mutate(...)");
        DrawableCompat.setTint(drawableMutate, this.c);
        Object value2 = this.o.getValue();
        Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
        ((AppCompatImageView) value2).setImageDrawable(drawableMutate);
        Drawable drawableMutate2 = k2().getDrawable().mutate();
        Intrinsics.checkNotNullExpressionValue(drawableMutate2, "mutate(...)");
        DrawableCompat.setTint(drawableMutate2, this.c);
        k2().setImageDrawable(drawableMutate2);
        this.l.setTextColor(this.c);
        this.l.setCompoundDrawablesWithIntrinsicBounds(R.drawable.__res_0x7f0848a6, 0, 0, 0);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onDownloadStateEvent(C1510505oy event) {
        String aid;
        HashMap<Aweme, Boolean> map;
        Intrinsics.checkNotNullParameter(event, "event");
        String aid2 = event.LIZ.getAid();
        Aweme aweme = this.x;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (Intrinsics.areEqual(aid2, aid)) {
            int i = event.LIZIZ;
            this.y = i;
            if (i == 0) {
                this.z = true;
                l2().setEnabled(true);
                this.itemView.setBackgroundColor(0);
                return;
            }
            this.z = false;
            l2().setChecked(false);
            l2().setEnabled(false);
            this.itemView.setBackgroundResource(R.color.__res_0x7f060040);
            C1509205ol c1509205olI2 = i2();
            if (c1509205olI2 == null || (map = c1509205olI2.c) == null) {
                return;
            }
            map.remove(event.LIZ);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:193:0x041f  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x042d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m2(com.ss.android.ugc.aweme.feed.model.Aweme r19) {
        /*
            Method dump skipped, instructions count: 1288
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.mix.refactor.dialog.holder.CompilationListItemHolder.m2(com.ss.android.ugc.aweme.feed.model.Aweme):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CompilationListItemHolder(View view, C1699430uDS config, CompilationListFragment component) {
        MutableLiveData<HashMap<String, Set<Integer>>> mutableLiveData;
        MutableLiveData<Pair<Source, Aweme>> mutableLiveData2;
        super(view, config, component);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(component, "component");
        this.e = !config.LJI.night();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.l_z_res_0x7f0a52a1);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.f = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.l_5_res_0x7f0a52a7);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.g = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.l_6_res_0x7f0a52a8);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.h = (RemoteImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.me__res_0x7f0a53ff);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.i = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.l9w);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.j = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.l_r);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.k = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ma0);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.l = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.l_l);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        this.f11306m = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.mbv);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "findViewById(...)");
        this.n = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9;
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(view, 585));
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(view, 587));
        this.q = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(view, 575));
        this.r = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(view, 584));
        this.s = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(view, 586));
        this.f11307t = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(view, 577));
        this.u = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(view, 576));
        this.v = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._420_res_0x7f0ac937);
        this.w = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(view, 588));
        this.A = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(component, 659));
        C1699210uD6 c1699210uD6H2 = component.CV().H2();
        if (c1699210uD6H2 != null && (mutableLiveData2 = c1699210uD6H2.c) != null) {
            mutableLiveData2.observeForever(new C1448205ev(new ALambdaS917S0100000_33(this, 414)));
        }
        C1699210uD6 c1699210uD6H22 = component.CV().H2();
        if (c1699210uD6H22 != null && (mutableLiveData = c1699210uD6H22.a) != null) {
            mutableLiveData.observeForever(new C1448205ev(new ALambdaS917S0100000_33(this, 415)));
        }
    }
}
