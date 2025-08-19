package com.ss.android.ugc.aweme.miniapp.social;

import android.os.Bundle;
import com.GlobalProxyLancet;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import com.tt.miniapphost.process.helper.AsyncIpcHandler;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public final class InvitePanelCallbackProcessor {
    public static final InvitePanelCallbackProcessor INSTANCE = new InvitePanelCallbackProcessor();

    public final void onShow(AsyncIpcHandler asyncIpcHandler) {
        Bundle bundle = new Bundle();
        bundle.putString("result", "show");
        if (asyncIpcHandler != null) {
            asyncIpcHandler.callback(bundle);
        }
    }

    public final void onClose(AsyncIpcHandler asyncIpcHandler, int i) {
        Bundle bundle = new Bundle();
        bundle.putString("result", "close");
        bundle.putInt("closeType", i);
        if (asyncIpcHandler != null) {
            asyncIpcHandler.callback(bundle);
        }
    }

    public final void onError(AsyncIpcHandler asyncIpcHandler, String str) {
        Bundle bundle = new Bundle();
        bundle.putString("result", "error");
        bundle.putString(BgAudioManagerClient.API_CALLBACK_ERRMSG, str);
        if (asyncIpcHandler != null) {
            asyncIpcHandler.callback(bundle);
        }
    }

    public final void onInviteFail(AsyncIpcHandler asyncIpcHandler, String str) {
        Bundle bundle = new Bundle();
        bundle.putString("result", "inviteFail");
        bundle.putString(BgAudioManagerClient.API_CALLBACK_ERRMSG, str);
        if (asyncIpcHandler != null) {
            asyncIpcHandler.callback(bundle);
        }
    }

    public final void onInviteSuccess(AsyncIpcHandler asyncIpcHandler, JSONObject jSONObject) {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        Bundle bundle = new Bundle();
        bundle.putString("result", "inviteSuccess");
        if (jSONObject != null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        } else {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
        }
        bundle.putString("invite_result", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        if (asyncIpcHandler != null) {
            asyncIpcHandler.callback(bundle);
        }
    }
}
