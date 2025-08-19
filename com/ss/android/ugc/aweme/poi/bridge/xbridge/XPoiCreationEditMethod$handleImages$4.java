package com.ss.android.ugc.aweme.poi.bridge.xbridge;

import X.C519880KKh;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.ugc.aweme.EditorResource;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.Vector;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.poi.bridge.xbridge.XPoiCreationEditMethod$handleImages$4", f = "XPoiCreationEditMethod.kt", i = {}, l = {BalanceExecutionNormalLow.ID}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class XPoiCreationEditMethod$handleImages$4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $dir;
    public final /* synthetic */ ConcurrentHashMap<Integer, C519880KKh> $downloadList;
    public final /* synthetic */ Vector<EditorResource> $resultList;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ XPoiCreationEditMethod this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XPoiCreationEditMethod$handleImages$4(ConcurrentHashMap<Integer, C519880KKh> concurrentHashMap, XPoiCreationEditMethod xPoiCreationEditMethod, String str, Vector<EditorResource> vector, Continuation<? super XPoiCreationEditMethod$handleImages$4> continuation) {
        super(2, continuation);
        this.$downloadList = concurrentHashMap;
        this.this$0 = xPoiCreationEditMethod;
        this.$dir = str;
        this.$resultList = vector;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        XPoiCreationEditMethod$handleImages$4 xPoiCreationEditMethod$handleImages$4 = new XPoiCreationEditMethod$handleImages$4(this.$downloadList, this.this$0, this.$dir, this.$resultList, continuation);
        xPoiCreationEditMethod$handleImages$4.L$0 = obj;
        return xPoiCreationEditMethod$handleImages$4;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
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
            ConcurrentHashMap<Integer, C519880KKh> concurrentHashMap = this.$downloadList;
            String str = this.$dir;
            Vector<EditorResource> vector = this.$resultList;
            XPoiCreationEditMethod xPoiCreationEditMethod = this.this$0;
            ArrayList arrayList = new ArrayList(concurrentHashMap.size());
            Iterator<Map.Entry<Integer, C519880KKh>> it = concurrentHashMap.entrySet().iterator();
            while (it.hasNext()) {
                arrayList.add(BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new XPoiCreationEditMethod$handleImages$4$imageDeferreds$1$1(it.next(), str, vector, xPoiCreationEditMethod, concurrentHashMap, null), 3, null));
            }
            this.label = 1;
            if (AwaitKt.awaitAll(arrayList, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        XPoiCreationEditMethod xPoiCreationEditMethod2 = this.this$0;
        XPoiCreationEditMethod.LIZJ(xPoiCreationEditMethod2, this.$downloadList.size(), null, null, Boxing.boxLong(jCurrentTimeMillis - xPoiCreationEditMethod2.f), 6);
        return Unit.INSTANCE;
    }
}
