package com.ss.android.ugc.aweme.feed.formatlvideo.paid.presenter;

import Y.AObserverS238S0100000_4;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.bytedance.commerce.base.viewmodel.ViewModelLazy;
import com.ss.android.ugc.aweme.feed.formatlvideo.paid.viewmodel.PaidLVideoVideoModel;
import com.ss.android.ugc.aweme.feed.formatlvideo.presenter.FormatBackgroundPresenter;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.ALambdaS529S0200000_4;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes45.dex */
public final class MaskBackgroundPresenter extends FormatBackgroundPresenter {
    public MaskBackgroundPresenter() {
        super(null);
    }

    @Override // X.C1348700l5l
    public final void LJJIJLIJ(Fragment fragment) {
        if (fragment == null) {
            return;
        }
        ((PaidLVideoVideoModel) new ViewModelLazy(Reflection.getOrCreateKotlinClass(PaidLVideoVideoModel.class), new ALambdaS845S0100000_14(new ALambdaS835S0100000_4(fragment, 220), (Function0<Unit>) 912), AFLambdaS300S0000000_4.get$arr$(377)).getValue()).f.observe(fragment, new AObserverS238S0100000_4(this, 24));
    }

    @Override // com.ss.android.ugc.aweme.feed.formatlvideo.presenter.FormatBackgroundPresenter, X.C1348700l5l
    public final void LJJIL(View view, VideoItemParams model) {
        Intrinsics.checkNotNullParameter(model, "model");
        super.LJJIL(view, model);
        MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS529S0200000_4(this, model, 41));
    }
}
