package com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.video;

import X.C1752030vaI;
import X.C778970UaK;
import X.C778980UaL;
import com.bytedance.ies.abmock.SettingsManager;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class VideoSource {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(String str, C1752030vaI data) {
        String strValueOf;
        Intrinsics.checkNotNullParameter(data, "data");
        if (IMExtensionsKt.isNonNullOrEmpty(data.LJI)) {
            strValueOf = data.LJI;
        } else if (IMExtensionsKt.isNonNullOrEmpty(data.LIZJ)) {
            strValueOf = data.LIZJ;
        } else if (IMExtensionsKt.isNonNullOrEmpty(data.LIZLLL)) {
            strValueOf = data.LIZLLL;
        } else {
            strValueOf = String.valueOf(System.currentTimeMillis());
        }
        if (str == null) {
            str = "";
        }
        if (strValueOf == null) {
            strValueOf = String.valueOf(System.currentTimeMillis());
        }
        return C778970UaK.LIZ(new C778980UaL(str, strValueOf, SettingsManager.getInstance().getBooleanValue("im_video_encode_opt", true)));
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00fa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZIZ(com.bytedance.im.core.model.Message r10, X.C1752030vaI r11, kotlin.jvm.functions.Function0 r12) {
        /*
            Method dump skipped, instructions count: 350
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.video.VideoSource.LIZIZ(com.bytedance.im.core.model.Message, X.0vaI, kotlin.jvm.functions.Function0):void");
    }
}
