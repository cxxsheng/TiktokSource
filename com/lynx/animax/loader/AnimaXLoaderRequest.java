package com.lynx.animax.loader;

import X.C2349111Gqg;
import X.InterfaceC2349121Gqh;
import com.lynx.animax.base.bridge.JavaOnlyMap;
import java.util.Map;

/* loaded from: classes48.dex */
public class AnimaXLoaderRequest implements InterfaceC2349121Gqh {
    public final String LIZ;
    public final AnimaXLoaderScheme LIZIZ;
    public final Map<String, Object> LIZJ;

    public final C2349111Gqg LIZ() {
        Map<String, Object> map = this.LIZJ;
        if (map != null) {
            Object obj = map.get("image_width");
            Object obj2 = this.LIZJ.get("image_height");
            if ((obj instanceof Integer) && (obj2 instanceof Integer)) {
                return new C2349111Gqg(obj, obj2);
            }
            return null;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x000f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String LIZIZ() {
        /*
            r4 = this;
            java.lang.String r0 = r4.LIZ
            r3 = 0
            if (r0 != 0) goto L4d
            r2 = r3
        L6:
            r1 = r3
        L7:
            java.lang.String r0 = "asset"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L58
            if (r2 != 0) goto L48
            r1 = r3
        L12:
            java.lang.String r0 = "file"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L58
            if (r2 == 0) goto L20
            java.lang.String r3 = r2.getScheme()
        L20:
            java.lang.String r0 = "https"
            boolean r0 = r0.equals(r3)
            if (r0 != 0) goto L58
            java.lang.String r0 = "http"
            boolean r0 = r0.equals(r3)
            if (r0 != 0) goto L58
            java.lang.String r2 = r4.LIZ
            com.lynx.animax.loader.AnimaXLoaderScheme r1 = r4.LIZIZ
            if (r1 == 0) goto L3e
            com.lynx.animax.loader.AnimaXLoaderScheme r0 = com.lynx.animax.loader.AnimaXLoaderScheme.ASSET
            if (r1 != r0) goto L3f
            java.lang.String r2 = X.C1139390feA.LIZ(r2)
        L3e:
            return r2
        L3f:
            com.lynx.animax.loader.AnimaXLoaderScheme r0 = com.lynx.animax.loader.AnimaXLoaderScheme.FILE
            if (r1 != r0) goto L3e
            java.lang.String r2 = X.C1139390feA.LIZIZ(r2)
            return r2
        L48:
            java.lang.String r1 = r2.getScheme()
            goto L12
        L4d:
            android.net.Uri r2 = android.net.Uri.parse(r0)
            if (r2 == 0) goto L6
            java.lang.String r1 = r2.getScheme()
            goto L7
        L58:
            java.lang.String r0 = r4.LIZ
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lynx.animax.loader.AnimaXLoaderRequest.LIZIZ():java.lang.String");
    }

    public static AnimaXLoaderRequest createRequest(String str) {
        return new AnimaXLoaderRequest(str, null);
    }

    public static AnimaXLoaderRequest createRequestWithParams(String str, JavaOnlyMap javaOnlyMap) {
        return new AnimaXLoaderRequest(str, javaOnlyMap);
    }

    public AnimaXLoaderRequest(String str, Map<String, Object> map) {
        this.LIZ = str;
        this.LIZJ = map;
        if (map != null && map.get("scheme") != null) {
            this.LIZIZ = AnimaXLoaderScheme.values()[((Integer) map.get("scheme")).intValue()];
        } else {
            this.LIZIZ = null;
        }
    }
}
