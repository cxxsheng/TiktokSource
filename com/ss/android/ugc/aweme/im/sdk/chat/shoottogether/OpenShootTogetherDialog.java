package com.ss.android.ugc.aweme.im.sdk.chat.shoottogether;

import X.C0MHB;
import X.C0MHL;
import X.C1723450uqC;
import X.C560410Lrg;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.route.IRouteAction;
import com.ss.android.ugc.aweme.im.sdk.chat.utils.ShootTogetherHelper;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class OpenShootTogetherDialog implements IRouteAction {
    public static final C560410Lrg Companion = new Object() { // from class: X.0Lrg
    };

    @Override // com.bytedance.router.route.IRouteAction
    public Object open(Context context, String str, Bundle bundle) {
        FragmentActivity fragmentActivity;
        Uri uri = Uri.parse(str);
        String queryParameter = uri.getQueryParameter("cid");
        String queryParameter2 = uri.getQueryParameter("enter_from");
        String queryParameter3 = uri.getQueryParameter("enter_method");
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(queryParameter);
        if (queryParameter != null && conversationLJII != null) {
            ShootTogetherHelper shootTogetherHelper = ShootTogetherHelper.LIZ;
            if (!ShootTogetherHelper.LJIIIIZZ(true)) {
                boolean zIsGroupChat = conversationLJII.isGroupChat();
                String conversationId = conversationLJII.getConversationId();
                Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
                shootTogetherHelper.getClass();
                if (ShootTogetherHelper.LJIIJ(conversationId, zIsGroupChat, true, false)) {
                    if (context != null && (context instanceof FragmentActivity)) {
                        fragmentActivity = (FragmentActivity) context;
                    } else {
                        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                        if (currentActivity instanceof FragmentActivity) {
                            fragmentActivity = (FragmentActivity) currentActivity;
                        }
                        IMLog2.LJIIJ(IMModuleTag.SHOOT_TOGETHER, "OpenShootTogetherDialog activity is null", null);
                        return Boolean.FALSE;
                    }
                    if (fragmentActivity != null) {
                        C0MHB c0mhb = new C0MHB(fragmentActivity);
                        c0mhb.LIZIZ = queryParameter2;
                        c0mhb.LIZJ = queryParameter3;
                        c0mhb.LJ = queryParameter;
                        new C0MHL(c0mhb).LIZLLL();
                        return Boolean.TRUE;
                    }
                    IMLog2.LJIIJ(IMModuleTag.SHOOT_TOGETHER, "OpenShootTogetherDialog activity is null", null);
                    return Boolean.FALSE;
                }
            }
            IMModuleTag iMModuleTag = IMModuleTag.SHOOT_TOGETHER;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("OpenShootTogetherDialog cid:");
            sb.append(queryParameter);
            sb.append(" is not valid");
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            return Boolean.FALSE;
        }
        IMLog2.LJIIJ(IMModuleTag.SHOOT_TOGETHER, "OpenShootTogetherDialog conId is null", null);
        DuxToast.showText(AppContextManager.INSTANCE.getApplicationContext(), "暂不支持");
        return Boolean.FALSE;
    }
}
