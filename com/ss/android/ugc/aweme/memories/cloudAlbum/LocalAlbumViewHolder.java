package com.ss.android.ugc.aweme.memories.cloudAlbum;

import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.profile.util.ProfileLargeFontModeUtil;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class LocalAlbumViewHolder extends RecyclerView.ViewHolder {
    public final Lazy a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;

    public final SmartImageView h2() {
        Object value = this.a.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (SmartImageView) value;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LocalAlbumViewHolder(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(itemView, 345));
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(itemView, 346));
        this.b = lazy;
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(itemView, 530));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(itemView, 529));
        Object value = lazy.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        AppCompatTextView appCompatTextView = (AppCompatTextView) value;
        if (appCompatTextView != null) {
            ProfileLargeFontModeUtil.LIZ.getClass();
            appCompatTextView.setTextSize(0, ProfileLargeFontModeUtil.LJIIZILJ(12));
        }
    }
}
