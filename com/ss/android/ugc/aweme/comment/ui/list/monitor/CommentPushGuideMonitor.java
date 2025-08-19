package com.ss.android.ugc.aweme.comment.ui.list.monitor;

import X.C1053600dPn;
import X.C1054010dQS;
import X.C1054100dQb;
import X.C1058770dY8;
import X.C1058790dYA;
import X.C1059960da3;
import X.InterfaceC1043530d9Y;
import X.InterfaceC1054140dQf;
import androidx.core.util.Consumer;
import com.ss.android.ugc.aweme.comment.experiment.CommentSinglePushGuideExperiment;
import com.ss.android.ugc.aweme.comment.list.event.CustomEventDispatcherKt;
import com.ss.android.ugc.aweme.comment.ui.CommentListFragment;
import kotlin.jvm.internal.ALambdaS497S0200000_24;
import kotlin.jvm.internal.ALambdaS549S0200000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class CommentPushGuideMonitor implements InterfaceC1054140dQf {
    public boolean LIZ = true;
    public C1053600dPn LIZIZ;

    @Override // X.InterfaceC1054140dQf
    public final void LIZ(final CommentListFragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        C1059960da3.LIZLLL(fragment, C1058770dY8.class, new ALambdaS497S0200000_24(fragment, this, 56));
        InterfaceC1043530d9Y interfaceC1043530d9YZV = fragment.zV();
        if (interfaceC1043530d9YZV != null) {
            CustomEventDispatcherKt.LIZIZ(interfaceC1043530d9YZV, C1054100dQb.class, fragment, new Consumer() { // from class: X.0dPy
                @Override // androidx.core.util.Consumer
                public final void accept(Object obj) {
                    if (this.LIZ.LIZ) {
                        if (CommentSinglePushGuideExperiment.LIZ().LIZ() && this.LIZ.LIZIZ == null) {
                            this.LIZ.LIZIZ = new C1053600dPn(CommentSinglePushGuideExperiment.LIZ().LIZJ() * 1000, new ALambdaS549S0200000_24(this.LIZ, fragment, 33));
                        }
                        C1053600dPn c1053600dPn = this.LIZ.LIZIZ;
                        if (c1053600dPn != null) {
                            c1053600dPn.LIZIZ();
                        }
                    }
                }
            });
        }
        InterfaceC1043530d9Y interfaceC1043530d9YZV2 = fragment.zV();
        if (interfaceC1043530d9YZV2 != null) {
            CustomEventDispatcherKt.LIZIZ(interfaceC1043530d9YZV2, C1054010dQS.class, fragment, new Consumer() { // from class: X.0dQF
                @Override // androidx.core.util.Consumer
                public final void accept(Object obj) {
                    C1053600dPn c1053600dPn = this.LIZ.LIZIZ;
                    if (c1053600dPn != null) {
                        c1053600dPn.LIZ();
                    }
                }
            });
        }
        C1059960da3.LIZIZ(fragment, C1058790dYA.class, new ALambdaS497S0200000_24(fragment, this, 57));
    }
}
