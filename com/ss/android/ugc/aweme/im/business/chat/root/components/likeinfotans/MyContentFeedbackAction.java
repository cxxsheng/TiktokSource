package com.ss.android.ugc.aweme.im.business.chat.root.components.likeinfotans;

import X.C1711330uWe;
import X.C1719280ujT;
import X.C1719590ujy;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import com.bytedance.router.route.IRouteAction;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class MyContentFeedbackAction implements IRouteAction {
    public static final C1719590ujy Companion = new Object() { // from class: X.0ujy
    };
    public String messageId = "";

    public final String getMessageId() {
        return this.messageId;
    }

    public final void setMessageId(String str) {
        this.messageId = str;
    }

    public final void innerOpen(String str, Context context) {
        C1719280ujT c1719280ujTLIZ;
        DiggInfoTransComponent diggInfoTransComponent;
        LiveData liveData;
        Intrinsics.checkNotNullParameter(context, "context");
        if (str != null) {
            this.messageId = Uri.parse(str).getQueryParameter("message_id");
            if ((context instanceof FragmentActivity) && (c1719280ujTLIZ = C1711330uWe.LIZ(context)) != null && (diggInfoTransComponent = (DiggInfoTransComponent) c1719280ujTLIZ.LJIILJJIL(DiggInfoTransComponent.class)) != null && (liveData = (LiveData) diggInfoTransComponent.p.getValue()) != null) {
                liveData.postValue(this);
            }
        }
    }

    @Override // com.bytedance.router.route.IRouteAction
    public Object open(Context context, String str, Bundle bundle) {
        if (context != null) {
            innerOpen(str, context);
            return null;
        }
        return null;
    }
}
