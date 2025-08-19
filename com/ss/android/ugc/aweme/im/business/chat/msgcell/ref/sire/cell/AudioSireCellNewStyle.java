package com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.cell;

import O.O;
import X.C1702080uHj;
import X.C1743720vMt;
import X.C1750890vYS;
import X.C1865690yXc;
import X.C1865790yXm;
import X.C576830Md4;
import X.InterfaceC576170Mc0;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.ref.model.RefMsgHint;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.jvm.internal.ALambdaS486S0200000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class AudioSireCellNewStyle extends C1750890vYS {
    public DmtTextView x;

    @Override // X.AbstractC576280McB
    public final boolean LIZJ() {
        return false;
    }

    @Override // X.C1750890vYS
    public final void LJJIIJ() {
    }

    @Override // X.C1750890vYS, X.AbstractC576280McB
    public final void LJFF() throws Throwable {
        DmtTextView dmtTextView;
        super.LJFF();
        ViewGroup viewGroup = this.i;
        if (viewGroup != null) {
            dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._40h_res_0x7f0ac8d4);
        } else {
            dmtTextView = null;
        }
        this.x = dmtTextView;
    }

    @Override // X.C1750890vYS
    public final int LJJII() {
        InterfaceC576170Mc0 interfaceC576170Mc0 = this.e;
        if ((interfaceC576170Mc0 != null && interfaceC576170Mc0.isWallpaperFinalSet()) || C1865790yXm.LJIILJJIL()) {
            return R.drawable.im_audio_pause_icon_receive_black_opt;
        }
        return R.drawable.im_audio_pause_icon_opt;
    }

    @Override // X.C1750890vYS
    public final int LJJIII() {
        InterfaceC576170Mc0 interfaceC576170Mc0 = this.e;
        if ((interfaceC576170Mc0 != null && interfaceC576170Mc0.isWallpaperFinalSet()) || C1865790yXm.LJIILJJIL()) {
            return R.drawable.im_audio_play_icon_receive_black_opt;
        }
        return R.drawable.im_audio_play_icon_opt;
    }

    @Override // X.C1750890vYS
    public final void LJIJJ() {
        View view;
        InterfaceC576170Mc0 interfaceC576170Mc0 = this.e;
        if (interfaceC576170Mc0 != null && (view = this.d) != null) {
            view.setBackground(C576830Md4.LIZJ(interfaceC576170Mc0, this.f));
        }
        InterfaceC576170Mc0 interfaceC576170Mc02 = this.e;
        if (interfaceC576170Mc02 != null && interfaceC576170Mc02.isWallpaperFinalSet()) {
            DmtTextView dmtTextView = this.x;
            if (dmtTextView != null) {
                dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.f, R.color.white));
            }
            DmtTextView dmtTextView2 = this.f3729m;
            if (dmtTextView2 != null) {
                dmtTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.f, R.color.white));
                return;
            }
            return;
        }
        DmtTextView dmtTextView3 = this.x;
        if (dmtTextView3 != null) {
            dmtTextView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.f, R.color.__res_0x7f060198));
        }
        DmtTextView dmtTextView4 = this.f3729m;
        if (dmtTextView4 == null) {
            return;
        }
        dmtTextView4.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.f, R.color.TextPrimary));
    }

    @Override // X.C1750890vYS
    public final void LJJI(int i) {
        Context context = this.f;
        int iLIZ = C1743720vMt.LIZ(ZoomUtils.LJI(context, -26), context, false);
        DmtTextView dmtTextView = this.x;
        if (dmtTextView != null) {
            AhaUtil.Companion.getClass();
            dmtTextView.setMaxWidth(iLIZ - C1865690yXc.LIZ(56.0f));
        }
    }

    public final void LJJIIZ(DmtTextView dmtTextView) {
        Message currentMsg;
        InterfaceC576170Mc0 interfaceC576170Mc0;
        RefMsgHint refMsgHint;
        InterfaceC576170Mc0 interfaceC576170Mc02 = this.e;
        if (interfaceC576170Mc02 == null || (currentMsg = interfaceC576170Mc02.getCurrentMsg()) == null || (interfaceC576170Mc0 = this.e) == null || (refMsgHint = this.g) == null) {
            return;
        }
        if (dmtTextView != null) {
            dmtTextView.setVisibility(0);
        }
        new StringBuilder();
        String strLIZIZ = SireUtils$Text.LIZ.LIZIZ(currentMsg, refMsgHint, interfaceC576170Mc0, new ALambdaS486S0200000_13(this, dmtTextView, 71));
        if (dmtTextView != null) {
            dmtTextView.setText(O.C(strLIZIZ, Constants.COLON_SEPARATOR));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AudioSireCellNewStyle(ViewGroup parentView, int i) {
        super(parentView, i, R.layout.__res_0x7f0d1c6d);
        Intrinsics.checkNotNullParameter(parentView, "parentView");
    }

    @Override // X.C1750890vYS, X.AbstractC576280McB
    public final void LIZ(RefMsgHint refMsgHint, C1702080uHj c1702080uHj) {
        Intrinsics.checkNotNullParameter(refMsgHint, "refMsgHint");
        super.LIZ(refMsgHint, c1702080uHj);
        LJJIIZ(this.x);
    }
}
