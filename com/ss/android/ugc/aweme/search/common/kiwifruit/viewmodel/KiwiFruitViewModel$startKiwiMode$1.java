package com.ss.android.ugc.aweme.search.common.kiwifruit.viewmodel;

import X.C1212270hXi;
import X.C1212300hXl;
import com.ss.android.ugc.aweme.discover.commodity.api.KiwiStruct;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import java.util.Map;
import kotlin.Pair;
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
import kotlinx.coroutines.flow.MutableStateFlow;

@DebugMetadata(c = "com.ss.android.ugc.aweme.search.common.kiwifruit.viewmodel.KiwiFruitViewModel$startKiwiMode$1", f = "KiwiFruitViewModel.kt", i = {}, l = {110, 128}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes20.dex */
public final class KiwiFruitViewModel$startKiwiMode$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C1212270hXi $data;
    public final /* synthetic */ boolean $needResetSheet;
    public int label;
    public final /* synthetic */ KiwiFruitViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KiwiFruitViewModel$startKiwiMode$1(KiwiFruitViewModel kiwiFruitViewModel, C1212270hXi c1212270hXi, boolean z, Continuation<? super KiwiFruitViewModel$startKiwiMode$1> continuation) {
        super(2, continuation);
        this.this$0 = kiwiFruitViewModel;
        this.$data = c1212270hXi;
        this.$needResetSheet = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new KiwiFruitViewModel$startKiwiMode$1(this.this$0, this.$data, this.$needResetSheet, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String imprId;
        String string;
        String string2;
        Boolean boolIsAutoPlay;
        Boolean needPlayFinish;
        Boolean boolIsWrapHeight;
        boolean z;
        Map<String, Object> logInfo;
        Object obj2;
        Map<String, Object> logInfo2;
        Object obj3;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            MutableStateFlow<Pair<C1212300hXl, Boolean>> mutableStateFlow = this.this$0.a;
            C1212270hXi c1212270hXi = this.$data;
            String str = c1212270hXi.LIZ;
            KiwiStruct kiwiStruct = c1212270hXi.LIZJ;
            LogPbBean logPbBean = c1212270hXi.LIZLLL;
            Boolean boolBoxBoolean = null;
            if (logPbBean != null) {
                imprId = logPbBean.getImprId();
            } else {
                imprId = null;
            }
            C1212270hXi c1212270hXi2 = this.$data;
            String str2 = c1212270hXi2.LJFF;
            KiwiStruct kiwiStruct2 = c1212270hXi2.LIZJ;
            if (kiwiStruct2 != null && (logInfo2 = kiwiStruct2.getLogInfo()) != null && (obj3 = logInfo2.get("search_result_id")) != null) {
                string = obj3.toString();
            } else {
                string = null;
            }
            C1212270hXi c1212270hXi3 = this.$data;
            String str3 = c1212270hXi3.LJI;
            KiwiStruct kiwiStruct3 = c1212270hXi3.LIZJ;
            if (kiwiStruct3 != null && (logInfo = kiwiStruct3.getLogInfo()) != null && (obj2 = logInfo.get("token_type")) != null) {
                string2 = obj2.toString();
            } else {
                string2 = null;
            }
            C1212270hXi c1212270hXi4 = this.$data;
            LogPbBean logPbBean2 = c1212270hXi4.LIZLLL;
            String str4 = c1212270hXi4.LIZIZ;
            KiwiStruct kiwiStruct4 = c1212270hXi4.LIZJ;
            if (kiwiStruct4 != null) {
                boolIsAutoPlay = kiwiStruct4.isAutoPlay();
            } else {
                boolIsAutoPlay = null;
            }
            KiwiStruct kiwiStruct5 = this.$data.LIZJ;
            if (kiwiStruct5 != null) {
                needPlayFinish = kiwiStruct5.getNeedPlayFinish();
            } else {
                needPlayFinish = null;
            }
            KiwiStruct kiwiStruct6 = this.$data.LIZJ;
            if (kiwiStruct6 != null) {
                boolIsWrapHeight = kiwiStruct6.isWrapHeight();
            } else {
                boolIsWrapHeight = null;
            }
            KiwiStruct kiwiStruct7 = this.$data.LIZJ;
            if (kiwiStruct7 != null) {
                boolBoxBoolean = Boxing.boxBoolean(kiwiStruct7.isNativeReportShow());
            }
            KiwiStruct kiwiStruct8 = this.$data.LIZJ;
            if (kiwiStruct8 != null && kiwiStruct8.isAladdin()) {
                z = true;
            } else {
                z = false;
            }
            Pair<C1212300hXl, Boolean> pair = new Pair<>(new C1212300hXl(str, str2, imprId, string, kiwiStruct, str3, string2, str4, logPbBean2, boolIsAutoPlay, needPlayFinish, boolIsWrapHeight, boolBoxBoolean, z), Boxing.boxBoolean(this.$needResetSheet));
            this.label = 1;
            if (mutableStateFlow.emit(pair, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        MutableStateFlow<Integer> mutableStateFlow2 = this.this$0.e;
        Integer numBoxInt = Boxing.boxInt(this.$data.LJII);
        this.label = 2;
        if (mutableStateFlow2.emit(numBoxInt, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }
}
