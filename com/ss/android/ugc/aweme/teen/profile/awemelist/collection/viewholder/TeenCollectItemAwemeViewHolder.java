package com.ss.android.ugc.aweme.teen.profile.awemelist.collection.viewholder;

import X.C1308570k32;
import X.C874400YBv;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.converter.BaseImageUrlModel;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS492S0200000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class TeenCollectItemAwemeViewHolder extends RecyclerView.ViewHolder {
    public final Function2<View, Aweme, Unit> a;
    public final SmartImageView b;
    public final TextView c;
    public final ImageView d;
    public final ImageView e;
    public final int f;
    public final int g;

    public final void bind(Aweme aweme) {
        UrlModel cover;
        long diggCount;
        int i;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Video video = aweme.getVideo();
        List<String> urlList = null;
        if (video != null) {
            cover = video.getCover();
        } else {
            cover = null;
        }
        if (cover != null) {
            urlList = cover.getUrlList();
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(new BaseImageUrlModel(urlList));
        int i2 = this.f;
        int i3 = this.g;
        lightenImageRequestBuilderLoad.LJIILIIL = i2;
        lightenImageRequestBuilderLoad.LJIILJJIL = i3;
        lightenImageRequestBuilderLoad.into(this.b);
        lightenImageRequestBuilderLoad.callerId("CollectionAwemeHolder");
        lightenImageRequestBuilderLoad.display();
        UiExtKt.LJIL(this.itemView, new ALambdaS492S0200000_19(this, aweme, 119));
        AwemeStatistics statistics = aweme.getStatistics();
        if (statistics != null) {
            diggCount = statistics.getDiggCount();
        } else {
            diggCount = 0;
        }
        String strLIZ = C874400YBv.LIZ(diggCount);
        if (C1308570k32.LIZIZ(aweme)) {
            strLIZ = "0";
        }
        this.c.setText(strLIZ);
        ImageView imageView = this.d;
        int i4 = 0;
        if (aweme.teenHotSpot != null) {
            i = 0;
        } else {
            i = 8;
        }
        imageView.setVisibility(i);
        ImageView imageView2 = this.e;
        if (aweme.getAwemeType() != 68) {
            i4 = 8;
        }
        imageView2.setVisibility(i4);
        this.b.setForeground(this.itemView.getContext().getDrawable(R.drawable.__res_0x7f085e46));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public TeenCollectItemAwemeViewHolder(View itemView, Function2<? super View, ? super Aweme, Unit> function2) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = function2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.cover);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.b = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._2wp_res_0x7f0abb9e);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.c = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.z3u);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.d = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.z8__res_0x7f0aaaa3);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.e = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        this.f = itemView.getWidth();
        this.g = itemView.getHeight();
    }
}
