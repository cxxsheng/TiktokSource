package com.ss.android.ugc.aweme.im.format.chatroom.single.schema;

import android.content.Context;
import android.os.Bundle;
import com.ss.android.ugc.aweme.RipsScene;
import com.ss.android.ugc.aweme.im.format.chatroom.single.logic.FormatSendSkillQueryLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.rips.RipsDslKt;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* loaded from: classes5.dex */
public final class SendFormatTextRoute extends BaseActionbarRoute {
    public final String KEY_TEXT = "text";
    public final String KEY_MESSAGE_METHOD = "message_method";
    public final String KEY_ENTER_METHOD = "enter_method";
    public final String KEY_QUERY_SOURCE = "query_source";

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute
    public List<String> checkMustHadParam() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"conversation_id", this.KEY_TEXT});
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute
    public Object doAction(Context context, String url, Bundle bundle) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        if (context == null) {
            return Boolean.TRUE;
        }
        FormatSendSkillQueryLogic formatSendSkillQueryLogic = (FormatSendSkillQueryLogic) RipsDslKt.getRipsService(context, FormatSendSkillQueryLogic.class, RipsScene.ChatRoom);
        if (formatSendSkillQueryLogic == null) {
            IMLog.i("FormatSendSkillQueryLogic is null");
            return Boolean.TRUE;
        }
        String param = getParam(this.KEY_TEXT);
        String param2 = getParam("conversation_id");
        String param3 = getParam(this.KEY_MESSAGE_METHOD);
        String param4 = getParam(this.KEY_QUERY_SOURCE);
        KProperty<Object>[] kPropertyArr = FormatSendSkillQueryLogic.g;
        formatSendSkillQueryLogic.LJIILLIIL(param, param2, param3, "", param4);
        return Boolean.TRUE;
    }
}
