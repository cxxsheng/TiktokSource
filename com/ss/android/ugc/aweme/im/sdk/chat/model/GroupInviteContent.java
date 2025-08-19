package com.ss.android.ugc.aweme.im.sdk.chat.model;

import X.C0FF8;
import X.C0MPM;
import X.C1740710vI2;
import X.C1748690vUu;
import X.C579200Mgt;
import android.content.res.Resources;
import android.os.Bundle;
import com.bd.im.model.group.join.GroupInviteCardInfo;
import com.bd.im.model.group.join.GroupInviteCardMsgSource;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMShareMsgHintV2OptExp;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class GroupInviteContent extends BaseContent {
    public static final Companion Companion = new Companion();

    @SerializedName("desc")
    public String desc;

    @SerializedName("aweme_invite_card")
    public GroupInviteCardInfo groupInviteCardInfo;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    @JvmStatic
    public static final GroupInviteContent fromSharePackage(SharePackage sharePackage) {
        return Companion.fromSharePackage(sharePackage);
    }

    @JvmStatic
    public static final GroupInviteContent obtain(GroupInviteCardInfo groupInviteCardInfo) {
        return Companion.obtain(groupInviteCardInfo);
    }

    public final String getDesc() {
        return this.desc;
    }

    public final GroupInviteCardInfo getGroupInviteCardInfo() {
        return this.groupInviteCardInfo;
    }

    public final String getTitle() {
        return this.title;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public SharePackage generateSharePackage() {
        UrlModel groupIcon;
        String groupName;
        String fromUserId;
        String fromUserSecId;
        String conversationId;
        String conversationShortId;
        String groupCreateType;
        int iIntValue;
        Integer cardType;
        SharePackage sharePackageLIZ = C0MPM.LIZ("group");
        Bundle extras = sharePackageLIZ.getExtras();
        GroupInviteCardInfo groupInviteCardInfo = this.groupInviteCardInfo;
        String ticket = null;
        if (groupInviteCardInfo != null) {
            groupIcon = groupInviteCardInfo.getGroupIcon();
        } else {
            groupIcon = null;
        }
        extras.putSerializable("group_icon", groupIcon);
        GroupInviteCardInfo groupInviteCardInfo2 = this.groupInviteCardInfo;
        if (groupInviteCardInfo2 != null) {
            groupName = groupInviteCardInfo2.getGroupName();
        } else {
            groupName = null;
        }
        extras.putString("group_name", groupName);
        GroupInviteCardInfo groupInviteCardInfo3 = this.groupInviteCardInfo;
        if (groupInviteCardInfo3 != null) {
            fromUserId = groupInviteCardInfo3.getFromUserId();
        } else {
            fromUserId = null;
        }
        extras.putString("from_user_id", fromUserId);
        GroupInviteCardInfo groupInviteCardInfo4 = this.groupInviteCardInfo;
        if (groupInviteCardInfo4 != null) {
            fromUserSecId = groupInviteCardInfo4.getFromUserSecId();
        } else {
            fromUserSecId = null;
        }
        extras.putString("from_sec_uid", fromUserSecId);
        GroupInviteCardInfo groupInviteCardInfo5 = this.groupInviteCardInfo;
        if (groupInviteCardInfo5 != null) {
            conversationId = groupInviteCardInfo5.getConversationId();
        } else {
            conversationId = null;
        }
        extras.putString("group_id", conversationId);
        GroupInviteCardInfo groupInviteCardInfo6 = this.groupInviteCardInfo;
        if (groupInviteCardInfo6 != null) {
            conversationShortId = groupInviteCardInfo6.getConversationShortId();
        } else {
            conversationShortId = null;
        }
        extras.putString("conversation_short_id", conversationShortId);
        GroupInviteCardInfo groupInviteCardInfo7 = this.groupInviteCardInfo;
        if (groupInviteCardInfo7 != null) {
            groupCreateType = groupInviteCardInfo7.getGroupCreateType();
        } else {
            groupCreateType = null;
        }
        extras.putString("group_create_type", groupCreateType);
        GroupInviteCardInfo groupInviteCardInfo8 = this.groupInviteCardInfo;
        if (groupInviteCardInfo8 != null) {
            ticket = groupInviteCardInfo8.getTicket();
        }
        extras.putString("ticket", ticket);
        GroupInviteCardInfo groupInviteCardInfo9 = this.groupInviteCardInfo;
        if (groupInviteCardInfo9 != null && (cardType = groupInviteCardInfo9.getCardType()) != null) {
            iIntValue = cardType.intValue();
        } else {
            iIntValue = 0;
        }
        extras.putInt("card_type", iIntValue);
        return sharePackageLIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public String getMsgHint() throws Resources.NotFoundException {
        Integer scene;
        String fromUserId;
        String fromUserSecId;
        GroupInviteCardInfo groupInviteCardInfo;
        Integer scene2;
        if (IMShareMsgHintV2OptExp.LIZIZ()) {
            if (C1748690vUu.LIZ(this.desc) && (groupInviteCardInfo = this.groupInviteCardInfo) != null && (scene2 = groupInviteCardInfo.getScene()) != null && scene2.intValue() == 10) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f114125));
                sb.append(' ');
                sb.append(this.desc);
                return StringBuilderCache.release(sb);
            }
            String string = C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f114125);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
        if (IMShareMsgHintV2OptExp.LIZJ()) {
            String string2 = C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f114125);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            return string2;
        }
        GroupInviteCardInfo groupInviteCardInfo2 = this.groupInviteCardInfo;
        if (groupInviteCardInfo2 != null && (scene = groupInviteCardInfo2.getScene()) != null && scene.intValue() == 10) {
            C0FF8 c0ff8 = new C0FF8();
            GroupInviteCardInfo groupInviteCardInfo3 = this.groupInviteCardInfo;
            String conversationId = null;
            if (groupInviteCardInfo3 != null) {
                fromUserId = groupInviteCardInfo3.getFromUserId();
            } else {
                fromUserId = null;
            }
            c0ff8.LIZ.LIZ = fromUserId;
            GroupInviteCardInfo groupInviteCardInfo4 = this.groupInviteCardInfo;
            if (groupInviteCardInfo4 != null) {
                fromUserSecId = groupInviteCardInfo4.getFromUserSecId();
            } else {
                fromUserSecId = null;
            }
            c0ff8.LIZ.LIZIZ = fromUserSecId;
            c0ff8.LIZIZ(UserRequestParam.Scene.CACHE);
            UserRequestParam userRequestParam = c0ff8.LIZ;
            userRequestParam.LJ = "GroupInviteViewHolder-bind";
            IMUser iMUserLJJ = IMUserRepository.LJJ(userRequestParam);
            if (iMUserLJJ != null) {
                GroupInviteCardInfo groupInviteCardInfo5 = this.groupInviteCardInfo;
                if (groupInviteCardInfo5 != null) {
                    conversationId = groupInviteCardInfo5.getConversationId();
                }
                String strLJII = C579200Mgt.LJII("message_card.content.invite", iMUserLJJ, conversationId);
                if (strLJII == null) {
                    strLJII = C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f1140d2);
                    Intrinsics.checkNotNullExpressionValue(strLJII, "getString(...)");
                }
                String string3 = C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f1141f4, strLJII);
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                return string3;
            }
        }
        String string4 = C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f114124);
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        return string4;
    }

    public final void setDesc(String str) {
        this.desc = str;
    }

    public final void setGroupInviteCardInfo(GroupInviteCardInfo groupInviteCardInfo) {
        this.groupInviteCardInfo = groupInviteCardInfo;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public static final class Companion {
        @JvmStatic
        public final GroupInviteContent obtain(GroupInviteCardInfo groupInviteCardInfo) {
            Intrinsics.checkNotNullParameter(groupInviteCardInfo, "groupInviteCardInfo");
            GroupInviteContent groupInviteContent = new GroupInviteContent();
            groupInviteContent.setGroupInviteCardInfo(groupInviteCardInfo);
            return groupInviteContent;
        }

        /* JADX WARN: Removed duplicated region for block: B:26:0x0078  */
        /* JADX WARN: Removed duplicated region for block: B:36:0x009d  */
        @kotlin.jvm.JvmStatic
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final com.ss.android.ugc.aweme.im.sdk.chat.model.GroupInviteContent fromSharePackage(com.ss.android.ugc.aweme.sharer.ui.SharePackage r5) {
            /*
                r4 = this;
                java.lang.String r0 = "sharePackage"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
                android.os.Bundle r1 = r5.getExtras()
                java.lang.String r0 = "conversation_id"
                java.lang.String r2 = r1.getString(r0)
                if (r2 != 0) goto L13
                java.lang.String r2 = ""
            L13:
                android.os.Bundle r1 = r5.getExtras()
                java.lang.String r0 = "enter_method"
                java.lang.String r1 = r1.getString(r0)
                java.lang.String r0 = "chat_forward"
                boolean r0 = android.text.TextUtils.equals(r1, r0)
                r3 = 0
                if (r0 == 0) goto L35
                X.0xqJ r0 = X.C1838840xqJ.LIZIZ
                X.0xnJ r0 = r0.join()
                com.ss.android.ugc.aweme.im.sdk.chat.model.GroupInviteContent r1 = r0.LJIIL(r5)
                boolean r0 = r1 instanceof com.ss.android.ugc.aweme.im.sdk.chat.model.GroupInviteContent
                if (r0 == 0) goto Lac
                return r1
            L35:
                X.0xqJ r0 = X.C1838840xqJ.LIZIZ
                X.0xnJ r0 = r0.join()
                com.ss.android.ugc.aweme.im.sdk.chat.model.GroupInviteContent r1 = r0.LJIIJJI(r2)
                boolean r0 = r1 instanceof com.ss.android.ugc.aweme.im.sdk.chat.model.GroupInviteContent
                if (r0 == 0) goto L44
                r3 = r1
            L44:
                android.os.Bundle r2 = r5.getExtras()
                java.lang.String r1 = "key_invite_group_card_new_style"
                r0 = 0
                boolean r0 = r2.getBoolean(r1, r0)
                if (r0 == 0) goto Lac
                if (r3 == 0) goto Lac
                com.bd.im.model.group.join.GroupInviteCardInfo r0 = r3.getGroupInviteCardInfo()
                if (r0 == 0) goto L78
                java.lang.Boolean r1 = r0.isInterestGroup()
                java.lang.Boolean r0 = java.lang.Boolean.TRUE
                boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                if (r0 == 0) goto L76
                if (r3 == 0) goto Lac
                com.bd.im.model.group.join.GroupInviteCardInfo r1 = r3.getGroupInviteCardInfo()
                if (r1 == 0) goto Lac
                r0 = 2
                java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                r1.setCardType(r0)
                return r3
            L76:
                if (r3 == 0) goto Lac
            L78:
                com.bd.im.model.group.join.GroupInviteCardInfo r0 = r3.getGroupInviteCardInfo()
                if (r0 == 0) goto L9d
                java.lang.Boolean r1 = r0.isVipGroup()
                java.lang.Boolean r0 = java.lang.Boolean.TRUE
                boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                if (r0 == 0) goto L9b
                if (r3 == 0) goto Lac
                com.bd.im.model.group.join.GroupInviteCardInfo r1 = r3.getGroupInviteCardInfo()
                if (r1 == 0) goto Lac
                r0 = 3
                java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                r1.setCardType(r0)
                return r3
            L9b:
                if (r3 == 0) goto Lac
            L9d:
                com.bd.im.model.group.join.GroupInviteCardInfo r1 = r3.getGroupInviteCardInfo()
                if (r1 == 0) goto Lac
                r0 = 1
                java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                r1.setCardType(r0)
                return r3
            Lac:
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.chat.model.GroupInviteContent.Companion.fromSharePackage(com.ss.android.ugc.aweme.sharer.ui.SharePackage):com.ss.android.ugc.aweme.im.sdk.chat.model.GroupInviteContent");
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public BaseContent getForwardContent(int i) {
        GroupInviteContent groupInviteContent = new GroupInviteContent();
        GroupInviteCardInfo groupInviteCardInfo = new GroupInviteCardInfo();
        groupInviteContent.groupInviteCardInfo = groupInviteCardInfo;
        groupInviteCardInfo.copyFrom(this.groupInviteCardInfo);
        GroupInviteCardInfo groupInviteCardInfo2 = groupInviteContent.groupInviteCardInfo;
        if (groupInviteCardInfo2 != null) {
            groupInviteCardInfo2.setSource(Integer.valueOf(GroupInviteCardMsgSource.FORWARD.getValue()));
        }
        return groupInviteContent;
    }
}
