package com.ss.android.ugc.gamora.editor.v2.sticker.gesture;

import android.graphics.RectF;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes10.dex */
public /* synthetic */ class EditStickerGestureInterceptorComponent$sceneActions$1$10 extends FunctionReferenceImpl implements Function1<BaseSticker, RectF> {
    public EditStickerGestureInterceptorComponent$sceneActions$1$10(Object obj) {
        super(1, obj, EditStickerGestureInterceptorComponent.class, "calStickerRectF", "calStickerRectF(Lcom/ss/android/ugc/tools/sticker/manager/BaseSticker;)Landroid/graphics/RectF;", 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x002f  */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.graphics.RectF invoke(com.ss.android.ugc.tools.sticker.manager.BaseSticker r4) {
        /*
            r3 = this;
            java.lang.String r0 = "p0"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.Object r0 = r3.receiver
            com.ss.android.ugc.gamora.editor.v2.sticker.gesture.EditStickerGestureInterceptorComponent r0 = (com.ss.android.ugc.gamora.editor.v2.sticker.gesture.EditStickerGestureInterceptorComponent) r0
            X.0Shp r0 = r0.t0()
            X.0Sno r0 = r0.Lv()
            kotlin.jvm.functions.Function2<com.ss.android.ugc.tools.sticker.manager.BaseSticker, java.lang.Integer, android.graphics.RectF> r1 = r0.LJIIIIZZ
            if (r1 == 0) goto L2f
            kotlin.jvm.functions.Function0<java.lang.Integer> r0 = r0.LJI
            if (r0 == 0) goto L57
            java.lang.Object r0 = r0.invoke()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
        L23:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.Object r2 = r1.invoke(r4, r0)
            android.graphics.RectF r2 = (android.graphics.RectF) r2
            if (r2 != 0) goto L56
        L2f:
            android.graphics.PointF[] r0 = r4.LJJJJJ()
            android.graphics.RectF r2 = X.C726540SVd.LIZ(r0)
            boolean r0 = r4 instanceof X.C733600SjL
            if (r0 == 0) goto L4d
            X.0SjL r4 = (X.C733600SjL) r4
            X.0ShE r0 = r4.L
            com.ss.android.ugc.aweme.editSticker.text.template.TextTemplateStickerModel r0 = r0.LIZIZ
            java.lang.Boolean r1 = r0.getNeedExtraBoundingBoxPadding()
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L56
        L4d:
            r0 = 1073741824(0x40000000, float:2.0)
            float r0 = X.C901003Xh.LIZ(r0)
            r2.inset(r0, r0)
        L56:
            return r2
        L57:
            r0 = -1
            goto L23
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.gamora.editor.v2.sticker.gesture.EditStickerGestureInterceptorComponent$sceneActions$1$10.invoke(com.ss.android.ugc.tools.sticker.manager.BaseSticker):android.graphics.RectF");
    }
}
