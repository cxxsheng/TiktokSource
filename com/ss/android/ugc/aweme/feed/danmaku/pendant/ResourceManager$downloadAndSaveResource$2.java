package com.ss.android.ugc.aweme.feed.danmaku.pendant;

import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.FilesKt__UtilsKt;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

@DebugMetadata(c = "com.ss.android.ugc.aweme.feed.danmaku.pendant.ResourceManager$downloadAndSaveResource$2", f = "ResourceManager.kt", i = {}, l = {184}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class ResourceManager$downloadAndSaveResource$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Set<RemoteResource> $notDownloadedSet;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ResourceManager$downloadAndSaveResource$2(Set<RemoteResource> set, Continuation<? super ResourceManager$downloadAndSaveResource$2> continuation) {
        super(2, continuation);
        this.$notDownloadedSet = set;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ResourceManager$downloadAndSaveResource$2 resourceManager$downloadAndSaveResource$2 = new ResourceManager$downloadAndSaveResource$2(this.$notDownloadedSet, continuation);
        resourceManager$downloadAndSaveResource$2.L$0 = obj;
        return resourceManager$downloadAndSaveResource$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Iterator it;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                it = (Iterator) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            if (this.$notDownloadedSet.isEmpty()) {
                FilesKt__UtilsKt.deleteRecursively(ResourceManager.LJ);
            }
            File file = ResourceManager.LJ;
            if (!file.exists()) {
                file.mkdirs();
            }
            ArrayList arrayList = new ArrayList();
            for (RemoteResource remoteResource : this.$notDownloadedSet) {
                arrayList.add(BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new ResourceManager$downloadAndSaveResource$2$job$1(remoteResource, new ResourceManager$downloadAndSaveResource$2$runnable$1(remoteResource, null), null), 3, null));
            }
            it = arrayList.iterator();
        }
        while (it.hasNext()) {
            Job job = (Job) it.next();
            this.L$0 = it;
            this.label = 1;
            if (job.join(this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
