package com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.petfansredpacket;

import X.C05I4;
import X.C0MFG;
import X.C0MFH;
import X.C0MXR;
import X.C0MZ8;
import X.C1703810uKW;
import X.C1734130v7Q;
import X.C1734230v7a;
import X.C1AYN;
import X.C559630LqQ;
import X.InterfaceC1702290uI4;
import X.InterfaceC581950MlK;
import X.InterfaceC787010UnI;
import Y.AConsumerS106S0100000_19;
import android.content.Context;
import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.im.core.model.Message;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.sdk.chat.GroupSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.PetFansRedPacketContent;
import com.ss.android.ugc.aweme.im.sdk.chat.view.RoundCornerFrameLayout;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.live.feedpage.LiveStateManagerV2;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.exview.ImImageView;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.android.ugc.quota.BDNetworkTagManager;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS349S0300000_34;
import kotlin.jvm.internal.ALambdaS492S0200000_19;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.ALambdaS971S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import t.TimonTransmit;

/* loaded from: classes29.dex */
public final class PetFansRedPacketCellUI extends AbsCellUI<PetFansRedPacketState> {
    public static final C1734230v7a Companion = new Object() { // from class: X.0v7a
    };
    public final String TAG;
    public final C0MZ8 alphaAnimTouchHandle;
    public PetFansRedPacketContent content;
    public Message currentMessage;
    public ImImageView iconIv;
    public RemoteImageView imItemCover;
    public RoundCornerFrameLayout imItemMsgRedPacketBg;
    public boolean isSelfMessage;
    public C1703810uKW itemData;
    public long lastCheckLiveStatusTime;
    public int lastLiveStatus;
    public String lastRedPacketState;
    public LottieAnimationView liveLottie;
    public LinearLayout liveStatusContainer;
    public DuxTextView liveStatusTv;
    public final InterfaceC787010UnI mLiveStateManagerV2;
    public final Lazy messageHandle$delegate;
    public ImageView redPacketCoverBelt;
    public DuxTextView redPacketStatusTv;
    public DuxTextView titleTv;
    public String uid;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.c_b_res_0x7f0a1945;
    }

    public final String getUid() {
        return this.uid;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void unBind() {
        super.unBind();
    }

    private final IMUser getMMine() {
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null) {
            return cellInteractLIZ.y;
        }
        return null;
    }

    public final Message getCurrentMessage() {
        Message message = this.currentMessage;
        if (message != null) {
            return message;
        }
        Intrinsics.throwUninitializedPropertyAccessException("currentMessage");
        return null;
    }

    public final InterfaceC1702290uI4 getMessageHandle() {
        return (InterfaceC1702290uI4) this.messageHandle$delegate.getValue();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        EventBusWrapper.unregister(this);
        LottieAnimationView lottieAnimationView = this.liveLottie;
        if (lottieAnimationView != null) {
            lottieAnimationView.clearAnimation();
        }
    }

    public final SessionInfo getMSessionInfo() {
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null) {
            return cellInteractLIZ.LJJJJIZL(PetFansRedPacketCellLogic.class);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onAttachedToWindow() {
        LinearLayout linearLayout;
        super.onAttachedToWindow();
        EventBusWrapper.register(this);
        final PetFansRedPacketContent petFansRedPacketContent = this.content;
        if ((petFansRedPacketContent instanceof PetFansRedPacketContent) && petFansRedPacketContent != null && (linearLayout = this.liveStatusContainer) != null) {
            TimonTransmit.android_view_View_postDelayed(linearLayout, new Runnable() { // from class: X.0v7V
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    String groupType;
                    boolean z;
                    GroupSessionInfo groupSessionInfo;
                    SessionInfo mSessionInfo = this.a.getMSessionInfo();
                    if (!(mSessionInfo instanceof GroupSessionInfo) || (groupSessionInfo = (GroupSessionInfo) mSessionInfo) == null || (groupType = groupSessionInfo.getGroupType()) == null) {
                        groupType = "";
                    }
                    Message currentMessage = this.a.getCurrentMessage();
                    PetFansRedPacketContent petFansRedPacketContent2 = petFansRedPacketContent;
                    if (this.a.lastLiveStatus != 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    C1AYN.LJIILJJIL(currentMessage, petFansRedPacketContent2, false, z, groupType);
                }
            }, 1000L);
        }
    }

    public PetFansRedPacketCellUI() {
        LiveStateManagerV2 liveStateManagerV2LLLIILIL = LiveOuterService.LLLLLLIL().LLLIILIL();
        Intrinsics.checkNotNullExpressionValue(liveStateManagerV2LLLIILIL, "getLiveStateManagerV2(...)");
        this.mLiveStateManagerV2 = liveStateManagerV2LLLIILIL;
        this.messageHandle$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 839));
        this.TAG = "PetFansRedPacketViewHolder";
        this.uid = "";
        this.alphaAnimTouchHandle = new C0MZ8();
    }

    private final void updateLiveStatus() {
        LinearLayout linearLayout = this.liveStatusContainer;
        if (linearLayout != null) {
            linearLayout.setVisibility(0);
        }
        DuxTextView duxTextView = this.liveStatusTv;
        if (duxTextView != null) {
            duxTextView.setVisibility(0);
            if (this.lastLiveStatus == 0) {
                DuxTextView duxTextView2 = this.liveStatusTv;
                if (duxTextView2 != null) {
                    duxTextView2.setText(R.string.__res_0x7f118029);
                }
                LottieAnimationView lottieAnimationView = this.liveLottie;
                if (lottieAnimationView != null) {
                    lottieAnimationView.cancelAnimation();
                }
                LottieAnimationView lottieAnimationView2 = this.liveLottie;
                if (lottieAnimationView2 != null) {
                    lottieAnimationView2.setProgress(0.0f);
                }
            } else {
                DuxTextView duxTextView3 = this.liveStatusTv;
                if (duxTextView3 != null) {
                    duxTextView3.setText(R.string.__res_0x7f1143f0);
                }
                LottieAnimationView lottieAnimationView3 = this.liveLottie;
                if (lottieAnimationView3 != null) {
                    TimonTransmit.android_view_View_post(lottieAnimationView3, new Runnable() { // from class: X.0v7Y
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            LottieAnimationView lottieAnimationView4 = this.a.liveLottie;
                            if (lottieAnimationView4 != null) {
                                lottieAnimationView4.playAnimation();
                            }
                        }
                    });
                }
            }
            duxTextView.getPaint().setShader(new LinearGradient(0.0f, 0.0f, 0.0f, duxTextView.getLineHeight(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFB79C"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFE7CD"), Shader.TileMode.CLAMP));
        }
    }

    public final void setCurrentMessage(Message message) {
        Intrinsics.checkNotNullParameter(message, "<set-?>");
        this.currentMessage = message;
    }

    public final void setUid(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.uid = str;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onSetClickListener(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onSetClickListener(parent);
    }

    @Subscribe
    public final void onRedPacketMsgUpdate(C1734130v7Q event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (Intrinsics.areEqual(event.LIZ, getCurrentMessage().getUuid())) {
            PetFansRedPacketContent petFansRedPacketContent = this.content;
            if ((petFansRedPacketContent instanceof PetFansRedPacketContent) && petFansRedPacketContent != null) {
                updateRedPacketStatus(getCurrentMessage(), petFansRedPacketContent);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onViewCreated(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onViewCreated(parent);
        this.titleTv = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.vz6);
        this.iconIv = (ImImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.skr);
        this.redPacketStatusTv = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.vth);
        this.imItemMsgRedPacketBg = (RoundCornerFrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.l_3_res_0x7f0a532f);
        this.imItemCover = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.fca);
        this.liveStatusContainer = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.lvv);
        this.liveStatusTv = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id._2l7_res_0x7f0ab9f6);
        this.liveLottie = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.lottie_view);
        this.redPacketCoverBelt = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.vr2);
        getMHolderContext().LIZIZ(this.alphaAnimTouchHandle);
    }

    private final void setClickListener(Message message, PetFansRedPacketContent petFansRedPacketContent) {
        InterfaceC581950MlK mHolderContext = getMHolderContext();
        C0MFG c0mfg = C0MFH.m1;
        ALambdaS349S0300000_34 aLambdaS349S0300000_34 = new ALambdaS349S0300000_34(this, message, petFansRedPacketContent, 7);
        c0mfg.getClass();
        mHolderContext.LIZLLL(C0MFG.LIZ(aLambdaS349S0300000_34));
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d1999, itemView, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public final void checkLiveStatus(String str, final Function2<? super Integer, ? super Long, Unit> function2) {
        if (str == null) {
            return;
        }
        this.mLiveStateManagerV2.LJI().checkUserLiveStatus(str, "331", "0", "0", "", ProfileManager.VERSION, (String) BDNetworkTagManager.getInstance().buildBDNetworkTag(new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.petfansredpacket.PetFansRedPacketCellUI.checkLiveStatus.1
            @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
            public final int triggerType() {
                return 0;
            }
        }).second, "", "").subscribeOn(ImThreadManager.LIZLLL()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS106S0100000_19((Function1) new ALambdaS492S0200000_19(this, (PetFansRedPacketCellUI) function2, (Function2<? super Integer, ? super Long, Unit>) 88), BalanceExecutionNormalLow.ID), new AConsumerS106S0100000_19((Function1) new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.petfansredpacket.PetFansRedPacketCellUI.checkLiveStatus.3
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
        }, BalanceExecutionNormalLow.ID));
    }

    private final void updateRedPacketStatus(Message message, PetFansRedPacketContent petFansRedPacketContent) {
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
        if (!TextUtils.isEmpty(this.lastRedPacketState) && !TextUtils.equals(this.lastRedPacketState, str)) {
            SessionInfo mSessionInfo = getMSessionInfo();
            if (!(mSessionInfo instanceof GroupSessionInfo) || (groupSessionInfo = (GroupSessionInfo) mSessionInfo) == null || (groupType = groupSessionInfo.getGroupType()) == null) {
                groupType = "";
            }
            if (this.lastLiveStatus != 0) {
                z = true;
            } else {
                z = false;
            }
            C1AYN.LJIILJJIL(message, petFansRedPacketContent, false, z, groupType);
        }
        this.lastRedPacketState = str;
        RoundCornerFrameLayout roundCornerFrameLayout = this.imItemMsgRedPacketBg;
        if (roundCornerFrameLayout != null) {
            if (PlatformAbility.LIZIZ.getApplication().isNightMode()) {
                str2 = "#161616";
            } else {
                str2 = "#FFFFFF";
            }
            roundCornerFrameLayout.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str2));
        }
        if (Intrinsics.areEqual("unopened", str)) {
            ImImageView imImageView = this.iconIv;
            if (imImageView != null) {
                imImageView.setVisibility(0);
            }
            ImageView imageView = this.redPacketCoverBelt;
            if (imageView != null) {
                imageView.setImageResource(R.drawable.im_red_packet_spring_panel_bottom_bg);
            }
            DuxTextView duxTextView2 = this.redPacketStatusTv;
            if (duxTextView2 != null) {
                duxTextView2.setVisibility(0);
            }
            DuxTextView duxTextView3 = this.redPacketStatusTv;
            if (duxTextView3 != null) {
                duxTextView3.setText(R.string.__res_0x7f114628);
            }
            RoundCornerFrameLayout roundCornerFrameLayout2 = this.imItemMsgRedPacketBg;
            if (roundCornerFrameLayout2 != null) {
                roundCornerFrameLayout2.setAlpha(1.0f);
            }
        } else {
            ImImageView imImageView2 = this.iconIv;
            if (imImageView2 != null) {
                imImageView2.setVisibility(8);
            }
            ImageView imageView2 = this.redPacketCoverBelt;
            if (imageView2 != null) {
                imageView2.setImageResource(R.drawable.im_red_packet_spring_over_panel_bottom_bg);
            }
            DuxTextView duxTextView4 = this.redPacketStatusTv;
            if (duxTextView4 != null) {
                duxTextView4.setVisibility(0);
            }
            RoundCornerFrameLayout roundCornerFrameLayout3 = this.imItemMsgRedPacketBg;
            if (roundCornerFrameLayout3 != null) {
                roundCornerFrameLayout3.setAlpha(0.6f);
            }
            if (Intrinsics.areEqual("opened", str)) {
                DuxTextView duxTextView5 = this.redPacketStatusTv;
                if (duxTextView5 != null) {
                    duxTextView5.setText(R.string.__res_0x7f11481a);
                }
            } else if (Intrinsics.areEqual("none_left", str)) {
                DuxTextView duxTextView6 = this.redPacketStatusTv;
                if (duxTextView6 != null) {
                    duxTextView6.setText(R.string.__res_0x7f114819);
                }
            } else if (Intrinsics.areEqual("expired", str) && (duxTextView = this.redPacketStatusTv) != null) {
                duxTextView.setText(R.string.__res_0x7f11481b);
            }
        }
        int iDp2px = DuxUnitExtensionKt.dp2px(12);
        RoundCornerFrameLayout roundCornerFrameLayout4 = this.imItemMsgRedPacketBg;
        if (roundCornerFrameLayout4 != null) {
            roundCornerFrameLayout4.LIZ(iDp2px, iDp2px, iDp2px, iDp2px);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((PetFansRedPacketState) c05i4, i, (List<? extends Object>) list);
    }

    public void onBindState(PetFansRedPacketState state, int i, List<? extends Object> payloads) {
        C0MXR<?> c0mxr;
        C1703810uKW c1703810uKW;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        String roomOwnerId = null;
        if (cellInteractLIZ != null) {
            c0mxr = cellInteractLIZ.b;
        } else {
            c0mxr = null;
        }
        if (c0mxr instanceof C1703810uKW) {
            c1703810uKW = (C1703810uKW) c0mxr;
        } else {
            c1703810uKW = null;
        }
        this.itemData = c1703810uKW;
        Message msg$aweme_fund_impl_release = state.getMsg$aweme_fund_impl_release();
        Intrinsics.checkNotNull(msg$aweme_fund_impl_release);
        setCurrentMessage(msg$aweme_fund_impl_release);
        this.content = state.getContent$aweme_fund_impl_release();
        this.isSelfMessage = getCurrentMessage().isSelf();
        this.uid = String.valueOf(getCurrentMessage().getSender());
        PetFansRedPacketContent petFansRedPacketContent = this.content;
        if (petFansRedPacketContent != null && petFansRedPacketContent.getType() == 13900) {
            if (System.currentTimeMillis() - this.lastCheckLiveStatusTime > 5000) {
                this.lastCheckLiveStatusTime = System.currentTimeMillis();
                LinearLayout linearLayout = this.liveStatusContainer;
                if (linearLayout != null) {
                    linearLayout.setVisibility(0);
                }
                PetFansRedPacketContent petFansRedPacketContent2 = this.content;
                if (petFansRedPacketContent2 != null) {
                    roomOwnerId = petFansRedPacketContent2.getRoomOwnerId();
                }
                checkLiveStatus(roomOwnerId, new ALambdaS971S0100000_34(this, 44));
            }
            updateLiveStatus();
        } else {
            LinearLayout linearLayout2 = this.liveStatusContainer;
            if (linearLayout2 != null) {
                linearLayout2.setVisibility(8);
            }
        }
        PetFansRedPacketContent petFansRedPacketContent3 = this.content;
        if (petFansRedPacketContent3 != null) {
            DuxTextView duxTextView = this.titleTv;
            if (duxTextView != null) {
                duxTextView.setText(petFansRedPacketContent3.getTitle());
                duxTextView.setMaxLines(2);
                duxTextView.setEllipsize(TextUtils.TruncateAt.END);
            }
            updateRedPacketStatus(getCurrentMessage(), petFansRedPacketContent3);
            setClickListener(getCurrentMessage(), petFansRedPacketContent3);
        }
    }
}
