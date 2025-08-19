package com.ss.android.ugc.aweme.memories.cloudalbum.foundation;

import cn.ever.cloud.sdk.entity.EcTask;
import cn.ever.cloud.sdk.entity.EcTaskItem;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.sync.Mutex;

/* loaded from: classes5.dex */
public final class CloudAlbumInnerService$download$4$1$1$2<T> implements FlowCollector {
    public final /* synthetic */ Mutex a;
    public final /* synthetic */ Ref.IntRef b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Ref.IntRef e;
    public final /* synthetic */ long f;
    public final /* synthetic */ Ref.LongRef g;
    public final /* synthetic */ List<EcTaskItem> h;
    public final /* synthetic */ Ref.ObjectRef<EcTask> i;
    public final /* synthetic */ Function3<EcTask, EcTaskItem, Continuation<? super Unit>, Object> j;
    public final /* synthetic */ Ref.ObjectRef<EcTaskItem> k;

    /* JADX WARN: Multi-variable type inference failed */
    public CloudAlbumInnerService$download$4$1$1$2(Mutex mutex, Ref.IntRef intRef, int i, int i2, Ref.IntRef intRef2, long j, Ref.LongRef longRef, List<EcTaskItem> list, Ref.ObjectRef<EcTask> objectRef, Function3<? super EcTask, ? super EcTaskItem, ? super Continuation<? super Unit>, ? extends Object> function3, Ref.ObjectRef<EcTaskItem> objectRef2) {
        this.a = mutex;
        this.b = intRef;
        this.c = i;
        this.d = i2;
        this.e = intRef2;
        this.f = j;
        this.g = longRef;
        this.h = list;
        this.i = objectRef;
        this.j = function3;
        this.k = objectRef2;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002e  */
    @Override // kotlinx.coroutines.flow.FlowCollector
    /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object emit(cn.ever.cloud.sdk.entity.EcTask r31, kotlin.coroutines.Continuation<? super kotlin.Unit> r32) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 561
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumInnerService$download$4$1$1$2.emit(cn.ever.cloud.sdk.entity.EcTask, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
