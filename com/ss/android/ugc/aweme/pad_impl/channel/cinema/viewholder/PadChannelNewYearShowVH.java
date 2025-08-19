package com.ss.android.ugc.aweme.pad_impl.channel.cinema.viewholder;

import X.AbstractC19245310Au;
import X.AnonymousClass1006;
import X.C109X;
import X.C10BG;
import X.C1758760vl9;
import X.C192402108v;
import X.C192404108x;
import X.C192407109a;
import X.C19244810Ap;
import X.C19245410Av;
import X.C427090Gi8;
import android.content.Context;
import android.content.res.Resources;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.dux.button.DuxButton;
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
public final class PadChannelNewYearShowVH extends AbstractC19245310Au {
    public final Function0<C10BG> j;
    public final DmtTextView k;
    public final DmtTextView l;

    /* renamed from: m, reason: collision with root package name */
    public final DmtTextView f11492m;
    public final DuxButton n;
    public final View o;
    public final ConstraintLayout p;
    public final Lazy q;
    public final Lazy r;
    public final Lazy s;

    @Override // X.AbstractC19245310Au
    public final Function0<C10BG> h2() {
        return this.j;
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0126  */
    @Override // X.AbstractC19245310Au
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void l2(X.C192426109t r17) {
        /*
            Method dump skipped, instructions count: 481
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.pad_impl.channel.cinema.viewholder.PadChannelNewYearShowVH.l2(X.109t):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PadChannelNewYearShowVH(ViewGroup parent, Function0 function0) {
        super(R.layout.__res_0x7f0d204d, parent, function0);
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.j = function0;
        this.k = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.sxw);
        this.l = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.sve);
        this.f11492m = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.svb);
        this.n = (DuxButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.su2);
        this.o = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.sxx);
        this.p = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.su4);
        this.q = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 484));
        this.r = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 482));
        this.s = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 483));
    }

    public static void p2(C427090Gi8 c427090Gi8, String str, String str2) {
        String string;
        AnonymousClass1006 anonymousClass1006LIZIZ;
        Long lLIZ;
        String strLIZJ = null;
        if (c427090Gi8 != null && (lLIZ = c427090Gi8.LIZ()) != null) {
            string = lLIZ.toString();
        } else {
            string = null;
        }
        int value = PadChannelCardDataType.APPOINTMENT.getValue();
        if (c427090Gi8 != null && (anonymousClass1006LIZIZ = c427090Gi8.LIZIZ()) != null) {
            strLIZJ = anonymousClass1006LIZIZ.LIZJ();
        }
        C192402108v.LJ(value, string, str2, strLIZJ, str);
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
        View view = (View) this.q.getValue();
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            layoutParams.width = i2;
            layoutParams.height = -2;
        }
        ConstraintLayout constraintLayout = this.p;
        if (constraintLayout != null) {
            ViewGroup.LayoutParams layoutParams2 = constraintLayout.getLayoutParams();
            layoutParams2.width = i2;
            layoutParams2.height = i3;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v3, types: [boolean] */
    public final void o2(final DuxButton duxButton, final Context context, final Resources resources, final C427090Gi8 c427090Gi8, final String str) {
        long jLongValue;
        long jLongValue2;
        Long lLIZ;
        Boolean boolLIZJ;
        AnonymousClass1006 anonymousClass1006LIZIZ;
        Long lLIZIZ;
        if (duxButton.LIZJ()) {
            duxButton.endLoading();
        }
        if (c427090Gi8 != null && (anonymousClass1006LIZIZ = c427090Gi8.LIZIZ()) != null && (lLIZIZ = anonymousClass1006LIZIZ.LIZIZ()) != null) {
            jLongValue = lLIZIZ.longValue();
        } else {
            jLongValue = 0;
        }
        int iAreEqual = 0;
        zBooleanValue = false;
        boolean zBooleanValue = false;
        if (jLongValue <= C192404108x.LIZ()) {
            String string = resources.getText(R.string.__res_0x7f1162d1).toString();
            DuxToast.showText(context, string);
            p2(c427090Gi8, string, str);
            if (c427090Gi8 != null && (boolLIZJ = c427090Gi8.LIZJ()) != null) {
                zBooleanValue = boolLIZJ.booleanValue();
            }
            C192402108v.LIZIZ(-1, 0L, "single", zBooleanValue);
            C109X.LJ("PadChannelNewYearShowVH", "makeAndCancelAppointment fail, content status change");
            return;
        }
        if (!duxButton.LIZJ()) {
            duxButton.startLoading();
        }
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final Ref.IntRef intRef = new Ref.IntRef();
        if (((PadVideoAppointmentRepository) this.s.getValue()).LIZJ == null) {
            PadVideoAppointmentRepository padVideoAppointmentRepository = (PadVideoAppointmentRepository) this.s.getValue();
            Function1<Integer, Unit> function1 = new Function1<Integer, Unit>() { // from class: com.ss.android.ugc.aweme.pad_impl.channel.cinema.viewholder.PadChannelNewYearShowVH$makeAndCancelAppointment$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                    boolean zAreEqual;
                    String string2;
                    int iIntValue = num.intValue();
                    if (duxButton.LIZJ()) {
                        duxButton.endLoading();
                    }
                    C427090Gi8 c427090Gi82 = c427090Gi8;
                    if (c427090Gi82 != null) {
                        zAreEqual = Intrinsics.areEqual(c427090Gi82.LIZJ(), Boolean.FALSE);
                    } else {
                        zAreEqual = false;
                    }
                    if (zAreEqual) {
                        if (iIntValue != -1) {
                            if (iIntValue == 0 || iIntValue != 1) {
                                intRef.element = -3;
                                string2 = resources.getText(R.string.__res_0x7f1162d0).toString();
                            } else {
                                c427090Gi8.LJFF(Boolean.TRUE);
                                duxButton.setText(resources.getText(R.string.__res_0x7f110677));
                                intRef.element = 0;
                                string2 = resources.getText(R.string.__res_0x7f1162d2).toString();
                            }
                        } else {
                            intRef.element = -2;
                            string2 = resources.getText(R.string.__res_0x7f1162cf).toString();
                        }
                    } else if (iIntValue != -1) {
                        if (iIntValue == 0 || iIntValue != 1) {
                            intRef.element = -3;
                            string2 = resources.getText(R.string.__res_0x7f1162d0).toString();
                        } else {
                            C427090Gi8 c427090Gi83 = c427090Gi8;
                            if (c427090Gi83 != null) {
                                c427090Gi83.LJFF(Boolean.FALSE);
                            }
                            duxButton.setText(resources.getText(R.string.__res_0x7f11066d));
                            intRef.element = 0;
                            string2 = resources.getText(R.string.__res_0x7f1162ce).toString();
                        }
                    } else {
                        intRef.element = -2;
                        string2 = resources.getText(R.string.__res_0x7f1162cf).toString();
                    }
                    DuxToast.showText(context, string2);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("make appointment finish, responseStatus: ");
                    sb.append(iIntValue);
                    C109X.LIZLLL("PadChannelNewYearShowVH", StringBuilderCache.release(sb));
                    C192402108v.LIZIZ(intRef.element, SystemClock.elapsedRealtime() - jElapsedRealtime, "single", false);
                    PadChannelNewYearShowVH padChannelNewYearShowVH = this;
                    C427090Gi8 c427090Gi84 = c427090Gi8;
                    String str2 = str;
                    padChannelNewYearShowVH.getClass();
                    PadChannelNewYearShowVH.p2(c427090Gi84, string2, str2);
                    return Unit.INSTANCE;
                }
            };
            padVideoAppointmentRepository.getClass();
            padVideoAppointmentRepository.LIZJ = function1;
        }
        if (c427090Gi8 != null) {
            iAreEqual = Intrinsics.areEqual(c427090Gi8.LIZJ(), Boolean.TRUE);
        }
        PadVideoAppointmentRepository padVideoAppointmentRepository2 = (PadVideoAppointmentRepository) this.s.getValue();
        if (c427090Gi8 != null && (lLIZ = c427090Gi8.LIZ()) != null) {
            jLongValue2 = lLIZ.longValue();
        } else {
            jLongValue2 = 0;
        }
        padVideoAppointmentRepository2.LIZ(iAreEqual, jLongValue2);
    }
}
