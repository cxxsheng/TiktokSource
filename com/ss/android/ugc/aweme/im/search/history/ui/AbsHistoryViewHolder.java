package com.ss.android.ugc.aweme.im.search.history.ui;

import X.C1435805cv;
import X.C1511405p7;
import X.C1857220yJx;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.im.search.history.ui.AbsHistoryViewHolder;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes31.dex */
public abstract class AbsHistoryViewHolder extends RecyclerView.ViewHolder {
    public final C1857220yJx a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;

    public void l2() {
    }

    public final AvatarImageView j2() {
        Object value = this.c.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (AvatarImageView) value;
    }

    public final void k2() {
        TimonTransmit.android_view_View_postDelayed(this.itemView, new Runnable() { // from class: X.0yJq
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                AbsHistoryViewHolder absHistoryViewHolder = this.a;
                absHistoryViewHolder.a.a.Zk1(absHistoryViewHolder.getAdapterPosition());
                this.a.a.notifyDataSetChanged();
            }
        }, 1000L);
    }

    public final void hide() {
        Object value = this.b.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        ((View) value).setVisibility(8);
    }

    public final void show() {
        Object value = this.b.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        ((View) value).setVisibility(0);
    }

    public final void h2(boolean z) {
        int i;
        Object value = this.d.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        ImageView imageView = (ImageView) value;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        imageView.setVisibility(i);
    }

    public final void i2(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        Object value = this.e.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        ((TextView) value).setText(name);
        Object value2 = this.e.getValue();
        Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
        Object value3 = this.e.getValue();
        Intrinsics.checkNotNullExpressionValue(value3, "getValue(...)");
        C1435805cv.LIZJ((View) value2, String.valueOf(((AppCompatTextView) value3).getText()));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbsHistoryViewHolder(View itemView, C1857220yJx adapter) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        this.a = adapter;
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(itemView, 428));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(itemView, 778));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(itemView, 779));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(itemView, 429));
        C1511405p7.LIZIZ(itemView);
    }
}
