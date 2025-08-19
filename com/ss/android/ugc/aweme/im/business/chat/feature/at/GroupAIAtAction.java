package com.ss.android.ugc.aweme.im.business.chat.feature.at;

import X.C1740710vI2;
import android.content.Context;
import android.os.Bundle;
import com.ss.android.ugc.aweme.RipsScene;
import com.ss.android.ugc.aweme.im.group.api.rips.GroupAtApi;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImGroupSupportAiSetting;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute;
import com.ss.android.ugc.aweme.rips.RipsDslKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class GroupAIAtAction extends BaseActionbarRoute {
    @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute
    public boolean doIsSupport(String schema, SessionInfo sessionInfo) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        return ImGroupSupportAiSetting.INSTANCE.isEnable();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute
    public Object doAction(Context context, String url, Bundle bundle) throws NumberFormatException {
        int i;
        GroupAtApi groupAtApi;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        if (context == null) {
            context = C1740710vI2.LJ();
        }
        String string = bundle.getString("type");
        if (string != null) {
            i = Integer.parseInt(string);
        } else {
            i = 1;
        }
        if (context != null && (groupAtApi = (GroupAtApi) RipsDslKt.getRipsService(context, GroupAtApi.class, RipsScene.ChatRoom)) != null) {
            groupAtApi.show(i);
        }
        return Boolean.TRUE;
    }
}
