package com.bytedance.ies.ugc.aweme.classroom.course.video.tips;

import X.C305070Bqo;
import X.C842270WuE;
import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.classroom.course.video.trial.TrialBuyTipPresenter;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter2;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes14.dex */
public final class TipsViewModule extends QUIModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final boolean handleVisibility(int i) {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "TipsViewModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        QGroupPresenter2 qGroupPresenter2 = new QGroupPresenter2();
        qGroupPresenter2.add(new C842270WuE());
        qGroupPresenter2.add(new TipItemStatusPresenter());
        qGroupPresenter2.add(new TrialBuyTipPresenter());
        return qGroupPresenter2;
    }

    public TipsViewModule() {
        ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(-1, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 32, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        layoutParams.leftToLeft = 0;
        layoutParams.bottomToBottom = 0;
        super(R.id.hue, layoutParams);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        C305070Bqo c305070Bqo = new C305070Bqo(context);
        c305070Bqo.setId(R.id.duh);
        SceneContextHookUtil.setViewInvokePoint(c305070Bqo, "com.bytedance.ies.ugc.aweme.classroom.course.video.tips.TipsViewModule.onCreateView()");
        return c305070Bqo;
    }
}
