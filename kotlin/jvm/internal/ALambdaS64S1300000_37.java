package kotlin.jvm.internal;

import X.C1363790lU6;
import X.C1908480zed;
import X.C1908530zei;
import X.C1909640zgV;
import X.C1909670zgY;
import X.C1910310zha;
import X.C1910320zhb;
import X.C1914680zod;
import X.C1915910zqc;
import X.C1916670zrq;
import X.InterfaceC1363800lU7;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.ecom.slice.ext.template.gecko.loader.SlcTemplateLoadContext;
import com.bytedance.forest.Forest;
import com.bytedance.forest.model.Response;
import com.bytedance.ies.ugc.aweme.dito.core.manager.DitoUpdateData;
import com.bytedance.ies.ugc.aweme.dito.core.page.PageStage;
import com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel;
import com.bytedance.ies.ugc.aweme.dito.data.DitoNode;
import com.bytedance.ies.ugc.aweme.dito.data.DitoPage;
import com.bytedance.ies.ugc.aweme.dito.data.DitoPageInfo;
import com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel;
import com.bytedance.ies.ugc.aweme.dito.utils.DitoExtUtilsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.tools.infini.music.beat.InfiniStableMusicBeatStrategy;
import com.ss.android.ugc.aweme.utils.GeckoLottieLoader;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.io.File;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;

/* loaded from: classes32.dex */
public class ALambdaS64S1300000_37 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public String s0;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS64S1300000_37 aLambdaS64S1300000_37, Object obj) {
        if (!((Boolean) obj).booleanValue()) {
            CreativeStyleToastFactory.LIZJ(((InfiniStableMusicBeatStrategy) aLambdaS64S1300000_37.l3).LIZ, "卡点应用失败");
            Function1 function1 = (Function1) aLambdaS64S1300000_37.l1;
            if (function1 != null) {
                function1.invoke(-1);
            }
        } else {
            InfiniStableMusicBeatStrategy.LJIJ((InfiniStableMusicBeatStrategy) aLambdaS64S1300000_37.l3, (Function1) aLambdaS64S1300000_37.l1, aLambdaS64S1300000_37.s0, (AVMusic) aLambdaS64S1300000_37.l2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS64S1300000_37 aLambdaS64S1300000_37, Object obj) {
        Response it = (Response) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String filePath = it.getFilePath();
        if (it.isSucceed() && filePath != null && filePath.length() != 0) {
            ((C1363790lU6) aLambdaS64S1300000_37.l2).LJ = false;
            GeckoLottieLoader.LJ((LottieAnimationView) aLambdaS64S1300000_37.l3, new File(filePath), (C1363790lU6) aLambdaS64S1300000_37.l2, (InterfaceC1363800lU7) aLambdaS64S1300000_37.l1);
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("fail loadFromRemote, forest errorCode=");
            sb.append(it.getErrorInfo().getErrorCode());
            sb.append(" of ");
            sb.append(aLambdaS64S1300000_37.s0);
            StringBuilderCache.release(sb);
            InterfaceC1363800lU7 interfaceC1363800lU7 = (InterfaceC1363800lU7) aLambdaS64S1300000_37.l1;
            if (interfaceC1363800lU7 != null) {
                GeckoLottieLoader.FailCode failCode = GeckoLottieLoader.FailCode.LOAD_REMOTE_ERROR;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("forest errorCode=");
                sb2.append(it.getErrorInfo().getErrorCode());
                interfaceC1363800lU7.LIZ(failCode, StringBuilderCache.release(sb2));
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00d2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$2(kotlin.jvm.internal.ALambdaS64S1300000_37 r12, java.lang.Object r13) {
        /*
            r10 = r13
            java.lang.Throwable r10 = (java.lang.Throwable) r10
            X.0zrq r2 = X.C1916670zrq.LIZ
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "thread:"
            r1.append(r0)
            java.lang.Thread r0 = com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy.currentThread()
            java.lang.String r0 = r0.getName()
            r1.append(r0)
            java.lang.String r0 = " 发生错误(onError)："
            r1.append(r0)
            java.lang.String r0 = r10.getMessage()
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "DitoChunkFrontExp"
            r2.d(r0, r1)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "request: error "
            r1.append(r0)
            java.lang.String r0 = android.util.Log.getStackTraceString(r10)
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "dito_log"
            r2.e(r0, r1)
            java.lang.Object r2 = r12.l3
            com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel r2 = (com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel) r2
            X.0zeu r1 = r2.w
            if (r1 == 0) goto Ld2
            boolean r0 = r2.u
            kotlin.jvm.internal.Intrinsics.checkNotNull(r10)
            boolean r0 = r1.LIZJ(r2, r0, r10)
            r1 = 1
            if (r0 != r1) goto Ld2
        L5b:
            r0 = 2
            if (r1 != 0) goto L81
            java.lang.Object r1 = r12.l3
            com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel r1 = (com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel) r1
            java.util.Map<java.lang.String, X.0zhb> r2 = r1.q
            java.lang.String r1 = "root"
            java.util.LinkedHashMap r2 = (java.util.LinkedHashMap) r2
            java.lang.Object r1 = r2.get(r1)
            if (r1 == 0) goto L7a
            java.lang.Object r1 = r12.l3
            com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel r1 = (com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel) r1
            java.util.Map<java.lang.String, X.0zhb> r1 = r1.q
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto L81
        L7a:
            java.lang.Object r1 = r12.l3
            com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel r1 = (com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel) r1
            com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel.LJIJJ(r1, r0)
        L81:
            java.lang.Object r6 = r12.l3
            com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel r6 = (com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel) r6
            com.bytedance.ies.ugc.aweme.dito.log.error.PRE_RENDER_ERROR r7 = com.bytedance.ies.ugc.aweme.dito.log.error.PRE_RENDER_ERROR.LIZ
            java.lang.String r8 = android.util.Log.getStackTraceString(r10)
            r5 = 0
            java.util.LinkedHashMap r9 = new java.util.LinkedHashMap
            r9.<init>()
            r11 = r5
            com.bytedance.ies.ugc.aweme.dito.utils.DitoExtUtilsKt.LJIIJ(r6, r7, r8, r9, r10, r11)
            java.lang.Object r1 = r12.l3
            com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel r1 = (com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel) r1
            com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoDataCenter r1 = r1.g
            X.0zib r2 = r1.LJJIJIIJI()
            X.0zei r3 = new X.0zei
            java.lang.String r4 = "REQUEST_ERROR"
            java.lang.Object r7 = r12.l2
            X.0zed r7 = (X.C1908480zed) r7
            java.lang.Object r1 = r12.l1
            kotlin.jvm.internal.Ref$ObjectRef r1 = (kotlin.jvm.internal.Ref.ObjectRef) r1
            T r8 = r1.element
            X.0zod r8 = (X.C1914680zod) r8
            r9 = 6
            r6 = r5
            r3.<init>(r4, r5, r6, r7, r8, r9)
            r2.setValue(r3)
            java.lang.Object r1 = r12.l3
            com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel r1 = (com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel) r1
            com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoDataCenter r1 = r1.g
            X.0zqc r3 = r1.LJZ()
            kotlin.Pair r2 = new kotlin.Pair
            java.lang.String r1 = r12.s0
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r2.<init>(r1, r0)
            r3.setValue(r2)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        Ld2:
            r1 = 0
            goto L5b
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS64S1300000_37.invoke$2(kotlin.jvm.internal.ALambdaS64S1300000_37, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00a9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$4(kotlin.jvm.internal.ALambdaS64S1300000_37 r12, java.lang.Object r13) {
        /*
            r10 = r13
            java.lang.Throwable r10 = (java.lang.Throwable) r10
            X.0zrq r2 = X.C1916670zrq.LIZ
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "request: error "
            r1.append(r0)
            java.lang.String r0 = android.util.Log.getStackTraceString(r10)
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "dito_log"
            r2.e(r0, r1)
            java.lang.Object r2 = r12.l3
            com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel r2 = (com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel) r2
            X.0zeu r1 = r2.w
            if (r1 == 0) goto La9
            boolean r0 = r2.u
            kotlin.jvm.internal.Intrinsics.checkNotNull(r10)
            boolean r0 = r1.LIZJ(r2, r0, r10)
            r1 = 1
            if (r0 != r1) goto La9
        L32:
            r0 = 2
            if (r1 != 0) goto L58
            java.lang.Object r1 = r12.l3
            com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel r1 = (com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel) r1
            java.util.Map<java.lang.String, X.0zhb> r2 = r1.q
            java.lang.String r1 = "root"
            java.util.LinkedHashMap r2 = (java.util.LinkedHashMap) r2
            java.lang.Object r1 = r2.get(r1)
            if (r1 == 0) goto L51
            java.lang.Object r1 = r12.l3
            com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel r1 = (com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel) r1
            java.util.Map<java.lang.String, X.0zhb> r1 = r1.q
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto L58
        L51:
            java.lang.Object r1 = r12.l3
            com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel r1 = (com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel) r1
            com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel.LJIJJ(r1, r0)
        L58:
            java.lang.Object r6 = r12.l3
            com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel r6 = (com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel) r6
            com.bytedance.ies.ugc.aweme.dito.log.error.PRE_RENDER_ERROR r7 = com.bytedance.ies.ugc.aweme.dito.log.error.PRE_RENDER_ERROR.LIZ
            java.lang.String r8 = android.util.Log.getStackTraceString(r10)
            r5 = 0
            java.util.LinkedHashMap r9 = new java.util.LinkedHashMap
            r9.<init>()
            r11 = r5
            com.bytedance.ies.ugc.aweme.dito.utils.DitoExtUtilsKt.LJIIJ(r6, r7, r8, r9, r10, r11)
            java.lang.Object r1 = r12.l3
            com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel r1 = (com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel) r1
            com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoDataCenter r1 = r1.g
            X.0zib r2 = r1.LJJIJIIJI()
            X.0zei r3 = new X.0zei
            java.lang.String r4 = "REQUEST_ERROR"
            java.lang.Object r7 = r12.l2
            X.0zed r7 = (X.C1908480zed) r7
            java.lang.Object r1 = r12.l1
            kotlin.jvm.internal.Ref$ObjectRef r1 = (kotlin.jvm.internal.Ref.ObjectRef) r1
            T r8 = r1.element
            X.0zod r8 = (X.C1914680zod) r8
            r9 = 6
            r6 = r5
            r3.<init>(r4, r5, r6, r7, r8, r9)
            r2.setValue(r3)
            java.lang.Object r1 = r12.l3
            com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel r1 = (com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel) r1
            com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoDataCenter r1 = r1.g
            X.0zqc r3 = r1.LJZ()
            kotlin.Pair r2 = new kotlin.Pair
            java.lang.String r1 = r12.s0
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r2.<init>(r1, r0)
            r3.setValue(r2)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        La9:
            r1 = 0
            goto L32
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS64S1300000_37.invoke$4(kotlin.jvm.internal.ALambdaS64S1300000_37, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0176  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$0(kotlin.jvm.internal.ALambdaS64S1300000_37 r11, java.lang.Object r12) {
        /*
            Method dump skipped, instructions count: 408
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS64S1300000_37.invoke$0(kotlin.jvm.internal.ALambdaS64S1300000_37, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS64S1300000_37 aLambdaS64S1300000_37, Object obj) {
        DitoPageInfo pageInfo;
        DitoNode ditoNode;
        DitoPageInfo ditoPageInfo;
        C1909640zgV c1909640zgV = (C1909640zgV) obj;
        C1916670zrq c1916670zrq = C1916670zrq.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("thread:");
        sb.append(ThreadMethodProxy.currentThread().getName());
        sb.append(" REQUEST_SUCCESS");
        c1916670zrq.d("DitoChunkFrontExp", StringBuilderCache.release(sb));
        DitoViewModel ditoViewModel = (DitoViewModel) aLambdaS64S1300000_37.l3;
        PageStage pageStage = PageStage.RENDER;
        ditoViewModel.getClass();
        Intrinsics.checkNotNullParameter(pageStage, "<set-?>");
        ditoViewModel.E = pageStage;
        ((DitoViewModel) aLambdaS64S1300000_37.l3).g.LJJIJIIJI().setValue(new C1908530zei("REQUEST_SUCCESS", c1909640zgV.LIZ, null, (C1908480zed) aLambdaS64S1300000_37.l2, (C1914680zod) ((Ref.ObjectRef) aLambdaS64S1300000_37.l1).element, 4));
        if (((LinkedHashMap) ((DitoViewModel) aLambdaS64S1300000_37.l3).q).get("root") == null) {
            DitoViewModel.LJIJJ((DitoViewModel) aLambdaS64S1300000_37.l3, 3);
        } else {
            int iPageColumns = 1;
            DitoViewModel.LJIJJ((DitoViewModel) aLambdaS64S1300000_37.l3, 1);
            ((DitoViewModel) aLambdaS64S1300000_37.l3).g.LJZ().setValue(new Pair<>(aLambdaS64S1300000_37.s0, 1));
            DitoViewModel ditoViewModel2 = (DitoViewModel) aLambdaS64S1300000_37.l3;
            C1910310zha c1910310zha = ditoViewModel2.j;
            List<BaseDitoModel<?>> list = c1909640zgV.LIZLLL;
            List<BaseDitoModel<?>> listLJFF = DitoExtUtilsKt.LJFF(ditoViewModel2);
            c1910310zha.getClass();
            List listLIZ = C1910310zha.LIZ(list, listLJFF);
            List<DitoUpdateData> list2 = c1909640zgV.LIZJ;
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : list2) {
                if (!Intrinsics.areEqual(((DitoUpdateData) obj2).LIZ, "body")) {
                    arrayList.add(obj2);
                }
            }
            ((ArrayList) listLIZ).addAll(arrayList);
            if (!c1909640zgV.LIZIZ && (ditoPageInfo = ((DitoViewModel) aLambdaS64S1300000_37.l3).f) != null) {
                ditoPageInfo.updatePageInfo(c1909640zgV.LIZ.getPageInfo());
            } else {
                ((DitoViewModel) aLambdaS64S1300000_37.l3).f = c1909640zgV.LIZ.getPageInfo();
            }
            ((DitoViewModel) aLambdaS64S1300000_37.l3).LJ();
            ((DitoViewModel) aLambdaS64S1300000_37.l3).g.LJJIJIIJI().setValue(new C1908530zei("REQUEST_READY_REFRESH", null, null, (C1908480zed) aLambdaS64S1300000_37.l2, null, 22));
            C1915910zqc<C1909670zgY> c1915910zqcLJJIJ = ((DitoViewModel) aLambdaS64S1300000_37.l3).g.LJJIJ();
            boolean z = c1909640zgV.LIZIZ;
            DitoPage ditoPage = c1909640zgV.LIZ;
            if (ditoPage != null) {
                pageInfo = ditoPage.getPageInfo();
            } else {
                pageInfo = null;
            }
            C1910320zhb c1910320zhb = (C1910320zhb) ((LinkedHashMap) ((DitoViewModel) aLambdaS64S1300000_37.l3).q).get("body");
            if (c1910320zhb != null && (ditoNode = c1910320zhb.LIZ) != null) {
                iPageColumns = ditoNode.pageColumns();
            }
            c1915910zqcLJJIJ.setValue(new C1909670zgY(z, pageInfo, iPageColumns, listLIZ, (C1908480zed) aLambdaS64S1300000_37.l2));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS64S1300000_37 aLambdaS64S1300000_37, Object obj) {
        DitoPageInfo pageInfo;
        DitoNode ditoNode;
        DitoPageInfo ditoPageInfo;
        C1909640zgV c1909640zgV = (C1909640zgV) obj;
        DitoViewModel ditoViewModel = (DitoViewModel) aLambdaS64S1300000_37.l3;
        PageStage pageStage = PageStage.RENDER;
        ditoViewModel.getClass();
        Intrinsics.checkNotNullParameter(pageStage, "<set-?>");
        ditoViewModel.E = pageStage;
        C1916670zrq.LIZ.d("DitoViewModel", "dito call REQUEST_SUCCESS");
        ((DitoViewModel) aLambdaS64S1300000_37.l3).g.LJJIJIIJI().setValue(new C1908530zei("REQUEST_SUCCESS", c1909640zgV.LIZ, null, (C1908480zed) aLambdaS64S1300000_37.l2, (C1914680zod) ((Ref.ObjectRef) aLambdaS64S1300000_37.l1).element, 4));
        if (((LinkedHashMap) ((DitoViewModel) aLambdaS64S1300000_37.l3).q).get("root") == null) {
            DitoViewModel.LJIJJ((DitoViewModel) aLambdaS64S1300000_37.l3, 3);
        } else {
            int iPageColumns = 1;
            DitoViewModel.LJIJJ((DitoViewModel) aLambdaS64S1300000_37.l3, 1);
            ((DitoViewModel) aLambdaS64S1300000_37.l3).g.LJZ().setValue(new Pair<>(aLambdaS64S1300000_37.s0, 1));
            DitoViewModel ditoViewModel2 = (DitoViewModel) aLambdaS64S1300000_37.l3;
            C1910310zha c1910310zha = ditoViewModel2.j;
            List<BaseDitoModel<?>> list = c1909640zgV.LIZLLL;
            List<BaseDitoModel<?>> listLJFF = DitoExtUtilsKt.LJFF(ditoViewModel2);
            c1910310zha.getClass();
            List listLIZ = C1910310zha.LIZ(list, listLJFF);
            List<DitoUpdateData> list2 = c1909640zgV.LIZJ;
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : list2) {
                if (!Intrinsics.areEqual(((DitoUpdateData) obj2).LIZ, "body")) {
                    arrayList.add(obj2);
                }
            }
            ((ArrayList) listLIZ).addAll(arrayList);
            if (!c1909640zgV.LIZIZ && (ditoPageInfo = ((DitoViewModel) aLambdaS64S1300000_37.l3).f) != null) {
                ditoPageInfo.updatePageInfo(c1909640zgV.LIZ.getPageInfo());
            } else {
                ((DitoViewModel) aLambdaS64S1300000_37.l3).f = c1909640zgV.LIZ.getPageInfo();
            }
            ((DitoViewModel) aLambdaS64S1300000_37.l3).LJ();
            ((DitoViewModel) aLambdaS64S1300000_37.l3).g.LJJIJIIJI().setValue(new C1908530zei("REQUEST_READY_REFRESH", null, null, (C1908480zed) aLambdaS64S1300000_37.l2, (C1914680zod) ((Ref.ObjectRef) aLambdaS64S1300000_37.l1).element, 6));
            C1915910zqc<C1909670zgY> c1915910zqcLJJIJ = ((DitoViewModel) aLambdaS64S1300000_37.l3).g.LJJIJ();
            boolean z = c1909640zgV.LIZIZ;
            DitoPage ditoPage = c1909640zgV.LIZ;
            if (ditoPage != null) {
                pageInfo = ditoPage.getPageInfo();
            } else {
                pageInfo = null;
            }
            C1910320zhb c1910320zhb = (C1910320zhb) ((LinkedHashMap) ((DitoViewModel) aLambdaS64S1300000_37.l3).q).get("body");
            if (c1910320zhb != null && (ditoNode = c1910320zhb.LIZ) != null) {
                iPageColumns = ditoNode.pageColumns();
            }
            c1915910zqcLJJIJ.setValue(new C1909670zgY(z, pageInfo, iPageColumns, listLIZ, (C1908480zed) aLambdaS64S1300000_37.l2));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS64S1300000_37(C1363790lU6 c1363790lU6, LottieAnimationView lottieAnimationView, InterfaceC1363800lU7 interfaceC1363800lU7, String str, int i) {
        super(1);
        this.$t = i;
        this.l2 = c1363790lU6;
        this.l3 = lottieAnimationView;
        this.l1 = interfaceC1363800lU7;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS64S1300000_37(InfiniStableMusicBeatStrategy infiniStableMusicBeatStrategy, InfiniStableMusicBeatStrategy infiniStableMusicBeatStrategy2, Function1<? super Integer, Unit> function1, String str, AVMusic aVMusic) {
        super(1);
        this.$t = aVMusic;
        this.l3 = infiniStableMusicBeatStrategy;
        this.l1 = infiniStableMusicBeatStrategy2;
        this.s0 = function1;
        this.l2 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS64S1300000_37(SlcTemplateLoadContext slcTemplateLoadContext, Function2 function2, String str, Forest forest, int i) {
        super(1);
        this.$t = i;
        this.l3 = slcTemplateLoadContext;
        this.l2 = function2;
        this.s0 = str;
        this.l1 = forest;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS64S1300000_37(DitoViewModel ditoViewModel, DitoViewModel ditoViewModel2, C1908480zed c1908480zed, Ref.ObjectRef<C1914680zod> objectRef, String str) {
        super(1);
        this.$t = str;
        this.l3 = ditoViewModel;
        this.l2 = ditoViewModel2;
        this.l1 = c1908480zed;
        this.s0 = objectRef;
    }
}
