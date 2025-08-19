package com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.schema;

import X.C1723450uqC;
import X.C1724030ur8;
import X.C1740810vIC;
import X.C20433414qf;
import X.C2348771Gq8;
import X.InterfaceC2348781Gq9;
import android.content.Context;
import android.os.Bundle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.emoji.experiment.IMElfEmojiConfigSetting;
import com.ss.android.ugc.aweme.emoji.experiment.IMElfEmojiTableBlackListSetting;
import com.ss.android.ugc.aweme.emoji.mob.EmojiBusinessMobHelper;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.emoji.service.EmojiServiceProxy;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute;
import com.ss.android.ugc.aweme.im.sdk.chat.model.EmojiContent;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.io.Serializable;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class SendElfEmojiRoute extends BaseActionbarRoute {
    public static final C1724030ur8 Companion = new Object() { // from class: X.0ur8
    };

    public final Emoji getTargetEmoji(SessionInfo sessionInfo) {
        String param;
        String conversationId;
        if (!IMElfEmojiConfigSetting.LIZ() || (param = getParam("emoji_name")) == null || param.length() == 0) {
            return null;
        }
        C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
        if (sessionInfo != null) {
            conversationId = sessionInfo.getConversationId();
        } else {
            conversationId = null;
        }
        Conversation conversationLJII = c20433414qfLIZ.LJII(conversationId);
        if (conversationLJII == null) {
            return null;
        }
        long conversationShortId = conversationLJII.getConversationShortId();
        EmojiServiceProxy.get().LJIILL();
        return C1740810vIC.LIZ.LIZ(conversationShortId, param);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute
    public boolean doIsSupport(String schema, SessionInfo sessionInfo) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        if (sessionInfo == null || sessionInfo.isGroupChat()) {
            return false;
        }
        String param = getParam("conversation_id");
        if (param == null) {
            param = "";
        }
        if (!Intrinsics.areEqual(sessionInfo.getConversationId(), param)) {
            return false;
        }
        Emoji targetEmoji = getTargetEmoji(sessionInfo);
        if (targetEmoji == null) {
            IMModuleTag iMModuleTag = IMModuleTag.IM_ELF_EMOJI;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("name=");
            sb.append(getParam("emoji_name"));
            sb.append(", emoji in black list");
            IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
        } else {
            long[] jArr = IMElfEmojiTableBlackListSetting.LIZ;
            if (!ArraysKt___ArraysKt.contains((long[]) IMElfEmojiTableBlackListSetting.LIZIZ.getValue(), targetEmoji.getId())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute
    public Object doAction(Context context, String url, final Bundle bundle) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        new C2348771Gq8(context, new InterfaceC2348781Gq9() { // from class: X.0ur7
            @Override // X.InterfaceC2348781Gq9
            public final void sendMsg() {
                SessionInfo sessionInfo;
                boolean z;
                String str;
                Serializable serializable;
                try {
                    serializable = bundle.getSerializable("session_info");
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.act2.sc.SendElfEmojiRoute$doAction$1", "senms", "java/lang/Exception", ProfileManager.VERSION);
                }
                if (serializable instanceof SessionInfo) {
                    sessionInfo = (SessionInfo) serializable;
                } else {
                    sessionInfo = null;
                }
                Emoji targetEmoji = this.getTargetEmoji(sessionInfo);
                if (targetEmoji == null) {
                    return;
                }
                targetEmoji.getEmojiType();
                int stickerType = targetEmoji.getStickerType();
                EmojiContent emojiContentObtain = EmojiContent.obtain(targetEmoji);
                String param = this.getParam("show_notice");
                if (param != null) {
                    z = Boolean.parseBoolean(param);
                } else {
                    z = false;
                }
                emojiContentObtain.setShowNotice(z);
                Lazy lazy = EmojiBusinessMobHelper.LIZ;
                emojiContentObtain.emojiType = EmojiBusinessMobHelper.LJJIII(Integer.valueOf(stickerType));
                emojiContentObtain.stickerType = stickerType;
                emojiContentObtain.emojiFrom = "monster";
                emojiContentObtain.searchKeyword = targetEmoji.getSearchKeyword();
                if (targetEmoji.getElfEmojiStatus() == 0) {
                    str = "personalized_monster";
                } else {
                    str = "unpersonalized_monster";
                }
                emojiContentObtain.emojiSource = str;
                String param2 = this.getParam("conversation_id");
                if (param2 == null) {
                    param2 = "";
                }
                C1724620us5 c1724620us5 = new C1724620us5();
                c1724620us5.LIZIZ = this.getParam("enter_method");
                if (sessionInfo != null) {
                    C1724530urw.LIZIZ(c1724620us5, sessionInfo);
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                C1743650vMm c1743650vMmLIZIZ = C1743660vMn.LIZIZ(null);
                c1743650vMmLIZIZ.LIZ.LIZIZ = param2;
                c1743650vMmLIZIZ.LIZ.LJIIIIZZ = c1724620us5;
                c1743650vMmLIZIZ.LJIIJ(emojiContentObtain);
                c1743650vMmLIZIZ.LIZ.LJFF = linkedHashMap;
                c1743650vMmLIZIZ.LJII();
            }
        }).sendMsg();
        return Boolean.TRUE;
    }
}
