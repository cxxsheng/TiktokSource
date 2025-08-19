package com.ss.android.ugc.aweme.videoanalyzeentrance.v2;

import X.AbstractC550300LbN;
import X.C1318760kJT;
import X.C14HE;
import X.C19512111Fk;
import X.C2283408qL;
import X.C552300Leb;
import X.C920003bv;
import X.InterfaceC550250LbI;
import X.RunnableC549330LZo;
import Y.ACListenerS26S0200000_13;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import android.view.View;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* loaded from: classes6.dex */
public final class PrivateStatusSettingNewStyleView extends AbstractC550300LbN {
    public View q;
    public DuxImageView r;
    public DuxTextView s;

    @Override // X.AbstractC550510Lbi
    public final void LJIIIIZZ(C1318760kJT c1318760kJT) {
    }

    @Override // X.AbstractC550510Lbi
    public final void LJIIIZ() {
    }

    @Override // X.AbstractC550300LbN
    public final boolean LJIIZILJ() {
        return false;
    }

    @Override // X.AbstractC550300LbN
    public final void LJIJI() {
        View view = this.q;
        if (view != null) {
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0LZm
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.i.getViewModel().n.setValue(Float.valueOf(0.0f));
                }
            });
        }
    }

    @Override // X.AbstractC550300LbN
    public final void onShow() {
        LJIILJJIL().setAlpha(1.0f);
        View view = this.q;
        if (view != null) {
            TimonTransmit.android_view_View_post(view, new RunnableC549330LZo(view, this));
        }
    }

    public final int LJJIII(int i) {
        if (PrivacyPermissionService.LIZIZ.LJIIJ()) {
            return R.drawable.__res_0x7f082fca;
        }
        return i;
    }

    @Override // X.AbstractC550300LbN
    public final void LJIJ(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.i.getViewModel().f.observe(owner, new C2283408qL(new ALambdaS913S0100000_29(this, 1129)));
    }

    @Override // X.AbstractC550300LbN
    public final void LJJI(boolean z) {
        View view;
        super.LJJI(z);
        if (LJIILJJIL().getVisibility() == 0 && (view = this.q) != null) {
            TimonTransmit.android_view_View_post(view, new RunnableC549330LZo(view, this));
        }
    }

    public final void LJJII(String str) {
        DuxImageView duxImageView = this.r;
        if (duxImageView != null) {
            duxImageView.setVisibility(8);
        }
        DuxTextView duxTextView = this.s;
        if (duxTextView != null) {
            duxTextView.setVisibility(0);
        }
        DuxTextView duxTextView2 = this.s;
        if (duxTextView2 != null) {
            duxTextView2.setText(str);
        }
    }

    public final void LJJIFFI(int i) {
        Drawable drawable = AppCompatResources.getDrawable(this.d, i);
        if (drawable != null) {
            drawable.setTint(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.d, R.color.__res_0x7f060095));
        } else {
            drawable = null;
        }
        DuxImageView duxImageView = this.r;
        if (duxImageView != null) {
            duxImageView.setVisibility(0);
        }
        DuxTextView duxTextView = this.s;
        if (duxTextView != null) {
            duxTextView.setVisibility(8);
        }
        DuxImageView duxImageView2 = this.r;
        if (duxImageView2 != null) {
            duxImageView2.setImageDrawable(drawable);
        }
    }

    @Override // X.AbstractC550510Lbi
    public final void LJII(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.lal);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        LJIL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.k46);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        LJJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.jo8).setVisibility(8);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.up_);
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setVisibility(0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, new ACListenerS26S0200000_13(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, this, 91));
        this.q = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.r = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.up__res_0x7f0a8814);
        this.s = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.up__res_0x7f0a8815);
        View viewLJIILL = LJIILL();
        int i = C14HE.LJIIL;
        C14HE c14he = C920003bv.LIZ;
        Context context = view.getContext();
        c14he.getClass();
        C552300Leb.LIZLLL(viewLJIILL, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, C14HE.LJIIJ(context), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        C19512111Fk.LIZIZ.getProfileLargeFontModeUtil().LIZLLL(20, this.r);
        DuxTextView duxTextView = this.s;
        if (duxTextView != null) {
            duxTextView.setTextSize(0, r3.getProfileLargeFontModeUtil().LJ(14));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PrivateStatusSettingNewStyleView(View view, InterfaceC550250LbI managerContext) {
        super(view, managerContext);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(managerContext, "managerContext");
    }
}
