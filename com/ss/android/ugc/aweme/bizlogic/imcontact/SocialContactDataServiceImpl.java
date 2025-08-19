package com.ss.android.ugc.aweme.bizlogic.imcontact;

import X.C2369321HiB;
import X.C377860Ekv;
import X.C378090ElI;
import X.C378170ElQ;
import X.C378230ElW;
import X.C378460Elt;
import X.C378760EmN;
import X.C380540EpF;
import X.C380900Epp;
import X.C380960Epv;
import X.C381320EqV;
import X.C381590Eqw;
import X.InterfaceC375520Eh9;
import X.InterfaceC378750EmM;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.bizlogic.imcontact.data.bizinfo.BizInfoImUserConverter;
import com.ss.android.ugc.aweme.bizlogic.imcontact.logic.ContactFollowChangeHandler;
import com.ss.android.ugc.aweme.bizlogic.imcontact.logic.SocialContactMemoryCacheUpdater;
import com.ss.android.ugc.aweme.bizlogic.imcontact.pack.IMUserPackService;
import com.ss.android.ugc.aweme.common.utils.RelationCoroutineTools;
import com.ss.android.ugc.aweme.im.service.contact.model.IMUserDataElement;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.localize.biz.follow.LocalizeFollowEntity;
import com.ss.android.ugc.aweme.localize.biz.imbizinfo.IMContactUCAndroidSettings;
import com.ss.android.ugc.aweme.localize.biz.imbizinfo.LocalizeImBizInfoEntity;
import com.ss.android.ugc.aweme.localize.biz.user.LocalizeUserEntity;
import com.ss.android.ugc.aweme.localize.storage.LocalizeConflictStrategy;
import com.ss.android.ugc.aweme.usercenter.service.UCUserRelationStatusLocalUpdateService;
import com.ss.android.ugc.aweme.utils.RelationLog;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS360S0000000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* loaded from: classes54.dex */
public final class SocialContactDataServiceImpl implements InterfaceC378750EmM {
    public static final SocialContactDataServiceImpl LIZ = new SocialContactDataServiceImpl();
    public static Function0<Unit> LIZIZ;

    @Override // X.InterfaceC378750EmM
    public final void LIZJ(Function1<? super List<C378460Elt>, Unit> onChange) {
        Intrinsics.checkNotNullParameter(onChange, "onChange");
        ContactFollowChangeHandler.LIZ(onChange);
        ContactFollowChangeHandler.LIZIZ(onChange);
    }

    @Override // X.InterfaceC378750EmM
    public final C381320EqV<IMUser> LIZLLL(C380960Epv request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return IMUserPackService.LIZJ(request);
    }

    @Override // X.InterfaceC378750EmM
    public final void LJFF(C380900Epp provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        SocialContactMemoryCacheUpdater.LIZIZ(provider);
    }

    @Override // X.InterfaceC378750EmM
    public final Object LIZIZ(Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), new SocialContactDataServiceImpl$fillPinyinForLocalUser$2(null), continuation);
        if (objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objWithContext;
        }
        return Unit.INSTANCE;
    }

    @Override // X.InterfaceC378750EmM
    public final void LJI(Function0<Unit> onChange) {
        Intrinsics.checkNotNullParameter(onChange, "onChange");
        if (!IMContactUCAndroidSettings.LIZ().LJ()) {
            LIZIZ = onChange;
        } else {
            BuildersKt__Builders_commonKt.launch$default(RelationCoroutineTools.LIZ(), null, null, new SocialContactDataServiceImpl$observeFtsChange$1(onChange, null), 3, null);
        }
    }

    @Override // X.InterfaceC378750EmM
    public final Object LIZ(C378760EmN param) {
        String message;
        Object objCreateFailure;
        Object objCreateFailure2;
        Object objCreateFailure3;
        Intrinsics.checkNotNullParameter(param, "param");
        StringBuilder sb = new StringBuilder("updateIMUser local,");
        sb.append(CollectionsKt___CollectionsKt.joinToString$default(param.LIZ, null, null, null, 0, null, AFLambdaS360S0000000_8.get$arr$(156), 31, null));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(", ");
        sb2.append(CollectionsKt___CollectionsKt.joinToString$default(param.LIZIZ, null, null, null, 0, null, AFLambdaS360S0000000_8.get$arr$(157), 31, null));
        sb.append(StringBuilderCache.release(sb2));
        List<InterfaceC375520Eh9> list = param.LIZ;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (true) {
            message = null;
            if (!it.hasNext()) {
                break;
            }
            InterfaceC375520Eh9 interfaceC375520Eh9 = (InterfaceC375520Eh9) it.next();
            if ((interfaceC375520Eh9 instanceof IMUser) && interfaceC375520Eh9 != null) {
                arrayList.add(interfaceC375520Eh9);
            }
        }
        if (arrayList.isEmpty()) {
            Unit unit = Unit.INSTANCE;
            Result.m1866constructorimpl(unit);
            return unit;
        }
        if (param.LIZIZ.isEmpty()) {
            Object objCreateFailure4 = ResultKt.createFailure(new RuntimeException("dataElements empty"));
            Result.m1866constructorimpl(objCreateFailure4);
            return objCreateFailure4;
        }
        if (SystemClock.elapsedRealtime() < UCUserRelationStatusLocalUpdateService.LIZIZ) {
            Object objCreateFailure5 = ResultKt.createFailure(new RuntimeException("disable for account data isolate"));
            Result.m1866constructorimpl(objCreateFailure5);
            return objCreateFailure5;
        }
        ArrayList arrayList2 = new ArrayList();
        for (IMUserDataElement iMUserDataElement : param.LIZIZ) {
            C377860Ekv c377860Ekv = new C377860Ekv("im_write");
            int i = C2369321HiB.LIZ[iMUserDataElement.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4 && i != 5) {
                            throw new NoWhenBranchMatchedException();
                        }
                    } else {
                        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                        Iterator it2 = arrayList.iterator();
                        while (it2.hasNext()) {
                            IMUser from = (IMUser) it2.next();
                            LocalizeImBizInfoEntity localizeImBizInfoEntity = new LocalizeImBizInfoEntity();
                            Intrinsics.checkNotNullParameter(from, "from");
                            BizInfoImUserConverter.LIZ(from, localizeImBizInfoEntity);
                            arrayList3.add(localizeImBizInfoEntity);
                        }
                        LocalizeImBizInfoEntity.Companion.getClass();
                        C378090ElI c378090ElI = (C378090ElI) C378170ElQ.LIZIZ(Reflection.getOrCreateKotlinClass(LocalizeImBizInfoEntity.class)).LIZ(c377860Ekv, arrayList3, LocalizeConflictStrategy.Replace).commit();
                        if (c378090ElI.LIZIZ()) {
                            objCreateFailure = Unit.INSTANCE;
                            Result.m1866constructorimpl(objCreateFailure);
                        } else {
                            Throwable runtimeException = c378090ElI.LIZIZ;
                            if (runtimeException == null) {
                                runtimeException = new RuntimeException("failed");
                            }
                            objCreateFailure = ResultKt.createFailure(runtimeException);
                            Result.m1866constructorimpl(objCreateFailure);
                        }
                        arrayList2.add(Result.m1865boximpl(objCreateFailure));
                    }
                } else {
                    ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                    Iterator it3 = arrayList.iterator();
                    while (it3.hasNext()) {
                        IMUser iMUser = (IMUser) it3.next();
                        LocalizeUserEntity localizeUserEntity = new LocalizeUserEntity();
                        C381590Eqw.LIZJ(iMUser, localizeUserEntity);
                        arrayList4.add(localizeUserEntity);
                    }
                    LocalizeUserEntity.Companion.getClass();
                    C378090ElI c378090ElI2 = (C378090ElI) C378230ElW.LIZIZ().LIZ(c377860Ekv, arrayList4, LocalizeConflictStrategy.Replace).commit();
                    if (c378090ElI2.LIZIZ()) {
                        objCreateFailure2 = Unit.INSTANCE;
                        Result.m1866constructorimpl(objCreateFailure2);
                    } else {
                        Throwable runtimeException2 = c378090ElI2.LIZIZ;
                        if (runtimeException2 == null) {
                            runtimeException2 = new RuntimeException("failed");
                        }
                        objCreateFailure2 = ResultKt.createFailure(runtimeException2);
                        Result.m1866constructorimpl(objCreateFailure2);
                    }
                    arrayList2.add(Result.m1865boximpl(objCreateFailure2));
                }
            } else {
                ArrayList arrayList5 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                Iterator it4 = arrayList.iterator();
                while (it4.hasNext()) {
                    IMUser iMUser2 = (IMUser) it4.next();
                    LocalizeFollowEntity localizeFollowEntity = new LocalizeFollowEntity();
                    C380540EpF.LIZ.LIZJ(iMUser2, localizeFollowEntity);
                    arrayList5.add(localizeFollowEntity);
                }
                LocalizeFollowEntity.Companion.getClass();
                C378090ElI c378090ElI3 = (C378090ElI) C378170ElQ.LIZIZ(Reflection.getOrCreateKotlinClass(LocalizeFollowEntity.class)).LIZ(c377860Ekv, arrayList5, LocalizeConflictStrategy.Replace).commit();
                if (c378090ElI3.LIZIZ()) {
                    objCreateFailure3 = Unit.INSTANCE;
                    Result.m1866constructorimpl(objCreateFailure3);
                } else {
                    Throwable runtimeException3 = c378090ElI3.LIZIZ;
                    if (runtimeException3 == null) {
                        runtimeException3 = new RuntimeException("failed");
                    }
                    objCreateFailure3 = ResultKt.createFailure(runtimeException3);
                    Result.m1866constructorimpl(objCreateFailure3);
                }
                Result.m1865boximpl(objCreateFailure3);
            }
        }
        Iterator it5 = arrayList2.iterator();
        while (it5.hasNext()) {
            Object objM1875unboximpl = ((Result) it5.next()).m1875unboximpl();
            if (Result.m1872isFailureimpl(objM1875unboximpl)) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(", failed, ");
                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objM1875unboximpl);
                if (thM1869exceptionOrNullimpl != null) {
                    message = thM1869exceptionOrNullimpl.getMessage();
                }
                sb3.append(message);
                sb.append(StringBuilderCache.release(sb3));
                String string = sb.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                RelationLog.i("imuser_social", string);
                return objM1875unboximpl;
            }
        }
        String string2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        RelationLog.i("imuser_social", string2);
        Unit unit2 = Unit.INSTANCE;
        Result.m1866constructorimpl(unit2);
        return unit2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:13:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x01a9 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x01c1  */
    /* JADX WARN: Type inference failed for: r0v36, types: [T, java.lang.Throwable] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:43:0x01a7 -> B:11:0x004c). Please report as a decompilation issue!!! */
    @Override // X.InterfaceC378750EmM
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJ(X.C378740EmL r27, kotlin.coroutines.Continuation<? super kotlin.Result<X.C378770EmO>> r28) {
        /*
            Method dump skipped, instructions count: 494
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.bizlogic.imcontact.SocialContactDataServiceImpl.LJ(X.0EmL, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:14:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x01d7  */
    /* JADX WARN: Type inference failed for: r12v1, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r12v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r12v3, types: [java.util.List] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJII(X.C378740EmL r21, int r22, kotlin.coroutines.Continuation<? super kotlin.Result<X.C378770EmO>> r23) {
        /*
            Method dump skipped, instructions count: 498
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.bizlogic.imcontact.SocialContactDataServiceImpl.LJII(X.0EmL, int, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
