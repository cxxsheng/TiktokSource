package com.ss.android.ugc.aweme.teen.detailfeed.mine.work.module.right;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.teen.detailfeed.mine.work.module.TeenFeedUIModule;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class TeenDetailFeedMineWorkRightMoreUIModule extends TeenFeedUIModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "TeenDetailFeedMineWorkRightMoreUIModule";
    }

    public TeenDetailFeedMineWorkRightMoreUIModule() {
        super(R.id.q___res_0x7f0a7259);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new TeenDetailFeedMineWorkRightMorePresenter();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        ImageView imageView = new ImageView(context);
        double d = 40;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, new ViewGroup.LayoutParams(UnitUtils.dp2px(d), UnitUtils.dp2px(d)));
        imageView.setImageResource(R.drawable.__res_0x7f085da6);
        return imageView;
    }
}
