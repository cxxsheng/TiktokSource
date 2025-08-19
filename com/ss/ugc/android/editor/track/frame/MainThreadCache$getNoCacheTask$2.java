package com.ss.ugc.android.editor.track.frame;

import X.C0LVN;
import X.C0LVO;
import X.C0LVS;
import X.C0LVZ;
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

@DebugMetadata(c = "com.ss.ugc.android.editor.track.frame.MainThreadCache$getNoCacheTask$2", f = "VideoFrameCache.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class MainThreadCache$getNoCacheTask$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<C0LVS>>, Object> {
    public final /* synthetic */ List<C0LVZ> $requestInfoList;
    public int label;
    public final /* synthetic */ C0LVN this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MainThreadCache$getNoCacheTask$2(List<C0LVZ> list, C0LVN c0lvn, Continuation<? super MainThreadCache$getNoCacheTask$2> continuation) {
        super(2, continuation);
        this.$requestInfoList = list;
        this.this$0 = c0lvn;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MainThreadCache$getNoCacheTask$2(this.$requestInfoList, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super List<C0LVS>> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            List<C0LVZ> list = this.$requestInfoList;
            C0LVN c0lvn = this.this$0;
            for (C0LVZ c0lvz : list) {
                for (C0LVS c0lvs : c0lvz.LIZIZ) {
                    C0LVO c0lvo = (C0LVO) ((LinkedHashMap) c0lvn.LIZ).get(c0lvs.LJFF);
                    if (c0lvo == null) {
                        c0lvn.LIZ.put(c0lvs.LJFF, new C0LVO());
                    } else {
                        int i = c0lvo.LIZ;
                        c0lvo.LIZ = i + 1;
                        Boxing.boxInt(i);
                    }
                }
                for (C0LVS c0lvs2 : c0lvz.LIZ) {
                    C0LVO c0lvo2 = (C0LVO) ((LinkedHashMap) c0lvn.LIZ).get(c0lvs2.LJFF);
                    if (c0lvo2 != null) {
                        int i2 = c0lvo2.LIZ - 1;
                        c0lvo2.LIZ = i2;
                        if (i2 <= 0) {
                            c0lvn.LIZ.remove(c0lvs2.LJFF);
                            c0lvo2.LIZ = 0;
                        }
                    }
                }
                for (C0LVS c0lvs3 : c0lvz.LIZJ) {
                    if (((LinkedHashMap) c0lvn.LIZ).get(c0lvs3.LJFF) == null) {
                        c0lvn.LIZ.put(c0lvs3.LJFF, new C0LVO());
                    }
                    C0LVS c0lvs4 = (C0LVS) linkedHashMap.get(c0lvs3.LJFF);
                    if (c0lvs4 == null || c0lvs4.LIZJ < c0lvs3.LIZJ) {
                        linkedHashMap.put(c0lvs3.LJFF, c0lvs3);
                    }
                }
            }
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (Map.Entry entry : ((LinkedHashMap) this.this$0.LIZ).entrySet()) {
                Object key = entry.getKey();
                C0LVO c0lvo3 = (C0LVO) entry.getValue();
                Object obj2 = linkedHashMap.get(key);
                if (obj2 == null) {
                    arrayList.add(key);
                } else if (c0lvo3.LIZIZ == null) {
                    arrayList2.add(obj2);
                }
            }
            C0LVN c0lvn2 = this.this$0;
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                c0lvn2.LIZ.remove(it.next());
            }
            return arrayList2;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
