package com.ss.android.ugc.aweme.feed.ui.colouring;

import android.graphics.Bitmap;
import android.util.LruCache;
import androidx.core.view.ViewCompat;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.o.videocolouring.utils.DVideoColouring;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.feed.ui.colouring.HorizontalVideoLocalColouring$fillColor$2$1", f = "HorizontalVideoColouring.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class HorizontalVideoLocalColouring$fillColor$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Aweme $aweme;
    public final /* synthetic */ String $id;
    public final /* synthetic */ Bitmap $it;
    public int label;
    public final /* synthetic */ HorizontalVideoLocalColouring this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HorizontalVideoLocalColouring$fillColor$2$1(Bitmap bitmap, HorizontalVideoLocalColouring horizontalVideoLocalColouring, String str, Aweme aweme, Continuation<? super HorizontalVideoLocalColouring$fillColor$2$1> continuation) {
        super(2, continuation);
        this.$it = bitmap;
        this.this$0 = horizontalVideoLocalColouring;
        this.$id = str;
        this.$aweme = aweme;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new HorizontalVideoLocalColouring$fillColor$2$1(this.$it, this.this$0, this.$id, this.$aweme, continuation);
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
            LruCache<String, Integer> lruCache = DVideoColouring.LIZ;
            int iLIZIZ = DVideoColouring.LIZIZ(this.$it);
            if (this.this$0.LIZIZ()) {
                HorizontalVideoLocalColouring.g.put(this.$id, Boxing.boxInt(ViewCompat.MEASURED_STATE_MASK));
                DVideoColouring.LIZ.put(this.$id, Boxing.boxInt(ViewCompat.MEASURED_STATE_MASK));
                return Unit.INSTANCE;
            }
            if (iLIZIZ == -16777216) {
                HorizontalVideoLocalColouring.g.put(this.$id, Boxing.boxInt(ViewCompat.MEASURED_STATE_MASK));
                DVideoColouring.LIZ.put(this.$id, Boxing.boxInt(ViewCompat.MEASURED_STATE_MASK));
                return Unit.INSTANCE;
            }
            int iLIZ = DVideoColouring.LIZ(iLIZIZ);
            this.this$0.LJ(iLIZ, this.$aweme);
            this.this$0.e.setVisibility(0);
            HorizontalVideoLocalColouring.g.put(this.$id, Boxing.boxInt(iLIZ));
            DVideoColouring.LIZ.put(this.$id, Boxing.boxInt(iLIZ));
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
