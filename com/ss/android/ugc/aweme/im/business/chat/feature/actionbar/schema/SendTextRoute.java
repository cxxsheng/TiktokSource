package com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.schema;

import X.C2348771Gq8;
import X.InterfaceC2348781Gq9;
import android.content.Context;
import android.os.Bundle;
import com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.schema.SendTextRoute;
import com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute;
import com.ss.android.ugc.aweme.im.sdk.chat.model.TextContent;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class SendTextRoute extends BaseActionbarRoute {
    public final String KEY_TEXT = "text";

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute
    public List<String> checkMustHadParam() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"conversation_id", this.KEY_TEXT});
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute
    public Object doAction(Context context, String url, Bundle bundle) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        new C2348771Gq8(context, new InterfaceC2348781Gq9() { // from class: X.0uVB
            @Override // X.InterfaceC2348781Gq9
            public final void sendMsg() {
                C1724620us5 c1724620us5 = new C1724620us5();
                c1724620us5.LIZIZ = this.LIZ.getParam("enter_method");
                C1743650vMm c1743650vMmLIZIZ = C1743660vMn.LIZIZ(null);
                c1743650vMmLIZIZ.LIZ.LIZIZ = this.LIZ.getParam("conversation_id");
                SendTextRoute sendTextRoute = this.LIZ;
                c1743650vMmLIZIZ.LJIIJ(TextContent.obtain(sendTextRoute.getParam(sendTextRoute.KEY_TEXT)));
                c1743650vMmLIZIZ.LJI(c1724620us5);
                c1743650vMmLIZIZ.LJII();
            }
        }).sendMsg();
        return Boolean.TRUE;
    }
}
