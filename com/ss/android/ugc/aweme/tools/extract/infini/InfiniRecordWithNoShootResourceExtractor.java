package com.ss.android.ugc.aweme.tools.extract.infini;

import X.C0TRS;
import X.C1339120kqJ;
import X.C1G59;
import X.C373801Qn;
import X.C515440K3f;
import X.C540660L2f;
import X.C676810QZw;
import X.C751570TTk;
import android.app.Application;
import android.graphics.Bitmap;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.common.VideoImageExtractBean;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.model.ExtractFramesModel;
import com.ss.android.ugc.aweme.shortvideo.model.FrameItem;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceFrom;
import com.ss.android.ugc.aweme.tools.extract.ExtractFrameConfig;
import com.ss.android.ugc.tools.utils.FileAdapterUtils;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.android.vesdk.VEUtils;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;

/* loaded from: classes11.dex */
public final class InfiniRecordWithNoShootResourceExtractor extends InfiniBaseExtractor {
    public final Lazy LJIIIIZZ;

    @Override // X.C0TU9
    public final String LIZ() {
        return "extract_upload";
    }

    @Override // X.C0TU4
    public final boolean LIZLLL() {
        return false;
    }

    @Override // X.C0TU4
    public final List<C0TRS> LIZIZ() {
        return C751570TTk.LIZLLL((ArrayList) this.LJIIIIZZ.getValue());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v9 */
    @Override // com.ss.android.ugc.aweme.tools.extract.infini.InfiniBaseExtractor
    public final void LJIIIZ() throws JSONException {
        int[] iArr;
        int[] intArray;
        ExtractFramesModel extractFramesModel = this.LJFF.getSafeData().getExtractFramesModel();
        if (extractFramesModel == null) {
            extractFramesModel = new ExtractFramesModel("extract_upload");
            String str = this.LIZIZ.LIZIZ;
            Intrinsics.checkNotNullExpressionValue(str, "getCurrentDir(...)");
            extractFramesModel.setExtractFramesDir(str);
            this.LJFF.getSafeData().setExtractFramesModel(extractFramesModel);
        }
        if (C676810QZw.LIZ((ArrayList) this.LJIIIIZZ.getValue())) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator it = ((ArrayList) this.LJIIIIZZ.getValue()).iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            VideoImageExtractBean videoImageExtractBean = (VideoImageExtractBean) it.next();
            if (FileAdapterUtils.LJIJ(videoImageExtractBean.getSourcePath(), true)) {
                arrayList.add(videoImageExtractBean);
            } else {
                arrayList2.add(videoImageExtractBean);
            }
        }
        HashSet hashSet = new HashSet();
        Iterator it2 = arrayList.iterator();
        while (true) {
            boolean zHasNext = it2.hasNext();
            iArr = ExtractFrameConfig.LIZ;
            if (!zHasNext) {
                break;
            }
            Bitmap bitmapLIZ = C540660L2f.LIZ(((VideoImageExtractBean) it2.next()).getSourcePath(), iArr);
            if (bitmapLIZ != null) {
                String strLIZIZ = this.LIZIZ.LIZIZ();
                Intrinsics.checkNotNullExpressionValue(strLIZIZ, "generatePhotoPath(...)");
                C540660L2f.LJII(70, Bitmap.CompressFormat.JPEG, bitmapLIZ, new File(strLIZIZ));
                hashSet.add(strLIZIZ);
            }
        }
        String strRelease = this.LIZIZ.LIZIZ;
        Intrinsics.checkNotNull(strRelease);
        String separator = File.separator;
        Intrinsics.checkNotNullExpressionValue(separator, "separator");
        int i = 0;
        if (!StringsKt__StringsJVMKt.endsWith$default(strRelease, separator, false, 2, null)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strRelease);
            sb.append(separator);
            strRelease = StringBuilderCache.release(sb);
        }
        Iterator it3 = arrayList2.iterator();
        int i2 = 0;
        while (it3.hasNext()) {
            int i3 = i2 + 1;
            VideoImageExtractBean videoImageExtractBean2 = (VideoImageExtractBean) it3.next();
            String sourcePath = videoImageExtractBean2.getSourcePath();
            if (videoImageExtractBean2.getCutDuration() != 0) {
                int cutDuration = ((int) videoImageExtractBean2.getCutDuration()) / ExtractFrameConfig.LIZIZ;
                if (C373801Qn.LIZ() > 0) {
                    cutDuration = (((int) videoImageExtractBean2.getCutDuration()) / ExtractFrameConfig.LIZIZ) + 1;
                }
                intArray = new int[cutDuration];
                int i4 = 0;
                i = i;
                while (i4 < cutDuration) {
                    intArray[i4] = (int) (videoImageExtractBean2.getStartPosition() + (ExtractFrameConfig.LIZIZ * i4));
                    i4++;
                    i = 0;
                }
            } else {
                intArray = ArraysKt___ArraysKt.toIntArray(new Integer[i]);
            }
            int i5 = iArr[i];
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(i2);
            sb2.append("extract_frame");
            int iSaveVideoFrames = VEUtils.saveVideoFrames(sourcePath, intArray, i5, -1, false, strRelease, StringBuilderCache.release(sb2), 1);
            if (iSaveVideoFrames != 0) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("NewMvMediaExtractor-");
                sb3.append("error_code:");
                sb3.append(iSaveVideoFrames);
                sb3.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
                sb3.append("extractorType:");
                sb3.append("extract_upload");
                sb3.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
                sb3.append("path:");
                sb3.append(videoImageExtractBean2.getSourcePath());
                sb3.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
                sb3.append("file exist:");
                sb3.append(FileUtils.LIZJ(videoImageExtractBean2.getSourcePath()));
                sb3.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
                sb3.append("video_cnt:");
                sb3.append(arrayList2.size());
                sb3.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
                sb3.append("pic_cnt:");
                sb3.append(arrayList.size());
                String strRelease2 = StringBuilderCache.release(sb3);
                Intrinsics.checkNotNullExpressionValue(strRelease2, "toString(...)");
                C1G59.LIZLLL(C1339120kqJ.LIZIZ, "saveVideoFrames", strRelease2);
                LJ(iSaveVideoFrames, strRelease2);
            } else {
                LJ(iSaveVideoFrames, "");
            }
            i2 = i3;
            i = 0;
        }
        File[] fileArrListFiles = new File(strRelease).listFiles();
        if (fileArrListFiles != null && fileArrListFiles.length != 0) {
            Iterator it4 = ArrayIteratorKt.iterator(fileArrListFiles);
            while (it4.hasNext()) {
                String absolutePath = ((File) it4.next()).getAbsolutePath();
                Intrinsics.checkNotNull(absolutePath);
                if (absolutePath.length() > 0 && StringsKt__StringsKt.contains$default(absolutePath, "extract_frame", (boolean) i, 2, (Object) null)) {
                    hashSet.add(absolutePath);
                }
            }
        }
        if (hashSet.isEmpty()) {
            return;
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it5 = hashSet.iterator();
        Intrinsics.checkNotNullExpressionValue(it5, "iterator(...)");
        while (it5.hasNext()) {
            Object next = it5.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            arrayList3.add(next);
        }
        ArrayList<FrameItem> arrayList4 = new ArrayList<>(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList3, 10));
        Iterator it6 = arrayList3.iterator();
        while (it6.hasNext()) {
            arrayList4.add(new FrameItem((String) it6.next(), 1, -1, false, null, null));
        }
        extractFramesModel.addFrameSegment(arrayList4);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniRecordWithNoShootResourceExtractor(Application application, CreationData creationData) {
        int duration;
        int duration2;
        super(application, creationData);
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(487));
        Iterator<T> it = creationData.getEditorData().getPackData().iterator();
        while (it.hasNext()) {
            for (InfiniClipOriginalData infiniClipOriginalData : ((InfiniPackData) it.next()).getOriginDataList()) {
                if (infiniClipOriginalData.getFrom() != InfiniResourceFrom.SHOOT) {
                    boolean zLJIJ = FileAdapterUtils.LJIJ(infiniClipOriginalData.getDraftDirFilePath(), true);
                    if (infiniClipOriginalData.hasTrimDecoration()) {
                        long playDuration = infiniClipOriginalData.getPlayDuration();
                        playDuration = playDuration == 0 ? infiniClipOriginalData.getDuration() : playDuration;
                        if (playDuration == 0 && !zLJIJ) {
                            VEUtils.VEVideoFileInfo vEVideoFileInfoLIZIZ = C515440K3f.LIZIZ(infiniClipOriginalData.getDraftDirFilePath());
                            if (vEVideoFileInfoLIZIZ != null) {
                                duration = vEVideoFileInfoLIZIZ.duration;
                            } else {
                                duration = infiniClipOriginalData.getDuration();
                            }
                            playDuration = duration;
                        }
                        ((ArrayList) this.LJIIIIZZ.getValue()).add(new VideoImageExtractBean(infiniClipOriginalData.getDraftDirFilePath(), infiniClipOriginalData.getResourceStartTime(), playDuration));
                    } else {
                        long duration3 = infiniClipOriginalData.getDuration();
                        if (duration3 == 0 && !zLJIJ) {
                            VEUtils.VEVideoFileInfo vEVideoFileInfoLIZIZ2 = C515440K3f.LIZIZ(infiniClipOriginalData.getDraftDirFilePath());
                            if (vEVideoFileInfoLIZIZ2 != null) {
                                duration2 = vEVideoFileInfoLIZIZ2.duration;
                            } else {
                                duration2 = infiniClipOriginalData.getDuration();
                            }
                            duration3 = duration2;
                        }
                        ((ArrayList) this.LJIIIIZZ.getValue()).add(new VideoImageExtractBean(infiniClipOriginalData.getDraftDirFilePath(), 0L, duration3));
                    }
                }
            }
        }
    }
}
