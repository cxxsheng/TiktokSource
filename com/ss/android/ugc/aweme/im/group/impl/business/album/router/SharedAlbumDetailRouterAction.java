package com.ss.android.ugc.aweme.im.group.impl.business.album.router;

import X.C1723450uqC;
import X.C1745020vOz;
import X.C399130Fe8;
import X.C556850Llw;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.context.ApplicationUtil;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.router.route.IRouteAction;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.group.impl.business.album.ui.SharedAlbumDetailActivity;

/* loaded from: classes54.dex */
public final class SharedAlbumDetailRouterAction implements IRouteAction {
    @Override // com.bytedance.router.route.IRouteAction
    public Object open(Context context, String str, Bundle bundle) {
        String string;
        if (!C399130Fe8.LIZ()) {
            C556850Llw.LIZ("SharedAlbumDetailRouterAction open failed switch is false", null);
            C1745020vOz.LJII(ApplicationUtil.INSTANCE.getApplication(), R.string.__res_0x7f114070, 0, 12);
            return Boolean.FALSE;
        }
        if (context == null) {
            C556850Llw.LIZ("SharedAlbumDetailRouterAction open failed context is null", null);
            return Boolean.FALSE;
        }
        if (bundle != null && (string = bundle.getString("conversation_id")) != null && string.length() != 0) {
            Conversation conversationLJII = C1723450uqC.LIZ().LJII(string);
            if (conversationLJII != null && conversationLJII.isDissolved()) {
                C1745020vOz.LJII(ApplicationUtil.INSTANCE.getApplication(), R.string.__res_0x7f114aa2, 0, 12);
                C556850Llw.LIZ("SharedAlbumDetailRouterAction open failed due to conversation is dissolved", null);
                return Boolean.FALSE;
            }
            Intent intent = new Intent(context, (Class<?>) SharedAlbumDetailActivity.class);
            intent.putExtras(bundle);
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
            return Boolean.TRUE;
        }
        C556850Llw.LIZ("SharedAlbumDetailRouterAction open failed conversationId is null", null);
        return Boolean.FALSE;
    }
}
