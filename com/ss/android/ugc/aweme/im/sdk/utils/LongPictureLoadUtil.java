package com.ss.android.ugc.aweme.im.sdk.utils;

import X.C0IF4;
import X.C1740710vI2;
import X.C1745420vPd;
import X.C1866710yZG;
import X.C1900090zR6;
import X.C2293861Ejl;
import X.C470940ISb;
import X.C558560Loh;
import X.C559630LqQ;
import android.graphics.Bitmap;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImLongCoverRatioExperiment;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryPictureContent;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.story.opt.clarity.ClarityGear;
import com.ss.android.ugc.aweme.im.sdk.media.utils.MediaHelper;
import com.ss.android.ugc.aweme.im.service.model.PhotoParam;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.io.File;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__IndentKt;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes6.dex */
public final class LongPictureLoadUtil {
    public static final String LIZ;

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(C1740710vI2.LIZJ()).getPath());
        String str = File.separator;
        sb.append(str);
        sb.append("long_pic");
        sb.append(str);
        LIZ = StringBuilderCache.release(sb);
    }

    public static ClarityGear LJI(BaseContent baseContent) {
        ClarityGear defaultSize = ClarityGear.MEDIUM;
        Intrinsics.checkNotNullParameter(defaultSize, "defaultSize");
        if (baseContent != null && (baseContent instanceof StoryPictureContent) && C558560Loh.LIZ()) {
            StoryPictureContent storyPictureContent = (StoryPictureContent) baseContent;
            if (storyPictureContent.isLongPic() && C1745420vPd.LJIJI(storyPictureContent.getWidth(), storyPictureContent.getHeight())) {
                return ClarityGear.LONG;
            }
            return defaultSize;
        }
        return defaultSize;
    }

    public static String LJII(String str) {
        boolean z;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(LIZ);
        sb.append(str);
        String strRelease = StringBuilderCache.release(sb);
        if (!C1900090zR6.LIZ(strRelease)) {
            return null;
        }
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new LongPictureLoadUtil$getLongCoverPath$1(strRelease, null), 2, null);
        return strRelease;
    }

    public static boolean LJIIIIZZ(BaseContent baseContent) {
        if (!(baseContent instanceof StoryPictureContent)) {
            return false;
        }
        if (((StoryPictureContent) baseContent).getType() == 2703) {
            return false;
        }
        Lazy lazy = ImLongCoverRatioExperiment.LIZ;
        return ImLongCoverRatioExperiment.LIZIZ(r3.getWidth(), r3.getHeight());
    }

    public static boolean LJIIIZ(BaseContent baseContent) {
        if (!(baseContent instanceof StoryPictureContent) || !C558560Loh.LIZ()) {
            return false;
        }
        StoryPictureContent storyPictureContent = (StoryPictureContent) baseContent;
        if (!storyPictureContent.isLongPic() || !C1745420vPd.LJIJI(storyPictureContent.getWidth(), storyPictureContent.getHeight())) {
            return false;
        }
        return true;
    }

    public static String LJ(StoryPictureContent storyPictureContent, String defaultSize) {
        Intrinsics.checkNotNullParameter(defaultSize, "defaultSize");
        if (storyPictureContent != null && !Intrinsics.areEqual(defaultSize, "") && C558560Loh.LIZ() && storyPictureContent.isLongPic() && C1745420vPd.LJIJI(storyPictureContent.getWidth(), storyPictureContent.getHeight())) {
            return "long";
        }
        return defaultSize;
    }

    public static void LIZLLL(long j, String str) {
        File[] fileArrListFiles;
        if (str != null && !StringsKt__StringsKt.isBlank(str) && j > 0) {
            File file = new File(str);
            if (!file.exists() || !file.isDirectory() || (fileArrListFiles = file.listFiles()) == null || fileArrListFiles.length == 0) {
                return;
            }
            for (File file2 : fileArrListFiles) {
                if (file2.isFile() && file2.exists()) {
                    if (System.currentTimeMillis() - file2.lastModified() >= j) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2);
                    }
                } else {
                    LIZLLL(j, file2.getPath());
                }
            }
        }
    }

    public static void LJIIJ(PhotoParam photoParam, String source) {
        Intrinsics.checkNotNullParameter(photoParam, "photoParam");
        Intrinsics.checkNotNullParameter(source, "source");
        try {
            String availableUploadPath = MediaHelper.INSTANCE.getAvailableUploadPath(photoParam, 8);
            String strLJII = LJII(C0IF4.LIZIZ(availableUploadPath));
            if (IMExtensionsKt.isNonNullOrEmpty(strLJII)) {
                IMModuleTag iMModuleTag = IMModuleTag.LONG_PICTURE_COVER;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(" 命中历史缓存  不执行裁剪 isMainThread = ");
                sb.append(C470940ISb.LIZ());
                sb.append(" cachedPath = ");
                sb.append(strLJII);
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("is_find_cache", ProfileManager.VERSION);
                linkedHashMap.put("source", source);
                C1866710yZG.LJFF("im_long_picture_preload", linkedHashMap);
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (availableUploadPath != null && availableUploadPath.length() != 0) {
                int width = photoParam.getWidth();
                int height = photoParam.getHeight();
                float f = width;
                float f2 = height;
                boolean zLIZ = ImLongCoverRatioExperiment.LIZ(f, f2);
                boolean zLIZIZ = ImLongCoverRatioExperiment.LIZIZ(f, f2);
                IMModuleTag iMModuleTag2 = IMModuleTag.LONG_PICTURE_COVER;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(" preloadLongCover \n                filePath = ");
                sb2.append(availableUploadPath);
                sb2.append("\n                width = ");
                sb2.append(photoParam.getWidth());
                sb2.append("  height = ");
                sb2.append(photoParam.getHeight());
                sb2.append("\n                isLongPic = ");
                sb2.append(zLIZ);
                sb2.append(" isWidePic = ");
                sb2.append(zLIZIZ);
                sb2.append("\n                isMainThread = ");
                sb2.append(C470940ISb.LIZ());
                sb2.append("\n            ");
                IMLog2.LJIIJ(iMModuleTag2, StringsKt__IndentKt.trimIndent(StringBuilderCache.release(sb2)), null);
                if (!zLIZ) {
                    LIZJ(width, height, availableUploadPath);
                } else {
                    LIZIZ(width, height, availableUploadPath);
                }
                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("\n                长图封面裁剪成功  耗时 = ");
                sb3.append(jCurrentTimeMillis2);
                sb3.append("\n                ");
                IMLog2.LJIIJ(iMModuleTag2, StringsKt__IndentKt.trimIndent(StringBuilderCache.release(sb3)), null);
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                linkedHashMap2.put("duration", String.valueOf(jCurrentTimeMillis2));
                linkedHashMap2.put("is_find_cache", "0");
                linkedHashMap2.put("source", source);
                C1866710yZG.LJFF("im_long_picture_preload", linkedHashMap2);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.ut.lon30", "preloncov", "java/lang/Throwable", ProfileManager.VERSION);
            C559630LqQ.LJI(th, false, true, 4);
            IMModuleTag iMModuleTag3 = IMModuleTag.LONG_PICTURE_COVER;
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(" 长图封面裁剪失败 t = ");
            sb4.append(Log.getStackTraceString(th));
            IMLog2.LJIIJ(iMModuleTag3, StringBuilderCache.release(sb4), null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:21:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZIZ(int r5, int r6, java.lang.String r7) throws java.lang.Throwable {
        /*
            com.bytedance.ies.ugc.aha.util.AhaUtil$Companion r0 = com.bytedance.ies.ugc.aha.util.AhaUtil.Companion
            r0.getClass()
            android.graphics.Bitmap r4 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(r7)
            if (r4 != 0) goto Lc
            return
        Lc:
            X.0Man r0 = com.ss.android.ugc.aweme.im.sdk.abtest.IMLongCoverSizeSetting.LIZ()
            int r0 = r0.LIZIZ()
            if (r5 <= r0) goto L4a
            float r1 = (float) r0
            float r0 = (float) r5
            float r0 = r0 / r1
            float r2 = (float) r6
            float r2 = r2 / r0
            X.0Man r0 = com.ss.android.ugc.aweme.im.sdk.abtest.IMLongCoverSizeSetting.LIZ()
            int r3 = r0.LIZ()
            int r5 = (int) r1
            android.graphics.BitmapFactory$Options r1 = new android.graphics.BitmapFactory$Options
            r1.<init>()
            int r0 = (int) r2
            android.graphics.Bitmap r2 = X.C1745420vPd.LJIILJJIL(r7, r1, r5, r0)
            if (r2 == 0) goto L59
            r1 = r2
        L31:
            r0 = 0
            LIZ(r1, r7, r0, r5, r3)
            if (r2 == 0) goto L40
            boolean r0 = r2.isRecycled()
            if (r0 != 0) goto L40
            r2.recycle()
        L40:
            boolean r0 = r4.isRecycled()
            if (r0 != 0) goto L49
            r4.recycle()
        L49:
            return
        L4a:
            float r1 = (float) r5
            float r0 = (float) r0
            float r1 = r1 / r0
            X.0Man r0 = com.ss.android.ugc.aweme.im.sdk.abtest.IMLongCoverSizeSetting.LIZ()
            int r0 = r0.LIZ()
            float r0 = (float) r0
            float r0 = r0 * r1
            int r3 = (int) r0
            r2 = 0
        L59:
            r1 = r4
            goto L31
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.utils.LongPictureLoadUtil.LIZIZ(int, int, java.lang.String):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:21:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZJ(int r6, int r7, java.lang.String r8) throws java.lang.Throwable {
        /*
            com.bytedance.ies.ugc.aha.util.AhaUtil$Companion r0 = com.bytedance.ies.ugc.aha.util.AhaUtil.Companion
            r0.getClass()
            android.graphics.Bitmap r5 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(r8)
            if (r5 != 0) goto Lc
            return
        Lc:
            X.0Man r0 = com.ss.android.ugc.aweme.im.sdk.abtest.IMLongCoverSizeSetting.LIZ()
            int r0 = r0.LJ()
            r3 = 2
            if (r7 <= r0) goto L58
            float r2 = (float) r0
            float r0 = (float) r7
            float r0 = r0 / r2
            float r4 = (float) r6
            float r4 = r4 / r0
            X.0Man r0 = com.ss.android.ugc.aweme.im.sdk.abtest.IMLongCoverSizeSetting.LIZ()
            int r0 = r0.LIZLLL()
            float r0 = (float) r0
            float r1 = r4 - r0
            float r0 = (float) r3
            float r1 = r1 / r0
            int r1 = (int) r1
            X.0Man r0 = com.ss.android.ugc.aweme.im.sdk.abtest.IMLongCoverSizeSetting.LIZ()
            int r3 = r0.LIZLLL()
            int r7 = (int) r2
            android.graphics.BitmapFactory$Options r2 = new android.graphics.BitmapFactory$Options
            r2.<init>()
            int r0 = (int) r4
            android.graphics.Bitmap r0 = X.C1745420vPd.LJIILJJIL(r8, r2, r0, r7)
            if (r0 == 0) goto L6c
            r2 = r0
        L40:
            LIZ(r2, r8, r1, r3, r7)
            if (r0 == 0) goto L4e
            boolean r1 = r0.isRecycled()
            if (r1 != 0) goto L4e
            r0.recycle()
        L4e:
            boolean r0 = r5.isRecycled()
            if (r0 != 0) goto L57
            r5.recycle()
        L57:
            return
        L58:
            float r1 = (float) r7
            float r0 = (float) r0
            float r1 = r1 / r0
            X.0Man r0 = com.ss.android.ugc.aweme.im.sdk.abtest.IMLongCoverSizeSetting.LIZ()
            int r0 = r0.LIZLLL()
            float r2 = (float) r0
            float r2 = r2 * r1
            float r1 = (float) r6
            float r1 = r1 - r2
            float r0 = (float) r3
            float r1 = r1 / r0
            int r1 = (int) r1
            int r3 = (int) r2
            r0 = 0
        L6c:
            r2 = r5
            goto L40
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.utils.LongPictureLoadUtil.LIZJ(int, int, java.lang.String):void");
    }

    public static void LIZ(Bitmap bitmap, String str, int i, int i2, int i3) throws Throwable {
        String strLIZIZ = C0IF4.LIZIZ(str);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(LIZ);
        sb.append(strLIZIZ);
        String strRelease = StringBuilderCache.release(sb);
        IMModuleTag iMModuleTag = IMModuleTag.LONG_PICTURE_COVER;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(" preloadLongCover isLongIc\n                        x = ");
        sb2.append(i);
        sb2.append("  y = ");
        sb2.append(0);
        sb2.append("  targetWidth = ");
        sb2.append(i2);
        sb2.append("  dy = ");
        sb2.append(i3);
        sb2.append(" \n                        path = ");
        sb2.append(strRelease);
        sb2.append(" \n                        resName = ");
        sb2.append(strLIZIZ);
        sb2.append("\n                    ");
        IMLog2.LJIIJ(iMModuleTag, StringsKt__IndentKt.trimIndent(StringBuilderCache.release(sb2)), null);
        if (i + i2 > bitmap.getWidth()) {
            i2 = bitmap.getWidth() - i;
        }
        if (i3 > bitmap.getHeight()) {
            i3 = bitmap.getHeight();
        }
        AhaUtil.Companion.getClass();
        if (C2293861Ejl.LJIIIZ(bitmap)) {
            return;
        }
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmap, i, 0, i2, i3);
        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
        if (!bitmap.isRecycled() && !Intrinsics.areEqual(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, bitmap)) {
            bitmap.recycle();
        }
        C2293861Ejl.LJIILIIL(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, strRelease, Bitmap.CompressFormat.JPEG, 90);
        if (!bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.isRecycled()) {
            bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.recycle();
        }
    }
}
