package com.ss.android.ugc.aweme.poi.bridge.xbridge;

import X.C519880KKh;
import com.ss.ugc.aweme.EditorResource;
import java.util.Map;
import java.util.Vector;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.poi.bridge.xbridge.XPoiCreationEditMethod$handleImages$4$imageDeferreds$1$1", f = "XPoiCreationEditMethod.kt", i = {1}, l = {126, 130}, m = "invokeSuspend", n = {"entity"}, s = {"L$0"})
/* loaded from: classes5.dex */
public final class XPoiCreationEditMethod$handleImages$4$imageDeferreds$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $dir;
    public final /* synthetic */ ConcurrentHashMap<Integer, C519880KKh> $downloadList;
    public final /* synthetic */ Map.Entry<Integer, C519880KKh> $it;
    public final /* synthetic */ Vector<EditorResource> $resultList;
    public Object L$0;
    public int label;
    public final /* synthetic */ XPoiCreationEditMethod this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XPoiCreationEditMethod$handleImages$4$imageDeferreds$1$1(Map.Entry<Integer, C519880KKh> entry, String str, Vector<EditorResource> vector, XPoiCreationEditMethod xPoiCreationEditMethod, ConcurrentHashMap<Integer, C519880KKh> concurrentHashMap, Continuation<? super XPoiCreationEditMethod$handleImages$4$imageDeferreds$1$1> continuation) {
        super(2, continuation);
        this.$it = entry;
        this.$dir = str;
        this.$resultList = vector;
        this.this$0 = xPoiCreationEditMethod;
        this.$downloadList = concurrentHashMap;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new XPoiCreationEditMethod$handleImages$4$imageDeferreds$1$1(this.$it, this.$dir, this.$resultList, this.this$0, this.$downloadList, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0020  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            Method dump skipped, instructions count: 344
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poi.bridge.xbridge.XPoiCreationEditMethod$handleImages$4$imageDeferreds$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
