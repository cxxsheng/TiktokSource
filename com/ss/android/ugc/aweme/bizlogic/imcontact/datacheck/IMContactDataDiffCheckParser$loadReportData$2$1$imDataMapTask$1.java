package com.ss.android.ugc.aweme.bizlogic.imcontact.datacheck;

import X.C377300Ek1;
import X.C378740EmL;
import X.C378810EmS;
import X.InterfaceC375520Eh9;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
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
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.bizlogic.imcontact.datacheck.IMContactDataDiffCheckParser$loadReportData$2$1$imDataMapTask$1", f = "IMContactDataDiffCheckParser.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class IMContactDataDiffCheckParser$loadReportData$2$1$imDataMapTask$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Map<String, ? extends C377300Ek1>>, Object> {
    public final /* synthetic */ C378810EmS $idInfo;
    public final /* synthetic */ C378740EmL $readParam;
    public int label;
    public final /* synthetic */ IMContactDataDiffCheckParser this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMContactDataDiffCheckParser$loadReportData$2$1$imDataMapTask$1(IMContactDataDiffCheckParser iMContactDataDiffCheckParser, C378740EmL c378740EmL, C378810EmS c378810EmS, Continuation<? super IMContactDataDiffCheckParser$loadReportData$2$1$imDataMapTask$1> continuation) {
        super(2, continuation);
        this.this$0 = iMContactDataDiffCheckParser;
        this.$readParam = c378740EmL;
        this.$idInfo = c378810EmS;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new IMContactDataDiffCheckParser$loadReportData$2$1$imDataMapTask$1(this.this$0, this.$readParam, this.$idInfo, continuation);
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
    /* JADX WARN: Type inference failed for: r6v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.util.ArrayList] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ?? EmptyList;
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
            Function1<? super C378810EmS, ? extends List<? extends InterfaceC375520Eh9>> function1 = c378740EmL.LJIIIIZZ;
            if (c378740EmL.LJI.LIZ && function1 != null) {
                List<? extends InterfaceC375520Eh9> listInvoke = function1.invoke(c378810EmS);
                ArrayList arrayList = new ArrayList();
                for (InterfaceC375520Eh9 interfaceC375520Eh9 : listInvoke) {
                    if ((interfaceC375520Eh9 instanceof IMUser) && interfaceC375520Eh9 != null) {
                        arrayList.add(interfaceC375520Eh9);
                    }
                }
                List<String> list = c378810EmS.LIZ;
                EmptyList = new ArrayList();
                for (Object obj2 : list) {
                    Iterator it = arrayList.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            IMUser iMUser = (IMUser) next;
                            if (c378810EmS.LIZIZ) {
                                zAreEqual = Intrinsics.areEqual(iMUser.getSecUid(), obj2);
                            } else {
                                zAreEqual = Intrinsics.areEqual(iMUser.getUid(), obj2);
                            }
                            if (zAreEqual) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    IMUser iMUser2 = (IMUser) next;
                    if (iMUser2 != null && (c377300Ek1LIZIZ = IMContactDataDiffCheckParser.LIZIZ(iMUser2, "CONTACT_DB", CollectionsKt__CollectionsKt.emptyList())) != null) {
                        EmptyList.add(c377300Ek1LIZIZ);
                    }
                }
            } else {
                EmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(EmptyList, 10)), 16));
            for (Object obj3 : EmptyList) {
                linkedHashMap.put(((C377300Ek1) obj3).LIZ, obj3);
            }
            return linkedHashMap;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
