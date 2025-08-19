package com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.redpacketfacetoface;

import X.C05I4;
import X.C0MXR;
import X.C1703890uKe;
import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.baseredpacketnewstyle.BaseRedPacketNewStyleCellUI;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.baseredpacketnewstyle.BaseRedPacketNewStyleState;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseRedPacketContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.RedPacketFaceToFaceContent;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class RedPacketFaceToFaceCellUI extends BaseRedPacketNewStyleCellUI<RedPacketFaceToFaceState> {
    public String bottomTitleText;
    public RedPacketFaceToFaceContent content;
    public boolean isSelfMessage;
    public C1703890uKe itemData;

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.baseredpacketnewstyle.BaseRedPacketNewStyleCellUI, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.c_b_res_0x7f0a1945;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.baseredpacketnewstyle.BaseRedPacketNewStyleCellUI
    public int openRedPacketNormalIcon() {
        return R.drawable.im_msg_red_packet_open_spring;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.baseredpacketnewstyle.BaseRedPacketNewStyleCellUI, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.baseredpacketnewstyle.BaseRedPacketNewStyleCellUI, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.baseredpacketnewstyle.BaseRedPacketNewStyleCellUI, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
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

    private final C1703890uKe getItem() {
        C0MXR<?> c0mxr;
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null) {
            c0mxr = cellInteractLIZ.b;
        } else {
            c0mxr = null;
        }
        Intrinsics.checkNotNull(c0mxr, "null cannot be cast to non-null type com.ss.android.ugc.aweme.fund.redpacket.card.RedPacketFaceToFaceData");
        return (C1703890uKe) c0mxr;
    }

    private final SessionInfo getMSessionInfo() {
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null) {
            return cellInteractLIZ.LJJJJIZL(RedPacketFaceToFaceCellLogic.class);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.baseredpacketnewstyle.BaseRedPacketNewStyleCellUI
    public void froceDetailWordText() {
        RedPacketFaceToFaceContent redPacketFaceToFaceContent = this.content;
        String bottomTitle = null;
        if ((redPacketFaceToFaceContent instanceof RedPacketFaceToFaceContent) && redPacketFaceToFaceContent != null) {
            bottomTitle = redPacketFaceToFaceContent.getBottomTitle();
        }
        this.bottomTitleText = bottomTitle;
        if (IMExtensionsKt.isNonNullOrEmpty(bottomTitle)) {
            DmtTextView redPacketStatusTv = getRedPacketStatusTv();
            if (redPacketStatusTv != null) {
                redPacketStatusTv.setText(this.bottomTitleText);
                return;
            }
            return;
        }
        DmtTextView redPacketStatusTv2 = getRedPacketStatusTv();
        if (redPacketStatusTv2 == null) {
            return;
        }
        redPacketStatusTv2.setText(R.string.__res_0x7f1147df);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.baseredpacketnewstyle.BaseRedPacketNewStyleCellUI, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onSetClickListener(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onSetClickListener(parent);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.baseredpacketnewstyle.BaseRedPacketNewStyleCellUI, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onViewCreated(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onViewCreated(parent);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.baseredpacketnewstyle.BaseRedPacketNewStyleCellUI, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d19a2, itemView, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.baseredpacketnewstyle.BaseRedPacketNewStyleCellUI
    public void updateRedPacket(Message message, BaseRedPacketContent content) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(content, "content");
        super.updateRedPacket(message, content);
        DmtTextView subTitleTv = getSubTitleTv();
        if (subTitleTv != null) {
            subTitleTv.setVisibility(8);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.baseredpacketnewstyle.BaseRedPacketNewStyleCellUI
    public /* bridge */ /* synthetic */ void onBindState(BaseRedPacketNewStyleState baseRedPacketNewStyleState, int i, List list) throws Resources.NotFoundException {
        onBindState((RedPacketFaceToFaceState) baseRedPacketNewStyleState, i, (List<? extends Object>) list);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.baseredpacketnewstyle.BaseRedPacketNewStyleCellUI, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) throws Resources.NotFoundException {
        onBindState((RedPacketFaceToFaceState) c05i4, i, (List<? extends Object>) list);
    }

    public void onBindState(RedPacketFaceToFaceState state, int i, List<? extends Object> payloads) throws Resources.NotFoundException {
        Object obj;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        super.onBindState((RedPacketFaceToFaceCellUI) state, i, payloads);
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        C1703890uKe c1703890uKe = null;
        if (cellInteractLIZ != null) {
            obj = cellInteractLIZ.b;
        } else {
            obj = null;
        }
        if (obj instanceof C1703890uKe) {
            c1703890uKe = (C1703890uKe) obj;
        }
        this.itemData = c1703890uKe;
        Message msg = state.getMsg();
        Intrinsics.checkNotNull(msg);
        setCurrentMessage(msg);
        this.content = state.getContent();
        this.isSelfMessage = getCurrentMessage().isSelf();
    }
}
