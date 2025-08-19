package com.ss.android.ugc.aweme.bizlogic.imcontact.datacheck;

import X.C377300Ek1;
import X.C378740EmL;
import X.C378780EmP;
import X.C378790EmQ;
import X.C378810EmS;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.localize.biz.imbizinfo.ContactMigrateUCSettings;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Deferred;

@DebugMetadata(c = "com.ss.android.ugc.aweme.bizlogic.imcontact.datacheck.IMContactDataDiffCheckParser$loadReportData$2", f = "IMContactDataDiffCheckParser.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_4}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class IMContactDataDiffCheckParser$loadReportData$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends C378790EmQ>>, Object> {
    public final /* synthetic */ C378740EmL $readParam;
    public int label;
    public final /* synthetic */ IMContactDataDiffCheckParser this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMContactDataDiffCheckParser$loadReportData$2(C378740EmL c378740EmL, IMContactDataDiffCheckParser iMContactDataDiffCheckParser, Continuation<? super IMContactDataDiffCheckParser$loadReportData$2> continuation) {
        super(2, continuation);
        this.$readParam = c378740EmL;
        this.this$0 = iMContactDataDiffCheckParser;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new IMContactDataDiffCheckParser$loadReportData$2(this.$readParam, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends C378790EmQ>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super List<C378790EmQ>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<C378790EmQ>> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.bizlogic.imcontact.datacheck.IMContactDataDiffCheckParser$loadReportData$2$1", f = "IMContactDataDiffCheckParser.kt", i = {0}, l = {MotionEventCompat.AXIS_GENERIC_11, MotionEventCompat.AXIS_GENERIC_11}, m = "invokeSuspend", n = {"ucDataMapTask"}, s = {"L$0"})
    /* renamed from: com.ss.android.ugc.aweme.bizlogic.imcontact.datacheck.IMContactDataDiffCheckParser$loadReportData$2$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Pair<? extends Map<String, ? extends C377300Ek1>, ? extends Map<String, ? extends C377300Ek1>>>, Object> {
        public final /* synthetic */ C378810EmS $idInfo;
        public final /* synthetic */ C378740EmL $readParam;
        public /* synthetic */ Object L$0;
        public int label;
        public final /* synthetic */ IMContactDataDiffCheckParser this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(IMContactDataDiffCheckParser iMContactDataDiffCheckParser, C378740EmL c378740EmL, C378810EmS c378810EmS, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = iMContactDataDiffCheckParser;
            this.$readParam = c378740EmL;
            this.$idInfo = c378810EmS;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$readParam, this.$idInfo, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Pair<? extends Map<String, ? extends C377300Ek1>, ? extends Map<String, ? extends C377300Ek1>>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super Pair<? extends Map<String, C377300Ek1>, ? extends Map<String, C377300Ek1>>>) continuation);
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Pair<? extends Map<String, C377300Ek1>, ? extends Map<String, C377300Ek1>>> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Deferred deferredAsync$default;
            Object obj2;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        obj2 = this.L$0;
                        ResultKt.throwOnFailure(obj);
                        return TuplesKt.to(obj2, obj);
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                deferredAsync$default = (Deferred) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                Deferred deferredAsync$default2 = BuildersKt__Builders_commonKt.async$default(coroutineScope, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new IMContactDataDiffCheckParser$loadReportData$2$1$imDataMapTask$1(this.this$0, this.$readParam, this.$idInfo, null), 2, null);
                deferredAsync$default = BuildersKt__Builders_commonKt.async$default(coroutineScope, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new IMContactDataDiffCheckParser$loadReportData$2$1$ucDataMapTask$1(this.this$0, this.$readParam, this.$idInfo, null), 2, null);
                this.L$0 = deferredAsync$default;
                this.label = 1;
                obj = deferredAsync$default2.await(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            this.L$0 = obj;
            this.label = 2;
            Object objAwait = deferredAsync$default.await(this);
            if (objAwait == coroutine_suspended) {
                return coroutine_suspended;
            }
            obj2 = obj;
            obj = objAwait;
            return TuplesKt.to(obj2, obj);
        }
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
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$readParam, new C378810EmS(CollectionsKt___CollectionsKt.take(this.$readParam.LIZ, ((C378780EmP) ContactMigrateUCSettings.LIZJ.getValue()).LIZ()), this.$readParam.LIZIZ), null);
            this.label = 1;
            obj = CoroutineScopeKt.coroutineScope(anonymousClass1, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        Pair pair = (Pair) obj;
        Map map = (Map) pair.getFirst();
        Map map2 = (Map) pair.getSecond();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            linkedHashMap.put(entry.getKey(), new C378790EmQ((C377300Ek1) entry.getValue(), (C377300Ek1) map2.get(entry.getKey())));
        }
        for (Map.Entry entry2 : map2.entrySet()) {
            if (!linkedHashMap.containsKey(entry2.getKey())) {
                linkedHashMap.put(entry2.getKey(), new C378790EmQ((C377300Ek1) entry2.getValue(), (C377300Ek1) map.get(entry2.getKey())));
            }
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = linkedHashMap.entrySet().iterator();
        while (it.hasNext()) {
            Object value = ((Map.Entry) it.next()).getValue();
            if (value != null) {
                arrayList.add(value);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            Object next = it2.next();
            C378790EmQ c378790EmQ = (C378790EmQ) next;
            if (c378790EmQ.LIZ != null || c378790EmQ.LIZIZ != null) {
                arrayList2.add(next);
            }
        }
        return arrayList2;
    }
}
