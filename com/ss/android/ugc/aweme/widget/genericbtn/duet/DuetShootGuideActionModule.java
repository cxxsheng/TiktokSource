package com.ss.android.ugc.aweme.widget.genericbtn.duet;

import X.C8244033v;
import X.C8339037m;
import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.uimodule.action.FeedBottomActionClientModule;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class DuetShootGuideActionModule extends FeedBottomActionClientModule {
    public final DuetShootGuideActionPresenter c = new DuetShootGuideActionPresenter();

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.action.FeedBottomActionClientModule
    public final int LJJIJIIJI() {
        return R.layout.__res_0x7f0d08d2;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "DuetShootGuideActionModule";
    }

    @Override // X.InterfaceC792730UwW
    public final int priority() {
        return 9000;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.action.FeedBottomActionBaseModule
    public final QIPresenter LJJIIZI() {
        return this.c;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.action.FeedBottomActionBaseModule, com.ss.android.ugc.aweme.feed.quick.uimodule.entry.FeedEntryModule
    public final int LJJ(QModel qModel) {
        VideoItemParams videoItemParams;
        if (C8244033v.LIZ() && (qModel instanceof VideoItemParams) && (videoItemParams = (VideoItemParams) qModel) != null && C8339037m.LIZ(videoItemParams)) {
            return 8;
        }
        return super.LJJ(qModel);
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.action.FeedBottomActionClientModule, com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int dimensionPixelSize;
        Intrinsics.checkNotNullParameter(context, "context");
        View viewOnCreateView = super.onCreateView(context, viewGroup);
        ViewGroup.LayoutParams layoutParams = viewOnCreateView.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            if (marginLayoutParams != null) {
                Resources resources = context.getResources();
                if (resources != null) {
                    dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.__res_0x7f070313);
                } else {
                    dimensionPixelSize = 0;
                }
                marginLayoutParams.setMarginStart(dimensionPixelSize);
                marginLayoutParams.topMargin = (int) UIUtils.dip2Px(context, 12.0f);
                marginLayoutParams.setMarginEnd((int) UIUtils.dip2Px(context, 103.0f));
            }
        } else {
            marginLayoutParams = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewOnCreateView, marginLayoutParams);
        return viewOnCreateView;
    }
}
