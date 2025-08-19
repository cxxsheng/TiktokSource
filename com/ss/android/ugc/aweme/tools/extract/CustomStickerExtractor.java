package com.ss.android.ugc.aweme.tools.extract;

import X.C0TRS;
import X.C0TU4;
import X.C0TUA;
import X.C1G59;
import X.C418520GMl;
import X.C540660L2f;
import Y.AActionS410S0200000_18;
import Y.AConsumerS105S0100000_18;
import Y.AOSubscribeS367S0200000_18;
import android.app.Application;
import android.graphics.Bitmap;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.aweme.images.ImageEditBean;
import com.ss.android.ugc.aweme.images.ImageStickerItemModel;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.model.ExtractFramesModel;
import com.ss.android.ugc.aweme.shortvideo.model.FrameItem;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.tools.utils.FileUtils;
import io.reactivex.Observable;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS375S0000000_18;
import kotlin.jvm.internal.ALambdaS491S0200000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes11.dex */
public final class CustomStickerExtractor extends C0TU4 {
    public final VideoPublishEditModel LJFF;
    public final String LJI;

    @Override // X.C0TU9
    public final String LIZ() {
        return "extract_custom_sticker";
    }

    @Override // X.C0TU4
    public final List<C0TRS> LIZIZ() {
        return null;
    }

    public final String LJIIIIZZ(String str) {
        Bitmap bitmapLIZIZ = C540660L2f.LIZIZ(str, ExtractFrameConfig.LIZ, Bitmap.Config.ARGB_4444);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LJI);
        sb.append("extract-frame-custom_sticker-");
        sb.append(System.currentTimeMillis());
        sb.append(".jpg");
        String strRelease = StringBuilderCache.release(sb);
        C540660L2f.LJII(70, Bitmap.CompressFormat.JPEG, bitmapLIZIZ, new File(strRelease));
        return strRelease;
    }

    @Override // X.C0TU4
    public final void LJI(C0TUA listener) {
        File[] fileArrListFiles;
        String extractFramesDir;
        Intrinsics.checkNotNullParameter(listener, "listener");
        super.LJI(listener);
        if (!C0TU4.LIZJ()) {
            listener.LIZ(false);
            LJII();
            LJFF();
            return;
        }
        int i = 11;
        Unit unit = null;
        if (this.LJFF.isImageEditMode()) {
            ArrayList arrayList = new ArrayList();
            try {
                int i2 = 0;
                for (Object obj : this.LJFF.getImageAlbumData().getImageAlbumItems()) {
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    ArrayList<ImageStickerItemModel> stickers = ((ImageEditBean) obj).getStickerInfo().getStickers();
                    ArrayList arrayList2 = new ArrayList();
                    Iterator<ImageStickerItemModel> it = stickers.iterator();
                    while (it.hasNext()) {
                        ImageStickerItemModel next = it.next();
                        if (next.getType() == i) {
                            arrayList2.add(next);
                        }
                    }
                    Iterator it2 = arrayList2.iterator();
                    while (it2.hasNext()) {
                        ImageStickerItemModel imageStickerItemModel = (ImageStickerItemModel) it2.next();
                        if (imageStickerItemModel.getFilePath() != null && new File(imageStickerItemModel.getFilePath()).exists()) {
                            String filePath = imageStickerItemModel.getFilePath();
                            Intrinsics.checkNotNull(filePath);
                            arrayList.add(new FrameItem(LJIIIIZZ(filePath), 2, i2, false, null, null));
                        } else {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("CustomStickerExtractor source image is not exist path:");
                            sb.append(imageStickerItemModel.getFilePath());
                            String strRelease = StringBuilderCache.release(sb);
                            Throwable th = new Throwable();
                            CreativeMonitorExperiment creativeMonitorExperiment = CreativeMonitorExperiment.LIZ;
                            EnsureManager.ensureNotReachHere(th, strRelease);
                            C1G59.LJI(C418520GMl.LIZIZ, strRelease);
                        }
                        i = 11;
                    }
                    i2 = i3;
                }
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.t.ext3.cus23", "stimext7", "java/lang/Throwable", ProfileManager.VERSION);
                C1G59.LJIIIZ(C418520GMl.LIZIZ, th2);
                listener.LIZ(false);
                LJII();
                LJFF();
            }
            if (arrayList.isEmpty()) {
                C1G59.LIZJ(C418520GMl.LIZIZ, "CustomStickerExtractor empty custom image sticker");
                listener.LIZ(false);
                LJII();
                LJFF();
            }
            ExtractFramesModel extractFramesModel = this.LJFF.extractFramesModel;
            if (extractFramesModel != null && (extractFramesDir = extractFramesModel.getExtractFramesDir()) != null && extractFramesDir.length() > 0) {
                String extractFramesDir2 = this.LJFF.extractFramesModel.getExtractFramesDir();
                String separator = File.separator;
                Intrinsics.checkNotNullExpressionValue(separator, "separator");
                if (!StringsKt__StringsJVMKt.endsWith$default(extractFramesDir2, separator, false, 2, null)) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(extractFramesDir2);
                    sb2.append(separator);
                    extractFramesDir2 = StringBuilderCache.release(sb2);
                }
                Iterator it3 = arrayList.iterator();
                while (it3.hasNext()) {
                    FrameItem frameItem = (FrameItem) it3.next();
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(extractFramesDir2);
                    sb3.append(new File(frameItem.getPath()).getName());
                    String strRelease2 = StringBuilderCache.release(sb3);
                    FileUtils.LJFF(frameItem.getPath(), strRelease2);
                    this.LJFF.extractFramesModel.addFrameAtLastSegment(frameItem.copy(strRelease2, frameItem.type, frameItem.index, frameItem.isCropped, frameItem.cropInfo, frameItem.rotate));
                }
                FileUtils.LJIJ(this.LJI);
                FileUtils.LJIJI(this.LJI);
            } else {
                C1G59.LJI(C418520GMl.LIZIZ, "CustomStickerExtractor videoPublishEditModel.extractFramesModel?.extractFramesDir is Empty");
            }
            listener.LIZ(true);
            LJII();
            LJFF();
            return;
        }
        if (!this.LJFF.hasImageStickers()) {
            listener.LIZ(false);
            LJII();
            LJFF();
            return;
        }
        try {
            File file = new File(this.LJFF.extractFramesModel.getExtractFramesDir());
            if (file.exists() && (fileArrListFiles = file.listFiles()) != null) {
                ArrayList arrayList3 = new ArrayList(fileArrListFiles.length);
                for (File file2 : fileArrListFiles) {
                    arrayList3.add(file2.getAbsolutePath());
                }
                ArrayList arrayList4 = new ArrayList();
                Iterator it4 = arrayList3.iterator();
                while (it4.hasNext()) {
                    Object next2 = it4.next();
                    String str = (String) next2;
                    Intrinsics.checkNotNull(str);
                    if (StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "custom_sticker", false, 2, (Object) null)) {
                        arrayList4.add(next2);
                    }
                }
                Iterator it5 = arrayList4.iterator();
                while (it5.hasNext()) {
                    FileUtils.LJIJI((String) it5.next());
                }
                unit = Unit.INSTANCE;
            }
            Result.m1866constructorimpl(unit);
        } catch (Throwable th3) {
            CatcherTrace.reportThrowable(th3, "c.s.a.u.aw.t.ext3.cus23", "st", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th3));
        }
        List<StickerItemModel> list = this.LJFF.infoStickerModel.stickers;
        Intrinsics.checkNotNull(list);
        ArrayList arrayList5 = new ArrayList();
        ArrayList arrayList6 = new ArrayList();
        for (Object obj2 : list) {
            if (((StickerItemModel) obj2).type == 11) {
                arrayList6.add(obj2);
            }
        }
        Iterator it6 = arrayList6.iterator();
        while (it6.hasNext()) {
            StickerItemModel sticker = (StickerItemModel) it6.next();
            Intrinsics.checkNotNullParameter(sticker, "sticker");
            Observable observableCreate = Observable.create(new AOSubscribeS367S0200000_18(this, sticker, 4));
            Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
            arrayList5.add(observableCreate);
        }
        Observable.merge(arrayList5).subscribeOn(Schedulers.io()).subscribe(new AConsumerS105S0100000_18((Function1) AFLambdaS375S0000000_18.get$arr$(185), 41), new AConsumerS105S0100000_18((Function1) new ALambdaS491S0200000_18(listener, this, 115), 41), new AActionS410S0200000_18(this, listener, 0));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CustomStickerExtractor(Application application, VideoPublishEditModel videoPublishEditModel) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "videoPublishEditModel");
        this.LJFF = videoPublishEditModel;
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
