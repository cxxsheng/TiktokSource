package com.ixigua.create.publish.video.coverpick.other;

import X.C548190LVe;
import X.C548200LVf;
import X.C548210LVg;
import X.C548230LVi;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ixigua.create.publish.video.coverpick.other.MainThreadCache$getNoCacheTask$2", f = "VideoFrameCache.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class MainThreadCache$getNoCacheTask$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<C548230LVi>>, Object> {
    public final /* synthetic */ List<C548200LVf> $requestInfoList;
    public int label;
    public final /* synthetic */ C548210LVg this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MainThreadCache$getNoCacheTask$2(List<C548200LVf> list, C548210LVg c548210LVg, Continuation<? super MainThreadCache$getNoCacheTask$2> continuation) {
        super(2, continuation);
        this.$requestInfoList = list;
        this.this$0 = c548210LVg;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MainThreadCache$getNoCacheTask$2(this.$requestInfoList, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super List<C548230LVi>> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            List<C548200LVf> list = this.$requestInfoList;
            C548210LVg c548210LVg = this.this$0;
            for (C548200LVf c548200LVf : list) {
                for (C548230LVi c548230LVi : c548200LVf.LIZIZ) {
                    C548190LVe c548190LVe = (C548190LVe) ((LinkedHashMap) c548210LVg.LIZ).get(c548230LVi.LJ);
                    if (c548190LVe == null) {
                        c548210LVg.LIZ.put(c548230LVi.LJ, new C548190LVe());
                    } else {
                        int i = c548190LVe.LIZ;
                        c548190LVe.LIZ = i + 1;
                        Boxing.boxInt(i);
                    }
                }
                for (C548230LVi c548230LVi2 : c548200LVf.LIZ) {
                    C548190LVe c548190LVe2 = (C548190LVe) ((LinkedHashMap) c548210LVg.LIZ).get(c548230LVi2.LJ);
                    if (c548190LVe2 != null) {
                        int i2 = c548190LVe2.LIZ - 1;
                        c548190LVe2.LIZ = i2;
                        if (i2 <= 0) {
                            c548210LVg.LIZ.remove(c548230LVi2.LJ);
                            c548190LVe2.LIZ = 0;
                        }
                    }
                }
                for (C548230LVi c548230LVi3 : c548200LVf.LIZJ) {
                    if (((LinkedHashMap) c548210LVg.LIZ).get(c548230LVi3.LJ) == null) {
                        c548210LVg.LIZ.put(c548230LVi3.LJ, new C548190LVe());
                    }
                    C548230LVi c548230LVi4 = (C548230LVi) linkedHashMap.get(c548230LVi3.LJ);
                    if (c548230LVi4 == null || c548230LVi4.LIZJ < c548230LVi3.LIZJ) {
                        linkedHashMap.put(c548230LVi3.LJ, c548230LVi3);
                    }
                }
            }
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (Map.Entry entry : ((LinkedHashMap) this.this$0.LIZ).entrySet()) {
                Object key = entry.getKey();
                C548190LVe c548190LVe3 = (C548190LVe) entry.getValue();
                Object obj2 = linkedHashMap.get(key);
                if (obj2 == null) {
                    arrayList.add(key);
                } else if (c548190LVe3.LIZIZ == null) {
                    arrayList2.add(obj2);
                }
            }
            C548210LVg c548210LVg2 = this.this$0;
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                c548210LVg2.LIZ.remove(it.next());
            }
            return arrayList2;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
