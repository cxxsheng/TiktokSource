package com.ss.android.ugc.aweme.aigc.net;

import X.C1G59;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.shortvideo.UploadAIGCConfig;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;

@DebugMetadata(c = "com.ss.android.ugc.aweme.aigc.net.AigcCoreUpload$uploadFilesInGroups$2$1", f = "AigcCoreUpload.kt", i = {0}, l = {131}, m = "invokeSuspend", n = {"tosKeyArray"}, s = {"L$1"})
/* loaded from: classes45.dex */
public final class AigcCoreUpload$uploadFilesInGroups$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ UploadAIGCConfig $config;
    public final /* synthetic */ CancellableContinuation<String[]> $continuation;
    public final /* synthetic */ List<String> $filePath;
    public final /* synthetic */ String $scene;
    public /* synthetic */ Object L$0;
    public Object L$1;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public AigcCoreUpload$uploadFilesInGroups$2$1(List<String> list, CancellableContinuation<? super String[]> cancellableContinuation, String str, UploadAIGCConfig uploadAIGCConfig, Continuation<? super AigcCoreUpload$uploadFilesInGroups$2$1> continuation) {
        super(2, continuation);
        this.$filePath = list;
        this.$continuation = cancellableContinuation;
        this.$scene = str;
        this.$config = uploadAIGCConfig;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        AigcCoreUpload$uploadFilesInGroups$2$1 aigcCoreUpload$uploadFilesInGroups$2$1 = new AigcCoreUpload$uploadFilesInGroups$2$1(this.$filePath, this.$continuation, this.$scene, this.$config, continuation);
        aigcCoreUpload$uploadFilesInGroups$2$1.L$0 = obj;
        return aigcCoreUpload$uploadFilesInGroups$2$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objCreateFailure;
        Continuation continuation;
        Collection arrayList;
        Object objAwaitAll = obj;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i != 0) {
                if (i == 1) {
                    arrayList = (List) this.L$1;
                    continuation = (Continuation) this.L$0;
                    ResultKt.throwOnFailure(objAwaitAll);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(objAwaitAll);
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                List<String> list = this.$filePath;
                continuation = this.$continuation;
                String str = this.$scene;
                UploadAIGCConfig uploadAIGCConfig = this.$config;
                ToolsLogBusiness.AigcCore aigcCore = ToolsLogBusiness.AigcCore.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("uploadFilesInGroups size: ");
                sb.append(list.size());
                C1G59.LJIILIIL(aigcCore, StringBuilderCache.release(sb));
                arrayList = new ArrayList();
                List listChunked = CollectionsKt___CollectionsKt.chunked(list, 10);
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listChunked, 10));
                Iterator it = listChunked.iterator();
                while (it.hasNext()) {
                    arrayList2.add(BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new AigcCoreUpload$uploadFilesInGroups$2$1$1$uploadTasks$1$1(str, (List) it.next(), uploadAIGCConfig, null), 3, null));
                }
                Deferred[] deferredArr = (Deferred[]) arrayList2.toArray(new Deferred[0]);
                Deferred[] deferredArr2 = (Deferred[]) Arrays.copyOf(deferredArr, deferredArr.length);
                this.L$0 = continuation;
                this.L$1 = arrayList;
                this.label = 1;
                objAwaitAll = AwaitKt.awaitAll(deferredArr2, this);
                if (objAwaitAll == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            Iterator it2 = ((List) objAwaitAll).iterator();
            while (it2.hasNext()) {
                CollectionsKt__MutableCollectionsKt.addAll(arrayList, (String[]) it2.next());
            }
            Object[] array = arrayList.toArray(new String[0]);
            Result.m1866constructorimpl(array);
            continuation.resumeWith(array);
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.aig.ne.AigcCoreUpload$uploadFilesInGroups$2$1", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        CancellableContinuation<String[]> cancellableContinuation = this.$continuation;
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("upload in groups error ");
            sb2.append(thM1869exceptionOrNullimpl.getMessage());
            Object objCreateFailure2 = ResultKt.createFailure(new IllegalStateException(StringBuilderCache.release(sb2)));
            Result.m1866constructorimpl(objCreateFailure2);
            cancellableContinuation.resumeWith(objCreateFailure2);
        }
        return Unit.INSTANCE;
    }
}
