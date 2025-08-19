package com.ss.android.ugc.aweme.helper.ambient.appbar;

import X.AbstractC1177540gdh;
import X.C0ZB3;
import X.C0ZDO;
import X.C0ZIJ;
import X.C1185710gqs;
import X.C1185720gqt;
import X.InterfaceC1177720gdz;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.absettings.SearchAmbientRefactorAB;
import com.ss.android.ugc.aweme.discover.model.QueryCorrectInfo;
import com.ss.android.ugc.aweme.helper.ambient.PropertyHolder;
import com.ss.android.ugc.aweme.helper.ambient.PropertyManager;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class CorrectViewAmbientHelper {
    public final Context LIZ;
    public final C0ZB3 LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;
    public final Lazy LJI;
    public final Lazy LJII;
    public AbstractC1177540gdh LJIIIIZZ;
    public final Lazy LJIIIZ;
    public final Lazy LJIIJ;
    public final Lazy LJIIJJI;
    public final Lazy LJIIL;
    public QueryCorrectInfo LJIILIIL;
    public String LJIILJJIL;
    public final C1185720gqt LJIILL;
    public final Lazy LJIILLIIL;

    public final PropertyHolder<C1185710gqs> LIZIZ() {
        return (PropertyHolder) this.LJIILLIIL.getValue();
    }

    public final void LIZJ() {
        PropertyManager propertyManager;
        this.LJIILIIL = null;
        this.LJIILJJIL = null;
        AbstractC1177540gdh abstractC1177540gdh = this.LJIIIIZZ;
        if (abstractC1177540gdh != null && (propertyManager = abstractC1177540gdh.h) != null) {
            propertyManager.fl1(LIZIZ());
        }
    }

    public final void LJ() {
        AbstractC1177540gdh abstractC1177540gdh;
        if (SearchAmbientRefactorAB.LIZ() && (abstractC1177540gdh = this.LJIIIIZZ) != null && abstractC1177540gdh.h != null) {
            PropertyManager.hl1(C0ZDO.LIZ(this.LIZ), LIZIZ());
        }
    }

    public final void LIZLLL() {
        String str;
        QueryCorrectInfo queryCorrectInfo = this.LJIILIIL;
        if (queryCorrectInfo == null || (str = this.LJIILJJIL) == null) {
            return;
        }
        if (queryCorrectInfo.getCorrectedLevel() == 2) {
            C0ZB3 c0zb3 = this.LIZIZ;
            if (c0zb3 != null) {
                c0zb3.LIZIZ(queryCorrectInfo, str, ((Number) this.LIZLLL.getValue()).intValue(), ((Number) this.LJFF.getValue()).intValue(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(c0zb3.getContext(), R.color.__res_0x7f0601f2), ((Number) this.LJIIJ.getValue()).intValue(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(c0zb3.getContext(), R.color.__res_0x7f060198));
                return;
            }
            return;
        }
        C0ZB3 c0zb32 = this.LIZIZ;
        if (c0zb32 == null) {
            return;
        }
        c0zb32.LIZIZ(queryCorrectInfo, str, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(c0zb32.getContext(), R.color.TextPrimary), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(c0zb32.getContext(), R.color.__res_0x7f0601f2), ((Number) this.LJII.getValue()).intValue(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(c0zb32.getContext(), R.color.__res_0x7f060198), ((Number) this.LJIIL.getValue()).intValue());
    }

    public CorrectViewAmbientHelper(Context context, C0ZB3 c0zb3) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        this.LIZIZ = c0zb3;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 328));
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 323));
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 329));
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 324));
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 330));
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 326));
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 331));
        this.LJIIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 325));
        this.LJIIJJI = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 332));
        this.LJIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 327));
        this.LJIILL = new C1185720gqt();
        this.LJIILLIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 333));
    }

    public final void LIZ(QueryCorrectInfo queryCorrectInfo, String str) {
        FragmentActivity fragmentActivity;
        int iIntValue;
        PropertyManager propertyManager;
        Context context = this.LIZ;
        if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
            AbstractC1177540gdh abstractC1177540gdhAl1 = C0ZIJ.LIZIZ(fragmentActivity).al1();
            this.LJIIIIZZ = abstractC1177540gdhAl1;
            if (abstractC1177540gdhAl1 == null) {
                return;
            }
            this.LJIILIIL = queryCorrectInfo;
            this.LJIILJJIL = str;
            if (queryCorrectInfo == null) {
                return;
            }
            if (queryCorrectInfo.getCorrectedLevel() == 2) {
                C1185710gqs c1185710gqs = LIZIZ().LIZ;
                c1185710gqs.LIZ = ((Number) this.LJ.getValue()).intValue();
                c1185710gqs.LIZIZ = ((Number) this.LIZJ.getValue()).intValue();
                c1185710gqs.LIZJ = ((Number) this.LJIIIZ.getValue()).intValue();
                C1185710gqs c1185710gqs2 = LIZIZ().LIZIZ;
                c1185710gqs2.LIZ = ((Number) this.LJFF.getValue()).intValue();
                c1185710gqs2.LIZIZ = ((Number) this.LIZLLL.getValue()).intValue();
                c1185710gqs2.LIZJ = ((Number) this.LJIIJ.getValue()).intValue();
            } else {
                C1185710gqs c1185710gqs3 = LIZIZ().LIZ;
                c1185710gqs3.LIZ = 0;
                if (SearchAmbientRefactorAB.LIZ()) {
                    iIntValue = ((Number) this.LJ.getValue()).intValue();
                } else {
                    iIntValue = ((Number) this.LJI.getValue()).intValue();
                }
                c1185710gqs3.LIZIZ = iIntValue;
                c1185710gqs3.LIZJ = ((Number) this.LJIIJJI.getValue()).intValue();
                C1185710gqs c1185710gqs4 = LIZIZ().LIZIZ;
                c1185710gqs4.LIZ = 0;
                c1185710gqs4.LIZIZ = ((Number) this.LJII.getValue()).intValue();
                c1185710gqs4.LIZJ = ((Number) this.LJIIL.getValue()).intValue();
            }
            LJ();
            AbstractC1177540gdh abstractC1177540gdh = this.LJIIIIZZ;
            if (abstractC1177540gdh != null && (propertyManager = abstractC1177540gdh.h) != null) {
                propertyManager.Yk1(true, new InterfaceC1177720gdz[]{LIZIZ()});
            }
        }
    }
}
