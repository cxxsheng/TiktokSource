package com.ss.android.ugc.aweme.longervideo.landscape.xigua.uimodule;

import X.C1501905na;
import X.C19NZ;
import X.C2297808sf;
import X.C2306308u2;
import Y.AObjectS144S0100000_4;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeSimplePresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class XiGuaWaterMarkPresenter extends LandscapeSimplePresenter {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XiGuaWaterMarkPresenter(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeSimplePresenter
    public final void LLJZ(LandscapeFeedItem model) {
        Intrinsics.checkNotNullParameter(model, "model");
        View view = getView();
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.bytedance.lighten.loader.SmartImageView");
        SmartImageView smartImageView = (SmartImageView) view;
        String strLIZLLL = C19NZ.LIZ().LIZLLL();
        if (C19NZ.LIZ().LIZIZ() > 0 && C19NZ.LIZ().LIZ() > 0) {
            ViewGroup.LayoutParams layoutParams = smartImageView.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            layoutParams2.width = C1501905na.LIZIZ(C19NZ.LIZ().LIZIZ());
            layoutParams2.height = C1501905na.LIZIZ(C19NZ.LIZ().LIZ());
            layoutParams2.rightMargin = C2297808sf.LIZJ(getQContext().activity()) + C1501905na.LIZ(8.0f);
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load((Object) strLIZLLL);
        lightenImageRequestBuilderLoad.into(smartImageView);
        lightenImageRequestBuilderLoad.display();
        LLJLLL().f1301Y.observe(getQContext().lifecycleOwner(), new AObjectS144S0100000_4(this, 170));
        LLJLLL().v1.observe(getQContext().lifecycleOwner(), new C2306308u2(new ALambdaS888S0100000_4(this, 531)));
        getQuery().visibility(8);
    }
}
