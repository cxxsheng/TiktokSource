package com.ss.android.ugc.aweme.search.vision.result.panel.widget;

import X.C04GB;
import X.C0XNL;
import X.C1198830hC2;
import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.search.mob.ECSearchPageActionEvent;
import com.ss.android.ugc.aweme.search.vision.model.data.PhotoEnterModel;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class PhotoSearchConstraintLayout extends ConstraintLayout {
    public final float a;
    public PhotoEnterModel b;
    public boolean c;

    public final boolean getEnableRoundHeader() {
        return this.c;
    }

    public final PhotoEnterModel getPhotoEnterModel() {
        return this.b;
    }

    private final C04GB getHeaderRoundHelper() {
        return new C04GB(this.a, this);
    }

    public final void setEnableRoundHeader(boolean z) {
        this.c = z;
    }

    public final void setPhotoEnterModel(PhotoEnterModel photoEnterModel) {
        this.b = photoEnterModel;
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        C04GB headerRoundHelper;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (this.c && (headerRoundHelper = getHeaderRoundHelper()) != null) {
            headerRoundHelper.LIZ(canvas);
        }
        super.draw(canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        Integer numValueOf;
        PhotoEnterModel photoEnterModel;
        ECSearchPageActionEvent eCSearchPageActionEventLIZ;
        if (motionEvent != null && (numValueOf = Integer.valueOf(motionEvent.getAction())) != null && numValueOf.intValue() == 0 && (photoEnterModel = this.b) != null && (eCSearchPageActionEventLIZ = C1198830hC2.LIZ(photoEnterModel.hashCode())) != null) {
            eCSearchPageActionEventLIZ.LJLJL();
        }
        return super.dispatchTouchEvent(motionEvent);
    }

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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.vis.res.pa.w.PhotoSearchConstraintLayout", "com_ss_android_ugc_aweme_search_vision_result_panel_widget_PhotoSearchConstraintLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PhotoSearchConstraintLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PhotoSearchConstraintLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = UIUtils.dip2Px(context, 20.0f);
    }
}
