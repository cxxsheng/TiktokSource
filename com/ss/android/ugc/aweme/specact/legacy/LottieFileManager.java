package com.ss.android.ugc.aweme.specact.legacy;

import X.C1139920ff1;
import X.InterfaceC1139950ff4;
import Y.AFunctionS458S0100000_25;
import Y.AOSubscribeS368S0200000_25;
import android.content.Context;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.DigestUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.specact.legacy.LottieFileManager;
import com.ss.android.ugc.aweme.utils.FileUtils;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Predicate;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes19.dex */
public final class LottieFileManager {
    public static final /* synthetic */ int LJFF = 0;
    public final String LIZ;
    public final String LIZIZ;
    public final List<String> LIZJ;
    public final String LIZLLL;
    public int LJ;

    public final String LIZLLL() {
        if (this.LJ < this.LIZJ.size()) {
            return this.LIZJ.get(this.LJ);
        }
        throw new Exception("Array out of bound");
    }

    public final String LJI() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(LIZJ());
        sb.append(File.separator);
        sb.append(this.LIZLLL);
        return StringBuilderCache.release(sb);
    }

    public final String LJIIIIZZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(LJI());
        sb.append(File.separator);
        LIZLLL();
        sb.append(LJ(false));
        return StringBuilderCache.release(sb);
    }

    public final String LJIIIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(LJI());
        sb.append(File.separator);
        LIZLLL();
        sb.append(LJ(true));
        return StringBuilderCache.release(sb);
    }

    public final boolean LIZIZ() {
        File[] fileArrListFiles;
        File file = new File(LJIIIZ());
        File file2 = new File(LJIIIIZZ());
        String str = this.LIZLLL;
        if (!file.exists() || !file2.exists() || !file2.isDirectory() || (fileArrListFiles = file2.listFiles()) == null || fileArrListFiles.length == 0) {
            return false;
        }
        return LIZ(file, str);
    }

    public final String LIZJ() {
        String str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C1139920ff1.LIZ(this.LIZ));
        sb.append(File.separator);
        if (!TextUtils.isEmpty(this.LIZIZ)) {
            str = this.LIZIZ;
        } else {
            str = "default_activity";
        }
        sb.append(str);
        return StringBuilderCache.release(sb);
    }

    public final String LJ(boolean z) {
        String str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZLLL);
        if (z) {
            str = ".zip";
        } else {
            str = "";
        }
        sb.append(str);
        return StringBuilderCache.release(sb);
    }

    public final String LJII(String resourceName) {
        Intrinsics.checkNotNullParameter(resourceName, "resourceName");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(LJIIIIZZ());
        sb.append(File.separator);
        sb.append(resourceName);
        return StringBuilderCache.release(sb);
    }

    public static void LJIIL(String path) {
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("removeAllFilesAndDirectoriesUnderPath() called with: path = [");
        sb.append(path);
        sb.append(']');
        campaignLogger.d("newpendant", StringBuilderCache.release(sb));
        Intrinsics.checkNotNullParameter(path, "path");
        FileUtils.LJIIIZ(path);
    }

    public final InputStream LJFF(String resName) {
        Intrinsics.checkNotNullParameter(resName, "resName");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(resName);
        sb.append(".json");
        return new FileInputStream(new File(LJII(StringBuilderCache.release(sb))));
    }

    public static boolean LIZ(File file, String str) {
        if (!file.exists()) {
            return false;
        }
        if (((Boolean) FeedPendantMd5CheckIgnore.LIZ.getValue()).booleanValue()) {
            return true;
        }
        return TextUtils.equals(DigestUtils.md5Hex(file), str);
    }

    public final boolean LJIIJ(int i, String resName) {
        String str;
        Intrinsics.checkNotNullParameter(resName, "resName");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(resName);
        if (i != 0) {
            if (i != 1) {
                str = "";
            } else {
                str = ".mp4";
            }
        } else {
            str = ".json";
        }
        sb.append(str);
        return new File(LJII(StringBuilderCache.release(sb))).exists();
    }

    public final void LJIIJJI(Context context, final InterfaceC1139950ff4 interfaceC1139950ff4) {
        Intrinsics.checkNotNullParameter(context, "context");
        Observable observableRetry = Observable.create(new AOSubscribeS368S0200000_25(this, context, 2)).retry(new Predicate<Throwable>() { // from class: X.0ff3
            @Override // io.reactivex.functions.Predicate
            public final boolean test(Throwable t2) {
                Intrinsics.checkNotNullParameter(t2, "t");
                LottieFileManager lottieFileManager = this.a;
                if (lottieFileManager.LJ >= lottieFileManager.LIZJ.size() - 1) {
                    return false;
                }
                this.a.LJ++;
                return true;
            }
        });
        Intrinsics.checkNotNullExpressionValue(observableRetry, "retry(...)");
        observableRetry.flatMap(new AFunctionS458S0100000_25(new Function1<String, ObservableSource<? extends Integer>>() { // from class: com.ss.android.ugc.aweme.specact.legacy.LottieFileManager$processFileLoad$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ ObservableSource<? extends Integer> invoke(String str) {
                final String it = str;
                Intrinsics.checkNotNullParameter(it, "it");
                this.this$0.getClass();
                Observable observableCreate = Observable.create(new ObservableOnSubscribe() { // from class: X.02Hs
                    @Override // io.reactivex.ObservableOnSubscribe
                    public final void subscribe(ObservableEmitter<Integer> it2) {
                        Intrinsics.checkNotNullParameter(it2, "it");
                        try {
                            if (StringsKt__StringsJVMKt.endsWith$default(it, ".zip", false, 2, null)) {
                                String strSubstring = it.substring(0, StringsKt__StringsKt.lastIndexOf$default((CharSequence) it, ".zip", 0, false, 6, (Object) null));
                                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                                C0HQ2.LIZLLL(new File(it), new File(strSubstring));
                                it2.onNext(1);
                                return;
                            }
                            it2.onError(new Throwable("file Path not ended with .zip!"));
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.spe.leg.LottieFileManager$unzipFileObservable$1", "sub1", "java/lang/Exception", ProfileManager.VERSION);
                            it2.onError(e);
                        }
                    }
                });
                Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
                return observableCreate;
            }
        }, 14)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<Integer>() { // from class: X.0ff2
            @Override // io.reactivex.Observer
            public final void onSubscribe(Disposable d) {
                Intrinsics.checkNotNullParameter(d, "d");
            }

            @Override // io.reactivex.Observer
            public final void onComplete() {
                InterfaceC1139950ff4 interfaceC1139950ff42 = interfaceC1139950ff4;
                if (interfaceC1139950ff42 != null) {
                    interfaceC1139950ff42.onSuccess();
                }
            }

            @Override // io.reactivex.Observer
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                InterfaceC1139950ff4 interfaceC1139950ff42 = interfaceC1139950ff4;
                if (interfaceC1139950ff42 != null) {
                    interfaceC1139950ff42.onFail();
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
        });
    }

    public LottieFileManager(String tag, String relativePath, List<String> zipUrl, String md5) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(relativePath, "relativePath");
        Intrinsics.checkNotNullParameter(zipUrl, "zipUrl");
        Intrinsics.checkNotNullParameter(md5, "md5");
        this.LIZ = tag;
        this.LIZIZ = relativePath;
        this.LIZJ = zipUrl;
        this.LIZLLL = md5;
    }
}
