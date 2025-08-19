package com.ss.android.ugc.aweme.account.utils;

import X.C0VIV;
import X.C778530UZc;
import X.C800360VLb;
import X.C800460VLl;
import Y.AComparatorS72S0000000_19;
import android.os.Bundle;
import androidx.lifecycle.LifecycleOwner;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.account.business.common.BaseLoginMethod;
import com.ss.android.ugc.aweme.account.business.common.LoginMethodManager;
import com.ss.android.ugc.aweme.account.business.common.LoginMethodName;
import com.ss.android.ugc.aweme.account.business.experiment.AccountIntegratedLoginOpt;
import com.ss.android.ugc.aweme.account.business.onekey.OneKeyLoginUtils;
import com.ss.android.ugc.aweme.account.business.trusted.TrustedEnv2;
import com.ss.android.ugc.aweme.account.business.trusted.TrustedEnvFragmentConfig;
import com.ss.android.ugc.aweme.account.business.trusted.experiments.TrustedEnvStrategyExperiment;
import com.ss.android.ugc.aweme.account.lego.FetchIntegratedLoginDataTask;
import com.ss.android.ugc.aweme.account.log.AccountLog;
import com.ss.android.ugc.aweme.account.model.CommonUserInfo;
import com.ss.android.ugc.aweme.account.utils.AccountIntegratedLoginUtils;
import com.ss.android.ugc.aweme.account.utils.AccountIntegratedMobUtils;
import com.ss.android.ugc.aweme.user.trusted.TrustUserResponseModel;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS492S0200000_19;
import kotlin.jvm.internal.ALambdaS544S0200000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes13.dex */
public final class AccountIntegratedLoginUtils {
    public static C778530UZc LIZIZ;
    public static boolean LIZLLL;
    public static final AccountIntegratedLoginUtils LIZ = new AccountIntegratedLoginUtils();
    public static final AtomicBoolean LIZJ = new AtomicBoolean(false);

    public static boolean LJFF() {
        C778530UZc c778530UZc;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AccountIntegratedLoginUtils.isOneKeyAuthTokenValid(),isPrefetchingOneKeyLoginParam.get() is ");
        AtomicBoolean atomicBoolean = LIZJ;
        sb.append(atomicBoolean.get());
        sb.append(',');
        AccountLog.LIZJ("AccountIntegratedLoginUtils", StringBuilderCache.release(sb));
        if (atomicBoolean.get() || (c778530UZc = LIZIZ) == null || !c778530UZc.LIZ()) {
            return false;
        }
        return true;
    }

    public static Object LIZJ(Continuation continuation) {
        final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        final long jCurrentTimeMillis = System.currentTimeMillis();
        C800460VLl.LJIIJJI().LJ(new C0VIV() { // from class: X.0VE6
            @Override // X.C0VIV
            public final void LIZ(Bundle bundle) {
                OneKeyLoginUtils.LJII(System.currentTimeMillis() - jCurrentTimeMillis, "integrated_login_token_prefetch", null, null, true);
                C0QZ2.LIZ(cancellableContinuationImpl, bundle);
            }

            @Override // X.C0VIV
            public final void LJ(C0V1C c0v1c) {
                String str;
                String str2;
                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                if (c0v1c != null) {
                    str = c0v1c.LIZJ;
                    str2 = c0v1c.LIZLLL;
                } else {
                    str = null;
                    str2 = null;
                }
                OneKeyLoginUtils.LJII(jCurrentTimeMillis2, "integrated_login_token_prefetch", str, str2, false);
                C0QZ2.LIZ(cancellableContinuationImpl, null);
            }
        });
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    public static void LJI(String from) {
        Boolean boolValueOf;
        Intrinsics.checkNotNullParameter(from, "from");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("from is ");
        sb.append(from);
        sb.append(",isPrefetchingOneKeyLoginParam.get() is ");
        AtomicBoolean atomicBoolean = LIZJ;
        sb.append(atomicBoolean.get());
        sb.append(" integratedLoginPhoneOneKeyParam?.isValid() is ");
        C778530UZc c778530UZc = LIZIZ;
        if (c778530UZc != null) {
            boolValueOf = Boolean.valueOf(c778530UZc.LIZIZ());
        } else {
            boolValueOf = null;
        }
        sb.append(boolValueOf);
        AccountLog.LIZJ("AccountIntegratedLoginUtils", StringBuilderCache.release(sb));
        if (!atomicBoolean.get()) {
            C778530UZc c778530UZc2 = LIZIZ;
            if (c778530UZc2 != null && c778530UZc2.LIZIZ()) {
                return;
            }
            atomicBoolean.set(true);
            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new AccountIntegratedLoginUtils$prefetchPhoneOneKeyLoginParam$1(null), 2, null);
        }
    }

    public static List LIZ(List list, List list2) {
        Object next;
        List<TrustUserResponseModel> listSortedWith = CollectionsKt___CollectionsKt.sortedWith(list, new AComparatorS72S0000000_19(24));
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSortedWith, 10));
        for (TrustUserResponseModel trustUserResponseModel : listSortedWith) {
            String strLIZLLL = trustUserResponseModel.LIZLLL();
            Intrinsics.checkNotNull(strLIZLLL);
            String strLJ = trustUserResponseModel.LJ();
            Intrinsics.checkNotNull(strLJ);
            String strLIZIZ = trustUserResponseModel.LIZIZ();
            Intrinsics.checkNotNull(strLIZIZ);
            String strLIZIZ2 = C800360VLb.LIZIZ(trustUserResponseModel.LIZLLL());
            Iterator it = list2.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(((BaseLoginMethod) next).getSecUid(), trustUserResponseModel.LIZLLL())) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            BaseLoginMethod baseLoginMethod = (BaseLoginMethod) next;
            if (baseLoginMethod == null) {
                baseLoginMethod = new BaseLoginMethod("", LoginMethodName.DEFAULT, new CommonUserInfo("", "", ""), new Date(System.currentTimeMillis() + 2592000000L));
            }
            arrayList.add(new TrustedEnvFragmentConfig(strLIZLLL, strLJ, strLIZIZ, strLIZIZ2, baseLoginMethod));
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00b3 A[Catch: Exception -> 0x0173, TryCatch #0 {Exception -> 0x0173, blocks: (B:3:0x000f, B:6:0x0032, B:9:0x0037, B:11:0x003f, B:13:0x0055, B:19:0x0063, B:20:0x0073, B:22:0x0079, B:25:0x0089, B:27:0x0091, B:28:0x0095, B:69:0x015a, B:71:0x0166, B:74:0x016b, B:29:0x00b3, B:30:0x00de, B:32:0x00e4, B:34:0x00f2, B:35:0x00f4, B:37:0x00f8, B:38:0x00fc, B:40:0x0100, B:43:0x0108, B:58:0x012e, B:60:0x0132, B:61:0x0136, B:63:0x013a, B:64:0x013e, B:46:0x0111, B:68:0x014e), top: B:81:0x000f }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object LIZLLL(androidx.lifecycle.LifecycleOwner r18, java.util.List r19, kotlin.coroutines.Continuation r20) {
        /*
            Method dump skipped, instructions count: 404
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.account.utils.AccountIntegratedLoginUtils.LIZLLL(androidx.lifecycle.LifecycleOwner, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x017c A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0183  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJII(com.ss.android.ugc.aweme.account.business.integration.bean.IntegratedUser r12, X.C778530UZc r13, kotlin.coroutines.Continuation<? super java.lang.Boolean> r14) {
        /*
            Method dump skipped, instructions count: 430
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.account.utils.AccountIntegratedLoginUtils.LJII(com.ss.android.ugc.aweme.account.business.integration.bean.IntegratedUser, X.0UZc, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static Object LJ(final LifecycleOwner lifecycleOwner, final boolean z, final List list, final Function0 function0, Continuation continuation) {
        final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        LIZLLL = z;
        LoginMethodManager.LJFF(Task.UI_THREAD_EXECUTOR).continueWith(new bolts.Continuation() { // from class: X.0VDx
            @Override // bolts.Continuation
            public final Object then(Task task) {
                C798320VDf c798320VDf;
                Object next;
                long jLongValue;
                C798320VDf c798320VDf2;
                C798320VDf c798320VDf3;
                C798320VDf c798320VDf4;
                C798300VDd c798300VDd = C798360VDj.LIZ;
                if (c798300VDd.LIZIZ && (c798320VDf4 = c798300VDd.LIZLLL) != null) {
                    c798320VDf4.LIZ = System.currentTimeMillis() - c798300VDd.LIZ;
                }
                List listLJ = LoginMethodManager.LJ(true);
                List<String> list2 = list;
                ArrayList arrayList = new ArrayList();
                for (Object obj : listLJ) {
                    BaseLoginMethod baseLoginMethod = (BaseLoginMethod) obj;
                    Lazy lazy = TrustedEnvStrategyExperiment.LIZ;
                    if (!TrustedEnvStrategyExperiment.LIZIZ(baseLoginMethod.getSecUid()) && !list2.contains(baseLoginMethod.getSecUid())) {
                        arrayList.add(obj);
                    }
                }
                AccountIntegratedMobUtils.LJIILJJIL(new C0VCP("IntegratedLoginMethod", "fetch", z, list.size(), Integer.valueOf(arrayList.size()), 0, false, 224));
                LifecycleOwner lifecycleOwner2 = lifecycleOwner;
                List<String> list3 = list;
                ALambdaS492S0200000_19 aLambdaS492S0200000_19 = new ALambdaS492S0200000_19(cancellableContinuationImpl, (CancellableContinuation<? super List<TrustedEnvFragmentConfig>>) arrayList, (List<? extends BaseLoginMethod>) 72);
                HandlerC789710Ure<C0VE2> handlerC789710Ure = new HandlerC789710Ure<>(lifecycleOwner2, new ALambdaS544S0200000_19(list3, (List<String>) aLambdaS492S0200000_19, (Function1<? super List<TrustUserResponseModel>, Unit>) 49), new ALambdaS492S0200000_19((Function1) aLambdaS492S0200000_19, (Function1<? super List<TrustUserResponseModel>, Unit>) list3, (List<String>) 71));
                QmiHandler.setName2(handlerC789710Ure, "AccountIntegratedLoginUtils_getTimeoutHandler");
                HandlerC789710Ure<C0VE2> handler = handlerC789710Ure;
                if (AccountIntegratedLoginOpt.LIZ()) {
                    FetchIntegratedLoginDataTask.a.getClass();
                    Intrinsics.checkNotNullParameter(handler, "handler");
                    FetchIntegratedLoginDataTask.e = handler;
                    FetchIntegratedLoginDataTask.g.countDown();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("set handler countdown=");
                    sb.append(FetchIntegratedLoginDataTask.g.getCount());
                    AccountLog.LIZJ("IntegratedFetchTask", StringBuilderCache.release(sb));
                }
                if (arrayList.isEmpty()) {
                    AccountLog.LIZJ("AccountIntegratedLoginUtils", "lastLoginMethods is empty");
                    C798300VDd c798300VDd2 = C798360VDj.LIZ;
                    if (c798300VDd2.LIZIZ && (c798320VDf3 = c798300VDd2.LIZLLL) != null) {
                        c798320VDf3.LIZLLL = 0;
                    }
                    C0QZ2.LIZ(cancellableContinuationImpl, CollectionsKt__CollectionsKt.emptyList());
                    AccountIntegratedMobUtils.LJIILJJIL(new C0VCP("IntegratedLoginMethod", "end", z, list.size(), (Integer) 0, 0, false, 224));
                } else {
                    C798510VDy c798510VDy = C798510VDy.LIZ;
                    if (c798510VDy.LJI()) {
                        AccountLog.LIZJ("AccountIntegratedLoginUtils", "have trust users cache");
                        C798300VDd c798300VDd3 = C798360VDj.LIZ;
                        if (c798300VDd3.LIZIZ && (c798320VDf2 = c798300VDd3.LIZLLL) != null) {
                            c798320VDf2.LIZLLL = 1;
                        }
                        CancellableContinuation<List<TrustedEnvFragmentConfig>> cancellableContinuation = cancellableContinuationImpl;
                        List<String> list4 = list;
                        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            arrayList2.add(((BaseLoginMethod) it.next()).getSecUid());
                        }
                        List<TrustUserResponseModel> listLJFF = c798510VDy.LJFF(arrayList2);
                        ArrayList arrayList3 = new ArrayList();
                        for (Object obj2 : listLJFF) {
                            TrustUserResponseModel trustUserResponseModel = (TrustUserResponseModel) obj2;
                            Lazy lazy2 = TrustedEnvStrategyExperiment.LIZ;
                            String strLIZLLL = trustUserResponseModel.LIZLLL();
                            if (strLIZLLL == null) {
                                strLIZLLL = "";
                            }
                            if (!TrustedEnvStrategyExperiment.LIZIZ(strLIZLLL) && !CollectionsKt___CollectionsKt.contains(list4, trustUserResponseModel.LIZLLL())) {
                                arrayList3.add(obj2);
                            }
                        }
                        Iterator it2 = arrayList3.iterator();
                        while (it2.hasNext()) {
                            TrustUserResponseModel trustUserResponseModel2 = (TrustUserResponseModel) it2.next();
                            Iterator it3 = arrayList.iterator();
                            while (true) {
                                if (it3.hasNext()) {
                                    next = it3.next();
                                    if (Intrinsics.areEqual(trustUserResponseModel2.LIZLLL(), ((BaseLoginMethod) next).getSecUid())) {
                                        break;
                                    }
                                } else {
                                    next = null;
                                    break;
                                }
                            }
                            BaseLoginMethod baseLoginMethod2 = (BaseLoginMethod) next;
                            if (baseLoginMethod2 != null) {
                                long loginTime = baseLoginMethod2.getLoginTime();
                                Long lLIZJ = trustUserResponseModel2.LIZJ();
                                if (lLIZJ != null) {
                                    jLongValue = lLIZJ.longValue();
                                } else {
                                    jLongValue = 0;
                                }
                                trustUserResponseModel2.LJI(Long.valueOf(Math.max(loginTime, jLongValue)));
                            }
                        }
                        AccountIntegratedMobUtils.LJIILJJIL(new C0VCP("IntegratedLoginMethod", "end", AccountIntegratedLoginUtils.LIZLLL, list4.size(), Integer.valueOf(arrayList.size()), arrayList3.size(), true, 128));
                        AccountIntegratedMobUtils.LJI(arrayList3.size(), true, false, true);
                        AccountLog.LIZJ("AccountIntegratedLoginUtils", "trustedUsers is " + arrayList3);
                        C0QZ2.LIZ(cancellableContinuation, AccountIntegratedLoginUtils.LIZ(arrayList3, arrayList));
                    } else {
                        AccountLog.LIZJ("AccountIntegratedLoginUtils", "do not have cache,fetch data");
                        C798300VDd c798300VDd4 = C798360VDj.LIZ;
                        if (c798300VDd4.LIZIZ && (c798320VDf = c798300VDd4.LIZLLL) != null) {
                            c798320VDf.LIZLLL = 0;
                        }
                        function0.invoke();
                        TrustedEnv2.LIZIZ(lifecycleOwner, arrayList, handler);
                    }
                }
                return Unit.INSTANCE;
            }
        }, Task.UI_THREAD_EXECUTOR);
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0054  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object LIZIZ(androidx.lifecycle.LifecycleOwner r7, boolean r8, kotlin.jvm.functions.Function1 r9, kotlin.jvm.functions.Function0 r10, kotlin.coroutines.Continuation r11) {
        /*
            kotlinx.coroutines.CancellableContinuationImpl r4 = new kotlinx.coroutines.CancellableContinuationImpl
            kotlin.coroutines.Continuation r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.intercepted(r11)
            r6 = 1
            r4.<init>(r0, r6)
            r4.initCancellability()
            X.0VDd r1 = X.C798360VDj.LIZ
            boolean r0 = r1.LIZIZ
            if (r0 == 0) goto L20
            X.0VCf r5 = r1.LJ
            if (r5 == 0) goto L20
            long r2 = java.lang.System.currentTimeMillis()
            long r0 = r1.LIZ
            long r2 = r2 - r0
            r5.LIZ = r2
        L20:
            r3 = 0
            if (r8 == 0) goto L54
            java.lang.Object r1 = com.ss.android.ugc.aweme.account.preload.AccountPreloadManager.LIZIZ()
            boolean r0 = r1 instanceof X.C0VE7
            if (r0 == 0) goto L54
            X.0VE7 r1 = (X.C0VE7) r1
            X.0VED r0 = r1.LIZ
            if (r0 == 0) goto L54
            java.lang.Object r1 = com.ss.android.ugc.aweme.account.preload.AccountPreloadManager.LIZIZ()
            java.lang.String r0 = "null cannot be cast to non-null type com.ss.android.ugc.aweme.account.shared.AccountShareInfoWrapper"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
            java.util.List r0 = kotlin.collections.CollectionsKt.listOf(r1)
            if (r9 == 0) goto L43
            r9.invoke(r0)
        L43:
            X.C0QZ2.LIZ(r4, r0)
        L46:
            java.lang.Object r1 = r4.getResult()
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r1 != r0) goto L53
            kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(r11)
        L53:
            return r1
        L54:
            r10.invoke()
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.account.preload.AccountPreloadManager.LIZ
            int[] r2 = new int[r6]
            r0 = 2
            r2[r3] = r0
            kotlin.jvm.internal.ALambdaS492S0200000_19 r1 = new kotlin.jvm.internal.ALambdaS492S0200000_19
            r0 = 70
            r1.<init>(r9, r4, r0)
            com.ss.android.ugc.aweme.account.preload.AccountPreloadManager.LIZ(r7, r2, r1)
            goto L46
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.account.utils.AccountIntegratedLoginUtils.LIZIZ(androidx.lifecycle.LifecycleOwner, boolean, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
