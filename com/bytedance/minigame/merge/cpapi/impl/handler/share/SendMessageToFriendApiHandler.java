package com.bytedance.minigame.merge.cpapi.impl.handler.share;

import X.C0J9U;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsSendMessageToFriendApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.share.MessageSendCallback;
import com.bytedance.minigame.merge.cpapi.impl.handler.share.SendMessageDialog;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public final class SendMessageToFriendApiHandler extends AbsSendMessageToFriendApiHandler {
    public JSONObject gameUserInfo;
    public JSONObject shareInfoObj;

    public final JSONObject getGameUserInfo() {
        return this.gameUserInfo;
    }

    public final JSONObject getShareInfoObj() {
        return this.shareInfoObj;
    }

    public final void setGameUserInfo(JSONObject jSONObject) {
        this.gameUserInfo = jSONObject;
    }

    public final void setShareInfoObj(JSONObject jSONObject) {
        this.shareInfoObj = jSONObject;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SendMessageToFriendApiHandler(IApiRuntime apiRuntime, ApiInfoEntity apiEntityInfo) {
        super(apiRuntime, apiEntityInfo);
        Intrinsics.checkNotNullParameter(apiRuntime, "apiRuntime");
        Intrinsics.checkNotNullParameter(apiEntityInfo, "apiEntityInfo");
    }

    @Override // com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsSendMessageToFriendApiHandler
    public void handleApi(AbsSendMessageToFriendApiHandler.ParamsParser paramParser, ApiInvokeInfo apiInvokeInfo) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        JSONObject query = paramParser.getQuery();
        final JSONObject jSONObject = null;
        if (query != null) {
            jSONObjectOptJSONObject = query.optJSONObject("game_user_info");
        } else {
            jSONObjectOptJSONObject = null;
        }
        this.gameUserInfo = jSONObjectOptJSONObject;
        if (jSONObjectOptJSONObject == null) {
            callbackNotContainsGameUserInfo();
            return;
        }
        JSONObject query2 = paramParser.getQuery();
        if (query2 != null) {
            jSONObjectOptJSONObject2 = query2.optJSONObject("share_info");
        } else {
            jSONObjectOptJSONObject2 = null;
        }
        this.shareInfoObj = jSONObjectOptJSONObject2;
        if (jSONObjectOptJSONObject2 == null) {
            callbackNotContainsShareInfo();
            return;
        }
        JSONObject query3 = paramParser.getQuery();
        if (query3 != null) {
            query3.remove("share_info");
            query3.remove("game_user_info");
            jSONObject = query3;
        }
        C0J9U.LIZLLL(new Runnable() { // from class: com.bytedance.minigame.merge.cpapi.impl.handler.share.SendMessageToFriendApiHandler.handleApi.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                SendMessageDialog.Companion companion = SendMessageDialog.Companion;
                BdpAppContext context = SendMessageToFriendApiHandler.this.getContext();
                JSONObject jSONObject2 = jSONObject;
                JSONObject shareInfoObj = SendMessageToFriendApiHandler.this.getShareInfoObj();
                JSONObject gameUserInfo = SendMessageToFriendApiHandler.this.getGameUserInfo();
                final SendMessageToFriendApiHandler sendMessageToFriendApiHandler = SendMessageToFriendApiHandler.this;
                companion.sendMessage(context, jSONObject2, shareInfoObj, gameUserInfo, "cp_api", new MessageSendCallback() { // from class: com.bytedance.minigame.merge.cpapi.impl.handler.share.SendMessageToFriendApiHandler.handleApi.1.1
                    @Override // com.bytedance.minigame.merge.cpapi.impl.handler.share.MessageSendCallback
                    public void onResult(int i, String str, int i2) {
                        MessageSendCallback.Companion companion2 = MessageSendCallback.Companion;
                        if (i == companion2.getRESILT_SEND_SUCCEED()) {
                            sendMessageToFriendApiHandler.callbackOk();
                            return;
                        }
                        if (i == companion2.getRESULT_SEND_CANCEL()) {
                            sendMessageToFriendApiHandler.callbackFailCancel();
                            return;
                        }
                        if (i == companion2.getRESULT_SEND_FAIL()) {
                            SendMessageToFriendApiHandler sendMessageToFriendApiHandler2 = sendMessageToFriendApiHandler;
                            if (str == null) {
                                str = "";
                            }
                            sendMessageToFriendApiHandler2.callbackShareFailed(str);
                            return;
                        }
                        if (i == companion2.getRESULT_SEND_INVALID()) {
                            SendMessageToFriendApiHandler sendMessageToFriendApiHandler3 = sendMessageToFriendApiHandler;
                            if (str == null) {
                                str = "";
                            }
                            sendMessageToFriendApiHandler3.callbackParamInvalid(str);
                            return;
                        }
                        SendMessageToFriendApiHandler sendMessageToFriendApiHandler4 = sendMessageToFriendApiHandler;
                        sendMessageToFriendApiHandler4.callbackUnknownError(sendMessageToFriendApiHandler4.getApiName());
                    }
                });
            }
        }, true);
    }
}
