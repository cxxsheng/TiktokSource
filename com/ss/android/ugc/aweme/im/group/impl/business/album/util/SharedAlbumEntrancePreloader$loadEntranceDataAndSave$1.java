package com.ss.android.ugc.aweme.im.group.impl.business.album.util;

import androidx.core.view.MotionEventCompat;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.group.impl.business.album.util.SharedAlbumEntrancePreloader", f = "SharedAlbumEntrancePreloader.kt", i = {0}, l = {MotionEventCompat.AXIS_GENERIC_5}, m = "loadEntranceDataAndSave", n = {"convId"}, s = {"L$0"})
/* loaded from: classes6.dex */
public final class SharedAlbumEntrancePreloader$loadEntranceDataAndSave$1 extends ContinuationImpl {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ SharedAlbumEntrancePreloader this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SharedAlbumEntrancePreloader$loadEntranceDataAndSave$1(SharedAlbumEntrancePreloader sharedAlbumEntrancePreloader, Continuation<? super SharedAlbumEntrancePreloader$loadEntranceDataAndSave$1> continuation) {
        super(continuation);
        this.this$0 = sharedAlbumEntrancePreloader;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZIZ(null, this);
    }
}
