package com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.danmaku.uimodule;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.danmaku.DanmakuService;
import com.ss.android.ugc.aweme.feed.danmaku.IDanmakuService;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.danmaku.presenter.FeedDanmakuPresenter;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.pad_api.experiment.PadCoreSceneSplitScreenFixExperiment;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class FeedDanmakuModule extends QUIModule {
    public final String a;
    public final int b;
    public final FeedDanmakuPresenter c;
    public final String d;
    public final Lazy e;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "FeedDanmakuModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return this.c;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        return (List) this.e.getValue();
    }

    public FeedDanmakuModule(String str) {
        super(-1, null);
        this.a = str;
        this.b = R.id.if9;
        this.c = new FeedDanmakuPresenter();
        this.d = (String) PadCommonServiceImpl.LIZJ().LJJIFFI(AFLambdaS331S0000000_33.get$arr$(325), AFLambdaS331S0000000_33.get$arr$(326));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 359));
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        VideoItemParams videoItemParams;
        Activity currentActivity;
        if (qModel instanceof VideoItemParams) {
            videoItemParams = (VideoItemParams) qModel;
        } else {
            videoItemParams = null;
        }
        if (videoItemParams == null) {
            return 8;
        }
        IDanmakuService iDanmakuServiceLIZ = DanmakuService.LIZ();
        Intrinsics.checkNotNullExpressionValue(iDanmakuServiceLIZ, "getService(...)");
        if (!iDanmakuServiceLIZ.v0(videoItemParams.getAweme())) {
            return 8;
        }
        if (Build.VERSION.SDK_INT >= 24 && (currentActivity = AppMonitor.INSTANCE.getCurrentActivity()) != null && currentActivity.isInMultiWindowMode() && !PadCoreSceneSplitScreenFixExperiment.LIZ()) {
            return 8;
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Intrinsics.checkNotNullParameter(context, "context");
        if (viewGroup == null || (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, this.b)) == null) {
            return new View(context);
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }
}
