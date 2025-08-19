package com.ss.android.ugc.aweme.mix.service;

import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.mix.refactor.inner.CompilationInnerActivity;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class CompilationDialogService implements ICompilationDialogService {
    public static volatile CompilationDialogService LIZ;

    public static CompilationDialogService LIZIZ() {
        if (LIZ == null) {
            synchronized (CompilationDialogService.class) {
                if (LIZ == null) {
                    LIZ = new CompilationDialogService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.mix.service.ICompilationDialogService
    public final boolean LIZ(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return activity instanceof CompilationInnerActivity;
    }
}
