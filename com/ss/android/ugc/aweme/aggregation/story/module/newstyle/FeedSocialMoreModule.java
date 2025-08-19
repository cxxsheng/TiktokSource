package com.ss.android.ugc.aweme.aggregation.story.module.newstyle;

import X.C14L0;
import X.C21607219aV;
import Y.ACListenerS42S0100000_4;
import android.content.Context;
import android.content.res.Resources;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.im.infra.utils.LayoutParamsExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.uimodule.function.FeedBasicModeModule;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.story.NewStoryNewStyleIconType;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes45.dex */
public final class FeedSocialMoreModule extends FeedBasicModeModule {
    public final boolean a;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "FeedSocialMoreModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new C21607219aV() { // from class: X.08c5
            @Override // X.C21607219aV, com.ss.android.ugc.aweme.feed.extend.IExtendBusinessFeedAsyncPresenter
            public final boolean LJJJJJL(QModel qModel) {
                return C21621719cq.LJIJ(qModel);
            }

            @Override // X.C21607219aV, X.C1348700l5l
            public final void LJJIL(View view, VideoItemParams videoItemParams) throws Resources.NotFoundException {
                Intrinsics.checkNotNullParameter(view, "view");
                super.LJJIL(view, videoItemParams);
                getQuery().LJIIJ(R.id.x38).LJFF(new ACListenerS42S0100000_4(this, 144));
            }
        };
    }

    public FeedSocialMoreModule(boolean z) {
        super(R.id.ikf);
        this.a = z;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        String authorUid;
        if (qModel == null) {
            return 8;
        }
        Aweme aweme = ((VideoItemParams) qModel).getAweme();
        if (aweme != null) {
            authorUid = aweme.getAuthorUid();
        } else {
            authorUid = null;
        }
        if (!Intrinsics.areEqual(authorUid, AccountProxyService.userService().getCurUserId())) {
            return 8;
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewLIZ = C14L0.LIZ(context, R.layout.__res_0x7f0d116a);
        if (this.a) {
            ViewGroup.LayoutParams layoutParams = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZ, R.id.x62).getLayoutParams();
            layoutParams.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 47, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            layoutParams.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 48, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
        if (NewStoryNewStyleIconType.LIZ() != 0 && NewStoryNewStyleIconType.LIZ() != 3) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZ, R.id.x6v);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                ViewExtensionsKt.makeGone(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZ, R.id.x38);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                LayoutParamsExtKt.setLayoutMarginBottom(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, 0);
            }
        }
        return viewLIZ;
    }
}
