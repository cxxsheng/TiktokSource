package com.ss.android.ugc.aweme.pad_impl.channel.cinema.section.appointment;

import X.C0XNL;
import X.C109X;
import X.C10CJ;
import X.C10CQ;
import X.C192407109a;
import X.C19244810Ap;
import X.C19244910Aq;
import X.C674620QRl;
import X.C815570VsG;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.dux.drawable.RotatingDrawable;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.dux.window.bean.BreakPointClass;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.pad_impl.channel.cinema.data.model.PadVideoAppointmentRepository;
import com.ss.android.ugc.aweme.pad_impl.channel.common.section.PadChannelSectionType;
import com.ss.android.ugc.aweme.pad_impl.channel.common.section.base.BasePadChannelSection;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import defpackage.v2;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class PadChannelAppointmentSection extends BasePadChannelSection {
    public final PadChannelSectionType B;
    public RecyclerView C;
    public C674620QRl D;
    public C10CQ E;
    public int F;
    public final Lazy G;
    public final DmtTextView H;
    public final ConstraintLayout I;

    /* renamed from: J, reason: collision with root package name */
    public final Lazy f11489J;

    @Override // com.ss.android.ugc.aweme.pad_impl.channel.common.section.base.BasePadChannelSection
    public int getResId() {
        return R.layout.__res_0x7f0d2051;
    }

    @Override // com.ss.android.ugc.aweme.pad_impl.channel.common.section.base.BasePadChannelSection
    public PadChannelSectionType getSectionType() {
        return this.B;
    }

    private final DuxButton getBottomLoadingAnimation() {
        return (DuxButton) this.G.getValue();
    }

    private final PadVideoAppointmentRepository getMPadVideoAppointmentRepository() {
        return (PadVideoAppointmentRepository) this.f11489J.getValue();
    }

    public final void LJIILJJIL() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.sun);
        DuxButton bottomLoadingAnimation = getBottomLoadingAnimation();
        RotatingDrawable rotatingDrawable = new RotatingDrawable(ContextCompat.getDrawable(bottomLoadingAnimation.getContext(), R.drawable.__res_0x7f0816c3));
        rotatingDrawable.stop();
        bottomLoadingAnimation.setIcon(rotatingDrawable);
        bottomLoadingAnimation.setVisibility(8);
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
    }

    @Override // com.ss.android.ugc.aweme.pad_impl.channel.common.section.base.BasePadChannelSection
    public final void LIZJ() {
        int size;
        RecyclerView recyclerView;
        DuxWindowAdaptManager.INSTANCE.getClass();
        BreakPointClass breakPointClassLJIIIZ = DuxWindowAdaptManager.LJIIIZ();
        float f = C192407109a.LIZLLL(breakPointClassLJIIIZ).LIZ;
        DmtTextView dmtTextView = this.H;
        if (dmtTextView != null) {
            dmtTextView.setTextSize(f);
        }
        ConstraintLayout constraintLayout = this.I;
        if (constraintLayout != null) {
            int i = breakPointClassLJIIIZ.LIZIZ.LIZJ;
            constraintLayout.setPadding(i, constraintLayout.getPaddingTop(), i, constraintLayout.getPaddingBottom());
        }
        ArrayList<C19244810Ap> mCardList = getMCardList();
        if (mCardList != null) {
            size = mCardList.size();
        } else {
            size = this.F;
        }
        int i2 = this.F;
        C674620QRl c674620QRl = this.D;
        if (c674620QRl != null && (recyclerView = this.C) != null) {
            recyclerView.removeItemDecoration(c674620QRl);
        }
        int iMin = Math.min(i2, Math.min(size, this.F));
        C815570VsG c815570VsG = breakPointClassLJIIIZ.LIZIZ;
        C674620QRl c674620QRl2 = new C674620QRl(iMin, c815570VsG.LIZJ, c815570VsG.LIZIZ);
        RecyclerView recyclerView2 = this.C;
        if (recyclerView2 != null) {
            recyclerView2.addItemDecoration(c674620QRl2);
        }
        this.D = c674620QRl2;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0052  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILIIL() {
        /*
            r7 = this;
            long r3 = android.os.SystemClock.elapsedRealtime()
            X.10Am r0 = r7.getMHeaderInfo()
            if (r0 == 0) goto Le6
            java.lang.Integer r2 = r0.LIZIZ()
        Le:
            com.ss.android.ugc.aweme.pad_impl.channel.common.config.PadChannelSectionHeaderType r0 = com.ss.android.ugc.aweme.pad_impl.channel.common.config.PadChannelSectionHeaderType.NEW_YEAR_SHOW
            int r1 = r0.getValue()
            r6 = 0
            if (r2 == 0) goto L9f
            int r0 = r2.intValue()
            if (r0 != r1) goto L9f
            com.ss.android.ugc.aweme.pad_impl.channel.cinema.data.model.PadVideoAppointmentRepository r1 = r7.getMPadVideoAppointmentRepository()
            java.util.ArrayList r0 = r7.getMCardList()
            r1.getClass()
            java.util.List r5 = com.ss.android.ugc.aweme.pad_impl.channel.cinema.data.model.PadVideoAppointmentRepository.LJ(r0)
            com.ss.android.ugc.aweme.pad_impl.channel.cinema.data.model.PadVideoAppointmentRepository r0 = r7.getMPadVideoAppointmentRepository()
            kotlin.jvm.functions.Function2<? super java.lang.Integer, ? super java.util.ArrayList<java.lang.Long>, kotlin.Unit> r0 = r0.LJ
            if (r0 != 0) goto L43
            com.ss.android.ugc.aweme.pad_impl.channel.cinema.data.model.PadVideoAppointmentRepository r2 = r7.getMPadVideoAppointmentRepository()
            kotlin.jvm.internal.ALambdaS99S0100100_38 r1 = new kotlin.jvm.internal.ALambdaS99S0100100_38
            r0 = 0
            r1.<init>(r7, r3, r0)
            r2.getClass()
            r2.LJ = r1
        L43:
            com.ss.android.ugc.aweme.pad_impl.channel.cinema.data.model.PadVideoAppointmentRepository r0 = r7.getMPadVideoAppointmentRepository()
            r0.LIZIZ(r5)
            java.util.ArrayList r5 = (java.util.ArrayList) r5
            boolean r0 = r5.isEmpty()
            if (r0 != 0) goto Le4
        L52:
            r4 = 1
            r0 = 2131393588(0x7f0a7c34, float:1.8407836E38)
            android.view.View r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r7, r0)
            r0 = 8
            r1.setVisibility(r0)
            com.bytedance.dux.button.DuxButton r3 = r7.getBottomLoadingAnimation()
            r3.setVisibility(r6)
            com.bytedance.dux.drawable.RotatingDrawable r2 = new com.bytedance.dux.drawable.RotatingDrawable
            android.content.Context r1 = r3.getContext()
            r0 = 2131236547(0x7f0816c3, float:1.808932E38)
            android.graphics.drawable.Drawable r0 = androidx.core.content.ContextCompat.getDrawable(r1, r0)
            r2.<init>(r0)
            r2.start()
            r3.setIcon(r2)
            r0 = 3000(0xbb8, double:1.482E-320)
            bolts.Task r2 = bolts.Task.delay(r0)
            Y.AContinuationS683S0100000_38 r1 = new Y.AContinuationS683S0100000_38
            r0 = 2
            r1.<init>(r7, r0)
            r2.continueWith(r1)
        L8b:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r0 = "appointment all enable: "
            r1.<init>(r0)
            r1.append(r4)
            java.lang.String r1 = r1.toString()
            java.lang.String r0 = "PadChannelAppointmentSection"
            X.C109X.LIZLLL(r0, r1)
            return
        L9f:
            com.ss.android.ugc.aweme.pad_impl.channel.common.config.PadChannelSectionHeaderType r0 = com.ss.android.ugc.aweme.pad_impl.channel.common.config.PadChannelSectionHeaderType.LIMITED_TIME_FREE
            int r1 = r0.getValue()
            if (r2 == 0) goto Le4
            int r0 = r2.intValue()
            if (r0 != r1) goto Le4
            com.ss.android.ugc.aweme.pad_impl.channel.cinema.data.model.PadVideoAppointmentRepository r1 = r7.getMPadVideoAppointmentRepository()
            java.util.ArrayList r0 = r7.getMCardList()
            r1.getClass()
            java.util.List r5 = com.ss.android.ugc.aweme.pad_impl.channel.cinema.data.model.PadVideoAppointmentRepository.LIZLLL(r0)
            com.ss.android.ugc.aweme.pad_impl.channel.cinema.data.model.PadVideoAppointmentRepository r0 = r7.getMPadVideoAppointmentRepository()
            kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> r0 = r0.LIZLLL
            if (r0 != 0) goto Ld3
            com.ss.android.ugc.aweme.pad_impl.channel.cinema.data.model.PadVideoAppointmentRepository r2 = r7.getMPadVideoAppointmentRepository()
            kotlin.jvm.internal.ALambdaS99S0100100_38 r1 = new kotlin.jvm.internal.ALambdaS99S0100100_38
            r0 = 1
            r1.<init>(r7, r3, r0)
            r2.getClass()
            r2.LJFF = r1
        Ld3:
            com.ss.android.ugc.aweme.pad_impl.channel.cinema.data.model.PadVideoAppointmentRepository r0 = r7.getMPadVideoAppointmentRepository()
            r0.LJI(r5)
            java.util.ArrayList r5 = (java.util.ArrayList) r5
            boolean r0 = r5.isEmpty()
            if (r0 != 0) goto Le4
            goto L52
        Le4:
            r4 = 0
            goto L8b
        Le6:
            r2 = 0
            goto Le
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.pad_impl.channel.cinema.section.appointment.PadChannelAppointmentSection.LJIILIIL():void");
    }

    @Override // com.ss.android.ugc.aweme.pad_impl.channel.common.section.base.BasePadChannelSection
    public final void LJIIIIZZ(BreakPointClass windowSizeClass) {
        Intrinsics.checkNotNullParameter(windowSizeClass, "windowSizeClass");
        LIZJ();
        BasePadChannelSection.LJIIJ(this.C);
    }

    @Override // com.ss.android.ugc.aweme.pad_impl.channel.common.section.base.BasePadChannelSection
    public void setTopPadding(int i) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.sub);
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setPadding(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getPaddingLeft(), i, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getPaddingRight(), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getPaddingBottom());
    }

    @Override // com.ss.android.ugc.aweme.pad_impl.channel.common.section.base.BasePadChannelSection, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pad.cha1.cin.sec4.app11.pad39", "com_ss_android_ugc_aweme_pad_impl_channel_cinema_section_appointment_PadChannelAppointmentSection_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public PadChannelAppointmentSection(Context context) {
        DmtTextView dmtTextView;
        PadChannelSectionType sectionType = PadChannelSectionType.APPOINTMENT;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sectionType, "sectionType");
        super(context, null, sectionType);
        this.B = sectionType;
        this.F = 10;
        this.G = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 467));
        View mContainerView = getMContainerView();
        if (mContainerView != null) {
            dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(mContainerView, R.id.sut);
        } else {
            dmtTextView = null;
        }
        this.H = dmtTextView;
        View mContainerView2 = getMContainerView();
        this.I = mContainerView2 != null ? (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(mContainerView2, R.id.syc) : null;
        this.f11489J = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(context, 469));
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x021f  */
    @Override // com.ss.android.ugc.aweme.pad_impl.channel.common.section.base.BasePadChannelSection
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZLLL(kotlin.coroutines.Continuation<? super kotlin.Unit> r9) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 551
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.pad_impl.channel.cinema.section.appointment.PadChannelAppointmentSection.LIZLLL(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.ss.android.ugc.aweme.pad_impl.channel.common.section.base.BasePadChannelSection
    public final void LJIIL(C19244910Aq section, C10CJ pageKey, String str) throws NumberFormatException {
        int i;
        String str2;
        Intrinsics.checkNotNullParameter(section, "section");
        Intrinsics.checkNotNullParameter(pageKey, "pageKey");
        try {
            str2 = (String) ((HashMap) GsonUtil.fromJson(section.LJ(), (Class) new HashMap().getClass())).get("max_items");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pad.cha1.cin.sec4.app11.pad39", "seupsec3", "java/lang/Exception", ProfileManager.VERSION);
            C109X.LIZIZ("PadChannelAppointmentSection", "get maxItems fail");
        }
        if (str2 != null) {
            i = Integer.parseInt(str2);
        } else {
            i = 10;
        }
        this.F = i;
        super.LJIIL(section, pageKey, str);
    }
}
