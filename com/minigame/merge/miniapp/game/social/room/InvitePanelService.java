package com.minigame.merge.miniapp.game.social.room;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.serviceapi.hostimpl.aweme.OnInvitePanelCallback;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public abstract class InvitePanelService extends ContextService<BdpAppContext> {
    public abstract boolean checkSupportInvitePanel();

    public abstract boolean isInvitePanelShowing();

    public abstract void showInvitePanel(String str, JSONObject jSONObject, JSONObject jSONObject2, OnInvitePanelCallback onInvitePanelCallback);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InvitePanelService(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
    }
}
