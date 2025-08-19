package com.ss.android.ugc.gamora.editor.toolbar.optimize;

import X.C0RDW;
import X.C721840SDb;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes10.dex */
public final /* synthetic */ class OptimizeEditToolbarCreator$buildComponentConf$positionProvider$1 extends FunctionReferenceImpl implements Function1<C0RDW, Integer> {
    public OptimizeEditToolbarCreator$buildComponentConf$positionProvider$1(Object obj) {
        super(1, obj, C721840SDb.class, "customLocalPosition", "customLocalPosition(Lcom/ss/android/ugc/aweme/toolbar/ToolbarLocalPosition;)I", 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0042  */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Integer invoke(X.C0RDW r4) {
        /*
            r3 = this;
            java.lang.String r0 = "p0"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.Object r0 = r3.receiver
            r0.getClass()
            com.ss.android.ugc.gamora.editor.toolbar.optimize.OptimizeEditToolbarLocalPosition[] r0 = X.C721840SDb.LIZIZ
            boolean r0 = kotlin.collections.ArraysKt.contains(r0, r4)
            if (r0 == 0) goto L42
            com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel r2 = X.C721840SDb.LJ
            if (r2 != 0) goto L1c
            java.lang.String r0 = "model"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r2 = 0
        L1c:
            boolean r0 = r2.isImageEditMode()
            if (r0 != 0) goto L40
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditContextModel r0 = r2.getEditContextModel()
            boolean r0 = r0.isPhotoMvMode()
            if (r0 != 0) goto L40
            r1 = 0
        L2d:
            boolean r0 = r2.isKtvMode()
            if (r0 != 0) goto L35
            if (r1 == 0) goto L42
        L35:
            int r0 = r4.getOrdinal()
            int r0 = r0 + 100
        L3b:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            return r0
        L40:
            r1 = 1
            goto L2d
        L42:
            int r0 = r4.getOrdinal()
            goto L3b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.gamora.editor.toolbar.optimize.OptimizeEditToolbarCreator$buildComponentConf$positionProvider$1.invoke(X.0RDW):java.lang.Integer");
    }
}
