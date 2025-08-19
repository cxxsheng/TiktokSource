package com.ss.android.ugc.aweme.sticker.types.ar.uploadpicsticker;

import X.C0MDL;
import X.C1DWT;
import X.C1FD3;
import X.C1FD4;
import X.C1FD8;
import X.C2307291FCy;
import android.content.Context;
import android.text.TextUtils;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.sticker.types.ar.uploadpicsticker.data.UploadPicData;
import com.ss.android.ugc.tools.utils.FileUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.ALambdaS1032S0100000_50;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* loaded from: classes47.dex */
public final class UploadPicStickerScanManager implements C1FD3 {
    public final LifecycleOwner LIZ;
    public final C1FD8 LIZIZ;
    public final C2307291FCy LIZJ;
    public final Context LIZLLL;
    public final Function0<Integer> LJ;
    public final UploadPicData LJFF;
    public final boolean LJI;
    public final boolean LJII;
    public final boolean LJIIIIZZ;
    public final Function0<String> LJIIIZ;
    public C1FD4 LJIIJ;
    public String LJIIJJI;
    public String LJIIL;
    public final List<MediaModel> LJIILIIL;
    public final Map<String, List<UploadPicData>> LJIILJJIL;
    public final Map<String, List<UploadPicData>> LJIILL;
    public final Function4<String, String, String, Integer, Unit> LJIILLIIL;
    public final Function3<String, Boolean, String, Unit> LJIIZILJ;

    @Override // X.C1FD3
    public final void LIZ() {
        this.LJIIL = null;
    }

    @Override // X.C1FD3
    public final void destory() {
    }

    @Override // X.C1FD3
    public final void LIZIZ() {
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this.LIZ), C0MDL.LIZ, null, new UploadPicStickerScanManager$getDevicePhotoList$1(this, null), 2, null);
    }

    public final void LJFF() {
        String strInvoke;
        C1FD4 c1fd4 = this.LJIIJ;
        if (c1fd4 != null) {
            c1fd4.LIZLLL();
        }
        Function0<String> function0 = this.LJIIIZ;
        if (function0 != null) {
            strInvoke = function0.invoke();
        } else {
            strInvoke = null;
        }
        if (!LJ(strInvoke)) {
            this.LIZIZ.LIZJ();
        }
    }

    @Override // X.C1FD3
    public final void clearCache() {
        ((ArrayList) this.LJIILIIL).clear();
        ((LinkedHashMap) this.LJIILJJIL).clear();
        ((LinkedHashMap) this.LJIILL).clear();
    }

    @Override // X.C1FD3
    public final void LIZLLL(List<? extends MediaModel> models) {
        Intrinsics.checkNotNullParameter(models, "models");
        if (((ArrayList) this.LJIILIIL).isEmpty() && (!models.isEmpty())) {
            ((ArrayList) this.LJIILIIL).addAll(models);
        }
    }

    public final boolean LJ(String str) {
        if (str == null || !this.LJII) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("/detectAlgorithmConfig.json");
        if (!FileUtils.LIZJ(StringBuilderCache.release(sb))) {
            return false;
        }
        return true;
    }

    @Override // X.C1FD3
    public final void Nh(String stopStickerId) {
        String strInvoke;
        Intrinsics.checkNotNullParameter(stopStickerId, "stopStickerId");
        Function0<String> function0 = this.LJIIIZ;
        if (function0 != null) {
            strInvoke = function0.invoke();
        } else {
            strInvoke = null;
        }
        if (!LJ(strInvoke)) {
            this.LIZIZ.LIZJ();
        }
        C1FD4 c1fd4 = this.LJIIJ;
        if (c1fd4 != null) {
            c1fd4.LIZ(stopStickerId);
        }
    }

    public final void LJI(UploadPicData uploadPicData) {
        String stickerId;
        List<UploadPicData> list;
        String stickerId2;
        C1FD4 c1fd4 = this.LJIIJ;
        if (c1fd4 != null) {
            c1fd4.LIZIZ(uploadPicData);
        }
        if (this.LJIIIIZZ && (stickerId2 = uploadPicData.getStickerId()) != null) {
            List list2 = (List) ((LinkedHashMap) this.LJIILL).get(stickerId2);
            if (list2 != null) {
                list2.add(uploadPicData);
            } else {
                this.LJIILL.put(stickerId2, CollectionsKt__CollectionsKt.mutableListOf(uploadPicData));
            }
        }
        if (!TextUtils.isEmpty(uploadPicData.getImgPath()) && Intrinsics.areEqual(uploadPicData.getImgPath(), this.LJIIL)) {
            LJFF();
            if (this.LJIIIIZZ && (stickerId = uploadPicData.getStickerId()) != null && (list = (List) ((LinkedHashMap) this.LJIILL).get(stickerId)) != null && !list.isEmpty()) {
                this.LJIILJJIL.put(stickerId, list);
            }
        }
    }

    @Override // X.C1FD3
    public final void LIZJ(List<? extends MediaModel> imgList, UploadPicData uploadPicData) {
        String strInvoke;
        List<UploadPicData> list;
        Intrinsics.checkNotNullParameter(imgList, "imgList");
        Intrinsics.checkNotNullParameter(uploadPicData, "uploadPicData");
        if (!imgList.isEmpty() && !uploadPicData.getAllAlgorithmList().isEmpty()) {
            this.LJIIL = null;
            this.LJIIL = ((MediaModel) CollectionsKt___CollectionsKt.last((List) imgList)).getFileLocalUriPath();
            ((LinkedHashMap) this.LJIILL).clear();
            String stickerId = uploadPicData.getStickerId();
            this.LJIIJJI = stickerId;
            if (stickerId != null) {
                if (this.LJIIIIZZ && (list = (List) ((LinkedHashMap) this.LJIILJJIL).get(stickerId)) != null && !list.isEmpty()) {
                    this.LIZJ.LJIIIZ = true;
                    for (UploadPicData uploadPicData2 : list) {
                        C1DWT c1dwt = C1DWT.LIZIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("resultActionWithBach with cache, path: ");
                        sb.append(uploadPicData2.getImgPath());
                        ToolsLogUtil.i(c1dwt, "aigc_unify", StringBuilderCache.release(sb));
                        LJI(uploadPicData2);
                    }
                    C1FD4 c1fd4 = this.LJIIJ;
                    if (c1fd4 != null) {
                        c1fd4.LIZLLL();
                        return;
                    }
                    return;
                }
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(imgList, 10));
                Iterator<T> it = imgList.iterator();
                while (it.hasNext()) {
                    arrayList.add(((MediaModel) it.next()).getFileLocalUriPath());
                }
                Function0<String> function0 = this.LJIIIZ;
                if (function0 != null && (strInvoke = function0.invoke()) != null) {
                    if (LJ(strInvoke)) {
                        this.LIZIZ.LIZ(strInvoke, this.LJIIZILJ, arrayList);
                        return;
                    } else {
                        this.LIZIZ.LIZIZ(stickerId, arrayList, uploadPicData.getEffectSdkExtra(), this.LJIILLIIL);
                        return;
                    }
                }
                this.LIZIZ.LIZIZ(stickerId, arrayList, uploadPicData.getEffectSdkExtra(), this.LJIILLIIL);
                return;
            }
            return;
        }
        LJFF();
    }

    public UploadPicStickerScanManager(LifecycleOwner lifecycleOwner, C1FD8 imageDetector, C2307291FCy uploadShowPicPerformanceMob, Context context, Function0 count, boolean z, boolean z2, boolean z3, Function0 function0) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(imageDetector, "imageDetector");
        Intrinsics.checkNotNullParameter(uploadShowPicPerformanceMob, "uploadShowPicPerformanceMob");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(count, "count");
        this.LIZ = lifecycleOwner;
        this.LIZIZ = imageDetector;
        this.LIZJ = uploadShowPicPerformanceMob;
        this.LIZLLL = context;
        this.LJ = count;
        this.LJFF = null;
        this.LJI = z;
        this.LJII = z2;
        this.LJIIIIZZ = z3;
        this.LJIIIZ = function0;
        this.LJIILIIL = new ArrayList();
        this.LJIILJJIL = new LinkedHashMap();
        this.LJIILL = new LinkedHashMap();
        this.LJIILLIIL = new Function4<String, String, String, Integer, Unit>() { // from class: com.ss.android.ugc.aweme.sticker.types.ar.uploadpicsticker.UploadPicStickerScanManager$resultActionWithNum$1
            {
                super(4);
            }

            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(String str, String str2, String str3, Integer num) {
                MediaModel next;
                String stickerId = str;
                String imagePath = str2;
                String scanAlgorithm = str3;
                int iIntValue = num.intValue();
                Intrinsics.checkNotNullParameter(stickerId, "stickerId");
                Intrinsics.checkNotNullParameter(imagePath, "imagePath");
                Intrinsics.checkNotNullParameter(scanAlgorithm, "scanAlgorithm");
                UploadPicData uploadPicData = new UploadPicData(imagePath, scanAlgorithm, iIntValue);
                uploadPicData.setStickerId(stickerId);
                Iterator<MediaModel> it = this.this$0.LJIILIIL.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (Intrinsics.areEqual(next.getFileLocalUriPath(), imagePath)) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                MediaModel mediaModel = next;
                if (mediaModel != null) {
                    uploadPicData.setWidth(mediaModel.getWidth());
                    uploadPicData.setHeight(mediaModel.getHeight());
                }
                UploadPicStickerScanManager uploadPicStickerScanManager = this.this$0;
                String str4 = uploadPicStickerScanManager.LJIIJJI;
                if (str4 != null && Intrinsics.areEqual(str4, uploadPicData.getStickerId())) {
                    uploadPicStickerScanManager.LJI(uploadPicData);
                }
                return Unit.INSTANCE;
            }
        };
        this.LJIIZILJ = new ALambdaS1032S0100000_50(this, 14);
    }
}
