package com.ss.android.ugc.aweme.im.sdk.media.utils;

import X.C568800MCl;
import X.InterfaceC1745160vPD;
import android.media.ExifInterface;
import bolts.TaskCompletionSource;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.service.model.MediaModel;
import kotlin.jvm.internal.ALambdaS486S0200000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class MediaLegalityCheckHelper {
    public static final /* synthetic */ int LIZ = 0;

    public static int LIZ(ExifInterface exifInterface) {
        if (HeliosOptimize.shouldSkip(100022, exifInterface)) {
            return exifInterface.getAttributeInt("Orientation", 0);
        }
        Object[] objArr = {"Orientation", 0};
        if (HeliosOptimize.shouldSkip(100022, exifInterface, objArr)) {
            return exifInterface.getAttributeInt("Orientation", 0);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;I)I");
        extraInfo.setHashTokenValue(-1432471026);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100022, "android/media/ExifInterface", "getAttributeInt", exifInterface, objArr, "int", extraInfo);
        return resultPreInvoke.isIntercept() ? ((Integer) resultPreInvoke.getReturnValue()).intValue() : exifInterface.getAttributeInt("Orientation", 0);
    }

    public static int LIZIZ(ExifInterface exifInterface) {
        if (HeliosOptimize.shouldSkip(100022, exifInterface)) {
            return exifInterface.getAttributeInt("Orientation", 0);
        }
        Object[] objArr = {"Orientation", 0};
        if (HeliosOptimize.shouldSkip(100022, exifInterface, objArr)) {
            return exifInterface.getAttributeInt("Orientation", 0);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;I)I");
        extraInfo.setHashTokenValue(-962142025);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100022, "android/media/ExifInterface", "getAttributeInt", exifInterface, objArr, "int", extraInfo);
        return resultPreInvoke.isIntercept() ? ((Integer) resultPreInvoke.getReturnValue()).intValue() : exifInterface.getAttributeInt("Orientation", 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0070 A[Catch: all -> 0x0146, TRY_ENTER, TryCatch #2 {all -> 0x0146, blocks: (B:21:0x0070, B:25:0x0089, B:22:0x007e, B:24:0x0084), top: B:63:0x007e }] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x007e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZJ(com.ss.android.ugc.aweme.im.service.model.MediaModel r15) {
        /*
            Method dump skipped, instructions count: 339
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.media.utils.MediaLegalityCheckHelper.LIZJ(com.ss.android.ugc.aweme.im.service.model.MediaModel):void");
    }

    public static boolean LIZLLL(MediaModel mediaModel, boolean z) {
        Intrinsics.checkNotNullParameter(mediaModel, "mediaModel");
        if (!mediaModel.isVideo()) {
            return false;
        }
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        if (platformAbility.getAvTools().LJJIL() == null) {
            if (platformAbility.getAvTools().LJIIZILJ()) {
                CrashlyticsWrapper.log("MediaLegalityCheck ensureVideoSizeInfoSync IExternService is null");
                return false;
            }
            if (z && !C568800MCl.LJFF()) {
                platformAbility.getAvTools().LJJIFFI();
                if (platformAbility.getAvTools().LJJIL() == null) {
                    CrashlyticsWrapper.log("MediaLegalityCheck ensureVideoSizeInfoSync  loadplugin finish ,but IExternService is null");
                    return false;
                }
            } else {
                CrashlyticsWrapper.log("MediaLegalityCheck ensureVideoSizeInfoSync toolsPlugin is not load, quick finish");
                return false;
            }
        }
        InterfaceC1745160vPD avTools = platformAbility.getAvTools();
        MediaHelper.INSTANCE.getClass();
        String strLJ = MediaHelper.LJ(mediaModel);
        Intrinsics.checkNotNull(strLJ);
        avTools.LJI(strLJ, new ALambdaS486S0200000_13(mediaModel, (MediaModel) taskCompletionSource, (TaskCompletionSource<Boolean>) 102));
        taskCompletionSource.getTask().waitForCompletion();
        Object result = taskCompletionSource.getTask().getResult();
        Intrinsics.checkNotNullExpressionValue(result, "getResult(...)");
        return ((Boolean) result).booleanValue();
    }
}
