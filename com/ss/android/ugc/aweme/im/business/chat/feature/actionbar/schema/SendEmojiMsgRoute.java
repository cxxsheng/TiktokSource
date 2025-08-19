package com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.schema;

import X.C2348771Gq8;
import X.InterfaceC2348781Gq9;
import android.content.Context;
import android.os.Bundle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute;
import com.ss.android.ugc.aweme.im.sdk.chat.model.EmojiContent;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class SendEmojiMsgRoute extends BaseActionbarRoute {
    public final String KEY_CONTENT = "biz_content";

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute
    public boolean doIsSupport(String schema, SessionInfo sessionInfo) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute
    public List<String> checkMustHadParam() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"conversation_id", this.KEY_CONTENT});
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute
    public Object doAction(Context context, String url, Bundle bundle) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        final String param = getParam(this.KEY_CONTENT);
        if (param == null) {
            param = "";
        }
        new C2348771Gq8(context, new InterfaceC2348781Gq9() { // from class: X.0uVC
            @Override // X.InterfaceC2348781Gq9
            public final void sendMsg() {
                try {
                    EmojiContent emojiContent = (EmojiContent) GsonUtil.LJ(EmojiContent.class, param);
                    C1724620us5 c1724620us5 = new C1724620us5();
                    c1724620us5.LIZIZ = this.getParam("enter_method");
                    C1743650vMm c1743650vMmLIZIZ = C1743660vMn.LIZIZ(null);
                    c1743650vMmLIZIZ.LIZ.LIZIZ = this.getParam("conversation_id");
                    c1743650vMmLIZIZ.LIZ.LJIIIIZZ = c1724620us5;
                    c1743650vMmLIZIZ.LJIIJ(emojiContent);
                    c1743650vMmLIZIZ.LJII();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.act2.sc.SendEmojiMsgRoute$doAction$1", "senms", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        }).sendMsg();
        return Boolean.TRUE;
    }
}
