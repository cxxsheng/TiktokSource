package com.ss.android.ugc.aweme.ml.video.channel.utils;

import X.C21331418Td;
import android.graphics.Bitmap;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.common.executors.CallerThreadExecutor;
import com.facebook.common.references.CloseableReference;
import com.facebook.datasource.DataSource;
import com.facebook.imagepipeline.common.ImageDecodeOptions;
import com.facebook.imagepipeline.common.ImageDecodeOptionsBuilder;
import com.facebook.imagepipeline.common.Priority;
import com.facebook.imagepipeline.common.ResizeOptions;
import com.facebook.imagepipeline.core.ImagePipelineFactory;
import com.facebook.imagepipeline.datasource.BaseBitmapDataSubscriber;
import com.facebook.imagepipeline.image.CloseableImage;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.video.channel.abtest.MLChannelCacheCategoryOpt;
import com.ss.android.ugc.aweme.utils.Md5Utils;
import java.io.File;
import java.io.FileInputStream;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import kotlin.text.StringsKt___StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Deferred;

/* loaded from: classes32.dex */
public final class CoverUtil {
    public static volatile boolean LIZIZ;
    public static volatile boolean LIZJ;
    public static final CoverUtil LIZ = new CoverUtil();
    public static final HashSet<String> LIZLLL = new HashSet<>();
    public static final HashMap<String, Deferred<Bitmap>> LJ = new HashMap<>();
    public static final HashSet<String> LJFF = new HashSet<>();
    public static final HashSet<Bitmap> LJI = new HashSet<>();
    public static final Lazy LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(563));
    public static final HashSet<String> LJIIIIZZ = new HashSet<>();

    public static File LIZLLL() {
        return (File) LJII.getValue();
    }

    public static void LIZIZ() {
        if (!LIZJ) {
            LIZJ = true;
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new CoverUtil$clearDiskCacheWhenBindFirstData$1(null), 3, null);
        }
    }

    public static void LIZ() {
        try {
            if (!LIZIZ) {
                LIZIZ = true;
                C21331418Td.LIZIZ("清除bitmap目录:");
                Iterator<Bitmap> it = LJI.iterator();
                while (it.hasNext()) {
                    Bitmap next = it.next();
                    if (next != null && !next.isRecycled()) {
                        next.recycle();
                    }
                }
                LJI.clear();
                if (LIZLLL() != null) {
                    File fileLIZLLL = LIZLLL();
                    Intrinsics.checkNotNull(fileLIZLLL);
                    if (fileLIZLLL.exists()) {
                        File fileLIZLLL2 = LIZLLL();
                        Intrinsics.checkNotNull(fileLIZLLL2);
                        if (fileLIZLLL2.isDirectory()) {
                            File fileLIZLLL3 = LIZLLL();
                            Intrinsics.checkNotNull(fileLIZLLL3);
                            File[] fileArrListFiles = fileLIZLLL3.listFiles();
                            if (fileArrListFiles != null && fileArrListFiles.length != 0) {
                                Iterator it2 = ArrayIteratorKt.iterator(fileArrListFiles);
                                while (it2.hasNext()) {
                                    File file = (File) it2.next();
                                    if (file.isFile() && !LJFF.contains(file.getName())) {
                                        C21331418Td.LIZIZ("删除时间:" + System.currentTimeMillis() + ", 删除了: " + file.getName());
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                                    }
                                }
                            }
                        } else {
                            return;
                        }
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ml.vi.cha1.ut.CoverUtil", "clearDiskCacheBitmapDir", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public static boolean LJFF(List coverListData) throws NumberFormatException {
        Intrinsics.checkNotNullParameter(coverListData, "coverListData");
        try {
            if (LIZLLL() != null) {
                File fileLIZLLL = LIZLLL();
                Intrinsics.checkNotNull(fileLIZLLL);
                if (fileLIZLLL.exists()) {
                    File fileLIZLLL2 = LIZLLL();
                    Intrinsics.checkNotNull(fileLIZLLL2);
                    if (fileLIZLLL2.isDirectory()) {
                        HashSet hashSet = new HashSet();
                        Iterator it = coverListData.iterator();
                        while (it.hasNext()) {
                            String url = (String) it.next();
                            LIZ.getClass();
                            Intrinsics.checkNotNullParameter(url, "url");
                            String strHexDigest = Md5Utils.hexDigest(url);
                            Intrinsics.checkNotNullExpressionValue(strHexDigest, "hexDigest(...)");
                            hashSet.add(strHexDigest);
                        }
                        File fileLIZLLL3 = LIZLLL();
                        Intrinsics.checkNotNull(fileLIZLLL3);
                        File[] fileArrListFiles = fileLIZLLL3.listFiles();
                        if (fileArrListFiles != null && fileArrListFiles.length != 0) {
                            Iterator it2 = ArrayIteratorKt.iterator(fileArrListFiles);
                            while (it2.hasNext()) {
                                File file = (File) it2.next();
                                if (file.isFile()) {
                                    String name = file.getName();
                                    Intrinsics.checkNotNull(name);
                                    String strTakeLast = StringsKt___StringsKt.takeLast(name, 12);
                                    if (StringsKt__StringsJVMKt.startsWith$default(strTakeLast, "###", false, 2, null)) {
                                        String strSubstring = strTakeLast.substring(3);
                                        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                                        List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) strSubstring, new String[]{"_"}, false, 0, 6, (Object) null);
                                        int i = Integer.parseInt((String) listSplit$default.get(0));
                                        int i2 = Integer.parseInt((String) listSplit$default.get(1));
                                        String strDropLast = StringsKt___StringsKt.dropLast(name, 12);
                                        if (hashSet.contains(strDropLast)) {
                                            StringBuilder sb = StringBuilderCache.get();
                                            sb.append("可以加载bitmap进内存, url: ");
                                            sb.append(strDropLast);
                                            C21331418Td.LIZIZ(StringBuilderCache.release(sb));
                                            LIZLLL.add(strDropLast);
                                            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new CoverUtil$preloadDiskBitmapFilesToMemory$2(strDropLast, file, i, i2, name, null), 3, null);
                                        }
                                    }
                                }
                            }
                            return !LIZLLL.isEmpty();
                        }
                    }
                }
            }
            return false;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ml.vi.cha1.ut.CoverUtil", "preloadDiskBitmapFilesToMemory", "java/lang/Exception", ProfileManager.VERSION);
            LIZLLL.clear();
            return false;
        }
    }

    public static Bitmap LJ(File file, int i, int i2) {
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = null;
        Throwable th = null;
        bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = null;
        if (file != null && file.exists()) {
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                int iAvailable = fileInputStream.available();
                byte[] bArr = new byte[iAvailable];
                if (fileInputStream.read(bArr) != iAvailable) {
                    CloseableKt.closeFinally(fileInputStream, null);
                    return null;
                }
                CloseableKt.closeFinally(fileInputStream, null);
                bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(i, i2, Bitmap.Config.RGB_565);
                Intrinsics.checkNotNull(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.copyPixelsFromBuffer(ByteBuffer.wrap(bArr));
                if (MLChannelCacheCategoryOpt.LIZ().LJIILLIIL()) {
                    bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.prepareToDraw();
                }
            } finally {
            }
        }
        return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
    }

    public static void LIZJ(String url, Integer num, Integer num2, final Function1 function1) {
        Intrinsics.checkNotNullParameter(url, "url");
        try {
            ImageDecodeOptionsBuilder imageDecodeOptionsBuilder = new ImageDecodeOptionsBuilder();
            imageDecodeOptionsBuilder.setBitmapConfig(Bitmap.Config.RGB_565);
            imageDecodeOptionsBuilder.setPreDecodeFrameCount(1);
            imageDecodeOptionsBuilder.setDecodeAllFrames(false);
            ImageDecodeOptions imageDecodeOptions = new ImageDecodeOptions(imageDecodeOptionsBuilder);
            ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(Uri.parse(url));
            imageRequestBuilderNewBuilderWithSource.setCacheChoice(ImageRequest.CacheChoice.CUSTOM);
            imageRequestBuilderNewBuilderWithSource.setCustomCacheName("ml_first_feed_cache");
            imageRequestBuilderNewBuilderWithSource.setRequestPriority(Priority.MEDIUM);
            imageRequestBuilderNewBuilderWithSource.setImageDecodeOptions(imageDecodeOptions);
            LIZ.getClass();
            if (num == null || num.intValue() <= 0) {
                num = null;
            }
            if (num2 == null || num2.intValue() <= 0) {
                num2 = null;
            }
            if (num != null && num2 != null) {
                imageRequestBuilderNewBuilderWithSource.setResizeOptions(new ResizeOptions(num.intValue(), num2.intValue()));
            }
            final DataSource<CloseableReference<CloseableImage>> dataSourceFetchDecodedImage = ImagePipelineFactory.getInstance().getImagePipeline().fetchDecodedImage(imageRequestBuilderNewBuilderWithSource.build(), null);
            dataSourceFetchDecodedImage.subscribe(new BaseBitmapDataSubscriber() { // from class: X.0L3r
                public final void LIZ(Bitmap bitmap) {
                    Unit unit;
                    Function1<Bitmap, Unit> function12 = function1;
                    if (function12 == null) {
                        unit = null;
                    } else {
                        try {
                            function12.invoke(bitmap);
                            unit = Unit.INSTANCE;
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ml.vi.cha1.ut.CoverUtil$downloadImage$1$3$1", "ores", "java/lang/Throwable", ProfileManager.VERSION);
                            Result.m1866constructorimpl(ResultKt.createFailure(th));
                            return;
                        }
                    }
                    Result.m1866constructorimpl(unit);
                }

                @Override // com.facebook.datasource.BaseDataSubscriber
                public final void onFailureImpl(DataSource<CloseableReference<CloseableImage>> dataSource) {
                    try {
                        Boolean boolValueOf = null;
                        LIZ(null);
                        if (dataSource != null) {
                            boolValueOf = Boolean.valueOf(dataSource.close());
                        }
                        Result.m1866constructorimpl(boolValueOf);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ml.vi.cha1.ut.CoverUtil$downloadImage$1$3$1", "ofai1imp", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                }

                @Override // com.facebook.imagepipeline.datasource.BaseBitmapDataSubscriber
                public final void onNewResultImpl(Bitmap bitmap) {
                    Object objValueOf;
                    DataSource<CloseableReference<CloseableImage>> dataSource = dataSourceFetchDecodedImage;
                    try {
                        if (!dataSource.isFinished() || bitmap == null) {
                            LIZ(null);
                            objValueOf = Unit.INSTANCE;
                        } else {
                            LIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmap));
                            objValueOf = Boolean.valueOf(dataSource.close());
                        }
                        Result.m1866constructorimpl(objValueOf);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ml.vi.cha1.ut.CoverUtil$downloadImage$1$3$1", "oneresimp", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                }
            }, CallerThreadExecutor.getInstance());
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ml.vi.cha1.ut.CoverUtil", "dowim", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public static void LJI(Aweme aweme, String md5Name, String url, SmartImageView smartImageView, Integer num) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(md5Name, "md5Name");
        Intrinsics.checkNotNullParameter(url, "url");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new CoverUtil$readFileToBitmapIntoImageView$1(aweme, md5Name, url, num, smartImageView, null), 3, null);
    }
}
