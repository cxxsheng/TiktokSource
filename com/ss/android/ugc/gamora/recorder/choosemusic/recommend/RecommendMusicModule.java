package com.ss.android.ugc.gamora.recorder.choosemusic.recommend;

import X.C0RGI;
import X.C0RGM;
import X.C0RGN;
import X.C1AOH;
import X.C1DWT;
import X.C1G59;
import X.C2268221DjV;
import Y.AActionS580S0100000_16;
import Y.AConsumerS103S0100000_16;
import Y.AFunctionS449S0100000_16;
import androidx.collection.RenamedLruCache;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.shortvideo.model.MusicModel;
import com.ss.android.ugc.gamora.recorder.choosemusic.recommend.RecommendMusic;
import com.ss.android.ugc.gamora.recorder.choosemusic.recommend.SimpleMusic;
import com.ss.android.ugc.tools.utils.FileUtils;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.BiFunction;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.subjects.ReplaySubject;
import java.io.File;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.ALambdaS489S0200000_16;
import kotlin.jvm.internal.ALambdaS48S1300000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.ALambdaS98S1200000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class RecommendMusicModule {
    public static final RecommendMusicModule LIZ = new RecommendMusicModule();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(845));
    public static final C0RGI LIZJ;
    public static Disposable LIZLLL;
    public static final RenamedLruCache<String, C0RGI> LJ;
    public static final RenamedLruCache<String, C0RGN> LJFF;
    public static final Lazy LJI;

    public static void LIZ() {
        Disposable disposable;
        Disposable disposable2 = LIZLLL;
        if (disposable2 != null && !disposable2.isDisposed() && (disposable = LIZLLL) != null) {
            disposable.dispose();
        }
        LIZLLL = null;
        LJ.evictAll();
        LJFF.evictAll();
    }

    static {
        C0RGI c0rgi = new C0RGI(null, null);
        c0rgi.LJ = false;
        LIZJ = c0rgi;
        LJ = new RenamedLruCache<>(60);
        LJFF = new RenamedLruCache<>(10);
        LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(846));
    }

    public static void LIZIZ(MusicModel musicModel, Function2 mobStruct) {
        Intrinsics.checkNotNullParameter(mobStruct, "mobStruct");
        if (musicModel != null) {
            RenamedLruCache<String, C0RGN> renamedLruCache = LJFF;
            String musicId = musicModel.getMusicId();
            Intrinsics.checkNotNullExpressionValue(musicId, "getMusicId(...)");
            C0RGN c0rgn = renamedLruCache.get(musicId);
            if (c0rgn != null) {
                mobStruct.invoke(Long.valueOf(c0rgn.LIZ), Boolean.valueOf(c0rgn.LIZIZ));
            }
        }
    }

    public static void LJ(C0RGI c0rgi, long j, boolean z) {
        Iterator<Music> it = c0rgi.LIZJ().iterator();
        while (it.hasNext()) {
            Music next = it.next();
            MusicModel musicModelConvertToMusicModel = next.convertToMusicModel();
            C1AOH c1aohLJLJLLL = C2268221DjV.LIZ().LJLJLLL();
            UrlModel url = musicModelConvertToMusicModel.getUrl();
            String musicId = musicModelConvertToMusicModel.getMusicId();
            Intrinsics.checkNotNullExpressionValue(musicId, "getMusicId(...)");
            String strLIZ = c1aohLJLJLLL.LIZ(url, musicId);
            String str = "";
            if (z && FileUtils.LIZJ(strLIZ) && new File(strLIZ).length() > 0) {
                RenamedLruCache<String, C0RGN> renamedLruCache = LJFF;
                String mid = next.getMid();
                if (mid != null) {
                    str = mid;
                }
                renamedLruCache.put(str, new C0RGN(j, true));
            } else {
                RenamedLruCache<String, C0RGN> renamedLruCache2 = LJFF;
                String mid2 = next.getMid();
                if (mid2 != null) {
                    str = mid2;
                }
                renamedLruCache2.put(str, new C0RGN(j, false));
            }
        }
    }

    public static void LIZJ(String str, String effectId, String resourceId, String str2, String contextInfo, Function1 onDownloadSuccess) {
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        Intrinsics.checkNotNullParameter(resourceId, "resourceId");
        Intrinsics.checkNotNullParameter(contextInfo, "contextInfo");
        Intrinsics.checkNotNullParameter(onDownloadSuccess, "onDownloadSuccess");
        C0RGM c0rgm = (C0RGM) LJI.getValue();
        c0rgm.getClass();
        c0rgm.LIZIZ();
        if (c0rgm.LIZIZ.get(effectId) != null) {
            C1DWT c1dwt = C1DWT.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("preload hint cache, effectId: ");
            sb.append(effectId);
            C1G59.LIZLLL(c1dwt, "RecommendMusicPreloadHelper", StringBuilderCache.release(sb));
            return;
        }
        C1DWT c1dwt2 = C1DWT.LIZIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("preload start recommend, effectId: ");
        sb2.append(effectId);
        C1G59.LIZLLL(c1dwt2, "RecommendMusicPreloadHelper", StringBuilderCache.release(sb2));
        c0rgm.LJ = System.currentTimeMillis();
        ReplaySubject replaySubjectCreate = ReplaySubject.create();
        Intrinsics.checkNotNullExpressionValue(replaySubjectCreate, "create(...)");
        c0rgm.LIZLLL = new Triple<>(effectId, replaySubjectCreate, c0rgm.LIZ.getRecommendMusic(effectId, resourceId, str2, str, 201, contextInfo).map(new AFunctionS449S0100000_16((Function1) new ALambdaS489S0200000_16(c0rgm, (C0RGM) onDownloadSuccess, (Function1<? super MusicModel, Unit>) 410), 14)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS103S0100000_16((Function1) new ALambdaS98S1200000_16(c0rgm, (C0RGM) effectId, (String) replaySubjectCreate, (ReplaySubject<C0RGI>) 40), 78), new AConsumerS103S0100000_16((Function1) new ALambdaS900S0100000_16(replaySubjectCreate, (ReplaySubject<C0RGI>) 1250), 78), new AActionS580S0100000_16(replaySubjectCreate, 3)));
    }

    public static void LIZLLL(String effectId, String resourceId, String str, String contextInfo, String musicId, Function1 onDownloadSuccess) {
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        Intrinsics.checkNotNullParameter(resourceId, "resourceId");
        Intrinsics.checkNotNullParameter(contextInfo, "contextInfo");
        Intrinsics.checkNotNullParameter(musicId, "musicId");
        Intrinsics.checkNotNullParameter(onDownloadSuccess, "onDownloadSuccess");
        C0RGM c0rgm = (C0RGM) LJI.getValue();
        c0rgm.getClass();
        c0rgm.LIZIZ();
        if (c0rgm.LIZIZ.get(effectId) != null) {
            C1DWT c1dwt = C1DWT.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("preload hint cache, effectId: ");
            sb.append(effectId);
            C1G59.LIZLLL(c1dwt, "RecommendMusicPreloadHelper", StringBuilderCache.release(sb));
            return;
        }
        C1G59.LIZLLL(C1DWT.LIZIZ, "RecommendMusicPreloadHelper", "preload start recommend and soft bind");
        c0rgm.LJ = System.currentTimeMillis();
        ReplaySubject replaySubjectCreate = ReplaySubject.create();
        Intrinsics.checkNotNullExpressionValue(replaySubjectCreate, "create(...)");
        c0rgm.LIZLLL = new Triple<>(effectId, replaySubjectCreate, Observable.zip(c0rgm.LIZ.getRecommendMusic(effectId, resourceId, str, null, 201, contextInfo).onErrorReturn(new AFunctionS449S0100000_16((Function1) AFLambdaS371S0000000_16.get$arr$(539), 14)).subscribeOn(Schedulers.io()), c0rgm.LIZ.queryMusic(musicId).onErrorReturn(new AFunctionS449S0100000_16((Function1) AFLambdaS371S0000000_16.get$arr$(540), 14)).subscribeOn(Schedulers.io()), new BiFunction() { // from class: X.0RGP
            @Override // io.reactivex.functions.BiFunction
            public final Object apply(Object obj, Object obj2) {
                RecommendMusic t1 = (RecommendMusic) obj;
                SimpleMusic t2 = (SimpleMusic) obj2;
                Intrinsics.checkNotNullParameter(t1, "t1");
                Intrinsics.checkNotNullParameter(t2, "t2");
                C0RGI c0rgi = new C0RGI(t1, t2);
                c0rgi.LIZJ = t1.getStatus_code();
                c0rgi.LIZLLL = t2.getStatus_code();
                return c0rgi;
            }
        }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS103S0100000_16((Function1) new ALambdaS48S1300000_16(c0rgm, (C0RGM) effectId, (String) replaySubjectCreate, (ReplaySubject<C0RGI>) onDownloadSuccess, (Function1<? super MusicModel, Unit>) 9), 78), new AConsumerS103S0100000_16((Function1) new ALambdaS900S0100000_16(replaySubjectCreate, (ReplaySubject<C0RGI>) 1251), 78), new AActionS580S0100000_16(replaySubjectCreate, 4)));
    }
}
