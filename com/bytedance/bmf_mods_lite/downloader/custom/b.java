package com.bytedance.bmf_mods_lite.downloader.custom;

import X.C1FEE;
import X.C1FEF;
import X.C2304801F3j;
import X.C459740Hth;
import X.C461620Hwj;
import X.C964670b6M;
import X.C965630b7u;
import android.os.Build;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.FilesKt__UtilsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes47.dex */
public final class b implements C1FEF {
    public static final CopyOnWriteArraySet<String> LIZIZ = new CopyOnWriteArraySet<>();
    public final CoroutineScope LIZ = CoroutineScopeKt.MainScope();

    public static final class a {
    }

    public final void finalize() {
        Object objCreateFailure;
        if (CoroutineScopeKt.isActive(this.LIZ)) {
            try {
                CoroutineScopeKt.cancel$default(this.LIZ, "Scope canceled by finalize", null, 2, null);
                C461620Hwj.LIZJ("bmf_mods_lite", "Scope canceled by finalize in CustomDownloader");
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.bmf_mods_lite.dow.cus2.CustomDownloader", "fin10", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Cancel scope in CustomDownloader failed, ");
                sb.append(thM1869exceptionOrNullimpl.getMessage());
                C461620Hwj.LIZIZ(StringBuilderCache.release(sb));
            }
        }
    }

    public static boolean LIZLLL(File file) {
        Object objCreateFailure;
        String canonicalPath;
        try {
            canonicalPath = file.getCanonicalPath();
            Intrinsics.checkNotNullExpressionValue(canonicalPath, "canonicalPath");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.bmf_mods_lite.dow.cus2.CustomDownloader", "makeTempFileFormal", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (file.renameTo(FilesKt__UtilsKt.resolveSibling(file, StringsKt__StringsKt.removeSuffix(canonicalPath, (CharSequence) ".tmp")))) {
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
            return Result.m1873isSuccessimpl(objCreateFailure);
        }
        "Check failed.".toString();
        throw new IllegalStateException("Check failed.");
    }

    public static Object LIZJ(List list, File file, boolean z, Continuation continuation) {
        List<String> listLIZJ;
        boolean z2;
        String strLIZIZ;
        boolean z3;
        String strLIZIZ2;
        Object objCreateFailure;
        String strLIZIZ3;
        File file2;
        C964670b6M c964670b6MLIZ;
        C964670b6M c964670b6MLIZ2;
        String strLIZIZ4;
        String strLIZIZ5;
        String strLIZIZ6;
        C964670b6M c964670b6MLIZ3;
        C964670b6M c964670b6MLIZ4;
        C964670b6M c964670b6MLIZ5;
        SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
        Boolean boolBoxBoolean = Boxing.boxBoolean(true);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C965630b7u c965630b7u = (C965630b7u) it.next();
            boolean zBooleanValue = boolBoxBoolean.booleanValue();
            List<String> listLIZJ2 = null;
            if (c965630b7u != null && (c964670b6MLIZ5 = c965630b7u.LIZ()) != null) {
                listLIZJ = c964670b6MLIZ5.LIZJ();
            } else {
                listLIZJ = null;
            }
            boolean z4 = false;
            if (listLIZJ != null && !listLIZJ.isEmpty()) {
                z2 = false;
            } else {
                z2 = true;
            }
            boolean z5 = zBooleanValue & (!z2);
            if (c965630b7u != null) {
                strLIZIZ = c965630b7u.LIZIZ();
            } else {
                strLIZIZ = null;
            }
            if (strLIZIZ != null && !StringsKt__StringsKt.isBlank(strLIZIZ)) {
                z3 = false;
            } else {
                z3 = true;
            }
            boolean z6 = z5 & (!z3);
            if (c965630b7u != null && (c964670b6MLIZ4 = c965630b7u.LIZ()) != null) {
                strLIZIZ2 = c964670b6MLIZ4.LIZIZ();
            } else {
                strLIZIZ2 = null;
            }
            if (strLIZIZ2 == null || StringsKt__StringsKt.isBlank(strLIZIZ2)) {
                z4 = true;
            }
            boolean z7 = z6 & (!z4);
            String str = "";
            if (z) {
                try {
                    String absolutePath = file.getAbsolutePath();
                    Intrinsics.checkNotNullExpressionValue(absolutePath, "fileModelCacheDir.absolutePath");
                    if (c965630b7u == null || (strLIZIZ3 = c965630b7u.LIZIZ()) == null) {
                        strLIZIZ3 = "";
                    }
                    file2 = new File(absolutePath, strLIZIZ3);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.bmf_mods_lite.dow.cus2.CustomDownloader", "downloadMultipleFiles", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
            } else {
                String absolutePath2 = file.getAbsolutePath();
                Intrinsics.checkNotNullExpressionValue(absolutePath2, "fileModelCacheDir.absolutePath");
                if (c965630b7u == null || (strLIZIZ5 = c965630b7u.LIZIZ()) == null) {
                    strLIZIZ5 = "";
                }
                if (c965630b7u == null || (c964670b6MLIZ3 = c965630b7u.LIZ()) == null || (strLIZIZ6 = c964670b6MLIZ3.LIZIZ()) == null) {
                    strLIZIZ6 = "";
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strLIZIZ5);
                sb.append('_');
                sb.append(strLIZIZ6);
                file2 = new File(absolutePath2, StringBuilderCache.release(sb));
            }
            if (c965630b7u != null && (c964670b6MLIZ2 = c965630b7u.LIZ()) != null && (strLIZIZ4 = c964670b6MLIZ2.LIZIZ()) != null) {
                str = strLIZIZ4;
            }
            if (C459740Hth.LIZ(file2, str)) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("File already exists, path: ");
                sb2.append(file2.getAbsolutePath());
                C461620Hwj.LIZJ("bmf_mods_lite", StringBuilderCache.release(sb2));
            } else {
                C459740Hth.LIZJ(file2);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(file2.getCanonicalPath());
                sb3.append(".tmp");
                File fileResolveSibling = FilesKt__UtilsKt.resolveSibling(file2, StringBuilderCache.release(sb3));
                if (c965630b7u != null && (c964670b6MLIZ = c965630b7u.LIZ()) != null) {
                    listLIZJ2 = c964670b6MLIZ.LIZJ();
                }
                if (com.bytedance.bmf_mods_lite.downloader.custom.a.LIZ(fileResolveSibling, listLIZJ2)) {
                    if (!LIZLLL(fileResolveSibling)) {
                        "Downloaded file not exist or rename temp file failed".toString();
                        throw new IllegalStateException("Downloaded file not exist or rename temp file failed");
                    }
                } else {
                    "DownloadFile failed".toString();
                    throw new IllegalStateException("DownloadFile failed");
                }
            }
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("Download model file failure, ");
                sb4.append(thM1869exceptionOrNullimpl.getMessage());
                C461620Hwj.LIZIZ(StringBuilderCache.release(sb4));
            }
            boolBoxBoolean = Boxing.boxBoolean(z7 & Result.m1873isSuccessimpl(objCreateFailure));
        }
        Result.m1866constructorimpl(boolBoxBoolean);
        safeContinuation.resumeWith(boolBoxBoolean);
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }

    public static boolean LJ(String str, String str2, Map map, File file, C1FEE c1fee) {
        CharSequence charSequence;
        CharSequence charSequence2 = (CharSequence) map.get("host");
        if (charSequence2 != null && charSequence2.length() != 0 && (charSequence = (CharSequence) map.get("accessKey")) != null && charSequence.length() != 0) {
            synchronized (b.class) {
                CopyOnWriteArraySet<String> copyOnWriteArraySet = LIZIZ;
                if (copyOnWriteArraySet.contains(str)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Another task is downloading the same models: ");
                    sb.append(str);
                    C461620Hwj.LIZIZ(StringBuilderCache.release(sb));
                    c1fee.callback(-100041);
                    return false;
                }
                copyOnWriteArraySet.add(str);
                if (file == null) {
                    C2304801F3j c2304801F3j = C2304801F3j.LIZJ;
                    Intrinsics.checkNotNullExpressionValue(c2304801F3j, "SoLoader.getInstance()");
                    file = C459740Hth.LIZLLL(c2304801F3j.LIZ, str2);
                }
                if (!file.exists()) {
                    boolean zMkdirs = file.mkdirs();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("create model cache dir success: ");
                    sb2.append(zMkdirs);
                    C461620Hwj.LIZ(StringBuilderCache.release(sb2));
                    if (!zMkdirs) {
                        c1fee.callback(-100042);
                        copyOnWriteArraySet.remove(str);
                        return false;
                    }
                }
                return true;
            }
        }
        c1fee.callback(-100020);
        return false;
    }

    public final void LIZ(final String modelName, String cacheDirName, final StringBuilder modelPathBuilder, Map params, File file, final C1FEE downloadCallback) {
        File fileLIZLLL = file;
        Intrinsics.checkNotNullParameter(modelName, "modelName");
        Intrinsics.checkNotNullParameter(cacheDirName, "cacheDirName");
        Intrinsics.checkNotNullParameter(modelPathBuilder, "modelPathBuilder");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(downloadCallback, "downloadCallback");
        if (!LJ(modelName, cacheDirName, params, fileLIZLLL, downloadCallback)) {
            return;
        }
        if (fileLIZLLL == null) {
            C2304801F3j c2304801F3j = C2304801F3j.LIZJ;
            Intrinsics.checkNotNullExpressionValue(c2304801F3j, "SoLoader.getInstance()");
            fileLIZLLL = C459740Hth.LIZLLL(c2304801F3j.LIZ, cacheDirName);
        }
        String str = (String) params.get("host");
        if (str == null) {
            str = "";
        }
        String str2 = (String) params.get("accessKey");
        if (str2 == null) {
            str2 = "";
        }
        String str3 = Build.MODEL;
        Intrinsics.checkNotNullExpressionValue(str3, "Build.MODEL");
        final File file2 = fileLIZLLL;
        com.bytedance.bmf_mods_lite.downloader.custom.a.LIZIZ(str, str2, modelName, str3, (String) params.get("appID"), (String) params.get("appVersion"), (String) params.get("platformSdkVersion"), (String) params.get("deviceId"), new Function3<Integer, String, List<? extends C965630b7u>, Unit>() { // from class: com.bytedance.bmf_mods_lite.downloader.custom.CustomDownloader$download$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(3);
            }

            @DebugMetadata(c = "com.bytedance.bmf_mods_lite.downloader.custom.CustomDownloader$download$1$1", f = "CustomDownloader.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2}, l = {69, 82, 86}, m = "invokeSuspend", n = {"$this$launch", "fileUrl", "uri", "file", "$this$launch", "fileUrl", "uri", "file", "it", "$this$launch", "fileUrl", "uri", "file", "it"}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$5", "L$0", "L$1", "L$2", "L$3", "L$5"})
            /* renamed from: com.bytedance.bmf_mods_lite.downloader.custom.CustomDownloader$download$1$1, reason: invalid class name */
            public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                public final /* synthetic */ List $cakeCooks;
                public Object L$0;
                public Object L$1;
                public Object L$2;
                public Object L$3;
                public Object L$4;
                public Object L$5;
                public int label;
                public CoroutineScope p$;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass1(List list, Continuation continuation) {
                    super(2, continuation);
                    this.$cakeCooks = list;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> completion) {
                    Intrinsics.checkNotNullParameter(completion, "completion");
                    AnonymousClass1 anonymousClass1 = CustomDownloader$download$1.this.new AnonymousClass1(this.$cakeCooks, completion);
                    anonymousClass1.p$ = (CoroutineScope) obj;
                    return anonymousClass1;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                    return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                }

                /* JADX WARN: Removed duplicated region for block: B:49:0x01d2 A[Catch: IllegalStateException -> 0x0252, CancellationException -> 0x027c, all -> 0x0293, TryCatch #2 {CancellationException -> 0x027c, blocks: (B:7:0x001e, B:52:0x01ff, B:11:0x0035, B:46:0x01c4, B:47:0x01cc, B:49:0x01d2, B:27:0x00fd, B:28:0x0100, B:13:0x003f, B:15:0x0069, B:17:0x0071, B:19:0x0077, B:21:0x007d, B:24:0x00b3, B:40:0x016c, B:42:0x0172, B:43:0x018d, B:39:0x0160, B:53:0x020a, B:54:0x021f, B:55:0x0220, B:57:0x022f, B:58:0x0245, B:59:0x024f), top: B:72:0x0016, outer: #0 }] */
                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object invokeSuspend(java.lang.Object r27) {
                    /*
                        Method dump skipped, instructions count: 670
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bmf_mods_lite.downloader.custom.CustomDownloader$download$1.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
                }
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(Integer num, String str4, List<? extends C965630b7u> list) {
                int iIntValue = num.intValue();
                String str5 = str4;
                List<? extends C965630b7u> list2 = list;
                if (iIntValue != 0) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Custom download failed, model: ");
                    sb.append(modelName);
                    sb.append(", ");
                    sb.append("code: ");
                    sb.append(iIntValue);
                    sb.append(", msg: ");
                    sb.append(str5);
                    C461620Hwj.LIZIZ(StringBuilderCache.release(sb));
                    downloadCallback.callback(iIntValue);
                    b.LIZIZ.remove(modelName);
                } else {
                    BuildersKt__Builders_commonKt.launch$default(this.this$0.LIZ, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new AnonymousClass1(list2, null), 2, null);
                }
                return Unit.INSTANCE;
            }
        });
    }

    public final void LIZIZ(final String[] modelNames, String cacheDirName, final StringBuilder modelPathBuilder, Map params, File file, final C1FEE downloadCallback) throws IOException {
        File fileLIZLLL = file;
        final boolean z = true;
        Intrinsics.checkNotNullParameter(modelNames, "modelNames");
        Intrinsics.checkNotNullParameter(cacheDirName, "cacheDirName");
        Intrinsics.checkNotNullParameter(modelPathBuilder, "modelPathBuilder");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(downloadCallback, "downloadCallback");
        if (!LJ(ArraysKt___ArraysKt.joinToString$default(modelNames, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 63, (Object) null), cacheDirName, params, fileLIZLLL, downloadCallback)) {
            return;
        }
        if (fileLIZLLL == null) {
            C2304801F3j c2304801F3j = C2304801F3j.LIZJ;
            Intrinsics.checkNotNullExpressionValue(c2304801F3j, "SoLoader.getInstance()");
            fileLIZLLL = C459740Hth.LIZLLL(c2304801F3j.LIZ, cacheDirName);
        }
        String str = (String) params.get("host");
        if (str == null) {
            str = "";
        }
        String str2 = (String) params.get("accessKey");
        if (str2 == null) {
            str2 = "";
        }
        String strJoinToString$default = ArraysKt___ArraysKt.joinToString$default(modelNames, Constants.ACCEPT_TIME_SEPARATOR_SP, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
        String str3 = Build.MODEL;
        Intrinsics.checkNotNullExpressionValue(str3, "Build.MODEL");
        final File file2 = fileLIZLLL;
        com.bytedance.bmf_mods_lite.downloader.custom.a.LIZIZ(str, str2, strJoinToString$default, str3, (String) params.get("appID"), (String) params.get("appVersion"), (String) params.get("platformSdkVersion"), (String) params.get("deviceId"), new Function3<Integer, String, List<? extends C965630b7u>, Unit>() { // from class: com.bytedance.bmf_mods_lite.downloader.custom.CustomDownloader$download$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(3);
            }

            @DebugMetadata(c = "com.bytedance.bmf_mods_lite.downloader.custom.CustomDownloader$download$2$1", f = "CustomDownloader.kt", i = {0, 1, 1, 2, 2}, l = {145, 151, 155}, m = "invokeSuspend", n = {"$this$launch", "$this$launch", "it", "$this$launch", "it"}, s = {"L$0", "L$0", "L$2", "L$0", "L$2"})
            /* renamed from: com.bytedance.bmf_mods_lite.downloader.custom.CustomDownloader$download$2$1, reason: invalid class name */
            public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                public final /* synthetic */ List $cakeCooks;
                public Object L$0;
                public Object L$1;
                public Object L$2;
                public int label;
                public CoroutineScope p$;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass1(List list, Continuation continuation) {
                    super(2, continuation);
                    this.$cakeCooks = list;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> completion) {
                    Intrinsics.checkNotNullParameter(completion, "completion");
                    AnonymousClass1 anonymousClass1 = CustomDownloader$download$2.this.new AnonymousClass1(this.$cakeCooks, completion);
                    anonymousClass1.p$ = (CoroutineScope) obj;
                    return anonymousClass1;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                    return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                }

                /* JADX WARN: Removed duplicated region for block: B:121:0x00db A[SYNTHETIC] */
                /* JADX WARN: Removed duplicated region for block: B:122:? A[LOOP:1: B:21:0x008a->B:122:?, LOOP_END, SYNTHETIC] */
                /* JADX WARN: Removed duplicated region for block: B:47:0x00d0  */
                /* JADX WARN: Removed duplicated region for block: B:64:0x0118  */
                /* JADX WARN: Removed duplicated region for block: B:75:0x014a A[Catch: all -> 0x015b, TryCatch #1 {all -> 0x015b, blocks: (B:72:0x013f, B:73:0x0142, B:75:0x014a, B:76:0x0150, B:77:0x015a), top: B:114:0x013f }] */
                /* JADX WARN: Removed duplicated region for block: B:76:0x0150 A[Catch: all -> 0x015b, TryCatch #1 {all -> 0x015b, blocks: (B:72:0x013f, B:73:0x0142, B:75:0x014a, B:76:0x0150, B:77:0x015a), top: B:114:0x013f }] */
                /* JADX WARN: Removed duplicated region for block: B:84:0x0170 A[Catch: IllegalStateException -> 0x025d, CancellationException -> 0x02a5, all -> 0x02e1, TryCatch #3 {CancellationException -> 0x02a5, blocks: (B:94:0x020d, B:95:0x0210, B:87:0x01d7, B:88:0x01da, B:89:0x01e1, B:91:0x01e7, B:82:0x016a, B:84:0x0170, B:81:0x015e, B:13:0x0037, B:15:0x0078, B:17:0x007c, B:53:0x00e0, B:54:0x00ef, B:56:0x00f5, B:58:0x00fd, B:59:0x0101, B:61:0x0108, B:65:0x0119, B:20:0x0086, B:21:0x008a, B:23:0x0090, B:25:0x0098, B:27:0x009e, B:30:0x00a7, B:36:0x00b4, B:38:0x00ba, B:41:0x00c3, B:48:0x00d1, B:97:0x022f, B:99:0x023e, B:100:0x0252, B:101:0x025c), top: B:113:0x0016, outer: #0 }] */
                /* JADX WARN: Removed duplicated region for block: B:91:0x01e7 A[Catch: IllegalStateException -> 0x025d, CancellationException -> 0x02a5, all -> 0x02e1, TryCatch #3 {CancellationException -> 0x02a5, blocks: (B:94:0x020d, B:95:0x0210, B:87:0x01d7, B:88:0x01da, B:89:0x01e1, B:91:0x01e7, B:82:0x016a, B:84:0x0170, B:81:0x015e, B:13:0x0037, B:15:0x0078, B:17:0x007c, B:53:0x00e0, B:54:0x00ef, B:56:0x00f5, B:58:0x00fd, B:59:0x0101, B:61:0x0108, B:65:0x0119, B:20:0x0086, B:21:0x008a, B:23:0x0090, B:25:0x0098, B:27:0x009e, B:30:0x00a7, B:36:0x00b4, B:38:0x00ba, B:41:0x00c3, B:48:0x00d1, B:97:0x022f, B:99:0x023e, B:100:0x0252, B:101:0x025c), top: B:113:0x0016, outer: #0 }] */
                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object invokeSuspend(java.lang.Object r33) throws java.io.IOException {
                    /*
                        Method dump skipped, instructions count: 761
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bmf_mods_lite.downloader.custom.CustomDownloader$download$2.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
                }
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(Integer num, String str4, List<? extends C965630b7u> list) {
                int iIntValue = num.intValue();
                String str5 = str4;
                List<? extends C965630b7u> list2 = list;
                if (iIntValue != 0) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Custom download failed, model: ");
                    sb.append(ArraysKt___ArraysKt.joinToString$default(modelNames, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 63, (Object) null));
                    sb.append(", ");
                    sb.append("code: ");
                    sb.append(iIntValue);
                    sb.append(", msg: ");
                    sb.append(str5);
                    C461620Hwj.LIZIZ(StringBuilderCache.release(sb));
                    downloadCallback.callback(iIntValue);
                    b.LIZIZ.remove(ArraysKt___ArraysKt.joinToString$default(modelNames, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 63, (Object) null));
                } else {
                    BuildersKt__Builders_commonKt.launch$default(this.this$0.LIZ, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new AnonymousClass1(list2, null), 2, null);
                }
                return Unit.INSTANCE;
            }
        });
    }
}
