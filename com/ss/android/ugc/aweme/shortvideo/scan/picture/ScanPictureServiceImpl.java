package com.ss.android.ugc.aweme.shortvideo.scan.picture;

import X.C697550RHq;
import X.C698490RLg;
import X.InterfaceC698430RLa;
import Y.AFunctionS449S0100000_16;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ttve.nativePort.TEVideoUtils;
import com.ss.android.ugc.aweme.shortvideo.scan.mob.ScanMobHelper;
import com.ss.android.ugc.aweme.shortvideo.scan.picture.ScanPictureServiceImpl;
import com.ss.android.ugc.aweme.shortvideo.scan.result.ScanResult;
import com.ss.android.vesdk.algorithm.VEBachQRCodeParam;
import com.ss.android.vesdk.algorithm.VEBachQRCodeResult;
import com.ss.android.vesdk.algorithm.VEScanResult;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class ScanPictureServiceImpl {
    public final InterfaceC698430RLa LIZ;

    public ScanPictureServiceImpl() {
        C698490RLg context = C698490RLg.LIZ;
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
    }

    public final Observable LIZ(final int i, final long j, final int i2, final String picPath, final String str) {
        Intrinsics.checkNotNullParameter(picPath, "picPath");
        this.LIZ.log();
        C697550RHq c697550RHq = C697550RHq.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("detect and scan picture qrcode path: ");
        sb.append(picPath);
        c697550RHq.d("scan-picture", StringBuilderCache.release(sb));
        Observable map = Observable.create(new ObservableOnSubscribe() { // from class: X.0RMy
            public final /* synthetic */ String LIZJ = "album";

            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(final ObservableEmitter<List<VEScanResult>> it) {
                int i3;
                long beforeAlgorithmDuring;
                long algorithmDuring;
                String result;
                Intrinsics.checkNotNullParameter(it, "it");
                final long jCurrentTimeMillis = System.currentTimeMillis();
                C0RNA c0rna = new C0RNA();
                this.LIZ.LIZ.config();
                C0RN7 c0rn7 = C0RN7.LIZ;
                C1762190vqg c1762190vqg = c0rna.LIZ;
                c1762190vqg.LJII = 0.15f;
                c1762190vqg.algorithmConfig = "{\n    \"version\": \"1.0\",\n    \"mode\": 2,\n    \"nodes\": [\n        {\n            \"name\": \"input_0\",\n            \"type\": \"blit\"\n        },\n        {\n            \"name\": \"ImageTransform\",\n            \"type\": \"nh_image_transform\",\n            \"config\":   {\n                \"keyMaps\":  {\n                    \"intParam\": {\n                        \"data_convert_rtype\":    3,\n                        \"cvt_color_code\":    1,\n                        \"side_mode\": 3,\n                        \"side_model_len\": 192,\n                        \"max_stride\": 32\n                    },\n                    \"floatParam\":   {\n                        \"data_convert_alpha\": 1,\n                        \"data_convert_beta\":    -128\n                    },\n                    \"stringParam\":  {\n                        \"transforms\":    \"side_mode_resize:cvt_color:data_convert\"\n                    }\n                }\n            }\n        },\n        {\n            \"name\": \"ToTensor\",\n            \"type\": \"nh_convert_to_tensor\",\n            \"config\":   {\n                \"keyMaps\":  {\n                    \"intParam\": {\n                    },\n                    \"floatParam\":   {\n                    },\n                    \"stringParam\":  {\n                    }\n                }\n            }\n        },\n        {\n            \"name\": \"Inference\",\n            \"type\": \"nh_inference\",\n            \"config\":   {\n                \"keyMaps\":  {\n                    \"intParam\": {\n                        \"num_thread\":    1,\n                        \"forward_type\":    0\n                    },\n                    \"floatParam\":   {\n                    },\n                    \"stringParam\":  {\n                        \"model_name\": \"tt_qrcode_det_nhapi_nas50\",\n                        \"output_names\": \"bbox_head.fcos_reg_all.0:bbox_head.fcos_reg_all.1:bbox_head.fcos_reg_all.2:bbox_head.fcos_cls_all.0:bbox_head.fcos_cls_all.1:bbox_head.fcos_cls_all.2:bbox_head.fcos_centerness_all.0:bbox_head.fcos_centerness_all.1:bbox_head.fcos_centerness_all.2\"\n                    }\n                }\n            }\n        },\n        {\n            \"name\": \"NHObjectDetectionPostProcess\",\n            \"type\": \"nh_object_detection_post_process\",\n            \"config\": {\n                \"keymaps\": {\n                    \"stringParam\": {\n                        \"m_anchorBaseSizes\": \"8,16,32\",\n                        \"m_baseSize\": \"8,16,32\",\n                        \"m_minSizes\": \"4,8,16\",\n                        \"m_strides\": \"8,16,32\",\n                        \"m_means\": \"0,0,0,0\",\n                        \"m_stds\": \"1,1,1,1\",\n                        \"m_scaleVec\": \"1:1:1\",\n                        \"m_ratioVec\": \"1:1:1\",\n                        \"m_bboxPredLayerNames\": \"bbox_head.fcos_reg_all.0,bbox_head.fcos_reg_all.1,bbox_head.fcos_reg_all.2\",\n                        \"m_clsScoreLayerNames\": \"bbox_head.fcos_cls_all.0,bbox_head.fcos_cls_all.1,bbox_head.fcos_cls_all.2\",\n                        \"m_centernessLayerNames\": \"bbox_head.fcos_centerness_all.0,bbox_head.fcos_centerness_all.1,bbox_head.fcos_centerness_all.2\"\n                    },\n                    \"intParam\": {\n                    \"m_nmsPreTopn\": 1000,\n                    \"m_nmsPostTopn\": 200,\n                    \"m_bits\": 16,\n                    \"m_detModelType\": 2,\n                    \"m_useCenterness\": 1\n                    },\n                    \"floatParam\": {\n                    \"m_nmsThresh\": 0.1,\n                    \"m_probThresh\": 0.1\n                    }\n                }\n            }\n        }\n    ],\n    \"links\": [\n        {\n            \"fromNode\": \"input_0\",\n            \"fromIndex\": 0,\n            \"toNode\": \"ImageTransform\",\n            \"toIndex\": 0\n        },\n        {\n            \"fromNode\": \"ImageTransform\",\n            \"fromIndex\": 0,\n            \"toNode\": \"ToTensor\",\n            \"toIndex\": 0\n        },\n        {\n            \"fromNode\": \"ToTensor\",\n            \"fromIndex\": 0,\n            \"toNode\": \"Inference\",\n            \"toIndex\": 0\n        },\n        {\n            \"fromNode\": \"Inference\",\n            \"fromIndex\": 0,\n            \"toNode\": \"NHObjectDetectionPostProcess\",\n            \"toIndex\": 0\n        },\n        {\n            \"fromNode\": \"input_0\",\n            \"fromIndex\": 0,\n            \"toNode\": \"NHObjectDetectionPostProcess\",\n            \"toIndex\": 1\n        },\n        {\n            \"fromNode\": \"ImageTransform\",\n            \"fromIndex\": 0,\n            \"toNode\": \"NHObjectDetectionPostProcess\",\n            \"toIndex\": 2\n        }\n    ]\n}";
                c1762190vqg.bitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(picPath, new BitmapFactory.Options());
                VEBachQRCodeParam.Builder builder = new VEBachQRCodeParam.Builder();
                builder.setCodeType(3);
                this.LIZ.LIZ.config();
                builder.setScanMode(VEBachQRCodeParam.VE_SCAN_MODE.PICTURE);
                String str2 = picPath;
                VEBachQRCodeParam vEBachQRCodeParam = builder.LIZ;
                vEBachQRCodeParam.LIZ = str2;
                vEBachQRCodeParam.LJIIIIZZ = true;
                VEBachQRCodeParam vEBachQRCodeParamBuild = builder.build();
                Intrinsics.checkNotNull(vEBachQRCodeParamBuild, "null cannot be cast to non-null type com.ss.android.vesdk.algorithm.VEBachQRCodeParam");
                ScanPictureServiceImpl scanPictureServiceImpl = this.LIZ;
                int i4 = i;
                int i5 = i2;
                scanPictureServiceImpl.LIZ.config();
                int iLJIJ = c0rn7.LJIJ();
                if (i4 > iLJIJ || i5 > iLJIJ) {
                    vEBachQRCodeParamBuild.LIZIZ = iLJIJ;
                    vEBachQRCodeParamBuild.LIZJ = iLJIJ;
                }
                final ScanPictureServiceImpl scanPictureServiceImpl2 = this.LIZ;
                final int i6 = i;
                final int i7 = i2;
                VEBachQRCodeResult vEBachQRCodeResultDetectAndScanPicture = TEVideoUtils.detectAndScanPicture(c1762190vqg, vEBachQRCodeParamBuild, new TEVideoUtils.DetectQRCodeListener() { // from class: X.0RLh
                    @Override // com.ss.android.ttve.nativePort.TEVideoUtils.DetectQRCodeListener
                    public final void onDetectQRCodeResult(int i8, boolean z) {
                        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                        if (i8 < 0) {
                            scanPictureServiceImpl2.LIZ.log();
                            C697550RHq c697550RHq2 = C697550RHq.LIZ;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("detect error ret: ");
                            sb2.append(i8);
                            c697550RHq2.e("scan-picture", StringBuilderCache.release(sb2));
                            it.tryOnError(new RuntimeException("detect model error"));
                            return;
                        }
                        if (!z) {
                            scanPictureServiceImpl2.LIZ.log();
                            C697550RHq c697550RHq3 = C697550RHq.LIZ;
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("detect qrcode :");
                            sb3.append(z);
                            c697550RHq3.d("scan-picture", StringBuilderCache.release(sb3));
                            scanPictureServiceImpl2.LIZ.LIZIZ();
                            ScanMobHelper.LIZ.LJJIFFI(i6, i7, jCurrentTimeMillis2, z);
                            it.tryOnError(new RuntimeException("did`t detected qrcode"));
                            return;
                        }
                        scanPictureServiceImpl2.LIZ.log();
                        C697550RHq c697550RHq4 = C697550RHq.LIZ;
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("detect qrcode :");
                        sb4.append(z);
                        c697550RHq4.d("scan-picture", StringBuilderCache.release(sb4));
                        scanPictureServiceImpl2.LIZ.LIZIZ();
                        ScanMobHelper.LIZ.LJJIFFI(i6, i7, jCurrentTimeMillis2, z);
                    }
                });
                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                this.LIZ.LIZ.log();
                C697550RHq c697550RHq2 = C697550RHq.LIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("scan qrcode success cost ");
                sb2.append(jCurrentTimeMillis2);
                sb2.append(", result=");
                boolean z = false;
                if (vEBachQRCodeResultDetectAndScanPicture != null) {
                    i3 = 1;
                } else {
                    i3 = 0;
                }
                sb2.append(i3);
                c697550RHq2.d("scan-picture", StringBuilderCache.release(sb2));
                long afterAlgorithmDuring = -1;
                if (vEBachQRCodeResultDetectAndScanPicture != null) {
                    beforeAlgorithmDuring = vEBachQRCodeResultDetectAndScanPicture.getBeforeAlgorithmDuring();
                    algorithmDuring = vEBachQRCodeResultDetectAndScanPicture.getAlgorithmDuring();
                    afterAlgorithmDuring = vEBachQRCodeResultDetectAndScanPicture.getAfterAlgorithmDuring();
                } else {
                    beforeAlgorithmDuring = -1;
                    algorithmDuring = -1;
                }
                C675910QWk c675910QWk = new C675910QWk(beforeAlgorithmDuring, algorithmDuring, afterAlgorithmDuring);
                this.LIZ.LIZ.LIZIZ();
                ScanMobHelper scanMobHelper = ScanMobHelper.LIZ;
                String str3 = this.LIZJ;
                if (vEBachQRCodeResultDetectAndScanPicture == null || (result = vEBachQRCodeResultDetectAndScanPicture.getResult()) == null || result.length() == 0) {
                    z = true;
                }
                scanMobHelper.LJJIII(str3, jCurrentTimeMillis2, !z, false, i, i2, j, str, c675910QWk);
                it.onNext(CollectionsKt__CollectionsJVMKt.listOf(vEBachQRCodeResultDetectAndScanPicture));
                it.onComplete();
            }
        }).map(new AFunctionS449S0100000_16((Function1) new ALambdaS900S0100000_16(this, 557), 9));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }

    public final Observable<List<ScanResult>> LIZIZ(final String enterFrom, final String str, final int i, final int i2, final long j, final String str2, final Bitmap bitmap, final boolean z, final boolean z2) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.LIZ.log();
        C697550RHq c697550RHq = C697550RHq.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("scan picture qrcode path: ");
        sb.append(str);
        c697550RHq.d("scan-picture", StringBuilderCache.release(sb));
        Observable<List<ScanResult>> map = Observable.create(new ObservableOnSubscribe() { // from class: X.0RMx
            /* JADX WARN: Removed duplicated region for block: B:52:0x0122  */
            @Override // io.reactivex.ObservableOnSubscribe
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void subscribe(io.reactivex.ObservableEmitter<java.util.List<com.ss.android.vesdk.algorithm.VEScanResult>> r27) {
                /*
                    Method dump skipped, instructions count: 315
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C698920RMx.subscribe(io.reactivex.ObservableEmitter):void");
            }
        }).map(new AFunctionS449S0100000_16((Function1) new ALambdaS900S0100000_16(this, 558), 9));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }
}
