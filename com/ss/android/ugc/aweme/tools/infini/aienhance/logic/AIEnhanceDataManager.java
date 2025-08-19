package com.ss.android.ugc.aweme.tools.infini.aienhance.logic;

import X.C1376340loL;
import X.C1376410loS;
import X.C1376430loU;
import X.C1376450loW;
import X.C1376500lob;
import X.C1376520lod;
import X.C1376530loe;
import X.C1376540lof;
import X.C1377720lqZ;
import X.C1G59;
import X.C1ITR;
import X.C2268221DjV;
import X.C420450GTw;
import X.C745600T6l;
import X.C755980TeL;
import X.C765390TtW;
import X.C768830Tz4;
import X.C969960bEt;
import X.InterfaceC768840Tz5;
import android.util.Size;
import androidx.lifecycle.LifecycleCoroutineScope;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.effectplatform.EffectPlatformExtension;
import com.ss.android.ugc.aweme.shortvideo.aigc.exception.AigcException;
import com.ss.android.ugc.aweme.shortvideo.aigc.manager.AigcEcgMonitor;
import com.ss.android.ugc.aweme.shortvideo.aigc.model.ret.AigcEnhanceAipModel;
import com.ss.android.ugc.aweme.shortvideo.aigc.model.ret.AigcEnhanceAlgorithmModel;
import com.ss.android.ugc.aweme.shortvideo.aigc.model.task.AigcTaskType;
import com.ss.android.ugc.aweme.tools.infini.aienhance.model.AIEnhanceApplyResourceModel;
import com.ss.android.ugc.aweme.tools.infini.aienhance.utils.AIEnhancePerfHelper;
import com.ss.android.ugc.aweme.tools.infini.aienhance.utils.AIEnhanceSwitch;
import com.ss.android.ugc.effectmanager.EffectManager;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.utils.FileUtils;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.AFLambdaS298S0000000_2;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.TimeoutCancellationException;

/* loaded from: classes24.dex */
public final class AIEnhanceDataManager {
    public static final /* synthetic */ int LJIIIZ = 0;
    public final LifecycleCoroutineScope LIZ;
    public final Lazy LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;
    public CompositeDisposable LJ;
    public final Map<String, String> LJFF;
    public final Map<String, List<Effect>> LJI;
    public final Lazy LJII;
    public final Lazy LJIIIIZZ;

    public final HashMap<String, ArrayList<InterfaceC768840Tz5<AigcEnhanceAlgorithmModel>>> LJI() {
        return (HashMap) this.LIZLLL.getValue();
    }

    public final HashMap<String, Job> LJII() {
        return (HashMap) this.LJII.getValue();
    }

    public final HashMap<String, ArrayList<InterfaceC768840Tz5<AIEnhanceApplyResourceModel>>> LJIIIIZZ() {
        return (HashMap) this.LJIIIIZZ.getValue();
    }

    public final AigcEnhanceAlgorithmModel LJFF(String filePath) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        return (AigcEnhanceAlgorithmModel) ((Map) this.LIZIZ.getValue()).get(filePath);
    }

    public AIEnhanceDataManager(LifecycleCoroutineScope lifecycleScope) {
        Intrinsics.checkNotNullParameter(lifecycleScope, "lifecycleScope");
        this.LIZ = lifecycleScope;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(519));
        this.LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS298S0000000_2.get$arr$(183));
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(615));
        this.LJFF = new LinkedHashMap();
        this.LJI = new LinkedHashMap();
        this.LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(488));
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(616));
    }

    public static Object LIZLLL(final C1376430loU c1376430loU, Continuation continuation) {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        EffectManager effectManager = EffectPlatformExtension.LIZLLL().getEffectManager();
        if (effectManager == null) {
            return new C1376450loW(new Throwable("[downloadEffect] effectManager is null"));
        }
        final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        effectManager.fetchEffectList(c1376430loU.LIZ, new IFetchEffectListListener() { // from class: X.0loR
            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListListener
            public final void onFail(ExceptionResult exceptionResult) {
                String msg;
                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[downloadEffect] onFail, totalCost: ");
                sb.append(jCurrentTimeMillis2);
                String msg2 = null;
                AIEnhancePerfHelper.LIZ(StringBuilderCache.release(sb), null);
                C765390TtW c765390TtW = C765390TtW.LIZIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("[downloadEffect] onFail: ");
                if (exceptionResult != null) {
                    msg = exceptionResult.getMsg();
                } else {
                    msg = null;
                }
                sb2.append(msg);
                C1G59.LJI(c765390TtW, StringBuilderCache.release(sb2));
                CancellableContinuation<AbstractC1376490loa> cancellableContinuation = cancellableContinuationImpl;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("[downloadEffect] errorMsg: ");
                if (exceptionResult != null) {
                    msg2 = exceptionResult.getMsg();
                }
                sb3.append(msg2);
                C1376450loW c1376450loW = new C1376450loW(new Throwable(StringBuilderCache.release(sb3)));
                Result.m1866constructorimpl(c1376450loW);
                cancellableContinuation.resumeWith(c1376450loW);
            }

            @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
            public final void onSuccess(List<Effect> list) {
                Integer numValueOf;
                List<Effect> list2 = list;
                C765390TtW c765390TtW = C765390TtW.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[downloadEffect] onSuccess: ");
                Integer numValueOf2 = null;
                if (list2 != null) {
                    numValueOf = Integer.valueOf(list2.size());
                } else {
                    numValueOf = null;
                }
                sb.append(numValueOf);
                C1G59.LJIILIIL(c765390TtW, StringBuilderCache.release(sb));
                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("[downloadEffect] onSuccess, totalCost: ");
                sb2.append(jCurrentTimeMillis2);
                AIEnhancePerfHelper.LIZ(StringBuilderCache.release(sb2), null);
                c1376430loU.LIZIZ.put("download_effects_cost", Long.valueOf(jCurrentTimeMillis2));
                InterfaceC768840Tz5<AIEnhanceApplyResourceModel> interfaceC768840Tz5 = c1376430loU.LIZJ;
                if (interfaceC768840Tz5 != null) {
                    interfaceC768840Tz5.onProgress(100);
                }
                if (list2 != null && !list2.isEmpty() && list2.size() == c1376430loU.LIZ.size()) {
                    InterfaceC768840Tz5<AIEnhanceApplyResourceModel> interfaceC768840Tz52 = c1376430loU.LIZJ;
                    if (interfaceC768840Tz52 != null) {
                        interfaceC768840Tz52.LIZIZ(list2);
                    }
                    CancellableContinuation<AbstractC1376490loa> cancellableContinuation = cancellableContinuationImpl;
                    C1376440loV c1376440loV = new C1376440loV(list2);
                    Result.m1866constructorimpl(c1376440loV);
                    cancellableContinuation.resumeWith(c1376440loV);
                    return;
                }
                CancellableContinuation<AbstractC1376490loa> cancellableContinuation2 = cancellableContinuationImpl;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("[downloadEffect] Failed, responseSize: ");
                if (list2 != null) {
                    numValueOf2 = Integer.valueOf(list2.size());
                }
                sb3.append(numValueOf2);
                sb3.append(", inputSize: ");
                sb3.append(c1376430loU.LIZ.size());
                C1376450loW c1376450loW = new C1376450loW(new Throwable(StringBuilderCache.release(sb3)));
                Result.m1866constructorimpl(c1376450loW);
                cancellableContinuation2.resumeWith(c1376450loW);
            }
        });
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    public final void LJ(C1376410loS c1376410loS, String str) {
        C765390TtW c765390TtW = C765390TtW.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[downloadEffectOnly] input: ");
        sb.append(c1376410loS);
        sb.append(", aipCache: ");
        sb.append(str);
        C1G59.LJIILIIL(c765390TtW, StringBuilderCache.release(sb));
        LJII().put(c1376410loS.LIZIZ, BuildersKt__Builders_commonKt.launch$default(this.LIZ, null, null, new AIEnhanceDataManager$downloadEffectOnly$job$1(c1376410loS, this, str, null), 3, null));
    }

    public final void LJIIJ(String str, AIEnhanceApplyResourceModel aIEnhanceApplyResourceModel) {
        ArrayList<InterfaceC768840Tz5<AIEnhanceApplyResourceModel>> arrayList = LJIIIIZZ().get(str);
        if (arrayList != null) {
            Iterator<InterfaceC768840Tz5<AIEnhanceApplyResourceModel>> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().onSuccess(aIEnhanceApplyResourceModel, str);
            }
        }
        LJIIIIZZ().remove(str);
    }

    public final void LJIIIZ(C1376410loS c1376410loS, Throwable th) {
        String str;
        String message;
        if (th instanceof TimeoutCancellationException) {
            str = "网络异常，请重试";
        } else if ((th instanceof AigcException) && ((AigcException) th).getErrorCode() == -10004) {
            str = "当前图片不可用，请更换图片";
        } else {
            str = "结果生成失败，请重新生成";
        }
        LJII().remove(c1376410loS.LIZIZ);
        String str2 = c1376410loS.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[handleException] ");
        if (th != null) {
            message = th.getMessage();
        } else {
            message = null;
        }
        sb.append(message);
        String strRelease = StringBuilderCache.release(sb);
        ArrayList<InterfaceC768840Tz5<AIEnhanceApplyResourceModel>> arrayList = LJIIIIZZ().get(str2);
        if (arrayList != null) {
            Iterator<InterfaceC768840Tz5<AIEnhanceApplyResourceModel>> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().LIZJ(str2, str, strRelease);
            }
        }
        LJIIIIZZ().remove(str2);
    }

    public static Object LIZJ(final C1376410loS c1376410loS, Continuation continuation) {
        final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        final long jCurrentTimeMillis = System.currentTimeMillis();
        String strLIZJ = AigcEcgMonitor.LIZJ("tool_performance_enhance_aip", false, null, 10);
        C1376340loL c1376340loL = new C1376340loL(null);
        AigcTaskType aigcTaskType = AigcTaskType.ENHANCE_AIP;
        Intrinsics.checkNotNullParameter(aigcTaskType, "aigcTaskType");
        c1376340loL.LIZ = aigcTaskType;
        ArrayList materials = CollectionsKt__CollectionsKt.arrayListOf(new C1377720lqZ(c1376410loS.LIZIZ));
        Intrinsics.checkNotNullParameter(materials, "materials");
        c1376340loL.LIZIZ = materials;
        c1376340loL.LIZLLL = new C1376520lod(new C1376530loe("ai_erase"), new C1376540lof(C755980TeL.LIZ(c1376410loS.LIZ), new Size(AIEnhanceSwitch.LIZ().getLimitAipMaxSide(), AIEnhanceSwitch.LIZ().getLimitAipMaxSide())), new C1376500lob(C755980TeL.LIZ(c1376410loS.LIZ)));
        c1376340loL.LIZJ = new C420450GTw(c1376410loS.LIZJ.getAipModel(), AIEnhanceSwitch.LIZ().getAipDownloadBinary());
        c1376340loL.LJ = new C745600T6l("tool_performance_enhance_aip", strLIZJ, c1376410loS.LIZLLL);
        C2268221DjV.LIZ().LJIIL().LIZJ(c1376340loL.LIZ(), new C1ITR<C969960bEt>() { // from class: X.0loQ
            @Override // X.C1ITR
            public final void onProgress(int i) {
                C765390TtW c765390TtW = C765390TtW.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("progress: ");
                sb.append(i);
                C1G59.LJIILIIL(c765390TtW, StringBuilderCache.release(sb));
                InterfaceC768840Tz5<AIEnhanceApplyResourceModel> interfaceC768840Tz5 = c1376410loS.LJ;
                if (interfaceC768840Tz5 != null) {
                    interfaceC768840Tz5.onProgress(i);
                }
            }

            @Override // X.C1ITR
            public final void LIZ(C969960bEt data) {
                Intrinsics.checkNotNullParameter(data, "data");
                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[downloadAipResource] onSuccess totalCost: ");
                sb.append(jCurrentTimeMillis2);
                AIEnhancePerfHelper.LIZ(StringBuilderCache.release(sb), null);
                InterfaceC970000bEx interfaceC970000bEx = data.LIZJ;
                if (interfaceC970000bEx != null) {
                    C1993807kj c1993807kj = ((C969990bEw) interfaceC970000bEx).LIZ;
                    C765390TtW c765390TtW = C765390TtW.LIZIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("[downloadAipResource] result: ");
                    sb2.append(c1993807kj);
                    C1G59.LJIILIIL(c765390TtW, StringBuilderCache.release(sb2));
                    C1375890lnc.LIZIZ(c1376410loS.LIZLLL);
                    CancellableContinuation<AbstractC1376480loZ> cancellableContinuation = cancellableContinuationImpl;
                    C1376470loY c1376470loY = new C1376470loY(c1993807kj);
                    Result.m1866constructorimpl(c1376470loY);
                    cancellableContinuation.resumeWith(c1376470loY);
                    return;
                }
                throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.aigc.model.ret.IAigcCoreRet.EnhanceApplyResourceRet");
            }

            @Override // X.C1ITR
            public final void onFail(int i, String errorMsg) {
                Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[downloadAipResource] onFail totalCost: ");
                sb.append(jCurrentTimeMillis2);
                AIEnhancePerfHelper.LIZ(StringBuilderCache.release(sb), null);
                C765390TtW c765390TtW = C765390TtW.LIZIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("errorCode: ");
                sb2.append(i);
                sb2.append(", errorMsg: ");
                sb2.append(errorMsg);
                C1G59.LJI(c765390TtW, StringBuilderCache.release(sb2));
                C1375890lnc.LIZIZ(c1376410loS.LIZLLL);
                CancellableContinuation<AbstractC1376480loZ> cancellableContinuation = cancellableContinuationImpl;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("errorCode: ");
                sb3.append(i);
                sb3.append(", errorMsg: ");
                sb3.append(errorMsg);
                C1376460loX c1376460loX = new C1376460loX(new AigcException(i, StringBuilderCache.release(sb3)));
                Result.m1866constructorimpl(c1376460loX);
                cancellableContinuation.resumeWith(c1376460loX);
            }
        });
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00dd  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0078 -> B:12:0x0033). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x00b5 -> B:11:0x002e). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJIIJJI(java.util.List<com.ss.android.ugc.aweme.shortvideo.infini.enhancehdr.InfiniAiEnhanceData> r12, kotlin.coroutines.Continuation<? super kotlin.Unit> r13) {
        /*
            r11 = this;
            boolean r0 = r13 instanceof com.ss.android.ugc.aweme.tools.infini.aienhance.logic.AIEnhanceDataManager$restoreCacheFromDraft$1
            if (r0 == 0) goto Ldd
            r4 = r13
            com.ss.android.ugc.aweme.tools.infini.aienhance.logic.AIEnhanceDataManager$restoreCacheFromDraft$1 r4 = (com.ss.android.ugc.aweme.tools.infini.aienhance.logic.AIEnhanceDataManager$restoreCacheFromDraft$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto Ldd
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r1 = r4.result
            java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r4.label
            r3 = 1
            if (r0 == 0) goto Lb8
            if (r0 != r3) goto Le7
            java.lang.Object r10 = r4.L$3
            java.lang.Object r7 = r4.L$2
            java.lang.Object r9 = r4.L$1
            java.util.Iterator r9 = (java.util.Iterator) r9
            java.lang.Object r8 = r4.L$0
            com.ss.android.ugc.aweme.tools.infini.aienhance.logic.AIEnhanceDataManager r8 = (com.ss.android.ugc.aweme.tools.infini.aienhance.logic.AIEnhanceDataManager) r8
            kotlin.ResultKt.throwOnFailure(r1)
        L2e:
            java.util.Map<java.lang.String, java.util.List<com.ss.android.ugc.effectmanager.effect.model.Effect>> r0 = r8.LJI
            r0.put(r10, r1)
        L33:
            X.0TtW r2 = X.C765390TtW.LIZIZ
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r0 = "[restoreCacheFromDraft] data.forEach: "
            r1.<init>(r0)
            r1.append(r7)
            java.lang.String r0 = r1.toString()
            X.C1G59.LJIILIIL(r2, r0)
        L46:
            boolean r0 = r9.hasNext()
            if (r0 == 0) goto Le4
            java.lang.Object r7 = r9.next()
            com.ss.android.ugc.aweme.shortvideo.infini.enhancehdr.InfiniAiEnhanceData r7 = (com.ss.android.ugc.aweme.shortvideo.infini.enhancehdr.InfiniAiEnhanceData) r7
            java.lang.String r10 = r7.getEnhanceOriginFilePath()
            if (r10 == 0) goto L46
            com.ss.android.ugc.aweme.shortvideo.aigc.model.ret.AigcEnhanceAlgorithmModel r1 = r7.getFeatureData()
            if (r1 == 0) goto L69
            kotlin.Lazy r0 = r8.LIZIZ
            java.lang.Object r0 = r0.getValue()
            java.util.Map r0 = (java.util.Map) r0
            r0.put(r10, r1)
        L69:
            java.lang.String r1 = r7.getAipFilePath()
            if (r1 == 0) goto L74
            java.util.Map<java.lang.String, java.lang.String> r0 = r8.LJFF
            r0.put(r10, r1)
        L74:
            java.util.List r1 = r7.getEffects()
            if (r1 == 0) goto L33
            java.util.ArrayList r6 = new java.util.ArrayList
            r0 = 10
            int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r1, r0)
            r6.<init>(r0)
            java.util.Iterator r1 = r1.iterator()
        L89:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L9d
            java.lang.Object r0 = r1.next()
            com.ss.android.ugc.aweme.shortvideo.infini.enhancehdr.AiEnhanceEffectInfo r0 = (com.ss.android.ugc.aweme.shortvideo.infini.enhancehdr.AiEnhanceEffectInfo) r0
            java.lang.String r0 = r0.getEffectId()
            r6.add(r0)
            goto L89
        L9d:
            kotlinx.coroutines.CoroutineDispatcher r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()
            com.ss.android.ugc.aweme.tools.infini.aienhance.logic.AIEnhanceDataManager$restoreCacheFromDraft$2$4$effects$1 r1 = new com.ss.android.ugc.aweme.tools.infini.aienhance.logic.AIEnhanceDataManager$restoreCacheFromDraft$2$4$effects$1
            r0 = 0
            r1.<init>(r6, r0)
            r4.L$0 = r8
            r4.L$1 = r9
            r4.L$2 = r7
            r4.L$3 = r10
            r4.label = r3
            java.lang.Object r1 = kotlinx.coroutines.BuildersKt.withContext(r2, r1, r4)
            if (r1 != r5) goto L2e
            return r5
        Lb8:
            kotlin.ResultKt.throwOnFailure(r1)
            X.0TtW r2 = X.C765390TtW.LIZIZ
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "[restoreCacheFromDraft] dataSize: "
            r1.append(r0)
            java.util.ArrayList r12 = (java.util.ArrayList) r12
            int r0 = r12.size()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C1G59.LJIILIIL(r2, r0)
            java.util.Iterator r9 = r12.iterator()
            r8 = r11
            goto L46
        Ldd:
            com.ss.android.ugc.aweme.tools.infini.aienhance.logic.AIEnhanceDataManager$restoreCacheFromDraft$1 r4 = new com.ss.android.ugc.aweme.tools.infini.aienhance.logic.AIEnhanceDataManager$restoreCacheFromDraft$1
            r4.<init>(r11, r13)
            goto L12
        Le4:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        Le7:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.aienhance.logic.AIEnhanceDataManager.LJIIJJI(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x013c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(X.C1376420loT r19, X.C768790Tz0 r20) {
        /*
            Method dump skipped, instructions count: 327
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.aienhance.logic.AIEnhanceDataManager.LIZ(X.0loT, X.0Tz0):void");
    }

    public final void LIZIZ(C1376410loS input, C768830Tz4 c768830Tz4) {
        Intrinsics.checkNotNullParameter(input, "input");
        String str = input.LIZIZ;
        if (str.length() == 0) {
            C765390TtW c765390TtW = C765390TtW.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[addResourceTask] filePath invalid: ");
            sb.append(str);
            C1G59.LJI(c765390TtW, StringBuilderCache.release(sb));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[addResourceTask] filePath invalid: ");
            sb2.append(str);
            c768830Tz4.LIZJ(str, "当前图片不可用，请更换图片", StringBuilderCache.release(sb2));
            return;
        }
        List<? extends Effect> list = (List) ((LinkedHashMap) this.LJI).get(str);
        String str2 = (String) ((LinkedHashMap) this.LJFF).get(str);
        boolean zNeedAip = input.LIZJ.needAip();
        if (list != null && (!zNeedAip || str2 != null)) {
            C765390TtW c765390TtW2 = C765390TtW.LIZIZ;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("[addResourceTask] HitCache! effectCache.Size: ");
            sb3.append(list.size());
            sb3.append(", needAip: ");
            sb3.append(zNeedAip);
            sb3.append(", aipCache: ");
            sb3.append(str2);
            C1G59.LJIILIIL(c765390TtW2, StringBuilderCache.release(sb3));
            c768830Tz4.LIZIZ(list);
            c768830Tz4.onSuccess(new AIEnhanceApplyResourceModel(input.LIZJ, list, str2), str);
            return;
        }
        ArrayList<InterfaceC768840Tz5<AIEnhanceApplyResourceModel>> arrayList = LJIIIIZZ().get(str);
        if (arrayList == null) {
            LJIIIIZZ().put(str, CollectionsKt__CollectionsKt.arrayListOf(c768830Tz4));
        } else {
            arrayList.add(c768830Tz4);
        }
        Job job = LJII().get(str);
        if (job != null && job.isActive()) {
            C765390TtW c765390TtW3 = C765390TtW.LIZIZ;
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("[addResourceTask] Job Running! filePath: ");
            sb4.append(str);
            C1G59.LJIILIIL(c765390TtW3, StringBuilderCache.release(sb4));
            return;
        }
        boolean aipUploadBinary = AIEnhanceSwitch.LIZ().getAipUploadBinary();
        if (aipUploadBinary && FileUtils.LJIIJ(input.LIZIZ) > AIEnhanceSwitch.LIZ().getForceUploadTosThreshold()) {
            aipUploadBinary = false;
        }
        AigcEnhanceAipModel aipModel = input.LIZJ.getAipModel();
        AigcEnhanceAipModel aigcEnhanceAipModelCopy = aipModel.copy(aipModel.bizName, aipModel.stepName, aipModel.reqJson, aipUploadBinary, AIEnhanceSwitch.LIZ().getAipDownloadBinary());
        AigcEnhanceAlgorithmModel aigcEnhanceAlgorithmModel = input.LIZJ;
        AigcEnhanceAlgorithmModel feature = aigcEnhanceAlgorithmModel.copy(aigcEnhanceAlgorithmModel.isFromCache, aigcEnhanceAlgorithmModel.featureInfo, aigcEnhanceAlgorithmModel.filePath, aigcEnhanceAlgorithmModel.effectIds, aigcEnhanceAipModelCopy);
        String creationId = input.LIZ;
        String filePath = input.LIZIZ;
        HashMap<String, Object> perfInfo = input.LIZLLL;
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        Intrinsics.checkNotNullParameter(feature, "feature");
        Intrinsics.checkNotNullParameter(perfInfo, "perfInfo");
        C1376410loS c1376410loS = new C1376410loS(creationId, filePath, feature, perfInfo, c768830Tz4);
        if (zNeedAip) {
            if (list != null) {
                c768830Tz4.LIZIZ(list);
                C765390TtW c765390TtW4 = C765390TtW.LIZIZ;
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("[downloadAipOnly] input: ");
                sb5.append(c1376410loS);
                sb5.append(", effectCache.Size: ");
                sb5.append(list.size());
                C1G59.LJIILIIL(c765390TtW4, StringBuilderCache.release(sb5));
                InterfaceC768840Tz5<AIEnhanceApplyResourceModel> interfaceC768840Tz5 = c1376410loS.LJ;
                if (interfaceC768840Tz5 != null) {
                    interfaceC768840Tz5.LIZIZ(list);
                }
                LJII().put(c1376410loS.LIZIZ, BuildersKt__Builders_commonKt.launch$default(this.LIZ, null, null, new AIEnhanceDataManager$downloadAipOnly$job$1(this, c1376410loS, list, null), 3, null));
                return;
            }
            if (str2 != null) {
                LJ(c1376410loS, str2);
                return;
            }
            C765390TtW c765390TtW5 = C765390TtW.LIZIZ;
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("[downloadEffectAndAip] input: ");
            sb6.append(c1376410loS);
            C1G59.LJIILIIL(c765390TtW5, StringBuilderCache.release(sb6));
            LJII().put(c1376410loS.LIZIZ, BuildersKt__Builders_commonKt.launch$default(this.LIZ, null, null, new AIEnhanceDataManager$downloadEffectAndAip$job$1(c1376410loS, this, null), 3, null));
            return;
        }
        LJ(c1376410loS, null);
    }
}
