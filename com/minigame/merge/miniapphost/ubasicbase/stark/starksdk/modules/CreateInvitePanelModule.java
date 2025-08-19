package com.minigame.merge.miniapphost.ubasicbase.stark.starksdk.modules;

import android.text.TextUtils;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.serviceapi.hostimpl.aweme.OnInvitePanelCallback;
import com.bytedance.unbridge.IBridgeModule;
import com.bytedance.unbridge.UNBridge;
import com.bytedance.unbridge.UNBridgeContext;
import com.bytedance.unbridge.annotation.UNBridgeMethod;
import com.bytedance.unbridge.annotation.UNBridgeParam;
import com.minigame.merge.miniapp.game.social.room.InvitePanelService;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class CreateInvitePanelModule implements IBridgeModule {
    public final String LIZ;
    public final BdpAppContext LIZIZ;

    public CreateInvitePanelModule(BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.LIZ = "CreateInvitePanelModule";
        this.LIZIZ = appContext;
    }

    public final void onInvitePanelStateChange(String state, String str) throws JSONException {
        Intrinsics.checkNotNullParameter(state, "state");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("state", state);
        if (str == null) {
            str = "";
        }
        jSONObject.put("msg", str);
        UNBridge.call("OnInviteStateChange", jSONObject);
    }

    @UNBridgeMethod
    public final void createInvitePanel(@UNBridgeParam UNBridgeContext context, @UNBridgeParam("roomId") String roomId, @UNBridgeParam("query") JSONObject jSONObject, @UNBridgeParam(MiPushMessage.KEY_EXTRA) JSONObject jSONObject2) throws JSONException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        BdpLogger.d(this.LIZ, "createInvitePanel");
        if (TextUtils.isEmpty(roomId)) {
            context.callBackFailed(20000, "roomId is empty");
            return;
        }
        InvitePanelService invitePanelService = (InvitePanelService) this.LIZIZ.getService(InvitePanelService.class);
        if (!invitePanelService.checkSupportInvitePanel()) {
            context.callBackFailed(10301, "feature is not supported in app");
        } else if (invitePanelService.isInvitePanelShowing()) {
            context.callBackFailed(21100, "already inviting error");
        } else {
            invitePanelService.showInvitePanel(roomId, jSONObject, jSONObject2, new OnInvitePanelCallback() { // from class: X.0JSt
                @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.OnInvitePanelCallback
                public final void onInviteClick() {
                }

                @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.OnInvitePanelCallback
                public final void onShow() throws JSONException {
                    this.LIZ.onInvitePanelStateChange("show", null);
                }

                @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.OnInvitePanelCallback
                public final void onError(String str) throws JSONException {
                    this.LIZ.onInvitePanelStateChange("error", str);
                }

                @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.OnInvitePanelCallback
                public final void onClose(int i) throws JSONException {
                    this.LIZ.onInvitePanelStateChange("close", null);
                }

                @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.OnInvitePanelCallback
                public final void onInviteFail(String str) throws JSONException {
                    this.LIZ.onInvitePanelStateChange("inviteFail", null);
                }

                @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.OnInvitePanelCallback
                public final void onInviteSuccess(JSONObject jSONObject3) throws JSONException {
                    this.LIZ.onInvitePanelStateChange("inviteSuccess", null);
                }
            });
            context.callBackResult(new HashMap());
        }
    }
}
