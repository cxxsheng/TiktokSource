package com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.cell;

import X.AbstractC576280McB;
import X.C1702080uHj;
import X.C576830Md4;
import X.InterfaceC576170Mc0;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.emoji.utils.EmojiViewHelper;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.ref.model.RefMsgHint;
import com.ss.android.ugc.aweme.im.sdk.utils.Constants;
import kotlin.jvm.internal.ALambdaS236S0300000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public class TextSireCellNewStyle extends AbstractC576280McB {
    public DmtTextView i;

    @Override // X.AbstractC576280McB
    public final boolean LIZJ() {
        return false;
    }

    @Override // X.AbstractC576280McB
    public final boolean LIZLLL() {
        return false;
    }

    @Override // X.AbstractC576280McB
    public void LJFF() throws Throwable {
        DmtTextView dmtTextView;
        super.LJFF();
        View view = this.d;
        if (view != null) {
            dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._3eh_res_0x7f0abf0d);
        } else {
            dmtTextView = null;
        }
        this.i = dmtTextView;
        if (dmtTextView != null) {
            dmtTextView.setMaxWidth(LJIJJ());
        }
    }

    public int LJIJJ() {
        SessionInfo sessionInfo;
        InterfaceC576170Mc0 interfaceC576170Mc0 = this.e;
        if (interfaceC576170Mc0 != null) {
            sessionInfo = interfaceC576170Mc0.getSessionInfo();
        } else {
            sessionInfo = null;
        }
        return C576830Md4.LJ(this.f, sessionInfo);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextSireCellNewStyle(ViewGroup parentView, int i) {
        super(parentView, i, R.layout.__res_0x7f0d1c6b);
        Intrinsics.checkNotNullParameter(parentView, "parentView");
    }

    @Override // X.AbstractC576280McB
    public final void LIZ(RefMsgHint refMsgHint, C1702080uHj c1702080uHj) {
        boolean z;
        Intrinsics.checkNotNullParameter(refMsgHint, "refMsgHint");
        this.g = refMsgHint;
        SireUtils$Text sireUtils$Text = SireUtils$Text.LIZ;
        InterfaceC576170Mc0 interfaceC576170Mc0 = this.e;
        Context context = this.f;
        if (interfaceC576170Mc0 != null && interfaceC576170Mc0.isWallpaperFinalSet()) {
            z = true;
        } else {
            z = false;
        }
        CharSequence charSequenceLIZ = sireUtils$Text.LIZ(interfaceC576170Mc0, refMsgHint, context, true, z, new ALambdaS236S0300000_13(this, refMsgHint, c1702080uHj, 17));
        DmtTextView dmtTextView = this.i;
        if (dmtTextView != null) {
            dmtTextView.setText(charSequenceLIZ);
        }
        if (charSequenceLIZ.length() <= Constants.LIZLLL) {
            EmojiViewHelper.LJII(this.i, " TextSireViewManager.updateHintRef", "chat_room_msg");
        }
        InterfaceC576170Mc0 interfaceC576170Mc02 = this.e;
        if (interfaceC576170Mc02 != null) {
            View view = this.d;
            if (view != null) {
                view.setBackground(C576830Md4.LIZJ(interfaceC576170Mc02, this.f));
            }
            if (interfaceC576170Mc02.isWallpaperFinalSet()) {
                DmtTextView dmtTextView2 = this.i;
                if (dmtTextView2 != null) {
                    dmtTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.f, R.color.white));
                    return;
                }
                return;
            }
            DmtTextView dmtTextView3 = this.i;
            if (dmtTextView3 == null) {
                return;
            }
            dmtTextView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.f, R.color.__res_0x7f060198));
        }
    }
}
