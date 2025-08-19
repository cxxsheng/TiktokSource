package com.ss.android.ugc.aweme.ml.video.channel.card.holder;

import X.C0M4N;
import X.C14II;
import X.C1BG0;
import X.C2226908hE;
import X.C2227308hI;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.lighten.core.ImagePiplinePriority;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.desc.utils.FeedDescExternalKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.video.channel.abtest.MLChannelPerfOpt1;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.PageLayoutSetting;
import com.ss.android.ugc.aweme.ml.video.channel.model.MLChannelStaticCardModel;
import com.ss.android.ugc.aweme.ml.video.channel.utils.CardUIUtilsKt;
import com.ss.android.ugc.aweme.ml.video.ui.MLCoverLoadWithColorImageView;
import com.ss.android.ugc.aweme.o.c2feed.core.callback.IC2DisplayListener;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.ugc.aweme.ChanFeedVideoStruct;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS245S0300000_22;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public class SpecialVideoCardHolder extends AbsDoubleColumnHolder {
    public final Lazy p;

    public void A2(Aweme aweme, TextView textView) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
    }

    public Integer C2(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.card.holder.AbsDoubleColumnHolder
    public final String m2(Aweme aweme) {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.card.holder.AbsDoubleColumnHolder, com.ss.android.ugc.aweme.o.c2feed.core.C2ItemViewHolder
    public final void i2() {
        super.i2();
        Object value = this.p.getValue();
        value.getClass();
        EventBusWrapper.unregister(value);
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.card.holder.AbsDoubleColumnHolder
    public final SmartImageView getCoverView() {
        MLCoverLoadWithColorImageView mLCoverLoadWithColorImageView = (MLCoverLoadWithColorImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.c5b);
        if (mLCoverLoadWithColorImageView != null) {
            return mLCoverLoadWithColorImageView.getRealImageView();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.card.holder.AbsDoubleColumnHolder
    public final C2226908hE q2(Aweme item) {
        UrlModel urlModel;
        Intrinsics.checkNotNullParameter(item, "item");
        ChanFeedVideoStruct chanFeedVideoStruct = item.chanFeedVideo;
        if (chanFeedVideoStruct != null) {
            urlModel = chanFeedVideoStruct.smallCardUrl;
        } else {
            urlModel = null;
        }
        C2226908hE c2226908hELIZ = C2227308hI.LIZ(urlModel);
        Intrinsics.checkNotNullExpressionValue(c2226908hELIZ, "convert(...)");
        return c2226908hELIZ;
    }

    public void z2(MLChannelStaticCardModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        ((C14II) this.p.getValue()).LIZ(model);
    }

    public void x2(Aweme aweme, TextView textView) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (textView != null) {
            textView.setText(CardUIUtilsKt.LJIIIZ(aweme));
        }
        if (!PageLayoutSetting.LJFF() && !PageLayoutSetting.LIZJ()) {
            if (textView != null) {
                textView.setLines(2);
            }
        } else {
            if (textView == null) {
                return;
            }
            textView.setMaxLines(2);
        }
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.card.holder.AbsDoubleColumnHolder
    public void r2(MLChannelStaticCardModel model, View itemView, int i) {
        ImagePiplinePriority imagePiplinePriority;
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Aweme aweme = model.a;
        if (aweme == null) {
            return;
        }
        k2(getCoverView(), model);
        SmartImageView smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.c6g);
        Integer numC2 = C2(aweme);
        if (numC2 != null) {
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(numC2.intValue());
            if (MLChannelPerfOpt1.LIZ().LIZIZ() == 1) {
                imagePiplinePriority = ImagePiplinePriority.HIGH;
            } else {
                imagePiplinePriority = ImagePiplinePriority.MEDIUM;
            }
            lightenImageRequestBuilderLoad.LJJIIJZLJL = imagePiplinePriority;
            lightenImageRequestBuilderLoad.callerId("ml_video_channel");
            lightenImageRequestBuilderLoad.into(smartImageView);
            lightenImageRequestBuilderLoad.display();
        }
        A2(aweme, (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.c6a));
        x2(aweme, (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.c5_));
        AbsDoubleColumnHolder.v2(itemView, aweme, new ALambdaS245S0300000_22(itemView, this, aweme, 39));
        l2(itemView, model);
        z2(model);
        if (C1BG0.LIZ()) {
            Iterator it = CollectionsKt__CollectionsKt.listOf((Object[]) new View[]{GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.c5a), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.c6g), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.rje), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ory)}).iterator();
            while (it.hasNext()) {
                C1BG0.LIZIZ((View) it.next());
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SpecialVideoCardHolder(View itemView, Fragment fragment, C0M4N c0m4n, IC2DisplayListener mDisplayListener) {
        super(itemView, fragment, c0m4n, mDisplayListener);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(mDisplayListener, "mDisplayListener");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.p = FeedDescExternalKt.LIZLLL(new ALambdaS864S0100000_33(itemView, 611));
    }
}
