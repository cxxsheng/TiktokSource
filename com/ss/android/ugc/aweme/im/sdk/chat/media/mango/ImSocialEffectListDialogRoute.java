package com.ss.android.ugc.aweme.im.sdk.chat.media.mango;

import X.C1723450uqC;
import X.C1854550yFe;
import X.InterfaceC2256421DDh;
import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import bytekn.foundation.logger.Log;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class ImSocialEffectListDialogRoute extends BaseActionbarRoute {
    @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute
    public Object doAction(Context context, String url, Bundle bundle) {
        final String str;
        FragmentActivity fragmentActivity;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Log.INSTANCE.d("ch.kb", "ImSocialEffectListDialogRoute doAction");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("mango/route/dialog, in doAction, context=");
        sb.append(context);
        sb.append(", url=");
        sb.append(url);
        IMLog.i(StringBuilderCache.release(sb));
        final String param = getParam("conversation_id");
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(param);
        if (conversationLJII != null) {
            conversationLJII.isGroupChat();
        }
        SessionInfo sessionInfoLJJIJ = C1854550yFe.LJJIJ(param);
        if (sessionInfoLJJIJ != null && sessionInfoLJJIJ.getFromHalfScreen()) {
            str = "chat_half";
        } else {
            str = "chat";
        }
        if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
            final String param2 = getParam("enter_method");
            final String param3 = getParam("ug_task_id");
            final String param4 = getParam("ug_task_token");
            final String param5 = getParam("ug_task_group");
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("mango/route, cid = ");
            sb2.append(param);
            IMLog.i(StringBuilderCache.release(sb2));
            EffectGameDialogFragment effectGameDialogFragment = new EffectGameDialogFragment();
            effectGameDialogFragment.setRouteDataDelegate(new InterfaceC2256421DDh() { // from class: X.1DDJ
                @Override // X.InterfaceC2256421DDh
                public final boolean LIZJ() {
                    return true;
                }

                @Override // X.InterfaceC2256421DDh
                public final String LIZ() {
                    return param3;
                }

                @Override // X.InterfaceC2256421DDh
                public final String LIZIZ() {
                    return param5;
                }

                @Override // X.InterfaceC2256421DDh
                public final String LIZLLL() {
                    return param4;
                }

                @Override // X.InterfaceC2256421DDh
                public final String getCid() {
                    return param;
                }

                @Override // X.InterfaceC2256421DDh
                public final String getEnterFrom() {
                    return str;
                }

                @Override // X.InterfaceC2256421DDh
                public final String getEnterMethod() {
                    return param2;
                }
            });
            FragmentManager supportFragmentManager = fragmentActivity.getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            if (!supportFragmentManager.isStateSaved() && !supportFragmentManager.isDestroyed()) {
                effectGameDialogFragment.show(supportFragmentManager, (String) null);
            }
        }
        return Boolean.TRUE;
    }
}
