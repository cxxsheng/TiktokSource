package com.ss.android.ugc.aweme.search.icon;

import X.C0Z8X;
import android.content.Context;
import android.graphics.drawable.Drawable;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.DigestUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.internal.LinkedTreeMap;
import com.ss.android.socialbase.downloader.depend.AbsDownloadExtListener;
import com.ss.android.socialbase.downloader.downloader.BaseDownloader;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.model.DownloadTask;
import com.ss.android.ugc.aweme.search.icon.SearchImageHelper;
import com.ss.android.ugc.aweme.search.utils.SearchTool;
import java.io.File;
import java.io.FileInputStream;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.ALambdaS202S1100000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes20.dex */
public final class SearchImageHelper {
    public static final HashMap<String, Boolean> LIZ = new HashMap<>();

    public static boolean LIZ(File file, String str) {
        if (!file.exists() || !Intrinsics.areEqual(DigestUtils.md5Hex(file), str)) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Drawable LIZIZ(Context context, final String scene, final boolean z, boolean z2, int i) {
        if ((i & 4) != 0) {
            z = !C0Z8X.LIZ(context);
        }
        if ((i & 8) != 0) {
            z2 = false;
        }
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(scene, "scene");
        System.currentTimeMillis();
        if (z2) {
            HashMap<String, Boolean> map = LIZ;
            if (Intrinsics.areEqual(map.get(scene), Boolean.FALSE)) {
                map.remove(scene);
            }
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            LIZJ(context, scene, AFLambdaS324S0000000_26.get$arr$(765), new Function2<String, File, Unit>() { // from class: com.ss.android.ugc.aweme.search.icon.SearchImageHelper$getImageDrawable$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX WARN: Type inference failed for: r0v14, types: [T, android.graphics.drawable.Drawable] */
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(String str, File file) throws Exception {
                    String url = str;
                    File file2 = file;
                    Intrinsics.checkNotNullParameter(url, "url");
                    Intrinsics.checkNotNullParameter(file2, "file");
                    try {
                        objectRef.element = Drawable.createFromStream(new FileInputStream(file2), null);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ic.SearchImageHelper$getImageDrawable$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                        Lazy lazy = SearchTool.LIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("getImageDrawable: load dynamic image failed! scene=");
                        sb.append(scene);
                        sb.append(", useLightRes=");
                        sb.append(z);
                        sb.append(". error=");
                        sb.append(e);
                        SearchTool.LJIIL("SearchCommonCustomCrash", new Throwable(StringBuilderCache.release(sb)));
                        if (SearchTool.LJIIJJI()) {
                            throw e;
                        }
                    }
                    return Unit.INSTANCE;
                }
            }, z);
            return (Drawable) objectRef.element;
        }
        final Ref.ObjectRef<Drawable> objectRef2 = new Ref.ObjectRef();
        LIZJ(context, scene, AFLambdaS324S0000000_26.get$arr$(765), new Function2<String, File, Unit>() { // from class: com.ss.android.ugc.aweme.search.icon.SearchImageHelper$getImageDrawable$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            /* JADX WARN: Type inference failed for: r0v14, types: [T, android.graphics.drawable.Drawable] */
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(String str, File file) throws Exception {
                String url = str;
                File file2 = file;
                Intrinsics.checkNotNullParameter(url, "url");
                Intrinsics.checkNotNullParameter(file2, "file");
                try {
                    objectRef2.element = Drawable.createFromStream(new FileInputStream(file2), null);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ic.SearchImageHelper$getImageDrawable$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                    Lazy lazy = SearchTool.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("getImageDrawable: load dynamic image failed! scene=");
                    sb.append(scene);
                    sb.append(", useLightRes=");
                    sb.append(z);
                    sb.append(". error=");
                    sb.append(e);
                    SearchTool.LJIIL("SearchCommonCustomCrash", new Throwable(StringBuilderCache.release(sb)));
                    if (SearchTool.LJIIJJI()) {
                        throw e;
                    }
                }
                return Unit.INSTANCE;
            }
        }, z);
        return (Drawable) objectRef2.element;
    }

    public static void LIZJ(Context context, final String str, Function0 function0, Function2 function2, boolean z) throws Exception {
        LinkedTreeMap<String, String> linkedTreeMap;
        if (Intrinsics.areEqual(LIZ.get(str), Boolean.FALSE)) {
            function0.invoke();
            return;
        }
        ALambdaS202S1100000_26 aLambdaS202S1100000_26 = new ALambdaS202S1100000_26(str, (String) function0, (Function0<Unit>) 3);
        try {
            Map<String, LinkedTreeMap<String, String>> mapLIZ = DynamicImageSetting.LIZ();
            if (mapLIZ != null && (linkedTreeMap = mapLIZ.get(str)) != null) {
                final String str2 = linkedTreeMap.get("light_url");
                final String str3 = linkedTreeMap.get("light_md5");
                final String str4 = linkedTreeMap.get("dark_url");
                final String str5 = linkedTreeMap.get("dark_md5");
                int i = 1;
                if (str2 != null && !StringsKt__StringsKt.isBlank(str2) && str3 != null && !StringsKt__StringsKt.isBlank(str3) && str4 != null && !StringsKt__StringsKt.isBlank(str4) && str5 != null && !StringsKt__StringsKt.isBlank(str5)) {
                    final File file = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context).getPath(), "SearchRes");
                    if (!LIZ(new File(file, str3), str3)) {
                        Task.callInBackground(new Callable() { // from class: X.0zRh
                            @Override // java.util.concurrent.Callable
                            public final Object call() {
                                if (!SearchImageHelper.LIZ(new File(file, str3), str3)) {
                                    DownloadTask downloadTaskWith = BaseDownloader.with(AppContextManager.INSTANCE.getApplicationContext());
                                    downloadTaskWith.url(str2);
                                    downloadTaskWith.savePath(file.getPath());
                                    downloadTaskWith.name(str3);
                                    downloadTaskWith.md5(str3);
                                    downloadTaskWith.monitorScene(str);
                                    downloadTaskWith.force(true);
                                    downloadTaskWith.retryCount(2);
                                    downloadTaskWith.subThreadListener(new AbsDownloadExtListener() { // from class: X.0zRi
                                        @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                                        public final void onSuccessed(DownloadInfo downloadInfo) {
                                            super.onSuccessed(downloadInfo);
                                        }

                                        @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                                        public final void onFailed(DownloadInfo downloadInfo, BaseException baseException) {
                                            super.onFailed(downloadInfo, baseException);
                                        }
                                    });
                                    downloadTaskWith.download();
                                }
                                return Unit.INSTANCE;
                            }
                        });
                    } else {
                        i = 0;
                    }
                    if (!LIZ(new File(file, str5), str5)) {
                        Task.callInBackground(new Callable() { // from class: X.0zRh
                            @Override // java.util.concurrent.Callable
                            public final Object call() {
                                if (!SearchImageHelper.LIZ(new File(file, str5), str5)) {
                                    DownloadTask downloadTaskWith = BaseDownloader.with(AppContextManager.INSTANCE.getApplicationContext());
                                    downloadTaskWith.url(str4);
                                    downloadTaskWith.savePath(file.getPath());
                                    downloadTaskWith.name(str5);
                                    downloadTaskWith.md5(str5);
                                    downloadTaskWith.monitorScene(str);
                                    downloadTaskWith.force(true);
                                    downloadTaskWith.retryCount(2);
                                    downloadTaskWith.subThreadListener(new AbsDownloadExtListener() { // from class: X.0zRi
                                        @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                                        public final void onSuccessed(DownloadInfo downloadInfo) {
                                            super.onSuccessed(downloadInfo);
                                        }

                                        @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                                        public final void onFailed(DownloadInfo downloadInfo, BaseException baseException) {
                                            super.onFailed(downloadInfo, baseException);
                                        }
                                    });
                                    downloadTaskWith.download();
                                }
                                return Unit.INSTANCE;
                            }
                        });
                        i++;
                    }
                    if (i != 0) {
                        aLambdaS202S1100000_26.invoke();
                        return;
                    }
                    if (!z) {
                        str2 = str4;
                        str3 = str5;
                    }
                    function2.invoke(str2, new File(file, str3));
                    return;
                }
            }
            aLambdaS202S1100000_26.invoke();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ic.sea219", "lofi", "java/lang/Exception", ProfileManager.VERSION);
            aLambdaS202S1100000_26.invoke();
            Lazy lazy = SearchTool.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("load dynamic image failed! scene=");
            sb.append(str);
            sb.append('.');
            SearchTool.LJIIL("SearchCommonCustomCrash", new Exception(StringBuilderCache.release(sb)));
            if (SearchTool.LJIIJJI()) {
                throw e;
            }
        }
    }
}
