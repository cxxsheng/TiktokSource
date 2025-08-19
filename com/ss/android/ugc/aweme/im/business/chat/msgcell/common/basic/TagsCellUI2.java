package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic;

import X.C05I4;
import X.C1712550uYc;
import X.C1712560uYd;
import X.C1748690vUu;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bd.im.model.group.tag.UserTagModel;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.StubCellUI;
import com.ss.android.ugc.aweme.im.sdk.group.tag.GroupMemberTagContainer;
import com.ss.android.ugc.aweme.im.sdk.group.tag.GroupMemberTagView;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class TagsCellUI2 extends StubCellUI<TagsState2> {
    public TextView roleTagTv;
    public GroupMemberTagContainer tagContainer;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.k___res_0x7f0a4cb3;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.StubCellUI
    public int getStubLayoutRes() {
        return R.layout.__res_0x7f0d16cd;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.StubCellUI
    public void onStubViewCreated() {
        this.roleTagTv = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMMyView(), R.id.wex);
        this.tagContainer = (GroupMemberTagContainer) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMMyView(), R.id.k90);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onAttachedToWindow() {
        List<UserTagModel> commonMemberTagModel;
        CellInteract cellInteractLIZ;
        TagsCellLogic2 tagsCellLogic2;
        GroupMemberTagContainer groupMemberTagContainer;
        super.onAttachedToWindow();
        TagsState2 tagsState2 = (TagsState2) getMState();
        if (tagsState2 != null && tagsState2.getTotalShow()) {
            TagsState2 tagsState22 = (TagsState2) getMState();
            if (tagsState22 != null) {
                commonMemberTagModel = tagsState22.getCommonMemberTagModel();
            } else {
                commonMemberTagModel = null;
            }
            if (C1748690vUu.LIZIZ(commonMemberTagModel) && (cellInteractLIZ = getMHolderContext().LIZ()) != null && (tagsCellLogic2 = (TagsCellLogic2) cellInteractLIZ.LJIJI(TagsCellLogic2.class)) != null && tagsCellLogic2.needReportShow() && (groupMemberTagContainer = this.tagContainer) != null) {
                groupMemberTagContainer.LIZJ();
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((TagsState2) c05i4, i, (List<? extends Object>) list);
    }

    public void onBindState(TagsState2 state, int i, List<? extends Object> payloads) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if (state.getTotalShow()) {
            inflate();
            String roleTagText = state.getRoleTagText();
            if (roleTagText != null) {
                TextView textView = this.roleTagTv;
                if (textView != null) {
                    textView.setVisibility(0);
                }
                TextView textView2 = this.roleTagTv;
                if (textView2 != null) {
                    textView2.setText(roleTagText);
                }
            } else {
                TextView textView3 = this.roleTagTv;
                if (textView3 != null) {
                    textView3.setVisibility(8);
                }
            }
            if (C1748690vUu.LIZIZ(state.getCommonMemberTagModel())) {
                GroupMemberTagContainer groupMemberTagContainer = this.tagContainer;
                if (groupMemberTagContainer != null) {
                    groupMemberTagContainer.setVisibility(0);
                }
                GroupMemberTagContainer groupMemberTagContainer2 = this.tagContainer;
                if (groupMemberTagContainer2 != null) {
                    List<UserTagModel> commonMemberTagModel = state.getCommonMemberTagModel();
                    C1712560uYd c1712560uYd = new C1712560uYd();
                    c1712560uYd.LIZIZ(GroupMemberTagView.d);
                    c1712560uYd.LIZ.LIZJ = true;
                    String conversationId = state.getConversationId();
                    if (conversationId == null) {
                        conversationId = "";
                    }
                    c1712560uYd.LIZ.LIZLLL = conversationId;
                    c1712560uYd.LIZ.LJ = state.getMember();
                    C1712550uYc c1712550uYc = c1712560uYd.LIZ;
                    c1712550uYc.LJFF = "chat";
                    groupMemberTagContainer2.LIZ(commonMemberTagModel, c1712550uYc);
                    return;
                }
                return;
            }
            GroupMemberTagContainer groupMemberTagContainer3 = this.tagContainer;
            if (groupMemberTagContainer3 == null) {
                return;
            }
            groupMemberTagContainer3.setVisibility(8);
            return;
        }
        GroupMemberTagContainer groupMemberTagContainer4 = this.tagContainer;
        if (groupMemberTagContainer4 != null) {
            groupMemberTagContainer4.setVisibility(8);
        }
        TextView textView4 = this.roleTagTv;
        if (textView4 == null) {
            return;
        }
        textView4.setVisibility(8);
    }
}
