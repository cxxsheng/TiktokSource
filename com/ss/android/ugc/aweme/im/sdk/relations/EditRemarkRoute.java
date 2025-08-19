package com.ss.android.ugc.aweme.im.sdk.relations;

import X.C0FF8;
import X.C1723450uqC;
import X.C854750XYg;
import android.content.Context;
import android.os.Bundle;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.bizlogic.maintain.remark.RemarkEditDialogConfig;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.service.RelationService;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class EditRemarkRoute extends BaseActionbarRoute {
    @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute
    public boolean doIsSupport(String schema, SessionInfo sessionInfo) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute
    public List<String> checkMustHadParam() {
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute
    public Object doAction(Context context, String url, Bundle bundle) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(getParam("conversation_id"));
        if (conversationLJII == null) {
            return Boolean.FALSE;
        }
        String param = getParam("enter_from");
        RemarkEditDialogConfig.Builder builder = new RemarkEditDialogConfig.Builder();
        IMUser.Companion companion = IMUser.Companion;
        C0FF8 c0ff8 = new C0FF8();
        c0ff8.LIZ.LIZ = ConversationExtKt.LJIL(conversationLJII);
        c0ff8.LIZ.LIZIZ = ConversationExtKt.LJIJ(conversationLJII);
        UserRequestParam userRequestParam = c0ff8.LIZ;
        userRequestParam.LJ = "edit_remark";
        IMUser iMUserLJIILJJIL = IMUserRepository.LJIILJJIL(userRequestParam, null);
        companion.getClass();
        builder.LIZ = IMUser.Companion.LIZLLL(iMUserLJIILJJIL);
        RemarkEditDialogConfig remarkEditDialogConfigLIZ = builder.LIZ();
        C854750XYg c854750XYg = new C854750XYg();
        c854750XYg.LIZ = "chat";
        String str = "action_bar";
        if (!Intrinsics.areEqual(param, "action_bar")) {
            if (Intrinsics.areEqual(param, "message")) {
                str = "click_remark_notice";
            } else {
                str = "";
            }
        }
        c854750XYg.LIZJ = str;
        RelationService.INSTANCE.socialProfileService().LIZ(remarkEditDialogConfigLIZ, c854750XYg.LIZ());
        IMModuleTag iMModuleTag = IMModuleTag.CHAT_ROOM;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("open remark-edit dialog from ");
        sb.append(param);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        return Boolean.TRUE;
    }
}
