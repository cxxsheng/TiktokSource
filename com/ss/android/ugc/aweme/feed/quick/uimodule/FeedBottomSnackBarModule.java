package com.ss.android.ugc.aweme.feed.quick.uimodule;

import X.C1348700l5l;
import Y.AComparatorS802S0100000_19;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.flux.exp.FluxExp;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS432S0000000_19;
import kotlin.jvm.internal.ALambdaS538S0200000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class FeedBottomSnackBarModule extends QUIModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "FeedBottomSnackBarModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        return 0;
    }

    public FeedBottomSnackBarModule() {
        super(R.id.ynv);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new C1348700l5l() { // from class: X.0UwY
            @Override // X.C1348700l5l
            public final void LJJIL(View view, VideoItemParams videoItemParams) {
                getQuery().LJJ(new ALambdaS538S0200000_13(view, videoItemParams, 17));
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        if (FluxExp.LIZJ()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(new FeedLittleBellModule());
        return CollectionsKt___CollectionsKt.sortedWith(arrayList, new AComparatorS802S0100000_19((Function2) AFLambdaS432S0000000_19.get$arr$(11), 4));
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        FrameLayout frameLayout = new FrameLayout(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, layoutParams);
        return frameLayout;
    }
}
