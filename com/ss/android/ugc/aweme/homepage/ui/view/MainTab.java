package com.ss.android.ugc.aweme.homepage.ui.view;

import X.C0XNL;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.HashSet;

/* loaded from: classes42.dex */
public abstract class MainTab extends FrameLayout {
    public boolean a;
    public final String b;
    public boolean c;
    public float d;
    public float e;
    public String f;
    public final MutableLiveData<Integer> g;

    public abstract void LJIJ(String str, boolean z, boolean z2);

    public abstract void LJJIII();

    public abstract void LJJIIJ();

    public abstract void LJJIIJZLJL();

    public abstract void LJJIIZ();

    public abstract void LJJIJIL();

    public abstract void LJJIJLIJ();

    public abstract TextView getTabCountDot();

    public abstract View getTabDot();

    public abstract TextView getTabTitle();

    public abstract void setTabText(String str);

    public String getSelectedTab() {
        return this.f;
    }

    public float getSelectedTitleAlpha() {
        return this.d;
    }

    public String getTabType() {
        return this.b;
    }

    public float getUnSelectedTitleAlpha() {
        return this.e;
    }

    @Override // android.view.View
    public boolean isSelected() {
        return this.c;
    }

    public final void LJJJ() {
        setSelected(true);
        if (this.a) {
            LJJIIZ();
        } else {
            LJJIIJ();
        }
    }

    public void setRefreshing(boolean z) {
        this.a = z;
    }

    @Override // android.view.View
    public void setSelected(boolean z) {
        this.c = z;
    }

    public void setSelectedTitleAlpha(float f) {
        this.d = f;
    }

    public void setUnSelectedTitleAlpha(float f) {
        this.e = f;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ho.ui.v.MainTab", "com_ss_android_ugc_aweme_homepage_ui_view_MainTab_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public void setSelectedTab(String str) {
        this.f = str;
        if (!"HOME".equals(str) && this.g.getValue() != null && this.g.getValue().intValue() != 0) {
            this.g.setValue(0);
        }
    }

    public MainTab(Context context, String str) {
        super(context);
        this.d = 1.0f;
        this.e = 0.6f;
        this.f = "";
        new HashSet();
        this.g = new MutableLiveData<>();
        this.b = str;
        setClipChildren(false);
    }
}
