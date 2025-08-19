package com.ss.android.ugc.aweme.pad_impl.multi_screen.comment_split.service;

import X.AnonymousClass1463;
import X.C1068910doU;
import X.C2249351CuA;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.dux.window.bean.AvailableWindowSize;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.aweme.pad_api.multi_screen.comment_split.IPadCommentSplitService;
import com.ss.android.ugc.aweme.pad_impl.experiment.BugfixCommentSplitEnableExperiment;
import com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.SplitSupportMultiApps;
import com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.genre.comment.CommentContainerSplitExperiment;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class PadCommentSplitService implements IPadCommentSplitService {
    public static volatile PadCommentSplitService LIZIZ;
    public Boolean LIZ;

    public static PadCommentSplitService LIZJ() {
        if (LIZIZ == null) {
            synchronized (PadCommentSplitService.class) {
                if (LIZIZ == null) {
                    LIZIZ = new PadCommentSplitService();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.pad_api.multi_screen.comment_split.IPadCommentSplitService
    public final int LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (!SplitSupportMultiApps.LIZ() || context.getResources().getConfiguration().orientation != 2 || !CommentContainerSplitExperiment.LIZ()) {
            return 0;
        }
        return C2249351CuA.LIZIZ(null);
    }

    @Override // com.ss.android.ugc.aweme.pad_api.multi_screen.comment_split.IPadCommentSplitService
    public final boolean LIZIZ(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (!SplitSupportMultiApps.LIZ()) {
            return false;
        }
        boolean z = true;
        if (C1068910doU.LIZIZ.LJ() || !CommentContainerSplitExperiment.LIZ()) {
            return false;
        }
        if (!(activity instanceof IMainActivity) && !(activity instanceof AnonymousClass1463)) {
            return false;
        }
        Lazy lazy = BugfixCommentSplitEnableExperiment.LIZ;
        if (this.LIZ == null) {
            DuxWindowAdaptManager.INSTANCE.getClass();
            AvailableWindowSize availableWindowSizeLJI = DuxWindowAdaptManager.LJI(null);
            if (Math.max(availableWindowSizeLJI.getHeight(), availableWindowSizeLJI.getWidth()) < 834.0f) {
                z = false;
            }
            this.LIZ = Boolean.valueOf(z);
        }
        Boolean bool = this.LIZ;
        if (bool == null) {
            return false;
        }
        return bool.booleanValue();
    }
}
