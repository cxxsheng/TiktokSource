package com.ss.android.ugc.aweme.commerce.sdk.videoexpandcontent.videodoublefeeddetail.view;

import X.C0DOL;
import X.C0XNL;
import X.C1027220cjF;
import X.C618600O7z;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.model.inflowfeed.Promotion;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commerce.sdk.videoexpandcontent.videodoublefeeddetail.DoubleFeedAdapter;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class DoubleFeedProductFeedbackView extends LinearLayout {
    public final LinearLayout a;
    public int b;
    public DoubleFeedAdapter c;
    public RecyclerView d;
    public Promotion e;

    public final void LIZ(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.b = -1;
        RecyclerView recyclerView = this.d;
        if (recyclerView != null) {
            this.b = recyclerView.getChildAdapterPosition(view);
        }
        int i = C0DOL.LIZIZ;
        DoubleFeedAdapter doubleFeedAdapter = this.c;
        if (doubleFeedAdapter != null && i != this.b && i >= 0 && i < doubleFeedAdapter.getItemCount()) {
            doubleFeedAdapter.notifyItemChanged(i, 1);
        }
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.videoexpandcontent.videodoublefeeddetail.v.DoubleFeedProductFeedbackView", "com_ss_android_ugc_aweme_commerce_sdk_videoexpandcontent_videodoublefeeddetail_view_DoubleFeedProductFeedbackView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZIZ(View view, boolean z) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (z) {
            setVisibility(0);
            LIZ(view);
            C0DOL.LIZIZ = this.b;
            return;
        }
        setVisibility(8);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DoubleFeedProductFeedbackView(Context context, AttributeSet attributeSet) throws Exception {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = -1;
        if (C1027220cjF.LIZIZ().getViewByAsyncInflater(context, R.layout.__res_0x7f0d0d1f, this, true) == null) {
            C618600O7z.LIZ(context, R.layout.__res_0x7f0d0d1f, this, true);
        }
        this.a = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.gyr);
    }
}
