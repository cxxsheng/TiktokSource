package com.ss.android.ugc.aweme.external;

import O.O;
import X.C1339120kqJ;
import X.C1345490l0a;
import X.C1G59;
import X.C2260881DUl;
import X.C2325508x8;
import X.C298440Bg7;
import X.C432050Gq8;
import X.C765500Tth;
import X.C964480b63;
import X.InterfaceC1655406Tl;
import X.InterfaceC2259561DPj;
import android.app.ProgressDialog;
import android.content.Context;
import android.webkit.MimeTypeMap;
import androidx.collection.RenamedArrayMap;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.LottieCompositionFactory;
import com.airbnb.lottie.LottieListener;
import com.airbnb.lottie.LottieTask;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.DigestUtils;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.external.DownloadVideoServiceImpl;
import com.ss.android.ugc.aweme.external.download.SubscribeDownloadEventTask;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.ui.DoubleBallLoadingDialog;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.download.DownloadCustomConfig;
import com.ss.android.ugc.aweme.services.download.DownloadMonitorData;
import com.ss.android.ugc.aweme.services.download.DownloadVideoListener;
import com.ss.android.ugc.aweme.services.download.IDownloadVideoService;
import com.ss.android.ugc.aweme.services.download.OnCancelListener;
import com.ss.android.ugc.aweme.setting.TextMVTemplateLoadingResources;
import com.ss.android.ugc.aweme.setting.TextMVTemplateLoadingSettings;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.reaction.download.DuetReactVideoDownloadService;
import com.ss.android.ugc.aweme.shortvideo.reaction.download.DuetReactVideoDownloader;
import com.ss.android.ugc.aweme.social.util.ToolsOpenAbilityFixCopyFile;
import com.ss.android.ugc.aweme.video.FileHelper;
import com.ss.android.ugc.aweme.view.LottieAnimationLoadingDialog;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.ALambdaS172S1100000_48;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.GlobalScope;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes44.dex */
public final class DownloadVideoServiceImpl implements IDownloadVideoService {
    public static boolean LIZJ;
    public static boolean LJ;
    public static final DownloadVideoServiceImpl LIZ = new DownloadVideoServiceImpl();
    public static final RenamedArrayMap<String, C2260881DUl> LIZIZ = new RenamedArrayMap<>();
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS346S0000000_48.get$arr$(125));

    public static final class StoreDownloadInfo {
        public final String key;
        public final Pair<String, String> path;
        public boolean ready;

        public final String getKey() {
            return this.key;
        }

        public final Pair<String, String> getPath() {
            return this.path;
        }

        public final boolean getReady() {
            return this.ready;
        }

        public final void setReady(boolean z) {
            this.ready = z;
        }

        public StoreDownloadInfo(String key, Pair<String, String> path, boolean z) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(path, "path");
            this.key = key;
            this.path = path;
            this.ready = z;
        }
    }

    @Override // com.ss.android.ugc.aweme.services.download.IDownloadVideoService
    public final LegoTask getJSEventSubscriberTask() {
        return new SubscribeDownloadEventTask();
    }

    public static Keva LIZIZ() {
        Object value = LIZLLL.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (Keva) value;
    }

    @Override // com.ss.android.ugc.aweme.services.download.IDownloadVideoService
    public final long showLoadingTimeOut() {
        TextMVTemplateLoadingResources configResources = TextMVTemplateLoadingSettings.INSTANCE.getConfigResources();
        if (configResources != null && configResources.getLoadingTimeout() != null) {
            Long loadingTimeout = configResources.getLoadingTimeout();
            Intrinsics.checkNotNull(loadingTimeout);
            if (loadingTimeout.longValue() > PageSessionHandleDelay.DEFAULT) {
                Long loadingTimeout2 = configResources.getLoadingTimeout();
                Intrinsics.checkNotNull(loadingTimeout2);
                return loadingTimeout2.longValue();
            }
            return 8000L;
        }
        return 8000L;
    }

    @Override // com.ss.android.ugc.aweme.services.download.IDownloadVideoService
    public final void downloadLoadingResources() {
        final TextMVTemplateLoadingResources configResources;
        String loadingLottieFile;
        if (!LIZJ && (configResources = TextMVTemplateLoadingSettings.INSTANCE.getConfigResources()) != null && (loadingLottieFile = configResources.getLoadingLottieFile()) != null && !StringsKt__StringsKt.isBlank(loadingLottieFile)) {
            C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("downloadLoadingResources start preload url:");
            sb.append(configResources.getLoadingLottieFile());
            C1G59.LJIILJJIL(c1339120kqJ, "DownloadVideoService", StringBuilderCache.release(sb));
            Context contextLIZIZ = C765500Tth.LIZIZ();
            String loadingLottieFile2 = configResources.getLoadingLottieFile();
            Intrinsics.checkNotNull(loadingLottieFile2);
            LottieTask<LottieComposition> lottieTaskFromUrl = LottieCompositionFactory.fromUrl(contextLIZIZ, loadingLottieFile2);
            lottieTaskFromUrl.addListener(new LottieListener() { // from class: X.1DUm
                @Override // com.airbnb.lottie.LottieListener
                public final void onResult(Object obj) {
                    C1339120kqJ c1339120kqJ2 = C1339120kqJ.LIZIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("downloadLoadingResources preload onSuccess url:");
                    sb2.append(configResources.getLoadingLottieFile());
                    C1G59.LJIILJJIL(c1339120kqJ2, "DownloadVideoService", StringBuilderCache.release(sb2));
                    DownloadVideoServiceImpl.LIZJ = true;
                }
            });
            lottieTaskFromUrl.addFailureListener(new LottieListener() { // from class: X.1DUn
                @Override // com.airbnb.lottie.LottieListener
                public final void onResult(Object obj) {
                    C1G59.LJIIIIZZ(C1339120kqJ.LIZIZ, "DownloadVideoService", (Throwable) obj);
                    DownloadVideoServiceImpl.LIZJ = false;
                }
            });
        }
    }

    public static void LIZLLL() {
        if (!SettingsManager.getInstance().getBooleanValue("info_map_cache_close_switch", false) && !LJ && !(!LIZIZ.isEmpty())) {
            LJ = true;
            for (String str : LIZIZ().getAll().keySet()) {
                try {
                    Object objLIZ = C2325508x8.LIZ(LIZIZ().getString(str, ""), StoreDownloadInfo.class);
                    Intrinsics.checkNotNullExpressionValue(objLIZ, "fromJson(...)");
                    StoreDownloadInfo storeDownloadInfo = (StoreDownloadInfo) objLIZ;
                    C2260881DUl c2260881DUl = new C2260881DUl(storeDownloadInfo.getKey(), "", storeDownloadInfo.getPath(), new CopyOnWriteArrayList(), storeDownloadInfo.getReady());
                    new StringBuilder();
                    if (FileHelper.LIZ(O.C(c2260881DUl.LIZJ.getFirst(), c2260881DUl.LIZJ.getSecond()))) {
                        c2260881DUl.LJ = true;
                        LIZIZ.put(str, c2260881DUl);
                    } else {
                        LIZIZ().erase(str);
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ext.dow10", "loimafloc", "java/lang/Throwable", ProfileManager.VERSION);
                    LIZIZ().erase(str);
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.services.download.IDownloadVideoService
    public final synchronized void cancelDownload(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        LJ(key);
    }

    public final synchronized List<DownloadVideoListener> LIZJ(String str) {
        CopyOnWriteArrayList<DownloadVideoListener> copyOnWriteArrayList;
        C2260881DUl c2260881DUl = LIZIZ.get(str);
        if (c2260881DUl != null) {
            copyOnWriteArrayList = c2260881DUl.LIZLLL;
        } else {
            copyOnWriteArrayList = null;
        }
        return copyOnWriteArrayList;
    }

    public final synchronized void LJ(String str) {
        C2260881DUl c2260881DUl = LIZIZ.get(str);
        if (c2260881DUl != null) {
            c2260881DUl.LJ = false;
        }
        C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCancel key:");
        sb.append(str);
        C1G59.LJIILJJIL(c1339120kqJ, "DownloadVideoService", StringBuilderCache.release(sb));
        List<DownloadVideoListener> listLIZJ = LIZJ(str);
        if (listLIZJ != null) {
            for (DownloadVideoListener downloadVideoListener : listLIZJ) {
                if (downloadVideoListener != null) {
                    downloadVideoListener.onCancel();
                }
            }
            listLIZJ.clear();
        }
    }

    @Override // com.ss.android.ugc.aweme.services.download.IDownloadVideoService
    public final synchronized String getLocalPath(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        LIZLLL();
        C2260881DUl c2260881DUl = LIZIZ.get(key);
        if (c2260881DUl != null && c2260881DUl.LJ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(c2260881DUl.LIZJ.getFirst());
            sb.append(c2260881DUl.LIZJ.getSecond());
            String strRelease = StringBuilderCache.release(sb);
            if (FileHelper.LIZ(strRelease)) {
                return strRelease;
            }
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.services.download.IDownloadVideoService
    public final synchronized boolean isFileReady(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        LIZLLL();
        C2260881DUl c2260881DUl = LIZIZ.get(key);
        if (c2260881DUl != null && c2260881DUl.LJ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(c2260881DUl.LIZJ.getFirst());
            sb.append(c2260881DUl.LIZJ.getSecond());
            return FileHelper.LIZ(StringBuilderCache.release(sb));
        }
        return false;
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.external.DownloadVideoServiceImpl$startDownload$1", f = "DownloadVideoServiceImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.external.DownloadVideoServiceImpl$startDownload$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ DownloadCustomConfig $customConfig;
        public final /* synthetic */ String $key;
        public final /* synthetic */ DownloadVideoListener $listener;
        public final /* synthetic */ DownloadMonitorData $monitorData;
        public final /* synthetic */ String $url;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str, String str2, DownloadCustomConfig downloadCustomConfig, DownloadVideoListener downloadVideoListener, DownloadMonitorData downloadMonitorData, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$key = str;
            this.$url = str2;
            this.$customConfig = downloadCustomConfig;
            this.$listener = downloadVideoListener;
            this.$monitorData = downloadMonitorData;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$key, this.$url, this.$customConfig, this.$listener, this.$monitorData, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String saveDirPath;
            Long lBoxLong;
            String saveDirPath2;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                DownloadVideoServiceImpl downloadVideoServiceImpl = DownloadVideoServiceImpl.LIZ;
                final String str = this.$key;
                String str2 = this.$url;
                DownloadCustomConfig downloadCustomConfig = this.$customConfig;
                DownloadVideoListener downloadVideoListener = this.$listener;
                final DownloadMonitorData downloadMonitorData = this.$monitorData;
                synchronized (downloadVideoServiceImpl) {
                    C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("start startDownload key:");
                    sb.append(str);
                    sb.append(" , url:");
                    sb.append(str2);
                    C1G59.LJIILJJIL(c1339120kqJ, "DownloadVideoService", StringBuilderCache.release(sb));
                    String localPath = downloadVideoServiceImpl.getLocalPath(str);
                    if (localPath != null) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("file has already downloaded key:");
                        sb2.append(str);
                        sb2.append(", filePath:");
                        sb2.append(localPath);
                        C1G59.LJIILJJIL(c1339120kqJ, "DownloadVideoService", StringBuilderCache.release(sb2));
                        downloadVideoListener.onSuccess(localPath);
                        return Unit.INSTANCE;
                    }
                    Pair<String, String> pairLIZ = downloadVideoServiceImpl.LIZ(str, str2);
                    if (pairLIZ == null) {
                        downloadVideoServiceImpl.LJFF(str, "locate local file error");
                        return Unit.INSTANCE;
                    }
                    if (downloadCustomConfig == null) {
                        saveDirPath = null;
                    } else {
                        saveDirPath = downloadCustomConfig.getSaveDirPath();
                    }
                    if (C432050Gq8.LIZJ(saveDirPath)) {
                        if (downloadCustomConfig == null) {
                            saveDirPath2 = null;
                        } else {
                            saveDirPath2 = downloadCustomConfig.getSaveDirPath();
                        }
                        Intrinsics.checkNotNull(saveDirPath2);
                        pairLIZ = TuplesKt.to(saveDirPath2, pairLIZ.getSecond());
                    }
                    RenamedArrayMap<String, C2260881DUl> renamedArrayMap = DownloadVideoServiceImpl.LIZIZ;
                    C2260881DUl c2260881DUl = renamedArrayMap.get(str);
                    if (c2260881DUl == null) {
                        c2260881DUl = new C2260881DUl(str, str2, pairLIZ, new CopyOnWriteArrayList(CollectionsKt__CollectionsJVMKt.listOf(downloadVideoListener)), false);
                    }
                    if (!renamedArrayMap.containsKey(str)) {
                        renamedArrayMap.put(str, c2260881DUl);
                    } else {
                        if (!c2260881DUl.LIZLLL.isEmpty()) {
                            c2260881DUl.LIZLLL.add(downloadVideoListener);
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("file is in downloading process, add listener to get progress key:");
                            sb3.append(str);
                            C1G59.LJIILJJIL(c1339120kqJ, "DownloadVideoService", StringBuilderCache.release(sb3));
                            return Unit.INSTANCE;
                        }
                        Boxing.boxBoolean(c2260881DUl.LIZLLL.add(downloadVideoListener));
                    }
                    if (!FileHelper.LIZ(pairLIZ.getFirst())) {
                        FileHelper.LIZJ(pairLIZ.getFirst(), false);
                    }
                    downloadMonitorData.setDownloadStartTime(System.currentTimeMillis());
                    DuetReactVideoDownloadService duetReactVideoDownloadServiceLJ = DuetReactVideoDownloader.LJ();
                    String first = pairLIZ.getFirst();
                    String second = pairLIZ.getSecond();
                    InterfaceC2259561DPj interfaceC2259561DPj = new InterfaceC2259561DPj() { // from class: X.1DUk
                        @Override // X.InterfaceC2259561DPj
                        public final String getFrom() {
                            return "publish_video";
                        }

                        @Override // X.InterfaceC2259561DPj
                        public final void onStart() {
                        }

                        @Override // X.InterfaceC2259561DPj
                        public final void LIZIZ(Exception exc, Integer num, String str3) {
                            String str4;
                            DownloadVideoServiceImpl downloadVideoServiceImpl2 = DownloadVideoServiceImpl.LIZ;
                            String str5 = str;
                            if (str3 == null) {
                                str4 = "error";
                            } else {
                                str4 = str3;
                            }
                            downloadVideoServiceImpl2.LJFF(str5, str4);
                            CreativeMonitorExperiment.LJII("aweme_remote_resource_download_success_rate", new ALambdaS172S1100000_48(downloadMonitorData, str3, 2));
                        }

                        @Override // X.InterfaceC2259561DPj
                        public final void onProgress(int i, long j, long j2) {
                            DownloadVideoServiceImpl downloadVideoServiceImpl2 = DownloadVideoServiceImpl.LIZ;
                            String str3 = str;
                            synchronized (downloadVideoServiceImpl2) {
                                List<DownloadVideoListener> listLIZJ = downloadVideoServiceImpl2.LIZJ(str3);
                                if (listLIZJ != null) {
                                    for (DownloadVideoListener downloadVideoListener2 : listLIZJ) {
                                        if (downloadVideoListener2 != null) {
                                            downloadVideoListener2.onProgress(i);
                                        }
                                    }
                                }
                            }
                        }

                        @Override // X.InterfaceC2259561DPj
                        public final void LIZJ(String url, int i, Aweme aweme, String fullFilePath) {
                            String first2;
                            C2260881DUl c2260881DUl2;
                            C2260881DUl c2260881DUl3;
                            Intrinsics.checkNotNullParameter(url, "url");
                            Intrinsics.checkNotNullParameter(fullFilePath, "fullFilePath");
                            DownloadVideoServiceImpl downloadVideoServiceImpl2 = DownloadVideoServiceImpl.LIZ;
                            String str3 = str;
                            synchronized (downloadVideoServiceImpl2) {
                                RenamedArrayMap<String, C2260881DUl> renamedArrayMap2 = DownloadVideoServiceImpl.LIZIZ;
                                C2260881DUl c2260881DUl4 = renamedArrayMap2.get(str3);
                                if (c2260881DUl4 != null) {
                                    c2260881DUl4.LJ = true;
                                }
                                if (ToolsOpenAbilityFixCopyFile.LIZ()) {
                                    first2 = C534210KqW.LIZ(fullFilePath).getFirst();
                                    String strSubstring = first2.substring(0, StringsKt__StringsKt.lastIndexOf$default((CharSequence) first2, "/", 0, false, 6, (Object) null) + 1);
                                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                                    String strSubstring2 = first2.substring(StringsKt__StringsKt.lastIndexOf$default((CharSequence) first2, "/", 0, false, 6, (Object) null) + 1);
                                    Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                                    C1339120kqJ c1339120kqJ2 = C1339120kqJ.LIZIZ;
                                    StringBuilder sb4 = StringBuilderCache.get();
                                    sb4.append("onSuccess key:");
                                    sb4.append(str3);
                                    sb4.append(", fileDir:");
                                    sb4.append(strSubstring);
                                    sb4.append(" fileName:");
                                    sb4.append(strSubstring2);
                                    C1G59.LJIILJJIL(c1339120kqJ2, "DownloadVideoService", StringBuilderCache.release(sb4));
                                    C2260881DUl c2260881DUl5 = renamedArrayMap2.get(str3);
                                    if (c2260881DUl5 != null) {
                                        String key = c2260881DUl5.LIZ;
                                        String url2 = c2260881DUl5.LIZIZ;
                                        Pair path = TuplesKt.to(strSubstring, strSubstring2);
                                        CopyOnWriteArrayList<DownloadVideoListener> listener = c2260881DUl5.LIZLLL;
                                        boolean z = c2260881DUl5.LJ;
                                        Intrinsics.checkNotNullParameter(key, "key");
                                        Intrinsics.checkNotNullParameter(url2, "url");
                                        Intrinsics.checkNotNullParameter(path, "path");
                                        Intrinsics.checkNotNullParameter(listener, "listener");
                                        c2260881DUl3 = new C2260881DUl(key, url2, path, listener, z);
                                    } else {
                                        c2260881DUl3 = null;
                                    }
                                    renamedArrayMap2.put(str3, c2260881DUl3);
                                } else {
                                    first2 = fullFilePath;
                                }
                                C1339120kqJ c1339120kqJ3 = C1339120kqJ.LIZIZ;
                                StringBuilder sb5 = StringBuilderCache.get();
                                sb5.append("onSuccess key:");
                                sb5.append(str3);
                                sb5.append(", localPath:");
                                sb5.append(first2);
                                C1G59.LJIILJJIL(c1339120kqJ3, "DownloadVideoService", StringBuilderCache.release(sb5));
                                List<DownloadVideoListener> listLIZJ = downloadVideoServiceImpl2.LIZJ(str3);
                                if (listLIZJ != null) {
                                    for (DownloadVideoListener downloadVideoListener2 : listLIZJ) {
                                        if (downloadVideoListener2 != null) {
                                            downloadVideoListener2.onSuccess(first2);
                                        }
                                    }
                                    listLIZJ.clear();
                                }
                            }
                            DownloadVideoServiceImpl downloadVideoServiceImpl3 = DownloadVideoServiceImpl.LIZ;
                            String str4 = str;
                            if (!SettingsManager.getInstance().getBooleanValue("info_map_cache_close_switch", false)) {
                                RenamedArrayMap<String, C2260881DUl> renamedArrayMap3 = DownloadVideoServiceImpl.LIZIZ;
                                if (!renamedArrayMap3.isEmpty() && downloadVideoServiceImpl3.isFileReady(str4) && (c2260881DUl2 = renamedArrayMap3.get(str4)) != null) {
                                    DownloadVideoServiceImpl.LIZIZ().storeString(str4, C2325508x8.LIZJ(new DownloadVideoServiceImpl.StoreDownloadInfo(c2260881DUl2.LIZ, c2260881DUl2.LIZJ, c2260881DUl2.LJ)));
                                }
                            }
                            CreativeMonitorExperiment.LJII("aweme_remote_resource_download_success_rate", new ALambdaS172S1100000_48(downloadMonitorData, fullFilePath, 3));
                        }
                    };
                    if (downloadCustomConfig != null) {
                        lBoxLong = Boxing.boxLong(downloadCustomConfig.getCacheExpireTime());
                    } else {
                        lBoxLong = null;
                    }
                    duetReactVideoDownloadServiceLJ.LIZJ(str2, first, second, interfaceC2259561DPj, new C964480b63(lBoxLong));
                    return Unit.INSTANCE;
                }
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // com.ss.android.ugc.aweme.services.download.IDownloadVideoService
    public final synchronized boolean registerFileReadyListener(String key, DownloadVideoListener listener) {
        boolean z;
        CopyOnWriteArrayList<DownloadVideoListener> copyOnWriteArrayList;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(listener, "listener");
        C2260881DUl c2260881DUl = LIZIZ.get(key);
        z = false;
        if (c2260881DUl != null && (copyOnWriteArrayList = c2260881DUl.LIZLLL) != null) {
            if (copyOnWriteArrayList.add(listener)) {
                z = true;
            }
        }
        return z;
    }

    @Override // com.ss.android.ugc.aweme.services.download.IDownloadVideoService
    public final synchronized boolean unRegisterFileReadyListener(String key, DownloadVideoListener listener) {
        boolean z;
        CopyOnWriteArrayList<DownloadVideoListener> copyOnWriteArrayList;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(listener, "listener");
        C2260881DUl c2260881DUl = LIZIZ.get(key);
        z = false;
        if (c2260881DUl != null && (copyOnWriteArrayList = c2260881DUl.LIZLLL) != null) {
            if (copyOnWriteArrayList.remove(listener)) {
                z = true;
            }
        }
        return z;
    }

    public final synchronized Pair<String, String> LIZ(String str, String str2) {
        String strC;
        Pair<String, String> pair;
        C2260881DUl c2260881DUl = LIZIZ.get(str);
        if (c2260881DUl != null && (pair = c2260881DUl.LIZJ) != null) {
            return pair;
        }
        IExternalService orNull = IExternalService.Companion.getOrNull();
        if (orNull == null) {
            return null;
        }
        String strCacheDir = orNull.configService().cacheConfig().cacheDir();
        String strMd5Hex = DigestUtils.md5Hex(str2);
        Intrinsics.checkNotNullExpressionValue(strMd5Hex, "md5Hex(...)");
        try {
            String fileExtensionFromUrl = MimeTypeMap.getFileExtensionFromUrl(str2);
            if (fileExtensionFromUrl != null && !StringsKt__StringsKt.isBlank(fileExtensionFromUrl)) {
                strC = O.C(".", fileExtensionFromUrl);
            } else {
                strC = ".mp4";
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ext.dow10", "gfipat", "java/lang/Exception", ProfileManager.VERSION);
            strC = ".mp4";
        }
        return TuplesKt.to(strCacheDir, O.C("download_", strMd5Hex, strC));
    }

    public final synchronized void LJFF(String str, String str2) {
        C2260881DUl c2260881DUl = LIZIZ.get(str);
        if (c2260881DUl != null) {
            c2260881DUl.LJ = false;
        }
        C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onError key:");
        sb.append(str);
        sb.append(", errorMsg:");
        sb.append(str2);
        C1G59.LJIILJJIL(c1339120kqJ, "DownloadVideoService", StringBuilderCache.release(sb));
        List<DownloadVideoListener> listLIZJ = LIZJ(str);
        if (listLIZJ != null) {
            for (DownloadVideoListener downloadVideoListener : listLIZJ) {
                if (downloadVideoListener != null) {
                    downloadVideoListener.onError(str2);
                }
            }
            listLIZJ.clear();
        }
    }

    @Override // com.ss.android.ugc.aweme.services.download.IDownloadVideoService
    public final ProgressDialog showLoading(Context context, final OnCancelListener onCancelListener) {
        String loadingText;
        String loadingLottieFile;
        Intrinsics.checkNotNullParameter(context, "context");
        TextMVTemplateLoadingResources config = TextMVTemplateLoadingSettings.INSTANCE.getConfigResources();
        if (config != null && (loadingText = config.getLoadingText()) != null && !StringsKt__StringsKt.isBlank(loadingText) && (loadingLottieFile = config.getLoadingLottieFile()) != null && !StringsKt__StringsKt.isBlank(loadingLottieFile) && LIZJ) {
            C298440Bg7 c298440Bg7 = LottieAnimationLoadingDialog.Companion;
            Intrinsics.checkNotNull(config);
            c298440Bg7.getClass();
            Intrinsics.checkNotNullParameter(config, "config");
            LottieAnimationLoadingDialog lottieAnimationLoadingDialog = new LottieAnimationLoadingDialog(context, config);
            lottieAnimationLoadingDialog.setCancelListener(onCancelListener);
            C298440Bg7.LIZ(context, lottieAnimationLoadingDialog);
            return lottieAnimationLoadingDialog;
        }
        C1345490l0a c1345490l0a = DoubleBallLoadingDialog.Companion;
        DoubleBallLoadingDialog.CancelType cancelType = DoubleBallLoadingDialog.CancelType.VISIBLE_AFTER_5S;
        InterfaceC1655406Tl interfaceC1655406Tl = new InterfaceC1655406Tl() { // from class: X.1DUp
            @Override // X.InterfaceC1655406Tl
            public final void LIZ() {
                OnCancelListener onCancelListener2 = onCancelListener;
                if (onCancelListener2 != null) {
                    onCancelListener2.onCancel();
                }
            }
        };
        c1345490l0a.getClass();
        return C1345490l0a.LIZIZ(context, cancelType, interfaceC1655406Tl);
    }

    @Override // com.ss.android.ugc.aweme.services.download.IDownloadVideoService
    public final void processJSEvent(String eventName, Map<String, ? extends Object> map) {
        String string;
        Pair pair;
        Object obj;
        final String str;
        final String str2;
        String string2;
        Object objFirstOrNull;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        C1G59.LJIILJJIL(C1339120kqJ.LIZIZ, "DownloadVideoService", "start processJSEvent preload video");
        if (map == null) {
            return;
        }
        Object objFirstOrNull2 = map.get("urlStruct");
        if (objFirstOrNull2 instanceof List) {
            objFirstOrNull2 = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) objFirstOrNull2);
        }
        if (objFirstOrNull2 == null) {
            return;
        }
        final Object obj2 = map.get("type");
        String string3 = null;
        try {
            if (objFirstOrNull2 instanceof Map) {
                Object obj3 = ((Map) objFirstOrNull2).get("uri");
                if (obj3 != null) {
                    string2 = obj3.toString();
                } else {
                    string2 = null;
                }
                Object obj4 = ((Map) objFirstOrNull2).get("url_list");
                if (obj4 instanceof List) {
                    objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) obj4);
                } else {
                    if (obj4 instanceof Object[]) {
                        objFirstOrNull = ArraysKt___ArraysKt.firstOrNull((Object[]) obj4);
                    }
                    pair = TuplesKt.to(string2, string3);
                }
                if (objFirstOrNull != null) {
                    string3 = objFirstOrNull.toString();
                }
                pair = TuplesKt.to(string2, string3);
            } else if (objFirstOrNull2 instanceof JSONObject) {
                Object objOpt = ((JSONObject) objFirstOrNull2).opt("uri");
                if (objOpt != null) {
                    string = objOpt.toString();
                } else {
                    string = null;
                }
                Object objOpt2 = ((JSONObject) objFirstOrNull2).opt("url_list");
                if ((objOpt2 instanceof JSONArray) && ((JSONArray) objOpt2).length() > 0 && (obj = ((JSONArray) objOpt2).get(0)) != null) {
                    string3 = obj.toString();
                }
                pair = TuplesKt.to(string, string3);
            } else {
                return;
            }
            if (pair == null || (str = (String) pair.getFirst()) == null || (str2 = (String) pair.getSecond()) == null) {
                return;
            }
            C1G59.LJIILJJIL(C1339120kqJ.LIZIZ, "DownloadVideoService", "processJSEvent preload video key:" + str + ", type:" + obj2 + ", url:" + str2);
            IDownloadVideoService.DefaultImpls.startDownload$default(this, str, str2, new DownloadVideoListener() { // from class: X.1DUo
                @Override // com.ss.android.ugc.aweme.services.download.DownloadVideoListener
                public final void onProgress(int i) {
                }

                @Override // com.ss.android.ugc.aweme.services.download.DownloadVideoListener
                public final void onCancel() {
                    C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("processJSEvent preload video onCancel key:");
                    sb.append(str);
                    sb.append(", type:");
                    sb.append(obj2);
                    sb.append(", url:");
                    sb.append(str2);
                    C1G59.LJIILJJIL(c1339120kqJ, "DownloadVideoService", StringBuilderCache.release(sb));
                }

                @Override // com.ss.android.ugc.aweme.services.download.DownloadVideoListener
                public final void onError(String errorMsg) {
                    Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
                    C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("processJSEvent preload video onError key:");
                    sb.append(str);
                    sb.append(", type:");
                    sb.append(obj2);
                    sb.append(", url:");
                    sb.append(str2);
                    sb.append(" errorMsg:");
                    sb.append(errorMsg);
                    C1G59.LJIILJJIL(c1339120kqJ, "DownloadVideoService", StringBuilderCache.release(sb));
                }

                @Override // com.ss.android.ugc.aweme.services.download.DownloadVideoListener
                public final void onSuccess(String localPath) {
                    Intrinsics.checkNotNullParameter(localPath, "localPath");
                    C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("processJSEvent preload video onSuccess key:");
                    sb.append(str);
                    sb.append(", type:");
                    sb.append(obj2);
                    sb.append(", url:");
                    sb.append(str2);
                    sb.append(" localPath:");
                    sb.append(localPath);
                    C1G59.LJIILJJIL(c1339120kqJ, "DownloadVideoService", StringBuilderCache.release(sb));
                }
            }, new DownloadMonitorData(false, true, -1), null, 16, null);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ext.dow10", "prjse", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.services.download.IDownloadVideoService
    public final void startDownload(String key, String url, DownloadVideoListener listener, DownloadMonitorData monitorData, DownloadCustomConfig downloadCustomConfig) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(monitorData, "monitorData");
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new AnonymousClass1(key, url, downloadCustomConfig, listener, monitorData, null), 2, null);
    }
}
