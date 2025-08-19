package com.ss.android.ugc.aweme.longervideo.landscape.split.module;

import X.C09DM;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.view.NestedScrollStateView;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class SplitRelatedMobPresenter extends QPresenter {
    public final Fragment a;
    public final Lazy b;

    public SplitRelatedMobPresenter(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = fragment;
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 440));
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        NestedScrollStateView nestedScrollStateView = (NestedScrollStateView) getQuery().find(R.id.vv8).viewNullable();
        if (nestedScrollStateView != null) {
            nestedScrollStateView.setTouchStateListener(new C09DM() { // from class: X.09DL
                @Override // X.C09DM
                public final void LIZ(boolean z, boolean z2) {
                    if (!z && z2) {
                        String str = ((C2296408sR) this.LIZ.b.getValue()).b;
                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                        eventMapBuilderNewBuilder.appendParam("enter_from", str);
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("landscape_more_page_slide", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.longervideo.landscape.mob.MobHelper", "com.ss.android.ugc.aweme.longervideo.landscape.mob.MobHelper", "logLandscapeMorePageSlide", "(Ljava/lang/String;)V", "0");
                    }
                }
            });
        }
    }
}
