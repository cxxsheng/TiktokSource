package com.bytedance.ies.dmt.ui.widget;

import X.C0XNL;
import X.C1485805kz;
import X.C438850H2q;
import X.InterfaceC1327640kXn;
import android.content.Context;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.dux.vacant.DuxVacantView;
import com.bytedance.ies.dmt.ui.common.IColorChangeListener;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes22.dex */
public class DmtStatusView extends FrameLayout implements InterfaceC1327640kXn, IColorChangeListener, IScreenSizeView {
    public int mColorMode;
    public Boolean mForceDarkTheme;
    public Boolean mForceLightTheme;
    public boolean mHasLoadSuccess;
    public int mStatus;
    public List<View> mStatusViews;

    public boolean com_bytedance_ies_dmt_ui_widget_DmtStatusView__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_bytedance_ies_dmt_ui_widget_DmtStatusView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public void setLoadSucceed() {
        this.mHasLoadSuccess = true;
    }

    public Boolean getForceDarkTheme() {
        return this.mForceDarkTheme;
    }

    public Boolean getForceLightTheme() {
        return this.mForceLightTheme;
    }

    public boolean hasLoadSuccess() {
        return this.mHasLoadSuccess;
    }

    public boolean isLoading() {
        if (this.mStatus == 0) {
            return true;
        }
        return false;
    }

    public boolean isShowingEmpty() {
        if (this.mStatus == 1) {
            return true;
        }
        return false;
    }

    public void updateLoadingShow() {
        updateLoadingShow(false);
    }

    public boolean isReset() {
        if (this.mStatus == -1) {
            return true;
        }
        return false;
    }

    public boolean isShowingError() {
        if (this.mStatus == 2) {
            return true;
        }
        return false;
    }

    public boolean isShowingError2() {
        if (this.mStatus == 3) {
            return true;
        }
        return false;
    }

    public boolean isShowingError3() {
        if (this.mStatus == 4) {
            return true;
        }
        return false;
    }

    public boolean isShowingError4() {
        if (this.mStatus == 5) {
            return true;
        }
        return false;
    }

    public void showEmpty() {
        setVisibility(0);
        setStatus(1);
    }

    public void showError() {
        setVisibility(0);
        setStatus(2);
    }

    public void showError2() {
        setVisibility(0);
        setStatus(3);
    }

    public void showError3() {
        setVisibility(0);
        setStatus(4);
    }

    public void showError4() {
        setVisibility(0);
        setStatus(5);
    }

    public static class Builder {
        public final Context LIZ;
        public View LIZIZ;
        public View LIZJ;
        public View LIZLLL;
        public View LJ;
        public View LJFF;
        public View LJI;
        public int LJII = -1;

        public Builder useDefaultLoadingView() {
            DmtLoadingLayout dmtLoadingLayout = new DmtLoadingLayout(this.LIZ);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtLoadingLayout, new FrameLayout.LayoutParams(-1, -1));
            LJIIIZ(dmtLoadingLayout);
            return this;
        }

        public Builder setColorMode(int i) {
            this.LJII = i;
            return this;
        }

        public final void LJIIJ(ViewGroup.LayoutParams layoutParams) {
            View view = this.LIZIZ;
            if (view != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
            }
        }

        public static Builder createDefaultBuilder(Context context) {
            Builder builder = new Builder(context);
            builder.useDefaultLoadingView();
            return builder;
        }

        public final void LJFF(View view) {
            this.LJ = view;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new FrameLayout.LayoutParams(-1, -1));
        }

        public final void LJII(View view) {
            this.LJFF = view;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new FrameLayout.LayoutParams(-1, -1));
        }

        public final void LJIIIZ(View view) {
            this.LIZIZ = view;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new FrameLayout.LayoutParams(-1, -1));
        }

        public Builder setEmptyView(View view) {
            this.LIZJ = view;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new FrameLayout.LayoutParams(-1, -1));
            return this;
        }

        public Builder setErrorView(View view) {
            this.LIZLLL = view;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new FrameLayout.LayoutParams(-1, -1));
            return this;
        }

        public Builder(Context context) {
            if (context != null) {
                this.LIZ = context;
                return;
            }
            throw new IllegalArgumentException("DmtStatusView.Builder:Context can not be null");
        }

        public final Builder LIZ(int i) {
            DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(this.LIZ);
            builder.desc(i);
            setEmptyViewStatus(builder.build());
            return this;
        }

        public final void LJI(DmtDefaultStatus dmtDefaultStatus) {
            DmtDefaultView dmtDefaultView = new DmtDefaultView(this.LIZ, null);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtDefaultView, new FrameLayout.LayoutParams(-1, -1));
            dmtDefaultView.setStatus(dmtDefaultStatus);
            this.LJ = dmtDefaultView;
        }

        public final void LJIIIIZZ(DmtDefaultStatus dmtDefaultStatus) {
            DmtDefaultView dmtDefaultView = new DmtDefaultView(this.LIZ, null);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtDefaultView, new FrameLayout.LayoutParams(-1, -1));
            dmtDefaultView.setStatus(dmtDefaultStatus);
            this.LJFF = dmtDefaultView;
        }

        public Builder setEmptyViewStatus(DmtDefaultStatus dmtDefaultStatus) {
            DmtDefaultView dmtDefaultView = new DmtDefaultView(this.LIZ, null);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtDefaultView, new FrameLayout.LayoutParams(-1, -1));
            dmtDefaultView.setStatus(dmtDefaultStatus);
            this.LIZJ = dmtDefaultView;
            return this;
        }

        public Builder setErrorViewStatus(DmtDefaultStatus dmtDefaultStatus) {
            DmtDefaultView dmtDefaultView = new DmtDefaultView(this.LIZ, null);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtDefaultView, new FrameLayout.LayoutParams(-1, -1));
            dmtDefaultView.setStatus(dmtDefaultStatus);
            this.LIZLLL = dmtDefaultView;
            return this;
        }

        public final void LIZJ(DuxVacantView duxVacantView, ViewGroup.LayoutParams layoutParams) {
            this.LIZJ = duxVacantView;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxVacantView, layoutParams);
        }

        public final Builder LIZIZ(String str, String str2) {
            DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(this.LIZ);
            builder.LJFF(str);
            builder.LIZJ(str2);
            setEmptyViewStatus(builder.build());
            return this;
        }

        public final void LJ(int i, View.OnClickListener onClickListener) {
            DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(this.LIZ);
            builder.desc(i);
            setErrorViewStatus(builder.build());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.LIZLLL, onClickListener);
        }

        public final Builder LIZLLL(int i, View.OnClickListener onClickListener) {
            DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(this.LIZ);
            builder.title(R.string.__res_0x7f11b48d);
            builder.desc(R.string.__res_0x7f11b489);
            builder.button(ButtonStyle.BORDER, i, onClickListener);
            setErrorViewStatus(builder.build());
            return this;
        }

        public Builder setErrorView(int i, int i2, int i3, int i4, View.OnClickListener onClickListener) {
            DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(this.LIZ);
            builder.LIZLLL(i);
            builder.title(i2);
            builder.desc(i3);
            builder.button(ButtonStyle.BORDER, i4, onClickListener);
            setErrorViewStatus(builder.build());
            return this;
        }
    }

    public void reset() {
        int i = this.mStatus;
        if (i == -1) {
            return;
        }
        View statusView = getStatusView(i);
        if (statusView != null) {
            statusView.setVisibility(4);
        }
        setVisibility(4);
        this.mStatus = -1;
    }

    public void showLoading() {
        setVisibility(0);
        setStatus(0);
        List<View> list = this.mStatusViews;
        if (list != null && list.size() != 0) {
            View view = this.mStatusViews.get(0);
            if (view instanceof DmtLoadingLayout) {
                ((DmtLoadingLayout) view).setWeakInfoShow(false);
            }
        }
    }

    public Builder newBuilder() {
        Builder builder = new Builder(getContext());
        builder.LIZIZ = this.mStatusViews.get(0);
        builder.LIZJ = this.mStatusViews.get(1);
        builder.LIZLLL = this.mStatusViews.get(2);
        builder.LJ = this.mStatusViews.get(3);
        builder.LJFF = this.mStatusViews.get(4);
        builder.LJI = this.mStatusViews.get(5);
        return builder;
    }

    public void onColorModeChange(int i) {
        updateColorMode(i);
    }

    public DmtStatusView(Context context) {
        this(context, null);
    }

    public void reset(boolean z) {
        this.mHasLoadSuccess = z;
        reset();
    }

    public void updateLoadingShow(String str) {
        updateLoadingShow(false, str);
    }

    public View getStatusView(int i) {
        if (i >= 0 && i < this.mStatusViews.size()) {
            return this.mStatusViews.get(i);
        }
        return null;
    }

    public void setStartAnimationAfterAttach(boolean z) {
        List<View> list = this.mStatusViews;
        if (list != null && list.size() != 0) {
            View view = this.mStatusViews.get(0);
            if (view instanceof DmtLoadingLayout) {
                ((DmtLoadingLayout) view).setStartAnimationAfterAttach(z);
            }
        }
    }

    public void showEmpty(boolean z) {
        if (z) {
            if (!this.mHasLoadSuccess) {
                showEmpty();
                return;
            }
            return;
        }
        showEmpty();
    }

    public void showError(boolean z) {
        Context context;
        if (z && (context = getContext()) != null) {
            DuxToast.showFailToast(context, context.getString(R.string.network_unavailable));
        }
        if (this.mHasLoadSuccess) {
            reset();
        } else {
            showError();
        }
    }

    public void updateLoadingShow(boolean z) {
        updateLoadingShow(z, "");
    }

    public void setForceDarkTheme(Boolean bool) {
        this.mForceDarkTheme = bool;
        if (bool.booleanValue()) {
            this.mForceLightTheme = Boolean.FALSE;
            for (View view : this.mStatusViews) {
                if (view instanceof DmtDefaultView) {
                    ((DmtDefaultView) view).LIZJ(this.mForceDarkTheme);
                }
            }
        }
    }

    public void setForceLightTheme(Boolean bool) {
        this.mForceLightTheme = bool;
        if (bool.booleanValue()) {
            this.mForceDarkTheme = Boolean.FALSE;
            for (View view : this.mStatusViews) {
                if (view instanceof DmtDefaultView) {
                    ((DmtDefaultView) view).LIZLLL(this.mForceLightTheme);
                }
            }
        }
    }

    public void setStatus(int i) {
        View statusView;
        int i2 = this.mStatus;
        if (i2 == i) {
            return;
        }
        if (i2 >= 0 && (statusView = getStatusView(i2)) != null) {
            statusView.setVisibility(4);
        }
        if (i >= 0) {
            setVisibility(0);
            View statusView2 = getStatusView(i);
            if (statusView2 != null) {
                statusView2.setVisibility(0);
            }
        } else {
            setVisibility(4);
        }
        this.mStatus = i;
    }

    public boolean showOnRefresh(boolean z) {
        Context context;
        if (!C438850H2q.LIZ(getContext())) {
            if (z && (context = getContext()) != null) {
                DuxToast.showFailToast(context, context.getString(R.string.network_unavailable));
            }
            if (!this.mHasLoadSuccess) {
                showError();
                return false;
            }
            return false;
        }
        if (!this.mHasLoadSuccess) {
            showLoading();
            return true;
        }
        return true;
    }

    public void setBuilder(Builder builder) {
        if (builder == null) {
            builder = Builder.createDefaultBuilder(getContext());
        }
        this.mStatusViews.clear();
        this.mStatusViews.add(builder.LIZIZ);
        this.mStatusViews.add(builder.LIZJ);
        this.mStatusViews.add(builder.LIZLLL);
        this.mStatusViews.add(builder.LJ);
        this.mStatusViews.add(builder.LJFF);
        this.mStatusViews.add(builder.LJI);
        if (builder.LJII < 0) {
            builder.LJII = C1485805kz.LIZ.LIZ;
        }
        updateColorMode(builder.LJII);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
        for (int i = 0; i < this.mStatusViews.size(); i++) {
            View view = this.mStatusViews.get(i);
            if (view != null) {
                view.setVisibility(4);
                addView(view);
            }
        }
    }

    public void setUseScreenHeight(int i) {
        KeyEvent.Callback callback = (View) this.mStatusViews.get(0);
        if (callback instanceof IScreenSizeView) {
            ((IScreenSizeView) callback).setUseScreenHeight(i);
        }
        KeyEvent.Callback callback2 = (View) this.mStatusViews.get(1);
        if (callback2 instanceof IScreenSizeView) {
            ((IScreenSizeView) callback2).setUseScreenHeight(i);
        }
        KeyEvent.Callback callback3 = (View) this.mStatusViews.get(2);
        if (callback3 instanceof IScreenSizeView) {
            ((IScreenSizeView) callback3).setUseScreenHeight(i);
        }
        KeyEvent.Callback callback4 = (View) this.mStatusViews.get(3);
        if (callback4 instanceof IScreenSizeView) {
            ((IScreenSizeView) callback4).setUseScreenHeight(i);
        }
        KeyEvent.Callback callback5 = (View) this.mStatusViews.get(4);
        if (callback5 instanceof IScreenSizeView) {
            ((IScreenSizeView) callback5).setUseScreenHeight(i);
        }
        KeyEvent.Callback callback6 = (View) this.mStatusViews.get(5);
        if (callback6 instanceof IScreenSizeView) {
            ((IScreenSizeView) callback6).setUseScreenHeight(i);
        }
    }

    private void updateColorMode(int i) {
        List<View> list;
        if (i >= 0 && (list = this.mStatusViews) != null && this.mColorMode != i) {
            this.mColorMode = i;
            View view = list.get(0);
            if (view instanceof DmtLoadingLayout) {
                ((DmtLoadingLayout) view).onColorModeChange(this.mColorMode);
            }
            KeyEvent.Callback callback = (View) this.mStatusViews.get(1);
            if (callback instanceof IColorChangeListener) {
                ((IColorChangeListener) callback).onColorModeChange(this.mColorMode);
            }
            View view2 = this.mStatusViews.get(2);
            if (view2 instanceof DmtDefaultView) {
                ((DmtDefaultView) view2).onColorModeChange(this.mColorMode);
            }
            View view3 = this.mStatusViews.get(3);
            if (view3 instanceof DmtDefaultView) {
                ((DmtDefaultView) view3).onColorModeChange(this.mColorMode);
            }
            View view4 = this.mStatusViews.get(4);
            if (view4 instanceof DmtDefaultView) {
                ((DmtDefaultView) view4).onColorModeChange(this.mColorMode);
            }
            View view5 = this.mStatusViews.get(5);
            if (view5 instanceof DmtDefaultView) {
                ((DmtDefaultView) view5).onColorModeChange(this.mColorMode);
            }
        }
    }

    public DmtStatusView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public static boolean com_bytedance_ies_dmt_ui_widget_DmtStatusView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(DmtStatusView dmtStatusView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(dmtStatusView.com_bytedance_ies_dmt_ui_widget_DmtStatusView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, dmtStatusView);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.dm.ui.w.DmtStatusView", "com_bytedance_ies_dmt_ui_widget_DmtStatusView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public void updateLoadingShow(boolean z, String str) {
        List<View> list = this.mStatusViews;
        if (list != null && list.size() != 0) {
            View view = this.mStatusViews.get(0);
            if (view instanceof DmtLoadingLayout) {
                ((DmtLoadingLayout) view).setWeakInfoShow(true, str, z);
            }
        }
    }

    public DmtStatusView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mStatusViews = new ArrayList(5);
        this.mStatus = -1;
        this.mColorMode = -1;
        Boolean bool = Boolean.FALSE;
        this.mForceDarkTheme = bool;
        this.mForceLightTheme = bool;
        this.mHasLoadSuccess = false;
    }

    public void setWeakInfoShow(boolean z, String str, int i) {
        List<View> list = this.mStatusViews;
        if (list != null && list.size() != 0) {
            boolean z2 = false;
            View view = this.mStatusViews.get(0);
            if (view instanceof DmtLoadingLayout) {
                DmtLoadingLayout dmtLoadingLayout = (DmtLoadingLayout) view;
                if (isLoading() && z) {
                    z2 = true;
                }
                dmtLoadingLayout.setWeakInfoShow(z2, str, i);
            }
        }
    }
}
