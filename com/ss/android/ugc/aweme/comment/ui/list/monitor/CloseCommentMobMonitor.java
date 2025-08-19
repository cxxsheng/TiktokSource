package com.ss.android.ugc.aweme.comment.ui.list.monitor;

import X.C1049230dIk;
import X.C1049250dIm;
import X.C1058830dYE;
import X.C1059960da3;
import X.C967950bBe;
import X.InterfaceC1054140dQf;
import androidx.core.util.Consumer;
import com.ss.android.ugc.aweme.comment.ui.CommentListFragment;
import com.ss.android.ugc.aweme.comment.ui.list.monitor.CloseCommentMobMonitor;
import kotlin.jvm.internal.ALambdaS497S0200000_24;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class CloseCommentMobMonitor implements InterfaceC1054140dQf {
    public final C1049230dIk LIZ = new C1049230dIk();
    public C1049250dIm LIZIZ;

    @Override // X.InterfaceC1054140dQf
    public final void LIZ(final CommentListFragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        C1059960da3.LIZLLL(fragment, C967950bBe.class, new ALambdaS497S0200000_24(this, fragment, 53));
        C1059960da3.LJI(fragment, new Consumer(this) { // from class: X.0dPg
            public final /* synthetic */ CloseCommentMobMonitor LIZIZ;

            {
                this.LIZIZ = this;
            }

            @Override // androidx.core.util.Consumer
            public final void accept(Object obj) {
                Boolean bool = (Boolean) obj;
                if (fragment.isAdded()) {
                    if (bool.booleanValue()) {
                        this.LIZIZ.LIZ.LIZLLL();
                    } else {
                        this.LIZIZ.LIZ.LIZJ("other_type");
                    }
                }
            }
        });
        C1059960da3.LJFF(fragment, new ALambdaS908S0100000_24(this, 265));
        C1059960da3.LIZIZ(fragment, C1058830dYE.class, new ALambdaS908S0100000_24(this, 266));
    }
}
