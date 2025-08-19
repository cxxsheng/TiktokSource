package com.ss.android.ugc.aweme.feed.share;

import X.C1DRP;
import X.C20726415wp;
import X.C21629519e6;
import X.C483580Ir3;
import X.C535980KtN;
import Y.AConsumerS99S0100000_12;
import Y.AFunctionS445S0100000_12;
import Y.AOSubscribeS24S2100000_12;
import Y.AOSubscribeS763S0100000_12;
import android.app.Activity;
import android.app.Application;
import android.content.Intent;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.DigestUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoUrlModel;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.tools.utils.FileAdapterUtils;
import com.ss.ugc.aweme.ImageUrlStruct;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.io.FilesKt;
import kotlin.io.FilesKt__UtilsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS425S0000000_12;
import kotlin.jvm.internal.ALambdaS485S0200000_12;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class DownloadImageAndMusicHelper {
    public final Activity LIZ;
    public final Aweme LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public C1DRP LJFF;
    public final String LJI;
    public Disposable LJII;
    public boolean LJIIIIZZ;

    public final void LIZ() {
        Disposable disposable;
        Disposable disposable2 = this.LJII;
        if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.LJII) != null) {
            disposable.dispose();
        }
        this.LJIIIIZZ = true;
    }

    public final Observable<String> LJ() {
        if (this.LJFF == null) {
            this.LJFF = new C1DRP(false, false, false, "image_download_page");
        }
        Observable<String> observableCreate = Observable.create(new AOSubscribeS763S0100000_12(this, 10));
        Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
        return observableCreate;
    }

    public final File LIZLLL(String path) {
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(path, "path");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VIDEO");
        sb.append(System.currentTimeMillis());
        sb.append(".mp4");
        String strRelease = StringBuilderCache.release(sb);
        File fileResolve = FilesKt__UtilsKt.resolve(new File(C483580Ir3.LIZ(this.LIZ.getApplication())), strRelease);
        File file = new File(path);
        if (FileAdapterUtils.LJIL()) {
            Application application = this.LIZ.getApplication();
            Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
            z = true;
            FileAdapterUtils.LJJ(application, file.getAbsolutePath(), strRelease, null, null, true);
        } else {
            z = true;
            try {
                FilesKt.copyTo$default(file, fileResolve, true, 0, 4, null);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.sha.dow41", "coptmedfi", "java/lang/Exception", ProfileManager.VERSION);
                CrashlyticsWrapper.logException(e);
            }
        }
        boolean z3 = true;
        if (fileResolve != null && fileResolve.exists() == z) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z2 || fileResolve.length() <= 0) {
            z3 = false;
        }
        if (z3) {
            Application application2 = this.LIZ.getApplication();
            String path2 = fileResolve.getPath();
            Intent intent = new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE");
            intent.setData(Uri.fromFile(new File(path2)));
            application2.sendBroadcast(intent);
        }
        return fileResolve;
    }

    public static Video LJFF(Video video, boolean z) {
        Video video2 = new Video();
        if (z) {
            video2.setWidth(OpenOptimizeTakePhotoMaxW.OPTION_W);
            video2.setHeight(OpenOptimizeTakePhotoMaxH.OPTION_H);
        }
        video2.setPlayAddrH265(video.getPlayAddrH265());
        video2.setPlayAddr(video.getPlayAddr());
        return video2;
    }

    public DownloadImageAndMusicHelper(Activity activity, Aweme aweme) {
        VideoUrlModel playAddrH264;
        String uri;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        this.LIZ = activity;
        this.LIZIZ = aweme;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(activity.getApplication()));
        sb.append(File.separator);
        sb.append("tempcanvas");
        this.LIZJ = StringBuilderCache.release(sb);
        this.LIZLLL = "tempdownload.jpg";
        this.LJ = "tempdown.mp4";
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("share_");
        StringBuilder sb3 = StringBuilderCache.get();
        Video video = aweme.getVideo();
        sb3.append((video == null || (playAddrH264 = video.getPlayAddrH264()) == null || (uri = playAddrH264.getUri()) == null) ? "" : uri);
        sb3.append(aweme.getAuthorUid());
        sb2.append(DigestUtils.md5Hex(StringBuilderCache.release(sb3)));
        this.LJI = StringBuilderCache.release(sb2);
    }

    public final void LIZJ(Function1<? super Float, Unit> progressCallback, Function2<? super Boolean, ? super String, Unit> nextAction) {
        List<String> list;
        ImageUrlStruct imageUrlStruct;
        Intrinsics.checkNotNullParameter(progressCallback, "progressCallback");
        Intrinsics.checkNotNullParameter(nextAction, "nextAction");
        ToolsLogUtil.i(C20726415wp.LIZIZ, "convertImageToVideo");
        this.LJIIIIZZ = false;
        List<ImageUrlStruct> list2 = this.LIZIZ.images;
        if (list2 != null && (imageUrlStruct = list2.get(0)) != null) {
            list = imageUrlStruct.urlList;
        } else {
            list = null;
        }
        Intrinsics.checkNotNull(list);
        String str = list.get(0);
        Intrinsics.checkNotNullExpressionValue(str, "get(...)");
        Observable observableCreate = Observable.create(new AOSubscribeS24S2100000_12(str, this, this.LIZLLL, 0));
        Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
        this.LJII = Observable.zip(observableCreate, LJ(), new C535980KtN((DownloadImageAndMusicHelper$convertImageToVideo$1) new Function2<String, String, Pair<? extends String, ? extends String>>() { // from class: com.ss.android.ugc.aweme.feed.share.DownloadImageAndMusicHelper$convertImageToVideo$1
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Pair<? extends String, ? extends String> invoke(String str2, String str3) {
                String path = str2;
                String list3 = str3;
                Intrinsics.checkNotNullParameter(path, "path");
                Intrinsics.checkNotNullParameter(list3, "list");
                return TuplesKt.to(path, list3);
            }
        })).observeOn(Schedulers.io()).flatMap(new AFunctionS445S0100000_12((Function1) new ALambdaS485S0200000_12(this, (DownloadImageAndMusicHelper) progressCallback, (Function1<? super Float, Unit>) 114), 11)).flatMap(new AFunctionS445S0100000_12((Function1) new ALambdaS485S0200000_12(this, (DownloadImageAndMusicHelper) progressCallback, (Function1<? super Float, Unit>) 115), 11)).subscribeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS99S0100000_12((Function1) new ALambdaS893S0100000_9(nextAction, (Function2<? super Aweme, ? super String, Unit>) 181), 36), new AConsumerS99S0100000_12((Function1) new ALambdaS886S0100000_2(nextAction, (Function2<? super String, Object, Unit>) 223), 36));
    }

    public final void LIZIZ(Observable<List<List<String>>> downloadObservable, Function1<? super Float, Unit> progressCallback, Function1<? super Boolean, Unit> nextAction) {
        Observable<String> observableJust;
        Intrinsics.checkNotNullParameter(downloadObservable, "downloadObservable");
        Intrinsics.checkNotNullParameter(progressCallback, "progressCallback");
        Intrinsics.checkNotNullParameter(nextAction, "nextAction");
        this.LJIIIIZZ = false;
        if (C21629519e6.LJJJJZI(this.LIZIZ) && this.LIZIZ.getMusic() != null) {
            observableJust = LJ();
        } else {
            observableJust = Observable.just("");
            Intrinsics.checkNotNullExpressionValue(observableJust, "just(...)");
        }
        this.LJII = Observable.zip(downloadObservable, observableJust, new C535980KtN(AFLambdaS425S0000000_12.get$arr$(9))).observeOn(Schedulers.io()).flatMap(new AFunctionS445S0100000_12((Function1) new ALambdaS485S0200000_12(this, (DownloadImageAndMusicHelper) progressCallback, (Function1<? super Float, Unit>) 112), 11)).flatMap(new AFunctionS445S0100000_12((Function1) new ALambdaS485S0200000_12(this, (DownloadImageAndMusicHelper) progressCallback, (Function1<? super Float, Unit>) 113), 11)).subscribeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS99S0100000_12((Function1) new ALambdaS893S0100000_9((Function1) nextAction, 179), 36), new AConsumerS99S0100000_12((Function1) new ALambdaS893S0100000_9((Function1) nextAction, 180), 36));
    }
}
