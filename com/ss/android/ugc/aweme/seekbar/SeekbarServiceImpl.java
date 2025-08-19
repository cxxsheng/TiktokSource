package com.ss.android.ugc.aweme.seekbar;

import X.InterfaceC1399450mPc;
import X.InterfaceC1665600tKt;
import com.ss.android.ugc.aweme.feed.ui.seekbar.ui.ChapterStoryProgressBarDrawer;
import com.ss.android.ugc.aweme.feed.ui.seekbar.ui.LVHighlightStoryProgressBarDrawer;
import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class SeekbarServiceImpl implements ISeekbarService {
    public static volatile SeekbarServiceImpl LIZ;

    public static SeekbarServiceImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (SeekbarServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new SeekbarServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.seekbar.ISeekbarService
    public final Set<InterfaceC1665600tKt> LIZ(InterfaceC1399450mPc progressBar) {
        Intrinsics.checkNotNullParameter(progressBar, "progressBar");
        return SetsKt__SetsKt.setOf((Object[]) new InterfaceC1665600tKt[]{new ChapterStoryProgressBarDrawer(progressBar), new LVHighlightStoryProgressBarDrawer(progressBar)});
    }
}
