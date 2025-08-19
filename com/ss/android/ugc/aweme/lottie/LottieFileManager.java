package com.ss.android.ugc.aweme.lottie;

import X.C0BN2;
import X.C0UZN;
import X.C1139670fec;
import X.C1139680fed;
import X.C1139690fee;
import X.C605902Hu;
import Y.AConsumerS112S0100000_25;
import Y.AFunctionS458S0100000_25;
import Y.AOSubscribeS368S0200000_25;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import bolts.Task;
import com.GlobalProxyLancet;
import com.airbnb.lottie.ImageAssetDelegateOpt;
import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.LottieImageAsset;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.DigestUtils;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.socialbase.downloader.downloader.Downloader;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.lottie.LottieFileManager;
import com.ss.android.ugc.aweme.video.FileHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS10S1200100_25;
import kotlin.jvm.internal.ALambdaS150S1100000_25;
import kotlin.jvm.internal.ALambdaS1S3300000_4;
import kotlin.jvm.internal.ALambdaS86S1200000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes19.dex */
public final class LottieFileManager {
    public static final ConcurrentHashMap<Integer, Set<Disposable>> LIZLLL = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<Integer, Set<Integer>> LJ = new ConcurrentHashMap<>();
    public static final C0BN2 LJFF = new ByteXGenericLifecycleObserver() { // from class: X.0BN2
        @Override // androidx.lifecycle.LifecycleEventObserver
        public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
            if (event == Lifecycle.Event.ON_DESTROY) {
                onDestroy(lifecycleOwner);
            }
        }

        @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
        public final void onDestroy(LifecycleOwner owner) {
            Integer numValueOf;
            Intrinsics.checkNotNullParameter(owner, "owner");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onDestroy, owner=");
            sb.append(owner);
            sb.append(", disposeSize=");
            ConcurrentHashMap<Integer, Set<Disposable>> concurrentHashMap = LottieFileManager.LIZLLL;
            Set<Disposable> set = concurrentHashMap.get(Integer.valueOf(owner.hashCode()));
            Integer numValueOf2 = null;
            if (set != null) {
                numValueOf = Integer.valueOf(set.size());
            } else {
                numValueOf = null;
            }
            sb.append(numValueOf);
            sb.append(", downloadSize=");
            Set<Integer> set2 = LottieFileManager.LJ.get(Integer.valueOf(owner.hashCode()));
            if (set2 != null) {
                numValueOf2 = Integer.valueOf(set2.size());
            }
            sb.append(numValueOf2);
            ALog.i("LottieFileManager", StringBuilderCache.release(sb));
            int iHashCode = owner.hashCode();
            Set<Disposable> set3 = concurrentHashMap.get(Integer.valueOf(iHashCode));
            if (set3 != null) {
                Iterator<T> it = set3.iterator();
                while (it.hasNext()) {
                    ((Disposable) it.next()).dispose();
                }
            }
            LottieFileManager.LIZLLL.remove(Integer.valueOf(iHashCode));
            int iHashCode2 = owner.hashCode();
            Downloader downloader = Downloader.getInstance(AppContextManager.INSTANCE.getApplicationContext());
            Set<Integer> set4 = LottieFileManager.LJ.get(Integer.valueOf(iHashCode2));
            if (set4 != null) {
                Iterator<T> it2 = set4.iterator();
                while (it2.hasNext()) {
                    downloader.cancel(((Number) it2.next()).intValue());
                }
            }
            LottieFileManager.LJ.remove(Integer.valueOf(iHashCode2));
        }
    };
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    public static boolean LJIIIIZZ() {
        return Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper());
    }

    public final String LJI() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C1139670fec.LIZ(this.LIZ));
        sb.append(File.separator);
        sb.append(LJ(false));
        return StringBuilderCache.release(sb);
    }

    public final String LJII() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C1139670fec.LIZ(this.LIZ));
        sb.append(File.separator);
        sb.append(LJ(true));
        return StringBuilderCache.release(sb);
    }

    public static void LJIIL(final Runnable runnable) {
        if (LJIIIIZZ()) {
            runnable.run();
        } else {
            Task.call(new Callable() { // from class: X.01cr
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    runnable.run();
                    return Unit.INSTANCE;
                }
            }, Task.UI_THREAD_EXECUTOR);
        }
    }

    public final String LJ(boolean z) {
        String str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZJ);
        if (z) {
            str = ".zip";
        } else {
            str = "";
        }
        sb.append(str);
        return StringBuilderCache.release(sb);
    }

    public final String LJFF(String str) {
        if (!StringsKt__StringsJVMKt.endsWith$default(str, ".json", false, 2, null)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(".json");
            str = StringBuilderCache.release(sb);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(LJI());
        sb2.append(File.separator);
        sb2.append(str);
        return StringBuilderCache.release(sb2);
    }

    public final void LJIIJJI(final Function1<? super Boolean, Unit> function1) {
        try {
            FileHelper.LJIJI(LJI());
            Observable observableCreate = Observable.create(new C605902Hu(LJII()));
            Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
            observableCreate.subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<Integer>() { // from class: X.08Cd
                @Override // io.reactivex.Observer
                public final void onSubscribe(Disposable d) {
                    Intrinsics.checkNotNullParameter(d, "d");
                }

                @Override // io.reactivex.Observer
                public final void onComplete() {
                    Function1<Boolean, Unit> function12 = function1;
                    if (function12 != null) {
                        function12.invoke(Boolean.TRUE);
                    }
                }

                @Override // io.reactivex.Observer
                public final void onNext(Integer num) {
                    if (num.intValue() > 0) {
                        onComplete();
                    } else {
                        onError(new Throwable("UNKNOWN EXCEPTIION"));
                    }
                }

                @Override // io.reactivex.Observer
                public final void onError(Throwable e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    Function1<Boolean, Unit> function12 = function1;
                    if (function12 != null) {
                        function12.invoke(Boolean.FALSE);
                    }
                    String str = this.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("reUnzipLottieFile failed, e=");
                    sb.append(e);
                    ALog.e(str, StringBuilderCache.release(sb));
                }
            });
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lot.lot11", "reunzlotfi", "java/lang/Exception", ProfileManager.VERSION);
            String str = this.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("reUnzipLottieFile failed, e=");
            sb.append(e);
            ALog.e(str, StringBuilderCache.release(sb));
            function1.invoke(Boolean.FALSE);
        }
    }

    public final void LJIIJ(Context context, Function1<? super Boolean, Unit> function1) {
        Intrinsics.checkNotNullParameter(context, "context");
        String strLIZ = C1139680fed.LIZ(this.LIZ, this.LIZIZ, this.LIZJ, "", true);
        LIZLLL(context, strLIZ, new ALambdaS150S1100000_25(strLIZ, (String) function1, (Function1<? super Boolean, Unit>) 6));
    }

    public final boolean LIZ(File file, String str) {
        if (!file.exists()) {
            return false;
        }
        String str2 = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkZipDigest");
        sb.append(DigestUtils.md5Hex(file));
        sb.append(' ');
        sb.append(str);
        ALog.i(str2, StringBuilderCache.release(sb));
        return TextUtils.equals(DigestUtils.md5Hex(file), str);
    }

    public LottieFileManager(String tag, String zipUrl, String md5) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(zipUrl, "zipUrl");
        Intrinsics.checkNotNullParameter(md5, "md5");
        this.LIZ = tag;
        this.LIZIZ = zipUrl;
        this.LIZJ = md5;
    }

    public final void LIZLLL(final Context context, final String sessionId, final Function1 function1) {
        File[] fileArrListFiles;
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (this.LIZIZ.length() > 0 && this.LIZJ.length() > 0) {
            File file = new File(LJII());
            File file2 = new File(LJI());
            String str = this.LIZJ;
            if (file.exists() && file2.exists() && file2.isDirectory() && (fileArrListFiles = file2.listFiles()) != null && fileArrListFiles.length != 0 && LIZ(file, str)) {
                ALog.i(this.LIZ, "downloadLottieFile success: file already exist");
                long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                Intrinsics.checkNotNullParameter(sessionId, "sessionId");
                ConcurrentHashMap<String, C1139690fee> concurrentHashMap = C1139680fed.LIZ;
                C1139690fee c1139690fee = concurrentHashMap.get(sessionId);
                if (c1139690fee != null) {
                    c1139690fee.LJIIJ = jElapsedRealtime2;
                }
                C1139690fee c1139690fee2 = concurrentHashMap.get(sessionId);
                if (c1139690fee2 != null) {
                    c1139690fee2.LJII = 1;
                }
                function1.invoke(Boolean.TRUE);
                C0UZN.LIZ(this.LIZJ, true);
                return;
            }
            Observable observableCreate = Observable.create(new AOSubscribeS368S0200000_25(this, context, 1));
            Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
            observableCreate.flatMap(new AFunctionS458S0100000_25(new Function1<String, ObservableSource<? extends Integer>>() { // from class: com.ss.android.ugc.aweme.lottie.LottieFileManager$downloadAndUnzip$1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ ObservableSource<? extends Integer> invoke(String str2) {
                    String it = str2;
                    Intrinsics.checkNotNullParameter(it, "it");
                    this.this$0.getClass();
                    Observable observableCreate2 = Observable.create(new C605902Hu(it));
                    Intrinsics.checkNotNullExpressionValue(observableCreate2, "create(...)");
                    return observableCreate2;
                }
            }, 8)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<Integer>() { // from class: X.0feb
                @Override // io.reactivex.Observer
                public final void onComplete() {
                    ALog.i(this.a.LIZ, "download and unzip success");
                    String sessionId2 = sessionId;
                    long jElapsedRealtime3 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                    Intrinsics.checkNotNullParameter(sessionId2, "sessionId");
                    ConcurrentHashMap<String, C1139690fee> concurrentHashMap2 = C1139680fed.LIZ;
                    C1139690fee c1139690fee3 = concurrentHashMap2.get(sessionId2);
                    if (c1139690fee3 != null) {
                        c1139690fee3.LJIIJ = jElapsedRealtime3;
                    }
                    C1139690fee c1139690fee4 = concurrentHashMap2.get(sessionId2);
                    if (c1139690fee4 != null) {
                        c1139690fee4.LJII = 0;
                    }
                    Function1<Boolean, Unit> function12 = function1;
                    if (function12 != null) {
                        function12.invoke(Boolean.TRUE);
                    }
                    C0UZN.LIZ(this.a.LIZJ, true);
                }

                @Override // io.reactivex.Observer
                public final void onNext(Integer num) {
                    if (num.intValue() > 0) {
                        onComplete();
                    } else {
                        onError(new Throwable("UNKNOWN EXCEPTIION"));
                    }
                }

                @Override // io.reactivex.Observer
                public final void onSubscribe(final Disposable d) {
                    Intrinsics.checkNotNullParameter(d, "d");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("downloadFile, onSubscribe, isMainThread=");
                    this.a.getClass();
                    sb.append(LottieFileManager.LJIIIIZZ());
                    sb.append(", context=");
                    sb.append(context);
                    ALog.i("LottieFileManager", StringBuilderCache.release(sb));
                    LottieFileManager lottieFileManager = this.a;
                    final Context context2 = context;
                    Runnable runnable = new Runnable() { // from class: X.0BN3
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            Context context3 = context2;
                            if (context3 instanceof LifecycleOwner) {
                                int iHashCode = context3.hashCode();
                                ConcurrentHashMap<Integer, Set<Disposable>> concurrentHashMap2 = LottieFileManager.LIZLLL;
                                if (concurrentHashMap2.get(Integer.valueOf(iHashCode)) == null) {
                                    concurrentHashMap2.put(Integer.valueOf(iHashCode), new LinkedHashSet());
                                }
                                Set<Disposable> set = concurrentHashMap2.get(Integer.valueOf(iHashCode));
                                if (set != null) {
                                    set.add(d);
                                }
                                ((LifecycleOwner) context2).getLifecycle().addObserver(LottieFileManager.LJFF);
                            }
                        }
                    };
                    lottieFileManager.getClass();
                    LottieFileManager.LJIIL(runnable);
                }

                @Override // io.reactivex.Observer
                public final void onError(Throwable e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    String str2 = this.a.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("downloadAndUnzipLottieFile failed, e=");
                    sb.append(e);
                    ALog.e(str2, StringBuilderCache.release(sb));
                    String str3 = sessionId;
                    String str4 = C1139680fed.LJIILL;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("download fail: e=");
                    sb2.append(e.getMessage());
                    C1139680fed.LIZJ(str3, str4, StringBuilderCache.release(sb2));
                    Function1<Boolean, Unit> function12 = function1;
                    if (function12 != null) {
                        function12.invoke(Boolean.FALSE);
                    }
                    C0UZN.LIZ(this.a.LIZJ, false);
                }
            });
            return;
        }
        String str2 = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("downloadLottieFile failed: invalid params, zipUrl=");
        sb.append(this.LIZIZ);
        sb.append(", md5=");
        sb.append(this.LIZJ);
        ALog.i(str2, StringBuilderCache.release(sb));
        C1139680fed.LIZJ(sessionId, C1139680fed.LJIILL, "invalid res");
        function1.invoke(Boolean.FALSE);
    }

    public final void LIZIZ(Context context, LottieAnimationView lottieView, String jsonFileName, String cacheKey, Function1<? super Boolean, Unit> function1) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(lottieView, "lottieView");
        Intrinsics.checkNotNullParameter(jsonFileName, "jsonFileName");
        Intrinsics.checkNotNullParameter(cacheKey, "cacheKey");
        LIZJ(context, lottieView, jsonFileName, cacheKey, function1);
    }

    public final void LIZJ(Context context, Object obj, String str, String str2, Function1<? super Boolean, Unit> function1) {
        String strLIZ = C1139680fed.LIZ(this.LIZ, this.LIZIZ, this.LIZJ, str, false);
        LIZLLL(context, strLIZ, new ALambdaS1S3300000_4(this, strLIZ, obj, str, str2, function1, 0));
    }

    /* JADX WARN: Not initialized variable reg: 10, insn: 0x00d4: IF  (r10 I:??[int, boolean, OBJECT, ARRAY, byte, short, char]) == (0 ??[int, boolean, OBJECT, ARRAY, byte, short, char])  -> B:20:? (LINE:101056724), block:B:15:0x00d4 */
    /* JADX WARN: Not initialized variable reg: 5, insn: 0x00a6: IGET (r2 I:java.lang.String) = (r5 I:com.ss.android.ugc.aweme.lottie.LottieFileManager) (LINE:101056678) com.ss.android.ugc.aweme.lottie.LottieFileManager.LIZ java.lang.String, block:B:14:0x009b */
    /* JADX WARN: Not initialized variable reg: 6, insn: 0x00d1: INVOKE (r6 I:java.lang.String), (r2 I:java.lang.String), (r0 I:java.lang.String) STATIC call: X.0fed.LIZJ(java.lang.String, java.lang.String, java.lang.String):void A[MD:(java.lang.String, java.lang.String, java.lang.String):void (m)] (LINE:101056721), block:B:14:0x009b */
    /* JADX WARN: Type inference failed for: r15v0, types: [X.0feh] */
    /* JADX WARN: Type inference failed for: r5v0, types: [com.ss.android.ugc.aweme.lottie.LottieFileManager] */
    public final void LJIIIZ(String str, final Object obj, final String str2, final String str3, boolean z, Function1<? super Boolean, Unit> function1) {
        ?? r5;
        String strLIZJ;
        Function1 function12;
        try {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            String strLJFF = LJFF(str2);
            File file = new File(strLJFF);
            String str4 = this.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("loadLottieInner jsonFilePath");
            sb.append(strLJFF);
            ALog.i(str4, StringBuilderCache.release(sb));
            if (file.exists()) {
                final ?? r15 = new ImageAssetDelegateOpt() { // from class: X.0feh
                    @Override // com.airbnb.lottie.ImageAssetDelegateOpt
                    public final boolean forbidBitmapCopy() {
                        return true;
                    }

                    @Override // com.airbnb.lottie.ImageAssetDelegate
                    public final Bitmap fetchBitmap(LottieImageAsset lottieImageAsset) {
                        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile = null;
                        if (lottieImageAsset != null) {
                            BitmapFactory.Options options = new BitmapFactory.Options();
                            options.inScaled = true;
                            options.inDensity = UIUtils.getDpi(AppContextManager.INSTANCE.getApplicationContext());
                            try {
                                bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(this.a.LJI() + File.separator + lottieImageAsset.getDirName() + lottieImageAsset.getFileName(), options);
                                return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile;
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lot.LottieFileManager$getLoadLottieOb$delegate$1", "fetbit", "java/lang/Exception", ProfileManager.VERSION);
                                ALog.e(this.a.LIZ, "fetchBitmap failed: e=" + e);
                            }
                        }
                        return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile;
                    }
                };
                Observable observableCreate = Observable.create(new ObservableOnSubscribe() { // from class: com.ss.android.ugc.aweme.lottie.LottieFileManager$getLoadLottieOb$1
                    /* JADX WARN: Removed duplicated region for block: B:10:0x0041  */
                    /* JADX WARN: Removed duplicated region for block: B:8:0x0019  */
                    @Override // io.reactivex.ObservableOnSubscribe
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void subscribe(final io.reactivex.ObservableEmitter<java.lang.String> r8) {
                        /*
                            Method dump skipped, instructions count: 277
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.lottie.LottieFileManager$getLoadLottieOb$1.subscribe(io.reactivex.ObservableEmitter):void");
                    }
                });
                Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
                observableCreate.observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS112S0100000_25((Function1) new ALambdaS10S1200100_25(this, (LottieFileManager) str, (String) jElapsedRealtime, (long) function1, (Function1<? super Boolean, Unit>) 0), 87), new AConsumerS112S0100000_25((Function1) new ALambdaS86S1200000_4(this, (LottieFileManager) str, (String) function1, (Function1<? super Boolean, Unit>) 5), 87));
                return;
            }
            if (z) {
                LJIIJJI(new ALambdaS1S3300000_4(this, str, obj, str2, str3, function1, 1));
                return;
            }
            ALog.i(this.LIZ, "loadLottieInner failed: lottie file doesn't exist, retry=false");
            C1139680fed.LIZJ(str, C1139680fed.LJIILLIIL, "load fail: json file miss");
            if (function1 != null) {
                function1.invoke(Boolean.FALSE);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lot.lot11", "lolotinn", "java/lang/Exception", ProfileManager.VERSION);
            String str5 = r5.LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("loadLottieInner failed: e=");
            sb2.append(e);
            ALog.e(str5, StringBuilderCache.release(sb2));
            String str6 = C1139680fed.LJIILLIIL;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("load fail: e=");
            sb3.append(e.getMessage());
            C1139680fed.LIZJ(strLIZJ, str6, StringBuilderCache.release(sb3));
            if (function12 != null) {
                function12.invoke(Boolean.FALSE);
            }
        }
    }
}
