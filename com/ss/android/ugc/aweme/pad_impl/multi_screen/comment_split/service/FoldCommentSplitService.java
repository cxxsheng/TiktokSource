package com.ss.android.ugc.aweme.pad_impl.multi_screen.comment_split.service;

import X.C2249351CuA;
import android.content.Context;
import android.util.TypedValue;
import com.GlobalProxyLancet;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.dux.window.bean.AvailableWindowSize;
import com.ss.android.ugc.aweme.pad_api.fold.feed.IFoldCommentSplitService;
import com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.SplitSupportMultiApps;
import com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.genre.comment.CommentContainerSplitExperiment;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes44.dex */
public final class FoldCommentSplitService implements IFoldCommentSplitService {
    public static volatile FoldCommentSplitService LIZ;

    public static FoldCommentSplitService LIZLLL() {
        if (LIZ == null) {
            synchronized (FoldCommentSplitService.class) {
                if (LIZ == null) {
                    LIZ = new FoldCommentSplitService();
                }
            }
        }
        return LIZ;
    }

    public FoldCommentSplitService() {
        MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 320, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    }

    @Override // com.ss.android.ugc.aweme.pad_api.fold.feed.IFoldCommentSplitService
    public final boolean LIZJ() {
        if (!SplitSupportMultiApps.LIZ()) {
            return false;
        }
        DuxWindowAdaptManager.INSTANCE.getClass();
        AvailableWindowSize availableWindowSizeLJI = DuxWindowAdaptManager.LJI(null);
        int i = C2249351CuA.LIZ;
        int i2 = availableWindowSizeLJI.LIZJ;
        if ((i2 * 1.0f) / availableWindowSizeLJI.LIZLLL <= 0.6666667f || i2 < C2249351CuA.LIZIZ) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.pad_api.fold.feed.IFoldCommentSplitService
    public final int LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (!SplitSupportMultiApps.LIZ() || !CommentContainerSplitExperiment.LIZ()) {
            return 0;
        }
        return C2249351CuA.LIZIZ(null);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x002b  */
    @Override // com.ss.android.ugc.aweme.pad_api.fold.feed.IFoldCommentSplitService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZIZ(android.content.Context r3) {
        /*
            r2 = this;
            boolean r0 = com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.SplitSupportMultiApps.LIZ()
            r1 = 0
            if (r0 != 0) goto L8
            return r1
        L8:
            boolean r0 = r3 instanceof androidx.fragment.app.FragmentActivity
            if (r0 != 0) goto L22
            boolean r0 = r3 instanceof android.content.ContextWrapper
            if (r0 == 0) goto L2b
            android.content.ContextWrapper r3 = (android.content.ContextWrapper) r3
            android.content.Context r0 = r3.getBaseContext()
            boolean r0 = r0 instanceof androidx.fragment.app.FragmentActivity
            if (r0 == 0) goto L2b
            android.content.Context r3 = r3.getBaseContext()
            boolean r0 = r3 instanceof androidx.fragment.app.FragmentActivity
            if (r0 == 0) goto L2b
        L22:
            boolean r0 = r3 instanceof com.ss.android.ugc.aweme.main.IMainActivity
            if (r0 != 0) goto L2d
            boolean r0 = r3 instanceof X.AnonymousClass1463
            if (r0 != 0) goto L2d
            return r1
        L2b:
            r3 = 0
            goto L22
        L2d:
            boolean r0 = com.ss.android.ugc.aweme.pad_impl.fold.utils.FoldUtils.LJI()
            if (r0 == 0) goto L42
            X.0doU r0 = X.C1068910doU.LIZIZ
            boolean r0 = r0.LJ()
            if (r0 != 0) goto L42
            boolean r0 = com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.genre.comment.CommentContainerSplitExperiment.LIZ()
            if (r0 == 0) goto L42
            r1 = 1
        L42:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.pad_impl.multi_screen.comment_split.service.FoldCommentSplitService.LIZIZ(android.content.Context):boolean");
    }
}
