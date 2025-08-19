package com.ss.android.ugc.aweme.ml.video.channel.banner;

import X.C0ME3;
import X.C1B6F;
import X.C2203761B6t;
import X.C2203771B6u;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.dux.banner.BannerData;
import com.bytedance.dux.banner.BannerViewHolder;
import com.bytedance.dux.banner.IBannerViewHolderFactory;
import com.bytedance.lighten.core.CacheChoice;
import com.bytedance.lighten.core.ImagePiplinePriority;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.c2page.common.C2Scene;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2CardContext;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.video.channel.abtest.MLChannelPerfOpt1;
import com.ss.android.ugc.aweme.ml.video.channel.banner.BigBannerViewHolder;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.MLBannerCoverPreloadExp;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.C2PreloadConfigExp;
import com.ss.android.ugc.aweme.ml.video.ui.MLCoverLoadWithColorImageView;
import com.ss.ugc.aweme.BannerCardCover;
import com.ss.ugc.aweme.MediumVideoBannerStruct;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;
import kotlin.jvm.internal.ALambdaS551S0200000_26;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class BigBannerViewHolder extends BannerViewHolder {
    public static final C2203761B6t k = new IBannerViewHolderFactory() { // from class: X.1B6t
        @Override // com.bytedance.dux.banner.IBannerViewHolderFactory
        public final String getKey() {
            return "_ml_banner";
        }

        @Override // com.bytedance.dux.banner.IBannerViewHolderFactory
        public final BannerViewHolder newInstance(ViewGroup parent) throws Throwable {
            Intrinsics.checkNotNullParameter(parent, "parent");
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d25c5, parent, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            return new BigBannerViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        }
    };
    public final Lazy h;
    public final Lazy i;
    public C0ME3 j;

    @Override // com.bytedance.dux.banner.BannerViewHolder
    public final void onViewRecycled() {
        super.onViewRecycled();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BigBannerViewHolder(View view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 883));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 885));
    }

    @Override // com.bytedance.dux.banner.BannerViewHolder
    public final void onBind(BannerData data) {
        String str;
        String strLJIIL;
        CacheChoice cacheChoice;
        ImagePiplinePriority imagePiplinePriority;
        List<String> list;
        Intrinsics.checkNotNullParameter(data, "data");
        C2203771B6u c2203771B6u = (C2203771B6u) data;
        c2203771B6u.getClass();
        this.j = c2203771B6u.d;
        MediumVideoBannerStruct mediumVideoBannerStruct = c2203771B6u.b;
        ((TextView) this.i.getValue()).setText(mediumVideoBannerStruct.desc);
        SmartImageView realImageView = ((MLCoverLoadWithColorImageView) this.h.getValue()).getRealImageView();
        BannerCardCover bannerCardCover = mediumVideoBannerStruct.cover;
        if (bannerCardCover == null || (list = bannerCardCover.urlList) == null || (str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) list)) == null) {
            str = "";
        }
        Integer numValueOf = null;
        if (MLBannerCoverPreloadExp.LIZ()) {
            strLJIIL = C2PreloadConfigExp.LIZJ.LJIIL();
        } else {
            strLJIIL = null;
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(str);
        lightenImageRequestBuilderLoad.LJJJ = true;
        if (strLJIIL == null) {
            cacheChoice = CacheChoice.DEFAULT;
        } else {
            cacheChoice = CacheChoice.CUSTOM;
        }
        lightenImageRequestBuilderLoad.LJJIJ = cacheChoice;
        lightenImageRequestBuilderLoad.LJJJJI = strLJIIL;
        if (MLChannelPerfOpt1.LIZ().LIZIZ() == 1) {
            imagePiplinePriority = ImagePiplinePriority.HIGH;
        } else {
            imagePiplinePriority = ImagePiplinePriority.MEDIUM;
        }
        lightenImageRequestBuilderLoad.LJJIIJZLJL = imagePiplinePriority;
        lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.CENTER_CROP);
        lightenImageRequestBuilderLoad.into(realImageView);
        C2CardContext c2CardContext = c2203771B6u.c;
        C0ME3 c0me3 = c2203771B6u.d;
        Intrinsics.checkNotNull(lightenImageRequestBuilderLoad);
        View view = this.itemView;
        Map mapEmptyMap = MapsKt__MapsKt.emptyMap();
        Aweme aweme = c2203771B6u.a;
        String value = C2Scene.HOMEPAGE_MEDIUM_VIDEO.getValue();
        ALambdaS877S0100000_46 aLambdaS877S0100000_46 = new ALambdaS877S0100000_46(c2CardContext, 884);
        ALambdaS551S0200000_26 aLambdaS551S0200000_26 = new ALambdaS551S0200000_26(c2CardContext, c0me3, 37);
        ALambdaS551S0200000_26 aLambdaS551S0200000_262 = new ALambdaS551S0200000_26(c2CardContext, c0me3, 38);
        if (c2CardContext != null) {
            numValueOf = Integer.valueOf(c2CardContext.LJFF());
        }
        C1B6F.LIZ(lightenImageRequestBuilderLoad, realImageView, view, mapEmptyMap, aweme, value, AFLambdaS319S0000000_21.get$arr$(390), aLambdaS877S0100000_46, aLambdaS551S0200000_26, aLambdaS551S0200000_262, numValueOf);
    }
}
