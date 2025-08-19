package com.bytedance.xbridge.cn.gen;

import X.AbstractC20829416Wb;
import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.poi.common.optimization.PageEnum;
import com.ss.android.ugc.aweme.poi.common.optimization.WholeProcessOptimizationWrapper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public class xbridge2_Creator_localServiceOptimizationStrategy {
    public static IDLXBridgeMethod create() {
        return new AbstractC20829416Wb() { // from class: X.16WZ
            public final boolean LIZJ(String str, List<String> list, CompletionBlock<InterfaceC1509200pGd> completionBlock) {
                String str2;
                Object objCreateFailure;
                C14VF.LIZ.getClass();
                String[] strArrLIZ = C14VF.LIZ();
                if (strArrLIZ != null && strArrLIZ.length != 0) {
                    if (list != null) {
                        for (String str3 : list) {
                            try {
                                str2 = str;
                                String queryParameter = Uri.parse(str3).getQueryParameter("channel");
                                if (queryParameter != null) {
                                    if (!ArraysKt___ArraysKt.contains(strArrLIZ, queryParameter)) {
                                        int value = WholeProcessOptimizationWrapper.Code.FAILURE.getValue();
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append(str2);
                                        sb.append("模板列表中存在不合法Channel，流程中断：");
                                        sb.append(queryParameter);
                                        CompletionBlock.DefaultImpls.onFailure$default(completionBlock, value, null, new C5813028i(StringBuilderCache.release(sb)), 2, null);
                                        return false;
                                    }
                                    objCreateFailure = Unit.INSTANCE;
                                } else {
                                    objCreateFailure = null;
                                }
                                Result.m1866constructorimpl(objCreateFailure);
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.br.xb.xlo", "matcon18", "java/lang/Throwable", ProfileManager.VERSION);
                                objCreateFailure = ResultKt.createFailure(th);
                                Result.m1866constructorimpl(objCreateFailure);
                            }
                            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                            if (thM1869exceptionOrNullimpl != null) {
                                int value2 = WholeProcessOptimizationWrapper.Code.FAILURE.getValue();
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append(str2);
                                sb2.append("schema解析异常：");
                                sb2.append(str3);
                                sb2.append(", cause: ");
                                sb2.append(thM1869exceptionOrNullimpl.getMessage());
                                CompletionBlock.DefaultImpls.onFailure$default(completionBlock, value2, null, new C5813028i(StringBuilderCache.release(sb2)), 2, null);
                                return false;
                            }
                        }
                    }
                    return true;
                }
                CompletionBlock.DefaultImpls.onFailure$default(completionBlock, WholeProcessOptimizationWrapper.Code.FAILURE.getValue(), null, new C5813028i("whole_process_opt_channel为空，禁止主动执行优化。"), 2, null);
                return false;
            }

            /* JADX WARN: Type inference failed for: r1v11, types: [X.16Wa, com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod] */
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel xBaseParamModel, final CompletionBlock callback, XBridgePlatformType type) {
                boolean z;
                List<String> preDownload;
                ArrayList arrayList;
                Object objValueOf;
                boolean zBooleanValue;
                boolean zBooleanValue2;
                boolean zBooleanValue3;
                long jLongValue;
                InterfaceC20829516Wc params = (InterfaceC20829516Wc) xBaseParamModel;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                if (C1491220ond.LIZ()) {
                    ?? r1 = new AbstractC20829416Wb() { // from class: X.16Wa
                        public final boolean LIZLLL(String str, List<String> list, CompletionBlock<InterfaceC1509200pGd> completionBlock) {
                            String str2;
                            Object objCreateFailure;
                            List<String> listLJII = HostServiceUtilsKt.LJJIZ().LJII();
                            if (listLJII != null && !listLJII.isEmpty()) {
                                if (list != null) {
                                    for (String str3 : list) {
                                        try {
                                            str2 = str;
                                            String queryParameter = Uri.parse(str3).getQueryParameter("channel");
                                            if (queryParameter != null) {
                                                if (!listLJII.contains(queryParameter)) {
                                                    StringBuilder sb = StringBuilderCache.get();
                                                    sb.append(str2);
                                                    sb.append("模板列表中存在不合法Channel，流程中断：");
                                                    sb.append(queryParameter);
                                                    CompletionBlock.DefaultImpls.onFailure$default(completionBlock, 0, null, new C5812028h(StringBuilderCache.release(sb)), 2, null);
                                                    return false;
                                                }
                                                objCreateFailure = Unit.INSTANCE;
                                            } else {
                                                objCreateFailure = null;
                                            }
                                            Result.m1866constructorimpl(objCreateFailure);
                                        } catch (Throwable th) {
                                            CatcherTrace.reportThrowable(th, "c.b.lo.br.com.met.xlo", "matcon18", "java/lang/Throwable", ProfileManager.VERSION);
                                            objCreateFailure = ResultKt.createFailure(th);
                                            Result.m1866constructorimpl(objCreateFailure);
                                        }
                                        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                                        if (thM1869exceptionOrNullimpl != null) {
                                            StringBuilder sb2 = StringBuilderCache.get();
                                            sb2.append(str2);
                                            sb2.append("schema解析异常：");
                                            sb2.append(str3);
                                            sb2.append(", cause: ");
                                            sb2.append(thM1869exceptionOrNullimpl.getMessage());
                                            CompletionBlock.DefaultImpls.onFailure$default(completionBlock, 0, null, new C5812028h(StringBuilderCache.release(sb2)), 2, null);
                                            return false;
                                        }
                                    }
                                }
                                return true;
                            }
                            CompletionBlock.DefaultImpls.onFailure$default(completionBlock, 0, null, new C5812028h("whole_process_opt_channel为空，禁止主动执行优化。"), 2, null);
                            return false;
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        /* JADX WARN: Type inference failed for: r0v22, types: [X.16Wg] */
                        @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
                        /* renamed from: LIZJ, reason: merged with bridge method [inline-methods] */
                        public final void handle(InterfaceC20829516Wc params2, final CompletionBlock<InterfaceC1509200pGd> callback2, XBridgePlatformType type2) {
                            boolean z2;
                            List<String> preDownload2;
                            boolean zBooleanValue4;
                            boolean zBooleanValue5;
                            boolean zBooleanValue6;
                            long jLongValue2;
                            Intrinsics.checkNotNullParameter(params2, "params");
                            Intrinsics.checkNotNullParameter(callback2, "callback");
                            Intrinsics.checkNotNullParameter(type2, "type");
                            InterfaceC20829716We jato = params2.getJato();
                            if (jato != null) {
                                InterfaceC1905610za0 interfaceC1905610za0LJJIZ = HostServiceUtilsKt.LJJIZ();
                                Boolean enableJato = jato.getEnableJato();
                                if (enableJato != null) {
                                    zBooleanValue4 = enableJato.booleanValue();
                                } else {
                                    zBooleanValue4 = false;
                                }
                                Boolean enableBlockGC = jato.getEnableBlockGC();
                                if (enableBlockGC != null) {
                                    zBooleanValue5 = enableBlockGC.booleanValue();
                                } else {
                                    zBooleanValue5 = false;
                                }
                                Boolean enableCloseClassVerify = jato.getEnableCloseClassVerify();
                                if (enableCloseClassVerify != null) {
                                    zBooleanValue6 = enableCloseClassVerify.booleanValue();
                                } else {
                                    zBooleanValue6 = false;
                                }
                                Number duration = jato.getDuration();
                                if (duration != null) {
                                    jLongValue2 = duration.longValue();
                                } else {
                                    jLongValue2 = 200;
                                }
                                interfaceC1905610za0LJJIZ.LIZ(jLongValue2, zBooleanValue5, zBooleanValue6, zBooleanValue4);
                            }
                            if (params2.getPreload() != null && (!r0.isEmpty())) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            ArrayList arrayList2 = null;
                            if (z2 || ((preDownload2 = params2.getPreDownload()) != null && (!preDownload2.isEmpty()))) {
                                StringBuilder sb = new StringBuilder();
                                if (LIZLLL("preload", params2.getPreload(), callback2)) {
                                    List<String> preload = params2.getPreload();
                                    if (preload != null && (!preload.isEmpty())) {
                                        HostServiceUtilsKt.LJJIZ().LJI(preload);
                                    }
                                    sb.append("preload");
                                }
                                if (LIZLLL("predownload", params2.getPreDownload(), callback2)) {
                                    List<String> preDownload3 = params2.getPreDownload();
                                    if (preDownload3 != null) {
                                        HostServiceUtilsKt.LJJIZ().LJ(preDownload3);
                                    }
                                    if (sb.length() > 0) {
                                        sb.append("、");
                                        sb.append("predownload");
                                    } else {
                                        sb.append("predownload");
                                    }
                                }
                                if (C028N.LIZ(sb.toString())) {
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append((Object) sb);
                                    sb2.append("执行完成");
                                    CompletionBlock.DefaultImpls.onSuccess$default(callback2, new C5812028h(StringBuilderCache.release(sb2)), null, 2, null);
                                    return;
                                }
                                return;
                            }
                            InterfaceC1905610za0 interfaceC1905610za0LJJIZ2 = HostServiceUtilsKt.LJJIZ();
                            String bizCode = params2.getBizCode();
                            List<InterfaceC20829816Wf> preCacheList = params2.getPreCacheList();
                            if (preCacheList != null) {
                                arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(preCacheList, 10));
                                for (InterfaceC20829816Wf interfaceC20829816Wf : preCacheList) {
                                    arrayList2.add(new C781510UeQ(interfaceC20829816Wf.getPage(), interfaceC20829816Wf.getName(), interfaceC20829816Wf.getStrategy()));
                                }
                            }
                            interfaceC1905610za0LJJIZ2.LJIIIIZZ(bizCode, arrayList2, new C16WY() { // from class: X.16Wg
                                @Override // X.C16WY
                                public final void onSuccess(String msg) {
                                    Intrinsics.checkNotNullParameter(msg, "msg");
                                    CompletionBlock.DefaultImpls.onSuccess$default(callback2, new C5812028h(msg), null, 2, null);
                                }

                                @Override // X.C16WY
                                public final void onFailure(int i, String msg) {
                                    Intrinsics.checkNotNullParameter(msg, "msg");
                                    CompletionBlock.DefaultImpls.onFailure$default(callback2, i, null, new C5812028h(msg), 2, null);
                                }
                            });
                        }
                    };
                    r1.setProviderFactory(getContextProviderFactory());
                    r1.handle(params, callback, type);
                    return;
                }
                InterfaceC20829716We jato = params.getJato();
                if (jato != null) {
                    TransmitHandler transmitHandler = C1917100zsX.LIZ;
                    Boolean enableJato = jato.getEnableJato();
                    if (enableJato != null) {
                        zBooleanValue = enableJato.booleanValue();
                    } else {
                        zBooleanValue = false;
                    }
                    Boolean enableBlockGC = jato.getEnableBlockGC();
                    if (enableBlockGC != null) {
                        zBooleanValue2 = enableBlockGC.booleanValue();
                    } else {
                        zBooleanValue2 = false;
                    }
                    Boolean enableCloseClassVerify = jato.getEnableCloseClassVerify();
                    if (enableCloseClassVerify != null) {
                        zBooleanValue3 = enableCloseClassVerify.booleanValue();
                    } else {
                        zBooleanValue3 = false;
                    }
                    Number duration = jato.getDuration();
                    if (duration != null) {
                        jLongValue = duration.longValue();
                    } else {
                        jLongValue = 200;
                    }
                    C1917100zsX.LIZ(jLongValue, zBooleanValue2, zBooleanValue3, zBooleanValue);
                }
                if (params.getPreload() != null && (!r0.isEmpty())) {
                    z = true;
                } else {
                    z = false;
                }
                if (z || ((preDownload = params.getPreDownload()) != null && (!preDownload.isEmpty()))) {
                    StringBuilder sb = new StringBuilder();
                    if (LIZJ("preload", params.getPreload(), callback)) {
                        List<String> preload = params.getPreload();
                        if (preload != null && (!preload.isEmpty())) {
                            C1917100zsX.LIZJ("jsb", preload);
                        }
                        sb.append("preload");
                    }
                    if (LIZJ("predownload", params.getPreDownload(), callback)) {
                        List<String> preDownload2 = params.getPreDownload();
                        if (preDownload2 != null) {
                            C1917100zsX.LIZIZ("jsb", preDownload2);
                        }
                        if (sb.length() > 0) {
                            sb.append("、");
                            sb.append("predownload");
                        } else {
                            sb.append("predownload");
                        }
                    }
                    if (!C041T.LIZ(sb.toString())) {
                        return;
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append((Object) sb);
                    sb2.append("执行完成");
                    CompletionBlock.DefaultImpls.onSuccess$default(callback, new C5813028i(StringBuilderCache.release(sb2)), null, 2, null);
                    return;
                }
                String bizCode = params.getBizCode();
                HashSet hashSet = new HashSet();
                HashSet hashSet2 = new HashSet();
                C16PH c16ph = new C16PH() { // from class: X.16Wd
                    @Override // X.C16PH
                    public final void LIZ(WholeProcessOptimizationWrapper.Code code, String msg) {
                        Intrinsics.checkNotNullParameter(code, "code");
                        Intrinsics.checkNotNullParameter(msg, "msg");
                        int value = code.getValue();
                        if (value == WholeProcessOptimizationWrapper.Code.SUCCESS.getValue()) {
                            CompletionBlock.DefaultImpls.onSuccess$default(callback, new C5813028i(msg), null, 2, null);
                        } else {
                            if (value != WholeProcessOptimizationWrapper.Code.FAILURE.getValue()) {
                                return;
                            }
                            CompletionBlock.DefaultImpls.onFailure$default(callback, code.getValue(), null, new C5813028i(msg), 2, null);
                        }
                    }
                };
                List<InterfaceC20829816Wf> preCacheList = params.getPreCacheList();
                if (preCacheList != null) {
                    ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(preCacheList, 10));
                    for (InterfaceC20829816Wf interfaceC20829816Wf : preCacheList) {
                        WholeProcessOptimizationWrapper wholeProcessOptimizationWrapper = WholeProcessOptimizationWrapper.LIZ;
                        PageEnum pageEnumLIZLLL = WholeProcessOptimizationWrapper.LIZLLL(interfaceC20829816Wf.getPage(), c16ph);
                        if (pageEnumLIZLLL != null) {
                            List<String> strategy = interfaceC20829816Wf.getStrategy();
                            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(strategy, 10));
                            for (Object obj : strategy) {
                                if (Intrinsics.areEqual(obj, "predownload")) {
                                    WholeProcessOptimizationWrapper wholeProcessOptimizationWrapper2 = WholeProcessOptimizationWrapper.LIZ;
                                    objValueOf = Boolean.valueOf(hashSet.addAll(WholeProcessOptimizationWrapper.LIZIZ(bizCode, pageEnumLIZLLL, interfaceC20829816Wf.getName(), c16ph)));
                                } else if (Intrinsics.areEqual(obj, "preload")) {
                                    WholeProcessOptimizationWrapper wholeProcessOptimizationWrapper3 = WholeProcessOptimizationWrapper.LIZ;
                                    objValueOf = Boolean.valueOf(hashSet2.addAll(WholeProcessOptimizationWrapper.LIZIZ(bizCode, pageEnumLIZLLL, interfaceC20829816Wf.getName(), c16ph)));
                                } else {
                                    objValueOf = Unit.INSTANCE;
                                }
                                arrayList.add(objValueOf);
                            }
                        } else {
                            arrayList = null;
                        }
                        arrayList2.add(arrayList);
                    }
                }
                if (!hashSet2.isEmpty()) {
                    TransmitHandler transmitHandler2 = C1917100zsX.LIZ;
                    C1917100zsX.LIZJ("jsb", CollectionsKt___CollectionsKt.toList(hashSet2));
                    c16ph.LIZ(WholeProcessOptimizationWrapper.Code.SUCCESS, "preload执行成功");
                }
                if (!(!hashSet.isEmpty())) {
                    return;
                }
                TransmitHandler transmitHandler3 = C1917100zsX.LIZ;
                C1917100zsX.LIZIZ("jsb", CollectionsKt___CollectionsKt.toList(hashSet));
                c16ph.LIZ(WholeProcessOptimizationWrapper.Code.SUCCESS, "preDownload执行成功");
            }
        };
    }
}
