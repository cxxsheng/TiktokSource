package com.bytedance.classroom.classroom_base.tools.constant;

import android.content.Context;
import com.GlobalProxyLancet;
import java.io.File;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class ClassroomDirs {
    public static File LIZ;
    public static File LIZIZ;
    public static File LIZJ;
    public static File LIZLLL;
    public static File LJ;

    static {
        new ClassroomDirs();
    }

    @JvmStatic
    public static final File LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        File file = LIZLLL;
        if (file == null) {
            file = new File(LIZLLL(context), "homework_media");
            LIZLLL = file;
        }
        if (!file.exists()) {
            file.mkdir();
        }
        return file;
    }

    @JvmStatic
    public static final File LIZIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        File file = LIZIZ;
        if (file == null) {
            file = new File(LIZLLL(context), "material");
            LIZIZ = file;
        }
        if (!file.exists()) {
            file.mkdir();
        }
        return file;
    }

    @JvmStatic
    public static final File LIZJ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        File file = LIZJ;
        if (file == null) {
            file = new File(LIZIZ(context), "resource");
            LIZJ = file;
        }
        if (!file.exists()) {
            file.mkdir();
        }
        return file;
    }

    @JvmStatic
    public static final File LIZLLL(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        File file = LIZ;
        if (file == null) {
            file = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context), "classroom");
            LIZ = file;
        }
        if (!file.exists()) {
            file.mkdir();
        }
        return file;
    }

    @JvmStatic
    public static final File subtitleDir(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        File file = LJ;
        if (file == null) {
            file = new File(LIZLLL(context), "subtitle");
            LJ = file;
        }
        if (!file.exists()) {
            file.mkdir();
        }
        return file;
    }
}
