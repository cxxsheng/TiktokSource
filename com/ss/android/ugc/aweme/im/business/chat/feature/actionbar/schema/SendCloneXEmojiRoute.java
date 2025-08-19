package com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.schema;

import X.C1724090urE;
import X.C1740330vHQ;
import X.C1754140vdh;
import X.C2348771Gq8;
import X.InterfaceC2348781Gq9;
import android.content.Context;
import android.os.Bundle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.emoji.experiment.ImCloneXEmojiExperiment;
import com.ss.android.ugc.aweme.emoji.mob.EmojiBusinessMobHelper;
import com.ss.android.ugc.aweme.emoji.model.CloneXEmoji;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.emoji.service.EmojiServiceProxy;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute;
import com.ss.android.ugc.aweme.im.sdk.chat.model.CloneXEmojiContent;
import com.ss.android.ugc.aweme.im.sdk.core.SecUidOfIMUserManager;
import java.io.Serializable;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class SendCloneXEmojiRoute extends BaseActionbarRoute {
    public static final C1724090urE Companion = new Object() { // from class: X.0urE
    };

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute
    public List<String> checkMustHadParam() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"conversation_id", "sticker_id"});
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute
    public boolean doIsSupport(String schema, SessionInfo sessionInfo) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        if (sessionInfo == null || sessionInfo.isEnterpriseChat() || sessionInfo.isConsultChat()) {
            return false;
        }
        String strLIZJ = SecUidOfIMUserManager.LIZJ(getParam("conversation_id"), "SendCloneXEmojiRoute-doIsSupport");
        if (C1754140vdh.LIZJ(strLIZJ)) {
            return false;
        }
        EmojiServiceProxy.get().LIZLLL();
        CloneXEmoji cloneXEmojiLIZ = C1740330vHQ.LIZ.LIZ(getParam("sticker_id"), strLIZJ);
        if (!ImCloneXEmojiExperiment.LIZ() || cloneXEmojiLIZ == null) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute
    public Object doAction(Context context, String url, final Bundle bundle) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        new C2348771Gq8(context, new InterfaceC2348781Gq9() { // from class: X.0urD
            @Override // X.InterfaceC2348781Gq9
            public final void sendMsg() {
                boolean z;
                String param = this.LIZ.getParam("sticker_id");
                EmojiServiceProxy.get().LIZLLL();
                CloneXEmoji cloneXEmojiLIZ = C1740330vHQ.LIZ.LIZ(param, SecUidOfIMUserManager.LIZJ(this.LIZ.getParam("conversation_id"), "SendCloneXEmojiRoute-doAction"));
                if (cloneXEmojiLIZ == null) {
                    return;
                }
                int emojiType = cloneXEmojiLIZ.getEmojiType();
                int stickerType = cloneXEmojiLIZ.getStickerType();
                CloneXEmojiContent cloneXEmojiContentObtain = CloneXEmojiContent.obtain((Emoji) cloneXEmojiLIZ);
                String param2 = this.LIZ.getParam("show_notice");
                if (param2 != null) {
                    z = Boolean.parseBoolean(param2);
                } else {
                    z = false;
                }
                cloneXEmojiContentObtain.setShowNotice(z);
                Lazy lazy = EmojiBusinessMobHelper.LIZ;
                cloneXEmojiContentObtain.emojiType = EmojiBusinessMobHelper.LJJIII(Integer.valueOf(stickerType));
                cloneXEmojiContentObtain.stickerType = stickerType;
                cloneXEmojiContentObtain.emojiFrom = C1730840v27.LIZ(emojiType, null, "action_bar");
                cloneXEmojiContentObtain.searchKeyword = cloneXEmojiLIZ.getSearchKeyword();
                cloneXEmojiContentObtain.setCloneXEmojiId(param);
                cloneXEmojiContentObtain.emojiSource = "avatar";
                C1724620us5 c1724620us5 = new C1724620us5();
                c1724620us5.LIZIZ = this.LIZ.getParam("enter_method");
                String param3 = this.LIZ.getParam("conversation_id");
                if (param3 == null) {
                    param3 = "";
                }
                try {
                    Serializable serializable = bundle.getSerializable("session_info");
                    if (serializable instanceof SessionInfo) {
                        SessionInfo sessionInfo = (SessionInfo) serializable;
                        if (sessionInfo != null) {
                            C1724530urw.LIZIZ(c1724620us5, sessionInfo);
                        }
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.act2.sc.SendCloneXEmojiRoute$doAction$1", "senms", "java/lang/Exception", ProfileManager.VERSION);
                }
                C1743650vMm c1743650vMmLIZIZ = C1743660vMn.LIZIZ(null);
                c1743650vMmLIZIZ.LIZ.LIZIZ = param3;
                c1743650vMmLIZIZ.LIZ.LJIIIIZZ = c1724620us5;
                c1743650vMmLIZIZ.LJIIJ(cloneXEmojiContentObtain);
                c1743650vMmLIZIZ.LJII();
            }
        }).sendMsg();
        return Boolean.TRUE;
    }
}
