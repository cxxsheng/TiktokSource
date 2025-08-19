package com.ss.android.ugc.aweme.aggregation.story.module.newstyle;

import X.ViewOnTouchListenerC2204408db;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aggregation.story.view.NameGradientEndTextView;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.experiment.FeedUiOptAB;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedSyncTitlePresenter;
import com.ss.android.ugc.aweme.feed.quick.uimodule.function.FeedBasicModeModule;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class FeedSocialTitleModule extends FeedBasicModeModule {
    public final boolean a;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "FeedSocialTitleModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        final boolean z = this.a;
        return new FeedSyncTitlePresenter(z) { // from class: X.0tW5
            public final boolean l;

            /* renamed from: m, reason: collision with root package name */
            public String f3613m;

            @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedSyncTitlePresenter
            public final float U() {
                return FeedUiOptAB.LIZ(14.0f);
            }

            @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedSyncTitlePresenter
            public final int W() {
                return FeedUiOptAB.LIZIZ(UnitUtils.dp2px(14.0d));
            }

            @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedSyncTitlePresenter
            public final void X() {
                if ((C21629519e6.LJIJI(this.a) || C21629519e6.LJJJZ(this.a)) && Intrinsics.areEqual(this.f3613m, "close_friends_moment")) {
                    C1318760kJT c1318760kJT = this.e;
                    if (c1318760kJT == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mDataCenter");
                        c1318760kJT = null;
                    }
                    c1318760kJT.bl1("click_title", "to_profile");
                    return;
                }
                super.X();
            }

            {
                this.l = z;
            }

            @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedSyncTitlePresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
            public final void onBind(QModel qModel) {
                VideoItemParams videoItemParams;
                super.onBind(qModel);
                NameGradientEndTextView nameGradientEndTextView = (NameGradientEndTextView) getQuery().find(R.id.title).viewNullable();
                if (nameGradientEndTextView != null) {
                    nameGradientEndTextView.setEnable(!this.l);
                }
                if ((qModel instanceof VideoItemParams) && (videoItemParams = (VideoItemParams) qModel) != null) {
                    this.f3613m = videoItemParams.getEventType();
                }
            }
        };
    }

    public FeedSocialTitleModule(boolean z) {
        super(R.id.ikm);
        this.a = z;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d356a, new ConstraintLayout(context), false);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new ViewOnTouchListenerC2204408db(0.5f, 1.0f));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.title);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            ViewExtensionFunctionsKt.setMargin(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, -1, -1, 0, -1);
        }
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
