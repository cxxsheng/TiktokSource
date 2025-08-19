package com.ss.android.ugc.aweme.im.business.chat.msgcell.common;

import X.C05I4;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import com.ss.android.ugc.im.fps.ActionType;
import com.ss.android.ugc.im.fps.ImDropMonitor;
import java.util.List;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public abstract class StubCellUI<S extends C05I4> extends AbsCellUI<S> {
    public boolean hasInflated;
    public ViewStub mStubView;

    public abstract int getStubLayoutRes();

    public abstract void onStubViewCreated();

    public final boolean getHasInflated() {
        return this.hasInflated;
    }

    public final void inflate() {
        if (!this.hasInflated) {
            List<Long> list = ImDropMonitor.LIZ;
            ImDropMonitor.LJFF(ActionType.INFLATE_STUB_VIEW, new ALambdaS865S0100000_34(this, 423), new ALambdaS844S0100000_13(this, 310));
        }
    }

    public final void setHasInflated(boolean z) {
        this.hasInflated = z;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public final void onViewCreated(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onViewCreated(parent);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public final void onViewStubInflated(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewStubInflated(view);
        this.hasInflated = true;
        onStubViewCreated();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public final View onCreateView(Context context, ViewGroup itemView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        ViewStub viewStub = new ViewStub(context);
        viewStub.setLayoutResource(getStubLayoutRes());
        viewStub.setInflatedId(getContainerId());
        this.mStubView = viewStub;
        return viewStub;
    }
}
