package com.ss.android.ugc.aweme.feed.danmaku.pendant;

import X.C527420KfZ;
import X.C527430Kfa;
import java.io.File;
import java.io.FileFilter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.FilesKt__UtilsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.feed.danmaku.pendant.ResourceWalker$walkResourceDir$2", f = "ResourceWalker.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class ResourceWalker$walkResourceDir$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Set<? extends RemoteResource>>, Object> {
    public final /* synthetic */ Set<RemoteResource> $remoteResource;
    public int label;
    public final /* synthetic */ C527420KfZ this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ResourceWalker$walkResourceDir$2(Set<RemoteResource> set, C527420KfZ c527420KfZ, Continuation<? super ResourceWalker$walkResourceDir$2> continuation) {
        super(2, continuation);
        this.$remoteResource = set;
        this.this$0 = c527420KfZ;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ResourceWalker$walkResourceDir$2(this.$remoteResource, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Set<? extends RemoteResource>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super Set<RemoteResource>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Set<RemoteResource>> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            Set<RemoteResource> set = this.$remoteResource;
            C527430Kfa c527430Kfa = this.this$0.LIZIZ;
            LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(set, 10)), 16));
            for (Object obj2 : set) {
                linkedHashMap.put(obj2, c527430Kfa.LIZ((RemoteResource) obj2));
            }
            Set<RemoteResource> set2 = this.$remoteResource;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(set2, 10));
            Iterator<T> it = set2.iterator();
            while (it.hasNext()) {
                arrayList.add(MapsKt__MapsKt.getValue(linkedHashMap, it.next()));
            }
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                arrayList2.add(((File) it2.next()).getAbsolutePath());
            }
            File[] fileArrListFiles = this.this$0.LIZ.listFiles(new FileFilter() { // from class: X.0KfY
                @Override // java.io.FileFilter
                public final boolean accept(File p0) {
                    Intrinsics.checkNotNullParameter(p0, "p0");
                    return p0.isDirectory();
                }
            });
            if (fileArrListFiles == null) {
                fileArrListFiles = new File[0];
            }
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            for (File file : fileArrListFiles) {
                if (!arrayList2.contains(file.getAbsolutePath())) {
                    Intrinsics.checkNotNull(file);
                    FilesKt__UtilsKt.deleteRecursively(file);
                } else if (!new File(file, ".resource_ready").exists()) {
                    Intrinsics.checkNotNull(file);
                    FilesKt__UtilsKt.deleteRecursively(file);
                } else {
                    String absolutePath = file.getAbsolutePath();
                    Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
                    linkedHashSet.add(absolutePath);
                }
            }
            Set<RemoteResource> set3 = this.$remoteResource;
            ArrayList arrayList3 = new ArrayList();
            for (Object obj3 : set3) {
                if (!linkedHashSet.contains(((File) MapsKt__MapsKt.getValue(linkedHashMap, obj3)).getAbsolutePath())) {
                    arrayList3.add(obj3);
                }
            }
            return CollectionsKt___CollectionsKt.toSet(arrayList3);
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
