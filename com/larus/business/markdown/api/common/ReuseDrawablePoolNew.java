package com.larus.business.markdown.api.common;

import io.noties.markwon.image.AsyncDrawable;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class ReuseDrawablePoolNew {
    public final CopyOnWriteArrayList<AsyncDrawable> LIZ = new CopyOnWriteArrayList<>();
    public Boolean LIZIZ;

    public final void clear() {
        this.LIZ.clear();
    }

    public final void recycle(AsyncDrawable drawable) {
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        this.LIZ.add(drawable);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0056, code lost:
    
        if (r3 < 0) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0060, code lost:
    
        return r5.LIZ.get(r3);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final io.noties.markwon.image.AsyncDrawable LIZ(android.content.Context r6, kotlin.jvm.functions.Function1<? super io.noties.markwon.image.AsyncDrawable, java.lang.Boolean> r7) {
        /*
            r5 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "predict"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            r4 = 0
            android.content.res.Resources r0 = r6.getResources()     // Catch: java.lang.Exception -> L62
            android.content.res.Configuration r0 = r0.getConfiguration()     // Catch: java.lang.Exception -> L62
            int r0 = r0.uiMode     // Catch: java.lang.Exception -> L62
            r1 = r0 & 48
            r0 = 32
            r3 = 0
            if (r1 != r0) goto L1e
            r2 = 1
            goto L1f
        L1e:
            r2 = 0
        L1f:
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r2)     // Catch: java.lang.Exception -> L62
            java.lang.Boolean r0 = r5.LIZIZ     // Catch: java.lang.Exception -> L62
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)     // Catch: java.lang.Exception -> L62
            if (r0 != 0) goto L36
            java.util.concurrent.CopyOnWriteArrayList<io.noties.markwon.image.AsyncDrawable> r0 = r5.LIZ     // Catch: java.lang.Exception -> L62
            r0.clear()     // Catch: java.lang.Exception -> L62
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r2)     // Catch: java.lang.Exception -> L62
            r5.LIZIZ = r0     // Catch: java.lang.Exception -> L62
        L36:
            java.util.concurrent.CopyOnWriteArrayList<io.noties.markwon.image.AsyncDrawable> r0 = r5.LIZ     // Catch: java.lang.Exception -> L62
            java.util.Iterator r1 = r0.iterator()     // Catch: java.lang.Exception -> L62
        L3c:
            boolean r0 = r1.hasNext()     // Catch: java.lang.Exception -> L62
            if (r0 == 0) goto L61
            java.lang.Object r0 = r1.next()     // Catch: java.lang.Exception -> L62
            java.lang.Object r0 = r7.invoke(r0)     // Catch: java.lang.Exception -> L62
            java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch: java.lang.Exception -> L62
            boolean r0 = r0.booleanValue()     // Catch: java.lang.Exception -> L62
            if (r0 == 0) goto L53
            goto L56
        L53:
            int r3 = r3 + 1
            goto L3c
        L56:
            if (r3 < 0) goto L61
            java.util.concurrent.CopyOnWriteArrayList<io.noties.markwon.image.AsyncDrawable> r0 = r5.LIZ     // Catch: java.lang.Exception -> L62
            java.lang.Object r0 = r0.get(r3)     // Catch: java.lang.Exception -> L62
            io.noties.markwon.image.AsyncDrawable r0 = (io.noties.markwon.image.AsyncDrawable) r0     // Catch: java.lang.Exception -> L62
            return r0
        L61:
            return r4
        L62:
            r2 = move-exception
            com.larus.business.markdown.api.depend.IMarkdownEnsureManager r1 = com.larus.business.markdown.api.depend.IMarkdownEnsureManagerKt.LIZ()
            if (r1 == 0) goto L6e
            java.lang.String r0 = "ReuseDrawablePoolNew obtain exception"
            r1.ensureNotReachHere(r2, r0)
        L6e:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.larus.business.markdown.api.common.ReuseDrawablePoolNew.LIZ(android.content.Context, kotlin.jvm.functions.Function1):io.noties.markwon.image.AsyncDrawable");
    }
}
