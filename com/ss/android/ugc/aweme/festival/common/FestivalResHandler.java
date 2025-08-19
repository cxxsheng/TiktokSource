package com.ss.android.ugc.aweme.festival.common;

import android.graphics.drawable.Drawable;
import android.util.LruCache;

/* loaded from: classes40.dex */
public final class FestivalResHandler {
    public static final LruCache<String, Drawable> LIZ = new LruCache<>(20);

    static {
        new LruCache(20);
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x009f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.graphics.drawable.Drawable LIZ() {
        /*
            java.lang.String r0 = "avatar_hat.png"
            android.util.LruCache<java.lang.String, android.graphics.drawable.Drawable> r4 = com.ss.android.ugc.aweme.festival.common.FestivalResHandler.LIZ
            java.lang.Object r0 = r4.get(r0)
            android.graphics.drawable.Drawable r0 = (android.graphics.drawable.Drawable) r0
            if (r0 == 0) goto Ld
            return r0
        Ld:
            java.lang.String r3 = "avatar_hat.png"
            X.19dS r0 = X.C21625519dS.c
            if (r0 != 0) goto L26
            java.lang.Class<X.19dS> r1 = X.C21625519dS.class
            monitor-enter(r1)
            X.19dS r0 = X.C21625519dS.c     // Catch: java.lang.Throwable -> L23
            if (r0 != 0) goto L21
            X.19dS r0 = new X.19dS     // Catch: java.lang.Throwable -> L23
            r0.<init>()     // Catch: java.lang.Throwable -> L23
            X.C21625519dS.c = r0     // Catch: java.lang.Throwable -> L23
        L21:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L23
            goto L26
        L23:
            r0 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L23
            throw r0
        L26:
            X.19dS r6 = X.C21625519dS.c
            java.lang.String r1 = r6.a
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            r5 = 0
            if (r0 == 0) goto L6e
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = X.C21625519dS.b
            r2.append(r0)
            java.lang.String r0 = java.io.File.separator
            r2.append(r0)
            X.1FZl r0 = X.C0W45.LIZ()
            if (r0 != 0) goto Ld9
            r0 = r5
        L46:
            if (r0 == 0) goto Ld7
            com.ss.android.ugc.aweme.base.model.UrlModel r1 = r0.LIZIZ
            if (r1 == 0) goto Ld7
            java.util.List r0 = r1.getUrlList()
            boolean r0 = com.bytedance.common.utility.collection.CollectionUtils.isEmpty(r0)
            if (r0 != 0) goto Ld7
            java.util.List r1 = r1.getUrlList()
            r0 = 0
            java.lang.Object r0 = r1.get(r0)
            java.lang.String r0 = (java.lang.String) r0
        L61:
            java.lang.String r0 = com.bytedance.common.utility.DigestUtils.md5Hex(r0)
            r2.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r2)
            r6.a = r1
        L6e:
            java.io.File r2 = new java.io.File
            r2.<init>(r1)
            boolean r0 = r2.exists()
            if (r0 == 0) goto L7f
            boolean r0 = r2.isDirectory()
            if (r0 != 0) goto L80
        L7f:
            r2 = r5
        L80:
            if (r2 == 0) goto L9f
            boolean r0 = r2.exists()
            if (r0 == 0) goto L9f
            boolean r0 = r2.isDirectory()
            if (r0 == 0) goto L9f
            java.io.File r1 = new java.io.File
            r1.<init>(r2, r3)
            boolean r0 = r1.exists()
            if (r0 == 0) goto L9f
            boolean r0 = r1.isFile()
            if (r0 != 0) goto La0
        L9f:
            r1 = r5
        La0:
            if (r1 == 0) goto Lcf
            boolean r0 = r1.exists()
            if (r0 == 0) goto Lcf
            java.lang.String r0 = r1.getPath()
            android.graphics.drawable.Drawable r5 = android.graphics.drawable.Drawable.createFromPath(r0)
            boolean r0 = r5 instanceof android.graphics.drawable.BitmapDrawable
            if (r0 == 0) goto Lcf
            r3 = r5
            android.graphics.drawable.BitmapDrawable r3 = (android.graphics.drawable.BitmapDrawable) r3
            com.bytedance.ies.ugc.appcontext.AppContextManager r2 = com.bytedance.ies.ugc.appcontext.AppContextManager.INSTANCE
            android.content.Context r0 = r2.getApplicationContext()
            int r1 = com.bytedance.common.utility.UIUtils.getDpi(r0)
            android.content.Context r0 = r2.getApplicationContext()
            int r0 = com.bytedance.common.utility.UIUtils.getDpi(r0)
            int r1 = r1 * r0
            int r0 = r1 / 480
            r3.setTargetDensity(r0)
        Lcf:
            if (r5 == 0) goto Ld6
            java.lang.String r0 = "avatar_hat.png"
            r4.put(r0, r5)
        Ld6:
            return r5
        Ld7:
            r0 = r5
            goto L61
        Ld9:
            X.19dT r0 = r0.LIZJ()
            goto L46
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.festival.common.FestivalResHandler.LIZ():android.graphics.drawable.Drawable");
    }
}
