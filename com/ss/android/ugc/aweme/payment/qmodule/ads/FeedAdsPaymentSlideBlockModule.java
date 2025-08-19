package com.ss.android.ugc.aweme.payment.qmodule.ads;

import X.C1692800u2l;
import X.C1693010u36;
import X.C1693090u3E;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.exp.FeedPaymentIAASlideModeExp;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.payment.qpresenter.ads.FeedAdsPaymentSlideBlockPresenterV2;
import com.ss.android.ugc.aweme.playlet.mob.MobTrackerChain;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class FeedAdsPaymentSlideBlockModule extends QUIModule {
    public final FeedAdsPaymentSlideBlockPresenterV2 a;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final boolean handleVisibility(int i) {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "FeedAdsPaymentSlideBlockModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return this.a;
    }

    public FeedAdsPaymentSlideBlockModule() {
        super(R.id.ij__res_0x7f0a3b22);
        this.a = new FeedAdsPaymentSlideBlockPresenterV2();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final void onViewCreated(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        String desc;
        Context context;
        View view;
        if (qModel instanceof VideoItemParams) {
            VideoItemParams videoItemParams = (VideoItemParams) qModel;
            if (Intrinsics.areEqual(videoItemParams.getEventType(), "playlet")) {
                Aweme aweme = videoItemParams.getAweme();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("visibility ");
                FragmentActivity fragmentActivity = null;
                if (aweme != null) {
                    desc = aweme.getDesc();
                } else {
                    desc = null;
                }
                sb.append(desc);
                sb.append(" slide:");
                sb.append(MobTrackerChain.Companion.LJI(videoItemParams.getEventType(), "play_video_method"));
                StringBuilderCache.release(sb);
                if (!C1693090u3E.LJIILIIL(aweme) && Intrinsics.areEqual(MobTrackerChain.Companion.LJI(videoItemParams.getEventType(), "play_video_method"), "up_slide")) {
                    if (aweme != null && C1692800u2l.LIZLLL(aweme)) {
                        return 4;
                    }
                    C1693010u36 c1693010u36 = FeedPaymentIAASlideModeExp.LIZ;
                    QUIModule parent = getParent();
                    if (parent != null && (view = parent.getView()) != null) {
                        context = view.getContext();
                    } else {
                        context = null;
                    }
                    if (context instanceof FragmentActivity) {
                        fragmentActivity = (FragmentActivity) context;
                    }
                    if (FeedPaymentIAASlideModeExp.LIZJ(fragmentActivity, aweme)) {
                        return 0;
                    }
                    return 4;
                }
                return 4;
            }
            return 4;
        }
        return 4;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d097c, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
