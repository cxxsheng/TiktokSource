package com.ss.android.ugc.aweme.interaction.quick;

import X.C1349370l6q;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.BaseFeedPageParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.quick.common.FeedRootModuleConfig;
import com.ss.android.ugc.aweme.feed.quick.uimodule.function.FeedBasicModeModule;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.quick.uimodule.FeedAnchorRootModule;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class FeedSocialAnchorModule extends FeedBasicModeModule {
    public final FeedRootModuleConfig a;
    public final BaseFeedPageParams b;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "FeedSocialAnchorModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        FeedAnchorRootModule feedAnchorRootModuleLIZJ;
        ArrayList arrayList = new ArrayList();
        FeedRootModuleConfig feedRootModuleConfig = this.a;
        if (feedRootModuleConfig != null && feedRootModuleConfig.LIZLLL()) {
            FeedRootModuleConfig feedRootModuleConfig2 = this.a;
            FeedParam feedParamLJ = this.b.LJ();
            feedRootModuleConfig2.getClass();
            if (!FeedRootModuleConfig.LJII(feedParamLJ) && (feedAnchorRootModuleLIZJ = C1349370l6q.LIZLLL().LIZJ(R.id.iky)) != null) {
                arrayList.add(feedAnchorRootModuleLIZJ);
            }
        }
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d105b, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedSocialAnchorModule(int i, BaseFeedPageParams mBaseFeedPageParams, FeedRootModuleConfig feedRootModuleConfig) {
        super(i);
        Intrinsics.checkNotNullParameter(mBaseFeedPageParams, "mBaseFeedPageParams");
        this.a = feedRootModuleConfig;
        this.b = mBaseFeedPageParams;
    }
}
