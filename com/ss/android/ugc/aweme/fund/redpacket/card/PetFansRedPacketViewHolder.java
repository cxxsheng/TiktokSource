package com.ss.android.ugc.aweme.fund.redpacket.card;

import X.C0XNL;
import X.C16ET;
import X.C1703810uKW;
import X.C1723450uqC;
import X.C1726060uuP;
import X.C1734130v7Q;
import X.C1838840xqJ;
import X.C1AYK;
import X.C1AYN;
import X.C559630LqQ;
import X.C575070MaE;
import X.InterfaceC1702290uI4;
import X.InterfaceC1709500uTh;
import X.InterfaceC787010UnI;
import Y.AConsumerS106S0100000_19;
import android.content.Context;
import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.InjectionViewModelKt;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx;
import com.ss.android.ugc.aweme.im.sdk.chat.GroupSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.PetFansRedPacketContent;
import com.ss.android.ugc.aweme.im.sdk.chat.view.RoundCornerFrameLayout;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.aweme.im.widget.ContentViewContainer;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.live.feedpage.LiveStateManagerV2;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.exview.ImImageView;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.android.ugc.quota.BDNetworkTagManager;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS180S0400000_34;
import kotlin.jvm.internal.ALambdaS492S0200000_19;
import kotlin.jvm.internal.ALambdaS580S0200000_2;
import kotlin.jvm.internal.ALambdaS971S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import t.TimonTransmit;

/* loaded from: classes29.dex */
public final class PetFansRedPacketViewHolder extends BasicViewHolder<C1703810uKW> {
    public RoundCornerFrameLayout M4;
    public DuxTextView N4;
    public LinearLayout O4;
    public DuxTextView P4;
    public LottieAnimationView Q4;
    public ImImageView R4;
    public DuxTextView S4;
    public int T4;
    public long U4;
    public String V4;
    public ImageView W4;
    public final InterfaceC787010UnI X4;
    public final InterfaceC1702290uI4 Y4;
    public final String Z4;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.AbstractViewOnClickListenerC1702500uIP
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        LottieAnimationView lottieAnimationView = this.Q4;
        if (lottieAnimationView != null) {
            lottieAnimationView.clearAnimation();
        }
        EventBusWrapper.unregister(this);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.AbstractViewOnClickListenerC1702500uIP
    public final void onAttachedToWindow() {
        final PetFansRedPacketContent petFansRedPacketContent;
        LinearLayout linearLayout;
        super.onAttachedToWindow();
        BaseContent baseContent = this.C1;
        if ((baseContent instanceof PetFansRedPacketContent) && (petFansRedPacketContent = (PetFansRedPacketContent) baseContent) != null && (linearLayout = this.O4) != null) {
            TimonTransmit.android_view_View_postDelayed(linearLayout, new Runnable() { // from class: X.0v7U
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    String groupType;
                    boolean z;
                    GroupSessionInfo groupSessionInfo;
                    SessionInfo sessionInfo = this.a.n4;
                    if (!(sessionInfo instanceof GroupSessionInfo) || (groupSessionInfo = (GroupSessionInfo) sessionInfo) == null || (groupType = groupSessionInfo.getGroupType()) == null) {
                        groupType = "";
                    }
                    Message messageZ2 = this.a.Z2();
                    PetFansRedPacketContent petFansRedPacketContent2 = petFansRedPacketContent;
                    if (this.a.T4 != 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    C1AYN.LJIILJJIL(messageZ2, petFansRedPacketContent2, false, z, groupType);
                }
            }, 1000L);
        }
        EventBusWrapper.register(this);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void s3() {
        super.s3();
        this.N4 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.vz6);
        this.R4 = (ImImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.skr);
        this.S4 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.vth);
        this.M4 = (RoundCornerFrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.l_3_res_0x7f0a532f);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.fca);
        this.O4 = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.lvv);
        this.P4 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._2l7_res_0x7f0ab9f6);
        this.Q4 = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.lottie_view);
        this.W4 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.vr2);
        this.V1.LJIIL(this.x);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PetFansRedPacketViewHolder(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        LiveStateManagerV2 liveStateManagerV2LLLIILIL = LiveOuterService.LLLLLLIL().LLLIILIL();
        Intrinsics.checkNotNullExpressionValue(liveStateManagerV2LLLIILIL, "getLiveStateManagerV2(...)");
        this.X4 = liveStateManagerV2LLLIILIL;
        this.Y4 = (InterfaceC1702290uI4) InjectionViewModelKt.LIZJ(this, "message_handle_compatible");
        this.Z4 = "PetFansRedPacketViewHolder";
    }

    @Subscribe
    public final void onRedPacketMsgUpdate(C1734130v7Q event) {
        PetFansRedPacketContent petFansRedPacketContent;
        Intrinsics.checkNotNullParameter(event, "event");
        if (Intrinsics.areEqual(event.LIZ, Z2().getUuid())) {
            BaseContent baseContent = this.C1;
            if ((baseContent instanceof PetFansRedPacketContent) && (petFansRedPacketContent = (PetFansRedPacketContent) baseContent) != null) {
                p4(Z2(), petFansRedPacketContent);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final InterfaceC1709500uTh P3(final Message message, final BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(message, "message");
        final Context context = this.itemView.getContext();
        final boolean z = this.u2;
        return new C575070MaE(context, message, baseContent, z) { // from class: X.0uIR
            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIIL() {
                return false;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIL() {
                return false;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context, message, baseContent, z);
                Intrinsics.checkNotNull(context);
            }
        };
    }

    public final void o4(String str, final Function2<? super Integer, ? super Long, Unit> function2) {
        if (str == null) {
            return;
        }
        this.X4.LJI().checkUserLiveStatus(str, "331", "0", "0", "", ProfileManager.VERSION, (String) BDNetworkTagManager.getInstance().buildBDNetworkTag(new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.fund.redpacket.card.PetFansRedPacketViewHolder$checkLiveStatus$1
            @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
            public final int triggerType() {
                return 0;
            }
        }).second, "", "").subscribeOn(ImThreadManager.LIZLLL()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS106S0100000_19((Function1) new ALambdaS492S0200000_19(this, (PetFansRedPacketViewHolder) function2, (Function2<? super Integer, ? super Long, Unit>) 85), 144), new AConsumerS106S0100000_19((Function1) new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.fund.redpacket.card.PetFansRedPacketViewHolder$checkLiveStatus$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                Throwable th2 = th;
                function2.invoke(0, null);
                Intrinsics.checkNotNull(th2);
                C559630LqQ.LJI(th2, false, false, 12);
                return Unit.INSTANCE;
            }
        }, 144));
    }

    public final void p4(Message message, PetFansRedPacketContent petFansRedPacketContent) {
        String str;
        DuxTextView duxTextView;
        String str2;
        String groupType;
        boolean z;
        GroupSessionInfo groupSessionInfo;
        Map<String, String> localExt = message.getLocalExt();
        if (!localExt.containsKey("a:s_awe_red_packet_state")) {
            str = "unopened";
        } else {
            str = localExt.get("a:s_awe_red_packet_state");
        }
        if (!TextUtils.isEmpty(this.V4) && !TextUtils.equals(this.V4, str)) {
            SessionInfo sessionInfo = this.n4;
            if (!(sessionInfo instanceof GroupSessionInfo) || (groupSessionInfo = (GroupSessionInfo) sessionInfo) == null || (groupType = groupSessionInfo.getGroupType()) == null) {
                groupType = "";
            }
            if (this.T4 != 0) {
                z = true;
            } else {
                z = false;
            }
            C1AYN.LJIILJJIL(message, petFansRedPacketContent, false, z, groupType);
        }
        this.V4 = str;
        RoundCornerFrameLayout roundCornerFrameLayout = this.M4;
        if (roundCornerFrameLayout != null) {
            if (PlatformAbility.LIZIZ.getApplication().isNightMode()) {
                str2 = "#161616";
            } else {
                str2 = "#FFFFFF";
            }
            roundCornerFrameLayout.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str2));
        }
        if (Intrinsics.areEqual("unopened", str)) {
            ImImageView imImageView = this.R4;
            if (imImageView != null) {
                imImageView.setVisibility(0);
            }
            ImageView imageView = this.W4;
            if (imageView != null) {
                imageView.setImageResource(R.drawable.im_red_packet_spring_panel_bottom_bg);
            }
            DuxTextView duxTextView2 = this.S4;
            if (duxTextView2 != null) {
                duxTextView2.setVisibility(0);
            }
            DuxTextView duxTextView3 = this.S4;
            if (duxTextView3 != null) {
                duxTextView3.setText(R.string.__res_0x7f114628);
            }
            RoundCornerFrameLayout roundCornerFrameLayout2 = this.M4;
            if (roundCornerFrameLayout2 != null) {
                roundCornerFrameLayout2.setAlpha(1.0f);
            }
        } else {
            ImImageView imImageView2 = this.R4;
            if (imImageView2 != null) {
                imImageView2.setVisibility(8);
            }
            ImageView imageView2 = this.W4;
            if (imageView2 != null) {
                imageView2.setImageResource(R.drawable.im_red_packet_spring_over_panel_bottom_bg);
            }
            DuxTextView duxTextView4 = this.S4;
            if (duxTextView4 != null) {
                duxTextView4.setVisibility(0);
            }
            RoundCornerFrameLayout roundCornerFrameLayout3 = this.M4;
            if (roundCornerFrameLayout3 != null) {
                roundCornerFrameLayout3.setAlpha(0.6f);
            }
            if (Intrinsics.areEqual("opened", str)) {
                DuxTextView duxTextView5 = this.S4;
                if (duxTextView5 != null) {
                    duxTextView5.setText(R.string.__res_0x7f11481a);
                }
            } else if (Intrinsics.areEqual("none_left", str)) {
                DuxTextView duxTextView6 = this.S4;
                if (duxTextView6 != null) {
                    duxTextView6.setText(R.string.__res_0x7f114819);
                }
            } else if (Intrinsics.areEqual("expired", str) && (duxTextView = this.S4) != null) {
                duxTextView.setText(R.string.__res_0x7f11481b);
            }
        }
        int iDp2px = DuxUnitExtensionKt.dp2px(12);
        RoundCornerFrameLayout roundCornerFrameLayout4 = this.M4;
        if (roundCornerFrameLayout4 != null) {
            roundCornerFrameLayout4.LIZ(iDp2px, iDp2px, iDp2px, iDp2px);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void r2(SplitDataEx item, int i, List payloads) {
        String roomOwnerId;
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        super.r2(item, i, payloads);
        BaseContent baseContent = (BaseContent) item.LIZIZ;
        if (baseContent != null && baseContent.getType() == 13900) {
            if (System.currentTimeMillis() - this.U4 > 5000) {
                this.U4 = System.currentTimeMillis();
                LinearLayout linearLayout = this.O4;
                if (linearLayout != null) {
                    linearLayout.setVisibility(0);
                }
                PetFansRedPacketContent petFansRedPacketContent = (PetFansRedPacketContent) item.LIZIZ;
                if (petFansRedPacketContent != null) {
                    roomOwnerId = petFansRedPacketContent.getRoomOwnerId();
                } else {
                    roomOwnerId = null;
                }
                o4(roomOwnerId, new ALambdaS971S0100000_34(this, 7));
            }
            LinearLayout linearLayout2 = this.O4;
            if (linearLayout2 != null) {
                linearLayout2.setVisibility(0);
            }
            DuxTextView duxTextView = this.P4;
            if (duxTextView != null) {
                duxTextView.setVisibility(0);
                if (this.T4 == 0) {
                    DuxTextView duxTextView2 = this.P4;
                    if (duxTextView2 != null) {
                        duxTextView2.setText(R.string.__res_0x7f118029);
                    }
                    LottieAnimationView lottieAnimationView = this.Q4;
                    if (lottieAnimationView != null) {
                        lottieAnimationView.cancelAnimation();
                    }
                    LottieAnimationView lottieAnimationView2 = this.Q4;
                    if (lottieAnimationView2 != null) {
                        lottieAnimationView2.setProgress(0.0f);
                    }
                } else {
                    DuxTextView duxTextView3 = this.P4;
                    if (duxTextView3 != null) {
                        duxTextView3.setText(R.string.__res_0x7f1143f0);
                    }
                    LottieAnimationView lottieAnimationView3 = this.Q4;
                    if (lottieAnimationView3 != null) {
                        TimonTransmit.android_view_View_post(lottieAnimationView3, new Runnable() { // from class: X.0v7X
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                LottieAnimationView lottieAnimationView4 = this.a.Q4;
                                if (lottieAnimationView4 != null) {
                                    lottieAnimationView4.playAnimation();
                                }
                            }
                        });
                    }
                }
                duxTextView.getPaint().setShader(new LinearGradient(0.0f, 0.0f, 0.0f, duxTextView.getLineHeight(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFB79C"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFE7CD"), Shader.TileMode.CLAMP));
            }
        } else {
            LinearLayout linearLayout3 = this.O4;
            if (linearLayout3 != null) {
                linearLayout3.setVisibility(8);
            }
        }
        final PetFansRedPacketContent petFansRedPacketContent2 = (PetFansRedPacketContent) item.LIZIZ;
        if (petFansRedPacketContent2 != null) {
            DuxTextView duxTextView4 = this.N4;
            if (duxTextView4 != null) {
                duxTextView4.setText(petFansRedPacketContent2.getTitle());
                duxTextView4.setMaxLines(2);
                duxTextView4.setEllipsize(TextUtils.TruncateAt.END);
            }
            p4(item.LIZ, petFansRedPacketContent2);
            final Message message = item.LIZ;
            ContentViewContainer contentViewContainer = this.x;
            if (contentViewContainer != null) {
                contentViewContainer.LIZLLL(new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.fund.redpacket.card.PetFansRedPacketViewHolder$setClickListener$1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ViewEventTracker.onViewClick(view);
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            LIZ(this, view);
                        } else {
                            OperateMonitor.onClick(view, PetFansRedPacketViewHolder$setClickListener$1.class.getName());
                            LIZ(this, view);
                        }
                    }

                    public static void LIZ(PetFansRedPacketViewHolder$setClickListener$1 petFansRedPacketViewHolder$setClickListener$1, View view) {
                        boolean z;
                        final FragmentActivity fragmentActivity;
                        InterfaceC1702290uI4 interfaceC1702290uI4 = petFansRedPacketViewHolder$setClickListener$1.a.Y4;
                        int i2 = 1;
                        if (interfaceC1702290uI4 != null && !interfaceC1702290uI4.LIZJ()) {
                            z = true;
                        } else {
                            z = false;
                        }
                        String simpleName = null;
                        if (z) {
                            IMLog.e(petFansRedPacketViewHolder$setClickListener$1.a.Z4, "open redPacket double click or view invalid: false");
                        } else {
                            Context context = petFansRedPacketViewHolder$setClickListener$1.a.itemView.getContext();
                            if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
                                Conversation conversationLJII = C1723450uqC.LIZ().LJII(petFansRedPacketViewHolder$setClickListener$1.a.Z2().getConversationId());
                                C1838840xqJ c1838840xqJ = C1838840xqJ.LIZIZ;
                                if (c1838840xqJ.LIZJ().LJIIJ(conversationLJII)) {
                                    if (conversationLJII != null && !conversationLJII.isMember()) {
                                        DuxToast.showText(view.getContext(), R.string.__res_0x7f11488a);
                                    } else if (c1838840xqJ.LIZJ().LJII(conversationLJII)) {
                                        DuxToast.showText(view.getContext(), R.string.__res_0x7f1140b0);
                                    } else if (conversationLJII != null && conversationLJII.isDissolved()) {
                                        DuxToast.showText(view.getContext(), R.string.__res_0x7f114133);
                                    }
                                } else {
                                    final PetFansRedPacketContent petFansRedPacketContent3 = petFansRedPacketContent2;
                                    final PetFansRedPacketViewHolder petFansRedPacketViewHolder = petFansRedPacketViewHolder$setClickListener$1.a;
                                    final Message message2 = message;
                                    Runnable runnable = new Runnable() { // from class: com.ss.android.ugc.aweme.fund.redpacket.card.PetFansRedPacketViewHolder$setClickListener$1$runnable$1
                                        public CallbackRunnable _d_p;

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            String groupType;
                                            GroupSessionInfo groupSessionInfo;
                                            String videoSchema;
                                            int type = petFansRedPacketContent3.getType();
                                            if (type != 13900) {
                                                if (type == 13901) {
                                                    PetFansRedPacketContent petFansRedPacketContent4 = petFansRedPacketContent3;
                                                    if (petFansRedPacketContent4 != null && (videoSchema = petFansRedPacketContent4.getVideoSchema()) != null) {
                                                        String string = Uri.parse(videoSchema).buildUpon().appendQueryParameter("red_packet_im_msg_uuid", message2.getUuid()).build().toString();
                                                        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                                                        C16ET c16etLIZ = C1726060uuP.LIZ(string, "pet_fans_red_packet_card");
                                                        c16etLIZ.LJFF = "smart_router";
                                                        c16etLIZ.LIZIZ();
                                                    }
                                                    SessionInfo sessionInfo = petFansRedPacketViewHolder.n4;
                                                    if (!(sessionInfo instanceof GroupSessionInfo) || (groupSessionInfo = (GroupSessionInfo) sessionInfo) == null || (groupType = groupSessionInfo.getGroupType()) == null) {
                                                        groupType = "";
                                                    }
                                                    C1AYN.LJIILJJIL(message2, petFansRedPacketContent3, true, false, groupType);
                                                    return;
                                                }
                                                return;
                                            }
                                            petFansRedPacketViewHolder.o4(petFansRedPacketContent3.getRoomOwnerId(), new ALambdaS180S0400000_34(petFansRedPacketContent3, petFansRedPacketViewHolder, message2, fragmentActivity, 0));
                                        }
                                    };
                                    String redPacketOrderNo = petFansRedPacketContent3.getRedPacketOrderNo();
                                    if (redPacketOrderNo == null) {
                                        redPacketOrderNo = "";
                                    }
                                    if (petFansRedPacketContent2.getType() != 13901) {
                                        i2 = 2;
                                    }
                                    C1AYK.LIZIZ(fragmentActivity, message2, redPacketOrderNo, i2, new ALambdaS580S0200000_2(runnable, fragmentActivity, 2));
                                }
                            }
                        }
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb = new StringBuilder();
                                sb.append(System.currentTimeMillis());
                                sb.append(",2,");
                                sb.append(petFansRedPacketViewHolder$setClickListener$1.toString());
                                sb.append(',');
                                if (view != null) {
                                    simpleName = view.getClass().getSimpleName();
                                }
                                sb.append(simpleName);
                                sb.append(',');
                                sb.append(strLIZ);
                                C0XNL.LIZJ.LIZ(sb.toString());
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fun.red.car.PetFansRedPacketViewHolder$setClickListener$1", "com_ss_android_ugc_aweme_fund_redpacket_card_PetFansRedPacketViewHolder$setClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                });
            }
        }
    }
}
