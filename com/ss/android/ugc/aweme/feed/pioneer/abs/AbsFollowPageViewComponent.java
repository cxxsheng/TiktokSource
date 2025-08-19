package com.ss.android.ugc.aweme.feed.pioneer.abs;

import X.InterfaceC202376140l;
import android.view.View;
import android.view.ViewGroup;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public abstract class AbsFollowPageViewComponent extends AbsFollowPageComponent implements InterfaceC202376140l {
    public View d;
    public View e;

    @Override // X.InterfaceC202376140l
    public final void LJLI(View holder) {
        ViewGroup viewGroup;
        Intrinsics.checkNotNullParameter(holder, "holder");
        this.d = holder;
        if ((holder instanceof ViewGroup) && (viewGroup = (ViewGroup) holder) != null) {
            this.e = LJJJIL(viewGroup);
        }
    }
}
