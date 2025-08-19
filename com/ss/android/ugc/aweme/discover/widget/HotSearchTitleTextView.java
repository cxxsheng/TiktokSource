package com.ss.android.ugc.aweme.discover.widget;

import X.C0XNL;
import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.discover.model.HotSearchItem;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class HotSearchTitleTextView extends DmtTextView {
    public HotSearchItem a;
    public boolean b;
    public boolean c;
    public boolean d;

    public HotSearchTitleTextView() {
        throw null;
    }

    public final boolean getNoDrawable() {
        return this.d;
    }

    public final boolean getSmall() {
        return this.c;
    }

    public final void setInSpot(boolean z) {
        this.b = z;
    }

    public final void setNoDrawable(boolean z) {
        this.d = z;
    }

    public final void setSmall(boolean z) {
        this.c = z;
    }

    @Override // com.bytedance.ies.dmt.ui.widget.DmtTextView, androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.w.HotSearchTitleTextView", "com_ss_android_ugc_aweme_discover_widget_HotSearchTitleTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00d0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setHotSearchItem(com.ss.android.ugc.aweme.discover.model.HotSearchItem r10) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 363
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.widget.HotSearchTitleTextView.setHotSearchItem(com.ss.android.ugc.aweme.discover.model.HotSearchItem):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HotSearchTitleTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.bytedance.ies.dmt.ui.widget.DmtTextView, androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        HotSearchItem hotSearchItem;
        super.onMeasure(i, i2);
        if (getLayout().getEllipsisCount(r1.getLineCount() - 1) > 0 && (hotSearchItem = this.a) != null) {
            Intrinsics.checkNotNull(hotSearchItem);
            if (hotSearchItem.getType() == 0) {
                CharSequence text = getText();
                HotSearchItem hotSearchItem2 = this.a;
                Intrinsics.checkNotNull(hotSearchItem2);
                if (!TextUtils.equals(text, hotSearchItem2.getWord())) {
                    HotSearchItem hotSearchItem3 = this.a;
                    Intrinsics.checkNotNull(hotSearchItem3);
                    setText(hotSearchItem3.getWord());
                }
            }
        }
    }
}
