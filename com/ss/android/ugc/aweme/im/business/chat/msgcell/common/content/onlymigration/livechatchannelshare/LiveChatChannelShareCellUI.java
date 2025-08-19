package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.livechatchannelshare;

import X.C05I4;
import X.C0MFG;
import X.C0MFH;
import X.C0MVT;
import X.C555440Ljf;
import X.InterfaceC581950MlK;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.im.core.model.Message;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.LiveChannelShareContent;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.utils.MessageCellStyleHelper;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.ALambdaS950S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class LiveChatChannelShareCellUI extends AbsCellUI<LiveChatChannelShareState> {
    public static final C0MVT Companion = new Object() { // from class: X.0MVT
    };
    public LiveChannelShareContent content;
    public LiveChannelShareContent currentContent;
    public Message currentMessage;
    public boolean isSelfMessage;
    public final Lazy tvTitle$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 349));
    public final Lazy tvHint$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 348));
    public final Lazy ivPlaceHolder$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 347));

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.c_b_res_0x7f0a1945;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void unBind() {
        super.unBind();
    }

    private final SmartImageView getIvPlaceHolder() {
        return (SmartImageView) this.ivPlaceHolder$delegate.getValue();
    }

    private final IMUser getMMine() {
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null) {
            return cellInteractLIZ.y;
        }
        return null;
    }

    private final DmtTextView getTvHint() {
        return (DmtTextView) this.tvHint$delegate.getValue();
    }

    private final DmtTextView getTvTitle() {
        return (DmtTextView) this.tvTitle$delegate.getValue();
    }

    public final Message getCurrentMessage() {
        Message message = this.currentMessage;
        if (message != null) {
            return message;
        }
        Intrinsics.throwUninitializedPropertyAccessException("currentMessage");
        return null;
    }

    private final SessionInfo getMSessionInfo() {
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null) {
            return cellInteractLIZ.LJJJJIZL(LiveChatChannelShareCellLogic.class);
        }
        return null;
    }

    public final void setCurrentMessage(Message message) {
        Intrinsics.checkNotNullParameter(message, "<set-?>");
        this.currentMessage = message;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onViewCreated(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onViewCreated(parent);
    }

    private final void updateContentBg(Message message) {
        View contentView = getMHolderContext().getContentView();
        if (contentView != null) {
            contentView.setBackgroundResource(MessageCellStyleHelper.LIZ(message.isSelf()).LJIIJ);
        }
    }

    private final void checkButtonState(int i) {
        String subTitle;
        if (i != 0) {
            if (i != 1) {
                C555440Ljf c555440Ljf = new C555440Ljf(getIvPlaceHolder());
                c555440Ljf.LIZ.LJ = R.drawable.im_share_web_link;
                c555440Ljf.LIZ("cause_LiveChatChannelShareViewHolder2");
                ImFrescoHelper.loadFresco(c555440Ljf.LIZ);
                DmtTextView tvHint = getTvHint();
                if (tvHint != null) {
                    tvHint.setVisibility(8);
                }
                DmtTextView tvTitle = getTvTitle();
                if (tvTitle != null) {
                    tvTitle.setText(R.string.__res_0x7f1143d4);
                }
                DmtTextView tvTitle2 = getTvTitle();
                if (tvTitle2 != null) {
                    tvTitle2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getItemView().getResources(), R.color.__res_0x7f060198));
                    return;
                }
                return;
            }
            DmtTextView tvHint2 = getTvHint();
            if (tvHint2 != null) {
                tvHint2.setVisibility(0);
            }
            DmtTextView tvTitle3 = getTvTitle();
            if (tvTitle3 != null) {
                tvTitle3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getItemView().getResources(), R.color.__res_0x7f060198));
            }
            DmtTextView tvHint3 = getTvHint();
            if (tvHint3 != null) {
                tvHint3.setText(R.string.__res_0x7f114d89);
            }
            DmtTextView tvHint4 = getTvHint();
            if (tvHint4 == null) {
                return;
            }
            tvHint4.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getItemView().getResources(), R.color.__res_0x7f060187));
            return;
        }
        DmtTextView tvHint5 = getTvHint();
        if (tvHint5 != null) {
            tvHint5.setVisibility(0);
        }
        DmtTextView tvTitle4 = getTvTitle();
        if (tvTitle4 != null) {
            tvTitle4.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getItemView().getResources(), R.color.TextPrimary));
        }
        DmtTextView tvHint6 = getTvHint();
        if (tvHint6 != null) {
            LiveChannelShareContent liveChannelShareContent = this.currentContent;
            if (liveChannelShareContent != null) {
                subTitle = liveChannelShareContent.getSubTitle();
            } else {
                subTitle = null;
            }
            tvHint6.setText(subTitle);
        }
        DmtTextView tvHint7 = getTvHint();
        if (tvHint7 == null) {
            return;
        }
        tvHint7.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getItemView().getResources(), R.color.__res_0x7f060198));
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d196d, itemView, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((LiveChatChannelShareState) c05i4, i, (List<? extends Object>) list);
    }

    public void onBindState(LiveChatChannelShareState state, int i, List<? extends Object> payloads) {
        int roomStatus;
        String coverUrl;
        String title;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        Message msg$im_chatroom_base_release = state.getMsg$im_chatroom_base_release();
        Intrinsics.checkNotNull(msg$im_chatroom_base_release);
        setCurrentMessage(msg$im_chatroom_base_release);
        this.content = state.getContent$im_chatroom_base_release();
        this.isSelfMessage = getCurrentMessage().isSelf();
        updateContentBg(getCurrentMessage());
        this.currentContent = this.content;
        DmtTextView tvTitle = getTvTitle();
        String subTitle = null;
        if (tvTitle != null) {
            LiveChannelShareContent liveChannelShareContent = this.currentContent;
            if (liveChannelShareContent != null) {
                title = liveChannelShareContent.getTitle();
            } else {
                title = null;
            }
            tvTitle.setText(title);
        }
        DmtTextView tvHint = getTvHint();
        if (tvHint != null) {
            LiveChannelShareContent liveChannelShareContent2 = this.currentContent;
            if (liveChannelShareContent2 != null) {
                subTitle = liveChannelShareContent2.getSubTitle();
            }
            tvHint.setText(subTitle);
        }
        LiveChannelShareContent liveChannelShareContent3 = this.currentContent;
        if (liveChannelShareContent3 != null && (coverUrl = liveChannelShareContent3.getCoverUrl()) != null) {
            C555440Ljf c555440Ljf = new C555440Ljf(getIvPlaceHolder());
            c555440Ljf.LIZ.LIZLLL = coverUrl;
            c555440Ljf.LIZ("cause_LiveChatChannelShareViewHolder");
            ImFrescoHelper.loadFresco(c555440Ljf.LIZ);
        }
        InterfaceC581950MlK mHolderContext = getMHolderContext();
        C0MFG c0mfg = C0MFH.m1;
        ALambdaS950S0100000_13 aLambdaS950S0100000_13 = new ALambdaS950S0100000_13(this, 32);
        c0mfg.getClass();
        mHolderContext.LIZLLL(C0MFG.LIZ(aLambdaS950S0100000_13));
        LiveChannelShareContent liveChannelShareContent4 = this.currentContent;
        if (liveChannelShareContent4 != null) {
            roomStatus = liveChannelShareContent4.getRoomStatus();
        } else {
            roomStatus = 0;
        }
        checkButtonState(roomStatus);
    }
}
