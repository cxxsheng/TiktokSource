package com.ss.android.ugc.aweme.teen.commonfeed.feedwidget.view;

import X.C0BE5;
import X.C0XNL;
import android.R;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import androidx.appcompat.widget.AppCompatSeekBar;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class TeenLandscapeSeekBar extends AppCompatSeekBar {
    public final ArrayList<C0BE5> a;
    public boolean b;
    public final int c;
    public float d;
    public float e;

    public final float getDownX() {
        return this.d;
    }

    public final float getDownY() {
        return this.e;
    }

    public final boolean getHasScroll() {
        return this.b;
    }

    public final ArrayList<C0BE5> getListeners() {
        return this.a;
    }

    public final int getScaledTouchSlop() {
        return this.c;
    }

    public final void setDownX(float f) {
        this.d = f;
    }

    public final void setDownY(float f) {
        this.e = f;
    }

    public final void setHasScroll(boolean z) {
        this.b = z;
    }

    @Override // androidx.appcompat.widget.AppCompatSeekBar, android.widget.AbsSeekBar, android.view.View
    public final boolean onTouchEvent(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.getAction() == 0) {
            this.b = false;
            this.d = event.getX();
            this.e = event.getY();
        } else if (event.getAction() == 2) {
            if (!this.b && Math.abs(event.getX() - this.d) > this.c && Math.abs(this.d - event.getX()) / Math.abs(this.e - event.getY()) > 2.0f) {
                this.b = true;
                Iterator<C0BE5> it = this.a.iterator();
                while (it.hasNext()) {
                    it.next().LIZ();
                }
            }
        } else if (event.getAction() == 3 || event.getAction() == 1) {
            if (this.b) {
                Iterator<C0BE5> it2 = this.a.iterator();
                while (it2.hasNext()) {
                    it2.next().LIZIZ();
                }
            }
            this.b = false;
        }
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(event));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, event, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.com12.fee16.v.TeenLandscapeSeekBar", "com_ss_android_ugc_aweme_teen_commonfeed_feedwidget_view_TeenLandscapeSeekBar_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TeenLandscapeSeekBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.seekBarStyle);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TeenLandscapeSeekBar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new ArrayList<>();
        this.c = ViewConfiguration.get(context).getScaledTouchSlop();
    }
}
