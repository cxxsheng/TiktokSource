package com.ss.android.ugc.aweme.shortvideo.widget;

import android.graphics.Bitmap;
import com.facebook.common.references.ResourceReleaser;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;

/* loaded from: classes32.dex */
public final class NoOpBitmapReleaser implements ResourceReleaser<Bitmap> {
    public static final Lazy<NoOpBitmapReleaser> a = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(671));

    @Override // com.facebook.common.references.ResourceReleaser
    public final /* bridge */ /* synthetic */ void release(Bitmap bitmap) {
    }
}
