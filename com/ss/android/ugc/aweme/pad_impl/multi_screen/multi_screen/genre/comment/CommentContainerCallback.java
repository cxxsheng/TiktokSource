package com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.genre.comment;

import X.C1068910doU;
import X.C2028507qK;
import X.C21648619hB;
import X.C2265891Dfk;
import X.C2266231DgI;
import X.InterfaceC1057080dVP;
import X.InterfaceC2265901Dfl;
import X.RunnableC1068820doL;
import X.RunnableC504610Jjs;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeControl;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.ALambdaS961S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class CommentContainerCallback extends C21648619hB {
    public static final TransmitHandler LJIILLIIL;
    public final FragmentActivity LJIIIIZZ;
    public final InterfaceC2265901Dfl LJIIIZ;
    public Fragment LJIIJ;
    public final String LJIIJJI;
    public RunnableC504610Jjs LJIIL;
    public RunnableC1068820doL LJIILIIL;
    public final Lazy LJIILJJIL;
    public final Lazy LJIILL;

    @Override // X.C21648619hB, X.AbstractC21648819hD
    public final FragmentActivity LIZIZ() {
        return this.LJIIIIZZ;
    }

    @Override // X.C21648619hB, X.AbstractC21648819hD, X.InterfaceC2266061Dg1
    public final Fragment getFragment() {
        return this.LJIIJ;
    }

    @Override // X.C21648619hB, X.AbstractC21648819hD, X.InterfaceC2266061Dg1
    public final String p0() {
        return this.LJIIJJI;
    }

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "CommentContainerCallback_<clinit>_mainHandler");
        LJIILLIIL = transmitHandler;
    }

    @Override // X.AbstractC21648819hD, X.InterfaceC2266061Dg1
    public final void LIZ() {
        CommentService.LIZ.getClass();
        InterfaceC1057080dVP interfaceC1057080dVP = (InterfaceC1057080dVP) CommentServiceImpl.LLLL().LLLILZJ(InterfaceC1057080dVP.class, this.LJIIJ);
        if (interfaceC1057080dVP != null) {
            interfaceC1057080dVP.hide();
        }
    }

    @Override // X.AbstractC21648819hD, X.InterfaceC2266061Dg1
    public final boolean d0() {
        Lazy lazy = CommentContainerSplitExperiment.LIZ;
        if ((!C1068910doU.LIZIZ.LJ() && ((Number) CommentContainerSplitExperiment.LIZ.getValue()).intValue() == 1) || !CommentContainerSplitExperiment.LIZ()) {
            return true;
        }
        return false;
    }

    @Override // X.C21648619hB, X.AbstractC21648819hD, X.InterfaceC2266061Dg1
    public final void setFragment(Fragment fragment) {
        this.LJIIJ = fragment;
    }

    @Override // X.AbstractC21648819hD, X.InterfaceC2266061Dg1
    public final boolean k0(Aweme aweme) {
        AwemeControl awemeControl;
        AwemeControl awemeControl2;
        if (aweme == null || (awemeControl = aweme.getAwemeControl()) == null || !awemeControl.canComment() || (awemeControl2 = aweme.getAwemeControl()) == null || !awemeControl2.canShowComment() || aweme.getAwemeType() == 6000) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC21648819hD, X.InterfaceC2266061Dg1
    public final void o0(Aweme aweme, String str) {
        if (this.LJIIL == null) {
            this.LJIIL = new RunnableC504610Jjs(new ALambdaS879S0100000_48(this, 381), new ALambdaS961S0100000_24(this, 66));
        }
        RunnableC504610Jjs runnableC504610Jjs = this.LJIIL;
        if (runnableC504610Jjs != null) {
            runnableC504610Jjs.LIZ(aweme, str);
        }
    }

    @Override // X.AbstractC21648819hD, X.InterfaceC2266061Dg1
    public final void g0(Aweme aweme, String str, String str2) {
        long j;
        String str3 = str;
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j2 = C2266231DgI.LIZ;
        C2266231DgI.LIZ = jCurrentTimeMillis;
        long j3 = jCurrentTimeMillis - j2;
        if (str3 == null) {
            str3 = "";
        }
        C2265891Dfk c2265891Dfk = (C2265891Dfk) this.LJIILL.getValue();
        if (c2265891Dfk != null) {
            c2265891Dfk.fl1();
            j = c2265891Dfk.s;
            c2265891Dfk.s = 0L;
        } else {
            j = 0;
        }
        C2028507qK.LIZ(aweme, str2, 1, j3, str3, j);
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00af  */
    @Override // X.C21648619hB, X.AbstractC21648819hD, X.InterfaceC2266061Dg1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void f0(android.view.View r18, boolean r19, boolean r20) {
        /*
            r17 = this;
            java.lang.String r0 = "drawerView"
            r3 = r18
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            r8 = 0
            java.lang.String r1 = X.C2265941Dfp.LIZ(r8)
            java.lang.String r0 = "landscape_change"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            r2 = 1
            if (r0 == 0) goto Lcb
            r11 = 2
        L16:
            r4 = r17
            kotlin.Lazy r0 = r4.LJIILJJIL
            java.lang.Object r0 = r0.getValue()
            X.14Va r0 = (X.C20317114Va) r0
            r5 = 0
            if (r0 == 0) goto Lc8
            com.ss.android.ugc.aweme.feed.model.Aweme r9 = r0.a
        L25:
            androidx.fragment.app.FragmentActivity r0 = r4.LJIIIIZZ
            com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel r0 = X.C21600419Yp.LIZJ(r0)
            if (r0 == 0) goto L33
            java.lang.String r10 = r0.getEventType()
            if (r10 != 0) goto L35
        L33:
            java.lang.String r10 = ""
        L35:
            long r12 = java.lang.System.currentTimeMillis()
            long r0 = X.C2266231DgI.LIZ
            X.C2266231DgI.LIZ = r12
            long r12 = r12 - r0
            kotlin.Lazy r0 = r4.LJIILJJIL
            r0.getValue()
            java.lang.String r14 = X.C16EO.LIZIZ(r5)
            java.lang.String r0 = "getAid(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r14, r0)
            kotlin.Lazy r0 = r4.LJIILL
            java.lang.Object r5 = r0.getValue()
            X.1Dfk r5 = (X.C2265891Dfk) r5
            r15 = 0
            if (r5 == 0) goto L60
            r5.fl1()
            long r0 = r5.s
            r5.s = r15
            r15 = r0
        L60:
            X.C2028507qK.LIZ(r9, r10, r11, r12, r14, r15)
            r6 = r20
            r7 = r19
            if (r7 != 0) goto L6b
            if (r6 == 0) goto Lab
        L6b:
            java.lang.String r1 = X.C2265941Dfp.LIZ(r8)
            java.lang.String r0 = "slide_video"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto Laf
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.genre.comment.CommentContainerSplitExperiment.LIZ
            X.0doU r0 = X.C1068910doU.LIZIZ
            boolean r0 = r0.LJ()
            if (r0 != 0) goto Laf
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.genre.comment.CommentContainerSplitExperiment.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            if (r0 != r2) goto Laf
            X.0doL r0 = r4.LJIILIIL
            if (r0 != 0) goto L9a
            X.0doL r0 = new X.0doL
            r0.<init>()
            r4.LJIILIIL = r0
        L9a:
            X.0doL r5 = r4.LJIILIIL
            if (r5 == 0) goto Lab
            androidx.fragment.app.Fragment r0 = r4.LJIIJ
            if (r0 == 0) goto Lab
            r5.a = r0
            com.ss.android.ugc.bytex.async.stack.TransmitHandler r2 = com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.genre.comment.CommentContainerCallback.LJIILLIIL
            r0 = 500(0x1f4, double:2.47E-321)
            r2.postDelayed(r5, r0)
        Lab:
            super.f0(r3, r7, r6)
            return
        Laf:
            X.07hW r0 = com.ss.android.ugc.aweme.comment.services.CommentService.LIZ
            r0.getClass()
            com.ss.android.ugc.aweme.comment.services.CommentService r2 = com.ss.android.ugc.aweme.comment.CommentServiceImpl.LLLL()
            java.lang.Class<X.0dVP> r1 = X.InterfaceC1057080dVP.class
            androidx.fragment.app.Fragment r0 = r4.LJIIJ
            X.0WaA r0 = r2.LLLILZJ(r1, r0)
            X.0dVP r0 = (X.InterfaceC1057080dVP) r0
            if (r0 == 0) goto Lab
            r0.hide()
            goto Lab
        Lc8:
            r9 = r5
            goto L25
        Lcb:
            r11 = 1
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.genre.comment.CommentContainerCallback.f0(android.view.View, boolean, boolean):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommentContainerCallback(FragmentActivity activity, InterfaceC2265901Dfl containerFragment, Fragment fragment, String splitScreenType) {
        super(activity, containerFragment, fragment, splitScreenType);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(containerFragment, "containerFragment");
        Intrinsics.checkNotNullParameter(splitScreenType, "splitScreenType");
        this.LJIIIIZZ = activity;
        this.LJIIIZ = containerFragment;
        this.LJIIJ = fragment;
        this.LJIIJJI = splitScreenType;
        this.LJIILJJIL = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 379));
        this.LJIILL = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 380));
    }
}
