package com.ss.android.ugc.aweme.bizlogic.imcontact.datacheck;

import X.C377300Ek1;
import X.C378080ElH;
import X.C378740EmL;
import X.C378810EmS;
import X.C380960Epv;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.socialrelation.pack.PackScene;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.bizlogic.imcontact.datacheck.IMContactDataDiffCheckParser$loadReportData$2$1$ucDataMapTask$1", f = "IMContactDataDiffCheckParser.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class IMContactDataDiffCheckParser$loadReportData$2$1$ucDataMapTask$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Map<String, ? extends C377300Ek1>>, Object> {
    public final /* synthetic */ C378810EmS $idInfo;
    public final /* synthetic */ C378740EmL $readParam;
    public int label;
    public final /* synthetic */ IMContactDataDiffCheckParser this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMContactDataDiffCheckParser$loadReportData$2$1$ucDataMapTask$1(IMContactDataDiffCheckParser iMContactDataDiffCheckParser, C378740EmL c378740EmL, C378810EmS c378810EmS, Continuation<? super IMContactDataDiffCheckParser$loadReportData$2$1$ucDataMapTask$1> continuation) {
        super(2, continuation);
        this.this$0 = iMContactDataDiffCheckParser;
        this.$readParam = c378740EmL;
        this.$idInfo = c378810EmS;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new IMContactDataDiffCheckParser$loadReportData$2$1$ucDataMapTask$1(this.this$0, this.$readParam, this.$idInfo, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Map<String, ? extends C377300Ek1>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super Map<String, C377300Ek1>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Map<String, C377300Ek1>> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.List] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ?? arrayList;
        Object next;
        C377300Ek1 c377300Ek1LIZIZ;
        boolean zAreEqual;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            IMContactDataDiffCheckParser iMContactDataDiffCheckParser = this.this$0;
            C378740EmL c378740EmL = this.$readParam;
            C378810EmS c378810EmS = this.$idInfo;
            iMContactDataDiffCheckParser.getClass();
            if (!c378740EmL.LJI.LIZIZ) {
                arrayList = CollectionsKt__CollectionsKt.emptyList();
            } else {
                List<String> list = c378810EmS.LIZ;
                List<C378080ElH<IMUser>> list2 = RelationService.INSTANCE.imContactService().LIZLLL(new C380960Epv(PackScene.IM, c378740EmL.LIZJ, list, c378810EmS.LIZIZ)).LIZ;
                arrayList = new ArrayList();
                for (Object obj2 : list) {
                    Iterator it = list2.iterator();
                    do {
                        next = null;
                        if (!it.hasNext()) {
                            break;
                        }
                        next = it.next();
                        C378080ElH c378080ElH = (C378080ElH) next;
                        if (c378810EmS.LIZIZ) {
                            zAreEqual = Intrinsics.areEqual(((IMContact) c378080ElH.LIZ).getSecUid(), obj2);
                        } else {
                            zAreEqual = Intrinsics.areEqual(((IMUser) c378080ElH.LIZ).getUid(), obj2);
                        }
                    } while (!zAreEqual);
                    C378080ElH c378080ElH2 = (C378080ElH) next;
                    if (c378080ElH2 != null && (c377300Ek1LIZIZ = IMContactDataDiffCheckParser.LIZIZ((IMUser) c378080ElH2.LIZ, "UC_DB", c378080ElH2.LIZIZ)) != null) {
                        arrayList.add(c377300Ek1LIZIZ);
                    }
                }
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10)), 16));
            for (Object obj3 : arrayList) {
                linkedHashMap.put(((C377300Ek1) obj3).LIZ, obj3);
            }
            return linkedHashMap;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
