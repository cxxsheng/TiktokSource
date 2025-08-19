package com.ss.android.ugc.aweme.tools.extract;

import X.C0TRS;
import X.C0TU4;
import X.C0TUA;
import Y.AActionS410S0200000_18;
import Y.AConsumerS105S0100000_18;
import android.app.Application;
import android.graphics.Bitmap;
import android.graphics.Rect;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.common.references.CloseableReference;
import com.facebook.datasource.DataSource;
import com.facebook.datasource.DataSubscriber;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.imagepipeline.image.CloseableAnimatedImage;
import com.facebook.imagepipeline.image.CloseableImage;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.ss.android.ugc.aweme.editSticker.model.InfoStickerModel;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.model.ExtractFramesModel;
import com.ss.android.ugc.aweme.tools.extract.ExtractFrameConfig;
import com.ss.android.ugc.aweme.tools.extract.InfiniCustomStickerExtractor;
import com.ss.android.ugc.tools.utils.FileAdapterUtils;
import com.ss.android.ugc.tools.utils.FileUtils;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS491S0200000_18;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes11.dex */
public final class InfiniCustomStickerExtractor extends C0TU4 {
    public final CreationData LJFF;
    public final String LJI;

    @Override // X.C0TU9
    public final String LIZ() {
        return "extract_custom_sticker";
    }

    @Override // X.C0TU4
    public final List<C0TRS> LIZIZ() {
        return null;
    }

    @Override // X.C0TU4
    public final void LJI(C0TUA listener) {
        List<StickerItemModel> list;
        final String str;
        File[] fileArrListFiles;
        File[] fileArrListFiles2;
        Intrinsics.checkNotNullParameter(listener, "listener");
        super.LJI(listener);
        final int i = 0;
        if (!C0TU4.LIZJ()) {
            listener.LIZ(false);
            LJII();
            LJFF();
            return;
        }
        if (!CreationReviewerExtKt.LLFFF(this.LJFF)) {
            listener.LIZ(false);
            LJII();
            LJFF();
            return;
        }
        try {
            ExtractFramesModel extractFramesModel = this.LJFF.getSafeData().getExtractFramesModel();
            if (extractFramesModel != null) {
                File file = new File(extractFramesModel.getExtractFramesDir());
                if (file.exists() && (fileArrListFiles2 = file.listFiles()) != null) {
                    ArrayList arrayList = new ArrayList(fileArrListFiles2.length);
                    for (File file2 : fileArrListFiles2) {
                        arrayList.add(file2.getAbsolutePath());
                    }
                    ArrayList arrayList2 = new ArrayList();
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        Object next = it.next();
                        String str2 = (String) next;
                        Intrinsics.checkNotNull(str2);
                        if (StringsKt__StringsKt.contains$default((CharSequence) str2, (CharSequence) "custom_sticker", false, 2, (Object) null)) {
                            arrayList2.add(next);
                        }
                    }
                    Iterator it2 = arrayList2.iterator();
                    while (it2.hasNext()) {
                        FileUtils.LJIJI((String) it2.next());
                    }
                }
            }
            Iterator<T> it3 = this.LJFF.getEditorData().getPackData().iterator();
            while (it3.hasNext()) {
                ExtractFramesModel extractFramesModel2 = ((InfiniPackData) it3.next()).getSecurityData().getExtractFramesModel();
                if (extractFramesModel2 != null) {
                    File file3 = new File(extractFramesModel2.getExtractFramesDir());
                    if (file3.exists() && (fileArrListFiles = file3.listFiles()) != null) {
                        ArrayList arrayList3 = new ArrayList(fileArrListFiles.length);
                        for (File file4 : fileArrListFiles) {
                            arrayList3.add(file4.getAbsolutePath());
                        }
                        ArrayList arrayList4 = new ArrayList();
                        Iterator it4 = arrayList3.iterator();
                        while (it4.hasNext()) {
                            Object next2 = it4.next();
                            String str3 = (String) next2;
                            Intrinsics.checkNotNull(str3);
                            if (StringsKt__StringsKt.contains$default((CharSequence) str3, (CharSequence) "custom_sticker", false, 2, (Object) null)) {
                                arrayList4.add(next2);
                            }
                        }
                        Iterator it5 = arrayList4.iterator();
                        while (it5.hasNext()) {
                            FileUtils.LJIJI((String) it5.next());
                        }
                    }
                }
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.ext3.inf157", "st", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        ArrayList arrayList5 = new ArrayList();
        for (Object obj : this.LJFF.getEditorData().getPackData()) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            InfoStickerModel infoStickerModel = ((InfiniPackData) obj).getStickerData().getInfoStickerModel();
            if (infoStickerModel != null && (list = infoStickerModel.stickers) != null) {
                for (StickerItemModel stickerItemModel : list) {
                    if (stickerItemModel.isImageSticker() && (str = stickerItemModel.path) != null) {
                        Observable observableCreate = Observable.create(new ObservableOnSubscribe() { // from class: X.0TVD
                            @Override // io.reactivex.ObservableOnSubscribe
                            public final void subscribe(final ObservableEmitter<C0TUL> emitter) {
                                Intrinsics.checkNotNullParameter(emitter, "emitter");
                                if (!FileUtils.LIZJ(str)) {
                                    emitter.onError(new IllegalStateException("File not exists"));
                                    return;
                                }
                                DataSource<CloseableReference<CloseableImage>> dataSourceFetchDecodedImage = Fresco.getImagePipeline().fetchDecodedImage(ImageRequestBuilder.newBuilderWithSource(FileAdapterUtils.LJII(str)).build(), this);
                                Intrinsics.checkNotNullExpressionValue(dataSourceFetchDecodedImage, "fetchDecodedImage(...)");
                                final InfiniCustomStickerExtractor infiniCustomStickerExtractor = this;
                                final int i3 = i;
                                final String str4 = str;
                                dataSourceFetchDecodedImage.subscribe(new DataSubscriber<CloseableReference<CloseableImage>>() { // from class: X.0yqm
                                    @Override // com.facebook.datasource.DataSubscriber
                                    public final void onProgressUpdate(DataSource<CloseableReference<CloseableImage>> dataSource) {
                                    }

                                    @Override // com.facebook.datasource.DataSubscriber
                                    public final void onCancellation(DataSource<CloseableReference<CloseableImage>> dataSource) {
                                        emitter.onError(new IllegalStateException("fetchDecodedImage Error"));
                                    }

                                    @Override // com.facebook.datasource.DataSubscriber
                                    public final void onFailure(DataSource<CloseableReference<CloseableImage>> dataSource) {
                                        emitter.onError(new IllegalStateException("fetchDecodedImage Error"));
                                    }

                                    @Override // com.facebook.datasource.DataSubscriber
                                    public final void onNewResult(DataSource<CloseableReference<CloseableImage>> dataSource) {
                                        CloseableReference<CloseableImage> result;
                                        CloseableImage closeableImage;
                                        int duration;
                                        Pair pair;
                                        int iMin;
                                        int iMin2;
                                        if (dataSource != null && (result = dataSource.getResult()) != null && (closeableImage = result.get()) != null) {
                                            InfiniCustomStickerExtractor infiniCustomStickerExtractor2 = infiniCustomStickerExtractor;
                                            ObservableEmitter<C0TUL> observableEmitter = emitter;
                                            int i4 = i3;
                                            String str5 = str4;
                                            boolean z = closeableImage instanceof CloseableAnimatedImage;
                                            int[] iArr = ExtractFrameConfig.LIZ;
                                            if (z) {
                                                CloseableAnimatedImage closeableAnimatedImage = (CloseableAnimatedImage) closeableImage;
                                                if (closeableAnimatedImage.getImageResult().getImage().getDuration() <= 0) {
                                                    duration = 1;
                                                } else {
                                                    duration = closeableAnimatedImage.getImageResult().getImage().getDuration();
                                                }
                                                int frameCount = closeableAnimatedImage.getImageResult().getImage().getFrameCount();
                                                int i5 = ((int) (frameCount / (duration / 1000))) * 2;
                                                int i6 = 0;
                                                while (i6 < frameCount) {
                                                    C1889890zAe c1889890zAe = new C1889890zAe(new C1877610yqq(), new C1889860zAb(new C1890190zB8(), closeableAnimatedImage.getImageResult(), new Rect(0, 0, closeableAnimatedImage.getWidth(), closeableAnimatedImage.getHeight())));
                                                    Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(closeableAnimatedImage.getWidth(), closeableAnimatedImage.getHeight(), Bitmap.Config.ARGB_8888);
                                                    Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
                                                    c1889890zAe.LIZ(i6, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                                                    int width = closeableAnimatedImage.getWidth();
                                                    int height = closeableAnimatedImage.getHeight();
                                                    int i7 = iArr[1];
                                                    infiniCustomStickerExtractor2.getClass();
                                                    if (width != 0 && height != 0) {
                                                        if (width > height) {
                                                            iMin2 = Math.min(width, i7);
                                                            iMin = (int) (((height * iMin2) * 1.0f) / width);
                                                        } else {
                                                            iMin = Math.min(height, i7);
                                                            iMin2 = (int) (((width * iMin) * 1.0f) / height);
                                                        }
                                                        pair = TuplesKt.to(Integer.valueOf(iMin2), Integer.valueOf(iMin));
                                                    } else {
                                                        pair = TuplesKt.to(Integer.valueOf(i7), Integer.valueOf(i7));
                                                    }
                                                    Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, ((Number) pair.getFirst()).intValue(), ((Number) pair.getSecond()).intValue(), false);
                                                    Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap, "createScaledBitmap(...)");
                                                    StringBuilder sb = StringBuilderCache.get();
                                                    sb.append(infiniCustomStickerExtractor2.LJI);
                                                    sb.append("extract-frame-custom_sticker-");
                                                    sb.append(System.currentTimeMillis());
                                                    sb.append('-');
                                                    sb.append(UUID.randomUUID());
                                                    sb.append(".jpg");
                                                    String strRelease = StringBuilderCache.release(sb);
                                                    C540660L2f.LJII(70, Bitmap.CompressFormat.JPEG, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap, new File(strRelease));
                                                    bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap.recycle();
                                                    bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.recycle();
                                                    i6 += i5;
                                                    observableEmitter.onNext(new C0TUL(strRelease, i4));
                                                }
                                                observableEmitter.onComplete();
                                                return;
                                            }
                                            infiniCustomStickerExtractor2.getClass();
                                            Bitmap bitmapLIZIZ = C540660L2f.LIZIZ(str5, iArr, Bitmap.Config.ARGB_4444);
                                            StringBuilder sb2 = StringBuilderCache.get();
                                            sb2.append(infiniCustomStickerExtractor2.LJI);
                                            sb2.append("extract-frame-custom_sticker-");
                                            sb2.append(System.currentTimeMillis());
                                            sb2.append('-');
                                            sb2.append(UUID.randomUUID());
                                            sb2.append(".jpg");
                                            String strRelease2 = StringBuilderCache.release(sb2);
                                            C540660L2f.LJII(70, Bitmap.CompressFormat.JPEG, bitmapLIZIZ, new File(strRelease2));
                                            observableEmitter.onNext(new C0TUL(strRelease2, i4));
                                            observableEmitter.onComplete();
                                        }
                                    }
                                }, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newCachedThreadPool());
                            }
                        });
                        Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
                        arrayList5.add(observableCreate);
                    }
                }
            }
            i = i2;
        }
        Observable.merge(arrayList5).subscribeOn(Schedulers.io()).subscribe(new AConsumerS105S0100000_18((Function1) new ALambdaS902S0100000_18(this, 431), 42), new AConsumerS105S0100000_18((Function1) new ALambdaS491S0200000_18(listener, this, 116), 42), new AActionS410S0200000_18(this, listener, 1));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniCustomStickerExtractor(Application application, CreationData data) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(data, "data");
        this.LJFF = data;
        String frameDir = this.LIZIZ.LIZIZ;
        this.LJI = frameDir;
        Intrinsics.checkNotNullExpressionValue(frameDir, "frameDir");
        String separator = File.separator;
        Intrinsics.checkNotNullExpressionValue(separator, "separator");
        if (!StringsKt__StringsJVMKt.endsWith$default(frameDir, separator, false, 2, null)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(frameDir);
            sb.append(separator);
            this.LJI = StringBuilderCache.release(sb);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(this.LJI);
        sb2.append("custom_sticker");
        String strRelease = StringBuilderCache.release(sb2);
        this.LJI = strRelease;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(strRelease);
        sb3.append(separator);
        String strRelease2 = StringBuilderCache.release(sb3);
        this.LJI = strRelease2;
        new File(strRelease2).mkdirs();
    }
}
