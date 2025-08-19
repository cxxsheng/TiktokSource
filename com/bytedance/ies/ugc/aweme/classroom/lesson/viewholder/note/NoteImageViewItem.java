package com.bytedance.ies.ugc.aweme.classroom.lesson.viewholder.note;

import java.io.File;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class NoteImageViewItem {
    public final File LIZ;
    public final Map<String, String> LIZIZ;
    public String LIZJ;
    public final String LIZLLL;
    public final Lazy LJ;

    public NoteImageViewItem(File imageFile, Map<String, String> commonParams) {
        Intrinsics.checkNotNullParameter(imageFile, "imageFile");
        Intrinsics.checkNotNullParameter(commonParams, "commonParams");
        this.LIZ = imageFile;
        this.LIZIZ = commonParams;
        this.LIZLLL = imageFile.getPath();
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS839S0100000_8(this, 72));
    }
}
