package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.shareemojiresource;

import X.C05I4;
import X.C0MFH;
import X.C2234501CQz;
import X.C555440Ljf;
import X.C573730MVk;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.emoji.mob.EmojiBusinessMobHelper;
import com.ss.android.ugc.aweme.emoji.service.EmojiServiceProxy;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.ShareBaseCellState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.ShareBaseCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.shareemojiresource.ShareEmojiResourceCellUI;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareEmojiResourceContent;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class ShareEmojiResourceCellUI extends ShareBaseCellUI<ShareEmojiResourceState> {
    public final C573730MVk contentClickListener = new C0MFH() { // from class: X.0MVk
        @Override // X.C0MFH
        public final void LJI(View view, SessionInfo sessionInfo) {
            String str;
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
            ShareEmojiResourceCellUI shareEmojiResourceCellUI = this.a;
            ShareEmojiResourceContent shareEmojiResourceContent = shareEmojiResourceCellUI.currentContent;
            if (shareEmojiResourceContent != null) {
                if (sessionInfo.isGroupChat()) {
                    str = "group";
                } else {
                    str = "private";
                }
                EmojiServiceProxy.get().LJIILL();
                C1740810vIC c1740810vIC = C1740810vIC.LIZ;
                Context context = shareEmojiResourceCellUI.getItemView().getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                c1740810vIC.LIZJ(context, str, shareEmojiResourceContent.getResourceId(), null);
                EmojiBusinessMobHelper.LIZJ(shareEmojiResourceContent.getResourceId(), "chat", "emoji_card", str, true);
            }
        }
    };
    public ShareEmojiResourceContent currentContent;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.ShareBaseCellUI, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.c_b_res_0x7f0a1945;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.ShareBaseCellUI, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onViewCreated(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onViewCreated(parent);
        getMHolderContext().LIZIZ(getAlphaAnimTouchHandle());
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.ShareBaseCellUI, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewLIZIZ = C2234501CQz.LIZIZ(context, R.layout.__res_0x7f0d19c7, itemView, false, -1);
        Intrinsics.checkNotNullExpressionValue(viewLIZIZ, "getView(...)");
        return viewLIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.ShareBaseCellUI, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((ShareEmojiResourceState) c05i4, i, (List<? extends Object>) list);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.ShareBaseCellUI
    public /* bridge */ /* synthetic */ void onBindState(ShareBaseCellState shareBaseCellState, int i, List list) {
        onBindState((ShareEmojiResourceState) shareBaseCellState, i, (List<? extends Object>) list);
    }

    public void onBindState(ShareEmojiResourceState state, int i, List<? extends Object> payloads) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        super.onBindState((ShareEmojiResourceCellUI) state, i, payloads);
        setCurrentMessage(state.getMsg());
        this.currentContent = state.getContent();
        ShareEmojiResourceContent content = state.getContent();
        if (content != null) {
            DmtTextView titleView = getTitleView();
            if (titleView != null) {
                titleView.setText(content.getTitle());
            }
            DmtTextView descView = getDescView();
            if (descView != null) {
                descView.setVisibility(0);
            }
            DmtTextView descView2 = getDescView();
            if (descView2 != null) {
                descView2.setText(content.getDesc());
            }
            C555440Ljf c555440Ljf = new C555440Ljf(getIconView());
            c555440Ljf.LIZ.LIZLLL = content.getCoverUrl();
            c555440Ljf.LIZ("cause_ShareEmojiResourceViewHolder");
            ImFrescoHelper.loadFresco(c555440Ljf.LIZ);
            getMHolderContext().LIZLLL(this.contentClickListener);
        }
    }
}
