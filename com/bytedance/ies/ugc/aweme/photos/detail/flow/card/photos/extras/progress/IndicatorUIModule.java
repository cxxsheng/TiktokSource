package com.bytedance.ies.ugc.aweme.photos.detail.flow.card.photos.extras.progress;

import X.AbstractC1071590dso;
import X.C1071580dsn;
import X.C1071610dsq;
import X.C1072320dtz;
import X.InterfaceC1071520dsh;
import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.ab.AlbumDetailFontSizeChangeAB;
import com.bytedance.ies.ugc.aweme.category.component.common.MCastQUIModule;
import com.bytedance.ies.ugc.aweme.photos.detail.common.card.extras.PhotosExtrasItem;
import com.bytedance.ies.ugc.aweme.photos.detail.slides.utils.SlidesUtils;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter2;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.utils.ViewExKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes18.dex */
public final class IndicatorUIModule extends MCastQUIModule<C1071610dsq> implements InterfaceC1071520dsh {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "IndicatorUIModule";
    }

    public IndicatorUIModule() {
        super(0);
    }

    @Override // X.InterfaceC1071520dsh
    public final int getPriority() {
        return PhotosExtrasItem.INDICATOR.getPriority();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        QGroupPresenter2 qGroupPresenter2 = new QGroupPresenter2();
        qGroupPresenter2.add(new AbstractC1071590dso() { // from class: X.0dtD
            @Override // X.AbstractC1077990e38
            public final void LJJIIZ() {
                ViewGroup viewGroup = (ViewGroup) LJJII(R.id.ta_);
                C1076270e0M c1076270e0MLIZIZ = C1076260e0L.LIZIZ(viewGroup);
                c1076270e0MLIZIZ.showProgressBar(LJJJI());
                viewGroup.addView(c1076270e0MLIZIZ.c);
                c1076270e0MLIZIZ.LIZ(C1071620dsr.LIZIZ(this));
                if (AlbumDetailFontSizeChangeAB.LIZ()) {
                    ViewExKt.LIZJ(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 10, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), c1076270e0MLIZIZ.c);
                }
            }
        });
        if (PhotosService.LIZIZ.LJJJI()) {
            qGroupPresenter2.add(new IndicatorLargeScreenPresenter());
        }
        return qGroupPresenter2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.ies.ugc.aweme.category.component.common.MCastQUIModule
    public final int LJIIZILJ(QModel qModel) {
        C1071580dsn c1071580dsn = (C1071580dsn) qModel;
        if (c1071580dsn != null && !SlidesUtils.LIZ(((C1072320dtz) c1071580dsn.d).LIZ)) {
            return 8;
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setId(R.id.ta_);
        SceneContextHookUtil.setViewInvokePoint(frameLayout, "com.bytedance.ies.ugc.aweme.photos.detail.flow.card.photos.extras.progress.IndicatorUIModule.onCreateView()");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new LinearLayout.LayoutParams(-1, -2));
        frameLayout.setVisibility(8);
        return frameLayout;
    }
}
