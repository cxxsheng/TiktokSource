package com.ss.android.ugc.aweme.hotspot.lynx.horizontallist;

import X.AbstractC1326900kWb;
import X.C1326720kWJ;
import X.C1326920kWd;
import X.C1HGI;
import X.C2227308hI;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.horizon.base.IPlayController;
import com.bytedance.lighten.core.ImagePiplinePriority;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.horizon.api.ICommonHorizonView;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonModel;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS558S0200000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class HotSpotHorizontalPhotoViewHolder extends AbstractC1326900kWb {
    public static final /* synthetic */ int o = 0;
    public final SmartImageView i;
    public final FrameLayout j;
    public final TextView k;
    public final ViewGroup l;

    /* renamed from: m, reason: collision with root package name */
    public final C1326720kWJ f10428m;
    public final Lazy n;

    @Override // X.AbstractC1326900kWb
    public final void onDestroy() {
        ICommonHorizonView iCommonHorizonView = (ICommonHorizonView) this.n.getValue();
        if (iCommonHorizonView != null) {
            iCommonHorizonView.unbind();
        }
        this.f10428m.LIZIZ();
    }

    @Override // X.AbstractC1326900kWb
    public final void pausePlay() {
        IPlayController iPlayController = (IPlayController) this.n.getValue();
        if (iPlayController != null) {
            iPlayController.pauseLoop();
        }
        ViewUtils.LJIILIIL(this.i, 0);
        this.f10428m.LIZJ();
    }

    @Override // X.AbstractC1326900kWb
    public final void LIZLLL() {
        IPlayController iPlayController = (IPlayController) this.n.getValue();
        if (iPlayController != null) {
            iPlayController.startLoop(true);
        }
        ViewUtils.LJIILIIL(this.i, 8);
        Aweme aweme = this.c;
        if (aweme != null) {
            Video video = aweme.getVideo();
            if (video != null) {
                video.setSourceId(aweme.getAid());
            }
            C1326720kWJ.LIZ(this.f10428m, aweme);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HotSpotHorizontalPhotoViewHolder(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.s_4_res_0x7f0a7f21);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.i = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._4he_res_0x7f0ac5d5);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        FrameLayout frameLayout = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.j = frameLayout;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._2ks_res_0x7f0ab9be);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.k = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.l = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.tbe);
        C1326720kWJ c1326720kWJ = new C1326720kWJ(frameLayout, new FeedParam());
        c1326720kWJ.c = true;
        this.f10428m = c1326720kWJ;
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS558S0200000_33(itemView, this, 40));
    }

    @Override // X.AbstractC1326900kWb
    public final void h2(Aweme aweme, List<? extends Aweme> awemeList, C1326920kWd mViewParam, String taskId, int i) {
        UrlModel cover;
        long diggCount;
        AwemeStatistics statistics;
        Video video;
        Intrinsics.checkNotNullParameter(awemeList, "awemeList");
        Intrinsics.checkNotNullParameter(mViewParam, "mViewParam");
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        super.h2(aweme, awemeList, mViewParam, taskId, i);
        if (aweme != null && (video = aweme.getVideo()) != null) {
            cover = video.getCover();
        } else {
            cover = null;
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(cover));
        lightenImageRequestBuilderLoad.LJJIIJZLJL = ImagePiplinePriority.HIGH;
        lightenImageRequestBuilderLoad.callerId("HotSpotHorizontalItemViewHolder");
        lightenImageRequestBuilderLoad.into(this.i);
        lightenImageRequestBuilderLoad.display();
        TextView textView = this.k;
        Aweme aweme2 = this.c;
        if (aweme2 != null && (statistics = aweme2.getStatistics()) != null) {
            diggCount = statistics.getDiggCount();
        } else {
            diggCount = 0;
        }
        textView.setText(C1HGI.LIZIZ(diggCount));
        ICommonHorizonView iCommonHorizonView = (ICommonHorizonView) this.n.getValue();
        if (iCommonHorizonView != null) {
            iCommonHorizonView.bind(new CommonHorizonModel(aweme, null, 6));
        }
    }
}
