package com.bytedance.ies.ugc.aweme.photos.horizon.holder.image.flow;

import X.C1071660dsv;
import X.C1659230tAc;
import X.C1662890tGW;
import X.C1663080tGp;
import X.C1664320tIp;
import X.C506840JnT;
import Y.AObjectS170S0100000_33;
import Y.AUListenerS217S0100000_33;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.view.View;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.category.utils.CommonUtilsKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel;
import com.ss.android.ugc.aweme.horizon.holder.CommonVHPresenter;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonStruct;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.ugc.aweme.ImageUrlStruct;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes28.dex */
public final class SystemBgToColorPresenter extends CommonVHPresenter {
    public final ImageView p;
    public final Lazy q;
    public final Lazy r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public C1659230tAc f7797t;
    public boolean u;

    public final void LJIIIZ() {
        this.a.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.g, R.color.__res_0x7f060004));
        this.p.setImageResource(R.drawable.__res_0x7f08347e);
    }

    public final void LJIIJ() {
        String str;
        ImageUrlStruct urlStruct;
        C1664320tIp c1664320tIp = C1664320tIp.LIZIZ;
        CommonHorizonStruct commonHorizonStruct = this.l;
        if (commonHorizonStruct != null && (urlStruct = commonHorizonStruct.getUrlStruct()) != null) {
            str = urlStruct.uri;
        } else {
            str = null;
        }
        C1659230tAc c1659230tAcLIZIZ = c1664320tIp.LIZIZ(this.k.getAweme(), str);
        this.f7797t = c1659230tAcLIZIZ;
        if (c1659230tAcLIZIZ != null) {
            c1664320tIp.LIZLLL(this.a, c1659230tAcLIZIZ);
        } else {
            this.a.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.g, R.color.__res_0x7f06011b));
        }
        this.p.setImageResource(R.drawable.__res_0x7f084bbf);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SystemBgToColorPresenter(C1662890tGW vhContext) {
        Unit unit;
        super(vhContext);
        Intrinsics.checkNotNullParameter(vhContext, "vhContext");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.lg0);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.p = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Lazy lazyLJJIIZ = CommonUtilsKt.LJJIIZ(new ALambdaS864S0100000_33(this, 110));
        this.q = lazyLJJIIZ;
        this.r = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 111));
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 112));
        this.s = lazy;
        try {
            ((C1663080tGp) lazy.getValue()).f.LJI(this.b, new ALambdaS917S0100000_33(this, 102), new C506840JnT(new ALambdaS917S0100000_33(this, 103)));
            IPinchViewModel iPinchViewModel = (IPinchViewModel) lazyLJJIIZ.getValue();
            if (iPinchViewModel != null) {
                iPinchViewModel.TI0(this.b, new AObjectS170S0100000_33(this, 30));
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.m1866constructorimpl(unit);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.ph.hor.hol.ima.flo.SystemBgToColorPresenter", "<i", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    @Override // com.bytedance.android.horizon.holder.HorizonVHPresenter, X.InterfaceC1660690tCy
    public final void onViewHolderSelected(int i) {
        String str;
        ImageUrlStruct urlStruct;
        if (Intrinsics.areEqual(((C1663080tGp) this.s.getValue()).e.getValue(), Boolean.TRUE)) {
            LJIIJ();
            return;
        }
        if (this.f7797t == null) {
            C1664320tIp c1664320tIp = C1664320tIp.LIZIZ;
            CommonHorizonStruct commonHorizonStruct = this.l;
            if (commonHorizonStruct != null && (urlStruct = commonHorizonStruct.getUrlStruct()) != null) {
                str = urlStruct.uri;
            } else {
                str = null;
            }
            this.f7797t = c1664320tIp.LIZIZ(this.k.getAweme(), str);
        }
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.g, R.color.__res_0x7f06011b);
        C1659230tAc c1659230tAc = this.f7797t;
        if (c1659230tAc != null) {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = c1659230tAc.LIZ;
        }
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.g, R.color.__res_0x7f060004);
        if (((C1071660dsv) this.r.getValue()).f && this.f7797t != null && iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 != iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22) {
            ValueAnimator valueAnimatorOfArgb = ValueAnimator.ofArgb(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2, iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22);
            valueAnimatorOfArgb.setDuration(200L);
            valueAnimatorOfArgb.addUpdateListener(new AUListenerS217S0100000_33(this, 5));
            TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfArgb, new AnimatorListenerAdapter() { // from class: X.0tGk
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationCancel(animation);
                    this.a.LJIIIZ();
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationEnd(animation);
                    this.a.LJIIIZ();
                }
            });
            valueAnimatorOfArgb.start();
            return;
        }
        LJIIIZ();
    }

    @Override // com.ss.android.ugc.aweme.horizon.holder.CommonVHPresenter
    public final void LJIIIIZZ(CommonHorizonStruct struct, int i) {
        String str;
        Intrinsics.checkNotNullParameter(struct, "struct");
        if (this.f7797t == null) {
            C1664320tIp c1664320tIp = C1664320tIp.LIZIZ;
            ImageUrlStruct urlStruct = struct.getUrlStruct();
            if (urlStruct != null) {
                str = urlStruct.uri;
            } else {
                str = null;
            }
            this.f7797t = c1664320tIp.LIZIZ(this.k.getAweme(), str);
        }
        if (Intrinsics.areEqual(((C1663080tGp) this.s.getValue()).e.getValue(), Boolean.TRUE)) {
            LJIIJ();
        } else {
            LJIIIZ();
        }
    }
}
