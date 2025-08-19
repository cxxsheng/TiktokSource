package com.ss.android.ugc.aweme.fund.redpacket.vh;

import X.C0MRZ;
import X.C1474805jD;
import X.C1734090v7M;
import X.C1748690vUu;
import X.C1AY4;
import X.C2185271AXq;
import X.C23435090c;
import X.C568800MCl;
import X.InterfaceC1032500crl;
import android.content.res.Resources;
import android.view.View;
import android.widget.TextView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketInfo;
import com.ss.android.ugc.aweme.fund.redpacket.utils.RedPacketUtils;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class RedPacketSingleDetailHeaderViewHolder extends RedPacketDetailHeaderViewHolder {
    public final InterfaceC1032500crl C;
    public final String D;
    public final Lazy E;
    public final Lazy F;
    public final Lazy G;
    public final Lazy H;

    @Override // com.ss.android.ugc.aweme.fund.redpacket.vh.RedPacketDetailHeaderViewHolder
    public final void j2() throws Resources.NotFoundException {
        RedPacketInfo redPacketInfo;
        String strLIZJ;
        C2185271AXq c2185271AXq;
        super.j2();
        C1AY4 c1ay4 = this.u;
        if (c1ay4 != null && (redPacketInfo = c1ay4.LIZ) != null) {
            RedPacketUtils redPacketUtils = RedPacketUtils.LIZ;
            Long lValueOf = Long.valueOf(redPacketInfo.getAmount());
            redPacketUtils.getClass();
            String strLIZJ2 = RedPacketUtils.LIZJ(lValueOf);
            C1AY4 c1ay42 = this.u;
            if (c1ay42 == null || (c2185271AXq = c1ay42.LIZIZ) == null || (strLIZJ = c2185271AXq.LIZJ()) == null) {
                strLIZJ = "";
            }
            if (C568800MCl.LJIIIIZZ(strLIZJ)) {
                if (redPacketInfo.isAllReceived()) {
                    ((TextView) this.H.getValue()).setText(C23435090c.LIZIZ(R.string.__res_0x7f1147b1, strLIZJ2));
                    ((View) this.E.getValue()).setVisibility(8);
                    r2().setVisibility(0);
                    return;
                } else if (redPacketInfo.isOverDue()) {
                    ((View) this.E.getValue()).setVisibility(8);
                    r2().setVisibility(8);
                    return;
                } else {
                    ((TextView) this.F.getValue()).setText(C23435090c.LIZIZ(R.string.__res_0x7f1147af, strLIZJ2));
                    ((View) this.E.getValue()).setVisibility(0);
                    r2().setVisibility(8);
                    return;
                }
            }
            ((View) this.E.getValue()).setVisibility(8);
            r2().setVisibility(8);
            return;
        }
        C0MRZ.LIZIZ(this.D, "bindRedPacketInfo redPacketInfo null");
    }

    @Override // com.ss.android.ugc.aweme.fund.redpacket.vh.RedPacketDetailHeaderViewHolder
    public final void u2(C1AY4 headerModel) {
        Intrinsics.checkNotNullParameter(headerModel, "headerModel");
        super.u2(headerModel);
        j2();
    }

    @Override // com.ss.android.ugc.aweme.fund.redpacket.vh.RedPacketDetailHeaderViewHolder
    public final void k2(C2185271AXq userInfo) {
        String titlePrefix;
        String strLIZ;
        String strLIZ2;
        boolean z;
        RedPacketInfo redPacketInfo;
        Intrinsics.checkNotNullParameter(userInfo, "userInfo");
        super.k2(userInfo);
        String str = "";
        if (!C568800MCl.LJIIIIZZ(userInfo.LIZJ())) {
            titlePrefix = "";
        } else {
            titlePrefix = C23435090c.LIZ(R.string.__res_0x7f114816);
        }
        if (C568800MCl.LJIIIIZZ(userInfo.LIZJ())) {
            strLIZ = C23435090c.LIZ(R.string.__res_0x7f114815);
        } else {
            strLIZ = C23435090c.LIZ(R.string.__res_0x7f114817);
        }
        try {
            strLIZ2 = C1734090v7M.LIZ(userInfo.LIZJ(), userInfo.LIZIZ(), t2().kl1());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fun.red.vh.red33", "biredpac2us", "java/lang/Exception", ProfileManager.VERSION);
            strLIZ2 = C23435090c.LIZ(R.string.__res_0x7f1147d3);
        }
        if (strLIZ2.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            strLIZ2 = C23435090c.LIZ(R.string.__res_0x7f1147d3);
        }
        if (C568800MCl.LJIIIIZZ(userInfo.LIZJ())) {
            strLIZ2 = C23435090c.LIZ(R.string.__res_0x7f1147d3);
        }
        C1AY4 c1ay4 = this.u;
        if (c1ay4 != null && (redPacketInfo = c1ay4.LIZ) != null && C1748690vUu.LIZ(redPacketInfo.getTitleMid())) {
            titlePrefix = redPacketInfo.getTitlePrefix();
            if (titlePrefix == null) {
                titlePrefix = "";
            }
            strLIZ2 = redPacketInfo.getTitleMid();
            Intrinsics.checkNotNull(strLIZ2);
            String titleSuffix = redPacketInfo.getTitleSuffix();
            if (titleSuffix != null) {
                str = titleSuffix;
            }
            strLIZ = str;
        }
        l2((DmtTextView) this.g.getValue(), titlePrefix, strLIZ2, strLIZ, false);
        ((TextView) this.i.getValue()).setText(titlePrefix);
        ((TextView) this.j.getValue()).setText(strLIZ);
        C1474805jD.LIZ((View) this.f.getValue(), strLIZ2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RedPacketSingleDetailHeaderViewHolder(View itemView, String str, InterfaceC1032500crl listener) {
        super(itemView, str, listener);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.C = listener;
        this.D = "RedPacketSingleDetailHeaderViewHolder";
        this.E = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 619));
        this.F = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 620));
        this.G = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 617));
        this.H = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 618));
    }
}
