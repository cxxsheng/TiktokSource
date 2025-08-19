package com.ss.android.ugc.aweme.feed.ui.colouring;

import X.C1501905na;
import X.C532180KnF;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.feed.experiment.FeedVerticalColouringExperiment;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* loaded from: classes5.dex */
public abstract class VerticalVideoColouring extends C532180KnF implements CoroutineScope {
    public final ViewGroup c;
    public final Function0<View> d;
    public final int e;
    public final int f;
    public final MainCoroutineDispatcher g;

    public abstract void LJ();

    @Override // kotlinx.coroutines.CoroutineScope
    public final CoroutineContext getCoroutineContext() {
        return this.g;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public VerticalVideoColouring(ViewGroup coverContainer, Function0<? extends View> getVideoView) {
        Intrinsics.checkNotNullParameter(coverContainer, "coverContainer");
        Intrinsics.checkNotNullParameter(getVideoView, "getVideoView");
        this.c = coverContainer;
        this.d = getVideoView;
        this.e = C1501905na.LIZIZ(FeedVerticalColouringExperiment.LIZ().getVerticalTopHeight());
        this.f = C1501905na.LIZIZ(FeedVerticalColouringExperiment.LIZ().getVerticalBottomHeight());
        this.g = Dispatchers.getMain();
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0080  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZJ(android.graphics.Bitmap r9, android.view.View r10, kotlin.coroutines.Continuation<? super kotlin.Unit> r11) {
        /*
            r8 = this;
            boolean r0 = r11 instanceof com.ss.android.ugc.aweme.feed.ui.colouring.VerticalVideoColouring$fillBottom$1
            if (r0 == 0) goto L80
            r6 = r11
            com.ss.android.ugc.aweme.feed.ui.colouring.VerticalVideoColouring$fillBottom$1 r6 = (com.ss.android.ugc.aweme.feed.ui.colouring.VerticalVideoColouring$fillBottom$1) r6
            int r2 = r6.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L80
            int r2 = r2 - r1
            r6.label = r2
        L12:
            java.lang.Object r2 = r6.result
            java.lang.Object r7 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r6.label
            r5 = 1
            if (r0 == 0) goto L31
            if (r0 != r5) goto L9a
            java.lang.Object r4 = r6.L$1
            android.widget.ImageView r4 = (android.widget.ImageView) r4
            java.lang.Object r1 = r6.L$0
            com.ss.android.ugc.aweme.feed.ui.colouring.VerticalVideoColouring r1 = (com.ss.android.ugc.aweme.feed.ui.colouring.VerticalVideoColouring) r1
            kotlin.ResultKt.throwOnFailure(r2)
        L2a:
            android.graphics.Bitmap r2 = (android.graphics.Bitmap) r2
            if (r2 != 0) goto L86
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L31:
            kotlin.ResultKt.throwOnFailure(r2)
            android.view.ViewGroup r0 = r8.c
            int r3 = r0.getHeight()
            int r1 = r10.getBottom()
            android.view.ViewGroup r0 = r8.c
            int r0 = r0.getHeight()
            int r0 = java.lang.Math.min(r1, r0)
            int r3 = r3 - r0
            int r0 = r8.f
            int r3 = r3 + r0
            android.widget.ImageView r4 = new android.widget.ImageView
            android.view.ViewGroup r0 = r8.c
            android.content.Context r0 = r0.getContext()
            r4.<init>(r0)
            android.widget.FrameLayout$LayoutParams r1 = new android.widget.FrameLayout$LayoutParams
            int r0 = r10.getWidth()
            r1.<init>(r0, r3)
            r0 = 81
            r1.gravity = r0
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r4, r1)
            kotlinx.coroutines.CoroutineDispatcher r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault()
            com.ss.android.ugc.aweme.feed.ui.colouring.VerticalVideoColouring$fillBottom$targetBitmap$1 r1 = new com.ss.android.ugc.aweme.feed.ui.colouring.VerticalVideoColouring$fillBottom$targetBitmap$1
            r0 = 0
            r1.<init>(r3, r8, r9, r0)
            r6.L$0 = r8
            r6.L$1 = r4
            r6.label = r5
            java.lang.Object r2 = kotlinx.coroutines.BuildersKt.withContext(r2, r1, r6)
            if (r2 != r7) goto L7e
            return r7
        L7e:
            r1 = r8
            goto L2a
        L80:
            com.ss.android.ugc.aweme.feed.ui.colouring.VerticalVideoColouring$fillBottom$1 r6 = new com.ss.android.ugc.aweme.feed.ui.colouring.VerticalVideoColouring$fillBottom$1
            r6.<init>(r8, r11)
            goto L12
        L86:
            android.graphics.drawable.Drawable r0 = X.C2293861Ejl.LIZ(r2)
            r4.setImageDrawable(r0)
            android.widget.ImageView$ScaleType r0 = android.widget.ImageView.ScaleType.CENTER_CROP
            r4.setScaleType(r0)
            android.view.ViewGroup r0 = r1.c
            r0.addView(r4)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L9a:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.ui.colouring.VerticalVideoColouring.LIZJ(android.graphics.Bitmap, android.view.View, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x008d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZLLL(android.graphics.Bitmap r10, android.view.View r11, kotlin.coroutines.Continuation<? super java.lang.Boolean> r12) {
        /*
            r9 = this;
            boolean r0 = r12 instanceof com.ss.android.ugc.aweme.feed.ui.colouring.VerticalVideoColouring$fillTop$1
            if (r0 == 0) goto L8d
            r7 = r12
            com.ss.android.ugc.aweme.feed.ui.colouring.VerticalVideoColouring$fillTop$1 r7 = (com.ss.android.ugc.aweme.feed.ui.colouring.VerticalVideoColouring$fillTop$1) r7
            int r2 = r7.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L8d
            int r2 = r2 - r1
            r7.label = r2
        L12:
            java.lang.Object r2 = r7.result
            java.lang.Object r8 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r7.label
            r6 = 0
            r5 = 1
            if (r0 == 0) goto L4b
            if (r0 != r5) goto L98
            java.lang.Object r4 = r7.L$1
            android.widget.ImageView r4 = (android.widget.ImageView) r4
            java.lang.Object r1 = r7.L$0
            com.ss.android.ugc.aweme.feed.ui.colouring.VerticalVideoColouring r1 = (com.ss.android.ugc.aweme.feed.ui.colouring.VerticalVideoColouring) r1
            kotlin.ResultKt.throwOnFailure(r2)
        L2b:
            android.graphics.Bitmap r2 = (android.graphics.Bitmap) r2
            if (r2 == 0) goto L93
            boolean r0 = r1.LIZIZ()
            if (r0 != 0) goto L93
            android.graphics.drawable.Drawable r0 = X.C2293861Ejl.LIZ(r2)
            r4.setImageDrawable(r0)
            android.widget.ImageView$ScaleType r0 = android.widget.ImageView.ScaleType.CENTER_CROP
            r4.setScaleType(r0)
            android.view.ViewGroup r0 = r1.c
            r0.addView(r4)
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r5)
            return r0
        L4b:
            kotlin.ResultKt.throwOnFailure(r2)
            int r0 = r11.getTop()
            int r3 = java.lang.Math.max(r0, r6)
            int r0 = r9.e
            int r3 = r3 + r0
            android.widget.ImageView r4 = new android.widget.ImageView
            android.view.ViewGroup r0 = r9.c
            android.content.Context r0 = r0.getContext()
            r4.<init>(r0)
            android.widget.FrameLayout$LayoutParams r1 = new android.widget.FrameLayout$LayoutParams
            int r0 = r11.getWidth()
            r1.<init>(r0, r3)
            r0 = 49
            r1.gravity = r0
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r4, r1)
            kotlinx.coroutines.CoroutineDispatcher r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault()
            com.ss.android.ugc.aweme.feed.ui.colouring.VerticalVideoColouring$fillTop$targetBitmap$1 r1 = new com.ss.android.ugc.aweme.feed.ui.colouring.VerticalVideoColouring$fillTop$targetBitmap$1
            r0 = 0
            r1.<init>(r3, r9, r10, r0)
            r7.L$0 = r9
            r7.L$1 = r4
            r7.label = r5
            java.lang.Object r2 = kotlinx.coroutines.BuildersKt.withContext(r2, r1, r7)
            if (r2 != r8) goto L8b
            return r8
        L8b:
            r1 = r9
            goto L2b
        L8d:
            com.ss.android.ugc.aweme.feed.ui.colouring.VerticalVideoColouring$fillTop$1 r7 = new com.ss.android.ugc.aweme.feed.ui.colouring.VerticalVideoColouring$fillTop$1
            r7.<init>(r9, r12)
            goto L12
        L93:
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r6)
            return r0
        L98:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.ui.colouring.VerticalVideoColouring.LIZLLL(android.graphics.Bitmap, android.view.View, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
