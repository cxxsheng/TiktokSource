package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.groupinvite;

import X.C0MFH;
import X.C0MXR;
import X.C0MXW;
import X.C1704980uMP;
import X.C1754270vdu;
import X.C579040Mgd;
import com.bd.im.model.group.join.GroupInviteCardInfo;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.InjectionViewModelKt;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.MessageCardRequestManager;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.sharesimplebase.ShareAvatarBaseCellLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.GroupInviteContent;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS236S0300000_13;
import kotlin.jvm.internal.ALambdaS486S0200000_13;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes6.dex */
public final class GroupInviteAvatarCellLogic extends ShareAvatarBaseCellLogic {
    public final Function0<Unit> attachReportListener;
    public final GroupInviteContent content;
    public final C579040Mgd contentClick;
    public final MessageCardRequestManager messageCardRequestManager;
    public final C1704980uMP<C0MXR<? extends BaseContent>> params;

    public final C1704980uMP<C0MXR<? extends BaseContent>> getParams() {
        return this.params;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v9, types: [T, com.ss.android.ugc.aweme.base.model.UrlModel] */
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic, X.InterfaceC1710700uVd
    public void asyncUpdateState() {
        UrlModel groupIcon;
        List<String> urlList;
        super.asyncUpdateState();
        GroupInviteCardInfo groupInviteCardInfo = this.content.getGroupInviteCardInfo();
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        if (groupInviteCardInfo != null) {
            if (groupInviteCardInfo.getGroupIcon() != null && (groupIcon = groupInviteCardInfo.getGroupIcon()) != null && (urlList = groupIcon.getUrlList()) != null && (!urlList.isEmpty())) {
                objectRef2.element = groupInviteCardInfo.getGroupIcon();
            } else {
                objectRef.element = C1754270vdu.LIZLLL().LJJIIJ(getConversation());
            }
        }
        setState(new ALambdaS236S0300000_13(objectRef, (Ref.ObjectRef<String>) objectRef2, (Ref.ObjectRef<UrlModel>) this, (GroupInviteAvatarCellLogic) 14));
    }

    public final String getCreateType(String str) {
        return ConversationExtKt.LJJJZ(str);
    }

    public final String getGroupApplyMethod(Integer num) {
        if (num != null) {
            if (num.intValue() == 0) {
                return "click_group_invite_card";
            }
            if (num.intValue() == 10) {
                return "click_group_share_card";
            }
            return null;
        }
        return null;
    }

    public final int getSourceType(Integer num) {
        if (num != null) {
            if (num.intValue() == 0) {
                return 5;
            }
            if (num.intValue() == 10) {
                return 63;
            }
            return 0;
        }
        return 0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.0Mgd] */
    public GroupInviteAvatarCellLogic(C1704980uMP<? extends C0MXR<? extends BaseContent>> params) {
        super(params);
        Intrinsics.checkNotNullParameter(params, "params");
        this.params = params;
        T t2 = getSplitData().LIZIZ;
        Intrinsics.checkNotNull(t2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.model.GroupInviteContent");
        this.content = (GroupInviteContent) t2;
        this.messageCardRequestManager = (MessageCardRequestManager) InjectionViewModelKt.LIZIZ(getContext(), "message_card_request_manager");
        this.contentClick = new C0MFH() { // from class: X.0Mgd
            /* JADX WARN: Removed duplicated region for block: B:100:0x0287  */
            /* JADX WARN: Removed duplicated region for block: B:118:0x02f7  */
            /* JADX WARN: Removed duplicated region for block: B:128:0x031b  */
            /* JADX WARN: Removed duplicated region for block: B:131:0x0325  */
            /* JADX WARN: Removed duplicated region for block: B:133:0x032b  */
            /* JADX WARN: Removed duplicated region for block: B:134:0x032e  */
            /* JADX WARN: Removed duplicated region for block: B:135:0x0331  */
            /* JADX WARN: Removed duplicated region for block: B:136:0x0334  */
            /* JADX WARN: Removed duplicated region for block: B:146:? A[RETURN, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:50:0x014d  */
            /* JADX WARN: Removed duplicated region for block: B:51:0x0150  */
            /* JADX WARN: Removed duplicated region for block: B:79:0x01eb  */
            /* JADX WARN: Removed duplicated region for block: B:82:0x0206  */
            /* JADX WARN: Removed duplicated region for block: B:85:0x0218  */
            /* JADX WARN: Removed duplicated region for block: B:88:0x022e  */
            /* JADX WARN: Removed duplicated region for block: B:91:0x0240  */
            /* JADX WARN: Removed duplicated region for block: B:97:0x0278  */
            @Override // X.C0MFH
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LJI(android.view.View r18, com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r19) throws org.json.JSONException {
                /*
                    Method dump skipped, instructions count: 826
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C579040Mgd.LJI(android.view.View, com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo):void");
            }
        };
        this.attachReportListener = new ALambdaS844S0100000_13(this, 406);
    }

    public final String getInviteScene(Integer num) {
        if (num != null) {
            if (num.intValue() == 0) {
                return "Normal";
            }
            if (num.intValue() == 1) {
                return "ActiveFans";
            }
            if (num.intValue() == 2) {
                return "Commerce";
            }
            if (num.intValue() == 3) {
                return "InterestGroup";
            }
            if (num.intValue() == 4) {
                return "ImMenu";
            }
            if (num.intValue() == 5) {
                return "InviteWebcastVip";
            }
            if (num.intValue() == 6) {
                return "OpenAPI";
            }
            if (num.intValue() == 7) {
                return "DynamicDomain";
            }
            if (num.intValue() == 8) {
                return "InviteJoinGroupGuideCard";
            }
            return "";
        }
        return "";
    }

    /* JADX WARN: Type inference failed for: r0v11, types: [T, com.ss.android.ugc.aweme.base.model.UrlModel] */
    /* JADX WARN: Type inference failed for: r0v6, types: [T, java.lang.String] */
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic, X.InterfaceC1710700uVd
    public void syncUpdateEnqueued(int i, C0MXW visitor, List<Object> payload) {
        UrlModel groupIcon;
        List<String> urlList;
        Intrinsics.checkNotNullParameter(visitor, "visitor");
        Intrinsics.checkNotNullParameter(payload, "payload");
        GroupInviteCardInfo groupInviteCardInfo = this.content.getGroupInviteCardInfo();
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        if (groupInviteCardInfo != null) {
            if (groupInviteCardInfo.getGroupIcon() != null && (groupIcon = groupInviteCardInfo.getGroupIcon()) != null && (urlList = groupIcon.getUrlList()) != null && (!urlList.isEmpty())) {
                objectRef2.element = groupInviteCardInfo.getGroupIcon();
            } else {
                objectRef.element = C1754270vdu.LIZLLL().LJJIIJ(getConversation());
            }
        }
        setState(new ALambdaS486S0200000_13(objectRef, (Ref.ObjectRef<String>) objectRef2, (Ref.ObjectRef<UrlModel>) 65));
    }
}
