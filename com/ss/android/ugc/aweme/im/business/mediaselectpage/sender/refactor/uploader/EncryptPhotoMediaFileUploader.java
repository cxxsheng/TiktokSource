package com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.refactor.uploader;

import X.C1744480vO7;
import X.C1744490vO8;
import X.C1744520vOB;
import X.C1744560vOF;
import X.C1744590vOI;
import X.C1744610vOK;
import X.C1744750vOY;
import X.C1744840vOh;
import X.C1744940vOr;
import X.C1900090zR6;
import X.C558610Lom;
import X.C558620Lon;
import X.C559630LqQ;
import X.InterfaceC1745100vP7;
import X.InterfaceC558330LoK;
import X.InterfaceC558370LoO;
import X.InterfaceC579730Mhk;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.MultimediaSendLogger;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.uploader.ttupload.UploadManager;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImLongCoverRatioExperiment;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS4S1410000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class EncryptPhotoMediaFileUploader extends EncryptCommonMediaFileUploader {
    @Override // com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.refactor.uploader.EncryptCommonMediaFileUploader
    public final void LIZIZ(C1744610vOK uploadContext, InterfaceC558370LoO uploadCallback) {
        boolean z;
        Intrinsics.checkNotNullParameter(uploadContext, "uploadContext");
        Intrinsics.checkNotNullParameter(uploadCallback, "uploadCallback");
        C1744480vO7 c1744480vO7 = uploadContext.LIZ;
        if (!(c1744480vO7 instanceof C1744520vOB)) {
            return;
        }
        IMLog2.LJIIJ(IMModuleTag.NEW_IM_MEDIA_SEND, "EncrptPhotoFileUploader uploadFile start ", null);
        C1744490vO8 c1744490vO8 = ((C1744520vOB) c1744480vO7).LJIILLIIL;
        if (c1744490vO8 != null) {
            z = c1744490vO8.LJ;
        } else {
            z = false;
        }
        String str = c1744480vO7.LJIIIIZZ;
        String str2 = c1744480vO7.LJIIIZ;
        if (!C1900090zR6.LIZ(str)) {
            final ALambdaS4S1410000_34 aLambdaS4S1410000_34 = new ALambdaS4S1410000_34(str2, uploadContext, this, c1744480vO7, uploadCallback, z, 1);
            C1744750vOY.LJFF().LIZLLL(str2, z, false, new InterfaceC1745100vP7() { // from class: X.0K3i
                @Override // X.InterfaceC1745100vP7
                public final void onError(String errorMsg) {
                    Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
                    aLambdaS4S1410000_34.invoke(null);
                    IMModuleTag iMModuleTag = IMModuleTag.NEW_IM_MEDIA_SEND;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("encodePicture errorMsg ");
                    sb.append(errorMsg);
                    IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                }

                @Override // X.InterfaceC1745100vP7
                public final void LIZ(C1744920vOp c1744920vOp) {
                    String str3;
                    Long l;
                    long jLongValue;
                    Long l2;
                    if (c1744920vOp != null) {
                        str3 = c1744920vOp.LIZJ;
                    } else {
                        str3 = null;
                    }
                    IMModuleTag iMModuleTag = IMModuleTag.NEW_IM_MEDIA_SEND;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("encodePicture onResult compressPath ");
                    sb.append(str3);
                    IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("encodePicture onResult encodeTime ");
                    if (c1744920vOp != null) {
                        l = c1744920vOp.LJ;
                    } else {
                        l = null;
                    }
                    sb2.append(l);
                    IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb2), null);
                    Function1<Pair<String, Long>, Unit> function1 = aLambdaS4S1410000_34;
                    if (c1744920vOp != null && (l2 = c1744920vOp.LJ) != null) {
                        jLongValue = l2.longValue();
                    } else {
                        jLongValue = 0;
                    }
                    function1.invoke(new Pair<>(str3, Long.valueOf(jLongValue)));
                }
            });
            return;
        }
        MultimediaSendLogger multimediaSendLogger = MultimediaSendLogger.LIZ;
        C1744590vOI c1744590vOI = new C1744590vOI(uploadContext);
        multimediaSendLogger.getClass();
        MultimediaSendLogger.LIZJ(c1744590vOI);
        LIZLLL(str2, str, (C1744520vOB) c1744480vO7, uploadCallback, z, 0L);
    }

    public static void LIZLLL(String str, String str2, C1744520vOB c1744520vOB, InterfaceC558370LoO interfaceC558370LoO, boolean z, long j) {
        boolean z2;
        boolean z3;
        int i;
        String str3 = str2;
        if (!C1900090zR6.LIZ(str3) && !C1900090zR6.LIZ(str)) {
            str3 = "";
        }
        InterfaceC558330LoK interfaceC558330LoK = null;
        int i2 = 0;
        if (!C1900090zR6.LIZ(str3)) {
            if ((interfaceC558370LoO instanceof InterfaceC579730Mhk) && interfaceC558370LoO != null) {
                C558610Lom c558610Lom = new C558610Lom(1);
                c558610Lom.LIZ(-7L);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("originPath checkFileExists! ");
                sb.append(str);
                String strRelease = StringBuilderCache.release(sb);
                C558620Lon c558620Lon = c558610Lom.LIZ;
                c558620Lon.LIZJ = strRelease;
                c558620Lon.LIZLLL = "EncryptPhotoFileUploader-uploadFile";
                interfaceC558370LoO.LIZJ(c558620Lon);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("EncryptPhotoFileUploader no file ");
            sb2.append(str3);
            C559630LqQ.LJFF(StringBuilderCache.release(sb2), false, false, false, 14);
            return;
        }
        C1744490vO8 c1744490vO8 = c1744520vOB.LJIILLIIL;
        C1744840vOh c1744840vOh = new C1744840vOh(null, 31);
        C1744940vOr c1744940vOr = new C1744940vOr(0);
        if (c1744490vO8 != null) {
            z2 = c1744490vO8.LIZ;
        } else {
            z2 = false;
        }
        c1744840vOh.LIZ = z2;
        if (c1744490vO8 != null) {
            z3 = c1744490vO8.LIZIZ;
            i = c1744490vO8.LIZJ;
            i2 = c1744490vO8.LIZLLL;
        } else {
            z3 = false;
            i = 0;
        }
        c1744840vOh.LIZIZ = z3;
        if (C1744560vOF.LIZ()) {
            float f = i;
            float f2 = i2;
            c1744840vOh.LIZJ = ImLongCoverRatioExperiment.LIZ(f, f2);
            c1744840vOh.LIZLLL = ImLongCoverRatioExperiment.LIZIZ(f, f2);
            c1744940vOr.LIZ = i;
            c1744940vOr.LIZIZ = i2;
        }
        IMModuleTag iMModuleTag = IMModuleTag.NEW_IM_MEDIA_SEND;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("finalUploadPath ");
        sb3.append(str3);
        sb3.append("  size ");
        sb3.append(C1900090zR6.LJIIJJI(str3));
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb3), null);
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("originPath ");
        sb4.append(str);
        sb4.append(" size ");
        sb4.append(C1900090zR6.LJIIJJI(str));
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb4), null);
        c1744520vOB.LJI = System.currentTimeMillis();
        c1744520vOB.LIZJ = j;
        UploadManager uploadManagerLIZJ = UploadManager.LIZJ();
        if (interfaceC558370LoO instanceof InterfaceC558330LoK) {
            interfaceC558330LoK = (InterfaceC558330LoK) interfaceC558370LoO;
        }
        uploadManagerLIZJ.LJII(str3, 1, 3, interfaceC558330LoK, str, z, false, c1744840vOh, c1744940vOr);
    }
}
