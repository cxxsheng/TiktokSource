package com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema;

import X.C0MS0;
import X.C1723450uqC;
import X.C1745020vOz;
import X.C396100FYf;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationCoreInfo;
import com.bytedance.im.core.model.Member;
import com.bytedance.im.core.proto.GroupRole;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.detail.EditGroupInfoActivity;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class EditGroupNameRoute extends BaseActionbarRoute {
    public static final C396100FYf Companion = new Object() { // from class: X.0FYf
    };

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute
    public List<String> checkMustHadParam() {
        return CollectionsKt__CollectionsJVMKt.listOf("conversation_id");
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute
    public boolean doIsSupport(String schema, SessionInfo sessionInfo) {
        Member member;
        Intrinsics.checkNotNullParameter(schema, "schema");
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(getParam("conversation_id"));
        if (conversationLJII == null || !conversationLJII.isGroupChat() || (ConversationExtKt.LJLLILLLL(conversationLJII) && (member = conversationLJII.getMember()) != null && member.getRole() == GroupRole.ORDINARY.getValue())) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute
    public Object doAction(Context context, String url, Bundle bundle) {
        String strSubstring;
        ConversationCoreInfo coreInfo;
        Map<String, String> ext;
        String str;
        Member member;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        if (context == null) {
            return Boolean.FALSE;
        }
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(getParam("conversation_id"));
        if (conversationLJII != null && ConversationExtKt.LJLLILLLL(conversationLJII) && (member = conversationLJII.getMember()) != null && member.getRole() == GroupRole.ORDINARY.getValue()) {
            C1745020vOz.LIZJ(context, context.getString(R.string.__res_0x7f113c01), 12);
            return Boolean.FALSE;
        }
        String conversationId = null;
        if (conversationLJII != null && (coreInfo = conversationLJII.getCoreInfo()) != null && (ext = coreInfo.getExt()) != null && (str = ext.get("a:s_name_operator")) != null && !Intrinsics.areEqual(str, "0")) {
            strSubstring = C0MS0.LIZIZ(conversationLJII.getCoreInfo().getName());
            Intrinsics.checkNotNullExpressionValue(strSubstring, "trim(...)");
        } else {
            strSubstring = "";
        }
        if (strSubstring.length() > 20) {
            strSubstring = strSubstring.substring(0, 20);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        }
        Activity activity = (Activity) context;
        if (conversationLJII != null) {
            conversationId = conversationLJII.getConversationId();
        }
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intent intent = new Intent(activity, (Class<?>) EditGroupInfoActivity.class);
        intent.putExtra("conversationId", conversationId);
        intent.putExtra("editInfo", strSubstring);
        intent.putExtra("type", 0);
        intent.putExtra("is_half", false);
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(activity, intent, 222);
        return Boolean.TRUE;
    }
}
