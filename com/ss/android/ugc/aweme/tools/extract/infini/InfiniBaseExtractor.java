package com.ss.android.ugc.aweme.tools.extract.infini;

import X.C0TU4;
import X.C0TUA;
import X.C1339120kqJ;
import X.C1G59;
import X.C540660L2f;
import X.C751130TRs;
import X.C751570TTk;
import X.InterfaceC732090Sgu;
import Y.ACallableS405S0100000_18;
import Y.AContinuationS304S0200000_18;
import android.app.Application;
import android.graphics.Bitmap;
import android.text.TextUtils;
import bolts.Task;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.editSticker.model.InfoStickerModel;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackSecurityData;
import com.ss.android.ugc.aweme.shortvideo.model.ExtractFramesModel;
import com.ss.android.ugc.aweme.shortvideo.model.FrameItem;
import com.ss.android.ugc.aweme.tools.extract.ExtractFrameConfig;
import com.ss.android.ugc.aweme.tools.extract.UploadFrameMonitorHelper;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.PackEditor;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.android.vesdk.VEUtils;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.io.FilesKt__UtilsKt;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;

/* loaded from: classes11.dex */
public abstract class InfiniBaseExtractor extends C0TU4 {
    public final CreationData LJFF;
    public final Lazy LJI;
    public final List<String> LJII;

    public boolean LJIJ() {
        return !(this instanceof C751130TRs);
    }

    public void LJIJJ() {
    }

    public void LJIIIZ() throws JSONException {
        if (LJIJ()) {
            LJIIJ();
        }
        LJIJJ();
    }

    public final List<PackEditor> LJIILL() {
        return (List) this.LJI.getValue();
    }

    public final void LJIIIIZZ() {
        List<String> listLJIILLIIL = LJIILLIIL();
        List<String> list = this.LJII;
        if (!listLJIILLIIL.isEmpty()) {
            for (String str : listLJIILLIIL) {
                if (!((ArrayList) list).contains(str)) {
                    String strLJIIL = LJIIL(str);
                    if (strLJIIL != null) {
                        str = strLJIIL;
                    }
                    this.LIZ.addFrameAtLastSegment(new FrameItem(str, 1, -1, false, null, null));
                }
            }
        }
    }

    public final List<String> LJIILLIIL() {
        List<StickerItemModel> list;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        List<InfiniPackData> packData = this.LJFF.getEditorData().getPackData();
        ArrayList arrayList = new ArrayList();
        for (Object obj : packData) {
            if (InfiniPackDataReviewerExtKt.LJJIJL((InfiniPackData) obj)) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            InfoStickerModel infoStickerModel = ((InfiniPackData) it.next()).getStickerData().getInfoStickerModel();
            if (infoStickerModel != null && (list = infoStickerModel.stickers) != null) {
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : list) {
                    if (((StickerItemModel) obj2).type == 29) {
                        arrayList2.add(obj2);
                    }
                }
                ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    arrayList3.add(((StickerItemModel) it2.next()).path);
                }
                List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList3);
                if (mutableList != null) {
                    linkedHashSet.addAll(mutableList);
                }
            }
        }
        return CollectionsKt___CollectionsKt.toMutableList((Collection) linkedHashSet);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x008a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void LJIIJ() throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 308
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.extract.infini.InfiniBaseExtractor.LJIIJ():void");
    }

    @Override // X.C0TU4
    public final void LJI(C0TUA listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        super.LJI(listener);
        Task.callInBackground(new ACallableS405S0100000_18(this, 11)).continueWith(new AContinuationS304S0200000_18(listener, this, 14));
    }

    public static int[] LJIILIIL(InterfaceC732090Sgu clip) {
        Intrinsics.checkNotNullParameter(clip, "clip");
        int iLJ = C751570TTk.LJ((int) clip.LJJIJ().getTrimDuration());
        int[] iArr = new int[iLJ];
        for (int i = 0; i < iLJ; i++) {
            iArr[i] = (int) (clip.LJJIJ().getResourceStartTime() + (ExtractFrameConfig.LIZIZ * i));
        }
        return iArr;
    }

    public final String LJIIL(String originFilePath) {
        Intrinsics.checkNotNullParameter(originFilePath, "originFilePath");
        Bitmap bitmapLIZ = C540660L2f.LIZ(originFilePath, ExtractFrameConfig.LIZ);
        if (bitmapLIZ == null) {
            return null;
        }
        String strLIZIZ = this.LIZIZ.LIZIZ();
        Intrinsics.checkNotNullExpressionValue(strLIZIZ, "generatePhotoPath(...)");
        C540660L2f.LJII(70, Bitmap.CompressFormat.JPEG, bitmapLIZ, new File(strLIZIZ));
        bitmapLIZ.recycle();
        return strLIZIZ;
    }

    public final void LJIIJJI(ArrayList<FrameItem> allFrameItems) {
        HashMap<Integer, List<String>> multiStickers;
        Set<Integer> setKeySet;
        Intrinsics.checkNotNullParameter(allFrameItems, "allFrameItems");
        String shootExtractOriginFramePath = this.LJFF.getSafeData().getShootExtractOriginFramePath();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InfiniBaseExtractor photoPath:");
        sb.append(shootExtractOriginFramePath);
        UploadFrameMonitorHelper.LIZJ(StringBuilderCache.release(sb), false);
        if (shootExtractOriginFramePath != null && shootExtractOriginFramePath.length() > 0) {
            allFrameItems.add(new FrameItem(shootExtractOriginFramePath, 1, 0, false, null, null));
            ExtractFramesModel extractFramesModel = this.LJFF.getSafeData().getExtractFramesModel();
            if (extractFramesModel != null && (multiStickers = extractFramesModel.getMultiStickers()) != null && (setKeySet = multiStickers.keySet()) != null) {
                Iterator<T> it = setKeySet.iterator();
                while (it.hasNext()) {
                    List<String> list = multiStickers.get(it.next());
                    if (list != null) {
                        for (String str : list) {
                            if (FileUtils.LIZJ(str) && StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "upload_sticker_frame", false, 2, (Object) null)) {
                                allFrameItems.add(new FrameItem(str, 1, 0, false, null, null));
                            }
                        }
                    }
                }
            }
        }
    }

    @Override // X.C0TU4
    public final void LJ(int i, String str) {
        CreationData creationData = this.LJFF;
        int i2 = this.LIZLLL;
        String strLIZ = LIZ();
        Intrinsics.checkNotNullExpressionValue(strLIZ, "getExtractorType(...)");
        UploadFrameMonitorHelper.LJIIZILJ(i2, strLIZ, str, creationData, i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniBaseExtractor(Application application, CreationData creationData) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        this.LJFF = creationData;
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 373));
        this.LJII = new ArrayList();
    }

    public final void LJIJI(ArrayList<FrameItem> itemList, InfiniPackData packData) {
        Intrinsics.checkNotNullParameter(itemList, "itemList");
        Intrinsics.checkNotNullParameter(packData, "packData");
        InfiniPackSecurityData securityData = packData.getSecurityData();
        if (securityData.getExtractFramesModel() == null) {
            String strLIZ = LIZ();
            Intrinsics.checkNotNullExpressionValue(strLIZ, "getExtractorType(...)");
            securityData.setExtractFramesModel(new ExtractFramesModel(strLIZ));
        }
        ExtractFramesModel extractFramesModel = securityData.getExtractFramesModel();
        Intrinsics.checkNotNull(extractFramesModel);
        String str = this.LIZIZ.LIZIZ;
        Intrinsics.checkNotNullExpressionValue(str, "getCurrentDir(...)");
        extractFramesModel.setExtractFramesDir(str);
        ExtractFramesModel extractFramesModel2 = securityData.getExtractFramesModel();
        Intrinsics.checkNotNull(extractFramesModel2);
        extractFramesModel2.addFrameSegment(itemList);
    }

    public final void LJIIZILJ(InterfaceC732090Sgu clipEditor, InfiniPackData packData, int i, int i2) {
        String strLJIIL;
        Intrinsics.checkNotNullParameter(clipEditor, "clipEditor");
        Intrinsics.checkNotNullParameter(packData, "packData");
        FrameItem frameItemLJIILJJIL = LJIILJJIL(clipEditor, packData, i, i2, null);
        if (frameItemLJIILJJIL == null || (strLJIIL = LJIIL(frameItemLJIILJJIL.getPath())) == null) {
            return;
        }
        this.LIZ.addFrameAtLastSegment(frameItemLJIILJJIL.copy(strLJIIL, frameItemLJIILJJIL.type, frameItemLJIILJJIL.index, frameItemLJIILJJIL.isCropped, frameItemLJIILJJIL.cropInfo, frameItemLJIILJJIL.rotate));
        LJIJI(CollectionsKt__CollectionsKt.arrayListOf(frameItemLJIILJJIL), packData);
        String framePath = frameItemLJIILJJIL.getPath();
        Intrinsics.checkNotNullParameter(framePath, "framePath");
        ((ArrayList) this.LJII).add(framePath);
    }

    public final void LJIJJLI(InterfaceC732090Sgu clipEditor, InfiniPackData packData, int i, int i2) throws JSONException {
        Intrinsics.checkNotNullParameter(clipEditor, "clipEditor");
        Intrinsics.checkNotNullParameter(packData, "packData");
        String strRelease = this.LIZIZ.LIZIZ;
        Intrinsics.checkNotNull(strRelease);
        String separator = File.separator;
        Intrinsics.checkNotNullExpressionValue(separator, "separator");
        if (!StringsKt__StringsJVMKt.endsWith$default(strRelease, separator, false, 2, null)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strRelease);
            sb.append(separator);
            strRelease = StringBuilderCache.release(sb);
        }
        String first = clipEditor.getResourceInfo().getFirst();
        if (TextUtils.isEmpty(first)) {
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strRelease);
        sb2.append("temp");
        sb2.append(separator);
        String strRelease2 = StringBuilderCache.release(sb2);
        File fileLJII = FileUtils.LJII(strRelease2, false);
        int[] iArrLJIILIIL = LJIILIIL(clipEditor);
        int i3 = ExtractFrameConfig.LIZ[0];
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(i);
        sb3.append('-');
        sb3.append(i2);
        sb3.append("extract_frame");
        int iSaveVideoFrames = VEUtils.saveVideoFrames(first, iArrLJIILIIL, i3, -1, false, strRelease2, StringBuilderCache.release(sb3), 1);
        if (iSaveVideoFrames != 0) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("UploadVideoExtractor-");
            sb4.append("error_code:");
            sb4.append(iSaveVideoFrames);
            sb4.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
            sb4.append("path:");
            sb4.append(first);
            sb4.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
            sb4.append("file_exist:");
            sb4.append(FileUtils.LIZJ(first));
            String strRelease3 = StringBuilderCache.release(sb4);
            Intrinsics.checkNotNullExpressionValue(strRelease3, "toString(...)");
            C1G59.LIZLLL(C1339120kqJ.LIZIZ, "saveVideoFrames", strRelease3);
            LJ(iSaveVideoFrames, strRelease3);
        } else {
            LJ(iSaveVideoFrames, "");
        }
        File[] fileArrListFiles = new File(strRelease2).listFiles();
        if (fileArrListFiles != null && fileArrListFiles.length != 0) {
            ArrayList<FrameItem> arrayList = new ArrayList<>();
            Iterator it = ArrayIteratorKt.iterator(fileArrListFiles);
            while (it.hasNext()) {
                File file = (File) it.next();
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append(strRelease);
                sb5.append(file.getName());
                String strRelease4 = StringBuilderCache.release(sb5);
                FileUtils.LJFF(file.getAbsolutePath(), strRelease4);
                FrameItem frameItem = new FrameItem(strRelease4, 1, -1, false, null, null);
                this.LIZ.addFrameAtLastSegment(frameItem);
                arrayList.add(frameItem);
            }
            LJIJI(arrayList, packData);
        }
        Intrinsics.checkNotNull(fileLJII);
        FilesKt__UtilsKt.deleteRecursively(fileLJII);
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0141  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.android.ugc.aweme.shortvideo.model.FrameItem LJIILJJIL(X.InterfaceC732090Sgu r18, com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData r19, int r20, int r21, java.lang.Integer r22) {
        /*
            Method dump skipped, instructions count: 646
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.extract.infini.InfiniBaseExtractor.LJIILJJIL(X.0Sgu, com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData, int, int, java.lang.Integer):com.ss.android.ugc.aweme.shortvideo.model.FrameItem");
    }
}
