package com.ss.android.ugc.aweme.choosemusic.list;

import android.content.Context;
import android.graphics.Rect;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.musicprovider.dependencies.IMusicExternalServiceKt;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class MusicListFragmentV2$initList$1 extends RecyclerView.ItemDecoration {
    public final Context a;
    public final int b;
    public final int c;
    public final int d;
    public final Lazy e;
    public final /* synthetic */ MusicListFragmentV2 f;

    public MusicListFragmentV2$initList$1(MusicListFragmentV2 musicListFragmentV2) {
        this.f = musicListFragmentV2;
        Context application = IMusicExternalServiceKt.LIZ().LIZIZ().getApplication();
        this.a = application;
        this.b = (int) UIUtils.dip2Px(application, 12.0f);
        this.c = (int) UIUtils.dip2Px(application, 4.0f);
        this.d = (int) UIUtils.dip2Px(application, 8.0f);
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 77));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void getItemOffsets(Rect outRect, int i, RecyclerView parent) {
        Intrinsics.checkNotNullParameter(outRect, "outRect");
        Intrinsics.checkNotNullParameter(parent, "parent");
        int itemViewType = this.f.uV().getItemViewType(i);
        if (itemViewType != 256) {
            if (itemViewType == 512) {
                outRect.top = ((Number) this.e.getValue()).intValue();
                outRect.bottom = ((Number) this.e.getValue()).intValue();
                return;
            }
            return;
        }
        outRect.top = this.b;
        outRect.bottom = this.c;
        int i2 = this.d;
        outRect.left = i2;
        outRect.right = i2;
    }
}
