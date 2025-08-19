package com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.aidouble;

import X.C1710550uVO;
import X.C1723450uqC;
import android.content.Context;
import com.ss.android.ugc.aweme.im.sdk.abtest.GroupAIAbilitySettings;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class IMAIDoubleRecommendListRouteAction extends BaseActionbarRoute {
    @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute
    public boolean doIsSupport(String schema, SessionInfo sessionInfo) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        if (((C1710550uVO) GroupAIAbilitySettings.LIZIZ.getValue()).LIZIZ() != 1) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:60:0x014a  */
    @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object doAction(android.content.Context r22, java.lang.String r23, android.os.Bundle r24) {
        /*
            Method dump skipped, instructions count: 364
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.aidouble.IMAIDoubleRecommendListRouteAction.doAction(android.content.Context, java.lang.String, android.os.Bundle):java.lang.Object");
    }

    private final void jump2invitePanel(Context context, String str, String str2, HashMap<String, String> map) {
        AIDoubleManageUtils.LJII(context, str, str2, map);
    }

    private final void jump2openInputPanel(Context context, String str, String str2, HashMap<String, String> map) {
        if (ConversationExtKt.LJIIL(C1723450uqC.LIZ().LJII(str2))) {
            AIDoubleManageUtils.LJFF(str, str2, map);
        } else {
            AIDoubleManageUtils.LJII(context, str, str2, map);
        }
    }
}
