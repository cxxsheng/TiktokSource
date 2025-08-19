package com.ss.android.ugc.aweme.im.picker.rips.search.head;

import android.content.Context;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class FixedSizeLinearLayoutManager extends LinearLayoutManager {
    public int a;
    public final int b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FixedSizeLinearLayoutManager(Context context, boolean z) {
        super(context, 0, z);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = UserPublishActiveness.INVALID_VALUE;
        this.b = UserPublishActiveness.INVALID_VALUE;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void setMeasuredDimension(int i, int i2) {
        int i3;
        int i4;
        int i5 = this.a;
        if (i > i5 && i2 > (i4 = this.b)) {
            super.setMeasuredDimension(i5, i4);
            return;
        }
        if (i > i5 && i2 <= this.b) {
            super.setMeasuredDimension(i5, i2);
        } else if (i <= i5 && i2 > (i3 = this.b)) {
            super.setMeasuredDimension(i, i3);
        } else {
            super.setMeasuredDimension(i, i2);
        }
    }
}
