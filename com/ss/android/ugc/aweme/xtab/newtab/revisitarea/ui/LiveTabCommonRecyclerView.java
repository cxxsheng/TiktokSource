package com.ss.android.ugc.aweme.xtab.newtab.revisitarea.ui;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewParent;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.xtab.newtab.experiments.LiveTabFoldTopScrollFix;
import com.ss.android.ugc.aweme.xtab.newtab.viewmodel.LiveTabFeedCommonViewModel;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class LiveTabCommonRecyclerView extends RecyclerView {
    public LiveTabFeedCommonViewModel a;
    public final boolean b;

    public final LiveTabFeedCommonViewModel getCommonVM() {
        return this.a;
    }

    public final boolean getFixScroll() {
        return this.b;
    }

    public final void setCommonVM(LiveTabFeedCommonViewModel liveTabFeedCommonViewModel) {
        this.a = liveTabFeedCommonViewModel;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(true);
        }
        return super.dispatchTouchEvent(ev);
    }

    @Override // android.view.View
    public final boolean canScrollHorizontally(int i) {
        MutableLiveData<Boolean> mutableLiveData;
        if (this.b) {
            LiveTabFeedCommonViewModel liveTabFeedCommonViewModel = this.a;
            if (liveTabFeedCommonViewModel != null && (mutableLiveData = liveTabFeedCommonViewModel.e) != null && Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.TRUE)) {
                return false;
            }
            if (!isShown()) {
                return super.canScrollHorizontally(i);
            }
        }
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.xt.new10.revisitarea.ui.LiveTabCommonRecyclerView", "com_ss_android_ugc_aweme_xtab_newtab_revisitarea_ui_LiveTabCommonRecyclerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveTabCommonRecyclerView(Context context, AttributeSet attr) {
        super(context, attr);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attr, "attr");
        Lazy lazy = LiveTabFoldTopScrollFix.LIZ;
        this.b = ((Boolean) LiveTabFoldTopScrollFix.LIZ.getValue()).booleanValue();
    }
}
