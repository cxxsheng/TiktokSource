package com.ss.android.ugc.aweme.im.business.favoriteawemedialog;

import X.C1721990unq;
import X.C1722000unr;
import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.router.route.IRouteAction;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.InputPanelParams;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class ImMyFavoritePanelRouter implements IRouteAction {
    public static final C1722000unr Companion = new Object() { // from class: X.0unr
    };

    @Override // com.bytedance.router.route.IRouteAction
    public Object open(Context context, String str, Bundle bundle) {
        boolean z;
        if (context != null) {
            z = true;
        } else {
            z = false;
        }
        if (z && str != null && bundle != null) {
            String string = bundle.getString("enter_from", "");
            String string2 = bundle.getString("enter_method", "");
            String string3 = bundle.getString("conversation_id");
            if (string3 != null && string3.length() != 0) {
                SessionInfo sessionInfo = new SessionInfo();
                sessionInfo.setConversationId(string3);
                C1721990unq c1721990unq = new C1721990unq(new InputPanelParams(sessionInfo));
                Intrinsics.checkNotNull(string);
                Intrinsics.checkNotNullParameter(string, "<set-?>");
                c1721990unq.LJIIJ = string;
                Intrinsics.checkNotNull(string2);
                Intrinsics.checkNotNullParameter(string2, "<set-?>");
                c1721990unq.LJIIJJI = string2;
                if (!(context instanceof FragmentActivity)) {
                    context = ActivityStack.getValidTopActivity();
                }
                if (context != null && (context instanceof FragmentActivity)) {
                    c1721990unq.LJII(context, null);
                } else {
                    IMLog2.LIZJ(IMModuleTag.COMMON_SCHEMA, "path = my_favorite_panel, jumpContext is null");
                    return null;
                }
            } else {
                IMLog2.LIZJ(IMModuleTag.COMMON_SCHEMA, "path = my_favorite_panel, conversation_id is null");
                return null;
            }
        }
        return null;
    }
}
