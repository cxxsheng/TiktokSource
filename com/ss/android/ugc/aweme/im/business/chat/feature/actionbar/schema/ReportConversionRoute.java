package com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.schema;

import X.C0FF8;
import X.C1754620veT;
import X.C572820MRx;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class ReportConversionRoute extends BaseActionbarRoute {
    @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute
    public List<String> checkMustHadParam() {
        return CollectionsKt__CollectionsJVMKt.listOf("conversation_id");
    }

    private final String getUniqueId(IMUser iMUser) {
        String uniqueId;
        if (iMUser == null) {
            return "";
        }
        if (TextUtils.isEmpty(iMUser.getUniqueId())) {
            if (iMUser.getShortId() == null || (uniqueId = iMUser.getShortId()) == null) {
                return "";
            }
        } else {
            uniqueId = iMUser.getUniqueId();
            if (uniqueId == null) {
                return "";
            }
        }
        return uniqueId;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute
    public Object doAction(Context context, String url, Bundle bundle) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        if (!(context instanceof Activity)) {
            return Boolean.FALSE;
        }
        String string = bundle.getString("conversation_id");
        String string2 = bundle.getString("user_id");
        if (string != null) {
            onReport(context, string, string2);
        }
        return Boolean.TRUE;
    }

    private final void onReport(Context context, String str, String str2) {
        boolean z;
        C572820MRx.LIZ("message_chat", "action_bar", false);
        Conversation conversationLIZIZ = C1754620veT.LIZ(str).LIZIZ();
        if (conversationLIZIZ != null && conversationLIZIZ.isSingleChat()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            C0FF8 c0ff8 = new C0FF8();
            c0ff8.LIZ.LIZ = str2;
            c0ff8.LIZ.LJ = "ReportRoute";
            c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB);
            IMUser iMUserLJIILJJIL = IMUserRepository.LJIILJJIL(c0ff8.LIZ, null);
            if (conversationLIZIZ != null) {
                Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
                ConversationExtKt.LLJJJJLIIL(conversationLIZIZ, (Activity) context, iMUserLJIILJJIL, getUniqueId(iMUserLJIILJJIL), 1, null, "message_action_bar", null);
                return;
            }
            return;
        }
        if (conversationLIZIZ == null) {
            return;
        }
        if (conversationLIZIZ.isThreadChat()) {
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
            ConversationExtKt.LLJLILLLLZIIL(conversationLIZIZ, (Activity) context, null, null);
        } else {
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
            ConversationExtKt.LLJL(conversationLIZIZ, (Activity) context, null, null, null);
        }
    }
}
