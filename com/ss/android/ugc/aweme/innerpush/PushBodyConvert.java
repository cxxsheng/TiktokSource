package com.ss.android.ugc.aweme.innerpush;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.push.PushBody;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushMessage;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushTemplateInfo;
import com.ss.android.ugc.aweme.innerpush.tools.InnerPushLog2;
import com.ss.android.ugc.aweme.innerpush.tools.InnerPushModuleTag;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes44.dex */
public final class PushBodyConvert {
    public static final PushBodyConvert INSTANCE = new PushBodyConvert();

    public final InnerPushMessage covertPushBody(PushBody pushBody) {
        if (pushBody == null) {
            return null;
        }
        InnerPushMessage innerPushMessage = new InnerPushMessage();
        innerPushMessage.setPushBody(pushBody);
        innerPushMessage.setBusinessType(pushBody.x);
        innerPushMessage.setPushShowType(pushBody.w);
        innerPushMessage.setId(pushBody.b);
        innerPushMessage.setTitle(pushBody.title);
        innerPushMessage.setText(pushBody.text);
        innerPushMessage.setOpenUrl(pushBody.n);
        innerPushMessage.setImageUrl(pushBody.l);
        try {
            String groupId = pushBody.d;
            Intrinsics.checkNotNullExpressionValue(groupId, "groupId");
            innerPushMessage.setGroupId(Long.parseLong(groupId));
        } catch (NumberFormatException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.inn.pus20", "cov1pusbo", "java/lang/NumberFormatException", ProfileManager.VERSION);
        }
        innerPushMessage.setExtraStr(pushBody.h);
        if (!TextUtils.isEmpty(pushBody.h)) {
            try {
                JSONObject jSONObject = new JSONObject(pushBody.h);
                innerPushMessage.setTemplateTag(jSONObject.optString("template_tag"));
                innerPushMessage.setTemplateId(Long.valueOf(jSONObject.optLong("template_id")));
                innerPushMessage.setTemplateInfo((InnerPushTemplateInfo) GsonUtil.fromJson(jSONObject.optString("inner_push"), InnerPushTemplateInfo.class));
                return innerPushMessage;
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.inn.pus20", "cov1pusbo", "java/lang/Exception", ProfileManager.VERSION);
                InnerPushLog2.e(InnerPushModuleTag.ERROR, "parse psort template info failed", null, null);
            }
        }
        return innerPushMessage;
    }
}
