package com.ss.android.ugc.aweme.im.sdk.relations.newpanel.mangguo;

import X.C1123370fEK;
import com.bytedance.router.route.IRouteAction;

/* loaded from: classes19.dex */
public final class MangoIncentiveContactAction implements IRouteAction {
    public static final C1123370fEK Companion = new Object() { // from class: X.0fEK
    };

    /* JADX WARN: Removed duplicated region for block: B:12:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00b6 A[PHI: r8
      0x00b6: PHI (r8v1 boolean) = (r8v0 boolean), (r8v4 boolean) binds: [B:21:0x00b2, B:8:0x0037] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00c3  */
    @Override // com.bytedance.router.route.IRouteAction
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object open(android.content.Context r16, java.lang.String r17, android.os.Bundle r18) {
        /*
            r15 = this;
            com.ss.android.ugc.aweme.im.service.utils.IMModuleTag r3 = com.ss.android.ugc.aweme.im.service.utils.IMModuleTag.MANGO_CONTACT
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "MangoIncentiveContactAction url: "
            r2.append(r0)
            r0 = r17
            r2.append(r0)
            java.lang.String r0 = ", extra: "
            r2.append(r0)
            r1 = r18
            r2.append(r1)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r2)
            r2 = 0
            com.ss.android.ugc.aweme.im.service.utils.IMLog2.LJIIJ(r3, r0, r2)
            r7 = 0
            if (r1 == 0) goto Lb1
            java.lang.String r0 = "isPrivate"
            java.lang.String r0 = r1.getString(r0)
            if (r0 == 0) goto Lb1
            boolean r8 = java.lang.Boolean.parseBoolean(r0)
        L31:
            java.lang.String r0 = "height"
            java.lang.String r0 = r1.getString(r0)
            if (r0 == 0) goto Lb6
            int r0 = java.lang.Integer.parseInt(r0)
            java.lang.Integer r9 = java.lang.Integer.valueOf(r0)
        L41:
            java.lang.String r0 = "taskId"
            java.lang.String r6 = r1.getString(r0)
            java.lang.String r0 = "taskToken"
            java.lang.String r5 = r1.getString(r0)
            java.lang.String r0 = "taskGroup"
            java.lang.String r4 = r1.getString(r0)
            java.lang.String r0 = "scene"
            java.lang.String r3 = r1.getString(r0)
            java.lang.String r0 = "inviteEnterFrom"
            java.lang.String r10 = r1.getString(r0)
            java.lang.String r0 = "directOpenRadarGroup"
            java.lang.String r0 = r1.getString(r0)
            if (r0 == 0) goto L6b
            boolean r7 = java.lang.Boolean.parseBoolean(r0)
        L6b:
            java.lang.String r0 = "pitayaCellTailString"
            java.lang.String r14 = r1.getString(r0)
            java.lang.String r0 = "enterFromFirst"
            java.lang.String r11 = r1.getString(r0)
            java.lang.String r0 = "enterFromSecond"
            java.lang.String r12 = r1.getString(r0)
            java.lang.String r0 = "tokenEnterFrom"
            java.lang.String r1 = r1.getString(r0)
        L83:
            if (r5 == 0) goto Laa
            java.lang.String r0 = "open Dialog with taskToken"
            com.ss.android.ugc.aweme.im.service.utils.IMLog.i(r0)
            com.ss.android.ugc.aweme.im.service.model.incentivechat.PitayaTaskInfo r13 = new com.ss.android.ugc.aweme.im.service.model.incentivechat.PitayaTaskInfo
            r13.<init>()
            r13.setTaskId(r6)
            r13.setTaskToken(r5)
            r13.setTaskGroupId(r4)
            r13.setScene(r3)
            r13.setTokenEnterFrom(r1)
        L9e:
            if (r7 == 0) goto Lc3
            X.0yGU r0 = X.C1855070yGU.LIZIZ
            X.0xzl r0 = r0.LJ()
            r0.LJ(r13, r10)
            return r2
        Laa:
            java.lang.String r0 = "open Dialog without taskToken"
            com.ss.android.ugc.aweme.im.service.utils.IMLog.i(r0)
            r13 = r2
            goto L9e
        Lb1:
            r8 = 0
            if (r1 == 0) goto Lb6
            goto L31
        Lb6:
            r9 = r2
            if (r1 != 0) goto L41
            r6 = r2
            r5 = r2
            r4 = r2
            r3 = r2
            r10 = r2
            r14 = r2
            r11 = r2
            r12 = r2
            r1 = r2
            goto L83
        Lc3:
            X.0yGU r0 = X.C1855070yGU.LIZIZ
            X.0xzB r7 = r0.LJFF()
            r7.LJIILJJIL(r8, r9, r10, r11, r12, r13, r14)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.relations.newpanel.mangguo.MangoIncentiveContactAction.open(android.content.Context, java.lang.String, android.os.Bundle):java.lang.Object");
    }
}
