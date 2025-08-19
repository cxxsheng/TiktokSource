package com.ss.android.ugc.aweme.im.sdk.videofileplay.widget.richtext;

import X.C0K4K;
import X.C0XNL;
import X.C2295771Emq;
import X.InterfaceC1752120vaR;
import android.content.Context;
import android.os.Message;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class CaptionTextView extends C2295771Emq implements WeakHandler.IHandler {
    public C0K4K v;
    public InterfaceC1752120vaR w;
    public int x;

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
    }

    public final int getMaxExtendWidth() {
        return this.x;
    }

    public final void setMaxExtendWidth(int i) {
        this.x = i;
    }

    public final void setVisible(boolean z) {
        int i;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        setVisibility(i);
    }

    @Override // X.C2295771Emq, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.videofileplay.w.richtext.CaptionTextView", "com_ss_android_ugc_aweme_im_sdk_videofileplay_widget_richtext_CaptionTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CaptionTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.x = getMeasureWidth();
        QmiHandler.setName2(new WeakHandler(this), "CaptionTextView_<init>_mHandler");
    }
}
