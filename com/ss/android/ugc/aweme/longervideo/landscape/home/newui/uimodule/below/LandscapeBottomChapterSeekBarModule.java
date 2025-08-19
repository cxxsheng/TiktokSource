package com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.below;

import X.C08K3;
import X.C1672480tVz;
import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.widget.ChapterOuterSeekBar;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.longervideo.landscape.home.experiment.LandscapeChapterPanelExperiment;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes45.dex */
public final class LandscapeBottomChapterSeekBarModule extends QUIModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "LandscapeBottomChapterSeekBarModule";
    }

    public LandscapeBottomChapterSeekBarModule() {
        super(-1, null);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        Fragment fragment = getUiManager().getFragment();
        if (fragment != null) {
            return new LandscapeChapterSeekBarPresenter(fragment);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        if (!(qModel instanceof LandscapeFeedItem)) {
            return 8;
        }
        int i = C1672480tVz.LIZ;
        LandscapeFeedItem landscapeFeedItem = (LandscapeFeedItem) qModel;
        if (!C1672480tVz.LIZ(landscapeFeedItem.getAweme(), "always_show") || !((Boolean) LandscapeChapterPanelExperiment.LIZIZ.getValue()).booleanValue()) {
            return 8;
        }
        if (!C1672480tVz.LIZIZ(landscapeFeedItem.getAweme())) {
            return 4;
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        C08K3 c08k3 = new C08K3(context);
        ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(-1, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 46, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        layoutParams.bottomToBottom = 0;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c08k3, layoutParams);
        c08k3.setBackgroundResource(R.drawable.__res_0x7f08444a);
        ChapterOuterSeekBar chapterOuterSeekBar = new ChapterOuterSeekBar(context, null, 6);
        chapterOuterSeekBar.setId(R.id.p52);
        SceneContextHookUtil.setViewInvokePoint(chapterOuterSeekBar, "com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.below.LandscapeBottomChapterSeekBarModule.getSeekBarView()");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(chapterOuterSeekBar, new FrameLayout.LayoutParams(-1, C1672480tVz.LIZIZ, 81));
        chapterOuterSeekBar.setProgressColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#66FFFFFF"));
        c08k3.addView(chapterOuterSeekBar);
        return c08k3;
    }
}
