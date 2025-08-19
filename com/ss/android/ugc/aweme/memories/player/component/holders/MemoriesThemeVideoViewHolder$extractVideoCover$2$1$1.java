package com.ss.android.ugc.aweme.memories.player.component.holders;

import X.C1373670lk2;
import android.app.Activity;
import android.graphics.Bitmap;
import android.view.View;
import android.widget.ImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.LocalThemeVideoMemoryAweme;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.memories.player.component.holders.MemoriesThemeVideoViewHolder$extractVideoCover$2$1$1", f = "MemoriesThemeVideoViewHolder.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes24.dex */
public final class MemoriesThemeVideoViewHolder$extractVideoCover$2$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ LocalThemeVideoMemoryAweme $aweme;
    public final /* synthetic */ View $cover;
    public final /* synthetic */ Bitmap $coverBitmap;
    public int label;
    public final /* synthetic */ MemoriesThemeVideoViewHolder this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MemoriesThemeVideoViewHolder$extractVideoCover$2$1$1(MemoriesThemeVideoViewHolder memoriesThemeVideoViewHolder, LocalThemeVideoMemoryAweme localThemeVideoMemoryAweme, Bitmap bitmap, View view, Continuation<? super MemoriesThemeVideoViewHolder$extractVideoCover$2$1$1> continuation) {
        super(2, continuation);
        this.this$0 = memoriesThemeVideoViewHolder;
        this.$aweme = localThemeVideoMemoryAweme;
        this.$coverBitmap = bitmap;
        this.$cover = view;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MemoriesThemeVideoViewHolder$extractVideoCover$2$1$1(this.this$0, this.$aweme, this.$coverBitmap, this.$cover, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            Activity activityP = this.this$0.H1.LIZLLL.getActivityP();
            if (activityP != null && !activityP.isFinishing() && !activityP.isDestroyed()) {
                MemoriesThemeVideoViewHolder.t4.getValue().put(this.$aweme.getServerInfo(), this.$coverBitmap);
            }
            if (Intrinsics.areEqual(this.this$0.mAweme, this.$aweme)) {
                View view = this.$cover;
                if (view instanceof ImageView) {
                    ((ImageView) view).setImageBitmap(this.$coverBitmap);
                    if (!this.this$0.H1.LIZLLL.feedPlayerContext().LJIJJLI(this.$aweme) && !this.this$0.H1.LIZLLL.feedPlayerContext().LJIJI(this.$aweme)) {
                        C1373670lk2.LJI(this.$cover);
                    }
                    this.$cover.setTag(R.id.zy2, this.$aweme.getAid());
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
