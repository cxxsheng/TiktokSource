package com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.schema;

import android.content.Context;
import android.os.Bundle;
import com.ss.android.ugc.aweme.RipsScene;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.PanelApi;
import com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute;
import com.ss.android.ugc.aweme.rips.RipsDslKt;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class OpenGifSearchDialogRoute extends BaseActionbarRoute {
    @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute
    public List<String> checkMustHadParam() {
        return CollectionsKt__CollectionsJVMKt.listOf("conversation_id");
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute
    public Object doAction(Context context, String url, Bundle bundle) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        if (context == null) {
            return Boolean.FALSE;
        }
        PanelApi panelApi = (PanelApi) RipsDslKt.getRipsService(context, PanelApi.class, RipsScene.ChatRoom);
        if (panelApi != null) {
            panelApi.searchGifWithWord("", 4, getParam("enter_from"));
            return Boolean.TRUE;
        }
        return Boolean.FALSE;
    }
}
