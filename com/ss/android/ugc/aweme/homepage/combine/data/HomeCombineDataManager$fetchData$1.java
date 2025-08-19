package com.ss.android.ugc.aweme.homepage.combine.data;

import X.C1994507kq;
import X.C548960LYd;
import X.InterfaceC548950LYc;
import com.ss.android.ugc.aweme.homepage.combine.CombineRequestScene;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.ranges.RangesKt___RangesKt;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.homepage.combine.data.HomeCombineDataManager$fetchData$1", f = "HomeCombineDataManager.kt", i = {}, l = {148}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class HomeCombineDataManager$fetchData$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ CombineRequestScene $scene;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeCombineDataManager$fetchData$1(CombineRequestScene combineRequestScene, Continuation<? super HomeCombineDataManager$fetchData$1> continuation) {
        super(2, continuation);
        this.$scene = combineRequestScene;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new HomeCombineDataManager$fetchData$1(this.$scene, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        List<String> listEmptyList;
        int iCoerceAtLeast;
        C1994507kq c1994507kqLIZJ;
        Integer numLIZ;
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
            HashMap map = new HashMap();
            ConcurrentHashMap<String, InterfaceC548950LYc> concurrentHashMap = HomeCombineDataManager.LIZJ;
            CombineRequestScene combineRequestScene = this.$scene;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry<String, InterfaceC548950LYc> entry : concurrentHashMap.entrySet()) {
                InterfaceC548950LYc value = entry.getValue();
                value.LIZIZ(combineRequestScene);
                HomeCombineDataManager.LIZ.getClass();
                if (combineRequestScene.needFrequencyControl()) {
                    C548960LYd c548960LYd = HomeCombineDataManager.LJIIJJI;
                    if (c548960LYd == null || (listEmptyList = c548960LYd.LIZIZ()) == null) {
                        listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                    }
                    if (listEmptyList.contains(value.getBusinessId())) {
                        C548960LYd c548960LYd2 = HomeCombineDataManager.LJIIJJI;
                        if (c548960LYd2 != null && (c1994507kqLIZJ = c548960LYd2.LIZJ()) != null && (numLIZ = c1994507kqLIZJ.LIZ()) != null) {
                            iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(numLIZ.intValue(), HomeCombineDataManager.LJIIJ);
                        } else {
                            iCoerceAtLeast = 3600;
                        }
                        Long l = HomeCombineDataManager.LIZLLL.get(value.getBusinessId());
                        if (l != null && l.longValue() > 0) {
                            if ((System.currentTimeMillis() - l.longValue()) / 1000 >= iCoerceAtLeast) {
                            }
                        }
                    }
                }
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
            CombineRequestScene combineRequestScene2 = this.$scene;
            for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                map.put(entry2.getKey(), ((InterfaceC548950LYc) entry2.getValue()).LIZJ(combineRequestScene2));
            }
            if (map.isEmpty()) {
                HomeCombineDataManager homeCombineDataManager = HomeCombineDataManager.LIZ;
                String str = "no business fetch data: " + this.$scene;
                homeCombineDataManager.getClass();
                HomeCombineDataManager.LJFF(str);
                return Unit.INSTANCE;
            }
            HomeCombineDataManager homeCombineDataManager2 = HomeCombineDataManager.LIZ;
            CombineRequestScene combineRequestScene3 = this.$scene;
            this.label = 1;
            if (homeCombineDataManager2.LJ(map, combineRequestScene3, 0, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
