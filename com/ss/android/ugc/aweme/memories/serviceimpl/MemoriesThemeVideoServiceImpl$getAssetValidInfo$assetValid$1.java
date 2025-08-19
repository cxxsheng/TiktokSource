package com.ss.android.ugc.aweme.memories.serviceimpl;

import X.C703540Rbx;
import com.GlobalProxyLancet;
import com.bytedance.ilasdk.jni.Asset;
import com.bytedance.ilasdk.jni.StringAssetMap;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;

@DebugMetadata(c = "com.ss.android.ugc.aweme.memories.serviceimpl.MemoriesThemeVideoServiceImpl$getAssetValidInfo$assetValid$1", f = "MemoriesThemeVideoServiceImpl.kt", i = {}, l = {352}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class MemoriesThemeVideoServiceImpl$getAssetValidInfo$assetValid$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends C703540Rbx>>, Object> {
    public final /* synthetic */ List<String> $assetsIDs;
    public final /* synthetic */ StringAssetMap $assetsMap;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MemoriesThemeVideoServiceImpl$getAssetValidInfo$assetValid$1(List<String> list, StringAssetMap stringAssetMap, Continuation<? super MemoriesThemeVideoServiceImpl$getAssetValidInfo$assetValid$1> continuation) {
        super(2, continuation);
        this.$assetsIDs = list;
        this.$assetsMap = stringAssetMap;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        MemoriesThemeVideoServiceImpl$getAssetValidInfo$assetValid$1 memoriesThemeVideoServiceImpl$getAssetValidInfo$assetValid$1 = new MemoriesThemeVideoServiceImpl$getAssetValidInfo$assetValid$1(this.$assetsIDs, this.$assetsMap, continuation);
        memoriesThemeVideoServiceImpl$getAssetValidInfo$assetValid$1.L$0 = obj;
        return memoriesThemeVideoServiceImpl$getAssetValidInfo$assetValid$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends C703540Rbx>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super List<C703540Rbx>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<C703540Rbx>> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Deferred deferredAsync$default;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            List<String> list = this.$assetsIDs;
            StringAssetMap stringAssetMap = this.$assetsMap;
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                Asset asset = (Asset) stringAssetMap.get(it.next());
                if (asset != null && (deferredAsync$default = BuildersKt__Builders_commonKt.async$default(coroutineScope, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new MemoriesThemeVideoServiceImpl$getAssetValidInfo$assetValid$1$jobs$1$1$1(asset, null), 2, null)) != null) {
                    arrayList.add(deferredAsync$default);
                }
            }
            Deferred[] deferredArr = (Deferred[]) arrayList.toArray(new Deferred[0]);
            Deferred[] deferredArr2 = (Deferred[]) Arrays.copyOf(deferredArr, deferredArr.length);
            this.label = 1;
            obj = AwaitKt.awaitAll(deferredArr2, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return obj;
    }
}
