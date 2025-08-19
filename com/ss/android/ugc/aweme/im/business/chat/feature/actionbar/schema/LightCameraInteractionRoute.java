package com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.schema;

import X.C0FQE;
import X.C1724620us5;
import X.C1737240vCR;
import X.C1738830vF0;
import X.C1738840vF1;
import X.C1743650vMm;
import X.C1743660vMn;
import X.C1848800y6N;
import X.C1849320y7D;
import X.C1866710yZG;
import X.InterfaceC1738850vF2;
import android.content.Context;
import android.os.Bundle;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.emoji.service.EmojiServiceProxy;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute;
import com.ss.android.ugc.aweme.im.sdk.chat.lightcamera.EmojiInteractive;
import com.ss.android.ugc.aweme.im.sdk.chat.lightcamera.LightCameraInteractiveHelper;
import com.ss.android.ugc.aweme.im.sdk.chat.model.EmojiContent;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.profile.model.User;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class LightCameraInteractionRoute extends BaseActionbarRoute {
    public static final C1738840vF1 Companion = new Object() { // from class: X.0vF1
    };

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute
    public List<String> checkMustHadParam() {
        return CollectionsKt__CollectionsJVMKt.listOf("conversation_id");
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute
    public boolean doIsSupport(String schema, SessionInfo sessionInfo) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        if (sessionInfo != null && !sessionInfo.isEnterpriseChat()) {
            User userLIZIZ = C0FQE.LIZIZ();
            if (userLIZIZ == null || userLIZIZ.getCommerceUserLevel() <= 0) {
                EmojiServiceProxy.get().LJJIL();
                if (C1737240vCR.LIZ.LJI(EmojiInteractive.LIZIZ.getValue(), false) != null) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute
    public Object doAction(Context context, String url, Bundle bundle) {
        SessionInfo sessionInfo;
        LinkedHashMap linkedHashMap;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        String param = getParam("conversation_id");
        if (param != null) {
            Serializable serializable = bundle.getSerializable("session_info");
            if (serializable instanceof SessionInfo) {
                sessionInfo = (SessionInfo) serializable;
            } else {
                sessionInfo = null;
            }
            Message message = LightCameraInteractiveHelper.LIZ;
            EmojiServiceProxy.get().LJJIL();
            Emoji emojiLJI = C1737240vCR.LIZ.LJI(EmojiInteractive.LIZIZ.getValue(), false);
            if (emojiLJI != null) {
                C1724620us5 c1724620us5 = new C1724620us5();
                c1724620us5.LIZIZ = "click_action_bar";
                if (sessionInfo != null) {
                    linkedHashMap = new LinkedHashMap();
                    SessionInfo.convertPramsFromLogExtra$default(sessionInfo, linkedHashMap, new String[]{"enter_chat_time", "is_message_unread", "unread_message_cnt"}, false, 4, null);
                } else {
                    linkedHashMap = null;
                }
                c1724620us5.LJJII = linkedHashMap;
                EmojiContent emojiContentObtain = EmojiContent.obtain(emojiLJI);
                C1743650vMm c1743650vMmLIZIZ = C1743660vMn.LIZIZ(null);
                c1743650vMmLIZIZ.LIZ.LIZIZ = param;
                c1743650vMmLIZIZ.LIZ.LJIIIIZZ = c1724620us5;
                C1738830vF0 c1738830vF0 = new C1738830vF0();
                c1738830vF0.LJFF((String) LightCameraInteractiveHelper.LIZLLL.getValue());
                c1738830vF0.LJ(1);
                c1738830vF0.LJII(1);
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                InterfaceC1738850vF2.LIZ.getClass();
                linkedHashMap2.put("a:light_camera", GsonUtil.LJIIJJI(c1738830vF0));
                c1743650vMmLIZIZ.LIZ.LJFF = linkedHashMap2;
                c1743650vMmLIZIZ.LJIIJ(emojiContentObtain);
                c1743650vMmLIZIZ.LJII();
            }
            String str = C1848800y6N.LIZ;
            C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
            c1849320y7D.LJJIFFI("enter_method", "click_action_bar");
            C1866710yZG.LJFF("doing_what_click", c1849320y7D.builder());
        }
        return Boolean.TRUE;
    }
}
