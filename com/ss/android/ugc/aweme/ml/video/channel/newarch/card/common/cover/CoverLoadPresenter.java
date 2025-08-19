package com.ss.android.ugc.aweme.ml.video.channel.newarch.card.common.cover;

import X.AbstractC2204171B8i;
import X.C1B6F;
import X.InterfaceC1687100ttZ;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.bytedance.lighten.core.ImagePiplinePriority;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.c2page.common.C2Scene;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.video.channel.abtest.MLChannelFeedPerfOpt;
import com.ss.android.ugc.aweme.ml.video.channel.abtest.MLChannelPerfOpt1;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS300S0300000_26;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class CoverLoadPresenter extends AbstractC2204171B8i {
    public final InterfaceC1687100ttZ a;
    public View b;
    public String c;

    public CoverLoadPresenter(InterfaceC1687100ttZ config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.a = config;
    }

    @Override // X.AbstractC2204171B8i
    public final void onCardViewCreated(View itemView) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        super.onCardViewCreated(itemView);
        this.b = itemView;
    }

    /* JADX WARN: Code restructure failed: missing block: B:105:0x0237, code lost:
    
        if (X.C1B0L.LIZLLL.contains(r3) == false) goto L106;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0115  */
    /* JADX WARN: Type inference failed for: r0v6, types: [T, kotlin.Pair] */
    /* JADX WARN: Type inference failed for: r4v7, types: [T, kotlin.Pair] */
    @Override // X.AbstractC2204171B8i
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBindData(final com.ss.android.ugc.aweme.feed.model.Aweme r17) {
        /*
            Method dump skipped, instructions count: 624
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.ml.video.channel.newarch.card.common.cover.CoverLoadPresenter.onBindData(com.ss.android.ugc.aweme.feed.model.Aweme):void");
    }

    public final void LIZ(Aweme aweme, SmartImageView smartImageView, Pair<Integer, Integer> pair) {
        ImagePiplinePriority imagePiplinePriority;
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(this.a.LJII(aweme));
        lightenImageRequestBuilderLoad.LJJJ = true;
        if (MLChannelPerfOpt1.LIZ().LIZIZ() == 1) {
            imagePiplinePriority = ImagePiplinePriority.HIGH;
        } else {
            imagePiplinePriority = ImagePiplinePriority.MEDIUM;
        }
        lightenImageRequestBuilderLoad.LJJIIJZLJL = imagePiplinePriority;
        lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.CENTER_CROP);
        lightenImageRequestBuilderLoad.into(smartImageView);
        if (pair != null && !MLChannelFeedPerfOpt.LIZ().LJFF()) {
            lightenImageRequestBuilderLoad.resize(pair.getFirst().intValue(), pair.getSecond().intValue());
        }
        if (this.c != null) {
            lightenImageRequestBuilderLoad.LJIIZILJ = smartImageView.getDrawable();
        } else if (smartImageView.hasHierarchy()) {
            smartImageView.getHierarchy().setPlaceholderImage((Drawable) null);
        }
        Intrinsics.checkNotNull(lightenImageRequestBuilderLoad);
        C1B6F.LIZ(lightenImageRequestBuilderLoad, smartImageView, this.b, this.a.LIZIZ(aweme), aweme, C2Scene.HOMEPAGE_MEDIUM_VIDEO.getValue(), new CoverLoadPresenter$display$1(this.a), new ALambdaS877S0100000_46(this, 909), new ALambdaS300S0300000_26(this, aweme, smartImageView, 14), new ALambdaS857S0100000_26(this, 428), Integer.valueOf(getCardContext().LJFF()));
    }
}
