package com.ss.android.ugc.aweme.im.sdk.chat.shoottogether;

import android.content.Context;
import android.os.Bundle;
import com.bytedance.router.route.IRouteAction;
import kotlin.Unit;

/* loaded from: classes6.dex */
public final class InviteMemberForAIPhotoRouteAction implements IRouteAction {
    @Override // com.bytedance.router.route.IRouteAction
    public /* bridge */ /* synthetic */ Object open(Context context, String str, Bundle bundle) {
        m910open(context, str, bundle);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0018 A[PHI: r3
      0x0018: PHI (r3v2 java.lang.String) = (r3v0 java.lang.String), (r3v3 java.lang.String) binds: [B:10:0x0016, B:8:0x0013] A[DONT_GENERATE, DONT_INLINE]] */
    /* renamed from: open, reason: collision with other method in class */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void m910open(android.content.Context r8, java.lang.String r9, android.os.Bundle r10) {
        /*
            r7 = this;
            r1 = r8
            if (r10 == 0) goto L24
            java.lang.String r0 = "conversation_id"
            java.lang.String r2 = r10.getString(r0)
        L9:
            java.lang.String r4 = ""
            if (r10 == 0) goto L15
            java.lang.String r0 = "enter_from"
            java.lang.String r3 = r10.getString(r0)
            if (r3 != 0) goto L18
        L15:
            r3 = r4
            if (r10 == 0) goto L21
        L18:
            java.lang.String r0 = "enter_method"
            java.lang.String r0 = r10.getString(r0)
            if (r0 == 0) goto L21
            r4 = r0
        L21:
            if (r2 != 0) goto L26
            return
        L24:
            r2 = 0
            goto L9
        L26:
            if (r1 != 0) goto L2c
            android.app.Activity r1 = com.ss.android.ugc.aweme.utils.ActivityStack.getTopActivity()
        L2c:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            r0 = 160(0xa0, float:2.24E-43)
            kotlin.jvm.internal.AFLambdaS367S0000000_13 r6 = kotlin.jvm.internal.AFLambdaS367S0000000_13.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS367S0000000_13 r6 = (kotlin.jvm.internal.AFLambdaS367S0000000_13) r6
            r5 = 0
            com.ss.android.ugc.aweme.im.sdk.chat.shoottogether.ShootTogetherGroupPanelUtils.LIZIZ(r1, r2, r3, r4, r5, r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.chat.shoottogether.InviteMemberForAIPhotoRouteAction.m910open(android.content.Context, java.lang.String, android.os.Bundle):void");
    }
}
