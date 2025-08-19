package com.bytedance.ies.ugc.aweme.classroom.course.video.resolution;

import X.AbstractC374180Eez;
import Y.ACListenerS43S0100000_6;
import android.util.TypedValue;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.lifecycle.ViewModelLazy;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.classroom.course.video.base.BaseFullScreenPanelPresenter;
import com.bytedance.ies.ugc.aweme.classroom.course.video.playctrl.PlayerLayerVisibilityState;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenterKt;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes14.dex */
public final class FullScreenResolutionPanelPresenter extends BaseFullScreenPanelPresenter {
    public final ViewModelLazy q = new ViewModelLazy(Reflection.getOrCreateKotlinClass(ResolutionChangeViewModel.class), new ALambdaS851S0100000_20((QPresenter) this, 202), AFLambdaS318S0000000_20.get$arr$(85), 0);
    public final Lazy r = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 117));

    @Override // com.bytedance.ies.ugc.aweme.classroom.course.video.base.BaseFullScreenPanelPresenter
    public final int C0() {
        return R.layout.__res_0x7f0d06c1;
    }

    @Override // com.bytedance.ies.ugc.aweme.classroom.course.video.base.BaseFullScreenPanelPresenter
    public final int z0() {
        return R.layout.__res_0x7f0d06c1;
    }

    @Override // com.bytedance.ies.ugc.aweme.classroom.course.video.base.BaseFullScreenPanelPresenter
    public final FrameLayout.LayoutParams B0() {
        FrameLayout.LayoutParams layoutParamsB0 = super.B0();
        layoutParamsB0.height = -2;
        layoutParamsB0.gravity = 17;
        return layoutParamsB0;
    }

    @Override // com.bytedance.ies.ugc.aweme.classroom.course.video.base.BaseFullScreenPanelPresenter
    public final ViewGroup.LayoutParams D0() {
        return new ViewGroup.LayoutParams(-1, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 268, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
    }

    @Override // com.bytedance.ies.ugc.aweme.classroom.course.video.base.BaseFullScreenPanelPresenter
    public final void y0() {
        RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.v5a);
        recyclerView.setLayoutManager(new LinearLayoutManager(QPresenterKt.getContext(this)));
        recyclerView.setAdapter((RecyclerView.Adapter) this.r.getValue());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id._0xb_res_0x7f0aaf25), new ACListenerS43S0100000_6(this, 334));
    }

    @Override // com.bytedance.ies.ugc.aweme.classroom.course.video.base.BaseFullScreenPanelPresenter, X.AbstractC843410Ww4
    public final void s0(QModel qModel) {
        super.s0(qModel);
        AbstractC374180Eez.dl1(x0(), c0(), new PropertyReference1Impl() { // from class: com.bytedance.ies.ugc.aweme.classroom.course.video.resolution.FullScreenResolutionPanelPresenter$initComponent$1$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((PlayerLayerVisibilityState) obj).isResolutionPanelShow());
            }
        }, false, false, null, new FullScreenResolutionPanelPresenter$initComponent$1$2(this, null), 60);
    }
}
