package com.ss.android.ugc.aweme.fund.redpacket.vh;

import X.C0FXG;
import X.C0MRZ;
import X.C1474805jD;
import X.C1734090v7M;
import X.C1748690vUu;
import X.C1AY4;
import X.C1AYX;
import X.C21594819Wl;
import X.C2185271AXq;
import X.C23435090c;
import X.C568800MCl;
import X.InterfaceC1829040xaV;
import Y.ACListenerS61S0100000_24;
import Y.AObjectS182S0100000_46;
import android.content.res.Resources;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.fund.redpacket.def.RedPacketType;
import com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketDetailResponse;
import com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketInfo;
import com.ss.android.ugc.aweme.fund.redpacket.utils.RedPacketUtils;
import com.ss.android.ugc.tools.utils.UIUtils;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS518S0200000_46;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes42.dex */
public final class RedPacketSpringGroupDetailHeaderViewHolder extends RedPacketSpringDetailHeaderViewHolder {
    public final String Q;
    public final Lazy R;
    public final Lazy S;
    public final Lazy T;
    public final Lazy U;
    public final Lazy V;
    public final Lazy W;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.fund.redpacket.vh.RedPacketSpringDetailHeaderViewHolder
    public final List<View> A2() {
        List<View> listA2 = super.A2();
        listA2.add(this.U.getValue());
        return listA2;
    }

    public final DuxTextView M2() {
        return (DuxTextView) this.T.getValue();
    }

    @Override // com.ss.android.ugc.aweme.fund.redpacket.vh.RedPacketSpringDetailHeaderViewHolder
    public final void l2() throws Resources.NotFoundException {
        super.l2();
        if (this.G) {
            View viewU2 = u2(R.id.h45);
            if (viewU2 != null) {
                viewU2.setVisibility(8);
                return;
            }
            return;
        }
        View viewU22 = u2(R.id.h45);
        if (viewU22 == null) {
            return;
        }
        viewU22.setVisibility(0);
    }

    @Override // com.ss.android.ugc.aweme.fund.redpacket.vh.RedPacketSpringDetailHeaderViewHolder
    public final void q2() throws Resources.NotFoundException {
        RedPacketInfo redPacketInfo;
        Integer numValueOf;
        String strReplace$default;
        String strReplace$default2;
        C2185271AXq c2185271AXq;
        String strLIZ;
        String strLIZIZ;
        C2185271AXq c2185271AXq2;
        RedPacketInfo redPacketInfoLJJZZI;
        super.q2();
        C1AY4 c1ay4 = this.y;
        String strLIZJ = null;
        if (c1ay4 != null && (redPacketInfo = c1ay4.LIZ) != null) {
            C1AYX c1ayx = RedPacketType.Companion;
            RedPacketDetailResponse value = G2().ql1().getValue();
            if (value != null && (redPacketInfoLJJZZI = value.LJJZZI()) != null) {
                numValueOf = Integer.valueOf(redPacketInfoLJJZZI.getRedPacketType());
            } else {
                numValueOf = null;
            }
            c1ayx.getClass();
            if (C1AYX.LIZ(numValueOf)) {
                C1AY4 c1ay42 = this.y;
                if (c1ay42 != null && (c2185271AXq2 = c1ay42.LIZIZ) != null) {
                    strLIZJ = c2185271AXq2.LIZJ();
                }
                if (C568800MCl.LJIIIIZZ(strLIZJ)) {
                    RedPacketUtils redPacketUtils = RedPacketUtils.LIZ;
                    Long lValueOf = Long.valueOf(redPacketInfo.getAmount());
                    redPacketUtils.getClass();
                    String strLIZJ2 = RedPacketUtils.LIZJ(lValueOf);
                    String strLIZJ3 = RedPacketUtils.LIZJ(Long.valueOf(redPacketInfo.getReceivedAmount()));
                    DuxTextView duxTextViewM2 = M2();
                    if (redPacketInfo.isAllReceived()) {
                        strLIZIZ = C23435090c.LIZIZ(R.string.__res_0x7f1147b1, strLIZJ2);
                    } else if (redPacketInfo.isOverDue()) {
                        strLIZIZ = StringsKt__StringsJVMKt.replace$default(StringsKt__StringsJVMKt.replace$default(StringsKt__StringsJVMKt.replace$default(StringsKt__StringsJVMKt.replace$default(C23435090c.LIZ(R.string.__res_0x7f11479c), "{1}", String.valueOf(redPacketInfo.getReceivedCount()), false, 4, (Object) null), "{2}", String.valueOf(redPacketInfo.getCount()), false, 4, (Object) null), "{3}", strLIZJ3, false, 4, (Object) null), "{4}", strLIZJ2, false, 4, (Object) null);
                    } else {
                        strLIZIZ = C23435090c.LIZIZ(R.string.__res_0x7f1147af, strLIZJ2);
                    }
                    duxTextViewM2.setText(strLIZIZ);
                } else {
                    DuxTextView duxTextViewM22 = M2();
                    if (redPacketInfo.isAllReceived()) {
                        strLIZ = C23435090c.LIZ(R.string.__res_0x7f114cbd);
                    } else if (redPacketInfo.isOverDue()) {
                        strLIZ = StringsKt__StringsJVMKt.replace$default(StringsKt__StringsJVMKt.replace$default(C23435090c.LIZ(R.string.__res_0x7f11479d), "{1}", String.valueOf(redPacketInfo.getReceivedCount()), false, 4, (Object) null), "{2}", String.valueOf(redPacketInfo.getCount()), false, 4, (Object) null);
                    } else {
                        strLIZ = C23435090c.LIZ(R.string.__res_0x7f1147b0);
                    }
                    duxTextViewM22.setText(strLIZ);
                }
                ((View) this.S.getValue()).setVisibility(0);
                M2().setVisibility(0);
            } else {
                RedPacketUtils redPacketUtils2 = RedPacketUtils.LIZ;
                Long lValueOf2 = Long.valueOf(redPacketInfo.getAmount());
                redPacketUtils2.getClass();
                String strLIZJ4 = RedPacketUtils.LIZJ(lValueOf2);
                String strLIZJ5 = RedPacketUtils.LIZJ(Long.valueOf(redPacketInfo.getReceivedAmount()));
                C1AY4 c1ay43 = this.y;
                if (c1ay43 != null && (c2185271AXq = c1ay43.LIZIZ) != null) {
                    strLIZJ = c2185271AXq.LIZJ();
                }
                if (C568800MCl.LJIIIIZZ(strLIZJ)) {
                    DuxTextView duxTextViewM23 = M2();
                    if (redPacketInfo.isAllReceived()) {
                        if (C1748690vUu.LIZ(redPacketInfo.getAllReceivedCostTime())) {
                            String strReplace$default3 = StringsKt__StringsJVMKt.replace$default(StringsKt__StringsJVMKt.replace$default(C23435090c.LIZ(R.string.__res_0x7f114794), "{1}", String.valueOf(redPacketInfo.getCount()), false, 4, (Object) null), "{2}", strLIZJ4, false, 4, (Object) null);
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(strReplace$default3);
                            sb.append((char) 65292);
                            sb.append(redPacketInfo.getAllReceivedCostTime());
                            strReplace$default2 = StringBuilderCache.release(sb);
                        } else {
                            strReplace$default2 = StringsKt__StringsJVMKt.replace$default(StringsKt__StringsJVMKt.replace$default(C23435090c.LIZ(R.string.__res_0x7f114795), "{1}", String.valueOf(redPacketInfo.getCount()), false, 4, (Object) null), "{2}", strLIZJ4, false, 4, (Object) null);
                        }
                    } else if (redPacketInfo.isOverDue()) {
                        strReplace$default2 = StringsKt__StringsJVMKt.replace$default(StringsKt__StringsJVMKt.replace$default(StringsKt__StringsJVMKt.replace$default(StringsKt__StringsJVMKt.replace$default(C23435090c.LIZ(R.string.__res_0x7f11479c), "{1}", String.valueOf(redPacketInfo.getReceivedCount()), false, 4, (Object) null), "{2}", String.valueOf(redPacketInfo.getCount()), false, 4, (Object) null), "{3}", strLIZJ5, false, 4, (Object) null), "{4}", strLIZJ4, false, 4, (Object) null);
                    } else {
                        strReplace$default2 = StringsKt__StringsJVMKt.replace$default(StringsKt__StringsJVMKt.replace$default(StringsKt__StringsJVMKt.replace$default(StringsKt__StringsJVMKt.replace$default(C23435090c.LIZ(R.string.__res_0x7f114799), "{1}", String.valueOf(redPacketInfo.getReceivedCount()), false, 4, (Object) null), "{2}", String.valueOf(redPacketInfo.getCount()), false, 4, (Object) null), "{3}", strLIZJ5, false, 4, (Object) null), "{4}", strLIZJ4, false, 4, (Object) null);
                    }
                    duxTextViewM23.setText(strReplace$default2);
                } else {
                    DuxTextView duxTextViewM24 = M2();
                    if (redPacketInfo.isAllReceived()) {
                        String strReplace$default4 = StringsKt__StringsJVMKt.replace$default(C23435090c.LIZ(R.string.__res_0x7f114798), "{1}", String.valueOf(redPacketInfo.getCount()), false, 4, (Object) null);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(strReplace$default4);
                        sb2.append((char) 65292);
                        sb2.append(redPacketInfo.getAllReceivedCostTime());
                        strReplace$default = StringBuilderCache.release(sb2);
                        String allReceivedCostTime = redPacketInfo.getAllReceivedCostTime();
                        if (allReceivedCostTime == null || allReceivedCostTime.length() == 0) {
                            strReplace$default = StringsKt__StringsJVMKt.replace$default(C23435090c.LIZ(R.string.__res_0x7f114797), "{1}", String.valueOf(redPacketInfo.getCount()), false, 4, (Object) null);
                        }
                    } else if (redPacketInfo.isOverDue()) {
                        strReplace$default = StringsKt__StringsJVMKt.replace$default(StringsKt__StringsJVMKt.replace$default(C23435090c.LIZ(R.string.__res_0x7f11479d), "{1}", String.valueOf(redPacketInfo.getReceivedCount()), false, 4, (Object) null), "{2}", String.valueOf(redPacketInfo.getCount()), false, 4, (Object) null);
                    } else {
                        strReplace$default = StringsKt__StringsJVMKt.replace$default(StringsKt__StringsJVMKt.replace$default(C23435090c.LIZ(R.string.__res_0x7f11479b), "{1}", String.valueOf(redPacketInfo.getReceivedCount()), false, 4, (Object) null), "{2}", String.valueOf(redPacketInfo.getCount()), false, 4, (Object) null);
                    }
                    duxTextViewM24.setText(strReplace$default);
                }
                ((View) this.S.getValue()).setVisibility(0);
                M2().setVisibility(0);
            }
            C0FXG.LIZLLL(F2(), w2(), new AObjectS182S0100000_46((Function1) new ALambdaS930S0100000_46(this, 446), 134));
            return;
        }
        C0MRZ.LIZIZ(this.Q, "bindRedPacketInfo redPacketInfo null");
    }

    @Override // com.ss.android.ugc.aweme.fund.redpacket.vh.RedPacketSpringDetailHeaderViewHolder
    public final void I2(C1AY4 headerModel) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(headerModel, "headerModel");
        super.I2(headerModel);
        q2();
        N2(headerModel);
    }

    @Override // com.ss.android.ugc.aweme.fund.redpacket.vh.RedPacketSpringDetailHeaderViewHolder
    public final void k2(C1AY4 headerModel) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(headerModel, "headerModel");
        super.k2(headerModel);
        N2(headerModel);
        l2();
    }

    public final void N2(C1AY4 c1ay4) {
        if (Intrinsics.areEqual(c1ay4.LIZLLL, Boolean.TRUE)) {
            C2().setVisibility(8);
            ((View) this.S.getValue()).setVisibility(8);
        } else {
            C2().setVisibility(0);
            ((View) this.S.getValue()).setVisibility(0);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RedPacketSpringGroupDetailHeaderViewHolder(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.Q = "RedPacketSpringGroupDetailHeaderViewHolder";
        this.R = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 670));
        this.S = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 666));
        this.T = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 669));
        this.U = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 667));
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 668));
        this.V = lazy;
        this.W = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 665));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((View) lazy.getValue(), new ACListenerS61S0100000_24(this, 89));
    }

    @Override // com.ss.android.ugc.aweme.fund.redpacket.vh.RedPacketSpringDetailHeaderViewHolder
    public final void r2(C2185271AXq userInfo) throws Resources.NotFoundException {
        String strLIZ;
        boolean z;
        RedPacketInfo redPacketInfo;
        String titlePrefix;
        Integer numValueOf;
        boolean z2;
        String str;
        String strLIZJ;
        String titlePrefix2;
        String titleMid;
        boolean z3;
        RedPacketInfo redPacketInfo2;
        String titleSuffix;
        RedPacketInfo redPacketInfo3;
        RedPacketInfo redPacketInfo4;
        String strLIZIZ;
        C2185271AXq c2185271AXq;
        RedPacketInfo redPacketInfo5;
        String[] recvUserIds;
        RedPacketInfo redPacketInfo6;
        int i;
        Intrinsics.checkNotNullParameter(userInfo, "userInfo");
        super.r2(userInfo);
        try {
            strLIZ = C1734090v7M.LIZ(userInfo.LIZJ(), userInfo.LIZIZ(), G2().kl1());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fun.red.vh.red43", "biredpac2us", "java/lang/Exception", ProfileManager.VERSION);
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
        C1AY4 c1ay4 = this.y;
        if (c1ay4 != null) {
            redPacketInfo = c1ay4.LIZ;
        } else {
            redPacketInfo = null;
        }
        String strLIZ2 = C23435090c.LIZ(R.string.__res_0x7f1147d9);
        String str2 = "";
        if (redPacketInfo == null || !C1748690vUu.LIZ(redPacketInfo.getTitleMid())) {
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
        if (redPacketInfo != null) {
            ImageView imageView = (ImageView) this.R.getValue();
            C1AYX c1ayx = RedPacketType.Companion;
            int redPacketType = redPacketInfo.getRedPacketType();
            c1ayx.getClass();
            if (C1AYX.LIZLLL(redPacketType) && !C1AYX.LJII(Integer.valueOf(redPacketInfo.getRedPacketType()))) {
                i = 0;
            } else {
                i = 8;
            }
            imageView.setVisibility(i);
        }
        C1AYX c1ayx2 = RedPacketType.Companion;
        C1AY4 c1ay42 = this.y;
        if (c1ay42 != null && (redPacketInfo6 = c1ay42.LIZ) != null) {
            numValueOf = Integer.valueOf(redPacketInfo6.getRedPacketType());
        } else {
            numValueOf = null;
        }
        c1ayx2.getClass();
        if (C1AYX.LIZ(numValueOf)) {
            C1AY4 c1ay43 = this.y;
            if (c1ay43 != null && (redPacketInfo5 = c1ay43.LIZ) != null && (recvUserIds = redPacketInfo5.getRecvUserIds()) != null) {
                str = (String) ArraysKt___ArraysKt.firstOrNull(recvUserIds);
            } else {
                str = null;
            }
            C1AY4 c1ay44 = this.y;
            if (c1ay44 != null && (c2185271AXq = c1ay44.LIZIZ) != null) {
                strLIZJ = c2185271AXq.LIZJ();
            } else {
                strLIZJ = null;
            }
            if (str != null && (!StringsKt__StringsKt.isBlank(str)) && (!StringsKt__StringsKt.isBlank(G2().kl1())) && strLIZJ != null && (!StringsKt__StringsKt.isBlank(strLIZJ))) {
                int screenWidth = UIUtils.getScreenWidth(w2()) - UnitUtils.dp2px(48.0d);
                ((View) this.g.getValue()).setVisibility(8);
                ((View) this.h.getValue()).setVisibility(8);
                ((ImageView) this.R.getValue()).setVisibility(8);
                D2().setSingleLine(false);
                D2().setMaxLines(2);
                D2().setMaxWidth(screenWidth);
                D2().setGravity(17);
                String str3 = "的红包";
                if (!C568800MCl.LJIIIIZZ(strLIZJ) && !C568800MCl.LJIIIIZZ(str)) {
                    String strLIZIZ2 = C1734090v7M.LIZIZ(strLIZJ, null, G2().kl1());
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("发给");
                    sb.append(C1734090v7M.LIZIZ(str, null, G2().kl1()));
                    sb.append("的红包");
                    String strRelease = StringBuilderCache.release(sb);
                    TextPaint paint = D2().getPaint();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(strLIZIZ2);
                    sb2.append(strRelease);
                    int i2 = screenWidth * 2;
                    if (paint.measureText(StringBuilderCache.release(sb2)) > i2) {
                        TextPaint paint2 = D2().getPaint();
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("...");
                        sb3.append(strRelease);
                        int iMeasureText = i2 - ((int) (paint2.measureText(StringBuilderCache.release(sb3)) + 0.5f));
                        if (iMeasureText <= 0) {
                            DuxTextView duxTextViewD2 = D2();
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append(strLIZIZ2);
                            sb4.append(strRelease);
                            duxTextViewD2.setText(StringBuilderCache.release(sb4));
                        } else {
                            DuxTextView duxTextViewD22 = D2();
                            StringBuilder sb5 = StringBuilderCache.get();
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(strLIZIZ2);
                            TextPaint paint3 = D2().getPaint();
                            Intrinsics.checkNotNullExpressionValue(paint3, "getPaint(...)");
                            sb5.append((Object) C21594819Wl.LIZIZ(spannableStringBuilder, paint3, iMeasureText, 1, 0, 0));
                            sb5.append(strRelease);
                            duxTextViewD22.setText(StringBuilderCache.release(sb5));
                        }
                    } else {
                        DuxTextView duxTextViewD23 = D2();
                        StringBuilder sb6 = StringBuilderCache.get();
                        sb6.append(strLIZIZ2);
                        sb6.append(strRelease);
                        duxTextViewD23.setText(StringBuilderCache.release(sb6));
                    }
                } else {
                    if (C568800MCl.LJIIIIZZ(strLIZJ)) {
                        StringBuilder sb7 = StringBuilderCache.get();
                        sb7.append("我发给");
                        sb7.append(C1734090v7M.LIZIZ(str, null, G2().kl1()));
                        strLIZIZ = StringBuilderCache.release(sb7);
                    } else {
                        strLIZIZ = C1734090v7M.LIZIZ(strLIZJ, null, G2().kl1());
                    }
                    if (!C568800MCl.LJIIIIZZ(strLIZJ)) {
                        str3 = "发出的红包";
                    }
                    float fMeasureText = D2().getPaint().measureText(str3);
                    DuxTextView duxTextViewD24 = D2();
                    StringBuilder sb8 = StringBuilderCache.get();
                    sb8.append(strLIZIZ);
                    sb8.append(str3);
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(StringBuilderCache.release(sb8));
                    TextPaint paint4 = D2().getPaint();
                    Intrinsics.checkNotNullExpressionValue(paint4, "getPaint(...)");
                    duxTextViewD24.setText(C21594819Wl.LIZIZ(spannableStringBuilder2, paint4, screenWidth, 2, str3.length(), (int) fMeasureText).toString());
                }
            } else {
                C1AY4 c1ay45 = this.y;
                if (c1ay45 == null || (redPacketInfo4 = c1ay45.LIZ) == null || (titlePrefix2 = redPacketInfo4.getTitlePrefix()) == null) {
                    titlePrefix2 = "";
                }
                C1AY4 c1ay46 = this.y;
                if (c1ay46 == null || (redPacketInfo3 = c1ay46.LIZ) == null || (titleMid = redPacketInfo3.getTitleMid()) == null) {
                    titleMid = "";
                }
                C1AY4 c1ay47 = this.y;
                if (c1ay47 != null && (redPacketInfo2 = c1ay47.LIZ) != null && (titleSuffix = redPacketInfo2.getTitleSuffix()) != null) {
                    str2 = titleSuffix;
                }
                DuxTextView duxTextViewD25 = D2();
                if (((View) this.R.getValue()).getVisibility() == 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                s2(duxTextViewD25, titlePrefix2, titleMid, str2, z3);
                ((TextView) this.g.getValue()).setText(titlePrefix2);
                ((TextView) this.h.getValue()).setText(str2);
            }
        } else {
            DuxTextView duxTextViewD26 = D2();
            if (((View) this.R.getValue()).getVisibility() == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            s2(duxTextViewD26, titlePrefix, strLIZ, strLIZ2, z2);
            ((TextView) this.g.getValue()).setText(titlePrefix);
            ((TextView) this.h.getValue()).setText(strLIZ2);
        }
        C1474805jD.LIZ(v2(), strLIZ);
        ALambdaS518S0200000_46 aLambdaS518S0200000_46 = new ALambdaS518S0200000_46(this, redPacketInfo, 102);
        if (redPacketInfo != null && redPacketInfo.getCurUserReceivedAmount() <= 0 && redPacketInfo != null) {
            if (redPacketInfo.isAllReceived()) {
                aLambdaS518S0200000_46.invoke(C23435090c.LIZ(R.string.__res_0x7f1147b4));
            } else {
                if (redPacketInfo.isAllReceived() || !redPacketInfo.isOverDue()) {
                    return;
                }
                aLambdaS518S0200000_46.invoke(C23435090c.LIZ(R.string.__res_0x7f1147b5));
            }
        }
    }

    @Override // X.AbstractC1829010xaS
    public final void j2(InterfaceC1829040xaV data, Integer num, List<Object> payloads) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        C1AY4 c1ay4 = (C1AY4) data;
        super.I2(c1ay4);
        q2();
        N2(c1ay4);
    }
}
