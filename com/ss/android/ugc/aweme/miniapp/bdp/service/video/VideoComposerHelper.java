package com.ss.android.ugc.aweme.miniapp.bdp.service.video;

import android.media.ExifInterface;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;

/* loaded from: classes5.dex */
public final class VideoComposerHelper {
    public static final VideoComposerHelper LIZ = new VideoComposerHelper();

    public static int LIZIZ(ExifInterface exifInterface, String str) {
        if (HeliosOptimize.shouldSkip(100022, exifInterface)) {
            return exifInterface.getAttributeInt(str, 1);
        }
        Object[] objArr = {str, 1};
        if (HeliosOptimize.shouldSkip(100022, exifInterface, objArr)) {
            return exifInterface.getAttributeInt(str, 1);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;I)I");
        extraInfo.setHashTokenValue(1936756247);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100022, "android/media/ExifInterface", "getAttributeInt", exifInterface, objArr, "int", extraInfo);
        return resultPreInvoke.isIntercept() ? ((Integer) resultPreInvoke.getReturnValue()).intValue() : exifInterface.getAttributeInt(str, 1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:104:0x02f3  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x031c A[Catch: Exception -> 0x0341, TryCatch #6 {Exception -> 0x0341, blocks: (B:106:0x02f7, B:107:0x0316, B:109:0x031c, B:111:0x0329, B:112:0x032d, B:113:0x0331, B:115:0x0337), top: B:254:0x02f7 }] */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0337 A[Catch: Exception -> 0x0341, LOOP:8: B:113:0x0331->B:115:0x0337, LOOP_END, TRY_LEAVE, TryCatch #6 {Exception -> 0x0341, blocks: (B:106:0x02f7, B:107:0x0316, B:109:0x031c, B:111:0x0329, B:112:0x032d, B:113:0x0331, B:115:0x0337), top: B:254:0x02f7 }] */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0372  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0386  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x03f0  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x03fb  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0402  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x040e  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x04e7  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x04ff  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0574  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x057a  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x059b  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x0634  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0106 A[Catch: Exception -> 0x012b, TryCatch #2 {Exception -> 0x012b, blocks: (B:31:0x00e6, B:32:0x0100, B:34:0x0106, B:36:0x0113, B:38:0x011f), top: B:246:0x00e6 }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0236 A[Catch: Exception -> 0x0253, TryCatch #5 {Exception -> 0x0253, blocks: (B:73:0x0216, B:74:0x0230, B:76:0x0236), top: B:252:0x0216 }] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x02a5 A[Catch: Exception -> 0x02ca, TryCatch #3 {Exception -> 0x02ca, blocks: (B:90:0x0280, B:91:0x029f, B:93:0x02a5, B:95:0x02b2, B:96:0x02b6, B:97:0x02ba, B:99:0x02c0), top: B:248:0x0280 }] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x02c0 A[Catch: Exception -> 0x02ca, LOOP:6: B:97:0x02ba->B:99:0x02c0, LOOP_END, TRY_LEAVE, TryCatch #3 {Exception -> 0x02ca, blocks: (B:90:0x0280, B:91:0x029f, B:93:0x02a5, B:95:0x02b2, B:96:0x02b6, B:97:0x02ba, B:99:0x02c0), top: B:248:0x0280 }] */
    /* JADX WARN: Type inference failed for: r0v75, types: [T, java.util.concurrent.CountDownLatch] */
    /* JADX WARN: Type inference failed for: r10v26, types: [T, java.util.concurrent.CountDownLatch] */
    /* JADX WARN: Type inference failed for: r15v0, types: [T, java.util.concurrent.CountDownLatch] */
    /* JADX WARN: Type inference failed for: r15v9, types: [T, java.util.concurrent.CountDownLatch] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.ss.android.ugc.aweme.services.social.composer.VideoComposer LIZ(android.app.Activity r19, com.bytedance.bdp.cpapi.apt.api.miniappSe.handler.AbsUploadDouyinVideoDirectlyApiHandler.ParamParser r20, java.lang.String r21, java.lang.String r22) throws java.lang.InterruptedException {
        /*
            Method dump skipped, instructions count: 1601
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.miniapp.bdp.service.video.VideoComposerHelper.LIZ(android.app.Activity, com.bytedance.bdp.cpapi.apt.api.miniappSe.handler.AbsUploadDouyinVideoDirectlyApiHandler$ParamParser, java.lang.String, java.lang.String):com.ss.android.ugc.aweme.services.social.composer.VideoComposer");
    }
}
