package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.groupinvite;

import X.C0FF8;
import X.C0MXR;
import X.C0MXW;
import X.C1704980uMP;
import X.C1740710vI2;
import X.C579200Mgt;
import android.content.res.Resources;
import com.bd.im.model.group.join.GroupInviteCardInfo;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.sharesimplebase.ShareDescBaseCellLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.GroupInviteContent;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import java.util.List;
import kotlin.jvm.internal.ALambdaS486S0200000_13;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class GroupInviteDescCellLogic extends ShareDescBaseCellLogic {
    public final GroupInviteContent content;
    public final C1704980uMP<C0MXR<? extends BaseContent>> params;

    public final C1704980uMP<C0MXR<? extends BaseContent>> getParams() {
        return this.params;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public GroupInviteDescCellLogic(C1704980uMP<? extends C0MXR<? extends BaseContent>> params) {
        GroupInviteContent groupInviteContent;
        super(params);
        Intrinsics.checkNotNullParameter(params, "params");
        this.params = params;
        T t2 = getSplitData().LIZIZ;
        if (t2 instanceof GroupInviteContent) {
            groupInviteContent = (GroupInviteContent) t2;
        } else {
            groupInviteContent = null;
        }
        this.content = groupInviteContent;
    }

    public final String getDescText(IMUser iMUser, String str) throws Resources.NotFoundException {
        String string;
        GroupInviteCardInfo groupInviteCardInfo;
        Integer cardType;
        GroupInviteCardInfo groupInviteCardInfo2;
        if (iMUser == null || (string = C579200Mgt.LJII("message_card.content.invite", iMUser, getSessionInfo().getConversationId())) == null) {
            string = C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f1140d2);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        }
        GroupInviteContent groupInviteContent = this.content;
        Integer scene = null;
        if (groupInviteContent != null && (groupInviteCardInfo2 = groupInviteContent.getGroupInviteCardInfo()) != null) {
            scene = groupInviteCardInfo2.getScene();
        }
        if (scene != null) {
            if (scene.intValue() == 0) {
                String desc = this.content.getDesc();
                if (!IMExtensionsKt.isNonNullOrEmpty(desc)) {
                    return getContext().getString(R.string.__res_0x7f114123, string, str);
                }
                return desc;
            }
            if (scene.intValue() == 10) {
                String desc2 = this.content.getDesc();
                if (!IMExtensionsKt.isNonNullOrEmpty(desc2)) {
                    return getContext().getString(R.string.__res_0x7f1141f3, string);
                }
                return desc2;
            }
        }
        GroupInviteContent groupInviteContent2 = this.content;
        if (groupInviteContent2 != null && (groupInviteCardInfo = groupInviteContent2.getGroupInviteCardInfo()) != null && (cardType = groupInviteCardInfo.getCardType()) != null) {
            if (cardType.intValue() == 1) {
                return getContext().getString(R.string.__res_0x7f113f4d, string);
            }
            if (cardType.intValue() == 2) {
                return getContext().getString(R.string.__res_0x7f114330, string);
            }
            if (cardType.intValue() == 3) {
                return getContext().getString(R.string.__res_0x7f114cdc, string);
            }
        }
        return getContext().getString(R.string.__res_0x7f114122, string, str);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic, X.InterfaceC1710700uVd
    public void syncUpdateEnqueued(int i, C0MXW visitor, List<Object> payload) {
        Intrinsics.checkNotNullParameter(visitor, "visitor");
        Intrinsics.checkNotNullParameter(payload, "payload");
        GroupInviteContent groupInviteContent = this.content;
        if (groupInviteContent != null && groupInviteContent.getGroupInviteCardInfo() != null) {
            GroupInviteCardInfo groupInviteCardInfo = this.content.getGroupInviteCardInfo();
            if (groupInviteCardInfo != null) {
                C0FF8 c0ff8 = new C0FF8();
                c0ff8.LIZ.LIZ = groupInviteCardInfo.getFromUserId();
                c0ff8.LIZ.LIZIZ = groupInviteCardInfo.getFromUserSecId();
                c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB);
                UserRequestParam userRequestParam = c0ff8.LIZ;
                userRequestParam.LJ = "GroupInviteViewHolder-bind";
                IMUserRepository.LJIILJJIL(userRequestParam, new ALambdaS486S0200000_13(this, groupInviteCardInfo, 66));
                return;
            }
            return;
        }
        setState(new ALambdaS897S0100000_13(this, 355));
    }
}
