package com.ss.android.ugc.aweme.discover.mixfeed.ui.widget;

import X.C0XNL;
import X.InterfaceC831590Wd0;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.SeekBar;
import androidx.appcompat.widget.AppCompatSeekBar;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.discover.mixfeed.ui.widget.FixDraggingFlashSeekBar;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class FixDraggingFlashSeekBar extends AppCompatSeekBar {
    public boolean a;

    public final void setOnSeekBarChangeListener(final InterfaceC831590Wd0 interfaceC831590Wd0) {
        setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: X.0Wcz
            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public final void onStartTrackingTouch(SeekBar seekBar) {
                this.a = true;
                InterfaceC831590Wd0 interfaceC831590Wd02 = interfaceC831590Wd0;
                if (interfaceC831590Wd02 != null) {
                    interfaceC831590Wd02.onStartTrackingTouch();
                }
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public final void onStopTrackingTouch(SeekBar seekBar) {
                FixDraggingFlashSeekBar fixDraggingFlashSeekBar = this;
                fixDraggingFlashSeekBar.a = false;
                InterfaceC831590Wd0 interfaceC831590Wd02 = interfaceC831590Wd0;
                if (interfaceC831590Wd02 != null) {
                    interfaceC831590Wd02.LIZIZ(fixDraggingFlashSeekBar);
                }
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
                InterfaceC831590Wd0 interfaceC831590Wd02 = interfaceC831590Wd0;
                if (interfaceC831590Wd02 != null) {
                    interfaceC831590Wd02.LIZ();
                }
            }
        });
    }

    @Override // android.widget.ProgressBar
    public void setProgress(int i) {
        if (this.a) {
            return;
        }
        super.setProgress(i);
    }

    @Override // androidx.appcompat.widget.AppCompatSeekBar, android.widget.AbsSeekBar, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.mix.ui.w.FixDraggingFlashSeekBar", "com_ss_android_ugc_aweme_discover_mixfeed_ui_widget_FixDraggingFlashSeekBar_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FixDraggingFlashSeekBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
