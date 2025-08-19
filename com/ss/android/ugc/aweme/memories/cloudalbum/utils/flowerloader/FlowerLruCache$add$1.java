package com.ss.android.ugc.aweme.memories.cloudalbum.utils.flowerloader;

import X.C0HQ8;
import com.bytedance.keva.Keva;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.memories.cloudalbum.utils.flowerloader.FlowerLruCache$add$1", f = "FlowerLruCache.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class FlowerLruCache$add$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $key;
    public final /* synthetic */ String $path;
    public int label;
    public final /* synthetic */ FlowerLruCache this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlowerLruCache$add$1(FlowerLruCache flowerLruCache, String str, String str2, Continuation<? super FlowerLruCache$add$1> continuation) {
        super(2, continuation);
        this.this$0 = flowerLruCache;
        this.$key = str;
        this.$path = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FlowerLruCache$add$1(this.this$0, this.$key, this.$path, continuation);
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
            Map<String, Object> mapLIZJ = this.this$0.LIZJ();
            FlowerLruCache flowerLruCache = this.this$0;
            String str = this.$key;
            String str2 = this.$path;
            synchronized (mapLIZJ) {
                flowerLruCache.LIZJ().put(str, str2);
                ((Keva) flowerLruCache.LIZJ.getValue()).storeString(str, str2);
                if (flowerLruCache.LIZJ().size() > flowerLruCache.LIZIZ) {
                    String str3 = (String) CollectionsKt___CollectionsKt.first(flowerLruCache.LIZJ().keySet());
                    Object objRemove = flowerLruCache.LIZJ().remove(str3);
                    if ((objRemove instanceof String) && ((String) objRemove) != null) {
                        ((Keva) flowerLruCache.LIZJ.getValue()).erase(str3);
                        C0HQ8.LJII((String) objRemove);
                    }
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
