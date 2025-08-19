package com.ss.android.ugc.aweme.album.utils;

import O.O;
import X.C0JX0;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.tools.utils.FileAdapterUtils;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.File;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes5.dex */
public final class AlbumUtilsKt {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(68));

    public static final C0JX0 LIZ() {
        IExternalService orNull = IExternalService.Companion.getOrNull();
        if (orNull != null) {
            return orNull.albumService();
        }
        return null;
    }

    public static final String LIZIZ(MediaModel mediaModel) {
        if (mediaModel != null) {
            String fileLocalUriPath = mediaModel.getFileLocalUriPath();
            Intrinsics.checkNotNullExpressionValue(fileLocalUriPath, "getFileLocalUriPath(...)");
            if (StringsKt__StringsJVMKt.startsWith$default(fileLocalUriPath, MiPushMessage.KEY_CONTENT, false, 2, null)) {
                if (Intrinsics.areEqual(mediaModel.getRelativePath(), "/")) {
                    new StringBuilder();
                    String strC = O.C((String) LIZ.getValue(), File.separator, mediaModel.getFileName());
                    Intrinsics.checkNotNullExpressionValue(strC, "toString(...)");
                    return strC;
                }
                new StringBuilder();
                String strC2 = O.C((String) LIZ.getValue(), File.separator, mediaModel.getRelativePath(), mediaModel.getFileName());
                Intrinsics.checkNotNullExpressionValue(strC2, "toString(...)");
                return strC2;
            }
            String fileLocalUriPath2 = mediaModel.getFileLocalUriPath();
            Intrinsics.checkNotNull(fileLocalUriPath2);
            return fileLocalUriPath2;
        }
        return "";
    }

    public static final boolean LIZJ(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        System.nanoTime();
        System.currentTimeMillis();
        boolean zLJIJJ = false;
        try {
            if (StringsKt__StringsJVMKt.startsWith$default(path, "content://", false, 2, null)) {
                zLJIJJ = FileAdapterUtils.LJIJJ(path, null);
            } else {
                File file = new File(path);
                if (file.exists() && file.length() > 0) {
                    zLJIJJ = true;
                }
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.al.ut.alb14", "isfiexi1", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        Boolean boolValueOf = Boolean.valueOf(zLJIJJ);
        System.currentTimeMillis();
        System.nanoTime();
        return boolValueOf.booleanValue();
    }
}
