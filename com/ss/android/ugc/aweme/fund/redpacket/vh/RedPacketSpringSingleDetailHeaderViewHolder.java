package com.ss.android.ugc.aweme.fund.redpacket.vh;

import X.C0FXG;
import X.C0MRZ;
import X.C1474805jD;
import X.C1734090v7M;
import X.C1748690vUu;
import X.C1AY4;
import X.C2185271AXq;
import X.C23435090c;
import X.C568800MCl;
import X.InterfaceC1829040xaV;
import Y.AObjectS182S0100000_46;
import android.content.res.Resources;
import android.view.View;
import android.widget.TextView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.fund.redpacket.def.RedPacketType;
import com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketInfo;
import com.ss.android.ugc.aweme.fund.redpacket.utils.RedPacketUtils;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class RedPacketSpringSingleDetailHeaderViewHolder extends RedPacketSpringDetailHeaderViewHolder {
    public final String Q;
    public final Lazy R;
    public final Lazy S;
    public final Lazy T;
    public final Lazy U;

    @Override // com.ss.android.ugc.aweme.fund.redpacket.vh.RedPacketSpringDetailHeaderViewHolder
    public final void q2() throws Resources.NotFoundException {
        RedPacketInfo redPacketInfo;
        String strLIZJ;
        C2185271AXq c2185271AXq;
        super.q2();
        C0FXG.LIZLLL(F2(), w2(), new AObjectS182S0100000_46((Function1) new ALambdaS930S0100000_46(this, 447), 135));
        C1AY4 c1ay4 = this.y;
        if (c1ay4 != null && (redPacketInfo = c1ay4.LIZ) != null) {
            RedPacketUtils redPacketUtils = RedPacketUtils.LIZ;
            Long lValueOf = Long.valueOf(redPacketInfo.getAmount());
            redPacketUtils.getClass();
            String strLIZJ2 = RedPacketUtils.LIZJ(lValueOf);
            ALambdaS930S0100000_46 aLambdaS930S0100000_46 = new ALambdaS930S0100000_46(this, 448);
            C1AY4 c1ay42 = this.y;
            if (c1ay42 == null || (c2185271AXq = c1ay42.LIZIZ) == null || (strLIZJ = c2185271AXq.LIZJ()) == null) {
                strLIZJ = "";
            }
            if (C568800MCl.LJIIIIZZ(strLIZJ)) {
                if (redPacketInfo.isAllReceived()) {
                    ((TextView) this.U.getValue()).setText(C23435090c.LIZIZ(R.string.__res_0x7f1147b1, strLIZJ2));
                    ((View) this.R.getValue()).setVisibility(8);
                    C2().setVisibility(0);
                    return;
                } else {
                    if (redPacketInfo.isOverDue()) {
                        ((View) this.R.getValue()).setVisibility(8);
                        C2().setVisibility(8);
                        return;
                    }
                    if (redPacketInfo.getRedPacketType() == RedPacketType.SINGLE_F2F_PITAYA.getValue()) {
                        aLambdaS930S0100000_46.invoke(C23435090c.LIZ(R.string.__res_0x7f1147b0));
                    } else {
                        ((TextView) this.S.getValue()).setText(C23435090c.LIZIZ(R.string.__res_0x7f1147af, strLIZJ2));
                    }
                    ((View) this.R.getValue()).setVisibility(0);
                    C2().setVisibility(8);
                    return;
                }
            }
            ((View) this.R.getValue()).setVisibility(8);
            C2().setVisibility(8);
            return;
        }
        C0MRZ.LIZIZ(this.Q, "bindRedPacketInfo redPacketInfo null");
    }

    @Override // com.ss.android.ugc.aweme.fund.redpacket.vh.RedPacketSpringDetailHeaderViewHolder
    public final void I2(C1AY4 headerModel) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(headerModel, "headerModel");
        super.I2(headerModel);
        q2();
    }

    @Override // com.ss.android.ugc.aweme.fund.redpacket.vh.RedPacketSpringDetailHeaderViewHolder
    public final void k2(C1AY4 headerModel) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(headerModel, "headerModel");
        super.k2(headerModel);
        l2();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RedPacketSpringSingleDetailHeaderViewHolder(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.Q = "RedPacketSingleDetailHeaderViewHolder";
        this.R = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 673));
        this.S = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 674));
        this.T = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 671));
        this.U = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 672));
    }

    @Override // com.ss.android.ugc.aweme.fund.redpacket.vh.RedPacketSpringDetailHeaderViewHolder
    public final void r2(C2185271AXq userInfo) throws Resources.NotFoundException {
        String titlePrefix;
        String strLIZ;
        String strLIZ2;
        boolean z;
        RedPacketInfo redPacketInfo;
        Intrinsics.checkNotNullParameter(userInfo, "userInfo");
        super.r2(userInfo);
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
            strLIZ2 = C1734090v7M.LIZ(userInfo.LIZJ(), userInfo.LIZIZ(), G2().kl1());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fun.red.vh.red47", "biredpac2us", "java/lang/Exception", ProfileManager.VERSION);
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
        C1AY4 c1ay4 = this.y;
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
        s2(D2(), titlePrefix, strLIZ2, strLIZ, false);
        ((TextView) this.g.getValue()).setText(titlePrefix);
        ((TextView) this.h.getValue()).setText(strLIZ);
        C1474805jD.LIZ(v2(), strLIZ2);
    }

    @Override // X.AbstractC1829010xaS
    public final void j2(InterfaceC1829040xaV data, Integer num, List<Object> payloads) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        super.I2((C1AY4) data);
        q2();
    }
}
