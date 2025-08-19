package com.ss.android.ugc.aweme.album.als.search.holder;

import X.C0QRW;
import X.C0QU6;
import X.C2268221DjV;
import android.util.TypedValue;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes9.dex */
public final class AlbumSearchPageViewHolder extends RecyclerView.ViewHolder {
    public static final int g = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 158.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    public static final int h = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 90.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    public static final int i = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    public static final int j = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    public final C0QRW a;
    public final Function0<C0QU6> b;
    public final Lazy c;
    public final Lazy d;
    public final LinearLayoutManager e;
    public final boolean f;

    public final RecyclerView h2() {
        Object value = this.d.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (RecyclerView) value;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AlbumSearchPageViewHolder(View itemView, C0QRW albumSearchDependency, Function0<C0QU6> albumSearchAction) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(albumSearchDependency, "albumSearchDependency");
        Intrinsics.checkNotNullParameter(albumSearchAction, "albumSearchAction");
        this.a = albumSearchDependency;
        this.b = albumSearchAction;
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(itemView, BalanceExecutionNormalLow.ID));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(itemView, 159));
        this.e = new LinearLayoutManager(itemView.getContext(), 0, false);
        this.f = C2268221DjV.LIZ().LJJLIIIJLJLI().isFontScaleMode();
    }
}
