package com.ss.android.ugc.aweme.comment.util;

import X.C1052020dNF;
import X.C1053960dQN;
import X.C1054020dQT;
import X.C1056400dUJ;
import Y.AConsumerS111S0100000_24;
import Y.AObjectS162S0100000_24;
import androidx.fragment.app.Fragment;
import com.bytedance.android.ug.Log;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.internal.ALambdaS908S0100000_24;

/* loaded from: classes18.dex */
public final class CmtPlayController {
    public final Fragment LIZ;
    public CommentRoot<?> LIZIZ;
    public VideoCommentPageParam LIZJ;
    public Disposable LIZLLL;

    public final void LIZ() {
        Disposable disposable;
        if (!C1052020dNF.LJIJJ(this.LIZIZ) || ((disposable = this.LIZLLL) != null && !disposable.isDisposed())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("subscribe ");
            sb.append(this.LIZIZ);
            sb.append(' ');
            sb.append(this.LIZJ);
            Log.i("cmtPlayController", StringBuilderCache.release(sb));
            return;
        }
        Log.i("cmtPlayController", " unSubscribe run");
        Disposable disposable2 = this.LIZLLL;
        if (disposable2 != null) {
            disposable2.dispose();
        }
        Log.i("cmtPlayController", " subscribe run");
        this.LIZLLL = AppMonitor.INSTANCE.getActivityResumedOb().subscribe(new AConsumerS111S0100000_24(new ALambdaS908S0100000_24(this, 311), 20));
    }

    public CmtPlayController(Fragment fragment, CommentRoot<?> commentRoot, VideoCommentPageParam videoCommentPageParam) {
        this.LIZ = fragment;
        this.LIZIZ = commentRoot;
        this.LIZJ = videoCommentPageParam;
        if (fragment != null) {
            C1056400dUJ.LIZJ(C1053960dQN.class, fragment, new AObjectS162S0100000_24(this, 48));
            C1056400dUJ.LIZJ(C1054020dQT.class, fragment, new AObjectS162S0100000_24(this, 49));
        }
    }
}
