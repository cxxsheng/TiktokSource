package com.ss.android.ugc.aweme.commerce.sdk.assistant.middle.render;

import android.graphics.Bitmap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes32.dex */
public /* synthetic */ class TextRender$textRender$2$1$2 extends FunctionReferenceImpl implements Function1<String, Bitmap> {
    public TextRender$textRender$2$1$2(Object obj) {
        super(1, obj, TextRender.class, "getNetBitmap", "getNetBitmap(Ljava/lang/String;)Landroid/graphics/Bitmap;", 0);
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x003b, code lost:
    
        if (r1.isRecycled() == false) goto L12;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x004a  */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.graphics.Bitmap invoke(final java.lang.String r7) {
        /*
            r6 = this;
            java.lang.String r0 = "p0"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.Object r5 = r6.receiver
            com.ss.android.ugc.aweme.commerce.sdk.assistant.middle.render.TextRender r5 = (com.ss.android.ugc.aweme.commerce.sdk.assistant.middle.render.TextRender) r5
            r5.getClass()
            android.net.Uri r0 = android.net.Uri.parse(r7)
            android.net.Uri$Builder r0 = r0.buildUpon()
            android.net.Uri$Builder r0 = r0.clearQuery()
            android.net.Uri r0 = r0.build()
            java.lang.String r4 = r0.toString()
            if (r4 != 0) goto L24
            java.lang.String r4 = ""
        L24:
            X.02io r0 = r5.LJIIJJI
            java.lang.Object r1 = r0.get(r4)
            android.graphics.Bitmap r1 = (android.graphics.Bitmap) r1
            java.util.Set<java.lang.String> r0 = r5.LJIIL
            boolean r0 = r0.contains(r4)
            r3 = 0
            if (r0 == 0) goto L3e
            if (r1 == 0) goto L3d
            boolean r0 = r1.isRecycled()
            if (r0 == 0) goto L40
        L3d:
            return r3
        L3e:
            if (r1 == 0) goto L46
        L40:
            boolean r0 = r1.isRecycled()
            if (r0 == 0) goto L69
        L46:
            android.content.Context r2 = r5.LIZIZ
            if (r2 == 0) goto L3d
            java.util.Set<java.lang.String> r0 = r5.LJIIL
            r0.add(r4)
            com.bytedance.lighten.core.LightenImageRequestBuilder r1 = com.bytedance.lighten.core.Lighten.load(r7)
            r1.with(r2)
            java.lang.String r0 = "shopping_ai_guide_render_image"
            r1.callerId(r0)
            android.graphics.Bitmap$Config r0 = android.graphics.Bitmap.Config.ARGB_8888
            r1.bitmapConfig(r0)
            X.0zIh r0 = new X.0zIh
            r0.<init>()
            r1.loadBitmap(r0)
            return r3
        L69:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commerce.sdk.assistant.middle.render.TextRender$textRender$2$1$2.invoke(java.lang.String):android.graphics.Bitmap");
    }
}
