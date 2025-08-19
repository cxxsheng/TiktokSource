package com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.transfer;

import X.C05I4;
import X.C0MFG;
import X.C0MFH;
import X.C0MZ8;
import X.C1865790yXm;
import X.C504670Jjy;
import X.C572660MRh;
import X.InterfaceC1702290uI4;
import X.InterfaceC581950MlK;
import android.content.Context;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.fund.redpacket.utils.RedPacketUtils;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.sdk.chat.model.TransferContent;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.ttm.player.MediaPlayer;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.ALambdaS950S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes6.dex */
public final class TransferCellUI extends AbsCellUI<TransferState> {
    public static final C572660MRh Companion = new Object() { // from class: X.0MRh
    };
    public DmtTextView amountTv;
    public View bgCover;
    public TransferContent content;
    public Message currentMessage;
    public DmtTextView hintTv;
    public RemoteImageView iconIv;
    public boolean isSelfMessage;
    public DuxTextView transferLabel;
    public DmtTextView transferTag;
    public View unableStateBg;
    public final Lazy messageHandle$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 554));
    public String uid = "";
    public final C0MZ8 alphaAnimTouchHandle = new C0MZ8();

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

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        EventBusWrapper.register(this);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        EventBusWrapper.unregister(this);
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
    public final void onTransferMsgUpdate(C504670Jjy event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (Intrinsics.areEqual(event.LIZ, getCurrentMessage().getUuid())) {
            TransferContent transferContent = this.content;
            if ((transferContent instanceof TransferContent) && transferContent != null) {
                updateTransfer(getCurrentMessage(), transferContent);
            }
        }
    }

    private final void initViewRefs(View view) {
        this.bgCover = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.fam);
        this.iconIv = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.icon_iv);
        this.amountTv = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.alk);
        this.hintTv = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.kod);
        this.unableStateBg = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._3r3_res_0x7f0ac135);
        this.transferLabel = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.gci);
        this.transferTag = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0qr_res_0x7f0aae07);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onViewCreated(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onViewCreated(parent);
        if (getMHolderContext().getContentView() != null) {
            View contentView = getMHolderContext().getContentView();
            Intrinsics.checkNotNull(contentView);
            initViewRefs(contentView);
        } else {
            initViewRefs(getItemView());
        }
        getMHolderContext().LIZIZ(this.alphaAnimTouchHandle);
        InterfaceC581950MlK mHolderContext = getMHolderContext();
        C0MFG c0mfg = C0MFH.m1;
        ALambdaS950S0100000_13 aLambdaS950S0100000_13 = new ALambdaS950S0100000_13(this, 65);
        c0mfg.getClass();
        mHolderContext.LIZLLL(C0MFG.LIZ(aLambdaS950S0100000_13));
    }

    private final void modifyColorAlpha(Integer num) {
        if (num != null && num.intValue() == 0) {
            for (TextView textView : CollectionsKt__CollectionsKt.listOf((Object[]) new AppCompatTextView[]{this.amountTv, this.transferTag, this.transferLabel, this.hintTv})) {
                if (textView != null) {
                    textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView.getContext(), R.color.ConstTextInverse));
                }
            }
            RemoteImageView remoteImageView = this.iconIv;
            if (remoteImageView != null) {
                remoteImageView.setColorFilter(Color.argb(255, 255, 231, 205), PorterDuff.Mode.SRC_ATOP);
                return;
            }
            return;
        }
        for (TextView textView2 : CollectionsKt__CollectionsKt.listOf((Object[]) new AppCompatTextView[]{this.amountTv, this.transferTag, this.transferLabel, this.hintTv})) {
            if (textView2 != null) {
                textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView2.getContext(), R.color.__res_0x7f060ea0));
            }
        }
        if (C1865790yXm.LJIILJJIL()) {
            RemoteImageView remoteImageView2 = this.iconIv;
            if (remoteImageView2 != null) {
                remoteImageView2.setColorFilter(Color.argb(255, 162, MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO, 132), PorterDuff.Mode.SRC_ATOP);
                return;
            }
            return;
        }
        RemoteImageView remoteImageView3 = this.iconIv;
        if (remoteImageView3 == null) {
            return;
        }
        remoteImageView3.setColorFilter(Color.argb(153, 255, 231, 205), PorterDuff.Mode.SRC_ATOP);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d19f0, itemView, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    private final void updateTransfer(Message message, TransferContent transferContent) {
        Map<String, String> localExt = message.getLocalExt();
        Map<String, String> ext = message.getExt();
        int transferType = transferContent.getTransferType();
        String str = ext.get("a:trans_status");
        String str2 = localExt.get("a:trans_status");
        if (str == null || TextUtils.equals(str, "0")) {
            str = str2;
        }
        DmtTextView dmtTextView = this.amountTv;
        if (dmtTextView != null) {
            RedPacketUtils redPacketUtils = RedPacketUtils.LIZ;
            Long lValueOf = Long.valueOf(transferContent.getAmount());
            redPacketUtils.getClass();
            dmtTextView.setText(RedPacketUtils.LIZJ(lValueOf));
        }
        if (transferType == 1) {
            RemoteImageView remoteImageView = this.iconIv;
            if (remoteImageView != null) {
                remoteImageView.setActualImageResource(R.drawable.im_ic_transfer_received);
            }
            DmtTextView dmtTextView2 = this.hintTv;
            if (dmtTextView2 != null) {
                dmtTextView2.setText(getItemView().getContext().getString(R.string.__res_0x7f114c30));
            }
            modifyColorAlpha(null);
            View view = this.bgCover;
            if (view != null) {
                view.setBackgroundResource(R.drawable.im_bg_transfer_msg_mask);
            }
            View view2 = this.unableStateBg;
            if (view2 != null) {
                view2.setVisibility(0);
                return;
            }
            return;
        }
        if (TextUtils.equals(str, ProfileManager.VERSION)) {
            RemoteImageView remoteImageView2 = this.iconIv;
            if (remoteImageView2 != null) {
                remoteImageView2.setActualImageResource(R.drawable.im_ic_transfer_received);
            }
            DmtTextView dmtTextView3 = this.hintTv;
            if (dmtTextView3 != null) {
                dmtTextView3.setText(getItemView().getContext().getString(R.string.__res_0x7f114c2d));
            }
            modifyColorAlpha(null);
            View view3 = this.bgCover;
            if (view3 != null) {
                view3.setBackgroundResource(R.drawable.im_bg_transfer_msg_mask);
            }
            View view4 = this.unableStateBg;
            if (view4 == null) {
                return;
            }
            view4.setVisibility(0);
            return;
        }
        if (transferType == 2) {
            RemoteImageView remoteImageView3 = this.iconIv;
            if (remoteImageView3 != null) {
                remoteImageView3.setActualImageResource(R.drawable.im_ic_transfer_return);
            }
            DmtTextView dmtTextView4 = this.hintTv;
            if (dmtTextView4 != null) {
                dmtTextView4.setText(getItemView().getContext().getString(R.string.__res_0x7f114c31));
            }
            modifyColorAlpha(null);
            View view5 = this.bgCover;
            if (view5 != null) {
                view5.setBackgroundResource(R.drawable.im_bg_transfer_msg_mask);
            }
            View view6 = this.unableStateBg;
            if (view6 == null) {
                return;
            }
            view6.setVisibility(0);
            return;
        }
        if (TextUtils.equals(str, "2")) {
            RemoteImageView remoteImageView4 = this.iconIv;
            if (remoteImageView4 != null) {
                remoteImageView4.setActualImageResource(R.drawable.im_ic_transfer_return);
            }
            DmtTextView dmtTextView5 = this.hintTv;
            if (dmtTextView5 != null) {
                dmtTextView5.setText(getItemView().getContext().getString(R.string.__res_0x7f114c2e));
            }
            modifyColorAlpha(null);
            View view7 = this.bgCover;
            if (view7 != null) {
                view7.setBackgroundResource(R.drawable.im_bg_transfer_msg_mask);
            }
            View view8 = this.unableStateBg;
            if (view8 == null) {
                return;
            }
            view8.setVisibility(0);
            return;
        }
        if (!TextUtils.equals(str, "3") && !TextUtils.equals(str2, "3")) {
            if (transferType != 0) {
                return;
            }
            RemoteImageView remoteImageView5 = this.iconIv;
            if (remoteImageView5 != null) {
                remoteImageView5.setActualImageResource(R.drawable.im_ic_transfer_wait_receive);
            }
            DmtTextView dmtTextView6 = this.hintTv;
            if (dmtTextView6 != null) {
                dmtTextView6.setText(transferContent.getHint());
            }
            modifyColorAlpha(0);
            View view9 = this.bgCover;
            if (view9 != null) {
                view9.setBackgroundResource(R.drawable.im_bg_transfer_msg);
            }
            View view10 = this.unableStateBg;
            if (view10 == null) {
                return;
            }
            view10.setVisibility(8);
            return;
        }
        RemoteImageView remoteImageView6 = this.iconIv;
        if (remoteImageView6 != null) {
            remoteImageView6.setActualImageResource(R.drawable.im_ic_transfer_over_due_new);
        }
        DmtTextView dmtTextView7 = this.hintTv;
        if (dmtTextView7 != null) {
            dmtTextView7.setText(getItemView().getContext().getString(R.string.__res_0x7f114c2f));
        }
        modifyColorAlpha(null);
        View view11 = this.bgCover;
        if (view11 != null) {
            view11.setBackgroundResource(R.drawable.im_bg_transfer_msg_mask);
        }
        View view12 = this.unableStateBg;
        if (view12 == null) {
            return;
        }
        view12.setVisibility(0);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((TransferState) c05i4, i, (List<? extends Object>) list);
    }

    public void onBindState(TransferState state, int i, List<? extends Object> payloads) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        Message msg$aweme_fund_impl_release = state.getMsg$aweme_fund_impl_release();
        Intrinsics.checkNotNull(msg$aweme_fund_impl_release);
        setCurrentMessage(msg$aweme_fund_impl_release);
        this.content = state.getContent$aweme_fund_impl_release();
        this.isSelfMessage = getCurrentMessage().isSelf();
        this.uid = String.valueOf(getCurrentMessage().getSender());
        TransferContent transferContent = this.content;
        if (transferContent != null) {
            updateTransfer(getCurrentMessage(), transferContent);
        }
    }
}
