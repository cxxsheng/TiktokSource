package com.ss.android.ugc.aweme.im.group.impl.business.setting.route;

import X.C395290FVc;
import X.C395700FWr;
import android.content.Context;
import com.bytedance.router.route.IRouteAction;

/* loaded from: classes54.dex */
public final class GroupAISettingRouteAction implements IRouteAction {
    public static final C395290FVc Companion = new Object() { // from class: X.0FVc
    };

    private final void openAISettingActivity(Context context, String str) {
        if (str != null) {
            C395700FWr.LIZ(context, str);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0089  */
    @Override // com.bytedance.router.route.IRouteAction
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object open(android.content.Context r7, java.lang.String r8, android.os.Bundle r9) {
        /*
            r6 = this;
            if (r7 != 0) goto L5
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            return r0
        L5:
            if (r8 != 0) goto La
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            return r0
        La:
            android.net.Uri r1 = android.net.Uri.parse(r8)
            java.lang.String r0 = "guideable"
            java.lang.String r3 = com.bytedance.ies.bullet.service.base.utils.ExtKt.safeGetQueryParameter(r1, r0)
            java.lang.String r0 = "cid"
            java.lang.String r2 = com.bytedance.ies.bullet.service.base.utils.ExtKt.safeGetQueryParameter(r1, r0)
            X.14qf r0 = X.C1723450uqC.LIZ()
            com.bytedance.im.core.model.Conversation r1 = r0.LJII(r2)
            boolean r0 = com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt.LJI(r7, r1)
            if (r0 == 0) goto L84
            java.lang.String r0 = "1"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r0)
            if (r0 == 0) goto L8d
            X.0vXK r0 = com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig.Companion
            r0.getClass()
            com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig r0 = X.C1750190vXK.LIZ()
            boolean r0 = r0.getGroupAIAssistantGuideDialogShownFlag()
            if (r0 != 0) goto L89
            if (r1 == 0) goto L89
            boolean r0 = com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt.LLILL(r1)
            if (r0 == 0) goto L89
            if (r2 != 0) goto L87
            java.lang.String r0 = ""
        L4b:
            boolean r0 = X.C397460FbR.LIZIZ(r0)
            if (r0 != 0) goto L89
            java.lang.Class<androidx.fragment.app.FragmentActivity> r0 = androidx.fragment.app.FragmentActivity.class
            java.lang.Object r0 = X.C0FXG.LIZIZ(r7, r0)
            androidx.fragment.app.FragmentActivity r0 = (androidx.fragment.app.FragmentActivity) r0
            if (r0 == 0) goto L84
            X.0FVb r1 = com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.assistant.dialog.GroupAIAssistantGuideDialog.Companion
            androidx.fragment.app.FragmentManager r5 = r0.getSupportFragmentManager()
            java.lang.String r0 = "getSupportFragmentManager(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r0)
            long r3 = X.C522410KUa.LJ(r2)
            r1.getClass()
            com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.assistant.dialog.GroupAIAssistantGuideDialog r2 = new com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.assistant.dialog.GroupAIAssistantGuideDialog
            r2.<init>()
            android.os.Bundle r1 = new android.os.Bundle
            r1.<init>()
            java.lang.String r0 = "con_short_id"
            r1.putLong(r0, r3)
            r2.setArguments(r1)
            java.lang.String r0 = "GroupAssistantAIDetailDialog"
            r2.show(r5, r0)
        L84:
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            return r0
        L87:
            r0 = r2
            goto L4b
        L89:
            r6.openAISettingActivity(r7, r2)
            goto L84
        L8d:
            r6.openAISettingActivity(r7, r2)
            goto L84
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.group.impl.business.setting.route.GroupAISettingRouteAction.open(android.content.Context, java.lang.String, android.os.Bundle):java.lang.Object");
    }
}
