package com.ss.android.ugc.aweme.horizon.presenter;

import com.bytedance.android.horizon.presenter.BaseHorizonViewPresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonConfig;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonModel;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonParams;
import com.ss.android.ugc.aweme.horizon.viewmodel.CommonHorizonItemViewModel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public abstract class BaseCommonHorizonPresenter extends BaseHorizonViewPresenter implements ICommonHorizonViewPresenter {
    public final CommonHorizonParams i;
    public CommonHorizonModel j;
    public final Lazy k;

    public boolean isDynamicPresenter() {
        return false;
    }

    public boolean isMeetCondition(CommonHorizonModel commonHorizonModel) {
        return true;
    }

    public abstract void onBind(CommonHorizonModel commonHorizonModel);

    public void onClipProgressFull(int i) {
    }

    public final void setAweme(Aweme aweme) {
    }

    public void setCurrentPosition(int i, boolean z, long j, boolean z2, boolean z3) {
    }

    public final CommonHorizonModel getCommonHorizonModel() {
        return this.j;
    }

    public final CommonHorizonParams getParams() {
        return this.i;
    }

    public final Aweme getAweme() {
        return this.i.getAweme();
    }

    public final CommonHorizonConfig getConfig() {
        return this.i.LIZIZ();
    }

    public final String getEventType() {
        return this.i.getEventType();
    }

    @Override // com.bytedance.android.horizon.presenter.BaseHorizonViewPresenter, com.bytedance.android.horizon.presenter.IHorizonViewPresenter
    public void unbind() {
        super.unbind();
        this.j = null;
    }

    public final CommonHorizonItemViewModel getCommonHorizonItemViewModel() {
        return (CommonHorizonItemViewModel) this.k.getValue();
    }

    public final void setCommonHorizonModel(CommonHorizonModel commonHorizonModel) {
        this.j = commonHorizonModel;
    }

    @Override // com.ss.android.ugc.aweme.horizon.presenter.ICommonHorizonViewPresenter
    public void bindModel(CommonHorizonModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.j = model;
        onBind(model);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseCommonHorizonPresenter(CommonHorizonParams params) {
        super(params);
        Intrinsics.checkNotNullParameter(params, "params");
        this.i = params;
        this.k = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS864S0100000_33(this, 466));
        params.getAweme();
    }
}
