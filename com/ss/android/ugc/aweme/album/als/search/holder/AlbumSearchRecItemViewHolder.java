package com.ss.android.ugc.aweme.album.als.search.holder;

import X.C736230Sna;
import android.content.Context;
import android.graphics.Typeface;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.dux.font.DuxFontHelper;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes9.dex */
public final class AlbumSearchRecItemViewHolder extends RecyclerView.ViewHolder {
    public static final int d = (int) C736230Sna.LIZ(90.0f);
    public static final float e = 14.0f;
    public static final float f = C736230Sna.LIZ(4.0f);
    public final FrameLayout a;
    public final Lazy b;
    public final Lazy c;

    public final SmartImageView h2() {
        Object value = this.b.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (SmartImageView) value;
    }

    static {
        C736230Sna.LIZ(20.0f);
        C736230Sna.LIZ(5.0f);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AlbumSearchRecItemViewHolder(FrameLayout container) {
        super(container);
        Intrinsics.checkNotNullParameter(container, "container");
        this.a = container;
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 161));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 162));
        DuxFontHelper duxFontHelper = DuxFontHelper.INSTANCE;
        Context context = container.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        duxFontHelper.getFont(context, "PingFang SC", new DuxFontHelper.Callback() { // from class: X.0QMs
            @Override // com.bytedance.dux.font.DuxFontHelper.Callback
            public final void onFailed(Throwable e2) {
                Intrinsics.checkNotNullParameter(e2, "e");
            }

            @Override // com.bytedance.dux.font.DuxFontHelper.Callback
            public final void onSuccess(final Typeface result) {
                Intrinsics.checkNotNullParameter(result, "result");
                final TextView textView = (TextView) this.LIZ.c.getValue();
                if (textView != null) {
                    TimonTransmit.android_view_View_post(textView, new Runnable() { // from class: X.0QMb
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            textView.setTypeface(result);
                        }
                    });
                }
            }
        }, "dux_typeface", 6000L);
    }
}
