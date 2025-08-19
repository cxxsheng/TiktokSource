package com.ss.android.ugc.aweme.base.redpacket.panel;

import X.AbstractC21379418er;
import X.C18RL;
import X.C892103Tw;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.dux.avatar.DuxAvatar;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.base.redpacket.activity.RedPacketActivity;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class RedPacketDialogPanel extends AbstractC21379418er {
    public final C18RL LIZJ;
    public RelativeLayout LIZLLL;
    public RelativeLayout LJ;
    public LottieAnimationView LJFF;
    public DuxImageView LJI;
    public DuxTextView LJII;
    public RelativeLayout LJIIIIZZ;
    public RelativeLayout LJIIIZ;
    public RelativeLayout LJIIJ;
    public DuxImageView LJIIJJI;
    public DuxTextView LJIIL;
    public LinearLayout LJIILIIL;
    public DuxAvatar LJIILJJIL;
    public DuxTextView LJIILL;
    public DuxTextView LJIILLIIL;
    public DuxTextView LJIIZILJ;
    public DuxTextView LJIJ;
    public DuxImageView LJIJI;
    public C892103Tw LJIJJ;
    public final Lazy LJIJJLI;
    public final Lazy LJIL;
    public boolean LJJ;
    public boolean LJJI;

    @Override // X.AbstractC21379418er
    public final RedPacketActivity.PanelType LIZ() {
        return RedPacketActivity.PanelType.RED_PACKET_DIALOG;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RedPacketDialogPanel(FragmentActivity ctx, ViewGroup container, C18RL redPacketInterface) {
        super(container, ctx);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(redPacketInterface, "redPacketInterface");
        this.LIZJ = redPacketInterface;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(container);
        container.setVisibility(0);
        this.LJIJJLI = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(ctx, 125));
        this.LJIL = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(ctx, 154));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:121:0x031b  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x031e  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x0590  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x0607  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x062a  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x064a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(final X.C21380118ey r30, java.lang.Integer r31, final java.lang.String r32, final com.airbnb.lottie.LottieAnimationView r33, final com.bytedance.dux.image.DuxImageView r34, final kotlin.jvm.functions.Function1<? super kotlin.Pair<java.lang.Integer, java.lang.String>, kotlin.Unit> r35) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1636
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.base.redpacket.panel.RedPacketDialogPanel.LIZIZ(X.18ey, java.lang.Integer, java.lang.String, com.airbnb.lottie.LottieAnimationView, com.bytedance.dux.image.DuxImageView, kotlin.jvm.functions.Function1):void");
    }
}
