package com.ss.android.ugc.aweme.bizlogic.imcontact;

import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.localize.biz.user.LocalizeUserEntity;
import com.ss.android.ugc.aweme.localize.storage.LocalizeConflictStrategy;
import com.ss.android.ugc.aweme.localize.storage.condition.CombinationOperator;
import com.ss.android.ugc.aweme.usercenter.internal.utils.UserCenterUtils;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS360S0000000_8;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.bizlogic.imcontact.SocialContactDataServiceImpl$fillPinyinForLocalUser$2", f = "SocialContactDataServiceImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class SocialContactDataServiceImpl$fillPinyinForLocalUser$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;

    public SocialContactDataServiceImpl$fillPinyinForLocalUser$2(Continuation<? super SocialContactDataServiceImpl$fillPinyinForLocalUser$2> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SocialContactDataServiceImpl$fillPinyinForLocalUser$2(continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0ElX] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            new Object() { // from class: X.0ElX
                public boolean LIZ;

                /* JADX WARN: Multi-variable type inference failed */
                public final void LIZ() {
                    boolean z;
                    Object objCreateFailure;
                    Object obj2;
                    boolean z2;
                    Object objCreateFailure2;
                    int iIntValue;
                    if (!IMProxy.get().getContactService().LJI()) {
                        return;
                    }
                    String str = C244000qB.LIZ;
                    int iLIZIZ = C378250ElY.LIZIZ(str);
                    boolean z3 = true;
                    if (str.length() == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (!z && iLIZIZ < 2) {
                        if (this.LIZ) {
                            return;
                        }
                        this.LIZ = true;
                        C378340Elh c378340Elh = new C378340Elh(new AbstractC381060Eq5() { // from class: X.0Ela
                        }, new C378310Ele("init_letter", ""), CombinationOperator.OR);
                        LocalizeUserEntity.Companion.getClass();
                        C378090ElI c378090ElI = (C378090ElI) C378230ElW.LIZ().LJ(c378340Elh, new C377860Ekv("fillPinyin")).commit();
                        if (c378090ElI.LIZIZ()) {
                            Integer num = (Integer) c378090ElI.LIZ;
                            if (num != null) {
                                iIntValue = num.intValue();
                            } else {
                                iIntValue = 0;
                            }
                            objCreateFailure = Integer.valueOf(iIntValue);
                            Result.m1866constructorimpl(objCreateFailure);
                        } else {
                            Throwable runtimeException = c378090ElI.LIZIZ;
                            if (runtimeException == null) {
                                runtimeException = new RuntimeException("error");
                            }
                            objCreateFailure = ResultKt.createFailure(runtimeException);
                            Result.m1866constructorimpl(objCreateFailure);
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("PinyinFillTask");
                        sb.append(", emptyPinyinCountRet:");
                        if (Result.m1872isFailureimpl(objCreateFailure)) {
                            obj2 = null;
                        } else {
                            obj2 = objCreateFailure;
                        }
                        sb.append(obj2);
                        C378330Elg.LIZ(StringBuilderCache.release(sb));
                        if (Result.m1873isSuccessimpl(objCreateFailure)) {
                            if (Result.m1872isFailureimpl(objCreateFailure)) {
                                objCreateFailure = null;
                            }
                            Integer num2 = (Integer) objCreateFailure;
                            if (num2 != null && num2.intValue() > 0) {
                                int i = 0;
                                int iIntValue2 = 0;
                                int i2 = 0;
                                boolean z4 = true;
                                while (z4 && i < 100) {
                                    C378260ElZ c378260ElZ = new C378260ElZ(5, i2);
                                    ((ArrayList) c378260ElZ.LIZJ).add(new C378320Elf(z3));
                                    LocalizeUserEntity.Companion.getClass();
                                    C378090ElI c378090ElI2 = (C378090ElI) C378230ElW.LIZ().LJI(new C377880Ekx(c378260ElZ), new C377860Ekv("fillPinyin")).commit();
                                    if (!c378090ElI2.LIZIZ()) {
                                        Throwable runtimeException2 = c378090ElI2.LIZIZ;
                                        if (runtimeException2 == null) {
                                            runtimeException2 = new RuntimeException("failed");
                                        }
                                        objCreateFailure2 = ResultKt.createFailure(runtimeException2);
                                        Result.m1866constructorimpl(objCreateFailure2);
                                    } else {
                                        List listEmptyList = (List) c378090ElI2.LIZ;
                                        if (listEmptyList == null) {
                                            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                                        }
                                        ArrayList arrayList = new ArrayList();
                                        for (Object obj3 : listEmptyList) {
                                            String initialLetter = ((LocalizeUserEntity) obj3).getInitialLetter();
                                            if (initialLetter == null || initialLetter.length() == 0) {
                                                arrayList.add(obj3);
                                            }
                                        }
                                        if (!arrayList.isEmpty()) {
                                            String strLIZLLL = UserCenterUtils.LIZLLL(arrayList, AFLambdaS360S0000000_8.get$arr$(162));
                                            StringBuilder sb2 = StringBuilderCache.get();
                                            sb2.append("fillPinyin , ");
                                            sb2.append(strLIZLLL);
                                            C378330Elg.LIZ(StringBuilderCache.release(sb2));
                                            LocalizeUserEntity.Companion.getClass();
                                            C378230ElW.LIZIZ().LIZ(new C377860Ekv("fillPinyin"), arrayList, LocalizeConflictStrategy.Replace).commit();
                                        }
                                        objCreateFailure2 = TuplesKt.to(Integer.valueOf(listEmptyList.size()), Integer.valueOf(arrayList.size()));
                                        Result.m1866constructorimpl(objCreateFailure2);
                                    }
                                    i++;
                                    Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure2);
                                    if (thM1869exceptionOrNullimpl != null) {
                                        StringBuilder sb3 = StringBuilderCache.get();
                                        sb3.append("setPinyinFillVersion , error stop, loopCount:");
                                        sb3.append(i);
                                        sb3.append(", totalUpdateCount:");
                                        sb3.append(iIntValue2);
                                        sb3.append(", ");
                                        sb3.append(thM1869exceptionOrNullimpl.getMessage());
                                        C378330Elg.LIZ(StringBuilderCache.release(sb3));
                                        break;
                                    }
                                    i2 += 5;
                                    if (Result.m1872isFailureimpl(objCreateFailure2)) {
                                        objCreateFailure2 = null;
                                    }
                                    Pair pair = (Pair) objCreateFailure2;
                                    if (pair == null) {
                                        pair = TuplesKt.to(0, 0);
                                    }
                                    int iIntValue3 = ((Number) pair.getFirst()).intValue();
                                    iIntValue2 += ((Number) pair.getSecond()).intValue();
                                    if (iIntValue3 < 5) {
                                        z4 = false;
                                    }
                                    z3 = true;
                                }
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append("updatePinyin loopCount:");
                                sb4.append(i);
                                sb4.append(", totalUpdateCount:");
                                sb4.append(iIntValue2);
                                C378330Elg.LIZ(StringBuilderCache.release(sb4));
                            }
                            int iLIZIZ2 = C378250ElY.LIZIZ(str) + 1;
                            Keva kevaLIZ = C378250ElY.LIZ();
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append("fill_version_count_");
                            sb5.append(str);
                            kevaLIZ.storeInt(StringBuilderCache.release(sb5), iLIZIZ2);
                            StringBuilder sb6 = StringBuilderCache.get();
                            sb6.append("PinyinFillTask");
                            sb6.append(", setPinyinFillVersion version:");
                            sb6.append(str);
                            sb6.append(" count:");
                            sb6.append(iLIZIZ2);
                            C378330Elg.LIZ(StringBuilderCache.release(sb6));
                            z2 = false;
                        } else {
                            z2 = false;
                        }
                        this.LIZ = z2;
                        return;
                    }
                    StringBuilder sb7 = StringBuilderCache.get();
                    sb7.append("PinyinFillTask");
                    sb7.append(", setPinyinFillVersion skip for version:");
                    sb7.append(str);
                    sb7.append(" count:");
                    sb7.append(iLIZIZ);
                    C378330Elg.LIZ(StringBuilderCache.release(sb7));
                }
            }.LIZ();
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
