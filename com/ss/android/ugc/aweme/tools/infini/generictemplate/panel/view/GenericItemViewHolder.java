package com.ss.android.ugc.aweme.tools.infini.generictemplate.panel.view;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.facebook.drawee.generic.RoundingParams;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.property.CameraUIUnifyV1;
import com.ss.android.ugc.tools.CukaieManifest;
import com.ss.android.ugc.tools.utils.UIUtils;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class GenericItemViewHolder extends RecyclerView.ViewHolder {
    public static final RoundingParams o;
    public final View a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final int e;
    public final int f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;
    public final Lazy j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f13365m;
    public final int n;

    public final SimpleDraweeView h2() {
        Object value = this.i.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (SimpleDraweeView) value;
    }

    public final TextView i2() {
        Object value = this.h.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (TextView) value;
    }

    public final TextView j2() {
        Object value = this.g.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (TextView) value;
    }

    static {
        RoundingParams roundingParams = new RoundingParams();
        roundingParams.setCornersRadius(UIUtils.dip2Px(CukaieManifest.LIZ(), 8.0f));
        o = roundingParams;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GenericItemViewHolder(View view, boolean z, boolean z2, boolean z3) {
        ImageView imageView;
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        this.a = view;
        this.b = z;
        this.c = z2;
        this.d = z3;
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.e = (int) UIUtils.dip2Px(context, 56.0f);
        Context context2 = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        this.f = (int) UIUtils.dip2Px(context2, 74.0f);
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 992));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 991));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 988));
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 989));
        this.j = lazy;
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 986));
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 990));
        this.f13365m = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 987));
        Context context3 = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        this.n = (int) UIUtils.dip2Px(context3, 50.0f);
        if (CameraUIUnifyV1.LIZ() || z2) {
            Object value = lazy.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            View view2 = (View) value;
            if ((view2 instanceof ImageView) && (imageView = (ImageView) view2) != null) {
                imageView.setImageResource(R.drawable.__res_0x7f0822b2);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.kzn).setBackgroundResource(R.drawable.__res_0x7f080513);
            h2().getHierarchy().setRoundingParams(o);
            i2().setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(view.getResources(), R.color.white));
        }
    }
}
