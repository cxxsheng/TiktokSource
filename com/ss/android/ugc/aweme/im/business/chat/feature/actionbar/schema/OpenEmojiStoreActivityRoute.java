package com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.schema;

import X.C1723450uqC;
import X.C1740810vIC;
import X.C1849320y7D;
import X.C1866710yZG;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.emoji.emojichoose.EmojiChooseParams;
import com.ss.android.ugc.aweme.emoji.service.EmojiServiceProxy;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class OpenEmojiStoreActivityRoute extends BaseActionbarRoute {
    @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute
    public boolean doIsSupport(String schema, SessionInfo sessionInfo) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute
    public Object doAction(Context context, String url, Bundle bundle) {
        EmojiChooseParams emojiChooseParams;
        String str;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        if (context == null) {
            return Boolean.FALSE;
        }
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(getParam("conversation_id"));
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("enter_from", getParam("enter_from"));
        if (Intrinsics.areEqual(getParam("enter_from"), "action_bar")) {
            c1849320y7D.LJJIFFI(Scene.SCENE_SERVICE, "chat");
            if (conversationLJII != null && conversationLJII.isGroupChat()) {
                str = "group";
            } else {
                str = "private";
            }
            c1849320y7D.LJJIFFI("chat_type", str);
        }
        C1866710yZG.LJFF("enter_emoji_store", c1849320y7D.builder());
        if (Intrinsics.areEqual(Uri.parse(url).getQueryParameter("enter_from"), "revenue_vip_emoji")) {
            emojiChooseParams = new EmojiChooseParams(0);
            emojiChooseParams.revenueVipEmoji = true;
        } else {
            emojiChooseParams = null;
        }
        EmojiServiceProxy.get().LJIILL();
        C1740810vIC.LIZ.LIZLLL(context, emojiChooseParams);
        return Boolean.TRUE;
    }
}
