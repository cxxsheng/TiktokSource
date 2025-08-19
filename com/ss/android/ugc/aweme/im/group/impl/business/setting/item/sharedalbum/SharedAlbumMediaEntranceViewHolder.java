package com.ss.android.ugc.aweme.im.group.impl.business.setting.item.sharedalbum;

import X.C2143108La;
import X.C555400Ljb;
import android.util.TypedValue;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.extension.ViewExtensionKt;
import com.ss.android.ugc.aweme.im.sdk.group.sharedalbum.SharedAlbumMediaBanStatusView;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes6.dex */
public final class SharedAlbumMediaEntranceViewHolder extends RecyclerView.ViewHolder {
    public final Lazy a;
    public final Lazy b;
    public final SmartImageView c;
    public final DmtTextView d;
    public final SharedAlbumMediaBanStatusView e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SharedAlbumMediaEntranceViewHolder(View itemView, C555400Ljb config) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(config, "config");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(itemView, 508));
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(itemView, 289));
        SmartImageView smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.cover);
        ViewExtensionKt.LJII(config.LIZ, config.LIZIZ, smartImageView);
        this.c = smartImageView;
        this.d = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._4gb_res_0x7f0ac5aa);
        SharedAlbumMediaBanStatusView sharedAlbumMediaBanStatusView = (SharedAlbumMediaBanStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.bmv);
        ViewExtensionKt.LJII(config.LIZ, config.LIZIZ, sharedAlbumMediaBanStatusView);
        sharedAlbumMediaBanStatusView.setRadius(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 6, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        sharedAlbumMediaBanStatusView.setTextSize(10.0f);
        this.e = sharedAlbumMediaBanStatusView;
        C2143108La.LIZ(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, r2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), smartImageView, true);
    }
}
