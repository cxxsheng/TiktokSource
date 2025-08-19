package com.ss.android.ugc.aweme.album.ilasdk;

import X.C23659098s;
import android.text.TextUtils;
import com.bytedance.ilasdk.jni.AERotateMode;
import com.bytedance.ilasdk.jni.Asset;
import com.bytedance.ilasdk.jni.AssetMediaType;
import com.bytedance.ilasdk.jni.AssetVector;
import com.ss.android.ugc.aweme.album.model.MyMediaModel;
import com.ss.android.ugc.aweme.album.settings.AlbumSearchOptimizeExp;
import com.ss.android.ugc.aweme.album.utils.AlbumExtensionKt;
import com.ss.android.vesdk.VEUtils;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class ILASDKExt {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(172));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(79));

    /* JADX WARN: Multi-variable type inference failed */
    public static final long LIZJ(Long l) {
        boolean z;
        if (l != null && l.longValue() > 0) {
            z = false;
        } else {
            z = true;
        }
        Object objLIZ = C23659098s.LIZ(Boolean.valueOf(z), Long.valueOf(System.currentTimeMillis() / 1000));
        Intrinsics.checkNotNull(l);
        if (objLIZ != 0) {
            l = objLIZ;
        }
        return l.longValue();
    }

    public static final AssetVector LIZIZ(List<MyMediaModel> list, Function1<? super Long, ? extends Asset> function1) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        if (function1 != null) {
            AssetVector assetVector = new AssetVector();
            for (MyMediaModel myMediaModel : list) {
                Asset assetInvoke = function1.invoke(Long.valueOf(myMediaModel.getId()));
                if (!TextUtils.isEmpty(assetInvoke.getSource_())) {
                    assetVector.add(assetInvoke);
                } else {
                    LIZ(myMediaModel, assetInvoke);
                    assetVector.add(assetInvoke);
                }
            }
        }
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        for (MyMediaModel myMediaModel2 : list) {
            Asset asset = new Asset();
            LIZ(myMediaModel2, asset);
            arrayList.add(asset);
        }
        return new AssetVector(arrayList);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void LIZ(MyMediaModel myMediaModel, Asset sourceAsset) {
        boolean z;
        AssetMediaType assetMediaType;
        AERotateMode aERotateMode;
        VEUtils.VEVideoFileInfo vEVideoFileInfo;
        int i;
        Intrinsics.checkNotNullParameter(myMediaModel, "<this>");
        Intrinsics.checkNotNullParameter(sourceAsset, "sourceAsset");
        String strLJIIIZ = AlbumExtensionKt.LJIIIZ(myMediaModel);
        int width = myMediaModel.getWidth();
        int height = myMediaModel.getHeight();
        int rotateDegree = myMediaModel.getRotateDegree();
        boolean z2 = true;
        if ((((Number) AlbumSearchOptimizeExp.LIZ.getValue()).intValue() & 1) != 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z && myMediaModel.isVideoType() && (vEVideoFileInfo = VEUtils.getVEVideoFileInfo(strLJIIIZ)) != null) {
            int i2 = vEVideoFileInfo.rotation;
            if (rotateDegree != i2) {
                rotateDegree = i2;
            }
            if (myMediaModel.getWidth() > 0 && myMediaModel.getHeight() > 0) {
                int i3 = vEVideoFileInfo.rotation;
                if (i3 != 90 && i3 != 270) {
                    int i4 = vEVideoFileInfo.height;
                    if (width == i4 && height == (i = vEVideoFileInfo.width)) {
                        width = i;
                        height = i4;
                    }
                } else {
                    myMediaModel.getRotateDegree();
                }
            } else {
                width = vEVideoFileInfo.width;
                height = vEVideoFileInfo.height;
            }
        }
        sourceAsset.setAsset_id_(String.valueOf(myMediaModel.getId()));
        sourceAsset.setWidth_(width);
        sourceAsset.setHeight_(height);
        if (myMediaModel.getType() == 4) {
            assetMediaType = AssetMediaType.kAssetTypeVideo;
        } else {
            assetMediaType = AssetMediaType.kAssetTypeImage;
        }
        sourceAsset.setMedia_type_(assetMediaType);
        Long lValueOf = Long.valueOf(myMediaModel.getDateToken());
        if (lValueOf != null && lValueOf.longValue() > 0) {
            z2 = false;
        }
        Object objLIZ = C23659098s.LIZ(Boolean.valueOf(z2), Long.valueOf(System.currentTimeMillis()));
        Intrinsics.checkNotNull(lValueOf);
        if (objLIZ != 0) {
            lValueOf = objLIZ;
        }
        long j = 1000;
        sourceAsset.setCreate_time_ms_(Math.min(lValueOf.longValue(), Math.min(LIZJ(Long.valueOf(myMediaModel.getModify())) * j, LIZJ(Long.valueOf(myMediaModel.getDate())) * j)));
        sourceAsset.setDuration_ms_(myMediaModel.getDuration());
        sourceAsset.setLatitude_(myMediaModel.getLatitude());
        sourceAsset.setLongitude_(myMediaModel.getLongitude());
        sourceAsset.setSource_(strLJIIIZ);
        if (rotateDegree != 90) {
            if (rotateDegree != 180) {
                if (rotateDegree != 270) {
                    aERotateMode = AERotateMode.ROTATE_CW_0;
                } else {
                    aERotateMode = AERotateMode.ROTATE_CW_270;
                }
            } else {
                aERotateMode = AERotateMode.ROTATE_CW_180;
            }
        } else {
            aERotateMode = AERotateMode.ROTATE_CW_90;
        }
        sourceAsset.setRotate_mode_(aERotateMode);
    }
}
