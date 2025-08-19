package com.ss.android.ugc.aweme.o.pip.ui;

import X.C1683250tnM;
import X.C2292608rp;
import X.C2292708rq;
import X.C2292808rr;
import X.C2292908rs;
import X.C2293008rt;
import Y.ACListenerS70S0100000_33;
import android.content.Context;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.o.oplayer.modules.control.playpause.OPlayPauseIconModule;
import com.ss.android.ugc.aweme.o.oplayer.modules.control.seekbar.ONoTouchSeekBarModule;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes45.dex */
public final class OPiPPlayControlModule extends QUIModule {
    public final Function1<? super Boolean, Unit> a;
    public final boolean b;
    public final boolean c;
    public final View.OnClickListener d;
    public final View.OnClickListener e;
    public final Function0<Unit> f;
    public final Function0<C1683250tnM> g;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "OPiPPlayControlModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        ArrayList arrayList = new ArrayList();
        C2292708rq c2292708rq = new C2292708rq();
        c2292708rq.LIZIZ = R.id.smj;
        int i = C2292808rr.LIZIZ;
        c2292708rq.LIZJ = new ViewGroup.LayoutParams(i, i);
        c2292708rq.LIZLLL = R.drawable.__res_0x7f084b03;
        c2292708rq.LJ = R.drawable.__res_0x7f084b02;
        c2292708rq.LJFF = -1;
        c2292708rq.LJI = -1;
        c2292708rq.LJII = this.a;
        arrayList.add(new OPlayPauseIconModule(c2292708rq));
        if (this.b) {
            C2292608rp c2292608rp = new C2292608rp();
            c2292608rp.LIZ = R.id.sml;
            int i2 = C2292808rr.LIZJ;
            c2292608rp.LIZIZ = new ViewGroup.LayoutParams(i2, i2);
            c2292608rp.LIZLLL = this.d;
            arrayList.add(new OLeftIconModule(c2292608rp));
        }
        if (this.c) {
            C2292908rs c2292908rs = new C2292908rs();
            c2292908rs.LIZ = R.id.smi;
            int i3 = C2292808rr.LIZJ;
            c2292908rs.LIZIZ = new ViewGroup.LayoutParams(i3, i3);
            c2292908rs.LIZLLL = this.e;
            arrayList.add(new ORightIconModule(c2292908rs));
        }
        C2293008rt c2293008rt = new C2293008rt();
        c2293008rt.LIZIZ = R.id.smn;
        c2293008rt.LIZJ = new ViewGroup.LayoutParams(-1, C2292808rr.LIZLLL);
        arrayList.add(new ONoTouchSeekBarModule(c2293008rt));
        arrayList.add(new OPiPCloseIconModule(new ViewGroup.LayoutParams(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 30.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 27.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), this.f));
        arrayList.add(new OPiPBackIconModule(new ViewGroup.LayoutParams(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 30.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 27.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), this.g));
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d274f, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OPiPPlayControlModule(Function1 playClickAction, boolean z, boolean z2, ACListenerS70S0100000_33 preClickAction, ACListenerS70S0100000_33 nextClickAction, Function0 closeClickAction, Function0 configProvider) {
        super(R.id.smv);
        Intrinsics.checkNotNullParameter(playClickAction, "playClickAction");
        Intrinsics.checkNotNullParameter(preClickAction, "preClickAction");
        Intrinsics.checkNotNullParameter(nextClickAction, "nextClickAction");
        Intrinsics.checkNotNullParameter(closeClickAction, "closeClickAction");
        Intrinsics.checkNotNullParameter(configProvider, "configProvider");
        this.a = playClickAction;
        this.b = z;
        this.c = z2;
        this.d = preClickAction;
        this.e = nextClickAction;
        this.f = closeClickAction;
        this.g = configProvider;
    }
}
