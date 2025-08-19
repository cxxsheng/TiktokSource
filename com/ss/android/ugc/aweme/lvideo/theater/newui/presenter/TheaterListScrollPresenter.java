package com.ss.android.ugc.aweme.lvideo.theater.newui.presenter;

import Y.ACListenerS6S0300000_4;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.common.widget.NestedScrollingRecyclerView;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter;
import com.ss.android.ugc.aweme.lvideo.theater.TheaterPageVM;
import com.ss.android.ugc.aweme.lvideo.theater.newui.presenter.TheaterListScrollPresenter;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.theater.TheaterPageConfig;
import com.ss.android.ugc.aweme.utils.FpsMonitorFactory;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.Serializable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* loaded from: classes45.dex */
public final class TheaterListScrollPresenter extends QFragmentPresenter {
    public long a;
    public final Lazy b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TheaterListScrollPresenter(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(fragment, 550));
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onBind(QModel qModel) {
        final View viewViewNullable;
        TheaterPageConfig theaterPageConfig;
        final NestedScrollingRecyclerView nestedScrollingRecyclerView = (NestedScrollingRecyclerView) getQuery().find(R.id.sy5).viewNullable();
        if (nestedScrollingRecyclerView == null || (viewViewNullable = getQuery().find(R.id.mmp).viewNullable()) == null) {
            return;
        }
        Bundle arguments = getFragment().getArguments();
        Serializable serializable = null;
        if (arguments != null) {
            serializable = arguments.getSerializable("theater_page_config");
        }
        if ((serializable instanceof TheaterPageConfig) && (theaterPageConfig = (TheaterPageConfig) serializable) != null && theaterPageConfig.getInBottomTab()) {
            ViewExtensionFunctionsKt.setMarginCompat(viewViewNullable, -1, -1, -1, DuxUnitExtensionKt.dp2px(92));
        } else {
            ViewExtensionFunctionsKt.setMarginCompat(viewViewNullable, -1, -1, -1, DuxUnitExtensionKt.dp2px(50));
        }
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        booleanRef.element = true;
        final int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, CameraPositionSearchWaitTime.DEFAULT, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        final int screenHeight = ScreenUtils.getScreenHeight(getQContext().context()) * 3;
        nestedScrollingRecyclerView.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: X.09GU
            public String a = "";

            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public final void onScrollStateChanged(RecyclerView recyclerView, int i) {
                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                super.onScrollStateChanged(recyclerView, i);
                if (i == 0) {
                    this.a = "";
                }
            }

            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public final void onScrolled(RecyclerView recyclerView, int i, int i2) {
                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                if (!booleanRef.element) {
                    return;
                }
                if (i2 > 0) {
                    if (!Intrinsics.areEqual(this.a, "down")) {
                        this.a = "down";
                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                        eventMapBuilderNewBuilder.appendParam("direction", this.a);
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("homepage_theater_slide", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.lvideo.theater.newui.presenter.TheaterListScrollPresenter", "com.ss.android.ugc.aweme.lvideo.theater.newui.presenter.TheaterListScrollPresenter$onBind$1", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V", "0");
                    }
                } else if (i2 < 0 && !Intrinsics.areEqual(this.a, "up")) {
                    this.a = "up";
                    EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder2.appendParam("direction", this.a);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("homepage_theater_slide", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.lvideo.theater.newui.presenter.TheaterListScrollPresenter", "com.ss.android.ugc.aweme.lvideo.theater.newui.presenter.TheaterListScrollPresenter$onBind$1", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V", "0");
                }
                TheaterListScrollPresenter theaterListScrollPresenter = this;
                long j = theaterListScrollPresenter.a + i2;
                theaterListScrollPresenter.a = j;
                float f = 1 - (j / iRoundToInt);
                if (f > 1.0f) {
                    f = 1.0f;
                }
                if (f < 0.0f) {
                    f = 0.0f;
                }
                ((TheaterPageVM) theaterListScrollPresenter.b.getValue()).a.postValue(Float.valueOf(f));
                ((TheaterPageVM) this.b.getValue()).b.postValue(Long.valueOf(this.a));
                if (this.a > screenHeight) {
                    viewViewNullable.setAlpha(1.0f);
                } else {
                    viewViewNullable.setAlpha(0.0f);
                }
            }
        });
        ((TheaterPageVM) this.b.getValue()).e.observe(getQContext().lifecycleOwner(), new Observer() { // from class: X.09GV
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                ((Number) obj).longValue();
                View view = viewViewNullable;
                NestedScrollingRecyclerView nestedScrollingRecyclerView2 = nestedScrollingRecyclerView;
                TheaterListScrollPresenter theaterListScrollPresenter = this;
                final Ref.BooleanRef booleanRef2 = booleanRef;
                view.setAlpha(0.0f);
                nestedScrollingRecyclerView2.scrollBy(0, -2147483647);
                theaterListScrollPresenter.a = 0L;
                ((TheaterPageVM) theaterListScrollPresenter.b.getValue()).a.postValue(Float.valueOf(1.0f));
                TimonTransmit.android_view_View_postDelayed(nestedScrollingRecyclerView2, new Runnable() { // from class: X.09GW
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        booleanRef2.element = true;
                    }
                }, 400L);
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewViewNullable, new ACListenerS6S0300000_4(viewViewNullable, booleanRef, this, 54));
        FpsMonitorFactory.Companion.create("theater_v2_list").startRecyclerView(nestedScrollingRecyclerView);
    }
}
