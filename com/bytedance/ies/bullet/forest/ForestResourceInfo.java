package com.bytedance.ies.bullet.forest;

import X.C1529640pnb;
import com.bytedance.forest.model.Response;
import com.bytedance.ies.bullet.service.base.ResourceFrom;
import com.bytedance.ies.bullet.service.base.ResourceInfo;

/* loaded from: classes26.dex */
public final class ForestResourceInfo extends ResourceInfo {
    public final Response LIZ;
    public final ResourceFrom LIZIZ;

    public final Object LIZ() {
        C1529640pnb c1529640pnb;
        Response response = this.LIZ;
        if (!(response instanceof C1529640pnb) || (c1529640pnb = (C1529640pnb) response) == null || !c1529640pnb.LJIL || c1529640pnb.LJIJ() == null) {
            return null;
        }
        return c1529640pnb.LJIJ();
    }

    @Override // com.bytedance.ies.bullet.service.base.ResourceInfo
    public byte[] provideByteArray() {
        Response response = this.LIZ;
        if ((response instanceof C1529640pnb) && ((C1529640pnb) response).LJIL) {
            return null;
        }
        return response.provideBytes();
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x017c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public ForestResourceInfo(android.net.Uri r24, com.bytedance.forest.model.Response r25) {
        /*
            Method dump skipped, instructions count: 436
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.bullet.forest.ForestResourceInfo.<init>(android.net.Uri, com.bytedance.forest.model.Response):void");
    }
}
