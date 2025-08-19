package com.ss.android.ugc.aweme.pad_impl.channel.cinema.viewholder;

import X.AbstractC19245310Au;
import X.C109X;
import X.C10BG;
import X.C10CG;
import X.C1758760vl9;
import X.C192402108v;
import X.C192404108x;
import X.C192407109a;
import X.C19244810Ap;
import X.C19245410Av;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.dux.window.bean.BreakPointClass;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.pad_impl.channel.cinema.data.model.PadVideoAppointmentRepository;
import com.ss.android.ugc.aweme.pad_impl.channel.common.config.PadChannelCardDataType;
import com.ss.android.ugc.aweme.pad_impl.channel.common.section.base.SectionInteractType;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes33.dex */
public final class PadChannelLimitedTimeFreeVH extends AbstractC19245310Au {
    public final Function0<C10BG> j;
    public final DmtTextView k;
    public final DmtTextView l;

    /* renamed from: m, reason: collision with root package name */
    public final DmtTextView f11490m;
    public final DmtTextView n;
    public final DuxButton o;
    public final ConstraintLayout p;
    public final DuxImageView q;
    public final DmtTextView r;
    public final ConstraintLayout s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f11491t;
    public final Lazy u;
    public final ConstraintLayout v;

    @Override // X.AbstractC19245310Au
    public final Function0<C10BG> h2() {
        return this.j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x020e  */
    @Override // X.AbstractC19245310Au
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void l2(final X.C192426109t r20) {
        /*
            Method dump skipped, instructions count: 548
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.pad_impl.channel.cinema.viewholder.PadChannelLimitedTimeFreeVH.l2(X.109t):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PadChannelLimitedTimeFreeVH(ViewGroup parent, Function0 function0) {
        super(R.layout.__res_0x7f0d204c, parent, function0);
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.j = function0;
        this.k = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.sve);
        this.l = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.svb);
        this.f11490m = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.svd);
        this.n = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.sva);
        this.o = (DuxButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.su2);
        this.p = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.svf);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.suz);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.q = (DuxImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.r = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.su__res_0x7f0a7c4e);
        this.s = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.st3);
        this.f11491t = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 477));
        this.u = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 476));
        this.v = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.su4);
    }

    @Override // X.AbstractC19245310Au
    public final void m2(C19244810Ap data, C19245410Av c19245410Av, SectionInteractType interactType) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(interactType, "interactType");
        DuxWindowAdaptManager.INSTANCE.getClass();
        BreakPointClass breakPointClassLJIIIZ = DuxWindowAdaptManager.LJIIIZ();
        C1758760vl9 c1758760vl9LIZ = C192407109a.LIZ(breakPointClassLJIIIZ);
        float fLJFF = DuxWindowAdaptManager.LJFF(null);
        int i = c1758760vl9LIZ.LIZIZ;
        int i2 = (((int) fLJFF) * i) + ((i - 1) * breakPointClassLJIIIZ.LIZIZ.LIZIZ);
        int i3 = (int) (i2 * 1.5f);
        ConstraintLayout constraintLayout = this.v;
        if (constraintLayout != null) {
            ViewGroup.LayoutParams layoutParams = constraintLayout.getLayoutParams();
            layoutParams.width = i2;
            layoutParams.height = i3;
        }
    }

    public final void o2(final DuxButton duxButton, final C10CG c10cg, final String str) {
        long jLongValue;
        Integer numLJII;
        String strLIZ;
        Integer numLJII2;
        Long lLJIIL;
        if (duxButton.LIZJ()) {
            duxButton.endLoading();
        }
        if (c10cg != null && (lLJIIL = c10cg.LJIIL()) != null) {
            jLongValue = lLJIIL.longValue();
        } else {
            jLongValue = 0;
        }
        boolean z = true;
        String strLIZIZ = null;
        int i = 0;
        if (jLongValue <= C192404108x.LIZ()) {
            String string = duxButton.getResources().getText(R.string.__res_0x7f1162d1).toString();
            DuxToast.showText(duxButton.getContext(), string);
            if (c10cg != null) {
                strLIZ = c10cg.LIZ();
                strLIZIZ = c10cg.LJIILL();
            } else {
                strLIZ = null;
            }
            C192402108v.LJ(PadChannelCardDataType.LONG_VIDEO.getValue(), strLIZ, str, strLIZIZ, string);
            if (c10cg == null || (numLJII2 = c10cg.LJII()) == null || numLJII2.intValue() != 1) {
                z = false;
            }
            C192402108v.LIZ(-1, 0L, "single", z);
            C109X.LJ("PadChannelLimitedTimeFreeVH", "makeAndCancelAppointment fail, content status change");
            return;
        }
        if (!duxButton.LIZJ()) {
            duxButton.startLoading();
        }
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final Ref.IntRef intRef = new Ref.IntRef();
        if (((PadVideoAppointmentRepository) this.u.getValue()).LIZLLL == null) {
            PadVideoAppointmentRepository padVideoAppointmentRepository = (PadVideoAppointmentRepository) this.u.getValue();
            Function1<Integer, Unit> function1 = new Function1<Integer, Unit>() { // from class: com.ss.android.ugc.aweme.pad_impl.channel.cinema.viewholder.PadChannelLimitedTimeFreeVH$makeAndCancelAppointment$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                    boolean z2;
                    String string2;
                    String strLIZ2;
                    String strLJIILL;
                    Integer numLJII3;
                    int iIntValue = num.intValue();
                    if (duxButton.LIZJ()) {
                        duxButton.endLoading();
                    }
                    C10CG c10cg2 = c10cg;
                    if (c10cg2 != null && (numLJII3 = c10cg2.LJII()) != null && numLJII3.intValue() == 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                        if (iIntValue != -1) {
                            if (iIntValue != 0) {
                                intRef.element = -3;
                                string2 = duxButton.getResources().getText(R.string.__res_0x7f1162d0).toString();
                            } else {
                                c10cg.LJIJI(1);
                                duxButton.setText(duxButton.getResources().getText(R.string.__res_0x7f110677));
                                intRef.element = 0;
                                string2 = duxButton.getResources().getText(R.string.__res_0x7f1162d2).toString();
                            }
                        } else {
                            intRef.element = -2;
                            string2 = duxButton.getResources().getText(R.string.__res_0x7f1162cf).toString();
                        }
                    } else if (iIntValue != -1) {
                        if (iIntValue != 0) {
                            intRef.element = -3;
                            string2 = duxButton.getResources().getText(R.string.__res_0x7f1162d0).toString();
                        } else {
                            C10CG c10cg3 = c10cg;
                            if (c10cg3 != null) {
                                c10cg3.LJIJI(0);
                            }
                            duxButton.setText(duxButton.getResources().getText(R.string.__res_0x7f11066d));
                            intRef.element = 0;
                            string2 = duxButton.getResources().getText(R.string.__res_0x7f1162ce).toString();
                        }
                    } else {
                        intRef.element = -2;
                        string2 = duxButton.getResources().getText(R.string.__res_0x7f1162cf).toString();
                    }
                    DuxToast.showText(duxButton.getContext(), string2);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("make appointment finish, responseStatus: ");
                    sb.append(iIntValue);
                    C109X.LIZLLL("PadChannelLimitedTimeFreeVH", StringBuilderCache.release(sb));
                    C192402108v.LIZ(intRef.element, SystemClock.elapsedRealtime() - jElapsedRealtime, "single", false);
                    PadChannelLimitedTimeFreeVH padChannelLimitedTimeFreeVH = this;
                    C10CG c10cg4 = c10cg;
                    String str2 = "";
                    if (c10cg4 == null || (strLIZ2 = c10cg4.LIZ()) == null) {
                        strLIZ2 = "";
                    }
                    C10CG c10cg5 = c10cg;
                    if (c10cg5 != null && (strLJIILL = c10cg5.LJIILL()) != null) {
                        str2 = strLJIILL;
                    }
                    String str3 = str;
                    padChannelLimitedTimeFreeVH.getClass();
                    C192402108v.LJ(PadChannelCardDataType.LONG_VIDEO.getValue(), strLIZ2, str3, str2, string2);
                    return Unit.INSTANCE;
                }
            };
            padVideoAppointmentRepository.getClass();
            padVideoAppointmentRepository.LIZLLL = function1;
        }
        if (c10cg != null && (numLJII = c10cg.LJII()) != null && numLJII.intValue() == 0) {
            i = 1;
        }
        int i2 = i ^ 1;
        PadVideoAppointmentRepository padVideoAppointmentRepository2 = (PadVideoAppointmentRepository) this.u.getValue();
        if (c10cg != null) {
            strLIZIZ = c10cg.LIZIZ();
        }
        padVideoAppointmentRepository2.LJFF(i2, strLIZIZ);
    }
}
