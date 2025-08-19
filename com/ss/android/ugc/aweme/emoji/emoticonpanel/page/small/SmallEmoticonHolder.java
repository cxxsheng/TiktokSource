package com.ss.android.ugc.aweme.emoji.emoticonpanel.page.small;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.emoji.base.BaseEmoji;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class SmallEmoticonHolder extends RecyclerView.ViewHolder {
    public final SmallPageVM a;
    public final RemoteImageView b;
    public BaseEmoji c;
    public int d;
    public Integer e;
    public boolean f;
    public final Lazy g;

    public final RemoteImageView h2() {
        RemoteImageView remoteImageView = this.b;
        if (remoteImageView != null) {
            remoteImageView.setVisibility(0);
        }
        return this.b;
    }

    public final RecyclerView i2() {
        return (RecyclerView) this.g.getValue();
    }

    public final void j2(boolean z) {
        boolean zIsComputingLayout;
        RecyclerView recyclerViewI2 = i2();
        if (recyclerViewI2 != null) {
            zIsComputingLayout = recyclerViewI2.isComputingLayout();
        } else {
            zIsComputingLayout = false;
        }
        RecyclerView recyclerViewI22 = i2();
        if (recyclerViewI22 != null && recyclerViewI22.getScrollState() == 0 && !zIsComputingLayout) {
            boolean z2 = !z;
            this.a.LIZ.LJIILL.setValue(Boolean.valueOf(z2));
            RecyclerView recyclerViewI23 = i2();
            if (recyclerViewI23 != null) {
                recyclerViewI23.setNestedScrollingEnabled(z);
            }
            RecyclerView recyclerViewI24 = i2();
            if (recyclerViewI24 != null) {
                recyclerViewI24.setLayoutFrozen(z2);
            }
            this.f = z2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SmallEmoticonHolder(View itemView, SmallPageVM smallPageModel) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(smallPageModel, "smallPageModel");
        this.a = smallPageModel;
        this.b = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.hl3);
        itemView.getContext();
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(itemView, 22));
        RemoteImageView remoteImageViewH2 = h2();
        if (remoteImageViewH2 != null) {
            remoteImageViewH2.setDrawingCacheEnabled(true);
        }
    }
}
