package com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.schema;

import X.C1723450uqC;
import X.C1731390v30;
import X.C1754140vdh;
import X.C522410KUa;
import android.content.Context;
import android.os.Bundle;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABIMSendMessageResponseMobRefactor;
import com.ss.android.ugc.aweme.im.sdk.chat.GroupSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ExchangeAnswerContent;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class ExchangeAnswerRoute extends BaseActionbarRoute {
    public static final C1731390v30 Companion = new C1731390v30();

    @JvmStatic
    public static final void openExchangeAnswerDetailPage(Message message, ExchangeAnswerContent exchangeAnswerContent, String str, String str2, String str3) {
        Companion.getClass();
        C1731390v30.LIZJ(message, exchangeAnswerContent, str, str2, str3);
    }

    @JvmStatic
    public static final void openExchangeAnswerDetailPageForNotice(Context context, Long l, Message message) {
        Companion.getClass();
        C1731390v30.LIZLLL(context, l, message);
    }

    @JvmStatic
    public static final void openExchangeAnswerEntrance(Context context, String str, String str2, String str3, String str4, SessionInfo sessionInfo) {
        Companion.LJ(context, str, str2, str3, str4, sessionInfo);
    }

    @JvmStatic
    public static final void openExchangeAnswerRequest(String str, String str2, String str3, String str4, String str5, Map<String, String> map) {
        Companion.getClass();
        C1731390v30.LJFF(str, str2, str3, str4, str5, map);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute
    public boolean doIsSupport(String schema, SessionInfo sessionInfo) {
        String secUid;
        Intrinsics.checkNotNullParameter(schema, "schema");
        if (sessionInfo instanceof SingleSessionInfo) {
            IMUser fromUser = ((SingleSessionInfo) sessionInfo).getFromUser();
            if (fromUser != null) {
                secUid = fromUser.getSecUid();
            } else {
                secUid = null;
            }
            if (Intrinsics.areEqual(C1754140vdh.LIZ("exchange_answer_reverse_receiver", secUid), Boolean.TRUE)) {
                return false;
            }
        }
        if (sessionInfo instanceof GroupSessionInfo) {
            String strLJJIJIIJIL = ConversationExtKt.LJJIJIIJIL(C1723450uqC.LIZ().LJII(sessionInfo.getConversationId()));
            if (strLJJIJIIJIL == null) {
                strLJJIJIIJIL = "0";
            }
            C522410KUa.LIZIZ(-1, strLJJIJIIJIL);
            return true;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute
    public /* bridge */ /* synthetic */ Object doAction(Context context, String str, Bundle bundle) {
        m853doAction(context, str, bundle);
        return Unit.INSTANCE;
    }

    /* renamed from: doAction, reason: collision with other method in class */
    public void m853doAction(Context context, String url, Bundle bundle) {
        String param;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        String param2 = getParam("conversation_id");
        String param3 = getParam("action_bar_title");
        String str = "";
        if (ABIMSendMessageResponseMobRefactor.LIZ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("action_bar_");
            sb.append(param3);
            param = StringBuilderCache.release(sb);
        } else {
            param = getParam("entrance");
            if (param == null) {
                param = "";
            }
        }
        if (Intrinsics.areEqual(getParam("entrance"), "feature_panel")) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("feature_panel_");
            sb2.append(param3);
            param = StringBuilderCache.release(sb2);
        }
        String param4 = getParam("insert_question_bank");
        if (param4 != null) {
            str = param4;
        }
        Companion.LJ(context, param2, param, "chat", str, getSessionInfo());
    }
}
