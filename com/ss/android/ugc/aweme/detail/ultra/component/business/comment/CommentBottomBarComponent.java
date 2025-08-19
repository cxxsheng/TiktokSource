package com.ss.android.ugc.aweme.detail.ultra.component.business.comment;

import X.C0LML;
import X.C0LOT;
import X.C14HE;
import X.C546250LNs;
import X.C549580LaD;
import X.C920003bv;
import X.InterfaceC1054920dRv;
import X.InterfaceC551290Lcy;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.comment.ui.CommentInputFragment;
import com.ss.android.ugc.aweme.detail.ultra.component.base.lifecycle.LifecycleOwnerType;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.Dispatchers;
import t.TimonTransmit;

/* loaded from: classes6.dex */
public final class CommentBottomBarComponent extends C0LOT implements InterfaceC551290Lcy {
    public C0LML c;
    public final int d = R.layout.__res_0x7f0d0b19;

    @Override // X.InterfaceC551290Lcy
    public final void onDestroyView() {
    }

    @Override // X.InterfaceC551290Lcy
    public final void setUserVisibleHint(boolean z) {
    }

    @Override // X.C0LOV
    public final int LJIJJ() {
        return this.d;
    }

    @Override // X.C0LOT
    public final void LJIL() {
        LJJ();
    }

    public final void LJJ() {
        View view = this.b;
        if (view != null) {
            view.setBackgroundResource(R.drawable.__res_0x7f08174a);
        }
        C0LML c0lml = this.c;
        if (c0lml != null) {
            c0lml.gN(false);
            c0lml.cb("");
            c0lml.dg();
            c0lml.i3();
            c0lml.SN();
            c0lml.onPageSelected(LJIILL().Iw().LJIJJLI());
            c0lml.ON(false);
            c0lml.LP(true);
        }
    }

    @Override // X.InterfaceC551290Lcy
    public final void LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // X.InterfaceC551500LdJ
    public final void LIZJ(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // X.InterfaceC551500LdJ
    public final void LJ(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // X.InterfaceC551500LdJ
    public final void LJI(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // X.InterfaceC551500LdJ
    public final void LJIIIIZZ(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // X.InterfaceC551500LdJ
    public final void LJIIIZ(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // X.InterfaceC551500LdJ
    public final void LJIIL(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // X.C0LOB
    public final void LJIILLIIL(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        LJJ();
    }

    @Override // X.C0LOV
    public final void LJIJJLI(View view) {
        FragmentManager childFragmentManager;
        Intrinsics.checkNotNullParameter(view, "view");
        this.b = view;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams != null) {
            int i = C14HE.LJIIL;
            C14HE c14he = C920003bv.LIZ;
            FragmentActivity activity = LJIILL().getActivity();
            c14he.getClass();
            layoutParams.height = C14HE.LJ(activity);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
        }
        CommentService.LIZ.getClass();
        CommentService commentServiceLLLL = CommentServiceImpl.LLLL();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wb8);
        Fragment fragment = LJIILL().getFragment();
        CommentInputFragment commentInputFragment = null;
        if (fragment != null) {
            childFragmentManager = fragment.getChildFragmentManager();
        } else {
            childFragmentManager = null;
        }
        final CommentInputFragment commentInputFragmentLJLLI = commentServiceLLLL.LJLLI(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, childFragmentManager, C549580LaD.LIZ(LJIILL()), LJIILL().LJJIL().getPreviousPage(), (InterfaceC1054920dRv) LJIILL().XR0(Reflection.getOrCreateKotlinClass(CommentComponent.class)), null, true, LJIILL().LJJIL().getEnterMethodValue());
        if (commentInputFragmentLJLLI != null) {
            commentInputFragmentLJLLI.gN(false);
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0LNw
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C0LML c0lml = commentInputFragmentLJLLI;
                    this.getClass();
                    c0lml.cb("");
                }
            });
            commentInputFragment = commentInputFragmentLJLLI;
        }
        this.c = commentInputFragment;
    }

    @Override // X.InterfaceC551290Lcy
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        LJIILL().y80(Reflection.getOrCreateKotlinClass(C546250LNs.class), Dispatchers.getMain().getImmediate(), new ALambdaS897S0100000_13(this, 120));
    }
}
