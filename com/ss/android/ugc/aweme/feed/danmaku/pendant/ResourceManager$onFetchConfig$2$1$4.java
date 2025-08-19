package com.ss.android.ugc.aweme.feed.danmaku.pendant;

import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt___SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONException;
import org.json.JSONObject;

@DebugMetadata(c = "com.ss.android.ugc.aweme.feed.danmaku.pendant.ResourceManager$onFetchConfig$2$1$4", f = "ResourceManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class ResourceManager$onFetchConfig$2$1$4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Set<RemoteResource> $notDownloadedSet;
    public final /* synthetic */ Set<RemoteResource> $remoteResourceSet;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ResourceManager$onFetchConfig$2$1$4(Set<RemoteResource> set, Set<RemoteResource> set2, Continuation<? super ResourceManager$onFetchConfig$2$1$4> continuation) {
        super(2, continuation);
        this.$remoteResourceSet = set;
        this.$notDownloadedSet = set2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ResourceManager$onFetchConfig$2$1$4(this.$remoteResourceSet, this.$notDownloadedSet, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws JSONException {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            ResourceManager resourceManager = ResourceManager.LIZIZ;
            Set<RemoteResource> set = this.$remoteResourceSet;
            Set<RemoteResource> set2 = this.$notDownloadedSet;
            resourceManager.getClass();
            Set setMinus = SetsKt___SetsKt.minus((Set) set, (Iterable) set2);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("resources", CollectionsKt___CollectionsKt.joinToString$default(setMinus, Constants.ACCEPT_TIME_SEPARATOR_SP, "", "", 0, null, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.feed.danmaku.pendant.ResourceManager$trackResourceCoverage$1$1
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj2) {
                    return ((RemoteResource) obj2).LIZLLL;
                }
            }, 24, null));
            jSONObject.put("resource_count", set.size());
            jSONObject.put("downloaded_count", setMinus.size());
            TrackerAttributionWrapper.mobClickHelperOnEventV3("danmaku_resource_download_result", jSONObject, "com.ss.android.ugc.aweme.feed.danmaku.pendant.ResourceManager", "com.ss.android.ugc.aweme.feed.danmaku.pendant.ResourceManager", "trackResourceCoverage", "(Ljava/util/Set;Ljava/util/Set;)V", "0");
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
