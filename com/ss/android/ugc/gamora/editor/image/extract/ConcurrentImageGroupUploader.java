package com.ss.android.ugc.gamora.editor.image.extract;

import X.C1374160lkp;
import X.C1776250wDM;
import X.C1881940yxp;
import X.C1881950yxq;
import X.C1882000yxv;
import X.C1G59;
import X.C21442218oz;
import X.C532740Ko9;
import X.C754240TbX;
import X.InterfaceC1881990yxu;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.shortvideo.UploadImageConfig;
import com.ss.android.ugc.aweme.shortvideo.UploadSettingConfig;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.bduploader.BDImageInfo;
import com.ss.bduploader.BDImageUploader;
import com.ss.bduploader.BDImageUploaderListener;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS352S0300000_37;
import kotlin.jvm.internal.ALambdaS974S0100000_37;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes32.dex */
public final class ConcurrentImageGroupUploader {
    public static final /* synthetic */ int LJIIIIZZ = 0;
    public final List<String> LIZ;
    public final UploadImageConfig LIZIZ;
    public final UploadSettingConfig LIZJ;
    public final String LIZLLL;
    public final InterfaceC1881990yxu LJ;
    public final Map<String, Integer> LJFF;
    public final Map<String, BDImageInfo> LJI;
    public final C754240TbX LJII;

    public final void LIZ() {
        if (this.LIZ.isEmpty()) {
            Throwable th = new Throwable();
            CreativeMonitorExperiment creativeMonitorExperiment = CreativeMonitorExperiment.LIZ;
            EnsureManager.ensureNotReachHere(th, "EditPageImageExtractor empty imagePaths");
            return;
        }
        LIZIZ(new C1882000yxv(0, RangesKt___RangesKt.coerceAtMost(10, this.LIZ.size())));
    }

    public final void LIZIZ(final C1882000yxv c1882000yxv) throws Exception {
        try {
            final BDImageUploader bDImageUploaderLJ = C21442218oz.LJ(this.LIZIZ, this.LIZJ, this.LIZLLL);
            try {
                bDImageUploaderLJ.setListener(new BDImageUploaderListener() { // from class: com.ss.android.ugc.gamora.editor.image.extract.ConcurrentImageGroupUploader$startUpload$1
                    @Override // com.ss.bduploader.BDImageUploaderListener
                    public final int imageUploadCheckNetState(int i, int i2) {
                        return C532740Ko9.LIZIZ("ImageGroupUploader");
                    }

                    @Override // com.ss.bduploader.BDImageUploaderListener
                    public final void onLog(int i, int i2, String str) {
                        C1G59.LIZLLL(C1776250wDM.LIZIZ, "ttmn", str);
                    }

                    @Override // com.ss.bduploader.BDImageUploaderListener
                    public final void onNotify(int i, final long j, BDImageInfo bDImageInfo) throws Exception {
                        if (i != 0) {
                            if (i != 1) {
                                if (i != 6) {
                                    if (i == 7) {
                                        ConcurrentImageGroupUploader concurrentImageGroupUploader = this.LIZ;
                                        BDImageUploader bDImageUploader = bDImageUploaderLJ;
                                        LIZ(bDImageInfo, concurrentImageGroupUploader, bDImageUploader, c1882000yxv, "ImageFail", new ALambdaS352S0300000_37(concurrentImageGroupUploader, bDImageUploader, bDImageInfo, 6));
                                        C1374160lkp.LIZJ();
                                        return;
                                    }
                                    return;
                                }
                                ConcurrentImageGroupUploader concurrentImageGroupUploader2 = this.LIZ;
                                LIZ(bDImageInfo, concurrentImageGroupUploader2, bDImageUploaderLJ, c1882000yxv, "ImageComplete", new ALambdaS974S0100000_37(concurrentImageGroupUploader2, 44));
                                C1374160lkp.LIZJ();
                                return;
                            }
                            final ConcurrentImageGroupUploader concurrentImageGroupUploader3 = this.LIZ;
                            LIZ(bDImageInfo, concurrentImageGroupUploader3, bDImageUploaderLJ, c1882000yxv, "ImageProgress", new Function2<Integer, BDImageInfo, Unit>() { // from class: com.ss.android.ugc.gamora.editor.image.extract.ConcurrentImageGroupUploader$startUpload$1$onNotify$3
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(Integer num, BDImageInfo bDImageInfo2) {
                                    final int iIntValue = num.intValue();
                                    Intrinsics.checkNotNullParameter(bDImageInfo2, "<unused var>");
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append(concurrentImageGroupUploader3.LIZLLL);
                                    sb.append(" index:");
                                    sb.append(iIntValue);
                                    sb.append(" progress: ");
                                    sb.append((int) j);
                                    String msg = StringBuilderCache.release(sb);
                                    Intrinsics.checkNotNullParameter(msg, "msg");
                                    final ConcurrentImageGroupUploader concurrentImageGroupUploader4 = concurrentImageGroupUploader3;
                                    C754240TbX c754240TbX = concurrentImageGroupUploader4.LJII;
                                    final long j2 = j;
                                    C754240TbX.LIZ(c754240TbX, new Function0<Unit>() { // from class: com.ss.android.ugc.gamora.editor.image.extract.ConcurrentImageGroupUploader$startUpload$1$onNotify$3.1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(0);
                                        }

                                        @Override // kotlin.jvm.functions.Function0
                                        public /* bridge */ /* synthetic */ Unit invoke() {
                                            ConcurrentImageGroupUploader concurrentImageGroupUploader5 = concurrentImageGroupUploader4;
                                            InterfaceC1881990yxu interfaceC1881990yxu = concurrentImageGroupUploader5.LJ;
                                            int i2 = iIntValue;
                                            concurrentImageGroupUploader5.LJFF.put(concurrentImageGroupUploader5.LIZ.get(i2), Integer.valueOf((int) j2));
                                            Iterator it = ((LinkedHashMap) concurrentImageGroupUploader5.LJFF).values().iterator();
                                            while (it.hasNext()) {
                                                ((Number) it.next()).intValue();
                                            }
                                            concurrentImageGroupUploader5.LIZ.size();
                                            interfaceC1881990yxu.LIZ();
                                            return Unit.INSTANCE;
                                        }
                                    });
                                    return Unit.INSTANCE;
                                }
                            });
                            return;
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(this.LIZ.LIZLLL);
                        sb.append(" one group complete from:");
                        sb.append(c1882000yxv.LIZ);
                        sb.append(" size:");
                        sb.append(c1882000yxv.LIZIZ);
                        String msg = StringBuilderCache.release(sb);
                        Intrinsics.checkNotNullParameter(msg, "msg");
                        bDImageUploaderLJ.close();
                        C1882000yxv c1882000yxv2 = c1882000yxv;
                        if (c1882000yxv2.LIZ + c1882000yxv2.LIZIZ >= this.LIZ.LIZ.size()) {
                            ConcurrentImageGroupUploader concurrentImageGroupUploader4 = this.LIZ;
                            concurrentImageGroupUploader4.LJ.LIZIZ(new C1881940yxp(concurrentImageGroupUploader4.LJI));
                        } else {
                            ConcurrentImageGroupUploader concurrentImageGroupUploader5 = this.LIZ;
                            C1882000yxv c1882000yxv3 = c1882000yxv;
                            int i2 = c1882000yxv3.LIZ + c1882000yxv3.LIZIZ;
                            concurrentImageGroupUploader5.getClass();
                            concurrentImageGroupUploader5.LIZIZ(new C1882000yxv(i2, RangesKt___RangesKt.coerceAtMost(i2 + 10, concurrentImageGroupUploader5.LIZ.size()) - i2));
                        }
                        C1374160lkp.LIZJ();
                    }

                    public static final void LIZ(BDImageInfo bDImageInfo, ConcurrentImageGroupUploader concurrentImageGroupUploader, BDImageUploader bDImageUploader, C1882000yxv c1882000yxv2, String str, Function2<? super Integer, ? super BDImageInfo, Unit> function2) {
                        if (bDImageInfo == null) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(str);
                            sb.append(" and Null info ");
                            sb.append(concurrentImageGroupUploader.LIZLLL);
                            String strRelease = StringBuilderCache.release(sb);
                            Throwable th = new Throwable();
                            CreativeMonitorExperiment creativeMonitorExperiment = CreativeMonitorExperiment.LIZ;
                            EnsureManager.ensureNotReachHere(th, strRelease);
                            bDImageUploader.close();
                            ConcurrentImageGroupUploader.LIZJ(concurrentImageGroupUploader, bDImageInfo, strRelease);
                            return;
                        }
                        function2.invoke(Integer.valueOf(c1882000yxv2.LIZ + bDImageInfo.mFileIndex), bDImageInfo);
                    }
                });
                int i = c1882000yxv.LIZIZ;
                List<String> list = this.LIZ;
                int i2 = c1882000yxv.LIZ;
                bDImageUploaderLJ.setFilePath(i, (String[]) list.subList(i2, i2 + i).toArray(new String[0]));
                bDImageUploaderLJ.start();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.ga.ed.ima.ext3.con46", "stup", "java/lang/Exception", ProfileManager.VERSION);
                bDImageUploaderLJ.close();
                throw e;
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.ga.ed.ima.ext3.con46", "stup", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.LIZLLL);
            sb.append(' ');
            String message = e2.getMessage();
            if (message == null) {
                message = "init crash";
            }
            sb.append(message);
            LIZJ(this, null, StringBuilderCache.release(sb));
        }
    }

    public static final void LIZJ(ConcurrentImageGroupUploader concurrentImageGroupUploader, BDImageInfo bDImageInfo, String str) {
        InterfaceC1881990yxu interfaceC1881990yxu = concurrentImageGroupUploader.LJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(bDImageInfo);
        sb.append(", extra: ");
        sb.append(str);
        interfaceC1881990yxu.LIZIZ(new C1881950yxq(new RuntimeException(StringBuilderCache.release(sb))));
    }

    public ConcurrentImageGroupUploader(List<String> imagePaths, UploadImageConfig imageConfig, UploadSettingConfig settingConfig, String uploadScene, InterfaceC1881990yxu callback) {
        Intrinsics.checkNotNullParameter(imagePaths, "imagePaths");
        Intrinsics.checkNotNullParameter(imageConfig, "imageConfig");
        Intrinsics.checkNotNullParameter(settingConfig, "settingConfig");
        Intrinsics.checkNotNullParameter(uploadScene, "uploadScene");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ = imagePaths;
        this.LIZIZ = imageConfig;
        this.LIZJ = settingConfig;
        this.LIZLLL = uploadScene;
        this.LJ = callback;
        this.LJFF = new LinkedHashMap();
        this.LJI = new LinkedHashMap();
        this.LJII = new C754240TbX();
    }
}
