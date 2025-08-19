package com.ss.android.ugc.aweme.fund.redpacket.vh;

import X.C0MRZ;
import X.C1474805jD;
import X.C1734090v7M;
import X.C1748690vUu;
import X.C1AY4;
import X.C1AYX;
import X.C2185271AXq;
import X.C23435090c;
import X.C568800MCl;
import X.InterfaceC1032500crl;
import Y.ACListenerS61S0100000_24;
import android.content.res.Resources;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.fund.redpacket.def.RedPacketType;
import com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketInfo;
import com.ss.android.ugc.aweme.fund.redpacket.utils.RedPacketUtils;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes42.dex */
public final class RedPacketGroupDetailHeaderViewHolder extends RedPacketDetailHeaderViewHolder {
    public final InterfaceC1032500crl C;
    public final String D;
    public final Lazy E;
    public final Lazy F;
    public final Lazy G;
    public final Lazy H;
    public final Lazy I;

    /* renamed from: J, reason: collision with root package name */
    public final Lazy f10298J;

    public final LinearLayout v2() {
        return (LinearLayout) this.G.getValue();
    }

    @Override // com.ss.android.ugc.aweme.fund.redpacket.vh.RedPacketDetailHeaderViewHolder
    public final void j2() throws Resources.NotFoundException {
        RedPacketInfo redPacketInfo;
        int i;
        String strReplace$default;
        String strReplace$default2;
        C2185271AXq c2185271AXq;
        super.j2();
        C1AY4 c1ay4 = this.u;
        String strLIZJ = null;
        if (c1ay4 != null && (redPacketInfo = c1ay4.LIZ) != null) {
            ImageView imageView = (ImageView) this.E.getValue();
            C1AYX c1ayx = RedPacketType.Companion;
            int redPacketType = redPacketInfo.getRedPacketType();
            c1ayx.getClass();
            int i2 = 0;
            if (C1AYX.LIZLLL(redPacketType)) {
                i = 0;
            } else {
                i = 8;
            }
            imageView.setVisibility(i);
            RedPacketUtils redPacketUtils = RedPacketUtils.LIZ;
            Long lValueOf = Long.valueOf(redPacketInfo.getAmount());
            redPacketUtils.getClass();
            String strLIZJ2 = RedPacketUtils.LIZJ(lValueOf);
            String strLIZJ3 = RedPacketUtils.LIZJ(Long.valueOf(redPacketInfo.getReceivedAmount()));
            C1AY4 c1ay42 = this.u;
            if (c1ay42 != null && (c2185271AXq = c1ay42.LIZIZ) != null) {
                strLIZJ = c2185271AXq.LIZJ();
            }
            if (C568800MCl.LJIIIIZZ(strLIZJ)) {
                TextView textView = (TextView) this.f10298J.getValue();
                if (redPacketInfo.isAllReceived()) {
                    if (C1748690vUu.LIZ(redPacketInfo.getAllReceivedCostTime())) {
                        String strReplace$default3 = StringsKt__StringsJVMKt.replace$default(StringsKt__StringsJVMKt.replace$default(C23435090c.LIZ(R.string.__res_0x7f114794), "{1}", String.valueOf(redPacketInfo.getCount()), false, 4, (Object) null), "{2}", strLIZJ2, false, 4, (Object) null);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(strReplace$default3);
                        sb.append((char) 65292);
                        sb.append(redPacketInfo.getAllReceivedCostTime());
                        strReplace$default2 = StringBuilderCache.release(sb);
                    } else {
                        strReplace$default2 = StringsKt__StringsJVMKt.replace$default(StringsKt__StringsJVMKt.replace$default(C23435090c.LIZ(R.string.__res_0x7f114795), "{1}", String.valueOf(redPacketInfo.getCount()), false, 4, (Object) null), "{2}", strLIZJ2, false, 4, (Object) null);
                    }
                } else if (redPacketInfo.isOverDue()) {
                    ((ImageView) this.I.getValue()).setVisibility(8);
                    i2 = 0;
                    strReplace$default2 = StringsKt__StringsJVMKt.replace$default(StringsKt__StringsJVMKt.replace$default(StringsKt__StringsJVMKt.replace$default(StringsKt__StringsJVMKt.replace$default(C23435090c.LIZ(R.string.__res_0x7f11479c), "{1}", String.valueOf(redPacketInfo.getReceivedCount()), false, 4, (Object) null), "{2}", String.valueOf(redPacketInfo.getCount()), false, 4, (Object) null), "{3}", strLIZJ3, false, 4, (Object) null), "{4}", strLIZJ2, false, 4, (Object) null);
                } else {
                    i2 = 0;
                    strReplace$default2 = StringsKt__StringsJVMKt.replace$default(StringsKt__StringsJVMKt.replace$default(StringsKt__StringsJVMKt.replace$default(StringsKt__StringsJVMKt.replace$default(C23435090c.LIZ(R.string.__res_0x7f114799), "{1}", String.valueOf(redPacketInfo.getReceivedCount()), false, 4, (Object) null), "{2}", String.valueOf(redPacketInfo.getCount()), false, 4, (Object) null), "{3}", strLIZJ3, false, 4, (Object) null), "{4}", strLIZJ2, false, 4, (Object) null);
                }
                textView.setText(strReplace$default2);
                v2().setVisibility(8);
            } else {
                TextView textView2 = (TextView) this.f10298J.getValue();
                if (redPacketInfo.isAllReceived()) {
                    String strReplace$default4 = StringsKt__StringsJVMKt.replace$default(C23435090c.LIZ(R.string.__res_0x7f114798), "{1}", String.valueOf(redPacketInfo.getCount()), false, 4, (Object) null);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(strReplace$default4);
                    sb2.append((char) 65292);
                    sb2.append(redPacketInfo.getAllReceivedCostTime());
                    strReplace$default = StringBuilderCache.release(sb2);
                    v2().setVisibility(0);
                    ((ImageView) this.I.getValue()).setVisibility(0);
                    String allReceivedCostTime = redPacketInfo.getAllReceivedCostTime();
                    if (allReceivedCostTime == null || allReceivedCostTime.length() == 0) {
                        strReplace$default = StringsKt__StringsJVMKt.replace$default(C23435090c.LIZ(R.string.__res_0x7f114796), "{1}", String.valueOf(redPacketInfo.getCount()), false, 4, (Object) null);
                    }
                } else if (redPacketInfo.isOverDue()) {
                    v2().setVisibility(8);
                    strReplace$default = StringsKt__StringsJVMKt.replace$default(StringsKt__StringsJVMKt.replace$default(C23435090c.LIZ(R.string.__res_0x7f11479d), "{1}", String.valueOf(redPacketInfo.getReceivedCount()), false, 4, (Object) null), "{2}", String.valueOf(redPacketInfo.getCount()), false, 4, (Object) null);
                } else {
                    v2().setVisibility(0);
                    ((ImageView) this.I.getValue()).setVisibility(0);
                    strReplace$default = StringsKt__StringsJVMKt.replace$default(StringsKt__StringsJVMKt.replace$default(C23435090c.LIZ(R.string.__res_0x7f11479a), "{1}", String.valueOf(redPacketInfo.getReceivedCount()), false, 4, (Object) null), "{2}", String.valueOf(redPacketInfo.getCount()), false, 4, (Object) null);
                }
                textView2.setText(strReplace$default);
                ((TextView) this.H.getValue()).setText(C23435090c.LIZ(R.string.__res_0x7f114793));
            }
            if (t2().e.LIZ.length() == 0) {
                v2().setVisibility(8);
            }
            ((View) this.F.getValue()).setVisibility(i2);
            ((View) this.f10298J.getValue()).setVisibility(i2);
            return;
        }
        C0MRZ.LIZIZ(this.D, "bindRedPacketInfo redPacketInfo null");
    }

    @Override // com.ss.android.ugc.aweme.fund.redpacket.vh.RedPacketDetailHeaderViewHolder
    public final void h2(C1AY4 headerModel) {
        Intrinsics.checkNotNullParameter(headerModel, "headerModel");
        super.h2(headerModel);
        if (Intrinsics.areEqual(headerModel.LIZLLL, Boolean.TRUE)) {
            r2().setVisibility(8);
            ((View) this.F.getValue()).setVisibility(8);
        } else {
            r2().setVisibility(0);
            ((View) this.F.getValue()).setVisibility(0);
        }
    }

    @Override // com.ss.android.ugc.aweme.fund.redpacket.vh.RedPacketDetailHeaderViewHolder
    public final void u2(C1AY4 headerModel) {
        Intrinsics.checkNotNullParameter(headerModel, "headerModel");
        super.u2(headerModel);
        j2();
        if (Intrinsics.areEqual(headerModel.LIZLLL, Boolean.TRUE)) {
            r2().setVisibility(8);
            ((View) this.F.getValue()).setVisibility(8);
        } else {
            r2().setVisibility(0);
            ((View) this.F.getValue()).setVisibility(0);
        }
    }

    @Override // com.ss.android.ugc.aweme.fund.redpacket.vh.RedPacketDetailHeaderViewHolder
    public final void k2(C2185271AXq userInfo) {
        String strLIZ;
        boolean z;
        String titlePrefix;
        RedPacketInfo redPacketInfo;
        Intrinsics.checkNotNullParameter(userInfo, "userInfo");
        super.k2(userInfo);
        try {
            strLIZ = C1734090v7M.LIZ(userInfo.LIZJ(), userInfo.LIZIZ(), t2().kl1());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fun.red.vh.red41", "biredpac2us", "java/lang/Exception", ProfileManager.VERSION);
            strLIZ = C23435090c.LIZ(R.string.__res_0x7f1147d7);
        }
        if (strLIZ.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            strLIZ = C23435090c.LIZ(R.string.__res_0x7f1147d7);
        }
        String strLIZ2 = C23435090c.LIZ(R.string.__res_0x7f1147d9);
        C1AY4 c1ay4 = this.u;
        if (c1ay4 == null || (redPacketInfo = c1ay4.LIZ) == null || !C1748690vUu.LIZ(redPacketInfo.getTitleMid())) {
            titlePrefix = "";
        } else {
            titlePrefix = redPacketInfo.getTitlePrefix();
            if (titlePrefix == null) {
                titlePrefix = "";
            }
            strLIZ = redPacketInfo.getTitleMid();
            Intrinsics.checkNotNull(strLIZ);
            strLIZ2 = redPacketInfo.getTitleSuffix();
            if (strLIZ2 == null) {
                strLIZ2 = "";
            }
        }
        l2((DmtTextView) this.g.getValue(), titlePrefix, strLIZ, strLIZ2, true);
        ((TextView) this.i.getValue()).setText(titlePrefix);
        ((TextView) this.j.getValue()).setText(strLIZ2);
        C1474805jD.LIZ((View) this.f.getValue(), strLIZ);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RedPacketGroupDetailHeaderViewHolder(View itemView, String str, InterfaceC1032500crl listener) {
        super(itemView, str, listener);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.C = listener;
        this.D = "RedPacketGroupDetailHeaderViewHolder";
        this.E = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 616));
        this.F = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 611));
        this.G = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 615));
        this.H = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 614));
        this.I = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 613));
        this.f10298J = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 612));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(v2(), new ACListenerS61S0100000_24(this, 87));
    }
}
