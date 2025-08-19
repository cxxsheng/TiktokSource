package com.ss.android.ugc.aweme.album.als.search.holder;

import X.C0QRW;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class AlbumAuthorityViewHolder extends RecyclerView.ViewHolder {
    public static final /* synthetic */ int d = 0;
    public final FrameLayout a;
    public final C0QRW b;
    public final Lazy c;

    public final TextView h2() {
        Object value = this.c.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (TextView) value;
    }

    public AlbumAuthorityViewHolder(FrameLayout frameLayout, C0QRW c0qrw) {
        super(frameLayout);
        this.a = frameLayout;
        this.b = c0qrw;
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 158));
    }
}
