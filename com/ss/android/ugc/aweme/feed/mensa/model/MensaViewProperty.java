package com.ss.android.ugc.aweme.feed.mensa.model;

import X.C0G0D;
import X.C1241470iIo;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class MensaViewProperty {
    public boolean LIZ;
    public boolean LIZIZ;
    public View LIZJ;
    public View LIZLLL;
    public View LJ;
    public View LJFF;
    public int LJI;
    public float LJII;
    public float LJIIIIZZ;
    public float LJIIIZ;
    public float LJIIJ;
    public float LJIIJJI;
    public float LJIIL;
    public float LJIILIIL;
    public float LJIILJJIL;

    public final boolean LIZ(MensaContext mContext) {
        Object objCreateFailure;
        Integer numValueOf;
        int i;
        int iLJI;
        View view;
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        if (this.LIZIZ) {
            return false;
        }
        try {
            objCreateFailure = mContext.getQContext().getUiManager().rootView();
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.men1.mo.men21", "shored3", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Integer numValueOf2 = null;
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        View view2 = (View) objCreateFailure;
        if (view2 == null) {
            return false;
        }
        float measuredHeight = view2.getMeasuredHeight();
        boolean z = true;
        if (this.LIZJ == null || this.LIZLLL == null || this.LJ == null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.ig__res_0x7f0a3aac);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
                return false;
            }
            this.LIZJ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.b_j_res_0x7f0a12b1);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 == null) {
                return false;
            }
            this.LIZLLL = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.nv7);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 == null) {
                return false;
            }
            this.LJ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id._4le_res_0x7f0ac675);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 == null) {
                return false;
            }
            this.LJFF = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        }
        int[] iArr = new int[2];
        MensaViewProperty$shouldReduce$getLocationInUpView$1 mensaViewProperty$shouldReduce$getLocationInUpView$1 = MensaViewProperty$shouldReduce$getLocationInUpView$1.INSTANCE;
        View view3 = this.LIZJ;
        Boolean bool = Boolean.FALSE;
        mensaViewProperty$shouldReduce$getLocationInUpView$1.invoke(view2, view3, iArr, bool);
        int i2 = iArr[1];
        mensaViewProperty$shouldReduce$getLocationInUpView$1.invoke(view2, this.LJ, iArr, bool);
        int i3 = iArr[1];
        mensaViewProperty$shouldReduce$getLocationInUpView$1.invoke(view2, this.LIZLLL, iArr, bool);
        int i4 = iArr[1];
        View view4 = this.LIZLLL;
        if (view4 != null) {
            numValueOf = Integer.valueOf(view4.getMeasuredHeight());
        } else {
            numValueOf = null;
        }
        int iLJI2 = i4 + C0G0D.LJI(numValueOf);
        if (!((Boolean) mContext.getMParams().LJJJJIZL.getValue()).booleanValue() && (view = this.LJFF) != null && view.getVisibility() == 0) {
            mensaViewProperty$shouldReduce$getLocationInUpView$1.invoke(view2, this.LJFF, iArr, bool);
            i = iArr[1];
            View view5 = this.LJFF;
            if (view5 != null) {
                numValueOf2 = Integer.valueOf(view5.getMeasuredHeight());
            }
            iLJI = C0G0D.LJI(numValueOf2);
        } else {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id._4lb_res_0x7f0ac672);
            mensaViewProperty$shouldReduce$getLocationInUpView$1.invoke(view2, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, iArr, bool);
            i = iArr[1];
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 != null) {
                numValueOf2 = Integer.valueOf(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5.getMeasuredHeight());
            }
            iLJI = C0G0D.LJI(numValueOf2);
        }
        int i5 = iLJI2 - i2;
        this.LJI = i5;
        int i6 = (i + iLJI) - i3;
        if (measuredHeight <= 0.0f || i5 <= 0 || i6 <= 0) {
            return false;
        }
        float f = i5;
        float f2 = f / measuredHeight;
        this.LJII = f2;
        float f3 = i6;
        float f4 = f3 / f;
        this.LJIIIIZZ = f4;
        this.LJIIIZ = f3 / measuredHeight;
        if (f2 < 0.35d && f4 >= 0.7d) {
            z = false;
        }
        this.LIZ = z;
        if (z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ReduceMaxLineTransform rootHeight: ");
            sb.append(measuredHeight);
            sb.append(", leftHeight: ");
            sb.append(this.LJI);
            sb.append(", descAreaHeight: ");
            sb.append(i6);
            sb.append(", leftAreaHeightPercent: ");
            sb.append(this.LJII);
            sb.append(", descAreaHeightInLeftPercent: ");
            sb.append(this.LJIIIIZZ);
            sb.append(", descAreaHeightInRootPercent: ");
            sb.append(this.LJIIIZ);
            sb.append(", ");
            C1241470iIo.LIZIZ(mContext, StringBuilderCache.release(sb), false);
        }
        return this.LIZ;
    }
}
