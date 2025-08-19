package com.ss.android.ugc.aweme.fund.redpacket.panel;

import X.AbstractC2184481AUp;
import X.C0MRZ;
import X.C1734090v7M;
import X.C1882520yyl;
import X.C1AYC;
import X.C1AYN;
import X.C1AYX;
import X.C2184541AUv;
import X.C2184571AUy;
import X.C2185271AXq;
import X.C2185381AYb;
import X.C2185431AYg;
import X.C2185541AYr;
import X.C23435090c;
import X.C568800MCl;
import Y.ACListenerS18S0200000_4;
import Y.ACListenerS42S0100000_4;
import Y.ACListenerS82S0100000_46;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.lifecycle.LiveData;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.fund.redpacket.RedPacketReceiveActivity;
import com.ss.android.ugc.aweme.fund.redpacket.def.RedPacketType;
import com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketCoverManageRequest;
import com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketDetailResponse;
import com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketInfo;
import com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketInfoResponse;
import com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketOpenMode;
import com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketReceiveConditionCheckInfo;
import com.ss.android.ugc.aweme.fund.redpacket.utils.RedPacketUtils;
import com.ss.android.ugc.aweme.fund.redpacket.utils.VideoPlayHelper;
import com.ss.android.ugc.aweme.fund.redpacket.viewmodel.RedPacketCoverManageViewModel;
import com.ss.android.ugc.aweme.fund.redpacket.viewmodel.RedPacketOverDueViewModel;
import com.ss.android.ugc.aweme.fund.redpacket.widget.RedPacketCoverImageView;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseRedPacketContent;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.videofileplay.widget.KeepSurfaceTextureView;
import com.ss.android.ugc.aweme.setting.CameraPositionConfigMaxFrameSize;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.ALambdaS170S1100000_46;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.ALambdaS911S0100000_27;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes42.dex */
public class RedPacketOverDuePanel extends AbstractC2184481AUp {
    public final C1AYC c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;
    public final Lazy j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f10283m;
    public final Lazy n;
    public final Lazy o;
    public VideoPlayHelper p;
    public DuxImageView q;
    public final Lazy r;
    public final RedPacketReceiveActivity.PanelType s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f10284t;
    public final Lazy u;
    public final Lazy v;
    public boolean w;

    @Override // X.AbstractC2184481AUp
    public RedPacketReceiveActivity.PanelType LJIIJJI() {
        return this.s;
    }

    @Override // X.AbstractC2184481AUp
    public final void LJIIIIZZ() {
        super.LJIIIIZZ();
        VideoPlayHelper videoPlayHelper = this.p;
        if (videoPlayHelper != null) {
            videoPlayHelper.LJFF();
        }
    }

    @Override // X.AbstractC2184481AUp
    public final View LJIIIZ() {
        return (View) this.u.getValue();
    }

    @Override // X.AbstractC2184481AUp
    public final View LJIIJ() {
        return (View) this.f10284t.getValue();
    }

    @Override // X.AbstractC2184481AUp
    public final boolean LJIILLIIL() {
        LJJIIJ("chat_redpacket_window_close");
        VideoPlayHelper videoPlayHelper = this.p;
        if (videoPlayHelper != null) {
            videoPlayHelper.LJFF();
            return false;
        }
        return false;
    }

    public final DuxTextView LJIJJLI() {
        return (DuxTextView) this.f.getValue();
    }

    public final View LJIL() {
        return (View) this.k.getValue();
    }

    public final DuxTextView LJJ() {
        return (DuxTextView) this.i.getValue();
    }

    public final RedPacketOverDueViewModel LJJI() {
        return (RedPacketOverDueViewModel) this.v.getValue();
    }

    @Override // X.AbstractC2184481AUp
    public final void LJIILL() {
        if (this.w) {
            this.w = false;
            VideoPlayHelper videoPlayHelper = this.p;
            if (videoPlayHelper != null) {
                videoPlayHelper.LJI(false);
            }
            VideoPlayHelper videoPlayHelper2 = this.p;
            if (videoPlayHelper2 != null) {
                videoPlayHelper2.LJ();
            }
            DuxImageView duxImageView = this.q;
            if (duxImageView != null) {
                duxImageView.setImageResource(R.drawable.im_red_packet_open_btn_not_mute);
            }
        }
    }

    @Override // X.AbstractC2184481AUp
    public final void LJIILJJIL() {
        VideoPlayHelper videoPlayHelper = this.p;
        if (videoPlayHelper != null && !videoPlayHelper.LIZJ()) {
            this.w = true;
            VideoPlayHelper videoPlayHelper2 = this.p;
            if (videoPlayHelper2 != null) {
                videoPlayHelper2.LJI(true);
            }
            VideoPlayHelper videoPlayHelper3 = this.p;
            if (videoPlayHelper3 != null) {
                videoPlayHelper3.LIZLLL();
            }
            DuxImageView duxImageView = this.q;
            if (duxImageView != null) {
                duxImageView.setImageResource(R.drawable.im_red_packet_open_btn_mute);
            }
        }
    }

    public final void LJJIFFI() {
        DuxImageView duxImageView;
        RedPacketInfo redPacketInfoLJJLIIIJLLLLLLLZ;
        String coverUrl;
        boolean z;
        String coverId;
        String coverId2;
        String coverId3;
        BaseRedPacketContent baseRedPacketContentMl1;
        RedPacketInfo redPacketInfoLJJLIIIJLLLLLLLZ2;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.a), R.layout.__res_0x7f0d1b2b, this.b, true);
        ViewGroup viewGroup = this.b;
        String coverId4 = null;
        if (viewGroup != null) {
            duxImageView = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.moi);
        } else {
            duxImageView = null;
        }
        this.q = duxImageView;
        RedPacketInfoResponse value = LJJI().rl1().getValue();
        if (value != null) {
            redPacketInfoLJJLIIIJLLLLLLLZ = value.LJJLIIIJLLLLLLLZ();
        } else {
            redPacketInfoLJJLIIIJLLLLLLLZ = null;
        }
        LJIJJLI().setShadowLayer(16.0f, 0.0f, 2.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.a.getResources(), R.color.__res_0x7f0610d1));
        LJJ().setShadowLayer(4.0f, 0.0f, 1.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.a.getResources(), R.color.__res_0x7f06109a));
        ((TextView) this.j.getValue()).setShadowLayer(4.0f, 0.0f, 1.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.a.getResources(), R.color.__res_0x7f06109a));
        RedPacketInfoResponse value2 = LJJI().rl1().getValue();
        if (value2 != null && (redPacketInfoLJJLIIIJLLLLLLLZ2 = value2.LJJLIIIJLLLLLLLZ()) != null) {
            coverUrl = redPacketInfoLJJLIIIJLLLLLLLZ2.getCoverUrl();
        } else {
            coverUrl = null;
        }
        if (coverUrl != null && coverUrl.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        String str = "";
        if (z && ((baseRedPacketContentMl1 = LJJI().ml1()) == null || (coverUrl = baseRedPacketContentMl1.getCoverUrl()) == null)) {
            coverUrl = "";
        }
        if (redPacketInfoLJJLIIIJLLLLLLLZ == null || (coverId = redPacketInfoLJJLIIIJLLLLLLLZ.getCoverId()) == null || coverId.length() == 0) {
            BaseRedPacketContent baseRedPacketContentMl12 = LJJI().ml1();
            if (baseRedPacketContentMl12 != null && (coverId2 = baseRedPacketContentMl12.getCoverId()) != null) {
                str = coverId2;
            }
            coverId = str;
        }
        if (StringsKt__StringsKt.isBlank(coverUrl)) {
            ((ImageView) this.d.getValue()).setVisibility(0);
            if (redPacketInfoLJJLIIIJLLLLLLLZ != null && (coverId3 = redPacketInfoLJJLIIIJLLLLLLLZ.getCoverId()) != null && (!StringsKt__StringsKt.isBlank(coverId3))) {
                coverId4 = coverId3;
            } else {
                BaseRedPacketContent baseRedPacketContentMl13 = LJJI().ml1();
                if (baseRedPacketContentMl13 != null) {
                    coverId4 = baseRedPacketContentMl13.getCoverId();
                }
            }
            RedPacketUtils redPacketUtils = RedPacketUtils.LIZ;
            View view = (View) this.d.getValue();
            float fApplyDimension = TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
            redPacketUtils.getClass();
            RedPacketUtils.LIZLLL(fApplyDimension, view);
            C2185541AYr.LIZ.LJFF(this.a, coverId4, new ALambdaS930S0100000_46(this, 435));
            return;
        }
        C2185541AYr.LIZ.LIZLLL(this.a, (RedPacketCoverImageView) this.d.getValue(), coverUrl);
        String strLIZ = C2185431AYg.LIZ().LIZ(coverId);
        if (!StringExtKt.isNotNullOrEmpty(strLIZ)) {
            return;
        }
        LJJII(strLIZ);
    }

    public void LJJIII() {
        int i;
        String strLIZJ;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LJIL(), new ACListenerS82S0100000_46(this, 28));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LJIIIZ(), new ACListenerS42S0100000_4(this, 300));
        DuxImageView duxImageView = this.q;
        if (duxImageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxImageView, new ACListenerS18S0200000_4(duxImageView, this, 173));
        }
        RedPacketUtils redPacketUtils = RedPacketUtils.LIZ;
        ALambdaS877S0100000_46 aLambdaS877S0100000_46 = new ALambdaS877S0100000_46(this, 542);
        redPacketUtils.getClass();
        aLambdaS877S0100000_46.invoke();
        DmtStatusView dmtStatusView = (DmtStatusView) this.l.getValue();
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(this.a);
        builderCreateDefaultBuilder.useDefaultLoadingView();
        dmtStatusView.setBuilder(builderCreateDefaultBuilder);
        ((LiveData) LJJI().k.getValue()).observe(this.a, new C1882520yyl(new ALambdaS911S0100000_27(this, 43)));
        RedPacketInfoResponse value = LJJI().rl1().getValue();
        String strLIZ = null;
        if (value != null) {
            RedPacketInfo redPacketInfoLJJLIIIJLLLLLLLZ = value.LJJLIIIJLLLLLLLZ();
            C2185271AXq c2185271AXqLJJLIIJ = value.LJJLIIJ();
            if (redPacketInfoLJJLIIIJLLLLLLLZ != null && c2185271AXqLJJLIIJ != null) {
                SimpleDraweeView simpleDraweeView = (SimpleDraweeView) this.h.getValue();
                C2185271AXq c2185271AXqLJJLIIJ2 = value.LJJLIIJ();
                if (c2185271AXqLJJLIIJ2 != null) {
                    strLIZ = c2185271AXqLJJLIIJ2.LIZ();
                }
                ImFrescoHelper.LIZIZ(simpleDraweeView, strLIZ, "ImFrescoHelper.bindAvatar0");
                String strLIZ2 = C1734090v7M.LIZ(c2185271AXqLJJLIIJ.LIZJ(), c2185271AXqLJJLIIJ.LIZIZ(), LJJI().kl1());
                int iDip2Px = (int) UIUtils.dip2Px(this.a, 242.0f);
                float fMeasureText = LJJ().getPaint().measureText(strLIZ2);
                String openMode = redPacketInfoLJJLIIIJLLLLLLLZ.getOpenMode();
                if (Intrinsics.areEqual(openMode, RedPacketOpenMode.WORD_COMMAND.getValue())) {
                    strLIZJ = C23435090c.LIZJ(R.string.__res_0x7f114770);
                } else if (Intrinsics.areEqual(openMode, RedPacketOpenMode.AUDIO_COMMAND.getValue())) {
                    strLIZJ = C23435090c.LIZJ(R.string.__res_0x7f114763);
                } else if (Intrinsics.areEqual(openMode, RedPacketOpenMode.PHOTO_COMMAND.getValue())) {
                    strLIZJ = C23435090c.LIZJ(R.string.__res_0x7f1147ed);
                } else {
                    C1AYX c1ayx = RedPacketType.Companion;
                    Integer numValueOf = Integer.valueOf(redPacketInfoLJJLIIIJLLLLLLLZ.getRedPacketType());
                    c1ayx.getClass();
                    if (C1AYX.LJFF(numValueOf)) {
                        i = R.string.__res_0x7f114832;
                    } else {
                        i = R.string.__res_0x7f114815;
                    }
                    strLIZJ = C23435090c.LIZJ(i);
                }
                float fMeasureText2 = ((TextView) this.j.getValue()).getPaint().measureText(strLIZJ);
                float fDip2Px = iDip2Px - ((int) UIUtils.dip2Px(this.a, 24.0f));
                if ((fDip2Px - fMeasureText) - fMeasureText2 < 0.0f) {
                    LJJ().setWidth((int) (fDip2Px - fMeasureText2));
                    LJJ().setSingleLine(true);
                    LJJ().setEllipsize(TextUtils.TruncateAt.END);
                }
                LJJ().setText(strLIZ2);
                ((TextView) this.j.getValue()).setText(strLIZJ);
                LJJIIZ(redPacketInfoLJJLIIIJLLLLLLLZ, c2185271AXqLJJLIIJ);
                LJJIIJ("chat_redpacket_window_show");
                if (LJIL().getVisibility() == 0) {
                    LJJI().tl1();
                }
                String coverId = redPacketInfoLJJLIIIJLLLLLLLZ.getCoverId();
                ((RedPacketCoverManageViewModel) this.r.getValue()).Yk1().observe(this.a, new C1882520yyl(new ALambdaS170S1100000_46(this, coverId, 12)));
                ((RedPacketCoverManageViewModel) this.r.getValue()).Zk1(RedPacketCoverManageRequest.OptType.DETAILS.getStatus(), coverId, true);
                return;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("refreshByData invalid ");
        sb.append(value);
        C0MRZ.LIZIZ("SpringRedPacketOverDuePanel", StringBuilderCache.release(sb));
    }

    public final <T extends View> T LJIJJ(int i) {
        T t2 = (T) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.b, i);
        Intrinsics.checkNotNullExpressionValue(t2, "findViewById(...)");
        return t2;
    }

    public final void LJJII(String str) {
        String uuid;
        DuxImageView duxImageView = this.q;
        if (duxImageView != null) {
            duxImageView.setVisibility(0);
        }
        ((View) this.o.getValue()).setVisibility(0);
        if (this.p == null) {
            Message message = LJJI().e.LIZLLL;
            if (message == null || (uuid = message.getUuid()) == null) {
                uuid = "";
            }
            VideoPlayHelper videoPlayHelper = new VideoPlayHelper(uuid);
            videoPlayHelper.LIZIZ((KeepSurfaceTextureView) this.o.getValue(), str);
            videoPlayHelper.LJI(true);
            this.p = videoPlayHelper;
        }
    }

    @Override // X.AbstractC2184481AUp
    public final void LJIIL(C2185381AYb params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (params.LIZJ != null && this.b != null) {
            RedPacketOverDueViewModel redPacketOverDueViewModelLJJI = LJJI();
            RedPacketInfoResponse redPacketInfoResponse = params.LIZJ;
            Intrinsics.checkNotNull(redPacketInfoResponse);
            redPacketOverDueViewModelLJJI.ul1(redPacketInfoResponse, params);
            LJJIFFI();
            LJJIII();
            C2184571AUy.LJII(this.a, this.c.f3(), LJIIJ(), LJIIIZ());
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("open fail: ");
        sb.append(params);
        C0MRZ.LIZIZ("SpringRedPacketOverDuePanel", StringBuilderCache.release(sb));
        this.a.finish();
    }

    public final void LJJIIJ(String str) {
        RedPacketInfo redPacketInfoLJJLIIIJLLLLLLLZ;
        String str2;
        RedPacketInfoResponse value = LJJI().rl1().getValue();
        C2185271AXq c2185271AXqLJJLIIJ = null;
        if (value != null) {
            redPacketInfoLJJLIIIJLLLLLLLZ = value.LJJLIIIJLLLLLLLZ();
        } else {
            redPacketInfoLJJLIIIJLLLLLLLZ = null;
        }
        RedPacketInfoResponse value2 = LJJI().rl1().getValue();
        if (value2 != null) {
            c2185271AXqLJJLIIJ = value2.LJJLIIJ();
        }
        if (redPacketInfoLJJLIIIJLLLLLLLZ != null && c2185271AXqLJJLIIJ != null) {
            if (redPacketInfoLJJLIIIJLLLLLLLZ.getCurUserReceivedAmount() > 0) {
                str2 = "opened";
            } else if (redPacketInfoLJJLIIIJLLLLLLLZ.isAllReceived()) {
                str2 = "none_left";
            } else if (redPacketInfoLJJLIIIJLLLLLLLZ.isOverDue()) {
                str2 = "expired";
            } else {
                str2 = "limit";
            }
            C1AYN.LJIJI(str, LJJI().pl1(), MapsKt__MapsJVMKt.mapOf(TuplesKt.to("status", str2)));
        }
    }

    public final void LJJIIJZLJL(RedPacketDetailResponse redPacketDetailResponse) {
        VideoPlayHelper videoPlayHelper = this.p;
        if (videoPlayHelper != null) {
            videoPlayHelper.LJFF();
        }
        LJJIIJ("chat_redpacket_window_detail");
        this.c.p1(redPacketDetailResponse, new C2184541AUv(this, this.b, LJIIJ(), LJIIIZ(), (View) this.d.getValue(), (View) this.e.getValue(), CollectionsKt__CollectionsKt.listOf((Object[]) new View[]{LJIJJLI(), LJIL()}), null, CameraPositionConfigMaxFrameSize.DEFAULT));
    }

    public void LJJIIZ(RedPacketInfo redPacketInfo, C2185271AXq userInfo) {
        String btnText;
        Intrinsics.checkNotNullParameter(redPacketInfo, "redPacketInfo");
        Intrinsics.checkNotNullParameter(userInfo, "userInfo");
        C1AYX c1ayx = RedPacketType.Companion;
        Integer numValueOf = Integer.valueOf(redPacketInfo.getRedPacketType());
        c1ayx.getClass();
        if (!C1AYX.LJFF(numValueOf) && !C1AYX.LJI(Integer.valueOf(redPacketInfo.getRedPacketType()))) {
            if (redPacketInfo.getCurUserReceivedAmount() > 0) {
                LJIJJLI().setText(R.string.__res_0x7f114cbd);
            } else if (redPacketInfo.isAllReceived()) {
                LJIJJLI().setText(R.string.__res_0x7f11475a);
            } else if (redPacketInfo.isOverDue()) {
                LJIJJLI().setText(R.string.__res_0x7f1147b7);
            } else {
                C0MRZ.LIZIZ("SpringRedPacketOverDuePanel", "Illegal state when open over-due panel");
            }
            if (redPacketInfo.isWordCommandType()) {
                ViewGroup.LayoutParams layoutParams = LJIL().getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
                RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
                layoutParams2.setMargins(layoutParams2.leftMargin, layoutParams2.topMargin, layoutParams2.rightMargin, UnitUtils.dp2px(42));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(LJIL(), layoutParams2);
            }
        } else {
            if (redPacketInfo.getCurUserReceivedAmount() > 0) {
                LJIJJLI().setText(R.string.__res_0x7f1147f0);
            } else if (redPacketInfo.isAllReceived()) {
                LJIJJLI().setText(R.string.__res_0x7f1147ef);
            } else if (redPacketInfo.isOverDue()) {
                LJIJJLI().setText(R.string.__res_0x7f1147ee);
            } else {
                C0MRZ.LIZIZ("SpringRedPacketOverDuePanel", "Illegal state when open over-due panel");
            }
            if (C1AYX.LJI(Integer.valueOf(redPacketInfo.getRedPacketType()))) {
                ((TextView) this.n.getValue()).setText(C23435090c.LIZJ(R.string.__res_0x7f114628));
                DuxTextView duxTextViewLJIJJLI = LJIJJLI();
                RedPacketReceiveConditionCheckInfo conditionCheckInfo = redPacketInfo.getConditionCheckInfo();
                if (conditionCheckInfo != null && Intrinsics.areEqual(conditionCheckInfo.getCanReceive(), Boolean.FALSE)) {
                    RedPacketReceiveConditionCheckInfo conditionCheckInfo2 = redPacketInfo.getConditionCheckInfo();
                    if (conditionCheckInfo2 != null) {
                        btnText = conditionCheckInfo2.getBtnText();
                    } else {
                        btnText = null;
                    }
                    duxTextViewLJIJJLI.setText(btnText);
                }
                ViewGroup.LayoutParams layoutParams3 = LJIL().getLayoutParams();
                Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
                RelativeLayout.LayoutParams layoutParams4 = (RelativeLayout.LayoutParams) layoutParams3;
                layoutParams4.setMargins(layoutParams4.leftMargin, layoutParams4.topMargin, layoutParams4.rightMargin, UnitUtils.dp2px(39));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(LJIL(), layoutParams4);
            }
        }
        ((View) this.f10283m.getValue()).setVisibility(8);
        LJIJJLI().setVisibility(0);
        Conversation conversation = (Conversation) LJJI().l.getValue();
        if (conversation != null && conversation.isSingleChat()) {
            String strLIZJ = userInfo.LIZJ();
            if (strLIZJ == null) {
                strLIZJ = "";
            }
            if (!C568800MCl.LJIIIIZZ(strLIZJ) && redPacketInfo.getCurUserReceivedAmount() <= 0 && redPacketInfo.isOverDue()) {
                LJIL().setVisibility(8);
                ((View) this.f10283m.getValue()).setVisibility(0);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RedPacketOverDuePanel(RedPacketReceiveActivity ctx, ViewGroup container, C1AYC panelHost) {
        super(container, ctx);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(panelHost, "panelHost");
        this.c = panelHost;
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 551));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 538));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 541));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 548));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 537));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 550));
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 549));
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 543));
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 547));
        this.f10283m = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 545));
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 546));
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 552));
        this.r = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(ctx, 540));
        this.s = RedPacketReceiveActivity.PanelType.OVER_DUE;
        this.f10284t = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 544));
        this.u = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 539));
        this.v = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(ctx, 553));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(container);
    }
}
