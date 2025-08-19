package com.ss.android.ugc.aweme.im.sdk.group.addmember;

import X.C1723450uqC;
import X.C1866710yZG;
import android.content.Context;
import android.os.Bundle;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Member;
import com.bytedance.im.core.proto.GroupRole;
import com.bytedance.router.route.IRouteAction;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.relations.RelationSelectActivity;
import com.ss.android.ugc.aweme.im.service.model.EnterRelationParams;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class InviteMemberRouteAction implements IRouteAction {
    @Override // com.bytedance.router.route.IRouteAction
    public /* bridge */ /* synthetic */ Object open(Context context, String str, Bundle bundle) {
        m912open(context, str, bundle);
        return Unit.INSTANCE;
    }

    /* renamed from: open, reason: collision with other method in class */
    public void m912open(Context context, String str, Bundle bundle) {
        String string;
        String string2;
        if (bundle != null) {
            string = bundle.getString("conversation_id");
        } else {
            string = null;
        }
        if (bundle == null || (string2 = bundle.getString("previous_page_position")) == null) {
            string2 = "";
        }
        if (string == null) {
            return;
        }
        start(context, string, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("previous_page_position", string2)));
    }

    public final void start(Context context, String cid, Map<String, String> mobExt) {
        int value;
        Member member;
        Intrinsics.checkNotNullParameter(cid, "cid");
        Intrinsics.checkNotNullParameter(mobExt, "mobExt");
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(cid);
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("group_type", ConversationExtKt.LJJJLZIJ(conversationLJII)));
        mapMutableMapOf.putAll(mobExt);
        C1866710yZG.LJFF("invite_fans_join_show", mapMutableMapOf);
        EnterRelationParams.V2.getClass();
        EnterRelationParams.Builder builderLIZ = EnterRelationParams.Companion.LIZ(4, null);
        EnterRelationParams enterRelationParams = builderLIZ.LIZ;
        enterRelationParams.A = cid;
        enterRelationParams.F = "InviteMemberRouteAction";
        if (conversationLJII != null && (member = conversationLJII.getMember()) != null) {
            value = member.getRole();
        } else {
            value = GroupRole.ORDINARY.getValue();
        }
        EnterRelationParams enterRelationParams2 = builderLIZ.LIZ;
        enterRelationParams2.C = value;
        enterRelationParams2.D = 220;
        String str = mobExt.get("previous_page_position");
        EnterRelationParams enterRelationParams3 = builderLIZ.LIZ;
        enterRelationParams3.G = str;
        RelationSelectActivity.Z3(context, enterRelationParams3);
    }
}
