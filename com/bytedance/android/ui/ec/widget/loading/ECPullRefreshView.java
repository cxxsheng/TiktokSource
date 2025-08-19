package com.bytedance.android.ui.ec.widget.loading;

import X.C0XNL;
import X.C2260008mZ;
import X.C2260108ma;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class ECPullRefreshView extends LinearLayout {
    public TextView a;
    public C2260108ma b;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class RefreshState {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ RefreshState[] $VALUES;
        public static final RefreshState PULL;
        public static final RefreshState REFRESHING;

        public static EnumEntries<RefreshState> getEntries() {
            return $ENTRIES;
        }

        public static RefreshState[] values() {
            return (RefreshState[]) $VALUES.clone();
        }

        static {
            RefreshState refreshState = new RefreshState("PULL", 0);
            PULL = refreshState;
            RefreshState refreshState2 = new RefreshState("REFRESHING", 1);
            REFRESHING = refreshState2;
            RefreshState[] refreshStateArr = {refreshState, refreshState2};
            $VALUES = refreshStateArr;
            $ENTRIES = EnumEntriesKt.enumEntries(refreshStateArr);
        }

        public static RefreshState valueOf(String str) {
            return (RefreshState) Enum.valueOf(RefreshState.class, str);
        }

        public RefreshState(String str, int i) {
        }
    }

    public final void setRefreshTextConfig(C2260108ma refreshTextConfig) {
        Intrinsics.checkNotNullParameter(refreshTextConfig, "refreshTextConfig");
        this.b = refreshTextConfig;
    }

    @Override // android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.ui.e.w.loa5.ECPullRefreshView", "com_bytedance_android_ui_ec_widget_loading_ECPullRefreshView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setRefreshState(RefreshState targetState) {
        Intrinsics.checkNotNullParameter(targetState, "targetState");
        int i = C2260008mZ.LIZ[targetState.ordinal()];
        if (i != 1) {
            if (i == 2) {
                TextView textView = this.a;
                if (textView != null) {
                    CharSequence string = this.b.LIZIZ;
                    if (string == null) {
                        string = getContext().getString(R.string.__res_0x7f1127ff);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    }
                    textView.setText(string);
                    return;
                }
                return;
            }
            throw new NoWhenBranchMatchedException();
        }
        TextView textView2 = this.a;
        if (textView2 == null) {
            return;
        }
        CharSequence string2 = this.b.LIZ;
        if (string2 == null) {
            string2 = getContext().getString(R.string.__res_0x7f1128b6);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        }
        textView2.setText(string2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECPullRefreshView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = new C2260108ma(0);
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = -2;
            layoutParams.height = -2;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, layoutParams);
        }
        setOrientation(0);
        setGravity(17);
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        addView(new ECDuxLoadingAnimationView(context2, null, 6));
        TextView textView = new TextView(getContext());
        textView.setTextSize(1, 12.0f);
        textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView.getContext(), R.color.__res_0x7f060ae9));
        this.a = textView;
        addView(textView);
        setRefreshState(RefreshState.REFRESHING);
    }
}
