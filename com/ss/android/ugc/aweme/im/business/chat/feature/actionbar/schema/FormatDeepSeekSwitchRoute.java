package com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.schema;

import X.C1723450uqC;
import android.content.Context;
import android.os.Bundle;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationSettingInfo;
import com.bytedance.im.core.model.IMError;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.abtest.AbImDeepSeekSwitchExp;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class FormatDeepSeekSwitchRoute extends BaseActionbarRoute {
    public final String KEY_TARGET_SWITCH = "target_switch";
    public final String KEY_CURRENT_SWITCH = "current_switch";

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute
    public List<String> checkMustHadParam() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"conversation_id", this.KEY_TARGET_SWITCH, this.KEY_CURRENT_SWITCH});
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute
    public boolean doIsSupport(String schema, SessionInfo sessionInfo) {
        Object value;
        ConversationSettingInfo settingInfo;
        Map<String, String> ext;
        Intrinsics.checkNotNullParameter(schema, "schema");
        String param = getParam(this.KEY_CURRENT_SWITCH);
        String param2 = getParam("conversation_id");
        if (param2 == null) {
            param2 = "";
        }
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(param2);
        if (conversationLJII == null || (settingInfo = conversationLJII.getSettingInfo()) == null || (ext = settingInfo.getExt()) == null || (value = ext.get("a:ai_ds_switch")) == null) {
            value = AbImDeepSeekSwitchExp.LIZ.getValue();
        }
        if (param != null && Intrinsics.areEqual(value, param)) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute
    public Object doAction(Context context, String url, Bundle bundle) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        String param = getParam("conversation_id");
        if (param == null) {
            param = "";
        }
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(param);
        final String param2 = getParam(this.KEY_TARGET_SWITCH);
        if (param2 == null) {
            return Boolean.FALSE;
        }
        if (conversationLJII != null) {
            ConversationExtKt.LLLIIII(conversationLJII, "a:ai_ds_switch", param2, new IRequestListener<Conversation>() { // from class: X.0uWj
                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onFailure(IMError iMError) {
                    Integer numValueOf;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("error=");
                    if (iMError != null) {
                        numValueOf = Integer.valueOf(iMError.getCode());
                    } else {
                        numValueOf = null;
                    }
                    sb.append(numValueOf);
                    IMLog.i("songhao7777", StringBuilderCache.release(sb));
                }

                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onSuccess(Conversation conversation) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("success=");
                    sb.append(param2);
                    IMLog.i("songhao7777", StringBuilderCache.release(sb));
                    EventBusWrapper.post(new C1720320ul9("key_refresh_actionbar", "deep_seek_switch", true, false, null, false, 48));
                    EventBusWrapper.post(new C21041086a("user_click"));
                }
            });
        }
        return Boolean.TRUE;
    }
}
