package com.ss.android.ugc.aweme.memories.cloudalbum.foundation;

import X.C528780Khl;
import X.C540900L3d;
import X.InterfaceC524430Kak;
import cn.ever.cloud.sdk.entity.EcAsset;
import cn.ever.cloud.sdk.entity.EcPageData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumInnerService$getAssets$3$1", f = "CloudAlbumInnerService.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class CloudAlbumInnerService$getAssets$3$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ EcPageData<EcAsset> $it;
    public final /* synthetic */ Function1<C540900L3d, Unit> $onSuccess;
    public int label;
    public final /* synthetic */ CloudAlbumInnerService this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public CloudAlbumInnerService$getAssets$3$1(EcPageData<EcAsset> ecPageData, Function1<? super C540900L3d, Unit> function1, CloudAlbumInnerService cloudAlbumInnerService, Continuation<? super CloudAlbumInnerService$getAssets$3$1> continuation) {
        super(2, continuation);
        this.$it = ecPageData;
        this.$onSuccess = function1;
        this.this$0 = cloudAlbumInnerService;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CloudAlbumInnerService$getAssets$3$1(this.$it, this.$onSuccess, this.this$0, continuation);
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
            List<EcAsset> data = this.$it.getData();
            ArrayList arrayList = new ArrayList(this.$it.getData().size());
            Iterator<T> it = data.iterator();
            while (it.hasNext()) {
                arrayList.add(new C528780Khl((EcAsset) it.next()));
            }
            C540900L3d c540900L3d = new C540900L3d(this.$it.getCursor(), this.$it.getHasMore(), arrayList);
            ArrayList<C528780Khl> arrayList2 = c540900L3d.LIZ;
            CloudAlbumInnerService cloudAlbumInnerService = this.this$0;
            Iterator<C528780Khl> it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                C528780Khl next = it2.next();
                next.getClass();
                Iterator<Map.Entry<String, InterfaceC524430Kak>> it3 = cloudAlbumInnerService.LIZIZ.entrySet().iterator();
                while (it3.hasNext()) {
                    it3.next().getValue().K(next.LIZIZ);
                }
            }
            this.$onSuccess.invoke(c540900L3d);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
