package com.ss.android.ugc.aweme.feed.ui.colouring;

import android.graphics.Bitmap;
import androidx.palette.graphics.Palette;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.feed.ui.colouring.HorizontalVideoLocalColouring$fillColor$3$1$color$1", f = "HorizontalVideoColouring.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes28.dex */
public final class HorizontalVideoLocalColouring$fillColor$3$1$color$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Integer>, Object> {
    public final /* synthetic */ Palette.Builder $builder;
    public final /* synthetic */ Bitmap $it;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HorizontalVideoLocalColouring$fillColor$3$1$color$1(Palette.Builder builder, Bitmap bitmap, Continuation<? super HorizontalVideoLocalColouring$fillColor$3$1$color$1> continuation) {
        super(2, continuation);
        this.$builder = builder;
        this.$it = bitmap;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new HorizontalVideoLocalColouring$fillColor$3$1$color$1(this.$builder, this.$it, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Integer> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002e  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r3) {
        /*
            r2 = this;
            kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r2.label
            if (r0 != 0) goto Ld9
            kotlin.ResultKt.throwOnFailure(r3)
            com.ss.android.ugc.aweme.juggle.ab.FeedColouringConfig r0 = com.ss.android.ugc.aweme.juggle.ab.FeedColouringExperiment.LIZ()
            int r0 = r0.getHorizontalColorStyle()
            switch(r0) {
                case 1: goto Lba;
                case 2: goto L9f;
                case 3: goto L85;
                case 4: goto L6b;
                case 5: goto L51;
                case 6: goto L37;
                default: goto L15;
            }
        L15:
            com.ss.android.ugc.aweme.familiar.IFamiliarToolsServiceProxy r0 = com.ss.android.ugc.aweme.serviceimpl.FamiliarToolsToolsServiceImpl.LJIIIZ()
            if (r0 == 0) goto Ld5
            r0.LJFF()
            X.1D8m r1 = X.C2255171D8m.LIZ
            if (r1 == 0) goto Ld5
            android.graphics.Bitmap r0 = r2.$it
            int r0 = r1.LJFF(r0)
            java.lang.Integer r0 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r0)
        L2c:
            if (r0 == 0) goto Ld5
            int r0 = r0.intValue()
        L32:
            java.lang.Integer r0 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r0)
            return r0
        L37:
            androidx.palette.graphics.Palette$Builder r1 = r2.$builder
            androidx.palette.graphics.Target r0 = androidx.palette.graphics.Target.LJIIIZ
            r1.LIZ(r0)
            androidx.palette.graphics.Palette r0 = r1.generate()
            androidx.palette.graphics.Palette$Swatch r0 = r0.getDarkMutedSwatch()
            if (r0 == 0) goto Ld5
            int r0 = r0.getRgb()
            java.lang.Integer r0 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r0)
            goto L2c
        L51:
            androidx.palette.graphics.Palette$Builder r1 = r2.$builder
            androidx.palette.graphics.Target r0 = androidx.palette.graphics.Target.LJIIIIZZ
            r1.LIZ(r0)
            androidx.palette.graphics.Palette r0 = r1.generate()
            androidx.palette.graphics.Palette$Swatch r0 = r0.getMutedSwatch()
            if (r0 == 0) goto Ld5
            int r0 = r0.getRgb()
            java.lang.Integer r0 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r0)
            goto L2c
        L6b:
            androidx.palette.graphics.Palette$Builder r1 = r2.$builder
            androidx.palette.graphics.Target r0 = androidx.palette.graphics.Target.LJII
            r1.LIZ(r0)
            androidx.palette.graphics.Palette r0 = r1.generate()
            androidx.palette.graphics.Palette$Swatch r0 = r0.getLightMutedSwatch()
            if (r0 == 0) goto Ld5
            int r0 = r0.getRgb()
            java.lang.Integer r0 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r0)
            goto L2c
        L85:
            androidx.palette.graphics.Palette$Builder r1 = r2.$builder
            androidx.palette.graphics.Target r0 = androidx.palette.graphics.Target.LJI
            r1.LIZ(r0)
            androidx.palette.graphics.Palette r0 = r1.generate()
            androidx.palette.graphics.Palette$Swatch r0 = r0.getDarkVibrantSwatch()
            if (r0 == 0) goto Ld5
            int r0 = r0.getRgb()
            java.lang.Integer r0 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r0)
            goto L2c
        L9f:
            androidx.palette.graphics.Palette$Builder r1 = r2.$builder
            androidx.palette.graphics.Target r0 = androidx.palette.graphics.Target.LJFF
            r1.LIZ(r0)
            androidx.palette.graphics.Palette r0 = r1.generate()
            androidx.palette.graphics.Palette$Swatch r0 = r0.getVibrantSwatch()
            if (r0 == 0) goto Ld5
            int r0 = r0.getRgb()
            java.lang.Integer r0 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r0)
            goto L2c
        Lba:
            androidx.palette.graphics.Palette$Builder r1 = r2.$builder
            androidx.palette.graphics.Target r0 = androidx.palette.graphics.Target.LJ
            r1.LIZ(r0)
            androidx.palette.graphics.Palette r0 = r1.generate()
            androidx.palette.graphics.Palette$Swatch r0 = r0.getLightVibrantSwatch()
            if (r0 == 0) goto Ld5
            int r0 = r0.getRgb()
            java.lang.Integer r0 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r0)
            goto L2c
        Ld5:
            r0 = -16777216(0xffffffffff000000, float:-1.7014118E38)
            goto L32
        Ld9:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.ui.colouring.HorizontalVideoLocalColouring$fillColor$3$1$color$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
