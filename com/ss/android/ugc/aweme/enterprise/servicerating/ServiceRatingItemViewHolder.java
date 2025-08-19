package com.ss.android.ugc.aweme.enterprise.servicerating;

import X.C14FG;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.Shader;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class ServiceRatingItemViewHolder extends RecyclerView.ViewHolder {
    public final View a;
    public final boolean b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;
    public final Lazy j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f9717m;
    public final Lazy n;
    public final Lazy o;
    public final Lazy p;
    public final Lazy q;
    public final Lazy r;
    public final int s;

    /* renamed from: t, reason: collision with root package name */
    public final String f9718t;
    public final String u;
    public final String v;
    public final String w;

    public final TextView i2() {
        return (TextView) this.l.getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ServiceRatingItemViewHolder(View view, boolean z) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        this.a = view;
        this.b = z;
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 162));
        this.c = lazy;
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, BalanceExecutionNormalLow.ID));
        Lazy lazy2 = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 175));
        this.e = lazy2;
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 170));
        Lazy lazy3 = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 164));
        this.g = lazy3;
        Lazy lazy4 = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 165));
        this.h = lazy4;
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 172));
        Lazy lazy5 = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 173));
        this.j = lazy5;
        Lazy lazy6 = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 174));
        this.k = lazy6;
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 161));
        Lazy lazy7 = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 163));
        this.f9717m = lazy7;
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 171));
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 169));
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 166));
        Lazy lazy8 = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 168));
        this.q = lazy8;
        Lazy lazy9 = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 167));
        this.r = lazy9;
        Context context = this.itemView.getContext();
        if (context != null) {
            ((View) lazy.getValue()).setBackgroundColor(C14FG.LIZ(R.color.__res_0x7f060004, context, z));
            ((TextView) lazy2.getValue()).setTextColor(C14FG.LIZ(R.color.TextPrimary, context, z));
            ((TextView) lazy3.getValue()).setTextColor(C14FG.LIZ(R.color.__res_0x7f060198, context, z));
            ((ImageView) lazy4.getValue()).setColorFilter(new PorterDuffColorFilter(C14FG.LIZ(R.color.__res_0x7f060198, context, z), PorterDuff.Mode.SRC_IN));
            ((TextView) lazy5.getValue()).setTextColor(C14FG.LIZ(R.color.__res_0x7f060198, context, z));
            ((TextView) lazy6.getValue()).setTextColor(C14FG.LIZ(R.color.__res_0x7f060198, context, z));
            i2().setTextColor(C14FG.LIZ(R.color.TextPrimary, context, z));
            ((TextView) lazy7.getValue()).setTextColor(C14FG.LIZ(R.color.__res_0x7f060188, context, z));
            ((TextView) lazy8.getValue()).setTextColor(C14FG.LIZ(R.color.__res_0x7f060188, context, z));
            ((TextView) lazy9.getValue()).setTextColor(C14FG.LIZ(R.color.TextPrimary, context, z));
        }
        this.s = 5;
        this.f9718t = "展开";
        this.u = "...";
        StringBuilder sb = StringBuilderCache.get();
        sb.append("...");
        sb.append("展开");
        this.v = StringBuilderCache.release(sb);
        this.w = "收起";
    }

    public static Bitmap h2(int i, int i2, Bitmap bitmap) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(width, height, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
        Paint paint = new Paint();
        float f = width;
        float f2 = height;
        paint.setShader(new LinearGradient(0.0f, 0.0f, f, f2, i, i2, Shader.TileMode.CLAMP));
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        canvas.drawRect(0.0f, 0.0f, f, f2, paint);
        return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
    }
}
