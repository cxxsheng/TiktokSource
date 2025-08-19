package com.ss.android.ugc.aweme.miniapp_impl.landingpage.v2;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.live_ad.utils.LiveAdUtilsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class d extends RecyclerView.ItemDecoration {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;

    public static final class a {
    }

    public d(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        int screenWidth = UIUtils.getScreenWidth(context);
        int dimension = (int) context.getResources().getDimension(R.dimen.__res_0x7f070837);
        this.a = dimension;
        int iLIZJ = LiveAdUtilsKt.LIZJ(context, 12.0f);
        int iLIZJ2 = LiveAdUtilsKt.LIZJ(context, 12.0f);
        this.b = iLIZJ2;
        int i = screenWidth - (iLIZJ * 2);
        this.c = ((i - (iLIZJ2 * 2)) - (dimension * 4)) / 3;
        this.d = i / 4;
        this.e = LiveAdUtilsKt.LIZJ(context, 16.0f);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
        Intrinsics.checkNotNullParameter(outRect, "outRect");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        super.getItemOffsets(outRect, view, parent, state);
        int childAdapterPosition = parent.getChildAdapterPosition(view);
        int i = childAdapterPosition % 4;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        int i2 = this.d;
                        int i3 = this.b;
                        outRect.left = (i2 - i3) - this.a;
                        outRect.right = i3;
                    }
                } else {
                    int i4 = this.d;
                    int i5 = this.a;
                    int i6 = this.c;
                    int i7 = this.b;
                    outRect.left = (i4 - i5) - (i6 - ((i4 - i7) - i5));
                    outRect.right = i6 - ((i4 - i7) - i5);
                }
            } else {
                int i8 = this.c;
                int i9 = this.d;
                int i10 = this.b;
                int i11 = this.a;
                outRect.left = i8 - ((i9 - i10) - i11);
                outRect.right = (i9 - i11) - (i8 - ((i9 - i10) - i11));
            }
        } else {
            int i12 = this.b;
            outRect.left = i12;
            outRect.right = (this.d - i12) - this.a;
        }
        if (childAdapterPosition < 4) {
            int i13 = this.e;
            outRect.top = i13;
            outRect.bottom = i13;
            return;
        }
        outRect.bottom = this.e;
    }
}
