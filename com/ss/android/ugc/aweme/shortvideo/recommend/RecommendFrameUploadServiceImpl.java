package com.ss.android.ugc.aweme.shortvideo.recommend;

import X.C097A;
import X.C0JX1;
import X.C0LS5;
import X.C0SHE;
import X.C0TRM;
import X.C1122390fCk;
import X.C1382860lyr;
import X.C2268221DjV;
import X.C420420GTt;
import X.C428700Gkj;
import X.C709520Rlb;
import X.C715470RvC;
import X.C731250SfY;
import X.InterfaceC497690JWy;
import X.InterfaceC765020Tsv;
import bytedance.io.BdFileSystem;
import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.vcloud.vctrace.BuildConfig;
import com.google.common.util.concurrent.ListenableFuture;
import com.ss.android.ugc.aweme.album.importpipeline.Tarot;
import com.ss.android.ugc.aweme.album.importpipeline.TarotV2;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.port.in.recommend.RecommendCoverBean;
import com.ss.android.ugc.aweme.port.in.recommend.State;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.shortvideo.UploadAuthKeyConfig;
import com.ss.android.ugc.aweme.shortvideo.UploadSettingConfig;
import com.ss.android.ugc.aweme.shortvideo.edit.cover.AICoverManager;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishCheck;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.utils.CreativeLoginDSLKt;
import com.ss.android.ugc.tools.utils.FileUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;
import kotlin.jvm.internal.ALambdaS55S0100100_29;
import kotlin.jvm.internal.ALambdaS868S0100000_37;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.Job;
import retrofit2.http.FieldMap;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.POST;

/* loaded from: classes32.dex */
public final class RecommendFrameUploadServiceImpl implements C0JX1 {
    public static final Lazy<RecommendFrameUploadServiceImpl> LJIILJJIL = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(668));
    public Job LIZ;
    public Tarot LIZIZ;
    public TarotV2 LIZJ;
    public int LIZLLL;
    public long LJ;
    public long LJFF;
    public long LJI;
    public String LJII;
    public C0SHE LJIIIIZZ;
    public final List<C097A> LJIIIZ = new ArrayList();
    public final C1382860lyr LJIIJ = new C1382860lyr();
    public C731250SfY LJIIJJI;
    public final Lazy LJIIL;
    public final Lazy LJIILIIL;

    /* loaded from: classes24.dex */
    public interface UploadService {
        @FormUrlEncoded
        @POST("/aweme/v1/upload/authkey/")
        ListenableFuture<UploadAuthKeyConfig> getUploadAuthKeyConfig(@FieldMap LinkedHashMap<String, String> linkedHashMap);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.recommend.RecommendFrameUploadServiceImpl", f = "RecommendFrameUploadServiceImpl.kt", i = {}, l = {247}, m = "updateKey", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.shortvideo.recommend.RecommendFrameUploadServiceImpl$updateKey$1, reason: invalid class name and case insensitive filesystem */
    public static final class C2433801 extends ContinuationImpl {
        public int label;
        public /* synthetic */ Object result;

        public C2433801(Continuation<? super C2433801> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RecommendFrameUploadServiceImpl.this.updateKey(this);
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.recommend.RecommendFrameUploadServiceImpl", f = "RecommendFrameUploadServiceImpl.kt", i = {}, l = {254}, m = "uploadZipFileTos", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.shortvideo.recommend.RecommendFrameUploadServiceImpl$uploadZipFileTos$1, reason: invalid class name and case insensitive filesystem */
    public static final class C2433811 extends ContinuationImpl {
        public int label;
        public /* synthetic */ Object result;

        public C2433811(Continuation<? super C2433811> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RecommendFrameUploadServiceImpl.this.uploadZipFileTos(null, null, this);
        }
    }

    @Override // X.C0JX1
    public final void clearUploadFrameResult() {
        this.LJIIJJI = null;
    }

    @Override // X.C0JX1
    public final UploadSettingConfig getUploadSettingConfig() {
        return this.LJIIJ.LIZJ;
    }

    @Override // X.C0JX1
    public final void unRegisterRecommendFrameUploadListener() {
        ((ArrayList) this.LJIIIZ).clear();
    }

    @Override // X.C0JX1
    public final String getContentUnderstandingKey() {
        C731250SfY c731250SfY = this.LJIIJJI;
        if (c731250SfY != null) {
            return c731250SfY.LJI;
        }
        return null;
    }

    @Override // X.C0JX1
    public final boolean enableUploadFrame() {
        if (ABManager.getInstance().getBooleanValue(true, "enable_recommend_frame_upload", 31744, true) && CreativeLoginDSLKt.LJFF()) {
            return true;
        }
        return false;
    }

    @Override // X.C0JX1
    public final String getCloudFeatureResult() {
        if (C0TRM.LJI() && C0TRM.LJIJI()) {
            return this.LJII;
        }
        return "";
    }

    @Override // X.C0JX1
    public final void init() {
        if (!C0TRM.LJI()) {
            ALambdaS55S0100100_29 aLambdaS55S0100100_29 = new ALambdaS55S0100100_29(this, System.currentTimeMillis(), 11);
            C1122390fCk.LIZ("tt_smart_soundtrack", aLambdaS55S0100100_29);
            C1122390fCk.LIZ("tt_hashtag", aLambdaS55S0100100_29);
        }
    }

    public RecommendFrameUploadServiceImpl() {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.LJIIL = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS309S0000000_12.get$arr$(430));
        this.LJIILIIL = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS868S0100000_37(this, 443));
    }

    @Override // X.C0JX1
    public final void prepareUpdateKey() {
        boolean zIsLogin;
        InterfaceC497690JWy accountService;
        C1382860lyr c1382860lyr = this.LJIIJ;
        if (c1382860lyr.LIZ == null && !c1382860lyr.LIZIZ) {
            InterfaceC765020Tsv interfaceC765020TsvLIZ = C2268221DjV.LIZ();
            if (interfaceC765020TsvLIZ != null && (accountService = interfaceC765020TsvLIZ.getAccountService()) != null) {
                zIsLogin = accountService.isLogin();
            } else {
                zIsLogin = false;
            }
            new C420420GTt(zIsLogin);
            if (zIsLogin) {
                c1382860lyr.LIZIZ = true;
                BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new RecommendFrameUploadFileManager$prepareUpdateKey$1$1$1(c1382860lyr, null), 2, null);
            }
        }
    }

    @Override // X.C0JX1
    public final C731250SfY getUploadFrameResult(C0SHE c0she) {
        return this.LJIIJJI;
    }

    @Override // X.C0JX1
    public final void resetUploadFrameResultFromDraft(C731250SfY c731250SfY) {
        this.LJIIJJI = c731250SfY;
    }

    @Override // X.C0JX1
    public final void reuseCacheInfo(C731250SfY c731250SfY) {
        this.LJIIJJI = c731250SfY;
    }

    @Override // X.C0JX1
    public final void registerRecommendFrameUploadListener(C097A c097a) {
        ((ArrayList) this.LJIIIZ).add(c097a);
    }

    @Override // X.C0JX1
    public final RecommendCoverBean queryRecommendResult2(String str) {
        ArrayList<String> arrayList = AICoverManager.LIZ;
        if (str != null && str.length() != 0) {
            return AICoverManager.LIZIZ.get(str);
        }
        return null;
    }

    @Override // X.C0JX1
    public final boolean queryRecommendTaskState(String str) {
        Boolean bool;
        ArrayList<String> arrayList = AICoverManager.LIZ;
        if (str == null || str.length() == 0 || (bool = AICoverManager.LIZJ.get(str)) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.recommend.RecommendFrameUploadServiceImpl$startUploadFrame$1", f = "RecommendFrameUploadServiceImpl.kt", i = {}, l = {BuildConfig.VERSION_CODE}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.shortvideo.recommend.RecommendFrameUploadServiceImpl$startUploadFrame$1, reason: invalid class name */
    /* loaded from: classes45.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ C0SHE $paramsRecommend;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(C0SHE c0she, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$paramsRecommend = c0she;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return RecommendFrameUploadServiceImpl.this.new AnonymousClass1(this.$paramsRecommend, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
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
                RecommendFrameUploadServiceImpl recommendFrameUploadServiceImpl = RecommendFrameUploadServiceImpl.this;
                C0SHE c0she = this.$paramsRecommend;
                ALambdaS888S0100000_4 aLambdaS888S0100000_4 = new ALambdaS888S0100000_4(recommendFrameUploadServiceImpl, 695);
                ALambdaS888S0100000_4 aLambdaS888S0100000_42 = new ALambdaS888S0100000_4(RecommendFrameUploadServiceImpl.this, 696);
                ALambdaS888S0100000_4 aLambdaS888S0100000_43 = new ALambdaS888S0100000_4(RecommendFrameUploadServiceImpl.this, 697);
                this.label = 1;
                if (recommendFrameUploadServiceImpl.LIZLLL(c0she, aLambdaS888S0100000_4, aLambdaS888S0100000_42, aLambdaS888S0100000_43, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0035  */
    @Override // X.C0JX1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object updateKey(kotlin.coroutines.Continuation<? super java.lang.String> r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.ss.android.ugc.aweme.shortvideo.recommend.RecommendFrameUploadServiceImpl.C2433801
            if (r0 == 0) goto L35
            r4 = r6
            com.ss.android.ugc.aweme.shortvideo.recommend.RecommendFrameUploadServiceImpl$updateKey$1 r4 = (com.ss.android.ugc.aweme.shortvideo.recommend.RecommendFrameUploadServiceImpl.C2433801) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L35
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r3 = r4.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r4.label
            r1 = 1
            if (r0 == 0) goto L27
            if (r0 != r1) goto L3b
            kotlin.ResultKt.throwOnFailure(r3)
        L22:
            X.0LS5 r3 = (X.C0LS5) r3
            java.lang.String r0 = r3.LIZ
            return r0
        L27:
            kotlin.ResultKt.throwOnFailure(r3)
            X.0lyr r0 = r5.LJIIJ
            r4.label = r1
            java.lang.Object r3 = r0.LJFF(r4)
            if (r3 != r2) goto L22
            return r2
        L35:
            com.ss.android.ugc.aweme.shortvideo.recommend.RecommendFrameUploadServiceImpl$updateKey$1 r4 = new com.ss.android.ugc.aweme.shortvideo.recommend.RecommendFrameUploadServiceImpl$updateKey$1
            r4.<init>(r6)
            goto L12
        L3b:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.recommend.RecommendFrameUploadServiceImpl.updateKey(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void LIZJ(C731250SfY c731250SfY) {
        String str;
        State state;
        String str2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleCallbackWork ");
        sb.append(((ArrayList) this.LJIIIZ).isEmpty());
        PublishCheck.LJII(StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("handleCallbackWork resultData  local = ");
        String str3 = "";
        if (c731250SfY == null || (str = c731250SfY.LIZIZ) == null) {
            str = "";
        }
        sb2.append(str);
        sb2.append("  server = ");
        if (c731250SfY != null && (str2 = c731250SfY.LIZ) != null) {
            str3 = str2;
        }
        sb2.append(str3);
        StringBuilderCache.release(sb2);
        if (ABManager.getInstance().getBooleanValue(true, "record_frame_status", 31744, true)) {
            C731250SfY c731250SfY2 = this.LJIIJJI;
            if (c731250SfY2 == null) {
                c731250SfY2 = new C731250SfY(null, null, null, null, null, NitaOptAB.OPEN_ALL);
            }
            if (c731250SfY == null) {
                state = State.FAIL;
            } else {
                state = State.SUCCESS;
            }
            this.LJIIJJI = C731250SfY.LIZ(c731250SfY2, null, null, null, state, null, null, 111);
        }
        Iterator it = ((ArrayList) this.LJIIIZ).iterator();
        while (it.hasNext()) {
            C097A c097a = (C097A) it.next();
            if (c097a != null) {
                c097a.LIZ(c731250SfY);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJ(java.util.List<java.lang.String> r15, kotlin.coroutines.Continuation<? super java.lang.String> r16) {
        /*
            r14 = this;
            r3 = r16
            boolean r0 = r3 instanceof com.ss.android.ugc.aweme.shortvideo.recommend.RecommendFrameUploadServiceImpl$localFeatureAnalysis$1
            if (r0 == 0) goto L23
            r4 = r3
            com.ss.android.ugc.aweme.shortvideo.recommend.RecommendFrameUploadServiceImpl$localFeatureAnalysis$1 r4 = (com.ss.android.ugc.aweme.shortvideo.recommend.RecommendFrameUploadServiceImpl$localFeatureAnalysis$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L23
            int r2 = r2 - r1
            r4.label = r2
        L14:
            java.lang.Object r1 = r4.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r4.label
            r2 = 1
            r13 = 0
            if (r0 == 0) goto L31
            if (r0 != r2) goto L29
            goto L6b
        L23:
            com.ss.android.ugc.aweme.shortvideo.recommend.RecommendFrameUploadServiceImpl$localFeatureAnalysis$1 r4 = new com.ss.android.ugc.aweme.shortvideo.recommend.RecommendFrameUploadServiceImpl$localFeatureAnalysis$1
            r4.<init>(r14, r3)
            goto L14
        L29:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L31:
            kotlin.ResultKt.throwOnFailure(r1)
            com.ss.android.ugc.aweme.xray.model.FeatureAnalysisConfig r7 = new com.ss.android.ugc.aweme.xray.model.FeatureAnalysisConfig
            r9 = 0
            X.0SHE r0 = r14.LJIIIIZZ
            if (r0 == 0) goto L44
            java.lang.String r11 = r0.LJ
        L3e:
            r12 = 2
            r8 = r15
            r7.<init>(r8, r9, r11, r12, r13)
            goto L46
        L44:
            r11 = r13
            goto L3e
        L46:
            com.bytedance.ies.abmock.ABManager r6 = com.bytedance.ies.abmock.ABManager.getInstance()     // Catch: java.lang.Exception -> L72
            java.lang.String r5 = "local_feature_analysis_experiment"
            r1 = 31744(0x7c00, float:4.4483E-41)
            r0 = 0
            boolean r0 = r6.getBooleanValue(r2, r5, r1, r0)     // Catch: java.lang.Exception -> L72
            if (r0 == 0) goto L97
            boolean r0 = X.C0TRM.LJIJI()     // Catch: java.lang.Exception -> L72
            if (r0 == 0) goto L97
            com.ss.android.ugc.aweme.album.ilasdk.ILASDKInitializer r0 = com.ss.android.ugc.aweme.album.ilasdk.ILASDKInitializer.LIZ     // Catch: java.lang.Exception -> L72
            r0.LIZIZ()     // Catch: java.lang.Exception -> L72
            com.ss.android.ugc.aweme.xray.feature.FeatureAnalysisManager r0 = com.ss.android.ugc.aweme.xray.feature.FeatureAnalysisManager.LIZ     // Catch: java.lang.Exception -> L72
            r4.label = r2     // Catch: java.lang.Exception -> L72
            java.lang.Object r1 = r0.LIZIZ(r7, r4)     // Catch: java.lang.Exception -> L72
            if (r1 != r3) goto L6e
            return r3
        L6b:
            kotlin.ResultKt.throwOnFailure(r1)     // Catch: java.lang.Exception -> L72
        L6e:
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Exception -> L72
            r13 = r1
            goto L97
        L72:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.sho.rec2.rec15"
            java.lang.String r2 = "locfeaana"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            com.ss.android.ugc.aweme.log.ToolsLogBusiness$FeatureAnalysis r2 = com.ss.android.ugc.aweme.log.ToolsLogBusiness.FeatureAnalysis.INSTANCE
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "特征提取异常: "
            r1.append(r0)
            java.lang.String r0 = r4.getMessage()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil.e(r2, r0)
        L97:
            com.ss.android.ugc.aweme.log.ToolsLogBusiness$FeatureAnalysis r2 = com.ss.android.ugc.aweme.log.ToolsLogBusiness.FeatureAnalysis.INSTANCE
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r0 = "特征提取结果："
            r1.<init>(r0)
            r1.append(r13)
            java.lang.String r0 = r1.toString()
            X.C1G59.LJIILIIL(r2, r0)
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.recommend.RecommendFrameUploadServiceImpl.LJ(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x018b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJII(java.util.List<java.lang.String> r20, kotlin.coroutines.Continuation<? super X.C0LS5> r21) {
        /*
            Method dump skipped, instructions count: 466
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.recommend.RecommendFrameUploadServiceImpl.LJII(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // X.C0JX1
    public final void startUploadFrame(C0SHE paramsRecommend, C097A c097a) {
        Job job;
        Intrinsics.checkNotNullParameter(paramsRecommend, "paramsRecommend");
        ((ArrayList) this.LJIIIZ).clear();
        ((ArrayList) this.LJIIIZ).add(c097a);
        this.LJIIIIZZ = paramsRecommend;
        this.LJFF = System.currentTimeMillis();
        if (ABManager.getInstance().getBooleanValue(true, "record_frame_status", 31744, true)) {
            C731250SfY c731250SfY = this.LJIIJJI;
            if (c731250SfY == null) {
                c731250SfY = new C731250SfY(null, null, null, null, null, NitaOptAB.OPEN_ALL);
            }
            this.LJIIJJI = C731250SfY.LIZ(c731250SfY, null, null, null, State.START, null, null, 111);
        }
        if (!enableUploadFrame()) {
            long jCurrentTimeMillis = System.currentTimeMillis() - this.LJFF;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("switch:");
            sb.append(ABManager.getInstance().getBooleanValue(true, "enable_recommend_frame_upload", 31744, true));
            LJFF(-1, jCurrentTimeMillis, StringBuilderCache.release(sb), false);
            LIZJ(null);
            return;
        }
        this.LJFF = System.currentTimeMillis();
        if (!FileUtils.LJIILL()) {
            ToolsLogUtil.LIZIZ("aimusic_frame_failed_by_writable");
        } else if (BdFileSystem.LJII(C2268221DjV.LIZIZ()) < 20971520) {
            ToolsLogUtil.LIZIZ("aimusic_frame_failed_by_lowsize");
        } else {
            this.LJFF = System.currentTimeMillis();
            List<C715470RvC> list = paramsRecommend.LIZ;
            if (list != null && !list.isEmpty()) {
                Job job2 = this.LIZ;
                if (job2 != null && !job2.isCancelled() && (job = this.LIZ) != null) {
                    Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                }
                this.LIZ = BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, null, null, new AnonymousClass1(paramsRecommend, null), 3, null);
                return;
            }
            LJFF(-1, System.currentTimeMillis() - this.LJFF, "media source list empty", false);
            LIZJ(null);
            return;
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis() - this.LJFF;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("disk size:");
        sb2.append(BdFileSystem.LJII(C2268221DjV.LIZIZ()));
        LJFF(-1, jCurrentTimeMillis2, StringBuilderCache.release(sb2), false);
        LIZJ(null);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0045  */
    @Override // X.C0JX1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object uploadZipFileTos(java.lang.String r6, java.lang.String r7, kotlin.coroutines.Continuation<? super java.lang.String> r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof com.ss.android.ugc.aweme.shortvideo.recommend.RecommendFrameUploadServiceImpl.C2433811
            if (r0 == 0) goto L45
            r4 = r8
            com.ss.android.ugc.aweme.shortvideo.recommend.RecommendFrameUploadServiceImpl$uploadZipFileTos$1 r4 = (com.ss.android.ugc.aweme.shortvideo.recommend.RecommendFrameUploadServiceImpl.C2433811) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L45
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r3 = r4.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r4.label
            r1 = 1
            if (r0 == 0) goto L27
            if (r0 != r1) goto L4b
            kotlin.ResultKt.throwOnFailure(r3)
        L22:
            X.0LS5 r3 = (X.C0LS5) r3
            java.lang.String r0 = r3.LIZ
            return r0
        L27:
            kotlin.ResultKt.throwOnFailure(r3)
            if (r6 == 0) goto L53
            int r0 = r6.length()
            if (r0 == 0) goto L53
            if (r7 == 0) goto L53
            int r0 = r7.length()
            if (r0 == 0) goto L53
            X.0lyr r0 = r5.LJIIJ
            r4.label = r1
            java.lang.Object r3 = r0.LJI(r6, r7, r4)
            if (r3 != r2) goto L22
            return r2
        L45:
            com.ss.android.ugc.aweme.shortvideo.recommend.RecommendFrameUploadServiceImpl$uploadZipFileTos$1 r4 = new com.ss.android.ugc.aweme.shortvideo.recommend.RecommendFrameUploadServiceImpl$uploadZipFileTos$1
            r4.<init>(r8)
            goto L12
        L4b:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L53:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.recommend.RecommendFrameUploadServiceImpl.uploadZipFileTos(java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void LJI(C0LS5 c0ls5, String str, C428700Gkj c428700Gkj, Function1<? super C731250SfY, Unit> function1) {
        String str2;
        String str3;
        C731250SfY c731250SfYLIZ = null;
        String str4 = null;
        c731250SfYLIZ = null;
        String str5 = null;
        String str6 = null;
        String str7 = null;
        this.LJIIJJI = new C731250SfY(null, null, null, null, null, NitaOptAB.OPEN_ALL);
        if (!C0TRM.LJI()) {
            C731250SfY c731250SfY = this.LJIIJJI;
            if (c731250SfY != null) {
                if (c0ls5 != null) {
                    str2 = c0ls5.LIZ;
                } else {
                    str2 = null;
                }
                if (c428700Gkj != null) {
                    str3 = c428700Gkj.LIZ;
                    str4 = c428700Gkj.LIZIZ;
                } else {
                    str3 = null;
                }
                c731250SfYLIZ = C731250SfY.LIZ(c731250SfY, null, str2, str, null, str3, str4, 24);
            }
        } else {
            C731250SfY c731250SfY2 = this.LJIIJJI;
            if (c731250SfY2 != null) {
                if (c0ls5 != null) {
                    str7 = c0ls5.LIZ;
                }
                if (c428700Gkj != null) {
                    str6 = c428700Gkj.LIZ;
                    str5 = c428700Gkj.LIZIZ;
                }
                c731250SfYLIZ = C731250SfY.LIZ(c731250SfY2, str7, null, str, null, str6, str5, 24);
            }
        }
        this.LJIIJJI = c731250SfYLIZ;
        function1.invoke(c731250SfYLIZ);
    }

    public final void LJFF(int i, long j, String str, boolean z) {
        String str2;
        String str3;
        String str4;
        int i2;
        String str5;
        String str6;
        int i3;
        int size;
        List<C715470RvC> list;
        C709520Rlb c709520Rlb;
        C709520Rlb c709520Rlb2;
        C709520Rlb c709520Rlb3;
        C709520Rlb c709520Rlb4;
        EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
        C0SHE c0she = this.LJIIIIZZ;
        if (c0she == null || (c709520Rlb4 = c0she.LIZLLL) == null || (str2 = c709520Rlb4.LIZ) == null) {
            str2 = "";
        }
        eventJsonBuilderNewBuilder.addValuePair("content_type", str2);
        C0SHE c0she2 = this.LJIIIIZZ;
        if (c0she2 == null || (c709520Rlb3 = c0she2.LIZLLL) == null || (str3 = c709520Rlb3.LIZIZ) == null) {
            str3 = "";
        }
        eventJsonBuilderNewBuilder.addValuePair("content_source", str3);
        C0SHE c0she3 = this.LJIIIIZZ;
        if (c0she3 == null || (c709520Rlb2 = c0she3.LIZLLL) == null || (str4 = c709520Rlb2.LIZJ) == null) {
            str4 = "";
        }
        eventJsonBuilderNewBuilder.addValuePair("enter_from", str4);
        C0SHE c0she4 = this.LJIIIIZZ;
        int i4 = -1;
        if (c0she4 != null && (c709520Rlb = c0she4.LIZLLL) != null) {
            i2 = c709520Rlb.LIZLLL;
        } else {
            i2 = -1;
        }
        eventJsonBuilderNewBuilder.addValuePair("aweme_type", Integer.valueOf(i2));
        C731250SfY c731250SfY = this.LJIIJJI;
        if (c731250SfY == null || (str5 = c731250SfY.LIZIZ) == null) {
            str5 = "";
        }
        eventJsonBuilderNewBuilder.addValuePair("local_uri", str5);
        C731250SfY c731250SfY2 = this.LJIIJJI;
        if (c731250SfY2 == null || (str6 = c731250SfY2.LIZ) == null) {
            str6 = "";
        }
        eventJsonBuilderNewBuilder.addValuePair("server_uri", str6);
        if (z) {
            i3 = 0;
        } else {
            i3 = -1;
        }
        eventJsonBuilderNewBuilder.addValuePair("result", Integer.valueOf(i3));
        C0SHE c0she5 = this.LJIIIIZZ;
        if (c0she5 != null && (list = c0she5.LIZ) != null) {
            size = list.size();
        } else {
            size = 0;
        }
        eventJsonBuilderNewBuilder.addValuePair("source_media_size", Integer.valueOf(size));
        eventJsonBuilderNewBuilder.addValuePair("cost_time", Long.valueOf(j));
        eventJsonBuilderNewBuilder.addValuePair("is_login", Boolean.valueOf(CreativeLoginDSLKt.LJFF()));
        eventJsonBuilderNewBuilder.addValuePair("frame_count", Integer.valueOf(this.LIZLLL));
        eventJsonBuilderNewBuilder.addValuePair("error_code", Integer.valueOf(i));
        eventJsonBuilderNewBuilder.addValuePair("is_local_alg", Boolean.valueOf(!C0TRM.LJI()));
        eventJsonBuilderNewBuilder.addValuePair("zip_size", Long.valueOf(this.LJ / 1024));
        if (str == null) {
            str = "";
        }
        eventJsonBuilderNewBuilder.addValuePair("extra_msg", str);
        CreativeMonitorExperiment.LJII("recommend_frame_status", new ALambdaS893S0100000_9(eventJsonBuilderNewBuilder, 561));
        if (z) {
            i4 = 0;
        }
        CreativeMonitorExperiment.LJIIIZ(i4, "recommend_frame_status", eventJsonBuilderNewBuilder.build());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:59:0x027d A[LOOP:0: B:57:0x0277->B:59:0x027d, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x032e  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0343  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0443  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0476 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0477  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x04b7  */
    /* JADX WARN: Type inference failed for: r15v4, types: [kotlin.coroutines.CoroutineContext] */
    /* JADX WARN: Type inference failed for: r16v3, types: [kotlinx.coroutines.CoroutineStart] */
    /* JADX WARN: Type inference failed for: r19v4, types: [kotlin.coroutines.CoroutineContext] */
    /* JADX WARN: Type inference failed for: r20v3, types: [kotlinx.coroutines.CoroutineStart] */
    /* JADX WARN: Type inference failed for: r2v34 */
    /* JADX WARN: Type inference failed for: r2v35 */
    /* JADX WARN: Type inference failed for: r2v9, types: [T] */
    /* JADX WARN: Type inference failed for: r5v10, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v8, types: [java.util.List] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZLLL(X.C0SHE r35, kotlin.jvm.functions.Function1<? super X.C731250SfY, kotlin.Unit> r36, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r37, kotlin.jvm.functions.Function1<? super X.C428700Gkj, kotlin.Unit> r38, kotlin.coroutines.Continuation<? super kotlin.Unit> r39) {
        /*
            Method dump skipped, instructions count: 1222
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.recommend.RecommendFrameUploadServiceImpl.LIZLLL(X.0SHE, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00d9 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x019b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01a4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZ(java.lang.String r24, java.util.List<java.lang.String> r25, java.lang.String r26, java.lang.String r27, kotlin.jvm.functions.Function1<? super X.C428700Gkj, kotlin.Unit> r28, kotlin.coroutines.Continuation<? super X.C428700Gkj> r29) {
        /*
            Method dump skipped, instructions count: 438
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.recommend.RecommendFrameUploadServiceImpl.LIZ(java.lang.String, java.util.List, java.lang.String, java.lang.String, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:127:0x02ad  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x019b  */
    /* JADX WARN: Type inference failed for: r0v109 */
    /* JADX WARN: Type inference failed for: r0v90 */
    /* JADX WARN: Type inference failed for: r0v91, types: [com.ss.android.ugc.aweme.album.importpipeline.Tarot, com.ss.android.ugc.aweme.album.importpipeline.TarotV2] */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v14, types: [long] */
    /* JADX WARN: Type inference failed for: r5v15, types: [long] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v25 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZIZ(X.C0SHE r24, java.util.List<java.lang.String> r25, long r26, java.util.List<java.lang.String> r28, java.util.List<X.C731170SfQ> r29, kotlin.coroutines.Continuation<? super kotlin.Unit> r30) {
        /*
            Method dump skipped, instructions count: 934
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.recommend.RecommendFrameUploadServiceImpl.LIZIZ(X.0SHE, java.util.List, long, java.util.List, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
