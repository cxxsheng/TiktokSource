package com.ss.android.ugc.aweme.appointment;

import X.C940620aTZ;
import X.C940680aTf;
import X.C940890aU0;
import X.C940910aU2;
import X.C942780aX3;
import X.InterfaceC940690aTg;
import X.InterfaceC940930aU4;
import Y.ACListenerS41S0100000_3;
import Y.AObjectS160S0100000_22;
import Y.ASListenerS13S0100000_22;
import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.view.ContextThemeWrapper;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.appointment.model.AppointmentFetchModel;
import com.ss.android.ugc.aweme.appointment.view.dux.DuxExpandableSheet;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import defpackage.v2;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class AppointmentSheet extends DuxExpandableSheet {
    public static final C940910aU2 Companion = new Object() { // from class: X.0aU2
    };
    public Map<Integer, View> _$_findViewCache;
    public final Activity activity;
    public final Lazy mAdapter$delegate;
    public final Function0<Unit> mCloseAction;
    public final C940890aU0 mFetchListener;
    public final Lazy mFetchModel$delegate;
    public final Lazy mStatusTopMargin$delegate;
    public final Uri uri;

    @Override // androidx.fragment.app.Fragment
    public final Activity getActivity() {
        return this.activity;
    }

    public final Uri getUri() {
        return this.uri;
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    private final double getMStatusTopMargin() {
        return ((Number) this.mStatusTopMargin$delegate.getValue()).doubleValue();
    }

    public final String getEnterFromMerge() {
        String queryParameter;
        Uri uri = this.uri;
        if (uri == null || (queryParameter = uri.getQueryParameter("enter_from")) == null) {
            return "";
        }
        return queryParameter;
    }

    public final C940620aTZ getMAdapter() {
        return (C940620aTZ) this.mAdapter$delegate.getValue();
    }

    public final AppointmentFetchModel getMFetchModel() {
        return (AppointmentFetchModel) this.mFetchModel$delegate.getValue();
    }

    private final void logShow() {
        C942780aX3 c942780aX3 = new C942780aX3();
        String enterFromMerge = getEnterFromMerge();
        C940680aTf c940680aTf = InterfaceC940690aTg.LIZ;
        c942780aX3.LJ("enter_from_merge", enterFromMerge, c940680aTf);
        c942780aX3.LJ("enter_method", "official_video_feed", c940680aTf);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_live_program_page_show", c942780aX3.LIZ, "com.ss.android.ugc.aweme.appointment.AppointmentSheet", "com.ss.android.ugc.aweme.appointment.AppointmentSheet", "logShow", "()V", "0");
    }

    private final void initRecyclerView() {
        ((RecyclerView) _$_findCachedViewById(R.id.list)).setLayoutManager(new LinearLayoutManager(getContext()));
        ((RecyclerView) _$_findCachedViewById(R.id.list)).setAdapter(getMAdapter());
        ((RecyclerView) _$_findCachedViewById(R.id.list)).addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.0aU1
            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public final void getItemOffsets(Rect outRect, int i, RecyclerView parent) {
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(parent, "parent");
                super.getItemOffsets(outRect, i, parent);
                if (i != 0) {
                    if (this.a.getMAdapter().getItemViewType(i) == 11) {
                        outRect.top = (int) UIUtils.dip2Px(parent.getContext(), 20.0f);
                    }
                    if (i < 0) {
                        return;
                    }
                }
                RecyclerView.Adapter adapter = parent.getAdapter();
                if (adapter != null && i + 1 == adapter.getItemCount()) {
                    outRect.bottom = (int) UIUtils.dip2Px(parent.getContext(), 20.0f);
                }
            }
        });
        AppointmentFetchModel mFetchModel = getMFetchModel();
        RecyclerView recyclerView = (RecyclerView) _$_findCachedViewById(R.id.list);
        mFetchModel.getClass();
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        recyclerView.addOnScrollListener(new ASListenerS13S0100000_22(mFetchModel, 1));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void initStatusBar() {
        if (getMStatusTopMargin() > 0.0d) {
            UIUtils.updateLayoutMargin(_$_findCachedViewById(R.id.status_bar), -3, (int) getMStatusTopMargin(), -3, -3);
        }
        DmtTextView dmtTextView = new DmtTextView(new ContextThemeWrapper(getContext(), R.style.__res_0x7f120720));
        dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.activity, R.color.TextReverse3));
        dmtTextView.setText(R.string.load_status_click_retry);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView, new ACListenerS41S0100000_3(this, 281));
        final Context context = getContext();
        final int i = 0;
        ConstraintLayout constraintLayout = null;
        Object[] objArr = 0;
        if (context != null) {
            final Object[] objArr2 = objArr == true ? 1 : 0;
            constraintLayout = new ConstraintLayout(context, objArr2, i) { // from class: X.03wZ
                @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
                public final boolean onTouchEvent(MotionEvent motionEvent) {
                    Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
                    if (boolValueOf != null) {
                        boolean zBooleanValue = boolValueOf.booleanValue();
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                v2.LIZJ(zBooleanValue, motionEvent, this);
                                return zBooleanValue;
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.app11.v.AppointmentEmptyView", "com_ss_android_ugc_aweme_appointment_view_AppointmentEmptyView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                        }
                        return zBooleanValue;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(context, objArr2, i);
                    Intrinsics.checkNotNullParameter(context, "context");
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2280, this, true);
                }
            };
        }
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(this.activity);
        builderCreateDefaultBuilder.setColorMode(0);
        builderCreateDefaultBuilder.setErrorView(dmtTextView);
        if (constraintLayout != null) {
            builderCreateDefaultBuilder.setEmptyView(constraintLayout);
        }
        ((DmtStatusView) _$_findCachedViewById(R.id.status_bar)).setBuilder(builderCreateDefaultBuilder);
        AppointmentFetchModel mFetchModel = getMFetchModel();
        AObjectS160S0100000_22 aObjectS160S0100000_22 = new AObjectS160S0100000_22(this, 208);
        mFetchModel.getClass();
        mFetchModel.f.observe(mFetchModel.a, aObjectS160S0100000_22);
    }

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this._$_findViewCache.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this._$_findViewCache.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initRecyclerView();
        initStatusBar();
        getMFetchModel().LIZ();
        logShow();
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [X.0aU0] */
    public AppointmentSheet(Activity activity, Uri uri) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
        this.uri = uri;
        this._$_findViewCache = new LinkedHashMap();
        this.mAdapter$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 620));
        this.mFetchModel$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 622));
        this.mStatusTopMargin$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 623));
        this.mFetchListener = new InterfaceC940930aU4() { // from class: X.0aU0
            @Override // X.InterfaceC940930aU4
            public final void onLoadMoreResult(List<? extends FeedItem> feedItems) {
                Intrinsics.checkNotNullParameter(feedItems, "feedItems");
                this.LIZ._$_findCachedViewById(R.id.list).setVisibility(0);
                C940620aTZ mAdapter = this.LIZ.getMAdapter();
                mAdapter.getClass();
                if (!feedItems.isEmpty()) {
                    int itemCount = mAdapter.getItemCount();
                    ((ArrayList) mAdapter.e).addAll(feedItems);
                    mAdapter.notifyItemRangeInserted(itemCount, mAdapter.getItemCount() - itemCount);
                }
            }

            @Override // X.InterfaceC940930aU4
            public final void onRefreshResult(List<? extends FeedItem> feedItems) {
                Intrinsics.checkNotNullParameter(feedItems, "feedItems");
                this.LIZ._$_findCachedViewById(R.id.list).setVisibility(0);
                C940620aTZ mAdapter = this.LIZ.getMAdapter();
                mAdapter.getClass();
                ((ArrayList) mAdapter.e).clear();
                ((ArrayList) mAdapter.e).addAll(feedItems);
                mAdapter.notifyDataSetChanged();
            }
        };
        this.mCloseAction = new ALambdaS853S0100000_22(this, 621);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d21f8, viewGroup, false);
    }
}
