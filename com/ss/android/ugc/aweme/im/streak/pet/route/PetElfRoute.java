package com.ss.android.ugc.aweme.im.streak.pet.route;

import X.C15NB;
import X.C1723450uqC;
import X.C1747460vSv;
import X.C1747680vTH;
import X.C1747810vTU;
import X.C1747820vTV;
import X.C1747830vTW;
import X.C1748100vTx;
import X.C970260bFN;
import android.content.Context;
import android.os.Bundle;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.streak.StreakDataFinder;
import kotlin.jvm.internal.ALambdaS115S1200000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class PetElfRoute extends BaseActionbarRoute {
    public String conversationId;
    public boolean isShowing;

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute
    public Object doAction(Context context, String url, Bundle bundle) {
        String string;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        if (context == null) {
            IMLog2.LJIIJ(IMModuleTag.STREAK, C1748100vTx.LIZ("context is null", "action_bar", null, null, "PetElfRoute.kt", "checkSchemaValid", "判断 schema 是否合理", 26), null);
            return Boolean.FALSE;
        }
        if (this.isShowing) {
            IMLog2.LJIIJ(IMModuleTag.STREAK, C1748100vTx.LIZ("is already Showing", "action_bar", null, null, "PetElfRoute.kt", "checkSchemaValid", "判断 schema 是否合理", 26), null);
            return Boolean.FALSE;
        }
        this.isShowing = true;
        this.conversationId = getParam("conversation_id");
        String param = getParam("enter_method");
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.conversationId);
        IMModuleTag iMModuleTag = IMModuleTag.STREAK;
        if (conversationLJII != null) {
            string = Long.valueOf(conversationLJII.getConversationShortId()).toString();
        } else {
            string = null;
        }
        IMLog2.LJIIJ(iMModuleTag, C1748100vTx.LIZ(null, "action_bar", string, null, "PetElfRoute.kt", "didClick", "点击合养精灵 actionBar", 19), null);
        if (conversationLJII == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("zyh ttt PetElfRoute conversation is null conversationId");
            sb.append(this.conversationId);
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            return Boolean.FALSE;
        }
        StreakDataFinder streakDataFinder = StreakDataFinder.LIZ;
        String str = this.conversationId;
        if (str == null) {
            str = "";
        }
        ALambdaS115S1200000_34 aLambdaS115S1200000_34 = new ALambdaS115S1200000_34(this, context, param, 9);
        streakDataFinder.getClass();
        StreakDataFinder.LIZJ(str, aLambdaS115S1200000_34, false);
        return Boolean.TRUE;
    }

    public final void streakDoAction(C970260bFN c970260bFN, Context context, String str) {
        C1747810vTU c1747810vTU;
        String string;
        String strLIZIZ;
        C15NB c15nb = c970260bFN.LIZIZ;
        C1747820vTV c1747820vTV = c15nb.i;
        if (c1747820vTV != null) {
            c1747810vTU = c1747820vTV.LIZ;
        } else {
            c1747810vTU = null;
        }
        Conversation conversation = c970260bFN.LIZ;
        String str2 = "action_bar";
        if (C1747830vTW.LIZ(c15nb) != null) {
            if (c1747810vTU != null) {
                strLIZIZ = c1747810vTU.LIZIZ();
            } else {
                strLIZIZ = null;
            }
            if (!Intrinsics.areEqual(strLIZIZ, "0")) {
                Conversation conversation2 = c970260bFN.LIZ;
                String string2 = null;
                if (str != null) {
                    str2 = str;
                }
                C1747460vSv.LIZJ(context, conversation2, null, str2, null, null, 52);
                IMModuleTag iMModuleTag = IMModuleTag.STREAK;
                if (conversation != null) {
                    string2 = Long.valueOf(conversation.getConversationShortId()).toString();
                }
                IMLog2.LJIIJ(iMModuleTag, C1748100vTx.LIZ("open lynx invite", "action_bar", string2, null, "PetElfRoute.kt", "didClick", "点击合养精灵 actionBar", 18), null);
                return;
            }
        }
        IMUser iMUserLJIJJLI = ConversationExtKt.LJIJJLI(conversation, "pet_elf_action_bar");
        Boolean bool = Boolean.TRUE;
        if (str != null) {
            str2 = str;
        }
        C1747680vTH.LIZLLL(context, iMUserLJIJJLI, c970260bFN, null, Boolean.FALSE, bool, str2, null);
        IMModuleTag iMModuleTag2 = IMModuleTag.STREAK;
        if (conversation != null) {
            string = Long.valueOf(conversation.getConversationShortId()).toString();
        } else {
            string = null;
        }
        IMLog2.LJIIJ(iMModuleTag2, C1748100vTx.LIZ("open lynx flame", "action_bar", string, null, "PetElfRoute.kt", "didClick", "点击合养精灵 actionBar", 18), null);
    }
}
