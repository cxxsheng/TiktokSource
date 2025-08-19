package com.ss.android.ugc.aweme.shortvideo.upload;

import X.C2268221DjV;
import X.C745020T4f;
import bytedance.io.BdFileSystem;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class PublishDiskMonitor {
    public static C745020T4f LIZ;

    public static float LIZIZ() {
        float f = 1024L;
        return (BdFileSystem.LJII(C2268221DjV.LIZIZ()) / f) / f;
    }

    @JvmStatic
    public static final void LIZJ(String str) {
        if (str == null) {
            return;
        }
        LIZ = new C745020T4f(str, PublishType.Draft);
        ThreadExtensionKt.LIZIZ(AFLambdaS316S0000000_18.get$arr$(477));
    }

    @JvmStatic
    public static final void LIZLLL(String str) {
        if (str == null) {
            return;
        }
        LIZ = new C745020T4f(str, PublishType.DirectRecord);
        ThreadExtensionKt.LIZIZ(AFLambdaS316S0000000_18.get$arr$(478));
    }

    @JvmStatic
    public static final void LJFF(String str, String contentType) {
        Intrinsics.checkNotNullParameter(contentType, "contentType");
        if (str != null && LIZ != null) {
            LIZ(str, "onSyntheticStart");
            C745020T4f c745020T4f = LIZ;
            if (c745020T4f != null) {
                c745020T4f.LIZLLL = LIZIZ();
            }
            C745020T4f c745020T4f2 = LIZ;
        }
    }

    @JvmStatic
    public static final void LJ(long j, String str) {
        if (str != null && LIZ != null) {
            LIZ(str, "onSyntheticFinish");
            C745020T4f c745020T4f = LIZ;
            if (c745020T4f != null) {
                c745020T4f.LJ = LIZIZ();
            }
            C745020T4f c745020T4f2 = LIZ;
            if (c745020T4f2 != null) {
                float f = 1024L;
                c745020T4f2.LJFF = (j / f) / f;
            }
        }
    }

    public static void LIZ(String str, String str2) {
        String str3;
        C745020T4f c745020T4f = LIZ;
        if (c745020T4f != null && !Intrinsics.areEqual(str, c745020T4f.LIZ)) {
            C745020T4f c745020T4f2 = LIZ;
            Intrinsics.checkNotNull(c745020T4f2);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(c745020T4f2.LJI);
            sb.append(str2);
            sb.append(" creationId Error, start:");
            C745020T4f c745020T4f3 = LIZ;
            if (c745020T4f3 != null) {
                str3 = c745020T4f3.LIZ;
            } else {
                str3 = null;
            }
            sb.append(str3);
            sb.append(", now:");
            sb.append(str);
            String strRelease = StringBuilderCache.release(sb);
            Intrinsics.checkNotNullParameter(strRelease, "<set-?>");
            c745020T4f2.LJI = strRelease;
            C745020T4f c745020T4f4 = LIZ;
            if (c745020T4f4 != null) {
                c745020T4f4.LJII = false;
            }
        }
    }
}
