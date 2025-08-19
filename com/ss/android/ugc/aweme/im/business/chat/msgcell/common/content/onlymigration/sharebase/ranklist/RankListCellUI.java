package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.ranklist;

import X.C05I4;
import X.C0MFH;
import X.C1866710yZG;
import X.C2234501CQz;
import X.C555440Ljf;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.im.core.model.Message;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.ShareBaseCellState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.ShareBaseCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.ranklist.RankListCellUI;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareRankingListContent;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class RankListCellUI extends ShareBaseCellUI<RankListState> {
    public ShareRankingListContent currentContent;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.ShareBaseCellUI, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.c_b_res_0x7f0a1945;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.ShareBaseCellUI, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onViewCreated(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onViewCreated(parent);
        getMHolderContext().LIZLLL(new C0MFH() { // from class: X.0Lrd
            @Override // X.C0MFH
            public final void LJI(View view, SessionInfo sessionInfo) {
                int i;
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
                RankListCellUI rankListCellUI = this.a;
                ShareRankingListContent shareRankingListContent = rankListCellUI.currentContent;
                if (shareRankingListContent != null) {
                    int type = shareRankingListContent.getType();
                    if (type != 2301) {
                        if (type != 1802) {
                            if (type != 1803) {
                                i = 0;
                            } else {
                                i = 2;
                            }
                        } else {
                            i = 1;
                        }
                    } else {
                        i = 3;
                    }
                    PlatformAbility platformAbility = PlatformAbility.LIZIZ;
                    if (!platformAbility.getLegacy().LJIIJJI()) {
                        C1745020vOz.LIZIZ(view.getContext(), R.string.__res_0x7f118c16, 1, 8);
                        return;
                    }
                    Intent intent = new Intent();
                    intent.putExtra("type", String.valueOf(i));
                    InterfaceC560390Lre hotspotFeed = platformAbility.getHotspotFeed();
                    Context context = view.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    hotspotFeed.launchTrendingBoard(context, intent);
                    rankListCellUI.hotSearchIcon(shareRankingListContent, sessionInfo.getSingleChatFromUserId(), sessionInfo.getConversationId(), true);
                }
            }
        });
        getMHolderContext().LIZIZ(getAlphaAnimTouchHandle());
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.ShareBaseCellUI, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewLIZIZ = C2234501CQz.LIZIZ(context, R.layout.__res_0x7f0d19c9, itemView, false, -1);
        Intrinsics.checkNotNullExpressionValue(viewLIZIZ, "getView(...)");
        return viewLIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.ShareBaseCellUI
    public /* bridge */ /* synthetic */ void onBindState(ShareBaseCellState shareBaseCellState, int i, List list) throws Resources.NotFoundException {
        onBindState((RankListState) shareBaseCellState, i, (List<? extends Object>) list);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.ShareBaseCellUI, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) throws Resources.NotFoundException {
        onBindState((RankListState) c05i4, i, (List<? extends Object>) list);
    }

    public void onBindState(RankListState state, int i, List<? extends Object> payloads) throws Resources.NotFoundException {
        int i2;
        String string;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        super.onBindState((RankListCellUI) state, i, payloads);
        setCurrentMessage(state.getMsg());
        ShareRankingListContent content = state.getContent();
        this.currentContent = content;
        if (content != null) {
            int type = content.getType();
            if (type != 2301) {
                switch (type) {
                    case 1801:
                        DmtTextView titleView = getTitleView();
                        if (titleView != null) {
                            titleView.setText(R.string.__res_0x7f114a6e);
                        }
                        i2 = R.drawable.im_share_rank_list_word;
                        break;
                    case 1802:
                        DmtTextView titleView2 = getTitleView();
                        if (titleView2 != null) {
                            titleView2.setText(R.string.__res_0x7f114a6d);
                        }
                        i2 = R.drawable.im_share_rank_list_video;
                        break;
                    case 1803:
                        DmtTextView titleView3 = getTitleView();
                        if (titleView3 != null) {
                            titleView3.setText(R.string.__res_0x7f114a6c);
                        }
                        i2 = R.drawable.im_share_rank_list_music;
                        break;
                }
            } else {
                DmtTextView titleView4 = getTitleView();
                if (titleView4 != null) {
                    titleView4.setText(R.string.__res_0x7f114a6b);
                }
                i2 = R.drawable.im_share_rank_list_harmony;
            }
            C555440Ljf c555440Ljf = new C555440Ljf(getIconView());
            c555440Ljf.LIZ.LJ = i2;
            c555440Ljf.LIZ("cause_RankListViewHolder");
            ImFrescoHelper.loadFresco(c555440Ljf.LIZ);
            DmtTextView descView = getDescView();
            if (descView != null) {
                descView.setVisibility(0);
            }
            DmtTextView descView2 = getDescView();
            if (descView2 != null) {
                String string2 = getItemView().getContext().getResources().getString(R.string.__res_0x7f11470f);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                String str = String.format(string2, Arrays.copyOf(new Object[]{content.getLastUpdateTime()}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                descView2.setText(str);
            }
            DmtTextView tagView = getTagView();
            if (tagView != null) {
                tagView.setText(R.string.__res_0x7f11470e);
            }
            Message currentMessage = getCurrentMessage();
            String conversationId = null;
            if (currentMessage != null) {
                string = Long.valueOf(currentMessage.getSender()).toString();
            } else {
                string = null;
            }
            Message currentMessage2 = getCurrentMessage();
            if (currentMessage2 != null) {
                conversationId = currentMessage2.getConversationId();
            }
            hotSearchIcon(content, string, conversationId, false);
        }
    }

    public final void hotSearchIcon(ShareRankingListContent shareRankingListContent, String str, String str2, boolean z) {
        String str3;
        if (shareRankingListContent != null) {
            HashMap map = new HashMap();
            if (str == null) {
                str = "";
            }
            map.put("to_user_id", str);
            if (str2 == null) {
                str2 = "";
            }
            map.put("conversation_id", str2);
            map.put("enter_from", "chat");
            if (z) {
                str3 = "click";
            } else {
                str3 = "show";
            }
            map.put("action_type", str3);
            C1866710yZG.LJFF("hot_search_icon", map);
        }
    }
}
