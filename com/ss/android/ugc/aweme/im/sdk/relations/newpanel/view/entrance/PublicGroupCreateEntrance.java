package com.ss.android.ugc.aweme.im.sdk.relations.newpanel.view.entrance;

import X.C1838840xqJ;

/* loaded from: classes31.dex */
public final class PublicGroupCreateEntrance extends BaseCreateGroupEntrance {
    public String subTitle;
    public String title;

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.newpanel.view.entrance.BaseCreateGroupEntrance
    public String getSubTitle() {
        return this.subTitle;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.newpanel.view.entrance.BaseCreateGroupEntrance
    public String getTitle() {
        return this.title;
    }

    public PublicGroupCreateEntrance() {
        C1838840xqJ c1838840xqJ = C1838840xqJ.LIZIZ;
        this.title = c1838840xqJ.create().LJIIIZ();
        this.subTitle = c1838840xqJ.create().LJII();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.newpanel.view.entrance.BaseCreateGroupEntrance
    public void setSubTitle(String str) {
        this.subTitle = str;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.newpanel.view.entrance.BaseCreateGroupEntrance
    public void setTitle(String str) {
        this.title = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0021 A[PHI: r5
      0x0021: PHI (r5v2 java.lang.String) = (r5v0 java.lang.String), (r5v4 java.lang.String) binds: [B:13:0x001f, B:11:0x001c] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.ss.android.ugc.aweme.im.sdk.relations.newpanel.view.entrance.BaseCreateGroupEntrance
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void cellClick(android.view.View r7, X.InterfaceC1838970xqW r8) {
        /*
            r6 = this;
            if (r8 == 0) goto L86
            X.0xsS r0 = r8.getPageData()
            if (r0 == 0) goto L86
            com.ss.android.ugc.aweme.im.sdk.relations.newpanel.ContactSelectFragment r0 = r0.LIZ
            com.ss.android.ugc.aweme.im.service.model.ContactParams r2 = r0.r
        Lc:
            java.lang.String r4 = ""
            if (r2 == 0) goto L1e
            java.util.HashMap<java.lang.String, java.lang.String> r1 = r2.LJIIJJI
            if (r1 == 0) goto L1e
            java.lang.String r0 = "enter_from"
            java.lang.Object r5 = r1.get(r0)
            java.lang.String r5 = (java.lang.String) r5
            if (r5 != 0) goto L21
        L1e:
            r5 = r4
            if (r2 == 0) goto L30
        L21:
            java.util.HashMap<java.lang.String, java.lang.String> r1 = r2.LJIIJJI
            if (r1 == 0) goto L30
            java.lang.String r0 = "enter_method"
            java.lang.Object r0 = r1.get(r0)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 == 0) goto L30
            r4 = r0
        L30:
            java.lang.String r0 = X.C1848800y6N.LIZ
            X.C1848800y6N.LJJIJLIJ(r5, r4)
            if (r8 == 0) goto L40
            X.0xsM r0 = r8.LIZ()
            if (r0 == 0) goto L40
            r0.LIZ()
        L40:
            long r1 = java.lang.System.currentTimeMillis()
            java.lang.StringBuilder r3 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "aweme://im/public_group_create?source="
            r3.append(r0)
            java.lang.String r0 = "public_group_base"
            r3.append(r0)
            java.lang.String r0 = "&key_preload="
            r3.append(r0)
            java.lang.String r0 = "111"
            r3.append(r0)
            java.lang.String r0 = "&enter_from="
            r3.append(r0)
            r3.append(r5)
            java.lang.String r0 = "&enter_method="
            r3.append(r0)
            r3.append(r4)
            java.lang.String r0 = "&start_time="
            r3.append(r0)
            r3.append(r1)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r3)
            java.lang.String r0 = "public_group_create_page"
            X.16ET r1 = X.C1726060uuP.LIZ(r1, r0)
            java.lang.String r0 = "smart_router"
            r1.LJFF = r0
            r1.LIZIZ()
            return
        L86:
            r2 = 0
            goto Lc
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.relations.newpanel.view.entrance.PublicGroupCreateEntrance.cellClick(android.view.View, X.0xqW):void");
    }
}
