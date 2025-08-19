package com.ss.android.ugc.aweme.ml.video.ui;

import X.C0XNL;
import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class FollowUserWithTextButton extends FollowUserIconButton {
    public Map<Integer, Integer> A;

    @Override // com.ss.android.ugc.aweme.ml.video.ui.FollowUserIconButton
    public final void LJFF() throws Resources.NotFoundException {
        setText(getContext().getText(LJIILIIL(2)));
        LIZ(LJIIL(2));
        setIcon(null);
    }

    @Override // com.ss.android.ugc.aweme.ml.video.ui.FollowUserIconButton
    public final void LJII() throws Resources.NotFoundException {
        setText(getContext().getText(LJIILIIL(5)));
        LIZ(LJIIL(0));
    }

    @Override // com.ss.android.ugc.aweme.ml.video.ui.FollowUserIconButton
    public final void LJIIIIZZ() throws Resources.NotFoundException {
        setText(getContext().getText(LJIILIIL(4)));
        LIZ(LJIIL(4));
        setIcon(null);
    }

    @Override // com.ss.android.ugc.aweme.ml.video.ui.FollowUserIconButton
    public final void LJIIJJI() throws Resources.NotFoundException {
        setText(getContext().getText(LJIILIIL(0)));
        LIZ(LJIIL(0));
    }

    @Override // com.ss.android.ugc.aweme.ml.video.ui.FollowUserIconButton
    public final void LJIIJ(int i) {
        super.LJIIJ(i);
    }

    public final void setFollowStatusTextMap(Map<Integer, Integer> map) {
        Intrinsics.checkNotNullParameter(map, "map");
        this.A = map;
    }

    public final int LJIILIIL(int i) {
        Integer num = this.A.get(Integer.valueOf(i));
        if (num != null) {
            return num.intValue();
        }
        return R.string.__res_0x7f115db8;
    }

    @Override // com.ss.android.ugc.aweme.ml.video.ui.FollowUserIconButton
    public final void LJI(int i) throws Resources.NotFoundException {
        int iLJIILIIL;
        Context context = getContext();
        if (i == 1) {
            iLJIILIIL = LJIILIIL(2);
        } else {
            iLJIILIIL = LJIILIIL(1);
        }
        setText(context.getText(iLJIILIIL));
        LIZ(LJIIL(1));
        setIcon(null);
    }

    @Override // com.ss.android.ugc.aweme.ml.video.ui.FollowUserIconButton, com.bytedance.dux.button.DuxButton, com.google.android.material.button.MaterialButton, androidx.appcompat.widget.AppCompatButton, android.widget.TextView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ml.vi.ui.FollowUserWithTextButton", "com_ss_android_ugc_aweme_ml_video_ui_FollowUserWithTextButton_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FollowUserWithTextButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.A = MapsKt__MapsKt.mutableMapOf(TuplesKt.to(0, Integer.valueOf(R.string.__res_0x7f115db8)), TuplesKt.to(1, Integer.valueOf(R.string.__res_0x7f115dba)), TuplesKt.to(2, Integer.valueOf(R.string.__res_0x7f115db7)), TuplesKt.to(4, Integer.valueOf(R.string.__res_0x7f115db9)), TuplesKt.to(5, Integer.valueOf(R.string.__res_0x7f115dbb)));
    }
}
