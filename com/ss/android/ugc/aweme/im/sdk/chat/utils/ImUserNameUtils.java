package com.ss.android.ugc.aweme.im.sdk.chat.utils;

import X.C1723450uqC;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.scene.Scene;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.xiaomi.mipush.sdk.MiPushMessage;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes29.dex */
public final class ImUserNameUtils {
    public static final /* synthetic */ int LIZ = 0;

    public static JSONObject LIZ(String str, String str2, IMUser iMUser, long j, String str3, String str4) throws JSONException {
        Conversation conversationLJII;
        String uid;
        int followStatus;
        int i = 0;
        if (str2 != null && str2.length() != 0) {
            conversationLJII = C1723450uqC.LIZ().LJII(str2);
        } else {
            conversationLJII = null;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(Scene.SCENE_SERVICE, str);
        jSONObject.put("from_uid", PlatformAbility.LIZIZ.getAccount().getCurUserId());
        if (iMUser == null || (uid = iMUser.getUid()) == null) {
            uid = GeckoXAdapter.INVALID_BUCKET_ID;
        }
        jSONObject.put("to_uid", uid);
        if (conversationLJII != null) {
            jSONObject.put("conv_id", conversationLJII.getConversationId());
            jSONObject.put("conv_short_id", conversationLJII.getConversationShortId());
        }
        jSONObject.put("type", str3);
        jSONObject.put(MiPushMessage.KEY_CONTENT, str4);
        jSONObject.put("content_time", j);
        if (iMUser != null) {
            followStatus = iMUser.getFollowStatus();
            if (followStatus != 4) {
            }
            jSONObject.put("relation", i);
            return jSONObject;
        }
        followStatus = -1;
        i = followStatus;
        jSONObject.put("relation", i);
        return jSONObject;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x01f7  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01e5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.Map LIZIZ(java.lang.String r23, java.util.Map r24, java.lang.String r25, X.InterfaceC1712690uYq r26, boolean r27, boolean r28) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 712
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.chat.utils.ImUserNameUtils.LIZIZ(java.lang.String, java.util.Map, java.lang.String, X.0uYq, boolean, boolean):java.util.Map");
    }
}
